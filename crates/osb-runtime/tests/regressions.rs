//! Regression tests for defects found during the SDK/OSB bug hunt.

use osb_runtime::animations::keyframes::Channel;
use osb_runtime::animations::{KeyframedValue, OsbEasing};
use osb_runtime::diagnostics::{diagnose_osb_text, diagnose_storyboard};
use osb_runtime::mapset::{Beatmap, CurveType, HitObject, HitObjectKind, SliderPath};
use osb_runtime::math::{Color4, Vec2, Vec3};
use osb_runtime::optimize::{export_osb, merge_commands, optimize_storyboard, OptimizeOptions};
use osb_runtime::storyboarding::{
    apply_command_channel, command_channel, merge_commands as helper_merge_commands, Command,
    CommandType, CommandValue, Node2d, Object2d, OsbLayer, OsbOrigin, ParameterType,
    ParameterTypeValue, Scene2d, Scene2dOptions, Sprite2d, Storyboard,
};
use osb_runtime::storyboarding3d::{
    bake, detect_loop, merge_triangles_to_quads, parse_obj, BakeOptions, Face, Mesh3d, Node3d,
    ObjParseOptions, Object3d, PerspectiveCamera, Sprite3d,
};

fn keyed<T: Clone + osb_runtime::animations::Interpolate>(
    time: f64,
    value: T,
) -> KeyframedValue<T> {
    let mut value_at = KeyframedValue::new();
    value_at.add(time, value);
    value_at
}

fn camera() -> PerspectiveCamera {
    let mut camera = PerspectiveCamera::default();
    camera.position_z.add(0.0, 5.0);
    camera
}

#[path = "regressions/regressions_1.rs"]
mod regressions_1;
#[path = "regressions/regressions_2.rs"]
mod regressions_2;
