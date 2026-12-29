//! In-code After Effects document construction.
//!
//! [`DocumentBuilder`] assembles a lossless [`AeDocument`](crate::AeDocument)
//! from project settings, folders, compositions, footage, layers and their
//! structural content (properties, masks, shapes, text, effects, layer styles,
//! markers, cameras and lights). The resulting tree writes to binary `.aep`
//! and inverse `.aepx` XML through the same strict writers as parsed files.

use crate::error::AeResult;
use crate::report::AeReport;
use crate::tree::{AepFile, Body, Chunk};
use crate::AeDocument;

use crate::build_chunks::*;
use crate::build_config::{head_bytes, nhed_bytes, nnhd_bytes, svap_bytes};
pub use crate::build_config::{IccProfile, ProjectConfig, Timebase};
use crate::build_content::{effect_definitions_chunk, layer_chunk, markers_chunk};

/// A project panel item.
#[derive(Debug, Clone)]
pub struct ProjectItem {
    pub id: u32,
    pub name: String,
    pub label: u8,
    pub content: ItemContent,
}

/// The contents of a project panel item.
#[derive(Debug, Clone)]
pub enum ItemContent {
    Folder(Vec<ProjectItem>),
    Composition(CompositionSpec),
    Footage(FootageSpec),
}

impl ProjectItem {
    pub fn folder(id: u32, name: impl Into<String>, children: Vec<ProjectItem>) -> Self {
        ProjectItem {
            id,
            name: name.into(),
            label: 0,
            content: ItemContent::Folder(children),
        }
    }

    pub fn composition(id: u32, name: impl Into<String>, composition: CompositionSpec) -> Self {
        ProjectItem {
            id,
            name: name.into(),
            label: 0,
            content: ItemContent::Composition(composition),
        }
    }

    pub fn footage(id: u32, name: impl Into<String>, footage: FootageSpec) -> Self {
        ProjectItem {
            id,
            name: name.into(),
            label: 0,
            content: ItemContent::Footage(footage),
        }
    }
}

/// A composition's structural header and layers.
#[derive(Debug, Clone)]
pub struct CompositionSpec {
    pub width: u16,
    pub height: u16,
    pub timebase: Timebase,
    pub duration_ms: f64,
    pub work_area_start_ms: f64,
    pub work_area_end_ms: Option<f64>,
    pub background: [u8; 3],
    pub motion_blur: bool,
    pub shutter_angle: f64,
    pub pixel_aspect: (u32, u32),
    pub display_start_ms: Option<f64>,
    pub renderer: Option<(String, String)>,
    pub layers: Vec<LayerSpec>,
    /// Composition markers (stored on the comp's `SecL` marker pseudo-layer).
    pub markers: Vec<MarkerSpec>,
}

impl Default for CompositionSpec {
    fn default() -> Self {
        let timebase = Timebase::from_frame_rate(30.0).expect("30 fps is valid");
        CompositionSpec {
            width: 1920,
            height: 1080,
            timebase,
            duration_ms: 10_000.0,
            work_area_start_ms: 0.0,
            work_area_end_ms: None,
            background: [0, 0, 0],
            motion_blur: false,
            shutter_angle: 180.0,
            pixel_aspect: (1, 1),
            display_start_ms: Some(0.0),
            renderer: None,
            layers: Vec::new(),
            markers: Vec::new(),
        }
    }
}

impl CompositionSpec {
    fn header(&self) -> Vec<u8> {
        let mut cdta = vec![0u8; 204];
        cdta[0..2].copy_from_slice(&1u16.to_be_bytes());
        cdta[2..4].copy_from_slice(&1u16.to_be_bytes());
        let (internal, upf) = self.timebase.frame_grid();
        cdta[5..7].copy_from_slice(&((upf / 256).min(0xffff) as u16).to_be_bytes());
        cdta[7] = (upf % 256) as u8;
        cdta[8..12].copy_from_slice(&internal.to_be_bytes());
        cdta[16..20].copy_from_slice(&600u32.to_be_bytes());
        let tick = |ms: f64| {
            (ms / 1000.0 * f64::from(internal))
                .round()
                .clamp(0.0, f64::from(u32::MAX)) as u32
        };
        cdta[20..24].copy_from_slice(&0u32.to_be_bytes());
        cdta[24..28].copy_from_slice(&600u32.to_be_bytes());
        if self.work_area_start_ms == 0.0 {
            cdta[28..32].copy_from_slice(&0u32.to_be_bytes());
            cdta[32..36].copy_from_slice(&600u32.to_be_bytes());
        } else {
            cdta[28..32].copy_from_slice(&tick(self.work_area_start_ms).to_be_bytes());
            cdta[32..36].copy_from_slice(&internal.max(1).to_be_bytes());
        }
        match self.work_area_end_ms {
            Some(ms) => {
                cdta[36..40].copy_from_slice(&tick(ms).to_be_bytes());
                cdta[40..44].copy_from_slice(&internal.max(1).to_be_bytes());
            }
            None => {
                cdta[36..40].copy_from_slice(&u32::MAX.to_be_bytes());
                cdta[40..44].copy_from_slice(&600u32.to_be_bytes());
            }
        }
        let duration_units = tick(self.duration_ms);
        cdta[44..48].copy_from_slice(&duration_units.to_be_bytes());
        cdta[48..52].copy_from_slice(&internal.to_be_bytes());
        cdta[52..55].copy_from_slice(&self.background);
        if self.motion_blur {
            cdta[139] |= 0x08;
        }
        cdta[140..142].copy_from_slice(&self.width.to_be_bytes());
        cdta[142..144].copy_from_slice(&self.height.to_be_bytes());
        cdta[144..148].copy_from_slice(&self.pixel_aspect.0.to_be_bytes());
        cdta[148..152].copy_from_slice(&self.pixel_aspect.1.to_be_bytes());
        let fps_fixed = (self.timebase.frame_rate() * 65536.0).round() as u32;
        cdta[156..160].copy_from_slice(&fps_fixed.to_be_bytes());
        if let Some(ms) = self.display_start_ms {
            let num = (ms * 1000.0).round() as i32;
            cdta[164..168].copy_from_slice(&num.to_be_bytes());
            cdta[168..172].copy_from_slice(&1_000_000u32.to_be_bytes());
        }
        cdta[174..176].copy_from_slice(
            &(self.shutter_angle.round().clamp(0.0, 65535.0) as u16).to_be_bytes(),
        );
        cdta[176..180].copy_from_slice(&360u32.to_be_bytes());
        cdta[180..184].copy_from_slice(&0i32.to_be_bytes());
        cdta[184..188].copy_from_slice(&360u32.to_be_bytes());
        cdta[196..200].copy_from_slice(&128i32.to_be_bytes());
        cdta[200..204].copy_from_slice(&16i32.to_be_bytes());
        cdta
    }
}

