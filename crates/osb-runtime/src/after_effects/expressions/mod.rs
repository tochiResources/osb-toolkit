//! Bounded pure-Rust After Effects expression engine.
//!
//! The engine implements a deliberately small ExtendScript/JavaScript subset
//! (numbers, booleans, strings, arrays with array-maths semantics, objects,
//! limited functions, conditionals and loops) with deterministic budgets and
//! no external JavaScript runtime, `eval`, `Proxy` or `Reflect`. Host queries
//! cross an [`ExprHost`] boundary; [`MemoHost`] caches repeated queries.
//!
//! Behaviour and architecture are informed by EffectCraft's expression query
//! model (MIT OR Apache-2.0; see `THIRD_PARTY_NOTICES.md`); this implementation
//! is native and independent.

use std::fmt;

mod builtins;
mod builtins_global;
mod builtins_methods;
pub mod host;
mod interpreter;
mod interpreter_expr;
mod lexer;
mod parser;
mod parser_expr;
pub mod project_host;
mod project_host_calls;
mod project_host_descriptors;
mod project_host_ops;
pub mod random;
pub mod sample;
mod value;

#[cfg(test)]
mod tests;
#[cfg(test)]
mod tests_host;

pub use host::{ExprHost, ExprQuery, MemoHost};
pub use parser::{parse as parse_program, Program};
pub use project_host::ExprSession;
pub use project_host_ops::AeHost;
pub use sample::{
    bake_ae_expressions, sample_channel_keyframes, ExpressionErrorPolicy, ExpressionOptions,
};
pub use value::Value;

/// A bounded expression error.
#[derive(Debug, Clone, PartialEq, Eq)]
pub enum ExprError {
    /// Lexing or parsing failed.
    Parse { offset: usize, message: String },
    /// A runtime error (bad call, invalid operation, ...).
    Runtime(String),
    /// An identifier or property could not be resolved.
    UnknownIdentifier(String),
    /// A type error.
    Type(String),
    /// A feature outside the supported subset.
    Unsupported(String),
    /// A budget (fuel, steps, wall time) was exceeded.
    Budget(String),
    /// Expression nesting exceeded the configured depth.
    DepthExceeded,
    /// A loop exceeded the iteration cap.
    LoopLimit,
    /// Function/expression call nesting exceeded the stack guard.
    CallDepth,
    /// A property expression depended on itself.
    Cycle(String),
}

impl ExprError {
    pub fn parse(message: impl Into<String>, offset: usize) -> Self {
        ExprError::Parse {
            offset,
            message: message.into(),
        }
    }

    pub fn runtime(message: impl Into<String>) -> Self {
        ExprError::Runtime(message.into())
    }

    pub fn kind(&self) -> &'static str {
        match self {
            ExprError::Parse { .. } => "parse",
            ExprError::Runtime(_) => "runtime",
            ExprError::UnknownIdentifier(_) => "unknown-identifier",
            ExprError::Type(_) => "type",
            ExprError::Unsupported(_) => "unsupported",
            ExprError::Budget(_) => "budget",
            ExprError::DepthExceeded => "depth",
            ExprError::LoopLimit => "loop-limit",
            ExprError::CallDepth => "call-depth",
            ExprError::Cycle(_) => "cycle",
        }
    }
}

impl fmt::Display for ExprError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            ExprError::Parse { offset, message } => {
                write!(formatter, "expression parse error at {offset}: {message}")
            }
            ExprError::Runtime(message) => write!(formatter, "expression runtime error: {message}"),
            ExprError::UnknownIdentifier(name) => {
                write!(formatter, "unknown identifier `{name}`")
            }
            ExprError::Type(message) => write!(formatter, "expression type error: {message}"),
            ExprError::Unsupported(message) => {
                write!(formatter, "unsupported expression feature: {message}")
            }
            ExprError::Budget(message) => {
                write!(formatter, "expression budget exceeded: {message}")
            }
            ExprError::DepthExceeded => write!(formatter, "expression nesting is too deep"),
            ExprError::LoopLimit => write!(formatter, "expression loop iteration limit exceeded"),
            ExprError::CallDepth => write!(formatter, "expression call stack limit exceeded"),
            ExprError::Cycle(property) => {
                write!(formatter, "expression cycle detected at `{property}`")
            }
        }
    }
}

impl std::error::Error for ExprError {}

