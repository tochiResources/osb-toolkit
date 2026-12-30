//! Public builder specifications for layers, masks, markers, cameras and lights.

use crate::property::Interpolation;
use crate::tree::Chunk;

use crate::build_chunks::{property_animated_named, property_static_named};
use crate::build_config::Timebase;
use crate::build_shapes::{PathSpec, ShapeGroupSpec};
use crate::build_text_effects::{EffectInstance, TextAnimatorSpec, TextDocumentSpec};

/// One keyframe of an animated builder property.
///
/// Numeric and non-spatial multi-dimensional properties (scale, for example)
/// carry per-dimension temporal eases; spatial properties (position/anchor)
/// carry one temporal ease and per-dimension spatial tangents. Missing vectors
/// default to zero, matching linear interpolation.
#[derive(Debug, Clone, PartialEq)]
pub struct KeyframeSpec {
    /// The keyframe time in milliseconds.
    pub time_ms: f64,
    /// The value, one element per property dimension.
    pub value: Vec<f64>,
    /// Interpolation arriving at this keyframe.
    pub in_interpolation: Interpolation,
    /// Interpolation leaving this keyframe.
    pub out_interpolation: Interpolation,
    /// In temporal speed, per dimension (the first entry for spatial properties).
    pub in_speed: Vec<f64>,
    /// In temporal influence (0-100, the first entry for spatial properties).
    pub in_influence: Vec<f64>,
    /// Out temporal speed, per dimension (the first entry for spatial properties).
    pub out_speed: Vec<f64>,
    /// Out temporal influence (0-100, the first entry for spatial properties).
    pub out_influence: Vec<f64>,
    /// In spatial tangent, as an offset from `value`.
    pub in_tangent: Vec<f64>,
    /// Out spatial tangent, as an offset from `value`.
    pub out_tangent: Vec<f64>,
    /// The temporal-continuous key flag.
    pub temporal_continuous: bool,
    /// The temporal auto-Bezier key flag.
    pub temporal_auto_bezier: bool,
    /// The roving spatial key flag.
    pub roving: bool,
    /// The spatial-continuous key flag.
    pub spatial_continuous: bool,
    /// The spatial auto-Bezier key flag.
    pub spatial_auto_bezier: bool,
    /// The keyframe label colour (0-16).
    pub label: u8,
}

impl KeyframeSpec {
    pub fn new(time_ms: f64, value: impl Into<Vec<f64>>) -> Self {
        KeyframeSpec {
            time_ms,
            value: value.into(),
            in_interpolation: Interpolation::Linear,
            out_interpolation: Interpolation::Linear,
            in_speed: Vec::new(),
            in_influence: Vec::new(),
            out_speed: Vec::new(),
            out_influence: Vec::new(),
            in_tangent: Vec::new(),
            out_tangent: Vec::new(),
            temporal_continuous: false,
            temporal_auto_bezier: false,
            roving: false,
            spatial_continuous: false,
            spatial_auto_bezier: false,
            label: 0,
        }
    }

    pub fn linear(time_ms: f64, value: impl Into<Vec<f64>>) -> Self {
        Self::new(time_ms, value)
    }

    pub fn hold(time_ms: f64, value: impl Into<Vec<f64>>) -> Self {
        let mut key = Self::new(time_ms, value);
        key.in_interpolation = Interpolation::Hold;
        key.out_interpolation = Interpolation::Hold;
        key
    }

    pub fn bezier(
        time_ms: f64,
        value: impl Into<Vec<f64>>,
        in_speed: Vec<f64>,
        in_influence: Vec<f64>,
        out_speed: Vec<f64>,
        out_influence: Vec<f64>,
    ) -> Self {
        let mut key = Self::new(time_ms, value);
        key.in_interpolation = Interpolation::Bezier;
        key.out_interpolation = Interpolation::Bezier;
        key.in_speed = in_speed;
        key.in_influence = in_influence;
        key.out_speed = out_speed;
        key.out_influence = out_influence;
        key
    }

    pub fn with_interpolation(mut self, interpolation: Interpolation) -> Self {
        self.in_interpolation = interpolation;
        self.out_interpolation = interpolation;
        self
    }

    pub fn with_tangents(mut self, in_tangent: Vec<f64>, out_tangent: Vec<f64>) -> Self {
        self.in_tangent = in_tangent;
        self.out_tangent = out_tangent;
        self
    }

    pub fn with_temporal_continuous(mut self, continuous: bool) -> Self {
        self.temporal_continuous = continuous;
        self
    }

    pub fn with_spatial_continuous(mut self, continuous: bool) -> Self {
        self.spatial_continuous = continuous;
        self
    }

    pub fn with_label(mut self, label: u8) -> Self {
        self.label = label;
        self
    }
}

