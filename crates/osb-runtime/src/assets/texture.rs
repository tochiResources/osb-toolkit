use std::collections::{HashMap, HashSet};
use std::path::Path;

use crate::error::{RuntimeError, RuntimeResult};

/// An RGBA8 texture.
#[derive(Debug, Clone)]
pub struct Texture {
    pub width: u32,
    pub height: u32,
    /// Row-major RGBA pixels, `width * height * 4` bytes.
    pub pixels: Vec<u8>,
}

impl Texture {
    pub fn new(width: u32, height: u32, pixels: Vec<u8>) -> Self {
        Texture {
            width,
            height,
            pixels,
        }
    }

    pub fn from_rgba8(width: u32, height: u32, pixels: Vec<u8>) -> RuntimeResult<Self> {
        if pixels.len() != (width as usize) * (height as usize) * 4 {
            return Err(RuntimeError::Asset("texture buffer size mismatch".into()));
        }
        Ok(Texture {
            width,
            height,
            pixels,
        })
    }

    pub fn from_png_file(path: impl AsRef<Path>) -> RuntimeResult<Self> {
        let bytes = osb_core::io::read(path)?;
        Texture::from_png_bytes(&bytes)
    }

    pub fn from_png_bytes(bytes: &[u8]) -> RuntimeResult<Self> {
        let image = image::load_from_memory_with_format(bytes, image::ImageFormat::Png)
            .map_err(|error| RuntimeError::Asset(format!("failed to decode PNG: {error}")))?
            .to_rgba8();
        Ok(Texture {
            width: image.width(),
            height: image.height(),
            pixels: image.into_raw(),
        })
    }

    /// Encodes this RGBA8 texture as PNG bytes.
    pub fn to_png_bytes(&self) -> Result<Vec<u8>, String> {
        let image = image::RgbaImage::from_raw(self.width, self.height, self.pixels.clone())
            .ok_or_else(|| "texture buffer size mismatch".to_string())?;
        let mut bytes = Vec::new();
        image
            .write_to(
                &mut std::io::Cursor::new(&mut bytes),
                image::ImageFormat::Png,
            )
            .map_err(|error| error.to_string())?;
        Ok(bytes)
    }

    /// Nearest-neighbour sample; returns transparent black outside the bounds.
    pub fn sample(&self, x: f64, y: f64) -> [u8; 4] {
        if x < 0.0 || y < 0.0 || x >= self.width as f64 || y >= self.height as f64 {
            return [0, 0, 0, 0];
        }
        let index = ((y as usize) * self.width as usize + x as usize) * 4;
        [
            self.pixels[index],
            self.pixels[index + 1],
            self.pixels[index + 2],
            self.pixels[index + 3],
        ]
    }

    /// Bilinear sample with clamp-to-edge, in the same edge-based texel
    /// coordinates as [`Texture::sample`]: texel `(i, j)` is centred at
    /// `(i + 0.5, j + 0.5)`.
    pub fn sample_linear(&self, x: f64, y: f64) -> [u8; 4] {
        if self.width == 0 || self.height == 0 {
            return [0, 0, 0, 0];
        }
        let max_x = (self.width - 1) as f64;
        let max_y = (self.height - 1) as f64;
        let u = x - 0.5;
        let v = y - 0.5;
        let left = u.floor();
        let top = v.floor();
        let tx = u - left;
        let ty = v - top;
        let x0 = left.clamp(0.0, max_x) as usize;
        let x1 = (left + 1.0).clamp(0.0, max_x) as usize;
        let y0 = top.clamp(0.0, max_y) as usize;
        let y1 = (top + 1.0).clamp(0.0, max_y) as usize;
        let texel = |ix: usize, iy: usize| -> [u8; 4] {
            let index = (iy * self.width as usize + ix) * 4;
            [
                self.pixels[index],
                self.pixels[index + 1],
                self.pixels[index + 2],
                self.pixels[index + 3],
            ]
        };
        let (c00, c10, c01, c11) = (texel(x0, y0), texel(x1, y0), texel(x0, y1), texel(x1, y1));
        let mut out = [0u8; 4];
        for channel in 0..4 {
            let top_value = f64::from(c00[channel]) * (1.0 - tx) + f64::from(c10[channel]) * tx;
            let bottom_value = f64::from(c01[channel]) * (1.0 - tx) + f64::from(c11[channel]) * tx;
            let value = top_value * (1.0 - ty) + bottom_value * ty;
            out[channel] = value.round().clamp(0.0, 255.0) as u8;
        }
        out
    }
}

/// Hands out [`TextureStore::id`] values; never reused within a process.
static NEXT_STORE_ID: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(1);

fn next_store_id() -> u64 {
    NEXT_STORE_ID.fetch_add(1, std::sync::atomic::Ordering::Relaxed)
}

