#[allow(unused_imports)]
use super::*;

fn channel2d_progress(channel: Option<&Channel2d>, time: f64) -> f64 {
    let Some(keys) = channel.map(|channel| channel.keys.as_slice()) else {
        return 0.0;
    };
    let (Some(first), Some(last)) = (keys.first(), keys.last()) else {
        return 0.0;
    };
    if time <= first.time {
        return 0.0;
    }
    if time >= last.time {
        return 1.0;
    }
    let index = keys
        .partition_point(|key| key.time <= time)
        .saturating_sub(1);
    let Some(a) = keys.get(index) else {
        return 0.0;
    };
    let Some(b) = keys.get(index + 1) else {
        return 1.0;
    };
    let span = b.time - a.time;
    if span <= 0.0 {
        return 1.0;
    }
    let t = ((time - a.time) / span).clamp(0.0, 1.0);
    a.easing.unwrap_or(osb_api::OsbEasing::None).apply(t as f32) as f64
}

fn command_kind_name(kind: &osb_api::storyboard::StoryboardCommandKind) -> &'static str {
    match kind {
        osb_api::storyboard::StoryboardCommandKind::Move => "move",
        osb_api::storyboard::StoryboardCommandKind::MoveX => "moveX",
        osb_api::storyboard::StoryboardCommandKind::MoveY => "moveY",
        osb_api::storyboard::StoryboardCommandKind::Scale => "scale",
        osb_api::storyboard::StoryboardCommandKind::ScaleVec => "scaleVec",
        osb_api::storyboard::StoryboardCommandKind::Rotate => "rotate",
        osb_api::storyboard::StoryboardCommandKind::Fade => "fade",
        osb_api::storyboard::StoryboardCommandKind::Color => "color",
        osb_api::storyboard::StoryboardCommandKind::ColorHsb => "colorHsb",
        osb_api::storyboard::StoryboardCommandKind::Parameter => "parameter",
        osb_api::storyboard::StoryboardCommandKind::Anchor => "anchor",
    }
}

fn command_matches_parameter(kind: &str, value: &osb_runtime::storyboarding::CommandValue) -> bool {
    use osb_runtime::storyboarding::{CommandValue, ParameterTypeValue};
    match kind {
        "parameter" => matches!(value, CommandValue::Parameter(_)),
        "additive" => matches!(
            value,
            CommandValue::Parameter(ParameterTypeValue::Additive(_))
        ),
        "flipH" => matches!(
            value,
            CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(_))
        ),
        "flipV" => matches!(
            value,
            CommandValue::Parameter(ParameterTypeValue::FlipVertical(_))
        ),
        _ => false,
    }
}

fn sprite_commands_progress(node: &Node2d, kind: &str, time: f64) -> Option<f64> {
    if let Some(sprite) = &node.sprite {
        for command in &sprite.commands {
            let name = command_kind_name(&command.kind);
            let matches = if name == "parameter" {
                command_matches_parameter(kind, &runtime_command_value(&command.start))
            } else {
                name == kind
            };
            if matches && time >= command.start_time && time <= command.end_time {
                let (easing, intensity, bezier) = command.easing.to_runtime();
                let runtime = osb_runtime::storyboarding::Command {
                    start_time: command.start_time,
                    end_time: command.end_time,
                    easing,
                    easing_intensity: intensity,
                    cubic_bezier: bezier,
                    start_value: osb_runtime::storyboarding::CommandValue::None,
                    end_value: osb_runtime::storyboarding::CommandValue::None,
                };
                return Some(runtime.eased_progress(time));
            }
        }
    }
    for child in &node.children {
        if let Some(progress) = sprite_commands_progress(child, kind, time) {
            return Some(progress);
        }
    }
    None
}

