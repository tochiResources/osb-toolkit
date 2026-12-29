#[allow(unused_imports)]
use super::*;

pub(super) fn create_sprite(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(target) = layer_target(value) else {
        return error_json("Layer.createSprite requires `layer` or `layerHandle`");
    };
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Layer.createSprite requires `path`");
    };
    let origin = origin(value);
    let with_position = value.get("position").is_some();
    let storyboard = &mut runtime.storyboard;
    let handle = match target {
        LayerTarget::Handle(id) => {
            let group = RuntimeLayerHandle(id);
            if with_position {
                storyboard.create_sprite_at(
                    group,
                    path.to_string(),
                    origin,
                    vec2(value, "position"),
                )
            } else {
                storyboard.create_sprite(group, path.to_string(), origin)
            }
        }
        LayerTarget::Name(name) => {
            if with_position {
                storyboard.create_sprite_at(name, path.to_string(), origin, vec2(value, "position"))
            } else {
                storyboard.create_sprite(name, path.to_string(), origin)
            }
        }
    };
    to_json(&Handle {
        layer: handle.layer,
        sprite: handle.sprite,
    })
}

pub(super) fn create_animation(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(target) = layer_target(value) else {
        return error_json("Layer.createAnimation requires `layer` or `layerHandle`");
    };
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Layer.createAnimation requires `path`");
    };
    let frames = value.get("frames").and_then(Value::as_i64).unwrap_or(1) as i32;
    let storyboard = &mut runtime.storyboard;
    let handle = match target {
        LayerTarget::Handle(id) => storyboard.create_animation(
            RuntimeLayerHandle(id),
            path.to_string(),
            frames,
            scalar(value, "frameDelay"),
            loop_type(value),
            origin(value),
            vec2(value, "position"),
        ),
        LayerTarget::Name(name) => storyboard.create_animation(
            name,
            path.to_string(),
            frames,
            scalar(value, "frameDelay"),
            loop_type(value),
            origin(value),
            vec2(value, "position"),
        ),
    };
    to_json(&Handle {
        layer: handle.layer,
        sprite: handle.sprite,
    })
}

pub(super) fn command_value_to_raw(value: &osb_api::CommandValue) -> Value {
    match value {
        osb_api::CommandValue::Scalar(number) => serde_json::json!(number),
        osb_api::CommandValue::Vector2(point) => {
            serde_json::json!({ "x": point.x, "y": point.y })
        }
        osb_api::CommandValue::Color(color) => serde_json::json!({
            "r": color.r,
            "g": color.g,
            "b": color.b,
            "a": color.a
        }),
        osb_api::CommandValue::Parameter(parameter) => match parameter {
            osb_api::ParameterValue::FlipHorizontal(amount)
            | osb_api::ParameterValue::FlipVertical(amount)
            | osb_api::ParameterValue::Additive(amount) => serde_json::json!(amount),
        },
        osb_api::CommandValue::None => Value::Null,
    }
}

pub(super) fn runtime_command_kind(kind: &str) -> Option<CommandType> {
    match kind {
        "move" => Some(CommandType::Move),
        "moveX" => Some(CommandType::MoveX),
        "moveY" => Some(CommandType::MoveY),
        "scale" => Some(CommandType::Scale),
        "scaleVec" => Some(CommandType::ScaleVec),
        "rotate" => Some(CommandType::Rotate),
        "fade" => Some(CommandType::Fade),
        "color" => Some(CommandType::Color),
        "colorHsb" => Some(CommandType::ColorHsb),
        "anchor" => Some(CommandType::Anchor),
        "flipH" | "flipV" | "additive" | "parameter" => Some(CommandType::Parameter),
        _ => None,
    }
}

