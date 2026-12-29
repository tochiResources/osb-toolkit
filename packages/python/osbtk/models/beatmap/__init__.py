# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "Beatmap": "beatmap",
    "BeatmapBreak": "beatmap_break",
    "ControlPoint": "control_point",
    "HitObject": "hit_object",
    "HitObjectKind": "hit_object_kind",
    "HitSample": "hit_sample",
    "HitsoundEvent": "hitsound_event",
    "HitsoundSample": "hitsound_sample",
    "OszManifest": "osz_manifest",
    "SampleSet": "sample_set",
    "SliderCurveType": "slider_curve_type",
    "SliderData": "slider_data",
    "SliderSegment": "slider_segment",
    "TimingTick": "timing_tick",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
