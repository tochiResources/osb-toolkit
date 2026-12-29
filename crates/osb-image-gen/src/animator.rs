//! Per-character/glyph text animator properties and selector application.
//!
//! Properties follow After Effects storage units in [`AnimatorProperties`]:
//! positions in canvas pixels, scale in percent, rotation/skew in degrees,
//! opacity/fill/stroke opacity in percent, tracking/baseline/line spacing in
//! pixels and blur in pixels. Expression-selector weights are computed by the
//! runtime expression engine and passed in as `expression_weights`, keeping
//! this crate pure and deterministic.

use osb_api::{RgbaColor, Vector2};

use crate::selector::{
    apply_selector_for_units, selector_weights_for_units, RangeSelector, SelectorTargets,
};

#[derive(Debug, Clone, Copy, PartialEq)]
pub struct AnimatorProperties {
    pub position: Vector2,
    pub anchor: Vector2,
    pub scale: Vector2,
    pub rotation: f64,
    pub skew: Vector2,
    pub opacity: f64,
    pub fill_color: Option<RgbaColor>,
    pub stroke_color: Option<RgbaColor>,
    pub fill_opacity: f64,
    pub stroke_opacity: f64,
    pub stroke_width: f64,
    pub tracking: f64,
    pub baseline_shift: f64,
    pub line_spacing: f64,
    pub blur: f64,
}

impl Default for AnimatorProperties {
    fn default() -> Self {
        AnimatorProperties {
            position: Vector2 { x: 0.0, y: 0.0 },
            anchor: Vector2 { x: 0.0, y: 0.0 },
            scale: Vector2 { x: 100.0, y: 100.0 },
            rotation: 0.0,
            skew: Vector2 { x: 0.0, y: 0.0 },
            opacity: 100.0,
            fill_color: None,
            stroke_color: None,
            fill_opacity: 100.0,
            stroke_opacity: 100.0,
            stroke_width: 0.0,
            tracking: 0.0,
            baseline_shift: 0.0,
            line_spacing: 0.0,
            blur: 0.0,
        }
    }
}

fn number(value: &serde_json::Value) -> Option<f64> {
    value
        .as_f64()
        .or_else(|| value.as_array()?.first()?.as_f64())
}

fn pair(value: &serde_json::Value) -> Option<Vector2> {
    let items = value.as_array()?;
    Some(Vector2 {
        x: items.first()?.as_f64()?,
        y: items
            .get(1)
            .and_then(serde_json::Value::as_f64)
            .unwrap_or(0.0),
    })
}

fn color(value: &serde_json::Value) -> Option<RgbaColor> {
    let items = value.as_array()?;
    let channel = |index: usize| items.get(index).and_then(serde_json::Value::as_f64);
    let scaled = items
        .iter()
        .filter_map(serde_json::Value::as_f64)
        .any(|value| value > 1.000_001);
    let byte = |value: f64| {
        if scaled {
            value.round().clamp(0.0, 255.0) as u8
        } else {
            (value * 255.0).round().clamp(0.0, 255.0) as u8
        }
    };
    let alpha = if items.len() >= 4 {
        channel(3)
            .map(|value| {
                if scaled {
                    value.round().clamp(0.0, 255.0) as u8
                } else {
                    (value * 255.0).round().clamp(0.0, 255.0) as u8
                }
            })
            .unwrap_or(255)
    } else {
        255
    };
    Some(RgbaColor {
        r: byte(channel(0)?),
        g: byte(channel(1)?),
        b: byte(channel(2)?),
        a: alpha,
    })
}

