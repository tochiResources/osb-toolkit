//! Auxiliary (3D) channels carried by multi-layer OpenEXR footage: depth, object/material
//! IDs, normals, UVs, coverage and Cryptomatte ranks, read through the `exr` crate.

use std::collections::BTreeMap;

/// Depth written where nothing was rendered.
pub(crate) const BACKGROUND_DEPTH: f32 = 1.0e10;

pub(crate) const DEPTH_NAMES: [&str; 5] = ["Z", "depth", "Depth", "zDepth", "Z-Depth"];
pub(crate) const OBJECT_ID_NAMES: [&str; 4] = ["ObjectID", "object_id", "objectId", "id"];
pub(crate) const MATERIAL_ID_NAMES: [&str; 3] = ["MaterialID", "material_id", "materialId"];
pub(crate) const COVERAGE_NAMES: [&str; 2] = ["Coverage", "coverage"];

#[derive(Clone, Debug, Default, PartialEq)]
pub(crate) struct AuxChannels {
    pub(crate) width: u32,
    pub(crate) height: u32,
    /// Aux pixels per layer pixel.
    pub(crate) scale: f64,
    /// Named planes (`Z`, `depth.Z`, `CryptoObject00.R`, ...).
    pub(crate) channels: Vec<(String, Vec<f32>)>,
    /// Cryptomatte manifests: layer name -> [(object name, hash)].
    pub(crate) manifests: Vec<(String, Vec<(String, u32)>)>,
    /// Stored channel aliases for multi-part files where a channel keeps its part name.
    pub(crate) aliases: Vec<(String, String)>,
}

impl AuxChannels {
    pub(crate) fn new(width: u32, height: u32, scale: f64) -> Self {
        AuxChannels {
            width,
            height,
            scale,
            channels: Vec::new(),
            manifests: Vec::new(),
            aliases: Vec::new(),
        }
    }

    pub(crate) fn get_index(&self, name: &str) -> Option<usize> {
        let name = name.trim();
        if let Some(index) = self
            .channels
            .iter()
            .position(|(channel, _)| channel.eq_ignore_ascii_case(name))
        {
            return Some(index);
        }
        let full = self
            .aliases
            .iter()
            .find(|(stored, _)| stored.eq_ignore_ascii_case(name))
            .map(|(_, full)| full)?;
        self.channels
            .iter()
            .position(|(channel, _)| channel == full)
    }

    pub(crate) fn get(&self, name: &str) -> Option<&[f32]> {
        self.get_index(name)
            .and_then(|index| self.channels.get(index))
            .map(|(_, plane)| plane.as_slice())
    }

    fn find_index(&self, names: &[&str]) -> Option<usize> {
        for name in names {
            if let Some(index) = self.get_index(name) {
                return Some(index);
            }
        }
        for name in names {
            let suffix = format!(".{}", name.to_ascii_lowercase());
            if let Some(index) = self
                .channels
                .iter()
                .position(|(channel, _)| channel.to_ascii_lowercase().ends_with(&suffix))
            {
                return Some(index);
            }
        }
        None
    }

    pub(crate) fn find(&self, names: &[&str]) -> Option<&[f32]> {
        self.find_index(names)
            .and_then(|index| self.channels.get(index))
            .map(|(_, plane)| plane.as_slice())
    }

    pub(crate) fn depth(&self) -> Option<&[f32]> {
        self.find(&DEPTH_NAMES)
    }

    pub(crate) fn object_id(&self) -> Option<&[f32]> {
        self.find(&OBJECT_ID_NAMES)
    }

    pub(crate) fn material_id(&self) -> Option<&[f32]> {
        self.find(&MATERIAL_ID_NAMES)
    }

    pub(crate) fn coverage(&self) -> Option<&[f32]> {
        self.find(&COVERAGE_NAMES)
    }

    pub(crate) fn crypto_layers(&self) -> Vec<String> {
        let mut layers: Vec<String> = self
            .channels
            .iter()
            .filter_map(|(name, _)| crypto_layer_of(name).map(str::to_string))
            .collect();
        layers.sort();
        layers.dedup();
        layers
    }

    fn rank(&self, layer: &str, rank: usize, component: char) -> Option<usize> {
        let tail = format!("{rank:02}.{component}");
        let matches = |name: &str| {
            name.strip_prefix(layer)
                .is_some_and(|rest| rest.eq_ignore_ascii_case(&tail))
        };
        if let Some(index) = self.channels.iter().position(|(name, _)| matches(name)) {
            return Some(index);
        }
        let full = self
            .aliases
            .iter()
            .find(|(stored, _)| matches(stored))
            .map(|(_, full)| full)?;
        self.channels.iter().position(|(name, _)| name == full)
    }

