//! Raw binary bridge access for native foreign-function bindings and the Rust
//! SDK client.
//!
//! Requests and responses travel as binary wire frames; the higher-level typed
//! clients encode through the same protocol, and raw consumers can pull frames
//! through [`RawClient`] / [`RawGenerator`].

use serde_json::Value;

/// A result frame: the operation completed with one payload value.
pub const FRAME_RESULT: u8 = 0;
/// A progress frame emitted while an operation runs.
pub const FRAME_PROGRESS: u8 = 1;
/// A transport/protocol error frame.
pub const FRAME_ERROR: u8 = 2;
/// End-of-stream marker returned by a raw session pull.
pub const FRAME_END: u8 = 3;

/// The result of a raw IO bridge request: non-byte metadata JSON plus raw bytes.
pub struct BlobResult {
    /// The JSON metadata response (or an error envelope).
    pub meta: String,
    /// The raw output bytes.
    pub bytes: Vec<u8>,
}

pub(crate) fn split_frame(bytes: &[u8]) -> Result<(u8, &[u8]), String> {
    if bytes.len() < 5 {
        return Err("truncated binary frame header".to_string());
    }
    let length = u32::from_le_bytes([bytes[1], bytes[2], bytes[3], bytes[4]]) as usize;
    let end = 5usize
        .checked_add(length)
        .ok_or_else(|| "binary frame length overflow".to_string())?;
    if bytes.len() < end {
        return Err("truncated binary frame payload".to_string());
    }
    Ok((bytes[0], &bytes[5..end]))
}

/// Runs a stateless binary wire request and returns the framed response bytes.
pub fn exec_binary(request: &[u8]) -> Vec<u8> {
    osb_native::exec_binary(request)
}

/// Runs a binary wire request and forwards raw progress/result frames.
pub fn exec_binary_with_progress(
    request: &[u8],
    on_frame: impl FnMut(&[u8]) + 'static,
) -> Vec<u8> {
    osb_native::exec_binary_with_progress(request, on_frame)
}

/// Opens a raw pull session for a binary wire request.
pub fn call_open(request: &[u8]) -> Vec<u8> {
    osb_native::call_open(request)
}

/// Pulls the next buffered frame from a raw session.
pub fn call_next(session: u32) -> Vec<u8> {
    osb_native::call_next(session)
}

/// Releases a raw session slot.
pub fn call_close(session: u32) -> Vec<u8> {
    osb_native::call_close(session)
}

/// Runs a typed JSON-shaped request through the binary wire transport.
pub fn exec_value_binary(request: &Value) -> Result<Value, String> {
    let encoded = osb_native::encode_wire_value(request)?;
    let response = osb_native::exec_binary(&encoded);
    let (kind, payload) = split_frame(&response)?;
    let value = osb_native::decode_wire_value(payload)?;
    match kind {
        FRAME_RESULT => Ok(value),
        FRAME_ERROR => Err(value
            .get("error")
            .and_then(Value::as_str)
            .unwrap_or("binary bridge error")
            .to_string()),
        other => Err(format!("unexpected binary frame kind: {other}")),
    }
}

/// One pulled raw frame with its kind and encoded wire payload.
#[derive(Clone, Debug, PartialEq, Eq)]
pub struct RawFrame {
    /// The frame kind (`FRAME_RESULT`, `FRAME_PROGRESS`, `FRAME_ERROR`).
    pub kind: u8,
    /// The encoded wire value payload.
    pub payload: Vec<u8>,
}

impl RawFrame {
    /// Decodes the frame payload into a JSON-shaped value.
    pub fn decode(&self) -> Result<Value, String> {
        osb_native::decode_wire_value(&self.payload)
    }

    /// Decodes the frame payload directly into a typed value without a JSON
    /// value tree.
    pub fn decode_typed<T: serde::de::DeserializeOwned>(&self) -> Result<T, String> {
        osb_native::decode_wire_typed(&self.payload)
    }
}

/// A pull iterator over raw frames from a buffered native session.
pub struct RawGenerator {
    session: u32,
    finished: bool,
}

impl RawGenerator {
    /// Opens a session for `request` and returns its pull iterator.
    pub fn open(request: &Value) -> Result<Self, String> {
        let encoded = osb_native::encode_wire_value(request)?;
        let response = osb_native::call_open(&encoded);
        let (kind, payload) = split_frame(&response)?;
        let value = osb_native::decode_wire_value(payload)?;
        if let Some(error) = value.get("error").and_then(Value::as_str) {
            return Err(error.to_string());
        }
        if kind != FRAME_RESULT {
            return Err(format!("unexpected call.open frame kind: {kind}"));
        }
        let session = value
            .get("session")
            .and_then(Value::as_u64)
            .ok_or_else(|| "call.open returned no session".to_string())?
            as u32;
        Ok(Self {
            session,
            finished: false,
        })
    }

    /// The native session id (for diagnostics and explicit close).
    pub fn session(&self) -> u32 {
        self.session
    }

    /// Pulls the remaining frames, skips progress frames, and decodes the final
    /// result frame directly into `T` (no JSON value tree).
    pub fn finish_typed<T: serde::de::DeserializeOwned>(&mut self) -> Result<T, String> {
        while let Some(frame) = self.next() {
            match frame.kind {
                FRAME_RESULT => return frame.decode_typed::<T>(),
                FRAME_ERROR => {
                    let value = frame.decode()?;
                    return Err(value
                        .get("error")
                        .and_then(Value::as_str)
                        .unwrap_or("binary bridge error")
                        .to_string());
                }
                _ => {}
            }
        }
        Err("operation stream ended without a result frame".to_string())
    }
}

