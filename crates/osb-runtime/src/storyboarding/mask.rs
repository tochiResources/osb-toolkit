//! Sprite masking.
//!
//! osu! storyboards have no clipping, so a mask is approximated by rewriting a
//! sprite's fade commands: its opacity is resampled over its lifetime and
//! multiplied by the mask coverage of the sprite at each sample (its anchor
//! point, or its whole bounds). A mask that only partly covers a sprite cannot
//! be expressed with commands; the report then asks for a bake (a rendered
//! frame sequence) instead.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::animations::OsbEasing;
use crate::math::Vec2;
use crate::storyboarding::{CommandType, OsbSprite};

/// A mask shape.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum MaskKind {
    /// An axis-aligned rectangle (`x`, `y`, `width`, `height`).
    #[default]
    Rect,
    /// The ellipse inscribed in the `x`, `y`, `width`, `height` box.
    Ellipse,
    /// A closed polygon through `points`.
    Polygon,
    /// A linear alpha ramp: transparent at `points[0]`, opaque at `points[1]`.
    AlphaRamp,
}

/// A point in storyboard pixels.
#[derive(Debug, Clone, Copy, PartialEq, Default, Serialize, Deserialize, ToSchema)]
pub struct MaskPoint {
    /// The x coordinate.
    pub x: f64,
    /// The y coordinate.
    pub y: f64,
}

impl From<MaskPoint> for Vec2 {
    fn from(point: MaskPoint) -> Self {
        Vec2::new(point.x, point.y)
    }
}

/// A mask region, in storyboard pixels.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct Mask {
    /// The shape.
    pub kind: MaskKind,
    /// The left edge (`Rect`, `Ellipse`).
    pub x: f64,
    /// The top edge (`Rect`, `Ellipse`).
    pub y: f64,
    /// The width (`Rect`, `Ellipse`).
    pub width: f64,
    /// The height (`Rect`, `Ellipse`).
    pub height: f64,
    /// The polygon points (`Polygon`), or the ramp start and end (`AlphaRamp`).
    pub points: Vec<MaskPoint>,
    /// The edge softness in pixels, centred on the edge (AE mask feather).
    pub feather: f64,
    /// Show the outside of the shape instead of the inside.
    pub inverted: bool,
    /// When the mask starts applying (the sprite's start when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start_time: Option<f64>,
    /// When the mask stops applying (the sprite's end when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end_time: Option<f64>,
}

/// How a sprite is tested against a mask.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum MaskTest {
    /// The sprite's position (its origin point).
    #[default]
    Anchor,
    /// The sprite's scaled, rotated bounds (needs `textureSize`). Partial
    /// coverage is reported as needing a bake.
    Bounds,
}

/// Options for [`mask_sprite`].
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct MaskOptions {
    /// How the sprite is tested.
    pub test: MaskTest,
    /// The texture size in pixels, for [`MaskTest::Bounds`].
    #[serde(skip_serializing_if = "Option::is_none")]
    pub texture_size: Option<MaskPoint>,
    /// The sampling step in milliseconds (default `1000 / 30`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub step: Option<f64>,
    /// The opacity tolerance used to merge resampled fades (default `0.001`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tolerance: Option<f64>,
}

/// What masking did to a sprite.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MaskReport {
    /// Whether the fade commands were rewritten.
    pub changed: bool,
    /// Whether the mask hides the sprite for the whole mask window.
    pub hidden: bool,
    /// Whether commands cannot express the mask (render the layer instead).
    pub needs_bake: bool,
    /// Why a bake is needed.
    pub reasons: Vec<String>,
}

fn signed_distance_polygon(points: &[Vec2], p: Vec2) -> f64 {
    if points.len() < 3 {
        return f64::NEG_INFINITY;
    }
    let mut inside = false;
    let mut nearest = f64::INFINITY;
    for i in 0..points.len() {
        let a = points[i];
        let b = points[(i + 1) % points.len()];
        if (a.y > p.y) != (b.y > p.y) && p.x < (b.x - a.x) * (p.y - a.y) / (b.y - a.y) + a.x {
            inside = !inside;
        }
        let ab = b - a;
        let length = ab.x * ab.x + ab.y * ab.y;
        let t = if length > 0.0 {
            (((p.x - a.x) * ab.x + (p.y - a.y) * ab.y) / length).clamp(0.0, 1.0)
        } else {
            0.0
        };
        let closest = Vec2::new(a.x + ab.x * t, a.y + ab.y * t);
        nearest = nearest.min(((p.x - closest.x).powi(2) + (p.y - closest.y).powi(2)).sqrt());
    }
    if inside {
        nearest
    } else {
        -nearest
    }
}

