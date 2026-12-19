use std::collections::HashMap;

use crate::animations::OsbEasing;
use crate::context::Context;
use crate::error::RuntimeError;
use crate::math::{Color4, Vec2};

use super::command::{Command, CommandType, CommandValue, ParameterTypeValue};
use super::group::{is_identity_transform, multiply_color, ResolvedSpriteState, VectorTransform2d};
use super::layer::{Entry, Layer, OsbSample};
use super::spans::Activity;
use super::sprite::OsbSprite;
use super::types::{
    LayerHandle, OsbLayer, OsbLoopType, OsbOrigin, ParameterType, SampleHandle, SpriteHandle,
};

/// A layer identifier accepted by [`Storyboard::layer`]: an [`OsbLayer`] or a name.
pub trait LayerKey {
    fn layer_name(&self) -> String;
}

impl LayerKey for OsbLayer {
    fn layer_name(&self) -> String {
        self.name().to_string()
    }
}

impl LayerKey for &str {
    fn layer_name(&self) -> String {
        (*self).to_string()
    }
}

impl LayerKey for String {
    fn layer_name(&self) -> String {
        self.clone()
    }
}

impl LayerKey for &String {
    fn layer_name(&self) -> String {
        (*self).clone()
    }
}

/// One item to write when exporting a storyboard, in draw order.
pub enum ExportItem<'a> {
    /// A sprite on an osu! layer.
    Sprite {
        layer: OsbLayer,
        sprite: &'a OsbSprite,
    },
    /// A sound sample on an osu! layer.
    Sample {
        layer: OsbLayer,
        sample: &'a OsbSample,
    },
}

/// One resolved export unit (a sprite with group transforms baked in, or a
/// sample) in draw order.
pub enum ExportItemOwned {
    /// A resolved sprite on an osu! layer.
    Sprite {
        layer: OsbLayer,
        sprite: Box<OsbSprite>,
    },
    /// A sound sample on an osu! layer.
    Sample { layer: OsbLayer, sample: OsbSample },
}

/// The mutable storyboard an effect builds: a tree of layers/groups and their
/// sprites/samples.
#[derive(Debug, Clone)]
pub struct Storyboard {
    layers: Vec<Layer>,
    roots: Vec<usize>,
    layer_index: HashMap<String, usize>,
}

impl Storyboard {
    pub fn new() -> Self {
        let mut layers = Vec::new();
        let mut roots = Vec::new();
        let mut layer_index = HashMap::new();
        // The five standard layers exist up front so they keep their z-order even
        // when a script only ever retrieves one of them.
        for layer in OsbLayer::all() {
            let id = layers.len();
            let name = layer.name().to_string();
            layers.push(Layer::named(name.clone(), layer));
            layer_index.insert(name, id);
            roots.push(id);
        }
        Storyboard {
            layers,
            roots,
            layer_index,
        }
    }

    /// Returns a layer by [`OsbLayer`] or by name,
    /// creating a named layer on first use.
    pub fn layer<L: LayerKey>(&mut self, key: L) -> &mut Layer {
        let index = self.ensure_layer(key);
        &mut self.layers[index]
    }

    /// Creates a new named layer and assigns it to an osu! layer.
    ///
    /// When `osb_layer` is omitted, standard layer names keep their matching
    /// layer and custom names default to [`OsbLayer::Foreground`]. Creating a
    /// layer with a name that already exists (including a standard layer or a
    /// previously created custom layer) fails with
    /// [`RuntimeError::LayerAlreadyExists`].
    pub fn create_layer(
        &mut self,
        name: impl Into<String>,
        osb_layer: impl Into<Option<OsbLayer>>,
    ) -> Result<LayerHandle, RuntimeError> {
        let name = name.into();
        if self.layer_index.contains_key(&name) {
            return Err(RuntimeError::LayerAlreadyExists(name));
        }
        let osb_layer = osb_layer
            .into()
            .or_else(|| OsbLayer::from_name(&name))
            .unwrap_or(OsbLayer::Foreground);
        let index = self.insert_layer(name, osb_layer);
        Ok(LayerHandle(index))
    }

    /// Moves every top-level layer's sprites and samples from `other` into the
    /// matching named layers of this storyboard (created on first use), in
    /// their original draw order. Used to replay imported `.osb` files.
    pub fn merge_from(&mut self, mut other: Storyboard) {
        for id in other.roots.clone() {
            let source = &mut other.layers[id];
            let name = source.identifier().to_string();
            let osb_layer = source.osb_layer();
            let sprites = source.take_sprites();
            let samples = source.samples().to_vec();
            let target = self.ensure_layer_with(name, osb_layer);
            let layer = &mut self.layers[target];
            for sprite in sprites {
                layer.add_sprite(sprite);
            }
            for sample in samples {
                let added = layer.create_sample(sample.path, sample.time, sample.volume);
                added.exclude = sample.exclude;
            }
        }
    }

    /// Resolves a layer to its index, creating a named layer on first use.
    pub fn ensure_layer<L: LayerKey>(&mut self, key: L) -> usize {
        self.ensure_layer_with(key, None)
    }

