//! Typed stateless `Math` helpers: scalar, vector, matrix, quaternion, box and
//! color operations exposed as dedicated wire requests/results instead of a
//! generic name/args dispatcher.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::ColorName;
use crate::image_gen::RgbaColor;
use crate::math::{Box2, Color4, Matrix4, Quaternion, Vector2, Vector3, Vector4};

/// A single 4D vector value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Vector4Result {
    /// The computed result.
    pub value: Vector4,
}

/// A single 4x4 matrix value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Matrix4Result {
    /// The computed result.
    pub value: Matrix4,
}

/// A single quaternion value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct QuaternionResult {
    /// The computed result.
    pub value: Quaternion,
}

/// A single 2D box value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Box2Result {
    /// The computed result.
    pub value: Box2,
}

/// A single 8-bit RGBA color value.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct RgbaColorResult {
    /// The computed result.
    pub value: RgbaColor,
}

mod scalar;
pub use scalar::*;
mod vector;
pub use vector::*;
mod transform;
pub use transform::*;
