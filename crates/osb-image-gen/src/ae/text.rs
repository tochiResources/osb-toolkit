//! After Effects text layer conversion to wire `TextStyle` and rendering.

use osb_api::after_effects::{AeLayer, AeText, AeTextSelector};
use osb_api::{
    Color4, RgbaColor, TextCaps, TextFont, TextJustify, TextKernRun, TextStyle, TextStyleRun,
    Vector2,
};

use super::extras::apply_layer_styles;
use super::{AeGlyphImage, AeLayerImage, AeRenderSettings};
use crate::animator::{glyph_animator_states, AnimatorProperties, TextAnimatorSpec};
use crate::selector::{
    RangeSelector, SelectorBasedOn, SelectorMode, SelectorShape, SelectorTargets, SelectorUnits,
};

fn byte_of(hex: &str, index: usize) -> u8 {
    u8::from_str_radix(&hex[index..index + 2], 16).unwrap_or(255)
}

fn color_of_hex(text: Option<&str>) -> Color4 {
    let raw = text.unwrap_or("#ffffff").trim().trim_start_matches('#');
    let hex: String = if raw.len() == 3 {
        raw.chars().flat_map(|c| [c, c]).collect()
    } else {
        raw.to_string()
    };
    if hex.len() < 6 || !hex.is_ascii() {
        return Color4 {
            r: 1.0,
            g: 1.0,
            b: 1.0,
            a: 1.0,
        };
    }
    Color4 {
        r: f64::from(byte_of(&hex, 0)) / 255.0,
        g: f64::from(byte_of(&hex, 2)) / 255.0,
        b: f64::from(byte_of(&hex, 4)) / 255.0,
        a: 1.0,
    }
}

fn hex_of_color(color: Color4) -> String {
    let byte = |value: f64| (value.clamp(0.0, 1.0) * 255.0).round() as u8;
    format!(
        "#{:02x}{:02x}{:02x}",
        byte(color.r),
        byte(color.g),
        byte(color.b)
    )
}

fn hex_of_rgba(color: RgbaColor) -> String {
    format!("#{:02x}{:02x}{:02x}", color.r, color.g, color.b)
}

fn caps_of(text: Option<&str>) -> TextCaps {
    match text.unwrap_or("normal") {
        "all" => TextCaps::All,
        "small" => TextCaps::Small,
        _ => TextCaps::Normal,
    }
}

fn justify_of(text: Option<&str>) -> Option<TextJustify> {
    Some(match text? {
        "left" => TextJustify::Left,
        "right" => TextJustify::Right,
        "center" => TextJustify::Center,
        "fullLeft" => TextJustify::FullLeft,
        "fullRight" => TextJustify::FullRight,
        "fullCenter" => TextJustify::FullCenter,
        "fullAll" => TextJustify::FullAll,
        _ => return None,
    })
}

fn font_of(text: &AeText) -> TextFont {
    let candidates = [text.font_family.as_deref(), text.font_name.as_deref()];
    for candidate in candidates.into_iter().flatten() {
        if crate::text::find_system_font(candidate).is_some() {
            return TextFont {
                family: Some(candidate.to_string()),
                ..TextFont::default()
            };
        }
    }
    TextFont::default()
}

fn tracking_to_px(tracking: f64, size: f64) -> f64 {
    tracking / 1000.0 * size
}

/// Convert an AeText document to the wire `TextStyle`.
pub fn text_style(text: &AeText, scale: f64) -> TextStyle {
    let size = text.font_size.unwrap_or(72.0).max(1.0) * scale;
    let color = color_of_hex(text.color.as_deref());
    let line_height = match text.line_height {
        Some(value) if value > 10.0 => (value / 100.0).max(0.1),
        Some(value) if value > 0.0 => value,
        _ => 1.0,
    };
    let runs = text
        .style_runs
        .iter()
        .map(|run| {
            let run_size = run.font_size.unwrap_or(text.font_size.unwrap_or(72.0)) * scale;
            TextStyleRun {
                length: run.length,
                size: Some(run_size.max(1.0)),
                color: run
                    .fill_color
                    .as_deref()
                    .map(|value| color_of_hex(Some(value))),
                tracking: run.tracking.map(|value| tracking_to_px(value, run_size)),
                baseline_shift: run.baseline_shift.map(|value| value * scale),
                faux_bold: run.faux_bold,
                faux_italic: run.faux_italic,
                caps: run.caps.as_deref().map(|value| caps_of(Some(value))),
            }
        })
        .filter(|run| run.length > 0)
        .collect();
    let kerning = text
        .kerning
        .iter()
        .map(|run| TextKernRun {
            length: run.length,
            amount: run.amount.unwrap_or(0.0) * scale,
        })
        .collect();
    TextStyle {
        font: font_of(text),
        size,
        color,
        letter_spacing: tracking_to_px(text.tracking.unwrap_or(0.0), size),
        word_spacing: 0.0,
        line_height,
        align: Default::default(),
        direction: if text.horizontal {
            Default::default()
        } else {
            osb_api::TextDirection::TopToBottom
        },
        max_width: None,
        justify: justify_of(text.justification.as_deref()),
        box_width: text.box_frame.as_ref().map(|frame| frame.width * scale),
        box_height: text.box_frame.as_ref().map(|frame| frame.height * scale),
        runs,
        kerning,
        padding: 2,
        effects: None,
    }
}