pub(super) fn apply_sprite_command(sprite: &mut OsbSprite, value: &Value) -> Result<(), String> {
    let mut owned = value.clone();
    // Accept typed `CommandValue` payloads in either the current `start`/`end`
    // fields or the legacy `startValue`/`endValue` aliases. Raw scalar/vector/
    // color values from older clients keep working unchanged.
    for raw in ["start", "end"] {
        if let Some(raw_value) = value.get(raw) {
            if let Ok(parsed) = serde_json::from_value::<osb_api::CommandValue>(raw_value.clone()) {
                owned[raw] = command_value_to_raw(&parsed);
            }
        }
    }
    for (typed, raw) in [("startValue", "start"), ("endValue", "end")] {
        if let Some(typed_value) = value.get(typed) {
            if let Ok(parsed) = serde_json::from_value::<osb_api::CommandValue>(typed_value.clone())
            {
                owned[raw] = command_value_to_raw(&parsed);
            }
        }
    }
    // An instant command (`startTime` + start value only) ends where it starts.
    if owned.get("end").is_none_or(Value::is_null) {
        if let Some(start_value) = owned.get("start").cloned() {
            owned["end"] = start_value;
        }
    }
    let value = &owned;
    let start = scalar(value, "startTime");
    let end = value
        .get("endTime")
        .and_then(Value::as_f64)
        .unwrap_or(start);
    let (easing, easing_intensity, cubic_bezier) = crate::json::easing_value(value).to_runtime();
    let kind_name = value.get("kind").and_then(Value::as_str).unwrap_or("");
    match kind_name {
        "move" => {
            sprite.move_(start, end, vec2(value, "start"), vec2(value, "end"), easing);
        }
        "moveX" => {
            sprite.move_x(
                start,
                end,
                scalar(value, "start"),
                scalar(value, "end"),
                easing,
            );
        }
        "moveY" => {
            sprite.move_y(
                start,
                end,
                scalar(value, "start"),
                scalar(value, "end"),
                easing,
            );
        }
        "scale" => {
            sprite.scale(
                start,
                end,
                scalar(value, "start"),
                scalar(value, "end"),
                easing,
            );
        }
        "scaleVec" => {
            sprite.scale_vec(start, end, vec2(value, "start"), vec2(value, "end"), easing);
        }
        "rotate" => {
            sprite.rotate(
                start,
                end,
                scalar(value, "start"),
                scalar(value, "end"),
                easing,
            );
        }
        "fade" => {
            sprite.fade(
                start,
                end,
                scalar(value, "start"),
                scalar(value, "end"),
                easing,
            );
        }
        "color" => {
            sprite.color(
                start,
                end,
                color4(value, "start"),
                color4(value, "end"),
                easing,
            );
        }
        "colorHsb" => {
            sprite.color_hsb(
                start,
                end,
                color4(value, "start"),
                color4(value, "end"),
                easing,
            );
        }
        "anchor" => {
            sprite.anchor(start, end, vec2(value, "start"), vec2(value, "end"), easing);
        }
        "flipH" | "flipV" | "additive" | "parameter" => {
            let parameter = match kind_name {
                "flipH" => ParameterType::FlipHorizontal,
                "flipV" => ParameterType::FlipVertical,
                "additive" => ParameterType::Additive,
                _ => parameter_type(value),
            };
            sprite.parameter(
                start,
                end,
                parameter,
                scalar(value, "start"),
                scalar(value, "end"),
                easing,
            );
        }
        other => return Err(format!("unknown command: {other}")),
    }
    if let Some(kind) = runtime_command_kind(kind_name) {
        if let Some(cubic) = cubic_bezier {
            sprite.set_last_cubic_bezier(kind, Some(cubic));
        } else if (easing_intensity - 1.0).abs() > f64::EPSILON {
            sprite.set_last_easing_intensity(kind, easing_intensity);
        }
    }
    Ok(())
}

pub(super) fn command(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.command requires `layer`/`sprite`");
    };
    let sprite = runtime.storyboard.sprite_mut(handle);
    match apply_sprite_command(sprite, value) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error),
    }
}

pub(super) fn group_command(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Group.command requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group_mut(handle).transform_mut() else {
        return error_json("Group.command: handle is not a group");
    };
    match apply_sprite_command(transform, value) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error),
    }
}

pub(super) fn start_loop_group(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.startLoopGroup requires `layer`/`sprite`");
    };
    runtime
        .storyboard
        .start_loop_group(handle, scalar(value, "startTime"), scalar(value, "count"));
    to_json(&OkResult { ok: true })
}

pub(super) fn end_group(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.endGroup requires `layer`/`sprite`");
    };
    runtime.storyboard.end_group(handle);
    to_json(&OkResult { ok: true })
}

pub(super) fn start_trigger_group(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.startTriggerGroup requires `layer`/`sprite`");
    };
    let name = value.get("name").and_then(Value::as_str).unwrap_or("");
    runtime.storyboard.start_trigger_group(
        handle,
        name.to_string(),
        scalar(value, "startTime"),
        scalar(value, "endTime"),
        value.get("group").and_then(Value::as_i64).unwrap_or(0) as i32,
    );
    to_json(&OkResult { ok: true })
}