/// An image sequence or PSD layer shown by a footage item.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct SequenceSpec {
    pub prefix: String,
    pub suffix: String,
    pub start: u32,
    pub end: u32,
    pub digits: u32,
    pub files: Vec<String>,
}

/// A Photoshop layer reference stored inside `opti`.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct PsdLayerSpec {
    pub index: u32,
    pub name: String,
    pub bounds: [i32; 4],
    pub document: [u32; 2],
}

/// A footage item's source details.
#[derive(Debug, Clone)]
pub struct FootageSpec {
    pub file_type: String,
    pub width: u32,
    pub height: u32,
    pub path: String,
    pub name: Option<String>,
    pub native_frame_rate: u32,
    /// Fractional frame-rate part in 1/65536 units, matching `sspc`.
    pub native_frame_fraction: u16,
    pub bits_per_pixel: u32,
    pub file_size: u32,
    pub audio_sample_rate: Option<f64>,
    pub duration: Option<(u32, u32)>,
    pub conform_frame_rate: Option<u32>,
    pub sequence: Option<SequenceSpec>,
    pub solid_argb: Option<[f32; 4]>,
    pub psd_layer: Option<PsdLayerSpec>,
}

impl FootageSpec {
    pub fn image(path: impl Into<String>, width: u32, height: u32) -> Self {
        FootageSpec {
            file_type: "png!".to_string(),
            width,
            height,
            path: path.into(),
            name: None,
            native_frame_rate: 0,
            native_frame_fraction: 0,
            bits_per_pixel: 32,
            file_size: 0,
            audio_sample_rate: None,
            duration: None,
            conform_frame_rate: None,
            sequence: None,
            solid_argb: None,
            psd_layer: None,
        }
    }

    pub fn solid(name: impl Into<String>, width: u32, height: u32, argb: [f32; 4]) -> Self {
        let name = name.into();
        FootageSpec {
            file_type: "Soli".to_string(),
            width,
            height,
            path: String::new(),
            name: Some(name),
            native_frame_rate: 0,
            native_frame_fraction: 0,
            bits_per_pixel: 32,
            file_size: 0,
            audio_sample_rate: None,
            duration: None,
            conform_frame_rate: None,
            sequence: None,
            solid_argb: Some(argb),
            psd_layer: None,
        }
    }

    fn is_solid(&self) -> bool {
        self.solid_argb.is_some()
    }

    fn is_audio(&self) -> bool {
        self.width == 0
            && (self.audio_sample_rate.is_some()
                || matches!(
                    self.file_type.as_str(),
                    "MP3A" | "WAVE" | "AIFF" | "AIFC" | "MPEG" | "MP4A"
                ))
    }

    fn is_sequence(&self) -> bool {
        self.sequence.is_some()
    }