pub type ExprResult<T> = Result<T, ExprError>;

/// Execution budgets for an expression evaluation.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct ExprLimits {
    /// Maximum expression AST nesting (handoff default 16).
    pub max_depth: usize,
    /// Maximum evaluated expression nodes/statements (fuel).
    pub max_fuel: u64,
    /// Maximum iterations of a single loop.
    pub max_loop_iterations: u64,
    /// Maximum nested user function calls (stack guard).
    pub max_call_depth: usize,
    /// Optional wall-clock budget in milliseconds.
    pub wall_time_ms: Option<u64>,
}

impl Default for ExprLimits {
    fn default() -> Self {
        ExprLimits {
            max_depth: 16,
            max_fuel: 200_000,
            max_loop_iterations: 10_000,
            max_call_depth: 32,
            wall_time_ms: Some(250),
        }
    }
}

/// The context a property expression evaluates in.
#[derive(Debug, Clone, PartialEq)]
pub struct ExprContext {
    /// The current composition time in seconds.
    pub time_seconds: f64,
    /// The current layer name.
    pub layer: String,
    /// The current composition name.
    pub comp: String,
    /// The current property name (channel or effect parameter).
    pub property: String,
    /// The current property axis (`""`, `x`, `y`, `z`).
    pub axis: String,
    /// The pre-expression value at this time.
    pub value: Value,
    /// Deterministic seed for `wiggle`/noise helpers.
    pub seed: u64,
}

impl Default for ExprContext {
    fn default() -> Self {
        ExprContext {
            time_seconds: 0.0,
            layer: String::new(),
            comp: String::new(),
            property: String::new(),
            axis: String::new(),
            value: Value::Undefined,
            seed: 0,
        }
    }
}

/// Parse and evaluate one expression source against a host.
pub fn evaluate<H: ExprHost>(
    source: &str,
    context: &ExprContext,
    host: &mut H,
    limits: &ExprLimits,
) -> ExprResult<Value> {
    let program = parser::parse(source)?;
    evaluate_program(&program, context, host, limits)
}

/// Evaluate a parsed program.
pub fn evaluate_program(
    program: &Program,
    context: &ExprContext,
    host: &mut dyn ExprHost,
    limits: &ExprLimits,
) -> ExprResult<Value> {
    interpreter::evaluate(program, context, host, limits)
}

/// Cache one parsed expression program by source text.
pub fn parse_cached<'a>(
    cache: &'a mut std::collections::HashMap<String, Program>,
    source: &str,
) -> ExprResult<&'a Program> {
    if !cache.contains_key(source) {
        let program = parser::parse(source)?;
        cache.insert(source.to_string(), program);
    }
    Ok(cache.get(source).expect("inserted above"))
}

struct TextSelectorHost {
    text_index: f64,
    text_total: f64,
    selector_value: f64,
}

impl ExprHost for TextSelectorHost {
    fn global(&mut self, name: &str, _ctx: &ExprContext) -> ExprResult<Option<Value>> {
        Ok(match name {
            "textIndex" => Some(Value::Number(self.text_index)),
            "textTotal" => Some(Value::Number(self.text_total)),
            "selectorValue" => Some(Value::Number(self.selector_value)),
            _ => None,
        })
    }
}

/// Evaluate an After Effects expression-selector source for one character.
/// `textIndex` is 1-based (as in After Effects), `textTotal` is the character
/// count and `selectorValue` is the pre-expression selector weight.
#[allow(clippy::too_many_arguments)]
pub fn evaluate_selector_expression(
    source: &str,
    time_seconds: f64,
    layer: &str,
    comp: &str,
    text_index: usize,
    text_total: usize,
    selector_value: f64,
    limits: &ExprLimits,
) -> ExprResult<f64> {
    let mut host = TextSelectorHost {
        text_index: text_index as f64,
        text_total: text_total as f64,
        selector_value,
    };
    let context = ExprContext {
        time_seconds,
        layer: layer.to_string(),
        comp: comp.to_string(),
        property: "selector".to_string(),
        axis: String::new(),
        value: Value::Number(selector_value),
        seed: text_index as u64,
    };
    let value = evaluate(source, &context, &mut host, limits)?;
    let number = value.to_number();
    if number.is_finite() {
        Ok(number)
    } else {
        Err(ExprError::Type(
            "text selector expression did not evaluate to a finite number".to_string(),
        ))
    }
}
