#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/StoryboardField.getSizeCompact",
    tag = "StoryboardField",
    operation_id = "StoryboardField.getSizeCompact",
    description = "Return the compact 4:3 storyboard canvas size (640x480).",
    responses((status = 200, description = "The compact storyboard size (640x480)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn storyboard_field_get_size_compact() {}

#[utoipa::path(
    post,
    path = "/bridge/StoryboardField.getSizeWidescreen",
    tag = "StoryboardField",
    operation_id = "StoryboardField.getSizeWidescreen",
    description = "Return the widescreen 16:9 storyboard canvas size (854x480).",
    responses((status = 200, description = "The widescreen storyboard size (854x480)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn storyboard_field_get_size_widescreen() {}

#[utoipa::path(
    post,
    path = "/bridge/StoryboardField.getBoundsCompact",
    tag = "StoryboardField",
    operation_id = "StoryboardField.getBoundsCompact",
    description = "Return the compact storyboard bounds (0, 0) to (640, 480).",
    responses((status = 200, description = "The compact storyboard bounds", body = Box2))
)]
#[allow(dead_code)]
pub(crate) fn storyboard_field_get_bounds_compact() {}

#[utoipa::path(
    post,
    path = "/bridge/StoryboardField.getBoundsWidescreen",
    tag = "StoryboardField",
    operation_id = "StoryboardField.getBoundsWidescreen",
    description = "Return the widescreen storyboard bounds (-107, 0) to (747, 480).",
    responses((status = 200, description = "The widescreen storyboard bounds", body = Box2))
)]
#[allow(dead_code)]
pub(crate) fn storyboard_field_get_bounds_widescreen() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.call",
    tag = "Command",
    operation_id = "Command.call",
    description = "Dispatch a raw storyboard command helper by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The transformed command list", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.call",
    tag = "Origin",
    operation_id = "Origin.call",
    description = "Dispatch a raw origin helper by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The vector or boolean returned by the invoked origin helper", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn origin_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Loop.detect",
    tag = "Loop",
    operation_id = "Loop.detect",
    description = "Detect a repeating loop period in a channel or sample sequence.",
    request_body = LoopDetectRequest,
    responses((status = 200, description = "The detected loop period, if any", body = LoopDetectResult))
)]
#[allow(dead_code)]
pub(crate) fn loop_detect() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.selectCommands",
    tag = "Command",
    operation_id = "Command.selectCommands",
    description = "Select commands matching a kind and/or time range without mutating the input.",
    request_body = CommandSelectCommandsRequest,
    responses((status = 200, description = "The commands matching the kind and time filter", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_select_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.shiftCommands",
    tag = "Command",
    operation_id = "Command.shiftCommands",
    description = "Shift every command's start and end time by a delta in milliseconds.",
    request_body = CommandShiftCommandsRequest,
    responses((status = 200, description = "The commands with start and end times shifted", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_shift_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createCommand",
    tag = "Command",
    operation_id = "Command.createCommand",
    description = "Build a storyboard command of any kind from typed start and end values.",
    request_body = CommandCreateRequest,
    responses((status = 200, description = "The new command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_command() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createMove",
    tag = "Command",
    operation_id = "Command.createMove",
    description = "Build a `move` command from start and end positions.",
    request_body = CommandVectorCreateRequest,
    responses((status = 200, description = "The new `move` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_move() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createMoveX",
    tag = "Command",
    operation_id = "Command.createMoveX",
    description = "Build a `moveX` command from start and end X positions.",
    request_body = CommandScalarCreateRequest,
    responses((status = 200, description = "The new `moveX` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_move_x() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createMoveY",
    tag = "Command",
    operation_id = "Command.createMoveY",
    description = "Build a `moveY` command from start and end Y positions.",
    request_body = CommandScalarCreateRequest,
    responses((status = 200, description = "The new `moveY` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_move_y() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createScale",
    tag = "Command",
    operation_id = "Command.createScale",
    description = "Build a uniform `scale` command from start and end scales.",
    request_body = CommandScalarCreateRequest,
    responses((status = 200, description = "The new `scale` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createScaleVec",
    tag = "Command",
    operation_id = "Command.createScaleVec",
    description = "Build a `scaleVec` command from start and end per-axis scales.",
    request_body = CommandVectorCreateRequest,
    responses((status = 200, description = "The new `scaleVec` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_scale_vec() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createRotate",
    tag = "Command",
    operation_id = "Command.createRotate",
    description = "Build a `rotate` command from start and end rotations in radians.",
    request_body = CommandScalarCreateRequest,
    responses((status = 200, description = "The new `rotate` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_rotate() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createFade",
    tag = "Command",
    operation_id = "Command.createFade",
    description = "Build a `fade` command from start and end opacities.",
    request_body = CommandScalarCreateRequest,
    responses((status = 200, description = "The new `fade` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_fade() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createColor",
    tag = "Command",
    operation_id = "Command.createColor",
    description = "Build a `color` command from start and end RGB colors.",
    request_body = CommandColorCreateRequest,
    responses((status = 200, description = "The new `color` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_color() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createColorHsb",
    tag = "Command",
    operation_id = "Command.createColorHsb",
    description = "Build a `colorHsb` command from start and end HSB colors.",
    request_body = CommandColorCreateRequest,
    responses((status = 200, description = "The new `colorHsb` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_color_hsb() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createAnchor",
    tag = "Command",
    operation_id = "Command.createAnchor",
    description = "Build an `anchor` command from start and end anchor offsets.",
    request_body = CommandVectorCreateRequest,
    responses((status = 200, description = "The new `anchor` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_anchor() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createParameter",
    tag = "Command",
    operation_id = "Command.createParameter",
    description = "Build a `parameter` command (additive, flipH or flipV) over a time range.",
    request_body = CommandParameterCreateRequest,
    responses((status = 200, description = "The new parameter command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_parameter() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.scaleCommands",
    tag = "Command",
    operation_id = "Command.scaleCommands",
    description = "Scale command times about an anchor by a factor.",
    request_body = CommandScaleCommandsRequest,
    responses((status = 200, description = "The commands with times scaled around the anchor", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_scale_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.reverseCommands",
    tag = "Command",
    operation_id = "Command.reverseCommands",
    description = "Reverse command order and values in time about a span.",
    request_body = CommandReverseCommandsRequest,
    responses((status = 200, description = "The reversed command list", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_reverse_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.mergeCommands",
    tag = "Command",
    operation_id = "Command.mergeCommands",
    description = "Merge adjacent continuous commands of the same kind within a tolerance.",
    request_body = CommandMergeCommandsRequest,
    responses((status = 200, description = "The command list with adjacent compatible commands merged", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_merge_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.splitCommands",
    tag = "Command",
    operation_id = "Command.splitCommands",
    description = "Split commands spanning a time into two linear pieces.",
    request_body = CommandSplitCommandsRequest,
    responses((status = 200, description = "The command list split at the requested time", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_split_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.flattenCommands",
    tag = "Command",
    operation_id = "Command.flattenCommands",
    description = "Collapse commands to a single constant span using the chosen flatten mode.",
    request_body = CommandFlattenCommandsRequest,
    responses((status = 200, description = "The commands flattened to a constant value or mode", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_flatten_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.randomizeCommands",
    tag = "Command",
    operation_id = "Command.randomizeCommands",
    description = "Add seeded jitter to command endpoint values within a range.",
    request_body = CommandRandomizeCommandsRequest,
    responses((status = 200, description = "The command list with seeded value jitter applied", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_randomize_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.filterCommands",
    tag = "Command",
    operation_id = "Command.filterCommands",
    description = "Keep only commands matching the kind or time range.",
    request_body = CommandFilterCommandsRequest,
    responses((status = 200, description = "The command list after filtering matches", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_filter_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.removeCommands",
    tag = "Command",
    operation_id = "Command.removeCommands",
    description = "Remove commands matching the kind or time range.",
    request_body = CommandRemoveCommandsRequest,
    responses((status = 200, description = "The command list with matching commands removed", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_remove_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.mapCommands",
    tag = "Command",
    operation_id = "Command.mapCommands",
    description = "Map scalar command values through a scale and offset transform.",
    request_body = CommandMapCommandsRequest,
    responses((status = 200, description = "The command list with scalar values mapped", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_map_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.duplicateCommands",
    tag = "Command",
    operation_id = "Command.duplicateCommands",
    description = "Clone a command set several times, shifting each copy by an offset in milliseconds.",
    request_body = CommandDuplicateCommandsRequest,
    responses((status = 200, description = "The command list with duplicated copies appended", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_duplicate_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.alignCommands",
    tag = "Command",
    operation_id = "Command.alignCommands",
    description = "Snap command times to a beat grid and quantize scalar values to a step.",
    request_body = CommandAlignCommandsRequest,
    responses((status = 200, description = "The command list aligned to the beat grid and value step", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_align_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.quantizeCommands",
    tag = "Command",
    operation_id = "Command.quantizeCommands",
    description = "Round command times and scalar values to the requested steps.",
    request_body = CommandQuantizeCommandsRequest,
    responses((status = 200, description = "The command list quantized in time and value", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_quantize_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.setEasing",
    tag = "Command",
    operation_id = "Command.setEasing",
    description = "Set the easing function on every command in the set.",
    request_body = CommandSetEasingRequest,
    responses((status = 200, description = "The command list with the easing updated", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_set_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.applyEasing",
    tag = "Command",
    operation_id = "Command.applyEasing",
    description = "Re-ease command spans using the requested easing function.",
    request_body = CommandApplyEasingRequest,
    responses((status = 200, description = "The command list re-eased across the requested spans", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_apply_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.applyBezier",
    tag = "Command",
    operation_id = "Command.applyBezier",
    description = "Re-ease command spans using a cubic-bezier control curve.",
    request_body = CommandApplyBezierRequest,
    responses((status = 200, description = "The command list re-eased with the cubic-bezier curve", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_apply_bezier() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.getOriginVector",
    tag = "Origin",
    operation_id = "Origin.getOriginVector",
    description = "Return an anchor origin's offset vector for an image size.",
    request_body = OriginGetOriginVectorRequest,
    responses((status = 200, description = "The anchor offset vector for the origin", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn origin_get_origin_vector() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.resolveAnchor",
    tag = "Origin",
    operation_id = "Origin.resolveAnchor",
    description = "Resolve a 2D anchor point relative to an image size and origin.",
    request_body = OriginResolveAnchorRequest,
    responses((status = 200, description = "The resolved 2D anchor point", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn origin_resolve_anchor() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.resolveAnchor3d",
    tag = "Origin",
    operation_id = "Origin.resolveAnchor3d",
    description = "Resolve a 3D anchor point relative to an image size and origin.",
    request_body = OriginResolveAnchor3dRequest,
    responses((status = 200, description = "The resolved 3D anchor point", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn origin_resolve_anchor3d() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.inScreenBounds",
    tag = "Origin",
    operation_id = "Origin.inScreenBounds",
    description = "Check whether a rotated sprite's bounds intersect the screen.",
    request_body = OriginInScreenBoundsRequest,
    responses((status = 200, description = "Whether the sampled sprite bounds intersect the screen", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn origin_in_screen_bounds() {}
