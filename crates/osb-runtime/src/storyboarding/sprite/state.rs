#[allow(unused_imports)]
use super::*;

// state
impl OsbSprite {
    /// Samples the origin offset at `time`, falling
    /// back to the initial [`anchor_point`](Self::anchor_point).
    pub fn anchor_at(&self, time: f64) -> Vec2 {
        self.sample(CommandType::Anchor, time)
            .map(|value| value.as_vec2())
            .unwrap_or(self.anchor_point)
    }

    /// Samples a command timeline for a value at `time`.
    pub(super) fn sample(&self, kind: CommandType, time: f64) -> Option<CommandValue> {
        self.sample_kinds(&[kind], time).map(|(_, value)| value)
    }

    /// Samples several related command kinds (for example `Move` plus
    /// `MoveX`) and returns the command kind that supplied the winning value.
    pub(super) fn sample_kinds(
        &self,
        kinds: &[CommandType],
        time: f64,
    ) -> Option<(CommandType, CommandValue)> {
        let mut candidates = Vec::new();
        self.gather_candidates(kinds, time, &mut candidates);
        select_candidate(&candidates).map(|candidate| (candidate.kind, candidate.value))
    }

    pub(super) fn gather_candidates(
        &self,
        kinds: &[CommandType],
        time: f64,
        out: &mut Vec<SampleCandidate>,
    ) {
        for (kind_index, &kind) in kinds.iter().enumerate() {
            let priority = kinds.len() - kind_index;
            if let Some(commands) = self.commands.get(&kind) {
                for command in commands {
                    out.push(candidate_at(kind, command, time, time, 0.0, priority));
                }
            }
        }
        for loop_group in &self.loops {
            if time < loop_group.start_time || time > loop_group.end_time {
                continue;
            }
            let span = loop_group.iteration_span();
            if span <= 0.0 {
                continue;
            }
            // Loop command times are relative to each iteration's start, so
            // sample at the offset within the current iteration.
            let local = (time - loop_group.start_time) % span;
            let iteration_start = time - local;
            for (kind_index, &kind) in kinds.iter().enumerate() {
                let priority = kinds.len() - kind_index;
                if let Some(commands) = loop_group.commands.get(&kind) {
                    for command in commands {
                        out.push(candidate_at(
                            kind,
                            command,
                            local,
                            local,
                            iteration_start,
                            priority,
                        ));
                    }
                }
            }
        }
    }

