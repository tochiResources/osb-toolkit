#[allow(unused_imports)]
use super::*;

use osb_api::{Effect, EffectsResult};

/// Extract the storyboard layer handle from an effect request: either the raw
/// `layer` handle on `EffectLayer` or the bound `layer.layer` handle on
/// `EffectLayer2d`/`EffectLayer3d`.
fn effect_layer_handle(value: &Value) -> Option<usize> {
    let layer = value.get("layer")?;
    if let Some(handle) = layer.as_u64() {
        return Some(handle as usize);
    }
    layer.get("layer")?.as_u64().map(|handle| handle as usize)
}

fn parse_effect(value: &Value) -> Result<Effect, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

fn effects_json(effects: &[osb_runtime::storyboarding::StoryboardEffect]) -> Vec<Effect> {
    effects.iter().map(Effect::from).collect()
}

/// The effects inherited by handle from its ancestor groups and its own layer.
pub(super) fn effective_layer_effects(
    runtime: &OsbTKRuntime,
    handle: usize,
) -> Vec<osb_runtime::storyboarding::StoryboardEffect> {
    let handles = runtime.storyboard.layer_handles();
    let mut ancestors = Vec::new();
    let mut current = Some(handle);
    while let Some(id) = current {
        let Some((_, layer)) = handles.iter().find(|(candidate, _)| candidate.0 == id) else {
            break;
        };
        ancestors.push(layer);
        current = layer.parent();
    }
    let mut effects = Vec::new();
    for layer in ancestors.into_iter().rev() {
        effects.extend(layer.effects().iter().cloned());
    }
    effects
}

/// Refresh every sprite and stored node with its layer's effective effects.
pub(super) fn refresh_effects(runtime: &mut OsbTKRuntime) {
    let ids: Vec<usize> = runtime
        .storyboard
        .layer_handles()
        .into_iter()
        .map(|(handle, _)| handle.0)
        .collect();
    let updates: Vec<(usize, Vec<osb_runtime::storyboarding::StoryboardEffect>)> = ids
        .into_iter()
        .map(|handle| (handle, effective_layer_effects(runtime, handle)))
        .collect();
    for (handle, effects) in &updates {
        for sprite in runtime
            .storyboard
            .group_mut(RuntimeLayerHandle(*handle))
            .sprites_mut()
            .iter_mut()
        {
            sprite.effects = effects.clone();
        }
    }
    let objects2d: Vec<(usize, usize)> = runtime
        .layer_nodes2d
        .iter()
        .map(|object| (object.layer, object.index))
        .collect();
    for (layer, index) in objects2d {
        let Some((_, effects)) = updates.iter().find(|(handle, _)| *handle == layer) else {
            continue;
        };
        if let Some(node) = runtime.generator_nodes2d.get_mut(index) {
            apply_node2d_effects(node, effects);
        }
    }
    let objects3d: Vec<(usize, usize)> = runtime
        .layer_nodes3d
        .iter()
        .map(|object| (object.layer, object.index))
        .collect();
    for (layer, index) in objects3d {
        let Some((_, effects)) = updates.iter().find(|(handle, _)| *handle == layer) else {
            continue;
        };
        if let Some(node) = runtime.generator_nodes3d.get_mut(index) {
            apply_node3d_effects(node, effects);
        }
    }
}

pub(crate) fn apply_node2d_effects_public(
    node: &mut osb_api::Node2d,
    effects: &[osb_runtime::storyboarding::StoryboardEffect],
) {
    apply_node2d_effects(node, effects);
}

pub(crate) fn apply_node3d_effects_public(
    node: &mut osb_api::Node3d,
    effects: &[osb_runtime::storyboarding::StoryboardEffect],
) {
    apply_node3d_effects(node, effects);
}

fn apply_node2d_effects(
    node: &mut osb_api::Node2d,
    effects: &[osb_runtime::storyboarding::StoryboardEffect],
) {
    node.effects = effects.iter().map(Effect::from).collect();
    for child in &mut node.children {
        apply_node2d_effects(child, effects);
    }
}

fn apply_node3d_effects(
    node: &mut osb_api::Node3d,
    effects: &[osb_runtime::storyboarding::StoryboardEffect],
) {
    node.effects = effects.iter().map(Effect::from).collect();
    for child in &mut node.children {
        apply_node3d_effects(child, effects);
    }
    if let Some(scene) = node.scene2d.as_mut() {
        apply_node2d_effects(&mut scene.root, effects);
    }
}

