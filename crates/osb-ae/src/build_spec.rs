//! Public builder specifications for layers, masks, markers, cameras and lights.

use crate::tree::Chunk;

use crate::build_chunks::{property_scalar_keys, property_static};
use crate::build_config::Timebase;
use crate::build_shapes::{PathSpec, ShapeGroupSpec};
use crate::build_text_effects::{EffectInstance, TextAnimatorSpec, TextDocumentSpec};

#[derive(Debug, Clone, PartialEq)]
pub struct PropertySpec {
    pub name: String,
    pub values: Vec<f64>,
    pub expression: Option<String>,
    pub spatial: bool,
    pub scalar_keys: Vec<(f64, f64)>,
}

impl PropertySpec {
    pub fn static_values(name: impl Into<String>, values: Vec<f64>) -> Self {
        PropertySpec {
            name: name.into(),
            values,
            expression: None,
            spatial: false,
            scalar_keys: Vec::new(),
        }
    }

    pub fn expression(name: impl Into<String>, source: impl Into<String>) -> Self {
        PropertySpec {
            name: name.into(),
            values: vec![0.0],
            expression: Some(source.into()),
            spatial: false,
            scalar_keys: Vec::new(),
        }
    }

    pub(crate) fn chunk(&self, timebase: &Timebase) -> Chunk {
        if self.scalar_keys.is_empty() {
            property_static(
                &self.values,
                timebase,
                self.expression.as_deref(),
                self.spatial,
            )
        } else {
            property_scalar_keys(&self.scalar_keys, timebase, self.expression.as_deref())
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
