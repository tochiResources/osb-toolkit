#[allow(unused_imports)]
use super::*;

pub(super) fn parse_request<T: serde::de::DeserializeOwned>(value: &Value) -> Result<T, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

pub(super) fn arg<T: serde::Serialize>(value: &T) -> Value {
    serde_json::to_value(value).unwrap_or(Value::Null)
}

pub(super) fn op<T: serde::de::DeserializeOwned>(
    value: &Value,
    name: &str,
    args: impl FnOnce(&T) -> Vec<Value>,
) -> String {
    let request: T = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match dispatch(name, &args(&request)) {
        Ok(result) => json!({ "value": result }).to_string(),
        Err(message) => error_json(&message),
    }
}

pub(super) fn number(value: Option<&Value>) -> Result<f64, String> {
    value
        .and_then(Value::as_f64)
        .ok_or_else(|| "expected a number argument".to_string())
}

pub(super) fn vec2(value: Option<&Value>) -> Result<Vec2, String> {
    let value = value.ok_or_else(|| "expected a Vector2 argument".to_string())?;
    Ok(Vec2::new(number(value.get("x"))?, number(value.get("y"))?))
}

pub(super) fn vec3(value: Option<&Value>) -> Result<Vec3, String> {
    let value = value.ok_or_else(|| "expected a Vector3 argument".to_string())?;
    Ok(Vec3::new(
        number(value.get("x"))?,
        number(value.get("y"))?,
        number(value.get("z"))?,
    ))
}

pub(super) fn vec4(value: Option<&Value>) -> Result<Vec4, String> {
    let value = value.ok_or_else(|| "expected a Vector4 argument".to_string())?;
    Ok(Vec4::new(
        number(value.get("x"))?,
        number(value.get("y"))?,
        number(value.get("z"))?,
        number(value.get("w"))?,
    ))
}

pub(super) fn quaternion(value: Option<&Value>) -> Result<Quaternion, String> {
    let value = value.ok_or_else(|| "expected a Quaternion argument".to_string())?;
    Ok(Quaternion::new(
        number(value.get("x"))?,
        number(value.get("y"))?,
        number(value.get("z"))?,
        number(value.get("w"))?,
    ))
}

pub(super) fn matrix4(value: Option<&Value>) -> Result<Matrix4, String> {
    let value = value.ok_or_else(|| "expected a Matrix4 argument".to_string())?;
    let list = value
        .get("m")
        .and_then(Value::as_array)
        .ok_or_else(|| "expected a Matrix4 `m` array".to_string())?;
    let mut m = [0.0f64; 16];
    for (index, element) in list.iter().take(16).enumerate() {
        m[index] = element.as_f64().unwrap_or(0.0);
    }
    Ok(Matrix4 { m })
}

pub(super) fn box2(value: Option<&Value>) -> Result<Box2, String> {
    let value = value.ok_or_else(|| "expected a Box2 argument".to_string())?;
    Ok(Box2::new(vec2(value.get("min"))?, vec2(value.get("max"))?))
}

pub(super) fn color4(value: Option<&Value>) -> Result<Color4, String> {
    let value = value.ok_or_else(|| "expected a Color4 argument".to_string())?;
    Ok(Color4::new(
        number(value.get("r"))?,
        number(value.get("g"))?,
        number(value.get("b"))?,
        number(value.get("a"))?,
    ))
}

pub(super) fn out_vec2(v: Vec2) -> Value {
    json!({ "x": v.x, "y": v.y })
}

pub(super) fn out_vec3(v: Vec3) -> Value {
    json!({ "x": v.x, "y": v.y, "z": v.z })
}

pub(super) fn out_vec4(v: Vec4) -> Value {
    json!({ "x": v.x, "y": v.y, "z": v.z, "w": v.w })
}

pub(super) fn out_quaternion(q: Quaternion) -> Value {
    json!({ "x": q.x, "y": q.y, "z": q.z, "w": q.w })
}

pub(super) fn out_matrix(m: Matrix4) -> Value {
    json!({ "m": m.m.to_vec() })
}

pub(super) fn out_color(c: Color4) -> Value {
    json!({ "r": c.r, "g": c.g, "b": c.b, "a": c.a })
}
