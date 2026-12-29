#[allow(unused_imports)]
use super::*;

use std::borrow::Cow;

/// One resolved export unit, borrowing unchanged sprites/samples and owning
/// only sprites whose ancestor group transforms had to be baked in.
// Short-lived per-sprite items: boxing the sprite would add an allocation per
// sprite on the export path.
#[allow(clippy::large_enum_variant)]
pub enum ResolvedExportItem<'a> {
    /// A sprite on an osu! layer.
    Sprite {
        layer: OsbLayer,
        sprite: Cow<'a, OsbSprite>,
    },
    /// A sound sample on an osu! layer.
    Sample {
        layer: OsbLayer,
        sample: &'a OsbSample,
    },
}

// export
impl Storyboard {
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

    /// Visits every layer mutably and concurrently. Layer mutations are
    /// independent; ordering across layers is irrelevant here.
    pub fn par_for_each_layer_mut<F>(&mut self, visit: F)
    where
        F: Fn(&mut Layer) + Sync + Send,
    {
        use rayon::prelude::*;
        self.layers.par_iter_mut().for_each(visit);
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

    pub(super) fn collect_export<'a>(&'a self, id: usize, out: &mut Vec<ExportItem<'a>>) {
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

    /// The export units with group transforms resolved, borrowing unchanged
    /// sprites/samples, in draw order.
    pub fn resolved_export_items_cow(&self) -> Vec<ResolvedExportItem<'_>> {
        let mut out = Vec::new();
        for &root in &self.roots {
            self.collect_resolved_export_cow(root, &mut out);
        }
        out
    }

    pub(super) fn collect_resolved_export_cow<'a>(
        &'a self,
        id: usize,
        out: &mut Vec<ResolvedExportItem<'a>>,
    ) {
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
                        let sprite = if self.sprite_has_active_group_transform(handle) {
                            Cow::Owned(self.resolve_sprite(handle))
                        } else {
                            Cow::Borrowed(sprite)
                        };
                        out.push(ResolvedExportItem::Sprite {
                            layer: container.osb_layer(),
                            sprite,
                        });
                    }
                }
                Entry::Sample(index) => {
                    let sample = &container.samples()[index];
                    if !sample.exclude {
                        out.push(ResolvedExportItem::Sample {
                            layer: container.osb_layer(),
                            sample,
                        });
                    }
                }
                Entry::Group(child) => self.collect_resolved_export_cow(child, out),
            }
        }
    }

    /// The export units with group transforms resolved into owned sprite
    /// timelines, in draw order.
    pub fn resolved_export_items(&self) -> Vec<ExportItemOwned> {
        self.resolved_export_items_cow()
            .into_iter()
            .map(|item| match item {
                ResolvedExportItem::Sprite { layer, sprite } => ExportItemOwned::Sprite {
                    layer,
                    sprite: Box::new(sprite.into_owned()),
                },
                ResolvedExportItem::Sample { layer, sample } => ExportItemOwned::Sample {
                    layer,
                    sample: sample.clone(),
                },
            })
            .collect()
    }

    /// Moves all export units out of an owned storyboard without cloning
    /// sprites or command timelines, in draw order. Only valid when no active
    /// group transforms need baking; callers check
    /// [`has_active_group_transforms`](Self::has_active_group_transforms).
    pub fn into_export_items(mut self) -> Vec<ExportItemOwned> {
        let mut out = Vec::new();
        let roots = std::mem::take(&mut self.roots);
        for root in roots {
            Self::collect_owned_export(&mut self.layers, root, &mut out);
        }
        out
    }

    fn collect_owned_export(layers: &mut [Layer], id: usize, out: &mut Vec<ExportItemOwned>) {
        let (osb_layer, entries, mut sprites, mut samples) = {
            let container = &mut layers[id];
            let osb_layer = container.osb_layer();
            let entries = container.take_ordered_entries();
            let sprites: Vec<Option<OsbSprite>> =
                container.take_sprites().into_iter().map(Some).collect();
            let samples: Vec<Option<OsbSample>> =
                container.take_samples().into_iter().map(Some).collect();
            (osb_layer, entries, sprites, samples)
        };
        for entry in entries {
            match entry {
                Entry::Sprite(index) => {
                    if let Some(sprite) = sprites.get_mut(index).and_then(Option::take) {
                        if !sprite.exclude {
                            out.push(ExportItemOwned::Sprite {
                                layer: osb_layer,
                                sprite: Box::new(sprite),
                            });
                        }
                    }
                }
                Entry::Sample(index) => {
                    if let Some(sample) = samples.get_mut(index).and_then(Option::take) {
                        if !sample.exclude {
                            out.push(ExportItemOwned::Sample {
                                layer: osb_layer,
                                sample,
                            });
                        }
                    }
                }
                Entry::Group(child) => Self::collect_owned_export(layers, child, out),
            }
        }
    }

    pub(super) fn draw_order(&self) -> Vec<usize> {
        let mut out = Vec::new();
        for &root in &self.roots {
            self.collect_order(root, &mut out);
        }
        out
    }

    pub(super) fn collect_order(&self, id: usize, out: &mut Vec<usize>) {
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

pub(super) fn close(a: f64, b: f64) -> bool {
    (a - b).abs() <= 1e-9
}

pub(super) fn close_vec(a: Vec2, b: Vec2) -> bool {
    (a.x - b.x).abs() <= 1e-9 && (a.y - b.y).abs() <= 1e-9
}

pub(super) fn collect_sprite_times(sprite: &OsbSprite, times: &mut Vec<f64>) {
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
