//! Built-in functions and methods for the bounded expression interpreter.

use super::interpreter::Interpreter;
use super::value::{array_binary, Value};
use super::{ExprError, ExprResult};

pub(super) fn arg(args: &[Value], index: usize) -> Value {
    args.get(index).cloned().unwrap_or(Value::Undefined)
}

pub(super) fn number_arg(args: &[Value], index: usize, default: f64) -> f64 {
    args.get(index)
        .map(Value::to_number)
        .filter(|value| value.is_finite())
        .unwrap_or(default)
}

pub(super) fn string_arg(args: &[Value], index: usize) -> String {
    args.get(index)
        .map(Value::to_string_value)
        .unwrap_or_default()
}

pub(super) fn array_of_numbers(value: &Value) -> Option<Vec<f64>> {
    value.as_numeric_array()
}

pub(super) fn scalar_or_array(was_array: bool, values: Vec<f64>) -> Value {
    if was_array || values.len() != 1 {
        Value::Array(values.into_iter().map(Value::Number).collect())
    } else {
        Value::Number(values.first().copied().unwrap_or(0.0))
    }
}

pub(super) fn global_value(interp: &mut Interpreter, name: &str) -> Option<Value> {
    match name {
        "time" => Some(Value::Number(interp.current_time())),
        "value" => Some(interp.ctx.value.clone()),
        _ => None,
    }
}

pub(super) fn math_property(property: &str) -> Option<Value> {
    Some(Value::Number(match property {
        "PI" => std::f64::consts::PI,
        "E" => std::f64::consts::E,
        "LN2" => std::f64::consts::LN_2,
        "LN10" => std::f64::consts::LN_10,
        "LOG2E" => std::f64::consts::LOG2_E,
        "LOG10E" => std::f64::consts::LOG10_E,
        "SQRT2" => std::f64::consts::SQRT_2,
        "SQRT1_2" => std::f64::consts::FRAC_1_SQRT_2,
        _ => return None,
    }))
}

pub(super) fn math_method(
    interp: &mut Interpreter,
    method: &str,
    args: &[Value],
) -> ExprResult<Option<Value>> {
    let x = number_arg(args, 0, 0.0);
    let result = match method {
        "abs" => x.abs(),
        "acos" => x.acos(),
        "acosh" => x.acosh(),
        "asin" => x.asin(),
        "asinh" => x.asinh(),
        "atan" => x.atan(),
        "atanh" => x.atanh(),
        "atan2" => x.atan2(number_arg(args, 1, 0.0)),
        "cbrt" => x.cbrt(),
        "ceil" => x.ceil(),
        "cos" => x.cos(),
        "cosh" => x.cosh(),
        "exp" => x.exp(),
        "expm1" => x.exp_m1(),
        "floor" => x.floor(),
        "fround" => f64::from(x as f32),
        "log" => x.ln(),
        "log1p" => x.ln_1p(),
        "log2" => x.log2(),
        "log10" => x.log10(),
        "max" => args
            .iter()
            .map(Value::to_number)
            .fold(f64::NEG_INFINITY, f64::max),
        "min" => args
            .iter()
            .map(Value::to_number)
            .fold(f64::INFINITY, f64::min),
        "pow" => x.powf(number_arg(args, 1, 0.0)),
        "random" => interp.rng.next_unit(),
        "round" => (x + 0.5).floor(),
        "sign" => {
            if x > 0.0 {
                1.0
            } else if x < 0.0 {
                -1.0
            } else {
                0.0
            }
        }
        "sin" => x.sin(),
        "sinh" => x.sinh(),
        "sqrt" => x.sqrt(),
        "tan" => x.tan(),
        "tanh" => x.tanh(),
        "trunc" => x.trunc(),
        "hypot" => args
            .iter()
            .map(Value::to_number)
            .map(|value| value * value)
            .sum::<f64>()
            .sqrt(),
        "imul" => f64::from(
            (number_arg(args, 0, 0.0) as i32).wrapping_mul(number_arg(args, 1, 0.0) as i32),
        ),
        _ => return Ok(None),
    };
    Ok(Some(Value::Number(result)))
}

pub(super) fn linear_component(t: f64, a: f64, b: f64, va: f64, vb: f64, ease: bool) -> f64 {
    if a == b || (t - a).abs() < f64::EPSILON && t == a {
        return va;
    }
    let progress = ((t - a) / (b - a)).clamp(0.0, 1.0);
    let progress = if ease {
        progress * progress * (3.0 - 2.0 * progress)
    } else {
        progress
    };
    va + (vb - va) * progress
}

