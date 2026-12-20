#[allow(unused_imports)]
use super::*;

fn easing_from_name(name: &str) -> OsbEasing {
    serde_json::from_value(serde_json::Value::String(name.to_string())).unwrap_or(OsbEasing::None)
}

fn color_channel_from_effect(effect: &AeEffect) -> Option<AeChannel> {
    if effect.effect_type != "fill" {
        return None;
    }
    let params = effect.params.as_ref()?;
    let items = params.get("color")?.as_array()?;
    let mut keyframes = Vec::new();
    for item in items {
        let Some(text) = item.get("value").and_then(serde_json::Value::as_str) else {
            continue;
        };
        let time = item
            .get("time")
            .and_then(serde_json::Value::as_f64)
            .unwrap_or(0.0);
        let easing = item
            .get("easing")
            .and_then(serde_json::Value::as_str)
            .map(easing_from_name)
            .unwrap_or_default();
        keyframes.push(AeKeyframe {
            time,
            value: 0.0,
            text: Some(text.to_string()),
            easing,
            ..AeKeyframe::default()
        });
    }
    (!keyframes.is_empty()).then(|| AeChannel {
        property: "fillColor".to_string(),
        axis: String::new(),
        keyframes,
    })
}

fn constant_color(property: &str, color: Option<&str>, time: f64) -> Option<AeChannel> {
    let text = color?.to_string();
    Some(AeChannel {
        property: property.to_string(),
        axis: String::new(),
        keyframes: vec![AeKeyframe {
            time,
            value: 0.0,
            text: Some(text),
            ..AeKeyframe::default()
        }],
    })
}

fn map_shape(row: &AeShapeRow) -> AeShape {
    AeShape {
        shape_type: row.shape_type.clone(),
        pos_offset_x: row.pos_offset_x,
        pos_offset_y: row.pos_offset_y,
        skew: row.skew,
        skew_axis: row.skew_axis,
        vertices_json: row.vertices_json.clone(),
        shape_size_x: row.shape_size_x,
        shape_size_y: row.shape_size_y,
        rect_roundness: row.rect_roundness,
        poly_points: row.poly_points,
        rotation: row.rotation,
        inner_radius: row.inner_radius,
        inner_roundness: row.inner_roundness,
        outer_radius: row.outer_radius,
        outer_roundness: row.outer_roundness,
        has_stroke: row.has_stroke,
        stroke_width: row.stroke_width,
        line_cap: row.line_cap.clone(),
        line_join: row.line_join.clone(),
        line_miter_limit: row.line_miter_limit,
        has_dash: row.has_dash,
        dash_spacing: row.dash_spacing,
        dash_gap: row.dash_gap,
        dash_offset: row.dash_offset,
        has_fill: row.has_fill,
        fill_composite: row.fill_composite.clone(),
        fill_color: None,
        stroke_color: None,
    }
}

fn map_text(row: &AeTextRow) -> AeText {
    AeText {
        input: row.input.clone(),
        font_name: row.font_name.clone(),
        font_family: row.font_family.clone(),
        font_location: row.font_location.clone(),
        font_size: row.font_size,
        tracking: row.tracking,
        tsume: row.tsume,
        scale_x: row.scale_x,
        scale_y: row.scale_y,
        baseline_shift: row.baseline_shift,
        baseline_locs: row.baseline_locs.clone(),
        all_caps: row.all_caps,
        font_style: row.font_style.clone(),
        line_height: row.line_height,
        horizontal: row.horizontal,
        has_color_fill: row.has_color_fill,
        color: row.color.clone(),
        has_stroke: row.has_stroke,
        stroke_color: row.stroke_color.clone(),
        stroke_thickness: row.stroke_thickness,
    }
}

impl AeProject {
    /// Applies the parse options to every keyframe's custom easing.
    pub(super) fn with_options(mut self, options: &AeParseOptions) -> Self {
        let intensity = options.easing_intensity.unwrap_or(AE_EASING_INTENSITY);
        let custom = options.custom_easing.unwrap_or(true);
        for item in &mut self.items {
            for layer in &mut item.layers {
                for channel in &mut layer.channels {
                    for key in &mut channel.keyframes {
                        if !custom {
                            key.bezier = None;
                        } else if let Some(bezier) = &mut key.bezier {
                            bezier.intensity = intensity;
                        }
                    }
                }
            }
        }
        self
    }

    /// Build a project from live extraction rows. The rows are already in
    /// storyboard units; layers keep their row order, grouped by composition.
    pub fn from_live(snapshot: &AeLiveSnapshot, options: &AeParseOptions) -> Self {
        Self::live_rows(snapshot).with_options(options)
    }

