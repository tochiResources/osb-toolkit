use super::extract::{color_channel_from_stream, first_color, first_number};
use super::*;

fn geometry_type(match_name: &str) -> Option<&'static str> {
    match match_name {
        "ADBE Vector Shape - Rect" => Some("rect"),
        "ADBE Vector Shape - Ellipse" => Some("ellipse"),
        "ADBE Vector Shape - Star" => Some("star"),
        "ADBE Vector Shape - Group" => Some("path"),
        _ => None,
    }
}

fn apply_geometry(shape: &mut AeShape, geometry: &osb_ae::Property) {
    let value =
        |name: &str| find_property(&geometry.properties, name).and_then(first_stream_values);
    match shape.shape_type.as_str() {
        "rect" => {
            if let Some(size) = value("ADBE Vector Rect Size") {
                shape.shape_size_x = size.first().copied();
                shape.shape_size_y = size.get(1).copied();
            }
            if let Some(pos) = value("ADBE Vector Rect Position") {
                shape.pos_offset_x = pos.first().copied();
                shape.pos_offset_y = pos.get(1).copied();
            }
            shape.rect_roundness =
                find_property(&geometry.properties, "ADBE Vector Rect Roundness")
                    .and_then(first_number);
        }
        "ellipse" => {
            if let Some(size) = value("ADBE Vector Ellipse Size") {
                shape.shape_size_x = size.first().copied();
                shape.shape_size_y = size.get(1).copied();
            }
            if let Some(pos) = value("ADBE Vector Ellipse Position") {
                shape.pos_offset_x = pos.first().copied();
                shape.pos_offset_y = pos.get(1).copied();
            }
        }
        "star" => {
            shape.poly_points = find_property(&geometry.properties, "ADBE Vector Star Points")
                .and_then(first_number);
            shape.outer_radius =
                find_property(&geometry.properties, "ADBE Vector Star Outer Radius")
                    .and_then(first_number);
            shape.inner_radius =
                find_property(&geometry.properties, "ADBE Vector Star Inner Radius")
                    .and_then(first_number);
            shape.rotation = find_property(&geometry.properties, "ADBE Vector Star Rotation")
                .and_then(first_number);
            let roundness = |name_a: &str, name_b: &str| {
                find_property(&geometry.properties, name_a)
                    .or_else(|| find_property(&geometry.properties, name_b))
                    .and_then(first_number)
            };
            shape.outer_roundness = roundness(
                "ADBE Vector Star Outer Roundess",
                "ADBE Vector Star Outer Roundness",
            );
            shape.inner_roundness = roundness(
                "ADBE Vector Star Inner Roundess",
                "ADBE Vector Star Inner Roundness",
            );
        }
        _ => {}
    }
}

fn apply_paint(
    shape: &mut AeShape,
    group: &osb_ae::Property,
    to_ms: &dyn Fn(f64) -> f64,
    fill_channel: &mut Option<AeChannel>,
    stroke_channel: &mut Option<AeChannel>,
) {
    for child in &group.properties {
        match child.match_name.as_str() {
            "ADBE Vector Graphic - Stroke" => {
                shape.has_stroke = true;
                shape.stroke_width = find_property(&child.properties, "ADBE Vector Stroke Width")
                    .and_then(first_number);
                let cap = find_property(&child.properties, "ADBE Vector Stroke Line Cap")
                    .and_then(first_number)
                    .map(|value| match value.round() as i64 {
                        1 => "butt",
                        2 => "round",
                        3 => "square",
                        _ => "butt",
                    })
                    .unwrap_or("butt");
                shape.line_cap = Some(cap.to_string());
                let join = find_property(&child.properties, "ADBE Vector Stroke Line Join")
                    .and_then(first_number)
                    .map(|value| match value.round() as i64 {
                        1 => "miter",
                        2 => "round",
                        3 => "bevel",
                        _ => "miter",
                    })
                    .unwrap_or("miter");
                shape.line_join = Some(join.to_string());
                shape.line_miter_limit =
                    find_property(&child.properties, "ADBE Vector Stroke Miter Limit")
                        .and_then(first_number);
                if let Some(dashes) = find_property(&child.properties, "ADBE Vector Stroke Dashes")
                {
                    if !dashes.properties.is_empty() {
                        shape.has_dash = true;
                        shape.dash_spacing =
                            find_property(&dashes.properties, "ADBE Vector Stroke Dash 1")
                                .and_then(first_number);
                        shape.dash_gap =
                            find_property(&dashes.properties, "ADBE Vector Stroke Gap 1")
                                .and_then(first_number);
                        shape.dash_offset =
                            find_property(&dashes.properties, "ADBE Vector Stroke Offset")
                                .and_then(first_number);
                    }
                }
                if let Some(color) = find_property(&child.properties, "ADBE Vector Stroke Color") {
                    shape.stroke_color = first_color(color);
                    if stroke_channel.is_none() {
                        *stroke_channel = color_channel_from_stream(color, "strokeColor", to_ms);
                    }
                }
            }
            "ADBE Vector Graphic - Fill" => {
                shape.has_fill = true;
                shape.fill_composite = find_property(&child.properties, "ADBE Vector Fill Rule")
                    .and_then(first_number)
                    .map(|value| match value.round() as i64 {
                        2 => "evenodd",
                        _ => "nonzero",
                    })
                    .map(str::to_string);
                if let Some(color) = find_property(&child.properties, "ADBE Vector Fill Color") {
                    shape.fill_color = first_color(color);
                    if fill_channel.is_none() {
                        *fill_channel = color_channel_from_stream(color, "fillColor", to_ms);
                    }
                }
            }
            _ => {}
        }
    }
}

fn walk_shapes(
    group: &osb_ae::Property,
    to_ms: &dyn Fn(f64) -> f64,
    shapes: &mut Vec<AeShape>,
    fill_channel: &mut Option<AeChannel>,
    stroke_channel: &mut Option<AeChannel>,
) {
    for child in &group.properties {
        if let Some(shape_type) = geometry_type(&child.match_name) {
            let mut shape = AeShape {
                shape_type: shape_type.to_string(),
                ..AeShape::default()
            };
            apply_geometry(&mut shape, child);
            apply_paint(&mut shape, group, to_ms, fill_channel, stroke_channel);
            shapes.push(shape);
        } else if !child.properties.is_empty() {
            walk_shapes(child, to_ms, shapes, fill_channel, stroke_channel);
        }
    }
}

pub(super) fn extract_shapes(
    layer: &osb_ae::Layer,
    to_ms: &dyn Fn(f64) -> f64,
    fill_channel: &mut Option<AeChannel>,
    stroke_channel: &mut Option<AeChannel>,
) -> Vec<AeShape> {
    let mut shapes = Vec::new();
    for property in &layer.properties {
        if property.match_name == "ADBE Root Vectors Group" {
            walk_shapes(property, to_ms, &mut shapes, fill_channel, stroke_channel);
        }
    }
    shapes
}
