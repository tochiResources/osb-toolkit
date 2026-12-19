//! Text layout and rendering with real fonts (file or installed system font)
//! or the built-in 8x8 bitmap font, plus per-unit cached sprite textures.

use std::collections::{HashMap, HashSet};
use std::path::{Path, PathBuf};
use std::sync::{Mutex, OnceLock};

use ab_glyph::{Font, FontVec, PxScale, ScaleFont};
use image::{DynamicImage, Rgba, RgbaImage};
use osb_api::{
    TextAlign, TextDirection, TextFont, TextGlyph, TextImage, TextLine, TextMetrics, TextStyle,
    TextUnit, TextUnitImage, TextUnitsRequest, TextUnitsResult, Vector2,
};

#[cfg(test)]
mod tests;

mod fonts;
pub use fonts::*;
mod measure;
pub use measure::*;
mod render;
pub use render::*;
