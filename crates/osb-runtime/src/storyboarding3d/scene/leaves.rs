#[allow(unused_imports)]
use super::*;

/// The traversal order of a node's children according to its sorter strategy.
pub(super) fn child_order(object: &dyn Object3d) -> Vec<usize> {
    let children = object.children();
    let mut order: Vec<usize> = (0..children.len()).collect();
    match object.sorter_type() {
        SorterType::Default => {
            let mut below = Vec::new();
            let mut above = Vec::new();
            for (index, child) in children.iter().enumerate() {
                if child.draws_below_parent() {
                    below.push(index);
                } else {
                    above.push(index);
                }
            }
            below.extend(above);
            below
        }
        SorterType::ByIndex => {
            order.sort_by(|a, b| {
                children[*b]
                    .sort_index()
                    .partial_cmp(&children[*a].sort_index())
                    .unwrap_or(std::cmp::Ordering::Equal)
            });
            order
        }
        SorterType::ByIndexReversed => {
            order.sort_by(|a, b| {
                children[*a]
                    .sort_index()
                    .partial_cmp(&children[*b].sort_index())
                    .unwrap_or(std::cmp::Ordering::Equal)
            });
            order
        }
        SorterType::First2dThen3d => {
            order.sort_by_key(|index| children[*index].was_3d());
            order
        }
        SorterType::First3dThen2d => {
            order.sort_by_key(|index| !children[*index].was_3d());
            order
        }
    }
}

pub(super) fn child_inherited_layer(
    object: &dyn Object3d,
    inherited: Option<OsbLayer>,
) -> Option<OsbLayer> {
    if object.children_inherit_layer() {
        object.layer().or(inherited)
    } else {
        None
    }
}

/// Collects every sprite leaf's identity, in traversal order.
pub(super) fn collect_leaves(
    object: &dyn Object3d,
    inherited: Option<OsbLayer>,
    out: &mut Vec<LeafMeta>,
) {
    let first = out.len();
    collect_object_leaves(object, inherited, out);
    let node = object.base_node();
    if !node.active_spans.is_empty() {
        for leaf in &mut out[first..] {
            leaf.activity = leaf.activity.within(&node.active_spans);
        }
    }
}

pub(super) fn collect_object_leaves(
    object: &dyn Object3d,
    inherited: Option<OsbLayer>,
    out: &mut Vec<LeafMeta>,
) {
    let emit_own = |out: &mut Vec<LeafMeta>| {
        let start = out.len();
        object.leaves(out);
        if inherited.is_some() {
            for leaf in &mut out[start..] {
                if leaf.osb_layer.is_none() {
                    leaf.osb_layer = inherited;
                }
            }
        }
    };
    let child_layer = child_inherited_layer(object, inherited);
    let order = child_order(object);
    if object.sorter_type() == SorterType::Default {
        for &index in &order {
            if object.children()[index].draws_below_parent() {
                collect_leaves(object.children()[index].as_ref(), child_layer, out);
            }
        }
        emit_own(out);
        for &index in &order {
            if !object.children()[index].draws_below_parent() {
                collect_leaves(object.children()[index].as_ref(), child_layer, out);
            }
        }
    } else {
        if !object.is_scene() && !object.is_camera() {
            emit_own(out);
        }
        for &index in &order {
            collect_leaves(object.children()[index].as_ref(), child_layer, out);
        }
    }
}

/// Samples every sprite leaf's state at `time`, in traversal order.
pub(super) fn sample_object(
    object: &dyn Object3d,
    time: f64,
    animation_start: f64,
    camera: &CameraState,
    parent: &Object3dState,
    out: &mut Vec<SpriteState>,
) {
    let state = state_of(object, time, parent);
    let order = child_order(object);
    if object.sorter_type() == SorterType::Default {
        for &index in &order {
            if object.children()[index].draws_below_parent() {
                sample_object(
                    object.children()[index].as_ref(),
                    time,
                    animation_start,
                    camera,
                    &state,
                    out,
                );
            }
        }
        object.sample(time, animation_start, camera, &state, out);
        for &index in &order {
            if !object.children()[index].draws_below_parent() {
                sample_object(
                    object.children()[index].as_ref(),
                    time,
                    animation_start,
                    camera,
                    &state,
                    out,
                );
            }
        }
    } else {
        if !object.is_scene() && !object.is_camera() {
            object.sample(time, animation_start, camera, &state, out);
        }
        for &index in &order {
            sample_object(
                object.children()[index].as_ref(),
                time,
                animation_start,
                camera,
                &state,
                out,
            );
        }
    }
}
