//! Ae mask paths to rendered coverage and alpha application.

use image::{Rgba, RgbaImage};
use osb_api::after_effects::{AeLayer, AeMask};
use osb_api::{RenderShapesRequest, RgbaColor, Shape, ShapeKind, Vector2};

use crate::compose::{apply_mask, MaskOptions};
use crate::vector::{BezierPath, PathVertex};

fn vec2(value: &serde_json::Value) -> Option<Vector2> {
    let array = value.as_array()?;
    Some(Vector2 {
        x: array.first()?.as_f64()?,
        y: array
            .get(1)
            .and_then(serde_json::Value::as_f64)
            .unwrap_or(0.0),
    })
}

fn path_from_object(value: &serde_json::Value) -> Option<(BezierPath, bool)> {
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
                .and_then(vec2)?;
            let in_handle = vertex
                .get("inHandle")
                .or_else(|| vertex.get("in"))
                .and_then(vec2)
                .unwrap_or(position);
            let out_handle = vertex
                .get("outHandle")
                .or_else(|| vertex.get("out"))
                .and_then(vec2)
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
        let points: Vec<Vector2> = points.iter().filter_map(vec2).collect();
        if !points.is_empty() {
            return Some((BezierPath::polygon(points, closed), closed));
        }
    }
    None
}

/// Parse a path JSON value (object, array of path objects or point list).
fn parse_mask_value(value: &serde_json::Value) -> Vec<(BezierPath, bool)> {
    match value {
        serde_json::Value::Array(items) => {
            let mut out: Vec<(BezierPath, bool)> =
                items.iter().filter_map(path_from_object).collect();
            if out.is_empty() {
                let mut points = Vec::new();
                for item in items {
                    if let Some(point) = vec2(item) {
                        points.push(point);
                    } else if let Some(inner) =
                        item.get("points").and_then(serde_json::Value::as_array)
                    {
                        points.extend(inner.iter().filter_map(vec2));
                    }
                }
                if !points.is_empty() {
                    out.push((BezierPath::polygon(points, true), true));
                }
            }
            out
        }
        _ => path_from_object(value).into_iter().collect(),
    }
}

fn lerp_vec2(a: Vector2, b: Vector2, t: f64) -> Vector2 {
    Vector2 {
        x: a.x + (b.x - a.x) * t,
        y: a.y + (b.y - a.y) * t,
    }
}

fn interpolate_paths(
    a: &[(BezierPath, bool)],
    b: &[(BezierPath, bool)],
    t: f64,
) -> Vec<(BezierPath, bool)> {
    if a.len() != b.len() {
        return if t < 0.5 { a.to_vec() } else { b.to_vec() };
    }
    a.iter()
        .zip(b)
        .map(|((path_a, closed_a), (path_b, closed_b))| {
            if path_a.vertices.len() != path_b.vertices.len() {
                return (
                    if t < 0.5 {
                        path_a.clone()
                    } else {
                        path_b.clone()
                    },
                    if t < 0.5 { *closed_a } else { *closed_b },
                );
            }
            let vertices = path_a
                .vertices
                .iter()
                .zip(&path_b.vertices)
                .map(|(va, vb)| PathVertex {
                    position: lerp_vec2(va.position, vb.position, t),
                    in_handle: lerp_vec2(va.in_handle, vb.in_handle, t),
                    out_handle: lerp_vec2(va.out_handle, vb.out_handle, t),
                })
                .collect();
            (BezierPath::new(vertices, *closed_a), *closed_a)
        })
        .collect()
}

/// Sample a mask's path at `time_ms`, interpolating animated `path_keys` when
/// their values are present.
pub fn mask_paths_at(mask: &AeMask, time_ms: f64) -> Vec<(BezierPath, bool)> {
    let mut keys: Vec<(f64, Vec<(BezierPath, bool)>)> = mask
        .path_keys
        .iter()
        .filter_map(|key| {
            let value = key.value.as_ref()?;
            let paths = parse_mask_value(value);
            (!paths.is_empty()).then_some((key.time, paths))
        })
        .collect();
    keys.sort_by(|a, b| a.0.total_cmp(&b.0));
    if keys.len() >= 2 {
        let first = &keys[0];
        if time_ms <= first.0 {
            return first.1.clone();
        }
        let last = &keys[keys.len() - 1];
        if time_ms >= last.0 {
            return last.1.clone();
        }
        for pair in keys.windows(2) {
            if time_ms <= pair[1].0 {
                let span = (pair[1].0 - pair[0].0).max(1e-9);
                let t = ((time_ms - pair[0].0) / span).clamp(0.0, 1.0);
                return interpolate_paths(&pair[0].1, &pair[1].1, t);
            }
        }
        return last.1.clone();
    }
    if let Some((_, paths)) = keys.first() {
        return paths.clone();
    }
    let value = mask
        .path
        .clone()
        .or_else(|| mask.path_keys.first().and_then(|key| key.value.clone()));
    value.as_ref().map(parse_mask_value).unwrap_or_default()
}

