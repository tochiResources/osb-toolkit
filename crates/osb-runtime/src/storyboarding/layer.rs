use super::effect::StoryboardEffect;
use super::spans::ActiveSpan;
use super::sprite::{AnimationMeta, OsbSprite};
use super::types::{OsbLayer, OsbLoopType, OsbOrigin};

/// A sound sample attached to a layer or group.
#[derive(Debug, Clone, Default, PartialEq)]
pub struct OsbSample {
    pub path: String,
    pub time: f64,
    pub volume: f64,
    /// Whether the sample is excluded from output (`Discard`). */
    pub exclude: bool,
    /// The in/out point pairs the sample is active in (see [`ActiveSpan`]): it
    /// is dropped from output when it plays outside them. Empty: always.
    pub active_spans: Vec<ActiveSpan>,
}

/// One ordered child of a layer or group: a sprite, a sample or a nested group.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub(crate) enum Entry {
    Sprite(usize),
    Sample(usize),
    Group(usize),
}

/// A storyboard layer or group: an ordered container of sprites, samples and
/// nested groups, with depth-ordering metadata.
///
/// The five standard layers are top-level containers; `GetLayer`/named layer
/// creation adds more named layers, while `CreateGroup` adds anonymous child
/// groups. A group also owns a sprite-like transform that resolves down to its
/// descendant sprites using plain 2D vector math.
#[derive(Debug, Clone, Default)]
pub struct Layer {
    identifier: String,
    osb_layer: OsbLayer,
    parent: Option<usize>,
    children: Vec<usize>,
    sprites: Vec<OsbSprite>,
    samples: Vec<OsbSample>,
    entries: Vec<Entry>,
    indexes: Vec<f64>,
    lowest_index: f64,
    highest_index: f64,
    reverse_depth: bool,
    /// The effects attached to this layer (an effect layer, like an After
    /// Effects adjustment layer). They apply recursively to this layer's
    /// sprites, nested groups and scene objects.
    pub effects: Vec<StoryboardEffect>,
    /// The in/out point pairs applied to every sprite and sample in the layer
    /// and its groups (intersected with their own; see [`ActiveSpan`]).
    pub active_spans: Vec<ActiveSpan>,
    /// A group's own transform timeline (position/scale/rotation/opacity/color/
    /// anchor plus commands). Named top-level layers leave this as `None`.
    transform: Option<OsbSprite>,
}

impl Layer {
    /// A named top-level layer (a standard osu! layer or a `GetLayer` name).
    pub fn named(identifier: impl Into<String>, osb_layer: OsbLayer) -> Self {
        Layer {
            identifier: identifier.into(),
            osb_layer,
            ..Layer::default()
        }
    }

    /// An anonymous child group owned by `parent`.
    pub fn group_child(parent: usize, osb_layer: OsbLayer) -> Self {
        Layer {
            osb_layer,
            parent: Some(parent),
            transform: Some(OsbSprite::new(String::new(), OsbOrigin::Centre)),
            ..Layer::default()
        }
    }

    /// The layer/group identifier (`""` for an anonymous group).
    pub fn identifier(&self) -> &str {
        &self.identifier
    }

    /// The osu! layer this layer or group belongs to.
    pub fn osb_layer(&self) -> OsbLayer {
        self.osb_layer
    }

    /// Sets the osu! layer this layer or group belongs to (`ChangePosition`).
    pub fn set_osb_layer(&mut self, osb_layer: OsbLayer) {
        self.osb_layer = osb_layer;
    }

    /// The parent group id, or `None` for a top-level layer.
    pub fn parent(&self) -> Option<usize> {
        self.parent
    }

    /// Whether this container is a child group rather than a top-level layer.
    pub fn is_group(&self) -> bool {
        self.transform.is_some()
    }

    /// The group transform timeline, or `None` for a named top-level layer.
    pub fn transform(&self) -> Option<&OsbSprite> {
        self.transform.as_ref()
    }

    /// Mutable access to the group transform timeline.
    pub fn transform_mut(&mut self) -> Option<&mut OsbSprite> {
        self.transform.as_mut()
    }

    /// The ids of this container's nested child groups, in draw order.
    pub fn children(&self) -> &[usize] {
        &self.children
    }

    pub fn create_sprite(
        &mut self,
        texture_path: impl Into<String>,
        origin: OsbOrigin,
    ) -> &mut OsbSprite {
        self.sprites.push(OsbSprite::new(texture_path, origin));
        let index = self.sprites.len() - 1;
        self.entries.push(Entry::Sprite(index));
        self.sprites.last_mut().unwrap()
    }

    /// Creates a sprite at an initial position.
    pub fn create_sprite_at(
        &mut self,
        texture_path: impl Into<String>,
        origin: OsbOrigin,
        position: crate::math::Vec2,
    ) -> &mut OsbSprite {
        let sprite = self.create_sprite(texture_path, origin);
        sprite.initial_position = position;
        sprite
    }

