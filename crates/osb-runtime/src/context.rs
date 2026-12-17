use std::path::PathBuf;

use crate::animations::OsbEasing;
use crate::assets::Bitmap;
use crate::audio::AudioBuffer;
use crate::mapset::Beatmap;
use crate::math::Vec2;

/// A named mapset assigned to a timeline context: a group of `.osu` difficulties.
#[derive(Debug, Clone, Default)]
pub struct MapsetContext {
    pub name: String,
    pub beatmaps: Vec<Beatmap>,
}

/// A timeline's switchable mapset/difficulty context used by generator queries.
#[derive(Debug, Clone, Default)]
pub struct TimelineContext {
    pub name: String,
    pub index: Option<i64>,
    pub start_time: Option<f64>,
    pub end_time: Option<f64>,
    pub mapsets: Vec<MapsetContext>,
    pub active_mapset: Option<String>,
    pub active_difficulty: Option<String>,
}

impl TimelineContext {
    /// Assigns (or replaces) a named mapset and optionally activates it.
    pub fn assign_mapset(&mut self, mapset: MapsetContext, select: bool) -> &mut Self {
        let name = mapset.name.clone();
        match self
            .mapsets
            .iter_mut()
            .find(|existing| existing.name == name)
        {
            Some(existing) => *existing = mapset,
            None => self.mapsets.push(mapset),
        }
        if select || self.active_mapset.is_none() {
            self.active_mapset = Some(name);
            if let Some(mapset) = self.active_mapset_ref() {
                if !mapset
                    .beatmaps
                    .iter()
                    .any(|beatmap| Some(&beatmap.version) == self.active_difficulty.as_ref())
                {
                    self.active_difficulty = mapset.beatmaps.first().map(|b| b.version.clone());
                }
            }
        }
        self
    }

    /// Assigns (or replaces) a difficulty in a mapset (creating the mapset when
    /// absent) and optionally activates it.
    pub fn assign_beatmap(
        &mut self,
        mapset_name: Option<&str>,
        beatmap: Beatmap,
        select: bool,
    ) -> &mut Self {
        let target = mapset_name
            .map(str::to_string)
            .or_else(|| self.active_mapset.clone())
            .or_else(|| self.mapsets.first().map(|mapset| mapset.name.clone()))
            .unwrap_or_else(|| "mapset".to_string());
        let mapset = match self.mapsets.iter_mut().find(|m| m.name == target) {
            Some(mapset) => mapset,
            None => {
                self.mapsets.push(MapsetContext {
                    name: target.clone(),
                    beatmaps: Vec::new(),
                });
                self.mapsets.last_mut().expect("just pushed")
            }
        };
        let version = beatmap.version.clone();
        match mapset
            .beatmaps
            .iter_mut()
            .find(|existing| existing.version == version)
        {
            Some(existing) => *existing = beatmap,
            None => mapset.beatmaps.push(beatmap),
        }
        if select {
            self.active_mapset = Some(target);
            self.active_difficulty = Some(version);
        } else if self.active_difficulty.is_none() {
            self.active_difficulty = Some(version);
            self.active_mapset = Some(mapset_name.unwrap_or("mapset").to_string());
        }
        self
    }

    /// The active mapset (or the first assigned mapset when none was selected).
    pub fn active_mapset_ref(&self) -> Option<&MapsetContext> {
        self.active_mapset
            .as_ref()
            .and_then(|name| self.mapsets.iter().find(|mapset| &mapset.name == name))
            .or_else(|| self.mapsets.first())
    }

    /// Selects a mapset by name and resets the difficulty to its first map.
    pub fn select_mapset(&mut self, name: &str) -> bool {
        let Some(index) = self.mapsets.iter().position(|mapset| mapset.name == name) else {
            return false;
        };
        self.active_mapset = Some(name.to_string());
        let valid = self.active_difficulty.as_ref().is_some_and(|difficulty| {
            self.mapsets[index]
                .beatmaps
                .iter()
                .any(|beatmap| &beatmap.version == difficulty)
        });
        if !valid {
            self.active_difficulty = self.mapsets[index]
                .beatmaps
                .first()
                .map(|beatmap| beatmap.version.clone());
        }
        true
    }

