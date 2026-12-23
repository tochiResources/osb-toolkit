//! Raw JSON bridge access for native foreign-function bindings.
//!
//! The generated SDK methods above this module are typed wrappers around these
//! same requests; language hosts that already map OpenAPI operations to the
//! bridge (Node/Bun/Deno) can forward their JSON payloads directly without
//! re-encoding files or results.

/// The result of a raw IO bridge request: non-byte metadata JSON plus raw bytes.
pub struct BlobResult {
    /// The JSON metadata response (or an error envelope).
    pub meta: String,
    /// The raw output bytes.
    pub bytes: Vec<u8>,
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
