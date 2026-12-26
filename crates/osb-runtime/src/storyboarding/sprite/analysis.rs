#[allow(unused_imports)]
use super::*;

// analysis
impl OsbSprite {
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
    pub(super) fn command_maps(&self) -> impl Iterator<Item = &HashMap<CommandType, Vec<Command>>> {
        std::iter::once(&self.commands)
            .chain(self.loops.iter().map(Loop::commands))
            .chain(self.triggers.iter().map(Trigger::commands))
    }

    /// Whether any command timeline (top level, loops or triggers) has `kind`.
    pub(super) fn has_any_command_kind(&self, kind: CommandType) -> bool {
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
    pub(super) fn commands_of(&self, kind: CommandType) -> impl Iterator<Item = &Command> {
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

    /// The overall time span of the sprite's commands (`(start, end)`), or
    /// `(0.0, 0.0)` when it has no commands.
    pub fn time_span(&self) -> (f64, f64) {
        self.command_time_span().unwrap_or((0.0, 0.0))
    }

    /// The time window during which osu! draws the sprite, matching
    /// `StoryboardSprite.StartTime` and `EndTimeForDisplay`:
    ///
    /// - The start is the first alpha (`F`) command's start when that command
    ///   starts at zero; otherwise it is the earliest transform (top-level or
    ///   loop) time.
    /// - The end is the latest top-level command end or the end of the last
    ///   loop iteration (`loop start + command span * iterations`).
    ///
    /// Triggers are excluded (they fire from hit objects, not as part of the
    /// sprite's own lifetime). Returns `None` for command-less sprites, which
    /// callers may keep drawing unconditionally.
    pub fn lifetime_span(&self) -> Option<(f64, f64)> {
        fn bounds(commands: &HashMap<CommandType, Vec<Command>>) -> Option<(f64, f64)> {
            let mut start = f64::INFINITY;
            let mut end = f64::NEG_INFINITY;
            for command in commands.values().flatten() {
                if command.start_time.is_finite() {
                    start = start.min(command.start_time);
                }
                if command.end_time.is_finite() {
                    end = end.max(command.end_time.max(command.start_time));
                }
            }
            (start.is_finite() && end.is_finite()).then_some((start, end))
        }

        let mut alpha_start: Option<(f64, bool)> = None;
        let mut consider_alpha = |time: f64, zero: bool| {
            if time.is_finite() && alpha_start.is_none_or(|(current, _)| time < current) {
                alpha_start = Some((time, zero));
            }
        };
        if let Some(commands) = self.commands.get(&CommandType::Fade) {
            if let Some(command) = commands
                .iter()
                .filter(|command| command.start_time.is_finite())
                .min_by(|a, b| a.start_time.total_cmp(&b.start_time))
            {
                consider_alpha(command.start_time, command.start_value.as_scalar() == 0.0);
            }
        }
        for group in &self.loops {
            if let Some(commands) = group.commands.get(&CommandType::Fade) {
                if let Some(command) = commands
                    .iter()
                    .filter(|command| command.start_time.is_finite())
                    .min_by(|a, b| a.start_time.total_cmp(&b.start_time))
                {
                    consider_alpha(
                        group.start_time + command.start_time,
                        command.start_value.as_scalar() == 0.0,
                    );
                }
            }
        }

        let mut earliest_transform = f64::INFINITY;
        for commands in self.commands.values() {
            for command in commands {
                if command.start_time.is_finite() {
                    earliest_transform = earliest_transform.min(command.start_time);
                }
            }
        }
        for group in &self.loops {
            if let Some((first, _)) = bounds(&group.commands) {
                earliest_transform = earliest_transform.min(group.start_time + first);
            }
        }
        let start = match alpha_start {
            Some((time, true)) => time,
            _ => earliest_transform,
        };

        let mut end = f64::NEG_INFINITY;
        for commands in self.commands.values() {
            for command in commands {
                if command.end_time.is_finite() {
                    end = end.max(command.end_time.max(command.start_time));
                }
            }
        }
        for group in &self.loops {
            let Some((first, last)) = bounds(&group.commands) else {
                continue;
            };
            let duration = (last - first).max(0.0);
            let iterations = group.count.max(1) as f64;
            end = end.max(group.start_time + first + duration * iterations);
        }

        (start.is_finite() && end.is_finite()).then_some((start, end))
    }

    /// Whether the sprite is within its drawing lifetime at `time`.
    /// Command-less sprites are treated as alive at every time.
    pub fn is_alive_at(&self, time: f64) -> bool {
        self.lifetime_span()
            .is_none_or(|(start, end)| time >= start && time <= end)
    }
}
