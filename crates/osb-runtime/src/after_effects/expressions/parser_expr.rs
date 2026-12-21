//! Expression precedence parsing (extended from `parser.rs`).

use super::lexer::{Token, TokenKind};
use super::parser::{AssignOp, BinaryOp, Expr, LogicalOp, Parser, UnaryOp, UpdateOp};
use super::value::Value;
use super::ExprError;

impl Parser {
    pub(super) fn expression(&mut self) -> Result<Expr, ExprError> {
        self.assignment()
    }

    pub(super) fn assignment(&mut self) -> Result<Expr, ExprError> {
        let left = self.conditional()?;
        let op = match self.peek_kind() {
            Some(TokenKind::Punct(value)) => match value.as_str() {
                "=" => Some(AssignOp::Assign),
                "+=" => Some(AssignOp::Add),
                "-=" => Some(AssignOp::Sub),
                "*=" => Some(AssignOp::Mul),
                "/=" => Some(AssignOp::Div),
                "%=" => Some(AssignOp::Mod),
                _ => None,
            },
            _ => None,
        };
        if let Some(op) = op {
            self.pos += 1;
            let value = self.assignment()?;
            return Ok(Expr::Assign {
                op,
                target: Box::new(left),
                value: Box::new(value),
            });
        }
        Ok(left)
    }

    pub(super) fn conditional(&mut self) -> Result<Expr, ExprError> {
        let test = self.logical_or()?;
        if self.eat_punct("?") {
            let consequent = self.assignment()?;
            self.expect_punct(":")?;
            let alternate = self.assignment()?;
            return Ok(Expr::Conditional {
                test: Box::new(test),
                consequent: Box::new(consequent),
                alternate: Box::new(alternate),
            });
        }
        Ok(test)
    }

    pub(super) fn logical_or(&mut self) -> Result<Expr, ExprError> {
        let mut left = self.logical_and()?;
        while self.eat_punct("||") || self.eat_punct("??") {
            let op = LogicalOp::Or;
            let right = self.logical_and()?;
            left = Expr::Logical {
                op,
                left: Box::new(left),
                right: Box::new(right),
            };
        }
        Ok(left)
    }

    pub(super) fn logical_and(&mut self) -> Result<Expr, ExprError> {
        let mut left = self.bitwise_or()?;
        while self.eat_punct("&&") {
            let right = self.bitwise_or()?;
            left = Expr::Logical {
                op: LogicalOp::And,
                left: Box::new(left),
                right: Box::new(right),
            };
        }
        Ok(left)
    }

    pub(super) fn bitwise_or(&mut self) -> Result<Expr, ExprError> {
        let mut left = self.bitwise_xor()?;
        while self.is_punct("|") {
            self.pos += 1;
            let right = self.bitwise_xor()?;
            left = Expr::Binary {
                op: BinaryOp::BitOr,
                left: Box::new(left),
                right: Box::new(right),
            };
        }
        Ok(left)
    }

    pub(super) fn bitwise_xor(&mut self) -> Result<Expr, ExprError> {
        let mut left = self.bitwise_and()?;
        while self.is_punct("^") {
            self.pos += 1;
            let right = self.bitwise_and()?;
            left = Expr::Binary {
                op: BinaryOp::BitXor,
                left: Box::new(left),
                right: Box::new(right),
            };
        }
        Ok(left)
    }

    pub(super) fn bitwise_and(&mut self) -> Result<Expr, ExprError> {
        let mut left = self.equality()?;
        while self.is_punct("&") {
            self.pos += 1;
            let right = self.equality()?;
            left = Expr::Binary {
                op: BinaryOp::BitAnd,
                left: Box::new(left),
                right: Box::new(right),
            };
        }
        Ok(left)
    }

    pub(super) fn equality(&mut self) -> Result<Expr, ExprError> {
        let mut left = self.relational()?;
        loop {
            let op = match self.peek_kind() {
                Some(TokenKind::Punct(value)) => match value.as_str() {
                    "==" => Some(BinaryOp::Eq),
                    "!=" => Some(BinaryOp::Ne),
                    "===" => Some(BinaryOp::StrictEq),
                    "!==" => Some(BinaryOp::StrictNe),
                    _ => None,
                },
                _ => None,
            };
            let Some(op) = op else {
                break;
            };
            self.pos += 1;
            let right = self.relational()?;
            left = Expr::Binary {
                op,
                left: Box::new(left),
                right: Box::new(right),
            };
        }
        Ok(left)
    }