    /// Resolves a layer to its index, creating a named layer on first use.
    ///
    /// When the layer does not exist yet, `osb_layer` assigns its osu! layer;
    /// when omitted, standard names keep their matching layer and custom names
    /// default to [`OsbLayer::Foreground`]. Existing layers keep their current
    /// assignment.
    pub fn ensure_layer_with<L: LayerKey>(
        &mut self,
        key: L,
        osb_layer: impl Into<Option<OsbLayer>>,
    ) -> usize {
        let name = key.layer_name();
        if let Some(&index) = self.layer_index.get(&name) {
            return index;
        }
        let osb_layer = osb_layer
            .into()
            .or_else(|| OsbLayer::from_name(&name))
            .unwrap_or(OsbLayer::Foreground);
        self.insert_layer(name, osb_layer)
    }

    fn insert_layer(&mut self, name: String, osb_layer: OsbLayer) -> usize {
        let index = self.layers.len();
        self.layers.push(Layer::named(name.clone(), osb_layer));
        self.layer_index.insert(name, index);
        self.roots.push(index);
        index
    }

    /// Returns a non-borrowing [`LayerHandle`] for a layer held in a variable.
    pub fn layer_handle<L: LayerKey>(&mut self, key: L) -> LayerHandle {
        LayerHandle(self.ensure_layer(key))
    }

    /// Returns a non-borrowing [`LayerHandle`] for a layer, assigning an
    /// [`OsbLayer`] when the named layer is created on first use.
    pub fn layer_handle_with<L: LayerKey>(
        &mut self,
        key: L,
        osb_layer: impl Into<Option<OsbLayer>>,
    ) -> LayerHandle {
        LayerHandle(self.ensure_layer_with(key, osb_layer))
    }

    // -- group API ----------------------------------------------------------

    /// Creates an anonymous group nested in `parent` (`CreateGroup`).
    pub fn create_group(&mut self, parent: LayerHandle) -> LayerHandle {
        let parent_id = parent.0;
        let osb_layer = self.layers[parent_id].osb_layer();
        let id = self.layers.len();
        self.layers.push(Layer::group_child(parent_id, osb_layer));
        self.layers[parent_id].push_child(id);
        LayerHandle(id)
    }

    /// Borrows a group by handle.
    pub fn group(&self, handle: LayerHandle) -> &Layer {
        &self.layers[handle.0]
    }

    /// Mutably borrows a group by handle.
    pub fn group_mut(&mut self, handle: LayerHandle) -> &mut Layer {
        &mut self.layers[handle.0]
    }

    /// Moves a group to a different osu! layer (`ChangePosition`).
    pub fn change_position(&mut self, handle: LayerHandle, osb_layer: OsbLayer) {
        self.layers[handle.0].set_osb_layer(osb_layer);
    }

    /// Moves a group last among its siblings so it draws on top (`MoveToTop`).
    pub fn move_to_top(&mut self, handle: LayerHandle) {
        self.reorder(handle.0, true);
    }

    /// Moves a group first among its siblings so it draws below (`MoveToBottom`).
    pub fn move_to_bottom(&mut self, handle: LayerHandle) {
        self.reorder(handle.0, false);
    }

    fn reorder(&mut self, id: usize, top: bool) {
        let parent = self.layers[id].parent();
        let list = match parent {
            Some(parent) => self.layers[parent].children_mut(),
            None => &mut self.roots,
        };
        if let Some(position) = list.iter().position(|&entry| entry == id) {
            let item = list.remove(position);
            if top {
                list.push(item);
            } else {
                list.insert(0, item);
            }
        }
    }

    /// Removes a group (and its contents) from the storyboard (`Discard`),
    /// returning the number of remaining top-level layers.
    pub fn discard(&mut self, handle: LayerHandle) -> usize {
        let id = handle.0;
        let parent = self.layers[id].parent();
        let list = match parent {
            Some(parent) => self.layers[parent].children_mut(),
            None => &mut self.roots,
        };
        if let Some(position) = list.iter().position(|&entry| entry == id) {
            list.remove(position);
        }
        self.layer_index.retain(|_, &mut value| value != id);
        self.layers[id] = Layer::default();
        self.roots.len()
    }

    /// Removes a sprite from output (`DiscardSprite`), returning whether it existed.
    pub fn discard_sprite(&mut self, handle: SpriteHandle) -> bool {
        self.layers[handle.layer].discard_sprite(handle.sprite)
    }

    /// Flushes zero-duration sprites from a group (`Flush`), returning the count.
    pub fn flush(&mut self, handle: LayerHandle) -> usize {
        self.layers[handle.0].flush()
    }

    // -- group transform resolution ----------------------------------------

