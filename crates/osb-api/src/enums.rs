//! Wire enums, re-exported from the engine (the source of truth) so the contract
//! and the generated SDK types keep one definition. `HitObjectKind` is a
//! projection - the runtime's `Slider` carries path data - so it stays here.

use osb_runtime::mapset::HitObjectKind as RuntimeHitObjectKind;
use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

pub use crate::media::{
    AudioCodec, FrameImageFormat, PixelFormat, ReplayMode, VideoCodec, VideoPreset,
};
pub use osb_runtime::animations::{CubicBezierEasing, OsbEasing};
pub use osb_runtime::storyboarding::{OsbLayer, OsbLoopType, OsbOrigin, ParameterType};

/// A named easing wrapper used by contract factory helpers.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Easing {
    /// The named easing function.
    pub value: OsbEasing,
    /// How strong the easing should be (`>1` strengthens the deviation from
    /// linear, `<1` relaxes it toward linear; `1` is unchanged).
    #[serde(
        default = "default_easing_intensity",
        skip_serializing_if = "is_default_easing_intensity"
    )]
    #[schema(default = 1.0)]
    pub intensity: f64,
}

fn default_easing_intensity() -> f64 {
    osb_runtime::animations::DEFAULT_NAMED_EASING_INTENSITY
}

fn is_default_easing_intensity(value: &f64) -> bool {
    (*value - default_easing_intensity()).abs() < f64::EPSILON
}

impl Default for Easing {
    fn default() -> Self {
        Easing::new(OsbEasing::default())
    }
}

impl Easing {
    /// Creates a named easing wrapper with the default intensity.
    pub fn new(value: OsbEasing) -> Self {
        Easing {
            value,
            intensity: default_easing_intensity(),
        }
    }

    /// Creates a named easing wrapper with an explicit intensity.
    pub fn with_intensity(value: OsbEasing, intensity: f64) -> Self {
        Easing { value, intensity }
    }

    /// Applies the wrapped easing to a normalized time in `0.0..=1.0`.
    pub fn apply(self, t: f32) -> f32 {
        let warped = osb_runtime::animations::intensity_time(t as f64, self.intensity) as f32;
        self.value.apply(warped)
    }
}

impl From<OsbEasing> for Easing {
    fn from(value: OsbEasing) -> Self {
        Easing::new(value)
    }
}

/// The easing accepted by storyboard commands: a named easing or a custom
/// CSS-style cubic-bezier curve.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(untagged)]
pub enum EasingValue {
    /// A named osu! storyboard easing.
    OsbEasing(OsbEasing),
    /// A CSS-style cubic-bezier curve.
    CubicBezier(CubicBezierEasing),
    /// A named easing with an intensity multiplier.
    Easing(Easing),
}

impl Default for EasingValue {
    fn default() -> Self {
        EasingValue::OsbEasing(OsbEasing::None)
    }
}

impl EasingValue {
    /// Applies the easing to a normalized time in `0.0..=1.0`.
    pub fn apply(self, t: f32) -> f32 {
        match self {
            EasingValue::OsbEasing(easing) => easing.apply(t),
            EasingValue::Easing(easing) => easing.apply(t),
            EasingValue::CubicBezier(curve) => curve.apply(t as f64) as f32,
        }
    }

    /// Returns the named easing, when this value uses one.
    pub const fn osb_easing(self) -> Option<OsbEasing> {
        match self {
            EasingValue::OsbEasing(easing) => Some(easing),
            EasingValue::Easing(easing) => Some(easing.value),
            EasingValue::CubicBezier(_) => None,
        }
    }

    /// Returns the cubic-bezier curve, when this value uses one.
    pub const fn cubic_bezier(self) -> Option<CubicBezierEasing> {
        match self {
            EasingValue::OsbEasing(_) | EasingValue::Easing(_) => None,
            EasingValue::CubicBezier(curve) => Some(curve),
        }
    }