pub(super) fn remap(args: &[Value], ease: bool) -> ExprResult<Value> {
    if args.len() < 5 {
        return Err(ExprError::runtime("linear/ease needs five arguments"));
    }
    let t = args[0].to_number();
    let a = args[1].to_number();
    let b = args[2].to_number();
    let v0 = &args[3];
    let v1 = &args[4];
    if matches!(v0.unboxed(), Value::Array(_)) || matches!(v1.unboxed(), Value::Array(_)) {
        let left = array_of_numbers(v0).unwrap_or_default();
        let right = array_of_numbers(v1).unwrap_or_default();
        let len = left.len().max(right.len());
        Ok(Value::Array(
            (0..len)
                .map(|index| {
                    Value::Number(linear_component(
                        t,
                        a,
                        b,
                        left.get(index).copied().unwrap_or(0.0),
                        right.get(index).copied().unwrap_or(0.0),
                        ease,
                    ))
                })
                .collect(),
        ))
    } else {
        Ok(Value::Number(linear_component(
            t,
            a,
            b,
            v0.to_number(),
            v1.to_number(),
            ease,
        )))
    }
}

pub(super) fn vector_binary(args: &[Value], op: impl Fn(f64, f64) -> f64) -> Value {
    let left = arg(args, 0);
    let right = arg(args, 1);
    array_binary(&left, &right, op)
}

pub(super) fn color_components(value: &Value) -> Option<[f64; 3]> {
    let values = value.as_numeric_array()?;
    let scale = if values.iter().any(|value| *value > 1.0 + 1e-6) {
        1.0 / 255.0
    } else {
        1.0
    };
    Some([
        values.first().copied().unwrap_or(0.0) * scale,
        values.get(1).copied().unwrap_or(0.0) * scale,
        values.get(2).copied().unwrap_or(0.0) * scale,
    ])
}

pub(super) fn rgb_to_hsl(rgb: [f64; 3]) -> [f64; 3] {
    let [r, g, b] = rgb;
    let max = r.max(g).max(b);
    let min = r.min(g).min(b);
    let l = (max + min) / 2.0;
    if (max - min).abs() < 1e-12 {
        return [0.0, 0.0, l];
    }
    let d = max - min;
    let s = if l > 0.5 {
        d / (2.0 - max - min)
    } else {
        d / (max + min)
    };
    let h = if max == r {
        ((g - b) / d + if g < b { 6.0 } else { 0.0 }) / 6.0
    } else if max == g {
        ((b - r) / d + 2.0) / 6.0
    } else {
        ((r - g) / d + 4.0) / 6.0
    };
    [h, s, l]
}

pub(super) fn hsl_to_rgb([h, s, l]: [f64; 3]) -> [f64; 3] {
    if s <= 0.0 {
        return [l, l, l];
    }
    let h = h.rem_euclid(1.0);
    let q = if l < 0.5 {
        l * (1.0 + s)
    } else {
        l + s - l * s
    };
    let p = 2.0 * l - q;
    let hue = |mut t: f64| {
        t = t.rem_euclid(1.0);
        if t < 1.0 / 6.0 {
            p + (q - p) * 6.0 * t
        } else if t < 0.5 {
            q
        } else if t < 2.0 / 3.0 {
            p + (q - p) * (2.0 / 3.0 - t) * 6.0
        } else {
            p
        }
    };
    [hue(h + 1.0 / 3.0), hue(h), hue(h - 1.0 / 3.0)]
}

pub(super) fn path_points(path: &Value) -> Vec<[f64; 2]> {
    let Some(map) = path.unboxed().as_object() else {
        return Vec::new();
    };
    let Some(Value::Array(points)) = map.get("vertices").map(Value::unboxed) else {
        return Vec::new();
    };
    points.iter().filter_map(|point| point.as_vec2()).collect()
}

pub(super) fn polyline_metrics(points: &[[f64; 2]]) -> (Vec<f64>, f64) {
    let mut lengths = vec![0.0];
    let mut total = 0.0;
    for pair in points.windows(2) {
        let dx = pair[1][0] - pair[0][0];
        let dy = pair[1][1] - pair[0][1];
        total += (dx * dx + dy * dy).sqrt();
        lengths.push(total);
    }
    (lengths, total)
}

pub(super) fn point_on_polyline(points: &[[f64; 2]], distance: f64) -> [f64; 2] {
    if points.is_empty() {
        return [0.0, 0.0];
    }
    if points.len() == 1 {
        return points[0];
    }
    let (lengths, total) = polyline_metrics(points);
    let distance = distance.clamp(0.0, total);
    for (index, pair) in points.windows(2).enumerate() {
        let start = lengths[index];
        let end = lengths[index + 1];
        if distance <= end || index + 2 == points.len() {
            let span = (end - start).max(1e-12);
            let t = ((distance - start) / span).clamp(0.0, 1.0);
            return [
                pair[0][0] + (pair[1][0] - pair[0][0]) * t,
                pair[0][1] + (pair[1][1] - pair[0][1]) * t,
            ];
        }
    }
    points[points.len() - 1]
}

pub(super) use super::builtins_global::call_global;
pub(super) use super::builtins_methods::call_method;