fn selector_units(text: &str) -> SelectorUnits {
    match text {
        "index" => SelectorUnits::Index,
        _ => SelectorUnits::Percent,
    }
}

fn selector_mode(text: &str) -> SelectorMode {
    match text {
        "subtract" => SelectorMode::Subtract,
        "intersect" => SelectorMode::Intersect,
        "min" => SelectorMode::Min,
        "max" => SelectorMode::Max,
        "difference" => SelectorMode::Difference,
        _ => SelectorMode::Add,
    }
}

fn selector_shape(text: &str) -> SelectorShape {
    match text {
        "rampUp" => SelectorShape::RampUp,
        "rampDown" => SelectorShape::RampDown,
        "triangle" => SelectorShape::Triangle,
        "round" => SelectorShape::Round,
        "smooth" => SelectorShape::Smooth,
        _ => SelectorShape::Square,
    }
}

fn selector_based_on(text: &str) -> SelectorBasedOn {
    match text {
        "charactersExcludingSpaces" => SelectorBasedOn::CharactersExcludingSpaces,
        "words" => SelectorBasedOn::Words,
        "lines" => SelectorBasedOn::Lines,
        "glyphs" => SelectorBasedOn::Glyphs,
        _ => SelectorBasedOn::Characters,
    }
}

fn selector_at(selector: &AeTextSelector, time_ms: f64) -> AeTextSelector {
    let mut sampled = selector.clone();
    let Some(map) = selector
        .properties
        .as_ref()
        .and_then(serde_json::Value::as_object)
    else {
        return sampled;
    };
    let value = |hints: &[&str]| -> Option<f64> {
        for (key, raw) in map {
            let lower = key.to_ascii_lowercase();
            if hints.iter().any(|hint| lower.contains(hint)) {
                let value = super::effects::sample_param(raw, time_ms);
                if let Some(number) = super::effects::number_of(&value) {
                    return Some(number);
                }
            }
        }
        None
    };
    if let Some(v) = value(&["selector start"]) {
        sampled.start = v;
    }
    if let Some(v) = value(&["selector end"]) {
        sampled.end = v;
    }
    if let Some(v) = value(&["selector offset"]) {
        sampled.offset = v;
    }
    if let Some(v) = value(&["selector amount"]) {
        sampled.amount = v;
    }
    if let Some(v) = value(&["smoothness"]) {
        sampled.smoothness = v;
    }
    if let Some(v) = value(&["ease high"]) {
        sampled.ease_high = v;
    }
    if let Some(v) = value(&["ease low"]) {
        sampled.ease_low = v;
    }
    sampled
}

fn selector_of(selector: &AeTextSelector, time_ms: f64) -> RangeSelector {
    let selector = selector_at(selector, time_ms);
    RangeSelector {
        units: selector_units(&selector.units),
        mode: selector_mode(&selector.mode),
        shape: selector_shape(&selector.shape),
        smoothness: selector.smoothness,
        ease_high: selector.ease_high,
        ease_low: selector.ease_low,
        randomize: selector.randomize,
        seed: selector.seed,
        amount: selector.amount,
        offset: selector.offset,
        start: selector.start,
        end: selector.end,
        based_on: selector_based_on(&selector.based_on),
    }
}

fn sample_property_map(
    properties: Option<&serde_json::Value>,
    time_ms: f64,
) -> Option<serde_json::Value> {
    let map = properties?.as_object()?;
    let sampled: serde_json::Map<String, serde_json::Value> = map
        .iter()
        .map(|(key, value)| (key.clone(), super::effects::sample_param(value, time_ms)))
        .collect();
    Some(serde_json::Value::Object(sampled))
}

