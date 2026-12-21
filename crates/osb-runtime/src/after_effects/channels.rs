#[allow(unused_imports)]
use super::*;

/// The source item details a static layer draws from.
#[derive(Debug, Clone, Default)]
pub(super) struct SourceInfo {
    pub(super) name: String,
    pub(super) kind: AeItemKind,
    pub(super) width: u16,
    pub(super) height: u16,
    pub(super) solid: bool,
    pub(super) solid_color: Option<[u8; 3]>,
    pub(super) file_path: Option<String>,
}

pub(super) fn item_kind(item: &osb_ae::Item) -> Option<AeItemKind> {
    match item.item_type {
        osb_ae::ItemType::Folder => Some(AeItemKind::Folder),
        osb_ae::ItemType::Composition => Some(AeItemKind::Composition),
        osb_ae::ItemType::Footage => Some(AeItemKind::Footage),
        osb_ae::ItemType::Unknown => None,
    }
}

pub(super) fn collect_sources(item: &osb_ae::Item, out: &mut HashMap<u32, SourceInfo>) {
    if item.id == 0 {
        for child in &item.folder_contents {
            collect_sources(child, out);
        }
        return;
    }
    if let Some(kind) = item_kind(item) {
        let solid = item.footage_type == osb_ae::FootageType::Solid;
        out.insert(
            item.id,
            SourceInfo {
                name: item.name.clone(),
                kind,
                width: item.footage_dimensions[0],
                height: item.footage_dimensions[1],
                solid,
                solid_color: item.solid_color,
                file_path: item.file_path.clone(),
            },
        );
    }
    for child in &item.folder_contents {
        collect_sources(child, out);
    }
}

pub(super) fn flatten(
    item: &osb_ae::Item,
    parent: Option<u32>,
    sources: &HashMap<u32, SourceInfo>,
    project_root: Option<&str>,
    out: &mut Vec<AeItem>,
) {
    let Some(kind) = item_kind(item) else {
        return;
    };
    // The root folder (id 0) is implicit.
    let is_root = item.id == 0 && kind == AeItemKind::Folder;
    if !is_root {
        let [width, height] = item.footage_dimensions;
        let field = Field::for_composition(u32::from(width), u32::from(height));
        let solid = item.footage_type == osb_ae::FootageType::Solid;
        let path = item
            .file_path
            .as_deref()
            .map(|path| project_relative_path(project_root, path))
            .filter(|path| !path.is_empty());
        let solid_color = item
            .solid_color
            .map(|color| format!("#{:02x}{:02x}{:02x}", color[0], color[1], color[2]));
        out.push(AeItem {
            id: item.id,
            name: item.name.clone(),
            kind,
            parent_id: parent,
            width: u32::from(width),
            height: u32::from(height),
            frame_rate: item.footage_framerate,
            duration: item.footage_seconds * 1000.0,
            solid,
            path,
            solid_color,
            markers: Vec::new(),
            within_composition: false,
            layers: item
                .composition_layers
                .iter()
                .map(|layer| static_layer(layer, field, sources, project_root))
                .collect(),
            ae_item_id: Some(i64::from(item.id)),
            ..AeItem::default()
        });
    }
    let parent = if is_root { None } else { Some(item.id) };
    for child in &item.folder_contents {
        flatten(child, parent, sources, project_root, out);
    }
}