fn runtime_command_value(
    value: &osb_api::storyboard::CommandValue,
) -> osb_runtime::storyboarding::CommandValue {
    match value {
        osb_api::storyboard::CommandValue::Parameter(
            osb_api::storyboard::ParameterValue::FlipHorizontal(amount),
        ) => osb_runtime::storyboarding::CommandValue::Parameter(
            osb_runtime::storyboarding::ParameterTypeValue::FlipHorizontal(*amount),
        ),
        osb_api::storyboard::CommandValue::Parameter(
            osb_api::storyboard::ParameterValue::FlipVertical(amount),
        ) => osb_runtime::storyboarding::CommandValue::Parameter(
            osb_runtime::storyboarding::ParameterTypeValue::FlipVertical(*amount),
        ),
        osb_api::storyboard::CommandValue::Parameter(
            osb_api::storyboard::ParameterValue::Additive(amount),
        ) => osb_runtime::storyboarding::CommandValue::Parameter(
            osb_runtime::storyboarding::ParameterTypeValue::Additive(*amount),
        ),
        _ => osb_runtime::storyboarding::CommandValue::None,
    }
}

/// `Object2d`/`Node2d`/`*2d` `<kind>EasingAt`: the eased progress (0..1) of
/// the active command of `kind` at a time.
pub(super) fn easing_at_2d(name: &str, node: &Node2d, time: f64) -> Option<f64> {
    let kind = name.strip_suffix("EasingAt")?;
    let transform = node.transform.as_ref();
    let channel = |pick: fn(&Transform2d) -> Option<&Channel2d>| -> Option<f64> {
        transform
            .and_then(pick)
            .map(|channel| channel2d_progress(Some(channel), time))
    };
    let progress = match kind {
        "move" | "moveX" | "moveY" => channel(|t| t.position.as_ref()),
        "scale" | "scaleVec" | "scaleX" | "scaleY" => channel(|t| t.scale.as_ref()),
        "rotate" | "rotateX" | "rotateY" | "orientation" => channel(|t| t.rotation.as_ref()),
        "fade" => channel(|t| t.opacity.as_ref()),
        "color" | "colorHsb" => channel(|t| t.color.as_ref()),
        "anchor" | "anchorX" | "anchorY" => channel(|t| t.anchor.as_ref()),
        "parameter" | "additive" | "flipH" | "flipV" => None,
        _ => return None,
    };
    Some(progress.unwrap_or_else(|| sprite_commands_progress(node, kind, time).unwrap_or(0.0)))
}

fn linear_channel_progress<T>(keys: &[T], time: f64, time_of: impl Fn(&T) -> f64) -> f64 {
    let (Some(first), Some(last)) = (keys.first(), keys.last()) else {
        return 0.0;
    };
    let (start, end) = (time_of(first), time_of(last));
    if time <= start {
        return 0.0;
    }
    if time >= end {
        return 1.0;
    }
    let index = keys
        .partition_point(|key| time_of(key) <= time)
        .saturating_sub(1);
    let a = time_of(&keys[index]);
    let Some(next) = keys.get(index + 1) else {
        return 1.0;
    };
    let b = time_of(next);
    if b <= a {
        1.0
    } else {
        ((time - a) / (b - a)).clamp(0.0, 1.0)
    }
}

/// `Object3d`/`Node3d`/`*3d` `<kind>EasingAt`: 3D keyframes are linear after
/// command sampling, so this is the linear progress of the active segment.
pub(super) fn easing_at_3d(name: &str, node: &Node3d, time: f64) -> Option<f64> {
    let kind = name.strip_suffix("EasingAt")?;
    let progress = match kind {
        "move" | "moveX" | "moveY" | "moveZ" => {
            linear_channel_progress(&node.position, time, |key| key.time)
        }
        "scale" | "scaleVec" | "scaleX" | "scaleY" | "scaleZ" => {
            linear_channel_progress(&node.scale, time, |key| key.time)
        }
        "rotate" => linear_channel_progress(&node.sprite_rotation, time, |key| key.time),
        "rotateX" => linear_channel_progress(&node.rotation_x, time, |key| key.time),
        "rotateY" => linear_channel_progress(&node.rotation_y, time, |key| key.time),
        "rotateZ" => linear_channel_progress(&node.rotation_z, time, |key| key.time),
        "orientation" => linear_channel_progress(&node.orientation, time, |key| key.time),
        "anchor" | "anchorX" | "anchorY" | "anchorZ" => {
            linear_channel_progress(&node.pivot, time, |key| key.time)
        }
        "fade" => linear_channel_progress(&node.opacity, time, |key| key.time),
        "color" | "colorHsb" => linear_channel_progress(&node.color, time, |key| key.time),
        "parameter" | "additive" | "flipH" | "flipV" => 0.0,
        _ => return None,
    };
    Some(progress)
}
