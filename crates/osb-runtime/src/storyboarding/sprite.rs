use std::collections::HashMap;

use crate::animations::{CubicBezierEasing, OsbEasing};
use crate::math::{Box2, Color4, Vec2};

use super::command::{Command, CommandType, CommandValue, ParameterTypeValue};
use super::spans::{ActiveSpan, Activity};
use super::types::{OsbLoopType, OsbOrigin, ParameterType};

/// A group of commands repeated over a time range.
#[derive(Debug, Clone, Default, PartialEq)]
pub struct Loop {
    pub start_time: f64,
    pub end_time: f64,
    pub loop_type: OsbLoopType,
    pub count: i32,
    commands: HashMap<CommandType, Vec<Command>>,
}

/// A command group fired by a matching hit object.
#[derive(Debug, Clone, Default, PartialEq)]
pub struct Trigger {
    pub trigger_name: String,
    pub start_time: f64,
    pub end_time: f64,
    pub group: i32,
    commands: HashMap<CommandType, Vec<Command>>,
}

impl Trigger {
    /// The nested command timelines, keyed by command type.
    pub fn commands(&self) -> &HashMap<CommandType, Vec<Command>> {
        &self.commands
    }

    /// Mutable access to the nested command timelines.
    pub fn commands_mut(&mut self) -> &mut HashMap<CommandType, Vec<Command>> {
        &mut self.commands
    }
}

/// A command group a sprite is currently authoring into (`StartLoopGroup` /
/// `StartTriggerGroup`), closed by [`OsbSprite::end_group`].
#[derive(Debug, Clone, Copy, PartialEq)]
enum ActiveGroup {
    Loop(usize),
    Trigger(usize),
}

/// Frame-cycling metadata for an animation (`CreateAnimation` / `.osb` `Animation`).
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct AnimationMeta {
    pub frame_count: i32,
    pub frame_delay: f64,
    pub loop_type: OsbLoopType,
}

/// A storyboard sprite with its initial state and command timelines.
#[derive(Debug, Clone, PartialEq)]
pub struct OsbSprite {
    /// The sprite's name (authoring metadata; empty by default).
    pub name: String,
    pub texture_path: String,
    pub origin: OsbOrigin,
    /// An animatable origin offset in texture pixels, added to the enum
    /// [`origin`](Self::origin) anchor. Defaults to zero.
    pub anchor_point: Vec2,
    pub initial_position: Vec2,
    pub initial_scale: Vec2,
    pub initial_rotation: f64,
    pub initial_opacity: f64,
    pub initial_color: Color4,
    pub additive: bool,
    pub flip_h: bool,
    pub flip_v: bool,
    /// Whether the sprite is excluded from output (`DiscardSprite`).
    pub exclude: bool,
    /// The command split threshold (used only for `.osb` export splitting).
    pub command_split_threshold: f64,
    /// Animation frame-cycling metadata, or `None` for a plain sprite.
    pub animation: Option<AnimationMeta>,
    /// The in/out point pairs the sprite is active in (see [`ActiveSpan`]):
    /// output keeps one sprite per resolved span, drops commands outside it and
    /// holds the state at its edges (like an After Effects layer). Empty: active
    /// for the whole command span.
    pub active_spans: Vec<ActiveSpan>,
    commands: HashMap<CommandType, Vec<Command>>,
    loops: Vec<Loop>,
    triggers: Vec<Trigger>,
    /// The loop/trigger currently receiving commands.
    active_group: Option<ActiveGroup>,
}

impl OsbSprite {
    pub fn new(texture_path: impl Into<String>, origin: OsbOrigin) -> Self {
        OsbSprite {
            name: String::new(),
            texture_path: texture_path.into(),
            origin,
            anchor_point: Vec2::ZERO,
            initial_position: Vec2::ZERO,
            initial_scale: Vec2::ONE,
            initial_rotation: 0.0,
            initial_opacity: 1.0,
            initial_color: Color4::WHITE,
            additive: false,
            flip_h: false,
            flip_v: false,
            exclude: false,
            command_split_threshold: 0.0,
            animation: None,
            active_spans: Vec::new(),
            commands: HashMap::new(),
            loops: Vec::new(),
            triggers: Vec::new(),
            active_group: None,
        }
    }

    pub fn loops(&self) -> &[Loop] {
        &self.loops
    }

    pub fn triggers(&self) -> &[Trigger] {
        &self.triggers
    }

    /// Mutable access to the sprite's loop groups.
    pub fn loops_mut(&mut self) -> &mut [Loop] {
        &mut self.loops
    }

    /// Removes and returns the sprite's loop groups.
    pub fn take_loops(&mut self) -> Vec<Loop> {
        std::mem::take(&mut self.loops)
    }

    /// Removes and returns the sprite's trigger groups.
    pub fn take_triggers(&mut self) -> Vec<Trigger> {
        std::mem::take(&mut self.triggers)
    }

    /// Mutable access to the sprite's trigger groups.
    pub fn triggers_mut(&mut self) -> &mut [Trigger] {
        &mut self.triggers
    }

    /// The sprite's top-level command timelines, keyed by command type.
    pub fn commands(&self) -> &HashMap<CommandType, Vec<Command>> {
        &self.commands
    }

