#[allow(unused_imports)]
use super::*;

// commands
impl Runtime {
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

    pub(super) fn command(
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
}
