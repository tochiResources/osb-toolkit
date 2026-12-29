#[allow(unused_imports)]
use super::*;

pub(super) fn sprite_clear_all_commands(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SpriteClearRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = handle(value) else {
        return error_json("Sprite.clearAllCommands requires `layer`/`sprite`");
    };
    let Some(sprite) = runtime.storyboard.sprite_mut_opt(handle) else {
        return error_json("Sprite.clearAllCommands: unknown sprite handle");
    };
    let cleared = sprite.clear_commands(
        None,
        request.from_time,
        request.to_time,
        request.clean_cut.unwrap_or(true),
    );
    to_json(&BoolResult { value: cleared })
}

pub(super) fn sprite_clear_commands(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SpriteClearCommandsRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = handle(value) else {
        return error_json("Sprite.clearCommands requires `layer`/`sprite`");
    };
    let kind = api_command_kind_to_runtime(request.kind);
    let Some(sprite) = runtime.storyboard.sprite_mut_opt(handle) else {
        return error_json("Sprite.clearCommands: unknown sprite handle");
    };
    let cleared = sprite.clear_commands(
        Some(&[kind]),
        request.from_time,
        request.to_time,
        request.clean_cut.unwrap_or(true),
    );
    to_json(&BoolResult { value: cleared })
}