fn layer_effects(runtime: &OsbTKRuntime, handle: usize) -> Option<Vec<Effect>> {
    runtime
        .storyboard
        .layer_handles()
        .into_iter()
        .find(|(candidate, _)| candidate.0 == handle)
        .map(|(_, layer)| effects_json(layer.effects()))
}

/// `EffectLayer.addEffect` / `EffectLayer2d.addEffect` / `EffectLayer3d.addEffect`.
pub(super) fn add_effect(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = effect_layer_handle(value) else {
        return error_json("addEffect requires a `layer`");
    };
    let Some(effect_value) = value.get("effect") else {
        return error_json("addEffect requires an `effect`");
    };
    let effect: osb_runtime::storyboarding::StoryboardEffect = match parse_effect(effect_value) {
        Ok(effect) => effect.into(),
        Err(error) => return error_json(&error),
    };
    let index = value
        .get("index")
        .and_then(Value::as_u64)
        .map(|i| i as usize);
    if !runtime
        .storyboard
        .layer_handles()
        .iter()
        .any(|(candidate, _)| candidate.0 == handle)
    {
        return error_json(&format!("addEffect: unknown layer handle {handle}"));
    }
    let target = runtime.storyboard.group_mut(RuntimeLayerHandle(handle));
    let stored = match index {
        Some(index) if index <= target.effects().len() => {
            target.effects_mut().insert(index, effect.clone());
            effect
        }
        _ => {
            target.add_effect(effect.clone());
            effect
        }
    };
    refresh_effects(runtime);
    to_json(&Effect::from(&stored))
}

/// `EffectLayer.addEffects` / `EffectLayer2d.addEffects` / `EffectLayer3d.addEffects`.
pub(super) fn add_effects(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = effect_layer_handle(value) else {
        return error_json("addEffects requires a `layer`");
    };
    let Some(values) = value.get("effects").and_then(Value::as_array) else {
        return error_json("addEffects requires an `effects` list");
    };
    let mut effects = Vec::with_capacity(values.len());
    for item in values {
        match parse_effect(item) {
            Ok(effect) => effects.push(osb_runtime::storyboarding::StoryboardEffect::from(effect)),
            Err(error) => return error_json(&error),
        }
    }
    if !runtime
        .storyboard
        .layer_handles()
        .iter()
        .any(|(candidate, _)| candidate.0 == handle)
    {
        return error_json(&format!("addEffects: unknown layer handle {handle}"));
    }
    runtime
        .storyboard
        .group_mut(RuntimeLayerHandle(handle))
        .add_effects(effects);
    refresh_effects(runtime);
    let list = layer_effects(runtime, handle).unwrap_or_default();
    to_json(&EffectsResult { effects: list })
}

/// `EffectLayer.removeEffect` / `EffectLayer2d.removeEffect` / `EffectLayer3d.removeEffect`.
pub(super) fn remove_effect(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = effect_layer_handle(value) else {
        return error_json("removeEffect requires a `layer`");
    };
    let Some(index) = value
        .get("index")
        .and_then(Value::as_u64)
        .map(|i| i as usize)
    else {
        return error_json("removeEffect requires an `index`");
    };
    if !runtime
        .storyboard
        .layer_handles()
        .iter()
        .any(|(candidate, _)| candidate.0 == handle)
    {
        return error_json(&format!("removeEffect: unknown layer handle {handle}"));
    }
    match runtime
        .storyboard
        .group_mut(RuntimeLayerHandle(handle))
        .remove_effect(index)
    {
        Some(effect) => {
            refresh_effects(runtime);
            to_json(&Effect::from(&effect))
        }
        None => error_json(&format!("removeEffect: no effect at index {index}")),
    }
}

/// `EffectLayer.removeEffects` / `EffectLayer2d.removeEffects` / `EffectLayer3d.removeEffects`.
pub(super) fn remove_effects(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = effect_layer_handle(value) else {
        return error_json("removeEffects requires a `layer`");
    };
    let Some(indexes) = value.get("indexes").and_then(Value::as_array) else {
        return error_json("removeEffects requires an `indexes` list");
    };
    let indexes: Vec<usize> = indexes
        .iter()
        .filter_map(Value::as_u64)
        .map(|index| index as usize)
        .collect();
    if !runtime
        .storyboard
        .layer_handles()
        .iter()
        .any(|(candidate, _)| candidate.0 == handle)
    {
        return error_json(&format!("removeEffects: unknown layer handle {handle}"));
    }
    let removed = runtime
        .storyboard
        .group_mut(RuntimeLayerHandle(handle))
        .remove_effects(&indexes);
    refresh_effects(runtime);
    to_json(&EffectsResult {
        effects: effects_json(&removed),
    })
}

