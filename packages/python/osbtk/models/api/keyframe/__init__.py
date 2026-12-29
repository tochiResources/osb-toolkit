# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "ChannelResult": "channel_result",
    "KeyframeAlignKeyframesRequest": "keyframe_align_keyframes_request",
    "KeyframeEaseKeyframesRequest": "keyframe_ease_keyframes_request",
    "KeyframeFlattenRequest": "keyframe_flatten_request",
    "KeyframeLoopKeyframesRequest": "keyframe_loop_keyframes_request",
    "KeyframeMergeKeyframesRequest": "keyframe_merge_keyframes_request",
    "KeyframeMirrorRequest": "keyframe_mirror_request",
    "KeyframeOffsetKeyframesRequest": "keyframe_offset_keyframes_request",
    "KeyframePulseRequest": "keyframe_pulse_request",
    "KeyframeRandomizeRequest": "keyframe_randomize_request",
    "KeyframeRepeatKeyframesRequest": "keyframe_repeat_keyframes_request",
    "KeyframeResampleKeyframesRequest": "keyframe_resample_keyframes_request",
    "KeyframeReverseKeyframesRequest": "keyframe_reverse_keyframes_request",
    "KeyframeScaleKeyframesRequest": "keyframe_scale_keyframes_request",
    "KeyframeScatterRequest": "keyframe_scatter_request",
    "KeyframeSimplifyKeyframesRequest": "keyframe_simplify_keyframes_request",
    "KeyframeSmoothKeyframesRequest": "keyframe_smooth_keyframes_request",
    "KeyframeStaggerRequest": "keyframe_stagger_request",
    "KeyframeTransformResult": "keyframe_transform_result",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
