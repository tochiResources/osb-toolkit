#[allow(unused_imports)]
use super::*;

/// An in/out point update: a negative value clears the point.
pub(super) fn spans_update(current: &mut Vec<ActiveSpan>, update: Option<Vec<ActiveSpan>>) {
    if let Some(spans) = update {
        *current = spans;
    }
}

pub(super) fn sprite_configure(
    runtime: &mut OsbTKRuntime,
    value: &Value,
    animation: bool,
) -> String {
    let request: osb_api::SpriteConfigureRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let op = if animation { "Animation" } else { "Sprite" };
    let Some(handle) = handle(value) else {
        return error_json(&format!("{op}.configure requires `layer`/`sprite`"));
    };
    let Some(sprite) = runtime.storyboard.sprite_mut_opt(handle) else {
        return error_json(&format!("{op}.configure: unknown sprite handle"));
    };
    if animation && sprite.animation.is_none() {
        return error_json("the sprite is not an animation");
    }
    if let Some(name) = request.name {
        sprite.name = name;
    }
    if let Some(exclude) = request.exclude {
        sprite.exclude = exclude;
    }
    if let Some(threshold) = request.command_split_threshold {
        sprite.command_split_threshold = threshold;
    }
    spans_update(&mut sprite.active_spans, request.active_spans);
    let info = sprite_info_value(handle.layer, handle.sprite, sprite);
    if animation {
        to_json(&osb_api::AnimationInfo { sprite: info })
    } else {
        to_json(&info)
    }
}

pub(super) fn sample_configure(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SampleConfigureRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = sample_handle(value) else {
        return error_json("Sample.configure requires `layer`/`sample`");
    };
    let Some(sample) = runtime.storyboard.sample_mut(handle) else {
        return error_json("Sample.configure: unknown sample handle");
    };
    if let Some(exclude) = request.exclude {
        sample.exclude = exclude;
    }
    spans_update(&mut sample.active_spans, request.active_spans);
    sample_info(runtime, value)
}

pub(super) fn layer_configure(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::LayerConfigureRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.configure requires `layer`");
    };
    let layer = runtime.storyboard.group_mut(handle);
    if let Some(reverse) = request.reverse_depth {
        layer.set_reverse_depth(reverse);
    }
    spans_update(&mut layer.active_spans, request.active_spans);
    to_json(&OkResult { ok: true })
}

pub(super) fn animation_info(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Animation.info requires `layer`/`sprite`");
    };
    let sprite = runtime.storyboard.sprite(handle);
    if sprite.animation.is_none() {
        return error_json("the sprite is not an animation");
    }
    to_json(&osb_api::AnimationInfo {
        sprite: sprite_info_value(handle.layer, handle.sprite, sprite),
    })
}

pub(super) fn animation_state_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Animation.stateAt requires `layer`/`sprite`");
    };
    let time = scalar(value, "time");
    let sprite = runtime.storyboard.sprite(handle);
    to_json(&osb_api::AnimationState {
        sprite: state_to_api(runtime.storyboard.sprite_state(handle, time)),
        animation_frame: sprite.animation_frame_at(time),
        animation_frame_texture_path: sprite.animation_texture_path_at(time),
    })
}

pub(super) fn animation_frame_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Animation.frameAt requires `layer`/`sprite`");
    };
    let sprite = runtime.storyboard.sprite(handle);
    if sprite.animation.is_none() {
        return error_json("the sprite is not an animation");
    }
    match sprite.animation_frame_at(scalar(value, "time")) {
        Some(frame) => to_json(&FrameIndexResult { frame }),
        None => error_json("the animation has no frames"),
    }
}

pub(super) fn animation_loop_duration(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Animation.loopDuration requires `layer`/`sprite`");
    };
    match runtime.storyboard.sprite(handle).animation_loop_duration() {
        Some(value) => to_json(&ScalarResult { value }),
        None => error_json("the sprite is not an animation"),
    }
}

pub(super) fn animation_end_time(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Animation.endTime requires `layer`/`sprite`");
    };
    match runtime.storyboard.sprite(handle).animation_end_time() {
        Some(value) => to_json(&ScalarResult { value }),
        None => error_json("the sprite is not an animation"),
    }
}

pub(super) fn animation_texture_path_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Animation.texturePathAt requires `layer`/`sprite`");
    };
    match runtime
        .storyboard
        .sprite(handle)
        .animation_texture_path_at(scalar(value, "time"))
    {
        Some(value) => to_json(&StringResult { value }),
        None => error_json("the sprite is not an animation"),
    }
}

pub(super) fn random(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let min = scalar(value, "min");
    let max = value.get("max").and_then(Value::as_f64).unwrap_or(1.0);
    to_json(&RandomResult {
        value: runtime.context.random(min, max),
    })
}
