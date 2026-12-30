//! Tree-walking interpreter for the bounded ExtendScript expression subset.

use std::collections::HashMap;

use super::builtins;
use super::host::ExprHost;
use super::parser::{Program, Stmt};
use super::random::SplitMix64;
use super::value::Value;
use super::{ExprContext, ExprError, ExprLimits, ExprResult};

#[derive(Debug, Clone)]
pub(super) struct UserFunction {
    pub(super) params: Vec<String>,
    pub(super) body: Vec<Stmt>,
}

pub(super) enum Flow {
    Normal,
    Break,
    Continue,
    Return(Value),
}

pub(super) struct Interpreter<'a> {
    pub(super) ctx: &'a ExprContext,
    pub(super) host: &'a mut dyn ExprHost,
    pub(super) limits: ExprLimits,
    pub(super) fuel: u64,
    pub(super) started: Option<std::time::Instant>,
    pub(super) scopes: Vec<HashMap<String, Value>>,
    pub(super) functions: HashMap<String, UserFunction>,
    pub(super) call_depth: usize,
    pub(super) eval_depth: usize,
    pub(super) rng: SplitMix64,
    pub(super) rng_seed: u64,
    pub(super) posterize_fps: Option<f64>,
}

#[cfg(not(all(target_arch = "wasm32", target_os = "unknown")))]
fn wall_clock_start() -> Option<std::time::Instant> {
    Some(std::time::Instant::now())
}

/// `wasm32-unknown-unknown` has no wall clock (`Instant::now` panics).
#[cfg(all(target_arch = "wasm32", target_os = "unknown"))]
fn wall_clock_start() -> Option<std::time::Instant> {
    None
}

pub fn evaluate(
    program: &Program,
    context: &ExprContext,
    host: &mut dyn ExprHost,
    limits: &ExprLimits,
) -> ExprResult<Value> {
    let mut interpreter = Interpreter {
        ctx: context,
        host,
        limits: *limits,
        fuel: limits.max_fuel,
        started: wall_clock_start(),
        scopes: vec![HashMap::new()],
        functions: HashMap::new(),
        call_depth: 0,
        eval_depth: 0,
        rng: SplitMix64::new(context.seed),
        rng_seed: context.seed,
        posterize_fps: None,
    };
    collect_functions(&program.statements, &mut interpreter.functions);
    let (flow, last) = interpreter.exec_statements(&program.statements)?;
    match flow {
        Flow::Return(value) => Ok(value),
        _ => Ok(last),
    }
}

fn collect_functions(statements: &[Stmt], out: &mut HashMap<String, UserFunction>) {
    for statement in statements {
        match statement {
            Stmt::Function { name, params, body } => {
                out.insert(
                    name.clone(),
                    UserFunction {
                        params: params.clone(),
                        body: body.clone(),
                    },
                );
                collect_functions(body, out);
            }
            Stmt::Block(body) => collect_functions(body, out),
            Stmt::If {
                consequent,
                alternate,
                ..
            } => {
                collect_functions(std::slice::from_ref(consequent), out);
                if let Some(alternate) = alternate {
                    collect_functions(std::slice::from_ref(alternate), out);
                }
            }
            Stmt::While { body, .. } | Stmt::DoWhile { body, .. } | Stmt::ForIn { body, .. } => {
                collect_functions(std::slice::from_ref(body), out);
            }
            Stmt::For { init, body, .. } => {
                if let Some(init) = init {
                    collect_functions(std::slice::from_ref(init), out);
                }
                collect_functions(std::slice::from_ref(body), out);
            }
            _ => {}
        }
    }
}