fn scaled_animator_properties(
    properties: Option<&serde_json::Value>,
    scale: f64,
    time_ms: f64,
) -> AnimatorProperties {
    let sampled = sample_property_map(properties, time_ms);
    let mut properties = AnimatorProperties::from_ae_map(sampled.as_ref());
    properties.position.x *= scale;
    properties.position.y *= scale;
    properties.anchor.x *= scale;
    properties.anchor.y *= scale;
    properties.tracking *= scale;
    properties.baseline_shift *= scale;
    properties.line_spacing *= scale;
    properties.stroke_width *= scale;
    properties.blur *= scale;
    properties
}

fn animator_specs(
    text: &AeText,
    scale: f64,
    settings: &AeRenderSettings<'_>,
) -> Vec<TextAnimatorSpec> {
    text.animators
        .iter()
        .enumerate()
        .map(|(index, animator)| {
            let expression_weights = settings
                .animator_expression_weights
                .get(index)
                .filter(|weights| !weights.is_empty())
                .cloned();
            TextAnimatorSpec {
                properties: scaled_animator_properties(
                    animator.properties.as_ref(),
                    scale,
                    settings.time_ms,
                ),
                selectors: animator
                    .selectors
                    .iter()
                    .map(|selector| selector_of(selector, settings.time_ms))
                    .collect(),
                expression_weights,
            }
        })
        .collect()
}

fn base_color_at(style: &TextStyle, char_index: usize) -> String {
    let mut cursor = 0usize;
    for run in &style.runs {
        let end = cursor.saturating_add(run.length as usize);
        if char_index >= cursor && char_index < end {
            if let Some(color) = run.color {
                return hex_of_color(color);
            }
            break;
        }
        cursor = end;
    }
    hex_of_color(style.color)
}

/// Render a text layer. With `per_glyph_text`, glyphs are rendered to separate
/// sprites with animator state attached; otherwise one centered texture.
pub fn render_text_layer(
    layer: &AeLayer,
    scale: f64,
    settings: &AeRenderSettings<'_>,
) -> Result<AeLayerImage, String> {
    let Some(text) = layer.text.as_ref() else {
        return Err("text layer has no text document".to_string());
    };
    let input = text.input.replace("\r\n", "\n").replace('\r', "\n");
    let style = text_style(text, scale);
    let animators = animator_specs(text, scale, settings);
    if settings.per_glyph_text {
        let white = Color4 {
            r: 1.0,
            g: 1.0,
            b: 1.0,
            a: 1.0,
        };
        let mut glyph_style = style.clone();
        glyph_style.color = white;
        for run in &mut glyph_style.runs {
            run.color = Some(white);
        }
        let (sprites, metrics) = crate::text::render_glyph_sprites(&input, &glyph_style)?;
        let targets = SelectorTargets {
            whitespace: metrics
                .glyphs
                .iter()
                .map(|glyph| glyph.whitespace)
                .collect(),
            word: metrics.glyphs.iter().map(|glyph| glyph.word).collect(),
            line: metrics.glyphs.iter().map(|glyph| glyph.line).collect(),
        };
        let states = glyph_animator_states(&targets, &animators);
        let glyphs: Vec<AeGlyphImage> = sprites
            .into_iter()
            .map(|sprite| {
                let state = states.get(sprite.glyph_index).cloned().unwrap_or_default();
                let mut image = sprite.image;
                apply_layer_styles(&mut image, layer, scale);
                AeGlyphImage {
                    glyph_index: sprite.glyph_index,
                    character: sprite.character,
                    image,
                    center: Vector2 {
                        x: sprite.center.x + state.position.x,
                        y: sprite.center.y + state.position.y,
                    },
                    size: sprite.size,
                    rotation: state.rotation,
                    scale: state.scale,
                    opacity: state.opacity,
                    color: state
                        .fill_color
                        .map(hex_of_rgba)
                        .unwrap_or_else(|| base_color_at(&style, sprite.glyph_index)),
                }
            })
            .collect();
        if !glyphs.is_empty() {
            return Ok(AeLayerImage {
                image: image::RgbaImage::from_pixel(1, 1, image::Rgba([0, 0, 0, 0])),
                glyphs,
                warnings: Vec::new(),
                skipped: Vec::new(),
            });
        }
    }
    let (image, _metrics) = crate::text::render_centered(&input, &style)?;
    Ok(AeLayerImage {
        image,
        glyphs: Vec::new(),
        warnings: Vec::new(),
        skipped: Vec::new(),
    })
}