    fn group_chain(&self, layer_id: usize) -> Vec<usize> {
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

    /// Returns a sprite with all ancestor group transforms baked into its
    /// initial state and command timelines. Sprites outside transformed groups
    /// are returned unchanged so existing exact command exports are preserved.
    pub fn resolve_sprite(&self, handle: SpriteHandle) -> OsbSprite {
        let source = self.sprite(handle);
        let chain = self.group_chain(handle.layer);
        let active = chain.iter().any(|&id| {
            self.layers[id]
                .transform()
                .is_some_and(|transform| !is_identity_transform(transform))
        });
        if !active {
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

    // -- creation forwarders ------------------------------------------------

    /// Creates a sprite on `target` and returns a non-borrowing handle.
    pub fn create_sprite<T: SpriteTarget>(
        &mut self,
        target: T,
        texture_path: impl Into<String>,
        origin: OsbOrigin,
    ) -> SpriteHandle {
        let layer = target.resolve(self);
        let sprite = self.layers[layer].len();
        self.layers[layer].create_sprite(texture_path, origin);
        SpriteHandle { layer, sprite }
    }

    /// Creates a positioned sprite and returns a non-borrowing handle.
    pub fn create_sprite_at<T: SpriteTarget>(
        &mut self,
        target: T,
        texture_path: impl Into<String>,
        origin: OsbOrigin,
        position: crate::math::Vec2,
    ) -> SpriteHandle {
        let layer = target.resolve(self);
        let sprite = self.layers[layer].len();
        self.layers[layer].create_sprite_at(texture_path, origin, position);
        SpriteHandle { layer, sprite }
    }

    /// Creates an animation and returns a non-borrowing handle.
    #[allow(clippy::too_many_arguments)]
    pub fn create_animation<T: SpriteTarget>(
        &mut self,
        target: T,
        texture_path: impl Into<String>,
        frame_count: i32,
        frame_delay: f64,
        loop_type: OsbLoopType,
        origin: OsbOrigin,
        position: crate::math::Vec2,
    ) -> SpriteHandle {
        let layer = target.resolve(self);
        let sprite = self.layers[layer].len();
        self.layers[layer].create_animation(
            texture_path,
            frame_count,
            frame_delay,
            loop_type,
            origin,
            position,
        );
        SpriteHandle { layer, sprite }
    }

    /// Creates a sound sample on `target` and returns a non-borrowing handle.
    pub fn create_sample<T: SpriteTarget>(
        &mut self,
        target: T,
        path: impl Into<String>,
        time: f64,
        volume: f64,
    ) -> SampleHandle {
        let layer = target.resolve(self);
        let sample = self.layers[layer].samples().len();
        self.layers[layer].create_sample(path, time, volume);
        SampleHandle { layer, sample }
    }

    /// Borrows a sound sample by handle, or `None` when the handle is stale.
    pub fn sample(&self, handle: SampleHandle) -> Option<&OsbSample> {
        self.layers.get(handle.layer)?.samples().get(handle.sample)
    }

    /// Mutably borrows a sound sample by handle, or `None` when stale.
    pub fn sample_mut(&mut self, handle: SampleHandle) -> Option<&mut OsbSample> {
        self.layers
            .get_mut(handle.layer)?
            .samples_mut()
            .get_mut(handle.sample)
    }

    /// Marks a sample as excluded from output (`Discard`), returning whether
    /// the handle was valid.
    pub fn discard_sample(&mut self, handle: SampleHandle) -> bool {
        match self.sample_mut(handle) {
            Some(sample) => {
                sample.exclude = true;
                true
            }
            None => false,
        }
    }

    /// Borrows a sprite by handle.
    pub fn sprite(&self, handle: SpriteHandle) -> &OsbSprite {
        &self.layers[handle.layer].sprites()[handle.sprite]
    }

    /// Mutably borrows a sprite by handle.
    pub fn sprite_mut(&mut self, handle: SpriteHandle) -> &mut OsbSprite {
        self.layers[handle.layer]
            .sprite_mut(handle.sprite)
            .expect("sprite handle is valid for the storyboard that produced it")
    }

    /// Mutably borrows a sprite by handle, or `None` when the handle is stale.
    pub fn sprite_mut_opt(&mut self, handle: SpriteHandle) -> Option<&mut OsbSprite> {
        self.layers.get_mut(handle.layer)?.sprite_mut(handle.sprite)
    }

    // Command forwarders used by generated code for a sprite held as a
    // [`SpriteHandle`]. The receiver is the storyboard itself, so a command whose
    // argument reads the same sprite (`scale(h, sprite(h).scale_at(t).x, ..)`)
    // borrows it once as the receiver (`vec.push(vec.len())` two-phase) instead
    // of through a `&mut OsbSprite` reference.
    pub fn move_(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .move_(start_time, end_time, start, end, easing);
    }

    pub fn move_x(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .move_x(start_time, end_time, start, end, easing);
    }

    pub fn move_y(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .move_y(start_time, end_time, start, end, easing);
    }

    pub fn scale(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .scale(start_time, end_time, start, end, easing);
    }

    pub fn scale_vec(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .scale_vec(start_time, end_time, start, end, easing);
    }

    pub fn rotate(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .rotate(start_time, end_time, start, end, easing);
    }

    pub fn fade(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .fade(start_time, end_time, start, end, easing);
    }

    pub fn color(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Color4,
        end: Color4,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .color(start_time, end_time, start, end, easing);
    }

    pub fn color_hsb(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Color4,
        end: Color4,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .color_hsb(start_time, end_time, start, end, easing);
    }

    #[allow(clippy::too_many_arguments)]
    pub fn parameter(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        parameter: ParameterType,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .parameter(start_time, end_time, parameter, start, end, easing);
    }

    /// Animates a sprite's origin offset (`Anchor`).
    pub fn anchor(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .anchor(start_time, end_time, start, end, easing);
    }

    pub fn start_loop_group(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        count: impl Into<f64>,
    ) {
        self.sprite_mut(handle).start_loop_group(start_time, count);
    }
    pub fn end_group(&mut self, handle: SpriteHandle) {
        self.sprite_mut(handle).end_group();
    }

    pub fn start_trigger_group(
        &mut self,
        handle: SpriteHandle,
        name: impl Into<String>,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        group: i32,
    ) {
        self.sprite_mut(handle)
            .start_trigger_group(name, start_time, end_time, group);
    }

    // -- iteration ----------------------------------------------------------

    /// The layers in draw order with their handles (each top-level layer
    /// followed by its nested layers).
    pub fn layer_handles(&self) -> Vec<(LayerHandle, &Layer)> {
        self.draw_order()
            .into_iter()
            .map(|id| (LayerHandle(id), &self.layers[id]))
            .collect()
    }

    /// The sprites across every layer in draw order with their handles.
    pub fn sprite_handles(&self) -> Vec<(SpriteHandle, &OsbSprite)> {
        let mut sprites = Vec::new();
        for (handle, layer) in self.layer_handles() {
            for (index, sprite) in layer.sprites().iter().enumerate() {
                sprites.push((
                    SpriteHandle {
                        layer: handle.0,
                        sprite: index,
                    },
                    sprite,
                ));
            }
        }
        sprites
    }

    /// Borrows a layer by its handle, or `None` when the handle is stale.
    pub fn layer_by_handle(&self, handle: LayerHandle) -> Option<&Layer> {
        self.layers
            .get(handle.0)
            .filter(|layer| !layer.identifier().is_empty() || layer.is_group())
    }

    /// The layers in draw order (each top-level layer followed by its nested
    /// layers).
    pub fn layers(&self) -> impl Iterator<Item = &Layer> {
        let layers = &self.layers;
        self.draw_order().into_iter().map(move |id| &layers[id])
    }

    /// The storyboard's layers with their osu! layer name, in z-order.
    pub fn named_layers(&self) -> impl Iterator<Item = (&'static str, &Layer)> {
        let layers = &self.layers;
        self.draw_order()
            .into_iter()
            .map(move |id| (layers[id].osb_layer().name(), &layers[id]))
    }

    /// Visits the storyboard's layers with their osu! layer name, in z-order,
    /// mutably.
    pub fn for_each_layer_mut<F: FnMut(&'static str, &mut Layer)>(&mut self, mut visit: F) {
        for id in self.draw_order() {
            let name = self.layers[id].osb_layer().name();
            visit(name, &mut self.layers[id]);
        }
    }

    /// Applies every active span: each sprite's spans are intersected with its
    /// layer's and the layer's ancestors' (see [`Activity`]) and the sprite is
    /// cut to them, one sprite per resolved span drawn in its place (see
    /// [`OsbSprite::split_to`]); a sprite left without commands is excluded, and
    /// so is a sample playing outside its spans. The spans are cleared
    /// afterwards, so applying twice changes nothing. Existing sprite indices
    /// are kept (the extra pieces are appended).
    pub fn apply_in_out_points(&mut self) {
        let activities: Vec<Activity> = (0..self.layers.len())
            .map(|id| {
                let mut chain = Vec::new();
                let mut current = Some(id);
                while let Some(index) = current {
                    chain.push(index);
                    current = self.layers[index].parent();
                }
                chain
                    .iter()
                    .rev()
                    .fold(Activity::Always, |activity, index| {
                        activity.within(&self.layers[*index].active_spans)
                    })
            })
            .collect();
        for (layer, layer_activity) in self.layers.iter_mut().zip(activities) {
            layer.active_spans.clear();
            let mut pieces: Vec<(usize, Vec<OsbSprite>)> = Vec::new();
            for (index, sprite) in layer.sprites_mut().iter_mut().enumerate() {
                let activity = layer_activity.within(&sprite.active_spans);
                sprite.active_spans.clear();
                let Some(spans) = activity.spans() else {
                    continue;
                };
                match sprite.split_to(spans) {
                    Some(rest) => pieces.push((index, rest)),
                    None => sprite.exclude = true,
                }
            }
            for (index, rest) in pieces {
                layer.append_after(index, rest);
            }
            for sample in layer.samples_mut() {
                let activity = layer_activity.within(&sample.active_spans);
                sample.active_spans.clear();
                if !activity.contains(sample.time) {
                    sample.exclude = true;
                }
            }
        }
    }

    /// Whether any layer, sprite or sample has active spans to apply.
    pub fn has_active_spans(&self) -> bool {
        self.layers.iter().any(|layer| {
            !layer.active_spans.is_empty()
                || layer
                    .sprites()
                    .iter()
                    .any(|sprite| !sprite.active_spans.is_empty())
                || layer
                    .samples()
                    .iter()
                    .any(|sample| !sample.active_spans.is_empty())
        })
    }

    /// The export units (sprites and samples) in draw order, excluding discarded
    /// sprites.
    pub fn export_items(&self) -> Vec<ExportItem<'_>> {
        let mut out = Vec::new();
        for &root in &self.roots {
            self.collect_export(root, &mut out);
        }
        out
    }

    fn collect_export<'a>(&'a self, id: usize, out: &mut Vec<ExportItem<'a>>) {
        let group = &self.layers[id];
        for entry in group.ordered_entries() {
            match entry {
                Entry::Sprite(index) => {
                    let sprite = &group.sprites()[index];
                    if !sprite.exclude {
                        out.push(ExportItem::Sprite {
                            layer: group.osb_layer(),
                            sprite,
                        });
                    }
                }
                Entry::Sample(index) => {
                    let sample = &group.samples()[index];
                    if !sample.exclude {
                        out.push(ExportItem::Sample {
                            layer: group.osb_layer(),
                            sample,
                        });
                    }
                }
                Entry::Group(child) => self.collect_export(child, out),
            }
        }
    }

    /// The export units with group transforms resolved into owned sprite
    /// timelines, in draw order.
    pub fn resolved_export_items(&self) -> Vec<ExportItemOwned> {
        let mut out = Vec::new();
        for &root in &self.roots {
            self.collect_resolved_export(root, &mut out);
        }
        out
    }

    fn collect_resolved_export(&self, id: usize, out: &mut Vec<ExportItemOwned>) {
        let container = &self.layers[id];
        for entry in container.ordered_entries() {
            match entry {
                Entry::Sprite(index) => {
                    let sprite = &container.sprites()[index];
                    if !sprite.exclude {
                        let handle = SpriteHandle {
                            layer: id,
                            sprite: index,
                        };
                        out.push(ExportItemOwned::Sprite {
                            layer: container.osb_layer(),
                            sprite: Box::new(self.resolve_sprite(handle)),
                        });
                    }
                }
                Entry::Sample(index) => {
                    let sample = &container.samples()[index];
                    if !sample.exclude {
                        out.push(ExportItemOwned::Sample {
                            layer: container.osb_layer(),
                            sample: sample.clone(),
                        });
                    }
                }
                Entry::Group(child) => self.collect_resolved_export(child, out),
            }
        }
    }

    fn draw_order(&self) -> Vec<usize> {
        let mut out = Vec::new();
        for &root in &self.roots {
            self.collect_order(root, &mut out);
        }
        out
    }

    fn collect_order(&self, id: usize, out: &mut Vec<usize>) {
        out.push(id);
        let group = &self.layers[id];
        let children: Vec<usize> = if group.reverse_depth() {
            group.children().iter().rev().copied().collect()
        } else {
            group.children().to_vec()
        };
        for child in children {
            self.collect_order(child, out);
        }
    }

    /// The number of sprites on the storyboard (excluding discarded sprites).
    pub fn sprite_count(&self) -> usize {
        self.layers
            .iter()
            .flat_map(Layer::sprites)
            .filter(|sprite| !sprite.exclude)
            .count()
    }

    /// The number of top-level layers.
    pub fn layer_count(&self) -> usize {
        self.roots.len()
    }
}

impl Default for Storyboard {
    fn default() -> Self {
        Storyboard::new()
    }
}

fn close(a: f64, b: f64) -> bool {
    (a - b).abs() <= 1e-9
}

fn close_vec(a: Vec2, b: Vec2) -> bool {
    (a.x - b.x).abs() <= 1e-9 && (a.y - b.y).abs() <= 1e-9
}

fn collect_sprite_times(sprite: &OsbSprite, times: &mut Vec<f64>) {
    if let Some((start, end)) = sprite.command_time_span() {
        times.push(start);
        times.push(end);
    }
    for commands in sprite.commands().values() {
        for command in commands {
            times.push(command.start_time);
            times.push(command.end_time);
        }
    }
    for loop_group in sprite.loops() {
        times.push(loop_group.start_time);
        times.push(loop_group.end_time);
        for commands in loop_group.commands().values() {
            for command in commands {
                times.push(loop_group.start_time + command.start_time);
                times.push(loop_group.start_time + command.end_time);
            }
        }
    }
    for trigger in sprite.triggers() {
        times.push(trigger.start_time);
        times.push(trigger.end_time);
        for commands in trigger.commands().values() {
            for command in commands {
                times.push(trigger.start_time + command.start_time);
                times.push(trigger.start_time + command.end_time);
            }
        }
    }
}

/// A layer receiver for sprite/animation creation: a [`LayerHandle`] or any
/// [`LayerKey`] (a name or [`OsbLayer`]).
pub trait SpriteTarget {
    fn resolve(self, storyboard: &mut Storyboard) -> usize;
}

impl SpriteTarget for LayerHandle {
    fn resolve(self, _storyboard: &mut Storyboard) -> usize {
        self.0
    }
}

impl SpriteTarget for OsbLayer {
    fn resolve(self, storyboard: &mut Storyboard) -> usize {
        storyboard.ensure_layer(self)
    }
}

impl SpriteTarget for &str {
    fn resolve(self, storyboard: &mut Storyboard) -> usize {
        storyboard.ensure_layer(self)
    }
}

impl SpriteTarget for String {
    fn resolve(self, storyboard: &mut Storyboard) -> usize {
        storyboard.ensure_layer(self)
    }
}

impl SpriteTarget for &String {
    fn resolve(self, storyboard: &mut Storyboard) -> usize {
        storyboard.ensure_layer(self)
    }
}

/// A borrowed authoring view over a working [`Storyboard`] and the read-mostly
/// [`Context`] - what an effect's `Generate()` writes into.
///
/// The two halves are separate references, so an effect can hold sprite
/// references (borrowing the storyboard) while it reads the beatmap or audio.
/// The storyboard is owned by the caller (the host), not by this view.
pub struct Runtime<'a> {
    pub storyboard: &'a mut Storyboard,
    pub context: &'a mut Context,
}