    /// Samples a `P` parameter while it is active (parameters do not persist
    /// after their command's end time), matching `.osb` semantics.
    pub(super) fn parameter_at(&self, parameter: ParameterType, time: f64) -> Option<f64> {
        let matches = |value: &CommandValue| {
            matches!(
                (parameter, value),
                (
                    ParameterType::FlipHorizontal,
                    CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(_))
                ) | (
                    ParameterType::FlipVertical,
                    CommandValue::Parameter(ParameterTypeValue::FlipVertical(_))
                ) | (
                    ParameterType::Additive,
                    CommandValue::Parameter(ParameterTypeValue::Additive(_))
                )
            )
        };
        let mut best_start = f64::NEG_INFINITY;
        let mut result = None;
        let mut consider = |commands: &[Command], local: f64, offset: f64| {
            for command in commands {
                if !matches(&command.start_value)
                    || !matches(&command.end_value)
                    || local < command.start_time
                    || local > command.end_time
                {
                    continue;
                }
                let start = offset + command.start_time;
                if start >= best_start {
                    if let CommandValue::Parameter(value) = command.value_at(local) {
                        best_start = start;
                        result = Some(value.value());
                    }
                }
            }
        };
        if let Some(commands) = self.commands.get(&CommandType::Parameter) {
            consider(commands, time, 0.0);
        }
        for loop_group in &self.loops {
            if time < loop_group.start_time || time > loop_group.end_time {
                continue;
            }
            let span = loop_group.iteration_span();
            if span <= 0.0 {
                continue;
            }
            let local = (time - loop_group.start_time) % span;
            let offset = time - local;
            if let Some(commands) = loop_group.commands.get(&CommandType::Parameter) {
                consider(commands, local, offset);
            }
        }
        result
    }

    pub fn position_at(&self, time: f64) -> Vec2 {
        let mut position = self.initial_position;
        if let Some((kind, value)) =
            self.sample_kinds(&[CommandType::Move, CommandType::MoveX], time)
        {
            position.x = if kind == CommandType::Move {
                value.as_vec2().x
            } else {
                value.as_scalar()
            };
        }
        if let Some((kind, value)) =
            self.sample_kinds(&[CommandType::Move, CommandType::MoveY], time)
        {
            position.y = if kind == CommandType::Move {
                value.as_vec2().y
            } else {
                value.as_scalar()
            };
        }
        position
    }

    pub fn scale_at(&self, time: f64) -> Vec2 {
        if let Some((_, value)) =
            self.sample_kinds(&[CommandType::ScaleVec, CommandType::Scale], time)
        {
            return value.as_vec2();
        }
        self.initial_scale
    }

    pub fn rotation_at(&self, time: f64) -> f64 {
        self.sample(CommandType::Rotate, time)
            .map(|value| value.as_scalar())
            .unwrap_or(self.initial_rotation)
    }

    pub fn opacity_at(&self, time: f64) -> f64 {
        self.sample(CommandType::Fade, time)
            .map(|value| value.as_scalar())
            .unwrap_or(self.initial_opacity)
    }

    pub fn color_at(&self, time: f64) -> Color4 {
        match self.sample_kinds(&[CommandType::Color, CommandType::ColorHsb], time) {
            Some((kind, value)) => {
                let color = value.as_color();
                if kind == CommandType::ColorHsb {
                    Color4::from_hsb(color.r, color.g, color.b, color.a)
                } else {
                    color
                }
            }
            None => self.initial_color,
        }
    }

    pub fn additive_at(&self, time: f64) -> bool {
        self.parameter_at(ParameterType::Additive, time)
            .map(|amount| amount >= 0.5)
            .unwrap_or(self.additive)
    }

    pub fn flip_h_at(&self, time: f64) -> bool {
        self.parameter_at(ParameterType::FlipHorizontal, time)
            .map(|amount| amount >= 0.5)
            .unwrap_or(self.flip_h)
    }

    pub fn flip_v_at(&self, time: f64) -> bool {
        self.parameter_at(ParameterType::FlipVertical, time)
            .map(|amount| amount >= 0.5)
            .unwrap_or(self.flip_v)
    }

    /// The active animation frame at `time`, or `None` when the sprite is not
    /// an animation with valid frame metadata.
    pub fn animation_frame_at(&self, time: f64) -> Option<usize> {
        let animation = self.animation?;
        if animation.frame_count <= 0 || animation.frame_delay <= 0.0 {
            return None;
        }
        let start = self.time_span().0;
        let elapsed = (time - start).max(0.0);
        let frame = (elapsed / animation.frame_delay).floor() as i64 % animation.frame_count as i64;
        let frame = if animation.loop_type == OsbLoopType::LoopOnce {
            frame.min(animation.frame_count as i64 - 1)
        } else {
            frame
        };
        Some(frame.max(0) as usize)
    }

    /// The time for one full animation cycle (`frames * frame_delay`), or
    /// `None` when the sprite is not an animation.
    pub fn animation_loop_duration(&self) -> Option<f64> {
        let animation = self.animation?;
        Some((animation.frame_count.max(0) as f64) * animation.frame_delay.max(0.0))
    }

    /// The animation's effective end time: the first loop's end for
    /// `LoopOnce`, otherwise the sprite's command end time.
    pub fn animation_end_time(&self) -> Option<f64> {
        let animation = self.animation?;
        let (start, end) = self.time_span();
        Some(if animation.loop_type == OsbLoopType::LoopOnce {
            start + self.animation_loop_duration().unwrap_or(0.0)
        } else {
            end
        })
    }

    /// The frame-numbered texture path at `time` (the frame index is inserted
    /// before the final file extension, matching `.osb` animation paths).
    pub fn animation_texture_path_at(&self, time: f64) -> Option<String> {
        let frame = self.animation_frame_at(time)?;
        match self.texture_path.rfind('.') {
            Some(index) => Some(format!(
                "{}{}{}",
                &self.texture_path[..index],
                frame,
                &self.texture_path[index..]
            )),
            None => Some(format!("{}{frame}", self.texture_path)),
        }
    }

    /// Whether the sprite's sampled bounds at `time` intersect the screen (or a
    /// custom storyboard `bounds` rectangle).
    pub fn in_bounds_at(
        &self,
        time: f64,
        size: Vec2,
        origin_offset: Vec2,
        bounds: Option<Box2>,
    ) -> bool {
        let position = self.position_at(time);
        let scale = self.scale_at(time);
        let rotation = self.rotation_at(time);
        let (ox, oy) = self.origin.anchor();
        let origin = Vec2::new(ox * size.x, oy * size.y) + self.anchor_at(time) + origin_offset;
        let scaled_size = Vec2::new(size.x * scale.x.abs(), size.y * scale.y.abs());
        let scaled_origin = Vec2::new(origin.x * scale.x.abs(), origin.y * scale.y.abs());
        let (sin, cos) = rotation.sin_cos();
        let corners = [
            Vec2::new(-scaled_origin.x, -scaled_origin.y),
            Vec2::new(scaled_size.x - scaled_origin.x, -scaled_origin.y),
            Vec2::new(-scaled_origin.x, scaled_size.y - scaled_origin.y),
            Vec2::new(
                scaled_size.x - scaled_origin.x,
                scaled_size.y - scaled_origin.y,
            ),
        ];
        let mut min = Vec2::new(f64::MAX, f64::MAX);
        let mut max = Vec2::new(f64::MIN, f64::MIN);
        for corner in corners {
            let rotated = Vec2::new(
                corner.x * cos - corner.y * sin,
                corner.x * sin + corner.y * cos,
            );
            let point = position + rotated;
            min.x = min.x.min(point.x);
            min.y = min.y.min(point.y);
            max.x = max.x.max(point.x);
            max.y = max.y.max(point.y);
        }
        let (bounds_min, bounds_max) = match bounds {
            Some(bounds) => (
                Vec2::new(bounds.min.x, bounds.min.y),
                Vec2::new(bounds.max.x, bounds.max.y),
            ),
            None => {
                let bounds = crate::common::OsuPlayfield::STORYBOARD_WIDESCREEN_BOUNDS;
                (bounds.min, bounds.max)
            }
        };
        min.x <= bounds_max.x
            && max.x >= bounds_min.x
            && min.y <= bounds_max.y
            && max.y >= bounds_min.y
    }
}

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub(super) enum SampleTier {
    Before,
    Ended,
    Active,
}