    /// Creates an animation: a sprite carrying frame-cycling metadata.
    pub fn create_animation(
        &mut self,
        texture_path: impl Into<String>,
        frame_count: i32,
        frame_delay: f64,
        loop_type: OsbLoopType,
        origin: OsbOrigin,
        position: crate::math::Vec2,
    ) -> &mut OsbSprite {
        let sprite = self.create_sprite_at(texture_path, origin, position);
        sprite.animation = Some(AnimationMeta {
            frame_count,
            frame_delay,
            loop_type,
        });
        sprite
    }

    /// Adds a sound sample.
    pub fn create_sample(
        &mut self,
        path: impl Into<String>,
        time: f64,
        volume: f64,
    ) -> &mut OsbSample {
        self.samples.push(OsbSample {
            path: path.into(),
            time,
            volume,
            exclude: false,
            active_spans: Vec::new(),
        });
        let index = self.samples.len() - 1;
        self.entries.push(Entry::Sample(index));
        self.samples.last_mut().unwrap()
    }

    pub fn add_sprite(&mut self, sprite: OsbSprite) -> &mut OsbSprite {
        self.sprites.push(sprite);
        let index = self.sprites.len() - 1;
        self.entries.push(Entry::Sprite(index));
        self.sprites.last_mut().unwrap()
    }

    /// Appends `sprites` and draws them right after the sprite at `index`
    /// (existing sprite indices are kept).
    pub fn append_after(&mut self, index: usize, sprites: Vec<OsbSprite>) {
        if sprites.is_empty() {
            return;
        }
        let first = self.sprites.len();
        let count = sprites.len();
        self.sprites.extend(sprites);
        let position = self
            .entries
            .iter()
            .position(|entry| matches!(entry, Entry::Sprite(i) if *i == index))
            .map_or(self.entries.len(), |position| position + 1);
        self.entries.splice(
            position..position,
            (first..first + count).map(Entry::Sprite),
        );
    }

    /// Inserts `sprites` before the sprite at index `at` (appending when `at` is
    /// past the end), keeping samples and groups where they are in the draw
    /// order.
    pub fn insert_sprites(&mut self, at: usize, sprites: Vec<OsbSprite>) {
        let count = sprites.len();
        if count == 0 {
            return;
        }
        let at = at.min(self.sprites.len());
        let position = self
            .entries
            .iter()
            .position(|entry| matches!(entry, Entry::Sprite(index) if *index >= at))
            .unwrap_or(self.entries.len());
        for entry in &mut self.entries {
            if let Entry::Sprite(index) = entry {
                if *index >= at {
                    *index += count;
                }
            }
        }
        self.entries
            .splice(position..position, (at..at + count).map(Entry::Sprite));
        self.sprites.splice(at..at, sprites);
    }

    pub fn sprites(&self) -> &[OsbSprite] {
        &self.sprites
    }

    /// The layer's own sprites in draw order (nested groups excluded).
    pub fn sprites_in_draw_order(&self) -> impl Iterator<Item = &OsbSprite> {
        self.entries.iter().filter_map(|entry| match entry {
            Entry::Sprite(index) => self.sprites.get(*index),
            _ => None,
        })
    }

    /// Mutable access to the layer's sprites, in draw order.
    pub fn sprites_mut(&mut self) -> &mut [OsbSprite] {
        &mut self.sprites
    }

    /// Replaces the layer's sprites while keeping its samples and nested
    /// groups (sprite entries are rebuilt ahead of the remaining entries).
    pub fn replace_sprites(&mut self, sprites: Vec<OsbSprite>) {
        self.sprites = sprites;
        let mut entries: Vec<Entry> = (0..self.sprites.len()).map(Entry::Sprite).collect();
        entries.extend(
            self.entries
                .iter()
                .copied()
                .filter(|entry| !matches!(entry, Entry::Sprite(_))),
        );
        self.entries = entries;
    }

    /// Removes and returns the layer's sprites, leaving the samples/groups.
    pub fn take_sprites(&mut self) -> Vec<OsbSprite> {
        std::mem::take(&mut self.sprites)
    }

    /// Removes and returns the layer's ordered child entries (draw order).
    pub(crate) fn take_ordered_entries(&mut self) -> Vec<Entry> {
        let entries = std::mem::take(&mut self.entries);
        if self.reverse_depth {
            entries.into_iter().rev().collect()
        } else {
            entries
        }
    }

    /// Removes and returns the layer's sound samples, leaving sprites/groups.
    pub(crate) fn take_samples(&mut self) -> Vec<OsbSample> {
        std::mem::take(&mut self.samples)
    }

    /// Mutable access to a sprite by index (`create_sprite` order), used by the
    /// `.osb` importer to add commands without holding a long-lived borrow.
    pub fn sprite_mut(&mut self, index: usize) -> Option<&mut OsbSprite> {
        self.sprites.get_mut(index)
    }

    pub fn samples(&self) -> &[OsbSample] {
        &self.samples
    }

