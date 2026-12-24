//! Low-level chunk, property, keyframe and parameter builders for in-code
//! After Effects project construction.

use crate::tree::{Body, Chunk, LIST_ID};

use crate::build_config::Timebase;

pub(super) fn data(id: &[u8; 4], bytes: impl Into<Vec<u8>>) -> Chunk {
    Chunk::data(*id, bytes)
}

pub(super) fn list(list_type: &[u8; 4], children: Vec<Chunk>) -> Chunk {
    Chunk::list(*list_type, children)
}

pub(super) fn nested(id: &[u8; 4], children: Vec<Chunk>) -> Chunk {
    Chunk {
        id: *id,
        body: Body::Chunks(children),
        pad: None,
    }
}

pub(super) fn opaque_list(list_type: &[u8; 4], data: Vec<u8>) -> Chunk {
    let pad = ((data.len() + 4) % 2 == 1).then_some(0);
    Chunk {
        id: LIST_ID,
        body: Body::OpaqueList {
            list_type: *list_type,
            data,
        },
        pad,
    }
}

pub(super) fn text(id: &[u8; 4], value: &str) -> Chunk {
    data(id, value.as_bytes().to_vec())
}

pub(super) fn tdmn(name: &str) -> Chunk {
    let mut bytes = name.as_bytes().to_vec();
    bytes.resize(40, 0);
    data(b"tdmn", bytes)
}

pub(super) fn tdsn(name: &str) -> Chunk {
    nested(b"tdsn", vec![text(b"Utf8", name)])
}

pub(super) fn fnam(name: &str) -> Chunk {
    nested(b"fnam", vec![text(b"Utf8", name)])
}

pub(super) fn tdgp(entries: Vec<(&str, Chunk)>, extra: Vec<Chunk>) -> Chunk {
    tdgp_named(None, entries, extra)
}

pub(super) fn tdgp_children(name: Option<&str>, children: Vec<Chunk>) -> Chunk {
    let mut out = vec![
        data(b"tdsb", vec![0, 0, 0, 1]),
        tdsn(name.unwrap_or("-_0_/-")),
    ];
    out.extend(children);
    out.push(tdmn("ADBE Group End"));
    list(b"tdgp", out)
}

pub(super) fn tdgp_named(
    name: Option<&str>,
    entries: Vec<(&str, Chunk)>,
    extra: Vec<Chunk>,
) -> Chunk {
    let mut children = vec![
        data(b"tdsb", vec![0, 0, 0, 1]),
        tdsn(name.unwrap_or("-_0_/-")),
    ];
    for (name, node) in entries {
        children.push(tdmn(name));
        children.push(node);
    }
    children.extend(extra);
    children.push(tdmn("ADBE Group End"));
    list(b"tdgp", children)
}

pub(super) fn tdgp_root(entries: Vec<(&str, Chunk)>, extra: Vec<Chunk>) -> Chunk {
    let mut children = vec![data(b"tdsb", vec![0, 0, 0, 1]), tdsn("")];
    for (name, node) in entries {
        children.push(tdmn(name));
        children.push(node);
    }
    children.extend(extra);
    children.push(tdmn("ADBE Group End"));
    list(b"tdgp", children)
}

fn fixed_i32(value: f64) -> i32 {
    (value * 65536.0)
        .round()
        .clamp(f64::from(i32::MIN), f64::from(i32::MAX)) as i32
}

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub(super) enum PropKind {
    Scalar,
    Spatial,
    VectorSpatial,
    LegacySpatial,
    CameraSpatial,
    Color,
    Bool,
}

