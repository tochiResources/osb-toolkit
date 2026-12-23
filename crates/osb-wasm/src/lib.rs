//! `wasm-bindgen` surface over the osbTK JSON runtime bridge. It mirrors
//! `crates/osb-native` - `version`, `exec` and a `Runtime` class - so
//! the same engine drives JavaScript/TypeScript in the browser and Node.
//!
//! Stateless operations (including the `IO.*` filesystem operations) are
//! dispatched through [`exec_bridge_js`] and exposed to TypeScript by the
//! generated stateless WASM API in `@tochii/osb-sdk-wasm/runtime`.

use js_sys::{Function, Object, Reflect, Uint8Array};
use osb_native::{exec as exec_bridge, runtime_exec, OsbTKRuntime};
use wasm_bindgen::prelude::*;

/// The runtime version string.
#[wasm_bindgen]
pub fn version() -> String {
    env!("CARGO_PKG_VERSION").to_string()
}

/// Runs a JSON request (`{"op": "...", ...}`) against the whole runtime.
#[wasm_bindgen(js_name = exec)]
pub fn exec_bridge_js(request_json: &str) -> String {
    exec_bridge(request_json)
}

/// Runs a JSON request and forwards progress events as JSON strings.
#[wasm_bindgen(js_name = execWithProgress)]
pub fn exec_bridge_with_progress_js(request_json: &str, callback: &Function) -> String {
    let callback = callback.clone();
    osb_native::exec_with_progress(request_json, move |event| {
        let _ = callback.call1(&JsValue::NULL, &JsValue::from_str(event));
    })
}

/// Runs a byte-carrying IO request and returns `{ meta, bytes }`.
#[wasm_bindgen(js_name = execBlob)]
pub fn exec_blob_js(request_json: &str, input: Vec<u8>) -> Result<JsValue, JsError> {
    let (meta, bytes) = osb_native::exec_blob(request_json, &input);
    let object = Object::new();
    Reflect::set(
        &object,
        &JsValue::from_str("meta"),
        &JsValue::from_str(&meta),
    )
    .map_err(|error| JsError::new(&format!("{error:?}")))?;
    Reflect::set(
        &object,
        &JsValue::from_str("bytes"),
        &Uint8Array::from(bytes.as_slice()).into(),
    )
    .map_err(|error| JsError::new(&format!("{error:?}")))?;
    Ok(object.into())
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

    /// Runs a JSON request and forwards progress events as JSON strings.
    #[wasm_bindgen(js_name = execWithProgress)]
    pub fn exec_with_progress(&mut self, request_json: &str, callback: &Function) -> String {
        let callback = callback.clone();
        osb_native::runtime_exec_with_progress(&mut self.inner, request_json, move |event| {
            let _ = callback.call1(&JsValue::NULL, &JsValue::from_str(event));
        })
    }
}

/// A storyboard being exported to video. WASM cannot start `ffmpeg`, so the
/// JavaScript host encodes the frames this renders: Mediabunny in the browser,
/// the system `ffmpeg` on Node.
#[wasm_bindgen]
pub struct StoryboardVideo {
    frames: osb_media::StoryboardFrames,
    request: osb_api::media::StoryboardVideoRequest,
}

#[wasm_bindgen]
impl StoryboardVideo {
    /// Parses a `Media.exportStoryboardVideo` request and loads its textures
    /// through the installed IO host.
    #[wasm_bindgen(constructor)]
    pub fn new(request_json: &str) -> Result<StoryboardVideo, JsError> {
        let request: osb_api::media::StoryboardVideoRequest =
            serde_json::from_str(request_json).map_err(|error| JsError::new(&error.to_string()))?;
        let _filesystem = osb_core::io::with_filesystem(osb_core::io::FilesystemContext::Memory);
        let frames =
            osb_media::StoryboardFrames::new(&request).map_err(|error| JsError::new(&error))?;
        Ok(StoryboardVideo { frames, request })
    }

    #[wasm_bindgen(getter, js_name = frameCount)]
    pub fn frame_count(&self) -> f64 {
        self.frames.frame_count() as f64
    }

    #[wasm_bindgen(getter)]
    pub fn fps(&self) -> f64 {
        self.frames.fps()
    }

    #[wasm_bindgen(getter)]
    pub fn width(&self) -> u32 {
        self.frames.width()
    }

    #[wasm_bindgen(getter)]
    pub fn height(&self) -> u32 {
        self.frames.height()
    }

    /// One frame's `width * height * 4` RGBA bytes.
    pub fn render(&self, index: f64) -> Vec<u8> {
        self.frames.render(index.max(0.0) as u64)
    }

    /// The browser encoder settings (`WebVideoSettings`) as JSON.
    #[wasm_bindgen(js_name = webSettings)]
    pub fn web_settings(&self) -> Result<String, JsError> {
        let settings = self
            .frames
            .web_settings(&self.request)
            .map_err(|error| JsError::new(&error))?;
        serde_json::to_string(&settings).map_err(|error| JsError::new(&error.to_string()))
    }

    /// The `ffmpeg` arguments (no program name) reading the frames from stdin, as JSON.
    #[wasm_bindgen(js_name = ffmpegArgs)]
    pub fn ffmpeg_args(&self) -> String {
        serde_json::to_string(&self.frames.ffmpeg_args(&self.request)).unwrap_or_default()
    }
}

/// The `ffprobe` arguments that print a file's metadata as JSON.
#[wasm_bindgen(js_name = probeArgs)]
pub fn probe_args(path: &str) -> String {
    serde_json::to_string(&osb_media::probe_args(path)).unwrap_or_default()
}

/// Reads `ffprobe`'s JSON output into `MediaInfo` JSON.
#[wasm_bindgen(js_name = parseProbe)]
pub fn parse_probe(json: &str) -> Result<String, JsError> {
    let info = osb_media::parse_probe(json.as_bytes()).map_err(|error| JsError::new(&error))?;
    serde_json::to_string(&info).map_err(|error| JsError::new(&error.to_string()))
}