impl<'a> Runtime<'a> {
    /// Builds a view over a storyboard and a context.
    pub fn new(storyboard: &'a mut Storyboard, context: &'a mut Context) -> Self {
        Runtime {
            storyboard,
            context,
        }
    }

    pub fn layer<L: LayerKey>(&mut self, key: L) -> &mut Layer {
        self.storyboard.layer(key)
    }

    /// Creates a named layer assigned to an osu! layer, failing on duplicates.
    pub fn create_layer(
        &mut self,
        name: impl Into<String>,
        osb_layer: impl Into<Option<OsbLayer>>,
    ) -> Result<LayerHandle, RuntimeError> {
        self.storyboard.create_layer(name, osb_layer)
    }

    pub fn layers(&self) -> impl Iterator<Item = &Layer> {
        self.storyboard.layers()
    }

    pub fn sprite_count(&self) -> usize {
        self.storyboard.sprite_count()
    }

    pub fn random(&mut self, min: f64, max: f64) -> f64 {
        self.context.random(min, max)
    }

    pub fn beatmap(&self) -> Option<&crate::mapset::Beatmap> {
        self.context.beatmap()
    }

    /// All beatmaps loaded into the effect context.
    pub fn beatmaps(&self) -> &[crate::mapset::Beatmap] {
        self.context.beatmaps()
    }