pub(super) fn static_layer(
    layer: &osb_ae::Layer,
    field: Field,
    sources: &HashMap<u32, SourceInfo>,
    project_root: Option<&str>,
) -> AeLayer {
    let source = sources.get(&layer.source_id);
    let layer_type = match layer.layer_type {
        1 => AeLayerType::Light,
        2 => AeLayerType::Camera,
        3 => AeLayerType::Text,
        4 => AeLayerType::Shape,
        5 | 7 => AeLayerType::ThreeD,
        6 => AeLayerType::Environment,
        _ if layer.adjustment_layer_enabled => AeLayerType::Adjustment,
        _ => match source {
            None => AeLayerType::NullLayer,
            Some(source) if source.kind == AeItemKind::Composition => AeLayerType::Composition,
            Some(source) if source.solid => AeLayerType::Solid,
            Some(source) if is_audio(&source.name) => AeLayerType::Audio,
            Some(source) if is_video(&source.name) => AeLayerType::Video,
            Some(_) => AeLayerType::Image,
        },
    };
    let to_ms =
        |layer_seconds: f64| (layer.start_time + layer_seconds * layer.stretch / 100.0) * 1000.0;
    let details = extract_static(layer, layer_type, source, &to_ms, project_root);
    let mut channels = transform_channels(&layer.properties, field, &to_ms);
    for channel in details.color_channels {
        if !channels
            .iter()
            .any(|existing| existing.property == channel.property)
        {
            channels.push(channel);
        }
    }
    AeLayer {
        id: layer.id,
        index: layer.index,
        name: layer.name.clone(),
        layer_type,
        source_id: (layer.source_id != 0).then_some(layer.source_id),
        parent_id: (layer.parent_id != 0).then_some(layer.parent_id),
        path: details
            .source_path
            .or_else(|| source.map(|source| source.name.clone())),
        osb_layer: details.osb_layer,
        origin: details.origin,
        start_time: layer.composition_in_point() * 1000.0,
        end_time: layer.composition_out_point() * 1000.0,
        visible: layer.video_enabled,
        additive: details.additive,
        audio_enabled: layer.audio_enabled,
        three_d: layer.three_d_enabled,
        auto_gen: false,
        frame_rate: None,
        blending_mode: details.blending_mode,
        markers: details.markers,
        comment: None,
        layer_group: details.layer_group,
        ignore: details.ignore,
        audio_level_left: details.audio_level_left,
        audio_level_right: details.audio_level_right,
        effects: details.effects,
        shapes: details.shapes,
        text: details.text,
        solid: details.solid,
        channels,
        ae_layer_id: Some(i64::from(layer.id)),
        source_ae_item_id: (layer.source_id != 0).then_some(i64::from(layer.source_id)),
        stretch: Some(layer.stretch),
        quality: Some(
            match layer.quality {
                osb_ae::LayerQuality::Best => "best",
                osb_ae::LayerQuality::Draft => "draft",
                osb_ae::LayerQuality::Wireframe => "wireframe",
                osb_ae::LayerQuality::Unknown => "best",
            }
            .to_string(),
        ),
        motion_blur: layer.motion_blur_enabled,
        adjustment: layer.adjustment_layer_enabled,
        guide: layer.guide_enabled,
        collapse_transformations: layer.collapse_transform_enabled,
        shy: layer.shy_enabled,
        locked: layer.lock_enabled,
        solo: layer.solo_enabled,
        effects_enabled: layer.effects_enabled,
        label: Some(layer.label),
        time_remap: None,
        expressions: collect_static_expressions(&layer.properties),
        masks: Vec::new(),
        matte: (layer.track_matte_type != 0).then(|| AeTrackMatte {
            mode: match layer.track_matte_type {
                2 => "alphaInverted",
                3 => "luma",
                4 => "lumaInverted",
                _ => "alpha",
            }
            .to_string(),
            inverted: matches!(layer.track_matte_type, 2 | 4),
            ..AeTrackMatte::default()
        }),
        camera: None,
        light: None,
        layer_styles: Vec::new(),
        ..AeLayer::default()
    }
}

pub(super) fn is_audio(name: &str) -> bool {
    let lower = name.to_ascii_lowercase();
    [".wav", ".mp3", ".ogg", ".aif", ".aiff", ".m4a", ".flac"]
        .iter()
        .any(|ext| lower.ends_with(ext))
}

pub(super) fn is_video(name: &str) -> bool {
    let lower = name.to_ascii_lowercase();
    [".mp4", ".mov", ".avi", ".webm", ".mkv", ".flv", ".wmv"]
        .iter()
        .any(|ext| lower.ends_with(ext))
}

pub(super) fn find_property<'a>(
    properties: &'a [osb_ae::Property],
    match_name: &str,
) -> Option<&'a osb_ae::Property> {
    for property in properties {
        if property.match_name == match_name {
            return Some(property);
        }
        if let Some(found) = find_property(&property.properties, match_name) {
            return Some(found);
        }
    }
    None
}

