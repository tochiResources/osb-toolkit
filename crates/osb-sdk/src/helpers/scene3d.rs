//! The strictly 3D constructors (`orbit`/`spin`/`tumble`/`pathFollow`) and the
//! 3D world / unified storyboard bake.

use serde_json::{json, Value};

use super::{call, channel_call, Channel};
use crate::error::Error;
use crate::models::Storyboard;

/// A circular orbit position channel (`Vec3`).
#[allow(clippy::too_many_arguments)]
pub fn orbit(
    center: [f64; 3],
    radius_x: f64,
    radius_y: f64,
    start_angle: f64,
    sweep: f64,
    count: usize,
) -> Result<Channel, Error> {
    channel_call(
        "scene3d.orbit",
        json!({ "center": center, "radiusX": radius_x, "radiusY": radius_y,
                "startAngle": start_angle, "sweep": sweep, "count": count }),
    )
}

/// A 2D circular orbit (`z = 0`).
pub fn orbit_2d(
    center: [f64; 2],
    radius_x: f64,
    radius_y: f64,
    start_angle: f64,
    sweep: f64,
    count: usize,
) -> Result<Channel, Error> {
    orbit(
        [center[0], center[1], 0.0],
        radius_x,
        radius_y,
        start_angle,
        sweep,
        count,
    )
}

/// A procedural spin about `axis`.
pub fn spin(axis: &str, turns: f64, duration: f64, count: usize) -> Result<Channel, Error> {
    channel_call(
        "scene3d.spin",
        json!({ "axis": axis, "turns": turns, "duration": duration, "count": count }),
    )
}

/// Independent spins about X, Y and Z.
pub fn tumble(turns: [f64; 3], duration: f64, count: usize) -> Result<Channel, Error> {
    channel_call(
        "scene3d.tumble",
        json!({ "turns": turns, "duration": duration, "count": count }),
    )
}

/// Re-eases every node and camera channel in a plain 3D scene.
pub fn apply_easing(scene: Value, easing: &str, samples: usize) -> Result<Value, Error> {
    call(
        "scene3d.applyEasing",
        json!({ "scene": scene, "easing": easing, "samples": samples }),
    )
}

/// Re-eases every node and camera channel in a plain 3D scene following a
/// cubic-bezier curve.
pub fn apply_bezier(scene: Value, bezier: [f64; 4], samples: usize) -> Result<Value, Error> {
    call(
        "scene3d.applyBezier",
        json!({ "scene": scene, "x1": bezier[0], "y1": bezier[1],
                "x2": bezier[2], "y2": bezier[3], "samples": samples }),
    )
}

/// Scales a whole 3D scene (nodes, timelines and camera) in time about `anchor`.
pub fn retime(scene: Value, factor: f64, anchor: f64) -> Result<Value, Error> {
    call(
        "scene3d.retime",
        json!({ "scene": scene, "factor": factor, "anchor": anchor }),
    )
}

/// The Euler rotation that points an object's local `+Z` at `target`.
pub fn look_at(eye: [f64; 3], target: [f64; 3], up: [f64; 3]) -> Result<Vec<f64>, Error> {
    Ok(serde_json::from_value(call(
        "scene3d.lookAt",
        json!({ "eye": eye, "target": target, "up": up }),
    )?)?)
}

/// A `lookAt` rotation channel (one Euler key per position key).
pub fn look_at_channel(
    positions: Channel,
    target: [f64; 3],
    up: [f64; 3],
) -> Result<Channel, Error> {
    channel_call(
        "scene3d.lookAtChannel",
        json!({ "positions": positions, "target": target, "up": up }),
    )
}

/// The Euler rotation that turns `position` towards `camera`.
pub fn billboard(position: [f64; 3], camera: [f64; 3], up: [f64; 3]) -> Result<Vec<f64>, Error> {
    Ok(serde_json::from_value(call(
        "scene3d.billboard",
        json!({ "position": position, "camera": camera, "up": up }),
    )?)?)
}

/// A `billboard` rotation channel sampled at `positions`, facing `camera`.
pub fn billboard_channel(
    positions: Channel,
    camera: Channel,
    up: [f64; 3],
) -> Result<Channel, Error> {
    channel_call(
        "scene3d.billboardChannel",
        json!({ "positions": positions, "camera": camera, "up": up }),
    )
}

/// `count` copies of `channel`, each lagging the previous by `spacing` ms.
pub fn trail(channel: Channel, count: usize, spacing: f64) -> Result<Vec<Channel>, Error> {
    Ok(serde_json::from_value(call(
        "scene3d.trail",
        json!({ "channel": channel, "count": count, "spacing": spacing }),
    )?)?)
}

/// Lays `text` out against a bitmap glyph atlas, returning `{ glyphs }`.
pub fn text(text: &str, atlas: Value, options: Value) -> Result<Value, Error> {
    call(
        "scene3d.text",
        json!({ "text": text, "atlas": atlas, "options": options }),
    )
}

/// A position channel sampled along a polyline.
pub fn path_follow(
    points: Vec<[f64; 3]>,
    count: usize,
    by_arc_length: bool,
) -> Result<Channel, Error> {
    channel_call(
        "scene3d.pathFollow",
        json!({ "points": points, "count": count, "byArcLength": by_arc_length }),
    )
}

/// Bakes a 3D world (a `Bake3dInput`-shaped object: `{ nodes, camera, options }`)
/// into a full storyboard model.
pub fn bake_world(world: Value, options2d: Value) -> Result<Storyboard, Error> {
    Ok(serde_json::from_value(call(
        "scene3d.bakeWorld",
        json!({ "world": world, "options2d": options2d }),
    )?)?)
}

/// Bakes a set of 2D and 3D worlds into one storyboard model. `input` carries
/// `{ worlds2d, worlds3d, options, options2d }`.
pub fn bake_scene(input: Value) -> Result<Storyboard, Error> {
    Ok(serde_json::from_value(call("scene3d.bakeScene", input)?)?)
}