    pub(super) fn relational(&mut self) -> Result<Expr, ExprError> {
        let mut left = self.shift()?;
        loop {
            let op = match self.peek_kind() {
                Some(TokenKind::Punct(value)) => match value.as_str() {
                    "<" => Some(BinaryOp::Lt),
                    "<=" => Some(BinaryOp::Le),
                    ">" => Some(BinaryOp::Gt),
                    ">=" => Some(BinaryOp::Ge),
                    _ => None,
                },
                _ => None,
            };
            let Some(op) = op else {
                break;
            };
            self.pos += 1;
            let right = self.shift()?;
            left = Expr::Binary {
                op,
                left: Box::new(left),
                right: Box::new(right),
            };
        }
        Ok(left)
    }

    pub(super) fn shift(&mut self) -> Result<Expr, ExprError> {
        let mut left = self.additive()?;
        loop {
            let op = match self.peek_kind() {
                Some(TokenKind::Punct(value)) => match value.as_str() {
                    "<<" => Some(BinaryOp::Shl),
                    ">>" => Some(BinaryOp::Shr),
                    ">>>" => Some(BinaryOp::UShr),
                    _ => None,
                },
                _ => None,
            };
            let Some(op) = op else {
                break;
            };
            self.pos += 1;
            let right = self.additive()?;
            left = Expr::Binary {
                op,
                left: Box::new(left),
                right: Box::new(right),
            };
        }
        Ok(left)
    }

    pub(super) fn additive(&mut self) -> Result<Expr, ExprError> {
        let mut left = self.multiplicative()?;
        loop {
            let op = if self.eat_punct("+") {
                Some(BinaryOp::Add)
            } else if self.eat_punct("-") {
                Some(BinaryOp::Sub)
            } else {
                None
            };
            let Some(op) = op else {
                break;
            };
            let right = self.multiplicative()?;
            left = Expr::Binary {
                op,
                left: Box::new(left),
                right: Box::new(right),
            };
        }
        Ok(left)
    }

    pub(super) fn multiplicative(&mut self) -> Result<Expr, ExprError> {
        let mut left = self.exponent()?;
        loop {
            let op = if self.eat_punct("*") {
                Some(BinaryOp::Mul)
            } else if self.eat_punct("/") {
                Some(BinaryOp::Div)
            } else if self.eat_punct("%") {
                Some(BinaryOp::Mod)
            } else {
                None
            };
            let Some(op) = op else {
                break;
            };
            let right = self.exponent()?;
            left = Expr::Binary {
                op,
                left: Box::new(left),
                right: Box::new(right),
            };
        }
        Ok(left)
    }

    pub(super) fn exponent(&mut self) -> Result<Expr, ExprError> {
        let left = self.unary()?;
        if self.eat_punct("**") {
            let right = self.exponent()?;
            return Ok(Expr::Binary {
                op: BinaryOp::Pow,
                left: Box::new(left),
                right: Box::new(right),
            });
        }
        Ok(left)
    }

    pub(super) fn unary(&mut self) -> Result<Expr, ExprError> {
        if self.eat_punct("!") {
            return Ok(Expr::Unary {
                op: UnaryOp::Not,
                expr: Box::new(self.unary()?),
            });
        }
        if self.eat_punct("-") {
            return Ok(Expr::Unary {
                op: UnaryOp::Negate,
                expr: Box::new(self.unary()?),
            });
        }
        if self.eat_punct("+") {
            return Ok(Expr::Unary {
                op: UnaryOp::Plus,
                expr: Box::new(self.unary()?),
            });
        }
        if self.eat_punct("~") {
            return Ok(Expr::Unary {
                op: UnaryOp::BitNot,
                expr: Box::new(self.unary()?),
            });
        }
        if self.eat_ident("typeof") {
            return Ok(Expr::Unary {
                op: UnaryOp::Typeof,
                expr: Box::new(self.unary()?),
            });
        }
        if self.is_punct("++") || self.is_punct("--") {
            let increment = self.is_punct("++");
            self.pos += 1;
            return Ok(Expr::Update {
                op: if increment {
                    UpdateOp::Increment
                } else {
                    UpdateOp::Decrement
                },
                expr: Box::new(self.unary()?),
                prefix: true,
            });
        }
        self.postfix()
    }