impl From<(f64, f64)> for KeyframeSpec {
    fn from((time_ms, value): (f64, f64)) -> Self {
        KeyframeSpec::linear(time_ms, vec![value])
    }
}

#[derive(Debug, Clone, PartialEq)]
pub struct PropertySpec {
    pub name: String,
    pub values: Vec<f64>,
    pub expression: Option<String>,
    pub spatial: bool,
    /// Legacy scalar keys; converted to 1D linear keyframes when `keyframes` is empty.
    pub scalar_keys: Vec<(f64, f64)>,
    /// Multi-axis (or scalar) keyframes; non-empty makes the property animated.
    pub keyframes: Vec<KeyframeSpec>,
}

impl PropertySpec {
    pub fn static_values(name: impl Into<String>, values: Vec<f64>) -> Self {
        PropertySpec {
            name: name.into(),
            values,
            expression: None,
            spatial: false,
            scalar_keys: Vec::new(),
            keyframes: Vec::new(),
        }
    }

    pub fn expression(name: impl Into<String>, source: impl Into<String>) -> Self {
        PropertySpec {
            name: name.into(),
            values: vec![0.0],
            expression: Some(source.into()),
            spatial: false,
            scalar_keys: Vec::new(),
            keyframes: Vec::new(),
        }
    }

    /// An animated property with one keyframe list (scalar, multi-axis or spatial).
    pub fn keyed(name: impl Into<String>, spatial: bool, keyframes: Vec<KeyframeSpec>) -> Self {
        let dims = keyframes
            .iter()
            .map(|key| key.value.len())
            .max()
            .unwrap_or(1)
            .max(1);
        PropertySpec {
            name: name.into(),
            values: vec![0.0; dims],
            expression: None,
            spatial,
            scalar_keys: Vec::new(),
            keyframes,
        }
    }

    /// An animated scalar property (1D linear keys).
    pub fn keyed_scalar(name: impl Into<String>, keyframes: Vec<KeyframeSpec>) -> Self {
        Self::keyed(name, false, keyframes)
    }

    /// An animated spatial property (2D/3D keys with a single temporal ease).
    pub fn keyed_spatial(name: impl Into<String>, keyframes: Vec<KeyframeSpec>) -> Self {
        Self::keyed(name, true, keyframes)
    }

    pub fn with_keyframes(mut self, keyframes: Vec<KeyframeSpec>) -> Self {
        self.keyframes = keyframes;
        self
    }

    pub fn with_values(mut self, values: Vec<f64>) -> Self {
        self.values = values;
        self
    }

    pub fn with_expression(mut self, source: impl Into<String>) -> Self {
        self.expression = Some(source.into());
        self
    }

    pub(crate) fn chunk(&self, timebase: &Timebase) -> Chunk {
        if !self.keyframes.is_empty() {
            property_animated_named(
                Some(&self.name),
                &self.keyframes,
                &self.values,
                timebase,
                self.expression.as_deref(),
                self.spatial,
            )
        } else if !self.scalar_keys.is_empty() {
            let keys: Vec<KeyframeSpec> = self
                .scalar_keys
                .iter()
                .map(|&(time_ms, value)| KeyframeSpec::linear(time_ms, vec![value]))
                .collect();
            property_animated_named(
                Some(&self.name),
                &keys,
                &self.values,
                timebase,
                self.expression.as_deref(),
                self.spatial,
            )
        } else {
            property_static_named(
                Some(&self.name),
                &self.values,
                timebase,
                self.expression.as_deref(),
                self.spatial,
            )
        }
    }
}

/// The transform group values of a layer.
#[derive(Debug, Clone, PartialEq)]
pub struct TransformSpec {
    pub position: [f64; 3],
    pub anchor_fraction: [f64; 3],
    pub scale_percent: [f64; 3],
    pub rotation: f64,
    pub opacity: f64,
    pub position_expression: Option<String>,
    pub opacity_expression: Option<String>,
    /// Animated position keys (`[x, y, z]` in composition pixels).
    pub position_keys: Vec<KeyframeSpec>,
    /// Animated anchor keys (normalized fractions, matching `anchor_fraction`).
    pub anchor_keys: Vec<KeyframeSpec>,
    /// Animated scale keys (percent, matching `scale_percent`).
    pub scale_keys: Vec<KeyframeSpec>,
    /// Animated rotation keys (degrees, matching `rotation`).
    pub rotation_keys: Vec<KeyframeSpec>,
    /// Animated opacity keys (percent, matching `opacity`).
    pub opacity_keys: Vec<KeyframeSpec>,
    pub anchor_expression: Option<String>,
    pub scale_expression: Option<String>,
    pub rotation_expression: Option<String>,
    /// Scale with unconstrained proportions (After Effects' unlinked Scale),
    /// for sprites scaled per axis.
    pub scale_unconstrained: bool,
}

