//! osu! legacy skin loading (folders and `.osk` archives), texture lookup
//! with `@2x` resolution and `skin.ini` configuration.

mod default_skin;
mod files;
mod ini;
mod procedural;

use std::collections::HashMap;

use osb_runtime::assets::{Texture, TextureStore};

pub use ini::SkinConfig;

use files::{at2x, find_key, image_extension, normalize_key, SkinFiles};

/// A resolved skin texture ready to be inserted into a [`TextureStore`].
#[derive(Debug, Clone)]
pub struct SkinSprite {
    /// The texture path key inserted into the store (the animation base path
    /// when [`frame_count`](Self::frame_count) is above one).
    pub path: String,
    /// Logical scale factor for `@2x` textures (`1` for normal, `0.5` for `@2x`).
    pub scale_adjust: f64,
    /// Pixel dimensions of the texture frame.
    pub width: f64,
    pub height: f64,
    /// Logical dimensions (pixel dimensions divided by the `@2x` ratio).
    pub logical_width: f64,
    pub logical_height: f64,
    /// Number of animation frames.
    pub frame_count: u32,
    /// Delay between animation frames in milliseconds.
    pub frame_delay: f64,
    /// Whether the animation loops.
    pub looping: bool,
    /// Whether the texture comes from the bundled default skin (or its
    /// procedural fallback) rather than a user-supplied skin file.
    pub default_skin: bool,
}

impl SkinSprite {
    pub fn is_animation(&self) -> bool {
        self.frame_count > 1
    }

    /// The sprite scale that displays the texture at `logical_size` storyboard
    /// pixels on its widest side.
    pub fn scale_for(&self, nominal_width: f64, target_width: f64) -> f64 {
        if self.logical_width <= 0.0 {
            self.scale_adjust
        } else {
            (target_width / nominal_width) * self.scale_adjust
        }
    }
}

/// A loaded osu! skin: configuration and lazy texture resolution.
#[derive(Debug, Clone)]
pub struct Skin {
    config: SkinConfig,
    files: Option<SkinFiles>,
    textures: HashMap<String, Option<SkinSprite>>,
    animations: HashMap<String, Option<SkinSprite>>,
    next_animation_id: u64,
}

impl Default for Skin {
    fn default() -> Self {
        Self::bundled()
    }
}

impl Skin {
    /// Builds a skin with no files; procedural fallbacks cover the core elements.
    pub fn builtin() -> Self {
        Skin {
            config: SkinConfig::default(),
            files: None,
            textures: HashMap::new(),
            animations: HashMap::new(),
            next_animation_id: 0,
        }
    }

    fn from_files(files: SkinFiles) -> Self {
        let config_key = find_key(&files, "skin.ini")
            .or_else(|| files.keys().find(|key| key.ends_with("/skin.ini")).cloned());
        let config = config_key
            .and_then(|key| files.read(&key))
            .and_then(|bytes| String::from_utf8(bytes).ok())
            .map(|text| SkinConfig::parse(&text))
            .unwrap_or_default();
        Skin {
            config,
            files: Some(files),
            textures: HashMap::new(),
            animations: HashMap::new(),
            next_animation_id: 0,
        }
    }

    /// Builds the bundled default skin embedded in the library.
    pub fn bundled() -> Self {
        Self::from_files(SkinFiles::embedded())
    }

    /// Loads a skin folder or `.osk` archive.
    pub fn load(path: &str) -> Result<Self, String> {
        Ok(Self::from_files(SkinFiles::load(path)?))
    }

    /// Loads the explicit skin path, or the bundled default skin when omitted.
    pub fn load_or_default(path: Option<&str>) -> Result<Self, String> {
        if let Some(path) = path.map(str::trim).filter(|path| !path.is_empty()) {
            return Skin::load(path);
        }
        Ok(Skin::bundled())
    }

    /// The parsed `skin.ini`.
    pub fn config(&self) -> &SkinConfig {
        &self.config
    }

    /// Reads a skin hitsound sample by candidate names (highest priority first).
    pub fn sample(&self, lookup_names: &[String]) -> Option<(String, Vec<u8>)> {
        self.files.as_ref()?.read_audio(lookup_names)
    }

    /// Whether the skin itself contains a texture file for `component`
    /// (without procedural fallback).
    pub fn has_file(&self, component: &str) -> bool {
        self.files
            .as_ref()
            .is_some_and(|files| find_key(files, component).is_some())
    }

    /// Whether the skin resolves a texture (or procedural fallback) for `component`.
    pub fn has_texture(&mut self, component: &str) -> bool {
        self.has_file(component) || procedural::produce(component).is_some()
    }

    /// Resolves a single texture for `component`, inserting it into `store`.
    pub fn texture(&mut self, component: &str, store: &mut TextureStore) -> Option<SkinSprite> {
        let cache_key = normalize_key(component);
        if let Some(cached) = self.textures.get(&cache_key) {
            return cached.clone();
        }
        let resolved = self.resolve_texture(component, &cache_key, store);
        self.textures.insert(cache_key, resolved.clone());
        resolved
    }

