//! Fine-grained After Effects import/export selection filters.

use super::AeBakeFilter;
use crate::after_effects::{AeItemKind, AeLayer, AeLayerType, AeProject};

fn wildcard(pattern: &str, text: &str) -> bool {
    let pattern = pattern.to_ascii_lowercase();
    let text = text.to_ascii_lowercase();
    let p: Vec<char> = pattern.chars().collect();
    let t: Vec<char> = text.chars().collect();
    let (mut pi, mut ti) = (0usize, 0usize);
    let mut star: Option<(usize, usize)> = None;
    while ti < t.len() {
        if pi < p.len() && (p[pi] == '?' || p[pi] == t[ti]) {
            pi += 1;
            ti += 1;
        } else if pi < p.len() && p[pi] == '*' {
            star = Some((pi, ti));
            pi += 1;
        } else if let Some((star_pi, star_ti)) = star {
            pi = star_pi + 1;
            ti = star_ti + 1;
            star = Some((star_pi, star_ti + 1));
        } else {
            return false;
        }
    }
    while pi < p.len() && p[pi] == '*' {
        pi += 1;
    }
    pi == p.len()
}

fn matches_any(patterns: &[String], text: &str) -> bool {
    patterns
        .iter()
        .any(|pattern| wildcard(pattern.trim(), text) || text.eq_ignore_ascii_case(pattern.trim()))
}

fn compact(text: &str) -> String {
    text.chars()
        .filter(|ch| !matches!(ch, ' ' | '_' | '-'))
        .flat_map(char::to_lowercase)
        .collect()
}

fn matches_name(patterns: &[String], text: &str) -> bool {
    if patterns.is_empty() {
        return false;
    }
    let compact_text = compact(text);
    patterns.iter().any(|pattern| {
        let compact_pattern = compact(pattern);
        wildcard(pattern, text)
            || wildcard(&compact_pattern, &compact_text)
            || text.eq_ignore_ascii_case(pattern)
    })
}

pub(super) fn layer_type_name(layer_type: AeLayerType) -> &'static str {
    match layer_type {
        AeLayerType::Composition => "composition",
        AeLayerType::Shape => "shape",
        AeLayerType::Text => "text",
        AeLayerType::NullLayer => "null",
        AeLayerType::Adjustment => "adjustment",
        AeLayerType::Camera => "camera",
        AeLayerType::Light => "light",
        AeLayerType::Solid => "solid",
        AeLayerType::Placeholder => "placeholder",
        AeLayerType::Image => "image",
        AeLayerType::Video => "video",
        AeLayerType::Sequence => "sequence",
        AeLayerType::ThreeD => "3d",
        AeLayerType::Audio => "audio",
        AeLayerType::Vector => "vector",
        AeLayerType::Environment => "environment",
        AeLayerType::Script => "script",
        AeLayerType::Json => "json",
        AeLayerType::MgJson => "mgjson",
        AeLayerType::Csv => "csv",
        AeLayerType::Txt => "txt",
    }
}

fn type_matches(patterns: &[String], layer: &AeLayer) -> bool {
    let name = layer_type_name(layer.layer_type);
    let aliases = match layer.layer_type {
        AeLayerType::NullLayer => vec!["null", "nulllayer", "null layer"],
        AeLayerType::ThreeD => vec!["3d", "threed", "model"],
        AeLayerType::Composition => vec!["composition", "precomp", "precomposition"],
        AeLayerType::Adjustment => vec!["adjustment", "adjustmentlayer", "adjustment layer"],
        AeLayerType::Environment => vec!["environment", "environmentlayer", "environment layer"],
        _ => vec![name],
    };
    patterns.iter().any(|pattern| {
        let pattern = pattern.trim().to_ascii_lowercase();
        aliases.iter().any(|alias| alias == &pattern) || matches_name(patterns, name)
    })
}