    /// Finds a loaded beatmap by difficulty name (`version`).
    pub fn get_beatmap(&self, name: &str) -> Option<&crate::mapset::Beatmap> {
        self.context.beatmap_named(name)
    }

    pub fn audio_duration(&self) -> f64 {
        self.context.audio_duration()
    }

    /// Imports a `.osb` storyboard into the working storyboard.
    ///
    /// `path_or_text` is treated as a file path relative to the asset root
    /// unless it contains a newline, in which case it is the `.osb` text itself.
    pub fn import_osb(&mut self, path_or_text: impl AsRef<str>) {
        let input = path_or_text.as_ref();
        let text = if input.contains('\n') {
            Some(input.to_string())
        } else {
            self.context.read_text(input)
        };
        if let Some(text) = text {
            super::import::import_osb(&mut *self.storyboard, &text);
        }
    }
}

/// An effect: the compiled form of a `Generate()` override.
///
/// `Generate()`'s only output is the storyboard it authors, so `generate`
/// returns it. It is handed the read-mostly [`Context`] (beatmap, audio, RNG,
/// resolution) and returns a freshly built [`Storyboard`]; use
/// [`Runtime::new`] for a view that builds into a storyboard of your choosing.
pub trait Effect {
    fn generate(&mut self, context: &mut Context) -> Storyboard;

