//! After Effects shape layer to wire `Shape` conversion.

use std::f64::consts::TAU;

use osb_api::after_effects::{AeLayer, AeShape};
use osb_api::{
    BooleanOperation, CurveKind, FillRule, GradientFill, GradientKind, GradientStop, LineCap,
    LineJoin, RgbaColor, Shape, ShapeKind, Vector2,
};

use crate::vector::{BezierPath, PathVertex, Transform2d};

/// Parse a `#rrggbb` color with an opacity percentage into RGBA.
pub fn parse_hex(text: Option<&str>, opacity: f64) -> Option<RgbaColor> {
    let text = text?.trim().trim_start_matches('#');
    if text.len() < 6 || !text.is_ascii() {
        return None;
    }
    let byte = |index: usize| u8::from_str_radix(&text[index..index + 2], 16).ok();
    let alpha = (opacity.clamp(0.0, 100.0) / 100.0 * 255.0)
        .round()
        .clamp(0.0, 255.0) as u8;
    Some(RgbaColor {
        r: byte(0)?,
        g: byte(2)?,
        b: byte(4)?,
        a: alpha,
    })
}

fn point(value: &serde_json::Value) -> Option<Vector2> {
    if let Some(array) = value.as_array() {
        return Some(Vector2 {
            x: array.first().and_then(serde_json::Value::as_f64)?,
            y: array
                .get(1)
                .and_then(serde_json::Value::as_f64)
                .unwrap_or(0.0),
        });
    }
    if let Some(object) = value.as_object() {
        return Some(Vector2 {
            x: object
                .get("x")
                .or_else(|| object.get("0"))
                .and_then(serde_json::Value::as_f64)?,
            y: object
                .get("y")
                .or_else(|| object.get("1"))
                .and_then(serde_json::Value::as_f64)
                .unwrap_or(0.0),
        });
    }
    None
}

fn parse_path_object(value: &serde_json::Value) -> Option<(BezierPath, bool)> {
    if let Some(vertices) = value.get("vertices").and_then(serde_json::Value::as_array) {
        let closed = value
            .get("closed")
            .and_then(serde_json::Value::as_bool)
            .unwrap_or(true);
        let mut out = Vec::new();
        for vertex in vertices {
            let position = vertex
                .get("position")
                .or_else(|| vertex.get("point"))
                .and_then(point)?;
            let in_handle = vertex
                .get("inHandle")
                .or_else(|| vertex.get("in"))
                .and_then(point)
                .unwrap_or(position);
            let out_handle = vertex
                .get("outHandle")
                .or_else(|| vertex.get("out"))
                .and_then(point)
                .unwrap_or(position);
            out.push(PathVertex {
                position,
                in_handle,
                out_handle,
            });
        }
        if !out.is_empty() {
            return Some((BezierPath::new(out, closed), closed));
        }
    }
    if let Some(points) = value.get("points").and_then(serde_json::Value::as_array) {
        let closed = value
            .get("closed")
            .and_then(serde_json::Value::as_bool)
            .unwrap_or(true);
        let points: Vec<Vector2> = points.iter().filter_map(point).collect();
        if !points.is_empty() {
            return Some((BezierPath::polygon(points, closed), closed));
        }
    }
    None
}

fn vertices_paths(text: &str) -> Vec<(BezierPath, bool)> {
    let Ok(value) = serde_json::from_str::<serde_json::Value>(text) else {
        return Vec::new();
    };
    match &value {
        serde_json::Value::Array(items) => {
            let mut out = Vec::new();
            for item in items {
                if let Some(path) = parse_path_object(item) {
                    out.push(path);
                } else if let Some(point) = point(item) {
                    let _ = point;
                }
            }
            if out.is_empty() {
                // A plain point list.
                let points: Vec<Vector2> = items.iter().filter_map(point).collect();
                if !points.is_empty() {
                    out.push((BezierPath::polygon(points, true), true));
                }
            }
            out
        }
        _ => parse_path_object(&value).into_iter().collect(),
    }
}