    pub(super) fn live_rows(snapshot: &AeLiveSnapshot) -> Self {
        let mut keys: HashMap<u32, Vec<&AeKeyframeRow>> = HashMap::new();
        for key in &snapshot.keyframes {
            keys.entry(key.layer_id).or_default().push(key);
        }
        let mut layer_markers: HashMap<u32, Vec<AeMarker>> = HashMap::new();
        let mut comp_markers: HashMap<u32, Vec<AeMarker>> = HashMap::new();
        for row in &snapshot.markers {
            let marker = live_marker(row);
            if let Some(layer_id) = row.layer_id {
                layer_markers.entry(layer_id).or_default().push(marker);
            } else if let Some(comp_id) = row.comp_id {
                comp_markers.entry(comp_id).or_default().push(marker);
            }
        }
        let mut effects_by_layer: HashMap<u32, Vec<&AeEffectRow>> = HashMap::new();
        for row in &snapshot.effects {
            effects_by_layer.entry(row.layer_id).or_default().push(row);
        }
        let mut shapes_by_layer: HashMap<u32, Vec<&AeShapeRow>> = HashMap::new();
        for row in &snapshot.shape {
            shapes_by_layer.entry(row.layer_id).or_default().push(row);
        }
        let text_by_layer: HashMap<u32, &AeTextRow> = snapshot
            .text
            .iter()
            .map(|row| (row.layer_id, row))
            .collect();
        let solid_by_layer: HashMap<u32, &AeSolidRow> = snapshot
            .solid
            .iter()
            .map(|row| (row.layer_id, row))
            .collect();

        let mut items: Vec<AeItem> = snapshot
            .compositions
            .iter()
            .map(|row| AeItem {
                id: row.id,
                name: row.name.clone(),
                kind: AeItemKind::Composition,
                parent_id: row.parent_layer_id,
                width: row.width,
                height: row.height,
                frame_rate: row.frame_rate,
                duration: row.duration_ms,
                solid: false,
                path: None,
                solid_color: None,
                markers: comp_markers.get(&row.id).cloned().unwrap_or_default(),
                within_composition: row.within_composition,
                layers: Vec::new(),
            })
            .collect();

        for row in &snapshot.layers {
            let markers = layer_markers.get(&row.id).cloned().unwrap_or_default();
            let hints = marker_hints(&markers);
            let mut details_effects: Vec<AeEffect> = effects_by_layer
                .get(&row.id)
                .map(|rows| {
                    rows.iter()
                        .map(|effect| AeEffect {
                            effect_index: effect.effect_index,
                            match_name: effect.match_name.clone(),
                            effect_type: effect.effect_type.clone(),
                            params: serde_json::from_str(&effect.params_json).ok(),
                        })
                        .collect()
                })
                .unwrap_or_default();
            let shapes: Vec<AeShape> = shapes_by_layer
                .get(&row.id)
                .map(|rows| rows.iter().map(|shape| map_shape(shape)).collect())
                .unwrap_or_default();
            let text = text_by_layer.get(&row.id).map(|text| map_text(text));
            let solid = solid_by_layer.get(&row.id).map(|solid| AeSolid {
                bitmap_width: solid.bitmap_width,
                bitmap_height: solid.bitmap_height,
                color: solid.color.clone(),
                hide: solid.hide,
            });
            let mut channels = live_channels(keys.get(&row.id).map(Vec::as_slice).unwrap_or(&[]));
            let mut add_channel = |property: &str, channel: Option<AeChannel>| {
                if let Some(channel) = channel {
                    if !channels
                        .iter()
                        .any(|existing| existing.property == property)
                    {
                        channels.push(channel);
                    }
                }
            };
            if let Some(effect) = details_effects
                .iter()
                .find(|effect| effect.effect_type == "fill")
            {
                add_channel("fillColor", color_channel_from_effect(effect));
            }
            if let Some(text) = &text {
                if text.has_color_fill {
                    add_channel(
                        "fillColor",
                        constant_color("fillColor", text.color.as_deref(), row.start_ms),
                    );
                }
                if text.has_stroke {
                    add_channel(
                        "strokeColor",
                        constant_color("strokeColor", text.stroke_color.as_deref(), row.start_ms),
                    );
                }
            }
            if let Some(solid) = &solid {
                add_channel(
                    "fillColor",
                    constant_color("fillColor", Some(&solid.color), row.start_ms),
                );
            }
            let is_audio = row.layer_type == AeLayerType::Audio;
            let osb_layer = if is_audio || row.layer_type == AeLayerType::Camera {
                row.layer_kind
            } else {
                row.layer_kind
                    .or(hints.layer)
                    .or(Some(OsbLayer::Background))
            };
            let origin = if is_audio || row.layer_type == AeLayerType::Camera {
                row.origin
            } else {
                hints.origin.unwrap_or(row.origin)
            };
            let layer = AeLayer {
                id: row.id,
                index: row.layer_index.max(0.0) as u32,
                name: if row.layer_name.is_empty() {
                    row.name.clone()
                } else {
                    row.layer_name.clone()
                },
                layer_type: row.layer_type,
                source_id: None,
                parent_id: row.parent_layer_id,
                path: row.path.clone(),
                osb_layer,
                origin,
                start_time: row.start_ms,
                end_time: row.end_ms,
                visible: row.visible,
                additive: row.additive,
                audio_enabled: row.audio_enabled,
                three_d: row.three_d,
                auto_gen: row.auto_gen,
                frame_rate: row.frame_rate,
                blending_mode: if row.additive { "Add" } else { "Normal" }.to_string(),
                markers,
                comment: row.comment.clone(),
                layer_group: row.layer_group.clone().or(hints.group),
                ignore: hints.ignore,
                audio_level_left: row.audio_level_left,
                audio_level_right: row.audio_level_right,
                effects: std::mem::take(&mut details_effects),
                shapes,
                text,
                solid,
                channels,
            };
            let item = match items.iter().position(|item| item.id == row.comp_id) {
                Some(index) => &mut items[index],
                None => {
                    items.push(AeItem {
                        id: row.comp_id,
                        kind: AeItemKind::Composition,
                        ..AeItem::default()
                    });
                    items.last_mut().unwrap()
                }
            };
            item.layers.push(layer);
        }

        AeProject {
            expression_engine: String::new(),
            bit_depth: 8,
            items,
        }
    }
}

