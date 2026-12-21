//! Layer chunk assembly from builder specifications.

use crate::error::{AeError, AeResult};
use crate::tree::Chunk;

use super::Timebase;
use crate::build_chunks::*;
use crate::build_shapes::shape_groups_chunk;
use crate::build_spec::*;
use crate::build_text_effects::text_animators_chunk;

impl LayerSpec {
    pub fn new(id: u32, name: impl Into<String>) -> Self {
        LayerSpec {
            id,
            name: name.into(),
            ..LayerSpec::default()
        }
    }

    fn header(&self, timebase: &Timebase, duration_ms: f64) -> Vec<u8> {
        let mut ldta = vec![0u8; 164];
        ldta[0..4].copy_from_slice(&self.id.to_be_bytes());
        ldta[5] = self.quality;
        ldta[8..12].copy_from_slice(&self.stretch.0.to_be_bytes());
        ldta[108..112].copy_from_slice(&self.stretch.1.to_be_bytes());
        let write_time = |buffer: &mut [u8], at: usize, ms: f64| {
            let units = timebase.units(ms);
            buffer[at..at + 4].copy_from_slice(&units.to_be_bytes());
            buffer[at + 4..at + 8].copy_from_slice(&timebase.timescale.to_be_bytes());
        };
        write_time(&mut ldta, 12, self.start_ms);
        write_time(&mut ldta, 20, self.in_ms);
        write_time(&mut ldta, 28, self.out_ms.unwrap_or(duration_ms));
        let mut flags = [0u8; 3];
        if self.guide {
            flags[0] |= 0x02;
        }
        if self.adjustment {
            flags[1] |= 0x02;
        }
        if self.three_d {
            flags[1] |= 0x04;
        }
        if self.kind == LayerKind::Null {
            flags[1] |= 0x80;
        }
        if self.solo {
            flags[1] |= 0x08;
        }
        if self.video_enabled {
            flags[2] |= 0x01;
        }
        if self.audio_enabled {
            flags[2] |= 0x02;
        }
        if self.effects_enabled {
            flags[2] |= 0x04;
        }
        if self.motion_blur {
            flags[2] |= 0x08;
        }
        if self.locked {
            flags[2] |= 0x20;
        }
        if self.shy {
            flags[2] |= 0x40;
        }
        if self.collapse_transformations {
            flags[2] |= 0x80;
        }
        if matches!(self.kind, LayerKind::Camera | LayerKind::Light) {
            flags[1] |= 0x40;
        }
        ldta[37..40].copy_from_slice(&flags);
        ldta[40..44].copy_from_slice(&self.source_id.unwrap_or(0).to_be_bytes());
        ldta[61] = self.label;
        let name = self.name.as_bytes();
        let len = name.len().min(31);
        ldta[64..64 + len].copy_from_slice(&name[..len]);
        ldta[99] = self.blend_mode;
        if let Some(matte) = self.track_matte {
            ldta[107] = matte.code();
            ldta[160..164].copy_from_slice(&matte.layer_id.to_be_bytes());
        }
        ldta[128..132].copy_from_slice(
            &match self.kind {
                LayerKind::Light => 1u32,
                LayerKind::Camera => 2,
                LayerKind::Text => 3,
                LayerKind::Shape => 4,
                _ => 0,
            }
            .to_be_bytes(),
        );
        ldta[132..136].copy_from_slice(&self.parent_id.unwrap_or(0).to_be_bytes());
        ldta[136..140].copy_from_slice(
            &self
                .light
                .as_ref()
                .map_or(0, |light| light.kind.code())
                .to_be_bytes(),
        );
        ldta
    }

    fn transform_group(&self, timebase: &Timebase) -> Chunk {
        let prop = |values: &[f64], expr: Option<&str>, spatial: bool| {
            property_static(values, timebase, expr, spatial)
        };
        let position = match self.kind {
            LayerKind::Camera => self
                .camera
                .as_ref()
                .map_or(self.transform.position, |camera| camera.position),
            LayerKind::Light => self
                .light
                .as_ref()
                .map_or(self.transform.position, |light| light.position),
            _ => self.transform.position,
        };
        let mut entries = vec![
            (
                "ADBE Position",
                prop(
                    &position,
                    self.transform.position_expression.as_deref(),
                    true,
                ),
            ),
            (
                "ADBE Anchor Point",
                prop(&self.transform.anchor_fraction, None, true),
            ),
            (
                "ADBE Scale",
                prop(
                    &self.transform.scale_percent.map(|value| value / 100.0),
                    None,
                    false,
                ),
            ),
            (
                "ADBE Rotate Z",
                prop(&[self.transform.rotation], None, false),
            ),
            (
                "ADBE Opacity",
                prop(
                    &[self.transform.opacity / 100.0],
                    self.transform.opacity_expression.as_deref(),
                    false,
                ),
            ),
        ];
        if let Some(camera) = &self.camera {
            entries.push((
                "ADBE Point of Interest",
                prop(&camera.point_of_interest, None, true),
            ));
            entries.push(("ADBE Camera Zoom", prop(&[camera.zoom], None, false)));
            entries.push((
                "ADBE Camera Depth of Field",
                prop(&[f64::from(camera.depth_of_field)], None, false),
            ));
            entries.push((
                "ADBE Camera Auto Focus",
                prop(&[f64::from(camera.auto_focus)], None, false),
            ));
            if let Some(value) = camera.focus_distance {
                entries.push(("ADBE Camera Focus Distance", prop(&[value], None, false)));
            }
            if let Some(value) = camera.aperture {
                entries.push(("ADBE Camera Aperture", prop(&[value], None, false)));
            }
            if let Some(value) = camera.blur_level {
                entries.push(("ADBE Camera Blur Level", prop(&[value], None, false)));
            }
        }
        tdgp(entries, vec![])
    }

