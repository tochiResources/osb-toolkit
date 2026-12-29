//! Typed, read-only view over After Effects chunk trees.
//!
//! [`Project::new`] reads the owned [`AepFile`](crate::AepFile) tree and
//! [`Project::from_index`] reads the flat [`TreeIndex`](crate::TreeIndex);
//! both give the same answers. Raw chunks stay reachable through [`Node`]
//! and [`Root`]. Every accessor returns `None` or an empty list on damaged
//! data. Mapping and field layouts follow craft-libs' `craft-aep` (MIT OR
//! Apache-2.0; see `THIRD_PARTY_NOTICES.md`). The view covers project settings, items, compositions, layers,
//! properties/keyframes, transforms, masks, shapes, text documents, effects,
//! footage, markers, cameras/lights and track mattes.

mod arbitrary;
mod bytes;
mod camera;
mod effects;
mod footage;
mod header;
mod keys;
mod layer_style;
mod masks;
mod matte;
mod node;
mod project;
mod settings;
mod shapes;
mod textdict;
mod textdoc;
mod values;

pub use arbitrary::{
    curve_lut, identifier_channel_type, CryptomatteData, CurvesData, ExtractorChannels,
    HueSaturationData, LevelsData, MeshData, CURVE_IDENTITY,
};
pub use camera::{CameraPosition, DEFAULT_CAMERA_ZOOM};
pub use effects::{DefinitionSource, Effect, EffectParam, LayerRef, ParamKind, ParamValue, Pard};
pub use footage::{Footage, PsdLayer, SequenceInfo};
pub use header::{
    BlendMode, CompHeader, LayerHeader, LayerType, LightType, Quality, Rational, Renderer,
};
pub use keys::{
    ExpressionFlags, Interpolation, KeyEase, KeyLayout, KeyList, Keyframe, KeyframeKind,
    ListHeader, SpatialKey,
};
pub use layer_style::LayerStyle;
pub use masks::{Mask, MaskAtom, MaskMode, PathVertex, ShapePath};
pub use matte::{MatteMode, TrackMatte};
pub use node::{Node, Nodes, Root};
pub use project::{
    Comp, CueType, Item, ItemKind, Layer, Marker, Project, PropEntry, PropGroup, PropNode,
    Property, TimeBase,
};
pub use settings::{AeVersion, ProjectSettings, TimeDisplay, WorkingSpace};
pub use shapes::{
    GradientType, PolystarType, ShapeGroup, ShapeItem, Stroke, StrokeCap, StrokeJoin,
};
pub use textdict::serialize_text_dict;
pub use textdoc::{
    parse_text_dict, AutoKern, Caps, FontBaseline, Justification, KernRun, ParagraphRun, StyleRun,
    TextBox, TextDocument, TextValue,
};
pub use values::{
    Orientation, OrientationKey, TimeRemap, TimeRemapKey, Tracked, Transform, ValueSource,
};

#[cfg(test)]
mod tests;
#[cfg(test)]
mod tests_extra;