fn rounded_rect_path(center: Vector2, size: Vector2, radius: f64) -> BezierPath {
    let half_w = (size.x / 2.0).abs();
    let half_h = (size.y / 2.0).abs();
    let radius = radius.clamp(0.0, half_w.min(half_h));
    if radius <= 1e-6 {
        return BezierPath::polygon(
            vec![
                Vector2 {
                    x: center.x - half_w,
                    y: center.y - half_h,
                },
                Vector2 {
                    x: center.x + half_w,
                    y: center.y - half_h,
                },
                Vector2 {
                    x: center.x + half_w,
                    y: center.y + half_h,
                },
                Vector2 {
                    x: center.x - half_w,
                    y: center.y + half_h,
                },
            ],
            true,
        );
    }
    let corners = [
        (
            center.x - half_w + radius,
            center.y - half_h + radius,
            180.0_f64,
        ),
        (
            center.x + half_w - radius,
            center.y - half_h + radius,
            270.0,
        ),
        (center.x + half_w - radius, center.y + half_h - radius, 0.0),
        (center.x - half_w + radius, center.y + half_h - radius, 90.0),
    ];
    let mut points = Vec::new();
    for (arc_x, arc_y, start) in corners {
        for step in 0..=8 {
            let angle = (start + 90.0 * step as f64 / 8.0).to_radians();
            points.push(Vector2 {
                x: arc_x + radius * angle.cos(),
                y: arc_y + radius * angle.sin(),
            });
        }
    }
    BezierPath::polygon(points, true)
}

fn geometry_paths(shape: &AeShape) -> Vec<(BezierPath, bool)> {
    let center = Vector2 {
        x: shape.pos_offset_x.unwrap_or(0.0),
        y: shape.pos_offset_y.unwrap_or(0.0),
    };
    let size = Vector2 {
        x: shape.shape_size_x.unwrap_or(100.0),
        y: shape.shape_size_y.unwrap_or(100.0),
    };
    match shape.shape_type.as_str() {
        "rect" => vec![(
            rounded_rect_path(center, size, shape.rect_roundness.unwrap_or(0.0)),
            true,
        )],
        "ellipse" | "circle" => {
            const STEPS: usize = 64;
            let points = (0..STEPS)
                .map(|index| {
                    let angle = TAU * index as f64 / STEPS as f64;
                    Vector2 {
                        x: center.x + size.x / 2.0 * angle.cos(),
                        y: center.y + size.y / 2.0 * angle.sin(),
                    }
                })
                .collect();
            vec![(BezierPath::polygon(points, true), true)]
        }
        "star" | "polygon" => {
            let points_count = shape.poly_points.unwrap_or(5.0).round().clamp(3.0, 256.0) as usize;
            let outer = shape.outer_radius.unwrap_or(size.x.max(size.y) / 2.0);
            let inner = shape.inner_radius.unwrap_or(outer * 0.5);
            let rotation = shape.rotation.unwrap_or(0.0) - 90.0;
            let star = shape.shape_type == "star" && inner > 0.0 && inner < outer;
            let total = if star { points_count * 2 } else { points_count };
            let points = (0..total)
                .map(|index| {
                    let angle = (rotation + index as f64 * 360.0 / total as f64).to_radians();
                    let radius = if star && index % 2 == 1 { inner } else { outer };
                    Vector2 {
                        x: center.x + radius * angle.cos(),
                        y: center.y + radius * angle.sin(),
                    }
                })
                .collect();
            vec![(BezierPath::polygon(points, true), true)]
        }
        "path" => shape
            .vertices_json
            .as_deref()
            .map(vertices_paths)
            .filter(|paths| !paths.is_empty())
            .unwrap_or_default(),
        _ => Vec::new(),
    }
}

fn find_operator_value(value: &serde_json::Value, hints: &[&str], time_ms: f64) -> Option<f64> {
    match value {
        serde_json::Value::Object(map) => {
            for (key, raw) in map {
                let lower = key.to_ascii_lowercase();
                if hints.iter().any(|hint| lower.contains(hint)) {
                    let sampled = super::effects::sample_param(raw, time_ms);
                    if let Some(number) = super::effects::number_of(&sampled) {
                        return Some(number);
                    }
                }
            }
            map.values()
                .find_map(|child| find_operator_value(child, hints, time_ms))
        }
        serde_json::Value::Array(items)
            if !items.is_empty()
                && items.iter().all(|item| {
                    item.as_object()
                        .is_some_and(|map| map.contains_key("time") && map.contains_key("value"))
                }) =>
        {
            let sampled = super::effects::sample_param(value, time_ms);
            super::effects::number_of(&sampled)
        }
        serde_json::Value::Array(items) => items
            .iter()
            .find_map(|child| find_operator_value(child, hints, time_ms)),
        _ => None,
    }
}

fn operator_number(
    shape: &AeShape,
    field: Option<f64>,
    hints: &[&str],
    time_ms: f64,
) -> Option<f64> {
    let animated = shape
        .operators
        .as_ref()
        .and_then(|operators| find_operator_value(operators, hints, time_ms));
    animated.or(field)
}