    /// Mutable access to the layer's sound samples.
    pub fn samples_mut(&mut self) -> &mut [OsbSample] {
        &mut self.samples
    }

    pub fn len(&self) -> usize {
        self.sprites.len()
    }

    pub fn is_empty(&self) -> bool {
        self.sprites.is_empty()
    }

    /// Whether this container's children are emitted in reverse order.
    pub fn reverse_depth(&self) -> bool {
        self.reverse_depth
    }

    /// Sets [`reverse_depth`](Self::reverse_depth).
    pub fn set_reverse_depth(&mut self, value: bool) {
        self.reverse_depth = value;
    }

    /// The group's depth indexes, in insertion order.
    pub fn indexes(&self) -> &[f64] {
        &self.indexes
    }

    /// Records a depth index and updates the lowest/highest bounds.
    pub fn add_index(&mut self, index: f64) {
        self.indexes.push(index);
        self.lowest_index = self.indexes.iter().copied().fold(f64::INFINITY, f64::min);
        self.highest_index = self
            .indexes
            .iter()
            .copied()
            .fold(f64::NEG_INFINITY, f64::max);
    }

    pub fn lowest_index(&self) -> f64 {
        self.lowest_index
    }

    pub fn highest_index(&self) -> f64 {
        self.highest_index
    }

    /// Removes zero-duration sprites (`end - start <= 2ms`), returning how many
    /// were dropped. Sprites on a "Delete Beatmap BG" layer are kept.
    pub fn flush(&mut self) -> usize {
        if self.identifier.contains("Delete Beatmap BG") {
            return 0;
        }
        let mut removed = 0;
        let mut remap = vec![None; self.sprites.len()];
        let mut retained = Vec::with_capacity(self.sprites.len());
        for (index, sprite) in self.sprites.drain(..).enumerate() {
            let (start, end) = sprite.time_span();
            if end - start <= 2.0 {
                removed += 1;
            } else {
                remap[index] = Some(retained.len());
                retained.push(sprite);
            }
        }
        self.sprites = retained;
        self.entries = self
            .entries
            .iter()
            .filter_map(|entry| match entry {
                Entry::Sprite(index) => remap[*index].map(Entry::Sprite),
                other => Some(*other),
            })
            .collect();
        removed
    }

    /// Sets the excluded flag on a sprite (removing it from output), returning
    /// whether the index was valid.
    pub fn discard_sprite(&mut self, index: usize) -> bool {
        match self.sprites.get_mut(index) {
            Some(sprite) => {
                sprite.exclude = true;
                true
            }
            None => false,
        }
    }

    pub(crate) fn push_child(&mut self, id: usize) {
        self.children.push(id);
        self.entries.push(Entry::Group(id));
    }

    pub(crate) fn children_mut(&mut self) -> &mut Vec<usize> {
        &mut self.children
    }

    /// The effects attached to this layer or group.
    pub fn effects(&self) -> &[StoryboardEffect] {
        &self.effects
    }

    /// Mutable access to the layer or group's effects.
    pub fn effects_mut(&mut self) -> &mut Vec<StoryboardEffect> {
        &mut self.effects
    }

    /// Appends one effect to the layer or group.
    pub fn add_effect(&mut self, effect: StoryboardEffect) -> &StoryboardEffect {
        self.effects.push(effect);
        self.effects.last().expect("effect was just pushed")
    }

    /// Appends several effects to the layer or group.
    pub fn add_effects(&mut self, effects: impl IntoIterator<Item = StoryboardEffect>) {
        self.effects.extend(effects);
    }

    /// Removes the effect at `index`, returning it when present.
    pub fn remove_effect(&mut self, index: usize) -> Option<StoryboardEffect> {
        (index < self.effects.len()).then(|| self.effects.remove(index))
    }

    /// Removes several effects by index, returning the removed effects.
    pub fn remove_effects(&mut self, indexes: &[usize]) -> Vec<StoryboardEffect> {
        let mut sorted: Vec<usize> = indexes
            .iter()
            .copied()
            .filter(|index| *index < self.effects.len())
            .collect();
        sorted.sort_unstable();
        sorted.dedup();
        sorted
            .into_iter()
            .rev()
            .map(|index| self.effects.remove(index))
            .collect()
    }

    /// Looks up an effect by index.
    pub fn get_effect(&self, index: usize) -> Option<&StoryboardEffect> {
        self.effects.get(index)
    }

    /// The effects attached to the layer or group.
    pub fn get_effects(&self) -> &[StoryboardEffect] {
        &self.effects
    }

    /// This container's ordered children (`reverse_depth` applied).
    pub(crate) fn ordered_entries(&self) -> impl Iterator<Item = Entry> + '_ {
        let entries: Box<dyn Iterator<Item = &Entry>> = if self.reverse_depth {
            Box::new(self.entries.iter().rev())
        } else {
            Box::new(self.entries.iter())
        };
        entries.copied()
    }
}