fn tdb4_bytes(
    kind: PropKind,
    dims: usize,
    animated: bool,
    timebase: &Timebase,
    expression: Option<&str>,
) -> Vec<u8> {
    let mut header = vec![0u8; 124];
    header[0..2].copy_from_slice(&0xdb99u16.to_be_bytes());
    header[2..4].copy_from_slice(&(dims.max(1) as u16).to_be_bytes());
    header[12..16].copy_from_slice(&timebase.internal_timebase().to_be_bytes());
    header[16..24].copy_from_slice(&0.0001f64.to_be_bytes());
    for at in [24usize, 32, 40, 48] {
        header[at..at + 8].copy_from_slice(&1.0f64.to_be_bytes());
    }
    match (kind, animated) {
        (PropKind::Scalar, false) => {
            header[5] = 1;
            header[8..10].copy_from_slice(&1u16.to_be_bytes());
            header[10] = 0xff;
            header[11] = 0xff;
            header[59] = 8;
            header[60] = 9;
        }
        (PropKind::Scalar, true) => {
            header[5] = 0;
            header[8..10].copy_from_slice(&1u16.to_be_bytes());
            header[10] = 0xff;
            header[11] = 0xff;
            header[59] = 8;
            header[60] = 9;
            header[68] = 1;
        }
        (PropKind::Bool, _) => {
            header[5] = if animated { 0 } else { 1 };
            header[8..10].copy_from_slice(&0xffffu16.to_be_bytes());
            header[10] = 0;
            header[11] = 4;
            header[59] = 4;
            header[60] = 4;
            header[68] = u8::from(animated);
        }
        (PropKind::Color, false) => {
            header[5] = 7;
            header[8..10].copy_from_slice(&2u16.to_be_bytes());
            header[10] = 0xff;
            header[11] = 0xff;
            header[59] = 1;
            header[60] = 1;
            header[79] = 1;
        }
        (PropKind::Color, true) => {
            header[5] = 6;
            header[6..8].copy_from_slice(&1u16.to_be_bytes());
            header[8..10].copy_from_slice(&2u16.to_be_bytes());
            header[10] = 0xff;
            header[11] = 0xff;
            header[59] = 1;
            header[60] = 1;
            header[68] = 1;
        }
        (PropKind::Spatial, false) => {
            header[5] = 15;
            header[6..8].copy_from_slice(&3u16.to_be_bytes());
            header[8..10].copy_from_slice(&0xffffu16.to_be_bytes());
            header[10] = 0xff;
            header[11] = 0xff;
            header[59] = 8;
            header[60] = 9;
            header[76] = 3;
            header[77] = 3;
            header[79] = 1;
            header[119] = 1;
        }
        (PropKind::Spatial, true) => {
            header[5] = 14;
            header[6..8].copy_from_slice(&3u16.to_be_bytes());
            header[8..10].copy_from_slice(&0xffffu16.to_be_bytes());
            header[10] = 0xff;
            header[11] = 0xff;
            header[59] = 8;
            header[60] = 9;
            header[68] = 1;
        }
        (PropKind::VectorSpatial, false) => {
            header[5] = 15;
            header[6..8].copy_from_slice(&3u16.to_be_bytes());
            header[8..10].copy_from_slice(&0xffffu16.to_be_bytes());
            header[10] = 0xff;
            header[11] = 0xff;
            header[59] = 8;
            header[60] = 9;
            header[79] = 1;
        }
        (PropKind::VectorSpatial, true) => {
            header[5] = 14;
            header[6..8].copy_from_slice(&3u16.to_be_bytes());
            header[8..10].copy_from_slice(&0xffffu16.to_be_bytes());
            header[10] = 0xff;
            header[11] = 0xff;
            header[59] = 8;
            header[60] = 9;
            header[68] = 1;
        }
        (PropKind::CameraSpatial, false) => {
            header[5] = 15;
            header[8..10].copy_from_slice(&0xffffu16.to_be_bytes());
            header[10] = 0xff;
            header[11] = 0xff;
            header[59] = 8;
            header[60] = 9;
            header[79] = 1;
        }
        (PropKind::CameraSpatial, true) => {
            header[5] = 14;
            header[8..10].copy_from_slice(&0xffffu16.to_be_bytes());
            header[10] = 0xff;
            header[11] = 0xff;
            header[59] = 8;
            header[60] = 9;
            header[68] = 1;
        }
        (PropKind::LegacySpatial, false) => {
            header[5] = 9;
            header[8..10].copy_from_slice(&0u16.to_be_bytes());
            header[10] = 0;
            header[11] = 2;
            header[59] = 8;
            header[60] = 0;
        }
        (PropKind::LegacySpatial, true) => {
            header[5] = 8;
            header[8..10].copy_from_slice(&0u16.to_be_bytes());
            header[10] = 0;
            header[11] = 2;
            header[59] = 8;
            header[60] = 0;
            header[68] = 1;
        }
    }
    if expression.is_some() {
        header[119] = 0;
        header[120] = 1;
    }
    header
}

