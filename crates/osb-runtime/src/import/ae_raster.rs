//! Rasterizer boundary for baking vector After Effects layers (shapes, text,
//! solids) into storyboard textures.

use image::RgbaImage;

use crate::after_effects::{AeItem, AeLayer};
use crate::math::Vec2;

/// Request to render one layer into a texture centered on its local origin.
pub struct AeLayerRenderRequest<'a> {
    pub layer: &'a AeLayer,
    pub comp: &'a AeItem,
    /// Composition time in milliseconds for animated masks, effects, shape
    /// operators and text animators.
    pub time_ms: f64,
    /// Resolution multiplier for generated textures (display size is preserved
    /// by compensating sprite scale commands).
    pub render_scale: f64,
    /// Resolved processing backend and resource budgets.
    pub processing: crate::processing::ResolvedProcessing,
    /// GPU adapter/VRAM selection used when processing uses the GPU.
    pub gpu_options: osb_gpu::GpuOptions,
    pub per_glyph_text: bool,
    pub supersample: u32,
    /// Per-animator expression-selector weights (one vector per animator; an
    /// empty vector lets the renderer use the range selectors).
    pub animator_expression_weights: Vec<Vec<f64>>,
    /// Camera distance in storyboard units for perspective-projected 3D
    /// primitives (`None` uses orthographic/flat projection).
    pub primitive_distance: Option<f64>,
}

/// One per-glyph sprite produced by the renderer.
#[derive(Debug, Clone)]
pub struct AeGlyphTexture {
    pub glyph_index: usize,
    pub text: String,
    pub image: RgbaImage,
    /// Center relative to the layer's local origin (storyboard units).
    pub center: Vec2,
    pub size: Vec2,
    pub rotation: f64,
    pub scale: Vec2,
    pub opacity: f64,
    /// Base fill color as `#rrggbb`.
    pub color: String,
}

/// The rendered layer content.
#[derive(Debug, Clone)]
pub struct AeLayerTexture {
    pub image: RgbaImage,
    pub glyphs: Vec<AeGlyphTexture>,
    /// Non-fatal raster warnings (e.g. effects that could not be rendered).
    pub warnings: Vec<String>,
    /// GPU-only effects or features skipped by the active backend.
    pub skipped: Vec<String>,
}

/// Host renderer used when baking shape, text and solid layers.
pub trait AeRasterizer {
    fn render_layer(
        &mut self,
        request: &AeLayerRenderRequest<'_>,
    ) -> Result<AeLayerTexture, String>;
}