    pub(crate) fn crypto_rank_indices(&self, layer: &str) -> Vec<(usize, usize)> {
        let mut out = Vec::new();
        for rank in 0.. {
            let r = self.rank(layer, rank, 'R');
            let g = self.rank(layer, rank, 'G');
            let (Some(r), Some(g)) = (r, g) else { break };
            out.push((r, g));
            if let (Some(b), Some(a)) = (self.rank(layer, rank, 'B'), self.rank(layer, rank, 'A')) {
                out.push((b, a));
            }
        }
        out
    }

    pub(crate) fn crypto_rank_planes(&self, layer: &str) -> Vec<(&[f32], &[f32])> {
        let plane = |index: usize| self.channels.get(index).map(|(_, plane)| plane.as_slice());
        self.crypto_rank_indices(layer)
            .into_iter()
            .filter_map(|(id, coverage)| Some((plane(id)?, plane(coverage)?)))
            .collect()
    }

    fn resolve_crypto_layer(&self, want: &str) -> Option<String> {
        let layers = self.crypto_layers();
        layers
            .iter()
            .find(|layer| layer.as_str() == want || layer.ends_with(want))
            .or_else(|| layers.first())
            .cloned()
    }

    pub(crate) fn resolve_crypto_layer_named(&self, name: &str, want: &str) -> Option<String> {
        let layers = self.crypto_layers();
        for candidate in [name, name.trim()] {
            if !candidate.is_empty() && layers.iter().any(|layer| layer == candidate) {
                return Some(candidate.to_string());
            }
        }
        for candidate in [name, name.trim()] {
            if candidate.is_empty() {
                continue;
            }
            let full = self
                .aliases
                .iter()
                .filter(|(stored, _)| crypto_layer_of(stored) == Some(candidate))
                .find_map(|(_, full)| crypto_layer_of(full));
            if let Some(full) = full.filter(|full| layers.iter().any(|layer| layer == full)) {
                return Some(full.to_string());
            }
        }
        self.resolve_crypto_layer(want)
    }

    pub(crate) fn manifest(&self, layer: &str) -> Option<&[(String, u32)]> {
        if let Some((_, manifest)) = self.manifests.iter().find(|(name, _)| name == layer) {
            return Some(manifest.as_slice());
        }
        let stored = self
            .aliases
            .iter()
            .filter(|(_, full)| crypto_layer_of(full) == Some(layer))
            .find_map(|(stored, _)| crypto_layer_of(stored))?;
        self.manifests
            .iter()
            .find(|(name, _)| name == stored)
            .map(|(_, manifest)| manifest.as_slice())
    }

    pub(crate) fn index_at(&self, x: f64, y: f64) -> Option<usize> {
        let px = (x * self.scale).floor();
        let py = (y * self.scale).floor();
        if px < 0.0 || py < 0.0 || px >= self.width as f64 || py >= self.height as f64 {
            return None;
        }
        Some(py as usize * self.width as usize + px as usize)
    }

    pub(crate) fn aux_scale(&self) -> f64 {
        if self.scale.is_finite() && self.scale > 0.0 {
            self.scale
        } else {
            1.0
        }
    }
}

pub(crate) fn split_channel(name: &str) -> (&str, &str) {
    name.rsplit_once('.').unwrap_or(("", name))
}

pub(crate) fn is_depth(name: &str) -> bool {
    split_channel(name).1.eq_ignore_ascii_case("z") || name.to_ascii_lowercase().contains("depth")
}

fn crypto_layer_of(name: &str) -> Option<&str> {
    name.strip_suffix("00.R")
        .or_else(|| name.strip_suffix("00.r"))
}

/// MurmurHash3 x86-32 (public-domain algorithm).
pub(crate) fn murmur3_32(data: &[u8], seed: u32) -> u32 {
    const C1: u32 = 0xcc9e_2d51;
    const C2: u32 = 0x1b87_3593;
    let mut hash = seed;
    let (chunks, rest) = data.as_chunks::<4>();
    for chunk in chunks {
        let mut k = u32::from_le_bytes(*chunk);
        k = k.wrapping_mul(C1).rotate_left(15).wrapping_mul(C2);
        hash ^= k;
        hash = hash
            .rotate_left(13)
            .wrapping_mul(5)
            .wrapping_add(0xe654_6b64);
    }
    if !rest.is_empty() {
        let mut k = 0u32;
        for (index, byte) in rest.iter().enumerate() {
            k |= u32::from(*byte) << (8 * index);
        }
        hash ^= k.wrapping_mul(C1).rotate_left(15).wrapping_mul(C2);
    }
    hash ^= data.len() as u32;
    hash ^= hash >> 16;
    hash = hash.wrapping_mul(0x85eb_ca6b);
    hash ^= hash >> 13;
    hash = hash.wrapping_mul(0xc2b2_ae35);
    hash ^ (hash >> 16)
}

