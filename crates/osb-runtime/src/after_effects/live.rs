#[allow(unused_imports)]
use super::*;

fn json_col<T: serde::de::DeserializeOwned>(text: &Option<String>) -> Option<T> {
    let text = text.as_deref()?;
    if text.trim().is_empty() {
        return None;
    }
    serde_json::from_str(text).ok()
}

fn json_value(text: &Option<String>) -> Option<serde_json::Value> {
    let text = text.as_deref()?;
    if text.trim().is_empty() {
        return None;
    }
    serde_json::from_str(text).ok()
}

type DecodedArbitrary = (
    Option<serde_json::Value>,
    Option<AeCurves>,
    Option<AeLevels>,
    Option<AeHueSaturation>,
    Option<AeMeshWarp>,
    Option<AeExtractor>,
    Option<AeCryptomatte>,
    Option<String>,
);

fn decode_arbitrary(text: &Option<String>) -> DecodedArbitrary {
    let value = json_value(text);
    let Some(value) = value else {
        return (None, None, None, None, None, None, None, None);
    };
    let kind = value
        .get("kind")
        .and_then(serde_json::Value::as_str)
        .unwrap_or_default()
        .to_ascii_lowercase();
    let inner = value.get("data").unwrap_or(&value);
    let curves = matches!(kind.as_str(), "curves" | "curve")
        .then(|| serde_json::from_value::<AeCurves>(inner.clone()).ok())
        .flatten()
        .or_else(|| {
            value
                .get("curves")
                .and_then(|_| serde_json::from_value::<AeCurves>(inner.clone()).ok())
        });
    let levels = matches!(kind.as_str(), "levels" | "level")
        .then(|| serde_json::from_value::<AeLevels>(inner.clone()).ok())
        .flatten()
        .or_else(|| {
            value
                .get("channels")
                .and_then(|_| serde_json::from_value::<AeLevels>(inner.clone()).ok())
        });
    let hue_saturation = matches!(kind.as_str(), "huesaturation" | "hue-saturation" | "hsl")
        .then(|| serde_json::from_value::<AeHueSaturation>(inner.clone()).ok())
        .flatten()
        .or_else(|| {
            value
                .get("ranges")
                .and_then(|_| serde_json::from_value::<AeHueSaturation>(inner.clone()).ok())
        });
    let mesh_warp = matches!(kind.as_str(), "meshwarp" | "mesh-warp" | "mesh")
        .then(|| serde_json::from_value::<AeMeshWarp>(inner.clone()).ok())
        .flatten()
        .or_else(|| {
            value
                .get("vertices")
                .and_then(|_| serde_json::from_value::<AeMeshWarp>(inner.clone()).ok())
                .filter(|mesh: &AeMeshWarp| mesh.columns > 0 || mesh.rows > 0)
        });
    let extractor = matches!(kind.as_str(), "extractor" | "extracto r" | "extracto")
        .then(|| serde_json::from_value::<AeExtractor>(inner.clone()).ok())
        .flatten()
        .or_else(|| {
            value
                .get("red")
                .and_then(|_| serde_json::from_value::<AeExtractor>(inner.clone()).ok())
        });
    let cryptomatte = matches!(kind.as_str(), "cryptomatte" | "crypto")
        .then(|| serde_json::from_value::<AeCryptomatte>(inner.clone()).ok())
        .flatten()
        .or_else(|| {
            (value.get("selection").is_some() && value.get("layer").is_some())
                .then(|| serde_json::from_value::<AeCryptomatte>(inner.clone()).ok())
                .flatten()
        });
    let identifier_channel = matches!(kind.as_str(), "identifier" | "idchannel")
        .then(|| match inner {
            serde_json::Value::String(text) => Some(text.clone()),
            serde_json::Value::Object(map) => map
                .get("channel")
                .or_else(|| map.get("channelType"))
                .and_then(serde_json::Value::as_str)
                .map(str::to_string),
            _ => None,
        })
        .flatten();
    (
        Some(value),
        curves,
        levels,
        hue_saturation,
        mesh_warp,
        extractor,
        cryptomatte,
        identifier_channel,
    )
}

fn map_expression_row(row: &AeExpressionRow, effect_index: Option<u32>) -> AeExpression {
    AeExpression {
        property: row.property.clone(),
        axis: row.axis.clone(),
        match_name: row.match_name.clone(),
        effect_index,
        source: row.source.clone(),
        enabled: row.enabled && !row.disabled,
        disabled: row.disabled,
        error: row.error.clone(),
    }
}

