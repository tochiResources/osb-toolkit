#[allow(unused_imports)]
use super::*;

/// A keyframe channel being assembled from a generic sprite's commands.
#[derive(Debug, Clone, Default)]
pub(super) struct ChannelKeys {
    pub(super) keys: Vec<ChannelKeyframe>,
}

impl ChannelKeys {
    pub(super) fn new() -> Self {
        Self::default()
    }

    pub(super) fn is_empty(&self) -> bool {
        self.keys.is_empty()
    }

    /// Records a command start key (a key at the same time is replaced).
    pub(super) fn start(&mut self, time: f64, value: Vec<f64>, easing: OsbEasing) {
        let key = ChannelKeyframe {
            time,
            value,
            easing: (easing != OsbEasing::None).then_some(easing),
        };
        if let Some(existing) = self
            .keys
            .iter_mut()
            .find(|existing| (existing.time - time).abs() <= 1e-9)
        {
            *existing = key;
        } else {
            self.keys.push(key);
            self.keys.sort_by(|a, b| a.time.total_cmp(&b.time));
        }
    }

    /// Records a command end key only when no other command starts there.
    pub(super) fn end(&mut self, time: f64, value: Vec<f64>) {
        if self
            .keys
            .iter()
            .any(|existing| (existing.time - time).abs() <= 1e-9)
        {
            return;
        }
        self.keys.push(ChannelKeyframe {
            time,
            value,
            easing: None,
        });
        self.keys.sort_by(|a, b| a.time.total_cmp(&b.time));
    }

    pub(super) fn ensure_initial(&mut self, initial: Vec<f64>, default: &[f64], force: bool) {
        let different = initial
            .iter()
            .zip(default.iter())
            .any(|(a, b)| (a - b).abs() > 1e-9);
        if self.keys.is_empty() {
            if different || force {
                self.start(0.0, initial, OsbEasing::None);
            }
            return;
        }
        let has_zero = self.keys.first().is_some_and(|key| key.time.abs() <= 1e-9);
        let starts_after_zero = self.keys.first().is_some_and(|key| key.time > 1e-9);
        if !has_zero && starts_after_zero {
            self.start(0.0, initial, OsbEasing::None);
        }
    }

    pub(super) fn finish(self) -> Option<Channel2d> {
        if self.keys.is_empty() {
            None
        } else {
            Some(Channel2d { keys: self.keys })
        }
    }
}

pub(super) fn scalar(value: &CommandValue) -> Option<f64> {
    match value {
        CommandValue::Scalar(value) => Some(*value),
        _ => None,
    }
}

pub(super) fn vector(value: &CommandValue) -> Option<[f64; 2]> {
    match value {
        CommandValue::Vector2(point) => Some([point.x, point.y]),
        _ => None,
    }
}

pub(super) fn color(value: &CommandValue) -> Option<[f64; 4]> {
    match value {
        CommandValue::Color(color) => Some([color.r, color.g, color.b, color.a]),
        _ => None,
    }
}

pub(super) fn extend_values<const N: usize>(
    keys: &mut ChannelKeys,
    command: &StoryboardCommand,
    values: Option<([f64; N], [f64; N])>,
) {
    let Some((start, end)) = values else {
        return;
    };
    keys.start(
        command.start_time,
        start.to_vec(),
        command.easing.osb_easing().unwrap_or(OsbEasing::None),
    );
    keys.end(command.end_time, end.to_vec());
}

pub(super) fn add_vector_command(keys: &mut ChannelKeys, command: &StoryboardCommand) -> bool {
    let (Some(start), Some(end)) = (vector(&command.start), vector(&command.end)) else {
        return false;
    };
    extend_values(keys, command, Some((start, end)));
    true
}

pub(super) fn add_color_command(keys: &mut ChannelKeys, command: &StoryboardCommand) -> bool {
    let (Some(start), Some(end)) = (color(&command.start), color(&command.end)) else {
        return false;
    };
    extend_values(keys, command, Some((start, end)));
    true
}

pub(super) fn add_scaled_scalar_command(
    keys: &mut ChannelKeys,
    command: &StoryboardCommand,
    scale_x: f64,
    scale_y: f64,
) -> bool {
    let (Some(start), Some(end)) = (scalar(&command.start), scalar(&command.end)) else {
        return false;
    };
    extend_values(
        keys,
        command,
        Some((
            [start * scale_x, start * scale_y],
            [end * scale_x, end * scale_y],
        )),
    );
    true
}