    /// Selects an active difficulty by `.osu` version name.
    pub fn select_difficulty(&mut self, mapset: Option<&str>, difficulty: &str) -> bool {
        let target_mapset = mapset
            .map(str::to_string)
            .or_else(|| self.active_mapset.clone());
        let found = self.mapsets.iter().find(|entry| {
            target_mapset
                .as_deref()
                .is_none_or(|name| entry.name == name)
                && entry
                    .beatmaps
                    .iter()
                    .any(|beatmap| beatmap.version == difficulty)
        });
        let Some(mapset) = found else {
            return false;
        };
        self.active_mapset = Some(mapset.name.clone());
        self.active_difficulty = Some(difficulty.to_string());
        true
    }

    /// The active `.osu` beatmap selected by the timeline context.
    pub fn active_beatmap(&self) -> Option<&Beatmap> {
        let mapset = self.active_mapset_ref()?;
        if let Some(difficulty) = &self.active_difficulty {
            if let Some(beatmap) = mapset
                .beatmaps
                .iter()
                .find(|beatmap| &beatmap.version == difficulty)
            {
                return Some(beatmap);
            }
        }
        mapset.beatmaps.first()
    }

    /// Finds any assigned beatmap by difficulty name across mapsets.
    pub fn beatmap_named(&self, name: &str) -> Option<&Beatmap> {
        self.active_mapset_ref()
            .and_then(|mapset| {
                mapset
                    .beatmaps
                    .iter()
                    .find(|beatmap| beatmap.version == name)
            })
            .or_else(|| {
                self.mapsets.iter().find_map(|mapset| {
                    mapset
                        .beatmaps
                        .iter()
                        .find(|beatmap| beatmap.version == name)
                })
            })
    }

    /// The total number of assigned difficulties across all mapsets.
    pub fn difficulty_count(&self) -> usize {
        self.mapsets
            .iter()
            .map(|mapset| mapset.beatmaps.len())
            .sum()
    }
}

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
    project_root: Option<PathBuf>,
    storyboard_folder: String,
    script_name: String,
    base_name: String,
    multithreaded: bool,
    dependencies: Vec<String>,
    log: String,
    rng: Rng,
    seed_value: u64,
    timeline_context: Option<TimelineContext>,
}

impl Context {
    pub fn new(width: f32, height: f32) -> Self {
        let seed_value = 0x9E37_79B9_7F4A_7C15;
        Context {
            resolution: Vec2::new(width as f64, height as f64),
            beatmaps: Vec::new(),
            beatmap_index: None,
            audio: None,
            asset_root: None,
            project_root: None,
            storyboard_folder: "sb".to_string(),
            script_name: String::new(),
            base_name: String::new(),
            multithreaded: false,
            dependencies: Vec::new(),
            log: String::new(),
            rng: Rng::new(seed_value),
            seed_value,
            timeline_context: None,
        }
    }

    /// Sets the active timeline context used for generator beatmap queries.
    pub fn set_timeline_context(&mut self, context: TimelineContext) {
        self.timeline_context = Some(context);
    }

    /// Clears the active timeline context.
    pub fn clear_timeline_context(&mut self) {
        self.timeline_context = None;
    }

    /// The active timeline context, if any.
    pub fn timeline_context(&self) -> Option<&TimelineContext> {
        self.timeline_context.as_ref()
    }

