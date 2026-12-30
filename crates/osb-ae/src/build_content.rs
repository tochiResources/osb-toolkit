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
        ldta[4..6].copy_from_slice(&(u16::from(self.quality)).to_be_bytes());
        ldta[8..12].copy_from_slice(&self.stretch.0.to_be_bytes());
        ldta[108..112].copy_from_slice(&self.stretch.1.to_be_bytes());
        let tick_base = timebase.internal_timebase().max(1);
        let write_time = |buffer: &mut [u8], at: usize, ms: f64| {
            let units = timebase.tick_units(ms);
            buffer[at..at + 4].copy_from_slice(&units.to_be_bytes());
            buffer[at + 4..at + 8].copy_from_slice(&tick_base.to_be_bytes());
        };
        write_time(&mut ldta, 12, self.start_ms);
        write_time(&mut ldta, 20, self.in_ms);
        write_time(&mut ldta, 28, self.out_ms.unwrap_or(duration_ms));
        ldta[59] = if matches!(self.kind, LayerKind::Camera | LayerKind::Light) {
            0
        } else {
            1
        };
        if matches!(self.kind, LayerKind::Camera | LayerKind::Light) {
            ldta[40..44].copy_from_slice(
                &self
                    .source_id
                    .unwrap_or(if self.kind == LayerKind::Light {
                        0xffff_ffff
                    } else {
                        0
                    })
                    .to_be_bytes(),
            );
        } else {
            ldta[40..44].copy_from_slice(&self.source_id.unwrap_or(0).to_be_bytes());
        }
        let mut flags = [0u8; 3];
        if self.guide {
            flags[0] |= 0x02;
        }
        if self.sampling == crate::LayerSamplingMode::Bicubic {
            flags[0] |= 0x40;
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
        ldta[61] = self.label;
        let name = self.name.as_bytes();
        let len = name.len().min(31);
        ldta[64..64 + len].copy_from_slice(&name[..len]);
        ldta[99] = self.blend_mode;
        if let Some(matte) = self.track_matte {
            ldta[107] = matte.code();
            ldta[160..164].copy_from_slice(&matte.layer_id.to_be_bytes());
        }
        ldta[131] = match self.kind {
            LayerKind::Light => 1,
            LayerKind::Camera => 2,
            LayerKind::Text => 3,
            LayerKind::Shape => 4,
            _ => 0,
        };
        ldta[132..136].copy_from_slice(&self.parent_id.unwrap_or(0).to_be_bytes());
        if self.kind == LayerKind::Light {
            ldta[4..6].copy_from_slice(&0u16.to_be_bytes());
            ldta[139] = self
                .light
                .as_ref()
                .map_or(0, |light| light.kind.code() as u8);
        }
        if self.kind == LayerKind::Camera {
            ldta[4..6].copy_from_slice(&0u16.to_be_bytes());
        }
        ldta
    }

    fn transform_group(&self, timebase: &Timebase) -> Chunk {
        let prop = |name: &str,
                    values: &[f64],
                    keys: &[crate::build_spec::KeyframeSpec],
                    expr: Option<&str>,
                    kind: PropKind| {
            if keys.is_empty() {
                property_static_kind(Some(name), values, timebase, expr, kind)
            } else {
                property_animated_kind(Some(name), keys, values, timebase, expr, kind)
            }
        };
        // An unlinked Scale (`tdsb` 0x2001, as After Effects saves it).
        let scale_prop = |mut chunk: Chunk| {
            if self.transform.scale_unconstrained {
                set_tdsb(&mut chunk, 0x2001);
            }
            chunk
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
        let scale_values: Vec<f64> = self
            .transform
            .scale_percent
            .iter()
            .map(|value| *value / 100.0)
            .collect();
        let scale_keys: Vec<crate::build_spec::KeyframeSpec> = self
            .transform
            .scale_keys
            .iter()
            .map(|key| {
                let mut key = key.clone();
                for value in &mut key.value {
                    *value /= 100.0;
                }
                for value in &mut key.in_speed {
                    *value /= 100.0;
                }
                for value in &mut key.out_speed {
                    *value /= 100.0;
                }
                for value in &mut key.in_tangent {
                    *value /= 100.0;
                }
                for value in &mut key.out_tangent {
                    *value /= 100.0;
                }
                key
            })
            .collect();
        let opacity_keys: Vec<crate::build_spec::KeyframeSpec> = self
            .transform
            .opacity_keys
            .iter()
            .map(|key| {
                let mut key = key.clone();
                for value in &mut key.value {
                    *value /= 100.0;
                }
                for value in &mut key.in_speed {
                    *value /= 100.0;
                }
                for value in &mut key.out_speed {
                    *value /= 100.0;
                }
                for value in &mut key.in_tangent {
                    *value /= 100.0;
                }
                for value in &mut key.out_tangent {
                    *value /= 100.0;
                }
                key
            })
            .collect();
        let spatial_kind = if matches!(self.kind, LayerKind::Camera | LayerKind::Light) {
            PropKind::CameraSpatial
        } else {
            PropKind::Spatial
        };
        if matches!(self.kind, LayerKind::Camera | LayerKind::Light) {
            let anchor = match &self.kind {
                LayerKind::Camera => self
                    .camera
                    .as_ref()
                    .map_or([0.0, 0.0, 0.0], |camera| camera.point_of_interest),
                _ => [0.0, 0.0, 0.0],
            };
            let entries = vec![
                (
                    "ADBE Anchor Point",
                    prop(
                        "ADBE Anchor Point",
                        &anchor,
                        &[],
                        None,
                        PropKind::CameraSpatial,
                    ),
                ),
                (
                    "ADBE Position",
                    prop(
                        "ADBE Position",
                        &position,
                        &self.transform.position_keys,
                        self.transform.position_expression.as_deref(),
                        PropKind::CameraSpatial,
                    ),
                ),
                (
                    "ADBE Position_0",
                    prop("ADBE Position_0", &[0.0], &[], None, PropKind::Scalar),
                ),
                (
                    "ADBE Position_1",
                    prop("ADBE Position_1", &[0.0], &[], None, PropKind::Scalar),
                ),
                (
                    "ADBE Position_2",
                    prop("ADBE Position_2", &[0.0], &[], None, PropKind::Scalar),
                ),
                (
                    "ADBE Scale",
                    scale_prop(prop(
                        "ADBE Scale",
                        &scale_values,
                        &scale_keys,
                        self.transform.scale_expression.as_deref(),
                        PropKind::Scalar,
                    )),
                ),
                (
                    "ADBE Rotate Z",
                    prop(
                        "ADBE Rotate Z",
                        &[self.transform.rotation],
                        &self.transform.rotation_keys,
                        self.transform.rotation_expression.as_deref(),
                        PropKind::Scalar,
                    ),
                ),
                (
                    "ADBE Opacity",
                    prop(
                        "ADBE Opacity",
                        &[self.transform.opacity / 100.0],
                        &opacity_keys,
                        self.transform.opacity_expression.as_deref(),
                        PropKind::Scalar,
                    ),
                ),
                (
                    "ADBE Envir Appear in Reflect",
                    prop(
                        "ADBE Envir Appear in Reflect",
                        &[1.0],
                        &[],
                        None,
                        PropKind::Bool,
                    ),
                ),
            ];
            return tdgp(entries, vec![]);
        }
        let entries = vec![
            (
                "ADBE Position",
                prop(
                    "ADBE Position",
                    &position,
                    &self.transform.position_keys,
                    self.transform.position_expression.as_deref(),
                    spatial_kind,
                ),
            ),
            (
                "ADBE Anchor Point",
                prop(
                    "ADBE Anchor Point",
                    &self.transform.anchor_fraction,
                    &self.transform.anchor_keys,
                    self.transform.anchor_expression.as_deref(),
                    spatial_kind,
                ),
            ),
            (
                "ADBE Scale",
                scale_prop(prop(
                    "ADBE Scale",
                    &scale_values,
                    &scale_keys,
                    self.transform.scale_expression.as_deref(),
                    PropKind::Scalar,
                )),
            ),
            (
                "ADBE Rotate Z",
                prop(
                    "ADBE Rotate Z",
                    &[self.transform.rotation],
                    &self.transform.rotation_keys,
                    self.transform.rotation_expression.as_deref(),
                    PropKind::Scalar,
                ),
            ),
            (
                "ADBE Opacity",
                prop(
                    "ADBE Opacity",
                    &[self.transform.opacity / 100.0],
                    &opacity_keys,
                    self.transform.opacity_expression.as_deref(),
                    PropKind::Scalar,
                ),
            ),
        ];
        tdgp(entries, vec![])
    }

    fn camera_options_chunk(&self, timebase: &Timebase) -> Option<Chunk> {
        let camera = self.camera.as_ref()?;
        let prop = |name: &str, values: &[f64], kind: PropKind| {
            property_static_kind(Some(name), values, timebase, None, kind)
        };
        let mut entries = vec![(
            "ADBE Camera Zoom",
            prop("ADBE Camera Zoom", &[camera.zoom], PropKind::Scalar),
        )];
        entries.push((
            "ADBE Camera Depth of Field",
            prop(
                "ADBE Camera Depth of Field",
                &[f64::from(camera.depth_of_field)],
                PropKind::Bool,
            ),
        ));
        if let Some(value) = camera.focus_distance {
            entries.push((
                "ADBE Camera Focus Distance",
                prop("ADBE Camera Focus Distance", &[value], PropKind::Scalar),
            ));
        }
        if let Some(value) = camera.aperture {
            entries.push((
                "ADBE Camera Aperture",
                prop("ADBE Camera Aperture", &[value], PropKind::Scalar),
            ));
        }
        if let Some(value) = camera.blur_level {
            entries.push((
                "ADBE Camera Blur Level",
                prop("ADBE Camera Blur Level", &[value], PropKind::Scalar),
            ));
        }
        Some(tdgp(entries, vec![]))
    }

    fn mask_path_property(&self, mask: &MaskSpec, timebase: &Timebase) -> Chunk {
        let mut header = vec![0u8; 124];
        header[0..2].copy_from_slice(&0xdb99u16.to_be_bytes());
        header[2..4].copy_from_slice(&1u16.to_be_bytes());
        header[5] = 7;
        header[6..8].copy_from_slice(&1u16.to_be_bytes());
        header[8..10].copy_from_slice(&2u16.to_be_bytes());
        header[10] = 0;
        header[11] = 7;
        header[12..16].copy_from_slice(&timebase.internal_timebase().to_be_bytes());
        header[16..24].copy_from_slice(&0.0001f64.to_be_bytes());
        for at in [24usize, 32, 40, 48] {
            header[at..at + 8].copy_from_slice(&1.0f64.to_be_bytes());
        }
        header[57] = 1;
        header[59] = 8;
        header[79] = 1;
        let tdbs = list(
            b"tdbs",
            vec![
                data(b"tdsb", vec![0, 0, 0, 1]),
                tdsn("-_0_/-"),
                data(b"tdb4", header),
                data(b"cdat", vec![0, 0, 0, 0]),
            ],
        );
        list(b"om-s", vec![tdbs, list(b"omks", vec![mask.path.chunk()])])
    }

    fn mask_parade_chunk(&self, timebase: &Timebase) -> Chunk {
        let mut children = Vec::new();
        for (index, mask) in self.masks.iter().enumerate() {
            let mut mkif = vec![0u8; 48];
            mkif[0] = u8::from(mask.inverted);
            mkif[1] = 0; // unlocked
            mkif[2] = 0; // motion blur: same as layer
            mkif[3] = 0; // smooth feather falloff
            mkif[6..8].copy_from_slice(&(mask.mode.code() as u16).to_be_bytes());
            mkif[8..12].copy_from_slice(&((index + 1) as u32).to_be_bytes());
            let oms = self.mask_path_property(mask, timebase);
            const MASK_COLORS: [[u8; 3]; 8] = [
                [30, 64, 30],
                [181, 56, 56],
                [228, 216, 76],
                [169, 203, 199],
                [229, 188, 201],
                [169, 169, 202],
                [231, 193, 158],
                [179, 199, 179],
            ];
            let color = MASK_COLORS[index % MASK_COLORS.len()];
            mkif[45..48].copy_from_slice(&color);
            let atom = tdgp_named(
                Some(&mask.name),
                vec![
                    ("ADBE Mask Shape", oms),
                    (
                        "ADBE Mask Feather",
                        property_static_kind(
                            Some("ADBE Mask Feather"),
                            &mask.feather,
                            timebase,
                            None,
                            PropKind::Scalar,
                        ),
                    ),
                    (
                        "ADBE Mask Opacity",
                        property_static_kind(
                            Some("ADBE Mask Opacity"),
                            &[mask.opacity_percent / 100.0],
                            timebase,
                            None,
                            PropKind::Scalar,
                        ),
                    ),
                    (
                        "ADBE Mask Offset",
                        property_static_kind(
                            Some("ADBE Mask Offset"),
                            &[mask.expansion],
                            timebase,
                            None,
                            PropKind::Scalar,
                        ),
                    ),
                ],
                vec![],
            );
            children.push(tdmn("ADBE Mask Atom"));
            children.push(data(b"mkif", mkif));
            children.push(atom);
        }
        tdgp_children(None, children)
    }

    fn effects_parade_chunk(
        &self,
        timebase: &Timebase,
        project_definitions: &[crate::build_text_effects::EffectDefinition],
    ) -> Option<Chunk> {
        if self.effects.is_empty() {
            return None;
        }
        let mut children = Vec::new();
        for effect in &self.effects {
            children.push(tdmn(&effect.match_name));
            children.push(effect.chunk_with_project(timebase, project_definitions));
        }
        Some(tdgp_children(None, children))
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
        Some(tdgp_children(None, styles))
    }

    fn light_group_chunk(&self, timebase: &Timebase) -> Option<Chunk> {
        let light = self.light.as_ref()?;
        let prop = |name: &str, values: &[f64], kind: PropKind| {
            property_static_kind(Some(name), values, timebase, None, kind)
        };
        Some(tdgp(
            vec![
                (
                    "ADBE Light Intensity",
                    prop("ADBE Light Intensity", &[light.intensity], PropKind::Scalar),
                ),
                (
                    "ADBE Light Color",
                    prop("ADBE Light Color", &light.color, PropKind::Color),
                ),
                (
                    "ADBE Light Cone Angle",
                    prop("ADBE Light Cone Angle", &[90.0], PropKind::Scalar),
                ),
                (
                    "ADBE Light Cone Feather 2",
                    prop("ADBE Light Cone Feather 2", &[50.0], PropKind::Scalar),
                ),
                (
                    "ADBE Light Falloff Type",
                    prop(
                        "ADBE Light Falloff Type",
                        &[f64::from(light.kind != LightKind::Parallel)],
                        PropKind::Bool,
                    ),
                ),
                (
                    "ADBE Light Falloff Start",
                    prop(
                        "ADBE Light Falloff Start",
                        &[light.radius],
                        PropKind::Scalar,
                    ),
                ),
                (
                    "ADBE Light Falloff Distance",
                    prop(
                        "ADBE Light Falloff Distance",
                        &[light.falloff],
                        PropKind::Scalar,
                    ),
                ),
                (
                    "ADBE Casts Shadows",
                    prop(
                        "ADBE Casts Shadows",
                        &[f64::from(light.casts_shadows)],
                        PropKind::Bool,
                    ),
                ),
                (
                    "ADBE Light Shadow Darkness",
                    prop(
                        "ADBE Light Shadow Darkness",
                        &[light.shadow_darkness],
                        PropKind::Scalar,
                    ),
                ),
                (
                    "ADBE Light Shadow Diffusion",
                    prop(
                        "ADBE Light Shadow Diffusion",
                        &[light.shadow_diffusion],
                        PropKind::Scalar,
                    ),
                ),
            ],
            vec![],
        ))
    }

    fn root_group(
        &self,
        timebase: &Timebase,
        project_definitions: &[crate::build_text_effects::EffectDefinition],
    ) -> Chunk {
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
            entries.push(("ADBE Text Properties", text.text_group_chunk(timebase)));
        }
        if let Some(animators) = text_animators_chunk(&self.text_animators, timebase) {
            entries.push(("ADBE Text Animators", animators));
        }
        if let Some(effects) = self.effects_parade_chunk(timebase, project_definitions) {
            entries.push(("ADBE Effect Parade", effects));
        }
        if let Some(styles) = self.layer_styles_chunk(timebase) {
            entries.push(("ADBE Layer Styles", styles));
        }
        if let Some(light) = self.light_group_chunk(timebase) {
            entries.push(("ADBE Light Options Group", light));
        }
        if let Some(camera) = self.camera_options_chunk(timebase) {
            entries.push(("ADBE Camera Options Group", camera));
        }
        if matches!(
            self.kind,
            LayerKind::Av | LayerKind::Shape | LayerKind::Text
        ) {
            if self.layer_styles.is_empty() {
                entries.push(("ADBE Layer Styles", tdgp(vec![], vec![])));
            }
            if self.kind == LayerKind::Av {
                entries.push(("ADBE Plane Options Group", tdgp(vec![], vec![])));
            }
            entries.push(("ADBE Extrsn Options Group", tdgp(vec![], vec![])));
            entries.push(("ADBE Material Options Group", tdgp(vec![], vec![])));
            entries.push(("ADBE Audio Group", tdgp(vec![], vec![])));
            if self.kind == LayerKind::Av {
                entries.push(("ADBE Data Group", tdgp(vec![], vec![])));
            }
            entries.push(("ADBE Layer Sets", tdgp(vec![], vec![])));
        }
        for prop in &self.extra_properties {
            entries.push((prop.name.as_str(), prop.chunk(timebase)));
        }
        // After Effects reads layer markers only as the root group's first
        // property, announced by `tdmn "ADBE Marker"` like every other one.
        if let Some(markers) = markers_chunk(&self.markers, timebase) {
            entries.insert(0, (MARKER_MATCH_NAME, markers));
        }
        tdgp_root(entries, Vec::new())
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
    project_definitions: &[crate::build_text_effects::EffectDefinition],
) -> AeResult<Chunk> {
    if layer.id == 0 {
        return Err(AeError::Malformed("layer id 0 is reserved".into()));
    }
    if layer.kind == LayerKind::Shape && layer.shape_groups.is_empty() {
        // A shape layer without groups is valid but unusual; keep it.
    }
    let mut children = vec![
        data(b"ldta", layer.header(timebase, duration_ms)),
        text(b"Utf8", &layer.name),
        layer.root_group(timebase, project_definitions),
        gide_chunk(),
    ];
    let _ = &mut children;
    Ok(list(b"Layr", children))
}