pub(super) fn group_clear_all_commands(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::GroupClearRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = layer_of(value) else {
        return error_json("Group.clearAllCommands requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group_mut(handle).transform_mut() else {
        return error_json("Group.clearAllCommands: handle is not a group");
    };
    let cleared = transform.clear_commands(
        None,
        request.from_time,
        request.to_time,
        request.clean_cut.unwrap_or(true),
    );
    to_json(&BoolResult { value: cleared })
}

pub(super) fn group_clear_commands(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::GroupClearCommandsRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = layer_of(value) else {
        return error_json("Group.clearCommands requires `layer`");
    };
    let kind = api_command_kind_to_runtime(request.kind);
    let Some(transform) = runtime.storyboard.group_mut(handle).transform_mut() else {
        return error_json("Group.clearCommands: handle is not a group");
    };
    let cleared = transform.clear_commands(
        Some(&[kind]),
        request.from_time,
        request.to_time,
        request.clean_cut.unwrap_or(true),
    );
    to_json(&BoolResult { value: cleared })
}

pub(super) fn group_is_active(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Group.isActive requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group(handle).transform() else {
        return error_json("Group.isActive: handle is not a group");
    };
    to_json(&BoolResult {
        value: transform.is_active_at(scalar(value, "time")),
    })
}

pub(super) fn group_time_range(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Group.timeRange requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group(handle).transform() else {
        return error_json("Group.timeRange: handle is not a group");
    };
    let span = transform.command_time_span();
    to_json(&TimeRangeResult {
        start: span.map(|(start, _)| start),
        end: span.map(|(_, end)| end),
    })
}

pub(super) fn group_set_initial_state(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::GroupInitialStateRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = layer_of(value) else {
        return error_json("Group.setInitialState requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group_mut(handle).transform_mut() else {
        return error_json("Group.setInitialState: handle is not a group");
    };
    if let Some(position) = request.position {
        transform.initial_position = Vec2::new(position.x, position.y);
    }
    if let Some(scale) = request.scale {
        transform.initial_scale = Vec2::new(scale.x, scale.y);
    }
    if let Some(rotation) = request.rotation {
        transform.initial_rotation = rotation;
    }
    if let Some(opacity) = request.opacity {
        transform.initial_opacity = opacity;
    }
    if let Some(color) = request.color {
        transform.initial_color = color;
    }
    if let Some(anchor) = request.anchor {
        transform.anchor_point = Vec2::new(anchor.x, anchor.y);
    }
    if let Some(additive) = request.additive {
        transform.additive = additive;
    }
    if let Some(flip_h) = request.flip_h {
        transform.flip_h = flip_h;
    }
    if let Some(flip_v) = request.flip_v {
        transform.flip_v = flip_v;
    }
    let state = osb_runtime::storyboarding::ResolvedSpriteState::from_sprite(transform, 0.0);
    to_json(&state_to_api(state))
}

pub(super) fn sprite_is_active(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.isActive requires `layer`/`sprite`");
    };
    to_json(&BoolResult {
        value: runtime
            .storyboard
            .sprite(handle)
            .is_active_at(scalar(value, "time")),
    })
}

pub(super) fn sprite_in_screen_bounds(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SpriteBoundsRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = handle(value) else {
        return error_json("Sprite.inScreenBounds requires `layer`/`sprite`");
    };
    let size = Vec2::new(request.size.x, request.size.y);
    let origin_offset = request
        .origin_offset
        .map(|point| Vec2::new(point.x, point.y))
        .unwrap_or(Vec2::ZERO);
    let resolved = runtime.storyboard.resolve_sprite(handle);
    let in_bounds = resolved.in_bounds_at(request.time, size, origin_offset, request.bounds);
    to_json(&BoolResult { value: in_bounds })
}

pub(super) fn group_in_screen_bounds(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::GroupBoundsRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = layer_of(value) else {
        return error_json("Group.inScreenBounds requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group(handle).transform() else {
        return error_json("Group.inScreenBounds: handle is not a group");
    };
    let size = Vec2::new(request.size.x, request.size.y);
    let origin_offset = request
        .origin_offset
        .map(|point| Vec2::new(point.x, point.y))
        .unwrap_or(Vec2::ZERO);
    let in_bounds = transform.in_bounds_at(request.time, size, origin_offset, request.bounds);
    to_json(&BoolResult { value: in_bounds })
}

pub(super) fn sprite_time_range(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.timeRange requires `layer`/`sprite`");
    };
    let span = runtime.storyboard.sprite(handle).command_time_span();
    to_json(&TimeRangeResult {
        start: span.map(|(start, _)| start),
        end: span.map(|(_, end)| end),
    })
}

pub(super) fn sprite_set_initial_state(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SpriteInitialStateRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = handle(value) else {
        return error_json("Sprite.setInitialState requires `layer`/`sprite`");
    };
    let Some(sprite) = runtime.storyboard.sprite_mut_opt(handle) else {
        return error_json("Sprite.setInitialState: unknown sprite handle");
    };
    if let Some(name) = request.name {
        sprite.name = name;
    }
    if let Some(texture_path) = request.texture_path {
        sprite.texture_path = texture_path;
    }
    if let Some(origin) = request.origin {
        sprite.origin = origin;
    }
    if let Some(position) = request.position {
        sprite.initial_position = Vec2::new(position.x, position.y);
    }
    if let Some(scale) = request.scale {
        sprite.initial_scale = Vec2::new(scale.x, scale.y);
    }
    if let Some(rotation) = request.rotation {
        sprite.initial_rotation = rotation;
    }
    if let Some(opacity) = request.opacity {
        sprite.initial_opacity = opacity;
    }
    if let Some(color) = request.color {
        sprite.initial_color = color;
    }
    if let Some(additive) = request.additive {
        sprite.additive = additive;
    }
    if let Some(flip_h) = request.flip_h {
        sprite.flip_h = flip_h;
    }
    if let Some(flip_v) = request.flip_v {
        sprite.flip_v = flip_v;
    }
    if let Some(exclude) = request.exclude {
        sprite.exclude = exclude;
    }
    if let Some(threshold) = request.command_split_threshold {
        sprite.command_split_threshold = threshold;
    }
    to_json(&sprite_info_value(
        handle.layer,
        handle.sprite,
        runtime.storyboard.sprite(handle),
    ))
}

pub(super) fn sprite_set_name(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SpriteNameRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = handle(value) else {
        return error_json("Sprite.setName requires `layer`/`sprite`");
    };
    let Some(sprite) = runtime.storyboard.sprite_mut_opt(handle) else {
        return error_json("Sprite.setName: unknown sprite handle");
    };
    sprite.name = request.name;
    to_json(&OkResult { ok: true })
}

pub(super) fn sprite_set_exclude(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SpriteExcludeRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = handle(value) else {
        return error_json("Sprite.setExclude requires `layer`/`sprite`");
    };
    let Some(sprite) = runtime.storyboard.sprite_mut_opt(handle) else {
        return error_json("Sprite.setExclude: unknown sprite handle");
    };
    sprite.exclude = request.exclude;
    to_json(&OkResult { ok: true })
}