/// `EffectLayer.getEffect` / `EffectLayer2d.getEffect` / `EffectLayer3d.getEffect`.
pub(super) fn get_effect(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = effect_layer_handle(value) else {
        return error_json("getEffect requires a `layer`");
    };
    let Some(index) = value
        .get("index")
        .and_then(Value::as_u64)
        .map(|i| i as usize)
    else {
        return error_json("getEffect requires an `index`");
    };
    let Some((_, layer)) = runtime
        .storyboard
        .layer_handles()
        .into_iter()
        .find(|(candidate, _)| candidate.0 == handle)
    else {
        return error_json(&format!("getEffect: unknown layer handle {handle}"));
    };
    match layer.get_effect(index) {
        Some(effect) => to_json(&Effect::from(effect)),
        None => error_json(&format!("getEffect: no effect at index {index}")),
    }
}

/// `EffectLayer.getEffects` / `EffectLayer2d.getEffects` / `EffectLayer3d.getEffects`.
pub(super) fn get_effects(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = effect_layer_handle(value) else {
        return error_json("getEffects requires a `layer`");
    };
    let Some(effects) = layer_effects(runtime, handle) else {
        return error_json(&format!("getEffects: unknown layer handle {handle}"));
    };
    to_json(&EffectsResult { effects })
}

/// `StoryboardObjectGenerator.createEffectLayer` / `getEffectLayer`.
pub(super) fn create_effect_layer(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::EffectLayerCreateRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let layer_request = osb_api::LayerHandleRequest {
        name: request.name,
        index: request.index,
        osb_layer: request.osb_layer,
        layer_handle: request.layer_handle,
    };
    let handle = match lookup_layer(runtime, &layer_request) {
        Ok(handle) => handle,
        Err(error) => return error_response(format!("createEffectLayer: {error}")),
    };
    let Some((_, layer)) = runtime
        .storyboard
        .layer_handles()
        .into_iter()
        .find(|(candidate, _)| candidate.0 == handle)
    else {
        return error_response(format!("createEffectLayer: unknown layer handle {handle}"));
    };
    to_json(&osb_api::EffectLayer {
        layer: handle,
        name: layer.identifier().to_string(),
        osb_layer: layer.osb_layer(),
        effects: effects_json(layer.effects()),
    })
}

/// `StoryboardObjectGenerator.createEffectLayer2d` / `getEffectLayer2d`.
pub(super) fn create_effect_layer2d(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::EffectLayerCreateRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let layer_request = osb_api::LayerHandleRequest {
        name: request.name,
        index: request.index,
        osb_layer: request.osb_layer,
        layer_handle: request.layer_handle,
    };
    let handle = match lookup_layer(runtime, &layer_request) {
        Ok(handle) => handle,
        Err(error) => return error_response(format!("createEffectLayer2d: {error}")),
    };
    let Some((_, layer)) = runtime
        .storyboard
        .layer_handles()
        .into_iter()
        .find(|(candidate, _)| candidate.0 == handle)
    else {
        return error_response(format!(
            "createEffectLayer2d: unknown layer handle {handle}"
        ));
    };
    to_json(&osb_api::Layer2d {
        layer: handle,
        name: layer.identifier().to_string(),
        osb_layer: layer.osb_layer(),
        effects: effects_json(layer.effects()),
    })
}

/// `StoryboardObjectGenerator.createEffectLayer3d` / `getEffectLayer3d`.
pub(super) fn create_effect_layer3d(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::EffectLayerCreateRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let layer_request = osb_api::LayerHandleRequest {
        name: request.name,
        index: request.index,
        osb_layer: request.osb_layer,
        layer_handle: request.layer_handle,
    };
    let handle = match lookup_layer(runtime, &layer_request) {
        Ok(handle) => handle,
        Err(error) => return error_response(format!("createEffectLayer3d: {error}")),
    };
    let Some((_, layer)) = runtime
        .storyboard
        .layer_handles()
        .into_iter()
        .find(|(candidate, _)| candidate.0 == handle)
    else {
        return error_response(format!(
            "createEffectLayer3d: unknown layer handle {handle}"
        ));
    };
    to_json(&osb_api::Layer3d {
        layer: handle,
        name: layer.identifier().to_string(),
        osb_layer: layer.osb_layer(),
        effects: effects_json(layer.effects()),
    })
}