fn map_mask_row(row: &AeMaskRow) -> AeMask {
    let path_keys: Vec<AeMaskPathKey> = json_col::<Vec<AeMaskPathKey>>(&row.path_keys_json)
        .map(|mut keys| {
            keys.sort_by(|a, b| a.time.total_cmp(&b.time));
            keys
        })
        .unwrap_or_default();
    AeMask {
        index: row.mask_index,
        name: row.name.clone(),
        mode: row.mode.clone(),
        inverted: row.inverted,
        feather_x: row.feather_x,
        feather_y: row.feather_y,
        opacity: row.opacity,
        expansion: row.expansion,
        path: json_value(&row.path_json),
        path_keys,
    }
}

fn map_matte_row(row: &AeMatteRow) -> AeTrackMatte {
    AeTrackMatte {
        mode: row.mode.clone(),
        inverted: row.inverted,
        layer_id: row.matte_layer_id,
        layer_index: row.matte_layer_index,
        layer_name: row.matte_layer_name.clone(),
        ae_layer_id: row.matte_ae_layer_id,
    }
}

fn map_camera_row(row: &AeCameraRow) -> AeCamera {
    AeCamera {
        zoom: row.zoom,
        position: json_value(&row.position),
        point_of_interest: json_value(&row.point_of_interest),
        orientation: json_value(&row.orientation),
        auto_focus: row.auto_focus,
        focus_distance: row.focus_distance,
        aperture: row.aperture,
        blur_level: row.blur_level,
        depth_of_field: row.depth_of_field,
        properties: json_value(&row.properties_json),
    }
}

fn map_light_row(row: &AeLightRow) -> AeLight {
    AeLight {
        light_type: row.light_type.clone(),
        intensity: row.intensity,
        color: row.color.clone(),
        radius: row.radius,
        falloff: row.falloff,
        casts_shadows: row.casts_shadows,
        shadow_darkness: row.shadow_darkness,
        shadow_diffusion: row.shadow_diffusion,
        properties: json_value(&row.properties_json),
    }
}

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
        group_path: row.group_path.clone(),
        fill_opacity: row.fill_opacity,
        stroke_opacity: row.stroke_opacity,
        gradient_type: row.gradient_type.clone(),
        gradient_start_x: row.gradient_start_x,
        gradient_start_y: row.gradient_start_y,
        gradient_end_x: row.gradient_end_x,
        gradient_end_y: row.gradient_end_y,
        trim_start: row.trim_start,
        trim_end: row.trim_end,
        trim_offset: row.trim_offset,
        repeater_copies: row.repeater_copies,
        repeater_offset_x: row.repeater_offset_x,
        repeater_offset_y: row.repeater_offset_y,
        repeater_rotation: row.repeater_rotation,
        repeater_scale: row.repeater_scale,
        round_radius: row.round_radius,
        merge_mode: row.merge_mode,
        offset_amount: row.offset_amount,
        pucker_amount: row.pucker_amount,
        twist_angle: row.twist_angle,
        wiggle_amount: row.wiggle_amount,
        wiggle_frequency: row.wiggle_frequency,
        zigzag_size: row.zigzag_size,
        zigzag_ridges: row.zigzag_ridges,
        operators: json_value(&row.operators_json),
        ..AeShape::default()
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
        box_frame: json_col(&row.box_json),
        fonts: json_col(&row.fonts_json).unwrap_or_default(),
        font_index: row.font_index,
        style_runs: json_col(&row.style_runs_json).unwrap_or_default(),
        paragraph_runs: json_col(&row.paragraph_runs_json).unwrap_or_default(),
        kerning: json_col(&row.kerning_json).unwrap_or_default(),
        justification: row.justification.clone(),
        faux_bold: row.faux_bold,
        faux_italic: row.faux_italic,
        apply_fill: row.apply_fill,
        apply_stroke: row.apply_stroke,
        stroke_over_fill: row.stroke_over_fill,
        line_orientation: row.line_orientation.clone(),
        text_composer: row.text_composer.clone(),
        animators: Vec::new(),
    }
}