impl Mask {
    /// The coverage of a point, `0` (hidden) to `1` (visible).
    pub fn coverage(&self, p: Vec2) -> f64 {
        let edge = |distance: f64| {
            if self.feather > 0.0 {
                (0.5 + distance / self.feather).clamp(0.0, 1.0)
            } else if distance >= 0.0 {
                1.0
            } else {
                0.0
            }
        };
        let value = match self.kind {
            MaskKind::Rect => edge(
                (p.x - self.x)
                    .min(self.x + self.width - p.x)
                    .min(p.y - self.y)
                    .min(self.y + self.height - p.y),
            ),
            MaskKind::Ellipse => {
                let rx = self.width / 2.0;
                let ry = self.height / 2.0;
                if rx <= 0.0 || ry <= 0.0 {
                    0.0
                } else {
                    let dx = (p.x - self.x - rx) / rx;
                    let dy = (p.y - self.y - ry) / ry;
                    edge((1.0 - (dx * dx + dy * dy).sqrt()) * rx.min(ry))
                }
            }
            MaskKind::Polygon => {
                let points: Vec<Vec2> = self.points.iter().map(|&p| p.into()).collect();
                edge(signed_distance_polygon(&points, p))
            }
            MaskKind::AlphaRamp => match self.points.as_slice() {
                [start, end, ..] => {
                    let direction = Vec2::new(end.x - start.x, end.y - start.y);
                    let length = direction.x * direction.x + direction.y * direction.y;
                    if length <= 0.0 {
                        1.0
                    } else {
                        (((p.x - start.x) * direction.x + (p.y - start.y) * direction.y) / length)
                            .clamp(0.0, 1.0)
                    }
                }
                _ => 1.0,
            },
        };
        if self.inverted {
            1.0 - value
        } else {
            value
        }
    }

    fn applies_at(&self, time: f64) -> bool {
        self.start_time.is_none_or(|start| time >= start)
            && self.end_time.is_none_or(|end| time <= end)
    }
}

/// The sprite's corners at `time`, in storyboard pixels.
fn corners(sprite: &OsbSprite, time: f64, size: Vec2) -> [Vec2; 4] {
    let position = sprite.position_at(time);
    let scale = sprite.scale_at(time);
    let rotation = sprite.rotation_at(time);
    let origin = OsbSprite::get_origin_vector(sprite.origin, size.x, size.y);
    let (sin, cos) = rotation.sin_cos();
    [(0.0, 0.0), (size.x, 0.0), (size.x, size.y), (0.0, size.y)].map(|(x, y)| {
        let local = Vec2::new((x - origin.x) * scale.x, (y - origin.y) * scale.y);
        Vec2::new(
            position.x + local.x * cos - local.y * sin,
            position.y + local.x * sin + local.y * cos,
        )
    })
}

