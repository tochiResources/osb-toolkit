#[allow(unused_imports)]
use super::*;

/// What [`route`] did with a request.
pub(crate) enum Routed {
    /// The request was answered from the stored object.
    Done(String),
    /// The request continues to the regular operations (with the stored object
    /// substituted for a stale client value).
    Continue(Value),
}

fn object_exists(runtime: &OsbTKRuntime, dimension: u8, id: u64) -> bool {
    if dimension == 2 {
        runtime.node_index2d.contains_key(&id)
    } else {
        runtime.node_index3d.contains_key(&id)
    }
}

/// Routes an object operation on a stored value: commands update the stored
/// object; every other operation reads the stored object instead of the client's copy.
pub(crate) fn route(runtime: &mut OsbTKRuntime, op: &str, value: Value) -> Routed {
    let Some((tag, name)) = op.split_once('.') else {
        return Routed::Continue(value);
    };
    let Some(dimension) = object_dimension(tag) else {
        return Routed::Continue(value);
    };
    let Some(id) = object_id(&value) else {
        return Routed::Continue(value);
    };
    if !object_exists(runtime, dimension, id) {
        return Routed::Continue(value);
    }
    if is_command(name) {
        let result = if dimension == 2 {
            command2d(runtime, id, name, &value)
        } else {
            command3d(runtime, id, name, &value)
        };
        return Routed::Done(match result {
            Ok(()) => to_json(&OkResult { ok: true }),
            Err(error) => error_json(&format!("{op}: {error}")),
        });
    }
    let mut value = value;
    match name {
        "setName" => {
            let name = value
                .get("name")
                .and_then(Value::as_str)
                .map(str::to_string);
            if dimension == 2 {
                if let Some(node) = stored2d(runtime, id) {
                    node.name = name;
                }
            } else if let Some(node) = stored3d(runtime, id) {
                node.name = name;
            }
            Routed::Done(to_json(&OkResult { ok: true }))
        }
        "startLoopGroup" | "startTriggerGroup" | "endGroup" | "commands" | "commandStats"
        | "clearAllCommands" | "clearCommands" => {
            Routed::Done(sprite_operation(runtime, dimension, id, op, name, &value))
        }
        _ => {
            // Any other operation reads the stored object instead of the stale
            // client copy; sync a plain sprite's command mirror only here.
            if dimension == 2 {
                if let Some(handle) = backing_sprite(runtime, id) {
                    mirror_sprite_commands(runtime, id, handle);
                }
            }
            let stored = if dimension == 2 {
                stored2d(runtime, id).map(|node| serde_json::to_value(&*node))
            } else {
                stored3d(runtime, id).map(|node| serde_json::to_value(&*node))
            };
            let Some(Ok(stored)) = stored else {
                return Routed::Continue(value);
            };
            if let Some(field) = object_field(&value) {
                value[field] = stored;
            }
            match name {
                "addChild" | "addChildren" | "removeChild" | "removeChildren" => {
                    Routed::Done(update_children(runtime, dimension, id, op, &value))
                }
                "configure" => match configure_stored(runtime, dimension, id, &value) {
                    Ok(value) => Routed::Continue(value),
                    Err(error) => Routed::Done(error_json(&format!("{op}: {error}"))),
                },
                _ => Routed::Continue(value),
            }
        }
    }
}

/// Applies a `configure` request to the stored object `id` (and to the sprite
/// backing a plain layer sprite), returning the request with the updated object
/// so the operation answers with its information.
pub(super) fn configure_stored(
    runtime: &mut OsbTKRuntime,
    dimension: u8,
    id: u64,
    value: &Value,
) -> Result<Value, String> {
    let mut value = value.clone();
    if dimension == 2 {
        let configured: Node2d =
            serde_json::from_value(crate::runtime_object_ops::configure_2d(&value)?)
                .map_err(|error| error.to_string())?;
        if let Some(handle) = backing_sprite(runtime, id) {
            let sprite = runtime.storyboard.sprite_mut(handle);
            sprite.active_spans = configured.active_spans.clone();
            sprite.name = configured.name.clone().unwrap_or_default();
            if let Some(texture) = configured
                .sprite
                .as_ref()
                .map(|leaf| leaf.texture_path.as_str())
                .filter(|texture| !texture.is_empty())
            {
                sprite.texture_path = texture.to_string();
            }
        }
        let stored = stored2d(runtime, id).ok_or("unknown object id")?;
        *stored = configured;
        if let Some(field) = object_field(&value) {
            value[field] = serde_json::to_value(&*stored).map_err(|error| error.to_string())?;
        }
    } else {
        let configured: Node3d =
            serde_json::from_value(crate::runtime_object_ops::configure_3d(&value)?)
                .map_err(|error| error.to_string())?;
        let stored = stored3d(runtime, id).ok_or("unknown object id")?;
        *stored = configured;
        if let Some(field) = object_field(&value) {
            value[field] = serde_json::to_value(&*stored).map_err(|error| error.to_string())?;
        }
    }
    Ok(value)
}

