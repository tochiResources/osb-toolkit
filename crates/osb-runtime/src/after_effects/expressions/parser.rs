//! Recursive-descent parser for the bounded ExtendScript expression subset.

use super::lexer::{tokenize, Token, TokenKind};
use super::value::Value;
use super::ExprError;

#[derive(Debug, Clone, PartialEq)]
pub enum UnaryOp {
    Negate,
    Plus,
    Not,
    BitNot,
    Typeof,
}

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum UpdateOp {
    Increment,
    Decrement,
}

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum BinaryOp {
    Add,
    Sub,
    Mul,
    Div,
    Mod,
    Pow,
    Eq,
    Ne,
    StrictEq,
    StrictNe,
    Lt,
    Le,
    Gt,
    Ge,
    BitAnd,
    BitOr,
    BitXor,
    Shl,
    Shr,
    UShr,
}

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum LogicalOp {
    And,
    Or,
    Nullish,
}

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum AssignOp {
    Assign,
    Add,
    Sub,
    Mul,
    Div,
    Mod,
}

#[derive(Debug, Clone, PartialEq)]
pub enum Expr {
    Literal(Value),
    Identifier(String),
    Array(Vec<Expr>),
    Object(Vec<(String, Expr)>),
    Member {
        object: Box<Expr>,
        property: String,
    },
    Index {
        object: Box<Expr>,
        index: Box<Expr>,
    },
    Call {
        callee: Box<Expr>,
        args: Vec<Expr>,
    },
    Unary {
        op: UnaryOp,
        expr: Box<Expr>,
    },
    Update {
        op: UpdateOp,
        expr: Box<Expr>,
        prefix: bool,
    },
    Binary {
        op: BinaryOp,
        left: Box<Expr>,
        right: Box<Expr>,
    },
    Logical {
        op: LogicalOp,
        left: Box<Expr>,
        right: Box<Expr>,
    },
    Assign {
        op: AssignOp,
        target: Box<Expr>,
        value: Box<Expr>,
    },
    Conditional {
        test: Box<Expr>,
        consequent: Box<Expr>,
        alternate: Box<Expr>,
    },
}

#[derive(Debug, Clone, PartialEq)]
pub enum Stmt {
    Empty,
    Expr(Expr),
    Block(Vec<Stmt>),
    Var(Vec<(String, Option<Expr>)>),
    If {
        test: Expr,
        consequent: Box<Stmt>,
        alternate: Option<Box<Stmt>>,
    },
    While {
        test: Expr,
        body: Box<Stmt>,
    },
    DoWhile {
        body: Box<Stmt>,
        test: Expr,
    },
    For {
        init: Option<Box<Stmt>>,
        test: Option<Expr>,
        update: Option<Expr>,
        body: Box<Stmt>,
    },
    ForIn {
        name: String,
        object: Expr,
        body: Box<Stmt>,
    },
    Return(Option<Expr>),
    Break,
    Continue,
    Function {
        name: String,
        params: Vec<String>,
        body: Vec<Stmt>,
    },
}

#[derive(Debug, Clone, PartialEq)]
pub struct Program {
    pub statements: Vec<Stmt>,
}

pub fn parse(source: &str) -> Result<Program, ExprError> {
    let tokens = tokenize(source)?;
    let mut parser = Parser {
        tokens,
        pos: 0,
        depth: 0,
    };
    let statements = parser.statements_until(None)?;
    if parser.pos < parser.tokens.len() {
        return Err(parser.error("unexpected token"));
    }
    Ok(Program { statements })
}

pub(super) struct Parser {
    pub(super) tokens: Vec<Token>,
    pub(super) pos: usize,
    pub(super) depth: usize,
}

impl Parser {
    const MAX_PARSE_DEPTH: usize = 64;

    pub(super) fn error(&self, message: impl Into<String>) -> ExprError {
        let offset = self
            .tokens
            .get(self.pos)
            .or_else(|| self.tokens.last())
            .map_or(0, |token| token.offset);
        ExprError::parse(message, offset)
    }