impl Default for TransformSpec {
    fn default() -> Self {
        TransformSpec {
            position: [0.0, 0.0, 0.0],
            anchor_fraction: [0.5, 0.5, 0.0],
            scale_percent: [100.0, 100.0, 100.0],
            rotation: 0.0,
            opacity: 100.0,
            position_expression: None,
            opacity_expression: None,
            position_keys: Vec::new(),
            anchor_keys: Vec::new(),
            scale_keys: Vec::new(),
            rotation_keys: Vec::new(),
            opacity_keys: Vec::new(),
            anchor_expression: None,
            scale_expression: None,
            rotation_expression: None,
            scale_unconstrained: false,
        }
    }
}

/// A mask blend mode.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum MaskMode {
    None,
    #[default]
    Add,
    Subtract,
    Intersect,
    Lighten,
    Darken,
    Difference,
}

impl MaskMode {
    pub(crate) fn code(self) -> u32 {
        match self {
            Self::None => 0,
            Self::Add => 1,
            Self::Subtract => 2,
            Self::Intersect => 3,
            Self::Lighten => 4,
            Self::Darken => 5,
            Self::Difference => 6,
        }
    }
}

/// A layer mask.
#[derive(Debug, Clone, PartialEq)]
pub struct MaskSpec {
    pub name: String,
    pub mode: MaskMode,
    pub inverted: bool,
    pub feather: [f64; 2],
    pub opacity_percent: f64,
    pub expansion: f64,
    pub path: PathSpec,
}

impl Default for MaskSpec {
    fn default() -> Self {
        MaskSpec {
            name: "Mask 1".to_string(),
            mode: MaskMode::Add,
            inverted: false,
            feather: [0.0, 0.0],
            opacity_percent: 100.0,
            expansion: 0.0,
            path: PathSpec::rect(0.25, 0.25, 0.75, 0.75),
        }
    }
}

/// A track matte reference.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct TrackMatteSpec {
    pub layer_id: u32,
    pub alpha: bool,
    pub inverted: bool,
    pub luma: bool,
}

impl TrackMatteSpec {
    pub(crate) fn code(self) -> u8 {
        let base = match (self.luma, self.inverted) {
            (false, false) => 1,
            (false, true) => 2,
            (true, false) => 3,
            (true, true) => 4,
        };
        let _ = self.alpha;
        base
    }
}

/// A marker on a layer or composition.
#[derive(Debug, Clone, PartialEq)]
pub struct MarkerSpec {
    pub time_ms: f64,
    pub comment: String,
    pub duration_ms: f64,
    pub chapter: String,
    pub url: String,
    pub frame_target: String,
    pub cue_point_name: String,
    pub label: u8,
    pub cue_type: u32,
    pub cue_params: Vec<(String, String)>,
}

impl MarkerSpec {
    pub fn new(time_ms: f64, comment: impl Into<String>) -> Self {
        MarkerSpec {
            time_ms,
            comment: comment.into(),
            duration_ms: 0.0,
            chapter: String::new(),
            url: String::new(),
            frame_target: String::new(),
            cue_point_name: String::new(),
            label: 0,
            cue_type: 0,
            cue_params: Vec::new(),
        }
    }
}

/// A camera layer's property group.
#[derive(Debug, Clone, PartialEq)]
pub struct CameraSpec {
    pub position: [f64; 3],
    pub point_of_interest: [f64; 3],
    pub zoom: f64,
    pub auto_focus: bool,
    pub focus_distance: Option<f64>,
    pub aperture: Option<f64>,
    pub blur_level: Option<f64>,
    pub depth_of_field: bool,
}

impl Default for CameraSpec {
    fn default() -> Self {
        CameraSpec {
            position: [0.0, 0.0, -2666.6666666666665],
            point_of_interest: [0.0, 0.0, 0.0],
            zoom: 2666.6666666666665,
            auto_focus: false,
            focus_distance: None,
            aperture: None,
            blur_level: None,
            depth_of_field: false,
        }
    }
}

/// A light type code.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum LightKind {
    #[default]
    Parallel,
    Spot,
    Point,
    Ambient,
}

impl LightKind {
    pub(crate) fn code(self) -> u32 {
        match self {
            Self::Parallel => 0,
            Self::Spot => 1,
            Self::Point => 2,
            Self::Ambient => 3,
        }
    }
}

/// A light layer's property group.
#[derive(Debug, Clone, PartialEq)]
pub struct LightSpec {
    pub kind: LightKind,
    pub position: [f64; 3],
    pub intensity: f64,
    pub color: [f64; 4],
    pub radius: f64,
    pub falloff: f64,
    pub casts_shadows: bool,
    pub shadow_darkness: f64,
    pub shadow_diffusion: f64,
}

