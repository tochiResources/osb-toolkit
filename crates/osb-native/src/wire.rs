//! Binary frame/value transport for the osbTK bridge.
//!
//! Wire values are a compact, typed binary encoding of the JSON data model
//! (null, bool, signed/unsigned integer, f64, UTF-8 string, bytes, sequence and
//! string-keyed map) so the generic dispatch layer no longer needs JSON text.
//! Frames wrap one value with a kind byte (`0` result, `1` progress, `2` error)
//! and a little-endian `u32` payload length.

use serde_json::{Map, Number, Value};

/// Binary protocol version checked by SDKs during bridge initialization.
pub const WIRE_PROTOCOL_VERSION: u32 = 1;
/// Canonical schema/build compatibility tag for the binary bridge.
pub const WIRE_SCHEMA_HASH: &str = "osbtk-wire-v1";

/// The frame format description returned by `Engine.wireProtocol`.
pub const WIRE_FRAME_FORMAT: &str = "kind:u8,len:u32le,payload:wire-value";

/// Binary protocol information returned by the compatibility handshake.
#[derive(Debug, Clone, serde::Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WireProtocolInfo {
    pub version: u32,
    pub schema_hash: &'static str,
    pub frame_format: &'static str,
}

impl WireProtocolInfo {
    pub fn current() -> Self {
        Self {
            version: WIRE_PROTOCOL_VERSION,
            schema_hash: WIRE_SCHEMA_HASH,
            frame_format: WIRE_FRAME_FORMAT,
        }
    }
}

pub const TAG_NULL: u8 = 0;
pub const TAG_FALSE: u8 = 1;
pub const TAG_TRUE: u8 = 2;
pub const TAG_I64: u8 = 3;
pub const TAG_U64: u8 = 4;
pub const TAG_F64: u8 = 5;
pub const TAG_STR: u8 = 6;
pub const TAG_BYTES: u8 = 7;
pub const TAG_ARRAY: u8 = 8;
pub const TAG_MAP: u8 = 9;

pub const FRAME_RESULT: u8 = 0;
pub const FRAME_PROGRESS: u8 = 1;
pub const FRAME_ERROR: u8 = 2;
pub const FRAME_END: u8 = 3;

fn push_len(out: &mut Vec<u8>, len: usize) -> Result<(), String> {
    let len = u32::try_from(len).map_err(|_| "wire value is too large".to_string())?;
    out.extend_from_slice(&len.to_le_bytes());
    Ok(())
}

fn read_len(bytes: &[u8], offset: &mut usize) -> Result<usize, String> {
    let end = offset
        .checked_add(4)
        .ok_or_else(|| "wire offset overflow".to_string())?;
    let slice = bytes
        .get(*offset..end)
        .ok_or_else(|| "truncated wire length".to_string())?;
    *offset = end;
    Ok(u32::from_le_bytes([slice[0], slice[1], slice[2], slice[3]]) as usize)
}

fn read_exact<'a>(bytes: &'a [u8], offset: &mut usize, len: usize) -> Result<&'a [u8], String> {
    let end = offset
        .checked_add(len)
        .ok_or_else(|| "wire offset overflow".to_string())?;
    let slice = bytes
        .get(*offset..end)
        .ok_or_else(|| "truncated wire value".to_string())?;
    *offset = end;
    Ok(slice)
}

/// Encodes one `serde_json::Value` into the compact binary wire format.
pub fn encode_value(value: &Value, out: &mut Vec<u8>) -> Result<(), String> {
    match value {
        Value::Null => out.push(TAG_NULL),
        Value::Bool(false) => out.push(TAG_FALSE),
        Value::Bool(true) => out.push(TAG_TRUE),
        Value::Number(number) => {
            if let Some(value) = number.as_i64() {
                out.push(TAG_I64);
                out.extend_from_slice(&value.to_le_bytes());
            } else if let Some(value) = number.as_u64() {
                out.push(TAG_U64);
                out.extend_from_slice(&value.to_le_bytes());
            } else if let Some(value) = number.as_f64() {
                if !value.is_finite() {
                    out.push(TAG_NULL);
                } else {
                    out.push(TAG_F64);
                    out.extend_from_slice(&value.to_le_bytes());
                }
            } else {
                out.push(TAG_NULL);
            }
        }
        Value::String(text) => {
            out.push(TAG_STR);
            push_len(out, text.len())?;
            out.extend_from_slice(text.as_bytes());
        }
        Value::Array(items) => {
            out.push(TAG_ARRAY);
            push_len(out, items.len())?;
            for item in items {
                encode_value(item, out)?;
            }
        }
        Value::Object(map) => {
            out.push(TAG_MAP);
            push_len(out, map.len())?;
            for (key, item) in map {
                push_len(out, key.len())?;
                out.extend_from_slice(key.as_bytes());
                encode_value(item, out)?;
            }
        }
    }
    Ok(())
}

/// Encodes a value as a standalone byte buffer.
pub fn encode_value_bytes(value: &Value) -> Result<Vec<u8>, String> {
    let mut out = Vec::new();
    encode_value(value, &mut out)?;
    Ok(out)
}

