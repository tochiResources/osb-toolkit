//! The image library wire types: image metadata and the fine-grained processing
//! options (resize/crop/rotate/flip/colour/filter). Images cross the bridge by
//! file path so the JSON stays small.
//!
//! These live here - the image library is the source of truth - and the wire
//! contract (`osb-api`) re-exports them.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

/// Image metadata.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema, PartialEq)]
#[serde(rename_all = "camelCase")]
pub struct ImageInfo {
    /// The image width in pixels.
    pub width: u32,
    /// The image height in pixels.
    pub height: u32,
    /// The format (e.g. `PNG`), inferred from the path.
    pub format: String,
    /// The decoded colour type (e.g. `Rgba8`).
    pub color: String,
    /// Whether the image carries an alpha channel.
    pub alpha: bool,
    /// The number of frames (1 for still images, the frame count for animations).
    pub frames: u32,
}

/// An 8-bit RGBA colour.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImageColor {
    /// The red channel.
    pub r: u8,
    /// The green channel.
    pub g: u8,
    /// The blue channel.
    pub b: u8,
    /// The alpha channel.
    pub a: u8,
}

impl ImageColor {
    /// Opaque black.
    pub const BLACK: ImageColor = ImageColor {
        r: 0,
        g: 0,
        b: 0,
        a: 255,
    };
    /// Opaque white.
    pub const WHITE: ImageColor = ImageColor {
        r: 255,
        g: 255,
        b: 255,
        a: 255,
    };

    /// The colour's channels as `[r, g, b, a]`.
    pub fn as_array(self) -> [u8; 4] {
        [self.r, self.g, self.b, self.a]
    }
}

/// A crop rectangle.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema, PartialEq)]
#[serde(rename_all = "camelCase")]
pub struct ImageCrop {
    /// The left edge.
    pub x: u32,
    /// The top edge.
    pub y: u32,
    /// The width.
    pub width: u32,
    /// The height.
    pub height: u32,
}

/// A gradient map: luminance is mapped from [`black`](Self::black) to
/// [`white`](Self::white), preserving the source alpha.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImageGradientMap {
    /// The colour mapped to black.
    pub black: ImageColor,
    /// The colour mapped to white.
    pub white: ImageColor,
}

/// A drop shadow drawn behind the image.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImageDropShadow {
    /// The horizontal offset in pixels.
    pub offset_x: i32,
    /// The vertical offset in pixels.
    pub offset_y: i32,
    /// The Gaussian blur radius.
    pub blur: u32,
    /// The shadow colour.
    pub color: ImageColor,
}

/// A glow drawn behind the image.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImageGlow {
    /// The Gaussian blur radius.
    pub radius: u32,
    /// The glow colour.
    pub color: ImageColor,
}

/// An outline drawn behind the image.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImageOutline {
    /// The outline width in pixels.
    pub width: u32,
    /// The outline colour.
    pub color: ImageColor,
}

/// An inner bevel applied to the image's alpha edges.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImageBevel {
    /// The bevel strength in `0..=255`.
    pub strength: u8,
    /// The highlight colour (lit from the top-left).
    pub highlight: ImageColor,
    /// The shadow colour (away from the light).
    pub shadow: ImageColor,
}

/// The repeating pattern kinds that can be overlaid.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum ImagePatternKind {
    /// Alternating squares.
    Checker,
    /// Thin lines on both axes.
    Grid,
    /// A dot grid.
    Dots,
    /// Diagonal stripes.
    Stripes,
}

/// A pattern overlaid on the image.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImagePattern {
    /// The pattern kind.
    pub kind: ImagePatternKind,
    /// The cell size in pixels.
    pub size: u32,
    /// The pattern colour.
    pub color: ImageColor,
    /// The pattern opacity in `0.0..=1.0`.
    pub opacity: f64,
}

/// Fine-grained image processing options (all optional; applied in order).
#[derive(Debug, Clone, Copy, Default, Serialize, Deserialize, ToSchema, PartialEq)]
#[serde(rename_all = "camelCase")]
pub struct ImageOptions {
    /// Resize to this width (the height is derived when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resize_width: Option<u32>,
    /// Resize to this height (the width is derived when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resize_height: Option<u32>,
    /// Crop to a rectangle.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub crop: Option<ImageCrop>,
    /// Rotate by degrees (rounded to a multiple of 90).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rotate: Option<f64>,
    /// Mirror horizontally.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flip_horizontal: Option<bool>,
    /// Mirror vertically.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flip_vertical: Option<bool>,
    /// Convert to grayscale.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub grayscale: Option<bool>,
    /// Invert the colours.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub invert: Option<bool>,
    /// Brightness in `-1.0..=1.0`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub brightness: Option<f64>,
    /// Contrast in `-1.0..=1.0`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub contrast: Option<f64>,
    /// Gaussian blur sigma.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub blur: Option<f64>,
    /// Gamma adjustment (`>1` darkens, `<1` lightens).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub gamma: Option<f64>,
    /// Unsharp-mask sigma.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub sharpen: Option<f64>,
    /// Median-filter radius in pixels.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub median: Option<u32>,
    /// Apply a Sobel edge filter.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub edge: Option<bool>,
    /// Morphological dilation radius.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub dilate: Option<u32>,
    /// Morphological erosion radius.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub erode: Option<u32>,
    /// Luma threshold in `0.0..=1.0` (black/white output).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub threshold: Option<f64>,
    /// Posterize levels per channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub posterize: Option<u32>,
    /// Pixelate block size.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pixelate: Option<u32>,
    /// Deterministic monochrome noise amount in `0.0..=1.0`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub noise: Option<f64>,
    /// Remap luminance between two colours.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub gradient_map: Option<ImageGradientMap>,
    /// Overlay a repeating pattern.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pattern: Option<ImagePattern>,
    /// Apply an inner bevel to the alpha edges.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bevel: Option<ImageBevel>,
    /// Draw an outline behind the image.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub outline: Option<ImageOutline>,
    /// Draw a glow behind the image.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub glow: Option<ImageGlow>,
    /// Draw a drop shadow behind the image.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub drop_shadow: Option<ImageDropShadow>,
}

/// An image processing request: read `path`, apply `options`, write `output`.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema, PartialEq)]
pub struct ImageProcessRequest {
    /// The input file path.
    pub path: String,
    /// The output file path (its extension selects the format).
    pub output: String,
    /// The processing options.
    pub options: ImageOptions,
}
