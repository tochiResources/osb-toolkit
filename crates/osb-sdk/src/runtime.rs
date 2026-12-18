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

    /// Creates a sprite on a layer.
    pub fn create_sprite(
        &mut self,
        layer: &str,
        path: &str,
        origin: OsbOrigin,
    ) -> Result<Handle, Error> {
        self.call(
            json!({ "op": "Layer.createSprite", "layer": layer, "path": path, "origin": origin }),
        )
    }

    /// Creates a positioned sprite on a layer.
    pub fn create_sprite_at(
        &mut self,
        layer: &str,
        path: &str,
        origin: OsbOrigin,
        position: Vector2,
    ) -> Result<Handle, Error> {
        self.call(json!({
            "op": "Layer.createSprite", "layer": layer, "path": path, "origin": origin, "position": position
        }))
    }

    /// Creates an animation sprite on a layer.
    #[allow(clippy::too_many_arguments)]
    pub fn create_animation(
        &mut self,
        layer: &str,
        path: &str,
        frames: i32,
        frame_delay: f64,
        loop_type: OsbLoopType,
        origin: OsbOrigin,
        position: Vector2,
    ) -> Result<Handle, Error> {
        self.call(json!({
            "op": "Layer.createAnimation", "layer": layer, "path": path, "frames": frames,
            "frameDelay": frame_delay, "loopType": loop_type, "origin": origin, "position": position
        }))
    }

    /// Adds a move command.
    pub fn move_(
        &mut self,
        handle: &Handle,
        easing: OsbEasing,
        start_time: f64,
        end_time: f64,
        start: Vector2,
        end: Vector2,
    ) -> Result<OkResult, Error> {
        self.command(
            "move",
            handle,
            start_time,
            end_time,
            easing,
            json!({ "start": start, "end": end }),
        )
    }

    /// Adds a uniform scale command.
    pub fn scale(
        &mut self,
        handle: &Handle,
        easing: OsbEasing,
        start_time: f64,
        end_time: f64,
        start: f64,
        end: f64,
    ) -> Result<OkResult, Error> {
        self.command(
            "scale",
            handle,
            start_time,
            end_time,
            easing,
            json!({ "start": start, "end": end }),
        )
    }

    /// Adds a rotation command (radians).
    pub fn rotate(
        &mut self,
        handle: &Handle,
        easing: OsbEasing,
        start_time: f64,
        end_time: f64,
        start: f64,
        end: f64,
    ) -> Result<OkResult, Error> {
        self.command(
            "rotate",
            handle,
            start_time,
            end_time,
            easing,
            json!({ "start": start, "end": end }),
        )
    }

    /// Adds a horizontal move command.
    pub fn move_x(
        &mut self,
        handle: &Handle,
        easing: OsbEasing,
        start_time: f64,
        end_time: f64,
        start: f64,
        end: f64,
    ) -> Result<OkResult, Error> {
        self.command(
            "moveX",
            handle,
            start_time,
            end_time,
            easing,
            json!({ "start": start, "end": end }),
        )
    }

    /// Adds a vertical move command.
    pub fn move_y(
        &mut self,
        handle: &Handle,
        easing: OsbEasing,
        start_time: f64,
        end_time: f64,
        start: f64,
        end: f64,
    ) -> Result<OkResult, Error> {
        self.command(
            "moveY",
            handle,
            start_time,
            end_time,
            easing,
            json!({ "start": start, "end": end }),
        )
    }

    /// Adds a per-axis scale command.
    pub fn scale_vec(
        &mut self,
        handle: &Handle,
        easing: OsbEasing,
        start_time: f64,
        end_time: f64,
        start: Vector2,
        end: Vector2,
    ) -> Result<OkResult, Error> {
        self.command(
            "scaleVec",
            handle,
            start_time,
            end_time,
            easing,
            json!({ "start": start, "end": end }),
        )
    }

    /// Adds a fade command.
    pub fn fade(
        &mut self,
        handle: &Handle,
        easing: OsbEasing,
        start_time: f64,
        end_time: f64,
        start: f64,
        end: f64,
    ) -> Result<OkResult, Error> {
        self.command(
            "fade",
            handle,
            start_time,
            end_time,
            easing,
            json!({ "start": start, "end": end }),
        )
    }

    /// Adds a color command.
    pub fn color(
        &mut self,
        handle: &Handle,
        easing: OsbEasing,
        start_time: f64,
        end_time: f64,
        start: Color4,
        end: Color4,
    ) -> Result<OkResult, Error> {
        self.command(
            "color",
            handle,
            start_time,
            end_time,
            easing,
            json!({ "start": start, "end": end }),
        )
    }

    /// Adds a hue/saturation/brightness color command.
    pub fn color_hsb(
        &mut self,
        handle: &Handle,
        easing: OsbEasing,
        start_time: f64,
        end_time: f64,
        start: Color4,
        end: Color4,
    ) -> Result<OkResult, Error> {
        self.command(
            "colorHsb",
            handle,
            start_time,
            end_time,
            easing,
            json!({ "start": start, "end": end }),
        )
    }

    /// Adds a parameter command (`Parameter`).
    #[allow(clippy::too_many_arguments)]
    pub fn parameter(
        &mut self,
        handle: &Handle,
        start_time: f64,
        end_time: f64,
        parameter: ParameterType,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) -> Result<OkResult, Error> {
        self.command(
            "parameter",
            handle,
            start_time,
            end_time,
            easing,
            json!({ "start": start, "end": end, "parameter": parameter }),
        )
    }

    /// Adds a horizontal-flip command (`FlipH`).
    pub fn flip_h(
        &mut self,
        handle: &Handle,
        start_time: f64,
        end_time: f64,
    ) -> Result<OkResult, Error> {
        self.parameter(
            handle,
            start_time,
            end_time,
            ParameterType::FlipHorizontal,
            1.0,
            1.0,
            OsbEasing::None,
        )
    }

    /// Adds a vertical-flip command (`FlipV`).
    pub fn flip_v(
        &mut self,
        handle: &Handle,
        start_time: f64,
        end_time: f64,
    ) -> Result<OkResult, Error> {
        self.parameter(
            handle,
            start_time,
            end_time,
            ParameterType::FlipVertical,
            1.0,
            1.0,
            OsbEasing::None,
        )
    }

    /// Adds an additive-blend parameter command.
    pub fn additive(
        &mut self,
        handle: &Handle,
        easing: OsbEasing,
        start_time: f64,
        end_time: f64,
        start: f64,
        end: f64,
    ) -> Result<OkResult, Error> {
        self.command(
            "additive",
            handle,
            start_time,
            end_time,
            easing,
            json!({ "start": start, "end": end }),
        )
    }

    /// Animates a sprite's origin offset (`Anchor`).
    pub fn anchor(
        &mut self,
        handle: &Handle,
        easing: OsbEasing,
        start_time: f64,
        end_time: f64,
        start: Vector2,
        end: Vector2,
    ) -> Result<OkResult, Error> {
        self.command(
            "anchor",
            handle,
            start_time,
            end_time,
            easing,
            json!({ "start": start, "end": end }),
        )
    }

    /// Sets a constant origin offset (a zero-length `Anchor`).
    pub fn set_anchor(&mut self, handle: &Handle, point: Vector2) -> Result<OkResult, Error> {
        self.anchor(handle, OsbEasing::None, 0.0, 0.0, point, point)
    }

    /// Samples the sprite's origin offset at a time (`AnchorAt`).
    pub fn anchor_at(&mut self, handle: &Handle, time: f64) -> Result<Vector2, Error> {
        Ok(*self.sprite_state_at(handle, time)?.anchor)
    }

    /// Samples the sprite's full state at a time.
    pub fn sprite_state_at(&mut self, handle: &Handle, time: f64) -> Result<SpriteState, Error> {
        self.call(json!({
            "op": "Sprite.stateAt", "layer": handle.layer, "sprite": handle.sprite, "time": time
        }))
    }

    /// The sprite's initial state and metadata.
    pub fn sprite_info(&mut self, handle: &Handle) -> Result<SpriteInfo, Error> {
        self.call(json!({
            "op": "Sprite.info", "layer": handle.layer, "sprite": handle.sprite
        }))
    }

    /// Adds a sound sample to a layer (`CreateSample`).
    pub fn create_sample(
        &mut self,
        layer: &str,
        path: &str,
        time: f64,
        volume: f64,
    ) -> Result<OkResult, Error> {
        self.call(json!({
            "op": "Layer.createSample", "layer": layer, "path": path, "time": time, "volume": volume
        }))
    }

    /// Creates an anonymous group nested in `parent` (`CreateGroup`).
    pub fn create_group(&mut self, parent: &LayerHandle) -> Result<LayerHandle, Error> {
        self.call(json!({ "op": "Layer.createGroup", "layer": parent.layer }))
    }

    /// Creates a sprite on a group.
    pub fn create_sprite_on(
        &mut self,
        group: &LayerHandle,
        path: &str,
        origin: OsbOrigin,
    ) -> Result<Handle, Error> {
        self.call(json!({
            "op": "Layer.createSprite", "layerHandle": group.layer, "path": path, "origin": origin
        }))
    }

    /// Creates a positioned sprite on a group.
    pub fn create_sprite_at_on(
        &mut self,
        group: &LayerHandle,
        path: &str,
        origin: OsbOrigin,
        position: Vector2,
    ) -> Result<Handle, Error> {
        self.call(json!({
            "op": "Layer.createSprite", "layerHandle": group.layer, "path": path, "origin": origin,
            "position": position
        }))
    }

    /// Creates an animation sprite on a group.
    #[allow(clippy::too_many_arguments)]
    pub fn create_animation_on(
        &mut self,
        group: &LayerHandle,
        path: &str,
        frames: i32,
        frame_delay: f64,
        loop_type: OsbLoopType,
        origin: OsbOrigin,
        position: Vector2,
    ) -> Result<Handle, Error> {
        self.call(json!({
            "op": "Layer.createAnimation", "layerHandle": group.layer, "path": path, "frames": frames,
            "frameDelay": frame_delay, "loopType": loop_type, "origin": origin, "position": position
        }))
    }

    /// Adds a sound sample to a group.
    pub fn create_sample_on(
        &mut self,
        group: &LayerHandle,
        path: &str,
        time: f64,
        volume: f64,
    ) -> Result<OkResult, Error> {
        self.call(json!({
            "op": "Layer.createSample", "layerHandle": group.layer, "path": path, "time": time,
            "volume": volume
        }))
    }

    /// Sets a group's reverse-depth flag (`ReverseDepth`).
    pub fn group_reverse_depth(
        &mut self,
        group: &LayerHandle,
        value: bool,
    ) -> Result<OkResult, Error> {
        self.call(json!({ "op": "Group.reverseDepth", "layer": group.layer, "value": value }))
    }

    /// Records a depth index on a group (`AddIndex`).
    pub fn group_add_index(&mut self, group: &LayerHandle, index: f64) -> Result<OkResult, Error> {
        self.call(json!({ "op": "Group.addIndex", "layer": group.layer, "index": index }))
    }

    /// The group's depth indexes and bounds (`Indexes`/`LowestIndex`/`HighestIndex`).
    pub fn group_indexes(&mut self, group: &LayerHandle) -> Result<GroupIndexesResult, Error> {
        self.call(json!({ "op": "Group.indexes", "layer": group.layer }))
    }

    /// Moves a group to another osu! layer (`ChangePosition`).
    pub fn group_change_position(
        &mut self,
        group: &LayerHandle,
        osb_layer: OsbLayer,
    ) -> Result<OkResult, Error> {
        self.call(json!({
            "op": "Group.changePosition", "layer": group.layer, "osbLayer": osb_layer
        }))
    }

    /// Moves a group on top of its siblings (`MoveToTop`).
    pub fn group_move_to_top(&mut self, group: &LayerHandle) -> Result<OkResult, Error> {
        self.call(json!({ "op": "Group.moveToTop", "layer": group.layer }))
    }

    /// Moves a group below its siblings (`MoveToBottom`).
    pub fn group_move_to_bottom(&mut self, group: &LayerHandle) -> Result<OkResult, Error> {
        self.call(json!({ "op": "Group.moveToBottom", "layer": group.layer }))
    }

    /// Flushes zero-duration sprites from a group (`Flush`).
    pub fn group_flush(&mut self, group: &LayerHandle) -> Result<GroupFlushResult, Error> {
        self.call(json!({ "op": "Group.flush", "layer": group.layer }))
    }

    /// Removes a group (`Discard`).
    pub fn group_discard(&mut self, group: &LayerHandle) -> Result<GroupDiscardResult, Error> {
        self.call(json!({ "op": "Group.discard", "layer": group.layer }))
    }

    /// Removes a sprite from output (`DiscardSprite`).
    pub fn group_discard_sprite(&mut self, handle: &Handle) -> Result<BoolResult, Error> {
        self.call(json!({
            "op": "Group.discardSprite", "layer": handle.layer, "sprite": handle.sprite
        }))
    }

    /// The FFT magnitudes of the loaded audio (`GetFft`).
    pub fn get_fft(&mut self, time: f64, magnitudes: usize) -> Result<FftResult, Error> {
        self.call(json!({ "op": "Audio.getFft", "time": time, "magnitudes": magnitudes }))
    }

    /// Opens a loop group (`StartLoopGroup`).
    pub fn start_loop_group(
        &mut self,
        handle: &Handle,
        start_time: f64,
        count: f64,
    ) -> Result<OkResult, Error> {
        self.call(json!({
            "op": "Sprite.startLoopGroup", "layer": handle.layer, "sprite": handle.sprite,
            "startTime": start_time, "count": count
        }))
    }

    /// Closes the active loop/trigger group (`EndGroup`).
    pub fn end_group(&mut self, handle: &Handle) -> Result<OkResult, Error> {
        self.call(
            json!({ "op": "Sprite.endGroup", "layer": handle.layer, "sprite": handle.sprite }),
        )
    }

    /// Opens a trigger group (`StartTriggerGroup`).
    pub fn start_trigger_group(
        &mut self,
        handle: &Handle,
        name: &str,
        start_time: f64,
        end_time: f64,
    ) -> Result<OkResult, Error> {
        self.call(json!({
            "op": "Sprite.startTriggerGroup", "layer": handle.layer, "sprite": handle.sprite,
            "name": name, "startTime": start_time, "endTime": end_time
        }))
    }

    fn command(
        &mut self,
        kind: &str,
        handle: &Handle,
        start_time: f64,
        end_time: f64,
        easing: OsbEasing,
        values: Value,
    ) -> Result<OkResult, Error> {
        let mut request = json!({
            "op": "Sprite.command", "kind": kind, "layer": handle.layer, "sprite": handle.sprite,
            "startTime": start_time, "endTime": end_time, "easing": easing
        });
        if let (Value::Object(target), Value::Object(source)) = (&mut request, values) {
            target.extend(source);
        }
        self.call(request)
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

/// A transaction scope guard: reverts the runtime's storyboard unless committed.
pub struct Transaction<'a> {
    sb: &'a mut Runtime,
    committed: bool,
}

