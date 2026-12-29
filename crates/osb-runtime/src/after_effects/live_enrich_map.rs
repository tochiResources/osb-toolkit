//! Static typed-view to shared-model conversions for enrichment.

use osb_ae::typed::{self, PropGroup, PropNode};

#[allow(unused_imports)]
use super::*;

pub(super) fn argb_hex([a, r, g, b]: [f64; 4]) -> String {
    let _ = a;
    let byte = |value: f64| (value * 255.0).round().clamp(0.0, 255.0) as u8;
    format!("#{:02x}{:02x}{:02x}", byte(r), byte(g), byte(b))
}

pub(super) fn rgba_hex(values: &[f64]) -> Option<String> {
    let [r, g, b, ..] = values else {
        return None;
    };
    let scaled = values.iter().any(|value| *value > 1.000_001);
    let byte = |value: f64| {
        if scaled {
            value.round().clamp(0.0, 255.0) as u8
        } else {
            (value * 255.0).round().clamp(0.0, 255.0) as u8
        }
    };
    Some(format!("#{:02x}{:02x}{:02x}", byte(*r), byte(*g), byte(*b)))
}

pub(super) fn typed_color_hex(values: &[f64]) -> Option<String> {
    if values.len() >= 4 {
        let scaled = values.iter().any(|value| *value > 1.000_001);
        let byte = |value: f64| {
            let raw = if scaled { value } else { value * 255.0 };
            raw.round().clamp(0.0, 255.0) as u8
        };
        return Some(format!(
            "#{:02x}{:02x}{:02x}",
            byte(values[1]),
            byte(values[2]),
            byte(values[3])
        ));
    }
    rgba_hex(values)
}

pub(super) fn find_prop_value<'f, 'a: 'f>(
    group: &PropGroup<'f, 'a>,
    name: &str,
) -> Option<Vec<f64>> {
    for entry in group.entries() {
        match entry.node {
            PropNode::Property(property) if entry.match_name == name => {
                return property
                    .static_value()
                    .or_else(|| property.first_key_value());
            }
            PropNode::Group(child) => {
                if let Some(value) = find_prop_value(&child, name) {
                    return Some(value);
                }
            }
            _ => {}
        }
    }
    None
}

pub(super) fn collect_expressions<'f, 'a: 'f>(
    group: &PropGroup<'f, 'a>,
    out: &mut Vec<AeExpression>,
) {
    for entry in group.entries() {
        match entry.node {
            PropNode::Property(property) => {
                if let Some(source) = property.expression() {
                    if !source.is_empty() {
                        let flags = property.expression_flags();
                        out.push(AeExpression {
                            property: entry.match_name.clone(),
                            axis: String::new(),
                            match_name: Some(entry.match_name),
                            effect_index: None,
                            source,
                            enabled: property.expression_enabled().unwrap_or(true),
                            disabled: flags.is_some_and(|flags| flags.disabled()),
                            error: None,
                        });
                    }
                }
            }
            PropNode::Group(child) => collect_expressions(&child, out),
            _ => {}
        }
    }
}

fn mask_mode_name(mode: typed::MaskMode) -> String {
    match mode {
        typed::MaskMode::None => "none",
        typed::MaskMode::Add => "add",
        typed::MaskMode::Subtract => "subtract",
        typed::MaskMode::Intersect => "intersect",
        typed::MaskMode::Lighten => "lighten",
        typed::MaskMode::Darken => "darken",
        typed::MaskMode::Difference => "difference",
        typed::MaskMode::Other(_) => "other",
    }
    .to_string()
}

pub(super) fn matte_mode_name(mode: typed::MatteMode) -> (String, bool) {
    match mode {
        typed::MatteMode::Alpha => ("alpha".to_string(), false),
        typed::MatteMode::AlphaInverted => ("alphaInverted".to_string(), true),
        typed::MatteMode::Luma => ("luma".to_string(), false),
        typed::MatteMode::LumaInverted => ("lumaInverted".to_string(), true),
        typed::MatteMode::Other(_) => ("other".to_string(), false),
    }
}

