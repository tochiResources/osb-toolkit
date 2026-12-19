#[allow(unused_imports)]
use super::*;

// objects
impl Runtime {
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
}
