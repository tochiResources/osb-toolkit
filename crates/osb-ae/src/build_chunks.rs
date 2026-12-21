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
    let mut children = Vec::new();
    for (name, node) in entries {
        children.push(tdmn(name));
        children.push(node);
    }
    children.extend(extra);
    list(b"tdgp", children)
}

fn fixed_i32(value: f64) -> i32 {
    (value * 65536.0)
        .round()
        .clamp(f64::from(i32::MIN), f64::from(i32::MAX)) as i32
}

pub(super) fn property_static(
    values: &[f64],
    timebase: &Timebase,
    expression: Option<&str>,
    spatial: bool,
) -> Chunk {
    let mut header = vec![0u8; 124];
    header[2..4].copy_from_slice(&(values.len() as u16).to_be_bytes());
    let mut flags = 0x0001u16;
    if spatial {
        flags |= 0x0008;
    }
    header[4..6].copy_from_slice(&flags.to_be_bytes());
    header[7] = u8::from(spatial);
    header[12..16].copy_from_slice(&timebase.timescale.to_be_bytes());
    if expression.is_some() {
        header[120] = 1;
    }
    let cdat: Vec<u8> = values
        .iter()
        .flat_map(|value| value.to_be_bytes())
        .collect();
    let mut children = vec![
        data(b"tdb4", header),
        data(b"cdat", cdat),
        data(b"tdsb", 1u32.to_be_bytes().to_vec()),
    ];
    if let Some(expression) = expression {
        children.push(text(b"Utf8", expression));
    }
    list(b"tdbs", children)
}

pub(super) fn property_scalar_keys(
    keys: &[(f64, f64)],
    timebase: &Timebase,
    expression: Option<&str>,
) -> Chunk {
    let mut header = vec![0u8; 124];
    header[2..4].copy_from_slice(&1u16.to_be_bytes());
    header[12..16].copy_from_slice(&timebase.timescale.to_be_bytes());
    if expression.is_some() {
        header[120] = 1;
    }
    let mut records = Vec::with_capacity(keys.len() * 48);
    for &(time_ms, value) in keys {
        let mut record = vec![0u8; 48];
        let units = timebase.units(time_ms);
        record[0..4].copy_from_slice(&units.to_be_bytes());
        record[4] = 1;
        record[5] = 1;
        record[8..16].copy_from_slice(&value.to_be_bytes());
        records.extend_from_slice(&record);
    }
    let mut lhd3 = vec![0u8; 52];
    lhd3[8..12].copy_from_slice(&(keys.len() as u32).to_be_bytes());
    lhd3[16..20].copy_from_slice(&48u32.to_be_bytes());
    let mut children = vec![
        data(b"tdb4", header),
        list(b"list", vec![data(b"lhd3", lhd3), data(b"ldat", records)]),
        data(b"tdsb", 1u32.to_be_bytes().to_vec()),
    ];
    if let Some(expression) = expression {
        children.push(text(b"Utf8", expression));
    }
    list(b"tdbs", children)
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
    match default {
        PardDefault::Float(value) => {
            bytes[56..64].copy_from_slice(&value.to_be_bytes());
        }
        PardDefault::Int(value) => {
            bytes[56..60].copy_from_slice(&value.to_be_bytes());
        }
        PardDefault::Bool(value) => {
            bytes[56..60].copy_from_slice(&u32::from(value).to_be_bytes());
        }
        PardDefault::Fixed(value) => {
            bytes[56..60].copy_from_slice(&fixed_i32(value).to_be_bytes());
        }
        PardDefault::Point(point) => {
            bytes[56..60].copy_from_slice(&fixed_i32(point[0]).to_be_bytes());
            bytes[60..64].copy_from_slice(&fixed_i32(point[1]).to_be_bytes());
        }
        PardDefault::Color(argb) => {
            for (slot, value) in argb.iter().enumerate() {
                bytes[56 + slot] = (value * 255.0).round().clamp(0.0, 255.0) as u8;
            }
        }
        PardDefault::Popup { index, count } => {
            bytes[56..60].copy_from_slice(&index.to_be_bytes());
            bytes[60..62].copy_from_slice(&(count as u16).to_be_bytes());
        }
        PardDefault::Layer(id) => {
            bytes[56..60].copy_from_slice(&id.to_be_bytes());
        }
    }
    if let Some(min) = min {
        match kind_code {
            1 => bytes[128..132].copy_from_slice(&(min as i32).to_be_bytes()),
            2 | 3 => bytes[128..132].copy_from_slice(&fixed_i32(min).to_be_bytes()),
            _ => bytes[104..108].copy_from_slice(&(min as f32).to_be_bytes()),
        }
    }
    if let Some(max) = max {
        match kind_code {
            1 => bytes[128..132].copy_from_slice(&(max as i32).to_be_bytes()),
            2 | 3 => bytes[128..132].copy_from_slice(&fixed_i32(max).to_be_bytes()),
            _ => bytes[108..112].copy_from_slice(&(max as f32).to_be_bytes()),
        }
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

pub(super) fn key_list_records(record_size: u32, count: u32, mut records: Vec<Vec<u8>>) -> Chunk {
    if records.len() < count as usize {
        records.resize_with(count as usize, Vec::new);
    }
    let mut lhd3 = vec![0u8; 52];
    lhd3[8..12].copy_from_slice(&count.to_be_bytes());
    lhd3[16..20].copy_from_slice(&record_size.to_be_bytes());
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
