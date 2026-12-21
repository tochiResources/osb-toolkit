//! Host boundary and memoized query wrapper for expressions.

use std::collections::HashMap;

use super::value::Value;
use super::{ExprContext, ExprLimits, ExprResult};

/// The host queries an After Effects composition/layer/project can answer.
#[derive(Debug, Clone, PartialEq)]
pub enum ExprQuery {
    Comp {
        name: Option<String>,
    },
    Layer {
        comp: Option<String>,
        selector: Value,
    },
    Property {
        layer: Option<String>,
        property: String,
        time_seconds: Option<f64>,
        pre_expression: bool,
    },
    Transform {
        layer: Option<String>,
        time_seconds: Option<f64>,
        pre_expression: bool,
    },
    Rect {
        layer: Option<String>,
        time_seconds: Option<f64>,
    },
    Markers {
        layer: Option<String>,
    },
    Footage {
        selector: Value,
    },
    Data {
        path: String,
    },
    Project,
    Source,
}

/// The boundary between the expression engine and a project/runtime.
///
/// Hosts answer member accesses and calls; `MemoHost` wraps any host with a
/// query cache and hit/miss counters. `pre_value` evaluates expression-free
/// keyed values, recursively evaluating an explicit property expression while
/// tracking [`ExprLimits`] and cycle diagnostics.
pub trait ExprHost {
    /// Answer a structured host query directly, when supported.
    fn query(&mut self, _query: ExprQuery, _ctx: &ExprContext) -> Option<Value> {
        None
    }

    /// Resolve a global identifier.
    fn global(&mut self, _name: &str, _ctx: &ExprContext) -> ExprResult<Option<Value>> {
        Ok(None)
    }

    /// Read a property from a host descriptor/object.
    fn member(
        &mut self,
        _receiver: &Value,
        _property: &str,
        _ctx: &ExprContext,
    ) -> ExprResult<Option<Value>> {
        Ok(None)
    }

    /// Invoke a method on a host descriptor/object.
    fn call_method(
        &mut self,
        _receiver: &Value,
        _method: &str,
        _args: &[Value],
        _ctx: &ExprContext,
    ) -> ExprResult<Option<Value>> {
        Ok(None)
    }

    /// Invoke a global host function such as `comp(...)` or `footage(...)`.
    fn call_global(
        &mut self,
        _name: &str,
        _args: &[Value],
        _ctx: &ExprContext,
    ) -> ExprResult<Option<Value>> {
        Ok(None)
    }

    /// The keyed (pre-expression) value of a property at a time in seconds.
    fn pre_value(
        &mut self,
        _property: &str,
        _time_seconds: f64,
        _ctx: &ExprContext,
    ) -> Option<Value> {
        None
    }

    /// A looped keyed value (`cycle`, `pingpong`, `offset`) for `loopOut`/`loopIn`.
    fn loop_value(
        &mut self,
        _kind: &str,
        _num_keyframes: usize,
        _time_seconds: f64,
        _ctx: &ExprContext,
    ) -> Option<Value> {
        None
    }

    /// Limits used when the host recursively evaluates other expressions.
    fn limits(&self) -> ExprLimits {
        ExprLimits::default()
    }
}

/// A host wrapper that caches successful query/member/call results.
///
/// The cache key includes the context time/layer/property/value/seed so a
/// host reused across sample times never returns stale values.
#[derive(Debug)]
pub struct MemoHost<H> {
    inner: H,
    cache: HashMap<String, Option<Value>>,
    hits: usize,
    misses: usize,
}

impl<H> MemoHost<H> {
    pub fn new(inner: H) -> Self {
        MemoHost {
            inner,
            cache: HashMap::new(),
            hits: 0,
            misses: 0,
        }
    }

    pub fn inner(&self) -> &H {
        &self.inner
    }

    pub fn inner_mut(&mut self) -> &mut H {
        &mut self.inner
    }

    pub fn into_inner(self) -> H {
        self.inner
    }

    pub fn hits(&self) -> usize {
        self.hits
    }

    pub fn misses(&self) -> usize {
        self.misses
    }

    pub fn len(&self) -> usize {
        self.cache.len()
    }

    pub fn is_empty(&self) -> bool {
        self.cache.is_empty()
    }

    pub fn clear(&mut self) {
        self.cache.clear();
    }
}