    fn sspc(&self) -> Vec<u8> {
        let mut sspc = vec![0u8; 222];
        let file_type = self.file_type.as_bytes();
        let len = file_type.len().min(4);
        sspc[22..22 + len].copy_from_slice(&file_type[..len]);
        sspc[32..34].copy_from_slice(&(self.width.min(0xffff) as u16).to_be_bytes());
        sspc[36..38].copy_from_slice(&(self.height.min(0xffff) as u16).to_be_bytes());
        let (num, den) = if self.is_solid() {
            (0u32, 1u32)
        } else {
            self.duration.unwrap_or((0, 1))
        };
        sspc[38..42].copy_from_slice(&num.to_be_bytes());
        sspc[42..46].copy_from_slice(&den.to_be_bytes());
        sspc[52..54].copy_from_slice(&600u16.to_be_bytes());
        sspc[56..60].copy_from_slice(&self.native_frame_rate.to_be_bytes());
        sspc[60..62].copy_from_slice(&self.native_frame_fraction.to_be_bytes());
        let depth = if self.is_solid() {
            0i16
        } else {
            self.bits_per_pixel.min(0x7fff) as i16
        };
        sspc[62..64].copy_from_slice(&depth.to_be_bytes());
        if !self.is_solid() {
            sspc[64..66].copy_from_slice(&[1, 1]);
            sspc[79] = 1;
            if let Some(sequence) = &self.sequence {
                // Native After Effects image-sequence flags. The item's alias
                // points at the first frame while the folder is the target.
                sspc[114] = 0x08;
                sspc[168..172].copy_from_slice(&2u32.to_be_bytes());
                sspc[172..176].copy_from_slice(&sequence.start.to_be_bytes());
                sspc[176..180].copy_from_slice(&sequence.end.to_be_bytes());
                sspc[180..184].copy_from_slice(&sequence.digits.to_be_bytes());
                sspc[184..188].copy_from_slice(&[u8::from(sequence.digits > 1), 0, 1, 1]);
            } else if self.is_audio() {
                sspc[112] = 0x08;
                sspc[115] = u8::from(matches!(self.file_type.as_str(), "MP3A" | "MP4A" | "MPEG"));
                sspc[159] = 0x08;
            }
            if !self.is_sequence() {
                sspc[199] = 1;
                sspc[200..202].copy_from_slice(&[0x00, 0x02]);
            }
        } else {
            sspc[105] = 1;
            sspc[109] = 1;
            sspc[134] = 1;
        }
        if self.is_audio() {
            // 3 = no alpha channel interpreted for audio footage.
            sspc[73] = 3;
        }
        if let Some(rate) = self.audio_sample_rate {
            sspc[96..98].copy_from_slice(&3u16.to_be_bytes());
            sspc[98..100].copy_from_slice(&4u16.to_be_bytes());
            sspc[100..102].copy_from_slice(&2u16.to_be_bytes());
            sspc[160..168].copy_from_slice(&rate.to_be_bytes());
        }
        let native_rate =
            f64::from(self.native_frame_rate) + f64::from(self.native_frame_fraction) / 65536.0;
        let effective_rate = self
            .conform_frame_rate
            .map(f64::from)
            .unwrap_or(native_rate);
        let display_fixed = (effective_rate * 65536.0).round() as u64;
        let display_int = ((display_fixed >> 16) & 0xffff) as u16;
        let display_frac = (display_fixed & 0xffff) as u16;
        if let Some(rate) = self.conform_frame_rate {
            sspc[148..150].copy_from_slice(&(rate.min(0xffff) as u16).to_be_bytes());
            sspc[150..152].copy_from_slice(&0u16.to_be_bytes());
        }
        sspc[152..154].copy_from_slice(&display_int.to_be_bytes());
        sspc[154..156].copy_from_slice(&display_frac.to_be_bytes());
        sspc[125] = 0x0c;
        sspc[126..130].copy_from_slice(&1u32.to_be_bytes());
        sspc[136..140].copy_from_slice(&1u32.to_be_bytes());
        sspc[140..144].copy_from_slice(&1u32.to_be_bytes());
        let layer_id = self
            .psd_layer
            .as_ref()
            .map_or(0xffff_ffffu32, |psd| psd.index);
        let layer_index = self
            .psd_layer
            .as_ref()
            .map_or(0xffff_ffffu32, |psd| psd.index);
        sspc[188..192].copy_from_slice(&layer_id.to_be_bytes());
        sspc[192..196].copy_from_slice(&layer_index.to_be_bytes());
        sspc[204..212].copy_from_slice(&u64::from(self.file_size).to_be_bytes());
        sspc[212] = 1;
        sspc
    }