    fn mask_parade_chunk(&self, timebase: &Timebase) -> Chunk {
        let mut children = Vec::new();
        for (index, mask) in self.masks.iter().enumerate() {
            let mut mkif = vec![0u8; 16];
            mkif[0] = u8::from(mask.inverted);
            mkif[4..8].copy_from_slice(&mask.mode.code().to_be_bytes());
            mkif[8..12].copy_from_slice(&((index + 1) as u32).to_be_bytes());
            let oms = list(
                b"om-s",
                vec![
                    property_static(&[0.0], timebase, None, false),
                    list(b"omks", vec![mask.path.chunk()]),
                ],
            );
            let atom = tdgp(
                vec![
                    (
                        "ADBE Mask Feather",
                        property_static(&mask.feather, timebase, None, false),
                    ),
                    (
                        "ADBE Mask Opacity",
                        property_static(&[mask.opacity_percent / 100.0], timebase, None, false),
                    ),
                    (
                        "ADBE Mask Offset",
                        property_static(&[mask.expansion], timebase, None, false),
                    ),
                    ("ADBE Mask Shape", oms),
                ],
                vec![tdsn(&mask.name)],
            );
            children.push(tdmn("ADBE Mask Atom"));
            children.push(data(b"mkif", mkif));
            children.push(atom);
        }
        list(b"tdgp", children)
    }

    fn effects_parade_chunk(&self, timebase: &Timebase) -> Option<Chunk> {
        if self.effects.is_empty() {
            return None;
        }
        let mut children = Vec::new();
        for effect in &self.effects {
            children.push(tdmn(&effect.match_name));
            children.push(effect.chunk(timebase));
        }
        Some(list(b"tdgp", children))
    }

    fn layer_styles_chunk(&self, timebase: &Timebase) -> Option<Chunk> {
        if self.layer_styles.is_empty() {
            return None;
        }
        let mut styles = Vec::new();
        for style in &self.layer_styles {
            let entries = style
                .properties
                .iter()
                .map(|prop| (prop.name.as_str(), prop.chunk(timebase)))
                .collect();
            styles.push(tdmn(&style.name));
            styles.push(tdgp(entries, vec![]));
        }
        Some(list(b"tdgp", styles))
    }

    fn light_group_chunk(&self, timebase: &Timebase) -> Option<Chunk> {
        let light = self.light.as_ref()?;
        let prop = |values: &[f64]| property_static(values, timebase, None, false);
        Some(tdgp(
            vec![
                ("ADBE Light Intensity", prop(&[light.intensity])),
                ("ADBE Light Color", prop(&light.color)),
                ("ADBE Light Radius", prop(&[light.radius])),
                ("ADBE Light Falloff", prop(&[light.falloff])),
                (
                    "ADBE Light Casts Shadows",
                    prop(&[f64::from(light.casts_shadows)]),
                ),
                ("ADBE Light Shadow Darkness", prop(&[light.shadow_darkness])),
                (
                    "ADBE Light Shadow Diffusion",
                    prop(&[light.shadow_diffusion]),
                ),
            ],
            vec![],
        ))
    }

