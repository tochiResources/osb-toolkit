//! Expression, member, call and assignment evaluation for the interpreter.

use std::collections::HashMap;

use super::builtins;
use super::interpreter::{Flow, Interpreter, UserFunction};
use super::parser::{AssignOp, BinaryOp, Expr, LogicalOp, UnaryOp, UpdateOp};
use super::value::{array_binary, array_unary, Value};
use super::{ExprError, ExprResult};

impl Interpreter<'_> {
    pub(super) fn eval_expr(&mut self, expr: &Expr) -> ExprResult<Value> {
        self.burn(1)?;
        self.enter_expr()?;
        let result = self.eval_expr_inner(expr);
        self.leave_expr();
        result
    }

    fn eval_expr_inner(&mut self, expr: &Expr) -> ExprResult<Value> {
        match expr {
            Expr::Literal(value) => Ok(value.clone()),
            Expr::Identifier(name) => self.resolve_identifier(name),
            Expr::Array(items) => {
                let mut values = Vec::with_capacity(items.len());
                for item in items {
                    values.push(self.eval_expr(item)?);
                }
                Ok(Value::Array(values))
            }
            Expr::Object(entries) => {
                let mut map = std::collections::BTreeMap::new();
                for (key, value) in entries {
                    map.insert(key.clone(), self.eval_expr(value)?);
                }
                Ok(Value::Object(map))
            }
            Expr::Member { object, property } => {
                if let Expr::Identifier(name) = object.as_ref() {
                    if name == "Math" {
                        if let Some(value) = builtins::math_property(property) {
                            return Ok(value);
                        }
                    }
                }
                let receiver = self.eval_expr(object)?;
                self.member_value(&receiver, property)
            }
            Expr::Index { object, index } => {
                let receiver = self.eval_expr(object)?;
                let key = self.eval_expr(index)?;
                self.index_value(&receiver, &key)
            }
            Expr::Call { callee, args } => {
                let mut evaluated = Vec::with_capacity(args.len());
                for arg in args {
                    evaluated.push(self.eval_expr(arg)?);
                }
                self.call_callee(callee, evaluated)
            }
            Expr::Unary { op, expr } => {
                if matches!(op, UnaryOp::Typeof) {
                    let value = self.eval_expr(expr)?;
                    return Ok(Value::String(
                        match value.unboxed() {
                            Value::Undefined => "undefined",
                            Value::Null => "object",
                            Value::Bool(_) => "boolean",
                            Value::Number(_) => "number",
                            Value::String(_) => "string",
                            Value::Array(_) | Value::Object(_) => "object",
                        }
                        .to_string(),
                    ));
                }
                let value = self.eval_expr(expr)?;
                Ok(match op {
                    UnaryOp::Negate => array_unary(&value, |number| -number),
                    UnaryOp::Plus => Value::Number(value.to_number()),
                    UnaryOp::Not => Value::Bool(!value.truthy()),
                    UnaryOp::BitNot => Value::Number(f64::from(!to_i32(&value))),
                    UnaryOp::Typeof => unreachable!(),
                })
            }
            Expr::Update { op, expr, prefix } => {
                let old = self.eval_expr(expr)?;
                let delta = if *op == UpdateOp::Increment {
                    1.0
                } else {
                    -1.0
                };
                let new = array_unary(&old, |value| value + delta);
                self.assign_target(expr, new.clone())?;
                Ok(if *prefix { new } else { old })
            }
            Expr::Binary { op, left, right } => {
                let left_value = self.eval_expr(left)?;
                let right_value = self.eval_expr(right)?;
                self.binary(*op, left_value, right_value)
            }
            Expr::Logical { op, left, right } => {
                let left_value = self.eval_expr(left)?;
                match op {
                    LogicalOp::And => {
                        if left_value.truthy() {
                            self.eval_expr(right)
                        } else {
                            Ok(left_value)
                        }
                    }
                    LogicalOp::Or => {
                        if left_value.truthy() {
                            Ok(left_value)
                        } else {
                            self.eval_expr(right)
                        }
                    }
                    LogicalOp::Nullish => {
                        if matches!(left_value.unboxed(), Value::Undefined | Value::Null) {
                            self.eval_expr(right)
                        } else {
                            Ok(left_value)
                        }
                    }
                }
            }
            Expr::Assign { op, target, value } => {
                let new_value = if *op == AssignOp::Assign {
                    self.eval_expr(value)?
                } else {
                    let old = self.eval_expr(target)?;
                    let right = self.eval_expr(value)?;
                    let binary = match op {
                        AssignOp::Add => BinaryOp::Add,
                        AssignOp::Sub => BinaryOp::Sub,
                        AssignOp::Mul => BinaryOp::Mul,
                        AssignOp::Div => BinaryOp::Div,
                        AssignOp::Mod => BinaryOp::Mod,
                        AssignOp::Assign => unreachable!(),
                    };
                    self.binary(binary, old, right)?
                };
                self.assign_target(target, new_value)
            }
            Expr::Conditional {
                test,
                consequent,
                alternate,
            } => {
                if self.eval_expr(test)?.truthy() {
                    self.eval_expr(consequent)
                } else {
                    self.eval_expr(alternate)
                }
            }
        }
    }

    fn member_value(&mut self, receiver: &Value, property: &str) -> ExprResult<Value> {
        if let Value::Object(map) = receiver {
            if let Some(value) = map.get(property) {
                return Ok(value.clone());
            }
        }
        if property == "length" {
            match receiver.unboxed() {
                Value::Array(items) => return Ok(Value::Number(items.len() as f64)),
                Value::String(text) => return Ok(Value::Number(text.chars().count() as f64)),
                _ => {}
            }
        }
        if property == "value" {
            if let Value::Object(map) = receiver {
                if let Some(inner) = map.get(Value::BOXED_VALUE) {
                    return Ok(inner.clone());
                }
            }
        }
        if let Some(value) = self.host.member(receiver, property, self.ctx)? {
            return Ok(value);
        }
        if let Value::Object(map) = receiver {
            if let Some(inner) = map.get(Value::BOXED_VALUE) {
                return self.member_value(inner, property);
            }
        }
        Ok(Value::Undefined)
    }

    fn index_value(&mut self, receiver: &Value, key: &Value) -> ExprResult<Value> {
        match receiver.unboxed() {
            Value::Array(items) => {
                let index = key.to_number();
                if index.is_finite() && index >= 0.0 {
                    Ok(items
                        .get(index as usize)
                        .cloned()
                        .unwrap_or(Value::Undefined))
                } else {
                    Ok(Value::Undefined)
                }
            }
            Value::String(text) => {
                let index = key.to_number();
                if index.is_finite() && index >= 0.0 {
                    Ok(text
                        .chars()
                        .nth(index as usize)
                        .map(|ch| Value::String(ch.to_string()))
                        .unwrap_or(Value::Undefined))
                } else {
                    Ok(Value::Undefined)
                }
            }
            Value::Object(map) => {
                let key = key.to_string_value();
                if let Some(value) = map.get(&key) {
                    return Ok(value.clone());
                }
                if let Some(inner) = map.get(Value::BOXED_VALUE) {
                    return self.index_value(inner, &Value::String(key));
                }
                Ok(Value::Undefined)
            }
            _ => Ok(Value::Undefined),
        }
    }

    fn call_callee(&mut self, callee: &Expr, args: Vec<Value>) -> ExprResult<Value> {
        match callee {
            Expr::Identifier(name) => self.call_identifier(name, args),
            Expr::Member { object, property } => {
                if let Expr::Identifier(name) = object.as_ref() {
                    if name == "Math" {
                        if let Some(result) = builtins::math_method(self, property, &args)? {
                            return Ok(result);
                        }
                    }
                }
                let receiver = self.eval_expr(object)?;
                if let Some(result) = builtins::call_method(self, &receiver, property, &args)? {
                    return Ok(result);
                }
                if let Some(result) = self
                    .host
                    .call_method(&receiver, property, &args, self.ctx)?
                {
                    return Ok(result);
                }
                Err(ExprError::Runtime(format!("unknown method `{property}`")))
            }
            _ => {
                let callable = self.eval_expr(callee)?;
                if let Value::Object(map) = &callable {
                    if let Some(Value::String(name)) = map.get("__call") {
                        let name = name.clone();
                        if let Some(result) = self.host.call_global(&name, &args, self.ctx)? {
                            return Ok(result);
                        }
                    }
                }
                Err(ExprError::Type("value is not callable".into()))
            }
        }
    }

    fn call_identifier(&mut self, name: &str, args: Vec<Value>) -> ExprResult<Value> {
        if let Some(function) = self.functions.get(name).cloned() {
            return self.call_user_function(&function, &args);
        }
        if let Some(result) = builtins::call_global(self, name, &args)? {
            return Ok(result);
        }
        if let Some(result) = self.host.call_global(name, &args, self.ctx)? {
            return Ok(result);
        }
        Err(ExprError::UnknownIdentifier(name.to_string()))
    }

    fn call_user_function(&mut self, function: &UserFunction, args: &[Value]) -> ExprResult<Value> {
        self.call_depth += 1;
        if self.call_depth > self.limits.max_call_depth.max(1) {
            return Err(ExprError::CallDepth);
        }
        let saved_depth = self.eval_depth;
        self.eval_depth = 0;
        let mut scope = HashMap::new();
        for (index, param) in function.params.iter().enumerate() {
            scope.insert(
                param.clone(),
                args.get(index).cloned().unwrap_or(Value::Undefined),
            );
        }
        self.scopes.push(scope);
        let result = (|| {
            let (flow, _last) = self.exec_statements(&function.body)?;
            match flow {
                Flow::Return(value) => Ok(value),
                _ => Ok(Value::Undefined),
            }
        })();
        self.scopes.pop();
        self.eval_depth = saved_depth;
        self.call_depth = self.call_depth.saturating_sub(1);
        result
    }

    fn assign_target(&mut self, target: &Expr, value: Value) -> ExprResult<Value> {
        match target {
            Expr::Identifier(name) => {
                self.set_var(name.clone(), value.clone());
                Ok(value)
            }
            Expr::Member { object, property } => {
                let mut root = self.eval_expr(object)?;
                let Value::Object(map) = &mut root else {
                    return Err(ExprError::Type(format!(
                        "cannot assign property `{property}` on a non-object"
                    )));
                };
                map.insert(property.clone(), value.clone());
                self.assign_target(object, root)?;
                Ok(value)
            }
            Expr::Index { object, index } => {
                let key = self.eval_expr(index)?;
                let mut root = self.eval_expr(object)?;
                match &mut root {
                    Value::Array(items) => {
                        let at = key.to_number();
                        if at.is_finite() && at >= 0.0 {
                            let at = at as usize;
                            if items.len() <= at {
                                items.resize(at + 1, Value::Undefined);
                            }
                            items[at] = value.clone();
                        }
                    }
                    Value::Object(map) => {
                        map.insert(key.to_string_value(), value.clone());
                    }
                    _ => {
                        return Err(ExprError::Type(
                            "cannot index-assign a non-object value".into(),
                        ))
                    }
                }
                self.assign_target(object, root)?;
                Ok(value)
            }
            _ => Err(ExprError::Type("invalid assignment target".into())),
        }
    }

    fn binary(&self, op: BinaryOp, left: Value, right: Value) -> ExprResult<Value> {
        match op {
            BinaryOp::Add => {
                if matches!(left.unboxed(), Value::String(_))
                    || matches!(right.unboxed(), Value::String(_))
                {
                    return Ok(Value::String(format!(
                        "{}{}",
                        left.to_string_value(),
                        right.to_string_value()
                    )));
                }
                if matches!(left.unboxed(), Value::Array(_))
                    || matches!(right.unboxed(), Value::Array(_))
                {
                    return Ok(array_binary(&left, &right, |a, b| a + b));
                }
                Ok(Value::Number(left.to_number() + right.to_number()))
            }
            BinaryOp::Sub => Ok(array_binary(&left, &right, |a, b| a - b)),
            BinaryOp::Mul => Ok(array_binary(&left, &right, |a, b| a * b)),
            BinaryOp::Div => Ok(array_binary(&left, &right, |a, b| a / b)),
            BinaryOp::Mod => Ok(array_binary(&left, &right, |a, b| a % b)),
            BinaryOp::Pow => Ok(array_binary(&left, &right, f64::powf)),
            BinaryOp::BitAnd => Ok(Value::Number(f64::from(to_i32(&left) & to_i32(&right)))),
            BinaryOp::BitOr => Ok(Value::Number(f64::from(to_i32(&left) | to_i32(&right)))),
            BinaryOp::BitXor => Ok(Value::Number(f64::from(to_i32(&left) ^ to_i32(&right)))),
            BinaryOp::Shl => Ok(Value::Number(f64::from(
                to_i32(&left).wrapping_shl((to_i32(&right) & 31) as u32),
            ))),
            BinaryOp::Shr => Ok(Value::Number(f64::from(
                to_i32(&left).wrapping_shr((to_i32(&right) & 31) as u32),
            ))),
            BinaryOp::UShr => Ok(Value::Number(f64::from(
                (to_i32(&left) as u32).wrapping_shr((to_i32(&right) & 31) as u32),
            ))),
            BinaryOp::Eq => Ok(Value::Bool(loose_eq(&left, &right))),
            BinaryOp::Ne => Ok(Value::Bool(!loose_eq(&left, &right))),
            BinaryOp::StrictEq => Ok(Value::Bool(strict_eq(&left, &right))),
            BinaryOp::StrictNe => Ok(Value::Bool(!strict_eq(&left, &right))),
            BinaryOp::Lt => Ok(Value::Bool(compare(&left, &right) < 0)),
            BinaryOp::Le => Ok(Value::Bool(compare(&left, &right) <= 0)),
            BinaryOp::Gt => Ok(Value::Bool(compare(&left, &right) > 0)),
            BinaryOp::Ge => Ok(Value::Bool(compare(&left, &right) >= 0)),
        }
    }
}

