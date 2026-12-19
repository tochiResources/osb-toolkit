#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.call",
    tag = "Keyframe",
    operation_id = "Keyframe.call",
    description = "Dispatch a raw keyframe helper by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_call() {}

#[utoipa::path(
    post,
    path = "/bridge/ControlPoint.bpm",
    tag = "ControlPoint",
    operation_id = "ControlPoint.bpm",
    description = "Return the control point's effective beats per minute.",
    request_body = ControlPointValueRequest,
    responses((status = 200, description = "The BPM for the control point", body = ControlPointBpmResult))
)]
#[allow(dead_code)]
pub(crate) fn control_point_bpm() {}

#[utoipa::path(
    post,
    path = "/bridge/ControlPoint.isInherited",
    tag = "ControlPoint",
    operation_id = "ControlPoint.isInherited",
    description = "Return whether the control point is inherited rather than a red timing point.",
    request_body = ControlPointValueRequest,
    responses((status = 200, description = "Whether the control point is inherited", body = ControlPointInheritedResult))
)]
#[allow(dead_code)]
pub(crate) fn control_point_is_inherited() {}

// -- typed motion-graphics helpers --

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.stagger",
    tag = "Keyframe",
    operation_id = "Keyframe.stagger",
    description = "Return the stagger offset for an element index and step.",
    request_body = KeyframeStaggerRequest,
    responses((status = 200, description = "The stagger offset in milliseconds", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_stagger() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.pulse",
    tag = "Keyframe",
    operation_id = "Keyframe.pulse",
    description = "Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.",
    request_body = KeyframePulseRequest,
    responses((status = 200, description = "The generated pulse channel", body = ChannelResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_pulse() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.scatter",
    tag = "Keyframe",
    operation_id = "Keyframe.scatter",
    description = "Generate seeded scattered 3D points around a center with a spread.",
    request_body = KeyframeScatterRequest,
    responses((status = 200, description = "The seeded scattered 3D points", body = Vector3ListResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_scatter() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.flatten",
    tag = "Keyframe",
    operation_id = "Keyframe.flatten",
    description = "Collapse a keyframe channel to a constant value using the chosen mode.",
    request_body = KeyframeFlattenRequest,
    responses((status = 200, description = "The flattened keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_flatten() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.scaleKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.scaleKeyframes",
    description = "Multiply keyframe values by a scaling factor.",
    request_body = KeyframeScaleKeyframesRequest,
    responses((status = 200, description = "The scaled keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_scale_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.offsetKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.offsetKeyframes",
    description = "Offset keyframe values by a scalar delta or a delta channel.",
    request_body = KeyframeOffsetKeyframesRequest,
    responses((status = 200, description = "The offset keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_offset_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.mirror",
    tag = "Keyframe",
    operation_id = "Keyframe.mirror",
    description = "Reflect keyframe values about a pivot value.",
    request_body = KeyframeMirrorRequest,
    responses((status = 200, description = "The mirrored keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_mirror() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.randomize",
    tag = "Keyframe",
    operation_id = "Keyframe.randomize",
    description = "Add seeded jitter to keyframe values within the requested range and step.",
    request_body = KeyframeRandomizeRequest,
    responses((status = 200, description = "The randomized keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_randomize() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.reverseKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.reverseKeyframes",
    description = "Reverse keyframe timing within a time range while preserving values.",
    request_body = KeyframeReverseKeyframesRequest,
    responses((status = 200, description = "The reversed keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_reverse_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.repeatKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.repeatKeyframes",
    description = "Repeat a keyframe channel several times across a time span.",
    request_body = KeyframeRepeatKeyframesRequest,
    responses((status = 200, description = "The repeated keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_repeat_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.loopKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.loopKeyframes",
    description = "Repeat a keyframe channel several times, optionally ping-ponging copies.",
    request_body = KeyframeLoopKeyframesRequest,
    responses((status = 200, description = "The looped keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_loop_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.resampleKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.resampleKeyframes",
    description = "Resample a keyframe channel to a fixed time step or sample count.",
    request_body = KeyframeResampleKeyframesRequest,
    responses((status = 200, description = "The resampled keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_resample_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.smoothKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.smoothKeyframes",
    description = "Smooth keyframe values with a moving-average window.",
    request_body = KeyframeSmoothKeyframesRequest,
    responses((status = 200, description = "The smoothed keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_smooth_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.simplifyKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.simplifyKeyframes",
    description = "Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.",
    request_body = KeyframeSimplifyKeyframesRequest,
    responses((status = 200, description = "The simplified keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_simplify_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.alignKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.alignKeyframes",
    description = "Snap keyframe times to a beat grid with optional offset and subdivision.",
    request_body = KeyframeAlignKeyframesRequest,
    responses((status = 200, description = "The aligned keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_align_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.easeKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.easeKeyframes",
    description = "Re-ease keyframe spans by inserting intermediate samples for the requested easing.",
    request_body = KeyframeEaseKeyframesRequest,
    responses((status = 200, description = "The re-eased keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_ease_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.mergeKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.mergeKeyframes",
    description = "Blend a second keyframe channel into the first by the requested amount.",
    request_body = KeyframeMergeKeyframesRequest,
    responses((status = 200, description = "The merged keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_merge_keyframes() {}
