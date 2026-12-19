use serde::de::DeserializeOwned;
use serde_json::{json, Value};

use crate::client::parse;
use crate::error::Error;
use crate::models::{
    Beatmap, BoolResult, Color4, ControlPoint, FftResult, GroupDiscardResult, GroupFlushResult,
    GroupIndexesResult, Handle, ImportOsbResult, LayerHandle, LoadBeatmapResult, OkResult,
    OsbEasing, OsbLayer, OsbLoopType, OsbOrigin, ParameterType, RandomResult, SpriteCountResult,
    SpriteInfo, SpriteState, Vector2,
};

/// A layer lookup key: a layer name or a numeric layer index.
#[derive(Clone, Debug, PartialEq, Eq)]
pub enum LayerLookup {
    /// A layer name (resolve or create on first use).
    Name(String),
    /// A layer index (optionally constrained by an osu! layer).
    Index(usize),
}

/// Converts a layer name or integer index into a [`LayerLookup`].
pub trait IntoLayerLookup {
    /// Converts the value into a layer lookup key.
    fn into_layer_lookup(self) -> LayerLookup;
}

impl IntoLayerLookup for &str {
    fn into_layer_lookup(self) -> LayerLookup {
        LayerLookup::Name(self.to_string())
    }
}
impl IntoLayerLookup for String {
    fn into_layer_lookup(self) -> LayerLookup {
        LayerLookup::Name(self)
    }
}
impl IntoLayerLookup for &String {
    fn into_layer_lookup(self) -> LayerLookup {
        LayerLookup::Name(self.clone())
    }
}
macro_rules! impl_layer_index_lookup {
    ($($ty:ty),* $(,)?) => {
        $(impl IntoLayerLookup for $ty {
            fn into_layer_lookup(self) -> LayerLookup {
                LayerLookup::Index(self as usize)
            }
        })*
    };
}
impl_layer_index_lookup!(usize, isize, u8, u16, u32, u64, i8, i16, i32, i64);

/// Global options for the runtime initialized by [`create_storyboard`].
#[derive(Clone, Debug)]
pub struct StoryboardOptions {
    /// The shared generator context options (including width and height).
    pub context: crate::osb_client::GeneratorContextOptions,
    /// Whether to dispose the runtime after the callback completes (default
    /// `true`). Set to `false` to keep the runtime alive for the caller.
    pub dispose: bool,
}

impl Default for StoryboardOptions {
    fn default() -> Self {
        StoryboardOptions {
            context: crate::osb_client::GeneratorContextOptions::default(),
            dispose: true,
        }
    }
}

impl StoryboardOptions {
    /// Creates storyboard options with the given width and height.
    pub fn new(width: f64, height: f64) -> Self {
        let mut options = Self::default();
        options.context.width = Some(width);
        options.context.height = Some(height);
        options
    }

    /// Creates storyboard options with the given width and default height.
    pub fn with_width(width: f64) -> Self {
        Self::new(width, 480.0)
    }
}

impl From<f64> for StoryboardOptions {
    fn from(width: f64) -> Self {
        Self::with_width(width)
    }
}

impl From<(f64, f64)> for StoryboardOptions {
    fn from((width, height): (f64, f64)) -> Self {
        Self::new(width, height)
    }
}

impl std::ops::Deref for StoryboardOptions {
    type Target = crate::osb_client::GeneratorContextOptions;

    fn deref(&self) -> &Self::Target {
        &self.context
    }
}

impl std::ops::DerefMut for StoryboardOptions {
    fn deref_mut(&mut self) -> &mut Self::Target {
        &mut self.context
    }
}

/// An SDK object that owns native resources and can be explicitly disposed.
pub trait Disposable {
    /// Releases the object's resources. Equivalent to dropping it.
    fn dispose(self);
}

struct StoryboardRuntimeGuard {
    runtime: Option<Runtime>,
    dispose: bool,
}

impl Drop for StoryboardRuntimeGuard {
    fn drop(&mut self) {
        if let Some(runtime) = self.runtime.take() {
            if self.dispose {
                drop(runtime);
            } else {
                std::mem::forget(runtime);
            }
        }
    }
}

/// Creates a runtime, runs `callback` with it and drops the runtime afterwards,
/// including when the callback returns an error or panics. Returns the
/// callback's result.
pub fn create_storyboard<T, E, F>(callback: F) -> Result<T, E>
where
    E: From<Error>,
    F: FnOnce(&mut Runtime) -> Result<T, E>,
{
    create_storyboard_with(StoryboardOptions::default(), callback)
}

/// Creates a runtime with `options`, runs `callback` with it and drops the
/// runtime afterwards unless `options.dispose` is false, including when the
/// callback returns an error or panics. Returns the callback's result.
pub fn create_storyboard_with<T, E, F>(
    options: impl Into<StoryboardOptions>,
    callback: F,
) -> Result<T, E>
where
    E: From<Error>,
    F: FnOnce(&mut Runtime) -> Result<T, E>,
{
    let options = options.into();
    crate::client::set_filesystem(options.context.filesystem);
    let width = options.context.width.unwrap_or(640.0);
    let height = options.context.height.unwrap_or(480.0);
    let mut guard = StoryboardRuntimeGuard {
        runtime: Some(Runtime::new(width as f32, height as f32)),
        dispose: options.dispose,
    };
    callback(guard.runtime.as_mut().expect("storyboard runtime"))
}

/// A live storyboard runtime bound to the native engine.
pub struct Runtime {
    inner: osb_native::OsbTKRuntime,
}

impl Disposable for Runtime {
    fn dispose(self) {
        let _ = self;
    }
}