    pub(super) fn peek(&self) -> Option<&Token> {
        self.tokens.get(self.pos)
    }

    pub(super) fn peek_kind(&self) -> Option<&TokenKind> {
        self.peek().map(|token| &token.kind)
    }

    pub(super) fn next(&mut self) -> Option<Token> {
        let token = self.tokens.get(self.pos).cloned();
        if token.is_some() {
            self.pos += 1;
        }
        token
    }

    pub(super) fn is_punct(&self, punct: &str) -> bool {
        matches!(self.peek_kind(), Some(TokenKind::Punct(value)) if value == punct)
    }

    pub(super) fn eat_punct(&mut self, punct: &str) -> bool {
        if self.is_punct(punct) {
            self.pos += 1;
            true
        } else {
            false
        }
    }

    pub(super) fn expect_punct(&mut self, punct: &str) -> Result<(), ExprError> {
        if self.eat_punct(punct) {
            Ok(())
        } else {
            Err(self.error(format!("expected `{punct}`")))
        }
    }

    pub(super) fn is_ident(&self, word: &str) -> bool {
        matches!(self.peek_kind(), Some(TokenKind::Ident(value)) if value == word)
    }

    pub(super) fn eat_ident(&mut self, word: &str) -> bool {
        if self.is_ident(word) {
            self.pos += 1;
            true
        } else {
            false
        }
    }

    pub(super) fn expect_ident(&mut self) -> Result<String, ExprError> {
        match self.next() {
            Some(Token {
                kind: TokenKind::Ident(value),
                ..
            }) => Ok(value),
            _ => {
                self.pos = self.pos.saturating_sub(1);
                Err(self.error("expected identifier"))
            }
        }
    }

    pub(super) fn enter(&mut self) -> Result<(), ExprError> {
        self.depth += 1;
        if self.depth > Self::MAX_PARSE_DEPTH {
            return Err(ExprError::parse("expression nesting is too deep", 0));
        }
        Ok(())
    }

    pub(super) fn leave(&mut self) {
        self.depth = self.depth.saturating_sub(1);
    }

    pub(super) fn statements_until(
        &mut self,
        closing: Option<&str>,
    ) -> Result<Vec<Stmt>, ExprError> {
        let mut out = Vec::new();
        while let Some(token) = self.peek() {
            if let Some(closing) = closing {
                if matches!(&token.kind, TokenKind::Punct(value) if value == closing) {
                    break;
                }
            }
            if matches!(&token.kind, TokenKind::Punct(value) if value == "}") {
                break;
            }
            out.push(self.statement()?);
        }
        Ok(out)
    }