    /// Splits this value into the runtime `(easing, intensity, cubic_bezier)` tuple.
    pub fn to_runtime(self) -> (OsbEasing, f64, Option<CubicBezierEasing>) {
        match self {
            EasingValue::OsbEasing(easing) => (easing, 1.0, None),
            EasingValue::Easing(easing) => (easing.value, easing.intensity, None),
            EasingValue::CubicBezier(curve) => (OsbEasing::None, 1.0, Some(curve)),
        }
    }
}

impl From<OsbEasing> for EasingValue {
    fn from(value: OsbEasing) -> Self {
        EasingValue::OsbEasing(value)
    }
}

impl From<Easing> for EasingValue {
    fn from(value: Easing) -> Self {
        EasingValue::Easing(value)
    }
}

impl From<CubicBezierEasing> for EasingValue {
    fn from(value: CubicBezierEasing) -> Self {
        EasingValue::CubicBezier(value)
    }
}

/// A beatmap hit object kind.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum HitObjectKind {
    Circle,
    Slider,
    Spinner,
    Hold,
}

impl From<&RuntimeHitObjectKind> for HitObjectKind {
    fn from(kind: &RuntimeHitObjectKind) -> Self {
        match kind {
            RuntimeHitObjectKind::Circle => HitObjectKind::Circle,
            RuntimeHitObjectKind::Slider(_) => HitObjectKind::Slider,
            RuntimeHitObjectKind::Spinner => HitObjectKind::Spinner,
            RuntimeHitObjectKind::Hold => HitObjectKind::Hold,
        }
    }
}

/// The color space a color helper operates in.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub enum ColorSpace {
    /// Red/green/blue/alpha, each `0.0..=1.0` (`rgba` is accepted as an alias).
    #[default]
    #[serde(alias = "rgba")]
    Rgb,
    /// Hue/saturation/lightness/alpha, with hue in turns (`hsla` is accepted as an alias).
    #[serde(alias = "hsla")]
    Hsl,
    /// Hue/saturation/brightness/alpha (`hsv`/`hsba`/`hsva` are accepted as aliases).
    #[serde(alias = "hsv", alias = "hsba", alias = "hsva")]
    Hsb,
    /// Hue/whiteness/blackness/alpha (the CSS `hwb()` space).
    Hwb,
}

impl ColorSpace {
    /// The canonical wire name of the color space.
    pub fn as_str(self) -> &'static str {
        match self {
            ColorSpace::Rgb => "rgb",
            ColorSpace::Hsl => "hsl",
            ColorSpace::Hsb => "hsb",
            ColorSpace::Hwb => "hwb",
        }
    }
}

/// A named color helper operation accepted by `Color.apply` / `Color.applyChannel`.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum ColorApplyOp {
    /// Raise HSL lightness by `amount`.
    Lighten,
    /// Lower HSL lightness by `amount`.
    Darken,
    /// Raise HSL saturation by `amount`.
    Saturate,
    /// Lower HSL saturation by `amount`.
    Desaturate,
    /// Rotate hue by `degrees`.
    AdjustHue,
    /// Alias of `adjustHue` that rotates hue by `degrees`.
    RotateHue,
    /// Rotate hue by 180 degrees.
    Complement,
    /// Drop HSL saturation to zero.
    Grayscale,
    /// Invert RGB channels while preserving alpha.
    Invert,
    /// Blend with `other` using `weight`.
    Mix,
    /// Mix toward white using `weight`.
    Tint,
    /// Mix toward black using `weight`.
    Shade,
    /// Increase alpha by `amount`.
    Opacify,
    /// Alias of `opacify`.
    FadeIn,
    /// Lower alpha by `amount`.
    Transparentize,
    /// Alias of `transparentize`.
    FadeOut,
    /// Set alpha to `alpha`.
    WithAlpha,
    /// Alias of `withAlpha`.
    Fade,
    /// Replace component `component` with `value` in `space`.
    SetComponent,
}

