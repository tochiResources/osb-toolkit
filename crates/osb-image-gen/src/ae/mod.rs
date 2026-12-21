//! After Effects layer rasterization: shapes, text, solids, masks and
//! layer-style approximations rendered into centered RGBA textures.

pub mod extras;
pub mod masks;
pub mod shapes;
pub mod text;

#[cfg(test)]
mod tests;

use image::RgbaImage;
use osb_api::after_effects::{AeItem, AeLayer, AeLayerType};
use osb_api::{RenderShapesRequest, RgbaColor, Vector2};

/// One rendered per-glyph sprite with its animator state.
#[derive(Debug, Clone)]
pub struct AeGlyphImage {
    pub glyph_index: usize,
    pub character: String,
    pub image: RgbaImage,
    /// Center relative to the text layer's local origin (storyboard units).
    pub center: Vector2,
    /// Base glyph cell size in storyboard units.
    pub size: Vector2,
    pub rotation: f64,
    pub scale: Vector2,
    pub opacity: f64,
    /// Base fill color as `#rrggbb`.
    pub color: String,
}

/// The rendered content of one layer centered on its local origin.
#[derive(Debug, Clone)]
pub struct AeLayerImage {
    pub image: RgbaImage,
    pub glyphs: Vec<AeGlyphImage>,
}

/// Rendering settings supplied by the runtime orchestration layer.
#[derive(Debug, Clone, Default)]
pub struct AeRenderSettings<'a> {
    pub per_glyph_text: bool,
    pub supersample: u32,
    /// Per-animator expression-selector weights (empty when not an expression
    /// selector or expressions are disabled).
    pub animator_expression_weights: &'a [Vec<f64>],
}

/// The composition-pixel to storyboard-unit scale used by normalized channels.
pub fn field_scale(comp: &AeItem) -> f64 {
    if comp.width == 0 || comp.height == 0 {
        1.0
    } else {
        480.0 / f64::from(comp.height)
    }
}

fn solid_image(layer: &AeLayer, scale: f64) -> Result<AeLayerImage, String> {
    let (width, height, color) = match &layer.solid {
        Some(solid) => (
            solid.bitmap_width.max(1),
            solid.bitmap_height.max(1),
            solid.color.clone(),
        ),
        None => (64, 64, "#ffffff".to_string()),
    };
    let side = ((width.max(height) as f64) * scale).ceil().max(1.0) as u32;
    let color = shapes::parse_hex(Some(&color), 100.0).unwrap_or(RgbaColor {
        r: 255,
        g: 255,
        b: 255,
        a: 255,
    });
    let mut image = RgbaImage::from_pixel(
        side.min(4096),
        side.min(4096),
        image::Rgba([color.r, color.g, color.b, color.a]),
    );
    masks::apply_masks(&mut image, layer, scale)?;
    extras::apply_layer_styles(&mut image, layer, scale);
    Ok(AeLayerImage {
        image,
        glyphs: Vec::new(),
    })
}

/// Render one layer's vector content into a centered texture. Returns the
/// rendered image and, for per-glyph text baking, the glyph sprites.
pub fn render_layer(
    layer: &AeLayer,
    comp: &AeItem,
    settings: &AeRenderSettings<'_>,
) -> Result<AeLayerImage, String> {
    let scale = field_scale(comp);
    match layer.layer_type {
        AeLayerType::Text => {
            if layer.text.is_some() {
                return text::render_text_layer(layer, scale, settings);
            }
            solid_image(layer, scale)
        }
        AeLayerType::Shape | AeLayerType::Vector => {
            if !layer.shapes.is_empty() {
                return render_shape_layer(layer, scale, settings);
            }
            solid_image(layer, scale)
        }
        AeLayerType::Solid => solid_image(layer, scale),
        _ => {
            if layer.text.is_some() {
                text::render_text_layer(layer, scale, settings)
            } else if !layer.shapes.is_empty() {
                render_shape_layer(layer, scale, settings)
            } else {
                solid_image(layer, scale)
            }
        }
    }
}

fn render_shape_layer(
    layer: &AeLayer,
    scale: f64,
    settings: &AeRenderSettings<'_>,
) -> Result<AeLayerImage, String> {
    let local = shapes::shape_wires(layer, scale)?;
    let mut extent: f64 = 8.0 * scale.max(1.0);
    for shape in &local {
        if let Some(points) = &shape.points {
            for point in points {
                extent = extent
                    .max(point.x.abs() + (shape.stroke_width.unwrap_or(0.0) + 1.0))
                    .max(point.y.abs() + (shape.stroke_width.unwrap_or(0.0) + 1.0));
            }
        }
        if let Some(clip) = &shape.clip {
            for point in clip {
                extent = extent.max(point.x.abs() + 2.0).max(point.y.abs() + 2.0);
            }
        }
    }
    if local.is_empty() {
        return Ok(AeLayerImage {
            image: RgbaImage::from_pixel(1, 1, image::Rgba([0, 0, 0, 0])),
            glyphs: Vec::new(),
        });
    }
    if let Some(mask_extent) = masks::mask_extent(layer, scale) {
        extent = extent.max(mask_extent);
    }
    extent += 8.0 * scale.max(1.0);
    let side = (extent * 2.0).ceil().clamp(1.0, 4096.0) as u32;
    let offset = Vector2 {
        x: extent,
        y: extent,
    };
    let translated: Vec<osb_api::Shape> = local
        .into_iter()
        .map(|mut shape| {
            if let Some(points) = &mut shape.points {
                for point in points {
                    point.x += offset.x;
                    point.y += offset.y;
                }
            }
            if let Some(clip) = &mut shape.clip {
                for point in clip {
                    point.x += offset.x;
                    point.y += offset.y;
                }
            }
            if let Some(gradient) = &mut shape.fill_multi_gradient {
                gradient.from.x += offset.x;
                gradient.from.y += offset.y;
                gradient.to.x += offset.x;
                gradient.to.y += offset.y;
            }
            shape
        })
        .collect();
    let request = RenderShapesRequest {
        width: side,
        height: side,
        background: None,
        shapes: translated,
        output: String::new(),
        supersample: Some(settings.supersample.clamp(1, 4)),
    };
    let mut rendered = crate::render_image(&request)?;
    masks::apply_masks(&mut rendered, layer, scale)?;
    extras::apply_layer_styles(&mut rendered, layer, scale);
    Ok(AeLayerImage {
        image: rendered,
        glyphs: Vec::new(),
    })
}
