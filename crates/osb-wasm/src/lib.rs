//! `wasm-bindgen` surface over the osbTK JSON runtime bridge. It mirrors
//! `crates/osb-native` - `version`, `bake3d`, `exec` and a `Runtime` class - so
//! the same engine drives JavaScript/TypeScript in the browser and Node.
//!
//! Stateless operations (including the `IO.*` filesystem operations) are
//! dispatched through [`exec_bridge_js`] and exposed to TypeScript by the
//! generated stateless WASM API in `@tochii/osb-toolkit-native/runtime`.

use osb_native::{bake_to_json, exec as exec_bridge, runtime_exec, OsbTKRuntime};
use wasm_bindgen::prelude::*;

/// The runtime version string.
#[wasm_bindgen]
pub fn version() -> String {
    env!("CARGO_PKG_VERSION").to_string()
}

/// Bakes a plain 3D input (`Bake3dInput`) JSON into baked command-span JSON.
#[wasm_bindgen(js_name = bake3d)]
pub fn bake3d(input_json: &str) -> String {
    bake_to_json(input_json)
}

/// Runs a JSON request (`{"op": "...", ...}`) against the whole runtime.
#[wasm_bindgen(js_name = exec)]
pub fn exec_bridge_js(request_json: &str) -> String {
    exec_bridge(request_json)
}

/// A live runtime (storyboard + context) - the storyboard API.
#[wasm_bindgen]
pub struct Runtime {
    inner: OsbTKRuntime,
}

#[wasm_bindgen]
impl Runtime {
    #[wasm_bindgen(constructor)]
    pub fn new(width: f64, height: f64) -> Runtime {
        Runtime {
            inner: OsbTKRuntime::new(width as f32, height as f32),
        }
    }

    /// Runs a JSON request (`createSprite`, `command`, `spriteStateAt`, ...).
    #[wasm_bindgen(js_name = exec)]
    pub fn exec(&mut self, request_json: &str) -> String {
        runtime_exec(&mut self.inner, request_json)
    }
}