impl AnimatorProperties {
    /// Build animator properties from an After Effects property map keyed by
    /// match name (values are numbers, `[x, y]` pairs or RGB(A) arrays).
    pub fn from_ae_map(properties: Option<&serde_json::Value>) -> Self {
        let mut out = AnimatorProperties::default();
        let Some(map) = properties.and_then(serde_json::Value::as_object) else {
            return out;
        };
        for (key, value) in map {
            let lower = key.to_ascii_lowercase();
            if lower.contains("position") {
                if let Some(point) = pair(value) {
                    out.position = point;
                }
            } else if lower.contains("anchor") {
                if let Some(point) = pair(value) {
                    out.anchor = point;
                }
            } else if lower.contains("scale") {
                if let Some(point) = pair(value) {
                    out.scale = point;
                } else if let Some(scalar) = number(value) {
                    out.scale = Vector2 {
                        x: scalar,
                        y: scalar,
                    };
                }
            } else if lower.contains("rotate") || lower.contains("rotation") {
                if let Some(scalar) = number(value) {
                    out.rotation = scalar;
                }
            } else if lower.contains("skew") {
                if let Some(point) = pair(value) {
                    out.skew = point;
                } else if let Some(scalar) = number(value) {
                    out.skew = Vector2 {
                        x: scalar,
                        y: scalar,
                    };
                }
            } else if lower.contains("fill opacity") {
                if let Some(scalar) = number(value) {
                    out.fill_opacity = scalar;
                }
            } else if lower.contains("stroke opacity") {
                if let Some(scalar) = number(value) {
                    out.stroke_opacity = scalar;
                }
            } else if lower.contains("fill color") {
                out.fill_color = color(value);
            } else if lower.contains("stroke color") {
                out.stroke_color = color(value);
            } else if lower.contains("stroke width") {
                if let Some(scalar) = number(value) {
                    out.stroke_width = scalar;
                }
            } else if lower.contains("opacity") {
                if let Some(scalar) = number(value) {
                    out.opacity = scalar;
                }
            } else if lower.contains("tracking") {
                if let Some(scalar) = number(value) {
                    out.tracking = scalar;
                }
            } else if lower.contains("baseline") || lower.contains("character offset") {
                if let Some(scalar) = number(value) {
                    out.baseline_shift = scalar;
                }
            } else if lower.contains("line spacing") || lower.contains("leading") {
                if let Some(scalar) = number(value) {
                    out.line_spacing = scalar;
                }
            } else if lower.contains("blur") {
                if let Some(scalar) = number(value) {
                    out.blur = scalar;
                }
            }
        }
        out
    }
}

/// One text animator: properties applied by selector weights. When
/// `expression_weights` is set (computed by the runtime for expression
/// selectors), it supplies the per-glyph weight directly.
#[derive(Debug, Clone, PartialEq)]
pub struct TextAnimatorSpec {
    pub properties: AnimatorProperties,
    pub selectors: Vec<RangeSelector>,
    pub expression_weights: Option<Vec<f64>>,
}

/// The accumulated animator state of one character/glyph.
#[derive(Debug, Clone, PartialEq)]
pub struct GlyphAnimatorState {
    pub position: Vector2,
    pub anchor: Vector2,
    pub scale: Vector2,
    pub rotation: f64,
    pub skew: Vector2,
    pub opacity: f64,
    pub fill_color: Option<RgbaColor>,
    pub stroke_color: Option<RgbaColor>,
    pub fill_opacity: f64,
    pub stroke_opacity: f64,
    pub stroke_width: f64,
    pub tracking: f64,
    pub baseline_shift: f64,
    pub line_spacing: f64,
    pub blur: f64,
}

impl Default for GlyphAnimatorState {
    fn default() -> Self {
        GlyphAnimatorState {
            position: Vector2 { x: 0.0, y: 0.0 },
            anchor: Vector2 { x: 0.0, y: 0.0 },
            scale: Vector2 { x: 1.0, y: 1.0 },
            rotation: 0.0,
            skew: Vector2 { x: 0.0, y: 0.0 },
            opacity: 1.0,
            fill_color: None,
            stroke_color: None,
            fill_opacity: 1.0,
            stroke_opacity: 1.0,
            stroke_width: 0.0,
            tracking: 0.0,
            baseline_shift: 0.0,
            line_spacing: 0.0,
            blur: 0.0,
        }
    }
}