    /// The host-facing parameter declarations for this effect.
    fn parameters(&self) -> Vec<crate::params::ParameterDescriptor> {
        Vec::new()
    }

    /// Applies a host parameter value (by configurable name) before the storyboard
    /// is built. Generated effects override this to set their fields.
    fn set_parameter(&mut self, _name: &str, _value: &crate::params::ParameterValue) {}
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::storyboarding::OsbOrigin;

    /// The two halves a host owns (context in, storyboard out); the test body
    /// builds a `Runtime` view over them.
    fn sb(width: f32, height: f32) -> (Storyboard, Context) {
        (Storyboard::new(), Context::new(width, height))
    }

    #[test]
    fn builds_layers_and_sprites() {
        let (mut storyboard, mut context) = sb(1920.0, 1080.0);
        let mut rt = Runtime::new(&mut storyboard, &mut context);
        rt.layer(OsbLayer::Background)
            .create_sprite("sb/bg.png", OsbOrigin::Centre);
        rt.layer(OsbLayer::Foreground)
            .create_sprite("sb/fg.png", OsbOrigin::Centre);
        assert_eq!(rt.sprite_count(), 2);
        assert_eq!(rt.layer(OsbLayer::Background).len(), 1);
    }

    #[test]
    fn holds_sprite_while_reading_context() {
        let (mut storyboard, mut context) = sb(1920.0, 1080.0);
        context.set_beatmap(crate::mapset::Beatmap::new());
        let rt = Runtime::new(&mut storyboard, &mut context);
        // The storyboard and context borrows must be disjoint.
        let sprite = rt
            .storyboard
            .layer("")
            .create_sprite("sb/x.png", OsbOrigin::Centre);
        sprite.fade(0.0, 100.0, 0.0, 1.0, crate::animations::OsbEasing::None);
        let _ = rt.context.beatmap();
        assert_eq!(rt.storyboard.sprite_count(), 1);
    }

    #[test]
    fn imports_inline_osb_text() {
        let (mut storyboard, mut context) = sb(1920.0, 1080.0);
        let mut rt = Runtime::new(&mut storyboard, &mut context);
        // A newline means the argument is `.osb` text rather than a file path.
        rt.import_osb("[Events]\nSprite,Pass,Centre,\"sb/x.png\",10,20\n F,0,0,1,0,1\n");
        assert_eq!(rt.storyboard.layer(OsbLayer::Pass).len(), 1);
        assert_eq!(
            rt.storyboard.layer(OsbLayer::Pass).sprites()[0].texture_path,
            "sb/x.png"
        );
    }

    #[test]
    fn sprite_handles_do_not_borrow_the_storyboard() {
        let (mut storyboard, mut context) = sb(1920.0, 1080.0);
        let rt = Runtime::new(&mut storyboard, &mut context);
        let dot = rt.storyboard.create_sprite_at(
            "Dot",
            "sb/x.png",
            OsbOrigin::Centre,
            crate::math::Vec2::new(0.0, 0.0),
        );
        // A command whose argument reads the same sprite borrows the storyboard
        // only as the receiver (the handle decouples the sprite).
        let start = rt.storyboard.sprite(dot).position_at(0.0);
        rt.storyboard.move_(
            dot,
            0.0,
            100.0,
            start,
            crate::math::Vec2::new(10.0, 0.0),
            crate::animations::OsbEasing::None,
        );
        assert!((rt.storyboard.sprite(dot).position_at(50.0).x - 5.0).abs() < 1e-4);
    }

