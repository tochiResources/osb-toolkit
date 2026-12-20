#[allow(unused_imports)]
use super::*;

// objects
impl Storyboard {
    // -- creation forwarders ------------------------------------------------

    /// Creates a sprite on `target` and returns a non-borrowing handle.
    pub fn create_sprite<T: SpriteTarget>(
        &mut self,
        target: T,
        texture_path: impl Into<String>,
        origin: OsbOrigin,
    ) -> SpriteHandle {
        let layer = target.resolve(self);
        let sprite = self.layers[layer].len();
        self.layers[layer].create_sprite(texture_path, origin);
        SpriteHandle { layer, sprite }
    }

    /// Creates a positioned sprite and returns a non-borrowing handle.
    pub fn create_sprite_at<T: SpriteTarget>(
        &mut self,
        target: T,
        texture_path: impl Into<String>,
        origin: OsbOrigin,
        position: crate::math::Vec2,
    ) -> SpriteHandle {
        let layer = target.resolve(self);
        let sprite = self.layers[layer].len();
        self.layers[layer].create_sprite_at(texture_path, origin, position);
        SpriteHandle { layer, sprite }
    }

    /// Creates an animation and returns a non-borrowing handle.
    #[allow(clippy::too_many_arguments)]
    pub fn create_animation<T: SpriteTarget>(
        &mut self,
        target: T,
        texture_path: impl Into<String>,
        frame_count: i32,
        frame_delay: f64,
        loop_type: OsbLoopType,
        origin: OsbOrigin,
        position: crate::math::Vec2,
    ) -> SpriteHandle {
        let layer = target.resolve(self);
        let sprite = self.layers[layer].len();
        self.layers[layer].create_animation(
            texture_path,
            frame_count,
            frame_delay,
            loop_type,
            origin,
            position,
        );
        SpriteHandle { layer, sprite }
    }

    /// Creates a sound sample on `target` and returns a non-borrowing handle.
    pub fn create_sample<T: SpriteTarget>(
        &mut self,
        target: T,
        path: impl Into<String>,
        time: f64,
        volume: f64,
    ) -> SampleHandle {
        let layer = target.resolve(self);
        let sample = self.layers[layer].samples().len();
        self.layers[layer].create_sample(path, time, volume);
        SampleHandle { layer, sample }
    }

    /// Borrows a sound sample by handle, or `None` when the handle is stale.
    pub fn sample(&self, handle: SampleHandle) -> Option<&OsbSample> {
        self.layers.get(handle.layer)?.samples().get(handle.sample)
    }

    /// Mutably borrows a sound sample by handle, or `None` when stale.
    pub fn sample_mut(&mut self, handle: SampleHandle) -> Option<&mut OsbSample> {
        self.layers
            .get_mut(handle.layer)?
            .samples_mut()
            .get_mut(handle.sample)
    }

    /// Marks a sample as excluded from output (`Discard`), returning whether
    /// the handle was valid.
    pub fn discard_sample(&mut self, handle: SampleHandle) -> bool {
        match self.sample_mut(handle) {
            Some(sample) => {
                sample.exclude = true;
                true
            }
            None => false,
        }
    }

    /// Borrows a sprite by handle.
    pub fn sprite(&self, handle: SpriteHandle) -> &OsbSprite {
        &self.layers[handle.layer].sprites()[handle.sprite]
    }

    /// Mutably borrows a sprite by handle.
    pub fn sprite_mut(&mut self, handle: SpriteHandle) -> &mut OsbSprite {
        self.layers[handle.layer]
            .sprite_mut(handle.sprite)
            .expect("sprite handle is valid for the storyboard that produced it")
    }

    /// Mutably borrows a sprite by handle, or `None` when the handle is stale.
    pub fn sprite_mut_opt(&mut self, handle: SpriteHandle) -> Option<&mut OsbSprite> {
        self.layers.get_mut(handle.layer)?.sprite_mut(handle.sprite)
    }

    // Command forwarders used by generated code for a sprite held as a
    // [`SpriteHandle`]. The receiver is the storyboard itself, so a command whose
    // argument reads the same sprite (`scale(h, sprite(h).scale_at(t).x, ..)`)
    // borrows it once as the receiver (`vec.push(vec.len())` two-phase) instead
    // of through a `&mut OsbSprite` reference.
    pub fn move_(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .move_(start_time, end_time, start, end, easing);
    }

    pub fn move_x(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .move_x(start_time, end_time, start, end, easing);
    }

    pub fn move_y(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .move_y(start_time, end_time, start, end, easing);
    }

    pub fn scale(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .scale(start_time, end_time, start, end, easing);
    }

    pub fn scale_vec(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .scale_vec(start_time, end_time, start, end, easing);
    }

    pub fn rotate(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .rotate(start_time, end_time, start, end, easing);
    }

    pub fn fade(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .fade(start_time, end_time, start, end, easing);
    }

    pub fn color(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Color4,
        end: Color4,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .color(start_time, end_time, start, end, easing);
    }

    pub fn color_hsb(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Color4,
        end: Color4,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .color_hsb(start_time, end_time, start, end, easing);
    }

    #[allow(clippy::too_many_arguments)]
    pub fn parameter(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        parameter: ParameterType,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .parameter(start_time, end_time, parameter, start, end, easing);
    }

    /// Animates a sprite's origin offset (`Anchor`).
    pub fn anchor(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) {
        self.sprite_mut(handle)
            .anchor(start_time, end_time, start, end, easing);
    }

    pub fn start_loop_group(
        &mut self,
        handle: SpriteHandle,
        start_time: impl Into<f64>,
        count: impl Into<f64>,
    ) {
        self.sprite_mut(handle).start_loop_group(start_time, count);
    }

    pub fn end_group(&mut self, handle: SpriteHandle) {
        self.sprite_mut(handle).end_group();
    }

    pub fn start_trigger_group(
        &mut self,
        handle: SpriteHandle,
        name: impl Into<String>,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        group: i32,
    ) {
        self.sprite_mut(handle)
            .start_trigger_group(name, start_time, end_time, group);
    }
}
