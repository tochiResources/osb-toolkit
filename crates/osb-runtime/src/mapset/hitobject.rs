use crate::math::{Color4, Vec2};

use super::control_point::SampleSet;
use super::slider::SliderPath;

/// One hit sample resolved for a hit object or a slider node.
///
/// Mirrors osu!'s `HitSampleInfo`/`LegacyHitSampleInfo`: the additions bitfield
/// selects the extra hit samples layered onto the normal sample, while the
/// separate sample sets select the bank for the normal sample and additions.
#[derive(Debug, Clone, PartialEq)]
pub struct HitSample {
    /// The raw osu! hit-sound bitfield for this node.
    pub additions: u32,
    /// The effective sample set for the normal sample.
    pub sample_set: SampleSet,
    /// The effective sample set for the hitsound additions.
    pub additions_sample_set: SampleSet,
    /// The effective custom sample-set index (suffix used when `>= 2`).
    pub custom_sample_set: i32,
    /// The effective sample volume (`0..=100`).
    pub volume: f64,
    /// The optional custom sample filename.
    pub sample_path: String,
}

impl Default for HitSample {
    fn default() -> Self {
        HitSample {
            additions: 0,
            sample_set: SampleSet::Normal,
            additions_sample_set: SampleSet::Normal,
            custom_sample_set: 0,
            volume: 100.0,
            sample_path: String::new(),
        }
    }
}

/// The kind-specific data of a hit object.
#[derive(Debug, Clone)]
pub enum HitObjectKind {
    Circle,
    Slider(SliderPath),
    Spinner,
    Hold,
}

/// A single beatmap hit object (circle, slider, spinner or mania hold note).
#[derive(Debug, Clone)]
pub struct HitObject {
    pub start_time: f64,
    pub end_time: f64,
    pub position: Vec2,
    pub kind: HitObjectKind,
    /// Slider repeat count (1 for a non-repeating slider).
    pub repeats: u32,
    pub stack_height: i32,
    /// Visual stacking offset in osu! pixels.
    pub stack_offset: Vec2,
    /// The combo colour assigned to this object.
    pub color: Color4,
    /// The raw osu! object-type/flags bitfield.
    pub flags: u32,
    /// The raw osu! hit-sound bitfield.
    pub additions: u32,
    /// The active sample set for this object.
    pub sample_set: SampleSet,
    /// The sample set for the object's hitsound additions.
    pub additions_sample_set: SampleSet,
    /// The custom sample-set index.
    pub custom_sample_set: i32,
    /// The sample volume (`0..=100`).
    pub volume: f64,
    /// The optional custom sample filename.
    pub sample_path: String,
    /// The resolved per-node samples of a slider (head, repeats..., tail).
    ///
    /// Empty for non-sliders and for sliders constructed without per-node
    /// data; hitsound consumers then fall back to the object-level sample
    /// fields above.
    pub node_samples: Vec<HitSample>,
    /// Whether this object starts a new combo (osu! `kind` bit 2).
    pub new_combo: bool,
    /// The combo offset encoded in the object flags (`0..=7`).
    pub combo_offset: i32,
    pub combo_index: usize,
    pub combo_color_index: usize,
}

impl HitObject {
    pub fn new(start_time: f64, end_time: f64, position: Vec2, kind: HitObjectKind) -> Self {
        HitObject {
            start_time,
            end_time,
            position,
            kind,
            repeats: 1,
            stack_height: 0,
            stack_offset: Vec2::ZERO,
            color: Color4::WHITE,
            flags: 0,
            additions: 0,
            sample_set: SampleSet::Normal,
            additions_sample_set: SampleSet::Normal,
            custom_sample_set: 0,
            volume: 100.0,
            sample_path: String::new(),
            node_samples: Vec::new(),
            new_combo: false,
            combo_offset: 0,
            combo_index: 0,
            combo_color_index: 0,
        }
    }

    pub fn duration(&self) -> f64 {
        self.end_time - self.start_time
    }

    /// Position of the hit object at `time`, following slider paths.
    pub fn position_at_time(&self, time: f64) -> Vec2 {
        match &self.kind {
            HitObjectKind::Slider(path) => {
                let duration = self.duration();
                if duration <= 0.0 {
                    return self.position;
                }
                let progress = ((time - self.start_time) / duration).clamp(0.0, 1.0);
                let repeats = self.repeats.max(1);
                let cycle = (progress * repeats as f64).clamp(0.0, repeats as f64);
                let index = (cycle.floor() as u32).min(repeats - 1);
                let local = cycle - index as f64;
                let path_progress = if index.is_multiple_of(2) {
                    local
                } else {
                    1.0 - local
                };
                self.position + path.position_at(path_progress)
            }
            _ => self.position,
        }
    }

    pub fn is_slider(&self) -> bool {
        matches!(self.kind, HitObjectKind::Slider(_))
    }

    pub fn is_spinner(&self) -> bool {
        matches!(self.kind, HitObjectKind::Spinner)
    }

    pub fn is_circle(&self) -> bool {
        matches!(self.kind, HitObjectKind::Circle)
    }

    pub fn is_hold(&self) -> bool {
        matches!(self.kind, HitObjectKind::Hold)
    }
}
