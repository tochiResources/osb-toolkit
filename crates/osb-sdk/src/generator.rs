//! The effect-script generator facade.
//!
//! An [`Generator`] exposes the
//! API effect scripts use (`GetLayer`, `CreateSprite`, `CreateAnimation`,
//! `CreateSample`, `GetBeatmap`, `GetFft`, timing/control points, `Random`) over
//! the [`Runtime`], and [`Generate`] is the effect entry point.

use crate::error::Error;
use crate::models::{
    Beatmap, Camera2d, Camera3d, ControlPoint, FftResult, Handle, LayerHandle, Node2d, Node3d,
    OsbLayer, OsbLoopType, OsbOrigin, Scene, SceneCameraValue, Vector2, World,
};
use crate::runtime::{IntoLayerLookup, Runtime};

/// A generator object lookup key: a numeric index or a name.
#[derive(Clone, Debug, PartialEq, Eq)]
pub enum ObjectLookup {
    /// Look up by numeric index.
    Index(usize),
    /// Look up by object name.
    Name(String),
}

/// Converts a name or integer index into an [`ObjectLookup`].
pub trait IntoObjectLookup {
    /// Converts the value into an object lookup key.
    fn into_object_lookup(self) -> ObjectLookup;
}

impl IntoObjectLookup for &str {
    fn into_object_lookup(self) -> ObjectLookup {
        ObjectLookup::Name(self.to_string())
    }
}
impl IntoObjectLookup for String {
    fn into_object_lookup(self) -> ObjectLookup {
        ObjectLookup::Name(self)
    }
}
impl IntoObjectLookup for &String {
    fn into_object_lookup(self) -> ObjectLookup {
        ObjectLookup::Name(self.clone())
    }
}
macro_rules! impl_object_index_lookup {
    ($($ty:ty),* $(,)?) => {
        $(impl IntoObjectLookup for $ty {
            fn into_object_lookup(self) -> ObjectLookup {
                ObjectLookup::Index(self as usize)
            }
        })*
    };
}
impl_object_index_lookup!(usize, isize, u8, u16, u32, u64, i8, i16, i32, i64);

/// An effect-script storyboard generator.
pub struct Generator {
    sb: Runtime,
    width: f64,
    height: f64,
}

impl crate::Disposable for Generator {
    fn dispose(self) {
        let _ = self;
    }
}

impl Generator {
    /// Creates a generator from storyboard options or a resolution value.
    pub fn new(options: impl Into<crate::osb_client::GeneratorOptions>) -> Self {
        let options = options.into();
        crate::client::set_filesystem(options.context.filesystem.as_deref());
        let width = options.context.width.unwrap_or(640.0);
        let height = options.context.height.unwrap_or(480.0);
        Generator {
            sb: Runtime::new(width as f32, height as f32),
            width,
            height,
        }
    }

    /// The storyboard width.
    pub fn width(&self) -> f64 {
        self.width
    }

    /// The storyboard height.
    pub fn height(&self) -> f64 {
        self.height
    }

    /// `GetLayer`: a layer handle by name (created on first use) or by index.
    pub fn get_layer<L: IntoLayerLookup>(&mut self, key: L) -> Result<LayerHandle, Error> {
        self.sb.get_layer(key)
    }

    /// `GetLayer` with an optional osu! layer assignment or index filter.
    pub fn get_layer_with_osb_layer<L: IntoLayerLookup>(
        &mut self,
        key: L,
        osb_layer: Option<OsbLayer>,
    ) -> Result<LayerHandle, Error> {
        self.sb.get_layer_with_osb_layer(key, osb_layer)
    }

    fn object_request(op: &str, key: ObjectLookup) -> serde_json::Value {
        let mut request = serde_json::json!({ "op": format!("Generator.{op}") });
        match key {
            ObjectLookup::Index(index) => request["index"] = serde_json::json!(index),
            ObjectLookup::Name(name) => request["name"] = serde_json::json!(name),
        }
        request
    }

    /// Finds the generator runtime's world by index or name.
    pub fn get_world<L: IntoObjectLookup>(&mut self, key: L) -> Result<World, Error> {
        self.sb
            .call(Self::object_request("getWorld", key.into_object_lookup()))
    }

    /// Finds a storyboard group by index or name.
    pub fn get_group<L: IntoObjectLookup>(&mut self, key: L) -> Result<LayerHandle, Error> {
        self.sb
            .call(Self::object_request("getGroup", key.into_object_lookup()))
    }

    /// Finds a generator or scene node by index or name.
    pub fn get_node<L: IntoObjectLookup>(&mut self, key: L) -> Result<Node3d, Error> {
        self.sb
            .call(Self::object_request("getNode", key.into_object_lookup()))
    }

