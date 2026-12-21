#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/runtime/Generator.generate",
    tag = "Generator",
    operation_id = "Generator.generate",
    description = "Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.",
    request_body = GeneratorGenerateRequest,
    responses((status = 200, description = "The built storyboard model", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn generator_generate() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSampling",
    tag = "Generator",
    operation_id = "Generator.createSampling",
    description = "Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.",
    request_body = SamplingRequest,
    responses((status = 200, description = "The command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.applyGenerate",
    tag = "Generator",
    operation_id = "Generator.applyGenerate",
    description = "Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.",
    request_body = GeneratorGenerateRequest,
    responses((status = 200, description = "The post-process was applied", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_apply_generate() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.clearCache",
    tag = "Generator",
    operation_id = "Generator.clearCache",
    description = "Clear the shared generator memory and disk cache, including cached `Generator.applyGenerate` results and cached textures.",
    responses((status = 200, description = "The cache was cleared", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_clear_cache() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSampling",
    tag = "Generator",
    operation_id = "Generator.configureSampling",
    description = "Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.",
    request_body = SamplingRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.sampling",
    tag = "Generator",
    operation_id = "Generator.sampling",
    description = "Return the generator's configured command sampling.",
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_sampling() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingMove",
    tag = "Generator",
    operation_id = "Generator.createSamplingMove",
    description = "Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingMoveRequest,
    responses((status = 200, description = "The `move` sampling", body = MoveSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_move() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingMove",
    tag = "Generator",
    operation_id = "Generator.configureSamplingMove",
    description = "Set the generator's sampling of generated `move` commands. Returns the configured command sampling.",
    request_body = SamplingMoveRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_move() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingMoveX",
    tag = "Generator",
    operation_id = "Generator.createSamplingMoveX",
    description = "Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingMoveXRequest,
    responses((status = 200, description = "The `moveX` sampling", body = MoveXSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_move_x() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingMoveX",
    tag = "Generator",
    operation_id = "Generator.configureSamplingMoveX",
    description = "Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.",
    request_body = SamplingMoveXRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_move_x() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingMoveY",
    tag = "Generator",
    operation_id = "Generator.createSamplingMoveY",
    description = "Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingMoveYRequest,
    responses((status = 200, description = "The `moveY` sampling", body = MoveYSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_move_y() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingMoveY",
    tag = "Generator",
    operation_id = "Generator.configureSamplingMoveY",
    description = "Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.",
    request_body = SamplingMoveYRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_move_y() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingScale",
    tag = "Generator",
    operation_id = "Generator.createSamplingScale",
    description = "Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingScaleRequest,
    responses((status = 200, description = "The `scale` sampling", body = ScaleSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_scale() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingScale",
    tag = "Generator",
    operation_id = "Generator.configureSamplingScale",
    description = "Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.",
    request_body = SamplingScaleRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_scale() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingScaleVec",
    tag = "Generator",
    operation_id = "Generator.createSamplingScaleVec",
    description = "Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingScaleVecRequest,
    responses((status = 200, description = "The `scaleVec` sampling", body = ScaleVecSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_scale_vec() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingScaleVec",
    tag = "Generator",
    operation_id = "Generator.configureSamplingScaleVec",
    description = "Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.",
    request_body = SamplingScaleVecRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_scale_vec() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingRotate",
    tag = "Generator",
    operation_id = "Generator.createSamplingRotate",
    description = "Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingRotateRequest,
    responses((status = 200, description = "The `rotate` sampling", body = RotateSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_rotate() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingRotate",
    tag = "Generator",
    operation_id = "Generator.configureSamplingRotate",
    description = "Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.",
    request_body = SamplingRotateRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_rotate() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingFade",
    tag = "Generator",
    operation_id = "Generator.createSamplingFade",
    description = "Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingFadeRequest,
    responses((status = 200, description = "The `fade` sampling", body = FadeSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_fade() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingFade",
    tag = "Generator",
    operation_id = "Generator.configureSamplingFade",
    description = "Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.",
    request_body = SamplingFadeRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_fade() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingColor",
    tag = "Generator",
    operation_id = "Generator.createSamplingColor",
    description = "Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingColorRequest,
    responses((status = 200, description = "The `color` sampling", body = ColorSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_color() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingColor",
    tag = "Generator",
    operation_id = "Generator.configureSamplingColor",
    description = "Set the generator's sampling of generated `color` commands. Returns the configured command sampling.",
    request_body = SamplingColorRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_color() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createGenerateOptions",
    tag = "Generator",
    operation_id = "Generator.createGenerateOptions",
    description = "Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.",
    request_body = GenerateOptionsCreateRequest,
    responses((status = 200, description = "The generate options", body = GenerateOptions))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_generate_options() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createCommandOffset",
    tag = "Generator",
    operation_id = "Generator.createCommandOffset",
    description = "Create a time offset for generated commands (every command, or the listed kinds).",
    request_body = CommandOffsetCreateRequest,
    responses((status = 200, description = "The command offset", body = CommandOffset))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_command_offset() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createCommandLoop",
    tag = "Generator",
    operation_id = "Generator.createCommandLoop",
    description = "Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.",
    request_body = CommandLoopCreateRequest,
    responses((status = 200, description = "The command loop", body = CommandLoop))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_command_loop() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createGenerateFilter",
    tag = "Generator",
    operation_id = "Generator.createGenerateFilter",
    description = "Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.",
    request_body = GenerateFilterCreateRequest,
    responses((status = 200, description = "The generate filter", body = GenerateFilter))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_generate_filter() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createEasingIntensity",
    tag = "Generator",
    operation_id = "Generator.createEasingIntensity",
    description = "Create an easing intensity for generated commands (every command, or the listed kinds).",
    request_body = EasingIntensityCreateRequest,
    responses((status = 200, description = "The easing intensity", body = EasingIntensity))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_easing_intensity() {}