pub(super) fn live_channels(rows: &[&AeKeyframeRow]) -> Vec<AeChannel> {
    let mut channels: Vec<AeChannel> = Vec::new();
    let mut order: Vec<(String, String, Vec<&AeKeyframeRow>)> = Vec::new();
    for row in rows {
        match order
            .iter_mut()
            .find(|(property, axis, _)| *property == row.property && *axis == row.axis)
        {
            Some((_, _, list)) => list.push(row),
            None => order.push((row.property.clone(), row.axis.clone(), vec![row])),
        }
    }
    for (property, axis, mut list) in order {
        list.sort_by_key(|row| row.key_index);
        let keyframes = list
            .into_iter()
            .map(|row| AeKeyframe {
                time: row.time_ms,
                value: row.value_num.unwrap_or(0.0),
                text: row.value_text.clone(),
                easing: row.easing,
                bezier: match (
                    row.ae_easing_x1,
                    row.ae_easing_y1,
                    row.ae_easing_x2,
                    row.ae_easing_y2,
                ) {
                    (Some(x1), Some(y1), Some(x2), Some(y2)) => {
                        Some(CubicBezierEasing::new(x1, y1, x2, y2))
                    }
                    _ => None,
                },
                hold: row.hold,
            })
            .collect();
        channels.push(AeChannel {
            property,
            axis,
            keyframes,
        });
    }
    channels
}

// ---------------------------------------------------------------------------
// Static projects (`osb-ae`)
// ---------------------------------------------------------------------------

/// How composition pixels map onto storyboard coordinates.
#[derive(Debug, Clone, Copy)]
pub(super) struct Field {
    pub(super) scale: f64,
    pub(super) offset_x: f64,
}

impl Field {
    pub(super) fn for_composition(width: u32, height: u32) -> Self {
        if width == 0 || height == 0 {
            return Self {
                scale: 1.0,
                offset_x: 0.0,
            };
        }
        let scale = 480.0 / f64::from(height);
        Self {
            scale,
            offset_x: (f64::from(width) * scale - 640.0) / 2.0,
        }
    }
}

impl AeProject {
    /// Normalize a statically parsed `.aep`/`.aepx` project.
    pub fn from_parsed(project: &osb_ae::Project, options: &AeParseOptions) -> Self {
        Self::parsed(project, options.project_root.as_deref()).with_options(options)
    }

    pub(super) fn parsed(project: &osb_ae::Project, project_root: Option<&str>) -> Self {
        let mut items = Vec::new();
        let mut sources: HashMap<u32, SourceInfo> = HashMap::new();
        collect_sources(&project.root_folder, &mut sources);
        flatten(
            &project.root_folder,
            None,
            &sources,
            project_root,
            &mut items,
        );
        AeProject {
            expression_engine: project.expression_engine.clone(),
            bit_depth: match project.depth {
                osb_ae::Bpc::Eight => 8,
                osb_ae::Bpc::Sixteen => 16,
                osb_ae::Bpc::ThirtyTwo => 32,
            },
            items,
        }
    }
}