fn tdsb_bytes(enabled: u8) -> Vec<u8> {
    vec![0, 0, 0, enabled]
}

fn property_bounds(name: Option<&str>) -> Option<(f64, f64)> {
    match name {
        Some("ADBE Opacity" | "ADBE Fill Opacity" | "ADBE Stroke Opacity") => (0.0, 100.0).into(),
        Some("ADBE Scale") => (0.0, 0.0).into(),
        Some("ADBE Vector Rect Size" | "ADBE Vector Ellipse Size" | "ADBE Vector Scale") => {
            (-32000.0, 32000.0).into()
        }
        Some(
            "ADBE Vector Rect Roundness"
            | "ADBE Vector Fill Opacity"
            | "ADBE Vector Stroke Opacity"
            | "ADBE Vector Stroke Width"
            | "ADBE Vector Stroke Miter Limit"
            | "ADBE Vector Group Opacity"
            | "ADBE Mask Opacity"
            | "ADBE Vector Trim Start"
            | "ADBE Vector Trim End"
            | "ADBE Light Cone Feather 2"
            | "ADBE Vector RoundCorner Radius"
            | "ADBE Vector Offset Amount"
            | "ADBE Vector Repeater Copies"
            | "ADBE Vector Repeater Offset",
        ) => (0.0, 100.0).into(),
        Some(
            "ADBE Camera Focus Distance"
            | "ADBE Camera Aperture"
            | "ADBE Camera Blur Level"
            | "ADBE Light Intensity"
            | "ADBE Light Falloff Start"
            | "ADBE Light Falloff Distance"
            | "ADBE Light Shadow Darkness"
            | "ADBE Light Shadow Diffusion"
            | "ADBE Position_0"
            | "ADBE Position_1"
            | "ADBE Position_2",
        ) => (0.0, 0.0).into(),
        Some("ADBE Camera Zoom") => (1.0, 0.0).into(),
        Some("ADBE Mask Feather") => (0.0, 32000.0).into(),
        Some("ADBE Mask Offset") => (-32000.0, 32000.0).into(),
        Some(
            "ADBE Vector Rect Position"
            | "ADBE Vector Ellipse Position"
            | "ADBE Vector Position"
            | "ADBE Vector Anchor"
            | "ADBE Vector Grad Start Pt"
            | "ADBE Vector Grad End Pt",
        ) => None,
        Some("ADBE Vector Grad HiLite Length" | "ADBE Vector Grad HiLite Angle") => {
            (-32000.0, 32000.0).into()
        }
        Some("ADBE Vector Rotation" | "ADBE Vector Trim Offset") => (-360.0, 360.0).into(),
        _ => None,
    }
}

fn static_cdat(values: &[f64], kind: PropKind, dims: usize) -> Vec<u8> {
    let per_dim = match kind {
        PropKind::Spatial
        | PropKind::VectorSpatial
        | PropKind::LegacySpatial
        | PropKind::CameraSpatial
        | PropKind::Color => 3,
        PropKind::Scalar | PropKind::Bool => 5,
    };
    let count = dims.max(1) * per_dim;
    let mut out = Vec::with_capacity(count * 8);
    for index in 0..count {
        let value = values.get(index).copied().unwrap_or(0.0);
        out.extend_from_slice(&value.to_be_bytes());
    }
    out
}

pub(super) fn property_static_kind(
    name: Option<&str>,
    values: &[f64],
    timebase: &Timebase,
    expression: Option<&str>,
    kind: PropKind,
) -> Chunk {
    let dims = if kind == PropKind::Color {
        4
    } else {
        values.len().max(1)
    };
    let header = tdb4_bytes(kind, dims, false, timebase, expression);
    let enabled = if matches!(
        name,
        Some(
            "ADBE Scale"
                | "ADBE Opacity"
                | "ADBE Vector Fill Opacity"
                | "ADBE Vector Stroke Opacity"
        )
    ) {
        3
    } else {
        1
    };
    let mut children = vec![
        data(b"tdsb", tdsb_bytes(enabled)),
        tdsn("-_0_/-"),
        data(b"tdb4", header),
        data(b"cdat", static_cdat(values, kind, dims)),
    ];
    if let Some(expression) = expression {
        children.push(text(b"Utf8", expression));
    }
    if let Some((min, max)) = property_bounds(name) {
        children.push(data(b"tdum", min.to_be_bytes().to_vec()));
        children.push(data(b"tduM", max.to_be_bytes().to_vec()));
    } else if name == Some("ADBE Time Remapping") {
        let max = values
            .iter()
            .copied()
            .filter(|value| value.is_finite())
            .fold(0.0f64, f64::max);
        children.push(data(b"tdum", max.to_be_bytes().to_vec()));
        children.push(data(b"tduM", max.to_be_bytes().to_vec()));
    }
    list(b"tdbs", children)
}

