//! Composition/layer merge rules for optional static enrichment.

use osb_ae::typed;

use super::live_enrich_map::markers_of;
#[allow(unused_imports)]
use super::*;

pub(super) fn merge_comp(
    live: &mut AeItem,
    item: &typed::Item<'_, '_>,
    comp: &typed::Comp<'_, '_>,
    static_id: Option<i64>,
) -> (Vec<String>, bool) {
    let mut conflicts = Vec::new();
    let mut changed = false;
    if live.ae_item_id.is_none() && static_id.is_some() {
        live.ae_item_id = static_id;
        changed = true;
    }
    if let Some(name) = item.name().or_else(|| comp.name()) {
        if live.name.is_empty() {
            live.name = name;
            changed = true;
        } else if live.name != name {
            conflicts.push(format!(
                "composition name differs (live `{}`, static `{name}`)",
                live.name
            ));
        }
    }
    if let Some(header) = comp.header() {
        if let Some(time_base) = comp.time_base() {
            if live.time_scale.is_none() {
                live.time_scale = Some(time_base.timescale);
                changed = true;
            }
            if live.frame_duration.is_none() {
                live.frame_duration = Some(time_base.frame_duration);
                changed = true;
            }
            if live.width == 0 && header.width > 0 {
                live.width = u32::from(header.width);
                changed = true;
            } else if live.width > 0 && header.width > 0 && live.width != u32::from(header.width) {
                conflicts.push(format!(
                    "composition width differs (live {}, static {})",
                    live.width, header.width
                ));
            }
            if live.height == 0 && header.height > 0 {
                live.height = u32::from(header.height);
                changed = true;
            } else if live.height > 0
                && header.height > 0
                && live.height != u32::from(header.height)
            {
                conflicts.push(format!(
                    "composition height differs (live {}, static {})",
                    live.height, header.height
                ));
            }
            if let Some(frame_rate) = time_base.frame_rate() {
                if live.frame_rate == 0.0 {
                    live.frame_rate = frame_rate;
                    changed = true;
                } else if (live.frame_rate - frame_rate).abs() > 1e-6 {
                    conflicts.push(format!(
                        "composition frame rate differs (live {}, static {frame_rate})",
                        live.frame_rate
                    ));
                }
            }
            if live.duration == 0.0 {
                if let Some(seconds) =
                    time_base.seconds(i32::try_from(header.duration_units).unwrap_or(i32::MAX))
                {
                    live.duration = seconds * 1000.0;
                    changed = true;
                }
            }
            let units_ms = |units: u32| {
                (time_base.timescale != 0)
                    .then(|| f64::from(units) / f64::from(time_base.timescale) * 1000.0)
            };
            if live.work_area_start.is_none() {
                live.work_area_start = units_ms(header.work_area_start_units);
                changed |= live.work_area_start.is_some();
            }
            if live.work_area_end.is_none() {
                live.work_area_end = header.work_area_end_units.and_then(units_ms);
                changed |= live.work_area_end.is_some();
            }
            if live.pixel_aspect_x.is_none() || live.pixel_aspect_y.is_none() {
                if let Some(aspect) = header.pixel_aspect.to_f64() {
                    live.pixel_aspect_x.get_or_insert(aspect);
                    live.pixel_aspect_y.get_or_insert(1.0);
                    changed = true;
                }
            }
            if live.shutter_angle.is_none() && header.shutter_angle != 0 {
                live.shutter_angle = Some(f64::from(header.shutter_angle));
                changed = true;
            }
        }
        if header.motion_blur && !live.motion_blur {
            live.motion_blur = true;
            changed = true;
        }
        if live.background_color.is_none() {
            live.background_color = Some(format!(
                "#{:02x}{:02x}{:02x}",
                header.background[0], header.background[1], header.background[2]
            ));
            changed = true;
        }
    }
    if live.renderer.is_none() {
        if let Some(renderer) = comp.renderer() {
            live.renderer = Some(renderer.display_name);
            changed = true;
        }
    }
    if live.markers.is_empty() {
        let markers = markers_of(comp.markers());
        if !markers.is_empty() {
            live.markers = markers;
            changed = true;
        }
    }
    (conflicts, changed)
}

