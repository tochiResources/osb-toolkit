//! Storyboard model: layers, sprites, commands and the effect runtime.

mod command;
mod easing_bake;
mod effect;
mod group;
pub mod helpers;
mod import;
mod import_text;
mod layer;
pub mod mask;
pub mod origin;
mod runtime;
mod scene;
pub mod spans;
mod sprite;
mod types;

pub use command::{Command, CommandType, CommandValue, ParameterTypeValue};
pub use easing_bake::{
    bake_command_easing, bake_command_map_easings, bake_keyframe_easings, bake_sprite_easings,
    bake_storyboard_easings, bake_storyboard_easings_parallel, expand_command_for_export,
    export_needs_expansion, slice_command, split_command_at, EasingBakeOptions,
    DEFAULT_EASING_STEP,
};
pub use effect::StoryboardEffect;
pub use group::{is_identity_transform, multiply_color, ResolvedSpriteState, VectorTransform2d};
pub use helpers::{
    align_commands, apply_command_channel, apply_command_channel_eased, command_channel,
    command_easings, duplicate_commands, filter_commands, flatten_commands, map_commands,
    merge_commands, quantize_commands, randomize_commands, remove_commands, retime_bezier,
    retime_easing, reverse_commands, scale_time_commands, select_commands, set_easing,
    shift_commands, split_commands, timeline_commands, transform_command_channel,
    transform_command_values, KindedCommand,
};
pub use import::{
    import_osb, import_osb_file, import_osb_file_with_options, import_osb_raw,
    import_osb_with_options, ImportOsbOptions,
};
pub use layer::{Layer, OsbSample};
pub use origin::{in_screen_bounds, origin_vector, resolve_anchor, resolve_anchor_3d};
pub use runtime::{
    Effect, ExportItem, ExportItemOwned, LayerKey, ResolvedExportItem, Runtime, SpriteTarget,
    Storyboard,
};
pub use scene::{
    Affine2, Camera2d, Line2d, Mesh2d, MeshFace2d, Node2d, Object2d, ResolvedChannels2d,
    ResolvedSprite2d, Scene2d, Scene2dOptions, SceneGraph2d, Sprite2d, TransformTimeline2d,
    Triangle2d,
};
pub use spans::{ActiveSpan, Activity};
pub use sprite::{
    fallback_opacity, select_fallback, ActiveFallback, AnimationMeta, FallbackKind, Loop,
    OsbSprite, SpriteFallback, TextureSwap, Trigger,
};
pub use types::{
    LayerHandle, OsbLayer, OsbLoopType, OsbOrigin, ParameterType, SampleHandle, SpriteHandle,
};