    fn root_group(&self, timebase: &Timebase) -> Chunk {
        let mut entries: Vec<(&str, Chunk)> = Vec::new();
        entries.push(("ADBE Transform Group", self.transform_group(timebase)));
        if !self.masks.is_empty() {
            entries.push(("ADBE Mask Parade", self.mask_parade_chunk(timebase)));
        }
        if !self.shape_groups.is_empty() {
            entries.push((
                "ADBE Root Vectors Group",
                shape_groups_chunk(&self.shape_groups, timebase),
            ));
        }
        if let Some(text) = &self.text {
            entries.push(("ADBE Text Properties", text.text_group_chunk()));
        }
        if let Some(animators) = text_animators_chunk(&self.text_animators, timebase) {
            entries.push(("ADBE Text Animators", animators));
        }
        if let Some(effects) = self.effects_parade_chunk(timebase) {
            entries.push(("ADBE Effect Parade", effects));
        }
        if let Some(styles) = self.layer_styles_chunk(timebase) {
            entries.push(("ADBE Layer Styles", styles));
        }
        if let Some(light) = self.light_group_chunk(timebase) {
            entries.push(("ADBE Light Options Group", light));
        }
        let mut extra = Vec::new();
        for prop in &self.extra_properties {
            entries.push((prop.name.as_str(), prop.chunk(timebase)));
        }
        if let Some(markers) = markers_chunk(&self.markers, timebase) {
            extra.push(markers);
        }
        let mut children = Vec::new();
        for (name, node) in entries {
            children.push(tdmn(name));
            children.push(node);
        }
        children.extend(extra);
        list(b"tdgp", children)
    }
}

/// Build a layer `LIST Layr`.
pub(crate) fn layer_chunk(
    layer: &LayerSpec,
    _index: usize,
    timebase: &Timebase,
    _width: u16,
    _height: u16,
    duration_ms: f64,
) -> AeResult<Chunk> {
    if layer.id == 0 {
        return Err(AeError::Malformed("layer id 0 is reserved".into()));
    }
    if layer.kind == LayerKind::Shape && layer.shape_groups.is_empty() {
        // A shape layer without groups is valid but unusual; keep it.
    }
    let mut children = vec![
        text(b"Utf8", &layer.name),
        data(b"ldta", layer.header(timebase, duration_ms)),
        layer.root_group(timebase),
    ];
    // Place layer time remapping as a root property when requested through
    // extra properties; markers were appended to the root group above.
    let _ = &mut children;
    Ok(list(b"Layr", children))
}

fn markers_chunk(markers: &[MarkerSpec], timebase: &Timebase) -> Option<Chunk> {
    if markers.is_empty() {
        return None;
    }
    let mut times = Vec::new();
    let mut records = Vec::with_capacity(markers.len());
    for marker in markers {
        let units = timebase.units(marker.time_ms);
        let mut record = vec![0u8; 16];
        record[0..4].copy_from_slice(&units.to_be_bytes());
        record[4] = 3;
        record[5] = 3;
        times.push(record);
        let duration_units = timebase.units(marker.duration_ms).max(0) as u32;
        let mut header = vec![0u8; 20];
        header[0..4].copy_from_slice(&marker.cue_type.to_be_bytes());
        header[4..8].copy_from_slice(&(marker.cue_params.len() as u32).to_be_bytes());
        header[8..12].copy_from_slice(&duration_units.to_be_bytes());
        header[12..16].copy_from_slice(&timebase.timescale.to_be_bytes());
        header[16] = marker.label;
        let mut nmrd = vec![
            data(b"NmHd", header),
            text(b"Utf8", &marker.comment),
            text(b"Utf8", &marker.chapter),
            text(b"Utf8", &marker.url),
            text(b"Utf8", &marker.frame_target),
            text(b"Utf8", &marker.cue_point_name),
        ];
        for (key, value) in &marker.cue_params {
            nmrd.push(text(b"Utf8", key));
            nmrd.push(text(b"Utf8", value));
        }
        records.push(nmrd);
    }
    let key_records = times;
    let key_list = property_key_list(timebase, key_records);
    let mrky = list(
        b"mrky",
        records
            .into_iter()
            .map(|record| list(b"Nmrd", record))
            .collect(),
    );
    Some(list(b"mrst", vec![key_list, mrky]))
}

fn property_key_list(timebase: &Timebase, records: Vec<Vec<u8>>) -> Chunk {
    let mut header = vec![0u8; 124];
    header[2..4].copy_from_slice(&1u16.to_be_bytes());
    header[12..16].copy_from_slice(&timebase.timescale.to_be_bytes());
    let mut lhd3 = vec![0u8; 52];
    lhd3[8..12].copy_from_slice(&(records.len() as u32).to_be_bytes());
    lhd3[16..20].copy_from_slice(&16u32.to_be_bytes());
    let record_data: Vec<u8> = records.into_iter().flatten().collect();
    list(
        b"tdbs",
        vec![
            data(b"tdb4", header),
            list(
                b"list",
                vec![data(b"lhd3", lhd3), data(b"ldat", record_data)],
            ),
            data(b"tdsb", 1u32.to_be_bytes().to_vec()),
        ],
    )
}

pub(crate) use crate::build_text_effects::effect_definitions_chunk;
