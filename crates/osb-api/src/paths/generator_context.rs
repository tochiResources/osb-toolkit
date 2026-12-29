#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/runtime/Generator.loadBeatmap",
    tag = "Generator",
    operation_id = "Generator.loadBeatmap",
    description = "Parse .osu text and make it the active beatmap.",
    request_body = TextRequest,
    responses((status = 200, description = "A summary of the loaded beatmap", body = LoadBeatmapResult))
)]
#[allow(dead_code)]
pub(crate) fn load_beatmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.beatmap",
    tag = "Generator",
    operation_id = "Generator.beatmap",
    description = "Return the currently selected beatmap, or null when none is loaded.",
    responses((status = 200, description = "The loaded beatmap, or null", body = Beatmap))
)]
#[allow(dead_code)]
pub(crate) fn beatmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.timingPointAt",
    tag = "Generator",
    operation_id = "Generator.timingPointAt",
    description = "Return the red timing point active in the loaded beatmap at a time.",
    request_body = TimeRequest,
    responses((status = 200, description = "The active red timing point", body = ControlPoint))
)]
#[allow(dead_code)]
pub(crate) fn timing_point_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.controlPointAt",
    tag = "Generator",
    operation_id = "Generator.controlPointAt",
    description = "Return the control point active in the loaded beatmap at a time.",
    request_body = TimeRequest,
    responses((status = 200, description = "The active control point, or null", body = ControlPoint))
)]
#[allow(dead_code)]
pub(crate) fn control_point_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getFftFrequency",
    tag = "Generator",
    operation_id = "Generator.getFftFrequency",
    description = "Return the dominant or custom FFT frequency for the loaded audio.",
    request_body = FftFrequencyRequest,
    responses((status = 200, description = "The FFT frequency in hertz", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_fft_frequency() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getFft",
    tag = "Generator",
    operation_id = "Generator.getFft",
    description = "Sample FFT magnitudes from the loaded audio with cutoff and advanced options.",
    request_body = GetFftRequest,
    responses((status = 200, description = "The FFT magnitudes", body = FftResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_fft() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.audioDuration",
    tag = "Generator",
    operation_id = "Generator.audioDuration",
    description = "Return the duration of the runtime's loaded audio in milliseconds.",
    responses((status = 200, description = "The loaded audio duration in milliseconds", body = AudioDurationResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_audio_duration() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.loadAudio",
    tag = "Generator",
    operation_id = "Generator.loadAudio",
    description = "Load a WAV audio file into the generator context and return its duration.",
    request_body = PathRequest,
    responses((status = 200, description = "The loaded audio duration in milliseconds", body = AudioDurationResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_load_audio() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.contextInfo",
    tag = "Generator",
    operation_id = "Generator.contextInfo",
    description = "Return the generator context metadata, log and tracked dependencies.",
    responses((status = 200, description = "The generator context metadata", body = GeneratorContextInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_context_info() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureContext",
    tag = "Generator",
    operation_id = "Generator.configureContext",
    description = "Update the generator context paths, name, storyboard folder and RNG seed.",
    request_body = GeneratorContextRequest,
    responses((status = 200, description = "The updated generator context metadata", body = GeneratorContextInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_context() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.loadBeatmapFile",
    tag = "Generator",
    operation_id = "Generator.loadBeatmapFile",
    description = "Parse a .osu file and make it the active beatmap.",
    request_body = PathRequest,
    responses((status = 200, description = "A summary of the loaded beatmap", body = LoadBeatmapResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_load_beatmap_file() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.loadMapset",
    tag = "Generator",
    operation_id = "Generator.loadMapset",
    description = "Load every .osu file from a mapset directory into the context.",
    request_body = PathRequest,
    responses((status = 200, description = "The beatmaps loaded from the mapset directory", body = BeatmapsResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_load_mapset() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.beatmaps",
    tag = "Generator",
    operation_id = "Generator.beatmaps",
    description = "Return every beatmap loaded into the generator context.",
    responses((status = 200, description = "The loaded beatmaps", body = BeatmapsResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_beatmaps() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.beatmapCount",
    tag = "Generator",
    operation_id = "Generator.beatmapCount",
    description = "Return the number of beatmaps loaded into the generator context.",
    responses((status = 200, description = "The number of loaded beatmaps", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_beatmap_count() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getBeatmap",
    tag = "Generator",
    operation_id = "Generator.getBeatmap",
    description = "Return a loaded beatmap by difficulty name, or null when it is missing.",
    request_body = BeatmapNameRequest,
    responses((status = 200, description = "The named beatmap, or null", body = Beatmap))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_beatmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.selectBeatmap",
    tag = "Generator",
    operation_id = "Generator.selectBeatmap",
    description = "Select a loaded beatmap by difficulty name and report whether it exists.",
    request_body = BeatmapNameRequest,
    responses((status = 200, description = "Whether a beatmap with the name exists and is now active", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_select_beatmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.hitObjects",
    tag = "Generator",
    operation_id = "Generator.hitObjects",
    description = "Return the hit objects from the loaded beatmap.",
    responses((status = 200, description = "The active beatmap's hit objects", body = HitObjectsResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_hit_objects() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.controlPoints",
    tag = "Generator",
    operation_id = "Generator.controlPoints",
    description = "Return all control points from the loaded beatmap.",
    responses((status = 200, description = "The active beatmap's control points", body = ControlPointsResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_control_points() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.timingPoints",
    tag = "Generator",
    operation_id = "Generator.timingPoints",
    description = "Return the red timing points from the loaded beatmap.",
    responses((status = 200, description = "The active beatmap's red timing points", body = TimingPointsResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_timing_points() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.timingTicks",
    tag = "Generator",
    operation_id = "Generator.timingTicks",
    description = "Generate timing ticks over a span using the loaded beatmap.",
    request_body = TimingTickSpanRequest,
    responses((status = 200, description = "The timing ticks in the requested range", body = TimingTicksResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_timing_ticks() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createTimeline",
    tag = "Generator",
    operation_id = "Generator.createTimeline",
    description = "Create a timeline context and append it to the runtime's world when one exists.",
    request_body = GeneratorTimelineCreateRequest,
    responses((status = 200, description = "The new timeline context", body = TimelineContext))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_timeline() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.selectTimeline",
    tag = "Generator",
    operation_id = "Generator.selectTimeline",
    description = "Select the active timeline context by index or name for generator context queries.",
    request_body = GeneratorTimelineSelectRequest,
    responses((status = 200, description = "Whether a matching timeline was selected", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_select_timeline() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.activeTimeline",
    tag = "Generator",
    operation_id = "Generator.activeTimeline",
    description = "Select the active timeline at a time: the active-command timeline with the largest index.",
    request_body = GeneratorTimelineInfoRequest,
    responses((status = 200, description = "The active timeline selection", body = ActiveItemResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_active_timeline() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.assignMapset",
    tag = "Generator",
    operation_id = "Generator.assignMapset",
    description = "Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.",
    request_body = GeneratorAssignMapsetRequest,
    responses((status = 200, description = "The updated timeline context information", body = TimelineContextInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_assign_mapset() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.assignDifficulty",
    tag = "Generator",
    operation_id = "Generator.assignDifficulty",
    description = "Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.",
    request_body = GeneratorAssignDifficultyRequest,
    responses((status = 200, description = "The updated timeline context information", body = TimelineContextInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_assign_difficulty() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.selectMapset",
    tag = "Generator",
    operation_id = "Generator.selectMapset",
    description = "Switch the active mapset of a runtime timeline context by name.",
    request_body = GeneratorSelectMapsetRequest,
    responses((status = 200, description = "Whether the mapset was selected", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_select_mapset() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.selectDifficulty",
    tag = "Generator",
    operation_id = "Generator.selectDifficulty",
    description = "Switch the active .osu difficulty of a runtime timeline context by name.",
    request_body = GeneratorSelectDifficultyRequest,
    responses((status = 200, description = "Whether the difficulty was selected", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_select_difficulty() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.activeContext",
    tag = "Generator",
    operation_id = "Generator.activeContext",
    description = "Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.",
    request_body = GeneratorTimelineInfoRequest,
    responses((status = 200, description = "The active timeline context information", body = TimelineContextInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_active_context() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.bpmAt",
    tag = "Generator",
    operation_id = "Generator.bpmAt",
    description = "Return the active beatmap's BPM at a time, preferring the active timeline difficulty.",
    request_body = TimeRequest,
    responses((status = 200, description = "The active beatmap BPM at the queried time", body = BeatmapBpmResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_bpm_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.beatDurationAt",
    tag = "Generator",
    operation_id = "Generator.beatDurationAt",
    description = "Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.",
    request_body = TimeRequest,
    responses((status = 200, description = "The active beatmap beat duration at the queried time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_beat_duration_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createAudio",
    tag = "Generator",
    operation_id = "Generator.createAudio",
    description = "Create an audio client bound to this generator's runtime.",
    responses((status = 200, description = "The audio client is ready", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_audio() {}
