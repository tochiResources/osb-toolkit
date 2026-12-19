#[allow(unused_imports)]
use super::*;

/// A storyboard group bound to a runtime: the `StoryboardGroup` surface with
/// the handle implicit (the flat `*_on`/`group_*` methods on [`Runtime`] are the
/// handle-first equivalents).
pub struct Group<'a> {
    pub(super) sb: &'a mut Runtime,
    pub(super) handle: LayerHandle,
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