fn shape_path_json(path: &typed::ShapePath, width: u32, height: u32) -> serde_json::Value {
    let scale = (f64::from(width), f64::from(height));
    let vertices: Vec<serde_json::Value> = path
        .vertices(scale)
        .into_iter()
        .map(|vertex| {
            serde_json::json!({
                "position": vertex.position,
                "inHandle": vertex.in_handle,
                "outHandle": vertex.out_handle,
            })
        })
        .collect();
    serde_json::json!({
        "closed": !path.open,
        "open": path.open,
        "bbox": path.bbox,
        "points": path.points,
        "vertices": vertices,
    })
}

pub(super) fn markers_of(markers: Vec<typed::Marker>) -> Vec<AeMarker> {
    markers
        .into_iter()
        .map(|marker| {
            let (kind, value) = classify_marker(&marker.comment);
            AeMarker {
                time: marker.time_seconds * 1000.0,
                comment: marker.comment,
                kind: Some(kind),
                value,
            }
        })
        .collect()
}

pub(super) fn masks_of(layer: &typed::Layer<'_, '_>, width: u32, height: u32) -> Vec<AeMask> {
    layer
        .masks()
        .into_iter()
        .enumerate()
        .map(|(index, mask)| {
            let paths: Vec<serde_json::Value> = mask
                .shapes
                .iter()
                .map(|path| shape_path_json(path, width, height))
                .collect();
            let path = if paths.len() == 1 {
                paths.into_iter().next()
            } else if paths.is_empty() {
                None
            } else {
                Some(serde_json::Value::Array(paths))
            };
            let path_keys = mask
                .path_key_seconds
                .iter()
                .map(|seconds| AeMaskPathKey {
                    time: seconds * 1000.0,
                    ..AeMaskPathKey::default()
                })
                .collect();
            AeMask {
                index: (index + 1) as u32,
                name: mask.name,
                mode: mask
                    .mode
                    .map(mask_mode_name)
                    .unwrap_or_else(|| "add".to_string()),
                inverted: mask.inverted.unwrap_or(false),
                feather_x: mask.feather.value[0],
                feather_y: mask.feather.value[1],
                opacity: mask.opacity_percent.value,
                expansion: mask.expansion.value,
                path,
                path_keys,
            }
        })
        .collect()
}

fn stroke_cap_name(cap: typed::StrokeCap) -> &'static str {
    match cap {
        typed::StrokeCap::Butt => "butt",
        typed::StrokeCap::Round => "round",
        typed::StrokeCap::Other(_) => "butt",
    }
}

fn stroke_join_name(join: typed::StrokeJoin) -> &'static str {
    match join {
        typed::StrokeJoin::Miter => "miter",
        typed::StrokeJoin::Round => "round",
        typed::StrokeJoin::Other(_) => "miter",
    }
}

fn tracked<T: Copy>(value: &typed::Tracked<T>) -> T {
    value.value
}

