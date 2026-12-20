#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/runtime/Sprite.command",
    tag = "Sprite",
    operation_id = "Sprite.command",
    description = "Append a typed sprite command such as move, scale, fade or parameter.",
    request_body = CommandRequest,
    responses((status = 200, description = "The command was appended to the sprite", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn command() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.startLoopGroup",
    tag = "Sprite",
    operation_id = "Sprite.startLoopGroup",
    description = "Start a loop command group on the sprite with a count and start time.",
    request_body = StartLoopGroupRequest,
    responses((status = 200, description = "The loop group was started on the sprite", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn start_loop_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.endGroup",
    tag = "Sprite",
    operation_id = "Sprite.endGroup",
    description = "Close the most recent loop or trigger command group on the sprite.",
    request_body = HandleRequest,
    responses((status = 200, description = "The active loop or trigger group was closed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn end_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.startTriggerGroup",
    tag = "Sprite",
    operation_id = "Sprite.startTriggerGroup",
    description = "Start a trigger command group on the sprite with a name, time span and group id.",
    request_body = StartTriggerGroupRequest,
    responses((status = 200, description = "The trigger group was started on the sprite", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn start_trigger_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.stateAt",
    tag = "Sprite",
    operation_id = "Sprite.stateAt",
    description = "Sample the sprite's position, scale, rotation, opacity, color and flags at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The sampled sprite state", body = SpriteState))
)]
#[allow(dead_code)]
pub(crate) fn sprite_state_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.info",
    tag = "Sprite",
    operation_id = "Sprite.info",
    description = "Return the sprite's identifier, texture, origin and initial state.",
    request_body = HandleRequest,
    responses((status = 200, description = "The sprite's initial state", body = SpriteInfo))
)]
#[allow(dead_code)]
pub(crate) fn sprite_info() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.commands",
    tag = "Sprite",
    operation_id = "Sprite.commands",
    description = "Return the sprite's top-level commands, loop groups and trigger groups.",
    request_body = HandleRequest,
    responses((status = 200, description = "The sprite's commands, loops and triggers", body = SpriteCommandsResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_commands() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.commandStats",
    tag = "Sprite",
    operation_id = "Sprite.commandStats",
    description = "Return command counts, costs, bounds and diagnostics for the sprite.",
    request_body = HandleRequest,
    responses((status = 200, description = "The sprite's command counts, costs, bounds and diagnostics", body = SpriteCommandStats))
)]
#[allow(dead_code)]
pub(crate) fn sprite_command_stats() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.clearAllCommands",
    tag = "Sprite",
    operation_id = "Sprite.clearAllCommands",
    description = "Remove all commands from the sprite and report whether any were cleared.",
    request_body = SpriteClearRequest,
    responses((status = 200, description = "Whether any commands were cleared", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_clear_all_commands() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.clearCommands",
    tag = "Sprite",
    operation_id = "Sprite.clearCommands",
    description = "Clear sprite commands matching a kind, time range or selector.",
    request_body = SpriteClearCommandsRequest,
    responses((status = 200, description = "Whether any commands were cleared", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_clear_commands() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.isActive",
    tag = "Sprite",
    operation_id = "Sprite.isActive",
    description = "Return whether any sprite command is active at the requested time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "Whether any command is active at the time", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_is_active() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.inScreenBounds",
    tag = "Sprite",
    operation_id = "Sprite.inScreenBounds",
    description = "Check whether the sprite's sampled bounds intersect the screen at a time.",
    request_body = SpriteBoundsRequest,
    responses((status = 200, description = "Whether the sprite's sampled bounds intersect the screen", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_in_screen_bounds() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.timeRange",
    tag = "Sprite",
    operation_id = "Sprite.timeRange",
    description = "Return the sprite's effective command time span.",
    request_body = HandleRequest,
    responses((status = 200, description = "The sprite's command time span", body = TimeRangeResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_time_range() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.setInitialState",
    tag = "Sprite",
    operation_id = "Sprite.setInitialState",
    description = "Update the sprite's initial texture, origin, position, transform or flags.",
    request_body = SpriteInitialStateRequest,
    responses((status = 200, description = "The updated sprite state", body = SpriteInfo))
)]
#[allow(dead_code)]
pub(crate) fn sprite_set_initial_state() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.writeOsb",
    tag = "Sprite",
    operation_id = "Sprite.writeOsb",
    description = "Write the sprite as .osb text using optional writer settings.",
    request_body = SpriteWriteOsbRequest,
    responses((status = 200, description = "The sprite's `.osb` text", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_write_osb() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.setName",
    tag = "Sprite",
    operation_id = "Sprite.setName",
    description = "Set the sprite's display name.",
    request_body = SpriteNameRequest,
    responses((status = 200, description = "The sprite display name was updated", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_set_name() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.setExclude",
    tag = "Sprite",
    operation_id = "Sprite.setExclude",
    description = "Set whether the sprite is excluded from storyboard output.",
    request_body = SpriteExcludeRequest,
    responses((status = 200, description = "The sprite excluded flag was updated", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_set_exclude() {}

#[utoipa::path(
    post,
    path = "/bridge/Text.measure",
    tag = "Text",
    operation_id = "Text.measure",
    description = "Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.",
    request_body = TextMeasureRequest,
    responses((status = 200, description = "The measured layout", body = TextMetrics))
)]
#[allow(dead_code)]
pub(crate) fn text_measure() {}

#[utoipa::path(
    post,
    path = "/bridge/Text.createStyle",
    tag = "Text",
    operation_id = "Text.createStyle",
    description = "Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.",
    request_body = TextStyleCreateRequest,
    responses((status = 200, description = "The text style", body = TextStyle))
)]
#[allow(dead_code)]
pub(crate) fn text_create_style() {}

#[utoipa::path(
    post,
    path = "/bridge/Text.render",
    tag = "Text",
    operation_id = "Text.render",
    description = "Render a whole text into one image with a font, style and image effects.",
    request_body = TextRenderRequest,
    responses((status = 200, description = "The rendered image and its layout", body = TextImage))
)]
#[allow(dead_code)]
pub(crate) fn text_render() {}

#[utoipa::path(
    post,
    path = "/bridge/Text.renderUnits",
    tag = "Text",
    operation_id = "Text.renderUnits",
    description = "Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.",
    request_body = TextUnitsRequest,
    responses((status = 200, description = "The rendered units and the layout", body = TextUnitsResult))
)]
#[allow(dead_code)]
pub(crate) fn text_render_units() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.switchTexture",
    tag = "Sprite",
    operation_id = "Sprite.switchTexture",
    description = "Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).",
    request_body = SpriteSwitchTextureRequest,
    responses((status = 200, description = "The handle of the sprite showing the new texture", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn sprite_switch_texture() {}

#[utoipa::path(
    post,
    path = "/bridge/Text.layout",
    tag = "Text",
    operation_id = "Text.layout",
    description = "Lay out text against a bitmap glyph atlas and return positioned glyphs.",
    request_body = TextLayoutRequest,
    responses((status = 200, description = "The laid-out glyphs", body = TextLayoutResult))
)]
#[allow(dead_code)]
pub(crate) fn text_layout() {}

#[utoipa::path(
    post,
    path = "/bridge/Text.plane",
    tag = "Text",
    operation_id = "Text.plane",
    description = "Create a 3D text node ready to add to a scene from laid-out glyphs.",
    request_body = TextLayoutRequest,
    responses((status = 200, description = "A text node ready for a scene", body = Node3d))
)]
#[allow(dead_code)]
pub(crate) fn text_plane() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.info",
    tag = "Animation",
    operation_id = "Animation.info",
    description = "Return the animation sprite's initial state and frame metadata.",
    request_body = HandleRequest,
    responses((status = 200, description = "The animation sprite's initial state and animation metadata", body = AnimationInfo))
)]
#[allow(dead_code)]
pub(crate) fn animation_info() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.stateAt",
    tag = "Animation",
    operation_id = "Animation.stateAt",
    description = "Sample the animation sprite's state at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The sampled animation sprite state", body = AnimationState))
)]
#[allow(dead_code)]
pub(crate) fn animation_state_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.frameAt",
    tag = "Animation",
    operation_id = "Animation.frameAt",
    description = "Return the frame index active at the requested time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The active animation frame", body = FrameIndexResult))
)]
#[allow(dead_code)]
pub(crate) fn animation_frame_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.loopDuration",
    tag = "Animation",
    operation_id = "Animation.loopDuration",
    description = "Return the duration of one complete animation loop in milliseconds.",
    request_body = HandleRequest,
    responses((status = 200, description = "The duration of one animation loop in milliseconds", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn animation_loop_duration() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.endTime",
    tag = "Animation",
    operation_id = "Animation.endTime",
    description = "Return the effective end time of the animation sprite in milliseconds.",
    request_body = HandleRequest,
    responses((status = 200, description = "The animation's effective end time in milliseconds", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn animation_end_time() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.texturePathAt",
    tag = "Animation",
    operation_id = "Animation.texturePathAt",
    description = "Return the frame-numbered texture path active at the requested time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The frame-numbered texture path at the time", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn animation_texture_path_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sample.create",
    tag = "Sample",
    operation_id = "Sample.create",
    description = "Create a sound sample on a target layer and return its handle.",
    request_body = CreateSampleRequest,
    responses((status = 200, description = "The created sample handle", body = SampleHandle))
)]
#[allow(dead_code)]
pub(crate) fn sample_create() {}

#[utoipa::path(
    post,
    path = "/runtime/Sample.info",
    tag = "Sample",
    operation_id = "Sample.info",
    description = "Return a sample's path, time, volume and exclusion state.",
    request_body = SampleHandleRequest,
    responses((status = 200, description = "The sample's state and identity", body = SampleInfo))
)]
#[allow(dead_code)]
pub(crate) fn sample_info() {}