impl Default for LightSpec {
    fn default() -> Self {
        LightSpec {
            kind: LightKind::Point,
            position: [0.0, 0.0, 0.0],
            intensity: 100.0,
            color: [1.0, 1.0, 1.0, 1.0],
            radius: 0.0,
            falloff: 0.0,
            casts_shadows: false,
            shadow_darkness: 100.0,
            shadow_diffusion: 0.0,
        }
    }
}

/// A layer style group such as Drop Shadow or Color Overlay.
#[derive(Debug, Clone, PartialEq)]
pub struct LayerStyleSpec {
    pub name: String,
    pub properties: Vec<PropertySpec>,
}

impl LayerStyleSpec {
    pub fn new(name: impl Into<String>) -> Self {
        LayerStyleSpec {
            name: name.into(),
            properties: Vec::new(),
        }
    }
}

/// The built-in empty layer style groups included for new layers.
pub fn default_layer_styles() -> Vec<LayerStyleSpec> {
    [
        (
            "Drop Shadow",
            vec![
                ("ADBE Drop Shadow-0001", 135.0),
                ("ADBE Drop Shadow-0002", 50.301),
            ],
        ),
        ("Inner Shadow", vec![("ADBE Inner Shadow-0001", 135.0)]),
        ("Outer Glow", vec![("ADBE Glo2-0002", 50.0)]),
        ("Inner Glow", vec![("ADBE Glo2-0003", 50.0)]),
        ("Bevel and Emboss", vec![("ADBE Bevel Alpha-0001", 45.0)]),
        ("Satin", vec![("ADBE Satin-0001", 50.0)]),
        ("Color Overlay", vec![("ADBE Overlay-0001", 1.0)]),
        ("Gradient Overlay", vec![("ADBE Ramp-0001", 0.0)]),
        ("Stroke", vec![("ADBE Stroke-0001", 1.0)]),
    ]
    .into_iter()
    .map(|(name, properties)| LayerStyleSpec {
        name: name.to_string(),
        properties: properties
            .into_iter()
            .map(|(prop, value)| PropertySpec::static_values(prop, vec![value]))
            .collect(),
    })
    .collect()
}

/// The layer kind selected in the builder.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum LayerKind {
    #[default]
    Av,
    Shape,
    Text,
    Camera,
    Light,
    Null,
    Adjustment,
}

/// A composition layer specification.
#[derive(Debug, Clone, PartialEq)]
pub struct LayerSpec {
    pub id: u32,
    pub name: String,
    pub source_id: Option<u32>,
    pub parent_id: Option<u32>,
    pub label: u8,
    pub kind: LayerKind,
    pub blend_mode: u8,
    pub quality: u8,
    pub sampling: crate::LayerSamplingMode,
    pub stretch: (i32, u32),
    pub start_ms: f64,
    pub in_ms: f64,
    pub out_ms: Option<f64>,
    pub guide: bool,
    pub adjustment: bool,
    pub three_d: bool,
    pub solo: bool,
    pub locked: bool,
    pub shy: bool,
    pub collapse_transformations: bool,
    pub motion_blur: bool,
    pub effects_enabled: bool,
    pub audio_enabled: bool,
    pub video_enabled: bool,
    pub track_matte: Option<TrackMatteSpec>,
    pub transform: TransformSpec,
    pub extra_properties: Vec<PropertySpec>,
    pub masks: Vec<MaskSpec>,
    pub shape_groups: Vec<ShapeGroupSpec>,
    pub text: Option<TextDocumentSpec>,
    pub text_animators: Vec<TextAnimatorSpec>,
    pub effects: Vec<EffectInstance>,
    pub layer_styles: Vec<LayerStyleSpec>,
    pub markers: Vec<MarkerSpec>,
    pub camera: Option<CameraSpec>,
    pub light: Option<LightSpec>,
}

impl Default for LayerSpec {
    fn default() -> Self {
        LayerSpec {
            id: 1,
            name: "Layer".to_string(),
            source_id: None,
            parent_id: None,
            label: 0,
            kind: LayerKind::Av,
            blend_mode: 2,
            quality: 2,
            sampling: crate::LayerSamplingMode::Bilinear,
            stretch: (1, 1),
            start_ms: 0.0,
            in_ms: 0.0,
            out_ms: None,
            guide: false,
            adjustment: false,
            three_d: false,
            solo: false,
            locked: false,
            shy: false,
            collapse_transformations: false,
            motion_blur: false,
            effects_enabled: true,
            audio_enabled: false,
            video_enabled: true,
            track_matte: None,
            transform: TransformSpec::default(),
            extra_properties: Vec::new(),
            masks: Vec::new(),
            shape_groups: Vec::new(),
            text: None,
            text_animators: Vec::new(),
            effects: Vec::new(),
            layer_styles: Vec::new(),
            markers: Vec::new(),
            camera: None,
            light: None,
        }
    }
}
