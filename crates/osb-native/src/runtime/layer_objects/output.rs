#[allow(unused_imports)]
use super::*;

// -- output ----------------------------------------------------------------

/// The runtime storyboard with every keyframed layer object baked onto its layer.
pub(crate) fn output_storyboard<'a>(
    runtime: &'a OsbTKRuntime,
    options: &GenerateOptions,
) -> Result<Cow<'a, Storyboard>, String> {
    let plain = options == &GenerateOptions::default()
        && runtime.sampling == osb_api::CommandSampling::default();
    let baked2d: Vec<&LayerObject> = runtime
        .layer_nodes2d
        .iter()
        .filter(|object| object.sprite.is_none())
        .collect();
    if plain
        && baked2d.is_empty()
        && runtime.layer_nodes3d.is_empty()
        && !runtime.storyboard.has_active_spans()
    {
        return Ok(Cow::Borrowed(&runtime.storyboard));
    }
    let sampling = crate::generate::bake_sampling(&runtime.sampling, options);
    let mut storyboard = runtime.storyboard.clone();
    // Object ids of the sprites backing plain layer sprites, for the id filters.
    let mut identities: HashMap<(usize, usize), (Option<u64>, bool)> = runtime
        .layer_nodes2d
        .iter()
        .filter_map(|object| {
            let handle = object.sprite?;
            let id = runtime.generator_nodes2d.get(object.index)?.id;
            Some(((handle.layer, handle.sprite), (id, false)))
        })
        .collect();
    // Bake every keyframed object, then write its sprites at its slot.
    let mut pending: Vec<PendingObject> = Vec::new();
    for object in baked2d {
        let Some(node) = runtime.generator_nodes2d.get(object.index) else {
            continue;
        };
        let Some(node) = crate::generate::filter_node(node, options)? else {
            continue;
        };
        let id = node.id;
        let scene = ApiScene2d {
            root: Node2d {
                children: vec![node],
                ..Default::default()
            },
            ..Default::default()
        };
        let baked = crate::scene_ops::bake_scene2d(&scene, &sampling)?;
        pending.push((
            object.layer,
            object.slot,
            object.order,
            id,
            baked_sprites(&baked),
        ));
    }
    for object in &runtime.layer_nodes3d {
        let Some(node) = runtime.generator_nodes3d.get(object.index) else {
            continue;
        };
        let Some(node) = crate::generate::filter_node(node, options)? else {
            continue;
        };
        let id = node.id;
        let scene = ApiScene3d {
            nodes: vec![node],
            ..Default::default()
        };
        let baked = crate::scene_ops::bake_scene3d(&scene, &sampling)?;
        pending.push((
            object.layer,
            object.slot,
            object.order,
            id,
            baked_sprites(&baked),
        ));
    }
    // Layer index -> sprite index -> start time: insert from the highest slot
    // down so lower slots keep their positions; objects sharing a slot keep
    // their creation order.
    pending.sort_by(|a, b| a.0.cmp(&b.0).then(b.1.cmp(&a.1)).then(b.2.cmp(&a.2)));
    for (layer, slot, _, id, sprites) in pending {
        let count = sprites.len();
        let group = storyboard.group_mut(RuntimeLayerHandle(layer));
        let at = slot.min(group.sprites().len());
        group.insert_sprites(at, sprites);
        // Shift the identities of the sprites after the insertion point.
        identities = identities
            .into_iter()
            .map(|((key_layer, index), value)| {
                let index = if key_layer == layer && index >= at {
                    index + count
                } else {
                    index
                };
                ((key_layer, index), value)
            })
            .collect();
        for index in at..at + count {
            identities.insert((layer, index), (id, true));
        }
    }
    storyboard.apply_in_out_points();
    crate::generate::apply_to_storyboard(&mut storyboard, options, &identities);
    crate::generate::apply_sampling_to_storyboard(&mut storyboard, &runtime.sampling, options);
    Ok(Cow::Owned(storyboard))
}

