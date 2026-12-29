#[allow(unused_imports)]
use super::*;

/// A loaded font face.
pub struct LoadedFont {
    pub(super) face: Option<FontVec>,
    pub(super) name: String,
}

impl LoadedFont {
    pub(super) fn vertical_metrics(&self, size: f64) -> (f64, f64, f64) {
        match &self.face {
            Some(face) => {
                let scaled = face.as_scaled(PxScale::from(size as f32));
                (
                    scaled.ascent() as f64,
                    scaled.descent() as f64,
                    scaled.line_gap() as f64,
                )
            }
            None => (size, 0.0, 0.0),
        }
    }

    pub(super) fn advance(&self, size: f64, character: char) -> f64 {
        match &self.face {
            Some(face) => {
                let scaled = face.as_scaled(PxScale::from(size as f32));
                scaled.h_advance(face.glyph_id(character)) as f64
            }
            None => size,
        }
    }

    pub(super) fn kern(&self, size: f64, previous: char, character: char) -> f64 {
        match &self.face {
            Some(face) => {
                let scaled = face.as_scaled(PxScale::from(size as f32));
                scaled.kern(face.glyph_id(previous), face.glyph_id(character)) as f64
            }
            None => 0.0,
        }
    }
}

/// Fonts loaded so far, keyed by source (path or family), face index and the
/// file's modification time (paths only), so repeated text measurement and
/// rendering skip the font lookup, file read and parse.
type FontCache = Mutex<HashMap<(String, u32, u64), Arc<LoadedFont>>>;

/// At most this many faces stay cached; the cache is cleared when it fills.
const FONT_CACHE_CAPACITY: usize = 32;

fn font_cache() -> &'static FontCache {
    static CACHE: OnceLock<FontCache> = OnceLock::new();
    CACHE.get_or_init(|| Mutex::new(HashMap::new()))
}

/// Loads the font a style asks for, reusing an already loaded face.
///
/// A font given by path is reloaded when its modification time changes;
/// installed families are resolved once per process.
pub fn load_font(font: &TextFont) -> Result<Arc<LoadedFont>, String> {
    let key = match (&font.path, &font.family) {
        (Some(path), _) => (
            format!("path:{path}"),
            font.index.unwrap_or(0),
            osb_core::io::modified_ms(path)
                .map(f64::to_bits)
                .unwrap_or(0),
        ),
        (None, Some(family)) => (format!("family:{}", normalize(family)), 0, 0),
        (None, None) => ("builtin".to_string(), 0, 0),
    };
    if let Some(cached) = font_cache()
        .lock()
        .ok()
        .and_then(|cache| cache.get(&key).cloned())
    {
        return Ok(cached);
    }
    let loaded = Arc::new(load_font_uncached(font)?);
    if let Ok(mut cache) = font_cache().lock() {
        if cache.len() >= FONT_CACHE_CAPACITY {
            cache.clear();
        }
        cache.insert(key, Arc::clone(&loaded));
    }
    Ok(loaded)
}

fn load_font_uncached(font: &TextFont) -> Result<LoadedFont, String> {
    if let Some(path) = &font.path {
        let data = osb_core::io::read(path)
            .map_err(|error| format!("cannot read font {path}: {error}"))?;
        let face = FontVec::try_from_vec_and_index(data, font.index.unwrap_or(0))
            .map_err(|error| format!("invalid font {path}: {error}"))?;
        return Ok(LoadedFont {
            face: Some(face),
            name: path.clone(),
        });
    }
    if let Some(family) = &font.family {
        let (path, index) = find_system_font(family)
            .ok_or_else(|| format!("no installed font matches `{family}`"))?;
        let data = std::fs::read(&path).map_err(|error| error.to_string())?;
        let face = FontVec::try_from_vec_and_index(data, index)
            .map_err(|error| format!("invalid font {}: {error}", path.display()))?;
        return Ok(LoadedFont {
            face: Some(face),
            name: family.clone(),
        });
    }
    Ok(LoadedFont {
        face: None,
        name: "builtin".to_string(),
    })
}

pub(super) fn normalize(name: &str) -> String {
    name.chars()
        .filter(|character| character.is_alphanumeric())
        .flat_map(char::to_lowercase)
        .collect()
}

