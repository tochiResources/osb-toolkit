#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getSize",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getSize",
    description = "Return the osu! playfield (editor grid) size in osu! pixels (512x384).",
    responses((status = 200, description = "The osu! playfield size (512x384)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_size() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getCentre",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getCentre",
    description = "Return the storyboard centre (320, 240).",
    responses((status = 200, description = "The storyboard centre (320, 240)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_centre() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getPlayfieldCentre",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getPlayfieldCentre",
    description = "Return the osu! playfield (editor grid) centre in playfield coordinates (256, 192).",
    responses((status = 200, description = "The osu! playfield centre in playfield coordinates (256, 192)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_playfield_centre() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getObjectRadius",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getObjectRadius",
    description = "Return the base osu! hit-object radius before circle-size scaling (64).",
    responses((status = 200, description = "The base hit-object radius (64)", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_object_radius() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getStoryboardSize",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getStoryboardSize",
    description = "Return the compact storyboard canvas size used for playfield conversion (640x480).",
    responses((status = 200, description = "The compact storyboard size (640x480)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_storyboard_size() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getStoryboardWidescreenSize",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getStoryboardWidescreenSize",
    description = "Return the widescreen storyboard canvas size (854x480).",
    responses((status = 200, description = "The widescreen storyboard size (854x480)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_storyboard_widescreen_size() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getStoryboardOffset",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getStoryboardOffset",
    description = "Return the offset added to playfield coordinates to produce storyboard coordinates: (64, 56).",
    responses((status = 200, description = "The playfield-to-storyboard offset (64, 56)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_storyboard_offset() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getStoryboardBounds",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getStoryboardBounds",
    description = "Return the compact storyboard bounds in storyboard coordinates: (0, 0) to (640, 480).",
    responses((status = 200, description = "The compact storyboard bounds", body = Box2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_storyboard_bounds() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getStoryboardWidescreenBounds",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getStoryboardWidescreenBounds",
    description = "Return the widescreen storyboard bounds in storyboard coordinates: (-107, 0) to (747, 480).",
    responses((status = 200, description = "The widescreen storyboard bounds", body = Box2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_storyboard_widescreen_bounds() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getHitobjectStackingOffset",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getHitobjectStackingOffset",
    description = "Return the stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).",
    responses((status = 200, description = "The base hit-object stacking offset (6.4)", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_hitobject_stacking_offset() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.hitObjectPositionAt",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.hitObjectPositionAt",
    description = "Return a hit object's position in osu! playfield coordinates at a time, following slider paths and repeats.",
    request_body = crate::runtime_classes::HitObjectPositionRequest,
    responses((status = 200, description = "The hit object's position", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_hit_object_position_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.timingPointAt",
    tag = "Beatmap",
    operation_id = "Beatmap.timingPointAt",
    description = "Return the red (uninherited) timing point active at a time.",
    request_body = BeatmapTimeRequest,
    responses((status = 200, description = "The active red timing point", body = ControlPoint))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_timing_point_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.controlPointAt",
    tag = "Beatmap",
    operation_id = "Beatmap.controlPointAt",
    description = "Return the control point active at a time, or no result when none applies.",
    request_body = BeatmapTimeRequest,
    responses((status = 200, description = "The active control point, if any", body = OptionalControlPointResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_control_point_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.bpmAt",
    tag = "Beatmap",
    operation_id = "Beatmap.bpmAt",
    description = "Return the beats per minute from the timing point active at a time.",
    request_body = BeatmapTimeRequest,
    responses((status = 200, description = "The BPM at the time", body = BeatmapBpmResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_bpm_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.beatDurationAt",
    tag = "Beatmap",
    operation_id = "Beatmap.beatDurationAt",
    description = "Return the beat duration in milliseconds from the timing point active at a time.",
    request_body = BeatmapTimeRequest,
    responses((status = 200, description = "The beat duration at the time", body = BeatmapBpmResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_beat_duration_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.hitObjectCount",
    tag = "Beatmap",
    operation_id = "Beatmap.hitObjectCount",
    description = "Return the number of hit objects in the beatmap.",
    request_body = BeatmapValueRequest,
    responses((status = 200, description = "The number of hit objects", body = BeatmapCountResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_hit_object_count() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.info",
    tag = "Beatmap",
    operation_id = "Beatmap.info",
    description = "Return the beatmap's metadata, timing points and hit objects.",
    request_body = BeatmapValueRequest,
    responses((status = 200, description = "The beatmap model", body = Beatmap))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_info() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.difficultyRange",
    tag = "Beatmap",
    operation_id = "Beatmap.difficultyRange",
    description = "Scale a difficulty setting between min, mid and max across difficulty 0..10.",
    request_body = DifficultyRangeRequest,
    responses((status = 200, description = "The scaled difficulty value", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_difficulty_range() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.hitObjects",
    tag = "Beatmap",
    operation_id = "Beatmap.hitObjects",
    description = "Return the beatmap's hit objects with their geometry, timing and sample data.",
    request_body = BeatmapValueRequest,
    responses((status = 200, description = "The beatmap's hit objects", body = HitObjectsResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_hit_objects() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.controlPoints",
    tag = "Beatmap",
    operation_id = "Beatmap.controlPoints",
    description = "Return every timing and inherited control point in playback order.",
    request_body = BeatmapValueRequest,
    responses((status = 200, description = "The beatmap's control points", body = ControlPointsResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_control_points() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.timingPoints",
    tag = "Beatmap",
    operation_id = "Beatmap.timingPoints",
    description = "Return all red timing points in the beatmap.",
    request_body = BeatmapValueRequest,
    responses((status = 200, description = "The beatmap's red timing points", body = TimingPointsResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_timing_points() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.timingTicks",
    tag = "Beatmap",
    operation_id = "Beatmap.timingTicks",
    description = "Generate snap ticks across a time range using the beatmap's timing points.",
    request_body = TimingTickRequest,
    responses((status = 200, description = "The timing ticks in the requested range", body = TimingTicksResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_timing_ticks() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.hitsounds",
    tag = "Beatmap",
    operation_id = "Beatmap.hitsounds",
    description = "Resolve a beatmap's hitsound sample bank and scheduled events from its hit objects, control points and optional skin or mapset.",
    request_body = crate::mapset::BeatmapHitsoundRequest,
    responses((status = 200, description = "The resolved hitsound timeline", body = crate::mapset::HitsoundsResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_hitsounds() {}