/// `Generator.applyGenerate`: applies the generate post-process to the layer
/// objects themselves instead of to a generated copy. Plain sprites, animations
/// and samples get it on their storyboard commands (in/out points are consumed
/// there); keyframed objects get it on their stored keyframes (sampling, in/out
/// clipping, kind filters, baked easing intensities, offsets and unrolled loops),
/// so `commands`/`Generator.generate` afterwards read the processed result.
/// Objects the include/exclude filters drop are removed from their layer.
pub(crate) fn apply_generate(
    runtime: &mut OsbTKRuntime,
    options: &GenerateOptions,
) -> Result<(), String> {
    // Layer ranges are read before the storyboard pass consumes them.
    let layer_range = |runtime: &OsbTKRuntime, layer: usize| {
        let group = runtime.storyboard.group(RuntimeLayerHandle(layer));
        (
            osb_runtime::storyboarding::Activity::of(&group.active_spans),
            group.identifier().to_string(),
        )
    };
    let layer_dropped = |identifier: &str| {
        options.include.as_ref().is_some_and(|filter| {
            !filter.layers.is_empty() && !filter.layers.iter().any(|layer| layer == identifier)
        }) || options
            .exclude
            .as_ref()
            .is_some_and(|filter| filter.layers.iter().any(|layer| layer == identifier))
    };
    let context = crate::apply::ApplyContext::new(&runtime.sampling, options);
    // Keyframed 2D objects.
    let objects2d = std::mem::take(&mut runtime.layer_nodes2d);
    let mut kept2d = Vec::with_capacity(objects2d.len());
    for object in objects2d {
        if object.sprite.is_some() {
            kept2d.push(object);
            continue;
        }
        let (activity, identifier) = layer_range(runtime, object.layer);
        let Some(node) = runtime.generator_nodes2d.get(object.index) else {
            continue;
        };
        if layer_dropped(&identifier) {
            continue;
        }
        let Some(mut node) = crate::generate::filter_node(node, options)? else {
            continue;
        };
        crate::apply::apply_node2d(&mut node, &context, &activity);
        runtime.generator_nodes2d[object.index] = node;
        kept2d.push(object);
    }
    runtime.layer_nodes2d = kept2d;
    // Keyframed 3D objects.
    let objects3d = std::mem::take(&mut runtime.layer_nodes3d);
    let mut kept3d = Vec::with_capacity(objects3d.len());
    for object in objects3d {
        let (activity, identifier) = layer_range(runtime, object.layer);
        let Some(node) = runtime.generator_nodes3d.get(object.index) else {
            continue;
        };
        if layer_dropped(&identifier) {
            continue;
        }
        let Some(mut node) = crate::generate::filter_node(node, options)? else {
            continue;
        };
        crate::apply::apply_node3d(&mut node, &context, &activity);
        runtime.generator_nodes3d[object.index] = node;
        kept3d.push(object);
    }
    runtime.layer_nodes3d = kept3d;
    // Plain sprites, animations and samples: the storyboard pass.
    let identities: HashMap<(usize, usize), (Option<u64>, bool)> = runtime
        .layer_nodes2d
        .iter()
        .filter_map(|object| {
            let handle = object.sprite?;
            let id = runtime.generator_nodes2d.get(object.index)?.id;
            Some(((handle.layer, handle.sprite), (id, false)))
        })
        .collect();
    runtime.storyboard.apply_in_out_points();
    crate::generate::apply_to_storyboard(&mut runtime.storyboard, options, &identities);
    let sampling = runtime.sampling.clone();
    crate::generate::apply_sampling_to_storyboard(&mut runtime.storyboard, &sampling, options);
    let backed: Vec<(usize, SpriteHandle)> = runtime
        .layer_nodes2d
        .iter()
        .filter_map(|object| Some((object.index, object.sprite?)))
        .collect();
    for (index, handle) in backed {
        let Some(id) = runtime
            .generator_nodes2d
            .get(index)
            .and_then(|node| node.id)
        else {
            continue;
        };
        mirror_sprite_commands(runtime, id, handle);
        if let Some(node) = stored2d(runtime, id) {
            node.active_spans.clear();
        }
    }
    Ok(())
}

/// A baked layer object waiting to be written: its layer, slot, creation order,
/// object id and sprites.
pub(super) type PendingObject = (usize, usize, usize, Option<u64>, Vec<OsbSprite>);

/// A baked storyboard's sprites, ordered by start time.
pub(super) fn baked_sprites(baked: &Storyboard) -> Vec<OsbSprite> {
    let mut sprites: Vec<OsbSprite> = baked
        .sprite_handles()
        .into_iter()
        .map(|(_, sprite)| sprite.clone())
        .collect();
    let start = |sprite: &OsbSprite| sprite.command_time_span().map_or(0.0, |span| span.0);
    sprites.sort_by(|a, b| start(a).total_cmp(&start(b)));
    sprites
}