    fn opti(&self) -> Vec<u8> {
        if let Some(argb) = self.solid_argb {
            let mut opti = vec![0u8; 282];
            opti[0..4].copy_from_slice(b"Soli");
            opti[4..6].copy_from_slice(&9u16.to_be_bytes());
            opti[6..14].copy_from_slice(&[0x00, 0x00, 0x01, 0x1a, 0x3f, 0x80, 0x00, 0x00]);
            opti[14..18].copy_from_slice(&argb[1].to_be_bytes());
            opti[18..22].copy_from_slice(&argb[2].to_be_bytes());
            opti[22..26].copy_from_slice(&argb[3].to_be_bytes());
            if let Some(name) = &self.name {
                let bytes = name.as_bytes();
                let len = bytes.len().min(255);
                opti[26..26 + len].copy_from_slice(&bytes[..len]);
            }
            return opti;
        }
        if let Some(psd) = &self.psd_layer {
            let mut opti = vec![0u8; 602];
            opti[0..4].copy_from_slice(b"8BPS");
            opti[4..6].copy_from_slice(&265u16.to_be_bytes());
            opti[6..10].copy_from_slice(&602u32.to_be_bytes());
            opti[10] = 0;
            opti[11..14].copy_from_slice(&[0, 1, 1]);
            opti[14..18].copy_from_slice(&psd.index.to_be_bytes());
            opti[18..30].copy_from_slice(b"SPB8\x01\x00\x00\x00\x00\x00\x00\x00");
            opti[30] = 4;
            opti[32..36].copy_from_slice(&psd.document[1].to_le_bytes());
            opti[36..40].copy_from_slice(&psd.document[0].to_le_bytes());
            opti[40] = 8;
            opti[42] = 3;
            opti[48..50].copy_from_slice(&1u16.to_le_bytes());
            for (slot, value) in psd.bounds.iter().enumerate() {
                opti[78 + slot * 4..82 + slot * 4].copy_from_slice(&value.to_le_bytes());
            }
            opti[94] = 4;
            let id = psd.index.to_le_bytes();
            opti[340..344].copy_from_slice(&id);
            let bytes = psd.name.as_bytes();
            let len = bytes.len().min(255);
            opti[344..344 + len].copy_from_slice(&bytes[..len]);
            return opti;
        }
        if self.is_audio() {
            let mut code = [b' '; 4];
            let raw = self.file_type.as_bytes();
            for (slot, byte) in raw.iter().take(4).enumerate() {
                code[slot] = *byte;
            }
            // Adobe's audio importers use MPEG as the importer for MP3/MP4
            // audio, while the media code stays MP3A/MP4A; wave/AIFF reuse
            // their own fourcc.
            let importer = if matches!(&code, b"MP3A" | b"MP4A" | b"MPEO") {
                *b"MPEG"
            } else {
                code
            };
            let mut block = Vec::with_capacity(16);
            block.extend(importer.iter().rev());
            block.extend_from_slice(&[0xff, 0xff, 0xff, 0xff]);
            block.extend_from_slice(&[0u8; 8]);
            let mut opti = Vec::with_capacity(58);
            opti.extend_from_slice(&code);
            opti.extend_from_slice(&[0x00, 0x05]);
            opti.extend_from_slice(&[0x00, 0x00, 0x00, 0x3a]);
            opti.extend_from_slice(&[0u8; 20]);
            opti.extend_from_slice(&block);
            opti.push(1);
            opti.extend_from_slice(&[0u8; 11]);
            return opti;
        }
        if self.is_sequence() && self.file_type == "ZPEG" {
            // After Effects' JPEG option block (58 bytes): the `ZPEG` code, the
            // reversed `JPEG` importer and its `jpeg` format tag.
            let mut opti = Vec::with_capacity(58);
            opti.extend_from_slice(b"ZPEG");
            opti.extend_from_slice(&[0x00, 0x05]);
            opti.extend_from_slice(&[0x00, 0x00, 0x00, 0x3a]);
            opti.extend_from_slice(&[0u8; 20]);
            opti.extend_from_slice(b"GEPJ");
            opti.extend_from_slice(&[0xff, 0xff, 0xff, 0xff]);
            opti.extend_from_slice(b"jpeg");
            opti.extend_from_slice(&[1, 0, 0, 0, 1, 0, 0, 0]);
            opti.extend_from_slice(&[0u8; 8]);
            return opti;
        }
        if self.is_sequence() {
            // Native image-sequence option block (`png!`-style, 322 bytes).
            let mut opti = vec![0u8; 322];
            let file_type = self.file_type.as_bytes();
            let len = file_type.len().min(4);
            opti[0..len].copy_from_slice(&file_type[..len]);
            opti[5] = 1;
            opti[8..10].copy_from_slice(&322u16.to_be_bytes());
            opti[10] = 1;
            opti[17] = 1;
            opti[20..22].copy_from_slice(&(self.width.min(0xffff) as u16).to_be_bytes());
            opti[24..26].copy_from_slice(&(self.height.min(0xffff) as u16).to_be_bytes());
            opti[29] = 8;
            opti[37] = 6;
            opti[49] = 4;
            let row_bytes = self.width.saturating_mul(4).min(0xffff) as u16;
            opti[52..54].copy_from_slice(&row_bytes.to_be_bytes());
            if let Some(name) = &self.name {
                let bytes = name.as_bytes();
                let len = bytes.len().min(322 - 58);
                opti[58..58 + len].copy_from_slice(&bytes[..len]);
            }
            return opti;
        }
        // Still images do not need an option block; After Effects resolves
        // their metadata from the source file itself.
        Vec::new()
    }

    fn guid(&self) -> [u8; 16] {
        let mut hash: u64 = 0xcbf2_9ce4_8422_2325;
        for byte in self
            .path
            .bytes()
            .chain(self.name.as_deref().unwrap_or("").bytes())
        {
            hash ^= u64::from(byte);
            hash = hash.wrapping_mul(0x0000_0100_0000_01b3);
        }
        let mut out = [0u8; 16];
        out[..8].copy_from_slice(&hash.to_be_bytes());
        let second = hash.rotate_left(29) ^ 0x9e37_79b9_7f4a_7c15;
        out[8..].copy_from_slice(&second.to_be_bytes());
        out
    }