fn apply_operators(shape: &AeShape, mut path: BezierPath, time_ms: f64) -> Vec<BezierPath> {
    let trim_start = operator_number(
        shape,
        shape.trim_start,
        &["trim start", "trimstart"],
        time_ms,
    );
    let trim_end = operator_number(shape, shape.trim_end, &["trim end", "trimend"], time_ms);
    if let (Some(start), Some(end)) = (trim_start, trim_end) {
        let offset = operator_number(
            shape,
            shape.trim_offset,
            &["trim offset", "trimoffset"],
            time_ms,
        )
        .unwrap_or(0.0);
        path = path.trim(start, end, offset);
    }
    if let Some(radius) = operator_number(
        shape,
        shape.round_radius,
        &["round corner", "round radius", "roundness"],
        time_ms,
    )
    .filter(|radius| *radius > 0.0)
    {
        path = path.round_corners(radius, 8);
    }
    if let Some(amount) = operator_number(
        shape,
        shape.offset_amount,
        &["offset amount", "offset paths"],
        time_ms,
    )
    .filter(|amount| amount.abs() > 1e-9)
    {
        path = path.offset(amount);
    }
    if let Some(amount) = operator_number(shape, shape.pucker_amount, &["pucker", "bloat"], time_ms)
        .filter(|amount| amount.abs() > 1e-9)
    {
        path = path.pucker_bloat(amount);
    }
    if let Some(angle) = operator_number(shape, shape.twist_angle, &["twist"], time_ms)
        .filter(|angle| angle.abs() > 1e-9)
    {
        path = path.twist(angle);
    }
    if let Some(size) = operator_number(shape, shape.zigzag_size, &["zigzag", "zig zag"], time_ms)
        .filter(|size| size.abs() > 1e-9)
    {
        let ridges = operator_number(
            shape,
            shape.zigzag_ridges,
            &["zigzag ridges", "zig zag ridges", "ridges"],
            time_ms,
        )
        .unwrap_or(4.0)
        .round()
        .max(1.0) as usize;
        path = path.zigzag(size, ridges);
    }
    if let Some(amount) = operator_number(
        shape,
        shape.wiggle_amount,
        &["wiggle amount", "wiggle"],
        time_ms,
    )
    .filter(|amount| amount.abs() > 1e-9)
    {
        let frequency = operator_number(
            shape,
            shape.wiggle_frequency,
            &["wiggle frequency", "frequency"],
            time_ms,
        )
        .unwrap_or(2.0);
        let seed = (time_ms * 1000.0).round().max(0.0) as u64;
        path = path.wiggle(amount, frequency, seed);
    }
    let repeater_copies = operator_number(
        shape,
        shape.repeater_copies,
        &["repeater copies", "copies"],
        time_ms,
    );
    let copies = repeater_copies
        .filter(|copies| *copies > 1.0)
        .map(|copies| copies.round().clamp(1.0, 256.0) as u32)
        .unwrap_or(1);
    if copies > 1 {
        let scale = operator_number(shape, shape.repeater_scale, &["repeater scale"], time_ms)
            .unwrap_or(100.0)
            / 100.0;
        let anchor = Vector2 {
            x: shape.group_anchor_x.unwrap_or(0.0),
            y: shape.group_anchor_y.unwrap_or(0.0),
        };
        let offset_x = operator_number(
            shape,
            shape.repeater_offset_x,
            &["repeater offset x", "repeater offset"],
            time_ms,
        )
        .unwrap_or(0.0);
        let offset_y = operator_number(
            shape,
            shape.repeater_offset_y,
            &["repeater offset y"],
            time_ms,
        )
        .unwrap_or(0.0);
        let rotation = operator_number(
            shape,
            shape.repeater_rotation,
            &["repeater rotation"],
            time_ms,
        )
        .unwrap_or(0.0);
        path.repeat(
            copies,
            Vector2 {
                x: offset_x,
                y: offset_y,
            },
            rotation,
            scale,
            anchor,
        )
    } else {
        vec![path]
    }
}

fn line_cap(text: Option<&str>) -> LineCap {
    match text.unwrap_or("butt") {
        "round" => LineCap::Round,
        "square" => LineCap::Square,
        _ => LineCap::Butt,
    }
}

fn line_join(text: Option<&str>) -> LineJoin {
    match text.unwrap_or("miter") {
        "round" => LineJoin::Round,
        "bevel" => LineJoin::Bevel,
        _ => LineJoin::Miter,
    }
}

