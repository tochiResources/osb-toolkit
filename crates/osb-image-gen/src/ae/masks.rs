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

/// Parse the path JSON of a mask (object, array of path objects or point list).
pub fn mask_paths(mask: &AeMask) -> Vec<(BezierPath, bool)> {
    let value = mask
        .path
        .clone()
        .or_else(|| mask.path_keys.first().and_then(|key| key.value.clone()));
    let Some(value) = value else {
        return Vec::new();
    };
    match &value {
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
        _ => path_from_object(&value).into_iter().collect(),
    }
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
) -> Result<Option<RgbaImage>, String> {
    let paths = mask_paths(mask);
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
    if layer.masks.is_empty() {
        return Ok(());
    }
    let (width, height) = image.dimensions();
    let mut total: Option<Vec<f32>> = None;
    for mask in &layer.masks {
        let Some(mask_polygon) = mask_image(mask, width, height, scale)? else {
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