pub(super) fn shapes_of(groups: &[typed::ShapeGroup]) -> Vec<AeShape> {
    let mut out = Vec::new();
    for group in groups {
        let group_path = group.name.clone();
        let mut paints: Vec<&typed::ShapeItem> = Vec::new();
        let mut operators: Vec<&typed::ShapeItem> = Vec::new();
        let mut operator_json = serde_json::Map::new();
        for item in &group.items {
            match item {
                typed::ShapeItem::Fill { .. }
                | typed::ShapeItem::Stroke { .. }
                | typed::ShapeItem::GradientFill { .. } => paints.push(item),
                typed::ShapeItem::TrimPaths { .. }
                | typed::ShapeItem::RoundCorners { .. }
                | typed::ShapeItem::MergePaths { .. }
                | typed::ShapeItem::OffsetPaths { .. }
                | typed::ShapeItem::Repeater { .. }
                | typed::ShapeItem::Other { .. } => operators.push(item),
                _ => {}
            }
        }
        let mut push = |mut shape: AeShape| {
            shape.group_path = group_path.clone();
            shape.group_position_x = Some(tracked(&group.position)[0]);
            shape.group_position_y = Some(tracked(&group.position)[1]);
            shape.group_anchor_x = Some(tracked(&group.anchor)[0]);
            shape.group_anchor_y = Some(tracked(&group.anchor)[1]);
            shape.group_scale_x = Some(tracked(&group.scale)[0]);
            shape.group_scale_y = Some(tracked(&group.scale)[1]);
            shape.group_rotation = Some(tracked(&group.rotation));
            shape.group_opacity = Some(tracked(&group.opacity));
            for paint in &paints {
                match paint {
                    typed::ShapeItem::Fill {
                        color,
                        opacity,
                        fill_rule,
                        ..
                    } => {
                        shape.has_fill = true;
                        shape.fill_color = color.as_ref().and_then(|c| rgba_hex(&tracked(c)));
                        shape.fill_opacity = opacity.as_ref().map(|value| tracked(value) * 100.0);
                        shape.fill_composite = Some(
                            if fill_rule.is_some_and(|rule| tracked(&rule) == 2) {
                                "evenodd"
                            } else {
                                "nonzero"
                            }
                            .to_string(),
                        );
                    }
                    typed::ShapeItem::Stroke { stroke, .. } => {
                        shape.has_stroke = true;
                        shape.stroke_color = stroke
                            .color
                            .as_ref()
                            .and_then(|color| rgba_hex(&tracked(color)));
                        shape.stroke_width = stroke.width.as_ref().map(tracked);
                        shape.stroke_opacity =
                            stroke.opacity.as_ref().map(|value| tracked(value) * 100.0);
                        shape.line_cap = Some(stroke_cap_name(tracked(&stroke.cap)).to_string());
                        shape.line_join = Some(stroke_join_name(tracked(&stroke.join)).to_string());
                        shape.line_miter_limit = stroke.miter_limit.as_ref().map(tracked);
                        if stroke.dash_spacing.is_some() || stroke.dash_gap.is_some() {
                            shape.has_dash = true;
                            shape.dash_spacing = stroke.dash_spacing.as_ref().map(tracked);
                            shape.dash_gap = stroke.dash_gap.as_ref().map(tracked);
                            shape.dash_offset = stroke.dash_offset.as_ref().map(tracked);
                        }
                    }
                    typed::ShapeItem::GradientFill {
                        gradient_type,
                        start,
                        end,
                        ..
                    } => {
                        shape.has_fill = true;
                        shape.gradient_type = Some(
                            match tracked(gradient_type) {
                                typed::GradientType::Linear => "linear",
                                typed::GradientType::Radial => "radial",
                                typed::GradientType::Other(_) => "other",
                            }
                            .to_string(),
                        );
                        if let Some(start) = start.as_ref().map(tracked) {
                            shape.gradient_start_x = Some(start[0]);
                            shape.gradient_start_y = Some(start[1]);
                        }
                        if let Some(end) = end.as_ref().map(tracked) {
                            shape.gradient_end_x = Some(end[0]);
                            shape.gradient_end_y = Some(end[1]);
                        }
                    }
                    _ => {}
                }
            }
            for operator in &operators {
                match operator {
                    typed::ShapeItem::TrimPaths {
                        start, end, offset, ..
                    } => {
                        shape.trim_start = start.as_ref().map(tracked);
                        shape.trim_end = end.as_ref().map(tracked);
                        shape.trim_offset = offset.as_ref().map(tracked);
                    }
                    typed::ShapeItem::RoundCorners { radius, .. } => {
                        shape.round_radius = radius.as_ref().map(tracked);
                    }
                    typed::ShapeItem::MergePaths { mode, .. } => {
                        shape.merge_mode = Some(tracked(mode));
                    }
                    typed::ShapeItem::OffsetPaths { amount, .. } => {
                        shape.offset_amount = amount.as_ref().map(tracked);
                    }
                    typed::ShapeItem::Repeater {
                        copies,
                        offset,
                        rotation,
                        scale,
                        ..
                    } => {
                        let copies = tracked(copies);
                        shape.repeater_copies = Some(copies);
                        let offset = tracked(offset);
                        shape.repeater_offset_x = Some(offset[0]);
                        shape.repeater_offset_y = Some(offset[1]);
                        shape.repeater_rotation = rotation.as_ref().map(tracked);
                        shape.repeater_scale = scale.as_ref().map(tracked);
                    }
                    typed::ShapeItem::Other { match_name, name } => {
                        operator_json.insert(
                            match_name.clone(),
                            name.clone()
                                .map_or(serde_json::Value::Null, |v| serde_json::json!(v)),
                        );
                    }
                    _ => {}
                }
            }
            if !operator_json.is_empty() {
                shape.operators = Some(serde_json::Value::Object(operator_json.clone()));
            }
            out.push(shape);
        };
        let mut had_geometry = false;
        for item in &group.items {
            match item {
                typed::ShapeItem::Rect {
                    size,
                    position,
                    roundness,
                    ..
                } => {
                    had_geometry = true;
                    let mut shape = AeShape {
                        shape_type: "rect".to_string(),
                        shape_size_x: size.as_ref().map(|v| tracked(v)[0]),
                        shape_size_y: size.as_ref().map(|v| tracked(v)[1]),
                        pos_offset_x: Some(tracked(position)[0]),
                        pos_offset_y: Some(tracked(position)[1]),
                        rect_roundness: roundness.as_ref().map(tracked),
                        ..AeShape::default()
                    };
                    shape
                        .fill_composite
                        .get_or_insert_with(|| "nonzero".to_string());
                    push(shape);
                }
                typed::ShapeItem::Ellipse { size, position, .. } => {
                    had_geometry = true;
                    push(AeShape {
                        shape_type: "ellipse".to_string(),
                        shape_size_x: size.as_ref().map(|v| tracked(v)[0]),
                        shape_size_y: size.as_ref().map(|v| tracked(v)[1]),
                        pos_offset_x: Some(tracked(position)[0]),
                        pos_offset_y: Some(tracked(position)[1]),
                        ..AeShape::default()
                    });
                }
                typed::ShapeItem::Polystar {
                    star_type,
                    points,
                    outer_radius,
                    outer_roundness,
                    inner_radius,
                    inner_roundness,
                    rotation,
                    ..
                } => {
                    had_geometry = true;
                    let polygon = tracked(star_type) == typed::PolystarType::Polygon;
                    push(AeShape {
                        shape_type: if polygon { "polygon" } else { "star" }.to_string(),
                        poly_points: Some(tracked(points)),
                        outer_radius: Some(tracked(outer_radius)),
                        outer_roundness: Some(tracked(outer_roundness)),
                        inner_radius: Some(tracked(inner_radius)),
                        inner_roundness: inner_roundness.as_ref().map(tracked),
                        rotation: Some(tracked(rotation)),
                        ..AeShape::default()
                    });
                }
                typed::ShapeItem::Path { paths, .. } => {
                    had_geometry = true;
                    let json = paths
                        .iter()
                        .map(|path| shape_path_json(path, 1, 1))
                        .collect::<Vec<_>>();
                    push(AeShape {
                        shape_type: "path".to_string(),
                        vertices_json: serde_json::to_string(&json).ok(),
                        ..AeShape::default()
                    });
                }
                _ => {}
            }
        }
        if !had_geometry && (!paints.is_empty() || !operators.is_empty()) {
            push(AeShape {
                shape_type: "operator".to_string(),
                ..AeShape::default()
            });
        }
    }
    out
}