    fn pin_chunk(&self) -> Chunk {
        let is_solid = self.is_solid();
        let mut children = vec![data(b"sspc", self.sspc()), text(b"Utf8", "")];
        if !self.path.is_empty() || self.sequence.is_some() {
            // Image sequences alias the containing folder (the prefix/suffix
            // `Utf8` chunks enumerate the frames); a file alias makes After
            // Effects import only the first frame as a still.
            let alias_path = if self.sequence.is_some() {
                self.path
                    .rfind(['/', '\\'])
                    .map_or(self.path.as_str(), |index| &self.path[..index])
            } else {
                self.path.as_str()
            };
            let alias = alias_json(alias_path, self.sequence.is_some());
            children.push(list(b"Als2", vec![data(b"alas", alias.into_bytes())]));
            if let Some(sequence) = &self.sequence {
                // After Effects stores the sequence affixes as two plain
                // strings after the alias; a `StVc` file list is ignored.
                children.push(text(b"Utf8", &sequence.prefix));
                children.push(text(b"Utf8", &sequence.suffix));
            }
        }
        children.push(data(b"opti", self.opti()));
        children.push(data(b"pgui", self.guid().to_vec()));
        let mut clrs = vec![
            data(b"epid", vec![0xff; 16]),
            data(b"apid", vec![0xff; 16]),
            data(b"linl", 2u32.to_le_bytes().to_vec()),
            data(b"embp", vec![1]),
            data(b"ipws", vec![u8::from(is_solid)]),
        ];
        if is_solid {
            clrs.push(data(b"dcui", vec![1]));
            clrs.push(data(b"prgb", vec![1]));
        }
        clrs.extend([
            data(b"Mcsp", vec![1]),
            text(b"Utf8", ""),
            data(b"Ocsp", vec![1]),
            text(b"Utf8", ""),
            data(b"Hdrm", vec![1]),
            text(b"Utf8", "{}"),
        ]);
        children.push(list(b"CLRS", clrs));
        children.push(list(
            b"mnfo",
            vec![
                data(b"strt", [0u32.to_le_bytes(), 1u32.to_le_bytes()].concat()),
                data(b"drop", vec![1]),
            ],
        ));
        children.push(text(b"Utf8", ""));
        list(b"Pin ", children)
    }
}

fn alias_json(path: &str, sequence: bool) -> String {
    let escaped = path.replace('\\', "\\\\").replace('"', "\\\"");
    let ascend = if sequence { 0 } else { 1 };
    format!(
        "{{\"ascendcount_base\":{ascend},\"ascendcount_target\":{ascend},\"fullpath\":\"{escaped}\",\"platform\":1,\"server_name\":\"\",\"server_volume_name\":\"\",\"target_is_folder\":{sequence}}}"
    )
}

/// Build a project document from code.
#[derive(Debug, Clone, Default)]
pub struct DocumentBuilder {
    pub config: ProjectConfig,
    pub items: Vec<ProjectItem>,
}

impl DocumentBuilder {
    pub fn new() -> Self {
        Self::default()
    }

    pub fn config(&mut self, config: ProjectConfig) -> &mut Self {
        self.config = config;
        self
    }

    pub fn add_item(&mut self, item: ProjectItem) -> &mut Self {
        self.items.push(item);
        self
    }

    pub fn add_composition(
        &mut self,
        id: u32,
        name: impl Into<String>,
        composition: CompositionSpec,
    ) -> &mut Self {
        self.add_item(ProjectItem::composition(id, name, composition))
    }

    pub fn add_footage(
        &mut self,
        id: u32,
        name: impl Into<String>,
        footage: FootageSpec,
    ) -> &mut Self {
        self.add_item(ProjectItem::footage(id, name, footage))
    }

    fn item_id_descriptor(kind: u16, id: u32, label: u8, flags17: u8) -> Vec<u8> {
        let mut idta = vec![0u8; 84];
        idta[0..2].copy_from_slice(&kind.to_be_bytes());
        idta[16..20].copy_from_slice(&id.to_be_bytes());
        idta[23] = flags17;
        idta[58] = label;
        idta
    }

    fn id_prefix(id: u32) -> Vec<Chunk> {
        vec![
            data(b"iide", id.to_le_bytes().to_vec()),
            data(b"idpc", vec![0u8; 8]),
        ]
    }

    fn view_septet() -> Vec<Chunk> {
        vec![
            data(b"fvdv", 3u32.to_be_bytes().to_vec()),
            data(b"fiop", vec![0]),
            data(b"ftts", 0u32.to_be_bytes().to_vec()),
            data(b"foac", vec![0]),
            data(b"fiac", vec![0]),
            data(b"fipc", 0i16.to_be_bytes().to_vec()),
            data(b"fifl", 0u32.to_be_bytes().to_vec()),
        ]
    }

    fn layer_view_block() -> Vec<Chunk> {
        let mut out = vec![list(b"Ewst", Vec::new())];
        out.extend(Self::view_septet());
        out.extend(Self::view_septet());
        out
    }