    /// Resolves an animation (`component-0`, `component-1`, ...) or falls back
    /// to the single `component` texture. With `separator` empty, frames are
    /// named `component0`, `component1`, ... (the slider ball convention).
    pub fn animation(
        &mut self,
        component: &str,
        separator: &str,
        looping: bool,
        apply_config_framerate: bool,
        frame_length: Option<f64>,
        store: &mut TextureStore,
    ) -> Option<SkinSprite> {
        let cache_key = format!(
            "anim:{}:{}:{}:{}:{:?}",
            normalize_key(component),
            separator,
            looping,
            apply_config_framerate,
            frame_length
        );
        if let Some(cached) = self.animations.get(&cache_key) {
            return cached.clone();
        }
        let resolved = self.resolve_animation(
            component,
            separator,
            looping,
            apply_config_framerate,
            frame_length,
            store,
        );
        self.animations.insert(cache_key, resolved.clone());
        resolved
    }

    fn lookup_file(&self, component: &str) -> Option<(String, Vec<u8>, f64, bool)> {
        if let Some(files) = self.files.as_ref() {
            let default_skin = files.is_embedded();
            if let Some(found) = lookup_in(files, component, default_skin) {
                return Some(found);
            }
        }
        // osu! falls back to the bundled legacy default texture when a custom
        // skin omits `reversearrow`, and still treats it as a default-skin
        // texture (so the accent tint rule applies).
        if normalize_key(component).rsplit('/').next() == Some("reversearrow") {
            let default_files = SkinFiles::embedded();
            return lookup_in(&default_files, component, true);
        }
        None
    }

    fn resolve_texture(
        &mut self,
        component: &str,
        cache_key: &str,
        store: &mut TextureStore,
    ) -> Option<SkinSprite> {
        if let Some((file_key, bytes, ratio, default_skin)) = self.lookup_file(component) {
            let texture = decode(&bytes)?;
            let path = format!(
                "@skin/{}.{}",
                cache_key.replace(['/', '\\', ' ', ':'], "_"),
                image_extension(&file_key)
            );
            let (width, height) = (texture.width as f64, texture.height as f64);
            store.insert_smooth(path.clone(), texture);
            return Some(SkinSprite {
                path,
                scale_adjust: 1.0 / ratio,
                width,
                height,
                logical_width: width / ratio,
                logical_height: height / ratio,
                frame_count: 1,
                frame_delay: 0.0,
                looping: false,
                default_skin,
            });
        }
        let texture = procedural::produce(component)?;
        let path = format!(
            "@skin/builtin_{}.png",
            cache_key.replace(['/', '\\', ' ', ':'], "_")
        );
        let (width, height) = (texture.width as f64, texture.height as f64);
        store.insert_smooth(path.clone(), texture);
        Some(SkinSprite {
            path,
            scale_adjust: 1.0,
            width,
            height,
            logical_width: width,
            logical_height: height,
            frame_count: 1,
            frame_delay: 0.0,
            looping: false,
            default_skin: true,
        })
    }

    fn resolve_animation(
        &mut self,
        component: &str,
        separator: &str,
        looping: bool,
        apply_config_framerate: bool,
        frame_length: Option<f64>,
        store: &mut TextureStore,
    ) -> Option<SkinSprite> {
        let mut frames = Vec::new();
        let mut default_skin = true;
        for index in 0..1024 {
            let frame_name = format!("{component}{separator}{index}");
            let Some((file_key, bytes, ratio, frame_default)) = self.lookup_file(&frame_name)
            else {
                break;
            };
            let Some(texture) = decode(&bytes) else {
                break;
            };
            if index == 0 {
                default_skin = frame_default;
            }
            frames.push((file_key, texture, ratio));
        }
        if frames.is_empty() {
            return self.texture(component, store);
        }
        let id = self.next_animation_id;
        self.next_animation_id += 1;
        let base = format!("@skin/anim{id}.png");
        let stem = format!("@skin/anim{id}");
        for (index, (file_key, texture, _ratio)) in frames.iter().enumerate() {
            let _ = file_key;
            let key = format!("{stem}{index}.png");
            store.insert_smooth(key, texture.clone());
        }
        store.insert_smooth(base.clone(), frames[0].1.clone());
        let frame_count = frames.len() as u32;
        let first_ratio = frames[0].2;
        let frame_delay = if let Some(length) = frame_length {
            length
        } else if apply_config_framerate {
            self.config
                .animation_framerate()
                .map(|rate| 1000.0 / rate)
                .unwrap_or(1000.0 / frame_count as f64)
        } else {
            1000.0 / 60.0
        };
        let (width, height) = (frames[0].1.width as f64, frames[0].1.height as f64);
        Some(SkinSprite {
            path: base,
            scale_adjust: 1.0 / first_ratio,
            width,
            height,
            logical_width: width / first_ratio,
            logical_height: height / first_ratio,
            frame_count,
            frame_delay,
            looping,
            default_skin,
        })
    }
}

/// Looks up `component` in a single skin file index (no cross-skin fallback).
fn lookup_in(
    files: &SkinFiles,
    component: &str,
    default_skin: bool,
) -> Option<(String, Vec<u8>, f64, bool)> {
    let last = component.rsplit('/').next().unwrap_or(component);
    for name in [component, last] {
        let lookup = name.replace("@2x", "");
        if let Some(second) = at2x(&lookup) {
            if let Some(key) = find_key(files, &second) {
                if let Some(bytes) = files.read(&key) {
                    return Some((key, bytes, 2.0, default_skin));
                }
            }
        }
        if let Some(key) = find_key(files, &lookup) {
            if let Some(bytes) = files.read(&key) {
                return Some((key, bytes, 1.0, default_skin));
            }
        }
    }
    None
}

fn decode(bytes: &[u8]) -> Option<Texture> {
    let image = image::load_from_memory(bytes).ok()?.to_rgba8();
    Some(Texture::new(
        image.width(),
        image.height(),
        image.into_raw(),
    ))
}
