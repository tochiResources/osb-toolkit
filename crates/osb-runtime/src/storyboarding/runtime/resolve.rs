#[allow(unused_imports)]
use super::*;

// resolve
impl Storyboard {
    // -- group transform resolution ----------------------------------------

    pub(super) fn group_chain(&self, layer_id: usize) -> Vec<usize> {
        let mut chain = Vec::new();
        let mut current = Some(layer_id);
        while let Some(id) = current {
            if self.layers[id].transform().is_some() {
                chain.push(id);
            }
            current = self.layers[id].parent();
        }
        chain.reverse();
        chain
    }

    /// Samples a group's own transform at `time`.
    pub fn group_state(&self, handle: LayerHandle, time: f64) -> Option<ResolvedSpriteState> {
        self.layers
            .get(handle.0)?
            .transform()
            .map(|transform| ResolvedSpriteState::from_sprite(transform, time))
    }

    /// Samples a sprite's effective transform at `time`, incorporating every
    /// ancestor group's vector transform, opacity and tint.
    pub fn sprite_state(&self, handle: SpriteHandle, time: f64) -> ResolvedSpriteState {
        let mut world = VectorTransform2d::identity();
        let mut group_opacity = 1.0;
        let mut group_color = Color4::WHITE;
        let mut group_additive = false;
        let mut group_flip_h = false;
        let mut group_flip_v = false;
        for id in self.group_chain(handle.layer) {
            if let Some(transform) = self.layers[id].transform() {
                let state = ResolvedSpriteState::from_sprite(transform, time);
                world = world.compose(state.local_transform());
                group_opacity *= state.opacity;
                group_color = multiply_color(group_color, state.color);
                group_additive |= state.additive;
                group_flip_h ^= state.flip_h;
                group_flip_v ^= state.flip_v;
            }
        }
        let sprite = self.sprite(handle);
        let local = ResolvedSpriteState::from_sprite(sprite, time);
        let local_transform = VectorTransform2d::translation(local.position)
            .compose(VectorTransform2d::rotation(local.rotation))
            .compose(VectorTransform2d::scaling(local.scale));
        let composed = world.compose(local_transform);
        let (rotation, scale) = composed.decompose();
        ResolvedSpriteState {
            position: composed.translation,
            scale,
            rotation,
            opacity: (group_opacity * local.opacity).clamp(0.0, 1.0),
            color: multiply_color(group_color, local.color),
            anchor: world.apply_vector(local.anchor),
            additive: local.additive || group_additive,
            flip_h: local.flip_h ^ group_flip_h,
            flip_v: local.flip_v ^ group_flip_v,
        }
    }

    /// Whether any ancestor group of this sprite has a non-identity transform.
    pub fn sprite_has_active_group_transform(&self, handle: SpriteHandle) -> bool {
        self.group_chain(handle.layer).iter().any(|&id| {
            self.layers[id]
                .transform()
                .is_some_and(|transform| !is_identity_transform(transform))
        })
    }

    /// Whether any group on the storyboard has a non-identity transform.
    pub fn has_active_group_transforms(&self) -> bool {
        self.layers.iter().any(|layer| {
            layer
                .transform()
                .is_some_and(|transform| !is_identity_transform(transform))
        })
    }

