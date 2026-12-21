//! `osb-image-gen` adapter implementing the runtime rasterizer boundary.

use osb_runtime::import::{AeGlyphTexture, AeLayerRenderRequest, AeLayerTexture, AeRasterizer};
use osb_runtime::math::Vec2;

/// Renders After Effects shape/text/solid layers with `osb-image-gen`.
pub(super) struct ImageGenRaster;

impl AeRasterizer for ImageGenRaster {
    fn render_layer(
        &mut self,
        request: &AeLayerRenderRequest<'_>,
    ) -> Result<AeLayerTexture, String> {
        let settings = osb_image_gen::ae::AeRenderSettings {
            time_ms: request.time_ms,
            render_scale: request.render_scale,
            use_gpu: request.processing.use_gpu,
            gpu_options: request.gpu_options.clone(),
            gpu_only_skip_reason: if request.processing.use_gpu {
                None
            } else {
                Some(request.processing.gpu_only_skip_reason())
            },
            per_glyph_text: request.per_glyph_text,
            supersample: request.supersample,
            animator_expression_weights: &request.animator_expression_weights,
            primitive_distance: request.primitive_distance,
        };
        let rendered = osb_image_gen::ae::render_layer(request.layer, request.comp, &settings)?;
        Ok(AeLayerTexture {
            image: rendered.image,
            warnings: rendered.warnings,
            skipped: rendered.skipped,
            glyphs: rendered
                .glyphs
                .into_iter()
                .map(|glyph| AeGlyphTexture {
                    glyph_index: glyph.glyph_index,
                    text: glyph.character,
                    image: glyph.image,
                    center: Vec2::new(glyph.center.x, glyph.center.y),
                    size: Vec2::new(glyph.size.x, glyph.size.y),
                    rotation: glyph.rotation,
                    scale: Vec2::new(glyph.scale.x, glyph.scale.y),
                    opacity: glyph.opacity,
                    color: glyph.color,
                })
                .collect(),
        })
    }
}