impl AeProject {
    /// Applies the parse options to every keyframe's custom easing.
    pub(super) fn with_options(mut self, options: &AeParseOptions) -> Self {
        let intensity = options.easing_intensity.unwrap_or(AE_EASING_INTENSITY);
        let custom = options.custom_easing.unwrap_or(true);
        normalize_engine_extras(&mut self);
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
        let mut expressions_by_layer: HashMap<u32, Vec<&AeExpressionRow>> = HashMap::new();
        for row in &snapshot.expressions {
            expressions_by_layer
                .entry(row.layer_id)
                .or_default()
                .push(row);
        }
        let mut masks_by_layer: HashMap<u32, Vec<&AeMaskRow>> = HashMap::new();
        for row in &snapshot.masks {
            masks_by_layer.entry(row.layer_id).or_default().push(row);
        }
        let matte_by_layer: HashMap<u32, &AeMatteRow> = snapshot
            .mattes
            .iter()
            .map(|row| (row.layer_id, row))
            .collect();
        let camera_by_layer: HashMap<u32, &AeCameraRow> = snapshot
            .cameras
            .iter()
            .map(|row| (row.layer_id, row))
            .collect();
        let light_by_layer: HashMap<u32, &AeLightRow> = snapshot
            .lights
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
                ae_item_id: Some(row.comp_id),
                time_scale: row.time_scale,
                frame_duration: row.frame_duration,
                pixel_aspect_x: row.pixel_aspect_x,
                pixel_aspect_y: row.pixel_aspect_y,
                work_area_start: row.work_area_start_ms,
                work_area_end: row.work_area_end_ms,
                shutter_angle: row.shutter_angle,
                motion_blur: row.motion_blur,
                background_color: row.background_color.clone(),
                renderer: row.renderer.clone(),
            })
            .collect();

        for row in &snapshot.layers {
            let markers = layer_markers.get(&row.id).cloned().unwrap_or_default();
            let hints = marker_hints(&markers);
            let expression_rows = expressions_by_layer
                .get(&row.id)
                .map(Vec::as_slice)
                .unwrap_or(&[]);
            let effect_rows = effects_by_layer
                .get(&row.id)
                .map(Vec::as_slice)
                .unwrap_or(&[]);
            let mut effect_index_by_id: HashMap<u32, u32> = HashMap::new();
            for effect in effect_rows {
                effect_index_by_id.insert(effect.id, effect.effect_index);
            }
            let mut details_effects: Vec<AeEffect> = effect_rows
                .iter()
                .map(|effect| {
                    let (
                        arbitrary,
                        curves,
                        levels,
                        hue_saturation,
                        mesh_warp,
                        extractor,
                        cryptomatte,
                        identifier_channel,
                    ) = decode_arbitrary(&effect.arbitrary_json);
                    AeEffect {
                        effect_index: effect.effect_index,
                        match_name: effect.match_name.clone(),
                        effect_type: effect.effect_type.clone(),
                        params: serde_json::from_str(&effect.params_json).ok(),
                        id: Some(effect.id),
                        display_name: effect.display_name.clone(),
                        category: effect.category.clone(),
                        enabled: effect.enabled,
                        definition_source: effect.definition_source.clone(),
                        defaults: json_value(&effect.defaults_json),
                        param_definitions: json_value(&effect.param_definitions_json),
                        arbitrary,
                        curves,
                        levels,
                        hue_saturation,
                        mesh_warp,
                        extractor,
                        cryptomatte,
                        identifier_channel,
                        expressions: expression_rows
                            .iter()
                            .filter(|expr| expr.effect_id == Some(effect.id))
                            .map(|expr| map_expression_row(expr, Some(effect.effect_index)))
                            .collect(),
                    }
                })
                .collect();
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
                ae_layer_id: row.ae_layer_id,
                source_ae_item_id: row.source_item_id,
                stretch: row.stretch,
                quality: row.quality.clone(),
                sampling: row.sampling.clone(),
                frame_blending: row.frame_blending.clone(),
                motion_blur: row.motion_blur,
                adjustment: row.adjustment_layer,
                guide: row.guide_layer,
                collapse_transformations: row.collapse_transformations,
                shy: row.shy,
                locked: row.locked,
                solo: row.solo,
                effects_enabled: row.effects_enabled,
                label: row.label,
                time_remap: json_value(&row.time_remap_json),
                expressions: expression_rows
                    .iter()
                    .filter(|expr| expr.effect_id.is_none())
                    .map(|expr| map_expression_row(expr, None))
                    .collect(),
                masks: masks_by_layer
                    .get(&row.id)
                    .map(|rows| rows.iter().map(|mask| map_mask_row(mask)).collect())
                    .unwrap_or_default(),
                matte: matte_by_layer
                    .get(&row.id)
                    .map(|matte| map_matte_row(matte)),
                camera: camera_by_layer
                    .get(&row.id)
                    .map(|camera| map_camera_row(camera)),
                light: light_by_layer
                    .get(&row.id)
                    .map(|light| map_light_row(light)),
                layer_styles: Vec::new(),
                primitive: None,
                puppet: None,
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
            diagnostics: Vec::new(),
            adobe_cache: None,
        }
    }
}