/// The value mapping of one transform property axis.
pub(super) struct AxisMap<'a> {
    pub(super) property: &'static str,
    pub(super) axis: &'static str,
    pub(super) dimension: usize,
    pub(super) map: &'a dyn Fn(f64) -> f64,
    /// A static value equal to this is the default and is not emitted.
    pub(super) default: Option<f64>,
}

pub(super) fn transform_channels(
    properties: &[osb_ae::Property],
    field: Field,
    to_ms: &dyn Fn(f64) -> f64,
) -> Vec<AeChannel> {
    let position_x = |value: f64| value * field.scale - field.offset_x;
    let position_y = |value: f64| value * field.scale;
    let position_z = |value: f64| value * field.scale;
    let scale = |value: f64| value / 100.0 * field.scale;
    let opacity = |value: f64| value;
    let rotation = |value: f64| value.to_radians();

    let mut channels = Vec::new();
    let mut push = |match_name: &str, axes: &[AxisMap<'_>]| {
        let Some(stream) = find_property(properties, match_name).and_then(|p| p.stream.as_ref())
        else {
            return;
        };
        for axis in axes {
            if let Some(channel) = stream_channel(stream, axis, to_ms) {
                channels.push(channel);
            }
        }
    };

    if find_property(properties, "ADBE Position_0").is_some() {
        push(
            "ADBE Position_0",
            &[AxisMap {
                property: "position",
                axis: "x",
                dimension: 0,
                map: &position_x,
                default: None,
            }],
        );
        push(
            "ADBE Position_1",
            &[AxisMap {
                property: "position",
                axis: "y",
                dimension: 0,
                map: &position_y,
                default: None,
            }],
        );
        push(
            "ADBE Position_2",
            &[AxisMap {
                property: "position",
                axis: "z",
                dimension: 0,
                map: &position_z,
                default: None,
            }],
        );
    } else {
        push(
            "ADBE Position",
            &[
                AxisMap {
                    property: "position",
                    axis: "x",
                    dimension: 0,
                    map: &position_x,
                    default: None,
                },
                AxisMap {
                    property: "position",
                    axis: "y",
                    dimension: 1,
                    map: &position_y,
                    default: None,
                },
                AxisMap {
                    property: "position",
                    axis: "z",
                    dimension: 2,
                    map: &position_z,
                    default: Some(0.0),
                },
            ],
        );
    }
    push(
        "ADBE Scale",
        &[
            AxisMap {
                property: "scale",
                axis: "x",
                dimension: 0,
                map: &scale,
                default: Some(field.scale),
            },
            AxisMap {
                property: "scale",
                axis: "y",
                dimension: 1,
                map: &scale,
                default: Some(field.scale),
            },
            AxisMap {
                property: "scale",
                axis: "z",
                dimension: 2,
                map: &scale,
                default: Some(field.scale),
            },
        ],
    );
    push(
        "ADBE Rotate Z",
        &[AxisMap {
            property: "rotation",
            axis: "",
            dimension: 0,
            map: &rotation,
            default: Some(0.0),
        }],
    );
    for (match_name, axis) in [("ADBE Rotate X", "x"), ("ADBE Rotate Y", "y")] {
        push(
            match_name,
            &[AxisMap {
                property: "rotation",
                axis,
                dimension: 0,
                map: &rotation,
                default: Some(0.0),
            }],
        );
    }
    push(
        "ADBE Opacity",
        &[AxisMap {
            property: "opacity",
            axis: "",
            dimension: 0,
            map: &opacity,
            default: Some(1.0),
        }],
    );
    channels
}

