#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/Timeline.call",
    tag = "Timeline",
    operation_id = "Timeline.call",
    description = "Dispatch a raw timeline helper by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The timeline tree, duration, time range, or clip list returned by the invoked timeline helper", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.new",
    tag = "Timeline",
    operation_id = "Timeline.new",
    description = "Create an empty timeline model.",
    request_body = TimelineNewRequest,
    responses((status = 200, description = "An empty timeline tree", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_new() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.duration",
    tag = "Timeline",
    operation_id = "Timeline.duration",
    description = "Return a timeline tree's latest clip end time.",
    request_body = TimelineDurationRequest,
    responses((status = 200, description = "The latest clip end time in milliseconds", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_duration() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.timeRange",
    tag = "Timeline",
    operation_id = "Timeline.timeRange",
    description = "Return a timeline's occupied start and end time, or null when empty.",
    request_body = TimelineTimeRangeRequest,
    responses((status = 200, description = "The occupied start and end time, or `null` when empty", body = OptionalTimeRangeResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_time_range() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.shift",
    tag = "Timeline",
    operation_id = "Timeline.shift",
    description = "Shift a timeline and its children by a delta in milliseconds.",
    request_body = TimelineShiftRequest,
    responses((status = 200, description = "The shifted timeline tree", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_shift() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.scale",
    tag = "Timeline",
    operation_id = "Timeline.scale",
    description = "Scale a timeline in time about an anchor by a factor.",
    request_body = TimelineScaleRequest,
    responses((status = 200, description = "The time-scaled timeline tree", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.reverse",
    tag = "Timeline",
    operation_id = "Timeline.reverse",
    description = "Reverse a timeline in time about a start and end time.",
    request_body = TimelineReverseRequest,
    responses((status = 200, description = "The time-reversed timeline tree", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_reverse() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.repeat",
    tag = "Timeline",
    operation_id = "Timeline.repeat",
    description = "Tile a timeline several times, optionally ping-ponging alternate copies.",
    request_body = TimelineRepeatRequest,
    responses((status = 200, description = "The repeated timeline tree", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_repeat() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.stagger",
    tag = "Timeline",
    operation_id = "Timeline.stagger",
    description = "Offset each clip in a timeline by an index times a step.",
    request_body = TimelineStaggerRequest,
    responses((status = 200, description = "The staggered timeline tree", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_stagger() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.slice",
    tag = "Timeline",
    operation_id = "Timeline.slice",
    description = "Extract a sub-timeline over a time range and rebase it to zero.",
    request_body = TimelineSliceRequest,
    responses((status = 200, description = "The sliced sub-timeline rebased to zero", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_slice() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.flush",
    tag = "Timeline",
    operation_id = "Timeline.flush",
    description = "Flatten a timeline tree and resolve every clip to absolute time.",
    request_body = TimelineFlushRequest,
    responses((status = 200, description = "The flattened timeline tree with absolute clip times", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_flush() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.merge",
    tag = "Timeline",
    operation_id = "Timeline.merge",
    description = "Overlay another timeline's clips and children onto a timeline.",
    request_body = TimelineMergeRequest,
    responses((status = 200, description = "The timeline with the other tree overlaid", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_merge() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.add",
    tag = "Timeline",
    operation_id = "Timeline.add",
    description = "Add a keyframe channel clip to a timeline at a start time.",
    request_body = TimelineAddRequest,
    responses((status = 200, description = "The timeline with the clip added", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_add() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.group",
    tag = "Timeline",
    operation_id = "Timeline.group",
    description = "Add a child timeline group and return the updated timeline.",
    request_body = TimelineGroupRequest,
    responses((status = 200, description = "The timeline with the child group added", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_group() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.allClips",
    tag = "Timeline",
    operation_id = "Timeline.allClips",
    description = "Return every clip in a timeline tree in shared time coordinates.",
    request_body = TimelineAllClipsRequest,
    responses((status = 200, description = "Every timeline clip in shared time coordinates", body = TimelineClipListResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_all_clips() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.childCount",
    tag = "Timeline",
    operation_id = "Timeline.childCount",
    description = "Return the number of direct child timelines.",
    request_body = TimelineChildCountRequest,
    responses((status = 200, description = "The number of direct child timelines", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_child_count() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.clipCount",
    tag = "Timeline",
    operation_id = "Timeline.clipCount",
    description = "Return the total number of clips across a timeline tree.",
    request_body = TimelineClipCountRequest,
    responses((status = 200, description = "The total number of clips in the timeline tree", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_clip_count() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.create",
    tag = "TimelineContext",
    operation_id = "TimelineContext.create",
    description = "Create an empty timeline context that can host scenes, mapsets and difficulties.",
    request_body = TimelineContextCreateRequest,
    responses((status = 200, description = "The new timeline context", body = TimelineContext))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_create() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.addScene",
    tag = "TimelineContext",
    operation_id = "TimelineContext.addScene",
    description = "Add a scene to a timeline context; scenes may belong to worlds and timelines.",
    request_body = TimelineContextAddSceneRequest,
    responses((status = 200, description = "The timeline with the scene added", body = TimelineContext))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_add_scene() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.assignMapset",
    tag = "TimelineContext",
    operation_id = "TimelineContext.assignMapset",
    description = "Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.",
    request_body = TimelineContextAssignMapsetRequest,
    responses((status = 200, description = "The timeline with the mapset assigned", body = TimelineContext))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_assign_mapset() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.assignDifficulty",
    tag = "TimelineContext",
    operation_id = "TimelineContext.assignDifficulty",
    description = "Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.",
    request_body = TimelineContextAssignDifficultyRequest,
    responses((status = 200, description = "The timeline with the difficulty assigned", body = TimelineContext))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_assign_difficulty() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.selectMapset",
    tag = "TimelineContext",
    operation_id = "TimelineContext.selectMapset",
    description = "Switch a timeline's active mapset by name.",
    request_body = TimelineContextSelectMapsetRequest,
    responses((status = 200, description = "The timeline with the mapset selected", body = TimelineContext))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_select_mapset() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.selectDifficulty",
    tag = "TimelineContext",
    operation_id = "TimelineContext.selectDifficulty",
    description = "Switch a timeline's active .osu difficulty by name.",
    request_body = TimelineContextSelectDifficultyRequest,
    responses((status = 200, description = "The timeline with the difficulty selected", body = TimelineContext))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_select_difficulty() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.activeBeatmap",
    tag = "TimelineContext",
    operation_id = "TimelineContext.activeBeatmap",
    description = "Return the active .osu beatmap selected by a timeline's mapset and difficulty context.",
    request_body = TimelineContextRequest,
    responses((status = 200, description = "The active beatmap selected by the timeline context", body = OptionalBeatmapResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_active_beatmap() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.contextInfo",
    tag = "TimelineContext",
    operation_id = "TimelineContext.contextInfo",
    description = "Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.",
    request_body = TimelineContextTimeRequest,
    responses((status = 200, description = "The timeline context information", body = TimelineContextInfo))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_context_info() {}