    /// Mutable access to the sprite's top-level command timelines.
    pub fn commands_mut(&mut self) -> &mut HashMap<CommandType, Vec<Command>> {
        &mut self.commands
    }

    fn push(&mut self, kind: CommandType, command: Command) {
        match self.active_group {
            Some(ActiveGroup::Loop(index)) => {
                self.loops[index]
                    .commands
                    .entry(kind)
                    .or_default()
                    .push(command);
            }
            Some(ActiveGroup::Trigger(index)) => {
                self.triggers[index]
                    .commands
                    .entry(kind)
                    .or_default()
                    .push(command);
            }
            None => {
                self.commands.entry(kind).or_default().push(command);
            }
        }
    }

    /// Appends a command to the active group (or the top-level timeline),
    /// used when converting a storyboard model back into the runtime model.
    pub fn push_command(&mut self, kind: CommandType, command: Command) {
        self.push(kind, command);
    }

    /// Appends a finished loop group.
    pub fn push_loop(&mut self, group: Loop) {
        self.loops.push(group);
    }

    /// Appends a finished trigger group.
    pub fn push_trigger(&mut self, group: Trigger) {
        self.triggers.push(group);
    }

    /// Removes and returns every top-level command, keyed by command type.
    pub fn take_commands(&mut self) -> HashMap<CommandType, Vec<Command>> {
        std::mem::take(&mut self.commands)
    }

    /// `StartLoopGroup(startTime, loopCount)`: subsequent commands are
    /// added to the loop until [`end_group`](Self::end_group).
    pub fn start_loop_group(
        &mut self,
        start_time: impl Into<f64>,
        count: impl Into<f64>,
    ) -> &mut Self {
        self.loops.push(Loop {
            start_time: start_time.into(),
            end_time: f64::INFINITY,
            loop_type: OsbLoopType::LoopOnce,
            count: count.into() as i32,
            commands: HashMap::new(),
        });
        self.active_group = Some(ActiveGroup::Loop(self.loops.len() - 1));
        self
    }

    /// `StartTriggerGroup(name, startTime, endTime, group)`: subsequent
    /// commands are added to the trigger until [`end_group`](Self::end_group).
    pub fn start_trigger_group(
        &mut self,
        name: impl Into<String>,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        group: i32,
    ) -> &mut Self {
        self.triggers.push(Trigger {
            trigger_name: name.into(),
            start_time: start_time.into(),
            end_time: end_time.into(),
            group,
            commands: HashMap::new(),
        });
        self.active_group = Some(ActiveGroup::Trigger(self.triggers.len() - 1));
        self
    }

    /// `EndGroup`: closes the active loop or trigger. A loop fixes its
    /// active window from its commands and repeat count.
    pub fn end_group(&mut self) -> &mut Self {
        if let Some(ActiveGroup::Loop(index)) = self.active_group.take() {
            let span = self.loops[index].iteration_span();
            let count = self.loops[index].count.max(1) as f64;
            self.loops[index].end_time = self.loops[index].start_time + span * count;
        }
        self
    }

    /// `OsbSprite.GetOriginVector`.
    pub fn get_origin_vector(origin: OsbOrigin, width: f64, height: f64) -> Vec2 {
        let (x, y) = origin.anchor();
        Vec2::new(x * width, y * height)
    }

