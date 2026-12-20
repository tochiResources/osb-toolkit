# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "ActiveItemResult": "active_item_result",
    "OptionalTimeRangeResult": "optional_time_range_result",
    "TimelineAddRequest": "timeline_add_request",
    "TimelineAllClipsRequest": "timeline_all_clips_request",
    "TimelineChildCountRequest": "timeline_child_count_request",
    "TimelineClipCountRequest": "timeline_clip_count_request",
    "TimelineClipListResult": "timeline_clip_list_result",
    "TimelineContextAddSceneRequest": "timeline_context_add_scene_request",
    "TimelineContextAssignDifficultyRequest": "timeline_context_assign_difficulty_request",
    "TimelineContextAssignMapsetRequest": "timeline_context_assign_mapset_request",
    "TimelineContextCreateRequest": "timeline_context_create_request",
    "TimelineContextRequest": "timeline_context_request",
    "TimelineContextSelectDifficultyRequest": "timeline_context_select_difficulty_request",
    "TimelineContextSelectMapsetRequest": "timeline_context_select_mapset_request",
    "TimelineContextTimeRequest": "timeline_context_time_request",
    "TimelineDurationRequest": "timeline_duration_request",
    "TimelineFlushRequest": "timeline_flush_request",
    "TimelineGroupRequest": "timeline_group_request",
    "TimelineMergeRequest": "timeline_merge_request",
    "TimelineRepeatRequest": "timeline_repeat_request",
    "TimelineResult": "timeline_result",
    "TimelineReverseRequest": "timeline_reverse_request",
    "TimelineScaleRequest": "timeline_scale_request",
    "TimelineShiftRequest": "timeline_shift_request",
    "TimelineSliceRequest": "timeline_slice_request",
    "TimelineStaggerRequest": "timeline_stagger_request",
    "TimelineTimeRangeRequest": "timeline_time_range_request",
    "TimeRangeResult": "time_range_result",
    "TimeRequest": "time_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