/// Resolves sprite texture paths to loaded textures, honouring user overrides.
#[derive(Debug, Clone)]
pub struct TextureStore {
    textures: HashMap<String, Texture>,
    /// Paths sampled with bilinear filtering (gameplay and skin textures);
    /// every other texture keeps nearest-neighbour sampling (storyboard).
    smooth: HashSet<String>,
    id: u64,
}

impl Default for TextureStore {
    fn default() -> Self {
        Self::new()
    }
}

impl TextureStore {
    pub fn new() -> Self {
        TextureStore {
            textures: HashMap::new(),
            smooth: HashSet::new(),
            id: next_store_id(),
        }
    }

    /// Identifies this store's current contents: it changes on every insert, so a
    /// cache keyed by it (the GPU compositor's uploaded textures) never serves
    /// stale pixels. A clone shares the id until either side is changed.
    pub fn id(&self) -> u64 {
        self.id
    }

    pub fn insert(&mut self, path: impl Into<String>, texture: Texture) {
        let key = normalize(&path.into());
        self.smooth.remove(&key);
        self.textures.insert(key, texture);
        self.id = next_store_id();
    }

    /// Inserts a texture sampled with bilinear filtering, like osu!'s skin and
    /// gameplay sprites (storyboard sprites keep nearest-neighbour sampling).
    pub fn insert_smooth(&mut self, path: impl Into<String>, texture: Texture) {
        let key = normalize(&path.into());
        self.textures.insert(key.clone(), texture);
        self.smooth.insert(key);
        self.id = next_store_id();
    }

    /// Whether `path` is sampled smoothly (bilinear) instead of nearest.
    pub fn is_smooth(&self, path: &str) -> bool {
        self.smooth.contains(&normalize(path))
    }

    /// Registers an override so a script's default path resolves to a host asset.
    pub fn override_path(&mut self, script_path: impl Into<String>, texture: Texture) {
        self.insert(script_path, texture);
    }

    pub fn get(&self, path: &str) -> Option<&Texture> {
        self.textures.get(&normalize(path))
    }

    /// The texture for `path` with the store's own (normalized) name for it.
    pub fn get_entry(&self, path: &str) -> Option<(&str, &Texture)> {
        self.textures
            .get_key_value(&normalize(path))
            .map(|(name, texture)| (name.as_str(), texture))
    }

    /// Every stored texture as `(normalized path, texture)` sorted by path for
    /// deterministic output.
    pub fn entries(&self) -> Vec<(&str, &Texture)> {
        let mut entries: Vec<(&str, &Texture)> = self
            .textures
            .iter()
            .map(|(path, texture)| (path.as_str(), texture))
            .collect();
        entries.sort_by(|a, b| a.0.cmp(b.0));
        entries
    }

    pub fn len(&self) -> usize {
        self.textures.len()
    }

    pub fn is_empty(&self) -> bool {
        self.textures.is_empty()
    }
}

fn normalize(path: &str) -> String {
    path.replace('\\', "/").to_lowercase()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn store_normalizes_paths() {
        let mut store = TextureStore::new();
        store.insert("SB\\Bar.png", Texture::new(1, 1, vec![255, 0, 0, 255]));
        assert!(store.get("sb/bar.png").is_some());
    }

    #[test]
    fn sample_out_of_bounds_is_transparent() {
        let texture = Texture::new(1, 1, vec![255, 255, 255, 255]);
        assert_eq!(texture.sample(-1.0, 0.0), [0, 0, 0, 0]);
        assert_eq!(texture.sample(0.0, 0.0), [255, 255, 255, 255]);
    }

    #[test]
    fn linear_sampling_interpolates_between_texels() {
        let texture = Texture::new(2, 1, vec![0, 0, 0, 255, 255, 255, 255, 255]);
        assert_eq!(texture.sample_linear(0.5, 0.5), [0, 0, 0, 255]);
        assert_eq!(texture.sample_linear(1.5, 0.5), [255, 255, 255, 255]);
        assert_eq!(texture.sample_linear(1.0, 0.5), [128, 128, 128, 255]);
        assert_eq!(texture.sample_linear(-10.0, 0.5), [0, 0, 0, 255]);
        assert_eq!(texture.sample_linear(10.0, 0.5), [255, 255, 255, 255]);
    }

    #[test]
    fn smooth_textures_are_tracked_per_path() {
        let mut store = TextureStore::new();
        let white = || Texture::new(1, 1, vec![255, 255, 255, 255]);
        store.insert("sb/plain.png", white());
        store.insert_smooth("@skin\\HitCircle.png", white());
        assert!(!store.is_smooth("SB/Plain.png"));
        assert!(store.is_smooth("@skin/hitcircle.png"));
        store.insert("@skin/hitcircle.png", white());
        assert!(!store.is_smooth("@skin/hitcircle.png"));
    }
}
