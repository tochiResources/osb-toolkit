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
    // An adjustment layer's colour effect tints what is below it, so only the
    // layer's own command-only effects are skipped.
    (layer.effects_enabled
        && layer
            .effects
            .iter()
            .any(|effect| effect.enabled && !crate::after_effects::is_command_only_effect(effect)))
        || adjustment_layers(comp, layer)
            .iter()
            .any(|adjustment| enabled_effects(adjustment))
}

fn animated_masks(layer: &AeLayer) -> bool {
    layer.masks.iter().any(|mask| mask.path_keys.len() > 1)
}

fn animated_effects(layer: &AeLayer) -> bool {
    layer.effects_enabled
        && layer.effects.iter().any(|effect| {
            effect.enabled
                && !crate::after_effects::is_native_fill_effect(effect)
                && effect_animated(effect)
        })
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

pub(super) fn animated_text(layer: &AeLayer) -> bool {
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

fn collect_keyed_times(value: &serde_json::Value, out: &mut Vec<f64>) {
    match value {
        serde_json::Value::Array(items) => {
            let keyed = items.len() > 1
                && items.iter().all(|item| {
                    item.as_object()
                        .is_some_and(|map| map.contains_key("time") && map.contains_key("value"))
                });
            if keyed {
                for item in items {
                    if let Some(time) = item.get("time").and_then(serde_json::Value::as_f64) {
                        out.push(time);
                    }
                }
                return;
            }
            for item in items {
                collect_keyed_times(item, out);
            }
        }
        serde_json::Value::Object(map) => {
            for value in map.values() {
                collect_keyed_times(value, out);
            }
        }
        _ => {}
    }
}

fn effect_times(effect: &AeEffect, out: &mut Vec<f64>) -> bool {
    if crate::after_effects::is_native_fill_effect(effect) {
        return false;
    }
    let mut times = Vec::new();
    for value in [
        effect.params.as_ref(),
        effect.defaults.as_ref(),
        effect.param_definitions.as_ref(),
    ]
    .into_iter()
    .flatten()
    {
        collect_keyed_times(value, &mut times);
    }
    if times.len() > 1 {
        out.extend(times.iter().copied());
        return false;
    }
    // Animated flags and enabled parameter expressions affect the whole layer.
    effect_animated(effect)
        || effect
            .expressions
            .iter()
            .any(|expr| expr.enabled && !expr.disabled && !expr.source.trim().is_empty())
}

fn mask_times(layer: &AeLayer, out: &mut Vec<f64>) {
    for mask in &layer.masks {
        if mask.path_keys.len() > 1 {
            out.push(mask.path_keys[0].time);
            out.push(mask.path_keys[mask.path_keys.len() - 1].time);
        }
    }
}

fn shape_operator_times(layer: &AeLayer, out: &mut Vec<f64>) {
    for shape in &layer.shapes {
        if let Some(operators) = &shape.operators {
            collect_keyed_times(operators, out);
        }
    }
}

pub(super) fn text_animator_full_span(layer: &AeLayer) -> bool {
    layer.text.as_ref().is_some_and(|text| {
        text.animators.iter().any(|animator| {
            animator
                .selectors
                .iter()
                .any(|selector| selector.expression.is_some())
        })
    })
}

pub(super) fn text_animator_times(layer: &AeLayer, out: &mut Vec<f64>) {
    if let Some(text) = &layer.text {
        for animator in &text.animators {
            if let Some(properties) = &animator.properties {
                collect_keyed_times(properties, out);
            }
            for selector in &animator.selectors {
                if let Some(properties) = &selector.properties {
                    collect_keyed_times(properties, out);
                }
            }
        }
    }
}

fn puppet_times(layer: &AeLayer, out: &mut Vec<f64>, full_span: &mut bool) {
    let Some(puppet) = &layer.puppet else {
        return;
    };
    if let Some(mesh) = &puppet.mesh {
        collect_keyed_times(mesh, out);
    }
    for pin in &puppet.pins {
        if let Some(value) = &pin.advanced {
            collect_keyed_times(value, out);
        }
        if let Some(value) = &pin.overlap {
            collect_keyed_times(value, out);
        }
    }
    if !puppet.pins.is_empty() && out.is_empty() {
        *full_span = true;
    }
}

/// The spans where animated unsupported properties or parameters are active.
/// Returns an empty list when no unsupported animation exists (callers then
/// fall back to the whole layer span for expression-driven animation).
pub(super) fn unsupported_spans(comp: &AeItem, layer: &AeLayer) -> Vec<(f64, f64)> {
    let start = layer.start_time.min(layer.end_time);
    let end = layer.start_time.max(layer.end_time);
    let mut spans = Vec::new();
    let mut full_span = text_animator_full_span(layer);
    let mut times = Vec::new();
    if layer.effects_enabled {
        for effect in &layer.effects {
            if effect.enabled && effect_times(effect, &mut times) {
                full_span = true;
            }
        }
    }
    for adjustment in adjustment_layers(comp, layer) {
        if !adjustment.effects_enabled {
            continue;
        }
        for effect in &adjustment.effects {
            if effect.enabled && effect_times(effect, &mut times) {
                full_span = true;
            }
        }
    }
    mask_times(layer, &mut times);
    shape_operator_times(layer, &mut times);
    text_animator_times(layer, &mut times);
    puppet_times(layer, &mut times, &mut full_span);
    for channel in &layer.channels {
        if !matches!(
            channel.property.as_str(),
            "position"
                | "anchorPoint"
                | "scale"
                | "rotation"
                | "opacity"
                | "fillColor"
                | "strokeColor"
        ) && channel.keyframes.len() > 1
        {
            times.push(channel.keyframes[0].time);
            times.push(channel.keyframes[channel.keyframes.len() - 1].time);
        }
    }
    if times.len() >= 2 {
        let min = times
            .iter()
            .copied()
            .fold(f64::INFINITY, f64::min)
            .max(start);
        let max = times
            .iter()
            .copied()
            .fold(f64::NEG_INFINITY, f64::max)
            .min(end);
        if max > min {
            spans.push((min, max));
        }
    }
    if full_span {
        spans.push((start, end));
    }
    spans
}

/// Merge and expand unsupported spans using the configured bleed/overlap
/// thresholds. When every animated source covers the full layer this returns
/// one full-span segment.
pub(super) fn frame_segments(
    comp: &AeItem,
    layer: &AeLayer,
    options: &AeStoryboardOptions,
) -> Vec<(f64, f64)> {
    let start = layer.start_time.min(layer.end_time);
    let end = layer.start_time.max(layer.end_time);
    if end <= start {
        return vec![(start, end)];
    }
    let bleed = options.segment_bleed_ms.max(0.0);
    let overlap = options.segment_overlap_ms.max(0.0);
    let mut spans: Vec<(f64, f64)> = unsupported_spans(comp, layer)
        .into_iter()
        .map(|(s, e)| ((s - bleed).max(start), (e + bleed).min(end)))
        .collect();
    if spans.is_empty() {
        return vec![(start, end)];
    }
    spans.sort_by(|a, b| a.0.total_cmp(&b.0));
    let mut merged: Vec<(f64, f64)> = Vec::new();
    for (s, e) in spans {
        if let Some(last) = merged.last_mut() {
            if s <= last.1 + overlap {
                last.1 = last.1.max(e);
                continue;
            }
        }
        merged.push((s, e));
    }
    if merged.len() == 1 && merged[0].0 <= start + 1e-9 && merged[0].1 >= end - 1e-9 {
        return vec![(start, end)];
    }
    merged
}

/// Complement of the baked segments inside the layer span, extended by the
/// overlap threshold into the adjacent baked segments.
pub(super) fn supported_segments(
    segments: &[(f64, f64)],
    start: f64,
    end: f64,
    overlap: f64,
) -> Vec<(f64, f64)> {
    let mut out = Vec::new();
    let mut cursor = start;
    for &(seg_start, seg_end) in segments {
        if seg_start > cursor + 1e-9 {
            let rest_start = (cursor - overlap).max(start);
            let rest_end = (seg_start + overlap).min(end);
            if rest_end > rest_start {
                out.push((rest_start, rest_end));
            }
        }
        cursor = cursor.max(seg_end);
    }
    if cursor < end - 1e-9 {
        let rest_start = (cursor - overlap).max(start);
        if end > rest_start {
            out.push((rest_start, end));
        }
    }
    out
}
