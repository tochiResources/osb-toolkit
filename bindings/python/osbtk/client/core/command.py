from __future__ import annotations

from ...api.command_api import CommandAPI
from ...models.command_align_commands_request import CommandAlignCommandsRequest
from ...models.command_apply_bezier_request import CommandApplyBezierRequest
from ...models.command_apply_easing_request import CommandApplyEasingRequest
from ...models.command_duplicate_commands_request import CommandDuplicateCommandsRequest
from ...models.command_filter_commands_request import CommandFilterCommandsRequest
from ...models.command_flatten_commands_request import CommandFlattenCommandsRequest
from ...models.command_map_commands_request import CommandMapCommandsRequest
from ...models.command_merge_commands_request import CommandMergeCommandsRequest
from ...models.command_quantize_commands_request import CommandQuantizeCommandsRequest
from ...models.command_randomize_commands_request import CommandRandomizeCommandsRequest
from ...models.command_remove_commands_request import CommandRemoveCommandsRequest
from ...models.command_reverse_commands_request import CommandReverseCommandsRequest
from ...models.command_scale_commands_request import CommandScaleCommandsRequest
from ...models.command_select_commands_request import CommandSelectCommandsRequest
from ...models.command_set_easing_request import CommandSetEasingRequest
from ...models.command_shift_commands_request import CommandShiftCommandsRequest
from ...models.command_split_commands_request import CommandSplitCommandsRequest
from ...models.easing import Easing
from ...models.helper_request import HelperRequest
from ...models.storyboard_command import StoryboardCommand
from ...models.storyboard_command_kind import StoryboardCommandKind
from ..options import CommandAlignCommandsOptions, CommandApplyBezierOptions, CommandApplyEasingOptions, CommandDuplicateCommandsOptions, CommandFilterCommandsOptions, CommandFlattenCommandsOptions, CommandMapCommandsOptions, CommandMergeCommandsOptions, CommandQuantizeCommandsOptions, CommandRandomizeCommandsOptions, CommandRemoveCommandsOptions, CommandReverseCommandsOptions, CommandScaleCommandsOptions, CommandSelectCommandsOptions, CommandSetEasingOptions, CommandShiftCommandsOptions, CommandSplitCommandsOptions, HelperOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Command:
    """The osb_client `Command` client."""

    def __init__(self, api: CommandAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Command` client."""
        return isinstance(value, Command)

    @overload
    def align_commands(self, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Args:
            commands: The input commands.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], beat: Optional[float]) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Args:
            commands: The input commands.
            beat: The beat duration.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], beat: Optional[float], offset: Optional[float]) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Args:
            commands: The input commands.
            beat: The beat duration.
            offset: The alignment offset.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], beat: Optional[float], offset: Optional[float], subdivision: Optional[int]) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Args:
            commands: The input commands.
            beat: The beat duration.
            offset: The alignment offset.
            subdivision: The alignment subdivision.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], beat: Optional[float], offset: Optional[float], subdivision: Optional[int], valueStep: Optional[float]) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Args:
            commands: The input commands.
            beat: The beat duration.
            offset: The alignment offset.
            subdivision: The alignment subdivision.
            valueStep: The value quantization step.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, options: CommandAlignCommandsOptions) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Args:
            options: A `Command.alignCommands` request.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    def align_commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Returns:
            The Command.alignCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandAlignCommandsOptions) else CommandAlignCommandsOptions(*args, **kwargs)
        return self._api.align_commands(CommandAlignCommandsRequest(**to_kwargs(options))).value

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], kind: StoryboardCommandKind, x1: float, x2: float, y1: float, y2: float) -> List[StoryboardCommand]:
        """Re-ease command spans using a cubic-bezier control curve.

        Args:
            commands: The input commands.
            kind: The command kind.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], kind: StoryboardCommandKind, x1: float, x2: float, y1: float, y2: float, samples: Optional[int]) -> List[StoryboardCommand]:
        """Re-ease command spans using a cubic-bezier control curve.

        Args:
            commands: The input commands.
            kind: The command kind.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.
            samples: The sample count.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, options: CommandApplyBezierOptions) -> List[StoryboardCommand]:
        """Re-ease command spans using a cubic-bezier control curve.

        Args:
            options: A `Command.applyBezier` request.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    def apply_bezier(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Re-ease command spans using a cubic-bezier control curve.

        Returns:
            The Command.applyBezier helper result
        """
        options = args[0] if args and isinstance(args[0], CommandApplyBezierOptions) else CommandApplyBezierOptions(*args, **kwargs)
        return self._api.apply_bezier(CommandApplyBezierRequest(**to_kwargs(options))).value

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], easing: Easing, kind: StoryboardCommandKind) -> List[StoryboardCommand]:
        """Re-ease command spans using the requested easing function.

        Args:
            commands: The input commands.
            easing: The easing function.
            kind: The command kind.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], easing: Easing, kind: StoryboardCommandKind, samples: Optional[int]) -> List[StoryboardCommand]:
        """Re-ease command spans using the requested easing function.

        Args:
            commands: The input commands.
            easing: The easing function.
            kind: The command kind.
            samples: The sample count.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, options: CommandApplyEasingOptions) -> List[StoryboardCommand]:
        """Re-ease command spans using the requested easing function.

        Args:
            options: A `Command.applyEasing` request.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    def apply_easing(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Re-ease command spans using the requested easing function.

        Returns:
            The Command.applyEasing helper result
        """
        options = args[0] if args and isinstance(args[0], CommandApplyEasingOptions) else CommandApplyEasingOptions(*args, **kwargs)
        return self._api.apply_easing(CommandApplyEasingRequest(**to_kwargs(options))).value

    @overload
    def call(self, name: str) -> Any:
        """Dispatch a raw storyboard command helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The command helper result
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """Dispatch a raw storyboard command helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The command helper result
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """Dispatch a raw storyboard command helper by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The command helper result
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """Dispatch a raw storyboard command helper by name.

        Returns:
            The command helper result
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Clone a command set several times, shifting each copy by an offset in milliseconds.

        Args:
            commands: The input commands.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], count: Optional[int]) -> List[StoryboardCommand]:
        """Clone a command set several times, shifting each copy by an offset in milliseconds.

        Args:
            commands: The input commands.
            count: The duplication count.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], count: Optional[int], offset: Optional[float]) -> List[StoryboardCommand]:
        """Clone a command set several times, shifting each copy by an offset in milliseconds.

        Args:
            commands: The input commands.
            count: The duplication count.
            offset: The duplication time offset.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, options: CommandDuplicateCommandsOptions) -> List[StoryboardCommand]:
        """Clone a command set several times, shifting each copy by an offset in milliseconds.

        Args:
            options: A `Command.duplicateCommands` request.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    def duplicate_commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Clone a command set several times, shifting each copy by an offset in milliseconds.

        Returns:
            The Command.duplicateCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandDuplicateCommandsOptions) else CommandDuplicateCommandsOptions(*args, **kwargs)
        return self._api.duplicate_commands(CommandDuplicateCommandsRequest(**to_kwargs(options))).value

    @overload
    def filter_commands(self, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Keep only commands matching the kind or time range.

        Args:
            commands: The input commands.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], end: Optional[float]) -> List[StoryboardCommand]:
        """Keep only commands matching the kind or time range.

        Args:
            commands: The input commands.
            end: The range end.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], end: Optional[float], kind: Optional[StoryboardCommandKind]) -> List[StoryboardCommand]:
        """Keep only commands matching the kind or time range.

        Args:
            commands: The input commands.
            end: The range end.
            kind: The `kind` value.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], end: Optional[float], kind: Optional[StoryboardCommandKind], start: Optional[float]) -> List[StoryboardCommand]:
        """Keep only commands matching the kind or time range.

        Args:
            commands: The input commands.
            end: The range end.
            kind: The `kind` value.
            start: The range start.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, options: CommandFilterCommandsOptions) -> List[StoryboardCommand]:
        """Keep only commands matching the kind or time range.

        Args:
            options: A `Command.filterCommands` request.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    def filter_commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Keep only commands matching the kind or time range.

        Returns:
            The Command.filterCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandFilterCommandsOptions) else CommandFilterCommandsOptions(*args, **kwargs)
        return self._api.filter_commands(CommandFilterCommandsRequest(**to_kwargs(options))).value

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Collapse commands to a single constant span using the chosen flatten mode.

        Args:
            commands: The input commands.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], kind: Optional[StoryboardCommandKind]) -> List[StoryboardCommand]:
        """Collapse commands to a single constant span using the chosen flatten mode.

        Args:
            commands: The input commands.
            kind: The `kind` value.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], kind: Optional[StoryboardCommandKind], mode: Optional[str]) -> List[StoryboardCommand]:
        """Collapse commands to a single constant span using the chosen flatten mode.

        Args:
            commands: The input commands.
            kind: The `kind` value.
            mode: The flatten mode.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], kind: Optional[StoryboardCommandKind], mode: Optional[str], value: Optional[float]) -> List[StoryboardCommand]:
        """Collapse commands to a single constant span using the chosen flatten mode.

        Args:
            commands: The input commands.
            kind: The `kind` value.
            mode: The flatten mode.
            value: The constant value when `mode` is `value`.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, options: CommandFlattenCommandsOptions) -> List[StoryboardCommand]:
        """Collapse commands to a single constant span using the chosen flatten mode.

        Args:
            options: A `Command.flattenCommands` request.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    def flatten_commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Collapse commands to a single constant span using the chosen flatten mode.

        Returns:
            The Command.flattenCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandFlattenCommandsOptions) else CommandFlattenCommandsOptions(*args, **kwargs)
        return self._api.flatten_commands(CommandFlattenCommandsRequest(**to_kwargs(options))).value

    @overload
    def map_commands(self, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Map scalar command values through a scale and offset transform.

        Args:
            commands: The input commands.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], valueOffset: Optional[float]) -> List[StoryboardCommand]:
        """Map scalar command values through a scale and offset transform.

        Args:
            commands: The input commands.
            valueOffset: The value offset.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], valueOffset: Optional[float], valueScale: Optional[float]) -> List[StoryboardCommand]:
        """Map scalar command values through a scale and offset transform.

        Args:
            commands: The input commands.
            valueOffset: The value offset.
            valueScale: The value scale.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, options: CommandMapCommandsOptions) -> List[StoryboardCommand]:
        """Map scalar command values through a scale and offset transform.

        Args:
            options: A `Command.mapCommands` request.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    def map_commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Map scalar command values through a scale and offset transform.

        Returns:
            The Command.mapCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandMapCommandsOptions) else CommandMapCommandsOptions(*args, **kwargs)
        return self._api.map_commands(CommandMapCommandsRequest(**to_kwargs(options))).value

    @overload
    def merge_commands(self, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Merge adjacent continuous commands of the same kind within a tolerance.

        Args:
            commands: The input commands.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], tolerance: Optional[float]) -> List[StoryboardCommand]:
        """Merge adjacent continuous commands of the same kind within a tolerance.

        Args:
            commands: The input commands.
            tolerance: The merge tolerance.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, options: CommandMergeCommandsOptions) -> List[StoryboardCommand]:
        """Merge adjacent continuous commands of the same kind within a tolerance.

        Args:
            options: A `Command.mergeCommands` request.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    def merge_commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Merge adjacent continuous commands of the same kind within a tolerance.

        Returns:
            The Command.mergeCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandMergeCommandsOptions) else CommandMergeCommandsOptions(*args, **kwargs)
        return self._api.merge_commands(CommandMergeCommandsRequest(**to_kwargs(options))).value

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Round command times and scalar values to the requested steps.

        Args:
            commands: The input commands.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], timeStep: Optional[float]) -> List[StoryboardCommand]:
        """Round command times and scalar values to the requested steps.

        Args:
            commands: The input commands.
            timeStep: The time quantization step.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], timeStep: Optional[float], valueStep: Optional[float]) -> List[StoryboardCommand]:
        """Round command times and scalar values to the requested steps.

        Args:
            commands: The input commands.
            timeStep: The time quantization step.
            valueStep: The value quantization step.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, options: CommandQuantizeCommandsOptions) -> List[StoryboardCommand]:
        """Round command times and scalar values to the requested steps.

        Args:
            options: A `Command.quantizeCommands` request.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    def quantize_commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Round command times and scalar values to the requested steps.

        Returns:
            The Command.quantizeCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandQuantizeCommandsOptions) else CommandQuantizeCommandsOptions(*args, **kwargs)
        return self._api.quantize_commands(CommandQuantizeCommandsRequest(**to_kwargs(options))).value

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Add seeded jitter to command endpoint values within a range.

        Args:
            commands: The input commands.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], max: Optional[float]) -> List[StoryboardCommand]:
        """Add seeded jitter to command endpoint values within a range.

        Args:
            commands: The input commands.
            max: The randomization maximum.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], max: Optional[float], min: Optional[float]) -> List[StoryboardCommand]:
        """Add seeded jitter to command endpoint values within a range.

        Args:
            commands: The input commands.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], max: Optional[float], min: Optional[float], seed: Optional[int]) -> List[StoryboardCommand]:
        """Add seeded jitter to command endpoint values within a range.

        Args:
            commands: The input commands.
            max: The randomization maximum.
            min: The randomization minimum.
            seed: The deterministic randomization seed.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, options: CommandRandomizeCommandsOptions) -> List[StoryboardCommand]:
        """Add seeded jitter to command endpoint values within a range.

        Args:
            options: A `Command.randomizeCommands` request.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    def randomize_commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Add seeded jitter to command endpoint values within a range.

        Returns:
            The Command.randomizeCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandRandomizeCommandsOptions) else CommandRandomizeCommandsOptions(*args, **kwargs)
        return self._api.randomize_commands(CommandRandomizeCommandsRequest(**to_kwargs(options))).value

    @overload
    def remove_commands(self, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Remove commands matching the kind or time range.

        Args:
            commands: The input commands.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], end: Optional[float]) -> List[StoryboardCommand]:
        """Remove commands matching the kind or time range.

        Args:
            commands: The input commands.
            end: The range end.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], end: Optional[float], kind: Optional[StoryboardCommandKind]) -> List[StoryboardCommand]:
        """Remove commands matching the kind or time range.

        Args:
            commands: The input commands.
            end: The range end.
            kind: The `kind` value.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], end: Optional[float], kind: Optional[StoryboardCommandKind], start: Optional[float]) -> List[StoryboardCommand]:
        """Remove commands matching the kind or time range.

        Args:
            commands: The input commands.
            end: The range end.
            kind: The `kind` value.
            start: The range start.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, options: CommandRemoveCommandsOptions) -> List[StoryboardCommand]:
        """Remove commands matching the kind or time range.

        Args:
            options: A `Command.removeCommands` request.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    def remove_commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Remove commands matching the kind or time range.

        Returns:
            The Command.removeCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandRemoveCommandsOptions) else CommandRemoveCommandsOptions(*args, **kwargs)
        return self._api.remove_commands(CommandRemoveCommandsRequest(**to_kwargs(options))).value

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], end: float, start: float) -> List[StoryboardCommand]:
        """Reverse command order and values in time about a span.

        Args:
            commands: The input commands.
            end: The range end.
            start: The range start.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, options: CommandReverseCommandsOptions) -> List[StoryboardCommand]:
        """Reverse command order and values in time about a span.

        Args:
            options: A `Command.reverseCommands` request.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    def reverse_commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Reverse command order and values in time about a span.

        Returns:
            The Command.reverseCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandReverseCommandsOptions) else CommandReverseCommandsOptions(*args, **kwargs)
        return self._api.reverse_commands(CommandReverseCommandsRequest(**to_kwargs(options))).value

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], factor: float) -> List[StoryboardCommand]:
        """Scale command times about an anchor by a factor.

        Args:
            commands: The input commands.
            factor: The scaling factor.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], factor: float, anchor: Optional[float]) -> List[StoryboardCommand]:
        """Scale command times about an anchor by a factor.

        Args:
            commands: The input commands.
            factor: The scaling factor.
            anchor: The scaling anchor time.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, options: CommandScaleCommandsOptions) -> List[StoryboardCommand]:
        """Scale command times about an anchor by a factor.

        Args:
            options: A `Command.scaleCommands` request.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    def scale_commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Scale command times about an anchor by a factor.

        Returns:
            The Command.scaleCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandScaleCommandsOptions) else CommandScaleCommandsOptions(*args, **kwargs)
        return self._api.scale_commands(CommandScaleCommandsRequest(**to_kwargs(options))).value

    @overload
    def select_commands(self, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Select commands matching a kind and/or time range without mutating the input.

        Args:
            commands: The input commands.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], end: Optional[float]) -> List[StoryboardCommand]:
        """Select commands matching a kind and/or time range without mutating the input.

        Args:
            commands: The input commands.
            end: The range end.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], end: Optional[float], kind: Optional[StoryboardCommandKind]) -> List[StoryboardCommand]:
        """Select commands matching a kind and/or time range without mutating the input.

        Args:
            commands: The input commands.
            end: The range end.
            kind: The `kind` value.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], end: Optional[float], kind: Optional[StoryboardCommandKind], start: Optional[float]) -> List[StoryboardCommand]:
        """Select commands matching a kind and/or time range without mutating the input.

        Args:
            commands: The input commands.
            end: The range end.
            kind: The `kind` value.
            start: The range start.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, options: CommandSelectCommandsOptions) -> List[StoryboardCommand]:
        """Select commands matching a kind and/or time range without mutating the input.

        Args:
            options: A `Command.selectCommands` request.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    def select_commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Select commands matching a kind and/or time range without mutating the input.

        Returns:
            The Command.selectCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandSelectCommandsOptions) else CommandSelectCommandsOptions(*args, **kwargs)
        return self._api.select_commands(CommandSelectCommandsRequest(**to_kwargs(options))).value

    @overload
    def set_easing(self, commands: List[StoryboardCommand], easing: Easing) -> List[StoryboardCommand]:
        """Set the easing function on every command in the set.

        Args:
            commands: The input commands.
            easing: The easing function.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, options: CommandSetEasingOptions) -> List[StoryboardCommand]:
        """Set the easing function on every command in the set.

        Args:
            options: A `Command.setEasing` request.

        Returns:
            The Command.setEasing helper result
        """
        ...

    def set_easing(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Set the easing function on every command in the set.

        Returns:
            The Command.setEasing helper result
        """
        options = args[0] if args and isinstance(args[0], CommandSetEasingOptions) else CommandSetEasingOptions(*args, **kwargs)
        return self._api.set_easing(CommandSetEasingRequest(**to_kwargs(options))).value

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], delta: float) -> List[StoryboardCommand]:
        """Shift every command's start and end time by a delta in milliseconds.

        Args:
            commands: The input commands.
            delta: The shift delta.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, options: CommandShiftCommandsOptions) -> List[StoryboardCommand]:
        """Shift every command's start and end time by a delta in milliseconds.

        Args:
            options: A `Command.shiftCommands` request.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    def shift_commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Shift every command's start and end time by a delta in milliseconds.

        Returns:
            The Command.shiftCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandShiftCommandsOptions) else CommandShiftCommandsOptions(*args, **kwargs)
        return self._api.shift_commands(CommandShiftCommandsRequest(**to_kwargs(options))).value

    @overload
    def split_commands(self, at: float, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Split commands spanning a time into two linear pieces.

        Args:
            at: The split time.
            commands: The input commands.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, options: CommandSplitCommandsOptions) -> List[StoryboardCommand]:
        """Split commands spanning a time into two linear pieces.

        Args:
            options: A `Command.splitCommands` request.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    def split_commands(self, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Split commands spanning a time into two linear pieces.

        Returns:
            The Command.splitCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandSplitCommandsOptions) else CommandSplitCommandsOptions(*args, **kwargs)
        return self._api.split_commands(CommandSplitCommandsRequest(**to_kwargs(options))).value