    /// Returns a sprite with all ancestor group transforms baked into its
    /// initial state and command timelines. Sprites outside transformed groups
    /// are returned unchanged so existing exact command exports are preserved.
    pub fn resolve_sprite(&self, handle: SpriteHandle) -> OsbSprite {
        let source = self.sprite(handle);
        let chain = self.group_chain(handle.layer);
        if !self.sprite_has_active_group_transform(handle) {
            return source.clone();
        }

        let mut times = Vec::new();
        times.push(0.0);
        collect_sprite_times(source, &mut times);
        for &id in &chain {
            if let Some(transform) = self.layers[id].transform() {
                collect_sprite_times(transform, &mut times);
            }
        }
        times.sort_by(|a, b| a.total_cmp(b));
        times.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);
        let start = times.iter().copied().fold(0.0_f64, f64::min);
        let end = times.iter().copied().fold(0.0_f64, f64::max);
        if end > start {
            let mut cursor = start + 16.0;
            while cursor < end {
                times.push(cursor);
                cursor += 16.0;
            }
            times.push(end);
        } else if times.is_empty() {
            times.push(0.0);
        }
        times.sort_by(|a, b| a.total_cmp(b));
        times.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);

        let states: Vec<(f64, ResolvedSpriteState)> = times
            .iter()
            .map(|&time| (time, self.sprite_state(handle, time)))
            .collect();
        let first = states
            .first()
            .map(|(_, state)| *state)
            .unwrap_or_else(|| self.sprite_state(handle, 0.0));

        let mut baked = source.clone();
        baked.clear_commands(None, None, None, true);
        baked.initial_position = first.position;
        baked.initial_scale = first.scale;
        baked.initial_rotation = first.rotation;
        baked.initial_opacity = first.opacity;
        baked.initial_color = first.color;
        baked.anchor_point = first.anchor;
        baked.additive = first.additive;
        baked.flip_h = first.flip_h;
        baked.flip_v = first.flip_v;

        for pair in states.windows(2) {
            let (t0, a) = pair[0];
            let (t1, b) = pair[1];
            if t1 <= t0 {
                continue;
            }
            let push = |sprite: &mut OsbSprite,
                        kind: CommandType,
                        start: CommandValue,
                        end: CommandValue| {
                let mut command = Command::new(t0, t1, OsbEasing::None, start, end);
                command.cubic_bezier = None;
                sprite.push_command(kind, command);
            };
            if !close_vec(a.position, b.position) {
                push(
                    &mut baked,
                    CommandType::Move,
                    CommandValue::Vector2(a.position),
                    CommandValue::Vector2(b.position),
                );
            }
            if !close_vec(a.scale, b.scale) {
                push(
                    &mut baked,
                    CommandType::ScaleVec,
                    CommandValue::Vector2(a.scale),
                    CommandValue::Vector2(b.scale),
                );
            }
            if !close(a.rotation, b.rotation) {
                push(
                    &mut baked,
                    CommandType::Rotate,
                    CommandValue::Scalar(a.rotation),
                    CommandValue::Scalar(b.rotation),
                );
            }
            if !close(a.opacity, b.opacity) {
                push(
                    &mut baked,
                    CommandType::Fade,
                    CommandValue::Scalar(a.opacity),
                    CommandValue::Scalar(b.opacity),
                );
            }
            if !close(a.color.r, b.color.r)
                || !close(a.color.g, b.color.g)
                || !close(a.color.b, b.color.b)
                || !close(a.color.a, b.color.a)
            {
                push(
                    &mut baked,
                    CommandType::Color,
                    CommandValue::Color(a.color),
                    CommandValue::Color(b.color),
                );
            }
            if a.additive != b.additive {
                push(
                    &mut baked,
                    CommandType::Parameter,
                    CommandValue::Parameter(ParameterTypeValue::Additive(if a.additive {
                        1.0
                    } else {
                        0.0
                    })),
                    CommandValue::Parameter(ParameterTypeValue::Additive(if b.additive {
                        1.0
                    } else {
                        0.0
                    })),
                );
            }
            if a.flip_h != b.flip_h {
                push(
                    &mut baked,
                    CommandType::Parameter,
                    CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(if a.flip_h {
                        1.0
                    } else {
                        0.0
                    })),
                    CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(if b.flip_h {
                        1.0
                    } else {
                        0.0
                    })),
                );
            }
            if a.flip_v != b.flip_v {
                push(
                    &mut baked,
                    CommandType::Parameter,
                    CommandValue::Parameter(ParameterTypeValue::FlipVertical(if a.flip_v {
                        1.0
                    } else {
                        0.0
                    })),
                    CommandValue::Parameter(ParameterTypeValue::FlipVertical(if b.flip_v {
                        1.0
                    } else {
                        0.0
                    })),
                );
            }
        }
        baked
    }
}