    /// Finds a 2D generator or scene node by index or name.
    pub fn get_node2d<L: IntoObjectLookup>(&mut self, key: L) -> Result<Node2d, Error> {
        self.sb
            .call(Self::object_request("getNode2d", key.into_object_lookup()))
    }

    /// Finds a generator scene by index or name.
    pub fn get_scene<L: IntoObjectLookup>(&mut self, key: L) -> Result<Scene, Error> {
        self.sb
            .call(Self::object_request("getScene", key.into_object_lookup()))
    }

    /// Finds a generator or scene camera by index or name.
    pub fn get_camera<L: IntoObjectLookup>(&mut self, key: L) -> Result<SceneCameraValue, Error> {
        self.sb
            .call(Self::object_request("getCamera", key.into_object_lookup()))
    }

    /// Finds a 2D camera by index or name.
    pub fn get_camera2d<L: IntoObjectLookup>(&mut self, key: L) -> Result<Camera2d, Error> {
        self.sb.call(Self::object_request(
            "getCamera2d",
            key.into_object_lookup(),
        ))
    }

    /// Finds a 3D camera by index or name.
    pub fn get_camera3d<L: IntoObjectLookup>(&mut self, key: L) -> Result<Camera3d, Error> {
        self.sb.call(Self::object_request(
            "getCamera3d",
            key.into_object_lookup(),
        ))
    }

    /// The loaded audio duration in milliseconds.
    pub fn audio_duration(&mut self) -> Result<f64, Error> {
        let result: crate::models::AudioDurationResult = self.sb.call(serde_json::json!({
            "op": "Generator.audioDuration"
        }))?;
        Ok(result.audio_duration)
    }

    /// `CreateSprite`.
    pub fn create_sprite(
        &mut self,
        layer: &str,
        path: &str,
        origin: OsbOrigin,
    ) -> Result<Handle, Error> {
        self.sb.create_sprite(layer, path, origin)
    }

    /// `CreateSprite` with an initial position.
    pub fn create_sprite_at(
        &mut self,
        layer: &str,
        path: &str,
        origin: OsbOrigin,
        position: Vector2,
    ) -> Result<Handle, Error> {
        self.sb.create_sprite_at(layer, path, origin, position)
    }

    /// `CreateAnimation`.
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
        self.sb.create_animation(
            layer,
            path,
            frames,
            frame_delay,
            loop_type,
            origin,
            position,
        )
    }

    /// `CreateSample`.
    pub fn create_sample(
        &mut self,
        layer: &str,
        path: &str,
        time: f64,
        volume: f64,
    ) -> Result<(), Error> {
        self.sb.create_sample(layer, path, time, volume)?;
        Ok(())
    }

    /// `GetBeatmap`.
    pub fn get_beatmap(&mut self) -> Result<Option<Beatmap>, Error> {
        self.sb.beatmap()
    }

    /// `GetFft`.
    pub fn get_fft(&mut self, time: f64, magnitudes: usize) -> Result<FftResult, Error> {
        self.sb.get_fft(time, magnitudes)
    }

    /// `GetTimingPointAt`.
    pub fn get_timing_point_at(&mut self, time: f64) -> Result<ControlPoint, Error> {
        self.sb.timing_point_at(time)
    }

    /// `GetControlPointAt`.
    pub fn get_control_point_at(&mut self, time: f64) -> Result<Option<ControlPoint>, Error> {
        self.sb.control_point_at(time)
    }

    /// `Random`.
    pub fn random(&mut self, min: f64, max: f64) -> Result<f64, Error> {
        self.sb.random(min, max)
    }

    /// The number of sprites on the storyboard.
    pub fn sprite_count(&mut self) -> Result<i32, Error> {
        self.sb.sprite_count()
    }

    /// The built storyboard model (`storyboard`), so `generate()`'s result can
    /// be read back like the runtime `Effect::generate` return value.
    pub fn storyboard(&mut self) -> Result<crate::models::Storyboard, Error> {
        self.sb.storyboard()
    }

    /// Imports a `.osb` storyboard (`ImportOsb`).
    pub fn import_osb(&mut self, text: &str) -> Result<(), Error> {
        self.sb.import_osb(text)?;
        Ok(())
    }

    /// `PositionAt`.
    pub fn position_at(&mut self, handle: &Handle, time: f64) -> Result<Vector2, Error> {
        Ok(*self.sb.sprite_state_at(handle, time)?.position)
    }

    /// `ScaleAt`.
    pub fn scale_at(&mut self, handle: &Handle, time: f64) -> Result<Vector2, Error> {
        Ok(*self.sb.sprite_state_at(handle, time)?.scale)
    }

    /// `RotationAt`.
    pub fn rotation_at(&mut self, handle: &Handle, time: f64) -> Result<f64, Error> {
        Ok(self.sb.sprite_state_at(handle, time)?.rotation)
    }

    /// `OpacityAt`.
    pub fn opacity_at(&mut self, handle: &Handle, time: f64) -> Result<f64, Error> {
        Ok(self.sb.sprite_state_at(handle, time)?.opacity)
    }

    /// `AnchorAt`: the sprite's sampled origin offset.
    pub fn anchor_at(&mut self, handle: &Handle, time: f64) -> Result<Vector2, Error> {
        self.sb.anchor_at(handle, time)
    }

    /// The underlying [`Runtime`], for command authoring.
    pub fn sb(&mut self) -> &mut Runtime {
        &mut self.sb
    }

    /// Starts a transaction: changes can be rolled back or committed.
    pub fn begin_transaction(&mut self) -> Result<(), Error> {
        self.sb.begin_transaction()?;
        Ok(())
    }

    /// Accepts the most recent transaction.
    pub fn commit_transaction(&mut self) -> Result<bool, Error> {
        Ok(self.sb.commit_transaction()?.value)
    }

    /// Restores the storyboard to the most recent transaction's start.
    pub fn rollback_transaction(&mut self) -> Result<bool, Error> {
        Ok(self.sb.rollback_transaction()?.value)
    }

    /// `OsbSprite.GetOriginVector`.
    pub fn get_origin_vector(origin: OsbOrigin, width: f64, height: f64) -> Result<Vector2, Error> {
        crate::Client::get_origin_vector(origin, width, height)
    }

    /// `OsbSprite.InScreenBounds`.
    pub fn in_screen_bounds(
        position: Vector2,
        size: Vector2,
        rotation: f64,
        origin: Vector2,
    ) -> Result<bool, Error> {
        crate::Client::in_screen_bounds(position, size, rotation, origin)
    }
}

