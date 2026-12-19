#[allow(unused_imports)]
use super::*;

pub(super) fn state_to_api(state: osb_runtime::storyboarding::ResolvedSpriteState) -> SpriteState {
    SpriteState {
        position: state.position,
        scale: state.scale,
        rotation: state.rotation,
        opacity: state.opacity,
        additive: state.additive,
        color: state.color,
        anchor: state.anchor,
        flip_h: state.flip_h,
        flip_v: state.flip_v,
    }
}

pub(super) fn sprite_state_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.stateAt requires `layer`/`sprite`");
    };
    let time = scalar(value, "time");
    to_json(&state_to_api(runtime.storyboard.sprite_state(handle, time)))
}

pub(super) fn group_state_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Group.stateAt requires `layer`");
    };
    match runtime
        .storyboard
        .group_state(handle, scalar(value, "time"))
    {
        Some(state) => to_json(&state_to_api(state)),
        None => error_json("Group.stateAt: handle is not a group"),
    }
}

pub(super) fn sprite_info_value(
    layer: usize,
    sprite_index: usize,
    sprite: &osb_runtime::storyboarding::OsbSprite,
) -> SpriteInfo {
    let (start_time, end_time) = sprite.command_time_span().unwrap_or((0.0, 0.0));
    SpriteInfo {
        layer,
        index: sprite_index,
        sprite: sprite_index,
        name: sprite.name.clone(),
        texture_path: sprite.texture_path.clone(),
        origin: sprite.origin,
        position: sprite.initial_position,
        scale: sprite.initial_scale,
        rotation: sprite.initial_rotation,
        opacity: sprite.initial_opacity,
        color: sprite.initial_color,
        additive: sprite.additive,
        flip_h: sprite.flip_h,
        flip_v: sprite.flip_v,
        exclude: sprite.exclude,
        command_split_threshold: sprite.command_split_threshold,
        active_spans: spans::effective(&sprite.active_spans, start_time, end_time),
        start_time,
        end_time,
        animation: sprite.animation.map(AnimationMeta::from),
        loop_count: sprite.loops().len(),
        trigger_count: sprite.triggers().len(),
    }
}

pub(super) fn sprite_info(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.info requires `layer`/`sprite`");
    };
    let sprite = runtime.storyboard.sprite(handle);
    to_json(&sprite_info_value(handle.layer, handle.sprite, sprite))
}

pub(super) fn api_command_kind_to_runtime(kind: StoryboardCommandKind) -> CommandType {
    match kind {
        StoryboardCommandKind::Move => CommandType::Move,
        StoryboardCommandKind::MoveX => CommandType::MoveX,
        StoryboardCommandKind::MoveY => CommandType::MoveY,
        StoryboardCommandKind::Scale => CommandType::Scale,
        StoryboardCommandKind::ScaleVec => CommandType::ScaleVec,
        StoryboardCommandKind::Rotate => CommandType::Rotate,
        StoryboardCommandKind::Fade => CommandType::Fade,
        StoryboardCommandKind::Color => CommandType::Color,
        StoryboardCommandKind::ColorHsb => CommandType::ColorHsb,
        StoryboardCommandKind::Parameter => CommandType::Parameter,
        StoryboardCommandKind::Anchor => CommandType::Anchor,
    }
}

pub(super) fn sprite_commands(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.commands requires `layer`/`sprite`");
    };
    let sprite = runtime.storyboard.sprite(handle);
    let commands = osb_api::storyboard::commands_to_wire(sprite.commands());
    let loops: Vec<StoryboardLoop> = sprite.loops().iter().map(StoryboardLoop::from).collect();
    let triggers: Vec<StoryboardTrigger> = sprite
        .triggers()
        .iter()
        .map(StoryboardTrigger::from)
        .collect();
    to_json(&SpriteCommandsResult {
        commands,
        loops,
        triggers,
    })
}

pub(super) fn group_commands(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Group.commands requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group(handle).transform() else {
        return error_json("Group.commands: handle is not a group");
    };
    let commands = osb_api::storyboard::commands_to_wire(transform.commands());
    let loops: Vec<StoryboardLoop> = transform.loops().iter().map(StoryboardLoop::from).collect();
    let triggers: Vec<StoryboardTrigger> = transform
        .triggers()
        .iter()
        .map(StoryboardTrigger::from)
        .collect();
    to_json(&SpriteCommandsResult {
        commands,
        loops,
        triggers,
    })
}

pub(super) fn sprite_command_stats(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.commandStats requires `layer`/`sprite`");
    };
    command_stats_json(runtime.storyboard.sprite(handle))
}

pub(super) fn group_command_stats(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Group.commandStats requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group(handle).transform() else {
        return error_json("Group.commandStats: handle is not a group");
    };
    command_stats_json(transform)
}

pub(super) fn command_stats_json(sprite: &OsbSprite) -> String {
    let (start_time, end_time) = sprite.command_time_span().unwrap_or((0.0, 0.0));
    let kinds: [(StoryboardCommandKind, CommandType); 11] = [
        (StoryboardCommandKind::Move, CommandType::Move),
        (StoryboardCommandKind::MoveX, CommandType::MoveX),
        (StoryboardCommandKind::MoveY, CommandType::MoveY),
        (StoryboardCommandKind::Scale, CommandType::Scale),
        (StoryboardCommandKind::ScaleVec, CommandType::ScaleVec),
        (StoryboardCommandKind::Rotate, CommandType::Rotate),
        (StoryboardCommandKind::Fade, CommandType::Fade),
        (StoryboardCommandKind::Color, CommandType::Color),
        (StoryboardCommandKind::ColorHsb, CommandType::ColorHsb),
        (StoryboardCommandKind::Parameter, CommandType::Parameter),
        (StoryboardCommandKind::Anchor, CommandType::Anchor),
    ];
    let by_kind: Vec<CommandKindStats> = kinds
        .iter()
        .map(|(api_kind, runtime_kind)| {
            let count = sprite
                .commands()
                .get(runtime_kind)
                .map(Vec::len)
                .unwrap_or(0);
            CommandKindStats {
                kind: *api_kind,
                count,
                cost: count as f64,
            }
        })
        .collect();
    let has = |kind| sprite.has_command_kind(kind);
    to_json(&SpriteCommandStats {
        command_count: sprite.command_count(),
        command_cost: sprite.command_cost() as f64,
        start_time,
        end_time,
        loop_count: sprite.loops().len(),
        trigger_count: sprite.triggers().len(),
        has_incompatible_commands: sprite.has_incompatible_commands(),
        has_overlapped_commands: sprite.has_overlapped_commands(),
        has_color_command: has(CommandType::Color) || has(CommandType::ColorHsb),
        has_fade_command: has(CommandType::Fade),
        has_scale_command: has(CommandType::Scale),
        has_scale_vec_command: has(CommandType::ScaleVec),
        has_parameter_command: has(CommandType::Parameter),
        has_move_command: has(CommandType::Move),
        has_move_x_command: has(CommandType::MoveX),
        has_move_y_command: has(CommandType::MoveY),
        has_rotate_command: has(CommandType::Rotate),
        has_anchor_command: has(CommandType::Anchor),
        by_kind,
    })
}