/// Mask `sprite`: resample its opacity times the mask coverage and replace its
/// fade commands, unless the mask never changes its opacity.
pub fn mask_sprite(sprite: &mut OsbSprite, mask: &Mask, options: &MaskOptions) -> MaskReport {
    let mut report = MaskReport::default();
    let Some((start, end)) = sprite.command_time_span() else {
        return report;
    };
    let window_start = mask.start_time.map_or(start, |time| time.max(start));
    let window_end = mask.end_time.map_or(end, |time| time.min(end));
    if window_end < window_start {
        return report;
    }
    let step = options
        .step
        .filter(|step| *step > 0.0)
        .unwrap_or(1000.0 / 30.0);
    let tolerance = options.tolerance.unwrap_or(0.001);
    let size = match (options.test, options.texture_size) {
        (MaskTest::Bounds, Some(size)) => Some(Vec2::from(size)),
        (MaskTest::Bounds, None) => {
            report
                .reasons
                .push("`Bounds` test without `textureSize`: tested the anchor".into());
            None
        }
        _ => None,
    };

    let mut times = Vec::new();
    let mut time = start;
    while time < end {
        times.push(time);
        time += step;
    }
    times.push(end);
    for boundary in [window_start, window_end] {
        if !times.iter().any(|time| (time - boundary).abs() < 1e-9) {
            times.push(boundary);
        }
    }
    times.sort_by(f64::total_cmp);

    let mut partial = false;
    let mut hidden = true;
    let mut changed = false;
    let samples: Vec<(f64, f64)> = times
        .iter()
        .map(|&time| {
            let opacity = sprite.opacity_at(time);
            if !mask.applies_at(time) {
                return (time, opacity);
            }
            let coverage = match size {
                Some(size) => {
                    let values = corners(sprite, time, size).map(|corner| mask.coverage(corner));
                    let min = values.iter().copied().fold(f64::INFINITY, f64::min);
                    let max = values.iter().copied().fold(f64::NEG_INFINITY, f64::max);
                    if max - min > tolerance && mask.feather <= 0.0 {
                        partial = true;
                    }
                    values.iter().sum::<f64>() / 4.0
                }
                None => mask.coverage(sprite.position_at(time)),
            };
            if coverage > tolerance {
                hidden = false;
            }
            if (coverage - 1.0).abs() > tolerance {
                changed = true;
            }
            (time, opacity * coverage)
        })
        .collect();

    report.hidden = hidden;
    if partial {
        report.needs_bake = true;
        report
            .reasons
            .push("the mask edge crosses the sprite: render the layer to clip it".into());
    }
    let grouped_fades = sprite
        .loops()
        .iter()
        .any(|group| group.commands().contains_key(&CommandType::Fade))
        || sprite
            .triggers()
            .iter()
            .any(|group| group.commands().contains_key(&CommandType::Fade));
    if grouped_fades && changed {
        report.needs_bake = true;
        report
            .reasons
            .push("fades inside loop or trigger groups are not masked".into());
    }
    if !changed {
        return report;
    }

    // Linear segments between samples, merged while the slope holds.
    let mut segments: Vec<(f64, f64, f64, f64)> = Vec::new();
    for pair in samples.windows(2) {
        let (t0, v0) = pair[0];
        let (t1, v1) = pair[1];
        if let Some(last) = segments.last_mut() {
            let (s0, s1, a, b) = *last;
            let predicted = if s1 > s0 {
                b + (b - a) / (s1 - s0) * (t1 - s1)
            } else {
                b
            };
            if (predicted - v1).abs() <= tolerance && (b - v0).abs() <= tolerance {
                *last = (s0, t1, a, v1);
                continue;
            }
        }
        segments.push((t0, t1, v0, v1));
    }
    sprite.commands_mut().remove(&CommandType::Fade);
    for (t0, t1, v0, v1) in segments {
        sprite.fade(t0, t1, v0, v1, OsbEasing::None);
    }
    report.changed = true;
    report
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::storyboarding::OsbOrigin;

    fn moving_sprite() -> OsbSprite {
        let mut sprite = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
        sprite.move_(
            0.0,
            1000.0,
            Vec2::new(0.0, 240.0),
            Vec2::new(640.0, 240.0),
            OsbEasing::None,
        );
        sprite
    }

    fn rect(x: f64, width: f64) -> Mask {
        Mask {
            kind: MaskKind::Rect,
            x,
            y: 0.0,
            width,
            height: 480.0,
            ..Mask::default()
        }
    }

    #[test]
    fn hides_the_sprite_outside_a_rect() {
        let mut sprite = moving_sprite();
        let report = mask_sprite(&mut sprite, &rect(320.0, 320.0), &MaskOptions::default());
        assert!(report.changed && !report.hidden && !report.needs_bake);
        assert_eq!(sprite.opacity_at(250.0), 0.0);
        assert_eq!(sprite.opacity_at(750.0), 1.0);
        // Constant runs merge into few fade commands.
        assert!(sprite.commands()[&CommandType::Fade].len() <= 4);
    }

    #[test]
    fn keeps_unmasked_sprites_and_reports_hidden_ones() {
        let mut sprite = moving_sprite();
        let report = mask_sprite(&mut sprite, &rect(-1000.0, 3000.0), &MaskOptions::default());
        assert!(!report.changed);
        assert!(!sprite.commands().contains_key(&CommandType::Fade));
        let report = mask_sprite(&mut sprite, &rect(2000.0, 10.0), &MaskOptions::default());
        assert!(report.hidden);
    }

    #[test]
    fn ramps_feathers_and_inverts() {
        let ramp = Mask {
            kind: MaskKind::AlphaRamp,
            points: vec![MaskPoint { x: 0.0, y: 0.0 }, MaskPoint { x: 640.0, y: 0.0 }],
            ..Mask::default()
        };
        assert!((ramp.coverage(Vec2::new(320.0, 10.0)) - 0.5).abs() < 1e-9);
        let feathered = Mask {
            feather: 20.0,
            ..rect(100.0, 100.0)
        };
        assert!((feathered.coverage(Vec2::new(100.0, 240.0)) - 0.5).abs() < 1e-9);
        let ellipse = Mask {
            kind: MaskKind::Ellipse,
            inverted: true,
            ..rect(0.0, 480.0)
        };
        assert_eq!(ellipse.coverage(Vec2::new(240.0, 240.0)), 0.0);
        let polygon = Mask {
            kind: MaskKind::Polygon,
            points: [(0.0, 0.0), (100.0, 0.0), (0.0, 100.0)]
                .map(|(x, y)| MaskPoint { x, y })
                .to_vec(),
            ..Mask::default()
        };
        assert_eq!(polygon.coverage(Vec2::new(10.0, 10.0)), 1.0);
        assert_eq!(polygon.coverage(Vec2::new(90.0, 90.0)), 0.0);
    }

    #[test]
    fn reports_partial_bounds_as_bakes() {
        let mut sprite = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
        sprite.move_(
            0.0,
            1000.0,
            Vec2::new(320.0, 240.0),
            Vec2::new(320.0, 240.0),
            OsbEasing::None,
        );
        let options = MaskOptions {
            test: MaskTest::Bounds,
            texture_size: Some(MaskPoint { x: 100.0, y: 100.0 }),
            ..MaskOptions::default()
        };
        let report = mask_sprite(&mut sprite, &rect(320.0, 320.0), &options);
        assert!(report.needs_bake, "{report:?}");
    }
}
