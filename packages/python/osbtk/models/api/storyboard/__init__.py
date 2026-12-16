# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "CreateAnimationRequest": "create_animation_request",
    "CreateSampleRequest": "create_sample_request",
    "CreateSpriteRequest": "create_sprite_request",
    "GeneratorAssignDifficultyRequest": "generator_assign_difficulty_request",
    "GeneratorAssignMapsetRequest": "generator_assign_mapset_request",
    "GeneratorCamera2dCreateRequest": "generator_camera2d_create_request",
    "GeneratorCamera3dCreateRequest": "generator_camera3d_create_request",
    "GeneratorContextRequest": "generator_context_request",
    "GeneratorObjectRequest": "generator_object_request",
    "GeneratorSelectDifficultyRequest": "generator_select_difficulty_request",
    "GeneratorSelectMapsetRequest": "generator_select_mapset_request",
    "GeneratorTimelineCreateRequest": "generator_timeline_create_request",
    "GeneratorTimelineInfoRequest": "generator_timeline_info_request",
    "GeneratorTimelineSelectRequest": "generator_timeline_select_request",
    "GroupAddIndexRequest": "group_add_index_request",
    "GroupBoundsRequest": "group_bounds_request",
    "GroupChangePositionRequest": "group_change_position_request",
    "GroupClearCommandsRequest": "group_clear_commands_request",
    "GroupClearRequest": "group_clear_request",
    "GroupCommandRequest": "group_command_request",
    "GroupDiscardResult": "group_discard_result",
    "GroupFlushResult": "group_flush_result",
    "GroupIndexesResult": "group_indexes_result",
    "GroupInitialStateRequest": "group_initial_state_request",
    "GroupRequest": "group_request",
    "GroupReverseDepthRequest": "group_reverse_depth_request",
    "GroupTimeRequest": "group_time_request",
    "HandleRequest": "handle_request",
    "LayerHandleRequest": "layer_handle_request",
    "SampleExcludeRequest": "sample_exclude_request",
    "SampleHandleRequest": "sample_handle_request",
    "SamplesResult": "samples_result",
    "SampleWriteOsbRequest": "sample_write_osb_request",
    "SpriteBoundsRequest": "sprite_bounds_request",
    "SpriteClearCommandsRequest": "sprite_clear_commands_request",
    "SpriteClearRequest": "sprite_clear_request",
    "SpriteCommandsResult": "sprite_commands_result",
    "SpriteCountResult": "sprite_count_result",
    "SpriteExcludeRequest": "sprite_exclude_request",
    "SpriteInitialStateRequest": "sprite_initial_state_request",
    "SpriteNameRequest": "sprite_name_request",
    "SpritesResult": "sprites_result",
    "SpriteTimeRequest": "sprite_time_request",
    "SpriteWriteOsbRequest": "sprite_write_osb_request",
    "StartLoopGroupRequest": "start_loop_group_request",
    "StartTriggerGroupRequest": "start_trigger_group_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
