#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/AfterEffects.parseAep",
    tag = "AfterEffects",
    operation_id = "AfterEffects.parseAep",
    description = "Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.",
    request_body = crate::after_effects::AeParseAepRequest,
    responses((status = 200, description = "The project", body = crate::after_effects::AeProject))
)]
#[allow(dead_code)]
pub(crate) fn after_effects_parse_aep() {}

#[utoipa::path(
    post,
    path = "/bridge/AfterEffects.parseAepx",
    tag = "AfterEffects",
    operation_id = "AfterEffects.parseAepx",
    description = "Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.",
    request_body = crate::after_effects::AeParseAepxRequest,
    responses((status = 200, description = "The project", body = crate::after_effects::AeProject))
)]
#[allow(dead_code)]
pub(crate) fn after_effects_parse_aepx() {}

#[utoipa::path(
    post,
    path = "/bridge/AfterEffects.parseLive",
    tag = "AfterEffects",
    operation_id = "AfterEffects.parseLive",
    description = "Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).",
    request_body = crate::after_effects::AeParseLiveRequest,
    responses((status = 200, description = "The project", body = crate::after_effects::AeProject))
)]
#[allow(dead_code)]
pub(crate) fn after_effects_parse_live() {}

#[utoipa::path(
    post,
    path = "/bridge/AfterEffects.parseDocument",
    tag = "AfterEffects",
    operation_id = "AfterEffects.parseDocument",
    description = "Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.",
    request_body = crate::after_effects::AeDocumentParseRequest,
    responses((status = 200, description = "The lossless document", body = crate::after_effects::AeDocument))
)]
#[allow(dead_code)]
pub(crate) fn after_effects_parse_document() {}

#[utoipa::path(
    post,
    path = "/bridge/AfterEffects.buildAep",
    tag = "AfterEffects",
    operation_id = "AfterEffects.buildAep",
    description = "Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.",
    request_body = crate::after_effects::AeBuildAepRequest,
    responses((status = 200, description = "The built lossless document", body = crate::after_effects::AeDocument))
)]
#[allow(dead_code)]
pub(crate) fn after_effects_build_aep() {}

#[utoipa::path(
    post,
    path = "/bridge/AfterEffects.buildAepFile",
    tag = "AfterEffects",
    operation_id = "AfterEffects.buildAepFile",
    description = "Build an After Effects project from a storyboard model or an import plan and write it to `path` as a binary `.aep` in one call. Unlike `AfterEffects.buildAep` followed by `AfterEffects.writeAep`, the document tree never leaves the toolkit, which keeps memory use down for large storyboards.",
    request_body = crate::after_effects::AeBuildAepFileRequest,
    responses((status = 200, description = "The written path, size and loss report", body = crate::after_effects::AeBuildAepFileResult))
)]
#[allow(dead_code)]
pub(crate) fn after_effects_build_aep_file() {}

#[utoipa::path(
    post,
    path = "/bridge/AfterEffects.writeAep",
    tag = "AfterEffects",
    operation_id = "AfterEffects.writeAep",
    description = "Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.",
    request_body = crate::after_effects::AeWriteDocumentRequest,
    responses((status = 200, description = "The written bytes and loss report", body = crate::after_effects::AeWriteResult))
)]
#[allow(dead_code)]
pub(crate) fn after_effects_write_aep() {}

#[utoipa::path(
    post,
    path = "/bridge/AfterEffects.writeAepx",
    tag = "AfterEffects",
    operation_id = "AfterEffects.writeAepx",
    description = "Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.",
    request_body = crate::after_effects::AeWriteDocumentRequest,
    responses((status = 200, description = "The written bytes and loss report", body = crate::after_effects::AeWriteResult))
)]
#[allow(dead_code)]
pub(crate) fn after_effects_write_aepx() {}

#[utoipa::path(
    post,
    path = "/bridge/AfterEffects.clearCache",
    tag = "AfterEffects",
    operation_id = "AfterEffects.clearCache",
    description = "Clear the shared memory and disk cache used by After Effects baking and generator caching.",
    responses((status = 200, description = "The cache was cleared", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn after_effects_clear_cache() {}

#[utoipa::path(
    post,
    path = "/bridge/ImportPlan.create",
    tag = "ImportPlan",
    operation_id = "ImportPlan.create",
    description = "Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.",
    request_body = crate::import_plan::ImportPlanCreateRequest,
    responses((status = 200, description = "The import plan", body = crate::import_plan::ImportPlan))
)]
#[allow(dead_code)]
pub(crate) fn import_plan_create() {}

#[utoipa::path(
    post,
    path = "/bridge/ImportPlan.estimate",
    tag = "ImportPlan",
    operation_id = "ImportPlan.estimate",
    description = "Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.",
    request_body = crate::import_plan::ImportPlanEstimateRequest,
    responses((status = 200, description = "The estimate", body = crate::import_plan::ImportEstimate))
)]
#[allow(dead_code)]
pub(crate) fn import_plan_estimate() {}