fn mix_color(base: Option<RgbaColor>, overlay: RgbaColor, weight: f64) -> Option<RgbaColor> {
    let Some(base) = base else {
        let mut color = overlay;
        color.a = (f64::from(color.a) * weight).round().clamp(0.0, 255.0) as u8;
        return Some(color);
    };
    let channel = |a: u8, b: u8| {
        (f64::from(a) + (f64::from(b) - f64::from(a)) * weight)
            .round()
            .clamp(0.0, 255.0) as u8
    };
    Some(RgbaColor {
        r: channel(base.r, overlay.r),
        g: channel(base.g, overlay.g),
        b: channel(base.b, overlay.b),
        a: channel(base.a, overlay.a),
    })
}

impl GlyphAnimatorState {
    /// Blend one animator's properties into the state by `weight` (0..=1).
    pub fn apply_weighted(&mut self, properties: &AnimatorProperties, weight: f64) {
        let weight = weight.clamp(0.0, 1.0);
        if weight <= 0.0 {
            return;
        }
        let lerp = |a: f64, b: f64, t: f64| a + (b - a) * t;
        self.position.x += properties.position.x * weight;
        self.position.y += properties.position.y * weight;
        self.anchor.x += properties.anchor.x * weight;
        self.anchor.y += properties.anchor.y * weight;
        self.scale.x *= lerp(1.0, properties.scale.x / 100.0, weight);
        self.scale.y *= lerp(1.0, properties.scale.y / 100.0, weight);
        self.rotation += properties.rotation.to_radians() * weight;
        self.skew.x += properties.skew.x * weight;
        self.skew.y += properties.skew.y * weight;
        self.opacity *= lerp(1.0, properties.opacity / 100.0, weight);
        if let Some(color) = properties.fill_color {
            self.fill_color = mix_color(self.fill_color, color, weight);
        }
        if let Some(color) = properties.stroke_color {
            self.stroke_color = mix_color(self.stroke_color, color, weight);
        }
        self.fill_opacity *= lerp(1.0, properties.fill_opacity / 100.0, weight);
        self.stroke_opacity *= lerp(1.0, properties.stroke_opacity / 100.0, weight);
        self.stroke_width = lerp(
            self.stroke_width,
            self.stroke_width + properties.stroke_width,
            weight,
        );
        self.tracking += properties.tracking * weight;
        self.baseline_shift += properties.baseline_shift * weight;
        self.line_spacing += properties.line_spacing * weight;
        self.blur += properties.blur * weight;
    }
}

/// Compute the accumulated animator state per character.
pub fn glyph_animator_states(
    targets: &SelectorTargets,
    animators: &[TextAnimatorSpec],
) -> Vec<GlyphAnimatorState> {
    let count = targets.whitespace.len();
    let mut states = vec![GlyphAnimatorState::default(); count];
    for animator in animators {
        let weights: Vec<f64> = if let Some(expression) = &animator.expression_weights {
            let mut weights = expression.clone();
            weights.resize(count, 0.0);
            weights
        } else if animator.selectors.is_empty() {
            vec![1.0; count]
        } else {
            let mut weights = vec![0.0; count];
            for selector in &animator.selectors {
                apply_selector_for_units(&mut weights, targets, selector);
            }
            weights
        };
        for (state, weight) in states.iter_mut().zip(weights) {
            state.apply_weighted(&animator.properties, weight);
        }
    }
    states
}

/// The raw table of selector weights for each unit (for diagnostics/tests).
pub fn animator_selector_weights(
    targets: &SelectorTargets,
    selectors: &[RangeSelector],
) -> Vec<f64> {
    let count = targets.whitespace.len();
    let mut weights = vec![0.0; count];
    if selectors.is_empty() {
        return vec![1.0; count];
    }
    for selector in selectors {
        apply_selector_for_units(&mut weights, targets, selector);
    }
    let _ = selector_weights_for_units;
    weights
}