impl Transaction<'_> {
    /// Accepts the transaction's changes.
    pub fn commit(mut self) -> Result<(), Error> {
        self.sb.commit_transaction()?;
        self.committed = true;
        Ok(())
    }
}

impl std::ops::Deref for Transaction<'_> {
    type Target = Runtime;

    fn deref(&self) -> &Runtime {
        self.sb
    }
}

impl std::ops::DerefMut for Transaction<'_> {
    fn deref_mut(&mut self) -> &mut Runtime {
        self.sb
    }
}

impl Drop for Transaction<'_> {
    fn drop(&mut self) {
        if !self.committed {
            let _ = self.sb.rollback_transaction();
        }
    }
}

/// A storyboard group bound to a runtime: the `StoryboardGroup` surface with
/// the handle implicit (the flat `*_on`/`group_*` methods on [`Runtime`] are the
/// handle-first equivalents).
pub struct Group<'a> {
    sb: &'a mut Runtime,
    handle: LayerHandle,
}

impl<'a> Group<'a> {
    /// The group's handle.
    pub fn handle(&self) -> LayerHandle {
        self.handle.clone()
    }

    /// Creates an anonymous group nested in this one (`CreateGroup`).
    pub fn create_group(&mut self) -> Result<Group<'_>, Error> {
        let handle = self.sb.create_group(&self.handle)?;
        Ok(Group {
            sb: &mut *self.sb,
            handle,
        })
    }

    /// Creates a sprite on this group.
    pub fn create_sprite(&mut self, path: &str, origin: OsbOrigin) -> Result<Handle, Error> {
        self.sb.create_sprite_on(&self.handle, path, origin)
    }

    /// Creates a positioned sprite on this group.
    pub fn create_sprite_at(
        &mut self,
        path: &str,
        origin: OsbOrigin,
        position: Vector2,
    ) -> Result<Handle, Error> {
        self.sb
            .create_sprite_at_on(&self.handle, path, origin, position)
    }

    /// Creates an animation sprite on this group.
    #[allow(clippy::too_many_arguments)]
    pub fn create_animation(
        &mut self,
        path: &str,
        frames: i32,
        frame_delay: f64,
        loop_type: OsbLoopType,
        origin: OsbOrigin,
        position: Vector2,
    ) -> Result<Handle, Error> {
        self.sb.create_animation_on(
            &self.handle,
            path,
            frames,
            frame_delay,
            loop_type,
            origin,
            position,
        )
    }

    /// Adds a sound sample to this group.
    pub fn create_sample(&mut self, path: &str, time: f64, volume: f64) -> Result<OkResult, Error> {
        self.sb.create_sample_on(&self.handle, path, time, volume)
    }

    /// Sets the reverse-depth flag (`ReverseDepth`).
    pub fn set_reverse_depth(&mut self, value: bool) -> Result<OkResult, Error> {
        self.sb.group_reverse_depth(&self.handle, value)
    }

    /// Records a depth index (`AddIndex`).
    pub fn add_index(&mut self, index: f64) -> Result<OkResult, Error> {
        self.sb.group_add_index(&self.handle, index)
    }

    /// The depth indexes and bounds.
    pub fn indexes(&mut self) -> Result<GroupIndexesResult, Error> {
        self.sb.group_indexes(&self.handle)
    }

    /// Moves this group to another osu! layer (`ChangePosition`).
    pub fn change_position(&mut self, osb_layer: OsbLayer) -> Result<OkResult, Error> {
        self.sb.group_change_position(&self.handle, osb_layer)
    }

    /// Moves this group on top of its siblings (`MoveToTop`).
    pub fn move_to_top(&mut self) -> Result<OkResult, Error> {
        self.sb.group_move_to_top(&self.handle)
    }

    /// Moves this group below its siblings (`MoveToBottom`).
    pub fn move_to_bottom(&mut self) -> Result<OkResult, Error> {
        self.sb.group_move_to_bottom(&self.handle)
    }

    /// Flushes zero-duration sprites (`Flush`).
    pub fn flush(&mut self) -> Result<GroupFlushResult, Error> {
        self.sb.group_flush(&self.handle)
    }

    /// Removes this group (`Discard`).
    pub fn discard(&mut self) -> Result<GroupDiscardResult, Error> {
        self.sb.group_discard(&self.handle)
    }

    /// Removes a sprite from output (`DiscardSprite`).
    pub fn discard_sprite(&mut self, handle: &Handle) -> Result<BoolResult, Error> {
        self.sb.group_discard_sprite(handle)
    }

    /// Appends a transform command to the group.
    pub fn command(
        &mut self,
        kind: &str,
        easing: OsbEasing,
        start_time: f64,
        end_time: f64,
        start: Value,
        end: Value,
    ) -> Result<(), Error> {
        let _: OkResult = self.sb.call(json!({
            "op": "Group.command",
            "layer": self.handle.layer,
            "kind": kind,
            "startTime": start_time,
            "endTime": end_time,
            "easing": easing,
            "start": start,
            "end": end,
        }))?;
        Ok(())
    }

    /// Samples the group's own transform state at a time.
    pub fn state_at(&mut self, time: f64) -> Result<SpriteState, Error> {
        self.sb.call(json!({
            "op": "Group.stateAt",
            "layer": self.handle.layer,
            "time": time,
        }))
    }

    /// Clears all transform commands on the group.
    pub fn clear_all_commands(&mut self) -> Result<bool, Error> {
        let result: BoolResult = self.sb.call(json!({
            "op": "Group.clearAllCommands",
            "layer": self.handle.layer,
        }))?;
        Ok(result.value)
    }

    /// Borrows the underlying runtime (for command authoring).
    pub fn sb(&mut self) -> &mut Runtime {
        self.sb
    }
}