/// Decodes one value from `bytes` starting at `offset`.
pub fn decode_value_at(bytes: &[u8], offset: &mut usize) -> Result<Value, String> {
    let tag = *bytes
        .get(*offset)
        .ok_or_else(|| "truncated wire value tag".to_string())?;
    *offset += 1;
    match tag {
        TAG_NULL => Ok(Value::Null),
        TAG_FALSE => Ok(Value::Bool(false)),
        TAG_TRUE => Ok(Value::Bool(true)),
        TAG_I64 => {
            let slice = read_exact(bytes, offset, 8)?;
            let value = i64::from_le_bytes(slice.try_into().unwrap());
            Ok(Value::Number(Number::from(value)))
        }
        TAG_U64 => {
            let slice = read_exact(bytes, offset, 8)?;
            let value = u64::from_le_bytes(slice.try_into().unwrap());
            Ok(Value::Number(Number::from(value)))
        }
        TAG_F64 => {
            let slice = read_exact(bytes, offset, 8)?;
            let value = f64::from_le_bytes(slice.try_into().unwrap());
            Ok(Number::from_f64(value).map_or(Value::Null, Value::Number))
        }
        TAG_STR => {
            let len = read_len(bytes, offset)?;
            let slice = read_exact(bytes, offset, len)?;
            let text = std::str::from_utf8(slice).map_err(|error| error.to_string())?;
            Ok(Value::String(text.to_string()))
        }
        TAG_BYTES => {
            let len = read_len(bytes, offset)?;
            let slice = read_exact(bytes, offset, len)?;
            Ok(Value::Array(
                slice
                    .iter()
                    .map(|byte| Value::Number(Number::from(*byte)))
                    .collect(),
            ))
        }
        TAG_ARRAY => {
            let len = read_len(bytes, offset)?;
            let mut out = Vec::with_capacity(len.min(1_000_000));
            for _ in 0..len {
                out.push(decode_value_at(bytes, offset)?);
            }
            Ok(Value::Array(out))
        }
        TAG_MAP => {
            let len = read_len(bytes, offset)?;
            let mut out = Map::with_capacity(len.min(1_000_000));
            for _ in 0..len {
                let key_len = read_len(bytes, offset)?;
                let key_slice = read_exact(bytes, offset, key_len)?;
                let key = std::str::from_utf8(key_slice)
                    .map_err(|error| error.to_string())?
                    .to_string();
                out.insert(key, decode_value_at(bytes, offset)?);
            }
            Ok(Value::Object(out))
        }
        other => Err(format!("unknown wire value tag: {other}")),
    }
}

/// Decodes one complete wire value from `bytes`, rejecting trailing data.
pub fn decode_value(bytes: &[u8]) -> Result<Value, String> {
    let mut offset = 0usize;
    let value = decode_value_at(bytes, &mut offset)?;
    if offset != bytes.len() {
        return Err(format!(
            "wire value has {} trailing byte(s)",
            bytes.len() - offset
        ));
    }
    Ok(value)
}

/// Wraps an already encoded payload in a frame header.
pub fn encode_frame_payload(kind: u8, payload: &[u8]) -> Result<Vec<u8>, String> {
    let mut out = Vec::with_capacity(5 + payload.len());
    out.push(kind);
    push_len(&mut out, payload.len())?;
    out.extend_from_slice(payload);
    Ok(out)
}

/// Encodes a value as one frame.
pub fn encode_frame(kind: u8, value: &Value) -> Result<Vec<u8>, String> {
    let payload = encode_value_bytes(value)?;
    encode_frame_payload(kind, &payload)
}

/// Appends one encoded value frame to an output buffer.
pub fn push_frame(out: &mut Vec<u8>, kind: u8, value: &Value) -> Result<(), String> {
    let frame = encode_frame(kind, value)?;
    out.extend_from_slice(&frame);
    Ok(())
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn round_trips_values() {
        let value = serde_json::json!({
            "s": "héllo",
            "i": -42,
            "u": 42u64,
            "f": 1.5,
            "b": true,
            "n": null,
            "a": [1, "two", false]
        });
        let encoded = encode_value_bytes(&value).unwrap();
        assert_eq!(decode_value(&encoded).unwrap(), value);
    }

    #[test]
    fn matches_cross_language_conformance_vector() {
        let value = serde_json::json!({
            "a": [1, "x", true, null],
            "b": -2,
            "c": 1.5
        });
        let encoded = encode_value_bytes(&value).unwrap();
        let hex: String = encoded.iter().map(|byte| format!("{byte:02x}")).collect();
        assert_eq!(
            hex,
            "0903000000010000006108040000000301000000000000000601000000780200010000006203feffffffffffffff010000006305000000000000f83f"
        );
        assert_eq!(decode_value(&encoded).unwrap(), value);
    }

    #[test]
    fn decodes_frames() {
        let mut frames = Vec::new();
        push_frame(
            &mut frames,
            FRAME_PROGRESS,
            &serde_json::json!({"phase": "x"}),
        )
        .unwrap();
        push_frame(&mut frames, FRAME_RESULT, &serde_json::json!({"ok": true})).unwrap();
        let first_end = 5 + u32::from_le_bytes(frames[1..5].try_into().unwrap()) as usize;
        assert_eq!(frames[0], FRAME_PROGRESS);
        let first = decode_value(&frames[5..first_end]).unwrap();
        assert_eq!(first["phase"], "x");
        assert_eq!(frames[first_end], FRAME_RESULT);
        let offset = first_end + 5;
        let second = decode_value(&frames[offset..]).unwrap();
        assert_eq!(second["ok"], true);
    }
}
