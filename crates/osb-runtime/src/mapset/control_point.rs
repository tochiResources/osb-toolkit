use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

/// An osu! hit-sample set.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
pub enum SampleSet {
    /// No explicit sample set.
    None,
    /// The default normal sample set.
    #[default]
    Normal,
    /// The soft sample set.
    Soft,
    /// The drum sample set.
    Drum,
}

impl SampleSet {
    /// Parses an osu! sample-set index (`0..=3`).
    pub fn from_index(index: i32) -> Self {
        match index {
            1 => SampleSet::Normal,
            2 => SampleSet::Soft,
            3 => SampleSet::Drum,
            _ => SampleSet::None,
        }
    }

    /// Returns the osu! sample-set index.
    pub fn index(self) -> i32 {
        match self {
            SampleSet::None => 0,
            SampleSet::Normal => 1,
            SampleSet::Soft => 2,
            SampleSet::Drum => 3,
        }
    }
}

/// A timing or difficulty control point.
///
/// Red lines (`timing_change == true`) carry the beat duration; green (inherited)
/// lines carry a speed multiplier applied to the current beat duration.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct ControlPoint {
    pub time: f64,
    /// Beat duration in milliseconds. Only meaningful on red lines.
    pub beat_duration: f64,
    /// Slider velocity multiplier (`1.0` on red lines).
    pub speed_multiplier: f64,
    /// Beats per measure (osu!'s `meter` field).
    pub beat_per_measure: i32,
    /// The sample set used by hit objects under this control point.
    pub sample_set: SampleSet,
    /// The custom sample-set index.
    pub custom_sample_set: i32,
    /// The default sample volume (`0..=100`).
    pub volume: f64,
    pub timing_change: bool,
    /// Whether kiai time is active.
    pub is_kiai: bool,
    pub omit_first_bar_line: bool,
    pub effect_flags: i32,
}

impl ControlPoint {
    pub fn new(time: f64, beat_duration: f64, timing_change: bool) -> Self {
        ControlPoint {
            time,
            beat_duration,
            speed_multiplier: 1.0,
            beat_per_measure: 4,
            sample_set: SampleSet::Normal,
            custom_sample_set: 0,
            volume: 100.0,
            timing_change,
            is_kiai: false,
            omit_first_bar_line: false,
            effect_flags: 0,
        }
    }

    pub fn bpm(&self) -> f64 {
        if self.beat_duration == 0.0 {
            0.0
        } else {
            60000.0 / self.beat_duration
        }
    }

    /// True when this is a green (inherited) line.
    pub fn is_inherited(&self) -> bool {
        !self.timing_change
    }
}

impl PartialOrd for ControlPoint {
    fn partial_cmp(&self, other: &Self) -> Option<std::cmp::Ordering> {
        Some(self.cmp(other))
    }
}

impl Ord for ControlPoint {
    fn cmp(&self, other: &Self) -> std::cmp::Ordering {
        self.time.partial_cmp(&other.time).unwrap()
    }
}

impl Eq for ControlPoint {}
