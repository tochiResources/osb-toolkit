#[allow(unused_imports)]
use super::*;

use osb_runtime::storyboarding::Activity;
use serde::{Deserialize, Serialize};

enum PreparedLayer<'a, T> {
    Plain(LayerObject),
    Drop,
    Work {
        object: LayerObject,
        node: &'a T,
        activity: Activity,
    },
}

type ProcessedLayer<T> = Result<Option<(LayerObject, Option<T>)>, String>;

#[derive(Debug, Clone, Serialize, Deserialize)]
struct CachedLayerObject {
    layer: usize,
    index: usize,
    sprite: Option<(usize, usize)>,
    slot: usize,
    order: usize,
}

impl From<&LayerObject> for CachedLayerObject {
    fn from(object: &LayerObject) -> Self {
        CachedLayerObject {
            layer: object.layer,
            index: object.index,
            sprite: object.sprite.map(|handle| (handle.layer, handle.sprite)),
            slot: object.slot,
            order: object.order,
        }
    }
}

impl From<CachedLayerObject> for LayerObject {
    fn from(object: CachedLayerObject) -> Self {
        LayerObject {
            layer: object.layer,
            index: object.index,
            sprite: object
                .sprite
                .map(|(layer, sprite)| SpriteHandle { layer, sprite }),
            slot: object.slot,
            order: object.order,
        }
    }
}

#[derive(Debug, Serialize, Deserialize)]
struct CachedRuntimeState {
    layer_nodes2d: Vec<CachedLayerObject>,
    layer_nodes3d: Vec<CachedLayerObject>,
    generator_nodes2d: Vec<osb_api::Node2d>,
    generator_nodes3d: Vec<osb_api::Node3d>,
    storyboard: osb_api::Storyboard,
    sampling: osb_api::CommandSampling,
}

fn snapshot_apply_state(runtime: &OsbTKRuntime) -> Result<Vec<u8>, String> {
    let state = CachedRuntimeState {
        layer_nodes2d: runtime
            .layer_nodes2d
            .iter()
            .map(CachedLayerObject::from)
            .collect(),
        layer_nodes3d: runtime
            .layer_nodes3d
            .iter()
            .map(CachedLayerObject::from)
            .collect(),
        generator_nodes2d: runtime.generator_nodes2d.clone(),
        generator_nodes3d: runtime.generator_nodes3d.clone(),
        storyboard: osb_api::Storyboard::from(&runtime.storyboard),
        sampling: runtime.sampling.clone(),
    };
    serde_json::to_vec(&state).map_err(|error| error.to_string())
}

fn restore_apply_state(runtime: &mut OsbTKRuntime, bytes: &[u8]) -> Result<(), String> {
    let state: CachedRuntimeState =
        serde_json::from_slice(bytes).map_err(|error| error.to_string())?;
    runtime.layer_nodes2d = state
        .layer_nodes2d
        .into_iter()
        .map(LayerObject::from)
        .collect();
    runtime.layer_nodes3d = state
        .layer_nodes3d
        .into_iter()
        .map(LayerObject::from)
        .collect();
    runtime.generator_nodes2d = state.generator_nodes2d;
    runtime.generator_nodes3d = state.generator_nodes3d;
    runtime.storyboard = state.storyboard.to_runtime();
    runtime.sampling = state.sampling;
    Ok(())
}

fn apply_generate_cache_key(options: &GenerateOptions, input_state: &[u8]) -> String {
    let options_bytes = serde_json::to_vec(options).unwrap_or_default();
    let mut hash = 0xcbf2_9ce4_8422_2325u64;
    for byte in options_bytes.iter().chain(b"|").chain(input_state) {
        hash ^= u64::from(*byte);
        hash = hash.wrapping_mul(0x0100_0000_01b3);
    }
    format!("apply-generate-{hash:016x}.json")
}

// -- output ----------------------------------------------------------------

fn bake_pending_2d(
    object: LayerObject,
    node: &Node2d,
    options: &GenerateOptions,
    sampling: &crate::generate::BakeSampling,
) -> Result<Option<PendingObject>, String> {
    let Some(node) = crate::generate::filter_node(node, options)? else {
        return Ok(None);
    };
    let id = node.id;
    let scene = ApiScene2d {
        root: Node2d {
            children: vec![node],
            ..Default::default()
        },
        ..Default::default()
    };
    let baked = crate::scene_ops::bake_scene2d(&scene, sampling)?;
    Ok(Some((
        object.layer,
        object.slot,
        object.order,
        id,
        baked_sprites(&baked),
    )))
}

