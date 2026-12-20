# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "ApplyEasingRequest": "apply_easing_request",
    "EasingAmplifyBezierRequest": "easing_amplify_bezier_request",
    "EasingAmplifyEasingRequest": "easing_amplify_easing_request",
    "EasingBezierValueRequest": "easing_bezier_value_request",
    "EasingBlendEasingRequest": "easing_blend_easing_request",
    "EasingComposeEasingRequest": "easing_compose_easing_request",
    "EasingMirrorEasingRequest": "easing_mirror_easing_request",
    "EasingPingPongEasingRequest": "easing_ping_pong_easing_request",
    "EasingRemapEasingRequest": "easing_remap_easing_request",
    "EasingRepeatEasingRequest": "easing_repeat_easing_request",
    "EasingResult": "easing_result",
    "EasingReverseEasingRequest": "easing_reverse_easing_request",
    "EasingSampleBezierRequest": "easing_sample_bezier_request",
    "EasingSampleEasingRequest": "easing_sample_easing_request",
    "EasingStaggerEasingRequest": "easing_stagger_easing_request",
    "EasingStretchEasingRequest": "easing_stretch_easing_request",
    "EasingValueRequest": "easing_value_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
