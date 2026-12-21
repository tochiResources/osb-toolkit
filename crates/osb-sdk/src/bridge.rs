//! Raw JSON bridge access for native foreign-function bindings.
//!
//! The generated SDK methods above this module are typed wrappers around these
//! same requests; language hosts that already map OpenAPI operations to the
//! bridge (Node/Bun/Deno) can forward their JSON payloads directly without
//! re-encoding files or results.

/// Runs a stateless JSON request against the native Rust engine.
pub fn exec(request_json: &str) -> String {
    osb_native::exec(request_json)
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
}
