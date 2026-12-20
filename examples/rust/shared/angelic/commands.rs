// Typed layer, sprite and command helpers mirroring the storyboard runtime
// overloads used by the Angelic Layer pipeline.

use osb_sdk::models::{
    Color4, Handle, LayerHandle, OsbEasing, OsbLayer, OsbOrigin, SampleHandle, Vector2,
};
use osb_sdk::Runtime;
use serde_json::json;

use super::core::{v2, SdkResult};

pub fn get_layer(sb: &mut Runtime, name: &str, osb_layer: OsbLayer) -> SdkResult<LayerHandle> {
    Ok(sb.get_layer_with_osb_layer(name, Some(osb_layer))?)
}

pub fn create_sprite(
    sb: &mut Runtime,
    layer: &LayerHandle,
    path: &str,
    origin: OsbOrigin,
    x: f64,
    y: f64,
) -> SdkResult<Handle> {
    Ok(sb.create_sprite_at_on(layer, path, origin, v2(x, y))?)
}

pub fn create_sample(
    sb: &mut Runtime,
    layer: &LayerHandle,
    path: &str,
    time: f64,
    volume: f64,
) -> SdkResult<()> {
    let _: SampleHandle = sb.exec(json!({
        "op": "Layer.createSample",
        "layerHandle": layer.layer,
        "path": path,
        "time": time,
        "volume": volume,
    }))?;
    Ok(())
}

/// `sprite.fade(time, fade)`: constant opacity at `time`.
pub fn fade_at(sb: &mut Runtime, handle: &Handle, time: f64, value: f64) -> SdkResult<()> {
    let _ = sb.fade(handle, OsbEasing::None, time, time, value, value)?;
    Ok(())
}

/// `sprite.fade([easing,] startTime, endTime, startFade, endFade)`.
pub fn fade_range(
    sb: &mut Runtime,
    handle: &Handle,
    easing: OsbEasing,
    start_time: f64,
    end_time: f64,
    start: f64,
    end: f64,
) -> SdkResult<()> {
    let _ = sb.fade(handle, easing, start_time, end_time, start, end)?;
    Ok(())
}

/// `sprite.scale(time, scale)`: constant scalar scale at `time`.
pub fn scale_at(sb: &mut Runtime, handle: &Handle, time: f64, value: f64) -> SdkResult<()> {
    let _ = sb.scale(handle, OsbEasing::None, time, time, value, value)?;
    Ok(())
}

/// `sprite.scale([easing,] startTime, endTime, startScale, endScale)`.
#[allow(clippy::too_many_arguments)]
pub fn scale_range(
    sb: &mut Runtime,
    handle: &Handle,
    easing: OsbEasing,
    start_time: f64,
    end_time: f64,
    start: f64,
    end: f64,
) -> SdkResult<()> {
    let _ = sb.scale(handle, easing, start_time, end_time, start, end)?;
    Ok(())
}

/// `sprite.scaleVec(time, scale)`: constant per-axis scale at `time`.
pub fn scale_vec_at(sb: &mut Runtime, handle: &Handle, time: f64, value: Vector2) -> SdkResult<()> {
    let _ = sb.scale_vec(handle, OsbEasing::None, time, time, value, value)?;
    Ok(())
}

/// `sprite.move(time, position)`: constant position at `time`.
pub fn move_at(sb: &mut Runtime, handle: &Handle, time: f64, position: Vector2) -> SdkResult<()> {
    let _ = sb.move_(handle, OsbEasing::None, time, time, position, position)?;
    Ok(())
}

/// `sprite.move([easing,] startTime, endTime, startPosition, endPosition)`.
pub fn move_range(
    sb: &mut Runtime,
    handle: &Handle,
    easing: OsbEasing,
    start_time: f64,
    end_time: f64,
    start: Vector2,
    end: Vector2,
) -> SdkResult<()> {
    let _ = sb.move_(handle, easing, start_time, end_time, start, end)?;
    Ok(())
}

/// `sprite.rotate(time, rotation)`: constant rotation at `time`.
pub fn rotate_at(sb: &mut Runtime, handle: &Handle, time: f64, value: f64) -> SdkResult<()> {
    let _ = sb.rotate(handle, OsbEasing::None, time, time, value, value)?;
    Ok(())
}

/// `sprite.rotate([easing,] startTime, endTime, startRotation, endRotation)`.
#[allow(clippy::too_many_arguments)]
pub fn rotate_range(
    sb: &mut Runtime,
    handle: &Handle,
    easing: OsbEasing,
    start_time: f64,
    end_time: f64,
    start: f64,
    end: f64,
) -> SdkResult<()> {
    let _ = sb.rotate(handle, easing, start_time, end_time, start, end)?;
    Ok(())
}

/// `sprite.color(time, color)`: constant color at `time`.
pub fn color_at(sb: &mut Runtime, handle: &Handle, time: f64, color: Color4) -> SdkResult<()> {
    let _ = sb.color(handle, OsbEasing::None, time, time, color, color)?;
    Ok(())
}

/// `sprite.additive(startTime, endTime)`: additive parameter from 1 to 1.
pub fn additive_range(
    sb: &mut Runtime,
    handle: &Handle,
    start_time: f64,
    end_time: f64,
) -> SdkResult<()> {
    let _ = sb.additive(handle, OsbEasing::None, start_time, end_time, 1.0, 1.0)?;
    Ok(())
}

/// `sprite.flipH(startTime, endTime)`: horizontal flip parameter from 1 to 1.
pub fn flip_h_range(
    sb: &mut Runtime,
    handle: &Handle,
    start_time: f64,
    end_time: f64,
) -> SdkResult<()> {
    let _ = sb.flip_h(handle, start_time, end_time)?;
    Ok(())
}