    fn comp_item(
        &self,
        item: &ProjectItem,
        composition: &CompositionSpec,
        next_id: &mut u32,
    ) -> AeResult<Chunk> {
        let file = crate::tree::parse(include_bytes!("../assets/comp_skeleton.aep"))?;
        let fold = file
            .chunks
            .iter()
            .find(|chunk| chunk.list_type() == Some(*b"Fold"))
            .ok_or_else(|| crate::error::AeError::Malformed("template has no Fold".into()))?;
        let mut comp = fold
            .children()
            .iter()
            .find(|chunk| chunk.list_type() == Some(*b"Item"))
            .cloned()
            .ok_or_else(|| crate::error::AeError::Malformed("template has no Item".into()))?;
        let children = match &mut comp.body {
            crate::tree::Body::List { children, .. } => children,
            _ => {
                return Err(crate::error::AeError::Malformed(
                    "template Item is not a list".into(),
                ))
            }
        };
        // Item identity and name.
        if let Some(c) = children.iter_mut().find(|c| &c.id == b"iide") {
            c.body = crate::tree::Body::Data(item.id.to_le_bytes().to_vec());
        }
        if let Some(idx) = children.iter().position(|c| c.id == *b"idta") {
            children[idx] = data(
                b"idta",
                Self::item_id_descriptor(4, item.id, item.label, 0x20),
            );
        }
        if let Some(c) = children.iter_mut().find(|c| &c.id == b"Utf8") {
            c.body = crate::tree::Body::Data(item.name.as_bytes().to_vec());
        }
        if let Some(idx) = children.iter().position(|c| c.id == *b"cdta") {
            children[idx] = data(b"cdta", composition.header());
        }
        if let Some(c) = children.iter_mut().find(|c| &c.id == b"comr") {
            c.body = crate::tree::Body::Data(vec![0]);
        }
        if let Some((match_name, display_name)) = &composition.renderer {
            if let Some(prin_list) = children
                .iter_mut()
                .find(|c| c.list_type() == Some(*b"PRin"))
            {
                if let crate::tree::Body::List {
                    children: principal,
                    ..
                } = &mut prin_list.body
                {
                    for c in principal.iter_mut() {
                        if c.id == *b"prin" {
                            let mut body = vec![0u8; 104];
                            let m = match_name.as_bytes();
                            let ml = m.len().min(47);
                            body[4..4 + ml].copy_from_slice(&m[..ml]);
                            let d = display_name.as_bytes();
                            let dl = d.len().min(47);
                            body[52..52 + dl].copy_from_slice(&d[..dl]);
                            body[103] = 1;
                            c.body = crate::tree::Body::Data(body);
                        } else if c.id == *b"prda" {
                            let mut body = vec![0u8; 12];
                            body[3] = 1;
                            c.body = crate::tree::Body::Data(body);
                        }
                    }
                }
            }
        }
        // Insert real layers after PRin, before the viewer pseudo layers.
        let pins = children
            .iter()
            .position(|c| c.list_type() == Some(*b"PRin"))
            .map(|i| i + 1)
            .unwrap_or(children.len());
        let mut layer_blocks = Vec::new();
        for (index, layer) in composition.layers.iter().enumerate() {
            layer_blocks.push(layer_chunk(
                layer,
                index,
                &composition.timebase,
                composition.width,
                composition.height,
                composition.duration_ms,
                &self.config.effect_definitions,
            )?);
            layer_blocks.extend(Self::layer_view_block());
        }
        children.splice(pins..pins, layer_blocks);
        if let Some(markers) = markers_chunk(&composition.markers, &composition.timebase) {
            Self::insert_comp_markers(children, markers)?;
        }
        // Viewer pseudo-layer ids must not collide with item or user layer ids.
        for c in children.iter_mut() {
            let lt = c.list_type();
            if lt == Some(*b"DLay")
                || lt == Some(*b"SLay")
                || lt == Some(*b"CLay")
                || lt == Some(*b"SecL")
            {
                if let crate::tree::Body::List { children: vc, .. } = &mut c.body {
                    if let Some(ldta) = vc.iter_mut().find(|v| v.id == *b"ldta") {
                        let id = *next_id;
                        *next_id = next_id.saturating_add(1);
                        if let crate::tree::Body::Data(bytes) = &mut ldta.body {
                            if bytes.len() >= 4 {
                                bytes[0..4].copy_from_slice(&id.to_be_bytes());
                            }
                        }
                    }
                }
            }
        }
        Ok(comp)
    }

    /// Put the comp's `mrst` into its `SecL` ("Markers") pseudo-layer, at the end
    /// of the root property group like a layer's markers.
    fn insert_comp_markers(children: &mut [Chunk], markers: Chunk) -> AeResult<()> {
        let malformed = || crate::error::AeError::Malformed("template SecL has no tdgp".into());
        let secl = children
            .iter_mut()
            .find(|c| c.list_type() == Some(*b"SecL"))
            .ok_or_else(malformed)?;
        let crate::tree::Body::List { children: secl, .. } = &mut secl.body else {
            return Err(malformed());
        };
        let root = secl
            .iter_mut()
            .find(|c| c.list_type() == Some(*b"tdgp"))
            .ok_or_else(malformed)?;
        let crate::tree::Body::List { children: root, .. } = &mut root.body else {
            return Err(malformed());
        };
        // First property, after the group's `tdsb`/`tdsn`, announced by its
        // match name: the only place After Effects reads composition markers.
        let at = root
            .iter()
            .position(|c| c.id == *b"tdmn")
            .unwrap_or(root.len().saturating_sub(1));
        root.insert(at, markers);
        root.insert(
            at,
            crate::build_chunks::tdmn(crate::build_content::MARKER_MATCH_NAME),
        );
        Ok(())
    }

