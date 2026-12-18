//! Plain, serializable 3D input for the bake, shared by Rust, TypeScript and
//! C# via the golden-vector corpus (of the plan). It is the same
//! shape that the built-in 3D object parser (§5.12) and the procedural sprite
//! service consume.

use serde::{Deserialize, Serialize};

use crate::animations::keyframes::Channel;
use crate::animations::timeline::Timeline;
use crate::animations::{KeyframedValue, OsbEasing};
use crate::math::{Color4, Quaternion, Vec2, Vec3};
use crate::storyboarding::{OsbLayer, OsbOrigin};

use super::camera::{Camera3d, OrthographicCamera, PerspectiveCamera};
use super::mesh::Face;
use super::node::{
    Line3d, Line3dEx, Mesh3d, Node3d, Object3d, RotationMode, SorterType, Sprite3d,
    TransformTimeline3d, Triangle3d,
};
use super::scene::{bake, BakeOptions, BakedStoryboard};

#[derive(Debug, Clone, Copy, Serialize, Deserialize)]
pub struct Keyframe4 {
    pub time: f64,
    pub value: [f64; 4],
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct Keyframe3 {
    pub time: f64,
    pub value: [f64; 3],
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct Keyframe2 {
    pub time: f64,
    pub value: [f64; 2],
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct Keyframe1 {
    pub time: f64,
    pub value: f64,
}

/// The kind of object in a plain 3D input tree.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub enum NodeKind {
    /// A transform-only group node.
    Group,
    /// A textured sprite leaf.
    Sprite,
    /// A line/capsule.
    Line,
    /// An extended line with separate start/end thickness and optional edge/cap sprites.
    LineEx,
    /// A filled triangle.
    Triangle,
    /// An indexed mesh.
    Mesh,
}

/// One face in a plain mesh input.
#[derive(Debug, Clone, Default, Serialize, Deserialize)]
pub struct MeshFaceInput {
    #[serde(default)]
    pub indices: Vec<u32>,
    #[serde(default)]
    pub material: Option<String>,
}

/// An object node in a plain 3D input tree.
///
/// `sprite`-only nodes remain supported for compatibility. New callers set
/// `kind` (or the corresponding object fields) to build a group, sprite, line,
/// triangle or mesh.
#[derive(Debug, Clone, Serialize, Deserialize, Default)]
#[serde(rename_all = "camelCase")]
pub struct NodeInput {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The osu! layer this object's sprites are written to.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
    /// The object kind; omitted inputs are inferred from their fields.
    #[serde(default)]
    pub kind: Option<NodeKind>,
    /// The sprite texture path (required for a sprite, optional otherwise).
    #[serde(default)]
    pub sprite: String,
    #[serde(default)]
    pub origin: Option<u8>,
    #[serde(default)]
    pub additive: Option<bool>,
    #[serde(default)]
    pub position: Vec<Keyframe3>,
    #[serde(default)]
    pub scale: Vec<Keyframe3>,
    /// Euler rotation in radians (X/Y/Z).
    #[serde(default)]
    pub rotation: Vec<Keyframe3>,
    /// Independent X-axis rotation keyframes in radians (overrides `rotation.x`).
    #[serde(default)]
    pub rotation_x: Vec<Keyframe1>,
    /// Independent Y-axis rotation keyframes in radians (overrides `rotation.y`).
    #[serde(default)]
    pub rotation_y: Vec<Keyframe1>,
    /// Independent Z-axis rotation keyframes in radians (overrides `rotation.z`).
    #[serde(default)]
    pub rotation_z: Vec<Keyframe1>,
    /// Quaternion rotation keyframes `[x, y, z, w]` (replaces Euler rotation when non-empty).
    #[serde(default)]
    pub orientation: Vec<Keyframe4>,
    /// The local pivot rotation/scale act about.
    #[serde(default)]
    pub pivot: Vec<Keyframe3>,
    #[serde(default)]
    pub sprite_scale: Vec<Keyframe2>,
    #[serde(default)]
    pub sprite_rotation: Vec<Keyframe1>,
    #[serde(default)]
    pub rotation_mode: Option<String>,
    /// Frame sprite paths for an animation plane (empty = a still sprite).
    #[serde(default)]
    pub frames: Vec<String>,
    #[serde(default)]
    pub frame_delay: Option<f64>,
    /// Painter's-algorithm depth offset (accumulated down the tree).
    #[serde(default)]
    pub z_depth: Vec<Keyframe1>,
    #[serde(default)]
    pub color: Vec<Keyframe4>,
    #[serde(default)]
    pub opacity: Vec<Keyframe1>,
    #[serde(default)]
    pub inherits_color: Option<bool>,
    #[serde(default)]
    pub inherits_opacity: Option<bool>,
    #[serde(default)]
    pub inherits_rotation: Option<bool>,
    #[serde(default)]
    pub inherits_z_depth: Option<bool>,
    #[serde(default)]
    pub use_distance_fade: Option<bool>,
    /// The child ordering strategy (`default`, `byIndex`, `byIndexReversed`,
    /// `first2dThen3d`, `first3dThen2d`).
    #[serde(default)]
    pub sorter: Option<SorterType>,
    /// The node's sort key used by index sorters.
    #[serde(default)]
    pub sort_index: Option<f64>,
    /// Whether this object draws below its parent sprite.
    #[serde(default)]
    pub draw_below_parent: Option<bool>,
    /// The in point (ms).
    #[serde(default)]
    pub in_point: Option<f64>,
    /// The out point (ms).
    #[serde(default)]
    pub out_point: Option<f64>,
    /// Whether this object's children inherit its osu! layer.
    #[serde(default)]
    pub children_inherit_layer: Option<bool>,
    /// Whether this object belongs to a composition group.
    #[serde(default)]
    pub within_composition: Option<bool>,
    /// Whether this node is a scene root (not itself drawn).
    #[serde(default)]
    pub is_scene: Option<bool>,
    /// Whether this node is a camera (not itself drawn).
    #[serde(default)]
    pub is_camera: Option<bool>,
    /// Whether this node carries 3D content.
    #[serde(default)]
    pub has_3d: Option<bool>,
    /// Whether this node was authored as 3D (used by sorter strategies).
    #[serde(default)]
    pub was_3d: Option<bool>,
    /// The line start point.
    #[serde(default)]
    pub start: Vec<Keyframe3>,
    /// The line end point.
    #[serde(default)]
    pub end: Vec<Keyframe3>,
    /// The line thickness.
    #[serde(default)]
    pub thickness: Vec<Keyframe1>,
    /// Line3dEx start-end thickness multiplier near the start.
    #[serde(default)]
    pub start_thickness: Vec<Keyframe1>,
    /// Line3dEx start-end thickness multiplier near the end.
    #[serde(default)]
    pub end_thickness: Vec<Keyframe1>,
    /// Optional Line3dEx edge sprite path.
    #[serde(default)]
    pub edge_sprite: Option<String>,
    /// Optional Line3dEx cap sprite path.
    #[serde(default)]
    pub cap_sprite: Option<String>,
    /// Whether Line3dEx caps rotate with the line direction.
    #[serde(default)]
    pub oriented_caps: Option<bool>,
    /// Minimum visible edge height for Line3dEx.
    #[serde(default)]
    pub edge_overlap: Option<f64>,
    /// Cap overlap distance in Line3dEx.
    #[serde(default)]
    pub cap_overlap: Option<f64>,
    /// Whether the Line3dEx start cap is enabled.
    #[serde(default)]
    pub enable_start_cap: Option<bool>,
    /// Whether the Line3dEx end cap is enabled.
    #[serde(default)]
    pub enable_end_cap: Option<bool>,
    /// The triangle points `[p0, p1, p2]`.
    #[serde(default)]
    pub points: Vec<Vec<Keyframe3>>,
    /// Mesh vertices.
    #[serde(default)]
    pub vertices: Vec<crate::math::Vec3>,
    /// Mesh faces.
    #[serde(default)]
    pub faces: Vec<MeshFaceInput>,
    /// Material name -> sprite path.
    #[serde(default)]
    pub materials: std::collections::BTreeMap<String, String>,
    /// The sprite bitmap size used for primitive scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
    /// An optional per-field timeline, composed as an extra local transform.
    #[serde(default)]
    pub timeline: Option<TransformTimeline3dInput>,
    /// A 2D scene drawn in this node's local space.
    #[serde(default)]
    pub scene2d: Option<serde_json::Value>,
    #[serde(default)]
    pub children: Vec<NodeInput>,
}

/// Which projection a 3D camera uses.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, Default)]
#[serde(rename_all = "camelCase")]
pub enum CameraKind {
    /// A perspective projection.
    #[default]
    Perspective,
    /// An orthographic/axonometric projection.
    Orthographic,
}

/// A plain keyframe in a timeline clip's channel: its component count (the
/// `value` length) selects the channel shape (1/2/3/4), and `easing` is the
/// [`OsbEasing`] id of the segment from this key to the next (omitted = linear).
#[derive(Debug, Clone, Serialize, Deserialize, Default)]
pub struct TimelineKeyInput {
    pub time: f64,
    #[serde(default)]
    pub value: Vec<f64>,
    #[serde(default)]
    pub easing: Option<u8>,
}

/// A plain timeline clip: a channel placed at `start` (keyframe times are
/// clip-relative).
#[derive(Debug, Clone, Serialize, Deserialize, Default)]
pub struct TimelineClipInput {
    #[serde(default)]
    pub start: f64,
    #[serde(default)]
    pub keys: Vec<TimelineKeyInput>,
}

/// A plain timeline: clips plus nested groups (all sharing the time coordinate).
#[derive(Debug, Clone, Serialize, Deserialize, Default)]
pub struct TimelineInput {
    #[serde(default)]
    pub clips: Vec<TimelineClipInput>,
    #[serde(default)]
    pub children: Vec<TimelineInput>,
}

/// A plain per-field 3D transform timeline (each field is a [`TimelineInput`]).
#[derive(Debug, Clone, Serialize, Deserialize, Default)]
#[serde(rename_all = "camelCase")]
pub struct TransformTimeline3dInput {
    #[serde(default)]
    pub position: TimelineInput,
    #[serde(default)]
    pub scale: TimelineInput,
    #[serde(default)]
    pub rotation: TimelineInput,
    #[serde(default)]
    pub rotation_x: TimelineInput,
    #[serde(default)]
    pub rotation_y: TimelineInput,
    #[serde(default)]
    pub rotation_z: TimelineInput,
    #[serde(default)]
    pub orientation: TimelineInput,
    #[serde(default)]
    pub pivot: TimelineInput,
    #[serde(default)]
    pub z_depth: TimelineInput,
    #[serde(default)]
    pub color: TimelineInput,
    #[serde(default)]
    pub opacity: TimelineInput,
}

/// A keyframed 3D camera node in a plain 3D input.
#[derive(Debug, Clone, Serialize, Deserialize, Default)]
#[serde(rename_all = "camelCase")]
pub struct CameraInput {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The camera's explicit selection index.
    #[serde(default)]
    pub index: Option<i64>,
    /// The projection kind (default perspective).
    #[serde(default)]
    pub kind: Option<CameraKind>,
    #[serde(default)]
    pub position: Vec<Keyframe3>,
    #[serde(default)]
    pub target: Vec<Keyframe3>,
    #[serde(default)]
    pub up: Vec<Keyframe3>,
    #[serde(default)]
    pub vertical_fov: Vec<Keyframe1>,
    #[serde(default)]
    pub horizontal_fov: Vec<Keyframe1>,
    #[serde(default)]
    pub near_clip: Vec<Keyframe1>,
    #[serde(default)]
    pub near_fade: Vec<Keyframe1>,
    #[serde(default)]
    pub far_fade: Vec<Keyframe1>,
    #[serde(default)]
    pub far_clip: Vec<Keyframe1>,
    /// The orthographic view height in world units.
    #[serde(default)]
    pub view_height: Vec<Keyframe1>,
    /// Camera roll about the view direction, in radians.
    #[serde(default)]
    pub roll: Vec<Keyframe1>,
    #[serde(default)]
    pub dof_focus: Vec<Keyframe1>,
    #[serde(default)]
    pub dof_range: Vec<Keyframe1>,
    #[serde(default)]
    pub dof_max_blur: Vec<Keyframe1>,
    #[serde(default)]
    pub resolution: Option<[f64; 2]>,
    /// Node-local scale keyframes.
    #[serde(default)]
    pub scale: Vec<Keyframe3>,
    /// Node-local depth offset keyframes.
    #[serde(default)]
    pub z_depth: Vec<Keyframe1>,
    /// Node-local tint keyframes.
    #[serde(default)]
    pub color: Vec<Keyframe4>,
    /// Node-local opacity keyframes.
    #[serde(default)]
    pub opacity: Vec<Keyframe1>,
    /// The camera node's per-field transform timeline.
    #[serde(default)]
    pub timeline: Option<TransformTimeline3dInput>,
    /// Child nodes attached to the camera node.
    #[serde(default)]
    pub children: Vec<NodeInput>,
}

#[derive(Debug, Clone, Serialize, Deserialize, Default)]
#[serde(rename_all = "camelCase")]
pub struct OptionsInput {
    #[serde(default)]
    pub start_time: Option<f64>,
    #[serde(default)]
    pub end_time: Option<f64>,
    #[serde(default)]
    pub time_step: Option<f64>,
    #[serde(default)]
    pub tolerance_2d: Option<f64>,
    #[serde(default)]
    pub tolerance_1d: Option<f64>,
    #[serde(default)]
    pub decimals: Option<u32>,
    #[serde(default)]
    pub multithreaded: Option<bool>,
    #[serde(default)]
    pub adaptive_sampling: Option<bool>,
    #[serde(default)]
    pub adaptive_tolerance_px: Option<f64>,
    #[serde(default)]
    pub depth_sort: Option<bool>,
    #[serde(default)]
    pub depth_buckets: Option<u8>,
}

/// Plain 3D input for the bake.
#[derive(Debug, Clone, Serialize, Deserialize, Default)]
pub struct Bake3dInput {
    pub nodes: Vec<NodeInput>,
    #[serde(default)]
    pub camera: CameraInput,
    #[serde(default)]
    pub options: OptionsInput,
}

// -- scene-level easing / retiming (M39) ------------------------------------

fn channel_from_4(keys: &[Keyframe4]) -> Channel {
    let mut kv = KeyframedValue::new();
    for key in keys {
        kv.add(
            key.time,
            Color4::new(key.value[0], key.value[1], key.value[2], key.value[3]),
        );
    }
    Channel::Color(kv)
}

fn write_4(channel: Channel, keys: &mut Vec<Keyframe4>) {
    if let Channel::Color(kv) = channel {
        *keys = kv
            .keyframes()
            .iter()
            .map(|key| Keyframe4 {
                time: key.time,
                value: [key.value.r, key.value.g, key.value.b, key.value.a],
            })
            .collect();
    }
}

fn ease_4(keys: &mut Vec<Keyframe4>, easing: OsbEasing, samples: usize) {
    if keys.len() >= 2 {
        write_4(channel_from_4(keys).ease(easing, samples), keys);
    }
}

fn bezier_4(keys: &mut Vec<Keyframe4>, bezier: [f64; 4], samples: usize) {
    if keys.len() >= 2 {
        write_4(
            channel_from_4(keys).ease_bezier(bezier[0], bezier[1], bezier[2], bezier[3], samples),
            keys,
        );
    }
}

fn retime_4(keys: &mut [Keyframe4], factor: f64, anchor: f64) {
    for key in keys {
        key.time = anchor + (key.time - anchor) * factor;
    }
}

fn channel_from_3(keys: &[Keyframe3]) -> Channel {
    let mut kv = KeyframedValue::new();
    for key in keys {
        kv.add(
            key.time,
            Vec3::new(key.value[0], key.value[1], key.value[2]),
        );
    }
    Channel::Vector3(kv)
}

fn channel_from_2(keys: &[Keyframe2]) -> Channel {
    let mut kv = KeyframedValue::new();
    for key in keys {
        kv.add(key.time, Vec2::new(key.value[0], key.value[1]));
    }
    Channel::Vector2(kv)
}

fn channel_from_1(keys: &[Keyframe1]) -> Channel {
    let mut kv = KeyframedValue::new();
    for key in keys {
        kv.add(key.time, key.value);
    }
    Channel::Scalar(kv)
}

fn write_3(channel: Channel, keys: &mut Vec<Keyframe3>) {
    if let Channel::Vector3(kv) = channel {
        *keys = kv
            .keyframes()
            .iter()
            .map(|key| Keyframe3 {
                time: key.time,
                value: [key.value.x, key.value.y, key.value.z],
            })
            .collect();
    }
}

fn write_2(channel: Channel, keys: &mut Vec<Keyframe2>) {
    if let Channel::Vector2(kv) = channel {
        *keys = kv
            .keyframes()
            .iter()
            .map(|key| Keyframe2 {
                time: key.time,
                value: [key.value.x, key.value.y],
            })
            .collect();
    }
}

fn write_1(channel: Channel, keys: &mut Vec<Keyframe1>) {
    if let Channel::Scalar(kv) = channel {
        *keys = kv
            .keyframes()
            .iter()
            .map(|key| Keyframe1 {
                time: key.time,
                value: key.value,
            })
            .collect();
    }
}

fn ease_3(keys: &mut Vec<Keyframe3>, easing: OsbEasing, samples: usize) {
    if keys.len() >= 2 {
        write_3(channel_from_3(keys).ease(easing, samples), keys);
    }
}

fn ease_2(keys: &mut Vec<Keyframe2>, easing: OsbEasing, samples: usize) {
    if keys.len() >= 2 {
        write_2(channel_from_2(keys).ease(easing, samples), keys);
    }
}

fn ease_1(keys: &mut Vec<Keyframe1>, easing: OsbEasing, samples: usize) {
    if keys.len() >= 2 {
        write_1(channel_from_1(keys).ease(easing, samples), keys);
    }
}

fn bezier_3(keys: &mut Vec<Keyframe3>, bezier: [f64; 4], samples: usize) {
    if keys.len() >= 2 {
        write_3(
            channel_from_3(keys).ease_bezier(bezier[0], bezier[1], bezier[2], bezier[3], samples),
            keys,
        );
    }
}

fn bezier_2(keys: &mut Vec<Keyframe2>, bezier: [f64; 4], samples: usize) {
    if keys.len() >= 2 {
        write_2(
            channel_from_2(keys).ease_bezier(bezier[0], bezier[1], bezier[2], bezier[3], samples),
            keys,
        );
    }
}

fn bezier_1(keys: &mut Vec<Keyframe1>, bezier: [f64; 4], samples: usize) {
    if keys.len() >= 2 {
        write_1(
            channel_from_1(keys).ease_bezier(bezier[0], bezier[1], bezier[2], bezier[3], samples),
            keys,
        );
    }
}

fn clip_channel(clip: &TimelineClipInput) -> Option<Channel> {
    let first = clip.keys.first()?;
    let components = first.value.len();
    let mut scalar = KeyframedValue::new();
    let mut vector2 = KeyframedValue::new();
    let mut vector3 = KeyframedValue::new();
    let mut color = KeyframedValue::new();
    for key in &clip.keys {
        let value = |index: usize| key.value.get(index).copied().unwrap_or(0.0);
        match components {
            1 => {
                scalar.add(key.time, value(0));
            }
            2 => {
                vector2.add(key.time, Vec2::new(value(0), value(1)));
            }
            3 => {
                vector3.add(key.time, Vec3::new(value(0), value(1), value(2)));
            }
            4 => {
                color.add(
                    key.time,
                    Color4::new(value(0), value(1), value(2), value(3)),
                );
            }
            _ => return None,
        }
    }
    Some(match components {
        1 => Channel::Scalar(scalar),
        2 => Channel::Vector2(vector2),
        3 => Channel::Vector3(vector3),
        4 => Channel::Color(color),
        _ => return None,
    })
}

fn write_clip_channel(clip: &mut TimelineClipInput, channel: Channel) {
    match channel {
        Channel::Scalar(kv) => {
            clip.keys = kv
                .keyframes()
                .iter()
                .map(|key| TimelineKeyInput {
                    time: key.time,
                    value: vec![key.value],
                    easing: None,
                })
                .collect();
        }
        Channel::Vector2(kv) => {
            clip.keys = kv
                .keyframes()
                .iter()
                .map(|key| TimelineKeyInput {
                    time: key.time,
                    value: vec![key.value.x, key.value.y],
                    easing: None,
                })
                .collect();
        }
        Channel::Vector3(kv) => {
            clip.keys = kv
                .keyframes()
                .iter()
                .map(|key| TimelineKeyInput {
                    time: key.time,
                    value: vec![key.value.x, key.value.y, key.value.z],
                    easing: None,
                })
                .collect();
        }
        Channel::Color(kv) => {
            clip.keys = kv
                .keyframes()
                .iter()
                .map(|key| TimelineKeyInput {
                    time: key.time,
                    value: vec![key.value.r, key.value.g, key.value.b, key.value.a],
                    easing: None,
                })
                .collect();
        }
    }
}

fn ease_timeline(timeline: &mut TimelineInput, easing: OsbEasing, samples: usize) {
    for clip in &mut timeline.clips {
        if let Some(channel) = clip_channel(clip) {
            write_clip_channel(clip, channel.ease(easing, samples));
        }
    }
    for child in &mut timeline.children {
        ease_timeline(child, easing, samples);
    }
}

fn bezier_timeline(timeline: &mut TimelineInput, bezier: [f64; 4], samples: usize) {
    for clip in &mut timeline.clips {
        if let Some(channel) = clip_channel(clip) {
            write_clip_channel(
                clip,
                channel.ease_bezier(bezier[0], bezier[1], bezier[2], bezier[3], samples),
            );
        }
    }
    for child in &mut timeline.children {
        bezier_timeline(child, bezier, samples);
    }
}

fn retime_timeline(timeline: &mut TimelineInput, factor: f64, anchor: f64) {
    for clip in &mut timeline.clips {
        clip.start = anchor + (clip.start - anchor) * factor;
        for key in &mut clip.keys {
            key.time *= factor;
        }
    }
    for child in &mut timeline.children {
        retime_timeline(child, factor, anchor);
    }
}

fn retime_3(keys: &mut [Keyframe3], factor: f64, anchor: f64) {
    for key in keys {
        key.time = anchor + (key.time - anchor) * factor;
    }
}

fn retime_2(keys: &mut [Keyframe2], factor: f64, anchor: f64) {
    for key in keys {
        key.time = anchor + (key.time - anchor) * factor;
    }
}

fn retime_1(keys: &mut [Keyframe1], factor: f64, anchor: f64) {
    for key in keys {
        key.time = anchor + (key.time - anchor) * factor;
    }
}

impl NodeInput {
    /// Re-eases every keyframe channel (including the per-field timeline and
    /// descendant nodes) so the resulting linear channel follows `easing`.
    pub fn apply_easing(&mut self, easing: OsbEasing, samples: usize) {
        ease_3(&mut self.position, easing, samples);
        ease_3(&mut self.scale, easing, samples);
        ease_3(&mut self.rotation, easing, samples);
        ease_1(&mut self.rotation_x, easing, samples);
        ease_1(&mut self.rotation_y, easing, samples);
        ease_1(&mut self.rotation_z, easing, samples);
        ease_4(&mut self.orientation, easing, samples);
        ease_3(&mut self.pivot, easing, samples);
        ease_2(&mut self.sprite_scale, easing, samples);
        ease_1(&mut self.sprite_rotation, easing, samples);
        ease_1(&mut self.z_depth, easing, samples);
        ease_1(&mut self.start_thickness, easing, samples);
        ease_1(&mut self.end_thickness, easing, samples);
        if let Some(timeline) = &mut self.timeline {
            ease_timeline(&mut timeline.position, easing, samples);
            ease_timeline(&mut timeline.scale, easing, samples);
            ease_timeline(&mut timeline.rotation, easing, samples);
            ease_timeline(&mut timeline.rotation_x, easing, samples);
            ease_timeline(&mut timeline.rotation_y, easing, samples);
            ease_timeline(&mut timeline.rotation_z, easing, samples);
            ease_timeline(&mut timeline.orientation, easing, samples);
            ease_timeline(&mut timeline.pivot, easing, samples);
            ease_timeline(&mut timeline.z_depth, easing, samples);
            ease_timeline(&mut timeline.color, easing, samples);
            ease_timeline(&mut timeline.opacity, easing, samples);
        }
        for child in &mut self.children {
            child.apply_easing(easing, samples);
        }
    }

    /// Re-eases every channel following a cubic-bezier curve.
    pub fn apply_bezier(&mut self, bezier: [f64; 4], samples: usize) {
        bezier_3(&mut self.position, bezier, samples);
        bezier_3(&mut self.scale, bezier, samples);
        bezier_3(&mut self.rotation, bezier, samples);
        bezier_1(&mut self.rotation_x, bezier, samples);
        bezier_1(&mut self.rotation_y, bezier, samples);
        bezier_1(&mut self.rotation_z, bezier, samples);
        bezier_4(&mut self.orientation, bezier, samples);
        bezier_3(&mut self.pivot, bezier, samples);
        bezier_2(&mut self.sprite_scale, bezier, samples);
        bezier_1(&mut self.sprite_rotation, bezier, samples);
        bezier_1(&mut self.z_depth, bezier, samples);
        bezier_1(&mut self.start_thickness, bezier, samples);
        bezier_1(&mut self.end_thickness, bezier, samples);
        if let Some(timeline) = &mut self.timeline {
            bezier_timeline(&mut timeline.position, bezier, samples);
            bezier_timeline(&mut timeline.scale, bezier, samples);
            bezier_timeline(&mut timeline.rotation, bezier, samples);
            bezier_timeline(&mut timeline.rotation_x, bezier, samples);
            bezier_timeline(&mut timeline.rotation_y, bezier, samples);
            bezier_timeline(&mut timeline.rotation_z, bezier, samples);
            bezier_timeline(&mut timeline.orientation, bezier, samples);
            bezier_timeline(&mut timeline.pivot, bezier, samples);
            bezier_timeline(&mut timeline.z_depth, bezier, samples);
            bezier_timeline(&mut timeline.color, bezier, samples);
            bezier_timeline(&mut timeline.opacity, bezier, samples);
        }
        for child in &mut self.children {
            child.apply_bezier(bezier, samples);
        }
    }

    /// Scales every keyframe time about `anchor` by `factor` (the whole subtree).
    pub fn retime(&mut self, factor: f64, anchor: f64) {
        if let Some(delay) = &mut self.frame_delay {
            *delay *= factor;
        }
        retime_3(&mut self.position, factor, anchor);
        retime_3(&mut self.scale, factor, anchor);
        retime_3(&mut self.rotation, factor, anchor);
        retime_1(&mut self.rotation_x, factor, anchor);
        retime_1(&mut self.rotation_y, factor, anchor);
        retime_1(&mut self.rotation_z, factor, anchor);
        retime_4(&mut self.orientation, factor, anchor);
        retime_3(&mut self.pivot, factor, anchor);
        retime_2(&mut self.sprite_scale, factor, anchor);
        retime_1(&mut self.sprite_rotation, factor, anchor);
        retime_1(&mut self.z_depth, factor, anchor);
        retime_1(&mut self.start_thickness, factor, anchor);
        retime_1(&mut self.end_thickness, factor, anchor);
        if let Some(timeline) = &mut self.timeline {
            retime_timeline(&mut timeline.position, factor, anchor);
            retime_timeline(&mut timeline.scale, factor, anchor);
            retime_timeline(&mut timeline.rotation, factor, anchor);
            retime_timeline(&mut timeline.rotation_x, factor, anchor);
            retime_timeline(&mut timeline.rotation_y, factor, anchor);
            retime_timeline(&mut timeline.rotation_z, factor, anchor);
            retime_timeline(&mut timeline.orientation, factor, anchor);
            retime_timeline(&mut timeline.pivot, factor, anchor);
            retime_timeline(&mut timeline.z_depth, factor, anchor);
            retime_timeline(&mut timeline.color, factor, anchor);
            retime_timeline(&mut timeline.opacity, factor, anchor);
        }
        for child in &mut self.children {
            child.retime(factor, anchor);
        }
    }
}

impl CameraInput {
    /// Re-eases every camera channel.
    pub fn apply_easing(&mut self, easing: OsbEasing, samples: usize) {
        ease_3(&mut self.position, easing, samples);
        ease_3(&mut self.target, easing, samples);
        ease_3(&mut self.up, easing, samples);
        ease_1(&mut self.vertical_fov, easing, samples);
        ease_1(&mut self.horizontal_fov, easing, samples);
        ease_1(&mut self.near_clip, easing, samples);
        ease_1(&mut self.far_clip, easing, samples);
        ease_1(&mut self.roll, easing, samples);
        ease_1(&mut self.dof_focus, easing, samples);
        ease_1(&mut self.dof_range, easing, samples);
        ease_1(&mut self.dof_max_blur, easing, samples);
    }

    /// Re-eases every camera channel following a cubic-bezier curve.
    pub fn apply_bezier(&mut self, bezier: [f64; 4], samples: usize) {
        bezier_3(&mut self.position, bezier, samples);
        bezier_3(&mut self.target, bezier, samples);
        bezier_3(&mut self.up, bezier, samples);
        bezier_1(&mut self.vertical_fov, bezier, samples);
        bezier_1(&mut self.horizontal_fov, bezier, samples);
        bezier_1(&mut self.near_clip, bezier, samples);
        bezier_1(&mut self.far_clip, bezier, samples);
        bezier_1(&mut self.roll, bezier, samples);
        bezier_1(&mut self.dof_focus, bezier, samples);
        bezier_1(&mut self.dof_range, bezier, samples);
        bezier_1(&mut self.dof_max_blur, bezier, samples);
    }

    /// Scales every camera keyframe time about `anchor` by `factor`.
    pub fn retime(&mut self, factor: f64, anchor: f64) {
        retime_3(&mut self.position, factor, anchor);
        retime_3(&mut self.target, factor, anchor);
        retime_3(&mut self.up, factor, anchor);
        retime_1(&mut self.vertical_fov, factor, anchor);
        retime_1(&mut self.horizontal_fov, factor, anchor);
        retime_1(&mut self.near_clip, factor, anchor);
        retime_1(&mut self.far_clip, factor, anchor);
        retime_1(&mut self.roll, factor, anchor);
        retime_1(&mut self.dof_focus, factor, anchor);
        retime_1(&mut self.dof_range, factor, anchor);
        retime_1(&mut self.dof_max_blur, factor, anchor);
    }
}

impl Bake3dInput {
    /// Re-eases every node and camera channel in the whole scene.
    pub fn apply_easing(&mut self, easing: OsbEasing, samples: usize) {
        for node in &mut self.nodes {
            node.apply_easing(easing, samples);
        }
        self.camera.apply_easing(easing, samples);
    }

    /// Re-eases every node and camera channel following a cubic-bezier curve.
    pub fn apply_bezier(&mut self, bezier: [f64; 4], samples: usize) {
        for node in &mut self.nodes {
            node.apply_bezier(bezier, samples);
        }
        self.camera.apply_bezier(bezier, samples);
    }

    /// Scales the whole scene (nodes, timelines and camera) in time about
    /// `anchor` by `factor`.
    pub fn retime(&mut self, factor: f64, anchor: f64) {
        for node in &mut self.nodes {
            node.retime(factor, anchor);
        }
        self.camera.retime(factor, anchor);
    }
}

/// Builds the scene tree, camera and options from plain input.
pub fn build_scene(input: &Bake3dInput) -> (Node3d, PerspectiveCamera, BakeOptions) {
    let camera = build_perspective_camera(&input.camera);
    let (root, _, options) = build_scene_parts(input, Camera3d::Perspective(camera.clone()));
    (root, camera, options)
}

/// Builds a scene with the camera kind selected by the input.
pub fn build_scene_with_camera(input: &Bake3dInput) -> (Node3d, Camera3d, BakeOptions) {
    let camera = build_camera(&input.camera);
    build_scene_parts(input, camera)
}

fn build_scene_parts(input: &Bake3dInput, camera: Camera3d) -> (Node3d, Camera3d, BakeOptions) {
    let mut root = Node3d::default();
    for node in &input.nodes {
        root.add(build_node(node));
    }
    (root, camera, build_options(&input.options))
}

fn build_options(input: &OptionsInput) -> BakeOptions {
    let mut options = BakeOptions::default();
    if let Some(v) = input.start_time {
        options.start_time = v;
    }
    if let Some(v) = input.end_time {
        options.end_time = v;
    }
    if let Some(v) = input.time_step {
        options.time_step = v;
    }
    if let Some(v) = input.tolerance_2d {
        options.tolerance_2d = v;
    }
    if let Some(v) = input.tolerance_1d {
        options.tolerance_1d = v;
    }
    if let Some(v) = input.decimals {
        options.decimals = v;
    }
    if let Some(v) = input.multithreaded {
        options.multithreaded = v;
    }
    if let Some(v) = input.adaptive_sampling {
        options.adaptive_sampling = v;
    }
    if let Some(v) = input.adaptive_tolerance_px {
        options.adaptive_tolerance_px = v;
    }
    if let Some(v) = input.depth_sort {
        options.depth_sort = v;
    }
    if let Some(v) = input.depth_buckets {
        options.depth_buckets = v;
    }
    options
}

/// Builds the camera selected by the input.
pub fn build_camera(input: &CameraInput) -> Camera3d {
    match input.kind.unwrap_or_default() {
        CameraKind::Perspective => Camera3d::Perspective(build_perspective_camera(input)),
        CameraKind::Orthographic => Camera3d::Orthographic(build_orthographic_camera(input)),
    }
}

fn apply_camera_identity(input: &CameraInput, camera: &mut PerspectiveCamera) {
    camera.name = input.name.clone().unwrap_or_default();
    camera.index = input.index;
    apply_camera_nodes(
        input,
        &mut camera.scale,
        &mut camera.z_depth,
        &mut camera.color,
        &mut camera.opacity,
        &mut camera.timeline,
    );
    camera.children = input
        .children
        .iter()
        .map(|child| build_node(child))
        .collect();
}

fn apply_camera_identity_ortho(input: &CameraInput, camera: &mut OrthographicCamera) {
    camera.name = input.name.clone().unwrap_or_default();
    camera.index = input.index;
    apply_camera_nodes(
        input,
        &mut camera.scale,
        &mut camera.z_depth,
        &mut camera.color,
        &mut camera.opacity,
        &mut camera.timeline,
    );
    camera.children = input
        .children
        .iter()
        .map(|child| build_node(child))
        .collect();
}

fn apply_camera_nodes(
    input: &CameraInput,
    scale: &mut KeyframedValue<Vec3>,
    z_depth: &mut KeyframedValue<f64>,
    color: &mut KeyframedValue<Color4>,
    opacity: &mut KeyframedValue<f64>,
    timeline: &mut Option<TransformTimeline3d>,
) {
    for kf in &input.scale {
        scale.add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
    }
    for kf in &input.z_depth {
        z_depth.add(kf.time, kf.value);
    }
    for kf in &input.color {
        color.add(
            kf.time,
            Color4::new(kf.value[0], kf.value[1], kf.value[2], kf.value[3]),
        );
    }
    for kf in &input.opacity {
        opacity.add(kf.time, kf.value);
    }
    if let Some(source) = &input.timeline {
        *timeline = Some(build_transform_timeline3d(source));
    }
}

fn build_perspective_camera(input: &CameraInput) -> PerspectiveCamera {
    let mut camera = PerspectiveCamera::default();
    apply_camera_identity(input, &mut camera);
    apply_camera_common(
        input,
        &mut camera.resolution,
        &mut camera.position_x,
        &mut camera.position_y,
        &mut camera.position_z,
        &mut camera.target_position,
        &mut camera.up,
        &mut camera.near_clip,
        &mut camera.near_fade,
        &mut camera.far_fade,
        &mut camera.far_clip,
        &mut camera.roll,
        &mut camera.dof_focus,
        &mut camera.dof_range,
        &mut camera.dof_max_blur,
    );
    for kf in &input.vertical_fov {
        camera.vertical_fov.add(kf.time, kf.value);
    }
    for kf in &input.horizontal_fov {
        camera.horizontal_fov.add(kf.time, kf.value);
    }
    camera
}

fn build_orthographic_camera(input: &CameraInput) -> OrthographicCamera {
    let mut camera = OrthographicCamera::default();
    apply_camera_identity_ortho(input, &mut camera);
    let mut near_fade = KeyframedValue::new();
    let mut far_fade = KeyframedValue::new();
    apply_camera_common(
        input,
        &mut camera.resolution,
        &mut camera.position_x,
        &mut camera.position_y,
        &mut camera.position_z,
        &mut camera.target_position,
        &mut camera.up,
        &mut camera.near_clip,
        &mut near_fade,
        &mut far_fade,
        &mut camera.far_clip,
        &mut camera.roll,
        &mut camera.dof_focus,
        &mut camera.dof_range,
        &mut camera.dof_max_blur,
    );
    for kf in &input.view_height {
        camera.view_height.add(kf.time, kf.value);
    }
    camera
}

#[allow(clippy::too_many_arguments)]
fn apply_camera_common(
    input: &CameraInput,
    resolution: &mut Vec2,
    position_x: &mut KeyframedValue<f64>,
    position_y: &mut KeyframedValue<f64>,
    position_z: &mut KeyframedValue<f64>,
    target: &mut KeyframedValue<Vec3>,
    up: &mut KeyframedValue<Vec3>,
    near_clip: &mut KeyframedValue<f64>,
    near_fade: &mut KeyframedValue<f64>,
    far_fade: &mut KeyframedValue<f64>,
    far_clip: &mut KeyframedValue<f64>,
    roll: &mut KeyframedValue<f64>,
    dof_focus: &mut KeyframedValue<f64>,
    dof_range: &mut KeyframedValue<f64>,
    dof_max_blur: &mut KeyframedValue<f64>,
) {
    if let Some(value) = input.resolution {
        *resolution = Vec2::new(value[0], value[1]);
    }
    for kf in &input.position {
        position_x.add(kf.time, kf.value[0]);
        position_y.add(kf.time, kf.value[1]);
        position_z.add(kf.time, kf.value[2]);
    }
    for kf in &input.target {
        target.add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
    }
    for kf in &input.up {
        up.add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
    }
    for kf in &input.near_clip {
        near_clip.add(kf.time, kf.value);
    }
    for kf in &input.near_fade {
        near_fade.add(kf.time, kf.value);
    }
    for kf in &input.far_fade {
        far_fade.add(kf.time, kf.value);
    }
    for kf in &input.far_clip {
        far_clip.add(kf.time, kf.value);
    }
    for kf in &input.roll {
        roll.add(kf.time, kf.value);
    }
    for kf in &input.dof_focus {
        dof_focus.add(kf.time, kf.value);
    }
    for kf in &input.dof_range {
        dof_range.add(kf.time, kf.value);
    }
    for kf in &input.dof_max_blur {
        dof_max_blur.add(kf.time, kf.value);
    }
}

fn build_node(input: &NodeInput) -> Box<dyn Object3d> {
    let node = build_node_base(input);
    match node_kind(input) {
        NodeKind::Group => {
            let mut node = node;
            add_children(&mut node, &input.children);
            Box::new(node)
        }
        NodeKind::Sprite => {
            let mut sprite = Sprite3d::new(input.sprite.clone(), node_origin(input));
            sprite.additive = input.additive.unwrap_or(false);
            sprite.rotation_mode = parse_rotation_mode(input.rotation_mode.as_deref());
            sprite.frames = input.frames.clone();
            sprite.frame_delay = input.frame_delay.unwrap_or(0.0);
            sprite.use_distance_fade = input.use_distance_fade.unwrap_or(true);
            for kf in &input.sprite_scale {
                sprite
                    .sprite_scale
                    .add(kf.time, Vec2::new(kf.value[0], kf.value[1]));
            }
            for kf in &input.sprite_rotation {
                sprite.sprite_rotation.add(kf.time, kf.value);
            }
            sprite.node = node;
            add_children(&mut sprite.node, &input.children);
            Box::new(sprite)
        }
        NodeKind::Line => {
            let mut line = Line3d::new(input.sprite.clone(), node_origin(input));
            line.use_distance_fade = input.use_distance_fade.unwrap_or(true);
            line.bitmap_size = bitmap_size(input);
            for kf in &input.start {
                line.start
                    .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
            }
            for kf in &input.end {
                line.end
                    .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
            }
            for kf in &input.thickness {
                line.thickness.add(kf.time, kf.value);
            }
            line.node = node;
            add_children(&mut line.node, &input.children);
            Box::new(line)
        }
        NodeKind::LineEx => {
            let mut line = Line3dEx::new(input.sprite.clone());
            line.use_distance_fade = input.use_distance_fade.unwrap_or(true);
            line.bitmap_size = bitmap_size(input);
            line.edge_path = input.edge_sprite.clone();
            line.cap_path = input.cap_sprite.clone();
            line.oriented_caps = input.oriented_caps.unwrap_or(false);
            line.edge_overlap = input.edge_overlap.unwrap_or(0.5);
            line.cap_overlap = input.cap_overlap.unwrap_or(0.2);
            line.enable_start_cap = input.enable_start_cap.unwrap_or(true);
            line.enable_end_cap = input.enable_end_cap.unwrap_or(true);
            for kf in &input.start {
                line.start
                    .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
            }
            for kf in &input.end {
                line.end
                    .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
            }
            for kf in &input.thickness {
                line.thickness.add(kf.time, kf.value);
            }
            for kf in &input.start_thickness {
                line.start_thickness.add(kf.time, kf.value);
            }
            for kf in &input.end_thickness {
                line.end_thickness.add(kf.time, kf.value);
            }
            line.node = node;
            add_children(&mut line.node, &input.children);
            Box::new(line)
        }
        NodeKind::Triangle => {
            let mut triangle = Triangle3d::new(input.sprite.clone(), node_origin(input));
            triangle.bitmap_size = bitmap_size(input);
            for (index, point) in input.points.iter().take(3).enumerate() {
                for kf in point {
                    triangle.points[index]
                        .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
                }
            }
            triangle.node = node;
            add_children(&mut triangle.node, &input.children);
            Box::new(triangle)
        }
        NodeKind::Mesh => {
            let mut mesh = Mesh3d::new();
            mesh.node = node;
            mesh.vertices = input.vertices.clone();
            mesh.faces = input
                .faces
                .iter()
                .map(|face| Face {
                    indices: face.indices.clone(),
                    material: face.material.clone(),
                })
                .collect();
            mesh.materials = input.materials.clone();
            mesh.bitmap_size = bitmap_size(input);
            add_children(&mut mesh.node, &input.children);
            Box::new(mesh)
        }
    }
}

fn node_kind(input: &NodeInput) -> NodeKind {
    if let Some(kind) = input.kind {
        return kind;
    }
    if !input.start_thickness.is_empty()
        || !input.end_thickness.is_empty()
        || input.edge_sprite.is_some()
        || input.cap_sprite.is_some()
    {
        NodeKind::LineEx
    } else if !input.start.is_empty() || !input.end.is_empty() || !input.thickness.is_empty() {
        NodeKind::Line
    } else if !input.points.is_empty() {
        NodeKind::Triangle
    } else if !input.vertices.is_empty() || !input.faces.is_empty() {
        NodeKind::Mesh
    } else if input.sprite.is_empty() {
        NodeKind::Group
    } else {
        NodeKind::Sprite
    }
}

fn node_origin(input: &NodeInput) -> OsbOrigin {
    OsbOrigin::from_index(input.origin.unwrap_or(4) as usize)
}

fn bitmap_size(input: &NodeInput) -> Vec2 {
    input
        .bitmap_size
        .map(|size| Vec2::new(size[0], size[1]))
        .unwrap_or(Vec2::ONE)
}

pub fn build_node_base(input: &NodeInput) -> Node3d {
    let mut node = Node3d::new(input.name.clone().unwrap_or_default());
    node.layer = input.layer;
    for kf in &input.position {
        node.position
            .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
    }
    for kf in &input.scale {
        node.scale
            .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
    }
    for kf in &input.rotation {
        node.rotation
            .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
    }
    for kf in &input.rotation_x {
        node.rotation_x.add(kf.time, kf.value);
    }
    for kf in &input.rotation_y {
        node.rotation_y.add(kf.time, kf.value);
    }
    for kf in &input.rotation_z {
        node.rotation_z.add(kf.time, kf.value);
    }
    for kf in &input.orientation {
        node.orientation.add(
            kf.time,
            Quaternion::new(kf.value[0], kf.value[1], kf.value[2], kf.value[3]),
        );
    }
    for kf in &input.pivot {
        node.pivot
            .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
    }
    for kf in &input.z_depth {
        node.z_depth.add(kf.time, kf.value);
    }
    for kf in &input.color {
        node.color.add(
            kf.time,
            Color4::new(kf.value[0], kf.value[1], kf.value[2], kf.value[3]),
        );
    }
    for kf in &input.opacity {
        node.opacity.add(kf.time, kf.value);
    }
    node.inherits_color = input.inherits_color.unwrap_or(true);
    node.inherits_opacity = input.inherits_opacity.unwrap_or(true);
    node.inherits_rotation = input.inherits_rotation.unwrap_or(true);
    node.inherits_z_depth = input.inherits_z_depth.unwrap_or(true);
    node.sorter_type = input.sorter.unwrap_or_default();
    node.sort_index = input.sort_index.unwrap_or(0.0);
    node.draw_below_parent = input.draw_below_parent.unwrap_or(false);
    node.in_point = input.in_point;
    node.out_point = input.out_point;
    node.children_inherit_layer = input.children_inherit_layer.unwrap_or(false);
    node.within_composition = input.within_composition.unwrap_or(false);
    node.is_scene = input.is_scene.unwrap_or(false);
    node.is_camera = input.is_camera.unwrap_or(false);
    node.has_3d = input.has_3d.unwrap_or(false);
    node.was_3d = input.was_3d.unwrap_or(false);
    if let Some(timeline) = &input.timeline {
        node.timeline = Some(build_transform_timeline3d(timeline));
    }
    node
}

fn add_children(node: &mut Node3d, children: &[NodeInput]) {
    for child in children {
        node.add(build_node(child));
    }
}

/// Builds a runtime [`Channel`] from plain timeline keys; the first key's value
/// length selects the shape (1/2/3/4 components).
fn build_timeline_channel(keys: &[TimelineKeyInput]) -> Channel {
    let dimension = keys.first().map(|key| key.value.len()).unwrap_or(1);
    let easing = |key: &TimelineKeyInput| {
        key.easing
            .and_then(OsbEasing::from_id)
            .unwrap_or(OsbEasing::None)
    };
    let component =
        |key: &TimelineKeyInput, index: usize| key.value.get(index).copied().unwrap_or(0.0);
    match dimension {
        2 => {
            let mut kv = KeyframedValue::new();
            for key in keys {
                kv.add_eased(
                    key.time,
                    Vec2::new(component(key, 0), component(key, 1)),
                    easing(key),
                );
            }
            Channel::Vector2(kv)
        }
        3 => {
            let mut kv = KeyframedValue::new();
            for key in keys {
                kv.add_eased(
                    key.time,
                    Vec3::new(component(key, 0), component(key, 1), component(key, 2)),
                    easing(key),
                );
            }
            Channel::Vector3(kv)
        }
        4 => {
            let mut kv = KeyframedValue::new();
            for key in keys {
                kv.add_eased(
                    key.time,
                    Color4::new(
                        component(key, 0),
                        component(key, 1),
                        component(key, 2),
                        component(key, 3),
                    ),
                    easing(key),
                );
            }
            Channel::Color(kv)
        }
        _ => {
            let mut kv = KeyframedValue::new();
            for key in keys {
                kv.add_eased(key.time, component(key, 0), easing(key));
            }
            Channel::Scalar(kv)
        }
    }
}

/// Builds a runtime [`Timeline`] from plain clips and nested groups.
fn build_timeline(input: &TimelineInput) -> Timeline {
    let mut timeline = Timeline::new();
    for clip in &input.clips {
        timeline.add(build_timeline_channel(&clip.keys), clip.start);
    }
    for child in &input.children {
        timeline.add_child(build_timeline(child));
    }
    timeline
}

/// Builds a runtime [`TransformTimeline3d`] from its plain input.
fn build_transform_timeline3d(input: &TransformTimeline3dInput) -> TransformTimeline3d {
    TransformTimeline3d {
        position: build_timeline(&input.position),
        scale: build_timeline(&input.scale),
        rotation: build_timeline(&input.rotation),
        rotation_x: build_timeline(&input.rotation_x),
        rotation_y: build_timeline(&input.rotation_y),
        rotation_z: build_timeline(&input.rotation_z),
        orientation: build_timeline(&input.orientation),
        pivot: build_timeline(&input.pivot),
        z_depth: build_timeline(&input.z_depth),
        color: build_timeline(&input.color),
        opacity: build_timeline(&input.opacity),
    }
}

fn parse_rotation_mode(value: Option<&str>) -> RotationMode {
    match value.map(str::to_ascii_lowercase).as_deref() {
        Some("fixed") => RotationMode::Fixed,
        Some("unitx") => RotationMode::UnitX,
        Some("unity") => RotationMode::UnitY,
        _ => RotationMode::UnitX,
    }
}

/// Builds and bakes plain 3D input.
pub fn bake_input(input: &Bake3dInput) -> BakedStoryboard {
    let (root, camera, options) = build_scene_with_camera(input);
    bake(&root, &camera, &options)
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn builds_and_bakes_plain_input() {
        let input: Bake3dInput = serde_json::from_str(
            r#"{
                "nodes": [{ "sprite": "sb/dot.png" }],
                "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
                "options": { "endTime": 0 }
            }"#,
        )
        .unwrap();
        let baked = bake_input(&input);
        assert_eq!(baked.sprites.len(), 1);
        let position = baked.sprites[0].position.value_at(0.0).unwrap();
        assert!((position.x - 427.0).abs() < 0.5);
        assert!((position.y - 240.0).abs() < 0.5);
    }

    #[test]
    fn a_node_timeline_matches_a_static_position() {
        let with_timeline: Bake3dInput = serde_json::from_str(
            r#"{
                "nodes": [{
                    "sprite": "sb/dot.png",
                    "timeline": {
                        "position": { "clips": [{ "start": 0, "keys": [
                            { "time": 0, "value": [2, 0, 0] },
                            { "time": 1000, "value": [2, 0, 0] }
                        ] }] }
                    }
                }],
                "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] }
            }"#,
        )
        .unwrap();
        let with_static: Bake3dInput = serde_json::from_str(
            r#"{
                "nodes": [{ "sprite": "sb/dot.png", "position": [{ "time": 0, "value": [2, 0, 0] }] }],
                "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] }
            }"#,
        )
        .unwrap();
        let a = bake_input(&with_timeline);
        let b = bake_input(&with_static);
        assert_eq!(a.sprites.len(), 1);
        let pa = a.sprites[0].position.value_at(0.0).unwrap();
        let pb = b.sprites[0].position.value_at(0.0).unwrap();
        assert!((pa.x - pb.x).abs() < 1e-6, "{pa:?} vs {pb:?}");
        assert!((pa.y - pb.y).abs() < 1e-6, "{pa:?} vs {pb:?}");
    }

    #[test]
    fn scene_easing_expands_node_camera_and_timeline_channels() {
        let mut scene: Bake3dInput = serde_json::from_str(
            r#"{
                "nodes": [{
                    "sprite": "sb/dot.png",
                    "position": [{ "time": 0, "value": [0, 0, 0] }, { "time": 100, "value": [100, 0, 0] }],
                    "children": [{
                        "sprite": "sb/child.png",
                        "zDepth": [{ "time": 0, "value": 0 }, { "time": 100, "value": 10 }],
                        "timeline": { "position": { "clips": [{ "start": 0, "keys": [
                            { "time": 0, "value": [0, 0, 0] },
                            { "time": 100, "value": [10, 0, 0] }
                        ] }] } }
                    }]
                }],
                "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }, { "time": 100, "value": [0, 0, 10] }] }
            }"#,
        )
        .unwrap();
        scene.apply_easing(crate::animations::OsbEasing::InQuad, 4);
        assert!(scene.nodes[0].position.len() > 2);
        assert!(scene.nodes[0].children[0].z_depth.len() > 2);
        assert!(scene.camera.position.len() > 2);
        let timeline = scene.nodes[0].children[0].timeline.as_ref().unwrap();
        assert!(timeline.position.clips[0].keys.len() > 2);
        // The eased channel still spans the same time range.
        assert_eq!(scene.nodes[0].position.last().unwrap().time, 100.0);
    }

    #[test]
    fn scene_retime_scales_nodes_timelines_and_camera() {
        let mut scene: Bake3dInput = serde_json::from_str(
            r#"{
                "nodes": [{
                    "sprite": "sb/dot.png",
                    "position": [{ "time": 0, "value": [0, 0, 0] }, { "time": 100, "value": [100, 0, 0] }],
                    "timeline": { "scale": { "clips": [{ "start": 50, "keys": [
                        { "time": 0, "value": [1, 1, 1] },
                        { "time": 50, "value": [2, 2, 2] }
                    ] }] } }
                }],
                "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }, { "time": 100, "value": [0, 0, 10] }] }
            }"#,
        )
        .unwrap();
        scene.retime(2.0, 0.0);
        assert_eq!(scene.nodes[0].position.last().unwrap().time, 200.0);
        assert_eq!(scene.camera.position.last().unwrap().time, 200.0);
        let timeline = scene.nodes[0].timeline.as_ref().unwrap();
        assert_eq!(timeline.scale.clips[0].start, 100.0);
        assert_eq!(timeline.scale.clips[0].keys.last().unwrap().time, 100.0);
    }

    #[test]
    fn builds_a_real_group_node_from_an_empty_sprite() {
        let input: Bake3dInput = serde_json::from_str(
            r#"{ "nodes": [{ "sprite": "" }], "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] } }"#,
        )
        .unwrap();
        let (root, _, _) = build_scene_with_camera(&input);
        assert_eq!(root.children.len(), 1);
        assert_eq!(root.children[0].name(), "");
        assert!(root.children[0].children().is_empty());
        assert!(bake_input(&input).sprites.is_empty());
    }

    #[test]
    fn builds_line_triangle_and_mesh_objects() {
        let input: Bake3dInput = serde_json::from_str(
            r#"{
                "nodes": [
                    {
                        "kind": "line", "sprite": "sb/line.png", "bitmapSize": [64, 8],
                        "start": [{ "time": 0, "value": [-100, 0, 0] }],
                        "end": [{ "time": 0, "value": [100, 0, 0] }],
                        "thickness": [{ "time": 0, "value": 8 }]
                    },
                    {
                        "kind": "triangle", "sprite": "sb/triangle.png", "bitmapSize": [64, 64],
                        "points": [
                            [{ "time": 0, "value": [-100, -100, 0] }],
                            [{ "time": 0, "value": [100, -100, 0] }],
                            [{ "time": 0, "value": [0, 100, 0] }]
                        ]
                    },
                    {
                        "kind": "mesh", "sprite": "sb/mesh.png", "bitmapSize": [64, 64],
                        "vertices": [[-100, -100, 0], [100, -100, 0], [0, 100, 0]],
                        "faces": [{ "indices": [0, 1, 2], "material": "" }],
                        "materials": { "": "sb/mesh.png" }
                    }
                ],
                "camera": { "position": [{ "time": 0, "value": [0, 0, 500] }] },
                "options": { "endTime": 0 }
            }"#,
        )
        .unwrap();
        let baked = bake_input(&input);
        let paths: Vec<&str> = baked
            .sprites
            .iter()
            .map(|sprite| sprite.sprite_path.as_str())
            .collect();
        assert!(paths.contains(&"sb/line.png"));
        assert!(
            paths
                .iter()
                .filter(|path| **path == "sb/triangle.png")
                .count()
                >= 2
        );
        assert!(paths.contains(&"sb/mesh.png"));
    }

    #[test]
    fn node_color_opacity_and_inheritance_reach_the_bake() {
        let input: Bake3dInput = serde_json::from_str(
            r#"{
                "nodes": [{
                    "sprite": "sb/dot.png",
                    "color": [{ "time": 0, "value": [0.5, 0.25, 1.0, 1.0] }],
                    "opacity": [{ "time": 0, "value": 0.5 }],
                    "children": [{
                        "sprite": "sb/child.png",
                        "opacity": [{ "time": 0, "value": 0.5 }],
                        "inheritsOpacity": true
                    }]
                }],
                "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
                "options": { "endTime": 0 }
            }"#,
        )
        .unwrap();
        let baked = bake_input(&input);
        let root = baked
            .sprites
            .iter()
            .find(|sprite| sprite.sprite_path == "sb/dot.png")
            .unwrap();
        let child = baked
            .sprites
            .iter()
            .find(|sprite| sprite.sprite_path == "sb/child.png")
            .unwrap();
        let color = root.color.value_at(0.0).unwrap();
        assert!((color.r - 0.5).abs() < 1e-6);
        assert!((root.opacity.value_at(0.0).unwrap() - 0.5).abs() < 1e-6);
        assert!((child.color.value_at(0.0).unwrap().r - 0.5).abs() < 1e-6);
        assert!((child.opacity.value_at(0.0).unwrap() - 0.25).abs() < 1e-6);
    }

    #[test]
    fn selects_an_orthographic_camera() {
        let input: Bake3dInput = serde_json::from_str(
            r#"{
                "nodes": [{ "sprite": "sb/dot.png" }],
                "camera": {
                    "kind": "orthographic",
                    "position": [{ "time": 0, "value": [0, 0, 5] }],
                    "viewHeight": [{ "time": 0, "value": 480 }]
                },
                "options": { "endTime": 0 }
            }"#,
        )
        .unwrap();
        let (_, camera, _) = build_scene_with_camera(&input);
        assert!(matches!(camera, Camera3d::Orthographic(_)));
        let baked = bake_input(&input);
        let position = baked.sprites[0].position.value_at(0.0).unwrap();
        assert!((position.x - 427.0).abs() < 1.0);
        assert!((position.y - 240.0).abs() < 1.0);
    }

    #[test]
    fn scene_bezier_easing_matches_the_control_points() {
        let mut scene: Bake3dInput = serde_json::from_str(
            r#"{
                "nodes": [{ "sprite": "sb/dot.png", "position": [
                    { "time": 0, "value": [0, 0, 0] },
                    { "time": 100, "value": [100, 0, 0] }
                ] }],
                "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] }
            }"#,
        )
        .unwrap();
        scene.apply_bezier([0.42, 0.0, 0.58, 1.0], 8);
        assert!(scene.nodes[0].position.len() > 2);
        assert_eq!(
            scene.nodes[0].position.first().unwrap().value,
            [0.0, 0.0, 0.0]
        );
        assert_eq!(
            scene.nodes[0].position.last().unwrap().value,
            [100.0, 0.0, 0.0]
        );
    }

    #[test]
    fn sorter_and_draw_below_parent_control_leaf_order() {
        let input: Bake3dInput = serde_json::from_str(
            r#"{
                "nodes": [{
                    "kind": "group", "sorter": "byIndex", "children": [
                        { "sprite": "sb/low.png", "sortIndex": 1 },
                        { "sprite": "sb/high.png", "sortIndex": 5 }
                    ]
                }],
                "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
                "options": { "endTime": 0 }
            }"#,
        )
        .unwrap();
        let baked = bake_input(&input);
        assert_eq!(baked.sprites[0].sprite_path, "sb/high.png");
        assert_eq!(baked.sprites[1].sprite_path, "sb/low.png");

        let below: Bake3dInput = serde_json::from_str(
            r#"{
                "nodes": [{
                    "sprite": "sb/parent.png",
                    "children": [{ "sprite": "sb/child.png", "drawBelowParent": true }]
                }],
                "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
                "options": { "endTime": 0 }
            }"#,
        )
        .unwrap();
        let baked = bake_input(&below);
        assert_eq!(baked.sprites[0].sprite_path, "sb/child.png");
        assert_eq!(baked.sprites[1].sprite_path, "sb/parent.png");
    }

    #[test]
    fn line3d_ex_uses_start_and_end_thickness_and_optional_edges_and_caps() {
        let input: Bake3dInput = serde_json::from_str(
            r#"{
                "nodes": [{
                    "kind": "lineEx",
                    "sprite": "sb/body.png",
                    "edgeSprite": "sb/edge.png",
                    "capSprite": "sb/cap.png",
                    "bitmapSize": [10, 10],
                    "start": [{ "time": 0, "value": [-100, 0, 0] }],
                    "end": [{ "time": 0, "value": [100, 0, 0] }],
                    "thickness": [{ "time": 0, "value": 2 }],
                    "startThickness": [{ "time": 0, "value": 1 }],
                    "endThickness": [{ "time": 0, "value": 4 }]
                }],
                "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
                "options": { "endTime": 0 }
            }"#,
        )
        .unwrap();
        let baked = bake_input(&input);
        assert_eq!(baked.sprites.len(), 5);
        assert_eq!(baked.sprites[0].sprite_path, "sb/body.png");
        assert_eq!(baked.sprites[1].sprite_path, "sb/edge.png");
        assert_eq!(baked.sprites[2].sprite_path, "sb/edge.png");
        assert_eq!(baked.sprites[3].sprite_path, "sb/cap.png");
        assert_eq!(baked.sprites[4].sprite_path, "sb/cap.png");
        let body_height = baked.sprites[0].scale.value_at(0.0).unwrap().y;
        let edge_height = baked.sprites[1].scale.value_at(0.0).unwrap().y;
        assert!(body_height > 0.0);
        assert!(edge_height >= 0.0);
        let _ = body_height;
    }
}