fn context_key(ctx: &ExprContext) -> String {
    format!(
        "{}|{}|{}|{}|{:x}|{:x}|{}",
        ctx.comp,
        ctx.layer,
        ctx.property,
        ctx.axis,
        ctx.time_seconds.to_bits(),
        ctx.seed,
        ctx.value.cache_key(),
    )
}

fn args_key(args: &[Value]) -> String {
    args.iter()
        .map(Value::cache_key)
        .collect::<Vec<_>>()
        .join("\u{1f}")
}

impl<H: ExprHost> ExprHost for MemoHost<H> {
    fn query(&mut self, query: ExprQuery, ctx: &ExprContext) -> Option<Value> {
        let key = format!("q|{:?}|{}", query, context_key(ctx));
        if let Some(value) = self.cache.get(&key) {
            self.hits += 1;
            return value.clone();
        }
        self.misses += 1;
        let value = self.inner.query(query, ctx);
        self.cache.insert(key, value.clone());
        value
    }

    fn global(&mut self, name: &str, ctx: &ExprContext) -> ExprResult<Option<Value>> {
        let key = format!("g|{name}|{}", context_key(ctx));
        if let Some(value) = self.cache.get(&key) {
            self.hits += 1;
            return Ok(value.clone());
        }
        self.misses += 1;
        let value = self.inner.global(name, ctx)?;
        self.cache.insert(key, value.clone());
        Ok(value)
    }

    fn member(
        &mut self,
        receiver: &Value,
        property: &str,
        ctx: &ExprContext,
    ) -> ExprResult<Option<Value>> {
        let key = format!("m|{}|{property}|{}", receiver.cache_key(), context_key(ctx));
        if let Some(value) = self.cache.get(&key) {
            self.hits += 1;
            return Ok(value.clone());
        }
        self.misses += 1;
        let value = self.inner.member(receiver, property, ctx)?;
        self.cache.insert(key, value.clone());
        Ok(value)
    }

    fn call_method(
        &mut self,
        receiver: &Value,
        method: &str,
        args: &[Value],
        ctx: &ExprContext,
    ) -> ExprResult<Option<Value>> {
        let key = format!(
            "c|{}|{method}|{}|{}",
            receiver.cache_key(),
            args_key(args),
            context_key(ctx)
        );
        if let Some(value) = self.cache.get(&key) {
            self.hits += 1;
            return Ok(value.clone());
        }
        self.misses += 1;
        let value = self.inner.call_method(receiver, method, args, ctx)?;
        self.cache.insert(key, value.clone());
        Ok(value)
    }

    fn call_global(
        &mut self,
        name: &str,
        args: &[Value],
        ctx: &ExprContext,
    ) -> ExprResult<Option<Value>> {
        let key = format!("G|{name}|{}|{}", args_key(args), context_key(ctx));
        if let Some(value) = self.cache.get(&key) {
            self.hits += 1;
            return Ok(value.clone());
        }
        self.misses += 1;
        let value = self.inner.call_global(name, args, ctx)?;
        self.cache.insert(key, value.clone());
        Ok(value)
    }

    fn pre_value(&mut self, property: &str, time_seconds: f64, ctx: &ExprContext) -> Option<Value> {
        let key = format!(
            "p|{property}|{:x}|{}",
            time_seconds.to_bits(),
            context_key(ctx)
        );
        if let Some(value) = self.cache.get(&key) {
            self.hits += 1;
            return value.clone();
        }
        self.misses += 1;
        let value = self.inner.pre_value(property, time_seconds, ctx);
        self.cache.insert(key, value.clone());
        value
    }

    fn loop_value(
        &mut self,
        kind: &str,
        num_keyframes: usize,
        time_seconds: f64,
        ctx: &ExprContext,
    ) -> Option<Value> {
        let key = format!(
            "l|{kind}|{num_keyframes}|{:x}|{}",
            time_seconds.to_bits(),
            context_key(ctx)
        );
        if let Some(value) = self.cache.get(&key) {
            self.hits += 1;
            return value.clone();
        }
        self.misses += 1;
        let value = self
            .inner
            .loop_value(kind, num_keyframes, time_seconds, ctx);
        self.cache.insert(key, value.clone());
        value
    }

    fn limits(&self) -> ExprLimits {
        self.inner.limits()
    }
}
