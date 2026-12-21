//! Detection and timing for automatic CPU texture-frame baking of layers
//! whose effects, masks, operators or animated properties cannot be expressed
//! as osu! storyboard commands.

use crate::after_effects::{AeEffect, AeItem, AeLayer, AeLayerType};

use super::ae_bake::AeBakeReport;
use super::after_effects::AeStoryboardOptions;

fn keyed_animation(value: &serde_json::Value) -> bool {
    match value {
        serde_json::Value::Array(items) => {
            if items.len() > 1
                && items.iter().all(|item| {
                    item.as_object()
                        .is_some_and(|map| map.contains_key("time") && map.contains_key("value"))
                })
            {
                return true;
            }
            items.iter().any(keyed_animation)
        }
        serde_json::Value::Object(map) => map.values().any(keyed_animation),
        _ => false,
    }
}

pub(super) fn effect_animated(effect: &AeEffect) -> bool {
    let map_animated = |value: &Option<serde_json::Value>| {
        value
            .as_ref()
            .and_then(serde_json::Value::as_object)
            .is_some_and(|map| map.values().any(keyed_animation))
    };
    let definitions = effect
        .param_definitions
        .as_ref()
        .and_then(serde_json::Value::as_array)
        .is_some_and(|items| {
            items.iter().any(|item| {
                item.get("animated")
                    .and_then(serde_json::Value::as_bool)
                    .unwrap_or(false)
                    || item.get("value").is_some_and(keyed_animation)
            })
        });
    map_animated(&effect.params) || map_animated(&effect.defaults) || definitions
}

pub(super) fn enabled_effects(layer: &AeLayer) -> bool {
    layer.effects_enabled && layer.effects.iter().any(|effect| effect.enabled)
}

pub(super) fn adjustment_layers<'a>(comp: &'a AeItem, layer: &AeLayer) -> Vec<&'a AeLayer> {
    comp.layers
        .iter()
        .filter(|candidate| {
            candidate.id != layer.id
                && candidate.visible
                && !candidate.ignore
                && (candidate.layer_type == AeLayerType::Adjustment || candidate.adjustment)
                && candidate.index < layer.index
        })
        .collect()
}

pub(super) fn has_active_effects(comp: &AeItem, layer: &AeLayer) -> bool {
    enabled_effects(layer)
        || adjustment_layers(comp, layer)
            .iter()
            .any(|adjustment| enabled_effects(adjustment))
}

fn animated_masks(layer: &AeLayer) -> bool {
    layer.masks.iter().any(|mask| mask.path_keys.len() > 1)
}

fn animated_effects(layer: &AeLayer) -> bool {
    layer.effects_enabled
        && layer
            .effects
            .iter()
            .any(|effect| effect.enabled && effect_animated(effect))
}

fn animated_adjustments(comp: &AeItem, layer: &AeLayer) -> bool {
    adjustment_layers(comp, layer).iter().any(|adjustment| {
        adjustment.effects_enabled
            && adjustment
                .effects
                .iter()
                .any(|effect| effect.enabled && effect_animated(effect))
    })
}

fn animated_shape_operators(layer: &AeLayer) -> bool {
    layer
        .shapes
        .iter()
        .any(|shape| shape.operators.as_ref().is_some_and(keyed_animation))
}

fn animated_text(layer: &AeLayer) -> bool {
    layer.text.as_ref().is_some_and(|text| {
        text.animators.iter().any(|animator| {
            animator.properties.as_ref().is_some_and(keyed_animation)
                || animator.selectors.iter().any(|selector| {
                    selector.expression.is_some()
                        || selector.properties.as_ref().is_some_and(keyed_animation)
                })
        })
    })
}

fn animated_puppet(layer: &AeLayer) -> bool {
    layer.puppet.as_ref().is_some_and(|puppet| {
        puppet.mesh.as_ref().is_some_and(keyed_animation)
            || puppet.pins.iter().any(|pin| {
                pin.advanced.as_ref().is_some_and(keyed_animation)
                    || pin.overlap.as_ref().is_some_and(keyed_animation)
            })
    })
}

fn noncommand_channels(layer: &AeLayer) -> bool {
    layer.channels.iter().any(|channel| {
        !matches!(
            channel.property.as_str(),
            "position"
                | "anchorPoint"
                | "scale"
                | "rotation"
                | "opacity"
                | "fillColor"
                | "strokeColor"
        ) && !channel.keyframes.is_empty()
    })
}

fn animated_noncommand_channels(layer: &AeLayer) -> bool {
    layer.channels.iter().any(|channel| {
        !matches!(
            channel.property.as_str(),
            "position"
                | "anchorPoint"
                | "scale"
                | "rotation"
                | "opacity"
                | "fillColor"
                | "strokeColor"
        ) && channel.keyframes.len() > 1
    })
}

/// Whether the layer needs a CPU-rendered texture (effects, adjustment
/// layers, animated masks, Puppet, primitives or non-command channels).
pub(super) fn needs_texture_bake(comp: &AeItem, layer: &AeLayer) -> bool {
    has_active_effects(comp, layer)
        || animated_masks(layer)
        || layer.puppet.as_ref().is_some_and(|puppet| puppet.enabled)
        || layer.primitive.is_some()
        || layer.layer_type == AeLayerType::ThreeD
        || noncommand_channels(layer)
}

/// Whether content changes over time and therefore needs an animation frame
/// sequence rather than a single baked texture.
pub(super) fn needs_animation_frames(comp: &AeItem, layer: &AeLayer) -> bool {
    animated_effects(layer)
        || animated_adjustments(comp, layer)
        || animated_masks(layer)
        || animated_shape_operators(layer)
        || animated_text(layer)
        || animated_puppet(layer)
        || animated_noncommand_channels(layer)
}

/// The frame rate used for automatic frame baking.
pub(super) fn frame_rate(comp: &AeItem, layer: &AeLayer, options: &AeStoryboardOptions) -> f64 {
    options
        .animation_frame_rate
        .filter(|rate| rate.is_finite() && *rate > 0.0)
        .or_else(|| {
            (comp.frame_rate.is_finite() && comp.frame_rate > 0.0).then_some(comp.frame_rate)
        })
        .or_else(|| {
            layer
                .frame_rate
                .filter(|rate| rate.is_finite() && *rate > 0.0)
        })
        .unwrap_or(30.0)
        .clamp(1.0, 240.0)
}

/// Compute `(frame_count, frame_delay_ms)` for a layer's active window,
/// honoring the per-layer frame cap and reporting when it is reached.
pub(super) fn frame_timing(
    comp: &AeItem,
    layer: &AeLayer,
    options: &AeStoryboardOptions,
    report: &mut AeBakeReport,
) -> (i32, f64) {
    let rate = frame_rate(comp, layer, options);
    let mut frame_delay = (1000.0 / rate).round().max(1.0);
    let duration = (layer.end_time - layer.start_time).max(0.0);
    if duration <= 0.0 {
        return (1, frame_delay);
    }
    let mut frame_count = ((duration / frame_delay).ceil() as i32).max(1);
    let cap = options.max_baked_frames.unwrap_or(600).max(1) as i32;
    if frame_count > cap {
        report.unsupported.push(format!(
            "frame-limit: `{}` capped at {cap} frames (would need {frame_count})",
            layer.name
        ));
        frame_count = cap;
        frame_delay = (duration / f64::from(frame_count)).max(1.0);
    }
    (frame_count, frame_delay)
}