/// Cryptomatte object name hash (bits of the finite float stored in ID channels).
pub(crate) fn crypto_hash(name: &str) -> u32 {
    let bits = murmur3_32(name.as_bytes(), 0);
    let exponent = (bits >> 23) & 0xff;
    if exponent == 0 || exponent == 255 {
        bits ^ (1 << 23)
    } else {
        bits
    }
}

#[cfg(test)]
pub(crate) fn crypto_float(hash: u32) -> f32 {
    f32::from_bits(hash)
}

fn parse_manifest(json: &str) -> Vec<(String, u32)> {
    if json.len() > 16 << 20 {
        return Vec::new();
    }
    let Ok(serde_json::Value::Object(map)) = serde_json::from_str::<serde_json::Value>(json) else {
        return Vec::new();
    };
    let mut out: Vec<(String, u32)> = map
        .into_iter()
        .filter_map(|(name, value)| {
            let hex = value.as_str()?.trim();
            let hex = hex.strip_prefix("0x").unwrap_or(hex);
            Some((name, u32::from_str_radix(hex, 16).ok()?))
        })
        .collect();
    out.sort();
    out
}

fn part_channel_name(part: Option<&str>, channel: &str) -> String {
    match part {
        Some(prefix)
            if channel
                .strip_prefix(prefix)
                .is_some_and(|rest| rest.starts_with('.')) =>
        {
            channel.to_string()
        }
        Some(prefix) => format!("{prefix}.{channel}"),
        None => channel.to_string(),
    }
}