/// The kind accepted by a sprite/group `command` request.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub enum CommandRequestKind {
    /// A move command.
    #[default]
    Move,
    /// A horizontal move command.
    MoveX,
    /// A vertical move command.
    MoveY,
    /// A uniform scale command.
    Scale,
    /// A per-axis scale command.
    ScaleVec,
    /// A rotation command.
    Rotate,
    /// A fade command.
    Fade,
    /// A color command.
    Color,
    /// A hue/saturation/brightness color command.
    ColorHsb,
    /// A parameter command (`P`).
    Parameter,
    /// A horizontal-flip parameter command.
    FlipH,
    /// A vertical-flip parameter command.
    FlipV,
    /// An additive-blend parameter command.
    Additive,
    /// An anchor-offset command.
    Anchor,
}

/// How flatten operations reduce a command or keyframe channel to a constant.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub enum FlattenMode {
    /// The mean of all values.
    #[default]
    Mean,
    /// The first value.
    First,
    /// The last value.
    Last,
    /// A fixed value supplied separately.
    Value,
}

/// The component axis an axis-aware keyframe helper acts on.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "lowercase")]
pub enum ChannelAxis {
    /// The X/red/hue component.
    X,
    /// The Y/green/saturation component.
    Y,
    /// The Z/blue/lightness component.
    Z,
    /// The W/alpha component.
    W,
}

/// The filesystem context a generator request runs in.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "lowercase")]
pub enum FilesystemContext {
    /// The native filesystem (or the installed host context).
    #[default]
    Native,
    /// The in-memory filesystem backend.
    Memory,
}

impl FilesystemContext {
    /// The lowercase wire name of the context.
    pub fn as_str(self) -> &'static str {
        match self {
            FilesystemContext::Native => "native",
            FilesystemContext::Memory => "memory",
        }
    }
}

/// A slider's curve type in `.osu` beatmap data.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "lowercase")]
pub enum SliderCurveType {
    /// A linear polyline.
    #[default]
    Linear,
    /// A Bezier curve.
    Bezier,
    /// A Catmull-Rom spline.
    Catmull,
    /// A perfect circle arc.
    Perfect,
}

/// A named color in the OpenTK color palette.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum ColorName {
    White,
    Black,
    Transparent,
    Red,
    Green,
    Blue,
    Yellow,
    Cyan,
    Magenta,
    Orange,
    Purple,
    Gray,
    Pink,
    Brown,
    Lime,
    Teal,
    Navy,
    Maroon,
    Olive,
    Silver,
    Gold,
    Indigo,
    Violet,
    Crimson,
    Salmon,
    Turquoise,
    SkyBlue,
    RoyalBlue,
    SlateGray,
    Snow,
}

impl ColorName {
    /// The canonical palette name.
    pub fn as_str(self) -> &'static str {
        match self {
            ColorName::White => "White",
            ColorName::Black => "Black",
            ColorName::Transparent => "Transparent",
            ColorName::Red => "Red",
            ColorName::Green => "Green",
            ColorName::Blue => "Blue",
            ColorName::Yellow => "Yellow",
            ColorName::Cyan => "Cyan",
            ColorName::Magenta => "Magenta",
            ColorName::Orange => "Orange",
            ColorName::Purple => "Purple",
            ColorName::Gray => "Gray",
            ColorName::Pink => "Pink",
            ColorName::Brown => "Brown",
            ColorName::Lime => "Lime",
            ColorName::Teal => "Teal",
            ColorName::Navy => "Navy",
            ColorName::Maroon => "Maroon",
            ColorName::Olive => "Olive",
            ColorName::Silver => "Silver",
            ColorName::Gold => "Gold",
            ColorName::Indigo => "Indigo",
            ColorName::Violet => "Violet",
            ColorName::Crimson => "Crimson",
            ColorName::Salmon => "Salmon",
            ColorName::Turquoise => "Turquoise",
            ColorName::SkyBlue => "SkyBlue",
            ColorName::RoyalBlue => "RoyalBlue",
            ColorName::SlateGray => "SlateGray",
            ColorName::Snow => "Snow",
        }
    }
}
