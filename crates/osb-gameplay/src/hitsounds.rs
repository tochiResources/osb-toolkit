//! Builds a beatmap's hitsound timeline (hit normal/whistle/finish/clap,
//! slider ticks/slides/repeats/tails and spinner sounds) from its control
//! points and hit objects, resolving sample files from the mapset or skin.

use std::collections::HashMap;
use std::io::Read;
use std::path::{Path, PathBuf};

use osb_runtime::mapset::{Beatmap, HitObject, HitObjectKind, HitSample, SampleSet};

use crate::skin::Skin;
use crate::types::hitsounds::{HitsoundEvent, HitsoundMix, HitsoundOptions, HitsoundSample};

const AUDIO_EXTENSIONS: [&str; 5] = ["wav", "mp3", "ogg", "flac", "m4a"];

/// Resolves the beatmap's hitsounds into a sample bank and event timeline.
pub fn collect_hitsounds(
    beatmap: &Beatmap,
    skin: &Skin,
    options: &HitsoundOptions,
) -> Result<HitsoundMix, String> {
    let mapset = match options
        .mapset_path
        .as_deref()
        .map(str::trim)
        .filter(|path| !path.is_empty())
    {
        Some(path) if !options.use_skin_hitsounds => Some(MapsetFiles::load(path)?),
        _ => None,
    };
    let mut builder = Builder {
        beatmap,
        skin,
        mapset: mapset.as_ref(),
        use_skin_hitsounds: options.use_skin_hitsounds,
        offset: options.audio_offset,
        mix: HitsoundMix::default(),
        indices: HashMap::new(),
    };
    for object in &beatmap.hit_objects {
        builder.add_object(object);
    }
    builder.mix.events.sort_by(|a, b| a.time.total_cmp(&b.time));
    Ok(builder.mix)
}

struct Builder<'a> {
    beatmap: &'a Beatmap,
    skin: &'a Skin,
    mapset: Option<&'a MapsetFiles>,
    use_skin_hitsounds: bool,
    offset: f64,
    mix: HitsoundMix,
    indices: HashMap<String, usize>,
}

#[derive(Debug, Clone)]
struct SampleSpec {
    name: String,
    bank: &'static str,
    suffix: Option<String>,
    volume: f64,
    filename: Option<String>,
    mapset_allowed: bool,
    /// Whether the sample is the automatically layered normal sample (`IsLayered`).
    layered: bool,
}