#[utoipa::path(
    post,
    path = "/runtime/Sample.setExclude",
    tag = "Sample",
    operation_id = "Sample.setExclude",
    description = "Set whether a sample is excluded from storyboard output.",
    request_body = SampleExcludeRequest,
    responses((status = 200, description = "The sample excluded flag was updated", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn sample_set_exclude() {}

#[utoipa::path(
    post,
    path = "/runtime/Sample.writeOsb",
    tag = "Sample",
    operation_id = "Sample.writeOsb",
    description = "Write a sample as its .osb line with optional export settings.",
    request_body = SampleWriteOsbRequest,
    responses((status = 200, description = "The sample's `.osb` line", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn sample_write_osb() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.configure",
    tag = "Sprite",
    operation_id = "Sprite.configure",
    description = "Set the sprite's static configuration (name, export flags and After Effects-style in/out points) and return its information. Output clips the commands to the in/out points like a texture switch: commands crossing a point are split there and the state at the in point is held.",
    request_body = SpriteConfigureRequest,
    responses((status = 200, description = "The configured sprite information", body = SpriteInfo))
)]
#[allow(dead_code)]
pub(crate) fn sprite_configure() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.configure",
    tag = "Animation",
    operation_id = "Animation.configure",
    description = "Set the animation's static configuration (name, export flags and After Effects-style in/out points) and return its information.",
    request_body = SpriteConfigureRequest,
    responses((status = 200, description = "The configured animation information", body = AnimationInfo))
)]
#[allow(dead_code)]
pub(crate) fn animation_configure() {}