fn bake_pending_3d(
    object: LayerObject,
    node: &Node3d,
    options: &GenerateOptions,
    sampling: &crate::generate::BakeSampling,
) -> Result<Option<PendingObject>, String> {
    let Some(node) = crate::generate::filter_node(node, options)? else {
        return Ok(None);
    };
    let id = node.id;
    let scene = ApiScene3d {
        nodes: vec![node],
        ..Default::default()
    };
    let baked = crate::scene_ops::bake_scene3d(&scene, sampling, options.occlusion.as_ref())?;
    Ok(Some((
        object.layer,
        object.slot,
        object.order,
        id,
        baked_sprites(&baked),
    )))
}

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
    let plain_fallback = runtime.layer_nodes2d.iter().any(|object| {
        object.sprite.is_some()
            && runtime
                .generator_nodes2d
                .get(object.index)
                .is_some_and(|node| {
                    let (texture, opacity) = crate::runtime_object_ops::active_texture_2d(node, "");
                    !texture.is_empty() || (opacity - 1.0).abs() > 1e-9
                })
    });
    if plain
        && baked2d.is_empty()
        && runtime.layer_nodes3d.is_empty()
        && !runtime.storyboard.has_active_spans()
        && !plain_fallback
    {
        return Ok(Cow::Borrowed(&runtime.storyboard));
    }
    // Validate/configure processing resources and make sure disk cache folders exist.
    let processing =
        osb_runtime::processing::ResolvedProcessing::resolve(&options.processing_settings());
    let _cache = osb_runtime::cache::CacheStore::new_with_enabled(
        options.disk_cache,
        &options.cache_directories,
        options.cache,
    )?;
    let pool = (options.multithreaded && processing.use_cpu && processing.cpu_workers > 1)
        .then(|| {
            rayon::ThreadPoolBuilder::new()
                .num_threads(processing.cpu_workers as usize)
                .build()
                .ok()
        })
        .flatten();
    let mut effective_options;
    let options = if options.multithreaded && !runtime.context.is_multithreaded() {
        effective_options = options.clone();
        effective_options.multithreaded = false;
        &effective_options
    } else {
        options
    };
    let sampling = crate::generate::bake_sampling(&runtime.sampling, options);
    let mut storyboard = runtime.storyboard.clone();
    // Plain layer sprites: apply any configured DOF/LOD fallback texture and
    // opacity multiplier to the backing storyboard sprite.
    for object in &runtime.layer_nodes2d {
        let Some(handle) = object.sprite else {
            continue;
        };
        let Some(node) = runtime.generator_nodes2d.get(object.index) else {
            continue;
        };
        let Some(sprite) = storyboard.sprite_mut_opt(handle) else {
            continue;
        };
        let base = node
            .sprite
            .as_ref()
            .map(|leaf| leaf.texture_path.clone())
            .filter(|texture| !texture.is_empty())
            .unwrap_or_else(|| sprite.texture_path.clone());
        let (texture, opacity) = crate::runtime_object_ops::active_texture_2d(node, &base);
        sprite.texture_path = texture;
        sprite.multiply_opacity(opacity);
    }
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
    let jobs2d: Vec<(LayerObject, &Node2d)> = baked2d
        .iter()
        .filter_map(|object| {
            let node = runtime.generator_nodes2d.get(object.index)?;
            Some((**object, node))
        })
        .collect();
    let jobs3d: Vec<(LayerObject, &Node3d)> = runtime
        .layer_nodes3d
        .iter()
        .filter_map(|object| {
            let node = runtime.generator_nodes3d.get(object.index)?;
            Some((*object, node))
        })
        .collect();
    let bake2d = |(object, node): &(LayerObject, &Node2d)| {
        bake_pending_2d(*object, node, options, &sampling)
    };
    let bake3d = |(object, node): &(LayerObject, &Node3d)| {
        bake_pending_3d(*object, node, options, &sampling)
    };
    let mut pending: Vec<PendingObject> = Vec::new();
    let results2d: Vec<Result<Option<PendingObject>, String>> = if options.multithreaded
        && processing.use_cpu
        && processing.cpu_workers > 1
        && jobs2d.len() > 1
    {
        use rayon::prelude::*;
        match &pool {
            Some(pool) => pool.install(|| jobs2d.par_iter().map(bake2d).collect()),
            None => jobs2d.par_iter().map(bake2d).collect(),
        }
    } else {
        jobs2d.iter().map(bake2d).collect()
    };
    for result in results2d {
        if let Some(pending_object) = result? {
            pending.push(pending_object);
        }
    }
    let results3d: Vec<Result<Option<PendingObject>, String>> = if options.multithreaded
        && processing.use_cpu
        && processing.cpu_workers > 1
        && jobs3d.len() > 1
    {
        use rayon::prelude::*;
        match &pool {
            Some(pool) => pool.install(|| jobs3d.par_iter().map(bake3d).collect()),
            None => jobs3d.par_iter().map(bake3d).collect(),
        }
    } else {
        jobs3d.iter().map(bake3d).collect()
    };
    for result in results3d {
        if let Some(pending_object) = result? {
            pending.push(pending_object);
        }
    }
    // Layer index -> sprite index -> start time: insert from the highest slot
    // down so lower slots keep their positions; objects sharing a slot keep
    // their creation order.
    let mut insertions: HashMap<usize, Vec<(usize, usize, Option<u64>)>> = HashMap::new();
    for &(layer, slot, order, id, _) in &pending {
        insertions.entry(layer).or_default().push((slot, order, id));
    }
    for items in insertions.values_mut() {
        items.sort_by(|a, b| a.0.cmp(&b.0).then(b.1.cmp(&a.1)));
    }
    let mut baked_identities: Vec<(usize, usize, Option<u64>)> = Vec::new();
    for (&layer, items) in &insertions {
        let mut smaller_slots = 0;
        let mut start = 0;
        while start < items.len() {
            let slot = items[start].0;
            let mut end = start + 1;
            while end < items.len() && items[end].0 == slot {
                end += 1;
            }
            for (rank, item) in items[start..end].iter().enumerate() {
                baked_identities.push((layer, slot + smaller_slots + rank, item.2));
            }
            smaller_slots += end - start;
            start = end;
        }
    }
    pending.sort_by(|a, b| a.0.cmp(&b.0).then(b.1.cmp(&a.1)).then(b.2.cmp(&a.2)));
    for (layer, slot, _, _id, sprites) in pending {
        let group = storyboard.group_mut(RuntimeLayerHandle(layer));
        let at = slot.min(group.sprites().len());
        group.insert_sprites(at, sprites);
    }
    identities = identities
        .into_iter()
        .map(|((layer, index), value)| {
            let shifted = insertions.get(&layer).map_or(index, |items| {
                index + items.iter().filter(|item| item.0 <= index).count()
            });
            ((layer, shifted), value)
        })
        .collect();
    for (layer, index, id) in baked_identities {
        identities.insert((layer, index), (id, true));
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
    let mut effective_options;
    let options = if options.multithreaded && !runtime.context.is_multithreaded() {
        effective_options = options.clone();
        effective_options.multithreaded = false;
        &effective_options
    } else {
        options
    };
    let processing =
        osb_runtime::processing::ResolvedProcessing::resolve(&options.processing_settings());
    let caching = options.cache;
    runtime
        .cache
        .configure(caching, options.disk_cache, &options.cache_directories)?;
    let cache_key = if caching {
        let input_state = snapshot_apply_state(runtime)?;
        Some(apply_generate_cache_key(options, &input_state))
    } else {
        None
    };
    if let Some(key) = &cache_key {
        if let Some(bytes) = runtime.cache.load(key) {
            if restore_apply_state(runtime, &bytes).is_ok() {
                return Ok(());
            }
        }
    }
    let context = crate::apply::ApplyContext::new(&runtime.sampling, options);
    let parallel = options.multithreaded && processing.use_cpu && processing.cpu_workers > 1;
    let pool = parallel
        .then(|| {
            rayon::ThreadPoolBuilder::new()
                .num_threads(processing.cpu_workers as usize)
                .build()
                .ok()
        })
        .flatten();
    // Keyframed 2D objects.
    let objects2d = std::mem::take(&mut runtime.layer_nodes2d);
    let mut prepared2d: Vec<PreparedLayer<'_, Node2d>> = Vec::with_capacity(objects2d.len());
    for object in objects2d {
        if object.sprite.is_some() {
            prepared2d.push(PreparedLayer::Plain(object));
            continue;
        }
        let Some(node) = runtime.generator_nodes2d.get(object.index) else {
            prepared2d.push(PreparedLayer::Drop);
            continue;
        };
        let (activity, identifier) = layer_range(runtime, object.layer);
        if layer_dropped(&identifier) {
            prepared2d.push(PreparedLayer::Drop);
            continue;
        }
        prepared2d.push(PreparedLayer::Work {
            object,
            node,
            activity,
        });
    }
    let work2d = prepared2d
        .iter()
        .filter(|item| matches!(item, PreparedLayer::Work { .. }))
        .count();
    let process2d = |item: &PreparedLayer<'_, Node2d>| -> ProcessedLayer<Node2d> {
        match item {
            PreparedLayer::Plain(object) => Ok(Some((*object, None))),
            PreparedLayer::Drop => Ok(None),
            PreparedLayer::Work {
                object,
                node,
                activity,
            } => {
                let Some(mut node) = crate::generate::filter_node(*node, options)? else {
                    return Ok(None);
                };
                crate::apply::apply_node2d(&mut node, &context, activity);
                Ok(Some((*object, Some(node))))
            }
        }
    };
    let results2d: Vec<ProcessedLayer<Node2d>> = if parallel && work2d > 1 {
        use rayon::prelude::*;
        match &pool {
            Some(pool) => pool.install(|| prepared2d.par_iter().map(process2d).collect()),
            None => prepared2d.par_iter().map(process2d).collect(),
        }
    } else {
        prepared2d.iter().map(process2d).collect()
    };
    drop(prepared2d);
    let mut kept2d = Vec::with_capacity(results2d.len());
    for result in results2d {
        match result? {
            Some((object, Some(node))) => {
                runtime.generator_nodes2d[object.index] = node;
                kept2d.push(object);
            }
            Some((object, None)) => kept2d.push(object),
            None => {}
        }
    }
    runtime.layer_nodes2d = kept2d;
    // Keyframed 3D objects.
    let objects3d = std::mem::take(&mut runtime.layer_nodes3d);
    let mut prepared3d: Vec<PreparedLayer<'_, Node3d>> = Vec::with_capacity(objects3d.len());
    for object in objects3d {
        let Some(node) = runtime.generator_nodes3d.get(object.index) else {
            prepared3d.push(PreparedLayer::Drop);
            continue;
        };
        let (activity, identifier) = layer_range(runtime, object.layer);
        if layer_dropped(&identifier) {
            prepared3d.push(PreparedLayer::Drop);
            continue;
        }
        prepared3d.push(PreparedLayer::Work {
            object,
            node,
            activity,
        });
    }
    let work3d = prepared3d
        .iter()
        .filter(|item| matches!(item, PreparedLayer::Work { .. }))
        .count();
    let process3d = |item: &PreparedLayer<'_, Node3d>| -> ProcessedLayer<Node3d> {
        match item {
            PreparedLayer::Plain(object) => Ok(Some((*object, None))),
            PreparedLayer::Drop => Ok(None),
            PreparedLayer::Work {
                object,
                node,
                activity,
            } => {
                let Some(mut node) = crate::generate::filter_node(*node, options)? else {
                    return Ok(None);
                };
                crate::apply::apply_node3d(&mut node, &context, activity);
                Ok(Some((*object, Some(node))))
            }
        }
    };
    let results3d: Vec<ProcessedLayer<Node3d>> = if parallel && work3d > 1 {
        use rayon::prelude::*;
        match &pool {
            Some(pool) => pool.install(|| prepared3d.par_iter().map(process3d).collect()),
            None => prepared3d.par_iter().map(process3d).collect(),
        }
    } else {
        prepared3d.iter().map(process3d).collect()
    };
    drop(prepared3d);
    let mut kept3d = Vec::with_capacity(results3d.len());
    for result in results3d {
        match result? {
            Some((object, Some(node))) => {
                runtime.generator_nodes3d[object.index] = node;
                kept3d.push(object);
            }
            Some((object, None)) => kept3d.push(object),
            None => {}
        }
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
    let mirror = |&(index, handle): &(usize, SpriteHandle)| {
        let commands =
            osb_api::storyboard::commands_to_wire(runtime.storyboard.sprite(handle).commands());
        (index, commands)
    };
    let mirrored: Vec<(usize, Vec<osb_api::StoryboardCommand>)> = if parallel && backed.len() > 1 {
        use rayon::prelude::*;
        backed.par_iter().map(mirror).collect()
    } else {
        backed.iter().map(mirror).collect()
    };
    for (index, commands) in mirrored {
        let Some(node) = runtime.generator_nodes2d.get_mut(index) else {
            continue;
        };
        if let Some(sprite) = node.sprite.as_mut() {
            sprite.commands = commands;
        }
        node.active_spans.clear();
    }
    if let Some(key) = &cache_key {
        let output_state = snapshot_apply_state(runtime)?;
        runtime.cache.store(key, &output_state)?;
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
