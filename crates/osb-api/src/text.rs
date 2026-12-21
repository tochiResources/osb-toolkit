//! Text rendering: fonts, styles, measured layout data, rendered images and
//! per-unit (letter/word/sentence/line/paragraph) sprite textures.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::math::{Color4, Vector2, Vector3};
use osb_image::ImageOptions;

/// Where a font comes from. With neither `path` nor `family` the built-in
/// 8x8 bitmap font is used.
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextFont {
    /// A `.ttf`/`.otf`/`.ttc` font file (relative paths resolve against the project).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// An installed system font family or full name, e.g. `Arial` or `Segoe UI Bold`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub family: Option<String>,
    /// The face index inside a font collection (`.ttc`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<u32>,
}

/// The direction glyphs advance in.
#[derive(Debug, Clone, Copy, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum TextDirection {
    /// Horizontal, left to right.
    #[default]
    LeftToRight,
    /// Horizontal, right to left (lines are mirrored, not bidi-shaped).
    RightToLeft,
    /// Vertical columns read top to bottom, columns advancing right to left.
    TopToBottom,
    /// Vertical columns read bottom to top, columns advancing left to right.
    BottomToTop,
}

/// How lines (or columns) align inside the text block.
#[derive(Debug, Clone, Copy, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum TextAlign {
    /// Align to the start of the reading direction.
    #[default]
    Start,
    /// Center each line.
    Center,
    /// Align to the end of the reading direction.
    End,
}

/// How text is split into separately rendered units.
#[derive(Debug, Clone, Copy, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum TextUnit {
    /// One unit per visible character.
    #[default]
    Letter,
    /// One unit per word (a run of non-whitespace characters).
    Word,
    /// One unit per sentence (ending at `.`, `!`, `?` or a paragraph break).
    Sentence,
    /// One unit per laid-out line.
    Line,
    /// One unit per paragraph (separated by a blank line).
    Paragraph,
    /// The whole text as a single unit.
    All,
}

/// Capitalisation applied to a style run.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum TextCaps {
    /// Leave characters unchanged.
    Normal,
    /// Uppercase all characters.
    All,
    /// Small caps (uppercase at reduced size).
    Small,
}

/// Paragraph justification (After Effects and CSS-like full justification).
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum TextJustify {
    /// Align left.
    Left,
    /// Align right.
    Right,
    /// Center each line.
    Center,
    /// Justify all lines except the last, which is left-aligned.
    FullLeft,
    /// Justify all lines except the last, which is right-aligned.
    FullRight,
    /// Justify all lines except the last, which is centered.
    FullCenter,
    /// Justify every line including the last.
    FullAll,
}

/// A style override over `length` characters (characters are counted from the
/// start of the text; runs are applied in order).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextStyleRun {
    /// The run length in characters.
    pub length: u32,
    /// Font size override.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub size: Option<f64>,
    /// Fill color override.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub color: Option<Color4>,
    /// Extra tracking in pixels between characters (replaces `letter_spacing`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub tracking: Option<f64>,
    /// Baseline shift in pixels (positive raises the baseline).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub baseline_shift: Option<f64>,
    /// Faux bold.
    #[serde(default)]
    pub faux_bold: bool,
    /// Faux italic.
    #[serde(default)]
    pub faux_italic: bool,
    /// Capitalisation override.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub caps: Option<TextCaps>,
}

/// A manual kerning override over `length` characters (the amount is added
/// before each character in the run, in pixels).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextKernRun {
    /// The run length in characters.
    pub length: u32,
    /// Extra horizontal advance in pixels.
    pub amount: f64,
}

