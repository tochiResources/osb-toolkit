from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.command.command_api import CommandAPI
from osbtk.models.api.command.command_align_commands_request import CommandAlignCommandsRequest
from osbtk.models.api.command.command_apply_bezier_request import CommandApplyBezierRequest
from osbtk.models.api.command.command_apply_easing_request import CommandApplyEasingRequest
from osbtk.models.api.command.command_duplicate_commands_request import CommandDuplicateCommandsRequest
from osbtk.models.api.command.command_filter_commands_request import CommandFilterCommandsRequest
from osbtk.models.api.command.command_flatten_commands_request import CommandFlattenCommandsRequest
from osbtk.models.api.command.command_map_commands_request import CommandMapCommandsRequest
from osbtk.models.api.command.command_merge_commands_request import CommandMergeCommandsRequest
from osbtk.models.api.command.command_quantize_commands_request import CommandQuantizeCommandsRequest
from osbtk.models.api.command.command_randomize_commands_request import CommandRandomizeCommandsRequest
from osbtk.models.api.command.command_remove_commands_request import CommandRemoveCommandsRequest
from osbtk.models.api.command.command_reverse_commands_request import CommandReverseCommandsRequest
from osbtk.models.api.command.command_scale_commands_request import CommandScaleCommandsRequest
from osbtk.models.api.command.command_select_commands_request import CommandSelectCommandsRequest
from osbtk.models.api.command.command_set_easing_request import CommandSetEasingRequest
from osbtk.models.api.command.command_shift_commands_request import CommandShiftCommandsRequest
from osbtk.models.api.command.command_split_commands_request import CommandSplitCommandsRequest
from osbtk.models.easing.easing_value import EasingValue
from osbtk.models.keyframe.flatten_mode import FlattenMode
from osbtk.models.api.core.helper_request import HelperRequest
from osbtk.models.command.storyboard_command import StoryboardCommand
from osbtk.models.command.storyboard_command_kind import StoryboardCommandKind
from osbtk.client.options import CommandAlignCommandsOptions, CommandApplyBezierOptions, CommandApplyEasingOptions, CommandDuplicateCommandsOptions, CommandFilterCommandsOptions, CommandFlattenCommandsOptions, CommandMapCommandsOptions, CommandMergeCommandsOptions, CommandQuantizeCommandsOptions, CommandRandomizeCommandsOptions, CommandRemoveCommandsOptions, CommandReverseCommandsOptions, CommandScaleCommandsOptions, CommandSelectCommandsOptions, CommandSetEasingOptions, CommandShiftCommandsOptions, CommandSplitCommandsOptions, HelperOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Command(ABC):
    """The stateless osb_client `Command` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Command` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> CommandAPI:
        """Returns the generated `Command` API bound to the stateless native bridge."""
        return CommandAPI(cls._configuration())

    @overload
    @classmethod
    def align_commands(cls, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Args:
            commands: The input commands.

        Returns:
            The command list aligned to the beat grid and value step
        """
        ...

    @overload
    @classmethod
    def align_commands(cls, commands: List[StoryboardCommand], beat: Optional[float]) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Args:
            commands: The input commands.
            beat: The beat duration.

        Returns:
            The command list aligned to the beat grid and value step
        """
        ...

    @overload
    @classmethod
    def align_commands(cls, commands: List[StoryboardCommand], beat: Optional[float], offset: Optional[float]) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Args:
            commands: The input commands.
            beat: The beat duration.
            offset: The alignment offset.

        Returns:
            The command list aligned to the beat grid and value step
        """
        ...

    @overload
    @classmethod
    def align_commands(cls, commands: List[StoryboardCommand], beat: Optional[float], offset: Optional[float], subdivision: Optional[int]) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Args:
            commands: The input commands.
            beat: The beat duration.
            offset: The alignment offset.
            subdivision: The alignment subdivision.

        Returns:
            The command list aligned to the beat grid and value step
        """
        ...

    @overload
    @classmethod
    def align_commands(cls, commands: List[StoryboardCommand], beat: Optional[float], offset: Optional[float], subdivision: Optional[int], valueStep: Optional[float]) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Args:
            commands: The input commands.
            beat: The beat duration.
            offset: The alignment offset.
            subdivision: The alignment subdivision.
            valueStep: The value quantization step.

        Returns:
            The command list aligned to the beat grid and value step
        """
        ...

    @overload
    @classmethod
    def align_commands(cls, options: CommandAlignCommandsOptions) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Args:
            options: Snap command times to a beat grid and quantize scalar values to a step.

        Returns:
            The command list aligned to the beat grid and value step
        """
        ...

    @classmethod
    def align_commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Returns:
            The command list aligned to the beat grid and value step
        """
        options = args[0] if args and isinstance(args[0], CommandAlignCommandsOptions) else CommandAlignCommandsOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).align_commands(CommandAlignCommandsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def apply_bezier(cls, commands: List[StoryboardCommand], kind: StoryboardCommandKind, x1: float, x2: float, y1: float, y2: float) -> List[StoryboardCommand]:
        """Re-ease command spans using a cubic-bezier control curve.

        Args:
            commands: The input commands.
            kind: The command kind.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The command list re-eased with the cubic-bezier curve
        """
        ...

    @overload
    @classmethod
    def apply_bezier(cls, commands: List[StoryboardCommand], kind: StoryboardCommandKind, x1: float, x2: float, y1: float, y2: float, samples: Optional[int]) -> List[StoryboardCommand]:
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
            The command list re-eased with the cubic-bezier curve
        """
        ...

    @overload
    @classmethod
    def apply_bezier(cls, options: CommandApplyBezierOptions) -> List[StoryboardCommand]:
        """Re-ease command spans using a cubic-bezier control curve.

        Args:
            options: Re-ease command spans using a cubic-bezier control curve.

        Returns:
            The command list re-eased with the cubic-bezier curve
        """
        ...

    @classmethod
    def apply_bezier(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Re-ease command spans using a cubic-bezier control curve.

        Returns:
            The command list re-eased with the cubic-bezier curve
        """
        options = args[0] if args and isinstance(args[0], CommandApplyBezierOptions) else CommandApplyBezierOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).apply_bezier(CommandApplyBezierRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def apply_easing(cls, commands: List[StoryboardCommand], easing: Union[OsbEasing, CubicBezierEasing, Easing], kind: StoryboardCommandKind) -> List[StoryboardCommand]:
        """Re-ease command spans using the requested easing function.

        Args:
            commands: The input commands.
            easing: The easing function.
            kind: The command kind.

        Returns:
            The command list re-eased across the requested spans
        """
        ...

    @overload
    @classmethod
    def apply_easing(cls, commands: List[StoryboardCommand], easing: Union[OsbEasing, CubicBezierEasing, Easing], kind: StoryboardCommandKind, samples: Optional[int]) -> List[StoryboardCommand]:
        """Re-ease command spans using the requested easing function.

        Args:
            commands: The input commands.
            easing: The easing function.
            kind: The command kind.
            samples: The sample count.

        Returns:
            The command list re-eased across the requested spans
        """
        ...

    @overload
    @classmethod
    def apply_easing(cls, options: CommandApplyEasingOptions) -> List[StoryboardCommand]:
        """Re-ease command spans using the requested easing function.

        Args:
            options: Re-ease command spans using the requested easing function.

        Returns:
            The command list re-eased across the requested spans
        """
        ...

    @classmethod
    def apply_easing(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Re-ease command spans using the requested easing function.

        Returns:
            The command list re-eased across the requested spans
        """
        options = args[0] if args and isinstance(args[0], CommandApplyEasingOptions) else CommandApplyEasingOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).apply_easing(CommandApplyEasingRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def call(cls, name: str) -> List[StoryboardCommand]:
        """Dispatch a raw storyboard command helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The transformed command list
        """
        ...

    @overload
    @classmethod
    def call(cls, name: str, input: Optional[Any]) -> List[StoryboardCommand]:
        """Dispatch a raw storyboard command helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The transformed command list
        """
        ...

    @overload
    @classmethod
    def call(cls, options: HelperOptions) -> List[StoryboardCommand]:
        """Dispatch a raw storyboard command helper by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The transformed command list
        """
        ...

    @classmethod
    def call(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Dispatch a raw storyboard command helper by name.

        Returns:
            The transformed command list
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).call(HelperRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def duplicate_commands(cls, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Clone a command set several times, shifting each copy by an offset in milliseconds.

        Args:
            commands: The input commands.

        Returns:
            The command list with duplicated copies appended
        """
        ...

    @overload
    @classmethod
    def duplicate_commands(cls, commands: List[StoryboardCommand], count: Optional[int]) -> List[StoryboardCommand]:
        """Clone a command set several times, shifting each copy by an offset in milliseconds.

        Args:
            commands: The input commands.
            count: The duplication count.

        Returns:
            The command list with duplicated copies appended
        """
        ...

    @overload
    @classmethod
    def duplicate_commands(cls, commands: List[StoryboardCommand], count: Optional[int], offset: Optional[float]) -> List[StoryboardCommand]:
        """Clone a command set several times, shifting each copy by an offset in milliseconds.

        Args:
            commands: The input commands.
            count: The duplication count.
            offset: The duplication time offset.

        Returns:
            The command list with duplicated copies appended
        """
        ...

    @overload
    @classmethod
    def duplicate_commands(cls, options: CommandDuplicateCommandsOptions) -> List[StoryboardCommand]:
        """Clone a command set several times, shifting each copy by an offset in milliseconds.

        Args:
            options: Clone a command set several times, shifting each copy by an offset in milliseconds.

        Returns:
            The command list with duplicated copies appended
        """
        ...

    @classmethod
    def duplicate_commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Clone a command set several times, shifting each copy by an offset in milliseconds.

        Returns:
            The command list with duplicated copies appended
        """
        options = args[0] if args and isinstance(args[0], CommandDuplicateCommandsOptions) else CommandDuplicateCommandsOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).duplicate_commands(CommandDuplicateCommandsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def filter_commands(cls, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Keep only commands matching the kind or time range.

        Args:
            commands: The input commands.

        Returns:
            The command list after filtering matches
        """
        ...

    @overload
    @classmethod
    def filter_commands(cls, commands: List[StoryboardCommand], end: Optional[float]) -> List[StoryboardCommand]:
        """Keep only commands matching the kind or time range.

        Args:
            commands: The input commands.
            end: The range end.

        Returns:
            The command list after filtering matches
        """
        ...

    @overload
    @classmethod
    def filter_commands(cls, commands: List[StoryboardCommand], end: Optional[float], kind: Optional[StoryboardCommandKind]) -> List[StoryboardCommand]:
        """Keep only commands matching the kind or time range.

        Args:
            commands: The input commands.
            end: The range end.
            kind: A command kind filter.

        Returns:
            The command list after filtering matches
        """
        ...

    @overload
    @classmethod
    def filter_commands(cls, commands: List[StoryboardCommand], end: Optional[float], kind: Optional[StoryboardCommandKind], start: Optional[float]) -> List[StoryboardCommand]:
        """Keep only commands matching the kind or time range.

        Args:
            commands: The input commands.
            end: The range end.
            kind: A command kind filter.
            start: The range start.

        Returns:
            The command list after filtering matches
        """
        ...

    @overload
    @classmethod
    def filter_commands(cls, options: CommandFilterCommandsOptions) -> List[StoryboardCommand]:
        """Keep only commands matching the kind or time range.

        Args:
            options: Keep only commands matching the kind or time range.

        Returns:
            The command list after filtering matches
        """
        ...

    @classmethod
    def filter_commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Keep only commands matching the kind or time range.

        Returns:
            The command list after filtering matches
        """
        options = args[0] if args and isinstance(args[0], CommandFilterCommandsOptions) else CommandFilterCommandsOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).filter_commands(CommandFilterCommandsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def flatten_commands(cls, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Collapse commands to a single constant span using the chosen flatten mode.

        Args:
            commands: The input commands.

        Returns:
            The commands flattened to a constant value or mode
        """
        ...

    @overload
    @classmethod
    def flatten_commands(cls, commands: List[StoryboardCommand], kind: Optional[StoryboardCommandKind]) -> List[StoryboardCommand]:
        """Collapse commands to a single constant span using the chosen flatten mode.

        Args:
            commands: The input commands.
            kind: A command kind filter.

        Returns:
            The commands flattened to a constant value or mode
        """
        ...

    @overload
    @classmethod
    def flatten_commands(cls, commands: List[StoryboardCommand], kind: Optional[StoryboardCommandKind], mode: Optional[FlattenMode]) -> List[StoryboardCommand]:
        """Collapse commands to a single constant span using the chosen flatten mode.

        Args:
            commands: The input commands.
            kind: A command kind filter.
            mode: The flatten mode.

        Returns:
            The commands flattened to a constant value or mode
        """
        ...

    @overload
    @classmethod
    def flatten_commands(cls, commands: List[StoryboardCommand], kind: Optional[StoryboardCommandKind], mode: Optional[FlattenMode], value: Optional[float]) -> List[StoryboardCommand]:
        """Collapse commands to a single constant span using the chosen flatten mode.

        Args:
            commands: The input commands.
            kind: A command kind filter.
            mode: The flatten mode.
            value: The constant value when `mode` is `value`.

        Returns:
            The commands flattened to a constant value or mode
        """
        ...

    @overload
    @classmethod
    def flatten_commands(cls, options: CommandFlattenCommandsOptions) -> List[StoryboardCommand]:
        """Collapse commands to a single constant span using the chosen flatten mode.

        Args:
            options: Collapse commands to a single constant span using the chosen flatten mode.

        Returns:
            The commands flattened to a constant value or mode
        """
        ...

    @classmethod
    def flatten_commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Collapse commands to a single constant span using the chosen flatten mode.

        Returns:
            The commands flattened to a constant value or mode
        """
        options = args[0] if args and isinstance(args[0], CommandFlattenCommandsOptions) else CommandFlattenCommandsOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).flatten_commands(CommandFlattenCommandsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def map_commands(cls, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Map scalar command values through a scale and offset transform.

        Args:
            commands: The input commands.

        Returns:
            The command list with scalar values mapped
        """
        ...

    @overload
    @classmethod
    def map_commands(cls, commands: List[StoryboardCommand], valueOffset: Optional[float]) -> List[StoryboardCommand]:
        """Map scalar command values through a scale and offset transform.

        Args:
            commands: The input commands.
            valueOffset: The value offset.

        Returns:
            The command list with scalar values mapped
        """
        ...

    @overload
    @classmethod
    def map_commands(cls, commands: List[StoryboardCommand], valueOffset: Optional[float], valueScale: Optional[float]) -> List[StoryboardCommand]:
        """Map scalar command values through a scale and offset transform.

        Args:
            commands: The input commands.
            valueOffset: The value offset.
            valueScale: The value scale.

        Returns:
            The command list with scalar values mapped
        """
        ...

    @overload
    @classmethod
    def map_commands(cls, options: CommandMapCommandsOptions) -> List[StoryboardCommand]:
        """Map scalar command values through a scale and offset transform.

        Args:
            options: Map scalar command values through a scale and offset transform.

        Returns:
            The command list with scalar values mapped
        """
        ...

    @classmethod
    def map_commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Map scalar command values through a scale and offset transform.

        Returns:
            The command list with scalar values mapped
        """
        options = args[0] if args and isinstance(args[0], CommandMapCommandsOptions) else CommandMapCommandsOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).map_commands(CommandMapCommandsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def merge_commands(cls, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Merge adjacent continuous commands of the same kind within a tolerance.

        Args:
            commands: The input commands.

        Returns:
            The command list with adjacent compatible commands merged
        """
        ...

    @overload
    @classmethod
    def merge_commands(cls, commands: List[StoryboardCommand], tolerance: Optional[float]) -> List[StoryboardCommand]:
        """Merge adjacent continuous commands of the same kind within a tolerance.

        Args:
            commands: The input commands.
            tolerance: The merge tolerance.

        Returns:
            The command list with adjacent compatible commands merged
        """
        ...

    @overload
    @classmethod
    def merge_commands(cls, options: CommandMergeCommandsOptions) -> List[StoryboardCommand]:
        """Merge adjacent continuous commands of the same kind within a tolerance.

        Args:
            options: Merge adjacent continuous commands of the same kind within a tolerance.

        Returns:
            The command list with adjacent compatible commands merged
        """
        ...

    @classmethod
    def merge_commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Merge adjacent continuous commands of the same kind within a tolerance.

        Returns:
            The command list with adjacent compatible commands merged
        """
        options = args[0] if args and isinstance(args[0], CommandMergeCommandsOptions) else CommandMergeCommandsOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).merge_commands(CommandMergeCommandsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def quantize_commands(cls, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Round command times and scalar values to the requested steps.

        Args:
            commands: The input commands.

        Returns:
            The command list quantized in time and value
        """
        ...

    @overload
    @classmethod
    def quantize_commands(cls, commands: List[StoryboardCommand], timeStep: Optional[float]) -> List[StoryboardCommand]:
        """Round command times and scalar values to the requested steps.

        Args:
            commands: The input commands.
            timeStep: The time quantization step.

        Returns:
            The command list quantized in time and value
        """
        ...

    @overload
    @classmethod
    def quantize_commands(cls, commands: List[StoryboardCommand], timeStep: Optional[float], valueStep: Optional[float]) -> List[StoryboardCommand]:
        """Round command times and scalar values to the requested steps.

        Args:
            commands: The input commands.
            timeStep: The time quantization step.
            valueStep: The value quantization step.

        Returns:
            The command list quantized in time and value
        """
        ...

    @overload
    @classmethod
    def quantize_commands(cls, options: CommandQuantizeCommandsOptions) -> List[StoryboardCommand]:
        """Round command times and scalar values to the requested steps.

        Args:
            options: Round command times and scalar values to the requested steps.

        Returns:
            The command list quantized in time and value
        """
        ...

    @classmethod
    def quantize_commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Round command times and scalar values to the requested steps.

        Returns:
            The command list quantized in time and value
        """
        options = args[0] if args and isinstance(args[0], CommandQuantizeCommandsOptions) else CommandQuantizeCommandsOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).quantize_commands(CommandQuantizeCommandsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def randomize_commands(cls, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Add seeded jitter to command endpoint values within a range.

        Args:
            commands: The input commands.

        Returns:
            The command list with seeded value jitter applied
        """
        ...

    @overload
    @classmethod
    def randomize_commands(cls, commands: List[StoryboardCommand], max: Optional[float]) -> List[StoryboardCommand]:
        """Add seeded jitter to command endpoint values within a range.

        Args:
            commands: The input commands.
            max: The randomization maximum.

        Returns:
            The command list with seeded value jitter applied
        """
        ...

    @overload
    @classmethod
    def randomize_commands(cls, commands: List[StoryboardCommand], max: Optional[float], min: Optional[float]) -> List[StoryboardCommand]:
        """Add seeded jitter to command endpoint values within a range.

        Args:
            commands: The input commands.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The command list with seeded value jitter applied
        """
        ...

    @overload
    @classmethod
    def randomize_commands(cls, commands: List[StoryboardCommand], max: Optional[float], min: Optional[float], seed: Optional[int]) -> List[StoryboardCommand]:
        """Add seeded jitter to command endpoint values within a range.

        Args:
            commands: The input commands.
            max: The randomization maximum.
            min: The randomization minimum.
            seed: The deterministic randomization seed.

        Returns:
            The command list with seeded value jitter applied
        """
        ...

    @overload
    @classmethod
    def randomize_commands(cls, options: CommandRandomizeCommandsOptions) -> List[StoryboardCommand]:
        """Add seeded jitter to command endpoint values within a range.

        Args:
            options: Add seeded jitter to command endpoint values within a range.

        Returns:
            The command list with seeded value jitter applied
        """
        ...

    @classmethod
    def randomize_commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Add seeded jitter to command endpoint values within a range.

        Returns:
            The command list with seeded value jitter applied
        """
        options = args[0] if args and isinstance(args[0], CommandRandomizeCommandsOptions) else CommandRandomizeCommandsOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).randomize_commands(CommandRandomizeCommandsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def remove_commands(cls, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Remove commands matching the kind or time range.

        Args:
            commands: The input commands.

        Returns:
            The command list with matching commands removed
        """
        ...

    @overload
    @classmethod
    def remove_commands(cls, commands: List[StoryboardCommand], end: Optional[float]) -> List[StoryboardCommand]:
        """Remove commands matching the kind or time range.

        Args:
            commands: The input commands.
            end: The range end.

        Returns:
            The command list with matching commands removed
        """
        ...

    @overload
    @classmethod
    def remove_commands(cls, commands: List[StoryboardCommand], end: Optional[float], kind: Optional[StoryboardCommandKind]) -> List[StoryboardCommand]:
        """Remove commands matching the kind or time range.

        Args:
            commands: The input commands.
            end: The range end.
            kind: A command kind filter.

        Returns:
            The command list with matching commands removed
        """
        ...

    @overload
    @classmethod
    def remove_commands(cls, commands: List[StoryboardCommand], end: Optional[float], kind: Optional[StoryboardCommandKind], start: Optional[float]) -> List[StoryboardCommand]:
        """Remove commands matching the kind or time range.

        Args:
            commands: The input commands.
            end: The range end.
            kind: A command kind filter.
            start: The range start.

        Returns:
            The command list with matching commands removed
        """
        ...

    @overload
    @classmethod
    def remove_commands(cls, options: CommandRemoveCommandsOptions) -> List[StoryboardCommand]:
        """Remove commands matching the kind or time range.

        Args:
            options: Remove commands matching the kind or time range.

        Returns:
            The command list with matching commands removed
        """
        ...

    @classmethod
    def remove_commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Remove commands matching the kind or time range.

        Returns:
            The command list with matching commands removed
        """
        options = args[0] if args and isinstance(args[0], CommandRemoveCommandsOptions) else CommandRemoveCommandsOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).remove_commands(CommandRemoveCommandsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def reverse_commands(cls, commands: List[StoryboardCommand], end: float, start: float) -> List[StoryboardCommand]:
        """Reverse command order and values in time about a span.

        Args:
            commands: The input commands.
            end: The range end.
            start: The range start.

        Returns:
            The reversed command list
        """
        ...

    @overload
    @classmethod
    def reverse_commands(cls, options: CommandReverseCommandsOptions) -> List[StoryboardCommand]:
        """Reverse command order and values in time about a span.

        Args:
            options: Reverse command order and values in time about a span.

        Returns:
            The reversed command list
        """
        ...

    @classmethod
    def reverse_commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Reverse command order and values in time about a span.

        Returns:
            The reversed command list
        """
        options = args[0] if args and isinstance(args[0], CommandReverseCommandsOptions) else CommandReverseCommandsOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).reverse_commands(CommandReverseCommandsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def scale_commands(cls, commands: List[StoryboardCommand], factor: float) -> List[StoryboardCommand]:
        """Scale command times about an anchor by a factor.

        Args:
            commands: The input commands.
            factor: The scaling factor.

        Returns:
            The commands with times scaled around the anchor
        """
        ...

    @overload
    @classmethod
    def scale_commands(cls, commands: List[StoryboardCommand], factor: float, anchor: Optional[float]) -> List[StoryboardCommand]:
        """Scale command times about an anchor by a factor.

        Args:
            commands: The input commands.
            factor: The scaling factor.
            anchor: The scaling anchor time.

        Returns:
            The commands with times scaled around the anchor
        """
        ...

    @overload
    @classmethod
    def scale_commands(cls, options: CommandScaleCommandsOptions) -> List[StoryboardCommand]:
        """Scale command times about an anchor by a factor.

        Args:
            options: Scale command times about an anchor by a factor.

        Returns:
            The commands with times scaled around the anchor
        """
        ...

    @classmethod
    def scale_commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Scale command times about an anchor by a factor.

        Returns:
            The commands with times scaled around the anchor
        """
        options = args[0] if args and isinstance(args[0], CommandScaleCommandsOptions) else CommandScaleCommandsOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).scale_commands(CommandScaleCommandsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def select_commands(cls, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Select commands matching a kind and/or time range without mutating the input.

        Args:
            commands: The input commands.

        Returns:
            The commands matching the kind and time filter
        """
        ...

    @overload
    @classmethod
    def select_commands(cls, commands: List[StoryboardCommand], end: Optional[float]) -> List[StoryboardCommand]:
        """Select commands matching a kind and/or time range without mutating the input.

        Args:
            commands: The input commands.
            end: The range end.

        Returns:
            The commands matching the kind and time filter
        """
        ...

    @overload
    @classmethod
    def select_commands(cls, commands: List[StoryboardCommand], end: Optional[float], kind: Optional[StoryboardCommandKind]) -> List[StoryboardCommand]:
        """Select commands matching a kind and/or time range without mutating the input.

        Args:
            commands: The input commands.
            end: The range end.
            kind: A command kind filter.

        Returns:
            The commands matching the kind and time filter
        """
        ...

    @overload
    @classmethod
    def select_commands(cls, commands: List[StoryboardCommand], end: Optional[float], kind: Optional[StoryboardCommandKind], start: Optional[float]) -> List[StoryboardCommand]:
        """Select commands matching a kind and/or time range without mutating the input.

        Args:
            commands: The input commands.
            end: The range end.
            kind: A command kind filter.
            start: The range start.

        Returns:
            The commands matching the kind and time filter
        """
        ...

    @overload
    @classmethod
    def select_commands(cls, options: CommandSelectCommandsOptions) -> List[StoryboardCommand]:
        """Select commands matching a kind and/or time range without mutating the input.

        Args:
            options: Select commands matching a kind and/or time range without mutating the input.

        Returns:
            The commands matching the kind and time filter
        """
        ...

    @classmethod
    def select_commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Select commands matching a kind and/or time range without mutating the input.

        Returns:
            The commands matching the kind and time filter
        """
        options = args[0] if args and isinstance(args[0], CommandSelectCommandsOptions) else CommandSelectCommandsOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).select_commands(CommandSelectCommandsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def set_easing(cls, commands: List[StoryboardCommand], easing: Union[OsbEasing, CubicBezierEasing, Easing]) -> List[StoryboardCommand]:
        """Set the easing function on every command in the set.

        Args:
            commands: The input commands.
            easing: The easing function.

        Returns:
            The command list with the easing updated
        """
        ...

    @overload
    @classmethod
    def set_easing(cls, options: CommandSetEasingOptions) -> List[StoryboardCommand]:
        """Set the easing function on every command in the set.

        Args:
            options: Set the easing function on every command in the set.

        Returns:
            The command list with the easing updated
        """
        ...

    @classmethod
    def set_easing(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Set the easing function on every command in the set.

        Returns:
            The command list with the easing updated
        """
        options = args[0] if args and isinstance(args[0], CommandSetEasingOptions) else CommandSetEasingOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).set_easing(CommandSetEasingRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def shift_commands(cls, commands: List[StoryboardCommand], delta: float) -> List[StoryboardCommand]:
        """Shift every command's start and end time by a delta in milliseconds.

        Args:
            commands: The input commands.
            delta: The shift delta.

        Returns:
            The commands with start and end times shifted
        """
        ...

    @overload
    @classmethod
    def shift_commands(cls, options: CommandShiftCommandsOptions) -> List[StoryboardCommand]:
        """Shift every command's start and end time by a delta in milliseconds.

        Args:
            options: Shift every command's start and end time by a delta in milliseconds.

        Returns:
            The commands with start and end times shifted
        """
        ...

    @classmethod
    def shift_commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Shift every command's start and end time by a delta in milliseconds.

        Returns:
            The commands with start and end times shifted
        """
        options = args[0] if args and isinstance(args[0], CommandShiftCommandsOptions) else CommandShiftCommandsOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).shift_commands(CommandShiftCommandsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def split_commands(cls, at: float, commands: List[StoryboardCommand]) -> List[StoryboardCommand]:
        """Split commands spanning a time into two linear pieces.

        Args:
            at: The split time.
            commands: The input commands.

        Returns:
            The command list split at the requested time
        """
        ...

    @overload
    @classmethod
    def split_commands(cls, options: CommandSplitCommandsOptions) -> List[StoryboardCommand]:
        """Split commands spanning a time into two linear pieces.

        Args:
            options: Split commands spanning a time into two linear pieces.

        Returns:
            The command list split at the requested time
        """
        ...

    @classmethod
    def split_commands(cls, *args: object, **kwargs: object) -> List[StoryboardCommand]:
        """Split commands spanning a time into two linear pieces.

        Returns:
            The command list split at the requested time
        """
        options = args[0] if args and isinstance(args[0], CommandSplitCommandsOptions) else CommandSplitCommandsOptions(*args, **kwargs)
        return CommandAPI(cls._configuration()).split_commands(CommandSplitCommandsRequest(**to_kwargs(options))).value
