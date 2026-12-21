//! String, array and number method built-ins.

use super::builtins::{arg, number_arg, string_arg};
use super::interpreter::Interpreter;
use super::value::Value;
use super::ExprResult;

pub(super) fn call_method(
    interp: &mut Interpreter,
    receiver: &Value,
    method: &str,
    args: &[Value],
) -> ExprResult<Option<Value>> {
    let unboxed = receiver.unboxed();
    if method == "toString" {
        return Ok(Some(Value::String(receiver.to_string_value())));
    }
    if method == "valueOf" {
        return Ok(Some(receiver.clone()));
    }
    match unboxed {
        Value::Array(items) => {
            let result = match method {
                "join" => {
                    let separator = if args.is_empty() {
                        ",".to_string()
                    } else {
                        string_arg(args, 0)
                    };
                    Value::String(
                        items
                            .iter()
                            .map(Value::to_string_value)
                            .collect::<Vec<_>>()
                            .join(&separator),
                    )
                }
                "slice" => {
                    let len = items.len() as i64;
                    let start = normalize_index(number_arg(args, 0, 0.0) as i64, len);
                    let end = normalize_index(number_arg(args, 1, len as f64) as i64, len);
                    Value::Array(items[start.min(end) as usize..end.max(start) as usize].to_vec())
                }
                "concat" => {
                    let mut out = items.clone();
                    for arg in args {
                        match arg.unboxed() {
                            Value::Array(other) => out.extend(other.clone()),
                            other => out.push(other.clone()),
                        }
                    }
                    Value::Array(out)
                }
                "indexOf" => {
                    let needle = arg(args, 0);
                    let start = number_arg(args, 1, 0.0).max(0.0) as usize;
                    Value::Number(
                        items
                            .iter()
                            .enumerate()
                            .skip(start)
                            .find(|(_, item)| **item == needle)
                            .map_or(-1.0, |(index, _)| index as f64),
                    )
                }
                "includes" => {
                    let needle = arg(args, 0);
                    Value::Bool(items.iter().any(|item| item == &needle))
                }
                "reverse" => Value::Array(items.iter().rev().cloned().collect()),
                "push" => Value::Number((items.len() + args.len()) as f64),
                "pop" => items.last().cloned().unwrap_or(Value::Undefined),
                "shift" => items.first().cloned().unwrap_or(Value::Undefined),
                "unshift" => Value::Number((items.len() + args.len()) as f64),
                _ => return Ok(None),
            };
            Ok(Some(result))
        }
        Value::String(text) => {
            let result = match method {
                "charAt" => Value::String(
                    text.chars()
                        .nth(number_arg(args, 0, 0.0).max(0.0) as usize)
                        .map(|ch| ch.to_string())
                        .unwrap_or_default(),
                ),
                "charCodeAt" => Value::Number(
                    text.chars()
                        .nth(number_arg(args, 0, 0.0).max(0.0) as usize)
                        .map_or(f64::NAN, |ch| ch as u32 as f64),
                ),
                "indexOf" => Value::Number(
                    text.find(&string_arg(args, 0))
                        .map_or(-1.0, |byte| text[..byte].chars().count() as f64),
                ),
                "lastIndexOf" => Value::Number(
                    text.rfind(&string_arg(args, 0))
                        .map_or(-1.0, |byte| text[..byte].chars().count() as f64),
                ),
                "slice" | "substring" | "substr" => {
                    let chars: Vec<char> = text.chars().collect();
                    let len = chars.len() as i64;
                    let start = normalize_index(number_arg(args, 0, 0.0) as i64, len);
                    let end = if method == "substr" {
                        (start + number_arg(args, 1, len as f64) as i64).clamp(0, len)
                    } else {
                        normalize_index(number_arg(args, 1, len as f64) as i64, len)
                    };
                    let (from, to) = if start <= end {
                        (start as usize, end as usize)
                    } else if method == "substring" {
                        (end as usize, start as usize)
                    } else {
                        (start as usize, start as usize)
                    };
                    Value::String(
                        chars[from.min(chars.len())..to.min(chars.len())]
                            .iter()
                            .collect(),
                    )
                }
                "toLowerCase" => Value::String(text.to_lowercase()),
                "toUpperCase" => Value::String(text.to_uppercase()),
                "trim" => Value::String(text.trim().to_string()),
                "split" => {
                    let separator = string_arg(args, 0);
                    if separator.is_empty() {
                        Value::Array(
                            text.chars()
                                .map(|ch| Value::String(ch.to_string()))
                                .collect(),
                        )
                    } else {
                        Value::Array(
                            text.split(&separator)
                                .map(|part| Value::String(part.to_string()))
                                .collect(),
                        )
                    }
                }
                "replace" => {
                    Value::String(text.replacen(&string_arg(args, 0), &string_arg(args, 1), 1))
                }
                "includes" => Value::Bool(text.contains(&string_arg(args, 0))),
                "startsWith" => Value::Bool(text.starts_with(&string_arg(args, 0))),
                "endsWith" => Value::Bool(text.ends_with(&string_arg(args, 0))),
                "concat" => Value::String(format!("{text}{}", string_arg(args, 0))),
                _ => return Ok(None),
            };
            Ok(Some(result))
        }
        Value::Number(number) => {
            let result = match method {
                "toFixed" => {
                    let digits = number_arg(args, 0, 0.0).clamp(0.0, 20.0) as usize;
                    Value::String(format!("{number:.digits$}"))
                }
                "toPrecision" => {
                    let digits = number_arg(args, 0, 1.0).clamp(1.0, 21.0) as usize;
                    Value::String(format!("{number:.digits$}"))
                }
                _ => return Ok(None),
            };
            Ok(Some(result))
        }
        _ => {
            let _ = interp;
            Ok(None)
        }
    }
}

fn normalize_index(index: i64, len: i64) -> i64 {
    if index < 0 {
        (len + index).clamp(0, len)
    } else {
        index.clamp(0, len)
    }
}
