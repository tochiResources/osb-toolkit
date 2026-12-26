//! Generated typed binary dispatch for stateless Math/Vector/Matrix/Quaternion/Box/Color operations.
//! Decodes each typed request directly from wire bytes before dispatching.

use super::{arg, typed_math};

fn decode_call<T: serde::de::DeserializeOwned>(
    request: &[u8],
    build: impl FnOnce(T) -> String,
) -> String {
    match crate::wire_de::decode_value_bytes::<T>(request) {
        Ok(decoded) => build(decoded),
        Err(error) => crate::error_json(&format!("invalid wire request: {error}")),
    }
}

pub(crate) fn dispatch(op_id: u32, request: &[u8]) -> Option<String> {
    Some(match op_id {
        crate::op_ids::OP_MATH_CLAMP => decode_call::<osb_api::MathClampRequest>(request, |r| {
            typed_math(r, "scalar.clamp", |request| {
                vec![arg(&request.value), arg(&request.min), arg(&request.max)]
            })
        }),
        crate::op_ids::OP_MATH_CLAMP01 => {
            decode_call::<osb_api::MathClamp01Request>(request, |r| {
                typed_math(r, "scalar.clamp01", |request| vec![arg(&request.value)])
            })
        }
        crate::op_ids::OP_MATH_LERP => decode_call::<osb_api::MathLerpRequest>(request, |r| {
            typed_math(r, "scalar.lerp", |request| {
                vec![arg(&request.a), arg(&request.b), arg(&request.t)]
            })
        }),
        crate::op_ids::OP_MATH_MAP_RANGE => {
            decode_call::<osb_api::MathMapRangeRequest>(request, |r| {
                typed_math(r, "scalar.mapRange", |request| {
                    vec![
                        arg(&request.value),
                        arg(&request.in_min),
                        arg(&request.in_max),
                        arg(&request.out_min),
                        arg(&request.out_max),
                    ]
                })
            })
        }
        crate::op_ids::OP_MATH_SMOOTHSTEP => {
            decode_call::<osb_api::MathSmoothstepRequest>(request, |r| {
                typed_math(r, "scalar.smoothstep", |request| {
                    vec![arg(&request.edge0), arg(&request.edge1), arg(&request.x)]
                })
            })
        }
        crate::op_ids::OP_MATH_DEGREES => {
            decode_call::<osb_api::MathDegreesRequest>(request, |r| {
                typed_math(r, "scalar.degrees", |request| vec![arg(&request.radians)])
            })
        }
        crate::op_ids::OP_MATH_RADIANS => {
            decode_call::<osb_api::MathRadiansRequest>(request, |r| {
                typed_math(r, "scalar.radians", |request| vec![arg(&request.degrees)])
            })
        }
        crate::op_ids::OP_MATH_ROUND_TO => {
            decode_call::<osb_api::MathRoundToRequest>(request, |r| {
                typed_math(r, "scalar.roundTo", |request| {
                    vec![arg(&request.value), arg(&request.digits)]
                })
            })
        }
        crate::op_ids::OP_MATH_SIGN => decode_call::<osb_api::MathSignRequest>(request, |r| {
            typed_math(r, "scalar.sign", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_HYPOT => decode_call::<osb_api::MathHypotRequest>(request, |r| {
            typed_math(r, "scalar.hypot", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }),
        crate::op_ids::OP_MATH_MIN => decode_call::<osb_api::MathMinRequest>(request, |r| {
            typed_math(r, "scalar.min", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }),
        crate::op_ids::OP_MATH_MAX => decode_call::<osb_api::MathMaxRequest>(request, |r| {
            typed_math(r, "scalar.max", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }),
        crate::op_ids::OP_MATH_POW => decode_call::<osb_api::MathPowRequest>(request, |r| {
            typed_math(r, "scalar.pow", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }),
        crate::op_ids::OP_MATH_ABS => decode_call::<osb_api::MathAbsRequest>(request, |r| {
            typed_math(r, "scalar.abs", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_FLOOR => decode_call::<osb_api::MathFloorRequest>(request, |r| {
            typed_math(r, "scalar.floor", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_CEIL => decode_call::<osb_api::MathCeilRequest>(request, |r| {
            typed_math(r, "scalar.ceil", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_ROUND => decode_call::<osb_api::MathRoundRequest>(request, |r| {
            typed_math(r, "scalar.round", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_SQRT => decode_call::<osb_api::MathSqrtRequest>(request, |r| {
            typed_math(r, "scalar.sqrt", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_TRUNC => decode_call::<osb_api::MathTruncRequest>(request, |r| {
            typed_math(r, "scalar.trunc", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_SIN => decode_call::<osb_api::MathSinRequest>(request, |r| {
            typed_math(r, "scalar.sin", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_COS => decode_call::<osb_api::MathCosRequest>(request, |r| {
            typed_math(r, "scalar.cos", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_TAN => decode_call::<osb_api::MathTanRequest>(request, |r| {
            typed_math(r, "scalar.tan", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_ASIN => decode_call::<osb_api::MathAsinRequest>(request, |r| {
            typed_math(r, "scalar.asin", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_ACOS => decode_call::<osb_api::MathAcosRequest>(request, |r| {
            typed_math(r, "scalar.acos", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_ATAN => decode_call::<osb_api::MathAtanRequest>(request, |r| {
            typed_math(r, "scalar.atan", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_EXP => decode_call::<osb_api::MathExpRequest>(request, |r| {
            typed_math(r, "scalar.exp", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_LOG => decode_call::<osb_api::MathLogRequest>(request, |r| {
            typed_math(r, "scalar.log", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_LOG10 => decode_call::<osb_api::MathLog10Request>(request, |r| {
            typed_math(r, "scalar.log10", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_LOG2 => decode_call::<osb_api::MathLog2Request>(request, |r| {
            typed_math(r, "scalar.log2", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_MATH_ATAN2 => decode_call::<osb_api::MathAtan2Request>(request, |r| {
            typed_math(r, "scalar.atan2", |request| {
                vec![arg(&request.y), arg(&request.x)]
            })
        }),
        crate::op_ids::OP_VECTOR2_ADD => decode_call::<osb_api::Vector2AddRequest>(request, |r| {
            typed_math(r, "vec2.add", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }),
        crate::op_ids::OP_VECTOR2_SUBTRACT => {
            decode_call::<osb_api::Vector2SubtractRequest>(request, |r| {
                typed_math(r, "vec2.subtract", |request| {
                    vec![arg(&request.a), arg(&request.b)]
                })
            })
        }
        crate::op_ids::OP_VECTOR2_MULTIPLY => {
            decode_call::<osb_api::Vector2MultiplyRequest>(request, |r| {
                typed_math(r, "vec2.multiply", |request| {
                    vec![arg(&request.a), arg(&request.b)]
                })
            })
        }
        crate::op_ids::OP_VECTOR2_SCALE => {
            decode_call::<osb_api::Vector2ScaleRequest>(request, |r| {
                typed_math(r, "vec2.scale", |request| {
                    vec![arg(&request.value), arg(&request.factor)]
                })
            })
        }
        crate::op_ids::OP_VECTOR2_DOT => decode_call::<osb_api::Vector2DotRequest>(request, |r| {
            typed_math(r, "vec2.dot", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }),
        crate::op_ids::OP_VECTOR2_LENGTH => {
            decode_call::<osb_api::Vector2LengthRequest>(request, |r| {
                typed_math(r, "vec2.length", |request| vec![arg(&request.value)])
            })
        }
        crate::op_ids::OP_VECTOR2_LENGTH_SQUARED => {
            decode_call::<osb_api::Vector2LengthSquaredRequest>(request, |r| {
                typed_math(r, "vec2.lengthSquared", |request| vec![arg(&request.value)])
            })
        }
        crate::op_ids::OP_VECTOR2_NORMALIZE => {
            decode_call::<osb_api::Vector2NormalizeRequest>(request, |r| {
                typed_math(r, "vec2.normalize", |request| vec![arg(&request.value)])
            })
        }
        crate::op_ids::OP_VECTOR2_DISTANCE => {
            decode_call::<osb_api::Vector2DistanceRequest>(request, |r| {
                typed_math(r, "vec2.distance", |request| {
                    vec![arg(&request.a), arg(&request.b)]
                })
            })
        }
        crate::op_ids::OP_VECTOR2_LERP => {
            decode_call::<osb_api::Vector2LerpRequest>(request, |r| {
                typed_math(r, "vec2.lerp", |request| {
                    vec![arg(&request.a), arg(&request.b), arg(&request.t)]
                })
            })
        }
        crate::op_ids::OP_VECTOR2_PERPENDICULAR => {
            decode_call::<osb_api::Vector2PerpendicularRequest>(request, |r| {
                typed_math(r, "vec2.perpendicular", |request| vec![arg(&request.value)])
            })
        }
        crate::op_ids::OP_VECTOR2_NEGATE => {
            decode_call::<osb_api::Vector2NegateRequest>(request, |r| {
                typed_math(r, "vec2.negate", |request| vec![arg(&request.value)])
            })
        }
        crate::op_ids::OP_VECTOR2_MIN => decode_call::<osb_api::Vector2MinRequest>(request, |r| {
            typed_math(r, "vec2.min", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }),
        crate::op_ids::OP_VECTOR2_MAX => decode_call::<osb_api::Vector2MaxRequest>(request, |r| {
            typed_math(r, "vec2.max", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }),
        crate::op_ids::OP_VECTOR2_REFLECT => {
            decode_call::<osb_api::Vector2ReflectRequest>(request, |r| {
                typed_math(r, "vec2.reflect", |request| {
                    vec![arg(&request.vector), arg(&request.normal)]
                })
            })
        }
        crate::op_ids::OP_VECTOR3_ADD => decode_call::<osb_api::Vector3AddRequest>(request, |r| {
            typed_math(r, "vec3.add", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }),
        crate::op_ids::OP_VECTOR3_SUBTRACT => {
            decode_call::<osb_api::Vector3SubtractRequest>(request, |r| {
                typed_math(r, "vec3.subtract", |request| {
                    vec![arg(&request.a), arg(&request.b)]
                })
            })
        }
        crate::op_ids::OP_VECTOR3_MULTIPLY => {
            decode_call::<osb_api::Vector3MultiplyRequest>(request, |r| {
                typed_math(r, "vec3.multiply", |request| {
                    vec![arg(&request.a), arg(&request.b)]
                })
            })
        }
        crate::op_ids::OP_VECTOR3_SCALE => {
            decode_call::<osb_api::Vector3ScaleRequest>(request, |r| {
                typed_math(r, "vec3.scale", |request| {
                    vec![arg(&request.value), arg(&request.factor)]
                })
            })
        }
        crate::op_ids::OP_VECTOR3_DOT => decode_call::<osb_api::Vector3DotRequest>(request, |r| {
            typed_math(r, "vec3.dot", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }),
        crate::op_ids::OP_VECTOR3_CROSS => {
            decode_call::<osb_api::Vector3CrossRequest>(request, |r| {
                typed_math(r, "vec3.cross", |request| {
                    vec![arg(&request.a), arg(&request.b)]
                })
            })
        }
        crate::op_ids::OP_VECTOR3_LENGTH => {
            decode_call::<osb_api::Vector3LengthRequest>(request, |r| {
                typed_math(r, "vec3.length", |request| vec![arg(&request.value)])
            })
        }
        crate::op_ids::OP_VECTOR3_NORMALIZE => {
            decode_call::<osb_api::Vector3NormalizeRequest>(request, |r| {
                typed_math(r, "vec3.normalize", |request| vec![arg(&request.value)])
            })
        }
        crate::op_ids::OP_VECTOR3_LERP => {
            decode_call::<osb_api::Vector3LerpRequest>(request, |r| {
                typed_math(r, "vec3.lerp", |request| {
                    vec![arg(&request.a), arg(&request.b), arg(&request.t)]
                })
            })
        }
        crate::op_ids::OP_VECTOR3_NEGATE => {
            decode_call::<osb_api::Vector3NegateRequest>(request, |r| {
                typed_math(r, "vec3.negate", |request| vec![arg(&request.value)])
            })
        }
        crate::op_ids::OP_VECTOR3_XY => decode_call::<osb_api::Vector3XyRequest>(request, |r| {
            typed_math(r, "vec3.xy", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_VECTOR4_ADD => decode_call::<osb_api::Vector4AddRequest>(request, |r| {
            typed_math(r, "vec4.add", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }),
        crate::op_ids::OP_VECTOR4_SUBTRACT => {
            decode_call::<osb_api::Vector4SubtractRequest>(request, |r| {
                typed_math(r, "vec4.subtract", |request| {
                    vec![arg(&request.a), arg(&request.b)]
                })
            })
        }
        crate::op_ids::OP_VECTOR4_SCALE => {
            decode_call::<osb_api::Vector4ScaleRequest>(request, |r| {
                typed_math(r, "vec4.scale", |request| {
                    vec![arg(&request.value), arg(&request.factor)]
                })
            })
        }
        crate::op_ids::OP_VECTOR4_DOT => decode_call::<osb_api::Vector4DotRequest>(request, |r| {
            typed_math(r, "vec4.dot", |request| {
                vec![arg(&request.a), arg(&request.b)]
            })
        }),
        crate::op_ids::OP_VECTOR4_LENGTH => {
            decode_call::<osb_api::Vector4LengthRequest>(request, |r| {
                typed_math(r, "vec4.length", |request| vec![arg(&request.value)])
            })
        }
        crate::op_ids::OP_VECTOR4_NORMALIZE => {
            decode_call::<osb_api::Vector4NormalizeRequest>(request, |r| {
                typed_math(r, "vec4.normalize", |request| vec![arg(&request.value)])
            })
        }
        crate::op_ids::OP_MATRIX4_IDENTITY => {
            decode_call::<osb_api::Matrix4IdentityRequest>(request, |r| {
                typed_math(r, "matrix.identity", |_request| vec![])
            })
        }
        crate::op_ids::OP_MATRIX4_MULTIPLY => {
            decode_call::<osb_api::Matrix4MultiplyRequest>(request, |r| {
                typed_math(r, "matrix.multiply", |request| {
                    vec![arg(&request.a), arg(&request.b)]
                })
            })
        }
        crate::op_ids::OP_MATRIX4_TRANSPOSE => {
            decode_call::<osb_api::Matrix4TransposeRequest>(request, |r| {
                typed_math(r, "matrix.transpose", |request| vec![arg(&request.value)])
            })
        }
        crate::op_ids::OP_MATRIX4_DETERMINANT => {
            decode_call::<osb_api::Matrix4DeterminantRequest>(request, |r| {
                typed_math(r, "matrix.determinant", |request| vec![arg(&request.value)])
            })
        }
        crate::op_ids::OP_MATRIX4_TRANSLATION => {
            decode_call::<osb_api::Matrix4TranslationRequest>(request, |r| {
                typed_math(r, "matrix.translation", |request| {
                    vec![arg(&request.translation)]
                })
            })
        }
        crate::op_ids::OP_MATRIX4_SCALE => {
            decode_call::<osb_api::Matrix4ScaleRequest>(request, |r| {
                typed_math(r, "matrix.scale", |request| vec![arg(&request.scale)])
            })
        }
        crate::op_ids::OP_MATRIX4_ROTATION_X => {
            decode_call::<osb_api::Matrix4RotationXRequest>(request, |r| {
                typed_math(r, "matrix.rotationX", |request| vec![arg(&request.angle)])
            })
        }
        crate::op_ids::OP_MATRIX4_ROTATION_Y => {
            decode_call::<osb_api::Matrix4RotationYRequest>(request, |r| {
                typed_math(r, "matrix.rotationY", |request| vec![arg(&request.angle)])
            })
        }
        crate::op_ids::OP_MATRIX4_ROTATION_Z => {
            decode_call::<osb_api::Matrix4RotationZRequest>(request, |r| {
                typed_math(r, "matrix.rotationZ", |request| vec![arg(&request.angle)])
            })
        }
        crate::op_ids::OP_MATRIX4_FROM_EULER => {
            decode_call::<osb_api::Matrix4FromEulerRequest>(request, |r| {
                typed_math(r, "matrix.fromEuler", |request| {
                    vec![arg(&request.x), arg(&request.y), arg(&request.z)]
                })
            })
        }
        crate::op_ids::OP_MATRIX4_FROM_QUATERNION => {
            decode_call::<osb_api::Matrix4FromQuaternionRequest>(request, |r| {
                typed_math(r, "matrix.fromQuaternion", |request| {
                    vec![arg(&request.quaternion)]
                })
            })
        }
        crate::op_ids::OP_MATRIX4_TRANSFORM_POINT => {
            decode_call::<osb_api::Matrix4TransformPointRequest>(request, |r| {
                typed_math(r, "matrix.transformPoint", |request| {
                    vec![arg(&request.matrix), arg(&request.point)]
                })
            })
        }
        crate::op_ids::OP_MATRIX4_TRANSFORM_VECTOR => {
            decode_call::<osb_api::Matrix4TransformVectorRequest>(request, |r| {
                typed_math(r, "matrix.transformVector", |request| {
                    vec![arg(&request.matrix), arg(&request.vector)]
                })
            })
        }
        crate::op_ids::OP_MATRIX4_LOOK_AT => {
            decode_call::<osb_api::Matrix4LookAtRequest>(request, |r| {
                typed_math(r, "matrix.lookAt", |request| {
                    vec![arg(&request.eye), arg(&request.target), arg(&request.up)]
                })
            })
        }
        crate::op_ids::OP_MATRIX4_PERSPECTIVE => {
            decode_call::<osb_api::Matrix4PerspectiveRequest>(request, |r| {
                typed_math(r, "matrix.perspective", |request| {
                    vec![
                        arg(&request.fov_y),
                        arg(&request.aspect),
                        arg(&request.near),
                        arg(&request.far),
                    ]
                })
            })
        }
        crate::op_ids::OP_MATRIX4_ORTHOGRAPHIC => {
            decode_call::<osb_api::Matrix4OrthographicRequest>(request, |r| {
                typed_math(r, "matrix.orthographic", |request| {
                    vec![
                        arg(&request.left),
                        arg(&request.right),
                        arg(&request.bottom),
                        arg(&request.top),
                        arg(&request.near),
                        arg(&request.far),
                    ]
                })
            })
        }
        crate::op_ids::OP_QUATERNION_IDENTITY => {
            decode_call::<osb_api::QuaternionIdentityRequest>(request, |r| {
                typed_math(r, "quaternion.identity", |_request| vec![])
            })
        }
        crate::op_ids::OP_QUATERNION_FROM_AXIS_ANGLE => {
            decode_call::<osb_api::QuaternionFromAxisAngleRequest>(request, |r| {
                typed_math(r, "quaternion.fromAxisAngle", |request| {
                    vec![arg(&request.axis), arg(&request.angle)]
                })
            })
        }
        crate::op_ids::OP_QUATERNION_FROM_EULER => {
            decode_call::<osb_api::QuaternionFromEulerRequest>(request, |r| {
                typed_math(r, "quaternion.fromEuler", |request| {
                    vec![arg(&request.x), arg(&request.y), arg(&request.z)]
                })
            })
        }
        crate::op_ids::OP_QUATERNION_LENGTH => {
            decode_call::<osb_api::QuaternionLengthRequest>(request, |r| {
                typed_math(r, "quaternion.length", |request| {
                    vec![arg(&request.quaternion)]
                })
            })
        }
        crate::op_ids::OP_QUATERNION_NORMALIZE => {
            decode_call::<osb_api::QuaternionNormalizeRequest>(request, |r| {
                typed_math(r, "quaternion.normalize", |request| {
                    vec![arg(&request.quaternion)]
                })
            })
        }
        crate::op_ids::OP_QUATERNION_TO_MATRIX => {
            decode_call::<osb_api::QuaternionToMatrixRequest>(request, |r| {
                typed_math(r, "quaternion.toMatrix", |request| {
                    vec![arg(&request.quaternion)]
                })
            })
        }
        crate::op_ids::OP_QUATERNION_CONJUGATE => {
            decode_call::<osb_api::QuaternionConjugateRequest>(request, |r| {
                typed_math(r, "quaternion.conjugate", |request| {
                    vec![arg(&request.quaternion)]
                })
            })
        }
        crate::op_ids::OP_QUATERNION_DOT => {
            decode_call::<osb_api::QuaternionDotRequest>(request, |r| {
                typed_math(r, "quaternion.dot", |request| {
                    vec![arg(&request.a), arg(&request.b)]
                })
            })
        }
        crate::op_ids::OP_QUATERNION_MULTIPLY => {
            decode_call::<osb_api::QuaternionMultiplyRequest>(request, |r| {
                typed_math(r, "quaternion.multiply", |request| {
                    vec![arg(&request.a), arg(&request.b)]
                })
            })
        }
        crate::op_ids::OP_QUATERNION_ROTATE_VECTOR => {
            decode_call::<osb_api::QuaternionRotateVectorRequest>(request, |r| {
                typed_math(r, "quaternion.rotateVector", |request| {
                    vec![arg(&request.quaternion), arg(&request.vector)]
                })
            })
        }
        crate::op_ids::OP_QUATERNION_SLERP => {
            decode_call::<osb_api::QuaternionSlerpRequest>(request, |r| {
                typed_math(r, "quaternion.slerp", |request| {
                    vec![arg(&request.a), arg(&request.b), arg(&request.t)]
                })
            })
        }
        crate::op_ids::OP_BOX2_CENTER => decode_call::<osb_api::Box2CenterRequest>(request, |r| {
            typed_math(r, "box.center", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_BOX2_SIZE => decode_call::<osb_api::Box2SizeRequest>(request, |r| {
            typed_math(r, "box.size", |request| vec![arg(&request.value)])
        }),
        crate::op_ids::OP_BOX2_CONTAINS => {
            decode_call::<osb_api::Box2ContainsRequest>(request, |r| {
                typed_math(r, "box.contains", |request| {
                    vec![arg(&request.value), arg(&request.point)]
                })
            })
        }
        crate::op_ids::OP_BOX2_FROM_CENTER_SIZE => {
            decode_call::<osb_api::Box2FromCenterSizeRequest>(request, |r| {
                typed_math(r, "box.fromCenterSize", |request| {
                    vec![arg(&request.center), arg(&request.size)]
                })
            })
        }
        crate::op_ids::OP_COLOR_FROM_HSL => {
            decode_call::<osb_api::ColorFromHslRequest>(request, |r| {
                typed_math(r, "color.fromHsl", |request| vec![arg(&request.hsl)])
            })
        }
        crate::op_ids::OP_COLOR_FROM_HSB => {
            decode_call::<osb_api::ColorFromHsbRequest>(request, |r| {
                typed_math(r, "color.fromHsb", |request| {
                    vec![
                        arg(&request.hue),
                        arg(&request.saturation),
                        arg(&request.brightness),
                        arg(&request.alpha),
                    ]
                })
            })
        }
        crate::op_ids::OP_COLOR_TO_HSL => decode_call::<osb_api::ColorToHslRequest>(request, |r| {
            typed_math(r, "color.toHsl", |request| vec![arg(&request.color)])
        }),
        crate::op_ids::OP_COLOR_LERP => decode_call::<osb_api::ColorLerpRequest>(request, |r| {
            typed_math(r, "color.lerp", |request| {
                vec![arg(&request.a), arg(&request.b), arg(&request.t)]
            })
        }),
        crate::op_ids::OP_COLOR_MULTIPLY_RGB => {
            decode_call::<osb_api::ColorMultiplyRgbRequest>(request, |r| {
                typed_math(r, "color.multiplyRgb", |request| {
                    vec![arg(&request.color), arg(&request.factor)]
                })
            })
        }
        crate::op_ids::OP_COLOR_TO_RGBA8 => {
            decode_call::<osb_api::ColorToRgba8Request>(request, |r| {
                typed_math(r, "color.toRgba8", |request| vec![arg(&request.color)])
            })
        }
        crate::op_ids::OP_COLOR_NAMED => decode_call::<osb_api::ColorNamedRequest>(request, |r| {
            typed_math(r, "color.named", |request| vec![arg(&request.name)])
        }),
        _ => return None,
    })
}