/// Flattens loops and triggers into a single absolute-time command list.
pub(super) fn flattened_commands(sprite: &StoryboardSprite) -> Vec<StoryboardCommand> {
    let mut commands = sprite.commands.clone();
    for group in &sprite.loops {
        let span = group
            .commands
            .iter()
            .map(|command| command.end_time)
            .fold(0.0_f64, f64::max);
        if group.count <= 0 || !span.is_finite() || span <= 0.0 {
            continue;
        }
        for iteration in 0..group.count {
            let offset = group.start_time + span * iteration as f64;
            for command in &group.commands {
                let mut shifted = *command;
                shifted.start_time += offset;
                shifted.end_time += offset;
                commands.push(shifted);
            }
        }
    }
    for trigger in &sprite.triggers {
        commands.extend(trigger.commands.iter().copied());
    }
    commands.sort_by(|a, b| {
        a.start_time
            .total_cmp(&b.start_time)
            .then(a.end_time.total_cmp(&b.end_time))
    });
    commands
}

/// The transform channels extracted from a generic sprite.
pub(super) struct ConvertedTransforms {
    pub(super) position: Option<Channel2d>,
    pub(super) scale: Option<Channel2d>,
    pub(super) rotation: Option<Channel2d>,
    pub(super) opacity: Option<Channel2d>,
    pub(super) color: Option<Channel2d>,
    pub(super) anchor: Option<Channel2d>,
    pub(super) extra_commands: Vec<StoryboardCommand>,
}

pub(super) fn sample_scalar(keys: &[ChannelKeyframe], time: f64) -> f64 {
    if keys.is_empty() {
        return 0.0;
    }
    let mut previous = &keys[0];
    for key in keys {
        if key.time <= time + 1e-9 {
            previous = key;
        } else {
            let span = key.time - previous.time;
            if span > 1e-9 {
                let raw = ((time - previous.time) / span).clamp(0.0, 1.0) as f32;
                let eased = previous.easing.unwrap_or(OsbEasing::None).apply(raw) as f64;
                let value0 = previous.value.first().copied().unwrap_or(0.0);
                let value1 = key.value.first().copied().unwrap_or(value0);
                return value0 + (value1 - value0) * eased;
            }
            return previous.value.first().copied().unwrap_or(0.0);
        }
    }
    previous.value.first().copied().unwrap_or(0.0)
}

pub(super) fn merge_axes(x: Vec<ChannelKeyframe>, y: Vec<ChannelKeyframe>) -> Vec<ChannelKeyframe> {
    let mut times: Vec<f64> = x.iter().chain(y.iter()).map(|key| key.time).collect();
    times.sort_by(f64::total_cmp);
    times.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);
    times
        .into_iter()
        .map(|time| {
            let xkey = x.iter().find(|key| (key.time - time).abs() <= 1e-9);
            let ykey = y.iter().find(|key| (key.time - time).abs() <= 1e-9);
            let easing = xkey
                .and_then(|key| key.easing)
                .or_else(|| ykey.and_then(|key| key.easing));
            ChannelKeyframe {
                time,
                value: vec![sample_scalar(&x, time), sample_scalar(&y, time)],
                easing,
            }
        })
        .collect()
}