#[utoipa::path(
    post,
    path = "/runtime/Sample.configure",
    tag = "Sample",
    operation_id = "Sample.configure",
    description = "Set the sample's static configuration (export flag and in/out points; a sample playing outside them is dropped from output) and return its information.",
    request_body = SampleConfigureRequest,
    responses((status = 200, description = "The configured sample information", body = SampleInfo))
)]
#[allow(dead_code)]
pub(crate) fn sample_configure() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.moveEasingAt",
    tag = "Sprite",
    operation_id = "Sprite.moveEasingAt",
    description = "Sample the eased normalized progress (0..1) of the active move command on the sprite at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The eased normalized progress at the requested time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_move_easing_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.moveXEasingAt",
    tag = "Sprite",
    operation_id = "Sprite.moveXEasingAt",
    description = "Sample the eased normalized progress (0..1) of the active moveX command on the sprite at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The eased normalized progress at the requested time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_move_x_easing_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.moveYEasingAt",
    tag = "Sprite",
    operation_id = "Sprite.moveYEasingAt",
    description = "Sample the eased normalized progress (0..1) of the active moveY command on the sprite at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The eased normalized progress at the requested time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_move_y_easing_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.scaleEasingAt",
    tag = "Sprite",
    operation_id = "Sprite.scaleEasingAt",
    description = "Sample the eased normalized progress (0..1) of the active scale command on the sprite at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The eased normalized progress at the requested time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_scale_easing_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.scaleVecEasingAt",
    tag = "Sprite",
    operation_id = "Sprite.scaleVecEasingAt",
    description = "Sample the eased normalized progress (0..1) of the active scaleVec command on the sprite at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The eased normalized progress at the requested time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_scale_vec_easing_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.rotateEasingAt",
    tag = "Sprite",
    operation_id = "Sprite.rotateEasingAt",
    description = "Sample the eased normalized progress (0..1) of the active rotate command on the sprite at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The eased normalized progress at the requested time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_rotate_easing_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.fadeEasingAt",
    tag = "Sprite",
    operation_id = "Sprite.fadeEasingAt",
    description = "Sample the eased normalized progress (0..1) of the active fade command on the sprite at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The eased normalized progress at the requested time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_fade_easing_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.colorEasingAt",
    tag = "Sprite",
    operation_id = "Sprite.colorEasingAt",
    description = "Sample the eased normalized progress (0..1) of the active color command on the sprite at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The eased normalized progress at the requested time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_color_easing_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.colorHsbEasingAt",
    tag = "Sprite",
    operation_id = "Sprite.colorHsbEasingAt",
    description = "Sample the eased normalized progress (0..1) of the active colorHsb command on the sprite at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The eased normalized progress at the requested time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_color_hsb_easing_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.anchorEasingAt",
    tag = "Sprite",
    operation_id = "Sprite.anchorEasingAt",
    description = "Sample the eased normalized progress (0..1) of the active anchor command on the sprite at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The eased normalized progress at the requested time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_anchor_easing_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.parameterEasingAt",
    tag = "Sprite",
    operation_id = "Sprite.parameterEasingAt",
    description = "Sample the eased normalized progress (0..1) of the active parameter command on the sprite at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The eased normalized progress at the requested time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_parameter_easing_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.additiveEasingAt",
    tag = "Sprite",
    operation_id = "Sprite.additiveEasingAt",
    description = "Sample the eased normalized progress (0..1) of the active additive command on the sprite at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The eased normalized progress at the requested time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_additive_easing_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.flipHEasingAt",
    tag = "Sprite",
    operation_id = "Sprite.flipHEasingAt",
    description = "Sample the eased normalized progress (0..1) of the active flipH command on the sprite at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The eased normalized progress at the requested time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_flip_h_easing_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.flipVEasingAt",
    tag = "Sprite",
    operation_id = "Sprite.flipVEasingAt",
    description = "Sample the eased normalized progress (0..1) of the active flipV command on the sprite at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The eased normalized progress at the requested time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_flip_v_easing_at() {}