    /// Mutable access to the active timeline context.
    pub fn timeline_context_mut(&mut self) -> Option<&mut TimelineContext> {
        self.timeline_context.as_mut()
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

    /// All beatmaps loaded directly into the context (ignoring timeline mapsets).
    pub fn loaded_beatmaps(&self) -> &[Beatmap] {
        &self.beatmaps
    }

    pub fn set_audio(&mut self, audio: AudioBuffer) {
        self.audio = Some(audio);
    }

    /// Sets the directory that relative mapset asset paths resolve against.
    pub fn set_asset_root(&mut self, root: impl Into<PathBuf>) {
        self.asset_root = Some(root.into());
    }

    /// Sets the project root directory.
    pub fn set_project_root(&mut self, root: impl Into<PathBuf>) {
        self.project_root = Some(root.into());
    }

    /// Sets the storyboard folder name (default `sb`).
    pub fn set_storyboard_folder(&mut self, folder: impl Into<String>) {
        self.storyboard_folder = folder.into();
    }

    /// Sets the storyboard resolution in pixels.
    pub fn set_resolution(&mut self, width: f32, height: f32) {
        self.resolution = Vec2::new(width as f64, height as f64);
    }

    /// Sets the script display name and base identifier.
    pub fn set_script_info(&mut self, name: impl Into<String>, base_name: impl Into<String>) {
        self.script_name = name.into();
        self.base_name = base_name.into();
    }

    /// Sets the multithreaded flag.
    pub fn set_multithreaded(&mut self, value: bool) {
        self.multithreaded = value;
    }

    pub fn is_multithreaded(&self) -> bool {
        self.multithreaded
    }

    pub fn script_name(&self) -> &str {
        &self.script_name
    }

    pub fn base_name(&self) -> &str {
        &self.base_name
    }

    pub fn storyboard_folder(&self) -> &str {
        &self.storyboard_folder
    }

    pub fn project_path(&self) -> String {
        self.project_root
            .as_ref()
            .map(|path| path.to_string_lossy().into_owned())
            .unwrap_or_default()
    }

    pub fn mapset_path(&self) -> String {
        self.asset_root
            .as_ref()
            .map(|path| path.to_string_lossy().into_owned())
            .unwrap_or_default()
    }

    /// Registers a dependency path for watcher-style invalidation queries.
    pub fn add_dependency(&mut self, path: impl Into<String>) {
        let path = path.into();
        if !path.is_empty() && !self.dependencies.contains(&path) {
            self.dependencies.push(path);
        }
    }

    /// Whether `path` has been registered as a dependency.
    pub fn is_watched(&self, path: &str) -> bool {
        self.dependencies.iter().any(|entry| entry == path)
    }

    pub fn dependencies(&self) -> &[String] {
        &self.dependencies
    }

    /// Appends a line to the generator log.
    pub fn append_log(&mut self, message: impl AsRef<str>) {
        self.log.push_str(message.as_ref());
        self.log.push('\n');
    }

    /// Replaces the generator log with a single line.
    pub fn set_log(&mut self, message: impl AsRef<str>) {
        self.log.clear();
        self.log.push_str(message.as_ref());
        self.log.push('\n');
    }

    pub fn log(&self) -> &str {
        &self.log
    }

    pub fn beatmap(&self) -> Option<&Beatmap> {
        if let Some(beatmap) = self
            .timeline_context
            .as_ref()
            .and_then(|context| context.active_beatmap())
        {
            return Some(beatmap);
        }
        self.beatmap_index
            .and_then(|index| self.beatmaps.get(index))
    }

    /// All beatmaps loaded into the active timeline mapset when a timeline
    /// context is active, otherwise all beatmaps loaded into the context.
    pub fn beatmaps(&self) -> &[Beatmap] {
        if let Some(context) = &self.timeline_context {
            if let Some(mapset) = context.active_mapset_ref() {
                if !mapset.beatmaps.is_empty() {
                    return &mapset.beatmaps;
                }
            }
        }
        &self.beatmaps
    }

    /// Finds a loaded beatmap by difficulty name (`version`), preferring the
    /// active timeline context.
    pub fn beatmap_named(&self, name: &str) -> Option<&Beatmap> {
        if let Some(beatmap) = self
            .timeline_context
            .as_ref()
            .and_then(|context| context.beatmap_named(name))
        {
            return Some(beatmap);
        }
        self.beatmaps.iter().find(|beatmap| beatmap.version == name)
    }

    /// Selects a loaded beatmap by its difficulty name, preferring the active
    /// timeline context.
    pub fn select_beatmap(&mut self, name: &str) -> bool {
        if let Some(context) = &mut self.timeline_context {
            if context.select_difficulty(None, name) {
                return true;
            }
        }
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

    fn resolve_asset(&self, path: &str) -> PathBuf {
        match &self.asset_root {
            Some(root) => root.join(path),
            None => PathBuf::from(path),
        }
    }

    fn resolve_project(&self, path: &str) -> PathBuf {
        match &self.project_root {
            Some(root) => root.join(path),
            None => PathBuf::from(path),
        }
    }

    fn load_audio(&self, path: Option<&str>) -> Option<AudioBuffer> {
        if let Some(path) = path.filter(|path| !path.is_empty()) {
            let resolved = self.resolve_asset(path);
            return AudioBuffer::from_wav_file(resolved).ok();
        }
        self.audio.clone()
    }

    /// FFT magnitudes at `time`; the optional path is
    /// accepted for signature compatibility and ignored for the single buffer.
    /// `magnitudes` is `f64` so generated code can pass a configurable directly.
    pub fn get_fft(
        &self,
        time_ms: f64,
        magnitudes: f64,
        path: Option<&str>,
        easing: OsbEasing,
        cutoff: f64,
    ) -> Vec<f64> {
        let count = magnitudes.max(0.0) as usize;
        self.load_audio(path)
            .map(|audio| audio.get_fft(time_ms, count, easing, cutoff))
            .unwrap_or_else(|| vec![0.0; count])
    }

    /// Advanced FFT sampling with source-compatible options.
    #[allow(clippy::too_many_arguments)]
    pub fn get_fft_advanced(
        &self,
        time_ms: f64,
        magnitudes: f64,
        path: Option<&str>,
        easing: OsbEasing,
        frequency_cutoff_hz: f64,
        split_channels: bool,
        stretch: f64,
        floating_point_values: usize,
        length_multiplier: usize,
    ) -> Vec<f64> {
        let count = magnitudes.max(0.0) as usize;
        let result_len = count * length_multiplier.max(1);
        self.load_audio(path)
            .map(|audio| {
                audio.get_fft_advanced(
                    time_ms,
                    count,
                    easing,
                    frequency_cutoff_hz,
                    split_channels,
                    stretch,
                    floating_point_values,
                    length_multiplier,
                )
            })
            .unwrap_or_else(|| vec![0.0; result_len])
    }

    /// The FFT frequency: `custom_frequency` when positive, otherwise the
    /// sample rate of the loaded audio (or the WAV at `path`).
    pub fn fft_frequency(&self, path: Option<&str>, custom_frequency: f64) -> f64 {
        if custom_frequency > 0.0 {
            return custom_frequency;
        }
        self.load_audio(path)
            .map(|audio| audio.frequency())
            .unwrap_or(44_100.0)
    }

    pub fn audio_sample_rate(&self) -> f64 {
        self.audio
            .as_ref()
            .map(AudioBuffer::frequency)
            .unwrap_or(0.0)
    }

    /// The mapset image dimensions. Returns a
    /// zero-sized bitmap when the file cannot be read, matching "no asset".
    pub fn get_mapset_bitmap<P: AsRef<str>>(&self, path: P) -> Bitmap {
        Bitmap::from_file(self.resolve_asset(path.as_ref())).unwrap_or_default()
    }

    /// The project image dimensions.
    pub fn get_project_bitmap<P: AsRef<str>>(&self, path: P) -> Bitmap {
        Bitmap::from_file(self.resolve_project(path.as_ref())).unwrap_or_default()
    }

    /// The image dimensions for an arbitrary path.
    pub fn get_bitmap<P: AsRef<str>>(&self, path: P) -> Bitmap {
        Bitmap::from_file(path.as_ref()).unwrap_or_default()
    }

    /// Reads a text asset, resolving relative paths against the asset root
    /// (used by the `.osb` importer's `OpenProjectFile` equivalent).
    pub fn read_text(&self, path: &str) -> Option<String> {
        osb_core::io::read_string(self.resolve_asset(path)).ok()
    }

    /// Reads a project text file.
    pub fn read_project_file(&self, path: &str) -> Option<String> {
        osb_core::io::read_string(self.resolve_project(path)).ok()
    }

    /// Reads a mapset text file.
    pub fn read_mapset_file(&self, path: &str) -> Option<String> {
        self.read_text(path)
    }

    pub fn seed(&mut self, seed: u64) {
        self.seed_value = seed;
        self.rng = Rng::new(seed);
    }

    pub fn current_seed(&self) -> u64 {
        self.seed_value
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