/// An effect: implement [`Generate`] and run it with [`run`].
pub trait Generate {
    /// Builds the storyboard (`Generate`).
    fn generate(&mut self, generator: &mut Generator) -> Result<(), Error>;
}

/// Runs an effect's [`Generate`] against a fresh generator and returns it.
pub fn run<E: Generate>(
    effect: &mut E,
    options: impl Into<crate::osb_client::GeneratorOptions>,
) -> Result<Generator, Error> {
    let mut generator = Generator::new(options);
    effect.generate(&mut generator)?;
    Ok(generator)
}

#[cfg(test)]
mod tests {
    use crate::models::Easing;

    use super::*;

    struct Pulse;

    impl Generate for Pulse {
        fn generate(&mut self, generator: &mut Generator) -> Result<(), Error> {
            let handle = generator.create_sprite("Foreground", "sb/dot.png", OsbOrigin::Centre)?;
            generator
                .sb()
                .fade(&handle, 0.0, 100.0, 0.0, 1.0, Easing::None)?;
            Ok(())
        }
    }

    #[test]
    fn runs_a_generator_backed_effect() {
        let mut generator = run(&mut Pulse, (640.0, 480.0)).unwrap();
        assert_eq!(generator.width(), 640.0);
        assert_eq!(generator.sprite_count().unwrap(), 1);
    }

    #[test]
    fn reads_back_the_built_storyboard() {
        let mut generator = run(&mut Pulse, (640.0, 480.0)).unwrap();
        let storyboard = generator.storyboard().unwrap();
        let foreground = storyboard
            .layers
            .iter()
            .find(|layer| layer.identifier == "Foreground")
            .expect("foreground layer");
        assert_eq!(foreground.sprites[0].texture_path, "sb/dot.png");
        assert!(!foreground.sprites[0].commands.is_empty());
    }

    #[test]
    fn animates_and_samples_the_anchor() {
        let mut generator = Generator::new((640.0, 480.0));
        let handle = generator
            .create_sprite("Foreground", "sb/dot.png", OsbOrigin::Centre)
            .unwrap();
        generator
            .sb()
            .anchor(
                &handle,
                0.0,
                100.0,
                Vector2::new(0.0, 0.0),
                Vector2::new(10.0, 20.0),
                Easing::None,
            )
            .unwrap();
        let mid = generator.anchor_at(&handle, 50.0).unwrap();
        assert!((mid.x - 5.0).abs() < 1e-6);
        assert!((mid.y - 10.0).abs() < 1e-6);
    }
}
