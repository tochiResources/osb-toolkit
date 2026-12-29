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
}

impl Default for Storyboard {
    fn default() -> Self {
        Storyboard::new()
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
mod tests;

#[cfg(test)]
mod in_out_tests;

mod resolve;

mod objects;

mod export;
pub use export::ResolvedExportItem;
use export::*;

mod retime;