impl Builder<'_> {
    fn sample_specs(&self, sample: &HitSample) -> Vec<SampleSpec> {
        let bank = bank_name(sample.sample_set);
        let additions_bank = bank_name(sample.additions_sample_set);
        let suffix = suffix(sample.custom_sample_set);
        let volume = (sample.volume / 100.0).clamp(0.0, 1.0);
        let mut specs = Vec::new();
        let layered = sample.additions != 0 && (sample.additions & 1) == 0;
        let filename = sample.sample_path.trim();
        if !filename.is_empty() {
            specs.push(SampleSpec {
                name: String::new(),
                bank,
                suffix: suffix.clone(),
                volume,
                filename: Some(filename.to_string()),
                mapset_allowed: true,
                layered: false,
            });
        } else {
            specs.push(SampleSpec {
                name: "hitnormal".to_string(),
                bank,
                suffix: suffix.clone(),
                volume,
                filename: None,
                mapset_allowed: sample.custom_sample_set >= 1,
                layered,
            });
        }
        for (flag, name) in [(4, "hitfinish"), (2, "hitwhistle"), (8, "hitclap")] {
            if sample.additions & flag != 0 {
                specs.push(SampleSpec {
                    name: name.to_string(),
                    bank: additions_bank,
                    suffix: suffix.clone(),
                    volume,
                    filename: None,
                    mapset_allowed: sample.custom_sample_set >= 1,
                    layered: false,
                });
            }
        }
        specs
    }

    fn object_sample(&self, object: &HitObject) -> HitSample {
        HitSample {
            additions: object.additions,
            sample_set: object.sample_set,
            additions_sample_set: object.additions_sample_set,
            custom_sample_set: object.custom_sample_set,
            volume: object.volume,
            sample_path: object.sample_path.clone(),
        }
    }

    fn node_sample(&self, object: &HitObject, index: usize) -> HitSample {
        object
            .node_samples
            .get(index)
            .cloned()
            .unwrap_or_else(|| self.object_sample(object))
    }

    fn add_object(&mut self, object: &HitObject) {
        let start = object.start_time - self.offset;
        let end = object.end_time - self.offset;
        match &object.kind {
            HitObjectKind::Slider(_) => self.add_slider(object, start, end),
            HitObjectKind::Spinner => self.add_spinner(object, start, end),
            _ => {
                let sample = self.object_sample(object);
                for spec in self.sample_specs(&sample) {
                    self.emit(start, &spec, None);
                }
            }
        }
    }

    fn add_slider(&mut self, object: &HitObject, start: f64, end: f64) {
        let duration = (end - start).max(0.0);
        let spans = object.repeats.max(1);
        let span_duration = duration / spans as f64;
        let default_sample = self.object_sample(object);
        let default_specs = self.sample_specs(&default_sample);

        let head_sample = self.node_sample(object, 0);
        for spec in self.sample_specs(&head_sample) {
            self.emit(start, &spec, None);
        }

        if duration > 0.0 {
            let tick_source = default_specs
                .iter()
                .find(|spec| spec.name == "hitnormal")
                .or_else(|| default_specs.first());
            if let Some(source) = tick_source {
                let tick = rename(source, "slidertick");
                for event in self.beatmap.slider_ticks(object) {
                    self.emit(event.time - self.offset, &tick, None);
                }
            }
            for source in &default_specs {
                if source.name == "hitnormal" {
                    let slide = rename(source, "sliderslide");
                    self.emit(start, &slide, Some(duration));
                }
            }
            for source in &default_specs {
                if source.name == "hitwhistle" {
                    let whistle = rename(source, "sliderwhistle");
                    self.emit(start, &whistle, Some(duration));
                }
            }
            for repeat in 1..spans {
                let time = start + repeat as f64 * span_duration;
                let sample = self.node_sample(object, repeat as usize);
                for spec in self.sample_specs(&sample) {
                    self.emit(time, &spec, None);
                }
            }
        }

        let tail_sample = self.node_sample(object, spans as usize);
        for spec in self.sample_specs(&tail_sample) {
            self.emit(end, &spec, None);
        }
    }

    fn add_spinner(&mut self, object: &HitObject, start: f64, end: f64) {
        let duration = (end - start).max(0.0);
        let default_sample = self.object_sample(object);
        let default_specs = self.sample_specs(&default_sample);
        for spec in &default_specs {
            self.emit(start, spec, None);
        }
        if duration > 0.0 {
            if let Some(reference) = default_specs.first() {
                let spin = rename(reference, "spinnerspin");
                self.emit(start, &spin, Some(duration));
            }
            let min_rps =
                0.6 * Beatmap::difficulty_range(self.beatmap.overall_difficulty, 3.0, 5.0, 7.5);
            let seconds = duration / 1000.0;
            let spins_required = (seconds * min_rps).max(0.0).floor() as usize;
            let maximum_bonus = ((8.0 - min_rps).max(0.0) * seconds).floor() as usize;
            let total = spins_required + maximum_bonus;
            if total > 0 {
                let bonus = default_specs
                    .iter()
                    .find(|spec| spec.name == "hitnormal")
                    .map(|spec| rename(spec, "spinnerbonus"))
                    .unwrap_or_else(|| SampleSpec {
                        name: "spinnerbonus".to_string(),
                        bank: "normal",
                        suffix: None,
                        volume: 1.0,
                        filename: None,
                        mapset_allowed: false,
                        layered: false,
                    });
                for index in spins_required..total {
                    let time = start + (index as f64 + 1.0) / total as f64 * duration;
                    self.emit(time, &bonus, None);
                }
            }
        }
    }

    fn emit(&mut self, time: f64, spec: &SampleSpec, duration: Option<f64>) {
        if spec.volume <= 0.0 {
            return;
        }
        if spec.layered && !self.skin.config().layered_hit_sounds() {
            return;
        }
        let Some((key, sample)) = self.resolve(spec) else {
            return;
        };
        let sample_index = match self.indices.get(&key) {
            Some(index) => *index,
            None => {
                let index = self.mix.samples.len();
                self.mix.samples.push(sample);
                self.indices.insert(key, index);
                index
            }
        };
        self.mix.events.push(HitsoundEvent {
            time,
            sample: sample_index,
            volume: spec.volume,
            duration,
        });
    }

    fn resolve(&self, spec: &SampleSpec) -> Option<(String, HitsoundSample)> {
        if !self.use_skin_hitsounds && spec.mapset_allowed {
            if let Some(mapset) = self.mapset {
                let lookup = lookup_names(spec, true);
                if let Some((key, bytes)) = mapset.read_audio(&lookup) {
                    let name = format!("mapset:{key}");
                    let extension = extension_of(&key);
                    return Some((
                        name.clone(),
                        HitsoundSample {
                            name,
                            extension,
                            bytes,
                        },
                    ));
                }
            }
        }
        let lookup = lookup_names(spec, false);
        if let Some((key, bytes)) = self.skin.sample(&lookup) {
            let name = format!("skin:{key}");
            let extension = extension_of(&key);
            return Some((
                name.clone(),
                HitsoundSample {
                    name,
                    extension,
                    bytes,
                },
            ));
        }
        None
    }
}