    fn build_item(&self, item: &ProjectItem, next_id: &mut u32) -> AeResult<(Chunk, Vec<Chunk>)> {
        match &item.content {
            ItemContent::Folder(items) => {
                let mut children = Self::id_prefix(item.id);
                children.push(data(
                    b"idta",
                    Self::item_id_descriptor(1, item.id, item.label, 0),
                ));
                children.push(text(b"Utf8", &item.name));
                children.push(data(b"sfdt", 1u32.to_be_bytes().to_vec()));
                let mut container = Vec::new();
                for child in items {
                    let (chunk, view) = self.build_item(child, next_id)?;
                    container.push(chunk);
                    container.extend(view);
                }
                children.push(list(b"Sfdr", container));
                Ok((list(b"Item", children), Vec::new()))
            }
            ItemContent::Composition(composition) => {
                let chunk = self.comp_item(item, composition, next_id)?;
                let fee = list(b"FEE ", vec![data(b"ppSn", 0.0f64.to_be_bytes().to_vec())]);
                let mut view = vec![fee];
                view.extend(Self::view_septet());
                Ok((chunk, view))
            }
            ItemContent::Footage(footage) => {
                let flags = if footage.is_audio() {
                    0x04
                } else {
                    0x20 | if !footage.is_solid() && footage.sequence.is_none() {
                        0x10
                    } else {
                        0
                    }
                };
                let mut children = Self::id_prefix(item.id);
                children.push(data(
                    b"idta",
                    Self::item_id_descriptor(7, item.id, item.label, flags),
                ));
                children.push(text(b"Utf8", &item.name));
                children.push(footage.pin_chunk());
                children.push(data(
                    b"ftgi",
                    [
                        0u32.to_be_bytes().as_slice(),
                        1u32.to_be_bytes().as_slice(),
                        0xffff_ffffu32.to_be_bytes().as_slice(),
                        600u32.to_be_bytes().as_slice(),
                    ]
                    .concat(),
                ));
                children.push(text(b"Utf8", ""));
                children.push(gide_chunk());
                Ok((list(b"Item", children), Self::view_septet()))
            }
        }
    }

    fn first_timebase(items: &[ProjectItem]) -> Option<Timebase> {
        for item in items {
            match &item.content {
                ItemContent::Composition(comp) => return Some(comp.timebase),
                ItemContent::Folder(children) => {
                    if let Some(timebase) = Self::first_timebase(children) {
                        return Some(timebase);
                    }
                }
                ItemContent::Footage(_) => {}
            }
        }
        None
    }

    fn max_item_id(items: &[ProjectItem]) -> u32 {
        let mut max = 0u32;
        for item in items {
            max = max.max(item.id);
            if let ItemContent::Folder(children) = &item.content {
                max = max.max(Self::max_item_id(children));
            }
            if let ItemContent::Composition(comp) = &item.content {
                for layer in &comp.layers {
                    max = max.max(layer.id);
                }
            }
        }
        max
    }

    /// Build the lossless owned document.
    pub fn build(&self) -> AeResult<AeDocument> {
        let mut next_id = Self::max_item_id(&self.items).saturating_add(1).max(2);
        let timebase = self.effect_timebase();
        let mut fold_children = vec![Self::fdta()];
        for item in &self.items {
            let (chunk, view) = self.build_item(item, &mut next_id)?;
            fold_children.push(chunk);
            fold_children.extend(view);
        }
        self.finish(fold_children, next_id, timebase)
    }

    /// Build like [`DocumentBuilder::build`], consuming the builder: each
    /// composition is encoded as soon as it is built (an opaque list holding
    /// the bytes [`AeDocument::write_aep`] would write) and its spec is
    /// dropped, so a huge project never holds its specs and a full chunk tree
    /// at once. The document writes the same bytes; its typed view sees the
    /// compositions as opaque.
    pub fn build_compact(mut self) -> AeResult<AeDocument> {
        let mut next_id = Self::max_item_id(&self.items).saturating_add(1).max(2);
        let timebase = self.effect_timebase();
        let items = std::mem::take(&mut self.items);
        let mut fold_children = vec![Self::fdta()];
        for item in items {
            let (chunk, view) = self.build_item_compact(item, &mut next_id)?;
            fold_children.push(chunk);
            fold_children.extend(view);
        }
        self.finish(fold_children, next_id, timebase)
    }

    fn build_item_compact(
        &self,
        item: ProjectItem,
        next_id: &mut u32,
    ) -> AeResult<(Chunk, Vec<Chunk>)> {
        match item.content {
            ItemContent::Folder(items) => {
                let (chunk, view) = self.build_item(
                    &ProjectItem {
                        content: ItemContent::Folder(Vec::new()),
                        ..item
                    },
                    next_id,
                )?;
                // Refill the (empty) `Sfdr` container with the compacted children.
                let mut chunk = chunk;
                if let Body::List { children, .. } = &mut chunk.body {
                    if let Some(Body::List {
                        children: container,
                        ..
                    }) = children.last_mut().map(|sfdr| &mut sfdr.body)
                    {
                        for child in items {
                            let (child, child_view) = self.build_item_compact(child, next_id)?;
                            container.push(child);
                            container.extend(child_view);
                        }
                    }
                }
                Ok((chunk, view))
            }
            ItemContent::Composition(_) => {
                let (chunk, view) = self.build_item(&item, next_id)?;
                drop(item);
                Ok((crate::tree::compact(chunk)?, view))
            }
            _ => self.build_item(&item, next_id),
        }
    }

    fn fdta() -> Chunk {
        data(b"fdta", {
            let mut bytes = vec![0u8; 10];
            bytes.extend_from_slice(&[0x1f, 0x44, 0x84, 0x00]);
            bytes
        })
    }

    fn effect_timebase(&self) -> Timebase {
        self.items
            .iter()
            .find_map(|item| match &item.content {
                ItemContent::Composition(comp) => Some(comp.timebase),
                ItemContent::Folder(children) => Self::first_timebase(children),
                _ => None,
            })
            .unwrap_or_else(|| Timebase::from_frame_rate(30.0).expect("30 fps"))
    }