#[derive(Debug, Clone, Copy)]
pub(super) struct SampleCandidate {
    pub(super) kind: CommandType,
    pub(super) value: CommandValue,
    pub(super) start_time: f64,
    pub(super) end_time: f64,
    pub(super) tier: SampleTier,
    /// Earlier kinds in the lookup list win ties (e.g. `Color` over `ColorHsb`).
    pub(super) priority: usize,
}

/// Evaluates one command against a local sample time. `offset` maps local
/// command times to absolute storyboard time.
pub(super) fn candidate_at(
    kind: CommandType,
    command: &Command,
    local: f64,
    time: f64,
    offset: f64,
    priority: usize,
) -> SampleCandidate {
    let start_time = offset + command.start_time;
    let end_time = offset + command.end_time;
    if local >= command.start_time && local <= command.end_time {
        SampleCandidate {
            kind,
            value: command.value_at(time),
            start_time,
            end_time,
            tier: SampleTier::Active,
            priority,
        }
    } else if local > command.end_time {
        SampleCandidate {
            kind,
            value: command.end_value,
            start_time,
            end_time,
            tier: SampleTier::Ended,
            priority,
        }
    } else {
        SampleCandidate {
            kind,
            value: command.start_value,
            start_time,
            end_time,
            tier: SampleTier::Before,
            priority,
        }
    }
}

/// Chooses the winning command sample: the latest-started active command,
/// otherwise the most recently ended command, otherwise the earliest upcoming
/// command (matching the previous before-start fallback).
pub(super) fn select_candidate(candidates: &[SampleCandidate]) -> Option<SampleCandidate> {
    let mut active: Option<SampleCandidate> = None;
    for candidate in candidates
        .iter()
        .filter(|candidate| candidate.tier == SampleTier::Active)
    {
        if active.is_none_or(|best| {
            candidate.start_time > best.start_time
                || (candidate.start_time == best.start_time && candidate.priority >= best.priority)
        }) {
            active = Some(*candidate);
        }
    }
    if active.is_some() {
        return active;
    }
    let mut ended: Option<SampleCandidate> = None;
    for candidate in candidates
        .iter()
        .filter(|candidate| candidate.tier == SampleTier::Ended)
    {
        if ended.is_none_or(|best| {
            candidate.end_time > best.end_time
                || (candidate.end_time == best.end_time
                    && (candidate.start_time > best.start_time
                        || (candidate.start_time == best.start_time
                            && candidate.priority >= best.priority)))
        }) {
            ended = Some(*candidate);
        }
    }
    if ended.is_some() {
        return ended;
    }
    let mut before: Option<SampleCandidate> = None;
    for candidate in candidates
        .iter()
        .filter(|candidate| candidate.tier == SampleTier::Before)
    {
        if before.is_none_or(|best| {
            candidate.start_time < best.start_time
                || (candidate.start_time == best.start_time && candidate.priority > best.priority)
        }) {
            before = Some(*candidate);
        }
    }
    before
}