#[derive(Debug, Default)]
pub(super) struct LayerMeta {
    pub(super) ae_layer_id: Option<i64>,
    pub(super) index: Option<u32>,
    pub(super) source_id: Option<u32>,
    pub(super) stretch: Option<f64>,
    pub(super) quality: Option<String>,
    pub(super) sampling: Option<String>,
    pub(super) frame_blending: Option<String>,
    pub(super) blending_mode: Option<String>,
    pub(super) label: Option<u8>,
    pub(super) motion_blur: bool,
    pub(super) adjustment: bool,
    pub(super) guide: bool,
    pub(super) collapse: bool,
    pub(super) shy: bool,
    pub(super) locked: bool,
    pub(super) solo: bool,
    pub(super) effects_enabled: bool,
    pub(super) audio_enabled: bool,
    pub(super) three_d: bool,
    pub(super) sequence: bool,
    pub(super) frame_rate: Option<f64>,
    pub(super) sequence_suffix: Option<String>,
    /// Base file name for a sequence (`anim.png` for `anim0.png`), used as
    /// the osu! animation texture path instead of a single frame's file name.
    pub(super) sequence_base_name: Option<String>,
    /// Native AEP sequence aliases point at the containing folder; older
    /// generated projects pointed at the first frame.
    pub(super) sequence_folder_alias: bool,
    pub(super) time_remap: Option<serde_json::Value>,
    pub(super) expressions: Vec<AeExpression>,
    pub(super) markers: Vec<AeMarker>,
    pub(super) masks: Vec<AeMask>,
    pub(super) shapes: Vec<AeShape>,
    pub(super) text: Option<AeText>,
    pub(super) effects: Vec<AeEffect>,
    pub(super) matte: Option<AeTrackMatte>,
    pub(super) camera: Option<AeCamera>,
    pub(super) light: Option<AeLight>,
    pub(super) layer_styles: Vec<AeLayerStyle>,
}

#[derive(Debug, Default)]
pub(super) struct MergeOutcome {
    pub(super) changed: bool,
    pub(super) conflicts: Vec<String>,
}

pub(super) fn merge_layer(
    live: &mut AeLayer,
    static_id: &i64,
    static_name: &str,
    meta: &LayerMeta,
) -> MergeOutcome {
    let mut outcome = MergeOutcome::default();
    let ae_id = meta.ae_layer_id.or((*static_id != 0).then_some(*static_id));
    if live.ae_layer_id.is_none() && ae_id.is_some() {
        live.ae_layer_id = ae_id;
        outcome.changed = true;
    } else if let (Some(a), Some(b)) = (live.ae_layer_id, ae_id) {
        if a != b {
            outcome
                .conflicts
                .push(format!("layer id differs (live {a}, static {b})"));
        }
    }
    if live.name.is_empty() && !static_name.is_empty() {
        live.name = static_name.to_string();
        outcome.changed = true;
    } else if !static_name.is_empty() && live.name != static_name {
        outcome.conflicts.push(format!(
            "layer name differs (live `{}`, static `{static_name}`)",
            live.name
        ));
    }
    if live.index == 0 {
        if let Some(index) = meta.index {
            live.index = index;
            outcome.changed = true;
        }
    }
    if live.source_id.is_none() {
        if let Some(source_id) = meta.source_id {
            live.source_id = Some(source_id);
            live.source_ae_item_id = Some(i64::from(source_id));
            outcome.changed = true;
        }
    }
    if live.source_ae_item_id.is_none() && meta.source_id.is_some() {
        live.source_ae_item_id = meta.source_id.map(i64::from);
        outcome.changed = true;
    }
    if meta.sequence {
        if matches!(
            live.layer_type,
            AeLayerType::Image | AeLayerType::Video | AeLayerType::Placeholder
        ) {
            live.layer_type = AeLayerType::Sequence;
            outcome.changed = true;
        }
        if !live.auto_gen && live.layer_type == AeLayerType::Sequence {
            live.auto_gen = true;
            outcome.changed = true;
        }
        if live.frame_rate.is_none() {
            if let Some(rate) = meta
                .frame_rate
                .filter(|rate| rate.is_finite() && *rate > 0.0)
            {
                live.frame_rate = Some(rate);
                outcome.changed = true;
            }
        }
        if let (Some(suffix), Some(path)) = (&meta.sequence_suffix, live.path.as_mut()) {
            if !meta.sequence_folder_alias
                && !suffix.is_empty()
                && !path.ends_with(suffix)
            {
                path.push_str(suffix);
                outcome.changed = true;
            }
        }
        if let Some(base_name) = &meta.sequence_base_name {
            let path = live.path.get_or_insert_with(|| live.name.clone());
            let replaced = if meta.sequence_folder_alias {
                let separator = if path.contains('\\') { '\\' } else { '/' };
                let folder = path.trim_end_matches(['/', '\\']);
                if folder.is_empty() {
                    base_name.clone()
                } else {
                    format!("{folder}{separator}{base_name}")
                }
            } else {
                match path.rfind(['/', '\\']) {
                    Some(index) => format!("{}{base_name}", &path[..=index]),
                    None => base_name.clone(),
                }
            };
            if *path != replaced {
                *path = replaced;
                outcome.changed = true;
            }
        }
    }
    let fill = |slot: &mut Option<f64>, value: Option<f64>, changed: &mut bool| {
        if slot.is_none() && value.is_some() {
            *slot = value;
            *changed = true;
        }
    };
    fill(&mut live.stretch, meta.stretch, &mut outcome.changed);
    if live.quality.is_none() && meta.quality.is_some() {
        live.quality = meta.quality.clone();
        outcome.changed = true;
    }
    if live.sampling.is_none() && meta.sampling.is_some() {
        live.sampling = meta.sampling.clone();
        outcome.changed = true;
    }
    if live.frame_blending.is_none() && meta.frame_blending.is_some() {
        live.frame_blending = meta.frame_blending.clone();
        outcome.changed = true;
    }
    if let Some(mode) = &meta.blending_mode {
        if live.blending_mode == "Normal" && mode != "Normal" {
            live.blending_mode = mode.clone();
            live.additive = mode == "Add";
            outcome.changed = true;
        } else if live.blending_mode != "Normal" && live.blending_mode != *mode {
            outcome.conflicts.push(format!(
                "blending mode differs (live `{}`, static `{mode}`)",
                live.blending_mode
            ));
        }
    }
    if live.label.is_none() && meta.label.is_some() {
        live.label = meta.label;
        outcome.changed = true;
    }
    for (slot, value) in [
        (&mut live.motion_blur, meta.motion_blur),
        (&mut live.adjustment, meta.adjustment),
        (&mut live.guide, meta.guide),
        (&mut live.collapse_transformations, meta.collapse),
        (&mut live.shy, meta.shy),
        (&mut live.locked, meta.locked),
        (&mut live.solo, meta.solo),
        (&mut live.audio_enabled, meta.audio_enabled),
        (&mut live.three_d, meta.three_d),
    ] {
        if value && !*slot {
            *slot = true;
            outcome.changed = true;
        }
    }
    if meta.effects_enabled && !live.effects_enabled {
        live.effects_enabled = true;
        outcome.changed = true;
    }
    if live.time_remap.is_none() && meta.time_remap.is_some() {
        live.time_remap = meta.time_remap.clone();
        outcome.changed = true;
    }
    if live.markers.is_empty() && !meta.markers.is_empty() {
        live.markers = meta.markers.clone();
        outcome.changed = true;
    }
    if live.expressions.is_empty() && !meta.expressions.is_empty() {
        live.expressions = meta.expressions.clone();
        outcome.changed = true;
    }
    if live.masks.is_empty() && !meta.masks.is_empty() {
        live.masks = meta.masks.clone();
        outcome.changed = true;
    }
    if live.shapes.is_empty() && !meta.shapes.is_empty() {
        live.shapes = meta.shapes.clone();
        outcome.changed = true;
    }
    if live.text.is_none() && meta.text.is_some() {
        live.text = meta.text.clone();
        outcome.changed = true;
    }
    if live.effects.is_empty() && !meta.effects.is_empty() {
        live.effects = meta.effects.clone();
        outcome.changed = true;
    }
    if live.matte.is_none() && meta.matte.is_some() {
        live.matte = meta.matte.clone();
        outcome.changed = true;
    }
    if live.camera.is_none() && meta.camera.is_some() {
        live.camera = meta.camera.clone();
        outcome.changed = true;
    }
    if live.light.is_none() && meta.light.is_some() {
        live.light = meta.light.clone();
        outcome.changed = true;
    }
    if live.layer_styles.is_empty() && !meta.layer_styles.is_empty() {
        live.layer_styles = meta.layer_styles.clone();
        outcome.changed = true;
    }
    outcome
}