fn layer_matches(filter: &AeBakeFilter, layer: &AeLayer) -> bool {
    if !filter.include_layers.is_empty() {
        let id_match = filter.include_layers.iter().any(|pattern| {
            let lower = pattern.trim().to_ascii_lowercase();
            lower
                .strip_prefix("id:")
                .and_then(|id| id.trim().parse::<u32>().ok())
                .is_some_and(|id| id == layer.id)
                || lower
                    .strip_prefix("ae:")
                    .and_then(|id| id.trim().parse::<i64>().ok())
                    .is_some_and(|id| layer.ae_layer_id == Some(id))
        });
        if !id_match
            && !matches_name(&filter.include_layers, &layer.name)
            && !layer
                .path
                .as_deref()
                .is_some_and(|path| matches_name(&filter.include_layers, path))
        {
            return false;
        }
    }
    let excluded = filter.exclude_layers.iter().any(|pattern| {
        let lower = pattern.trim().to_ascii_lowercase();
        lower
            .strip_prefix("id:")
            .and_then(|id| id.trim().parse::<u32>().ok())
            .is_some_and(|id| id == layer.id)
            || lower
                .strip_prefix("ae:")
                .and_then(|id| id.trim().parse::<i64>().ok())
                .is_some_and(|id| layer.ae_layer_id == Some(id))
            || matches_name(&filter.exclude_layers, &layer.name)
            || layer
                .path
                .as_deref()
                .is_some_and(|path| matches_name(&filter.exclude_layers, path))
    });
    if excluded {
        return false;
    }
    if !filter.include_layer_types.is_empty() && !type_matches(&filter.include_layer_types, layer) {
        return false;
    }
    if !filter.exclude_layer_types.is_empty() && type_matches(&filter.exclude_layer_types, layer) {
        return false;
    }
    if !filter.include_osb_layers.is_empty() {
        let Some(osb) = layer.osb_layer else {
            return false;
        };
        if !matches_name(&filter.include_osb_layers, osb.name())
            && !matches_any(&filter.include_osb_layers, &format!("{osb:?}"))
        {
            return false;
        }
    }
    if let Some(osb) = layer.osb_layer {
        if matches_name(&filter.exclude_osb_layers, osb.name())
            || matches_any(&filter.exclude_osb_layers, &format!("{osb:?}"))
        {
            return false;
        }
    }
    true
}

fn effect_matches(patterns: &[String], effect: &crate::after_effects::AeEffect) -> bool {
    matches_name(patterns, &effect.match_name)
        || matches_name(patterns, &effect.effect_type)
        || effect
            .display_name
            .as_deref()
            .is_some_and(|name| matches_name(patterns, name))
        || matches_name(
            patterns,
            &format!("{} {}", effect.match_name, effect.effect_type),
        )
}

fn channel_matches(patterns: &[String], property: &str) -> bool {
    matches_name(patterns, property)
}

fn channel_selected(filter: &AeBakeFilter, property: &str, axis: &str) -> bool {
    if !filter.include_channels.is_empty() && !channel_matches(&filter.include_channels, property) {
        return false;
    }
    if channel_matches(&filter.exclude_channels, property) {
        return false;
    }
    if !axis.is_empty() && !filter.dimensions.is_empty() {
        let selected = filter
            .dimensions
            .iter()
            .any(|dimension| dimension.trim().eq_ignore_ascii_case(axis));
        if !selected {
            return false;
        }
    }
    true
}

fn filter_layer(layer: &mut AeLayer, filter: &AeBakeFilter) {
    let has_effect_filter =
        !filter.include_effects.is_empty() || !filter.exclude_effects.is_empty();
    if has_effect_filter {
        layer.effects.retain(|effect| {
            let included = filter.include_effects.is_empty()
                || effect_matches(&filter.include_effects, effect);
            let excluded = effect_matches(&filter.exclude_effects, effect);
            included && !excluded
        });
    }
    layer
        .channels
        .retain(|channel| channel_selected(filter, &channel.property, &channel.axis));
}

pub(super) fn apply(project: &mut AeProject, filter: &AeBakeFilter) {
    for item in &mut project.items {
        if item.kind == AeItemKind::Composition {
            if !filter.compositions.is_empty() && !matches_name(&filter.compositions, &item.name) {
                item.layers.clear();
                continue;
            }
            item.layers.retain(|layer| layer_matches(filter, layer));
        }
        for layer in &mut item.layers {
            filter_layer(layer, filter);
        }
    }
}
