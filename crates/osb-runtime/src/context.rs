use std::path::PathBuf;

use crate::animations::Easing;
use crate::assets::Bitmap;
use crate::audio::AudioBuffer;
use crate::mapset::Beatmap;
use crate::math::Vec2;

/// The effect context: beatmap, audio, resolution and the deterministic RNG.
///
/// It is deliberately separate from the [`crate::storyboarding::Storyboard`] the
/// effect builds, so an effect can hold sprite references (borrowing the
/// storyboard) while it reads the beatmap or audio.
pub struct Context {
    pub resolution: Vec2,
    beatmaps: Vec<Beatmap>,
    beatmap_index: Option<usize>,
    audio: Option<AudioBuffer>,
    asset_root: Option<PathBuf>,
    rng: Rng,
}

impl Context {
    pub fn new(width: f32, height: f32) -> Self {
        Context {
            resolution: Vec2::new(width as f64, height as f64),
            beatmaps: Vec::new(),
            beatmap_index: None,
            audio: None,
            asset_root: None,
            rng: Rng::new(0x9E37_79B9_7F4A_7C15),
        }
    }

    /// Sets the active beatmap and replaces the context's beatmap list.
    pub fn set_beatmap(&mut self, beatmap: Beatmap) {
        self.beatmaps = vec![beatmap];
        self.beatmap_index = Some(0);
    }

    /// Replaces the context's beatmap list and selects the first entry.
    pub fn set_beatmaps(&mut self, beatmaps: Vec<Beatmap>) {
        self.beatmaps = beatmaps;
        self.beatmap_index = if self.beatmaps.is_empty() {
            None
        } else {
            Some(0)
        };
    }

    /// Adds or replaces a beatmap by its difficulty name (`version`) and makes
    /// it the active beatmap.
    pub fn add_beatmap(&mut self, beatmap: Beatmap) {
        let index = self.beatmaps.iter().position(|existing| {
            !beatmap.version.is_empty() && existing.version == beatmap.version
        });
        match index {
            Some(index) => {
                self.beatmaps[index] = beatmap;
                self.beatmap_index = Some(index);
            }
            None => {
                self.beatmaps.push(beatmap);
                self.beatmap_index = Some(self.beatmaps.len() - 1);
            }
        }
    }

    pub fn set_audio(&mut self, audio: AudioBuffer) {
        self.audio = Some(audio);
    }

    /// Sets the directory that relative mapset asset paths resolve against.
    pub fn set_asset_root(&mut self, root: impl Into<PathBuf>) {
        self.asset_root = Some(root.into());
    }

    pub fn beatmap(&self) -> Option<&Beatmap> {
        self.beatmap_index
            .and_then(|index| self.beatmaps.get(index))
    }

    /// All beatmaps loaded into the context.
    pub fn beatmaps(&self) -> &[Beatmap] {
        &self.beatmaps
    }

    /// Finds a loaded beatmap by difficulty name (`version`).
    pub fn beatmap_named(&self, name: &str) -> Option<&Beatmap> {
        self.beatmaps.iter().find(|beatmap| beatmap.version == name)
    }

    /// Selects a loaded beatmap by its difficulty name.
    pub fn select_beatmap(&mut self, name: &str) -> bool {
        if let Some(index) = self
            .beatmaps
            .iter()
            .position(|beatmap| beatmap.version == name)
        {
            self.beatmap_index = Some(index);
            true
        } else {
            false
        }
    }

    pub fn audio_duration(&self) -> f64 {
        self.audio
            .as_ref()
            .map(AudioBuffer::duration)
            .unwrap_or(0.0)
    }

    /// FFT magnitudes at `time`; the optional path is
    /// accepted for signature compatibility and ignored for the single buffer.
    /// `magnitudes` is `f64` so generated code can pass a configurable directly.
    pub fn get_fft(
        &self,
        time_ms: f64,
        magnitudes: f64,
        _path: Option<&str>,
        easing: Easing,
        cutoff: f64,
    ) -> Vec<f64> {
        let count = magnitudes.max(0.0) as usize;
        self.audio
            .as_ref()
            .map(|audio| audio.get_fft(time_ms, count, easing, cutoff))
            .unwrap_or_else(|| vec![0.0; count])
    }

    /// The mapset image dimensions. Returns a
    /// zero-sized bitmap when the file cannot be read, matching "no asset".
    pub fn get_mapset_bitmap<P: AsRef<str>>(&self, path: P) -> Bitmap {
        let path = path.as_ref();
        let resolved = match &self.asset_root {
            Some(root) => root.join(path),
            None => PathBuf::from(path),
        };
        Bitmap::from_file(resolved).unwrap_or_default()
    }

    /// Reads a text asset, resolving relative paths against the asset root
    /// (used by the `.osb` importer's `OpenProjectFile` equivalent).
    pub fn read_text(&self, path: &str) -> Option<String> {
        let resolved = match &self.asset_root {
            Some(root) => root.join(path),
            None => PathBuf::from(path),
        };
        osb_core::io::read_string(resolved).ok()
    }

    pub fn seed(&mut self, seed: u64) {
        self.rng = Rng::new(seed);
    }

    /// Deterministic float in `min..max`.
    pub fn random(&mut self, min: f64, max: f64) -> f64 {
        min + (max - min) * self.rng.next_f64()
    }

    /// Deterministic integer in `min..max` (exclusive upper bound).
    pub fn random_int(&mut self, min: i64, max: i64) -> i64 {
        if max <= min {
            return min;
        }
        min + (self.rng.next_u64() % (max - min) as u64) as i64
    }
}

/// The deterministic RNG now lives in `osb-scene`; re-exported so
/// `crate::context::Rng` stays stable.
pub use crate::common::Rng;

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn random_is_deterministic_for_seed() {
        let mut a = Context::new(1.0, 1.0);
        let mut b = Context::new(1.0, 1.0);
        a.seed(42);
        b.seed(42);
        assert_eq!(a.random(0.0, 1.0), b.random(0.0, 1.0));
    }

    #[test]
    fn tracks_and_selects_multiple_beatmaps() {
        let mut easy = Beatmap::new();
        easy.version = "Easy".to_string();
        let mut hard = Beatmap::new();
        hard.version = "Hard".to_string();
        let mut context = Context::new(640.0, 480.0);
        context.set_beatmaps(vec![easy, hard]);
        assert_eq!(context.beatmaps().len(), 2);
        assert_eq!(context.beatmap().unwrap().version, "Easy");
        assert_eq!(context.beatmap_named("Hard").unwrap().version, "Hard");
        assert!(context.beatmap_named("Insane").is_none());
        assert!(context.select_beatmap("Hard"));
        assert_eq!(context.beatmap().unwrap().version, "Hard");
        assert!(!context.select_beatmap("Insane"));
    }
}
