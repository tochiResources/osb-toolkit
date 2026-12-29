#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/runtime/Layer.createSprite",
    tag = "Layer",
    operation_id = "Layer.createSprite",
    description = "Create a sprite on a layer or group and return its layer/sprite handle.",
    request_body = CreateSpriteRequest,
    responses((status = 200, description = "The new sprite handle on the layer or group", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn create_sprite() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createAnimation",
    tag = "Layer",
    operation_id = "Layer.createAnimation",
    description = "Create an animation sprite on a layer or group and return its layer/sprite handle.",
    request_body = CreateAnimationRequest,
    responses((status = 200, description = "The new animation handle on the layer or group", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn create_animation() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createSample",
    tag = "Layer",
    operation_id = "Layer.createSample",
    description = "Create a sound sample on a layer or group and return its layer/sample handle.",
    request_body = CreateSampleRequest,
    responses((status = 200, description = "The new sample handle on the layer or group", body = SampleHandle))
)]
#[allow(dead_code)]
pub(crate) fn create_sample() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.getSprite",
    tag = "Layer",
    operation_id = "Layer.getSprite",
    description = "Look up a sprite (animations excluded) on the layer by index.",
    request_body = LayerObjectRequest,
    responses((status = 200, description = "The sprite handle", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn layer_get_sprite() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.getAnimation",
    tag = "Layer",
    operation_id = "Layer.getAnimation",
    description = "Look up a animation on the layer by index.",
    request_body = LayerObjectRequest,
    responses((status = 200, description = "The animation handle", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn layer_get_animation() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.getSample",
    tag = "Layer",
    operation_id = "Layer.getSample",
    description = "Look up a sample on the layer by index.",
    request_body = LayerObjectRequest,
    responses((status = 200, description = "The sample handle", body = SampleHandle))
)]
#[allow(dead_code)]
pub(crate) fn layer_get_sample() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.getSprite",
    tag = "Group",
    operation_id = "Group.getSprite",
    description = "Look up a sprite (animations excluded) on the group by index.",
    request_body = LayerObjectRequest,
    responses((status = 200, description = "The sprite handle", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn group_get_sprite() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.getAnimation",
    tag = "Group",
    operation_id = "Group.getAnimation",
    description = "Look up a animation on the group by index.",
    request_body = LayerObjectRequest,
    responses((status = 200, description = "The animation handle", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn group_get_animation() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.getSample",
    tag = "Group",
    operation_id = "Group.getSample",
    description = "Look up a sample on the group by index.",
    request_body = LayerObjectRequest,
    responses((status = 200, description = "The sample handle", body = SampleHandle))
)]
#[allow(dead_code)]
pub(crate) fn group_get_sample() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.sprites",
    tag = "Layer",
    operation_id = "Layer.sprites",
    description = "Return the sprites attached to the layer or group.",
    request_body = GroupRequest,
    responses((status = 200, description = "The layer or group's sprites", body = SpritesResult))
)]
#[allow(dead_code)]
pub(crate) fn layer_sprites() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.samples",
    tag = "Layer",
    operation_id = "Layer.samples",
    description = "Return the sound samples attached to the layer or group.",
    request_body = GroupRequest,
    responses((status = 200, description = "The layer or group's sound samples", body = SamplesResult))
)]
#[allow(dead_code)]
pub(crate) fn layer_samples() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createGroup",
    tag = "Layer",
    operation_id = "Layer.createGroup",
    description = "Create a nested child group under this layer or group and return its handle.",
    request_body = GroupRequest,
    responses((status = 200, description = "The created group handle inside the parent group", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn create_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.reverseDepth",
    tag = "Layer",
    operation_id = "Layer.reverseDepth",
    description = "Set whether the layer or group emits its children in reverse depth order.",
    request_body = GroupReverseDepthRequest,
    responses((status = 200, description = "The layer or group reverse-depth flag was updated", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_reverse_depth() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.addIndex",
    tag = "Layer",
    operation_id = "Layer.addIndex",
    description = "Record a depth index on the layer or group for ordering diagnostics and exports.",
    request_body = GroupAddIndexRequest,
    responses((status = 200, description = "The depth index was recorded on the layer or group", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_add_index() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.indexes",
    tag = "Layer",
    operation_id = "Layer.indexes",
    description = "Return the layer or group's recorded depth indexes with their lowest and highest bounds.",
    request_body = GroupRequest,
    responses((status = 200, description = "The layer or group's indexes and bounds", body = GroupIndexesResult))
)]
#[allow(dead_code)]
pub(crate) fn group_indexes() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.changePosition",
    tag = "Layer",
    operation_id = "Layer.changePosition",
    description = "Move the layer or group to a different standard osu! layer.",
    request_body = GroupChangePositionRequest,
    responses((status = 200, description = "The layer or group was moved to the requested osu! layer", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_change_position() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.moveToTop",
    tag = "Layer",
    operation_id = "Layer.moveToTop",
    description = "Move the layer or group last among its siblings so it draws above them.",
    request_body = GroupRequest,
    responses((status = 200, description = "The layer or group was moved to draw above its siblings", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_move_to_top() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.moveToBottom",
    tag = "Layer",
    operation_id = "Layer.moveToBottom",
    description = "Move the layer or group first among its siblings so it draws below them.",
    request_body = GroupRequest,
    responses((status = 200, description = "The layer or group was moved to draw below its siblings", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_move_to_bottom() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.flush",
    tag = "Layer",
    operation_id = "Layer.flush",
    description = "Flush zero-duration sprites from the layer or group and return the removed count.",
    request_body = GroupRequest,
    responses((status = 200, description = "The number of sprites removed", body = GroupFlushResult))
)]
#[allow(dead_code)]
pub(crate) fn group_flush() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.discard",
    tag = "Layer",
    operation_id = "Layer.discard",
    description = "Discard the layer or group and its contents from the storyboard, returning the top-level layer count.",
    request_body = GroupRequest,
    responses((status = 200, description = "The remaining top-level layer count", body = GroupDiscardResult))
)]
#[allow(dead_code)]
pub(crate) fn group_discard() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.discardSprite",
    tag = "Layer",
    operation_id = "Layer.discardSprite",
    description = "Exclude a sprite from storyboard output and report whether it existed.",
    request_body = HandleRequest,
    responses((status = 200, description = "Whether the sprite was discarded", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn group_discard_sprite() {}

// -- group class surface ----------------------------------------------------

#[utoipa::path(
    post,
    path = "/runtime/Group.createSprite",
    tag = "Group",
    operation_id = "Group.createSprite",
    description = "Create a sprite inside this group and return its layer/sprite handle.",
    request_body = CreateSpriteRequest,
    responses((status = 200, description = "The new sprite handle inside the group", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn group_create_sprite() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.createAnimation",
    tag = "Group",
    operation_id = "Group.createAnimation",
    description = "Create an animation sprite inside this group and return its layer/sprite handle.",
    request_body = CreateAnimationRequest,
    responses((status = 200, description = "The new animation handle inside the group", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn group_create_animation() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.createSample",
    tag = "Group",
    operation_id = "Group.createSample",
    description = "Create a sound sample inside this group and return its layer/sample handle.",
    request_body = CreateSampleRequest,
    responses((status = 200, description = "The new sample handle inside the group", body = SampleHandle))
)]
#[allow(dead_code)]
pub(crate) fn group_create_sample() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.createGroup",
    tag = "Group",
    operation_id = "Group.createGroup",
    description = "Create a nested child group inside this group and return its handle.",
    request_body = GroupRequest,
    responses((status = 200, description = "The created nested group handle under the layer or group", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn group_create_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.sprites",
    tag = "Group",
    operation_id = "Group.sprites",
    description = "Return the sprites directly attached to this group.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group's sprites", body = SpritesResult))
)]
#[allow(dead_code)]
pub(crate) fn group_sprites() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.samples",
    tag = "Group",
    operation_id = "Group.samples",
    description = "Return the sound samples directly attached to this group.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group's sound samples", body = SamplesResult))
)]
#[allow(dead_code)]
pub(crate) fn group_samples() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.flush",
    tag = "Group",
    operation_id = "Group.flush",
    description = "Flush zero-duration sprites from the group and return the removed count.",
    request_body = GroupRequest,
    responses((status = 200, description = "The number of sprites removed", body = GroupFlushResult))
)]
#[allow(dead_code)]
pub(crate) fn group_flush_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.discard",
    tag = "Group",
    operation_id = "Group.discard",
    description = "Discard the group and its contents from the storyboard, returning the top-level layer count.",
    request_body = GroupRequest,
    responses((status = 200, description = "The remaining top-level layer count", body = GroupDiscardResult))
)]
#[allow(dead_code)]
pub(crate) fn group_discard_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.discardSprite",
    tag = "Group",
    operation_id = "Group.discardSprite",
    description = "Exclude a direct child sprite of the group from output and report whether it existed.",
    request_body = HandleRequest,
    responses((status = 200, description = "Whether the sprite was discarded", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn group_discard_sprite_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.reverseDepth",
    tag = "Group",
    operation_id = "Group.reverseDepth",
    description = "Set whether the group's children are emitted in reverse depth order.",
    request_body = GroupReverseDepthRequest,
    responses((status = 200, description = "The group reverse-depth flag was updated", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_reverse_depth_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.addIndex",
    tag = "Group",
    operation_id = "Group.addIndex",
    description = "Record a depth index on the group for ordering diagnostics and exports.",
    request_body = GroupAddIndexRequest,
    responses((status = 200, description = "The depth index was recorded on the group", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_add_index_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.indexes",
    tag = "Group",
    operation_id = "Group.indexes",
    description = "Return the group's recorded depth indexes with their lowest and highest bounds.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group's indexes and bounds", body = GroupIndexesResult))
)]
#[allow(dead_code)]
pub(crate) fn group_indexes_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.changePosition",
    tag = "Group",
    operation_id = "Group.changePosition",
    description = "Move the group to a different standard osu! layer.",
    request_body = GroupChangePositionRequest,
    responses((status = 200, description = "The group was moved to the requested osu! layer", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_change_position_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.moveToTop",
    tag = "Group",
    operation_id = "Group.moveToTop",
    description = "Move the group last among its siblings so it draws above them.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group was moved to draw above its siblings", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_move_to_top_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.moveToBottom",
    tag = "Group",
    operation_id = "Group.moveToBottom",
    description = "Move the group first among its siblings so it draws below them.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group was moved to draw below its siblings", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_move_to_bottom_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.command",
    tag = "Group",
    operation_id = "Group.command",
    description = "Append a transform command to the group that applies vector math to all descendant sprites.",
    request_body = GroupCommandRequest,
    responses((status = 200, description = "The transform command was appended to the group", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_command() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.stateAt",
    tag = "Group",
    operation_id = "Group.stateAt",
    description = "Sample the group's transform state at a time.",
    request_body = GroupTimeRequest,
    responses((status = 200, description = "The sampled group state", body = SpriteState))
)]
#[allow(dead_code)]
pub(crate) fn group_state_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.commands",
    tag = "Group",
    operation_id = "Group.commands",
    description = "Return the group's transform commands, loops and triggers.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group's commands, loops and triggers", body = SpriteCommandsResult))
)]
#[allow(dead_code)]
pub(crate) fn group_commands() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.commandStats",
    tag = "Group",
    operation_id = "Group.commandStats",
    description = "Return command counts, costs, bounds and diagnostics for the group transform.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group's command statistics", body = SpriteCommandStats))
)]
#[allow(dead_code)]
pub(crate) fn group_command_stats() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.clearAllCommands",
    tag = "Group",
    operation_id = "Group.clearAllCommands",
    description = "Remove all transform commands from the group and report whether any were cleared.",
    request_body = GroupClearRequest,
    responses((status = 200, description = "Whether any commands were cleared", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn group_clear_all_commands() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.clearCommands",
    tag = "Group",
    operation_id = "Group.clearCommands",
    description = "Clear group transform commands matching a kind or time range.",
    request_body = GroupClearCommandsRequest,
    responses((status = 200, description = "Whether any commands were cleared", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn group_clear_commands() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.isActive",
    tag = "Group",
    operation_id = "Group.isActive",
    description = "Return whether any group transform command is active at the requested time.",
    request_body = GroupTimeRequest,
    responses((status = 200, description = "Whether a group command is active", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn group_is_active() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.inScreenBounds",
    tag = "Group",
    operation_id = "Group.inScreenBounds",
    description = "Check whether the group's sampled bounds intersect the screen at a time.",
    request_body = GroupBoundsRequest,
    responses((status = 200, description = "Whether the group's bounds intersect the screen", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn group_in_screen_bounds() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.timeRange",
    tag = "Group",
    operation_id = "Group.timeRange",
    description = "Return the group's transform command time span.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group's transform time span", body = TimeRangeResult))
)]
#[allow(dead_code)]
pub(crate) fn group_time_range() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.setInitialState",
    tag = "Group",
    operation_id = "Group.setInitialState",
    description = "Update the group's initial position, scale, rotation, opacity, color, anchor or flags.",
    request_body = GroupInitialStateRequest,
    responses((status = 200, description = "The updated group state", body = SpriteState))
)]
#[allow(dead_code)]
pub(crate) fn group_set_initial_state() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createText",
    tag = "Layer",
    operation_id = "Layer.createText",
    description = "Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.",
    request_body = LayerTextCreateRequest,
    responses((status = 200, description = "The group holding the text's unit sprites, in reading order", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn layer_create_text() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.createText",
    tag = "Group",
    operation_id = "Group.createText",
    description = "Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.",
    request_body = LayerTextCreateRequest,
    responses((status = 200, description = "The group holding the text's unit sprites, in reading order", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn group_create_text() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createGameplayHitobjects",
    tag = "Layer",
    operation_id = "Layer.createGameplayHitobjects",
    description = "Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.",
    request_body = LayerHitobjectsCreateRequest,
    responses((status = 200, description = "The group holding the gameplay's sprites and commands", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn layer_create_gameplay_hitobjects() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createGameplayCursor",
    tag = "Layer",
    operation_id = "Layer.createGameplayCursor",
    description = "Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.",
    request_body = LayerAutopilotCursorCreateRequest,
    responses((status = 200, description = "The group holding the cursor's sprites and commands", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn layer_create_gameplay_cursor() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createGameplaySpinners",
    tag = "Layer",
    operation_id = "Layer.createGameplaySpinners",
    description = "Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.",
    request_body = LayerSpinnerCreateRequest,
    responses((status = 200, description = "The group holding the spinner sprites and commands", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn layer_create_gameplay_spinners() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.configure",
    tag = "Layer",
    operation_id = "Layer.configure",
    description = "Set the layer's or group's static configuration: reverse depth and in/out points applied to every sprite and sample in it (intersected with their own).",
    request_body = LayerConfigureRequest,
    responses((status = 200, description = "The layer configuration was updated", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn layer_configure() {}
