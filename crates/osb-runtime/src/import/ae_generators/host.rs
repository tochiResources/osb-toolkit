//! What a computed generator may ask of the bake: built-in textures, textures
//! of its own (layer pieces, glyphs), and the layer's own pixels.

use image::{Rgba, RgbaImage};

use crate::after_effects::{AeItem, AeLayer};

use super::super::ae_bake::BakeContext;
use super::super::ae_bake_support::{fnv, fnv_number};
use super::{generator_kind, TextureKind};

/// Textures and pixels for computed generators.
pub(in crate::import) trait TextureSource {
    /// The storyboard path of a built-in texture.
    fn texture(&mut self, kind: TextureKind) -> Result<String, String>;
    /// Writes `image` as a content-addressed texture and returns its path.
    fn image(&mut self, image: &RgbaImage) -> Result<String, String>;
    /// The layer's own pixels (without its generator effects) at its in point,
    /// when they can be rendered: a solid's colour without a rasteriser.
    fn layer_image(&mut self) -> Option<RgbaImage>;
}

/// The bake's [`TextureSource`] for one layer.
pub(super) struct BakeTextures<'c, 'b> {
    context: &'c mut BakeContext<'b>,
    comp: &'c AeItem,
    /// The layer without its generator effects.
    layer: AeLayer,
    pixels: Option<Option<RgbaImage>>,
}

impl<'c, 'b> BakeTextures<'c, 'b> {
    pub(super) fn new(context: &'c mut BakeContext<'b>, comp: &'c AeItem, layer: &AeLayer) -> Self {
        let mut layer = layer.clone();
        layer
            .effects
            .retain(|effect| generator_kind(effect).is_none());
        BakeTextures {
            context,
            comp,
            layer,
            pixels: None,
        }
    }

    fn solid_image(&self) -> Option<RgbaImage> {
        let solid = self.layer.solid.as_ref()?;
        let hex = solid.color.trim_start_matches('#');
        let channel = |index: usize| u8::from_str_radix(hex.get(index..index + 2)?, 16).ok();
        let color = Rgba([channel(0)?, channel(2)?, channel(4)?, 255]);
        let (width, height) = if solid.bitmap_width > 0 && solid.bitmap_height > 0 {
            (solid.bitmap_width, solid.bitmap_height)
        } else {
            (self.comp.width.max(1), self.comp.height.max(1))
        };
        Some(RgbaImage::from_pixel(width, height, color))
    }
}

impl TextureSource for BakeTextures<'_, '_> {
    fn texture(&mut self, kind: TextureKind) -> Result<String, String> {
        let mut hash = fnv(0xcbf2_9ce4_8422_2325, b"ae-generator-texture");
        hash = fnv(hash, kind.name().as_bytes());
        hash = fnv_number(hash, kind.size().x);
        hash = fnv_number(hash, kind.size().y);
        self.context.write_texture(hash, &kind.image())
    }

    fn image(&mut self, image: &RgbaImage) -> Result<String, String> {
        let mut hash = fnv(0xcbf2_9ce4_8422_2325, b"ae-generator-image");
        hash = fnv_number(hash, f64::from(image.width()));
        hash = fnv_number(hash, f64::from(image.height()));
        hash = fnv(hash, image.as_raw());
        self.context.write_texture(hash, image)
    }

    fn layer_image(&mut self) -> Option<RgbaImage> {
        if self.pixels.is_none() {
            let time = self.layer.start_time;
            let rendered = self
                .context
                .render_tex(&self.layer, self.comp, false, &[], time, 1.0)
                .map(|texture| texture.image)
                .filter(|image| image.width() > 0 && image.height() > 0);
            self.pixels = Some(rendered.or_else(|| self.solid_image()));
        }
        self.pixels.clone().flatten()
    }
}
