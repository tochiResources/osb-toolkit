# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "CommandAlignCommandsRequest": "command_align_commands_request",
    "CommandApplyBezierRequest": "command_apply_bezier_request",
    "CommandApplyEasingRequest": "command_apply_easing_request",
    "CommandColorCreateRequest": "command_color_create_request",
    "CommandCreateRequest": "command_create_request",
    "CommandDuplicateCommandsRequest": "command_duplicate_commands_request",
    "CommandFilterCommandsRequest": "command_filter_commands_request",
    "CommandFlattenCommandsRequest": "command_flatten_commands_request",
    "CommandListResult": "command_list_result",
    "CommandMapCommandsRequest": "command_map_commands_request",
    "CommandMergeCommandsRequest": "command_merge_commands_request",
    "CommandParameterCreateRequest": "command_parameter_create_request",
    "CommandQuantizeCommandsRequest": "command_quantize_commands_request",
    "CommandRandomizeCommandsRequest": "command_randomize_commands_request",
    "CommandRemoveCommandsRequest": "command_remove_commands_request",
    "CommandRequest": "command_request",
    "CommandReverseCommandsRequest": "command_reverse_commands_request",
    "CommandScalarCreateRequest": "command_scalar_create_request",
    "CommandScaleCommandsRequest": "command_scale_commands_request",
    "CommandSelectCommandsRequest": "command_select_commands_request",
    "CommandSetEasingRequest": "command_set_easing_request",
    "CommandShiftCommandsRequest": "command_shift_commands_request",
    "CommandSplitCommandsRequest": "command_split_commands_request",
    "CommandVectorCreateRequest": "command_vector_create_request",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