    /// `OsbSprite.InScreenBounds`: whether the rotated sprite's
    /// bounding box intersects the widescreen storyboard area.
    pub fn in_screen_bounds(position: Vec2, size: Vec2, rotation: f64, origin: Vec2) -> bool {
        let (sin, cos) = rotation.sin_cos();
        let corners = [
            Vec2::new(-origin.x, -origin.y),
            Vec2::new(size.x - origin.x, -origin.y),
            Vec2::new(-origin.x, size.y - origin.y),
            Vec2::new(size.x - origin.x, size.y - origin.y),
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
        let bounds = crate::common::OsuPlayfield::STORYBOARD_WIDESCREEN_BOUNDS;
        let bounds_min = Vec2::new(bounds.min.x, bounds.min.y);
        let bounds_max = Vec2::new(bounds.max.x, bounds.max.y);
        min.x <= bounds_max.x
            && max.x >= bounds_min.x
            && min.y <= bounds_max.y
            && max.y >= bounds_min.y
    }

    pub fn move_(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::Move,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Vector2(start),
                CommandValue::Vector2(end),
            ),
        );
        self
    }

    pub fn move_x(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::MoveX,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ),
        );
        self
    }

    pub fn move_y(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::MoveY,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ),
        );
        self
    }

    pub fn scale(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::Scale,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ),
        );
        self
    }

    pub fn scale_vec(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::ScaleVec,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Vector2(start),
                CommandValue::Vector2(end),
            ),
        );
        self
    }

    pub fn rotate(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::Rotate,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ),
        );
        self
    }

    pub fn fade(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::Fade,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ),
        );
        self
    }

    pub fn color(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Color4,
        end: Color4,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::Color,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Color(start),
                CommandValue::Color(end),
            ),
        );
        self
    }

    pub fn color_hsb(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Color4,
        end: Color4,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::ColorHsb,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Color(start),
                CommandValue::Color(end),
            ),
        );
        self
    }

    pub fn parameter(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        parameter: ParameterType,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) -> &mut Self {
        let wrap = |value: f64| match parameter {
            ParameterType::FlipHorizontal => ParameterTypeValue::FlipHorizontal(value),
            ParameterType::FlipVertical => ParameterTypeValue::FlipVertical(value),
            ParameterType::Additive => ParameterTypeValue::Additive(value),
        };
        self.push(
            CommandType::Parameter,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Parameter(wrap(start)),
                CommandValue::Parameter(wrap(end)),
            ),
        );
        self
    }

    /// Sets the sprite's initial origin offset in texture pixels.
    pub fn set_anchor(&mut self, point: Vec2) -> &mut Self {
        self.anchor_point = point;
        self
    }

    /// `Anchor(startTime, endTime, start, end, easing)`: animates the origin
    /// offset over a time range.
    pub fn anchor(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::Anchor,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Vector2(start),
                CommandValue::Vector2(end),
            ),
        );
        self
    }

    /// Samples the origin offset at `time`, falling
    /// back to the initial [`anchor_point`](Self::anchor_point).
    pub fn anchor_at(&self, time: f64) -> Vec2 {
        self.sample(CommandType::Anchor, time)
            .map(|value| value.as_vec2())
            .unwrap_or(self.anchor_point)
    }

    /// Starts a loop group and returns it for nested command authoring.
    pub fn loop_(
        &mut self,
        start_time: f64,
        end_time: f64,
        count: i32,
        loop_type: OsbLoopType,
    ) -> &mut Loop {
        self.loops.push(Loop {
            start_time,
            end_time,
            loop_type,
            count,
            commands: HashMap::new(),
        });
        self.loops.last_mut().unwrap()
    }

    pub fn start_trigger(&mut self, name: impl Into<String>, group: i32) -> &mut Trigger {
        self.triggers.push(Trigger {
            trigger_name: name.into(),
            start_time: 0.0,
            end_time: f64::INFINITY,
            group,
            commands: HashMap::new(),
        });
        self.triggers.last_mut().unwrap()
    }

    /// Samples a command timeline for a value at `time`.
    fn sample(&self, kind: CommandType, time: f64) -> Option<CommandValue> {
        self.sample_kinds(&[kind], time).map(|(_, value)| value)
    }

    /// Samples several related command kinds (for example `Move` plus
    /// `MoveX`) and returns the command kind that supplied the winning value.
    fn sample_kinds(
        &self,
        kinds: &[CommandType],
        time: f64,
    ) -> Option<(CommandType, CommandValue)> {
        let mut candidates = Vec::new();
        self.gather_candidates(kinds, time, &mut candidates);
        select_candidate(&candidates).map(|candidate| (candidate.kind, candidate.value))
    }

    fn gather_candidates(&self, kinds: &[CommandType], time: f64, out: &mut Vec<SampleCandidate>) {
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
    fn parameter_at(&self, parameter: ParameterType, time: f64) -> Option<f64> {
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

    /// The sprite's command time span, or `None` when it has no commands,
    /// loops or triggers.
    pub fn command_time_span(&self) -> Option<(f64, f64)> {
        let mut start = f64::INFINITY;
        let mut end = f64::NEG_INFINITY;
        let mut include = |at_start: f64, at_end: f64| {
            if at_start.is_finite() {
                start = start.min(at_start);
            }
            if at_end.is_finite() {
                end = end.max(at_end);
            }
        };
        for command in self.commands.values().flatten() {
            include(command.start_time, command.end_time);
        }
        for loop_group in &self.loops {
            include(loop_group.start_time, loop_group.end_time);
            for command in loop_group.commands().values().flatten() {
                include(
                    loop_group.start_time + command.start_time,
                    loop_group.start_time + command.end_time,
                );
            }
        }
        for trigger in &self.triggers {
            include(trigger.start_time, trigger.end_time);
            for command in trigger.commands().values().flatten() {
                include(
                    trigger.start_time + command.start_time,
                    trigger.start_time + command.end_time,
                );
            }
        }
        if start.is_finite() && end.is_finite() {
            Some((start, end))
        } else {
            None
        }
    }

    /// Whether any command is active at `time` (inclusive range).
    pub fn is_active_at(&self, time: f64) -> bool {
        self.command_time_span()
            .is_some_and(|(start, end)| start <= time && time <= end)
    }

    /// The number of top-level commands, including loop/trigger groups as one
    /// entry each (matching the source `CommandCount`).
    pub fn command_count(&self) -> usize {
        self.commands.values().map(Vec::len).sum::<usize>() + self.loops.len() + self.triggers.len()
    }

    /// The total command cost (one per leaf command, including nested loop and
    /// trigger commands).
    pub fn command_cost(&self) -> usize {
        let nested: usize = self
            .loops
            .iter()
            .map(|loop_group| loop_group.commands().values().map(Vec::len).sum::<usize>())
            .sum::<usize>()
            + self
                .triggers
                .iter()
                .map(|trigger| trigger.commands().values().map(Vec::len).sum::<usize>())
                .sum::<usize>();
        self.commands.values().map(Vec::len).sum::<usize>() + nested
    }

    /// Whether move/X/Y or scale/scale-vec commands are mixed in a way that
    /// makes deterministic sampling ambiguous.
    pub fn has_incompatible_commands(&self) -> bool {
        let has = |kind: CommandType| {
            self.commands
                .get(&kind)
                .is_some_and(|commands| !commands.is_empty())
        };
        (has(CommandType::Move) && (has(CommandType::MoveX) || has(CommandType::MoveY)))
            || self.has_axis_conflict()
    }

    /// Every command timeline of the sprite: top level, loops and triggers.
    fn command_maps(&self) -> impl Iterator<Item = &HashMap<CommandType, Vec<Command>>> {
        std::iter::once(&self.commands)
            .chain(self.loops.iter().map(Loop::commands))
            .chain(self.triggers.iter().map(Trigger::commands))
    }

    /// Whether any command timeline (top level, loops or triggers) has `kind`.
    fn has_any_command_kind(&self, kind: CommandType) -> bool {
        self.command_maps()
            .any(|map| map.get(&kind).is_some_and(|commands| !commands.is_empty()))
    }

    /// Whether the sprite mixes uniform `Scale` (`S`) and per-axis `ScaleVec`
    /// (`V`) commands anywhere (top level, loops or triggers). osu! drives both
    /// from one scale, so the two conflict on the same object.
    pub fn has_scale_conflict(&self) -> bool {
        self.has_any_command_kind(CommandType::Scale)
            && self.has_any_command_kind(CommandType::ScaleVec)
    }

    /// Whether the sprite mixes axis-locked `Move` (`M`) and per-axis `MoveX`/
    /// `MoveY` (`MX`/`MY`) commands anywhere (top level, loops or triggers).
    /// osu! drives all of them from one position, so they conflict on the same
    /// object.
    pub fn has_move_conflict(&self) -> bool {
        self.has_any_command_kind(CommandType::Move)
            && (self.has_any_command_kind(CommandType::MoveX)
                || self.has_any_command_kind(CommandType::MoveY))
    }

    /// Whether the sprite mixes axis-locked and per-axis commands of one
    /// transform (move or scale; the only transforms osu! splits by axis).
    pub fn has_axis_conflict(&self) -> bool {
        self.has_move_conflict() || self.has_scale_conflict()
    }

    /// Resolves axis conflicts by falling back to per-axis commands: every
    /// `Scale` becomes a `ScaleVec` with equal axes, and every `Move` becomes a
    /// `MoveX` and `MoveY` pair over the same span and easing. Returns whether
    /// anything changed (`false` when there is no conflict).
    pub fn resolve_axis_conflicts(&mut self) -> bool {
        let scale = self.has_scale_conflict();
        let moves = self.has_move_conflict();
        if !scale && !moves {
            return false;
        }
        fn by_start(commands: &mut [Command]) {
            commands.sort_by(|a, b| a.start_time.total_cmp(&b.start_time));
        }
        let convert = |map: &mut HashMap<CommandType, Vec<Command>>| {
            if scale {
                if let Some(scales) = map.remove(&CommandType::Scale) {
                    let vectors = map.entry(CommandType::ScaleVec).or_default();
                    vectors.extend(scales.into_iter().map(|mut command| {
                        command.start_value = CommandValue::Vector2(command.start_value.as_vec2());
                        command.end_value = CommandValue::Vector2(command.end_value.as_vec2());
                        command
                    }));
                    by_start(vectors);
                }
            }
            if moves {
                if let Some(positions) = map.remove(&CommandType::Move) {
                    let mut xs = Vec::with_capacity(positions.len());
                    let mut ys = Vec::with_capacity(positions.len());
                    for command in positions {
                        let (start, end) =
                            (command.start_value.as_vec2(), command.end_value.as_vec2());
                        let mut x = command;
                        x.start_value = CommandValue::Scalar(start.x);
                        x.end_value = CommandValue::Scalar(end.x);
                        let mut y = command;
                        y.start_value = CommandValue::Scalar(start.y);
                        y.end_value = CommandValue::Scalar(end.y);
                        xs.push(x);
                        ys.push(y);
                    }
                    let list = map.entry(CommandType::MoveX).or_default();
                    list.extend(xs);
                    by_start(list);
                    let list = map.entry(CommandType::MoveY).or_default();
                    list.extend(ys);
                    by_start(list);
                }
            }
        };
        convert(&mut self.commands);
        for group in &mut self.loops {
            convert(group.commands_mut());
        }
        for group in &mut self.triggers {
            convert(group.commands_mut());
        }
        true
    }

    /// Every command of `kind` (top level, loops and triggers).
    fn commands_of(&self, kind: CommandType) -> impl Iterator<Item = &Command> {
        self.command_maps()
            .filter_map(move |map| map.get(&kind))
            .flat_map(|commands| commands.iter())
    }

    /// Whether the sprite is never drawn whatever the time: every fade value is
    /// zero, every scale value collapses an axis, or it is additive for its whole
    /// life and every color is black (adding black changes nothing).
    pub fn is_never_drawn(&self) -> bool {
        let values = |kind: CommandType| {
            self.commands_of(kind)
                .flat_map(|command| [command.start_value, command.end_value])
                .collect::<Vec<_>>()
        };
        let fades = values(CommandType::Fade);
        if !fades.is_empty() && fades.iter().all(|value| value.as_scalar() <= 0.0) {
            return true;
        }
        let mut scales = values(CommandType::Scale);
        scales.extend(values(CommandType::ScaleVec));
        if !scales.is_empty()
            && scales.iter().all(|value| {
                let scale = value.as_vec2();
                scale.x == 0.0 || scale.y == 0.0
            })
        {
            return true;
        }
        // osu! applies a `P` command for its span only, unless it is instant.
        let always_additive = self.additive
            || self.commands_of(CommandType::Parameter).any(|command| {
                command.start_time == command.end_time
                    && matches!(
                        command.start_value,
                        CommandValue::Parameter(ParameterTypeValue::Additive(_))
                    )
            });
        let colors = values(CommandType::Color);
        always_additive
            && !colors.is_empty()
            && colors.iter().all(|value| {
                let color = value.as_color();
                color.r <= 0.0 && color.g <= 0.0 && color.b <= 0.0
            })
    }

    /// Whether any per-kind command timeline has overlapping time ranges
    /// (using rounded millisecond boundaries like the source writer).
    pub fn has_overlapped_commands(&self) -> bool {
        self.commands.values().any(|commands| {
            let mut spans: Vec<(i64, i64)> = commands
                .iter()
                .map(|command| {
                    (
                        command.start_time.round() as i64,
                        command.end_time.round() as i64,
                    )
                })
                .collect();
            spans.sort_unstable();
            spans.windows(2).any(|pair| pair[1].0 < pair[0].1)
        })
    }

    /// Whether the sprite has any command of `kind`.
    pub fn has_command_kind(&self, kind: CommandType) -> bool {
        self.commands
            .get(&kind)
            .is_some_and(|commands| !commands.is_empty())
    }

    /// Attaches a custom cubic-bezier easing to the most recently added
    /// command of `kind` (top-level or in the active loop/trigger group).
    pub fn set_last_cubic_bezier(
        &mut self,
        kind: CommandType,
        cubic_bezier: Option<CubicBezierEasing>,
    ) {
        let map = match self.active_group {
            Some(ActiveGroup::Loop(index)) => &mut self.loops[index].commands,
            Some(ActiveGroup::Trigger(index)) => &mut self.triggers[index].commands,
            None => &mut self.commands,
        };
        if let Some(command) = map.get_mut(&kind).and_then(|commands| commands.last_mut()) {
            command.cubic_bezier = cubic_bezier;
        }
    }

    /// Sets the named-easing intensity on the most recently added command of
    /// `kind` (top-level or in the active loop/trigger group).
    pub fn set_last_easing_intensity(&mut self, kind: CommandType, intensity: f64) {
        let map = match self.active_group {
            Some(ActiveGroup::Loop(index)) => &mut self.loops[index].commands,
            Some(ActiveGroup::Trigger(index)) => &mut self.triggers[index].commands,
            None => &mut self.commands,
        };
        if let Some(command) = map.get_mut(&kind).and_then(|commands| commands.last_mut()) {
            command.easing_intensity = intensity;
        }
    }

    /// Restricts the sprite's activity to `span` (intersected with its own
    /// active spans).
    pub fn restrict_to(&mut self, span: ActiveSpan) {
        self.active_spans = match Activity::of(&self.active_spans).within(&[span]) {
            Activity::Always => Vec::new(),
            Activity::Spans(spans) if spans.is_empty() => vec![ActiveSpan::between(1.0, 0.0)],
            Activity::Spans(spans) => spans,
        };
    }

    /// Switches the sprite to another texture at `time` with a hard cut, using
    /// active spans: this sprite stays active until `time + overlap` and the
    /// returned copy, using `texture_path`, from `time` on. Output cuts both at
    /// those points (commands crossing them are split and the state is held), so
    /// the two never draw at once (beyond `overlap`) while visually sharing one
    /// transform. The copy starts from this sprite's state at `time`.
    pub fn switch_texture(
        &mut self,
        time: f64,
        overlap: f64,
        texture_path: impl Into<String>,
    ) -> OsbSprite {
        let mut next = self.clone();
        next.texture_path = texture_path.into();
        next.initial_position = self.position_at(time);
        next.initial_scale = self.scale_at(time);
        next.initial_rotation = self.rotation_at(time);
        next.initial_opacity = self.opacity_at(time);
        next.initial_color = self.color_at(time);
        next.anchor_point = self.anchor_at(time);
        next.additive = self.additive_at(time);
        next.flip_h = self.flip_h_at(time);
        next.flip_v = self.flip_v_at(time);
        next.restrict_to(ActiveSpan::new(Some(time), None));
        self.restrict_to(ActiveSpan::new(None, Some(time + overlap.max(0.0))));
        next
    }

    /// Cuts the sprite to `spans` (resolved, ordered and disjoint): this sprite
    /// is clipped to the first span that keeps commands and a copy is returned
    /// for each later one (see [`clip_to`](Self::clip_to)). Returns `None` when
    /// no span keeps anything. The active spans are cleared.
    pub fn split_to(&mut self, spans: &[ActiveSpan]) -> Option<Vec<OsbSprite>> {
        self.active_spans.clear();
        let original = self.clone();
        let mut pieces = spans.iter().filter_map(|span| {
            let mut piece = original.clone();
            piece
                .clip_to(span.in_point, span.out_point)
                .then_some(piece)
        });
        *self = pieces.next()?;
        Some(pieces.collect())
    }

    /// Clips the sprite's commands to `[in_point, out_point]` the way
    /// [`switch_texture`](Self::switch_texture) cuts: commands crossing a point
    /// are split there and the state at the in point is held by instant commands
    /// for every animated kind. osu! draws a sprite only over its commands'
    /// timespan, so each closed point is pinned with an instant fade holding the
    /// opacity there (the usual storyboarding idiom), which keeps the sprite
    /// visible from the in point to the out point even without fade commands of
    /// its own. Returns `false` when nothing is left (the range is empty).
    pub fn clip_to(&mut self, in_point: Option<f64>, out_point: Option<f64>) -> bool {
        if in_point
            .zip(out_point)
            .is_some_and(|(start, end)| start > end)
        {
            return false;
        }
        if let Some(start) = in_point {
            let mut held: Vec<(CommandType, CommandValue)> = self
                .commands
                .iter()
                .filter(|(kind, commands)| **kind != CommandType::Fade && !commands.is_empty())
                .filter_map(|(kind, _)| {
                    crate::optimize::sprite_kind_value_at(&self.commands, *kind, start)
                        .map(|value| (*kind, value))
                })
                .collect();
            held.push((CommandType::Fade, CommandValue::Scalar(self.opacity_at(start))));
            self.clear_commands(None, None, Some(start), true);
            for (kind, value) in held {
                let starts_there = self
                    .commands
                    .get(&kind)
                    .is_some_and(|commands| commands.iter().any(|c| c.start_time <= start));
                if !starts_there {
                    self.commands.entry(kind).or_default().push(Command::new(
                        start,
                        start,
                        OsbEasing::None,
                        value,
                        value,
                    ));
                }
            }
        }
        if let Some(end) = out_point {
            self.clear_commands(None, Some(end), None, true);
            let fades_there = self
                .commands
                .get(&CommandType::Fade)
                .is_some_and(|commands| commands.iter().any(|c| c.end_time >= end));
            // A sprite with no commands left has no visible span to extend.
            if !fades_there && self.command_count() > 0 {
                // Hold the opacity at the out point so the sprite stays drawn to it.
                let opacity = self.opacity_at(end);
                self.commands
                    .entry(CommandType::Fade)
                    .or_default()
                    .push(Command::new(
                        end,
                        end,
                        OsbEasing::None,
                        CommandValue::Scalar(opacity),
                        CommandValue::Scalar(opacity),
                    ));
            }
        }
        for commands in self.commands.values_mut() {
            commands.sort_by(|a, b| a.start_time.total_cmp(&b.start_time));
        }
        self.command_count() > 0
    }

    /// Clears commands matching the optional kind filter and time range.
    ///
    /// With `clean_cut`, overlapping commands are split and trimmed at the cut
    /// boundaries; otherwise any overlapping command is removed entirely.
    pub fn clear_commands(
        &mut self,
        kinds: Option<&[CommandType]>,
        from_time: Option<f64>,
        to_time: Option<f64>,
        clean_cut: bool,
    ) -> bool {
        if from_time.zip(to_time).is_some_and(|(from, to)| from > to) {
            return false;
        }
        let clear_all = kinds.is_none();
        let before = self.command_count();
        clear_command_map(&mut self.commands, kinds, from_time, to_time, clean_cut);
        if clear_all {
            for loop_group in &mut self.loops {
                clear_command_map(
                    &mut loop_group.commands,
                    None,
                    from_time.map(|time| time - loop_group.start_time),
                    to_time.map(|time| time - loop_group.start_time),
                    clean_cut,
                );
            }
            for trigger in &mut self.triggers {
                clear_command_map(
                    &mut trigger.commands,
                    None,
                    from_time.map(|time| time - trigger.start_time),
                    to_time.map(|time| time - trigger.start_time),
                    clean_cut,
                );
            }
            if from_time.is_none() && to_time.is_none() {
                self.loops.clear();
                self.triggers.clear();
                self.active_group = None;
            } else {
                self.loops.retain(|loop_group| {
                    !loop_group
                        .commands
                        .values()
                        .all(|commands| commands.is_empty())
                });
                self.triggers.retain(|trigger| {
                    !trigger
                        .commands
                        .values()
                        .all(|commands| commands.is_empty())
                });
            }
        }
        self.command_count() != before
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

    /// The overall time span of the sprite's commands (`(start, end)`), or
    /// `(0.0, 0.0)` when it has no commands.
    pub fn time_span(&self) -> (f64, f64) {
        self.command_time_span().unwrap_or((0.0, 0.0))
    }
}

fn clear_command_map(
    map: &mut HashMap<CommandType, Vec<Command>>,
    kinds: Option<&[CommandType]>,
    from_time: Option<f64>,
    to_time: Option<f64>,
    clean_cut: bool,
) -> bool {
    let mut changed = false;
    let selected: Vec<CommandType> = match kinds {
        Some(kinds) => kinds.to_vec(),
        None => map.keys().copied().collect(),
    };
    for kind in selected {
        let Some(commands) = map.get_mut(&kind) else {
            continue;
        };
        if from_time.is_none() && to_time.is_none() {
            if !commands.is_empty() {
                commands.clear();
                changed = true;
            }
            continue;
        }
        let lower = from_time.unwrap_or(f64::NEG_INFINITY);
        let upper = to_time.unwrap_or(f64::INFINITY);
        let mut retained = Vec::with_capacity(commands.len());
        for command in commands.drain(..) {
            let start = command.start_time;
            let end = command.end_time;
            let overlaps = start < upper && end > lower;
            if !overlaps {
                retained.push(command);
                continue;
            }
            changed = true;
            if !clean_cut {
                continue;
            }
            if start < lower {
                let mut left = command;
                let value_at_cut = left.value_at(lower);
                left.end_time = lower;
                left.end_value = value_at_cut;
                retained.push(left);
            }
            if end > upper {
                let mut right = command;
                right.start_time = upper;
                right.start_value = command.value_at(upper);
                retained.push(right);
            }
        }
        *commands = retained;
    }
    changed
}

impl Loop {
    /// One iteration's length: the latest end time among the loop's commands.
    pub fn iteration_span(&self) -> f64 {
        self.commands
            .values()
            .flatten()
            .map(|command| command.end_time)
            .fold(0.0f64, f64::max)
    }

    /// The loop's nested command timelines, keyed by command type.
    pub fn commands(&self) -> &HashMap<CommandType, Vec<Command>> {
        &self.commands
    }

    /// Mutable access to the loop's nested command timelines.
    pub fn commands_mut(&mut self) -> &mut HashMap<CommandType, Vec<Command>> {
        &mut self.commands
    }

    pub fn move_(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) -> &mut Self {
        self.commands
            .entry(CommandType::Move)
            .or_default()
            .push(Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Vector2(start),
                CommandValue::Vector2(end),
            ));
        self
    }

    pub fn fade(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.commands
            .entry(CommandType::Fade)
            .or_default()
            .push(Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ));
        self
    }

    pub fn rotate(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.commands
            .entry(CommandType::Rotate)
            .or_default()
            .push(Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ));
        self
    }

    pub fn scale(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.commands
            .entry(CommandType::Scale)
            .or_default()
            .push(Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ));
        self
    }

    /// `Anchor(startTime, endTime, start, end, easing)` inside a loop group.
    pub fn anchor(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) -> &mut Self {
        self.commands
            .entry(CommandType::Anchor)
            .or_default()
            .push(Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Vector2(start),
                CommandValue::Vector2(end),
            ));
        self
    }
}

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
enum SampleTier {
    Before,
    Ended,
    Active,
}

