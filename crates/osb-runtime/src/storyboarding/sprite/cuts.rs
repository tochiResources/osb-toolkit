#[allow(unused_imports)]
use super::*;

// cuts
impl OsbSprite {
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
        // Loops are deterministic motion: flatten them into absolute top-level
        // commands first so cutting at the in/out points clips their motion
        // instead of mangling the loop group's relative times and count.
        self.flatten_loops_for_clip();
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
            held.push((
                CommandType::Fade,
                CommandValue::Scalar(self.opacity_at(start)),
            ));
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
        let before = self.command_count();
        // A time-range cut on looped motion first expands the loops into
        // absolute commands so the cut applies to the real motion instead of
        // mangling relative loop command times.
        if from_time.is_some() || to_time.is_some() {
            self.flatten_loops_for_clip();
        }
        clear_command_map(&mut self.commands, kinds, from_time, to_time, clean_cut);
        for loop_group in &mut self.loops {
            clear_command_map(
                &mut loop_group.commands,
                kinds,
                from_time.map(|time| time - loop_group.start_time),
                to_time.map(|time| time - loop_group.start_time),
                clean_cut,
            );
        }
        for trigger in &mut self.triggers {
            // Trigger-group commands use absolute storyboard times.
            clear_command_map(&mut trigger.commands, kinds, from_time, to_time, clean_cut);
        }
        if from_time.is_none() && to_time.is_none() && kinds.is_none() {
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
        self.command_count() != before
    }

    /// Expands loop groups into repeated absolute-time commands so a clip cut
    /// can slice their motion accurately.
    fn flatten_loops_for_clip(&mut self) {
        let loops = std::mem::take(&mut self.loops);
        for group in loops {
            let span = group.iteration_span();
            if group.count <= 0 || !span.is_finite() || span <= 0.0 {
                self.loops.push(group);
                continue;
            }
            for iteration in 0..group.count {
                let offset = group.start_time + span * iteration as f64;
                for (kind, commands) in group.commands() {
                    for command in commands {
                        let mut shifted = *command;
                        shifted.start_time += offset;
                        shifted.end_time += offset;
                        self.commands.entry(*kind).or_default().push(shifted);
                    }
                }
            }
        }
        for commands in self.commands.values_mut() {
            commands.sort_by(|a, b| a.start_time.total_cmp(&b.start_time));
        }
    }
}

pub(super) fn clear_command_map(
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
        let step = crate::storyboarding::DEFAULT_EASING_STEP;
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
                retained.extend(crate::storyboarding::slice_command(
                    &command,
                    command.start_time,
                    lower,
                    step,
                ));
            }
            if end > upper {
                retained.extend(crate::storyboarding::slice_command(
                    &command,
                    upper,
                    command.end_time,
                    step,
                ));
            }
        }
        *commands = retained;
    }
    changed
}

impl OsbSprite {
    /// Splits this sprite at each DOF/LOD texture swap using
    /// [`switch_texture`](Self::switch_texture): the first piece keeps this
    /// sprite's texture to the first swap time, each later piece carries the
    /// swapped texture from that time on with the shared transform state.
    pub fn split_texture_swaps(
        mut self,
        swaps: &[crate::storyboarding::TextureSwap],
    ) -> Vec<OsbSprite> {
        self.texture_swaps.clear();
        if swaps.is_empty() {
            return vec![self];
        }
        let mut pending: Vec<&crate::storyboarding::TextureSwap> = swaps.iter().collect();
        pending.sort_by(|a, b| a.time.total_cmp(&b.time));
        let mut pieces = Vec::with_capacity(pending.len() + 1);
        let mut current = self;
        for swap in pending {
            if swap.texture_path.is_empty() || swap.texture_path == current.texture_path {
                continue;
            }
            let next = current.switch_texture(swap.time, 0.0, swap.texture_path.clone());
            pieces.push(current);
            current = next;
        }
        pieces.push(current);
        let mut expanded = Vec::new();
        for mut piece in pieces {
            let activity = crate::storyboarding::Activity::of(&piece.active_spans);
            piece.active_spans.clear();
            match activity.spans() {
                None => expanded.push(piece),
                Some(spans) => {
                    for span in spans {
                        let mut part = piece.clone();
                        if part.clip_to(span.in_point, span.out_point) {
                            expanded.push(part);
                        }
                    }
                }
            }
        }
        expanded
    }
}

impl OsbSprite {
    /// Multiplies this sprite's initial opacity and every fade command by
    /// `factor` (used when a DOF/LOD fallback carries an opacity multiplier).
    pub fn multiply_opacity(&mut self, factor: f64) {
        if !factor.is_finite() || (factor - 1.0).abs() <= f64::EPSILON {
            return;
        }
        self.initial_opacity *= factor;
        // Scale fade timelines only (top-level, loops and triggers).
        for map in std::iter::once(&mut self.commands)
            .chain(self.loops.iter_mut().map(|group| group.commands_mut()))
            .chain(
                self.triggers
                    .iter_mut()
                    .map(|trigger| trigger.commands_mut()),
            )
        {
            if let Some(fades) = map.get_mut(&CommandType::Fade) {
                for command in fades {
                    command.start_value =
                        CommandValue::Scalar(command.start_value.as_scalar() * factor);
                    command.end_value =
                        CommandValue::Scalar(command.end_value.as_scalar() * factor);
                }
            }
        }
    }
}