#[utoipa::path(
    post,
    path = "/bridge/ImportPlan.baseName",
    tag = "ImportPlan",
    operation_id = "ImportPlan.baseName",
    description = "The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.",
    request_body = crate::import_plan::ImportPlanBaseNameRequest,
    responses((status = 200, description = "The base name", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn import_plan_base_name() {}

#[utoipa::path(
    post,
    path = "/bridge/ImportPlan.fromAeProject",
    tag = "ImportPlan",
    operation_id = "ImportPlan.fromAeProject",
    description = "Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).",
    request_body = crate::import_plan::ImportPlanFromAeProjectRequest,
    responses((status = 200, description = "The storyboard", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn import_plan_from_ae_project() {}

#[utoipa::path(
    post,
    path = "/bridge/ImportPlan.bakeAeProject",
    tag = "ImportPlan",
    operation_id = "ImportPlan.bakeAeProject",
    description = "Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.",
    request_body = crate::import_plan::ImportPlanFromAeProjectRequest,
    responses((status = 200, description = "The storyboard and bake report", body = crate::import_plan::AeBakeResult))
)]
#[allow(dead_code)]
pub(crate) fn import_plan_bake_ae_project() {}

#[utoipa::path(
    post,
    path = "/bridge/Diagnostics.diagnoseOsb",
    tag = "Diagnostics",
    operation_id = "Diagnostics.diagnoseOsb",
    description = "Diagnose .osb storyboard text for parse and authoring issues.",
    request_body = TextRequest,
    responses((status = 200, description = "Diagnostics for an `.osb` storyboard", body = DiagnosticReport))
)]
#[allow(dead_code)]
pub(crate) fn diagnose_osb() {}

#[utoipa::path(
    post,
    path = "/bridge/Diagnostics.diagnoseOsu",
    tag = "Diagnostics",
    operation_id = "Diagnostics.diagnoseOsu",
    description = "Diagnose .osu beatmap text for timing and structure issues.",
    request_body = TextRequest,
    responses((status = 200, description = "Diagnostics for an `.osu` beatmap", body = DiagnosticReport))
)]
#[allow(dead_code)]
pub(crate) fn diagnose_osu() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.optimizeOsb",
    tag = "Optimize",
    operation_id = "Optimize.optimizeOsb",
    description = "Optimize .osb storyboard text and return the rewritten text with statistics.",
    request_body = OptimizeRequest,
    responses((status = 200, description = "The optimized `.osb` text and stats", body = OptimizeResult))
)]
#[allow(dead_code)]
pub(crate) fn optimize_osb() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.reduceKeyframes",
    tag = "Optimize",
    operation_id = "Optimize.reduceKeyframes",
    description = "Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.",
    request_body = crate::optimize::OptimizeReduceKeyframesRequest,
    responses((status = 200, description = "The reduced keyframes", body = crate::optimize::KeyframesResult))
)]
#[allow(dead_code)]
pub(crate) fn optimize_reduce_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.smoothKeyframes",
    tag = "Optimize",
    operation_id = "Optimize.smoothKeyframes",
    description = "Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.",
    request_body = crate::optimize::OptimizeSmoothKeyframesRequest,
    responses((status = 200, description = "The smoothed keyframes", body = crate::optimize::KeyframesResult))
)]
#[allow(dead_code)]
pub(crate) fn optimize_smooth_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.reduceCommands",
    tag = "Optimize",
    operation_id = "Optimize.reduceCommands",
    description = "Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.",
    request_body = crate::optimize::OptimizeReduceCommandsRequest,
    responses((status = 200, description = "The reduced storyboard and counts", body = crate::optimize::OptimizeReduceCommandsResult))
)]
#[allow(dead_code)]
pub(crate) fn optimize_reduce_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.optimizeStoryboard",
    tag = "Optimize",
    operation_id = "Optimize.optimizeStoryboard",
    description = "Optimize a storyboard model and return the rewritten .osb text with statistics.",
    request_body = OptimizeStoryboardRequest,
    responses((status = 200, description = "The optimized `.osb` text and stats", body = OptimizeResult))
)]
#[allow(dead_code)]
pub(crate) fn optimize_storyboard() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.optimizeOsu",
    tag = "Optimize",
    operation_id = "Optimize.optimizeOsu",
    description = "Remove duplicate or unnecessary timing points from .osu text and return statistics.",
    request_body = OptimizeOsuRequest,
    responses((status = 200, description = "The optimized `.osu` text and stats", body = OptimizeOsuResult))
)]
#[allow(dead_code)]
pub(crate) fn optimize_osu() {}

#[utoipa::path(
    post,
    path = "/bridge/Diagnostics.diagnoseStoryboard",
    tag = "Diagnostics",
    operation_id = "Diagnostics.diagnoseStoryboard",
    description = "Diagnose a storyboard model for command, timing and overlap issues.",
    request_body = DiagnoseStoryboardRequest,
    responses((status = 200, description = "Diagnostics for the storyboard model", body = DiagnosticReport))
)]
#[allow(dead_code)]
pub(crate) fn diagnose_storyboard_model() {}

#[utoipa::path(
    post,
    path = "/bridge/Diagnostics.frameStats",
    tag = "Diagnostics",
    operation_id = "Diagnostics.frameStats",
    description = "Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.",
    request_body = FrameStatsRequest,
    responses((status = 200, description = "The worst frames and the frame-load findings", body = FrameStatsResult))
)]
#[allow(dead_code)]
pub(crate) fn diagnostics_frame_stats() {}

#[utoipa::path(
    post,
    path = "/bridge/Diagnostics.diagnoseBeatmap",
    tag = "Diagnostics",
    operation_id = "Diagnostics.diagnoseBeatmap",
    description = "Diagnose a beatmap model for timing, structure and metadata issues.",
    request_body = DiagnoseBeatmapRequest,
    responses((status = 200, description = "Diagnostics for the beatmap model", body = DiagnosticReport))
)]
#[allow(dead_code)]
pub(crate) fn diagnose_beatmap_model() {}