    #[test]
    fn layer_handles_create_sprites() {
        let (mut storyboard, mut context) = sb(1920.0, 1080.0);
        let rt = Runtime::new(&mut storyboard, &mut context);
        let layer = rt.storyboard.layer_handle("Spectrum");
        let bar = rt.storyboard.create_sprite_at(
            layer,
            "sb/bar.png",
            OsbOrigin::BottomLeft,
            crate::math::Vec2::new(0.0, 0.0),
        );
        assert_eq!(rt.storyboard.sprite(bar).texture_path, "sb/bar.png");
    }

    #[test]
    fn create_layer_assigns_osb_layer_and_rejects_duplicates() {
        let (mut storyboard, mut context) = sb(1920.0, 1080.0);
        let mut rt = Runtime::new(&mut storyboard, &mut context);
        let lyrics = rt
            .create_layer("Lyrics", OsbLayer::Overlay)
            .expect("custom layer");
        assert_eq!(rt.storyboard.group(lyrics).identifier(), "Lyrics");
        assert_eq!(rt.storyboard.group(lyrics).osb_layer(), OsbLayer::Overlay);

        let duplicate = rt.create_layer("Lyrics", OsbLayer::Background).unwrap_err();
        assert!(matches!(
            duplicate,
            RuntimeError::LayerAlreadyExists(ref name) if name == "Lyrics"
        ));
        assert!(duplicate.to_string().contains("already exists"));
        assert!(rt.create_layer("Foreground", None).is_err());

        assert_eq!(
            rt.storyboard.layer_handle_with("Lyrics", OsbLayer::Overlay),
            lyrics
        );
        let hud = rt.storyboard.layer_handle_with("Hud", OsbLayer::Pass);
        assert_eq!(rt.storyboard.group(hud).identifier(), "Hud");
        assert_eq!(rt.storyboard.group(hud).osb_layer(), OsbLayer::Pass);
        assert_eq!(rt.storyboard.layer_handle_with("Hud", OsbLayer::Fail), hud);
        assert_eq!(rt.storyboard.group(hud).osb_layer(), OsbLayer::Pass);
    }

    #[test]
    fn layers_nest_and_reorder() {
        let (mut storyboard, mut context) = sb(1920.0, 1080.0);
        let rt = Runtime::new(&mut storyboard, &mut context);
        let group = rt.storyboard.layer_handle("Group");
        rt.storyboard
            .create_sprite(group, "sb/group.png", OsbOrigin::Centre);
        let child = rt.storyboard.create_group(group);
        rt.storyboard
            .create_sprite(child, "sb/child.png", OsbOrigin::Centre);
        assert_eq!(rt.storyboard.sprite_count(), 2);
        // The child is visited right after its parent in draw order.
        let ids: Vec<_> = rt
            .storyboard
            .layers()
            .map(|layer| layer.identifier().to_string())
            .collect();
        assert_eq!(
            &ids[..6],
            &[
                "Background",
                "Fail",
                "Pass",
                "Foreground",
                "Overlay",
                "Group"
            ]
        );
        assert_eq!(ids.len(), 7);

        rt.storyboard.group_mut(group).set_reverse_depth(true);
        assert!(rt.storyboard.group(group).reverse_depth());
        rt.storyboard.move_to_top(LayerHandle(0));
        assert_eq!(rt.storyboard.layer_count(), 6);
    }

    #[test]
    fn flush_and_discard() {
        let (mut storyboard, mut context) = sb(1920.0, 1080.0);
        let rt = Runtime::new(&mut storyboard, &mut context);
        let layer = rt.storyboard.layer_handle("Foreground");
        let keep = rt
            .storyboard
            .create_sprite(layer, "sb/a.png", OsbOrigin::Centre);
        rt.storyboard.fade(
            keep,
            0.0,
            100.0,
            0.0,
            1.0,
            crate::animations::OsbEasing::None,
        );
        rt.storyboard
            .create_sprite(layer, "sb/b.png", OsbOrigin::Centre);
        assert_eq!(rt.storyboard.flush(layer), 1);
        assert_eq!(rt.storyboard.group(layer).len(), 1);
        assert_eq!(rt.storyboard.sprite_count(), 1);

        let discard = rt
            .storyboard
            .create_sprite(layer, "sb/c.png", OsbOrigin::Centre);
        assert_eq!(rt.storyboard.sprite_count(), 2);
        assert!(rt.storyboard.discard_sprite(discard));
        assert_eq!(rt.storyboard.sprite_count(), 1);

        let child = rt.storyboard.create_group(layer);
        rt.storyboard
            .create_sprite(child, "sb/d.png", OsbOrigin::Centre);
        assert_eq!(rt.storyboard.sprite_count(), 2);
        rt.storyboard.discard(child);
        assert_eq!(rt.storyboard.sprite_count(), 1);
    }

    #[test]
    fn layers_and_indexes() {
        let (mut storyboard, mut context) = sb(1920.0, 1080.0);
        let rt = Runtime::new(&mut storyboard, &mut context);
        let group_handle = rt.storyboard.layer_handle("Group");
        rt.storyboard.group_mut(group_handle).add_index(4.0);
        rt.storyboard.group_mut(group_handle).add_index(-1.0);
        let group = rt.storyboard.group(group_handle);
        assert_eq!(group.lowest_index(), -1.0);
        assert_eq!(group.highest_index(), 4.0);
        assert_eq!(group.indexes(), &[4.0, -1.0][..]);
        rt.storyboard
            .change_position(group_handle, OsbLayer::Overlay);
        assert_eq!(
            rt.storyboard.group(group_handle).osb_layer(),
            OsbLayer::Overlay
        );
    }

