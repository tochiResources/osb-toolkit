//! Runtime values for the bounded After Effects expression engine.

use std::collections::BTreeMap;

/// A value produced or consumed by an expression.
#[derive(Debug, Clone, PartialEq, Default)]
pub enum Value {
    #[default]
    Undefined,
    Null,
    Bool(bool),
    Number(f64),
    String(String),
    Array(Vec<Value>),
    Object(BTreeMap<String, Value>),
}

impl Value {
    /// The key used to hide a host wrapper's primitive value.
    pub const BOXED_VALUE: &'static str = "__ae_value";

    pub fn number(value: f64) -> Self {
        Value::Number(value)
    }

    pub fn array(values: impl IntoIterator<Item = Value>) -> Self {
        Value::Array(values.into_iter().collect())
    }

    pub fn vector(values: &[f64]) -> Self {
        Value::Array(values.iter().copied().map(Value::Number).collect())
    }

    pub fn object(entries: impl IntoIterator<Item = (impl Into<String>, Value)>) -> Self {
        Value::Object(
            entries
                .into_iter()
                .map(|(key, value)| (key.into(), value))
                .collect(),
        )
    }

    /// Borrow the string contents, when this is a string.
    pub fn as_str(&self) -> Option<&str> {
        match self {
            Value::String(text) => Some(text),
            _ => None,
        }
    }

    /// Borrow the object map, when this is an object.
    pub fn as_object(&self) -> Option<&BTreeMap<String, Value>> {
        match self {
            Value::Object(map) => Some(map),
            _ => None,
        }
    }

    /// Unwrap a host descriptor carrying a primitive value.
    pub fn unboxed(&self) -> &Value {
        match self {
            Value::Object(map) => match map.get(Self::BOXED_VALUE) {
                Some(inner) => inner.unboxed(),
                None => self,
            },
            other => other,
        }
    }

    /// JS-like truthiness.
    pub fn truthy(&self) -> bool {
        match self.unboxed() {
            Value::Undefined | Value::Null => false,
            Value::Bool(value) => *value,
            Value::Number(value) => *value != 0.0 && !value.is_nan(),
            Value::String(value) => !value.is_empty(),
            Value::Array(_) | Value::Object(_) => true,
        }
    }

    /// Numeric coercion (without array broadcasting).
    pub fn to_number(&self) -> f64 {
        match self.unboxed() {
            Value::Undefined => f64::NAN,
            Value::Null => 0.0,
            Value::Bool(value) => f64::from(u8::from(*value)),
            Value::Number(value) => *value,
            Value::String(text) => text.trim().parse::<f64>().unwrap_or(f64::NAN),
            Value::Array(items) => match items.as_slice() {
                [one] => one.to_number(),
                _ => f64::NAN,
            },
            Value::Object(_) => f64::NAN,
        }
    }

    /// Whether this value is numeric (scalar or numeric array).
    pub fn is_numeric(&self) -> bool {
        match self.unboxed() {
            Value::Number(_) | Value::Bool(_) | Value::Null => true,
            Value::Array(items) => items.iter().all(Value::is_numeric),
            _ => false,
        }
    }

    /// String coercion (JS-like).
    pub fn to_string_value(&self) -> String {
        match self.unboxed() {
            Value::Undefined => "undefined".to_string(),
            Value::Null => "null".to_string(),
            Value::Bool(value) => value.to_string(),
            Value::Number(value) => {
                if value.is_nan() {
                    "NaN".to_string()
                } else if value.is_infinite() {
                    if *value > 0.0 {
                        "Infinity"
                    } else {
                        "-Infinity"
                    }
                    .to_string()
                } else if *value == value.trunc() && value.abs() < 1e15 {
                    format!("{value:.0}")
                } else {
                    format!("{value}")
                }
            }
            Value::String(text) => text.clone(),
            Value::Array(items) => items
                .iter()
                .map(Value::to_string_value)
                .collect::<Vec<_>>()
                .join(","),
            Value::Object(_) => "[object Object]".to_string(),
        }
    }

    /// Treat a value as a vector of numbers (numbers broadcast to one item).
    pub fn as_numeric_array(&self) -> Option<Vec<f64>> {
        match self.unboxed() {
            Value::Array(items) => items
                .iter()
                .map(|item| {
                    let value = item.to_number();
                    (!value.is_nan() || matches!(item.unboxed(), Value::Number(v) if v.is_nan()))
                        .then_some(value)
                })
                .collect(),
            other if other.is_numeric() => Some(vec![other.to_number()]),
            _ => None,
        }
    }

    /// Treat a value as a Vec2 when it has at least two components.
    pub fn as_vec2(&self) -> Option<[f64; 2]> {
        let values = self.as_numeric_array()?;
        Some([*values.first()?, *values.get(1).unwrap_or(&0.0)])
    }

    /// Canonical cache key used by [`super::host::MemoHost`].
    pub fn cache_key(&self) -> String {
        match self {
            Value::Undefined => "u".to_string(),
            Value::Null => "n".to_string(),
            Value::Bool(value) => format!("b{value}"),
            Value::Number(value) => format!("d{:016x}", value.to_bits()),
            Value::String(text) => format!("s{}:{text}", text.len()),
            Value::Array(items) => {
                let inner: Vec<String> = items.iter().map(Value::cache_key).collect();
                format!("a[{}]", inner.join(","))
            }
            Value::Object(map) => {
                let inner: Vec<String> = map
                    .iter()
                    .map(|(key, value)| format!("{key}={}", value.cache_key()))
                    .collect();
                format!("o{{{}}}", inner.join(","))
            }
        }
    }

    /// Take the value stored under a hidden box key, if any.
    pub fn boxed(self, value: Value) -> Self {
        let mut map = BTreeMap::new();
        map.insert(Self::BOXED_VALUE.to_string(), value);
        map.extend(match self {
            Value::Object(map) => map,
            _ => BTreeMap::new(),
        });
        Value::Object(map)
    }
}

/// Element-wise array math with scalar broadcasting; missing tail slots are 0.
pub fn array_binary(left: &Value, right: &Value, op: impl Fn(f64, f64) -> f64) -> Value {
    let left_items = match left.unboxed() {
        Value::Array(items) => items.clone(),
        other => vec![other.clone()],
    };
    let right_items = match right.unboxed() {
        Value::Array(items) => items.clone(),
        other => vec![other.clone()],
    };
    let len = left_items.len().max(right_items.len());
    let out = (0..len)
        .map(|index| {
            let a = left_items
                .get(index)
                .or_else(|| left_items.last())
                .map_or(0.0, Value::to_number);
            let b = right_items
                .get(index)
                .or_else(|| right_items.last())
                .map_or(0.0, Value::to_number);
            Value::Number(op(a, b))
        })
        .collect();
    Value::Array(out)
}

/// Apply a unary numeric operation to a scalar or array.
pub fn array_unary(value: &Value, op: impl Fn(f64) -> f64) -> Value {
    fn inner(value: &Value, op: &dyn Fn(f64) -> f64) -> Value {
        match value.unboxed() {
            Value::Array(items) => Value::Array(items.iter().map(|item| inner(item, op)).collect()),
            other => Value::Number(op(other.to_number())),
        }
    }
    inner(value, &op)
}
