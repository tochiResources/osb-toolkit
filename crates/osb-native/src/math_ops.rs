//! The typed stateless `Math` operations: each wire operation parses its
//! dedicated `Math<Name>Request` model and dispatches to the shared math
//! implementation, returning typed result models.

use osb_runtime::math::{
    clamp, degrees_to_radians, lerp, radians_to_degrees, round_to, Box2, Color4, Matrix4,
    Quaternion, Vec2, Vec3, Vec4,
};
use serde_json::{json, Value};

use crate::error_json;

/// Runs a stateless `Math.<name>` request, returning its JSON result.
pub fn math_op(op_name: &str, value: &Value) -> String {
    match op_name {
        "Math.clamp" => op::<osb_api::MathClampRequest>(value, "scalar.clamp", |request| {
            vec![arg(&request.value), arg(&request.min), arg(&request.max)]
        }),
        "Math.clamp01" => op::<osb_api::MathClamp01Request>(value, "scalar.clamp01", |request| {
            vec![arg(&request.value)]
        }),
        "Math.lerp" => op::<osb_api::MathLerpRequest>(value, "scalar.lerp", |request| {
            vec![arg(&request.a), arg(&request.b), arg(&request.t)]
        }),
        "Math.mapRange" => {
            op::<osb_api::MathMapRangeRequest>(value, "scalar.mapRange", |request| {
                vec![
                    arg(&request.value),
                    arg(&request.in_min),
                    arg(&request.in_max),
                    arg(&request.out_min),
                    arg(&request.out_max),
                ]
            })
        }
        "Math.smoothstep" => {
            op::<osb_api::MathSmoothstepRequest>(value, "scalar.smoothstep", |request| {
                vec![arg(&request.edge0), arg(&request.edge1), arg(&request.x)]
            })
        }
        "Math.degrees" => op::<osb_api::MathDegreesRequest>(value, "scalar.degrees", |request| {
            vec![arg(&request.radians)]
        }),
        "Math.radians" => op::<osb_api::MathRadiansRequest>(value, "scalar.radians", |request| {
            vec![arg(&request.degrees)]
        }),
        "Math.roundTo" => op::<osb_api::MathRoundToRequest>(value, "scalar.roundTo", |request| {
            vec![arg(&request.value), arg(&request.digits)]
        }),
        "Math.sign" => op::<osb_api::MathSignRequest>(value, "scalar.sign", |request| {
            vec![arg(&request.value)]
        }),
        "Math.hypot" => op::<osb_api::MathHypotRequest>(value, "scalar.hypot", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Math.min" => op::<osb_api::MathMinRequest>(value, "scalar.min", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Math.max" => op::<osb_api::MathMaxRequest>(value, "scalar.max", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Math.pow" => op::<osb_api::MathPowRequest>(value, "scalar.pow", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Math.abs" => {
            op::<osb_api::MathAbsRequest>(value, "scalar.abs", |request| vec![arg(&request.value)])
        }
        "Math.floor" => op::<osb_api::MathFloorRequest>(value, "scalar.floor", |request| {
            vec![arg(&request.value)]
        }),
        "Math.ceil" => op::<osb_api::MathCeilRequest>(value, "scalar.ceil", |request| {
            vec![arg(&request.value)]
        }),
        "Math.round" => op::<osb_api::MathRoundRequest>(value, "scalar.round", |request| {
            vec![arg(&request.value)]
        }),
        "Math.sqrt" => op::<osb_api::MathSqrtRequest>(value, "scalar.sqrt", |request| {
            vec![arg(&request.value)]
        }),
        "Math.trunc" => op::<osb_api::MathTruncRequest>(value, "scalar.trunc", |request| {
            vec![arg(&request.value)]
        }),
        "Math.sin" => {
            op::<osb_api::MathSinRequest>(value, "scalar.sin", |request| vec![arg(&request.value)])
        }
        "Math.cos" => {
            op::<osb_api::MathCosRequest>(value, "scalar.cos", |request| vec![arg(&request.value)])
        }
        "Math.tan" => {
            op::<osb_api::MathTanRequest>(value, "scalar.tan", |request| vec![arg(&request.value)])
        }
        "Math.asin" => op::<osb_api::MathAsinRequest>(value, "scalar.asin", |request| {
            vec![arg(&request.value)]
        }),
        "Math.acos" => op::<osb_api::MathAcosRequest>(value, "scalar.acos", |request| {
            vec![arg(&request.value)]
        }),
        "Math.atan" => op::<osb_api::MathAtanRequest>(value, "scalar.atan", |request| {
            vec![arg(&request.value)]
        }),
        "Math.exp" => {
            op::<osb_api::MathExpRequest>(value, "scalar.exp", |request| vec![arg(&request.value)])
        }
        "Math.log" => {
            op::<osb_api::MathLogRequest>(value, "scalar.log", |request| vec![arg(&request.value)])
        }
        "Math.log10" => op::<osb_api::MathLog10Request>(value, "scalar.log10", |request| {
            vec![arg(&request.value)]
        }),
        "Math.log2" => op::<osb_api::MathLog2Request>(value, "scalar.log2", |request| {
            vec![arg(&request.value)]
        }),
        "Math.atan2" => op::<osb_api::MathAtan2Request>(value, "scalar.atan2", |request| {
            vec![arg(&request.y), arg(&request.x)]
        }),
        "Math.vec2Add" => op::<osb_api::MathVec2AddRequest>(value, "vec2.add", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Math.vec2Subtract" => {
            op::<osb_api::MathVec2SubtractRequest>(value, "vec2.subtract", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Math.vec2Multiply" => {
            op::<osb_api::MathVec2MultiplyRequest>(value, "vec2.multiply", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Math.vec2Scale" => op::<osb_api::MathVec2ScaleRequest>(value, "vec2.scale", |request| {
            vec![arg(&request.value), arg(&request.factor)]
        }),
        "Math.vec2Dot" => op::<osb_api::MathVec2DotRequest>(value, "vec2.dot", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Math.vec2Length" => {
            op::<osb_api::MathVec2LengthRequest>(value, "vec2.length", |request| {
                vec![arg(&request.value)]
            })
        }
        "Math.vec2LengthSquared" => {
            op::<osb_api::MathVec2LengthSquaredRequest>(value, "vec2.lengthSquared", |request| {
                vec![arg(&request.value)]
            })
        }
        "Math.vec2Normalize" => {
            op::<osb_api::MathVec2NormalizeRequest>(value, "vec2.normalize", |request| {
                vec![arg(&request.value)]
            })
        }
        "Math.vec2Distance" => {
            op::<osb_api::MathVec2DistanceRequest>(value, "vec2.distance", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Math.vec2Lerp" => op::<osb_api::MathVec2LerpRequest>(value, "vec2.lerp", |request| {
            vec![arg(&request.a), arg(&request.b), arg(&request.t)]
        }),
        "Math.vec2Perpendicular" => {
            op::<osb_api::MathVec2PerpendicularRequest>(value, "vec2.perpendicular", |request| {
                vec![arg(&request.value)]
            })
        }
        "Math.vec2Negate" => {
            op::<osb_api::MathVec2NegateRequest>(value, "vec2.negate", |request| {
                vec![arg(&request.value)]
            })
        }
        "Math.vec2Min" => op::<osb_api::MathVec2MinRequest>(value, "vec2.min", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Math.vec2Max" => op::<osb_api::MathVec2MaxRequest>(value, "vec2.max", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Math.vec2Reflect" => {
            op::<osb_api::MathVec2ReflectRequest>(value, "vec2.reflect", |request| {
                vec![arg(&request.vector), arg(&request.normal)]
            })
        }
        "Math.vec3Add" => op::<osb_api::MathVec3AddRequest>(value, "vec3.add", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Math.vec3Subtract" => {
            op::<osb_api::MathVec3SubtractRequest>(value, "vec3.subtract", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Math.vec3Multiply" => {
            op::<osb_api::MathVec3MultiplyRequest>(value, "vec3.multiply", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Math.vec3Scale" => op::<osb_api::MathVec3ScaleRequest>(value, "vec3.scale", |request| {
            vec![arg(&request.value), arg(&request.factor)]
        }),
        "Math.vec3Dot" => op::<osb_api::MathVec3DotRequest>(value, "vec3.dot", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Math.vec3Cross" => op::<osb_api::MathVec3CrossRequest>(value, "vec3.cross", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Math.vec3Length" => {
            op::<osb_api::MathVec3LengthRequest>(value, "vec3.length", |request| {
                vec![arg(&request.value)]
            })
        }
        "Math.vec3Normalize" => {
            op::<osb_api::MathVec3NormalizeRequest>(value, "vec3.normalize", |request| {
                vec![arg(&request.value)]
            })
        }
        "Math.vec3Lerp" => op::<osb_api::MathVec3LerpRequest>(value, "vec3.lerp", |request| {
            vec![arg(&request.a), arg(&request.b), arg(&request.t)]
        }),
        "Math.vec3Negate" => {
            op::<osb_api::MathVec3NegateRequest>(value, "vec3.negate", |request| {
                vec![arg(&request.value)]
            })
        }
        "Math.vec3Xy" => {
            op::<osb_api::MathVec3XyRequest>(value, "vec3.xy", |request| vec![arg(&request.value)])
        }
        "Math.vec4Add" => op::<osb_api::MathVec4AddRequest>(value, "vec4.add", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Math.vec4Subtract" => {
            op::<osb_api::MathVec4SubtractRequest>(value, "vec4.subtract", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Math.vec4Scale" => op::<osb_api::MathVec4ScaleRequest>(value, "vec4.scale", |request| {
            vec![arg(&request.value), arg(&request.factor)]
        }),
        "Math.vec4Dot" => op::<osb_api::MathVec4DotRequest>(value, "vec4.dot", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Math.vec4Length" => {
            op::<osb_api::MathVec4LengthRequest>(value, "vec4.length", |request| {
                vec![arg(&request.value)]
            })
        }
        "Math.vec4Normalize" => {
            op::<osb_api::MathVec4NormalizeRequest>(value, "vec4.normalize", |request| {
                vec![arg(&request.value)]
            })
        }
        "Math.matrixIdentity" => {
            op::<osb_api::MathMatrixIdentityRequest>(value, "matrix.identity", |_request| vec![])
        }
        "Math.matrixMultiply" => {
            op::<osb_api::MathMatrixMultiplyRequest>(value, "matrix.multiply", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Math.matrixTranspose" => {
            op::<osb_api::MathMatrixTransposeRequest>(value, "matrix.transpose", |request| {
                vec![arg(&request.value)]
            })
        }
        "Math.matrixDeterminant" => {
            op::<osb_api::MathMatrixDeterminantRequest>(value, "matrix.determinant", |request| {
                vec![arg(&request.value)]
            })
        }
        "Math.matrixTranslation" => {
            op::<osb_api::MathMatrixTranslationRequest>(value, "matrix.translation", |request| {
                vec![arg(&request.translation)]
            })
        }
        "Math.matrixScale" => {
            op::<osb_api::MathMatrixScaleRequest>(value, "matrix.scale", |request| {
                vec![arg(&request.scale)]
            })
        }
        "Math.matrixRotationX" => {
            op::<osb_api::MathMatrixRotationXRequest>(value, "matrix.rotationX", |request| {
                vec![arg(&request.angle)]
            })
        }
        "Math.matrixRotationY" => {
            op::<osb_api::MathMatrixRotationYRequest>(value, "matrix.rotationY", |request| {
                vec![arg(&request.angle)]
            })
        }
        "Math.matrixRotationZ" => {
            op::<osb_api::MathMatrixRotationZRequest>(value, "matrix.rotationZ", |request| {
                vec![arg(&request.angle)]
            })
        }
        "Math.matrixFromEuler" => {
            op::<osb_api::MathMatrixFromEulerRequest>(value, "matrix.fromEuler", |request| {
                vec![arg(&request.x), arg(&request.y), arg(&request.z)]
            })
        }
        "Math.matrixFromQuaternion" => op::<osb_api::MathMatrixFromQuaternionRequest>(
            value,
            "matrix.fromQuaternion",
            |request| vec![arg(&request.quaternion)],
        ),
        "Math.matrixTransformPoint" => op::<osb_api::MathMatrixTransformPointRequest>(
            value,
            "matrix.transformPoint",
            |request| vec![arg(&request.matrix), arg(&request.point)],
        ),
        "Math.matrixTransformVector" => op::<osb_api::MathMatrixTransformVectorRequest>(
            value,
            "matrix.transformVector",
            |request| vec![arg(&request.matrix), arg(&request.vector)],
        ),
        "Math.matrixLookAt" => {
            op::<osb_api::MathMatrixLookAtRequest>(value, "matrix.lookAt", |request| {
                vec![arg(&request.eye), arg(&request.target), arg(&request.up)]
            })
        }
        "Math.matrixPerspective" => {
            op::<osb_api::MathMatrixPerspectiveRequest>(value, "matrix.perspective", |request| {
                vec![
                    arg(&request.fov_y),
                    arg(&request.aspect),
                    arg(&request.near),
                    arg(&request.far),
                ]
            })
        }
        "Math.matrixOrthographic" => {
            op::<osb_api::MathMatrixOrthographicRequest>(value, "matrix.orthographic", |request| {
                vec![
                    arg(&request.left),
                    arg(&request.right),
                    arg(&request.bottom),
                    arg(&request.top),
                    arg(&request.near),
                    arg(&request.far),
                ]
            })
        }
        "Math.quaternionIdentity" => op::<osb_api::MathQuaternionIdentityRequest>(
            value,
            "quaternion.identity",
            |_request| vec![],
        ),
        "Math.quaternionFromAxisAngle" => op::<osb_api::MathQuaternionFromAxisAngleRequest>(
            value,
            "quaternion.fromAxisAngle",
            |request| vec![arg(&request.axis), arg(&request.angle)],
        ),
        "Math.quaternionFromEuler" => op::<osb_api::MathQuaternionFromEulerRequest>(
            value,
            "quaternion.fromEuler",
            |request| vec![arg(&request.x), arg(&request.y), arg(&request.z)],
        ),
        "Math.quaternionLength" => {
            op::<osb_api::MathQuaternionLengthRequest>(value, "quaternion.length", |request| {
                vec![arg(&request.quaternion)]
            })
        }
        "Math.quaternionNormalize" => op::<osb_api::MathQuaternionNormalizeRequest>(
            value,
            "quaternion.normalize",
            |request| vec![arg(&request.quaternion)],
        ),
        "Math.quaternionToMatrix" => {
            op::<osb_api::MathQuaternionToMatrixRequest>(value, "quaternion.toMatrix", |request| {
                vec![arg(&request.quaternion)]
            })
        }
        "Math.quaternionConjugate" => op::<osb_api::MathQuaternionConjugateRequest>(
            value,
            "quaternion.conjugate",
            |request| vec![arg(&request.quaternion)],
        ),
        "Math.quaternionDot" => {
            op::<osb_api::MathQuaternionDotRequest>(value, "quaternion.dot", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Math.quaternionMultiply" => {
            op::<osb_api::MathQuaternionMultiplyRequest>(value, "quaternion.multiply", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Math.quaternionRotateVector" => op::<osb_api::MathQuaternionRotateVectorRequest>(
            value,
            "quaternion.rotateVector",
            |request| vec![arg(&request.quaternion), arg(&request.vector)],
        ),
        "Math.quaternionSlerp" => {
            op::<osb_api::MathQuaternionSlerpRequest>(value, "quaternion.slerp", |request| {
                vec![arg(&request.a), arg(&request.b), arg(&request.t)]
            })
        }
        "Math.boxCenter" => op::<osb_api::MathBoxCenterRequest>(value, "box.center", |request| {
            vec![arg(&request.value)]
        }),
        "Math.boxSize" => op::<osb_api::MathBoxSizeRequest>(value, "box.size", |request| {
            vec![arg(&request.value)]
        }),
        "Math.boxContains" => {
            op::<osb_api::MathBoxContainsRequest>(value, "box.contains", |request| {
                vec![arg(&request.value), arg(&request.point)]
            })
        }
        "Math.boxFromCenterSize" => {
            op::<osb_api::MathBoxFromCenterSizeRequest>(value, "box.fromCenterSize", |request| {
                vec![arg(&request.center), arg(&request.size)]
            })
        }
        "Math.colorFromHsl" => {
            op::<osb_api::MathColorFromHslRequest>(value, "color.fromHsl", |request| {
                vec![arg(&request.hsl)]
            })
        }
        "Math.colorFromHsb" => {
            op::<osb_api::MathColorFromHsbRequest>(value, "color.fromHsb", |request| {
                vec![
                    arg(&request.hue),
                    arg(&request.saturation),
                    arg(&request.brightness),
                    arg(&request.alpha),
                ]
            })
        }
        "Math.colorToHsl" => {
            op::<osb_api::MathColorToHslRequest>(value, "color.toHsl", |request| {
                vec![arg(&request.color)]
            })
        }
        "Math.colorLerp" => op::<osb_api::MathColorLerpRequest>(value, "color.lerp", |request| {
            vec![arg(&request.a), arg(&request.b), arg(&request.t)]
        }),
        "Math.colorMultiplyRgb" => {
            op::<osb_api::MathColorMultiplyRgbRequest>(value, "color.multiplyRgb", |request| {
                vec![arg(&request.color), arg(&request.factor)]
            })
        }
        "Math.colorToRgba8" => {
            op::<osb_api::MathColorToRgba8Request>(value, "color.toRgba8", |request| {
                vec![arg(&request.color)]
            })
        }
        "Math.colorNamed" => {
            op::<osb_api::MathColorNamedRequest>(value, "color.named", |request| {
                vec![arg(&request.name)]
            })
        }
        other => error_json(&format!("unknown math operation: {other}")),
    }
}

fn parse_request<T: serde::de::DeserializeOwned>(value: &Value) -> Result<T, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

fn arg<T: serde::Serialize>(value: &T) -> Value {
    serde_json::to_value(value).unwrap_or(Value::Null)
}

fn op<T: serde::de::DeserializeOwned>(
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

fn number(value: Option<&Value>) -> Result<f64, String> {
    value
        .and_then(Value::as_f64)
        .ok_or_else(|| "expected a number argument".to_string())
}

fn vec2(value: Option<&Value>) -> Result<Vec2, String> {
    let value = value.ok_or_else(|| "expected a Vector2 argument".to_string())?;
    Ok(Vec2::new(number(value.get("x"))?, number(value.get("y"))?))
}

fn vec3(value: Option<&Value>) -> Result<Vec3, String> {
    let value = value.ok_or_else(|| "expected a Vector3 argument".to_string())?;
    Ok(Vec3::new(
        number(value.get("x"))?,
        number(value.get("y"))?,
        number(value.get("z"))?,
    ))
}

fn vec4(value: Option<&Value>) -> Result<Vec4, String> {
    let value = value.ok_or_else(|| "expected a Vector4 argument".to_string())?;
    Ok(Vec4::new(
        number(value.get("x"))?,
        number(value.get("y"))?,
        number(value.get("z"))?,
        number(value.get("w"))?,
    ))
}

fn quaternion(value: Option<&Value>) -> Result<Quaternion, String> {
    let value = value.ok_or_else(|| "expected a Quaternion argument".to_string())?;
    Ok(Quaternion::new(
        number(value.get("x"))?,
        number(value.get("y"))?,
        number(value.get("z"))?,
        number(value.get("w"))?,
    ))
}

fn matrix4(value: Option<&Value>) -> Result<Matrix4, String> {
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

fn box2(value: Option<&Value>) -> Result<Box2, String> {
    let value = value.ok_or_else(|| "expected a Box2 argument".to_string())?;
    Ok(Box2::new(vec2(value.get("min"))?, vec2(value.get("max"))?))
}

fn color4(value: Option<&Value>) -> Result<Color4, String> {
    let value = value.ok_or_else(|| "expected a Color4 argument".to_string())?;
    Ok(Color4::new(
        number(value.get("r"))?,
        number(value.get("g"))?,
        number(value.get("b"))?,
        number(value.get("a"))?,
    ))
}

fn out_vec2(v: Vec2) -> Value {
    json!({ "x": v.x, "y": v.y })
}
fn out_vec3(v: Vec3) -> Value {
    json!({ "x": v.x, "y": v.y, "z": v.z })
}
fn out_vec4(v: Vec4) -> Value {
    json!({ "x": v.x, "y": v.y, "z": v.z, "w": v.w })
}
fn out_quaternion(q: Quaternion) -> Value {
    json!({ "x": q.x, "y": q.y, "z": q.z, "w": q.w })
}
fn out_matrix(m: Matrix4) -> Value {
    json!({ "m": m.m.to_vec() })
}
fn out_color(c: Color4) -> Value {
    json!({ "r": c.r, "g": c.g, "b": c.b, "a": c.a })
}

/// Dispatches a math function by name. Names are grouped `vector.*`, `matrix.*`,
/// `quaternion.*`, `box.*`, `color.*` and `scalar.*`.
#[allow(clippy::too_many_lines)]
fn dispatch(name: &str, args: &[Value]) -> Result<Value, String> {
    let arg = |index: usize| args.get(index);
    Ok(match name {
        // -- scalars -------------------------------------------------------
        "scalar.clamp" => json!(clamp(number(arg(0))?, number(arg(1))?, number(arg(2))?)),
        "scalar.clamp01" => json!(clamp(number(arg(0))?, 0.0, 1.0)),
        "scalar.lerp" => json!(lerp(number(arg(0))?, number(arg(1))?, number(arg(2))?)),
        "scalar.mapRange" => {
            let (value, in_min, in_max, out_min, out_max) = (
                number(arg(0))?,
                number(arg(1))?,
                number(arg(2))?,
                number(arg(3))?,
                number(arg(4))?,
            );
            let t = if in_max == in_min {
                0.0
            } else {
                (value - in_min) / (in_max - in_min)
            };
            json!(out_min + t * (out_max - out_min))
        }
        "scalar.smoothstep" => {
            let (edge0, edge1, x) = (number(arg(0))?, number(arg(1))?, number(arg(2))?);
            let t = if edge1 == edge0 {
                0.0
            } else {
                clamp((x - edge0) / (edge1 - edge0), 0.0, 1.0)
            };
            json!(t * t * (3.0 - 2.0 * t))
        }
        "scalar.degrees" => json!(radians_to_degrees(number(arg(0))?)),
        "scalar.radians" => json!(degrees_to_radians(number(arg(0))?)),
        "scalar.roundTo" => json!(round_to(number(arg(0))?, number(arg(1))?)),
        "scalar.sign" => json!(number(arg(0))?.signum()),
        "scalar.hypot" => json!(number(arg(0))?.hypot(number(arg(1))?)),
        "scalar.min" => json!(number(arg(0))?.min(number(arg(1))?)),
        "scalar.max" => json!(number(arg(0))?.max(number(arg(1))?)),
        "scalar.pow" => json!(number(arg(0))?.powf(number(arg(1))?)),
        "scalar.abs" => json!(number(arg(0))?.abs()),
        "scalar.floor" => json!(number(arg(0))?.floor()),
        "scalar.ceil" => json!(number(arg(0))?.ceil()),
        "scalar.round" => json!(number(arg(0))?.round()),
        "scalar.sqrt" => json!(number(arg(0))?.sqrt()),
        "scalar.sin" => json!(number(arg(0))?.sin()),
        "scalar.cos" => json!(number(arg(0))?.cos()),
        "scalar.tan" => json!(number(arg(0))?.tan()),
        "scalar.asin" => json!(number(arg(0))?.asin()),
        "scalar.acos" => json!(number(arg(0))?.acos()),
        "scalar.atan" => json!(number(arg(0))?.atan()),
        "scalar.atan2" => json!(number(arg(0))?.atan2(number(arg(1))?)),
        "scalar.trunc" => json!(number(arg(0))?.trunc()),
        "scalar.exp" => json!(number(arg(0))?.exp()),
        "scalar.log" => json!(number(arg(0))?.ln()),
        "scalar.log10" => json!(number(arg(0))?.log10()),
        "scalar.log2" => json!(number(arg(0))?.log2()),

        // -- vec2 ----------------------------------------------------------
        "vec2.add" => out_vec2(vec2(arg(0))? + vec2(arg(1))?),
        "vec2.subtract" => out_vec2(vec2(arg(0))? - vec2(arg(1))?),
        "vec2.multiply" => {
            let (a, b) = (vec2(arg(0))?, vec2(arg(1))?);
            out_vec2(Vec2::new(a.x * b.x, a.y * b.y))
        }
        "vec2.scale" => out_vec2(vec2(arg(0))? * number(arg(1))?),
        "vec2.dot" => json!(vec2(arg(0))?.dot(vec2(arg(1))?)),
        "vec2.length" => json!(vec2(arg(0))?.length()),
        "vec2.lengthSquared" => json!(vec2(arg(0))?.length_squared()),
        "vec2.normalize" => out_vec2(vec2(arg(0))?.normalized()),
        "vec2.distance" => json!(vec2(arg(0))?.distance(vec2(arg(1))?)),
        "vec2.lerp" => out_vec2(vec2(arg(0))?.lerp(vec2(arg(1))?, number(arg(2))?)),
        "vec2.perpendicular" => out_vec2(vec2(arg(0))?.perpendicular()),
        "vec2.negate" => out_vec2(Vec2::ZERO - vec2(arg(0))?),
        "vec2.min" => {
            let (a, b) = (vec2(arg(0))?, vec2(arg(1))?);
            out_vec2(Vec2::new(a.x.min(b.x), a.y.min(b.y)))
        }
        "vec2.max" => {
            let (a, b) = (vec2(arg(0))?, vec2(arg(1))?);
            out_vec2(Vec2::new(a.x.max(b.x), a.y.max(b.y)))
        }
        "vec2.reflect" => {
            let (vector, normal) = (vec2(arg(0))?, vec2(arg(1))?);
            out_vec2(vector - normal * (2.0 * vector.dot(normal)))
        }

        // -- vec3 ----------------------------------------------------------
        "vec3.add" => out_vec3(vec3(arg(0))? + vec3(arg(1))?),
        "vec3.subtract" => out_vec3(vec3(arg(0))? - vec3(arg(1))?),
        "vec3.multiply" => {
            let (a, b) = (vec3(arg(0))?, vec3(arg(1))?);
            out_vec3(Vec3::new(a.x * b.x, a.y * b.y, a.z * b.z))
        }
        "vec3.scale" => out_vec3(vec3(arg(0))? * number(arg(1))?),
        "vec3.dot" => json!(vec3(arg(0))?.dot(vec3(arg(1))?)),
        "vec3.cross" => out_vec3(vec3(arg(0))?.cross(vec3(arg(1))?)),
        "vec3.length" => json!(vec3(arg(0))?.length()),
        "vec3.normalize" => out_vec3(vec3(arg(0))?.normalized()),
        "vec3.lerp" => out_vec3(vec3(arg(0))?.lerp(vec3(arg(1))?, number(arg(2))?)),
        "vec3.negate" => {
            let a = vec3(arg(0))?;
            out_vec3(Vec3::new(-a.x, -a.y, -a.z))
        }
        "vec3.xy" => out_vec2(vec3(arg(0))?.xy()),

        // -- vec4 ----------------------------------------------------------
        "vec4.add" => out_vec4(vec4(arg(0))? + vec4(arg(1))?),
        "vec4.subtract" => out_vec4(vec4(arg(0))? - vec4(arg(1))?),
        "vec4.scale" => out_vec4(vec4(arg(0))? * number(arg(1))?),
        "vec4.dot" => json!(vec4(arg(0))?.dot(vec4(arg(1))?)),
        "vec4.length" => json!(vec4(arg(0))?.length()),
        "vec4.normalize" => out_vec4(vec4(arg(0))?.normalized()),

        // -- matrices ------------------------------------------------------
        "matrix.identity" => out_matrix(Matrix4::identity()),
        "matrix.multiply" => out_matrix(matrix4(arg(0))?.mul(&matrix4(arg(1))?)),
        "matrix.transpose" => {
            let m = matrix4(arg(0))?.m;
            let mut out = [0.0f64; 16];
            for col in 0..4 {
                for row in 0..4 {
                    out[col * 4 + row] = m[row * 4 + col];
                }
            }
            out_matrix(Matrix4 { m: out })
        }
        "matrix.determinant" => {
            let m = matrix4(arg(0))?.m;
            let det = |a: f64, b: f64, c: f64, d: f64| a * d - b * c;
            // 2x2 minors of the upper-left 3x3 expansion.
            let sub = |r1: usize, r2: usize, c1: usize, c2: usize| {
                det(
                    m[c1 * 4 + r1],
                    m[c2 * 4 + r1],
                    m[c1 * 4 + r2],
                    m[c2 * 4 + r2],
                )
            };
            json!(m[0] * sub(1, 2, 1, 2) - m[4] * sub(1, 2, 0, 2) + m[8] * sub(1, 2, 0, 1))
        }
        "matrix.translation" => out_matrix(Matrix4::translation(vec3(arg(0))?)),
        "matrix.scale" => out_matrix(Matrix4::scale(vec3(arg(0))?)),
        "matrix.rotationX" => out_matrix(Matrix4::rotation_x(number(arg(0))?)),
        "matrix.rotationY" => out_matrix(Matrix4::rotation_y(number(arg(0))?)),
        "matrix.rotationZ" => out_matrix(Matrix4::rotation_z(number(arg(0))?)),
        "matrix.fromEuler" => out_matrix(Matrix4::from_euler_xyz(
            number(arg(0))?,
            number(arg(1))?,
            number(arg(2))?,
        )),
        "matrix.fromQuaternion" => out_matrix(quaternion(arg(0))?.to_matrix()),
        "matrix.transformPoint" => {
            let (matrix, point) = (matrix4(arg(0))?, vec3(arg(1))?);
            let (clip, _) = matrix.project(point);
            out_vec3(clip)
        }
        "matrix.transformVector" => {
            let (matrix, vector) = (matrix4(arg(0))?, vec4(arg(1))?);
            out_vec4(matrix.transform_vec4(vector))
        }
        "matrix.lookAt" => out_matrix(Matrix4::look_at(
            vec3(arg(0))?,
            vec3(arg(1))?,
            vec3(arg(2))?,
        )),
        "matrix.perspective" => out_matrix(Matrix4::perspective(
            number(arg(0))?,
            number(arg(1))?,
            number(arg(2))?,
            number(arg(3))?,
        )),
        "matrix.orthographic" => out_matrix(Matrix4::orthographic(
            number(arg(0))?,
            number(arg(1))?,
            number(arg(2))?,
            number(arg(3))?,
            number(arg(4))?,
            number(arg(5))?,
        )),

        // -- quaternions ---------------------------------------------------
        "quaternion.identity" => out_quaternion(Quaternion::IDENTITY),
        "quaternion.fromAxisAngle" => {
            out_quaternion(Quaternion::from_axis_angle(vec3(arg(0))?, number(arg(1))?))
        }
        "quaternion.fromEuler" => out_quaternion(Quaternion::from_euler_angles(
            number(arg(0))?,
            number(arg(1))?,
            number(arg(2))?,
        )),
        "quaternion.length" => json!(quaternion(arg(0))?.length()),
        "quaternion.normalize" => out_quaternion(quaternion(arg(0))?.normalized()),
        "quaternion.toMatrix" => out_matrix(quaternion(arg(0))?.to_matrix()),
        "quaternion.conjugate" => {
            let q = quaternion(arg(0))?;
            out_quaternion(Quaternion::new(-q.x, -q.y, -q.z, q.w))
        }
        "quaternion.dot" => {
            let (a, b) = (quaternion(arg(0))?, quaternion(arg(1))?);
            json!(a.x * b.x + a.y * b.y + a.z * b.z + a.w * b.w)
        }
        "quaternion.multiply" => {
            let (a, b) = (quaternion(arg(0))?, quaternion(arg(1))?);
            out_quaternion(Quaternion::new(
                a.w * b.x + a.x * b.w + a.y * b.z - a.z * b.y,
                a.w * b.y - a.x * b.z + a.y * b.w + a.z * b.x,
                a.w * b.z + a.x * b.y - a.y * b.x + a.z * b.w,
                a.w * b.w - a.x * b.x - a.y * b.y - a.z * b.z,
            ))
        }
        "quaternion.rotateVector" => {
            let (q, v) = (quaternion(arg(0))?, vec3(arg(1))?);
            // v' = v + 2 * cross(q.xyz, cross(q.xyz, v) + q.w * v)
            let u = Vec3::new(q.x, q.y, q.z);
            let t = u.cross(v) * 2.0;
            out_vec3(v + u.cross(t) + t * q.w)
        }
        "quaternion.slerp" => {
            let (a, b) = (
                quaternion(arg(0))?.normalized(),
                quaternion(arg(1))?.normalized(),
            );
            let t = number(arg(2))?;
            let mut dot = a.x * b.x + a.y * b.y + a.z * b.z + a.w * b.w;
            let b = if dot < 0.0 {
                dot = -dot;
                Quaternion::new(-b.x, -b.y, -b.z, -b.w)
            } else {
                b
            };
            if dot > 0.9995 {
                out_quaternion(
                    Quaternion::new(
                        lerp(a.x, b.x, t),
                        lerp(a.y, b.y, t),
                        lerp(a.z, b.z, t),
                        lerp(a.w, b.w, t),
                    )
                    .normalized(),
                )
            } else {
                let theta = dot.clamp(-1.0, 1.0).acos();
                let sin_theta = theta.sin();
                let wa = ((1.0 - t) * theta).sin() / sin_theta;
                let wb = (t * theta).sin() / sin_theta;
                out_quaternion(Quaternion::new(
                    a.x * wa + b.x * wb,
                    a.y * wa + b.y * wb,
                    a.z * wa + b.z * wb,
                    a.w * wa + b.w * wb,
                ))
            }
        }

        // -- boxes ---------------------------------------------------------
        "box.center" => out_vec2(box2(arg(0))?.center()),
        "box.size" => {
            let b = box2(arg(0))?;
            out_vec2(Vec2::new(b.width(), b.height()))
        }
        "box.contains" => json!(box2(arg(0))?.contains(vec2(arg(1))?)),
        "box.fromCenterSize" => out_box(box2_from_center_size(vec2(arg(0))?, vec2(arg(1))?)),

        // -- colors --------------------------------------------------------
        "color.fromHsl" => out_color(Color4::from_hsl(vec4(arg(0))?)),
        "color.fromHsb" => out_color(Color4::from_hsb(
            number(arg(0))?,
            number(arg(1))?,
            number(arg(2))?,
            number(arg(3))?,
        )),
        "color.toHsl" => out_vec4(color4(arg(0))?.to_hsl()),
        "color.lerp" => out_color(color4(arg(0))?.lerp(color4(arg(1))?, number(arg(2))?)),
        "color.multiplyRgb" => out_color(color4(arg(0))?.multiply_rgb(number(arg(1))?)),
        "color.toRgba8" => {
            let rgba = color4(arg(0))?.to_rgba8();
            json!({ "r": rgba[0], "g": rgba[1], "b": rgba[2], "a": rgba[3] })
        }
        "color.named" => match arg(0).and_then(Value::as_str).unwrap_or("") {
            "White" => out_color(Color4::WHITE),
            "Black" => out_color(Color4::BLACK),
            "Transparent" => out_color(Color4::TRANSPARENT),
            "Red" => out_color(Color4::RED),
            "Green" => out_color(Color4::GREEN),
            "Blue" => out_color(Color4::BLUE),
            "Yellow" => out_color(Color4::YELLOW),
            "Cyan" => out_color(Color4::CYAN),
            "Magenta" => out_color(Color4::MAGENTA),
            "Orange" => out_color(Color4::ORANGE),
            "Purple" => out_color(Color4::PURPLE),
            "Gray" => out_color(Color4::GRAY),
            "Pink" => out_color(Color4::PINK),
            "Brown" => out_color(Color4::BROWN),
            "Lime" => out_color(Color4::LIME),
            "Teal" => out_color(Color4::TEAL),
            "Navy" => out_color(Color4::NAVY),
            "Maroon" => out_color(Color4::MAROON),
            "Olive" => out_color(Color4::OLIVE),
            "Silver" => out_color(Color4::SILVER),
            "Gold" => out_color(Color4::GOLD),
            "Indigo" => out_color(Color4::INDIGO),
            "Violet" => out_color(Color4::VIOLET),
            "Crimson" => out_color(Color4::CRIMSON),
            "Salmon" => out_color(Color4::SALMON),
            "Turquoise" => out_color(Color4::TURQUOISE),
            "SkyBlue" => out_color(Color4::SKY_BLUE),
            "RoyalBlue" => out_color(Color4::ROYAL_BLUE),
            "SlateGray" => out_color(Color4::SLATE_GRAY),
            "Snow" => out_color(Color4::SNOW),
            other => return Err(format!("unknown color name: {other}")),
        },

        other => return Err(format!("unknown math function: {other}")),
    })
}

fn box2_from_center_size(center: Vec2, size: Vec2) -> Box2 {
    Box2::from_center_size(center, size)
}

fn out_box(b: Box2) -> Value {
    json!({ "min": out_vec2(b.min), "max": out_vec2(b.max) })
}

#[cfg(test)]
mod tests {
    use super::*;

    fn run(name: &str, body: Value) -> Value {
        serde_json::from_str(&math_op(name, &body)).unwrap()
    }

    #[test]
    fn dispatches_typed_scalar_vector_matrix_quaternion_and_color_ops() {
        assert_eq!(
            run(
                "Math.clamp",
                json!({ "value": 2.0, "min": 0.0, "max": 1.0 })
            )["value"],
            1.0
        );
        assert_eq!(run("Math.sin", json!({ "value": 0.0 }))["value"], 0.0);
        assert_eq!(
            run(
                "Math.vec3Cross",
                json!({
                    "a": { "x": 1.0, "y": 0.0, "z": 0.0 },
                    "b": { "x": 0.0, "y": 1.0, "z": 0.0 }
                })
            )["value"]["z"],
            1.0
        );
        let identity = run("Math.matrixIdentity", json!({}));
        assert_eq!(identity["value"]["m"].as_array().unwrap().len(), 16);
        let quaternion = run(
            "Math.quaternionFromEuler",
            json!({ "x": 0.0, "y": 0.0, "z": 0.0 }),
        );
        assert_eq!(quaternion["value"]["w"], 1.0);
        assert_eq!(
            run("Math.colorNamed", json!({ "name": "Red" }))["value"]["r"],
            1.0
        );
        let rgba = run(
            "Math.colorToRgba8",
            json!({ "color": { "r": 1.0, "g": 0.0, "b": 0.0, "a": 1.0 } }),
        );
        assert_eq!(rgba["value"], json!({ "r": 255, "g": 0, "b": 0, "a": 255 }));
    }

    #[test]
    fn rejects_unknown_operations_and_invalid_requests() {
        let response = run("Math.doesNotExist", json!({}));
        assert!(response.get("error").is_some());
        let missing = run("Math.clamp", json!({ "value": 1.0 }));
        assert!(missing.get("error").is_some());
    }
}