pub(super) fn font_directories() -> Vec<PathBuf> {
    let mut directories = Vec::new();
    let env = |key: &str| std::env::var_os(key).map(PathBuf::from);
    if cfg!(windows) {
        directories.push(
            env("WINDIR")
                .unwrap_or_else(|| PathBuf::from("C:\\Windows"))
                .join("Fonts"),
        );
        if let Some(local) = env("LOCALAPPDATA") {
            directories.push(local.join("Microsoft").join("Windows").join("Fonts"));
        }
    } else if cfg!(target_os = "macos") {
        directories.push(PathBuf::from("/System/Library/Fonts"));
        directories.push(PathBuf::from("/Library/Fonts"));
        if let Some(home) = env("HOME") {
            directories.push(home.join("Library").join("Fonts"));
        }
    } else {
        directories.push(PathBuf::from("/usr/share/fonts"));
        directories.push(PathBuf::from("/usr/local/share/fonts"));
        if let Some(home) = env("HOME") {
            directories.push(home.join(".local").join("share").join("fonts"));
            directories.push(home.join(".fonts"));
        }
    }
    directories
}

/// The font files below one of the operating system's font folders. These are
/// the machine's installed fonts, so this reads the native disk directly
/// rather than the active `osb_core::io` file system; a font given by path
/// goes through `osb_core::io` (see [`load_font`]).
pub(super) fn font_files(directory: &Path, out: &mut Vec<PathBuf>) {
    let Ok(entries) = std::fs::read_dir(directory) else {
        return;
    };
    for entry in entries.flatten() {
        let path = entry.path();
        if path.is_dir() {
            font_files(&path, out);
        } else if path
            .extension()
            .and_then(|extension| extension.to_str())
            .is_some_and(|extension| {
                matches!(
                    extension.to_ascii_lowercase().as_str(),
                    "ttf" | "otf" | "ttc"
                )
            })
        {
            out.push(path);
        }
    }
}

/// Installed faces (file and face index) by normalized name, built on first use.
pub(super) type FontIndex = Mutex<Option<HashMap<String, (PathBuf, u32)>>>;

/// Every installed face by normalized full name and by normalized family (regular faces).
pub(super) fn system_font_index() -> &'static FontIndex {
    static INDEX: OnceLock<FontIndex> = OnceLock::new();
    INDEX.get_or_init(|| Mutex::new(None))
}

pub(super) fn build_font_index() -> HashMap<String, (PathBuf, u32)> {
    let mut files = Vec::new();
    for directory in font_directories() {
        font_files(&directory, &mut files);
    }
    let mut full_names = HashMap::new();
    let mut families = HashMap::new();
    for path in files {
        let Ok(data) = std::fs::read(&path) else {
            continue;
        };
        let count = ttf_parser::fonts_in_collection(&data).unwrap_or(1);
        for index in 0..count {
            let Ok(face) = ttf_parser::Face::parse(&data, index) else {
                continue;
            };
            let mut subfamily = String::new();
            let mut family_names = Vec::new();
            for name in face.names() {
                let Some(text) = name.to_string() else {
                    continue;
                };
                match name.name_id {
                    ttf_parser::name_id::FULL_NAME => {
                        full_names
                            .entry(normalize(&text))
                            .or_insert((path.clone(), index));
                    }
                    ttf_parser::name_id::FAMILY | ttf_parser::name_id::TYPOGRAPHIC_FAMILY => {
                        family_names.push(normalize(&text));
                    }
                    ttf_parser::name_id::SUBFAMILY => subfamily = normalize(&text),
                    _ => {}
                }
            }
            let regular = subfamily.is_empty() || subfamily == "regular" || subfamily == "book";
            for family in family_names {
                let entry = families
                    .entry(family)
                    .or_insert((path.clone(), index, regular));
                if regular && !entry.2 {
                    *entry = (path.clone(), index, regular);
                }
            }
        }
    }
    for (family, (path, index, _)) in families {
        full_names.entry(family).or_insert((path, index));
    }
    full_names
}

/// Finds an installed font by family or full name (case and spacing are ignored).
pub fn find_system_font(name: &str) -> Option<(PathBuf, u32)> {
    let wanted = normalize(name);
    let mut index = system_font_index().lock().ok()?;
    if index.is_none() {
        // Fast path: a file named after the font (`arial.ttf`, `SegoeUI.ttf`)
        // avoids reading every installed font to build the name index.
        let mut files = Vec::new();
        for directory in font_directories() {
            font_files(&directory, &mut files);
        }
        if let Some(path) = files.into_iter().find(|path| {
            path.file_stem()
                .and_then(|stem| stem.to_str())
                .is_some_and(|stem| normalize(stem) == wanted)
        }) {
            return Some((path, 0));
        }
    }
    let fonts = index.get_or_insert_with(build_font_index);
    fonts.get(&wanted).cloned()
}