    fn finish(
        &self,
        fold_children: Vec<Chunk>,
        next_id: u32,
        timebase: Timebase,
    ) -> AeResult<AeDocument> {
        let effect_definitions = if self.config.effect_definitions.is_empty() {
            None
        } else {
            Some(effect_definitions_chunk(
                &self.config.effect_definitions,
                &timebase,
            ))
        };
        let mut chunks = vec![
            data(b"svap", svap_bytes(&self.config)),
            data(b"head", head_bytes(&self.config, next_id)),
            data(b"nhed", nhed_bytes(&self.config)?),
            data(b"nnhd", nnhd_bytes(&self.config)?),
            data(b"adfr", 48000.0f64.to_be_bytes().to_vec()),
            list(b"Pefl", Vec::new()),
        ];
        if let Some(efdg) = effect_definitions {
            chunks.push(efdg);
        }
        chunks.extend([
            data(b"qtlg", vec![0]),
            list(
                b"gpuG",
                vec![text(b"Utf8", "7ee0ab59-822d-44cc-ac10-16279d041016")],
            ),
            list(
                b"sfnm",
                vec![
                    text(b"Utf8", "Solids"),
                    data(b"sfid", 0u32.to_le_bytes().to_vec()),
                ],
            ),
            data(b"mrid", 0u32.to_le_bytes().to_vec()),
            data(b"acer", vec![u8::from(self.config.scene_compensation)]),
            list(b"CPPl", Vec::new()),
            data(b"cpid", vec![0xff; 16]),
        ]);
        if self.config.blend_linear {
            chunks.push(data(b"lnrb", vec![1]));
        }
        if self.config.linearize {
            chunks.push(data(b"lnrp", vec![1]));
        }
        chunks.extend([
            data(
                b"dwga",
                vec![u8::from(self.config.working_gamma_24), 0, 0, 0],
            ),
            data(b"pcms", vec![1]),
            // 300-nit graphics white and Tetrahedral 3D LUT interpolation.
            text(
                b"Utf8",
                "{\"graphicsWhiteLuminance\":300,\"lutInterpolationMethod\":1}",
            ),
        ]);
        chunks.extend(self.config.working_space.chunks());
        chunks.push(data(b"pdvc", vec![1]));
        chunks.push(text(b"Utf8", "{}"));
        chunks.push(list(
            b"ExEn",
            vec![text(b"Utf8", &self.config.expression_engine)],
        ));
        chunks.push(list(b"Fold", fold_children));
        chunks.push(data(b"wsns", 14i16.to_be_bytes().to_vec()));
        let mut utf16 = Vec::with_capacity(14);
        for unit in "Default".encode_utf16() {
            utf16.extend_from_slice(&unit.to_le_bytes());
        }
        chunks.push(data(b"wsnm", utf16));
        chunks.push(text(b"Utf8", "Default"));
        chunks.push(data(b"fcid", 0u32.to_be_bytes().to_vec()));
        chunks.push(data(b"oacc", 0u16.to_be_bytes().to_vec()));
        chunks.push(list(b"LSIf", vec![data(b"AFsi", vec![0u8; 1872])]));
        let rhed = [
            1u16.to_be_bytes().as_slice(),
            2u16.to_be_bytes().as_slice(),
            0u32.to_be_bytes().as_slice(),
            0u32.to_be_bytes().as_slice(),
            0x03e2_076cu32.to_be_bytes().as_slice(),
            1u32.to_be_bytes().as_slice(),
        ]
        .concat();
        let lr_lhd3 = lhd3_bytes_block(0, 2246, 1, 1);
        chunks.push(list(
            b"LRdr",
            vec![
                data(b"Rhed", rhed),
                data(b"Rout", 0u32.to_be_bytes().to_vec()),
                list(b"list", vec![data(b"lhd3", lr_lhd3)]),
                list(b"LItm", Vec::new()),
                list(b"LSIf", vec![data(b"ARsi", vec![0u8; 1872])]),
            ],
        ));
        Ok(AeDocument::from_file(AepFile {
            chunks,
            trailer: self.config.xmp.clone().unwrap_or_default(),
        }))
    }

    /// Build and serialise the document as binary `.aep` bytes.
    pub fn build_bytes(&self) -> AeResult<Vec<u8>> {
        self.build()?.write_aep()
    }

    /// Build and serialise the document with its write report.
    pub fn build_with_report(&self) -> AeResult<(Vec<u8>, AeReport)> {
        self.build()?.write_aep_with_report()
    }
}

pub use crate::build_shapes::{
    PathSpec, PathVertexSpec, ShapeGeometry, ShapeGroupSpec, ShapeOperator, ShapePaint,
};
pub use crate::build_spec::{
    default_layer_styles, CameraSpec, KeyframeSpec, LayerKind, LayerSpec, LayerStyleSpec,
    LightKind, LightSpec, MarkerSpec, MaskMode, MaskSpec, PropertySpec, TrackMatteSpec,
    TransformSpec,
};
pub use crate::build_text_effects::{
    EffectDefinition, EffectInstance, EffectParamDefault, EffectParamDefinition, EffectParamKind,
    EffectParamValue, TextAnimatorSpec, TextDocumentSpec,
};

#[cfg(test)]
#[path = "build_footage_tests.rs"]
mod footage_tests;