    #[test]
    fn group_transforms_resolve_vector_math_into_children() {
        let (mut storyboard, mut context) = sb(1920.0, 1080.0);
        let rt = Runtime::new(&mut storyboard, &mut context);
        let layer = rt.storyboard.layer_handle("Foreground");
        let group = rt.storyboard.create_group(layer);
        let dot = rt.storyboard.create_sprite_at(
            group,
            "sb/dot.png",
            OsbOrigin::Centre,
            Vec2::new(10.0, 0.0),
        );
        {
            let transform = rt.storyboard.group_mut(group).transform_mut().unwrap();
            transform.move_(
                0.0,
                1000.0,
                Vec2::new(0.0, 0.0),
                Vec2::new(100.0, 0.0),
                OsbEasing::None,
            );
            transform.rotate(
                0.0,
                1000.0,
                0.0,
                std::f64::consts::FRAC_PI_2,
                OsbEasing::None,
            );
            transform.scale(0.0, 1000.0, 1.0, 2.0, OsbEasing::None);
            transform.fade(0.0, 1000.0, 1.0, 0.5, OsbEasing::None);
        }
        let mid = rt.storyboard.sprite_state(dot, 500.0);
        let quarter_turn = std::f64::consts::FRAC_PI_4;
        assert!((mid.position.x - (50.0 + 15.0 * quarter_turn.cos())).abs() < 1e-6);
        assert!((mid.position.y - 15.0 * quarter_turn.sin()).abs() < 1e-6);
        assert!((mid.rotation - quarter_turn).abs() < 1e-6);
        assert!((mid.scale.x - 1.5).abs() < 1e-6);
        assert!((mid.opacity - 0.75).abs() < 1e-6);

        let exported = rt.storyboard.resolved_export_items();
        assert_eq!(exported.len(), 1);
        let ExportItemOwned::Sprite { sprite, .. } = &exported[0] else {
            panic!("expected sprite");
        };
        assert!((sprite.initial_position.x - 10.0).abs() < 1e-6);
        assert!(!sprite.commands().is_empty());
    }
}

#[cfg(test)]
mod in_out_tests {
    use super::*;
    use crate::math::Vec2;
    use crate::storyboarding::ActiveSpan;

    #[test]
    fn several_spans_cut_one_sprite_into_pieces() {
        let mut storyboard = Storyboard::new();
        let layer = storyboard.layer("Foreground");
        let sprite = layer.create_sprite("sb/dot.png", OsbOrigin::Centre);
        sprite.active_spans = vec![
            ActiveSpan::between(600.0, 800.0),
            ActiveSpan::new(None, Some(200.0)),
        ];
        sprite.move_x(0.0, 1000.0, 0.0, 1000.0, OsbEasing::None);
        layer.create_sprite("sb/after.png", OsbOrigin::Centre).fade(
            0.0,
            100.0,
            0.0,
            1.0,
            OsbEasing::None,
        );
        storyboard.apply_in_out_points();
        let layer = storyboard.layer("Foreground");
        let spans: Vec<(String, f64, f64)> = layer
            .sprites_in_draw_order()
            .map(|sprite| {
                let (start, end) = sprite.command_time_span().unwrap();
                (sprite.texture_path.clone(), start, end)
            })
            .collect();
        assert_eq!(
            spans,
            vec![
                ("sb/dot.png".to_string(), 0.0, 200.0),
                ("sb/dot.png".to_string(), 600.0, 800.0),
                ("sb/after.png".to_string(), 0.0, 100.0),
            ]
        );
        assert!(!storyboard.has_active_spans());
    }

    #[test]
    fn layer_and_sprite_points_clip_like_a_texture_switch() {
        let mut storyboard = Storyboard::new();
        let layer = storyboard.layer("Foreground");
        layer.active_spans = vec![ActiveSpan::new(Some(100.0), None)];
        layer.create_sample("hit.wav", 50.0, 100.0);
        layer.create_sample("hit.wav", 150.0, 100.0);
        let sprite = layer.create_sprite("sb/dot.png", OsbOrigin::Centre);
        sprite.active_spans = vec![ActiveSpan::new(None, Some(300.0))];
        sprite.move_(
            0.0,
            200.0,
            Vec2::ZERO,
            Vec2::new(200.0, 0.0),
            OsbEasing::None,
        );
        sprite.fade(0.0, 50.0, 0.0, 1.0, OsbEasing::None);
        storyboard.apply_in_out_points();
        let layer = storyboard.layer("Foreground");
        let samples: Vec<bool> = layer
            .samples()
            .iter()
            .map(|sample| sample.exclude)
            .collect();
        assert_eq!(samples, vec![true, false]);
        let sprite = &layer.sprites()[0];
        let moves = &sprite.commands()[&CommandType::Move];
        assert_eq!(moves[0].start_time, 100.0);
        assert_eq!(moves[0].start_value.as_vec2(), Vec2::new(100.0, 0.0));
        // The fade ended before the in point: its state is held there, and the
        // sprite is kept active until the out point.
        let fades = &sprite.commands()[&CommandType::Fade];
        assert_eq!(fades.first().unwrap().start_time, 100.0);
        assert_eq!(fades.last().unwrap().end_time, 300.0);
    }
}
