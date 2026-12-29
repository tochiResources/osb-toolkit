//! Types for resolving and scheduling beatmap hitsounds.

/// One unique hitsound sample used by a beatmap.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct HitsoundSample {
    /// A human-readable lookup key (for diagnostics and tests).
    pub name: String,
    /// The audio file extension (`wav`, `mp3`, `ogg`, ...).
    pub extension: String,
    /// The sample file's bytes.
    pub bytes: Vec<u8>,
}

/// One hitsound sample scheduled on the beatmap audio timeline.
#[derive(Debug, Clone, PartialEq)]
pub struct HitsoundEvent {
    /// The start time in milliseconds on the beatmap audio timeline.
    pub time: f64,
    /// Index into [`HitsoundMix::samples`].
    pub sample: usize,
    /// Playback volume (`0.0..=1.0`).
    pub volume: f64,
    /// When set, loop the sample for this many milliseconds (slider/spinner
    /// sliding sounds).
    pub duration: Option<f64>,
}

/// All resolved samples and scheduled events for a beatmap.
#[derive(Debug, Clone, Default)]
pub struct HitsoundMix {
    pub samples: Vec<HitsoundSample>,
    pub events: Vec<HitsoundEvent>,
}

/// Options for resolving a beatmap's hitsounds.
#[derive(Debug, Clone, Default)]
pub struct HitsoundOptions {
    /// The mapset folder (or `.osz` archive / `.osu` file) to load samples from.
    pub mapset_path: Option<String>,
    /// Always use the skin's hitsound files instead of the mapset's.
    pub use_skin_hitsounds: bool,
    /// osu!'s audio offset in milliseconds: a positive value moves every event
    /// that much earlier.
    pub audio_offset: f64,
}