/// Read all layers/channels of an OpenEXR byte buffer into display-window planes.
/// Returns `None` when the bytes are not a readable flat EXR or exceed safe size limits.
pub(crate) fn read_exr_channels(bytes: &[u8]) -> Option<AuxChannels> {
    use exr::prelude::*;

    let image: FlatImage = exr::prelude::read()
        .no_deep_data()
        .largest_resolution_level()
        .all_channels()
        .all_layers()
        .all_attributes()
        .from_buffered(std::io::Cursor::new(bytes))
        .ok()?;
    let display = image.attributes.display_window;
    let width = display.size.0;
    let height = display.size.1;
    if width == 0 || height == 0 || width.saturating_mul(height) > (1 << 28) {
        return None;
    }
    let mut aux = AuxChannels::new(width as u32, height as u32, 1.0);
    let mut manifests: BTreeMap<String, (Option<String>, Option<String>)> = BTreeMap::new();
    for layer in &image.layer_data {
        let layer_w = layer.size.0;
        let layer_h = layer.size.1;
        if layer_w == 0 || layer_h == 0 || layer_w.saturating_mul(layer_h) > (1 << 30) {
            return None;
        }
        let layer_x = layer.attributes.layer_position.0;
        let layer_y = layer.attributes.layer_position.1;
        let part = layer
            .attributes
            .layer_name
            .as_ref()
            .map(|name| name.to_string())
            .filter(|name| !name.is_empty());
        for (key, value) in &layer.attributes.other {
            let key = key.to_string();
            let Some(rest) = key.strip_prefix("cryptomatte/") else {
                continue;
            };
            let Some((id, field)) = rest.split_once('/') else {
                continue;
            };
            let entry = manifests.entry(id.to_string()).or_default();
            let AttributeValue::Text(text) = value else {
                continue;
            };
            match field {
                "name" => entry.0 = Some(text.to_string()),
                "manifest" => entry.1 = Some(text.to_string()),
                _ => {}
            }
        }
        let origin_x = layer_x - display.position.0;
        let origin_y = layer_y - display.position.1;
        for channel in &layer.channel_data.list {
            let stored = channel.name.to_string();
            let name = part_channel_name(part.as_deref(), &stored);
            if part.is_some() && name != stored && stored.contains('.') {
                aux.aliases.push((stored.clone(), name.clone()));
            }
            let mut plane = vec![
                if is_depth(&name) {
                    BACKGROUND_DEPTH
                } else {
                    0.0
                };
                width * height
            ];
            let count = layer_w.saturating_mul(layer_h);
            let sample = |index: usize| -> f32 {
                match &channel.sample_data {
                    FlatSamples::F16(values) => {
                        values.get(index).map(|value| value.to_f32()).unwrap_or(0.0)
                    }
                    FlatSamples::F32(values) => values.get(index).copied().unwrap_or(0.0),
                    FlatSamples::U32(values) => {
                        values.get(index).map(|value| *value as f32).unwrap_or(0.0)
                    }
                }
            };
            for sy in 0..layer_h {
                let dy = origin_y + sy as i32;
                if dy < 0 || dy >= height as i32 {
                    continue;
                }
                for sx in 0..layer_w {
                    let dx = origin_x + sx as i32;
                    if dx < 0 || dx >= width as i32 {
                        continue;
                    }
                    let source = sy * layer_w + sx;
                    if source >= count {
                        continue;
                    }
                    plane[dy as usize * width + dx as usize] = sample(source);
                }
            }
            aux.channels.push((name, plane));
        }
    }
    for (layer, manifest) in manifests.into_values() {
        let Some(layer) = layer else { continue };
        let Some(manifest) = manifest else { continue };
        aux.manifests.push((layer, parse_manifest(&manifest)));
    }
    Some(aux)
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn murmur_and_crypto_hash_match_reference_vectors() {
        assert_eq!(murmur3_32(b"", 0), 0);
        assert_eq!(murmur3_32(b"a", 0), 0x3c25_69b2);
        assert_eq!(murmur3_32(b"Hello, world!", 0x9747_b28c), 0x2488_4cba);
        let nan_name = (0u32..)
            .map(|i| i.to_string())
            .find(|name| (murmur3_32(name.as_bytes(), 0) >> 23) & 0xff == 0)
            .unwrap();
        assert_eq!(
            crypto_hash(&nan_name),
            murmur3_32(nan_name.as_bytes(), 0) ^ (1 << 23)
        );
    }

    #[test]
    fn reads_layered_exr_channels_and_cryptomatte_manifest() {
        use exr::prelude::*;
        let (w, h) = (4usize, 2usize);
        let z: Vec<f32> = (0..w * h).map(|i| i as f32 * 10.0).collect();
        let id: Vec<f32> = (0..w * h).map(|i| (i % 2) as f32 + 1.0).collect();
        let channels = AnyChannels::sort(
            vec![
                AnyChannel::new("R", FlatSamples::F32(vec![0.5; w * h])),
                AnyChannel::new("Z", FlatSamples::F32(z.clone())),
                AnyChannel::new("ObjectID", FlatSamples::F32(id.clone())),
            ]
            .into(),
        );
        let mut layer = Layer::new(
            (w, h),
            LayerAttributes::named("depth"),
            Encoding::FAST_LOSSLESS,
            channels,
        );
        layer.attributes.other.insert(
            Text::from("cryptomatte/abc1234/name"),
            AttributeValue::Text(Text::from("CryptoObject")),
        );
        layer.attributes.other.insert(
            Text::from("cryptomatte/abc1234/manifest"),
            AttributeValue::Text(Text::from(r#"{"bunny":"13851a76","floor":"0a1b2c3d"}"#)),
        );
        let image = Image::from_layer(layer);
        let mut bytes = std::io::Cursor::new(Vec::new());
        image.write().to_buffered(&mut bytes).unwrap();
        let aux = read_exr_channels(bytes.get_ref()).unwrap();
        assert_eq!((aux.width, aux.height), (4, 2));
        assert_eq!(aux.get("depth.Z").unwrap(), z.as_slice());
        assert_eq!(aux.depth().unwrap(), z.as_slice());
        assert_eq!(aux.object_id().unwrap(), id.as_slice());
        assert_eq!(
            aux.manifests,
            vec![(
                "CryptoObject".to_string(),
                vec![
                    ("bunny".to_string(), 0x1385_1a76),
                    ("floor".to_string(), 0x0a1b_2c3d)
                ]
            )]
        );
        assert!(read_exr_channels(b"not an exr").is_none());
    }

    #[test]
    fn cryptomatte_layer_resolution_and_ranks() {
        let mut aux = AuxChannels::new(4, 1, 1.0);
        let (x, y) = (
            crypto_float(crypto_hash("x")),
            crypto_float(crypto_hash("y")),
        );
        for (component, values) in [
            ("R", vec![x, x, x, x]),
            ("G", vec![0.3, 0.5, 0.0, 0.2]),
            ("B", vec![y, y, y, y]),
            ("A", vec![0.6, 0.5, 0.0, 0.3]),
        ] {
            aux.channels
                .push((format!("ViewLayer.CryptoObject00.{component}"), values));
        }
        assert_eq!(aux.crypto_layers(), ["ViewLayer.CryptoObject"]);
        let layer = aux.resolve_crypto_layer_named("", "CryptoObject").unwrap();
        assert_eq!(layer, "ViewLayer.CryptoObject");
        assert_eq!(aux.crypto_rank_indices(&layer).len(), 2);
        assert_eq!(aux.index_at(1.5, 0.2), Some(1));
        assert_eq!(aux.index_at(4.5, 0.2), None);
    }
}
