//! C ABI for the whole `osb-runtime` public API ().
//!
//! A small, stable C surface drives the same engine from C#, C++, Python and
//! (via WASM) JavaScript/TypeScript. Stateful objects are opaque handles; rich
//! operations go through the JSON bridge [`osbtk_exec`], plus [`osbtk_version`].
//! Strings cross as
//! NUL-terminated UTF-8 and are released with [`osbtk_string_free`]; panics never
//! cross the boundary.
//!
//! Coverage: `mapset` (`.osu` parse), `storyboard` (`.osb` import), `audio` (FFT)
//! and `storyboarding3d` (scene bake); additional operations are added in
//! [`exec`](exec::exec) alone, so the C surface stays small and versioned.

mod apply;
mod exec;
mod ffi;
mod generate;
mod helpers;
mod interop_ops;
mod json;
mod math_ops;
mod memory;
mod napi;
mod object3d_ops;
pub mod op_ids;
mod runtime;
mod runtime_object_ops;
mod scene2d;
mod scene3d;
mod scene_ops;
pub mod session;
mod wire;
mod wire_de;
mod wire_serde;
mod world_ops;

pub use exec::{
    call_close, call_next, call_open, exec, exec_binary, exec_binary_with_progress, exec_blob,
    exec_with_progress,
};
pub use ffi::{
    osbtk_bytes_free, osbtk_call_close, osbtk_call_next, osbtk_call_open, osbtk_exec,
    osbtk_exec_binary, osbtk_exec_blob, osbtk_runtime_exec, osbtk_runtime_exec_binary,
    osbtk_runtime_free, osbtk_runtime_new, osbtk_string_free, osbtk_version,
};
pub use osb_api::{openapi, openapi_json};
pub use runtime::{runtime_exec, runtime_exec_binary, runtime_exec_with_progress, OsbTKRuntime};
pub use wire::{
    decode_value as decode_wire_value, encode_frame as encode_wire_frame,
    encode_value_bytes as encode_wire_value, FRAME_END, FRAME_ERROR, FRAME_PROGRESS, FRAME_RESULT,
    WIRE_PROTOCOL_VERSION, WIRE_SCHEMA_HASH,
};
pub use wire_de::from_wire_bytes as decode_wire_typed;

use std::cell::RefCell;

thread_local! {
    static WIRE_SINK: RefCell<Option<Vec<u8>>> = const { RefCell::new(None) };
}

const WIRE_SENTINEL: &str = "\u{0}osbtk-wire";

/// Runs `action` while intercepting `to_json`/`error_json` responses as typed
/// binary wire payloads instead of text JSON.
pub(crate) fn with_wire_sink<T>(action: impl FnOnce() -> T) -> (T, Option<Vec<u8>>) {
    let previous = WIRE_SINK.with(|slot| slot.replace(Some(Vec::new())));
    let result = action();
    let captured = WIRE_SINK.with(|slot| slot.replace(previous));
    (result, captured)
}

/// Runs `action` with the binary wire sink suspended, so `to_json` inside it
/// returns JSON text. Use it around an inner operation whose text result the
/// caller parses: under an active sink that text would be the wire sentinel.
pub(crate) fn without_wire_sink<T>(action: impl FnOnce() -> T) -> T {
    let suspended = WIRE_SINK.with(|slot| slot.replace(None));
    let result = action();
    WIRE_SINK.with(|slot| slot.replace(suspended));
    result
}

/// The error envelope shared by every entry point.
pub(crate) fn error_json(message: &str) -> String {
    to_json(&serde_json::json!({ "error": message }))
}

/// Serializes a typed `osb-api` response. While a binary wire sink is active
/// this writes directly into the binary wire format; otherwise it emits JSON.
pub(crate) fn to_json<T: serde::Serialize>(value: &T) -> String {
    if let Some(encoded) = WIRE_SINK.with(|slot| {
        let mut guard = slot.borrow_mut();
        let Some(buffer) = guard.as_mut() else {
            return None;
        };
        match crate::wire_serde::to_wire_bytes(value) {
            Ok(bytes) => {
                *buffer = bytes;
                Some(())
            }
            Err(_) => None,
        }
    }) {
        let _ = encoded;
        return WIRE_SENTINEL.to_string();
    }
    serde_json::to_string(value).unwrap_or_else(|error| {
        format!(
            "{{\"error\":{}}}",
            serde_json::to_string(&error.to_string())
                .unwrap_or_else(|_| "\"serialization failed\"".to_string())
        )
    })
}