/// Replace the metadata of a statically parsed layer with the richer typed
/// view. Supported effect parameter data (e.g. Fill color keyframes) kept by
/// the legacy parser is preserved when the typed effect has no `params`.
pub(super) fn replace_static_meta(live: &mut AeLayer, meta: &LayerMeta) {
    if !meta.markers.is_empty() {
        live.markers = meta.markers.clone();
    }
    if !meta.masks.is_empty() {
        live.masks = meta.masks.clone();
    }
    if !meta.shapes.is_empty() {
        live.shapes = meta.shapes.clone();
    }
    if meta.text.is_some() {
        live.text = meta.text.clone();
    }
    if meta.matte.is_some() {
        live.matte = meta.matte.clone();
    }
    if meta.camera.is_some() {
        live.camera = meta.camera.clone();
    }
    if meta.light.is_some() {
        live.light = meta.light.clone();
    }
    if !meta.layer_styles.is_empty() {
        live.layer_styles = meta.layer_styles.clone();
    }
    if !meta.expressions.is_empty() {
        live.expressions = meta.expressions.clone();
    }
    if !meta.effects.is_empty() {
        let old = std::mem::take(&mut live.effects);
        let mut merged = Vec::new();
        for typed in &meta.effects {
            let mut effect = typed.clone();
            if let Some(previous) = old
                .iter()
                .find(|existing| existing.match_name == effect.match_name)
            {
                if effect.params.is_none() {
                    effect.params = previous.params.clone();
                }
                if effect.effect_type.is_empty() {
                    effect.effect_type = previous.effect_type.clone();
                }
            }
            merged.push(effect);
        }
        for previous in old {
            if !merged
                .iter()
                .any(|effect| effect.match_name == previous.match_name)
            {
                merged.push(previous);
            }
        }
        live.effects = merged;
    }
}