impl Runtime {
    /// Creates a runtime of the given storyboard resolution.
    pub fn new(width: f32, height: f32) -> Self {
        Runtime {
            inner: osb_native::OsbTKRuntime::new(width, height),
        }
    }

    /// The number of sprites on the storyboard.
    pub fn sprite_count(&mut self) -> Result<i32, Error> {
        Ok(self
            .call::<SpriteCountResult>(json!({ "op": "Generator.spriteCount" }))?
            .sprite_count)
    }

    /// The built storyboard model (`storyboard`).
    pub fn storyboard(&mut self) -> Result<crate::models::Storyboard, Error> {
        self.call(json!({ "op": "Generator.storyboard" }))
    }

    /// Imports a `.osb` storyboard file (`ImportOsb`).
    pub fn import_osb(&mut self, path: &str) -> Result<ImportOsbResult, Error> {
        self.call(json!({ "op": "Generator.importOsb", "path": path }))
    }

    /// Loads a `.osu` beatmap into the runtime.
    pub fn load_beatmap(&mut self, text: &str) -> Result<LoadBeatmapResult, Error> {
        self.call(json!({ "op": "Generator.loadBeatmap", "text": text }))
    }

    /// The loaded beatmap, or `None`.
    pub fn beatmap(&mut self) -> Result<Option<Beatmap>, Error> {
        let value: Value = self.call(json!({ "op": "Generator.beatmap" }))?;
        if value.is_null() {
            Ok(None)
        } else {
            Ok(Some(serde_json::from_value(value)?))
        }
    }

    /// The active red timing point at a time.
    pub fn timing_point_at(&mut self, time: f64) -> Result<ControlPoint, Error> {
        self.call(json!({ "op": "Generator.timingPointAt", "time": time }))
    }

    /// The active control point at a time, or `None`.
    pub fn control_point_at(&mut self, time: f64) -> Result<Option<ControlPoint>, Error> {
        let value: Value = self.call(json!({ "op": "Generator.controlPointAt", "time": time }))?;
        if value.is_null() {
            Ok(None)
        } else {
            Ok(Some(serde_json::from_value(value)?))
        }
    }

    /// Resolves (or creates) a layer by name or index using `Generator.getLayer`.
    pub fn get_layer<L: IntoLayerLookup>(&mut self, key: L) -> Result<LayerHandle, Error> {
        self.get_layer_with_osb_layer(key, None)
    }

    /// Binds a layer handle to a group/layer authoring view.
    pub fn group(&mut self, handle: LayerHandle) -> Group<'_> {
        Group { sb: self, handle }
    }

    /// Resolves (or creates) a layer by name or index, optionally assigning or
    /// filtering by an osu! layer.
    pub fn get_layer_with_osb_layer<L: IntoLayerLookup>(
        &mut self,
        key: L,
        osb_layer: Option<OsbLayer>,
    ) -> Result<LayerHandle, Error> {
        let mut request = json!({ "op": "Generator.getLayer" });
        match key.into_layer_lookup() {
            LayerLookup::Name(name) => request["name"] = json!(name),
            LayerLookup::Index(index) => request["index"] = json!(index),
        }
        if let Some(osb_layer) = osb_layer {
            request["osbLayer"] = json!(osb_layer);
        }
        self.call(request)
    }

    /// A deterministic random value in `[min, max)`.
    pub fn random(&mut self, min: f64, max: f64) -> Result<f64, Error> {
        Ok(self
            .call::<RandomResult>(json!({ "op": "Generator.random", "min": min, "max": max }))?
            .value)
    }

    /// The FFT magnitudes of the loaded audio (`GetFft`).
    pub fn get_fft(&mut self, time: f64, magnitudes: usize) -> Result<FftResult, Error> {
        self.call(json!({ "op": "Audio.getFft", "time": time, "magnitudes": magnitudes }))
    }

    /// Runs a typed JSON request against this runtime.
    pub fn exec<T: DeserializeOwned>(&mut self, request: Value) -> Result<T, Error> {
        self.call(request)
    }

    pub(crate) fn call<T: DeserializeOwned>(&mut self, mut request: Value) -> Result<T, Error> {
        if let Some(object) = request.as_object_mut() {
            object.insert(
                "filesystem".to_string(),
                json!(osb_core::io::filesystem().as_str()),
            );
        }
        parse(&osb_native::runtime_exec(
            &mut self.inner,
            &request.to_string(),
        ))
    }

    /// Starts a transaction: a snapshot restored by [`Self::rollback_transaction`]
    /// unless [`Self::commit_transaction`] accepts it first. Transactions nest.
    pub fn begin_transaction(&mut self) -> Result<OkResult, Error> {
        self.call(json!({ "op": "Generator.beginTransaction" }))
    }

    /// Accepts the most recent transaction.
    pub fn commit_transaction(&mut self) -> Result<BoolResult, Error> {
        self.call(json!({ "op": "Generator.commitTransaction" }))
    }

    /// Restores the snapshot taken by the most recent transaction.
    pub fn rollback_transaction(&mut self) -> Result<BoolResult, Error> {
        self.call(json!({ "op": "Generator.rollbackTransaction" }))
    }

    /// Begins a transaction and returns a scope guard that rolls back on drop
    /// unless [`Transaction::commit`] is called. The guard derefs to the runtime.
    pub fn transaction(&mut self) -> Result<Transaction<'_>, Error> {
        self.begin_transaction()?;
        Ok(Transaction {
            sb: self,
            committed: false,
        })
    }
}

mod commands;

mod objects;

mod transaction;
pub use transaction::*;
mod group;
pub use group::*;