/// The look and layout of a text.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextStyle {
    /// The font.
    #[serde(default)]
    pub font: TextFont,
    /// The font size in pixels (the em height).
    #[serde(default = "default_size")]
    pub size: f64,
    /// The fill color.
    #[serde(default = "default_color")]
    pub color: Color4,
    /// Extra space between characters in pixels (tracking).
    #[serde(default)]
    pub letter_spacing: f64,
    /// Extra space added to whitespace characters in pixels.
    #[serde(default)]
    pub word_spacing: f64,
    /// The line height as a multiple of the font's natural line height.
    #[serde(default = "default_line_height")]
    pub line_height: f64,
    /// How lines align inside the block.
    #[serde(default)]
    pub align: TextAlign,
    /// The reading direction.
    #[serde(default)]
    pub direction: TextDirection,
    /// Wrap horizontal lines longer than this many pixels at word boundaries.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_width: Option<f64>,
    /// Paragraph justification; overrides `align` when set.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub justify: Option<TextJustify>,
    /// Paragraph box width used for wrapping and alignment.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub box_width: Option<f64>,
    /// Paragraph box height; glyphs outside are clipped when rendered.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub box_height: Option<f64>,
    /// Per-character style runs.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub runs: Vec<TextStyleRun>,
    /// Per-character manual kerning runs.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub kerning: Vec<TextKernRun>,
    /// Transparent pixels around each rendered image, leaving room for effects.
    #[serde(default)]
    pub padding: u32,
    /// Image effects (glow, shadow, outline, gradient, pattern, ...) applied to each rendered image.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub effects: Option<ImageOptions>,
}

fn default_size() -> f64 {
    32.0
}

fn default_color() -> Color4 {
    Color4 {
        r: 1.0,
        g: 1.0,
        b: 1.0,
        a: 1.0,
    }
}

fn default_line_height() -> f64 {
    1.0
}

impl Default for TextStyle {
    fn default() -> Self {
        Self {
            font: TextFont::default(),
            size: default_size(),
            color: default_color(),
            letter_spacing: 0.0,
            word_spacing: 0.0,
            line_height: default_line_height(),
            align: TextAlign::default(),
            direction: TextDirection::default(),
            max_width: None,
            justify: None,
            box_width: None,
            box_height: None,
            runs: Vec::new(),
            kerning: Vec::new(),
            padding: 0,
            effects: None,
        }
    }
}

/// Measured data for one character.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextGlyph {
    /// The character.
    pub character: String,
    /// The character index in the source text.
    pub index: usize,
    /// The laid-out line (or column) index.
    pub line: usize,
    /// The word index, when the character belongs to a word.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub word: Option<usize>,
    /// The sentence index.
    pub sentence: usize,
    /// The paragraph index.
    pub paragraph: usize,
    /// The top-left corner of the character's cell, relative to the text block.
    pub position: Vector2,
    /// The cell size (advance by line height).
    pub size: Vector2,
    /// The horizontal (or vertical) advance in pixels.
    pub advance: f64,
    /// The baseline y relative to the text block.
    pub baseline: f64,
    /// Whether the character is whitespace (never rendered on its own).
    pub whitespace: bool,
}

/// Measured data for one laid-out line (or column).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextLine {
    /// The line text.
    pub text: String,
    /// The top-left corner of the line, relative to the text block.
    pub position: Vector2,
    /// The line size.
    pub size: Vector2,
    /// The baseline y relative to the text block.
    pub baseline: f64,
}

/// The measured layout of a text.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextMetrics {
    /// The font actually used (a file path, a family name or `builtin`).
    pub font: String,
    /// The text block width in pixels (without padding).
    pub width: f64,
    /// The text block height in pixels (without padding).
    pub height: f64,
    /// The font ascent in pixels.
    pub ascent: f64,
    /// The font descent in pixels (negative below the baseline).
    pub descent: f64,
    /// The distance between consecutive baselines in pixels.
    pub line_height: f64,
    /// The first line's baseline y.
    pub baseline: f64,
    /// The laid-out lines.
    pub lines: Vec<TextLine>,
    /// Every character with its position and indices.
    pub glyphs: Vec<TextGlyph>,
}

/// A request to measure a text without rendering it.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextMeasureRequest {
    /// The text.
    pub text: String,
    /// The style.
    #[serde(default)]
    pub style: TextStyle,
}

/// A request to render a whole text into one image.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextRenderRequest {
    /// The text.
    pub text: String,
    /// The output image path (its extension selects the format).
    pub output: String,
    /// The style.
    #[serde(default)]
    pub style: TextStyle,
}

/// A rendered text image.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextImage {
    /// The image path.
    pub path: String,
    /// The image width in pixels, padding included.
    pub width: u32,
    /// The image height in pixels, padding included.
    pub height: u32,
    /// The measured layout.
    pub metrics: TextMetrics,
}

