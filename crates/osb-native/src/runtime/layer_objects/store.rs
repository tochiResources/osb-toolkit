#[allow(unused_imports)]
use super::*;

/// The sample step, in milliseconds, used to turn easings keyframes cannot carry
/// into linear keyframes.
pub(super) const EASING_STEP: f64 = 16.0;

// -- storing ---------------------------------------------------------------

pub(super) fn assign_ids2d(
    node: &mut Node2d,
    next: &mut u64,
    index: &mut HashMap<u64, usize>,
    root: usize,
) {
    *next += 1;
    node.id = Some(*next);
    index.insert(*next, root);
    for child in &mut node.children {
        assign_ids2d(child, next, index, root);
    }
}

pub(super) fn assign_ids3d(
    node: &mut Node3d,
    next: &mut u64,
    index: &mut HashMap<u64, usize>,
    root: usize,
) {
    *next += 1;
    node.id = Some(*next);
    index.insert(*next, root);
    for child in &mut node.children {
        assign_ids3d(child, next, index, root);
    }
}

/// Stores a 2D value (not bound to a layer) and returns it with its ids and index.
pub(crate) fn store_value2d(runtime: &mut OsbTKRuntime, mut node: Node2d) -> Node2d {
    let root = runtime.generator_nodes2d.len();
    assign_ids2d(
        &mut node,
        &mut runtime.next_object_id,
        &mut runtime.node_index2d,
        root,
    );
    node.reindex(root);
    runtime.generator_nodes2d.push(node.clone());
    node
}

/// Stores a 3D value (not bound to a layer) and returns it with its ids and index.
pub(crate) fn store_value3d(runtime: &mut OsbTKRuntime, mut node: Node3d) -> Node3d {
    let root = runtime.generator_nodes3d.len();
    assign_ids3d(
        &mut node,
        &mut runtime.next_object_id,
        &mut runtime.node_index3d,
        root,
    );
    node.reindex(root);
    runtime.generator_nodes3d.push(node.clone());
    node
}

/// Whether a 2D node is a plain sprite or animation: a sprite leaf with no
/// transform, timeline or children.
pub(super) fn is_plain_sprite(node: &Node2d) -> bool {
    node.sprite.is_some()
        && node.transform.is_none()
        && node.timeline.is_none()
        && node.children.is_empty()
}

pub(super) fn layer_sprite_count(runtime: &OsbTKRuntime, layer: usize) -> usize {
    runtime
        .storyboard
        .layer_by_handle(RuntimeLayerHandle(layer))
        .map(|layer| layer.sprites().len())
        .unwrap_or(0)
}

/// Stores a 2D object created on storyboard layer `layer`.
pub(crate) fn store_layer_object2d(
    runtime: &mut OsbTKRuntime,
    layer: usize,
    mut node: Node2d,
) -> Node2d {
    let effects = super::super::effects::effective_layer_effects(runtime, layer);
    super::super::effects::apply_node2d_effects_public(&mut node, &effects);
    let node = store_value2d(runtime, node);
    let slot = layer_sprite_count(runtime, layer);
    let order = runtime.layer_nodes2d.len() + runtime.layer_nodes3d.len();
    let sprite = if is_plain_sprite(&node) {
        node.sprite.as_ref().map(|sprite| {
            let target = RuntimeLayerHandle(layer);
            let handle = match sprite.frames {
                Some(frames) => runtime.storyboard.create_animation(
                    target,
                    sprite.texture_path.clone(),
                    frames,
                    sprite.frame_delay.unwrap_or(0.0),
                    sprite.loop_type.unwrap_or_default(),
                    sprite.origin,
                    osb_runtime::math::Vec2::new(320.0, 240.0),
                ),
                None => runtime.storyboard.create_sprite(
                    target,
                    sprite.texture_path.clone(),
                    sprite.origin,
                ),
            };
            if sprite.additive == Some(true) {
                runtime.storyboard.sprite_mut(handle).additive = true;
            }
            handle
        })
    } else {
        None
    };
    runtime.layer_nodes2d.push(LayerObject {
        layer,
        index: node.index,
        sprite,
        slot,
        order,
    });
    if let (Some(id), Some(handle)) = (node.id, sprite) {
        runtime.backing_sprites.insert(id, handle);
    }
    node
}

/// Stores a 3D object created on storyboard layer `layer`.
pub(crate) fn store_layer_object3d(
    runtime: &mut OsbTKRuntime,
    layer: usize,
    mut node: Node3d,
) -> Node3d {
    let effects = super::super::effects::effective_layer_effects(runtime, layer);
    super::super::effects::apply_node3d_effects_public(&mut node, &effects);
    let node = store_value3d(runtime, node);
    let slot = layer_sprite_count(runtime, layer);
    let order = runtime.layer_nodes2d.len() + runtime.layer_nodes3d.len();
    runtime.layer_nodes3d.push(LayerObject {
        layer,
        index: node.index,
        sprite: None,
        slot,
        order,
    });
    node
}

// -- lookup ----------------------------------------------------------------

pub(super) fn find2d(node: &mut Node2d, id: u64) -> Option<&mut Node2d> {
    if node.id == Some(id) {
        return Some(node);
    }
    for child in node.children.iter_mut() {
        if let Some(found) = find2d(child, id) {
            return Some(found);
        }
    }
    None
}

pub(super) fn stored2d(runtime: &mut OsbTKRuntime, id: u64) -> Option<&mut Node2d> {
    let root = runtime.node_index2d.get(&id).copied()?;
    runtime
        .generator_nodes2d
        .get_mut(root)
        .and_then(|node| find2d(node, id))
}

pub(super) fn find3d(node: &mut Node3d, id: u64) -> Option<&mut Node3d> {
    if node.id == Some(id) {
        return Some(node);
    }
    for child in node.children.iter_mut() {
        if let Some(found) = find3d(child, id) {
            return Some(found);
        }
    }
    None
}

pub(super) fn stored3d(runtime: &mut OsbTKRuntime, id: u64) -> Option<&mut Node3d> {
    let root = runtime.node_index3d.get(&id).copied()?;
    runtime
        .generator_nodes3d
        .get_mut(root)
        .and_then(|node| find3d(node, id))
}

/// The storyboard sprite backing the stored 2D object `id`, when it is a plain sprite.
pub(super) fn backing_sprite(runtime: &OsbTKRuntime, id: u64) -> Option<SpriteHandle> {
    let handle = runtime.backing_sprites.get(&id).copied()?;
    let layer = runtime
        .storyboard
        .layer_by_handle(RuntimeLayerHandle(handle.layer))?;
    layer.sprites().get(handle.sprite)?;
    Some(handle)
}

/// `2` or `3` for the object tags a stored value can be passed to.
pub(crate) fn object_dimension(tag: &str) -> Option<u8> {
    match tag {
        "Object2d" | "Node2d" | "Sprite2d" | "Animation2d" | "Line2d" | "Triangle2d" | "Mesh2d" => {
            Some(2)
        }
        "Object3d" | "Node3d" | "Sprite3d" | "Animation3d" | "Line3d" | "Triangle3d" | "Mesh3d" => {
            Some(3)
        }
        _ => None,
    }
}

/// The field holding the object value (`object`, or `node` for state queries).
pub(super) fn object_field(value: &Value) -> Option<&'static str> {
    ["object", "node"]
        .into_iter()
        .find(|field| value.get(*field).is_some_and(Value::is_object))
}

pub(super) fn object_id(value: &Value) -> Option<u64> {
    value.get(object_field(value)?)?.get("id")?.as_u64()
}