impl Interpreter<'_> {
    pub(super) fn burn(&mut self, amount: u64) -> ExprResult<()> {
        if let (Some(limit), Some(started)) = (self.limits.wall_time_ms, self.started) {
            if started.elapsed().as_millis() as u64 > limit {
                return Err(ExprError::Budget("wall time limit exceeded".into()));
            }
        }
        if self.fuel < amount {
            return Err(ExprError::Budget("fuel exhausted".into()));
        }
        self.fuel -= amount;
        Ok(())
    }

    pub(super) fn enter_expr(&mut self) -> ExprResult<()> {
        self.eval_depth += 1;
        if self.eval_depth > self.limits.max_depth.max(1) {
            return Err(ExprError::DepthExceeded);
        }
        Ok(())
    }

    pub(super) fn leave_expr(&mut self) {
        self.eval_depth = self.eval_depth.saturating_sub(1);
    }

    pub(super) fn current_time(&self) -> f64 {
        match self.posterize_fps {
            Some(fps) if fps > 0.0 => (self.ctx.time_seconds * fps).floor() / fps,
            _ => self.ctx.time_seconds,
        }
    }

    pub(super) fn lookup_var(&self, name: &str) -> Option<Value> {
        self.scopes
            .iter()
            .rev()
            .find_map(|scope| scope.get(name).cloned())
    }

    pub(super) fn set_var(&mut self, name: String, value: Value) {
        for scope in self.scopes.iter_mut().rev() {
            if let Some(slot) = scope.get_mut(&name) {
                *slot = value;
                return;
            }
        }
        if let Some(scope) = self.scopes.last_mut() {
            scope.insert(name, value);
        }
    }

    pub(super) fn resolve_identifier(&mut self, name: &str) -> ExprResult<Value> {
        if let Some(value) = self.lookup_var(name) {
            return Ok(value);
        }
        if let Some(value) = builtins::global_value(self, name) {
            return Ok(value);
        }
        if let Some(value) = self.host.global(name, self.ctx)? {
            return Ok(value);
        }
        Err(ExprError::UnknownIdentifier(name.to_string()))
    }

    pub(super) fn exec_statements(&mut self, statements: &[Stmt]) -> ExprResult<(Flow, Value)> {
        let mut last = Value::Undefined;
        for statement in statements {
            self.burn(1)?;
            let flow = self.exec_statement(statement, &mut last)?;
            if !matches!(flow, Flow::Normal) {
                return Ok((flow, last));
            }
        }
        Ok((Flow::Normal, last))
    }

    fn exec_statement(&mut self, statement: &Stmt, last: &mut Value) -> ExprResult<Flow> {
        match statement {
            Stmt::Empty | Stmt::Function { .. } => Ok(Flow::Normal),
            Stmt::Expr(expr) => {
                *last = self.eval_expr(expr)?;
                Ok(Flow::Normal)
            }
            Stmt::Block(body) => {
                let (flow, block_last) = self.exec_statements(body)?;
                if !matches!(block_last, Value::Undefined) {
                    *last = block_last;
                }
                Ok(flow)
            }
            Stmt::Var(declarations) => {
                for (name, value) in declarations {
                    let value = match value {
                        Some(expr) => self.eval_expr(expr)?,
                        None => Value::Undefined,
                    };
                    self.set_var(name.clone(), value);
                }
                Ok(Flow::Normal)
            }
            Stmt::If {
                test,
                consequent,
                alternate,
            } => {
                if self.eval_expr(test)?.truthy() {
                    self.exec_statement(consequent, last)
                } else if let Some(alternate) = alternate {
                    self.exec_statement(alternate, last)
                } else {
                    Ok(Flow::Normal)
                }
            }
            Stmt::While { test, body } => {
                let mut iterations = 0u64;
                while self.eval_expr(test)?.truthy() {
                    iterations += 1;
                    if iterations > self.limits.max_loop_iterations {
                        return Err(ExprError::LoopLimit);
                    }
                    match self.exec_statement(body, last)? {
                        Flow::Normal | Flow::Continue => {}
                        Flow::Break => break,
                        Flow::Return(value) => return Ok(Flow::Return(value)),
                    }
                }
                Ok(Flow::Normal)
            }
            Stmt::DoWhile { body, test } => {
                let mut iterations = 0u64;
                loop {
                    iterations += 1;
                    if iterations > self.limits.max_loop_iterations {
                        return Err(ExprError::LoopLimit);
                    }
                    match self.exec_statement(body, last)? {
                        Flow::Normal | Flow::Continue => {}
                        Flow::Break => break,
                        Flow::Return(value) => return Ok(Flow::Return(value)),
                    }
                    if !self.eval_expr(test)?.truthy() {
                        break;
                    }
                }
                Ok(Flow::Normal)
            }
            Stmt::For {
                init,
                test,
                update,
                body,
            } => {
                if let Some(init) = init {
                    self.exec_statement(init, last)?;
                }
                let mut iterations = 0u64;
                loop {
                    if let Some(test) = test {
                        if !self.eval_expr(test)?.truthy() {
                            break;
                        }
                    }
                    iterations += 1;
                    if iterations > self.limits.max_loop_iterations {
                        return Err(ExprError::LoopLimit);
                    }
                    match self.exec_statement(body, last)? {
                        Flow::Normal | Flow::Continue => {}
                        Flow::Break => break,
                        Flow::Return(value) => return Ok(Flow::Return(value)),
                    }
                    if let Some(update) = update {
                        self.eval_expr(update)?;
                    }
                }
                Ok(Flow::Normal)
            }
            Stmt::ForIn { name, object, body } => {
                let iterable = self.eval_expr(object)?;
                let keys: Vec<Value> = match iterable.unboxed() {
                    Value::Array(items) => (0..items.len())
                        .map(|index| Value::Number(index as f64))
                        .collect(),
                    Value::Object(map) => map.keys().cloned().map(Value::String).collect(),
                    Value::String(text) => (0..text.chars().count())
                        .map(|index| Value::Number(index as f64))
                        .collect(),
                    _ => Vec::new(),
                };
                if keys.len() as u64 > self.limits.max_loop_iterations {
                    return Err(ExprError::LoopLimit);
                }
                for key in keys {
                    self.set_var(name.clone(), key);
                    match self.exec_statement(body, last)? {
                        Flow::Normal | Flow::Continue => {}
                        Flow::Break => break,
                        Flow::Return(value) => return Ok(Flow::Return(value)),
                    }
                }
                Ok(Flow::Normal)
            }
            Stmt::Return(expr) => {
                let value = match expr {
                    Some(expr) => self.eval_expr(expr)?,
                    None => Value::Undefined,
                };
                Ok(Flow::Return(value))
            }
            Stmt::Break => Ok(Flow::Break),
            Stmt::Continue => Ok(Flow::Continue),
        }
    }
}