pub(super) fn stream_channel(
    stream: &osb_ae::Stream,
    axis: &AxisMap<'_>,
    to_ms: &dyn Fn(f64) -> f64,
) -> Option<AeChannel> {
    let dimension_exists = stream.static_value.len() > axis.dimension
        || stream
            .keyframes
            .first()
            .is_some_and(|key| key.value.len() > axis.dimension);
    if !dimension_exists {
        return None;
    }
    let keyframes: Vec<AeKeyframe> = if stream.animated && !stream.keyframes.is_empty() {
        let retimed = stream.keyframes.iter().any(|key| key.roving).then(|| {
            let mut keys = stream.keyframes.clone();
            crate::after_effects::keyframes::retime_roving(&mut keys, stream.spatial);
            keys
        });
        let keys = retimed.as_deref().unwrap_or(&stream.keyframes);
        if stream.spatial && crate::after_effects::keyframes::has_curved_spatial_segment(keys, true)
        {
            // A curved motion path cannot be represented by one cubic-bezier
            // per axis: sample the path into linear keys so the vector bake
            // keeps the arc-length motion and both axes share the same times.
            let times = curved_sample_times(keys);
            times
                .into_iter()
                .filter_map(|seconds| {
                    let value =
                        crate::after_effects::keyframes::evaluate_keys(keys, seconds, true)?;
                    Some(AeKeyframe {
                        time: to_ms(seconds),
                        value: (axis.map)(value.get(axis.dimension).copied().unwrap_or(0.0)),
                        text: None,
                        easing: OsbEasing::None,
                        bezier: None,
                        hold: false,
                    })
                })
                .collect()
        } else {
            keys.iter()
                .enumerate()
                .map(|(index, key)| {
                    let value = (axis.map)(key.value.get(axis.dimension).copied().unwrap_or(0.0));
                    let hold = key.out_interpolation == osb_ae::Interpolation::Hold;
                    let bezier = crate::after_effects::keyframes::segment_bezier(
                        keys,
                        index,
                        axis.dimension,
                        stream.spatial,
                    );
                    AeKeyframe {
                        time: to_ms(key.time_seconds),
                        value,
                        text: None,
                        easing: OsbEasing::None,
                        bezier,
                        hold,
                    }
                })
                .collect()
        }
    } else {
        let value = (axis.map)(stream.static_value.get(axis.dimension).copied()?);
        if axis
            .default
            .is_some_and(|default| (value - default).abs() < 1e-9)
        {
            return None;
        }
        vec![AeKeyframe {
            time: to_ms(0.0),
            value,
            ..AeKeyframe::default()
        }]
    };
    Some(AeChannel {
        property: axis.property.to_string(),
        axis: axis.axis.to_string(),
        keyframes,
    })
}

/// Sample times for a curved spatial path: every source key time plus a
/// uniform 60 Hz grid between the first and last keys.
pub(super) fn curved_sample_times(keys: &[osb_ae::Keyframe]) -> Vec<f64> {
    let Some(first) = keys.first() else {
        return Vec::new();
    };
    let Some(last) = keys.last() else {
        return Vec::new();
    };
    let start = first.time_seconds;
    let end = last.time_seconds;
    if !(start.is_finite() && end.is_finite()) || end <= start {
        return keys.iter().map(|key| key.time_seconds).collect();
    }
    let step = 1.0 / 60.0;
    let mut times = Vec::new();
    let mut t = start;
    let mut guard = 0usize;
    while t < end && guard < 200_000 {
        times.push(t);
        t += step;
        guard += 1;
    }
    for key in keys {
        times.push(key.time_seconds);
    }
    times.push(end);
    times.sort_by(f64::total_cmp);
    times.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);
    times
}

fn collect_static_expressions(properties: &[osb_ae::Property]) -> Vec<AeExpression> {
    fn walk(properties: &[osb_ae::Property], out: &mut Vec<AeExpression>, in_effect: bool) {
        for property in properties {
            let effect_parent = in_effect || property.match_name == "ADBE Effect Parade";
            if !effect_parent {
                if let Some(stream) = &property.stream {
                    if let Some(source) = &stream.expression {
                        if !source.trim().is_empty() {
                            let name = if property.match_name.is_empty() {
                                property.name.as_str()
                            } else {
                                property.match_name.as_str()
                            };
                            let (canonical, axis) =
                                crate::after_effects::expressions::project_host::canonical_property(
                                    name,
                                );
                            out.push(AeExpression {
                                property: canonical,
                                axis: axis.unwrap_or_default(),
                                match_name: Some(property.match_name.clone()),
                                effect_index: None,
                                source: source.clone(),
                                enabled: stream.expression_enabled,
                                disabled: !stream.expression_enabled,
                                error: None,
                            });
                        }
                    }
                }
            }
            if !property.properties.is_empty() {
                walk(&property.properties, out, effect_parent);
            }
        }
    }
    let mut out = Vec::new();
    walk(properties, &mut out, false);
    out
}