fn to_i32(value: &Value) -> i32 {
    let number = value.to_number();
    if number.is_finite() {
        (number.trunc() as i64 & 0xffff_ffff) as u32 as i32
    } else {
        0
    }
}

fn strict_eq(left: &Value, right: &Value) -> bool {
    match (left.unboxed(), right.unboxed()) {
        (Value::Undefined, Value::Undefined) | (Value::Null, Value::Null) => true,
        (Value::Bool(a), Value::Bool(b)) => a == b,
        (Value::Number(a), Value::Number(b)) => a == b,
        (Value::String(a), Value::String(b)) => a == b,
        _ => false,
    }
}

fn loose_eq(left: &Value, right: &Value) -> bool {
    match (left.unboxed(), right.unboxed()) {
        (Value::Undefined, Value::Null) | (Value::Null, Value::Undefined) => true,
        (Value::Array(a), Value::Array(b)) => {
            a.len() == b.len() && a.iter().zip(b).all(|(a, b)| loose_eq(a, b))
        }
        (a, b) if a.is_numeric() && b.is_numeric() => a.to_number() == b.to_number(),
        (Value::String(a), Value::String(b)) => a == b,
        (Value::Bool(a), _) => loose_eq(&Value::Number(f64::from(u8::from(*a))), right),
        (_, Value::Bool(b)) => loose_eq(left, &Value::Number(f64::from(u8::from(*b)))),
        (Value::Number(_), Value::String(_)) => left.to_number() == right.to_number(),
        (Value::String(_), Value::Number(_)) => left.to_number() == right.to_number(),
        _ => false,
    }
}

fn compare(left: &Value, right: &Value) -> i8 {
    let left = left.unboxed();
    let right = right.unboxed();
    if matches!(left, Value::String(_)) && matches!(right, Value::String(_)) {
        let ordering = left.to_string_value().cmp(&right.to_string_value());
        return match ordering {
            std::cmp::Ordering::Less => -1,
            std::cmp::Ordering::Equal => 0,
            std::cmp::Ordering::Greater => 1,
        };
    }
    let a = left.to_number();
    let b = right.to_number();
    if a < b {
        -1
    } else if a > b {
        1
    } else if a == b {
        0
    } else {
        2
    }
}