impl Iterator for RawGenerator {
    type Item = RawFrame;

    fn next(&mut self) -> Option<Self::Item> {
        if self.finished {
            return None;
        }
        let bytes = osb_native::call_next(self.session);
        match split_frame(&bytes) {
            Ok((FRAME_END, _)) => {
                self.finished = true;
                None
            }
            Ok((kind, payload)) => {
                if kind == FRAME_RESULT || kind == FRAME_ERROR {
                    self.finished = true;
                }
                Some(RawFrame {
                    kind,
                    payload: payload.to_vec(),
                })
            }
            Err(_) => {
                self.finished = true;
                None
            }
        }
    }
}

impl Drop for RawGenerator {
    fn drop(&mut self) {
        let _ = osb_native::call_close(self.session);
    }
}

/// Raw binary bridge client: operations return frame generators/frame lists.
#[derive(Clone, Debug, Default)]
pub struct RawClient {
    base: Value,
}

impl RawClient {
    /// Creates a raw client with no shared base request fields.
    pub fn new() -> Self {
        Self {
            base: serde_json::json!({}),
        }
    }

    fn merged(&self, request: &Value) -> Result<Value, String> {
        let mut merged = self.base.clone();
        if let (Some(target), Some(source)) = (merged.as_object_mut(), request.as_object()) {
            for (key, value) in source {
                target.insert(key.clone(), value.clone());
            }
            return Ok(merged);
        }
        if self.base.as_object().is_none_or(|map| map.is_empty()) {
            return Ok(request.clone());
        }
        Err("raw client base request and operation request must be objects".to_string())
    }

    /// Runs an operation and pulls all of its frames into a list.
    pub fn call(&self, request: &Value) -> Result<Vec<RawFrame>, String> {
        let merged = self.merged(request)?;
        Ok(RawGenerator::open(&merged)?.collect())
    }

    /// Opens an operation session and returns its pull iterator.
    pub fn open(&self, request: &Value) -> Result<RawGenerator, String> {
        let merged = self.merged(request)?;
        RawGenerator::open(&merged)
    }

    /// Runs an operation through a raw pull session and decodes its result
    /// frame directly into `T`.
    pub fn call_typed<T: serde::de::DeserializeOwned>(
        &self,
        request: &Value,
    ) -> Result<T, String> {
        let merged = self.merged(request)?;
        RawGenerator::open(&merged)?.finish_typed()
    }
}

/// Runs a stateless JSON request against the native Rust engine.
pub fn exec(request_json: &str) -> String {
    osb_native::exec(request_json)
}

/// Runs a stateless JSON request while forwarding progress events as JSON strings.
pub fn exec_with_progress(request_json: &str, callback: impl FnMut(&str) + 'static) -> String {
    osb_native::exec_with_progress(request_json, callback)
}

/// Runs a byte-carrying IO request with its payload kept out of JSON.
pub fn exec_blob(request_json: &str, input: &[u8]) -> BlobResult {
    let (meta, bytes) = osb_native::exec_blob(request_json, input);
    BlobResult { meta, bytes }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn raw_client_pulls_binary_frames() {
        let client = RawClient::new();
        let frames = client
            .call(&serde_json::json!({ "op": "Engine.version" }))
            .unwrap();
        let result = frames
            .iter()
            .find(|frame| frame.kind == FRAME_RESULT)
            .expect("result frame");
        let value = result.decode().unwrap();
        assert_eq!(value["version"], env!("CARGO_PKG_VERSION"));
    }

    #[test]
    fn raw_generator_stops_on_result_frame() {
        let client = RawClient::new();
        let mut generator = client
            .open(&serde_json::json!({ "op": "Engine.wireProtocol" }))
            .unwrap();
        let mut kinds = Vec::new();
        while let Some(frame) = generator.next() {
            kinds.push(frame.kind);
        }
        assert!(kinds.contains(&FRAME_RESULT));
    }

    #[test]
    fn typed_stream_decodes_result_without_json_tree() {
        let client = RawClient::new();
        let mut generator = client
            .open(&serde_json::json!({ "op": "Engine.version" }))
            .unwrap();
        let version: crate::models::VersionResult = generator.finish_typed().unwrap();
        assert_eq!(version.version, env!("CARGO_PKG_VERSION"));

        let directly: crate::models::VersionResult = client
            .call_typed(&serde_json::json!({ "op": "Engine.version" }))
            .unwrap();
        assert_eq!(directly.version, env!("CARGO_PKG_VERSION"));
    }
}

/// A live storyboard runtime served by the native Rust SDK.
pub struct Runtime {
    inner: osb_native::OsbTKRuntime,
}

impl Runtime {
    /// Creates a runtime at the given storyboard resolution.
    pub fn new(width: f32, height: f32) -> Self {
        Runtime {
            inner: osb_native::OsbTKRuntime::new(width, height),
        }
    }

    /// Runs a runtime JSON request against this handle.
    pub fn exec(&mut self, request_json: &str) -> String {
        osb_native::runtime_exec(&mut self.inner, request_json)
    }

    /// Runs a runtime JSON request while forwarding progress events as JSON strings.
    pub fn exec_with_progress(
        &mut self,
        request_json: &str,
        callback: impl FnMut(&str) + 'static,
    ) -> String {
        osb_native::runtime_exec_with_progress(&mut self.inner, request_json, callback)
    }
}
