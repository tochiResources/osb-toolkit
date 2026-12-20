//! Builds a beatmap's hitsound timeline (hit normal/whistle/finish/clap,
//! slider ticks/slides/repeats/tails and spinner sounds) from its control
//! points and hit objects, resolving sample files from the mapset or skin.

use std::collections::HashMap;
use std::io::Read;
use std::path::{Path, PathBuf};

use osb_runtime::mapset::{Beatmap, HitObject, HitObjectKind, SampleSet};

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
    bank: String,
    suffix: Option<String>,
    volume: f64,
    filename: Option<String>,
}

impl Builder<'_> {
    fn add_object(&mut self, object: &HitObject) {
        let start = object.start_time + self.offset;
        let end = object.end_time + self.offset;
        let samples = self.object_samples(object);
        match &object.kind {
            HitObjectKind::Slider(_) => self.add_slider(object, start, end, &samples),
            HitObjectKind::Spinner => self.add_spinner(start, end, &samples),
            _ => {
                for spec in &samples {
                    self.emit(start, spec, None);
                }
            }
        }
    }

    fn object_samples(&self, object: &HitObject) -> Vec<SampleSpec> {
        let bank = bank_name(object.sample_set);
        let additions_bank = bank_name(object.additions_sample_set);
        let suffix = suffix(object.custom_sample_set);
        let volume = (object.volume / 100.0).clamp(0.0, 1.0);
        let mut specs = Vec::new();
        if object.sample_path.trim().is_empty() {
            specs.push(SampleSpec {
                name: "hitnormal".to_string(),
                bank: bank.to_string(),
                suffix: suffix.clone(),
                volume,
                filename: None,
            });
        } else {
            specs.push(SampleSpec {
                name: String::new(),
                bank: bank.to_string(),
                suffix: suffix.clone(),
                volume,
                filename: Some(object.sample_path.trim().to_string()),
            });
        }
        for (flag, name) in [(4, "hitfinish"), (2, "hitwhistle"), (8, "hitclap")] {
            if object.additions & flag != 0 {
                specs.push(SampleSpec {
                    name: name.to_string(),
                    bank: additions_bank.to_string(),
                    suffix: suffix.clone(),
                    volume,
                    filename: None,
                });
            }
        }
        specs
    }

    fn add_slider(&mut self, object: &HitObject, start: f64, end: f64, samples: &[SampleSpec]) {
        let duration = (end - start).max(0.0);
        let repeats = object.repeats.max(1);
        let span = duration / repeats as f64;
        for spec in samples {
            self.emit(start, spec, None);
        }
        if duration > 0.0 {
            // Slider ticks use the `slidertick` sample of the first normal sample.
            let beat_length = self
                .beatmap
                .timing_point_at(object.start_time)
                .map(|point| point.beat_duration)
                .unwrap_or(500.0);
            let interval = beat_length / self.beatmap.slider_tick_rate.max(1e-6);
            if let Some(normal) = samples.first() {
                let tick = rename(normal, "slidertick");
                let slide = rename(normal, "sliderslide");
                self.emit(start, &slide, Some(duration));
                if interval > 0.0 {
                    for span_index in 0..repeats {
                        let span_start = start + span_index as f64 * span;
                        let mut tick_index = 1usize;
                        while tick_index < 512 {
                            let time = span_start + tick_index as f64 * interval;
                            if time >= span_start + span - 1.0 {
                                break;
                            }
                            self.emit(time, &tick, None);
                            tick_index += 1;
                        }
                    }
                }
                if let Some(whistle) = samples.iter().find(|spec| spec.name == "hitwhistle") {
                    let slider_whistle = rename(whistle, "sliderwhistle");
                    self.emit(start, &slider_whistle, Some(duration));
                }
            }
            for repeat in 1..repeats {
                let time = start + repeat as f64 * span;
                for spec in samples {
                    self.emit(time, spec, None);
                }
            }
        }
        for spec in samples {
            self.emit(end, spec, None);
        }
    }

    fn add_spinner(&mut self, start: f64, end: f64, samples: &[SampleSpec]) {
        let duration = (end - start).max(0.0);
        for spec in samples {
            self.emit(start, spec, None);
        }
        if let Some(normal) = samples.first() {
            if duration > 0.0 {
                let spin = rename(normal, "spinnerspin");
                self.emit(start, &spin, Some(duration));
            }
        }
    }

    fn emit(&mut self, time: f64, spec: &SampleSpec, duration: Option<f64>) {
        if spec.volume <= 0.0 {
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
        let lookup = lookup_names(spec);
        if let Some(mapset) = self.mapset.filter(|_| !self.use_skin_hitsounds) {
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

fn lookup_names(spec: &SampleSpec) -> Vec<String> {
    if let Some(filename) = &spec.filename {
        let mut names = vec![filename.clone()];
        if let Some((stem, _)) = filename.rsplit_once('.') {
            names.push(stem.to_string());
        }
        return names;
    }
    let mut names = Vec::new();
    if let Some(suffix) = &spec.suffix {
        names.push(format!("{}-{}{}", spec.bank, spec.name, suffix));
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
        for name in lookup_names {
            let normalized = name.replace('\\', "/").to_ascii_lowercase();
            let basename = normalized.rsplit('/').next().unwrap_or(&normalized);
            for candidate in [normalized.as_str(), basename] {
                if candidate.contains('.') {
                    if let Some(bytes) = self.read_key(candidate) {
                        return Some((candidate.to_string(), bytes));
                    }
                }
                for extension in AUDIO_EXTENSIONS {
                    let key = format!("{candidate}.{extension}");
                    if let Some(bytes) = self.read_key(&key) {
                        return Some((key, bytes));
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
