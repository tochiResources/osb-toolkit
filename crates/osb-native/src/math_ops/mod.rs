//! The typed stateless `Math` operations: each wire operation parses its
//! dedicated `Math<Name>Request` model and dispatches to the shared math
//! implementation, returning typed result models.

use osb_runtime::math::{
    clamp, degrees_to_radians, lerp, radians_to_degrees, round_to, Box2, Color4, Matrix4,
    Quaternion, Vec2, Vec3, Vec4,
};
use serde_json::{json, Value};

use crate::{error_json, to_json};

/// Runs a typed math request closure through the shared dispatch and serializes
/// the `{ "value": ... }` response through the active wire sink.
pub(crate) fn typed_math<T: serde::de::DeserializeOwned>(
    request: T,
    name: &str,
    args: impl FnOnce(&T) -> Vec<Value>,
) -> String {
    match dispatch(name, &args(&request)) {
        Ok(result) => to_json(&json!({ "value": result })),
        Err(message) => error_json(&message),
    }
}

/// Runs a typed binary math request by operation id, if it is a math op.
pub(crate) fn typed_dispatch(op_id: u32, request: &[u8]) -> Option<String> {
    typed::dispatch(op_id, request)
}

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
        "Vector2.add" => op::<osb_api::Vector2AddRequest>(value, "vec2.add", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Vector2.subtract" => {
            op::<osb_api::Vector2SubtractRequest>(value, "vec2.subtract", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Vector2.multiply" => {
            op::<osb_api::Vector2MultiplyRequest>(value, "vec2.multiply", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Vector2.scale" => op::<osb_api::Vector2ScaleRequest>(value, "vec2.scale", |request| {
            vec![arg(&request.value), arg(&request.factor)]
        }),
        "Vector2.dot" => op::<osb_api::Vector2DotRequest>(value, "vec2.dot", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Vector2.length" => op::<osb_api::Vector2LengthRequest>(value, "vec2.length", |request| {
            vec![arg(&request.value)]
        }),
        "Vector2.lengthSquared" => {
            op::<osb_api::Vector2LengthSquaredRequest>(value, "vec2.lengthSquared", |request| {
                vec![arg(&request.value)]
            })
        }
        "Vector2.normalize" => {
            op::<osb_api::Vector2NormalizeRequest>(value, "vec2.normalize", |request| {
                vec![arg(&request.value)]
            })
        }
        "Vector2.distance" => {
            op::<osb_api::Vector2DistanceRequest>(value, "vec2.distance", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Vector2.lerp" => op::<osb_api::Vector2LerpRequest>(value, "vec2.lerp", |request| {
            vec![arg(&request.a), arg(&request.b), arg(&request.t)]
        }),
        "Vector2.perpendicular" => {
            op::<osb_api::Vector2PerpendicularRequest>(value, "vec2.perpendicular", |request| {
                vec![arg(&request.value)]
            })
        }
        "Vector2.negate" => op::<osb_api::Vector2NegateRequest>(value, "vec2.negate", |request| {
            vec![arg(&request.value)]
        }),
        "Vector2.min" => op::<osb_api::Vector2MinRequest>(value, "vec2.min", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Vector2.max" => op::<osb_api::Vector2MaxRequest>(value, "vec2.max", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Vector2.reflect" => {
            op::<osb_api::Vector2ReflectRequest>(value, "vec2.reflect", |request| {
                vec![arg(&request.vector), arg(&request.normal)]
            })
        }
        "Vector3.add" => op::<osb_api::Vector3AddRequest>(value, "vec3.add", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Vector3.subtract" => {
            op::<osb_api::Vector3SubtractRequest>(value, "vec3.subtract", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Vector3.multiply" => {
            op::<osb_api::Vector3MultiplyRequest>(value, "vec3.multiply", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Vector3.scale" => op::<osb_api::Vector3ScaleRequest>(value, "vec3.scale", |request| {
            vec![arg(&request.value), arg(&request.factor)]
        }),
        "Vector3.dot" => op::<osb_api::Vector3DotRequest>(value, "vec3.dot", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Vector3.cross" => op::<osb_api::Vector3CrossRequest>(value, "vec3.cross", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Vector3.length" => op::<osb_api::Vector3LengthRequest>(value, "vec3.length", |request| {
            vec![arg(&request.value)]
        }),
        "Vector3.normalize" => {
            op::<osb_api::Vector3NormalizeRequest>(value, "vec3.normalize", |request| {
                vec![arg(&request.value)]
            })
        }
        "Vector3.lerp" => op::<osb_api::Vector3LerpRequest>(value, "vec3.lerp", |request| {
            vec![arg(&request.a), arg(&request.b), arg(&request.t)]
        }),
        "Vector3.negate" => op::<osb_api::Vector3NegateRequest>(value, "vec3.negate", |request| {
            vec![arg(&request.value)]
        }),
        "Vector3.xy" => {
            op::<osb_api::Vector3XyRequest>(value, "vec3.xy", |request| vec![arg(&request.value)])
        }
        "Vector4.add" => op::<osb_api::Vector4AddRequest>(value, "vec4.add", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Vector4.subtract" => {
            op::<osb_api::Vector4SubtractRequest>(value, "vec4.subtract", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Vector4.scale" => op::<osb_api::Vector4ScaleRequest>(value, "vec4.scale", |request| {
            vec![arg(&request.value), arg(&request.factor)]
        }),
        "Vector4.dot" => op::<osb_api::Vector4DotRequest>(value, "vec4.dot", |request| {
            vec![arg(&request.a), arg(&request.b)]
        }),
        "Vector4.length" => op::<osb_api::Vector4LengthRequest>(value, "vec4.length", |request| {
            vec![arg(&request.value)]
        }),
        "Vector4.normalize" => {
            op::<osb_api::Vector4NormalizeRequest>(value, "vec4.normalize", |request| {
                vec![arg(&request.value)]
            })
        }
        "Matrix4.identity" => {
            op::<osb_api::Matrix4IdentityRequest>(value, "matrix.identity", |_request| vec![])
        }
        "Matrix4.multiply" => {
            op::<osb_api::Matrix4MultiplyRequest>(value, "matrix.multiply", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Matrix4.transpose" => {
            op::<osb_api::Matrix4TransposeRequest>(value, "matrix.transpose", |request| {
                vec![arg(&request.value)]
            })
        }
        "Matrix4.determinant" => {
            op::<osb_api::Matrix4DeterminantRequest>(value, "matrix.determinant", |request| {
                vec![arg(&request.value)]
            })
        }
        "Matrix4.translation" => {
            op::<osb_api::Matrix4TranslationRequest>(value, "matrix.translation", |request| {
                vec![arg(&request.translation)]
            })
        }
        "Matrix4.scale" => op::<osb_api::Matrix4ScaleRequest>(value, "matrix.scale", |request| {
            vec![arg(&request.scale)]
        }),
        "Matrix4.rotationX" => {
            op::<osb_api::Matrix4RotationXRequest>(value, "matrix.rotationX", |request| {
                vec![arg(&request.angle)]
            })
        }
        "Matrix4.rotationY" => {
            op::<osb_api::Matrix4RotationYRequest>(value, "matrix.rotationY", |request| {
                vec![arg(&request.angle)]
            })
        }
        "Matrix4.rotationZ" => {
            op::<osb_api::Matrix4RotationZRequest>(value, "matrix.rotationZ", |request| {
                vec![arg(&request.angle)]
            })
        }
        "Matrix4.fromEuler" => {
            op::<osb_api::Matrix4FromEulerRequest>(value, "matrix.fromEuler", |request| {
                vec![arg(&request.x), arg(&request.y), arg(&request.z)]
            })
        }
        "Matrix4.fromQuaternion" => {
            op::<osb_api::Matrix4FromQuaternionRequest>(value, "matrix.fromQuaternion", |request| {
                vec![arg(&request.quaternion)]
            })
        }
        "Matrix4.transformPoint" => {
            op::<osb_api::Matrix4TransformPointRequest>(value, "matrix.transformPoint", |request| {
                vec![arg(&request.matrix), arg(&request.point)]
            })
        }
        "Matrix4.transformVector" => op::<osb_api::Matrix4TransformVectorRequest>(
            value,
            "matrix.transformVector",
            |request| vec![arg(&request.matrix), arg(&request.vector)],
        ),
        "Matrix4.lookAt" => {
            op::<osb_api::Matrix4LookAtRequest>(value, "matrix.lookAt", |request| {
                vec![arg(&request.eye), arg(&request.target), arg(&request.up)]
            })
        }
        "Matrix4.perspective" => {
            op::<osb_api::Matrix4PerspectiveRequest>(value, "matrix.perspective", |request| {
                vec![
                    arg(&request.fov_y),
                    arg(&request.aspect),
                    arg(&request.near),
                    arg(&request.far),
                ]
            })
        }
        "Matrix4.orthographic" => {
            op::<osb_api::Matrix4OrthographicRequest>(value, "matrix.orthographic", |request| {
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
        "Quaternion.identity" => op::<osb_api::QuaternionIdentityRequest>(
            value,
            "quaternion.identity",
            |_request| vec![],
        ),
        "Quaternion.fromAxisAngle" => op::<osb_api::QuaternionFromAxisAngleRequest>(
            value,
            "quaternion.fromAxisAngle",
            |request| vec![arg(&request.axis), arg(&request.angle)],
        ),
        "Quaternion.fromEuler" => {
            op::<osb_api::QuaternionFromEulerRequest>(value, "quaternion.fromEuler", |request| {
                vec![arg(&request.x), arg(&request.y), arg(&request.z)]
            })
        }
        "Quaternion.length" => {
            op::<osb_api::QuaternionLengthRequest>(value, "quaternion.length", |request| {
                vec![arg(&request.quaternion)]
            })
        }
        "Quaternion.normalize" => {
            op::<osb_api::QuaternionNormalizeRequest>(value, "quaternion.normalize", |request| {
                vec![arg(&request.quaternion)]
            })
        }
        "Quaternion.toMatrix" => {
            op::<osb_api::QuaternionToMatrixRequest>(value, "quaternion.toMatrix", |request| {
                vec![arg(&request.quaternion)]
            })
        }
        "Quaternion.conjugate" => {
            op::<osb_api::QuaternionConjugateRequest>(value, "quaternion.conjugate", |request| {
                vec![arg(&request.quaternion)]
            })
        }
        "Quaternion.dot" => {
            op::<osb_api::QuaternionDotRequest>(value, "quaternion.dot", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Quaternion.multiply" => {
            op::<osb_api::QuaternionMultiplyRequest>(value, "quaternion.multiply", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }
        "Quaternion.rotateVector" => op::<osb_api::QuaternionRotateVectorRequest>(
            value,
            "quaternion.rotateVector",
            |request| vec![arg(&request.quaternion), arg(&request.vector)],
        ),
        "Quaternion.slerp" => {
            op::<osb_api::QuaternionSlerpRequest>(value, "quaternion.slerp", |request| {
                vec![arg(&request.a), arg(&request.b), arg(&request.t)]
            })
        }
        "Box2.center" => op::<osb_api::Box2CenterRequest>(value, "box.center", |request| {
            vec![arg(&request.value)]
        }),
        "Box2.size" => {
            op::<osb_api::Box2SizeRequest>(value, "box.size", |request| vec![arg(&request.value)])
        }
        "Box2.contains" => op::<osb_api::Box2ContainsRequest>(value, "box.contains", |request| {
            vec![arg(&request.value), arg(&request.point)]
        }),
        "Box2.fromCenterSize" => {
            op::<osb_api::Box2FromCenterSizeRequest>(value, "box.fromCenterSize", |request| {
                vec![arg(&request.center), arg(&request.size)]
            })
        }
        "Color.fromHsl" => op::<osb_api::ColorFromHslRequest>(value, "color.fromHsl", |request| {
            vec![arg(&request.hsl)]
        }),
        "Color.fromHsb" => op::<osb_api::ColorFromHsbRequest>(value, "color.fromHsb", |request| {
            vec![
                arg(&request.hue),
                arg(&request.saturation),
                arg(&request.brightness),
                arg(&request.alpha),
            ]
        }),
        "Color.toHsl" => op::<osb_api::ColorToHslRequest>(value, "color.toHsl", |request| {
            vec![arg(&request.color)]
        }),
        "Color.lerp" => op::<osb_api::ColorLerpRequest>(value, "color.lerp", |request| {
            vec![arg(&request.a), arg(&request.b), arg(&request.t)]
        }),
        "Color.multiplyRgb" => {
            op::<osb_api::ColorMultiplyRgbRequest>(value, "color.multiplyRgb", |request| {
                vec![arg(&request.color), arg(&request.factor)]
            })
        }
        "Color.toRgba8" => op::<osb_api::ColorToRgba8Request>(value, "color.toRgba8", |request| {
            vec![arg(&request.color)]
        }),
        "Color.named" => op::<osb_api::ColorNamedRequest>(value, "color.named", |request| {
            vec![arg(&request.name)]
        }),
        other => error_json(&format!("unknown math operation: {other}")),
    }
}

#[cfg(test)]
mod tests;

mod args;
use args::*;
mod dispatch;
use dispatch::*;
mod typed;