/// The match name After Effects puts before a marker stream (`mrst`).
pub(crate) const MARKER_MATCH_NAME: &str = "ADBE Marker";

pub(crate) fn markers_chunk(markers: &[MarkerSpec], timebase: &Timebase) -> Option<Chunk> {
    if markers.is_empty() {
        return None;
    }
    let mut times = Vec::new();
    let mut records = Vec::with_capacity(markers.len());
    for marker in markers {
        let units = timebase.tick_units(marker.time_ms);
        let mut record = vec![0u8; 16];
        record[0..4].copy_from_slice(&units.to_be_bytes());
        record[4] = 3;
        record[5] = 3;
        times.push(record);
        let duration_units = timebase.tick_units(marker.duration_ms).max(0) as u32;
        let mut header = vec![0u8; 20];
        // 4 = Event, After Effects' own default for a plain marker.
        let cue_type = if marker.cue_type == 0 {
            4
        } else {
            marker.cue_type
        };
        header[0..4].copy_from_slice(&cue_type.to_be_bytes());
        header[4..8].copy_from_slice(&(marker.cue_params.len() as u32).to_be_bytes());
        header[8..12].copy_from_slice(&duration_units.to_be_bytes());
        header[12..16].copy_from_slice(&timebase.internal_timebase().to_be_bytes());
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
    let header = tdb4_marker_header(timebase.internal_timebase());
    let lhd3 = lhd3_bytes(records.len() as u32, 16, 4);
    let record_data: Vec<u8> = records.into_iter().flatten().collect();
    list(
        b"tdbs",
        vec![
            data(b"tdsb", vec![0, 0, 0, 1]),
            tdsn("-_0_/-"),
            data(b"tdb4", header),
            list(
                b"list",
                vec![data(b"lhd3", lhd3), data(b"ldat", record_data)],
            ),
        ],
    )
}

/// The marker stream's `tdb4`, as After Effects writes it: one dimension,
/// the `0.0001` / `1.0` block, and the `00 01 00 08` stream flags.
fn tdb4_marker_header(internal_timebase: u32) -> Vec<u8> {
    let mut header = vec![0u8; 124];
    header[0..2].copy_from_slice(&0xdb99u16.to_be_bytes());
    header[2..4].copy_from_slice(&1u16.to_be_bytes());
    header[8..10].copy_from_slice(&1u16.to_be_bytes());
    header[10..12].copy_from_slice(&4u16.to_be_bytes());
    header[12..16].copy_from_slice(&internal_timebase.to_be_bytes());
    header[16..24].copy_from_slice(&0.0001f64.to_be_bytes());
    for offset in [24, 32, 40, 48] {
        header[offset..offset + 8].copy_from_slice(&1.0f64.to_be_bytes());
    }
    header[56..60].copy_from_slice(&[0x00, 0x01, 0x00, 0x08]);
    header[68] = 1;
    header
}

pub(crate) use crate::build_text_effects::effect_definitions_chunk;

/// Replace the `tdsb` flags of a property stream chunk (`LIST:tdbs`).
fn set_tdsb(chunk: &mut Chunk, flags: u32) {
    if let crate::tree::Body::List { children, .. } = &mut chunk.body {
        for child in children.iter_mut() {
            if &child.id == b"tdsb" {
                *child = Chunk::data(*b"tdsb", flags.to_be_bytes().to_vec());
                return;
            }
        }
    }
}
