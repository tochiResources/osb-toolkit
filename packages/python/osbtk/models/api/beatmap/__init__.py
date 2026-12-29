# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "BeatmapConfigureRequest": "beatmap_configure_request",
    "BeatmapCreateRequest": "beatmap_create_request",
    "BeatmapHitsoundRequest": "beatmap_hitsound_request",
    "BeatmapNameRequest": "beatmap_name_request",
    "BeatmapsResult": "beatmaps_result",
    "BeatmapTimeRequest": "beatmap_time_request",
    "BeatmapValueRequest": "beatmap_value_request",
    "ControlPointConfigureRequest": "control_point_configure_request",
    "ControlPointCreateRequest": "control_point_create_request",
    "ControlPointsResult": "control_points_result",
    "ControlPointValueRequest": "control_point_value_request",
    "DifficultyRangeRequest": "difficulty_range_request",
    "HitObjectPositionRequest": "hit_object_position_request",
    "HitObjectsResult": "hit_objects_result",
    "HitsoundsResult": "hitsounds_result",
    "LoadBeatmapResult": "load_beatmap_result",
    "OptionalBeatmapResult": "optional_beatmap_result",
    "OptionalControlPointResult": "optional_control_point_result",
    "TimingPointsResult": "timing_points_result",
    "TimingTickRequest": "timing_tick_request",
    "TimingTickSpanRequest": "timing_tick_span_request",
    "TimingTicksResult": "timing_ticks_result",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