pub(super) fn is_command(name: &str) -> bool {
    matches!(
        name,
        "command"
            | "move"
            | "moveX"
            | "moveY"
            | "moveZ"
            | "scale"
            | "scaleVec"
            | "scaleX"
            | "scaleY"
            | "scaleZ"
            | "rotate"
            | "rotateX"
            | "rotateY"
            | "rotateZ"
            | "orientation"
            | "anchor"
            | "anchorX"
            | "anchorY"
            | "anchorZ"
            | "fade"
            | "color"
            | "colorHsb"
            | "parameter"
            | "additive"
            | "flipH"
            | "flipV"
    )
}

/// Loop/trigger groups, command lists and clearing, which only a plain sprite
/// (backed by a storyboard sprite) has.
pub(super) fn sprite_operation(
    runtime: &mut OsbTKRuntime,
    dimension: u8,
    id: u64,
    op: &str,
    name: &str,
    value: &Value,
) -> String {
    let sprite = if dimension == 2 {
        backing_sprite(runtime, id)
    } else {
        None
    };
    let Some(handle) = sprite else {
        return match name {
            "commands" | "commandStats" => error_json(&format!(
                "{op}: only a plain sprite or animation created on a layer has storyboard commands"
            )),
            "clearAllCommands" | "clearCommands" => to_json(&BoolResult { value: false }),
            _ => error_json(&format!(
                "{op}: loop and trigger groups need a plain sprite or animation created on a `Layer2d`"
            )),
        };
    };
    let mut request = value.clone();
    request["layer"] = json!(handle.layer);
    request["sprite"] = json!(handle.sprite);
    match name {
        "startLoopGroup" => super::super::start_loop_group(runtime, &request),
        "startTriggerGroup" => super::super::start_trigger_group(runtime, &request),
        "endGroup" => super::super::end_group(runtime, &request),
        "commands" => super::super::sprite_commands(runtime, &request),
        "commandStats" => super::super::sprite_command_stats(runtime, &request),
        "clearAllCommands" => super::super::sprite_clear_all_commands(runtime, &request),
        _ => super::super::sprite_clear_commands(runtime, &request),
    }
}

/// Copies a backing sprite's commands onto its stored node, so value queries see them.
pub(super) fn mirror_sprite_commands(runtime: &mut OsbTKRuntime, id: u64, handle: SpriteHandle) {
    let commands =
        osb_api::storyboard::commands_to_wire(runtime.storyboard.sprite(handle).commands());
    if let Some(sprite) = stored2d(runtime, id).and_then(|node| node.sprite.as_mut()) {
        sprite.commands = commands;
    }
}

/// `addChild`/`removeChild` on a stored object: the regular operation's result
/// replaces the stored object, keeping its id; new children get ids.
pub(super) fn update_children(
    runtime: &mut OsbTKRuntime,
    dimension: u8,
    id: u64,
    op: &str,
    value: &Value,
) -> String {
    let response = match crate::runtime_object_ops::dispatch(op, value) {
        Some(response) => response,
        None => return error_json(&format!("{op}: unsupported operation")),
    };
    if dimension == 2 {
        if let Ok(mut updated) = serde_json::from_str::<Node2d>(&response) {
            let root = runtime.node_index2d.get(&id).copied().unwrap_or(0);
            let mut next = runtime.next_object_id;
            for child in &mut updated.children {
                if child.id.is_none() {
                    assign_ids2d(child, &mut next, &mut runtime.node_index2d, root);
                }
            }
            runtime.next_object_id = next;
            let stored = stored2d(runtime, id).map(|node| {
                let index = node.index;
                updated.id = Some(id);
                updated.index = index;
                updated.reindex_children();
                *node = updated.clone();
                index
            });
            if stored.is_some() {
                runtime.node_index2d.insert(id, root);
                return to_json(&updated);
            }
        }
    } else if let Ok(mut updated) = serde_json::from_str::<Node3d>(&response) {
        let root = runtime.node_index3d.get(&id).copied().unwrap_or(0);
        let mut next = runtime.next_object_id;
        for child in &mut updated.children {
            if child.id.is_none() {
                assign_ids3d(child, &mut next, &mut runtime.node_index3d, root);
            }
        }
        runtime.next_object_id = next;
        let stored = stored3d(runtime, id).map(|node| {
            updated.id = Some(id);
            updated.index = node.index;
            *node = updated.clone();
            node.index
        });
        if stored.is_some() {
            runtime.node_index3d.insert(id, root);
            if op.ends_with(".addChild") || op.ends_with(".addChildren") {
                let mut added_ids = std::collections::HashSet::new();
                for child in &updated.children {
                    collect_node3d_ids(child, &mut added_ids);
                }
                for child_id in &added_ids {
                    runtime.node_index3d.insert(*child_id, root);
                }
                // A layer object attached under another node is baked with that
                // node's hierarchy, not again as a standalone layer object.
                let objects = std::mem::take(&mut runtime.layer_nodes3d);
                let nodes = &runtime.generator_nodes3d;
                runtime.layer_nodes3d = objects
                    .into_iter()
                    .filter(|object| {
                        nodes
                            .get(object.index)
                            .and_then(|node| node.id)
                            .is_none_or(|node_id| !added_ids.contains(&node_id))
                    })
                    .collect();
            }
            return to_json(&updated);
        }
    }
    response
}

fn collect_node3d_ids(node: &Node3d, ids: &mut std::collections::HashSet<u64>) {
    if let Some(id) = node.id {
        ids.insert(id);
    }
    for child in &node.children {
        collect_node3d_ids(child, ids);
    }
}
