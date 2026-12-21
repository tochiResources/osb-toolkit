//! Image generation.
//!
//! Renders primitive shapes - rectangle, rounded rectangle, ellipse, circle,
//! line, polygon, smooth path and bitmap text - with solid, gradient or pattern
//! fills, dashed strokes with caps, polygon booleans and supersampled
//! anti-aliasing. Also packs sprite frames into an atlas. Colours blend src-over
//! with 8-bit alpha.

pub mod ae;
pub mod animator;
pub mod compose;
pub mod selector;
pub mod text;
pub mod vector;

use image::imageops::FilterType;
use image::{DynamicImage, Rgba, RgbaImage};
use osb_api::{
    AtlasFrame, AtlasRequest, AtlasResult, FillRule, ImageInfo, LineCap, PatternFill,
    RenderShapesRequest, RgbaColor, Shape, ShapeKind, ShapePatternKind, Vector2,
};
use osb_core::curve::{boolean, Curve, Vec2};

fn load_image(path: &str) -> Result<DynamicImage, String> {
    let bytes = osb_core::io::read(path).map_err(|error| error.to_string())?;
    image::load_from_memory(&bytes).map_err(|error| error.to_string())
}

fn save_image(image: &DynamicImage, output: &str) -> Result<(), String> {
    let format = image::ImageFormat::from_path(output).map_err(|error| error.to_string())?;
    let mut bytes = Vec::new();
    image
        .write_to(&mut std::io::Cursor::new(&mut bytes), format)
        .map_err(|error| error.to_string())?;
    osb_core::io::write(output, bytes)
        .map(|_| ())
        .map_err(|error| error.to_string())
}

/// Renders the requested shapes into an in-memory RGBA image (ignoring the
/// request's `output`).
pub fn render_image(request: &RenderShapesRequest) -> Result<RgbaImage, String> {
    let supersample = request.supersample.unwrap_or(1).clamp(1, 8);
    let scale = supersample as f64;
    let width = request.width.max(1) * supersample;
    let height = request.height.max(1) * supersample;
    let mut canvas = RgbaImage::new(width, height);
    if let Some(background) = request.background {
        for pixel in canvas.pixels_mut() {
            *pixel = to_rgba(background);
        }
    }
    for shape in &request.shapes {
        draw_shape(&mut canvas, shape, scale);
    }
    if supersample > 1 {
        canvas = image::imageops::resize(
            &canvas,
            request.width.max(1),
            request.height.max(1),
            FilterType::Lanczos3,
        );
    }
    Ok(canvas)
}

/// Renders the requested shapes and writes the image to `output`.
pub fn render(request: &RenderShapesRequest) -> Result<ImageInfo, String> {
    let canvas = render_image(request)?;
    if let Some(parent) = std::path::Path::new(&request.output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }
    save_image(&DynamicImage::ImageRgba8(canvas), &request.output)?;
    Ok(ImageInfo {
        width: request.width.max(1),
        height: request.height.max(1),
        format: extension(&request.output),
        color: "Rgba8".to_string(),
        alpha: true,
        frames: 1,
    })
}

fn draw_shape(canvas: &mut RgbaImage, shape: &Shape, scale: f64) {
    if shape.kind == ShapeKind::Text {
        draw_text(canvas, shape, scale);
        return;
    }
    let contours = shape_contours(shape, scale);
    if contours.is_empty() {
        return;
    }
    if shape.fill.is_some()
        || shape.fill_gradient.is_some()
        || shape.fill_multi_gradient.is_some()
        || shape.fill_pattern.is_some()
    {
        let rule = shape.fill_rule.unwrap_or_default();
        let (min_x, min_y, max_x, max_y) = contour_bounds(&contours, canvas);
        for y in min_y..=max_y {
            for x in min_x..=max_x {
                let px = x as f64 + 0.5;
                let py = y as f64 + 0.5;
                if point_in_contours(&contours, px, py, rule) {
                    if let Some(color) = fill_color(shape, px / scale, py / scale) {
                        blend(canvas, x, y, color);
                    }
                }
            }
        }
    }
    if let Some(stroke) = shape.stroke {
        let stroke_width = shape.stroke_width.unwrap_or(1.0).max(1.0) * scale;
        let dash = shape.dash.map(|[dash, gap]| {
            (
                dash * scale,
                gap * scale,
                shape.dash_offset.unwrap_or(0.0) * scale,
            )
        });
        let cap = shape.cap.unwrap_or(LineCap::Butt);
        let join = shape.join.unwrap_or(osb_api::LineJoin::Miter);
        for contour in &contours {
            stroke_contour(
                canvas,
                contour,
                stroke_width,
                stroke,
                dash,
                cap,
                join,
                shape.stroke_taper,
            );
        }
    }
}

#[cfg(test)]
mod animator_tests;
#[cfg(test)]
mod tests;
#[cfg(test)]
mod vector_tests;

mod contours;
use contours::*;
mod draw;
use draw::*;
mod atlas;
pub use atlas::*;