pub(super) fn property_static(
    values: &[f64],
    timebase: &Timebase,
    expression: Option<&str>,
    spatial: bool,
) -> Chunk {
    property_static_named(None, values, timebase, expression, spatial)
}

pub(super) fn property_static_named(
    name: Option<&str>,
    values: &[f64],
    timebase: &Timebase,
    expression: Option<&str>,
    spatial: bool,
) -> Chunk {
    property_static_kind(
        name,
        values,
        timebase,
        expression,
        if spatial {
            PropKind::Spatial
        } else {
            PropKind::Scalar
        },
    )
}

fn ease_value(values: &[f64], index: usize, fallback: f64) -> f64 {
    values.get(index).copied().unwrap_or(fallback)
}

fn key_time_units(time_ms: f64, timebase: &Timebase) -> i32 {
    if time_ms.is_finite() {
        timebase.tick_units(time_ms)
    } else {
        0
    }
}

pub(super) fn property_animated_kind(
    name: Option<&str>,
    keys: &[crate::build_spec::KeyframeSpec],
    defaults: &[f64],
    timebase: &Timebase,
    expression: Option<&str>,
    kind: PropKind,
) -> Chunk {
    let spatial = matches!(
        kind,
        PropKind::Spatial
            | PropKind::VectorSpatial
            | PropKind::LegacySpatial
            | PropKind::CameraSpatial
    );
    let color = kind == PropKind::Color;
    let mut sorted: Vec<&crate::build_spec::KeyframeSpec> = keys.iter().collect();
    sorted.sort_by(|a, b| a.time_ms.total_cmp(&b.time_ms));
    let dims = if color {
        4
    } else {
        sorted
            .iter()
            .map(|key| key.value.len())
            .chain(std::iter::once(defaults.len()))
            .max()
            .unwrap_or(1)
            .max(1)
    };

    let header = tdb4_bytes(kind, dims, true, timebase, expression);
    let record_size = if color {
        152
    } else if spatial {
        56 + 24 * dims
    } else {
        8 + 40 * dims
    };
    let values: Vec<Vec<f64>> = sorted
        .iter()
        .map(|key| {
            (0..dims)
                .map(|dim| {
                    key.value
                        .get(dim)
                        .copied()
                        .or_else(|| defaults.get(dim).copied())
                        .unwrap_or(0.0)
                })
                .collect()
        })
        .collect();

    let mut records = Vec::with_capacity(sorted.len());
    let ease_at = |key: &crate::build_spec::KeyframeSpec| {
        let mut record = vec![0u8; record_size];
        record[0..4].copy_from_slice(&key_time_units(key.time_ms, timebase).to_be_bytes());
        record[4] = interpolation_code(key.in_interpolation);
        record[5] = interpolation_code(key.out_interpolation);
        let mut key_flags = if spatial {
            7u16
        } else if color {
            1
        } else {
            0
        };
        if key.temporal_continuous {
            key_flags |= 0x0008;
        }
        if key.temporal_auto_bezier {
            key_flags |= 0x0010;
        }
        if key.roving {
            key_flags |= 0x0020;
        }
        key_flags |= (u16::from(key.label) & 0x001f) << 6;
        record[6..8].copy_from_slice(&key_flags.to_be_bytes());
        record
    };
    for (index, key) in sorted.iter().enumerate() {
        let value = &values[index];
        let mut record = ease_at(key);
        if spatial {
            let mut spatial_flags = 0u32;
            if key.spatial_continuous {
                spatial_flags |= 1;
            }
            if key.spatial_auto_bezier {
                spatial_flags |= 2;
            }
            record[8..12].copy_from_slice(&spatial_flags.to_be_bytes());
            let segment_length = sorted
                .get(index + 1)
                .map(|_next| {
                    let next_value = &values[index + 1];
                    value
                        .iter()
                        .zip(next_value)
                        .map(|(from, to)| (to - from).powi(2))
                        .sum::<f64>()
                        .sqrt()
                })
                .unwrap_or(0.0);
            record[16..24].copy_from_slice(&segment_length.to_be_bytes());
            record[24..32].copy_from_slice(&ease_value(&key.in_speed, 0, 0.0).to_be_bytes());
            record[32..40].copy_from_slice(&ease_value(&key.in_influence, 0, 0.0).to_be_bytes());
            record[40..48].copy_from_slice(&ease_value(&key.out_speed, 0, 0.0).to_be_bytes());
            record[48..56].copy_from_slice(&ease_value(&key.out_influence, 0, 0.0).to_be_bytes());
            let value_at = 56;
            for (dim, component) in value.iter().enumerate() {
                record[value_at + dim * 8..value_at + dim * 8 + 8]
                    .copy_from_slice(&component.to_be_bytes());
            }
            let tangent_at = value_at + dims * 8;
            for dim in 0..dims {
                let in_tangent = ease_value(&key.in_tangent, dim, 0.0);
                record[tangent_at + dim * 8..tangent_at + dim * 8 + 8]
                    .copy_from_slice(&in_tangent.to_be_bytes());
                let out_tangent = ease_value(&key.out_tangent, dim, 0.0);
                record[tangent_at + dims * 8 + dim * 8..tangent_at + dims * 8 + dim * 8 + 8]
                    .copy_from_slice(&out_tangent.to_be_bytes());
            }
        } else if color {
            // KfColor: unknown(8) + unknown double(8) + four ease doubles +
            // a, r, g, b + eight reserved doubles.
            let at = 8 + 2 * 8;
            record[at..at + 8].copy_from_slice(&ease_value(&key.in_speed, 0, 0.0).to_be_bytes());
            record[at + 8..at + 16]
                .copy_from_slice(&ease_value(&key.in_influence, 0, 0.0).to_be_bytes());
            record[at + 16..at + 24]
                .copy_from_slice(&ease_value(&key.out_speed, 0, 0.0).to_be_bytes());
            record[at + 24..at + 32]
                .copy_from_slice(&ease_value(&key.out_influence, 0, 0.0).to_be_bytes());
            let values_at = 8 + 6 * 8;
            for dim in 0..4 {
                let component = value.get(dim).copied().unwrap_or(0.0);
                record[values_at + dim * 8..values_at + dim * 8 + 8]
                    .copy_from_slice(&component.to_be_bytes());
            }
        } else {
            let block = dims * 8;
            for (dim, component) in value.iter().enumerate() {
                record[8 + dim * 8..8 + dim * 8 + 8].copy_from_slice(&component.to_be_bytes());
            }
            let blocks: [(&Vec<f64>, usize); 4] = [
                (&key.in_speed, 1),
                (&key.in_influence, 2),
                (&key.out_speed, 3),
                (&key.out_influence, 4),
            ];
            for (components, slot) in blocks {
                for dim in 0..dims {
                    let offset = 8 + slot * block + dim * 8;
                    let component = ease_value(components, dim, 0.0);
                    record[offset..offset + 8].copy_from_slice(&component.to_be_bytes());
                }
            }
        }
        records.push(record);
    }

    let key_list = key_list_records(record_size as u32, sorted.len() as u32, records);
    let enabled = if matches!(name, Some("ADBE Scale" | "ADBE Opacity")) {
        3
    } else {
        1
    };
    let mut children = vec![
        data(b"tdsb", tdsb_bytes(enabled)),
        tdsn("-_0_/-"),
        data(b"tdb4", header),
        key_list,
    ];
    if let Some(expression) = expression {
        children.push(text(b"Utf8", expression));
    }
    if let Some((min, max)) = property_bounds(name) {
        children.push(data(b"tdum", min.to_be_bytes().to_vec()));
        children.push(data(b"tduM", max.to_be_bytes().to_vec()));
    } else if name == Some("ADBE Time Remapping") {
        let max = values
            .iter()
            .flatten()
            .chain(defaults.iter())
            .copied()
            .filter(|value| value.is_finite())
            .fold(0.0f64, f64::max);
        children.push(data(b"tdum", max.to_be_bytes().to_vec()));
        children.push(data(b"tduM", max.to_be_bytes().to_vec()));
    }
    list(b"tdbs", children)
}