    pub(super) fn postfix(&mut self) -> Result<Expr, ExprError> {
        let mut expr = self.primary()?;
        loop {
            if self.eat_punct(".") {
                let property = self.expect_ident()?;
                expr = Expr::Member {
                    object: Box::new(expr),
                    property,
                };
            } else if self.eat_punct("[") {
                let index = self.expression()?;
                self.expect_punct("]")?;
                expr = Expr::Index {
                    object: Box::new(expr),
                    index: Box::new(index),
                };
            } else if self.eat_punct("(") {
                let mut args = Vec::new();
                if !self.eat_punct(")") {
                    loop {
                        args.push(self.assignment()?);
                        if self.eat_punct(")") {
                            break;
                        }
                        self.expect_punct(",")?;
                    }
                }
                expr = Expr::Call {
                    callee: Box::new(expr),
                    args,
                };
            } else if self.is_punct("++") || self.is_punct("--") {
                let increment = self.is_punct("++");
                self.pos += 1;
                expr = Expr::Update {
                    op: if increment {
                        UpdateOp::Increment
                    } else {
                        UpdateOp::Decrement
                    },
                    expr: Box::new(expr),
                    prefix: false,
                };
            } else {
                break;
            }
        }
        Ok(expr)
    }

    pub(super) fn primary(&mut self) -> Result<Expr, ExprError> {
        self.enter()?;
        let result = (|| {
            let Some(token) = self.next() else {
                return Err(ExprError::parse("unexpected end of expression", 0));
            };
            match token.kind {
                TokenKind::Number(value) => Ok(Expr::Literal(Value::Number(value))),
                TokenKind::String(value) => Ok(Expr::Literal(Value::String(value))),
                TokenKind::Ident(word) => match word.as_str() {
                    "true" => Ok(Expr::Literal(Value::Bool(true))),
                    "false" => Ok(Expr::Literal(Value::Bool(false))),
                    "null" => Ok(Expr::Literal(Value::Null)),
                    "undefined" => Ok(Expr::Literal(Value::Undefined)),
                    "NaN" => Ok(Expr::Literal(Value::Number(f64::NAN))),
                    "Infinity" => Ok(Expr::Literal(Value::Number(f64::INFINITY))),
                    "this" => Ok(Expr::Identifier("this".to_string())),
                    _ => Ok(Expr::Identifier(word)),
                },
                TokenKind::Punct(punct) => match punct.as_str() {
                    "(" => {
                        let expr = self.expression()?;
                        self.expect_punct(")")?;
                        Ok(expr)
                    }
                    "[" => {
                        let mut items = Vec::new();
                        if !self.eat_punct("]") {
                            loop {
                                if self.is_punct("]") {
                                    self.pos += 1;
                                    break;
                                }
                                items.push(self.assignment()?);
                                if self.eat_punct("]") {
                                    break;
                                }
                                self.expect_punct(",")?;
                            }
                        }
                        Ok(Expr::Array(items))
                    }
                    "{" => {
                        let mut entries = Vec::new();
                        if !self.eat_punct("}") {
                            loop {
                                let key = match self.next() {
                                    Some(Token {
                                        kind: TokenKind::Ident(value) | TokenKind::String(value),
                                        ..
                                    }) => value,
                                    Some(Token {
                                        kind: TokenKind::Number(value),
                                        ..
                                    }) => value.to_string(),
                                    _ => return Err(self.error("expected property name")),
                                };
                                let value = if self.eat_punct(":") {
                                    self.assignment()?
                                } else {
                                    Expr::Identifier(key.clone())
                                };
                                entries.push((key, value));
                                if self.eat_punct("}") {
                                    break;
                                }
                                self.expect_punct(",")?;
                                if self.eat_punct("}") {
                                    break;
                                }
                            }
                        }
                        Ok(Expr::Object(entries))
                    }
                    _ => Err(ExprError::parse(
                        format!("unexpected token `{punct}`"),
                        token.offset,
                    )),
                },
            }
        })();
        self.leave();
        result
    }
}
