//! In-code After Effects document construction.
//!
//! [`DocumentBuilder`] assembles a lossless [`AeDocument`](crate::AeDocument)
//! from project settings, folders, compositions, footage, layers and their
//! structural content (properties, masks, shapes, text, effects, layer styles,
//! markers, cameras and lights). The resulting tree writes to binary `.aep`
//! and inverse `.aepx` XML through the same strict writers as parsed files.

use crate::error::AeResult;
use crate::report::AeReport;
use crate::tree::{AepFile, Chunk};
use crate::AeDocument;

use crate::build_chunks::*;
use crate::build_config::{nhed_bytes, version_word};
pub use crate::build_config::{IccProfile, ProjectConfig, Timebase};
use crate::build_content::{effect_definitions_chunk, layer_chunk};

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
        }
    }
}

impl CompositionSpec {
    fn header(&self) -> Vec<u8> {
        let mut cdta = vec![0u8; 204];
        cdta[4..8].copy_from_slice(&self.timebase.frame_duration.to_be_bytes());
        cdta[8..12].copy_from_slice(&self.timebase.timescale.to_be_bytes());
        cdta[28..32].copy_from_slice(&self.timebase.units(self.work_area_start_ms).to_be_bytes());
        let work_end = self
            .work_area_end_ms
            .map(|ms| self.timebase.units(ms) as u32)
            .unwrap_or(u32::MAX);
        cdta[36..40].copy_from_slice(&work_end.to_be_bytes());
        let duration_units = self.timebase.units(self.duration_ms).max(0) as u32;
        cdta[44..48].copy_from_slice(&duration_units.to_be_bytes());
        cdta[48..52].copy_from_slice(&self.timebase.timescale.to_be_bytes());
        cdta[52..55].copy_from_slice(&self.background);
        if self.motion_blur {
            cdta[139] |= 0x08;
        }
        cdta[140..142].copy_from_slice(&self.width.to_be_bytes());
        cdta[142..144].copy_from_slice(&self.height.to_be_bytes());
        cdta[144..148].copy_from_slice(&self.pixel_aspect.0.to_be_bytes());
        cdta[148..152].copy_from_slice(&self.pixel_aspect.1.to_be_bytes());
        let fixed = (self.timebase.timescale << 16) | (self.timebase.frame_duration & 0xffff);
        cdta[156..160].copy_from_slice(&fixed.to_be_bytes());
        if let Some(ms) = self.display_start_ms {
            let (num, den) = self.timebase.paired_rational(ms);
            cdta[164..168].copy_from_slice(&(num as u32).to_be_bytes());
            cdta[168..172].copy_from_slice(&den.to_be_bytes());
        }
        cdta[172..176].copy_from_slice(&(self.shutter_angle.round() as u32).to_be_bytes());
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

    fn sspc(&self) -> Vec<u8> {
        let mut sspc = vec![0u8; 220];
        let file_type = self.file_type.as_bytes();
        let len = file_type.len().min(4);
        sspc[22..22 + len].copy_from_slice(&file_type[..len]);
        sspc[30..34].copy_from_slice(&self.width.to_be_bytes());
        sspc[34..38].copy_from_slice(&self.height.to_be_bytes());
        if let Some((num, den)) = self.duration {
            sspc[38..42].copy_from_slice(&num.to_be_bytes());
            sspc[42..46].copy_from_slice(&den.to_be_bytes());
        }
        sspc[56..60].copy_from_slice(&self.native_frame_rate.to_be_bytes());
        sspc[60..64].copy_from_slice(&self.bits_per_pixel.to_be_bytes());
        if let Some(rate) = self.conform_frame_rate {
            sspc[146..150].copy_from_slice(&rate.to_be_bytes());
        }
        if let Some(rate) = self.audio_sample_rate {
            sspc[160..168].copy_from_slice(&rate.to_be_bytes());
        }
        if let Some(sequence) = &self.sequence {
            sspc[172..176].copy_from_slice(&sequence.start.to_be_bytes());
            sspc[176..180].copy_from_slice(&sequence.end.to_be_bytes());
            sspc[180..184].copy_from_slice(&sequence.digits.to_be_bytes());
        }
        sspc[208..212].copy_from_slice(&self.file_size.to_be_bytes());
        sspc
    }

    fn opti(&self) -> Vec<u8> {
        if let Some(argb) = self.solid_argb {
            let mut opti = vec![0u8; 602];
            opti[..4].copy_from_slice(b"Soli");
            for (slot, value) in argb.iter().enumerate() {
                opti[10 + slot * 4..14 + slot * 4].copy_from_slice(&value.to_be_bytes());
            }
            if let Some(name) = &self.name {
                let bytes = name.as_bytes();
                let len = bytes.len().min(255);
                opti[26..26 + len].copy_from_slice(&bytes[..len]);
            }
            return opti;
        }
        let mut opti = vec![0u8; 602];
        if let Some(psd) = &self.psd_layer {
            opti.resize(602.max(344 + psd.name.len() + 1), 0);
            opti[..4].copy_from_slice(b"8BPS");
            opti[14..18].copy_from_slice(&(psd.index as i32).to_be_bytes());
            opti[32..36].copy_from_slice(&psd.document[0].to_le_bytes());
            opti[36..40].copy_from_slice(&psd.document[1].to_le_bytes());
            for (slot, value) in psd.bounds.iter().enumerate() {
                opti[78 + slot * 4..82 + slot * 4].copy_from_slice(&value.to_le_bytes());
            }
            let bytes = psd.name.as_bytes();
            opti[344..344 + bytes.len()].copy_from_slice(bytes);
            return opti;
        }
        if let Some(name) = &self.name {
            let bytes = name.as_bytes();
            let len = bytes.len().min(255);
            opti[58..58 + len].copy_from_slice(&bytes[..len]);
        }
        opti
    }

    fn pin_chunk(&self) -> Chunk {
        let mut children = vec![data(b"sspc", self.sspc())];
        if !self.path.is_empty() || self.sequence.is_some() {
            let alias = alias_json(&self.path, self.sequence.is_some());
            children.push(list(b"Als2", vec![data(b"alas", alias.into_bytes())]));
            if let Some(sequence) = &self.sequence {
                if sequence.files.is_empty() {
                    children.push(text(b"Utf8", &sequence.prefix));
                    children.push(text(b"Utf8", &sequence.suffix));
                } else {
                    let mut files = vec![data(
                        b"StVS",
                        (sequence.files.len() as u32).to_le_bytes().to_vec(),
                    )];
                    for file in &sequence.files {
                        files.push(text(b"Utf8", file));
                    }
                    children.push(list(b"StVc", files));
                }
            } else if !self.path.is_empty() {
                let base = self
                    .path
                    .rsplit(['/', '\\'])
                    .next()
                    .unwrap_or(self.path.as_str());
                children.push(text(b"Utf8", base));
            }
        }
        children.push(data(b"opti", self.opti()));
        list(b"Pin ", children)
    }
}

fn alias_json(path: &str, sequence: bool) -> String {
    let escaped = path.replace('\\', "\\\\").replace('"', "\\\"");
    format!(
        "{{\"ascendcount_base\":1,\"ascendcount_target\":1,\"fullpath\":\"{escaped}\",\"platform\":1,\"server_name\":\"\",\"server_volume_name\":\"\",\"target_is_folder\":{sequence}}}"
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

    fn item_chunk(&self, item: &ProjectItem) -> AeResult<Chunk> {
        let kind = match &item.content {
            ItemContent::Folder(_) => 1u16,
            ItemContent::Composition(_) => 4u16,
            ItemContent::Footage(_) => 7u16,
        };
        let mut idta = vec![0u8; 60];
        idta[0..2].copy_from_slice(&kind.to_be_bytes());
        idta[16..20].copy_from_slice(&item.id.to_be_bytes());
        idta[58] = item.label;
        let mut children = vec![text(b"Utf8", &item.name), data(b"idta", idta)];
        match &item.content {
            ItemContent::Folder(items) => {
                let mut folder = Vec::with_capacity(items.len());
                for child in items {
                    folder.push(self.item_chunk(child)?);
                }
                children.push(list(b"Sfdr", folder));
            }
            ItemContent::Composition(composition) => {
                children.push(data(b"cdta", composition.header()));
                if let Some((match_name, display_name)) = &composition.renderer {
                    let mut prin = vec![0u8; 96];
                    let name = match_name.as_bytes();
                    let len = name.len().min(31);
                    prin[4..4 + len].copy_from_slice(&name[..len]);
                    let display = display_name.as_bytes();
                    let len = display.len().min(31);
                    prin[52..52 + len].copy_from_slice(&display[..len]);
                    children.push(list(b"PRin", vec![data(b"prin", prin)]));
                }
                for (index, layer) in composition.layers.iter().enumerate() {
                    children.push(layer_chunk(
                        layer,
                        index,
                        &composition.timebase,
                        composition.width,
                        composition.height,
                        composition.duration_ms,
                    )?);
                }
            }
            ItemContent::Footage(footage) => {
                children.push(footage.pin_chunk());
            }
        }
        Ok(list(b"Item", children))
    }

    /// Build the lossless owned document.
    pub fn build(&self) -> AeResult<AeDocument> {
        let mut chunks = Vec::new();
        let word = version_word(self.config.version);
        let mut head = vec![0u8; 8];
        head[4..8].copy_from_slice(&word.to_be_bytes());
        chunks.push(data(b"head", head));
        chunks.push(data(b"svap", word.to_be_bytes().to_vec()));
        chunks.push(data(b"nhed", nhed_bytes(&self.config)?));
        chunks.push(data(
            b"dwga",
            u32::from(self.config.working_gamma_24)
                .to_be_bytes()
                .to_vec(),
        ));
        chunks.push(data(b"lnrp", vec![u8::from(self.config.linearize)]));
        chunks.push(data(b"lnrb", vec![u8::from(self.config.blend_linear)]));
        chunks.push(data(
            b"acer",
            vec![u8::from(self.config.scene_compensation)],
        ));
        chunks.push(list(
            b"ExEn",
            vec![text(b"Utf8", &self.config.expression_engine)],
        ));
        chunks.extend(self.config.working_space.chunks());
        if !self.config.effect_definitions.is_empty() {
            chunks.push(effect_definitions_chunk(&self.config.effect_definitions));
        }
        let mut root_items = Vec::new();
        for item in &self.items {
            root_items.push(self.item_chunk(item)?);
        }
        chunks.push(list(b"Fold", root_items));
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
    default_layer_styles, CameraSpec, LayerKind, LayerSpec, LayerStyleSpec, LightKind, LightSpec,
    MarkerSpec, MaskMode, MaskSpec, PropertySpec, TrackMatteSpec, TransformSpec,
};
pub use crate::build_text_effects::{
    EffectDefinition, EffectInstance, EffectParamDefault, EffectParamDefinition, EffectParamKind,
    EffectParamValue, TextAnimatorSpec, TextDocumentSpec,
};