fn lookup_names(spec: &SampleSpec, for_mapset: bool) -> Vec<String> {
    if let Some(filename) = &spec.filename {
        let mut names = vec![filename.clone()];
        if let Some((stem, _)) = filename.rsplit_once('.') {
            names.push(stem.to_string());
        }
        return names;
    }
    let mut names = Vec::new();
    if for_mapset {
        if let Some(suffix) = &spec.suffix {
            names.push(format!("{}-{}{}", spec.bank, spec.name, suffix));
        }
    }
    names.push(format!("{}-{}", spec.bank, spec.name));
    names.push(spec.name.clone());
    names
}

fn rename(spec: &SampleSpec, name: &str) -> SampleSpec {
    let mut renamed = spec.clone();
    if renamed.filename.is_none() {
        renamed.name = name.to_string();
    }
    renamed
}

fn bank_name(set: SampleSet) -> &'static str {
    match set {
        SampleSet::Soft => "soft",
        SampleSet::Drum => "drum",
        SampleSet::Normal | SampleSet::None => "normal",
    }
}

fn suffix(custom: i32) -> Option<String> {
    (custom >= 2).then(|| custom.to_string())
}

fn extension_of(key: &str) -> String {
    Path::new(key)
        .extension()
        .map(|extension| extension.to_string_lossy().to_ascii_lowercase())
        .unwrap_or_default()
}

enum MapsetSource {
    Folder(PathBuf),
    Archive(Vec<u8>),
}

struct MapsetFiles {
    source: MapsetSource,
    names: HashMap<String, String>,
}