pub(super) fn property_animated_named(
    name: Option<&str>,
    keys: &[crate::build_spec::KeyframeSpec],
    defaults: &[f64],
    timebase: &Timebase,
    expression: Option<&str>,
    spatial: bool,
) -> Chunk {
    property_animated_kind(
        name,
        keys,
        defaults,
        timebase,
        expression,
        if spatial {
            PropKind::Spatial
        } else {
            PropKind::Scalar
        },
    )
}

pub(super) fn interpolation_code(interpolation: crate::property::Interpolation) -> u8 {
    match interpolation {
        crate::property::Interpolation::Linear | crate::property::Interpolation::Unknown => 1,
        crate::property::Interpolation::Bezier => 2,
        crate::property::Interpolation::Hold => 3,
    }
}

/// A serialised `pard` parameter definition.
pub(super) fn pard(
    kind_code: u32,
    name: &str,
    default: PardDefault,
    min: Option<f64>,
    max: Option<f64>,
) -> Vec<u8> {
    let mut bytes = vec![0u8; 148];
    bytes[12..16].copy_from_slice(&kind_code.to_be_bytes());
    let name_bytes = name.as_bytes();
    let len = name_bytes.len().min(31);
    bytes[16..16 + len].copy_from_slice(&name_bytes[..len]);
    let float_default = match &default {
        PardDefault::Float(v) => *v,
        PardDefault::Int(v) => f64::from(*v),
        PardDefault::Bool(v) => f64::from(u8::from(*v)),
        PardDefault::Fixed(v) => *v,
        _ => 0.0,
    };
    match kind_code {
        0 => {
            let id = match default {
                PardDefault::Layer(id) => id,
                _ => 0,
            };
            bytes[56..60].copy_from_slice(&id.to_be_bytes());
            bytes[128..132].copy_from_slice(&(id as i32).to_be_bytes());
        }
        1 => {
            let value = float_default.round() as i32;
            bytes[56..60].copy_from_slice(&value.to_be_bytes());
            bytes[124..128].copy_from_slice(&(min.unwrap_or(0.0).round() as i32).to_be_bytes());
            bytes[128..132].copy_from_slice(&(max.unwrap_or(0.0).round() as i32).to_be_bytes());
            bytes[132..136].copy_from_slice(&(min.unwrap_or(0.0).round() as i32).to_be_bytes());
            bytes[136..140].copy_from_slice(&(max.unwrap_or(0.0).round() as i32).to_be_bytes());
            bytes[140..144].copy_from_slice(&value.to_be_bytes());
        }
        2 => {
            let fixed = fixed_i32(float_default);
            bytes[56..60].copy_from_slice(&fixed.to_be_bytes());
            let min = min.unwrap_or(0.0);
            let max = max.unwrap_or(1.0);
            bytes[124..128].copy_from_slice(&fixed_i32(min).to_be_bytes());
            bytes[128..132].copy_from_slice(&fixed_i32(max).to_be_bytes());
            bytes[132..136].copy_from_slice(&fixed_i32(min).to_be_bytes());
            bytes[136..140].copy_from_slice(&fixed_i32(max).to_be_bytes());
            bytes[140..144].copy_from_slice(&fixed.to_be_bytes());
        }
        3 => {
            let fixed = fixed_i32(float_default);
            bytes[56..60].copy_from_slice(&fixed.to_be_bytes());
            bytes[60..64].copy_from_slice(&fixed.to_be_bytes());
        }
        4 => {
            let flag = match &default {
                PardDefault::Bool(value) => u32::from(*value),
                _ => u32::from(float_default != 0.0),
            };
            bytes[56..60].copy_from_slice(&flag.to_be_bytes());
            bytes[60] = flag.min(1) as u8;
        }
        5 => {
            let argb = match &default {
                PardDefault::Color(v) => *v,
                _ => [1.0, 1.0, 1.0, 1.0],
            };
            for slot in 0..4 {
                let byte = (argb[slot] * 255.0).round().clamp(0.0, 255.0) as u8;
                bytes[56 + slot] = byte;
                bytes[60 + slot] = byte;
            }
        }
        6 => {
            let point = match &default {
                PardDefault::Point(v) => *v,
                _ => [0.0, 0.0],
            };
            // Legacy readers expect the default at 56/60; AE's real layout
            // keeps the cached point there and the percent default at 68/72.
            bytes[56..60].copy_from_slice(&fixed_i32(point[0]).to_be_bytes());
            bytes[60..64].copy_from_slice(&fixed_i32(point[1]).to_be_bytes());
            bytes[68..72].copy_from_slice(&fixed_i32(point[0]).to_be_bytes());
            bytes[72..76].copy_from_slice(&fixed_i32(point[1]).to_be_bytes());
        }
        7 => {
            let (index, count) = match &default {
                PardDefault::Popup { index, count } => (*index, *count),
                _ => (0, 0),
            };
            bytes[56..60].copy_from_slice(&index.to_be_bytes());
            bytes[60..62].copy_from_slice(&(count as u16).to_be_bytes());
            bytes[62..64].copy_from_slice(&(index as u16).to_be_bytes());
        }
        _ => {}
    }
    if (min.is_some() || max.is_some()) && kind_code == 10 {
        let min = min.unwrap_or(f64::NEG_INFINITY);
        let max = max.unwrap_or(f64::INFINITY);
        bytes[104..108].copy_from_slice(&(min as f32).to_be_bytes());
        bytes[108..112].copy_from_slice(&(max as f32).to_be_bytes());
        bytes[112..116].copy_from_slice(&(min as f32).to_be_bytes());
        bytes[116..120].copy_from_slice(&(max as f32).to_be_bytes());
    }
    if kind_code == 10 {
        bytes[56..64].copy_from_slice(&float_default.to_be_bytes());
        bytes[120..124].copy_from_slice(&(float_default as f32).to_be_bytes());
        bytes[124..126].copy_from_slice(&2u16.to_be_bytes());
    }
    bytes
}