pub(super) fn convert_transforms(sprite: &StoryboardSprite) -> ConvertedTransforms {
    let commands = flattened_commands(sprite);
    let sign_x = if sprite.initial.flip_h { -1.0 } else { 1.0 };
    let sign_y = if sprite.initial.flip_v { -1.0 } else { 1.0 };

    let has_move = commands
        .iter()
        .any(|command| command.kind == StoryboardCommandKind::Move);
    let has_scale_vec = commands
        .iter()
        .any(|command| command.kind == StoryboardCommandKind::ScaleVec);

    let mut position = ChannelKeys::new();
    let mut position_x = ChannelKeys::new();
    let mut position_y = ChannelKeys::new();
    let mut scale = ChannelKeys::new();
    let mut rotation = ChannelKeys::new();
    let mut opacity = ChannelKeys::new();
    let mut color = ChannelKeys::new();
    let mut anchor = ChannelKeys::new();
    let mut extra_commands = Vec::new();

    for command in &commands {
        let handled = match command.kind {
            StoryboardCommandKind::Move if has_move => add_vector_command(&mut position, command),
            StoryboardCommandKind::MoveX if !has_move => {
                add_scalar_scalar_to(&mut position_x, command)
            }
            StoryboardCommandKind::MoveY if !has_move => {
                add_scalar_scalar_to(&mut position_y, command)
            }
            StoryboardCommandKind::ScaleVec if has_scale_vec => {
                add_scaled_scale_vec(&mut scale, command, sign_x, sign_y)
            }
            StoryboardCommandKind::Scale if !has_scale_vec => {
                add_scaled_scalar_command(&mut scale, command, sign_x, sign_y)
            }
            StoryboardCommandKind::Rotate => add_scalar_to_scalar(&mut rotation, command),
            StoryboardCommandKind::Fade => add_scalar_to_scalar(&mut opacity, command),
            StoryboardCommandKind::Color => add_color_command(&mut color, command),
            StoryboardCommandKind::Anchor => add_vector_command(&mut anchor, command),
            _ => false,
        };
        if !handled {
            extra_commands.push(*command);
        }
    }
    if !has_move && (!position_x.is_empty() || !position_y.is_empty()) {
        position_x.ensure_initial(vec![sprite.initial.position.x], &[0.0], false);
        position_y.ensure_initial(vec![sprite.initial.position.y], &[0.0], false);
        position.keys = merge_axes(position_x.keys, position_y.keys);
    }
    position.ensure_initial(
        vec![sprite.initial.position.x, sprite.initial.position.y],
        &[0.0, 0.0],
        false,
    );
    scale.ensure_initial(
        vec![
            sprite.initial.scale.x * sign_x,
            sprite.initial.scale.y * sign_y,
        ],
        &[1.0, 1.0],
        false,
    );
    rotation.ensure_initial(vec![sprite.initial.rotation], &[0.0], false);
    opacity.ensure_initial(vec![sprite.initial.opacity], &[1.0], false);
    color.ensure_initial(
        vec![
            sprite.initial.color.r,
            sprite.initial.color.g,
            sprite.initial.color.b,
            sprite.initial.color.a,
        ],
        &[1.0, 1.0, 1.0, 1.0],
        false,
    );
    anchor.ensure_initial(
        vec![sprite.initial.anchor.x, sprite.initial.anchor.y],
        &[0.0, 0.0],
        false,
    );

    ConvertedTransforms {
        position: position.finish(),
        scale: scale.finish(),
        rotation: rotation.finish(),
        opacity: opacity.finish(),
        color: color.finish(),
        anchor: anchor.finish(),
        extra_commands,
    }
}

pub(super) fn add_scalar_scalar_to(keys: &mut ChannelKeys, command: &StoryboardCommand) -> bool {
    let (Some(start), Some(end)) = (scalar(&command.start), scalar(&command.end)) else {
        return false;
    };
    extend_values(keys, command, Some(([start], [end])));
    true
}

pub(super) fn add_scalar_to_scalar(keys: &mut ChannelKeys, command: &StoryboardCommand) -> bool {
    let (Some(start), Some(end)) = (scalar(&command.start), scalar(&command.end)) else {
        return false;
    };
    extend_values(keys, command, Some(([start], [end])));
    true
}

pub(super) fn add_scaled_scale_vec(
    keys: &mut ChannelKeys,
    command: &StoryboardCommand,
    scale_x: f64,
    scale_y: f64,
) -> bool {
    let (Some(start), Some(end)) = (vector(&command.start), vector(&command.end)) else {
        return false;
    };
    extend_values(
        keys,
        command,
        Some((
            [start[0] * scale_x, start[1] * scale_y],
            [end[0] * scale_x, end[1] * scale_y],
        )),
    );
    true
}

pub(super) fn transform2d(transforms: &ConvertedTransforms) -> Option<Transform2d> {
    let transform = Transform2d {
        position: transforms.position.clone(),
        scale: transforms.scale.clone(),
        rotation: transforms.rotation.clone(),
        opacity: transforms.opacity.clone(),
        color: transforms.color.clone(),
        anchor: transforms.anchor.clone(),
    };
    (transform.position.is_some()
        || transform.scale.is_some()
        || transform.rotation.is_some()
        || transform.opacity.is_some()
        || transform.color.is_some()
        || transform.anchor.is_some())
    .then_some(transform)
}
