//! The image library wire types. The metadata/options/request types live in
//! `osb-image` (the source of truth) and are re-exported here so the contract,
//! the paths and the generated SDK models keep one definition. `PathRequest` is
//! a generic bridge request shared by several paths.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

pub use osb_image::{
    ImageBevel, ImageColor, ImageCrop, ImageDropShadow, ImageGlow, ImageGradientMap, ImageInfo,
    ImageOptions, ImageOutline, ImagePattern, ImagePatternKind, ImageProcessRequest,
};

/// A request carrying a single file path.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct PathRequest {
    /// The input file path.
    pub path: String,
}

macro_rules! effect_request {
    ($(#[$doc:meta])* $name:ident { $field:ident: $ty:ty }) => {
        $(#[$doc])*
        #[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
        #[serde(rename_all = "camelCase")]
        pub struct $name {
            /// The input image path.
            pub path: String,
            /// The output image path (its extension selects the format).
            pub output: String,
            /// The effect.
            #[serde(flatten)]
            pub $field: $ty,
        }
    };
}

effect_request!(
    /// A request to draw a glow behind an image.
    ImageGlowRequest { glow: ImageGlow }
);
effect_request!(
    /// A request to draw a drop shadow behind an image.
    ImageDropShadowRequest {
        drop_shadow: ImageDropShadow
    }
);
effect_request!(
    /// A request to draw an outline behind an image.
    ImageOutlineRequest {
        outline: ImageOutline
    }
);
effect_request!(
    /// A request to bevel an image's alpha edges.
    ImageBevelRequest { bevel: ImageBevel }
);
effect_request!(
    /// A request to remap an image's luminance between two colors.
    ImageGradientMapRequest {
        gradient_map: ImageGradientMap
    }
);
effect_request!(
    /// A request to overlay a repeating pattern on an image.
    ImagePatternRequest {
        pattern: ImagePattern
    }
);

/// A request to apply one scalar adjustment to an image.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImageAdjustRequest {
    /// The input image path.
    pub path: String,
    /// The output image path (its extension selects the format).
    pub output: String,
    /// The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
    pub amount: f64,
}

/// A request to apply a parameterless filter to an image.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImageFilterRequest {
    /// The input image path.
    pub path: String,
    /// The output image path (its extension selects the format).
    pub output: String,
}

/// A request to resize an image (a missing side keeps the aspect ratio).
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImageResizeRequest {
    /// The input image path.
    pub path: String,
    /// The output image path (its extension selects the format).
    pub output: String,
    /// The target width in pixels.
    #[serde(default)]
    pub width: Option<u32>,
    /// The target height in pixels.
    #[serde(default)]
    pub height: Option<u32>,
}

macro_rules! factory_request {
    ($(#[$doc:meta])* $name:ident { $field:ident: $ty:ty }) => {
        $(#[$doc])*
        #[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
        #[serde(rename_all = "camelCase")]
        pub struct $name {
            /// The value to create.
            #[serde(flatten)]
            pub $field: $ty,
        }
    };
}

factory_request!(
    /// A request to create a glow effect.
    ImageGlowCreateRequest { glow: ImageGlow }
);
factory_request!(
    /// A request to create a drop-shadow effect.
    ImageDropShadowCreateRequest {
        drop_shadow: ImageDropShadow
    }
);
factory_request!(
    /// A request to create an outline effect.
    ImageOutlineCreateRequest {
        outline: ImageOutline
    }
);
factory_request!(
    /// A request to create a bevel effect.
    ImageBevelCreateRequest { bevel: ImageBevel }
);
factory_request!(
    /// A request to create a gradient-map effect.
    ImageGradientMapCreateRequest {
        gradient_map: ImageGradientMap
    }
);
factory_request!(
    /// A request to create a pattern effect.
    ImagePatternCreateRequest {
        pattern: ImagePattern
    }
);
factory_request!(
    /// A request to create an 8-bit RGBA image color.
    ImageColorCreateRequest { color: ImageColor }
);