/// The default value encoding of a `pard` parameter definition.
pub(super) enum PardDefault {
    Float(f64),
    Int(i32),
    Bool(bool),
    Fixed(f64),
    Point([f64; 2]),
    Color([f64; 4]),
    Popup { index: u32, count: u32 },
    Layer(u32),
}

pub(super) fn lhd3_bytes_block(
    count: u32,
    item_size: u32,
    item_type_raw: u8,
    block: u32,
) -> Vec<u8> {
    let mut lhd3 = vec![0u8; 52];
    lhd3[0..8].copy_from_slice(&[0x00, 0xd0, 0x0b, 0xee, 0, 0, 0, 0]);
    lhd3[8..12].copy_from_slice(&count.to_be_bytes());
    let blocks = count.div_ceil(block.max(1)).max(1);
    lhd3[12..16].copy_from_slice(&blocks.to_be_bytes());
    lhd3[16..20].copy_from_slice(&item_size.to_be_bytes());
    lhd3[23] = item_type_raw;
    lhd3[24..28].copy_from_slice(&(if block == 1 { blocks } else { 1 }).to_be_bytes());
    lhd3[28..32].copy_from_slice(&(blocks * block).to_be_bytes());
    lhd3
}

pub(super) fn lhd3_bytes(count: u32, item_size: u32, item_type_raw: u8) -> Vec<u8> {
    lhd3_bytes_block(count, item_size, item_type_raw, 4)
}

pub(super) fn gide_chunk() -> Chunk {
    list(
        b"Gide",
        vec![
            data(b"gdta", vec![0u8; 8]),
            list(b"list", vec![data(b"lhd3", lhd3_bytes_block(0, 16, 2, 2))]),
        ],
    )
}

pub(super) fn key_list_records(record_size: u32, count: u32, mut records: Vec<Vec<u8>>) -> Chunk {
    if records.len() < count as usize {
        records.resize_with(count as usize, Vec::new);
    }
    let lhd3 = lhd3_bytes(count, record_size, 4);
    let record_data: Vec<u8> = records
        .into_iter()
        .take(count as usize)
        .flat_map(|mut record| {
            record.resize(record_size as usize, 0);
            record
        })
        .collect();
    list(
        b"list",
        vec![data(b"lhd3", lhd3), data(b"ldat", record_data)],
    )
}