impl MapsetFiles {
    fn load(path: &str) -> Result<Self, String> {
        let path = Path::new(path);
        let folder = if osb_core::io::is_file(path)
            && path
                .extension()
                .is_some_and(|extension| extension.eq_ignore_ascii_case("osu"))
        {
            path.parent().unwrap_or(path).to_path_buf()
        } else {
            path.to_path_buf()
        };
        if osb_core::io::is_file(&folder)
            && folder
                .extension()
                .is_some_and(|extension| extension.eq_ignore_ascii_case("osz"))
        {
            let bytes = osb_core::io::read(&folder).map_err(|error| error.to_string())?;
            let mut archive = zip::ZipArchive::new(std::io::Cursor::new(bytes.clone()))
                .map_err(|error| format!("invalid mapset archive {}: {error}", folder.display()))?;
            let mut names = HashMap::new();
            for index in 0..archive.len() {
                let entry = archive.by_index(index).map_err(|error| error.to_string())?;
                if entry.is_dir() {
                    continue;
                }
                let Some(name) = entry.enclosed_name() else {
                    continue;
                };
                let actual = name.to_string_lossy().replace('\\', "/");
                let key = actual.to_ascii_lowercase();
                if is_audio_key(&key) {
                    names.insert(key, actual);
                }
            }
            return Ok(MapsetFiles {
                source: MapsetSource::Archive(bytes),
                names,
            });
        }
        if !osb_core::io::is_dir(&folder) {
            return Err(format!("mapset not found: {}", folder.display()));
        }
        let mut names = HashMap::new();
        index_mapset(&folder, &mut names)?;
        Ok(MapsetFiles {
            source: MapsetSource::Folder(folder),
            names,
        })
    }

    fn read_audio(&self, lookup_names: &[String]) -> Option<(String, Vec<u8>)> {
        let read_suffix = |suffix: &str| -> Option<(String, Vec<u8>)> {
            if let Some(bytes) = self.read_key(suffix) {
                return Some((suffix.to_string(), bytes));
            }
            let marker = format!("/{suffix}");
            let key = self
                .names
                .keys()
                .find(|key| key.ends_with(&marker))?
                .clone();
            self.read_key(&key).map(|bytes| (key, bytes))
        };
        for name in lookup_names {
            let normalized = name.replace('\\', "/").to_ascii_lowercase();
            let basename = normalized.rsplit('/').next().unwrap_or(&normalized);
            for candidate in [normalized.as_str(), basename] {
                if candidate.contains('.') {
                    if let Some(found) = read_suffix(candidate) {
                        return Some(found);
                    }
                }
                for extension in AUDIO_EXTENSIONS {
                    let key = format!("{candidate}.{extension}");
                    if let Some(found) = read_suffix(&key) {
                        return Some(found);
                    }
                }
            }
        }
        None
    }

    fn read_key(&self, key: &str) -> Option<Vec<u8>> {
        let actual = self.names.get(key)?;
        match &self.source {
            MapsetSource::Folder(root) => osb_core::io::read(root.join(actual)).ok(),
            MapsetSource::Archive(bytes) => {
                let mut archive =
                    zip::ZipArchive::new(std::io::Cursor::new(bytes.as_slice())).ok()?;
                let mut entry = archive.by_name(actual).ok()?;
                let mut contents = Vec::new();
                entry.read_to_end(&mut contents).ok()?;
                Some(contents)
            }
        }
    }
}

fn index_mapset(root: &Path, names: &mut HashMap<String, String>) -> Result<(), String> {
    let entries = osb_core::io::read_dir(root).map_err(|error| error.to_string())?;
    for entry in entries {
        if entry.is_file {
            let key = entry.name.to_ascii_lowercase();
            if is_audio_key(&key) {
                names.insert(key, entry.name);
            }
        } else if entry.is_dir {
            // Mapset samples live in the root; only look one level deep for
            // `Gameplay/` style folders to avoid walking unrelated content.
            if let Ok(children) = osb_core::io::read_dir(&entry.path) {
                for child in children {
                    if child.is_file {
                        let relative = format!("{}/{}", entry.name, child.name);
                        let key = relative.to_ascii_lowercase();
                        if is_audio_key(&key) {
                            names.insert(key, relative);
                        }
                    }
                }
            }
        }
    }
    Ok(())
}

fn is_audio_key(key: &str) -> bool {
    key.rsplit_once('.')
        .map(|(_, extension)| AUDIO_EXTENSIONS.contains(&extension))
        .unwrap_or(false)
}