/// A request to render each unit of a text into its own cached image.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextUnitsRequest {
    /// The text.
    pub text: String,
    /// The output folder for the unit images.
    pub directory: String,
    /// How the text is split.
    #[serde(default)]
    pub unit: TextUnit,
    /// The style.
    #[serde(default)]
    pub style: TextStyle,
    /// The file name prefix of the unit images.
    #[serde(default = "default_prefix")]
    pub prefix: String,
    /// Reuse an existing image with the same content hash instead of re-rendering it.
    #[serde(default = "default_true")]
    pub cache: bool,
    /// Delete images in `directory` with `prefix` that this text no longer uses.
    #[serde(default)]
    pub cleanup: bool,
}

fn default_prefix() -> String {
    "text-".to_string()
}

fn default_true() -> bool {
    true
}

/// One rendered text unit.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextUnitImage {
    /// The unit text.
    pub text: String,
    /// The unit image path (shared by every unit with the same text and style).
    pub path: String,
    /// The unit index.
    pub index: usize,
    /// The unit's center relative to the text block's top-left corner.
    pub center: Vector2,
    /// The unit size without padding.
    pub size: Vector2,
    /// The image size in pixels, padding included.
    pub image_size: Vector2,
    /// The indices (into `metrics.glyphs`) of the unit's characters.
    pub glyphs: Vec<usize>,
}

/// The rendered units of a text.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextUnitsResult {
    /// The rendered units in reading order (whitespace-only units are skipped).
    pub units: Vec<TextUnitImage>,
    /// The number of images rendered by this call (the rest came from the cache).
    pub rendered: usize,
    /// The number of stale images deleted by `cleanup`.
    pub removed: usize,
    /// The measured layout.
    pub metrics: TextMetrics,
}

/// A request to create a text as a sprite group on a layer: one sprite per
/// unit inside a group positioned at `position`, so group commands move the
/// whole text and sprite commands move single units.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LayerTextCreateRequest {
    /// The layer (or group) handle.
    pub layer: usize,
    /// The text.
    pub text: String,
    /// The group position in storyboard pixels.
    #[serde(default)]
    pub position: Vector2,
    /// How the text is split into sprites.
    #[serde(default)]
    pub unit: TextUnit,
    /// The style.
    #[serde(default)]
    pub style: TextStyle,
    /// The unit image folder, relative to the mapset.
    #[serde(default = "default_text_directory")]
    pub directory: String,
    /// Which point of the text block sits at `position`.
    #[serde(default)]
    pub anchor: crate::enums::OsbOrigin,
}

fn default_text_directory() -> String {
    "sb/text".to_string()
}

/// Create a text on a 2D layer: a parent node at `position` holding one centred
/// sprite child per letter, word, sentence, line or paragraph, in reading order.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Layer2dTextCreateRequest {
    /// The layer to create the text on.
    pub layer: crate::layers::Layer2d,
    /// The text to render.
    pub text: String,
    /// Where the text's anchor is placed.
    #[serde(default)]
    pub position: Vector2,
    /// Which units become separate sprites.
    #[serde(default)]
    pub unit: TextUnit,
    /// The text style.
    #[serde(default)]
    pub style: TextStyle,
    /// The mapset-relative directory the unit images are written to.
    #[serde(default = "default_text_directory")]
    pub directory: String,
    /// The point of the text placed at `position`.
    #[serde(default)]
    pub anchor: crate::enums::OsbOrigin,
    /// An optional node name.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

/// Create a text on a 3D layer: a parent node at `position` holding one centred
/// sprite child per letter, word, sentence, line or paragraph, in reading order,
/// laid out on the node's XY plane.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Layer3dTextCreateRequest {
    /// The layer to create the text on.
    pub layer: crate::layers::Layer3d,
    /// The text to render.
    pub text: String,
    /// Where the text's anchor is placed.
    #[serde(default)]
    pub position: Vector3,
    /// Which units become separate sprites.
    #[serde(default)]
    pub unit: TextUnit,
    /// The text style.
    #[serde(default)]
    pub style: TextStyle,
    /// The mapset-relative directory the unit images are written to.
    #[serde(default = "default_text_directory")]
    pub directory: String,
    /// The point of the text placed at `position`.
    #[serde(default)]
    pub anchor: crate::enums::OsbOrigin,
    /// An optional node name.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

/// A request to create a text style with defaults filled in.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TextStyleCreateRequest {
    /// The style to create.
    #[serde(flatten)]
    pub style: TextStyle,
}
