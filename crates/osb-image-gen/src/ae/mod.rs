//! After Effects layer rasterization: shapes, text, solids, masks and
//! layer-style approximations rendered into centered RGBA textures.

pub(crate) mod aux_channels;
pub(crate) mod channel3d;
mod channel3d_crypto;
mod channel3d_extract;
mod channel3d_ids;
pub mod effect_bridge;
pub mod effects;
pub mod extended_effects;
pub mod extras;
pub mod lumetri;
pub(crate) mod lumetri_apply;
pub(crate) mod lumetri_parse;
pub(crate) mod lumetri_secondary;
pub mod masks;
pub mod more_effects;
pub mod plate_effects;
pub mod primitives;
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
    /// Non-fatal warnings from effects or adjustments that were not rendered.
    pub warnings: Vec<String>,
    /// GPU-only effects or features skipped by the active backend.
    pub skipped: Vec<String>,
}

/// Rendering settings supplied by the runtime orchestration layer.
#[derive(Debug, Clone)]
pub struct AeRenderSettings<'a> {
    /// Composition time in milliseconds (animated masks, effects, operators
    /// and text animators are sampled at this time).
    pub time_ms: f64,
    /// Resolution multiplier applied to the rendered texture.
    pub render_scale: f64,
    /// Whether to use GPU kernels when available.
    pub use_gpu: bool,
    /// GPU adapter/VRAM selection.
    pub gpu_options: osb_gpu::GpuOptions,
    /// Why GPU-only effects should be skipped (`None` when the GPU is active).
    pub gpu_only_skip_reason: Option<String>,
    pub per_glyph_text: bool,
    pub supersample: u32,
    /// Per-animator expression-selector weights (empty when not an expression
    /// selector or expressions are disabled).
    pub animator_expression_weights: &'a [Vec<f64>],
    /// Camera distance in storyboard units for perspective-projected 3D
    /// primitives (`None` uses orthographic/flat projection).
    pub primitive_distance: Option<f64>,
}

impl Default for AeRenderSettings<'_> {
    fn default() -> Self {
        AeRenderSettings {
            time_ms: 0.0,
            render_scale: 1.0,
            use_gpu: false,
            gpu_options: osb_gpu::GpuOptions::default(),
            gpu_only_skip_reason: None,
            per_glyph_text: false,
            supersample: 1,
            animator_expression_weights: &[],
            primitive_distance: None,
        }
    }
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
    let image = RgbaImage::from_pixel(
        side.min(4096),
        side.min(4096),
        image::Rgba([color.r, color.g, color.b, color.a]),
    );
    Ok(AeLayerImage {
        image,
        glyphs: Vec::new(),
        warnings: Vec::new(),
        skipped: Vec::new(),
    })
}

/// Render one layer's content into a centered texture. Returns the rendered
/// image and, for per-glyph text baking, the glyph sprites.
pub fn render_layer(
    layer: &AeLayer,
    comp: &AeItem,
    settings: &AeRenderSettings<'_>,
) -> Result<AeLayerImage, String> {
    let render_scale = if settings.render_scale.is_finite() {
        settings.render_scale.clamp(0.05, 16.0)
    } else {
        1.0
    };
    let scale = field_scale(comp) * render_scale;
    let mut rendered = if let Some(primitive) = &layer.primitive {
        AeLayerImage {
            image: primitives::render_primitive(
                primitive,
                scale,
                render_scale,
                settings.primitive_distance,
            )?,
            glyphs: Vec::new(),
            warnings: Vec::new(),
            skipped: Vec::new(),
        }
    } else {
        match layer.layer_type {
            AeLayerType::Text => {
                if layer.text.is_some() {
                    text::render_text_layer(layer, scale, settings)?
                } else {
                    solid_image(layer, scale)?
                }
            }
            AeLayerType::Shape | AeLayerType::Vector => {
                if !layer.shapes.is_empty() {
                    render_shape_layer(layer, scale, settings)?
                } else {
                    solid_image(layer, scale)?
                }
            }
            AeLayerType::Solid => solid_image(layer, scale)?,
            _ => {
                if layer.text.is_some() {
                    text::render_text_layer(layer, scale, settings)?
                } else if !layer.shapes.is_empty() {
                    render_shape_layer(layer, scale, settings)?
                } else if let Some(image) = load_layer_image(layer, scale)? {
                    AeLayerImage {
                        image,
                        glyphs: Vec::new(),
                        warnings: Vec::new(),
                        skipped: Vec::new(),
                    }
                } else {
                    solid_image(layer, scale)?
                }
            }
        }
    };
    if settings.per_glyph_text && !rendered.glyphs.is_empty() {
        return Ok(rendered);
    }
    masks::apply_masks_at(&mut rendered.image, layer, scale, settings.time_ms)?;
    extras::apply_layer_styles(&mut rendered.image, layer, scale);
    let aux = load_layer_aux(layer);
    effect_bridge::apply_adjustments_and_effects_with_settings(
        &mut rendered.image,
        layer,
        comp,
        settings,
        scale,
        aux.as_ref(),
        &mut rendered.warnings,
        &mut rendered.skipped,
    );
    Ok(rendered)
}

fn load_layer_aux(layer: &AeLayer) -> Option<aux_channels::AuxChannels> {
    let path = layer.path.as_deref().filter(|path| !path.is_empty())?;
    let bytes = osb_core::io::read(path).ok()?;
    if !bytes.starts_with(&[0x76, 0x2f, 0x31, 0x01]) {
        return None;
    }
    aux_channels::read_exr_channels(&bytes)
}

fn load_layer_image(layer: &AeLayer, scale: f64) -> Result<Option<RgbaImage>, String> {
    let Some(path) = layer.path.as_deref().filter(|path| !path.is_empty()) else {
        return Ok(None);
    };
    let bytes = osb_core::io::read(path)
        .map_err(|error| format!("cannot read layer image `{path}`: {error}"))?;
    let decoded = image::load_from_memory(&bytes).map_err(|error| error.to_string())?;
    let rendered = decoded.to_rgba8();
    let width = (rendered.width() as f64 * scale).round().max(1.0) as u32;
    let height = (rendered.height() as f64 * scale).round().max(1.0) as u32;
    if (width, height) == rendered.dimensions() {
        Ok(Some(rendered))
    } else {
        Ok(Some(image::imageops::resize(
            &rendered,
            width,
            height,
            image::imageops::FilterType::Lanczos3,
        )))
    }
}

fn render_shape_layer(
    layer: &AeLayer,
    scale: f64,
    settings: &AeRenderSettings<'_>,
) -> Result<AeLayerImage, String> {
    let local = shapes::shape_wires_at(layer, scale, settings.time_ms)?;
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
            warnings: Vec::new(),
            skipped: Vec::new(),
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
    let rendered = crate::render_image(&request)?;
    Ok(AeLayerImage {
        image: rendered,
        glyphs: Vec::new(),
        warnings: Vec::new(),
        skipped: Vec::new(),
    })
}