    pub(super) fn statement(&mut self) -> Result<Stmt, ExprError> {
        let Some(token) = self.peek().cloned() else {
            return Ok(Stmt::Empty);
        };
        if self.eat_punct(";") {
            return Ok(Stmt::Empty);
        }
        if self.eat_punct("{") {
            let body = self.statements_until(Some("}"))?;
            self.expect_punct("}")?;
            return Ok(Stmt::Block(body));
        }
        if let TokenKind::Ident(word) = &token.kind {
            match word.as_str() {
                "var" | "let" | "const" => {
                    self.pos += 1;
                    let decls = self.var_declarations()?;
                    self.eat_punct(";");
                    return Ok(Stmt::Var(decls));
                }
                "if" => {
                    self.pos += 1;
                    self.expect_punct("(")?;
                    let test = self.expression()?;
                    self.expect_punct(")")?;
                    let consequent = Box::new(self.statement()?);
                    let alternate = if self.eat_ident("else") {
                        Some(Box::new(self.statement()?))
                    } else {
                        None
                    };
                    return Ok(Stmt::If {
                        test,
                        consequent,
                        alternate,
                    });
                }
                "while" => {
                    self.pos += 1;
                    self.expect_punct("(")?;
                    let test = self.expression()?;
                    self.expect_punct(")")?;
                    let body = Box::new(self.statement()?);
                    return Ok(Stmt::While { test, body });
                }
                "do" => {
                    self.pos += 1;
                    let body = Box::new(self.statement()?);
                    if !self.eat_ident("while") {
                        return Err(self.error("expected `while` after do body"));
                    }
                    self.expect_punct("(")?;
                    let test = self.expression()?;
                    self.expect_punct(")")?;
                    self.eat_punct(";");
                    return Ok(Stmt::DoWhile { body, test });
                }
                "for" => return self.for_statement(),
                "return" => {
                    self.pos += 1;
                    let value = if self.is_punct(";") || self.is_punct("}") {
                        None
                    } else {
                        Some(self.expression()?)
                    };
                    self.eat_punct(";");
                    return Ok(Stmt::Return(value));
                }
                "break" => {
                    self.pos += 1;
                    self.eat_punct(";");
                    return Ok(Stmt::Break);
                }
                "continue" => {
                    self.pos += 1;
                    self.eat_punct(";");
                    return Ok(Stmt::Continue);
                }
                "function" => {
                    self.pos += 1;
                    let name = self.expect_ident()?;
                    self.expect_punct("(")?;
                    let mut params = Vec::new();
                    if !self.eat_punct(")") {
                        loop {
                            params.push(self.expect_ident()?);
                            if self.eat_punct(")") {
                                break;
                            }
                            self.expect_punct(",")?;
                        }
                    }
                    self.expect_punct("{")?;
                    let body = self.statements_until(Some("}"))?;
                    self.expect_punct("}")?;
                    return Ok(Stmt::Function { name, params, body });
                }
                _ => {}
            }
        }
        let expr = self.expression()?;
        self.eat_punct(";");
        Ok(Stmt::Expr(expr))
    }

    pub(super) fn var_declarations(&mut self) -> Result<Vec<(String, Option<Expr>)>, ExprError> {
        let mut out = Vec::new();
        loop {
            let name = self.expect_ident()?;
            let value = if self.eat_punct("=") {
                Some(self.assignment()?)
            } else {
                None
            };
            out.push((name, value));
            if !self.eat_punct(",") {
                break;
            }
        }
        Ok(out)
    }

    pub(super) fn for_statement(&mut self) -> Result<Stmt, ExprError> {
        self.pos += 1;
        self.expect_punct("(")?;
        let init = if self.eat_punct(";") {
            None
        } else if self.eat_ident("var") || self.eat_ident("let") || self.eat_ident("const") {
            let name = self.expect_ident()?;
            if self.eat_ident("in") {
                let object = self.expression()?;
                self.expect_punct(")")?;
                let body = Box::new(self.statement()?);
                return Ok(Stmt::ForIn { name, object, body });
            }
            let value = if self.eat_punct("=") {
                Some(self.assignment()?)
            } else {
                None
            };
            let mut decls = vec![(name, value)];
            while self.eat_punct(",") {
                let name = self.expect_ident()?;
                let value = if self.eat_punct("=") {
                    Some(self.assignment()?)
                } else {
                    None
                };
                decls.push((name, value));
            }
            self.expect_punct(";")?;
            Some(Box::new(Stmt::Var(decls)))
        } else {
            let expr = self.expression()?;
            self.expect_punct(";")?;
            Some(Box::new(Stmt::Expr(expr)))
        };
        let test = if self.is_punct(";") {
            None
        } else {
            Some(self.expression()?)
        };
        self.expect_punct(";")?;
        let update = if self.is_punct(")") {
            None
        } else {
            Some(self.expression()?)
        };
        self.expect_punct(")")?;
        let body = Box::new(self.statement()?);
        Ok(Stmt::For {
            init,
            test,
            update,
            body,
        })
    }
}