fn wire_shape(
    points: Vec<Vector2>,
    closed: bool,
    shape: &AeShape,
    group_opacity: f64,
    scale: f64,
) -> Shape {
    let fill_opacity = shape.fill_opacity.unwrap_or(100.0) * group_opacity / 100.0;
    let stroke_opacity = shape.stroke_opacity.unwrap_or(100.0) * group_opacity / 100.0;
    let fill = if shape.has_fill {
        parse_hex(shape.fill_color.as_deref(), fill_opacity)
            .or_else(|| parse_hex(Some("#ffffff"), fill_opacity))
    } else {
        None
    };
    let stroke = if shape.has_stroke {
        parse_hex(shape.stroke_color.as_deref(), stroke_opacity)
            .or_else(|| parse_hex(Some("#000000"), stroke_opacity))
    } else {
        None
    };
    let fill_multi_gradient = if shape.has_fill
        && shape.gradient_type.is_some()
        && matches!(shape.gradient_type.as_deref(), Some("linear" | "radial"))
    {
        let start_color = fill.unwrap_or(RgbaColor {
            r: 255,
            g: 255,
            b: 255,
            a: 255,
        });
        let mut end_color = start_color;
        end_color.a = 0;
        Some(GradientFill {
            kind: if shape.gradient_type.as_deref() == Some("radial") {
                GradientKind::Radial
            } else {
                GradientKind::Linear
            },
            from: Vector2 {
                x: shape.gradient_start_x.unwrap_or(-50.0) * scale,
                y: shape.gradient_start_y.unwrap_or(0.0) * scale,
            },
            to: Vector2 {
                x: shape.gradient_end_x.unwrap_or(50.0) * scale,
                y: shape.gradient_end_y.unwrap_or(0.0) * scale,
            },
            stops: vec![
                GradientStop {
                    offset: 0.0,
                    color: start_color,
                },
                GradientStop {
                    offset: 1.0,
                    color: end_color,
                },
            ],
        })
    } else {
        None
    };
    let mut fill_body = fill;
    if fill_multi_gradient.is_some() {
        fill_body = None;
    }
    Shape {
        kind: if closed {
            ShapeKind::Polygon
        } else {
            ShapeKind::Path
        },
        center: Vector2 { x: 0.0, y: 0.0 },
        size: Vector2 { x: 0.0, y: 0.0 },
        corner_radius: None,
        points: Some(points),
        curve_kind: (!closed).then_some(CurveKind::Linear),
        text: None,
        clip: None,
        boolean_operation: None::<BooleanOperation>,
        fill: fill_body,
        fill_gradient: None,
        fill_multi_gradient,
        fill_rule: Some(if shape.fill_composite.as_deref() == Some("evenodd") {
            FillRule::EvenOdd
        } else {
            FillRule::NonZero
        }),
        fill_pattern: None,
        stroke,
        stroke_width: shape.stroke_width.map(|width| width * scale),
        dash: if shape.has_dash {
            shape
                .dash_spacing
                .map(|dash| [dash * scale, shape.dash_gap.unwrap_or(dash) * scale])
        } else {
            None
        },
        dash_offset: shape.dash_offset.map(|offset| offset * scale),
        stroke_taper: None,
        cap: Some(line_cap(shape.line_cap.as_deref())),
        join: Some(line_join(shape.line_join.as_deref())),
    }
}

/// Convert all shape items of a layer into wire shapes in storyboard units
/// (`scale` maps composition pixels to storyboard units).
pub fn shape_wires(layer: &AeLayer, scale: f64) -> Result<Vec<Shape>, String> {
    shape_wires_at(layer, scale, 0.0)
}

/// Convert all shape items of a layer at a composition time, sampling keyed
/// operator parameters from `operators` JSON.
pub fn shape_wires_at(layer: &AeLayer, scale: f64, time_ms: f64) -> Result<Vec<Shape>, String> {
    let mut out = Vec::new();
    for item in &layer.shapes {
        let group_opacity = item.group_opacity.unwrap_or(100.0).clamp(0.0, 100.0);
        let group_transform = {
            let anchor = Vector2 {
                x: item.group_anchor_x.unwrap_or(0.0),
                y: item.group_anchor_y.unwrap_or(0.0),
            };
            let position = Vector2 {
                x: item.group_position_x.unwrap_or(0.0),
                y: item.group_position_y.unwrap_or(0.0),
            };
            let scale_vec = Vector2 {
                x: item.group_scale_x.unwrap_or(100.0) / 100.0,
                y: item.group_scale_y.unwrap_or(100.0) / 100.0,
            };
            let local = Transform2d::scale(scale_vec)
                .compose(&Transform2d::rotate(item.group_rotation.unwrap_or(0.0)))
                .around(anchor);
            local
                .compose(&Transform2d::translate(position))
                .compose(&Transform2d::scale(Vector2 { x: scale, y: scale }))
        };
        for (path, closed) in geometry_paths(item) {
            for copy in apply_operators(item, path, time_ms) {
                let transformed = copy.transform(&group_transform);
                let points = transformed.flatten(16);
                if points.len() < 2 {
                    continue;
                }
                out.push(wire_shape(points, closed, item, group_opacity, scale));
            }
        }
    }
    Ok(out)
}
