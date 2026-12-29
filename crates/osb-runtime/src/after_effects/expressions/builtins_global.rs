//! Global function built-ins (AE helpers, random, loops, paths).

use super::builtins::*;
use super::interpreter::Interpreter;
use super::random::{mix_seed, value_noise_1d, value_noise_2d, value_noise_3d, SplitMix64};
use super::value::Value;
use super::{ExprError, ExprResult};

pub(super) fn call_global(
    interp: &mut Interpreter,
    name: &str,
    args: &[Value],
) -> ExprResult<Option<Value>> {
    let number = || number_arg(args, 0, 0.0);
    let result = match name {
        "Math" | "Number" => Value::Number(number()),
        "String" => Value::String(string_arg(args, 0)),
        "Boolean" => Value::Bool(arg(args, 0).truthy()),
        "isNaN" => Value::Bool(number().is_nan()),
        "isFinite" => Value::Bool(number().is_finite()),
        "parseFloat" => Value::Number(parse_float(&string_arg(args, 0))),
        "parseInt" => {
            let text = string_arg(args, 0);
            let radix = number_arg(args, 1, 10.0).clamp(2.0, 36.0) as u32;
            Value::Number(
                i64::from_str_radix(text.trim(), radix)
                    .map(|value| value as f64)
                    .or_else(|_| text.trim().parse::<f64>().map_err(|_| ()))
                    .unwrap_or(f64::NAN),
            )
        }
        "Array" => {
            let count = number_arg(args, 0, 0.0).max(0.0) as usize;
            Value::Array(vec![Value::Undefined; count.min(1_000_000)])
        }
        "Object" => Value::Object(std::collections::BTreeMap::new()),
        "add" => vector_binary(args, |a, b| a + b),
        "sub" => vector_binary(args, |a, b| a - b),
        "mul" => vector_binary(args, |a, b| a * b),
        "div" => vector_binary(args, |a, b| a / b),
        "length" => {
            let values = array_of_numbers(&arg(args, 0)).unwrap_or_default();
            Value::Number(values.iter().map(|value| value * value).sum::<f64>().sqrt())
        }
        "normalize" => {
            let value = arg(args, 0);
            let Some(values) = array_of_numbers(&value) else {
                return Ok(Some(Value::Number(0.0)));
            };
            let length = values.iter().map(|v| v * v).sum::<f64>().sqrt();
            let out = values
                .into_iter()
                .map(|v| if length > 0.0 { v / length } else { 0.0 })
                .collect::<Vec<_>>();
            scalar_or_array(matches!(value.unboxed(), Value::Array(_)), out)
        }
        "dot" => {
            let a = array_of_numbers(&arg(args, 0)).unwrap_or_default();
            let b = array_of_numbers(&arg(args, 1)).unwrap_or_default();
            Value::Number(a.iter().zip(b.iter()).map(|(a, b)| a * b).sum::<f64>())
        }
        "cross" => {
            let a = array_of_numbers(&arg(args, 0)).unwrap_or_default();
            let b = array_of_numbers(&arg(args, 1)).unwrap_or_default();
            let get = |values: &[f64], index: usize| values.get(index).copied().unwrap_or(0.0);
            Value::Array(vec![
                Value::Number(get(&a, 1) * get(&b, 2) - get(&a, 2) * get(&b, 1)),
                Value::Number(get(&a, 2) * get(&b, 0) - get(&a, 0) * get(&b, 2)),
                Value::Number(get(&a, 0) * get(&b, 1) - get(&a, 1) * get(&b, 0)),
            ])
        }
        "clamp" => {
            let value = arg(args, 0);
            let min = arg(args, 1);
            let max = arg(args, 2);
            let clamp = |value: f64, min: f64, max: f64| value.clamp(min, max);
            if matches!(value.unboxed(), Value::Array(_)) {
                let values = array_of_numbers(&value).unwrap_or_default();
                let lows = array_of_numbers(&min).unwrap_or_default();
                let highs = array_of_numbers(&max).unwrap_or_default();
                Value::Array(
                    values
                        .iter()
                        .enumerate()
                        .map(|(index, value)| {
                            Value::Number(clamp(
                                *value,
                                lows.get(index)
                                    .copied()
                                    .unwrap_or(lows.first().copied().unwrap_or(f64::NEG_INFINITY)),
                                highs
                                    .get(index)
                                    .copied()
                                    .unwrap_or(highs.first().copied().unwrap_or(f64::INFINITY)),
                            ))
                        })
                        .collect(),
                )
            } else {
                Value::Number(clamp(value.to_number(), min.to_number(), max.to_number()))
            }
        }
        "linear" => remap(args, false)?,
        "ease" => remap(args, true)?,
        "easeIn" => {
            if args.len() < 5 {
                return Err(ExprError::runtime("easeIn needs five arguments"));
            }
            let t = args[0].to_number();
            let a = args[1].to_number();
            let b = args[2].to_number();
            let p = ((t - a) / (b - a)).clamp(0.0, 1.0);
            let v = args[3].to_number() + (args[4].to_number() - args[3].to_number()) * p * p;
            Value::Number(v)
        }
        "easeOut" => {
            if args.len() < 5 {
                return Err(ExprError::runtime("easeOut needs five arguments"));
            }
            let t = args[0].to_number();
            let a = args[1].to_number();
            let b = args[2].to_number();
            let p = ((t - a) / (b - a)).clamp(0.0, 1.0);
            let v = args[3].to_number()
                + (args[4].to_number() - args[3].to_number()) * (1.0 - (1.0 - p) * (1.0 - p));
            Value::Number(v)
        }
        "degreesToRadians" => Value::Number(number().to_radians()),
        "radiansToDegrees" => Value::Number(number().to_degrees()),
        "rgbToHsl" => {
            let rgb = color_components(&arg(args, 0))
                .ok_or_else(|| ExprError::runtime("rgbToHsl expects a color"))?;
            Value::vector(&rgb_to_hsl(rgb))
        }
        "hslToRgb" => {
            let hsl = array_of_numbers(&arg(args, 0))
                .filter(|values| values.len() >= 3)
                .ok_or_else(|| ExprError::runtime("hslToRgb expects at least three values"))?;
            Value::vector(&hsl_to_rgb([hsl[0], hsl[1], hsl[2]]))
        }
        "timeToFrames" => {
            let t = if args.is_empty() {
                interp.current_time()
            } else {
                number()
            };
            let fps = number_arg(args, 1, 30.0).max(1e-6);
            Value::Number((t * fps).round())
        }
        "framesToTime" => {
            let frames = number();
            let fps = number_arg(args, 1, 30.0).max(1e-6);
            Value::Number(frames / fps)
        }
        "timeToTimecode" => {
            let t = if args.is_empty() {
                interp.current_time()
            } else {
                number()
            };
            let fps = number_arg(args, 1, 30.0).max(1.0).round() as i64;
            let total_frames = (t.max(0.0) * fps as f64).round() as i64;
            let frames = total_frames % fps;
            let seconds = (total_frames / fps) % 60;
            let minutes = (total_frames / (fps * 60)) % 60;
            let hours = total_frames / (fps * 3600);
            Value::String(format!("{hours:02}:{minutes:02}:{seconds:02}:{frames:02}"))
        }
        "seedRandom" => {
            let seed = number_arg(args, 0, 0.0) as i64 as u64;
            let timeless = args.get(1).is_some_and(Value::truthy);
            interp.rng_seed = seed;
            let mixed = if timeless {
                seed
            } else {
                mix_seed(seed, &[interp.current_time().to_bits()])
            };
            interp.rng = SplitMix64::new(mixed);
            Value::Undefined
        }
        "random" => {
            let unit = interp.rng.next_unit();
            let (min, max) = if args.len() >= 2 {
                (number_arg(args, 0, 0.0), number_arg(args, 1, 1.0))
            } else if args.len() == 1 {
                (0.0, number_arg(args, 0, 1.0))
            } else {
                (0.0, 1.0)
            };
            Value::Number(min + (max - min) * unit)
        }
        "gaussRandom" => {
            let raw = interp.rng.next_gauss();
            let value = if args.len() >= 2 {
                let min = number_arg(args, 0, 0.0);
                let max = number_arg(args, 1, 1.0);
                let mean = (min + max) / 2.0;
                let std = (max - min) / 6.0;
                (mean + raw * std).clamp(min, max)
            } else {
                raw
            };
            Value::Number(value)
        }
        "noise" => {
            let mut values = Vec::new();
            for value in args {
                if let Some(array) = array_of_numbers(value) {
                    values.extend(array);
                } else {
                    values.push(value.to_number());
                }
            }
            let seed = interp.ctx.seed;
            let sample = match values.len() {
                0 => value_noise_1d(seed, 0.0),
                1 => value_noise_1d(seed, values[0]),
                2 => value_noise_2d(seed, values[0], values[1]),
                _ => value_noise_3d(seed, values[0], values[1], values[2]),
            };
            Value::Number(sample * 2.0 - 1.0)
        }
        "wiggle" => {
            let freq = number_arg(args, 0, 1.0);
            let amp = arg(args, 1);
            let octaves = number_arg(args, 2, 1.0).clamp(1.0, 8.0) as usize;
            let amp_mult = number_arg(args, 3, 0.5);
            let t = if let Some(value) = args.get(4) {
                value.to_number()
            } else {
                interp.current_time()
            };
            let base = interp.ctx.value.clone();
            let amp_values = array_of_numbers(&amp).unwrap_or_else(|| vec![1.0]);
            let base_values = array_of_numbers(&base).unwrap_or_else(|| vec![0.0]);
            let was_array = matches!(base.unboxed(), Value::Array(_))
                || matches!(amp.unboxed(), Value::Array(_));
            let len = base_values.len().max(amp_values.len());
            let mut out = Vec::with_capacity(len);
            for dimension in 0..len {
                let base = base_values.get(dimension).copied().unwrap_or(0.0);
                let amplitude = amp_values
                    .get(dimension)
                    .copied()
                    .unwrap_or(amp_values.first().copied().unwrap_or(0.0));
                let mut sum = 0.0;
                let mut amp_scale = 1.0;
                let mut freq_scale = 1.0;
                for octave in 0..octaves {
                    let seed = mix_seed(interp.ctx.seed, &[dimension as u64, octave as u64]);
                    sum += amplitude
                        * amp_scale
                        * (value_noise_1d(seed, t * freq * freq_scale) * 2.0 - 1.0);
                    amp_scale *= amp_mult;
                    freq_scale *= 2.0;
                }
                out.push(base + sum);
            }
            scalar_or_array(was_array, out)
        }
        "smooth" => {
            let width = number_arg(args, 0, 0.2).abs();
            let samples = number_arg(args, 1, 5.0).max(1.0) as usize;
            let t = args
                .get(2)
                .map_or_else(|| interp.current_time(), Value::to_number);
            let pre = interp
                .host
                .pre_value(&interp.ctx.property, t, interp.ctx)
                .unwrap_or_else(|| interp.ctx.value.clone());
            let base_values = array_of_numbers(&pre).unwrap_or_else(|| vec![0.0]);
            let mut total = vec![0.0; base_values.len()];
            let count = samples.max(2);
            for index in 0..count {
                let offset = if count > 1 {
                    width * (index as f64 / (count - 1) as f64 - 0.5)
                } else {
                    0.0
                };
                let sample = interp
                    .host
                    .pre_value(&interp.ctx.property, t + offset, interp.ctx)
                    .unwrap_or_else(|| pre.clone());
                let values = array_of_numbers(&sample).unwrap_or_else(|| vec![sample.to_number()]);
                for (slot, total_value) in total.iter_mut().enumerate() {
                    *total_value += values.get(slot).copied().unwrap_or(0.0);
                }
            }
            let out = total
                .into_iter()
                .map(|value| value / count as f64)
                .collect();
            scalar_or_array(matches!(pre.unboxed(), Value::Array(_)), out)
        }
        "posterizeTime" => {
            let fps = number_arg(args, 0, 30.0);
            if fps <= 0.0 || !fps.is_finite() {
                return Err(ExprError::runtime("posterizeTime needs a positive fps"));
            }
            interp.posterize_fps = Some(fps);
            Value::Undefined
        }
        "loopOut" | "loopIn" => {
            let kind = if args.is_empty() {
                "cycle".to_string()
            } else {
                string_arg(args, 0)
            };
            let num = number_arg(args, 1, 0.0).max(0.0) as usize;
            let directed = format!("{}-{kind}", if name == "loopOut" { "out" } else { "in" });
            interp
                .host
                .loop_value(&directed, num, interp.current_time(), interp.ctx)
                .unwrap_or_else(|| interp.ctx.value.clone())
        }
        "loopOutDuration" | "loopInDuration" => {
            let kind = if args.is_empty() {
                "cycle".to_string()
            } else {
                string_arg(args, 0)
            };
            let num = number_arg(args, 1, 0.0).max(0.0) as usize;
            let directed = format!(
                "{}-{kind}",
                if name == "loopOutDuration" {
                    "out"
                } else {
                    "in"
                }
            );
            interp
                .host
                .loop_value(&directed, num, interp.current_time(), interp.ctx)
                .map(|value| value.to_number())
                .map(|_| Value::Number(0.0))
                .unwrap_or(Value::Number(0.0))
        }
        "valueAtTime" => {
            let t = number();
            let pre = args.get(1).is_none_or(Value::truthy);
            if pre {
                interp
                    .host
                    .pre_value(&interp.ctx.property, t, interp.ctx)
                    .unwrap_or_else(|| interp.ctx.value.clone())
            } else {
                interp
                    .host
                    .member(
                        &Value::object([
                            ("__kind", Value::String("property".into())),
                            ("property", Value::String(interp.ctx.property.clone())),
                        ]),
                        "__valueAtTime",
                        interp.ctx,
                    )?
                    .unwrap_or_else(|| interp.ctx.value.clone())
            }
        }
        "createPath" => {
            let points = arg(args, 0);
            let closed = args.get(3).is_some_and(Value::truthy);
            Value::object([
                ("__kind", Value::String("path".into())),
                ("vertices", points),
                ("closed", Value::Bool(closed)),
            ])
        }
        "pointsOnPath" => {
            let path = arg(args, 0);
            let points = path_points(&path);
            let count = number_arg(args, 1, 0.0).max(1.0).round() as usize;
            let (_, open_total) = polyline_metrics(&points);
            let closed = path
                .unboxed()
                .as_object()
                .and_then(|map| map.get("closed"))
                .is_some_and(Value::truthy);
            let mut looped = points.clone();
            if closed && points.len() > 2 {
                looped.push(points[0]);
            }
            let total = if closed && !looped.is_empty() {
                polyline_metrics(&looped).1
            } else {
                open_total
            };
            let out = (0..count)
                .map(|index| {
                    let t = if count > 1 {
                        index as f64 / (count - 1) as f64
                    } else {
                        0.0
                    };
                    Value::vector(&point_on_polyline(&looped, total * t))
                })
                .collect();
            Value::Array(out)
        }
        "getPointAtLength" | "getTangentAtLength" => {
            let path = arg(args, 0);
            let distance = number_arg(args, 1, 0.0);
            let points = path_points(&path);
            let (_, total) = polyline_metrics(&points);
            if name == "getPointAtLength" {
                Value::vector(&point_on_polyline(&points, distance))
            } else {
                let epsilon = (total * 1e-3).max(1e-6);
                let a = point_on_polyline(&points, (distance - epsilon).max(0.0));
                let b = point_on_polyline(&points, (distance + epsilon).min(total));
                let dx = b[0] - a[0];
                let dy = b[1] - a[1];
                let length = (dx * dx + dy * dy).sqrt().max(1e-12);
                Value::vector(&[dx / length, dy / length])
            }
        }
        "sampleImage" => {
            return Err(ExprError::Unsupported(
                "sampleImage requires a renderer hook".into(),
            ))
        }
        "eval" | "Function" | "Proxy" | "Reflect" => {
            return Err(ExprError::Unsupported(format!(
                "`{name}` is not available in the bounded expression engine"
            )))
        }
        _ => return Ok(None),
    };
    Ok(Some(result))
}

fn parse_float(text: &str) -> f64 {
    let text = text.trim_start();
    let mut end = 0usize;
    let bytes = text.as_bytes();
    if matches!(bytes.first(), Some(b'+' | b'-')) {
        end += 1;
    }
    let mut digits = false;
    while end < bytes.len() && bytes[end].is_ascii_digit() {
        end += 1;
        digits = true;
    }
    if end < bytes.len() && bytes[end] == b'.' {
        end += 1;
        while end < bytes.len() && bytes[end].is_ascii_digit() {
            end += 1;
            digits = true;
        }
    }
    if digits && end < bytes.len() && matches!(bytes[end], b'e' | b'E') {
        let save = end;
        end += 1;
        if end < bytes.len() && matches!(bytes[end], b'+' | b'-') {
            end += 1;
        }
        let start = end;
        while end < bytes.len() && bytes[end].is_ascii_digit() {
            end += 1;
        }
        if end == start {
            end = save;
        }
    }
    if !digits {
        return f64::NAN;
    }
    text[..end].parse().unwrap_or(f64::NAN)
}
