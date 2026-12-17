import { execSync } from 'node:child_process';
import { cpSync, mkdtempSync, readFileSync, rmSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { emitRustOsbClient } from '../osb_client';
import { restructureRustGenerated } from '../post-process/structure';
import { root, runGenerator, targets } from '../shared';

/** Generates the Rust SDK models (the client/runtime are hand-written). */
export function generateRust(): void {
  const out = mkdtempSync(join(tmpdir(), 'osbtk-ogen-rust-'));
  try {
    runGenerator({
      out,
      generator: 'rust',
      globalProperty: 'models,supportingFiles',
      additionalProperties: 'packageName=osb_sdk,packageVersion=0.1.0,hideGenerationTimestamp=true',
    });

    // Only the generated models are used; `lib.rs`/`client.rs`/`runtime.rs`
    // are hand-written and live beside them.
    rmSync(targets.rust, { recursive: true, force: true });
    cpSync(join(out, 'src', 'models'), targets.rust, { recursive: true });
    // Read-only model fields are always populated by the runtime. Keep them
    // deserializable when absent from user-authored request values.
    const spec = JSON.parse(
      readFileSync(join(root, 'packages', 'openapi', 'osbtk.openapi.json'), 'utf8')
    ) as {
      components: {
        schemas: Record<string, { properties?: Record<string, { readOnly?: boolean }> }>;
      };
    };
    for (const [schemaName, schema] of Object.entries(spec.components.schemas)) {
      const readOnly = Object.entries(schema.properties ?? {})
        .filter(([, property]) => property.readOnly)
        .map(([name]) => name);
      if (readOnly.length === 0) continue;
      const snakeName = schemaName
        .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
        .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
        .toLowerCase();
      const path = join(targets.rust, `${snakeName}.rs`);
      let text = readFileSync(path, 'utf8');
      for (const property of readOnly) {
        const definition = schema.properties?.[property] as { default?: unknown } | undefined;
        const rawDefault = definition?.default;
        const fallback =
          rawDefault === undefined
            ? 'Default::default()'
            : typeof rawDefault === 'string'
              ? `${JSON.stringify(rawDefault)}.to_string()`
              : String(rawDefault);
        const field = property
          .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
          .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
          .toLowerCase();
        // Read-only fields are omitted from serialized request models but
        // remain deserializable (and defaulted) for runtime responses.
        text = text.replace(
          new RegExp(`#\\[serde\\(rename = "${property}"(?:, default)?\\)\\]`),
          `#[serde(rename = "${property}", default, skip_serializing)]`
        );
        // Constructors only take authorable required fields; read-only fields
        // use their schema default.
        const newStart = text.indexOf('    pub fn new(');
        if (newStart >= 0) {
          const open = text.indexOf('(', newStart);
          const close = text.indexOf(')', open);
          if (open >= 0 && close > open) {
            const source = text.slice(open + 1, close);
            const parts: string[] = [];
            let depth = 0;
            let start = 0;
            for (let index = 0; index < source.length; index++) {
              const char = source[index]!;
              if (char === '<' || char === '(' || char === '[') depth++;
              else if (char === '>' || char === ')' || char === ']') depth--;
              else if (char === ',' && depth === 0) {
                parts.push(source.slice(start, index));
                start = index + 1;
              }
            }
            parts.push(source.slice(start));
            const kept = parts.filter(param => !new RegExp(`^\\s*${field}\\s*:`).test(param));
            text = `${text.slice(0, open + 1)}${kept
              .map(param => param.trim())
              .filter(Boolean)
              .join(', ')}${text.slice(close)}`;
          }
        }
        text = text.replace(
          new RegExp(`^(\\s*)${field},\\r?\\n`, 'm'),
          `$1${field}: ${fallback},\n`
        );
      }
      writeFileSync(path, text, 'utf8');
    }

    // Child unions accept their branch models directly through `From`.
    for (const [union, node] of [
      ['Node2dChild', 'Node2d'],
      ['Node3dChild', 'Node3d'],
    ] as const) {
      const childPath = join(
        targets.rust,
        `${union.replace(/([a-z0-9])([A-Z])/g, '$1_$2').toLowerCase()}.rs`
      );
      const childText = readFileSync(childPath, 'utf8');
      if (!childText.includes('impl From<models::StoryboardSprite>')) {
        const additions = `
impl From<models::StoryboardSprite> for ${union} {
    fn from(value: models::StoryboardSprite) -> Self {
        Self::StoryboardSprite(Box::new(value))
    }
}

impl From<models::StoryboardLayer> for ${union} {
    fn from(value: models::StoryboardLayer) -> Self {
        Self::StoryboardLayer(Box::new(value))
    }
}

impl From<models::${node}> for ${union} {
    fn from(value: models::${node}) -> Self {
        Self::${node}(Box::new(value))
    }
}
`;
        writeFileSync(childPath, `${childText}${additions}`, 'utf8');
      }
    }

    // Typed command endpoint values need ergonomic constructors because the
    // generated discriminated `oneOf` inner `Kind` enums are module-private.
    const appendOnce = (fileName: string, marker: string, addition: string): void => {
      const filePath = join(targets.rust, fileName);
      const current = readFileSync(filePath, 'utf8');
      if (current.includes(marker)) return;
      writeFileSync(filePath, `${current.replace(/\s*$/, '\n')}${addition}`, 'utf8');
    };
    appendOnce(
      'baked_value_scalar.rs',
      'pub fn scalar(value: f64)',
      `
impl BakedValueScalar {
    /// Builds a scalar command value.
    pub fn scalar(value: f64) -> Self {
        Self { kind: Kind::Scalar, value }
    }
}
`
    );
    appendOnce(
      'baked_value_vector2.rs',
      'pub fn vector2(value: models::Vector2)',
      `
impl BakedValueVector2 {
    /// Builds a 2D vector command value.
    pub fn vector2(value: models::Vector2) -> Self {
        Self { kind: Kind::Vector2, value: Box::new(value) }
    }
}
`
    );
    appendOnce(
      'command_value_scalar.rs',
      'pub fn scalar(value: f64)',
      `
impl CommandValueScalar {
    /// Builds a scalar command value.
    pub fn scalar(value: f64) -> Self {
        Self { kind: Kind::Scalar, value }
    }
}
`
    );
    appendOnce(
      'command_value_vector2.rs',
      'pub fn vector2(value: models::Vector2)',
      `
impl CommandValueVector2 {
    /// Builds a 2D vector command value.
    pub fn vector2(value: models::Vector2) -> Self {
        Self { kind: Kind::Vector2, value: Box::new(value) }
    }
}
`
    );
    appendOnce(
      'command_value_color.rs',
      'pub fn color(value: models::Color4)',
      `
impl CommandValueColor {
    /// Builds a color command value.
    pub fn color(value: models::Color4) -> Self {
        Self { kind: Kind::Color, value: Box::new(value) }
    }
}
`
    );
    appendOnce(
      'command_value_parameter.rs',
      'pub fn parameter(value: models::ParameterValue)',
      `
impl CommandValueParameter {
    /// Builds a parameter command value.
    pub fn parameter(value: models::ParameterValue) -> Self {
        Self { kind: Kind::Parameter, value: Box::new(value) }
    }
}
`
    );
    appendOnce(
      'command_value_none.rs',
      'pub fn none()',
      `
impl CommandValueNone {
    /// Builds an absent command value.
    pub fn none() -> Self {
        Self { kind: Kind::None }
    }
}
`
    );
    appendOnce(
      'command_value.rs',
      'pub fn scalar(value: f64) -> Self',
      `
impl CommandValue {
    /// Builds a scalar command value.
    pub fn scalar(value: f64) -> Self {
        Self::CommandValueScalar(Box::new(models::CommandValueScalar::scalar(value)))
    }

    /// Builds a 2D vector command value.
    pub fn vector2(value: models::Vector2) -> Self {
        Self::CommandValueVector2(Box::new(models::CommandValueVector2::vector2(value)))
    }

    /// Builds a color command value.
    pub fn color(value: models::Color4) -> Self {
        Self::CommandValueColor(Box::new(models::CommandValueColor::color(value)))
    }

    /// Builds a parameter command value.
    pub fn parameter(value: models::ParameterValue) -> Self {
        Self::CommandValueParameter(Box::new(models::CommandValueParameter::parameter(value)))
    }

    /// Builds an absent command value.
    pub fn none() -> Self {
        Self::CommandValueNone(Box::new(models::CommandValueNone::none()))
    }
}

impl From<f64> for CommandValue {
    fn from(value: f64) -> Self {
        Self::scalar(value)
    }
}

impl From<models::Vector2> for CommandValue {
    fn from(value: models::Vector2) -> Self {
        Self::vector2(value)
    }
}

impl From<models::Color4> for CommandValue {
    fn from(value: models::Color4) -> Self {
        Self::color(value)
    }
}
`
    );

    // Easing models need default intensities and ergonomic constructors.
    writeFileSync(
      join(targets.rust, 'cubic_bezier_easing.rs'),
      `use serde::{Deserialize, Serialize};

/// A CSS-style cubic-bezier easing with an intensity about linear.
#[derive(Clone, Debug, PartialEq, Serialize, Deserialize)]
pub struct CubicBezierEasing {
    /// How strong the easing should be (\`1\` leaves the curve unchanged).
    #[serde(default = "default_cubic_bezier_intensity", skip_serializing_if = "is_default_cubic_bezier_intensity")]
    pub intensity: f64,
    /// The first control point's x coordinate.
    pub x1: f64,
    /// The second control point's y coordinate.
    pub y1: f64,
    /// The second control point's x coordinate.
    pub x2: f64,
    /// The second control point's y coordinate.
    pub y2: f64,
}

fn default_cubic_bezier_intensity() -> f64 {
    2.0
}

fn is_default_cubic_bezier_intensity(value: &f64) -> bool {
    (*value - default_cubic_bezier_intensity()).abs() < f64::EPSILON
}

impl Default for CubicBezierEasing {
    fn default() -> Self {
        Self::new(0.0, 0.0, 1.0, 1.0)
    }
}

impl CubicBezierEasing {
    /// Creates a cubic-bezier easing from its four control-point coordinates with intensity 2.
    pub fn new(x1: f64, y1: f64, x2: f64, y2: f64) -> Self {
        Self {
            intensity: default_cubic_bezier_intensity(),
            x1,
            y1,
            x2,
            y2,
        }
    }

    /// Creates a cubic-bezier easing with an explicit intensity.
    pub fn with_intensity(x1: f64, y1: f64, x2: f64, y2: f64, intensity: f64) -> Self {
        Self { intensity, x1, y1, x2, y2 }
    }
}
`
    );
    writeFileSync(
      join(targets.rust, 'easing.rs'),
      `use crate::models;
use serde::{Deserialize, Serialize};

/// A named easing wrapper with an intensity multiplier.
#[derive(Clone, Debug, PartialEq, Serialize, Deserialize)]
pub struct Easing {
    /// How strong the easing should be (\`1\` leaves the easing unchanged).
    #[serde(default = "default_named_easing_intensity", skip_serializing_if = "is_default_named_easing_intensity")]
    pub intensity: f64,
    /// The named easing function.
    #[serde(default)]
    pub value: models::OsbEasing,
}

fn default_named_easing_intensity() -> f64 {
    1.0
}

fn is_default_named_easing_intensity(value: &f64) -> bool {
    (*value - default_named_easing_intensity()).abs() < f64::EPSILON
}

impl Default for Easing {
    fn default() -> Self {
        Self::new(models::OsbEasing::default())
    }
}

impl Easing {
    /// Creates a named easing wrapper with the default intensity.
    pub fn new(value: models::OsbEasing) -> Self {
        Self {
            intensity: default_named_easing_intensity(),
            value,
        }
    }

    /// Creates a named easing wrapper with an explicit intensity.
    pub fn with_intensity(value: models::OsbEasing, intensity: f64) -> Self {
        Self { intensity, value }
    }
}
`
    );
    writeFileSync(
      join(targets.rust, 'easing_value.rs'),
      `use crate::models;
use serde::{Deserialize, Serialize};

/// The easing accepted by storyboard commands: a named easing or a custom
/// CSS-style cubic-bezier curve.
#[derive(Clone, Debug, PartialEq, Serialize, Deserialize)]
#[serde(untagged)]
pub enum EasingValue {
    /// A named osu! storyboard easing.
    EasingValueOsbEasing(models::OsbEasing),
    /// A CSS-style cubic-bezier curve.
    EasingValueCubicBezier(Box<models::CubicBezierEasing>),
    /// A named easing with an intensity multiplier.
    EasingValueEasing(Box<models::Easing>),
}

impl Default for EasingValue {
    fn default() -> Self {
        Self::EasingValueOsbEasing(models::OsbEasing::default())
    }
}

impl From<models::OsbEasing> for EasingValue {
    fn from(value: models::OsbEasing) -> Self {
        Self::EasingValueOsbEasing(value)
    }
}

impl From<models::CubicBezierEasing> for EasingValue {
    fn from(value: models::CubicBezierEasing) -> Self {
        Self::EasingValueCubicBezier(Box::new(value))
    }
}

impl From<models::Easing> for EasingValue {
    fn from(value: models::Easing) -> Self {
        Self::EasingValueEasing(Box::new(value))
    }
}
`
    );

    // OpenTK.Mathematics-style convenience constructors, fields and operations
    // on the contract math models.
    const appendModel = (fileName: string, marker: string, addition: string): void => {
      const filePath = join(targets.rust, fileName);
      const current = readFileSync(filePath, 'utf8');
      if (current.includes(marker)) return;
      writeFileSync(filePath, `${current.replace(/\s*$/, '\n')}${addition}`, 'utf8');
    };
    appendModel(
      'vector2.rs',
      'pub const ZERO: Self',
      `
impl Vector2 {
    pub const ZERO: Self = Self { x: 0.0, y: 0.0 };
    pub const ONE: Self = Self { x: 1.0, y: 1.0 };
    pub const UNIT_X: Self = Self { x: 1.0, y: 0.0 };
    pub const UNIT_Y: Self = Self { x: 0.0, y: 1.0 };

    /// Creates a vector with all components set to \`value\`.
    pub fn from_scalar(value: f64) -> Self {
        Self { x: value, y: value }
    }

    pub fn length(self) -> f64 {
        (self.x * self.x + self.y * self.y).sqrt()
    }

    pub fn length_squared(self) -> f64 {
        self.x * self.x + self.y * self.y
    }

    pub fn dot(self, other: Self) -> f64 {
        self.x * other.x + self.y * other.y
    }

    pub fn distance(self, other: Self) -> f64 {
        (self - other).length()
    }

    pub fn normalized(self) -> Self {
        let length = self.length();
        if length == 0.0 { self } else { self / length }
    }

    pub fn normalize(&mut self) {
        *self = self.normalized();
    }

    pub fn lerp(self, other: Self, amount: f64) -> Self {
        Self::new(
            self.x + (other.x - self.x) * amount,
            self.y + (other.y - self.y) * amount,
        )
    }

    pub fn perpendicular(self) -> Self {
        Self::new(-self.y, self.x)
    }

    pub fn clamp(self, min: Self, max: Self) -> Self {
        Self::new(self.x.clamp(min.x, max.x), self.y.clamp(min.y, max.y))
    }

    pub fn min(self, other: Self) -> Self {
        Self::new(self.x.min(other.x), self.y.min(other.y))
    }

    pub fn max(self, other: Self) -> Self {
        Self::new(self.x.max(other.x), self.y.max(other.y))
    }
}

impl std::ops::Add for Vector2 {
    type Output = Self;
    fn add(self, rhs: Self) -> Self { Self::new(self.x + rhs.x, self.y + rhs.y) }
}
impl std::ops::Sub for Vector2 {
    type Output = Self;
    fn sub(self, rhs: Self) -> Self { Self::new(self.x - rhs.x, self.y - rhs.y) }
}
impl std::ops::Mul<f64> for Vector2 {
    type Output = Self;
    fn mul(self, rhs: f64) -> Self { Self::new(self.x * rhs, self.y * rhs) }
}
impl std::ops::Mul<Vector2> for Vector2 {
    type Output = Self;
    fn mul(self, rhs: Self) -> Self { Self::new(self.x * rhs.x, self.y * rhs.y) }
}
impl std::ops::Div<f64> for Vector2 {
    type Output = Self;
    fn div(self, rhs: f64) -> Self { Self::new(self.x / rhs, self.y / rhs) }
}
impl std::ops::Neg for Vector2 {
    type Output = Self;
    fn neg(self) -> Self { Self::new(-self.x, -self.y) }
}
`
    );
    appendModel(
      'vector3.rs',
      'pub const UNIT_Z: Self',
      `
impl Vector3 {
    pub const ZERO: Self = Self { x: 0.0, y: 0.0, z: 0.0 };
    pub const ONE: Self = Self { x: 1.0, y: 1.0, z: 1.0 };
    pub const UNIT_X: Self = Self { x: 1.0, y: 0.0, z: 0.0 };
    pub const UNIT_Y: Self = Self { x: 0.0, y: 1.0, z: 0.0 };
    pub const UNIT_Z: Self = Self { x: 0.0, y: 0.0, z: 1.0 };

    pub fn from_scalar(value: f64) -> Self {
        Self { x: value, y: value, z: value }
    }

    pub fn length(self) -> f64 {
        (self.x * self.x + self.y * self.y + self.z * self.z).sqrt()
    }

    pub fn length_squared(self) -> f64 {
        self.x * self.x + self.y * self.y + self.z * self.z
    }

    pub fn dot(self, other: Self) -> f64 {
        self.x * other.x + self.y * other.y + self.z * other.z
    }

    pub fn cross(self, other: Self) -> Self {
        Self::new(
            self.y * other.z - self.z * other.y,
            self.z * other.x - self.x * other.z,
            self.x * other.y - self.y * other.x,
        )
    }

    pub fn distance(self, other: Self) -> f64 {
        (self - other).length()
    }

    pub fn normalized(self) -> Self {
        let length = self.length();
        if length == 0.0 { self } else { self / length }
    }

    pub fn normalize(&mut self) {
        *self = self.normalized();
    }

    pub fn lerp(self, other: Self, amount: f64) -> Self {
        Self::new(
            self.x + (other.x - self.x) * amount,
            self.y + (other.y - self.y) * amount,
            self.z + (other.z - self.z) * amount,
        )
    }

    pub fn clamp(self, min: Self, max: Self) -> Self {
        Self::new(
            self.x.clamp(min.x, max.x),
            self.y.clamp(min.y, max.y),
            self.z.clamp(min.z, max.z),
        )
    }

    pub fn min(self, other: Self) -> Self {
        Self::new(self.x.min(other.x), self.y.min(other.y), self.z.min(other.z))
    }

    pub fn max(self, other: Self) -> Self {
        Self::new(self.x.max(other.x), self.y.max(other.y), self.z.max(other.z))
    }
}

impl std::ops::Add for Vector3 {
    type Output = Self;
    fn add(self, rhs: Self) -> Self { Self::new(self.x + rhs.x, self.y + rhs.y, self.z + rhs.z) }
}
impl std::ops::Sub for Vector3 {
    type Output = Self;
    fn sub(self, rhs: Self) -> Self { Self::new(self.x - rhs.x, self.y - rhs.y, self.z - rhs.z) }
}
impl std::ops::Mul<f64> for Vector3 {
    type Output = Self;
    fn mul(self, rhs: f64) -> Self { Self::new(self.x * rhs, self.y * rhs, self.z * rhs) }
}
impl std::ops::Mul<Vector3> for Vector3 {
    type Output = Self;
    fn mul(self, rhs: Self) -> Self { Self::new(self.x * rhs.x, self.y * rhs.y, self.z * rhs.z) }
}
impl std::ops::Div<f64> for Vector3 {
    type Output = Self;
    fn div(self, rhs: f64) -> Self { Self::new(self.x / rhs, self.y / rhs, self.z / rhs) }
}
impl std::ops::Neg for Vector3 {
    type Output = Self;
    fn neg(self) -> Self { Self::new(-self.x, -self.y, -self.z) }
}
`
    );
    appendModel(
      'vector4.rs',
      'pub const UNIT_W: Self',
      `
impl Vector4 {
    pub const ZERO: Self = Self { x: 0.0, y: 0.0, z: 0.0, w: 0.0 };
    pub const ONE: Self = Self { x: 1.0, y: 1.0, z: 1.0, w: 1.0 };
    pub const UNIT_X: Self = Self { x: 1.0, y: 0.0, z: 0.0, w: 0.0 };
    pub const UNIT_Y: Self = Self { x: 0.0, y: 1.0, z: 0.0, w: 0.0 };
    pub const UNIT_Z: Self = Self { x: 0.0, y: 0.0, z: 1.0, w: 0.0 };
    pub const UNIT_W: Self = Self { x: 0.0, y: 0.0, z: 0.0, w: 1.0 };

    pub fn from_scalar(value: f64) -> Self {
        Self { x: value, y: value, z: value, w: value }
    }

    pub fn length(self) -> f64 {
        (self.x * self.x + self.y * self.y + self.z * self.z + self.w * self.w).sqrt()
    }

    pub fn length_squared(self) -> f64 {
        self.x * self.x + self.y * self.y + self.z * self.z + self.w * self.w
    }

    pub fn dot(self, other: Self) -> f64 {
        self.x * other.x + self.y * other.y + self.z * other.z + self.w * other.w
    }

    pub fn distance(self, other: Self) -> f64 {
        (self - other).length()
    }

    pub fn normalized(self) -> Self {
        let length = self.length();
        if length == 0.0 { self } else { self / length }
    }

    pub fn normalize(&mut self) {
        *self = self.normalized();
    }

    pub fn lerp(self, other: Self, amount: f64) -> Self {
        Self::new(
            self.x + (other.x - self.x) * amount,
            self.y + (other.y - self.y) * amount,
            self.z + (other.z - self.z) * amount,
            self.w + (other.w - self.w) * amount,
        )
    }
}

impl std::ops::Add for Vector4 {
    type Output = Self;
    fn add(self, rhs: Self) -> Self { Self::new(self.x + rhs.x, self.y + rhs.y, self.z + rhs.z, self.w + rhs.w) }
}
impl std::ops::Sub for Vector4 {
    type Output = Self;
    fn sub(self, rhs: Self) -> Self { Self::new(self.x - rhs.x, self.y - rhs.y, self.z - rhs.z, self.w - rhs.w) }
}
impl std::ops::Mul<f64> for Vector4 {
    type Output = Self;
    fn mul(self, rhs: f64) -> Self { Self::new(self.x * rhs, self.y * rhs, self.z * rhs, self.w * rhs) }
}
impl std::ops::Div<f64> for Vector4 {
    type Output = Self;
    fn div(self, rhs: f64) -> Self { Self::new(self.x / rhs, self.y / rhs, self.z / rhs, self.w / rhs) }
}
impl std::ops::Neg for Vector4 {
    type Output = Self;
    fn neg(self) -> Self { Self::new(-self.x, -self.y, -self.z, -self.w) }
}
`
    );
    appendModel(
      'box2.rs',
      'pub fn from_center_size',
      `
impl Box2 {
    pub const ZERO: Self = Self {
        max: models::Vector2::ZERO,
        min: models::Vector2::ZERO,
    };

    pub fn from_points(points: &[models::Vector2]) -> Self {
        if points.is_empty() {
            return Self::ZERO;
        }
        let mut min = points[0];
        let mut max = points[0];
        for point in points.iter().skip(1) {
            min = min.min(*point);
            max = max.max(*point);
        }
        Self::new(max, min)
    }

    pub fn from_center_size(center: models::Vector2, size: models::Vector2) -> Self {
        let half = size * 0.5;
        Self::new(center + half, center - half)
    }

    pub fn width(self) -> f64 { self.max.x - self.min.x }
    pub fn height(self) -> f64 { self.max.y - self.min.y }
    pub fn size(self) -> models::Vector2 { self.max - self.min }
    pub fn half_size(self) -> models::Vector2 { self.size() * 0.5 }
    pub fn center(self) -> models::Vector2 { (self.min + self.max) * 0.5 }
    pub fn contains(self, point: models::Vector2) -> bool {
        point.x >= self.min.x && point.x <= self.max.x && point.y >= self.min.y && point.y <= self.max.y
    }
    pub fn intersects(self, other: Self) -> bool {
        self.min.x <= other.max.x && self.max.x >= other.min.x && self.min.y <= other.max.y && self.max.y >= other.min.y
    }
    pub fn inflated(self, amount: models::Vector2) -> Self {
        Self::new(self.max + amount, self.min - amount)
    }
    pub fn translated(self, offset: models::Vector2) -> Self {
        Self::new(self.max + offset, self.min + offset)
    }
}
`
    );
    appendModel(
      'quaternion.rs',
      'pub const IDENTITY: Self',
      `
impl Quaternion {
    pub const IDENTITY: Self = Self { x: 0.0, y: 0.0, z: 0.0, w: 1.0 };
    pub const ZERO: Self = Self { x: 0.0, y: 0.0, z: 0.0, w: 0.0 };

    pub fn from_axis_angle(axis: models::Vector3, angle: f64) -> Self {
        let axis = axis.normalized();
        let (sin, cos) = (angle * 0.5).sin_cos();
        Self::new(axis.x * sin, axis.y * sin, axis.z * sin, cos)
    }

    pub fn from_euler_angles(x: f64, y: f64, z: f64) -> Self {
        let (sx, cx) = (x * 0.5).sin_cos();
        let (sy, cy) = (y * 0.5).sin_cos();
        let (sz, cz) = (z * 0.5).sin_cos();
        Self::new(
            sx * cy * cz - cx * sy * sz,
            cx * sy * cz + sx * cy * sz,
            cx * cy * sz - sx * sy * cz,
            cx * cy * cz + sx * sy * sz,
        )
    }

    pub fn from_euler(x: f64, y: f64, z: f64) -> Self { Self::from_euler_angles(x, y, z) }
    pub fn length(self) -> f64 { (self.x * self.x + self.y * self.y + self.z * self.z + self.w * self.w).sqrt() }
    pub fn length_squared(self) -> f64 { self.x * self.x + self.y * self.y + self.z * self.z + self.w * self.w }
    pub fn normalized(self) -> Self {
        let length = self.length();
        if length == 0.0 { Self::IDENTITY } else { Self::new(self.x / length, self.y / length, self.z / length, self.w / length) }
    }
    pub fn normalize(&mut self) { *self = self.normalized(); }
    pub fn conjugate(self) -> Self { Self::new(-self.x, -self.y, -self.z, self.w) }
    pub fn inverted(self) -> Self {
        let length_squared = self.length_squared();
        if length_squared == 0.0 { return Self::IDENTITY; }
        let c = self.conjugate();
        Self::new(c.x / length_squared, c.y / length_squared, c.z / length_squared, c.w / length_squared)
    }
    pub fn inverse(self) -> Self { self.inverted() }
    pub fn slerp(self, other: Self, amount: f64) -> Self {
        let mut a = self.normalized();
        let mut b = other.normalized();
        let mut dot = a.x * b.x + a.y * b.y + a.z * b.z + a.w * b.w;
        if dot < 0.0 { b = Self::new(-b.x, -b.y, -b.z, -b.w); dot = -dot; }
        if dot > 0.9995 {
            return Self::new(
                a.x + (b.x - a.x) * amount,
                a.y + (b.y - a.y) * amount,
                a.z + (b.z - a.z) * amount,
                a.w + (b.w - a.w) * amount,
            ).normalized();
        }
        let theta = dot.clamp(-1.0, 1.0).acos();
        let sin_theta = theta.sin();
        let wa = ((1.0 - amount) * theta).sin() / sin_theta;
        let wb = (amount * theta).sin() / sin_theta;
        a = Self::new(a.x * wa + b.x * wb, a.y * wa + b.y * wb, a.z * wa + b.z * wb, a.w * wa + b.w * wb);
        a.normalized()
    }
    pub fn to_matrix(self) -> models::Matrix4 {
        let q = self.normalized();
        let (x, y, z, w) = (q.x, q.y, q.z, q.w);
        let mut m = vec![0.0; 16];
        m[0] = 1.0 - 2.0 * (y * y + z * z);
        m[1] = 2.0 * (x * y + w * z);
        m[2] = 2.0 * (x * z - w * y);
        m[4] = 2.0 * (x * y - w * z);
        m[5] = 1.0 - 2.0 * (x * x + z * z);
        m[6] = 2.0 * (y * z + w * x);
        m[8] = 2.0 * (x * z + w * y);
        m[9] = 2.0 * (y * z - w * x);
        m[10] = 1.0 - 2.0 * (x * x + y * y);
        m[15] = 1.0;
        models::Matrix4::new(m)
    }
    pub fn transform(self, vector: models::Vector3) -> models::Vector3 {
        let q = self.normalized();
        let u = models::Vector3::new(q.x, q.y, q.z);
        let t = u.cross(vector) * 2.0;
        vector + t * q.w + u.cross(t)
    }
}

impl std::ops::Mul for Quaternion {
    type Output = Self;
    fn mul(self, rhs: Self) -> Self {
        Self::new(
            self.w * rhs.x + self.x * rhs.w + self.y * rhs.z - self.z * rhs.y,
            self.w * rhs.y - self.x * rhs.z + self.y * rhs.w + self.z * rhs.x,
            self.w * rhs.z + self.x * rhs.y - self.y * rhs.x + self.z * rhs.w,
            self.w * rhs.w - self.x * rhs.x - self.y * rhs.y - self.z * rhs.z,
        )
    }
}
impl std::ops::Mul<models::Vector3> for Quaternion {
    type Output = models::Vector3;
    fn mul(self, rhs: models::Vector3) -> models::Vector3 { self.transform(rhs) }
}
`
    );
    appendModel(
      'color4.rs',
      'pub const WHITE: Self',
      `
impl Color4 {
    pub const WHITE: Self = Self { r: 1.0, g: 1.0, b: 1.0, a: 1.0 };
    pub const BLACK: Self = Self { r: 0.0, g: 0.0, b: 0.0, a: 1.0 };
    pub const TRANSPARENT: Self = Self { r: 1.0, g: 1.0, b: 1.0, a: 0.0 };
    pub const RED: Self = Self { r: 1.0, g: 0.0, b: 0.0, a: 1.0 };
    pub const GREEN: Self = Self { r: 0.0, g: 1.0, b: 0.0, a: 1.0 };
    pub const BLUE: Self = Self { r: 0.0, g: 0.0, b: 1.0, a: 1.0 };
    pub const YELLOW: Self = Self { r: 1.0, g: 1.0, b: 0.0, a: 1.0 };
    pub const CYAN: Self = Self { r: 0.0, g: 1.0, b: 1.0, a: 1.0 };
    pub const MAGENTA: Self = Self { r: 1.0, g: 0.0, b: 1.0, a: 1.0 };
    pub const GRAY: Self = Self { r: 0.5, g: 0.5, b: 0.5, a: 1.0 };

    pub fn from_rgb(r: f64, g: f64, b: f64) -> Self { Self { r, g, b, a: 1.0 } }
    pub fn from_rgba8(r: u8, g: u8, b: u8, a: u8) -> Self {
        Self { r: r as f64 / 255.0, g: g as f64 / 255.0, b: b as f64 / 255.0, a: a as f64 / 255.0 }
    }
    pub fn to_rgba8(self) -> [u8; 4] {
        [
            (self.r.clamp(0.0, 1.0) * 255.0).round() as u8,
            (self.g.clamp(0.0, 1.0) * 255.0).round() as u8,
            (self.b.clamp(0.0, 1.0) * 255.0).round() as u8,
            (self.a.clamp(0.0, 1.0) * 255.0).round() as u8,
        ]
    }
    pub fn from_hsv(hue: f64, saturation: f64, value: f64, alpha: f64) -> Self {
        if saturation == 0.0 { return Self { r: value, g: value, b: value, a: alpha }; }
        let h = (hue.fract() + 1.0).fract() * 6.0;
        let i = h.floor();
        let f = h - i;
        let p = value * (1.0 - saturation);
        let q = value * (1.0 - saturation * f);
        let t = value * (1.0 - saturation * (1.0 - f));
        let (r, g, b) = match i as i32 % 6 {
            0 => (value, t, p), 1 => (q, value, p), 2 => (p, value, t),
            3 => (p, q, value), 4 => (t, p, value), _ => (value, p, q),
        };
        Self { r, g, b, a: alpha }
    }
    pub fn from_hsl(hue: f64, saturation: f64, lightness: f64, alpha: f64) -> Self {
        let c = (1.0 - (2.0 * lightness - 1.0).abs()) * saturation;
        let h = hue * 6.0;
        let x = c * (1.0 - (h % 2.0 - 1.0).abs());
        let (r, g, b) = if (0.0..1.0).contains(&h) { (c, x, 0.0) }
            else if (1.0..2.0).contains(&h) { (x, c, 0.0) }
            else if (2.0..3.0).contains(&h) { (0.0, c, x) }
            else if (3.0..4.0).contains(&h) { (0.0, x, c) }
            else if (4.0..5.0).contains(&h) { (x, 0.0, c) }
            else if (5.0..=6.0).contains(&h) { (c, 0.0, x) }
            else { (0.0, 0.0, 0.0) };
        let m = (lightness - c / 2.0).max(0.0);
        Self { r: r + m, g: g + m, b: b + m, a: alpha }
    }
    pub fn from_hsb(hue: f64, saturation: f64, brightness: f64, alpha: f64) -> Self {
        Self::from_hsv(hue, saturation, brightness, alpha)
    }
    pub fn lerp(self, other: Self, amount: f64) -> Self {
        Self {
            r: self.r + (other.r - self.r) * amount,
            g: self.g + (other.g - self.g) * amount,
            b: self.b + (other.b - self.b) * amount,
            a: self.a + (other.a - self.a) * amount,
        }
    }
}
`
    );
    // Matrix4 default must be identity; generated derive has Default = empty.
    const matrixPath = join(targets.rust, 'matrix4.rs');
    let matrixText = readFileSync(matrixPath, 'utf8');
    matrixText = matrixText.replace(
      '#[derive(Clone, Default, Debug, PartialEq, Serialize, Deserialize)]',
      '#[derive(Clone, Debug, PartialEq, Serialize, Deserialize)]'
    );
    if (!matrixText.includes('pub fn identity()')) {
      matrixText += `
impl Default for Matrix4 {
    fn default() -> Self { Self::identity() }
}

impl Matrix4 {
    pub fn identity() -> Self {
        let mut m = vec![0.0; 16];
        m[0] = 1.0;
        m[5] = 1.0;
        m[10] = 1.0;
        m[15] = 1.0;
        Self::new(m)
    }

    pub fn translation(v: models::Vector3) -> Self {
        let mut m = Self::identity().m;
        m[12] = v.x;
        m[13] = v.y;
        m[14] = v.z;
        Self::new(m)
    }

    pub fn scale(v: models::Vector3) -> Self {
        let mut m = Self::identity().m;
        m[0] = v.x;
        m[5] = v.y;
        m[10] = v.z;
        Self::new(m)
    }

    pub fn rotation_x(angle: f64) -> Self {
        let (s, c) = angle.sin_cos();
        let mut m = Self::identity().m;
        m[5] = c;
        m[6] = s;
        m[9] = -s;
        m[10] = c;
        Self::new(m)
    }

    pub fn rotation_y(angle: f64) -> Self {
        let (s, c) = angle.sin_cos();
        let mut m = Self::identity().m;
        m[0] = c;
        m[2] = -s;
        m[8] = s;
        m[10] = c;
        Self::new(m)
    }

    pub fn rotation_z(angle: f64) -> Self {
        let (s, c) = angle.sin_cos();
        let mut m = Self::identity().m;
        m[0] = c;
        m[1] = s;
        m[4] = -s;
        m[5] = c;
        Self::new(m)
    }

    pub fn from_euler_xyz(x: f64, y: f64, z: f64) -> Self {
        Self::rotation_z(z).multiply(&Self::rotation_y(y)).multiply(&Self::rotation_x(x))
    }

    pub fn from_quaternion(q: models::Quaternion) -> Self {
        let q = q.normalized();
        let (x, y, z, w) = (q.x, q.y, q.z, q.w);
        let (xx, yy, zz) = (x * x, y * y, z * z);
        let (xy, xz, yz) = (x * y, x * z, y * z);
        let (wx, wy, wz) = (w * x, w * y, w * z);
        Self::new(vec![
            1.0 - 2.0 * (yy + zz), 2.0 * (xy + wz), 2.0 * (xz - wy), 0.0,
            2.0 * (xy - wz), 1.0 - 2.0 * (xx + zz), 2.0 * (yz + wx), 0.0,
            2.0 * (xz + wy), 2.0 * (yz - wx), 1.0 - 2.0 * (xx + yy), 0.0,
            0.0, 0.0, 0.0, 1.0,
        ])
    }

    pub fn look_at(eye: models::Vector3, target: models::Vector3, up: models::Vector3) -> Self {
        let forward = models::Vector3::new(target.x - eye.x, target.y - eye.y, target.z - eye.z).normalized();
        let side = models::Vector3::new(
            forward.y * up.z - forward.z * up.y,
            forward.z * up.x - forward.x * up.z,
            forward.x * up.y - forward.y * up.x,
        ).normalized();
        let up2 = models::Vector3::new(
            side.y * forward.z - side.z * forward.y,
            side.z * forward.x - side.x * forward.z,
            side.x * forward.y - side.y * forward.x,
        );
        Self::new(vec![
            side.x, up2.x, -forward.x, 0.0,
            side.y, up2.y, -forward.y, 0.0,
            side.z, up2.z, -forward.z, 0.0,
            -(side.x * eye.x + side.y * eye.y + side.z * eye.z),
            -(up2.x * eye.x + up2.y * eye.y + up2.z * eye.z),
            forward.x * eye.x + forward.y * eye.y + forward.z * eye.z,
            1.0,
        ])
    }

    pub fn perspective(fov_y: f64, aspect: f64, near: f64, far: f64) -> Self {
        let f = 1.0 / (fov_y * 0.5).tan();
        let range = 1.0 / (near - far);
        let mut m = vec![0.0; 16];
        m[0] = f / aspect;
        m[5] = f;
        m[10] = (near + far) * range;
        m[11] = -1.0;
        m[14] = 2.0 * near * far * range;
        Self::new(m)
    }

    pub fn orthographic(left: f64, right: f64, bottom: f64, top: f64, near: f64, far: f64) -> Self {
        let mut m = vec![0.0; 16];
        m[0] = 2.0 / (right - left);
        m[5] = 2.0 / (top - bottom);
        m[10] = -2.0 / (far - near);
        m[12] = -(right + left) / (right - left);
        m[13] = -(top + bottom) / (top - bottom);
        m[14] = -(far + near) / (far - near);
        m[15] = 1.0;
        Self::new(m)
    }

    pub fn multiply(&self, rhs: &Self) -> Self {
        let mut out = vec![0.0; 16];
        for col in 0..4 {
            for row in 0..4 {
                let mut sum = 0.0;
                for k in 0..4 {
                    let a = self.m.get(k * 4 + row).copied().unwrap_or(0.0);
                    let b = rhs.m.get(col * 4 + k).copied().unwrap_or(0.0);
                    sum += a * b;
                }
                out[col * 4 + row] = sum;
            }
        }
        Self::new(out)
    }

    pub fn transform_vector4(&self, v: models::Vector4) -> models::Vector4 {
        let at = |index: usize| self.m.get(index).copied().unwrap_or(0.0);
        models::Vector4::new(
            at(0) * v.x + at(4) * v.y + at(8) * v.z + at(12) * v.w,
            at(1) * v.x + at(5) * v.y + at(9) * v.z + at(13) * v.w,
            at(2) * v.x + at(6) * v.y + at(10) * v.z + at(14) * v.w,
            at(3) * v.x + at(7) * v.y + at(11) * v.z + at(15) * v.w,
        )
    }

    pub fn transform(&self, v: models::Vector4) -> models::Vector4 { self.transform_vector4(v) }

    pub fn transform_point(&self, point: models::Vector3) -> models::Vector3 {
        let clip = self.transform_vector4(models::Vector4::new(point.x, point.y, point.z, 1.0));
        if clip.w.abs() < 1e-12 {
            models::Vector3::new(clip.x, clip.y, clip.z)
        } else {
            models::Vector3::new(clip.x / clip.w, clip.y / clip.w, clip.z / clip.w)
        }
    }

    pub fn transpose(&self) -> Self {
        let mut out = vec![0.0; 16];
        for col in 0..4 {
            for row in 0..4 {
                out[col * 4 + row] = self.m.get(row * 4 + col).copied().unwrap_or(0.0);
            }
        }
        Self::new(out)
    }

    pub fn determinant(&self) -> f64 {
        let a = |col: usize, row: usize| self.m.get(col * 4 + row).copied().unwrap_or(0.0);
        let mut det = 0.0;
        for col in 0..4 {
            let sign = if col % 2 == 0 { 1.0 } else { -1.0 };
            det += sign * a(col, 0) * minor3(self, 0, col);
        }
        det
    }
}

fn minor3(m: &Matrix4, row: usize, col: usize) -> f64 {
    let mut values = [0.0f64; 9];
    let mut index = 0;
    for r in 0..4 {
        if r == row { continue; }
        for c in 0..4 {
            if c == col { continue; }
            if index < 9 {
                values[index] = m.m.get(c * 4 + r).copied().unwrap_or(0.0);
            }
            index += 1;
        }
    }
    if values.len() < 9 { return 0.0; }
    values[0] * (values[4] * values[8] - values[5] * values[7])
        - values[1] * (values[3] * values[8] - values[5] * values[6])
        + values[2] * (values[3] * values[7] - values[4] * values[6])
}

impl std::ops::Mul for Matrix4 {
    type Output = Self;
    fn mul(self, rhs: Self) -> Self { self.multiply(&rhs) }
}

impl std::ops::Mul<models::Vector4> for Matrix4 {
    type Output = models::Vector4;
    fn mul(self, rhs: models::Vector4) -> models::Vector4 { self.transform_vector4(rhs) }
}
`;
    }
    writeFileSync(matrixPath, matrixText, 'utf8');

    for (const copyFile of [
      'vector2.rs',
      'vector3.rs',
      'vector4.rs',
      'color4.rs',
      'quaternion.rs',
      'box2.rs',
    ]) {
      const copyPath = join(targets.rust, copyFile);
      const copyText = readFileSync(copyPath, 'utf8');
      if (
        copyText.includes('#[derive(Clone, Default, Debug, PartialEq, Serialize, Deserialize)]')
      ) {
        writeFileSync(
          copyPath,
          copyText.replace(
            '#[derive(Clone, Default, Debug, PartialEq, Serialize, Deserialize)]',
            '#[derive(Clone, Copy, Default, Debug, PartialEq, Serialize, Deserialize)]'
          ),
          'utf8'
        );
      }
    }

    // `Box2` only wraps two `Vector2` values; keep them inline so the public
    // convention bounds can be `const`s without heap allocation.
    const box2Path = join(targets.rust, 'box2.rs');
    const box2 = readFileSync(box2Path, 'utf8')
      .replaceAll('pub max: Box<models::Vector2>,', 'pub max: models::Vector2,')
      .replaceAll('pub min: Box<models::Vector2>,', 'pub min: models::Vector2,')
      .replace(
        '        Box2 {\n            max: Box::new(max),\n            min: Box::new(min),\n        }',
        '        Box2 { max, min }'
      );
    writeFileSync(box2Path, box2, 'utf8');
    restructureRustGenerated(targets.rust);
    emitRustOsbClient();
    execSync('cargo fmt -p osb-sdk', { cwd: root, stdio: 'inherit', shell: true });
    console.log(`openapi: generated Rust SDK models into ${targets.rust}`);
  } finally {
    rmSync(out, { recursive: true, force: true });
  }
}