/// Parse the path JSON of a mask (object, array of path objects or point list).
pub fn mask_paths(mask: &AeMask) -> Vec<(BezierPath, bool)> {
    mask_paths_at(mask, 0.0)
}

/// The maximum extent of any mask path relative to the layer origin.
pub fn mask_extent(layer: &AeLayer, scale: f64) -> Option<f64> {
    let mut extent: Option<f64> = None;
    for mask in &layer.masks {
        for (path, _) in mask_paths(mask) {
            for vertex in &path.vertices {
                for point in [vertex.position, vertex.in_handle, vertex.out_handle] {
                    let radius = point.x.abs().max(point.y.abs()) * scale
                        + (mask.feather_x.abs().max(mask.feather_y.abs()) + mask.expansion.abs())
                            * scale;
                    extent = Some(extent.map_or(radius, |current: f64| current.max(radius)));
                }
            }
        }
    }
    extent
}

fn coverage_of(mask_image: &RgbaImage) -> Vec<f32> {
    mask_image
        .pixels()
        .map(|pixel| f32::from(pixel[3]) / 255.0)
        .collect()
}

fn mask_image(
    mask: &AeMask,
    width: u32,
    height: u32,
    scale: f64,
    time_ms: f64,
) -> Result<Option<RgbaImage>, String> {
    let paths = mask_paths_at(mask, time_ms);
    if paths.is_empty() {
        return Ok(None);
    }
    let offset = Vector2 {
        x: width as f64 / 2.0,
        y: height as f64 / 2.0,
    };
    let mut shapes = Vec::new();
    for (path, _closed) in paths {
        let points: Vec<Vector2> = path
            .flatten(16)
            .into_iter()
            .map(|point| Vector2 {
                x: point.x * scale + offset.x,
                y: point.y * scale + offset.y,
            })
            .collect();
        if points.len() < 3 {
            continue;
        }
        shapes.push(Shape {
            kind: ShapeKind::Polygon,
            center: Vector2 { x: 0.0, y: 0.0 },
            size: Vector2 { x: 0.0, y: 0.0 },
            corner_radius: None,
            points: Some(points),
            curve_kind: None,
            text: None,
            clip: None,
            boolean_operation: None,
            fill: Some(RgbaColor {
                r: 255,
                g: 255,
                b: 255,
                a: 255,
            }),
            fill_gradient: None,
            fill_multi_gradient: None,
            fill_rule: None,
            fill_pattern: None,
            stroke: None,
            stroke_width: None,
            dash: None,
            dash_offset: None,
            stroke_taper: None,
            cap: None,
            join: None,
        });
    }
    if shapes.is_empty() {
        return Ok(None);
    }
    let mask = crate::render_image(&RenderShapesRequest {
        width,
        height,
        background: None,
        shapes,
        output: String::new(),
        supersample: None,
    })?;
    Ok(Some(mask))
}

/// Apply a layer's masks to a rendered layer image. Mask coordinates are in
/// composition pixels, scaled by `scale` around the layer's centered origin.
pub fn apply_masks(image: &mut RgbaImage, layer: &AeLayer, scale: f64) -> Result<(), String> {
    apply_masks_at(image, layer, scale, 0.0)
}

/// Apply masks at a composition time, interpolating animated mask paths.
pub fn apply_masks_at(
    image: &mut RgbaImage,
    layer: &AeLayer,
    scale: f64,
    time_ms: f64,
) -> Result<(), String> {
    if layer.masks.is_empty() {
        return Ok(());
    }
    let (width, height) = image.dimensions();
    let mut total: Option<Vec<f32>> = None;
    for mask in &layer.masks {
        let Some(mask_polygon) = mask_image(mask, width, height, scale, time_ms)? else {
            continue;
        };
        // Apply feather/expansion/inversion/opacity to an opaque white image so
        // its alpha becomes the mask's processed coverage.
        let mut processed = RgbaImage::from_pixel(width, height, Rgba([255, 255, 255, 255]));
        let feather = (mask.feather_x + mask.feather_y) / 2.0 * scale;
        apply_mask(
            &mut processed,
            &mask_polygon,
            &MaskOptions {
                feather,
                expansion: mask.expansion * scale,
                inverted: mask.inverted,
                opacity: (mask.opacity / 100.0).clamp(0.0, 1.0),
            },
        );
        let coverage = coverage_of(&processed);
        total = Some(match total {
            None => coverage,
            Some(current) => current
                .into_iter()
                .zip(coverage)
                .map(|(a, b)| match mask.mode.as_str() {
                    "subtract" => a * (1.0 - b),
                    "intersect" => a * b,
                    "lighten" => a.max(b),
                    "darken" => a.min(b),
                    "difference" => (a - b).abs(),
                    "none" => a,
                    _ => (a + b - a * b).clamp(0.0, 1.0),
                })
                .collect(),
        });
    }
    if let Some(total) = total {
        for (pixel, coverage) in image.pixels_mut().zip(total) {
            pixel[3] = (f32::from(pixel[3]) * coverage).round().clamp(0.0, 255.0) as u8;
        }
    }
    Ok(())
}