#[derive(Debug, Clone, Copy)]
struct SampleCandidate {
    kind: CommandType,
    value: CommandValue,
    start_time: f64,
    end_time: f64,
    tier: SampleTier,
    /// Earlier kinds in the lookup list win ties (e.g. `Color` over `ColorHsb`).
    priority: usize,
}

/// Evaluates one command against a local sample time. `offset` maps local
/// command times to absolute storyboard time.
fn candidate_at(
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
fn select_candidate(candidates: &[SampleCandidate]) -> Option<SampleCandidate> {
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

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn switch_texture_hard_cuts_commands() {
        let mut sprite = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
        sprite.fade(0.0, 1000.0, 0.0, 1.0, OsbEasing::None);
        sprite.move_x(1500.0, 2000.0, 0.0, 100.0, OsbEasing::None);
        let mut next = sprite.switch_texture(500.0, 0.0, "sb/b.png");
        assert_eq!(
            sprite.active_spans,
            vec![ActiveSpan::new(None, Some(500.0))]
        );
        assert_eq!(next.active_spans, vec![ActiveSpan::new(Some(500.0), None)]);
        // Output applies the spans.
        for piece in [&mut sprite, &mut next] {
            let spans = crate::storyboarding::spans::resolve(&piece.active_spans);
            assert!(piece.split_to(&spans).is_some_and(|rest| rest.is_empty()));
        }
        let ends = |sprite: &OsbSprite| {
            sprite
                .commands()
                .values()
                .flatten()
                .map(|command| (command.start_time, command.end_time))
                .collect::<Vec<_>>()
        };
        assert!(
            ends(&sprite).iter().all(|&(_, end)| end <= 500.0),
            "{:?}",
            ends(&sprite)
        );
        assert!(
            ends(&next).iter().all(|&(start, _)| start >= 500.0),
            "{:?}",
            ends(&next)
        );
        assert_eq!(next.texture_path, "sb/b.png");
        assert!((next.opacity_at(500.0) - 0.5).abs() < 1e-9);
        assert!((sprite.opacity_at(500.0) - 0.5).abs() < 1e-9);
    }

    fn fades(sprite: &OsbSprite) -> Vec<(f64, f64, f64, f64)> {
        sprite
            .commands()
            .get(&CommandType::Fade)
            .map(|commands| {
                commands
                    .iter()
                    .map(|c| {
                        (
                            c.start_time,
                            c.end_time,
                            c.start_value.as_scalar(),
                            c.end_value.as_scalar(),
                        )
                    })
                    .collect()
            })
            .unwrap_or_default()
    }

    #[test]
    fn clip_pins_both_edges_with_fades_holding_the_opacity() {
        // No fade of its own: the span edges are pinned with the initial opacity.
        let mut sprite = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
        sprite.move_x(0.0, 2000.0, 0.0, 200.0, OsbEasing::None);
        assert!(sprite.clip_to(Some(500.0), Some(1500.0)));
        assert_eq!(
            fades(&sprite),
            vec![(500.0, 500.0, 1.0, 1.0), (1500.0, 1500.0, 1.0, 1.0)]
        );

        // A fade crossing the in point is split there; the out point, after the
        // last fade, holds the opacity the fade left.
        let mut sprite = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
        sprite.fade(0.0, 1000.0, 0.0, 1.0, OsbEasing::None);
        sprite.move_x(0.0, 2000.0, 0.0, 200.0, OsbEasing::None);
        assert!(sprite.clip_to(Some(500.0), Some(1500.0)));
        let pinned = fades(&sprite);
        assert_eq!(pinned.first().map(|f| (f.0, f.2)), Some((500.0, 0.5)));
        assert_eq!(pinned.last(), Some(&(1500.0, 1500.0, 1.0, 1.0)));
        let first = sprite.commands().values().flatten().map(|c| c.start_time);
        assert_eq!(first.fold(f64::INFINITY, f64::min), 500.0);
    }

    #[test]
    fn clip_makes_a_command_less_sprite_visible_over_its_span() {
        let mut sprite = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
        sprite.initial_opacity = 0.75;
        assert!(sprite.clip_to(Some(100.0), Some(900.0)));
        assert_eq!(
            fades(&sprite),
            vec![(100.0, 100.0, 0.75, 0.75), (900.0, 900.0, 0.75, 0.75)]
        );
        // An open in point leaves a command-less sprite undrawn.
        let mut open = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
        assert!(!open.clip_to(None, Some(900.0)));
    }

    #[test]
    fn samples_move_and_fade() {
        let mut sprite = OsbSprite::new("sb/bar.png", OsbOrigin::Centre);
        sprite.move_(
            0.0,
            100.0,
            Vec2::new(0.0, 0.0),
            Vec2::new(100.0, 0.0),
            OsbEasing::None,
        );
        sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
        assert_eq!(sprite.position_at(0.0), Vec2::new(0.0, 0.0));
        assert!((sprite.position_at(50.0).x - 50.0).abs() < 1e-4);
        assert!((sprite.opacity_at(50.0) - 0.5).abs() < 1e-4);
        assert_eq!(sprite.opacity_at(500.0), 1.0);
    }

    #[test]
    fn loop_repeats_local_time() {
        let mut sprite = OsbSprite::new("sb/bar.png", OsbOrigin::Centre);
        {
            let loop_group = sprite.loop_(0.0, 200.0, 0, OsbLoopType::LoopForever);
            loop_group.move_(
                0.0,
                100.0,
                Vec2::new(0.0, 0.0),
                Vec2::new(10.0, 0.0),
                OsbEasing::None,
            );
        }
        assert!((sprite.position_at(50.0).x - 5.0).abs() < 1e-4);
        assert!((sprite.position_at(150.0).x - 5.0).abs() < 1e-4);
    }

    #[test]
    fn samples_an_animated_anchor() {
        let mut sprite = OsbSprite::new("sb/bar.png", OsbOrigin::Centre);
        // The initial anchor offset applies until the first command starts.
        sprite.set_anchor(Vec2::new(1.0, 2.0));
        assert_eq!(sprite.anchor_at(0.0), Vec2::new(1.0, 2.0));
        sprite.anchor(
            0.0,
            100.0,
            Vec2::new(0.0, 0.0),
            Vec2::new(10.0, 20.0),
            OsbEasing::None,
        );
        assert_eq!(sprite.anchor_at(0.0), Vec2::new(0.0, 0.0));
        assert!((sprite.anchor_at(50.0).x - 5.0).abs() < 1e-4);
        assert!((sprite.anchor_at(50.0).y - 10.0).abs() < 1e-4);
        assert_eq!(sprite.anchor_at(500.0), Vec2::new(10.0, 20.0));
    }

    #[test]
    fn loop_animates_the_anchor() {
        let mut sprite = OsbSprite::new("sb/bar.png", OsbOrigin::Centre);
        {
            let loop_group = sprite.loop_(0.0, 200.0, 0, OsbLoopType::LoopForever);
            loop_group.anchor(
                0.0,
                100.0,
                Vec2::new(0.0, 0.0),
                Vec2::new(10.0, 0.0),
                OsbEasing::None,
            );
        }
        assert!((sprite.anchor_at(50.0).x - 5.0).abs() < 1e-4);
        assert!((sprite.anchor_at(150.0).x - 5.0).abs() < 1e-4);
    }
}
