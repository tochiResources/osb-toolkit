from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboarding.command_api import CommandAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.command.command_align_commands_request import CommandAlignCommandsRequest
from osbtk.models.api.command.command_apply_bezier_request import CommandApplyBezierRequest
from osbtk.models.api.command.command_apply_easing_request import CommandApplyEasingRequest
from osbtk.models.api.command.command_color_create_request import CommandColorCreateRequest
from osbtk.models.api.command.command_create_request import CommandCreateRequest
from osbtk.models.api.command.command_duplicate_commands_request import CommandDuplicateCommandsRequest
from osbtk.models.api.command.command_filter_commands_request import CommandFilterCommandsRequest
from osbtk.models.api.command.command_flatten_commands_request import CommandFlattenCommandsRequest
from osbtk.models.api.command.command_map_commands_request import CommandMapCommandsRequest
from osbtk.models.api.command.command_merge_commands_request import CommandMergeCommandsRequest
from osbtk.models.api.command.command_parameter_create_request import CommandParameterCreateRequest
from osbtk.models.api.command.command_quantize_commands_request import CommandQuantizeCommandsRequest
from osbtk.models.api.command.command_randomize_commands_request import CommandRandomizeCommandsRequest
from osbtk.models.api.command.command_remove_commands_request import CommandRemoveCommandsRequest
from osbtk.models.api.command.command_reverse_commands_request import CommandReverseCommandsRequest
from osbtk.models.api.command.command_scalar_create_request import CommandScalarCreateRequest
from osbtk.models.api.command.command_scale_commands_request import CommandScaleCommandsRequest
from osbtk.models.api.command.command_select_commands_request import CommandSelectCommandsRequest
from osbtk.models.api.command.command_set_easing_request import CommandSetEasingRequest
from osbtk.models.api.command.command_shift_commands_request import CommandShiftCommandsRequest
from osbtk.models.api.command.command_split_commands_request import CommandSplitCommandsRequest
from osbtk.models.command.command_value import CommandValue
from osbtk.models.api.command.command_vector_create_request import CommandVectorCreateRequest
from osbtk.models.easing.easing_value import EasingValue
from osbtk.models.keyframe.flatten_mode import FlattenMode
from osbtk.models.api.core.helper_request import HelperRequest
from osbtk.models.command.parameter_type import ParameterType
from osbtk.models.command.storyboard_command import StoryboardCommand
from osbtk.models.command.storyboard_command_kind import StoryboardCommandKind
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import CommandAlignCommandsOptions, CommandApplyBezierOptions, CommandApplyEasingOptions, CommandColorCreateOptions, CommandCreateOptions, CommandDuplicateCommandsOptions, CommandFilterCommandsOptions, CommandFlattenCommandsOptions, CommandMapCommandsOptions, CommandMergeCommandsOptions, CommandParameterCreateOptions, CommandQuantizeCommandsOptions, CommandRandomizeCommandsOptions, CommandRemoveCommandsOptions, CommandReverseCommandsOptions, CommandScalarCreateOptions, CommandScaleCommandsOptions, CommandSelectCommandsOptions, CommandSetEasingOptions, CommandShiftCommandsOptions, CommandSplitCommandsOptions, CommandVectorCreateOptions, HelperOptions, to_kwargs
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
    def align_commands(cls, commands: List[StoryboardCommand], *, beat: Optional[float] = None, offset: Optional[float] = None, subdivision: Optional[int] = None, valueStep: Optional[float] = None) -> List[StoryboardCommand]:
        """Snap command times to a beat grid and quantize scalar values to a step.

        Args:
            commands: The input commands.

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
    def apply_bezier(cls, commands: List[StoryboardCommand], kind: StoryboardCommandKind, x1: float, y1: float, x2: float, y2: float) -> List[StoryboardCommand]:
        """Re-ease command spans using a cubic-bezier control curve.

        Args:
            commands: The input commands.
            kind: The command kind.
            x1: The cubic-bezier x1 control point.
            y1: The cubic-bezier y1 control point.
            x2: The cubic-bezier x2 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The command list re-eased with the cubic-bezier curve
        """
        ...

    @overload
    @classmethod
    def apply_bezier(cls, commands: List[StoryboardCommand], kind: StoryboardCommandKind, x1: float, y1: float, x2: float, y2: float, *, samples: Optional[int] = None) -> List[StoryboardCommand]:
        """Re-ease command spans using a cubic-bezier control curve.

        Args:
            commands: The input commands.
            kind: The command kind.
            x1: The cubic-bezier x1 control point.
            y1: The cubic-bezier y1 control point.
            x2: The cubic-bezier x2 control point.
            y2: The cubic-bezier y2 control point.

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
    def apply_easing(cls, commands: List[StoryboardCommand], kind: StoryboardCommandKind, easing: Union[OsbEasing, CubicBezierEasing, Easing]) -> List[StoryboardCommand]:
        """Re-ease command spans using the requested easing function.

        Args:
            commands: The input commands.
            kind: The command kind.
            easing: The easing function.

        Returns:
            The command list re-eased across the requested spans
        """
        ...

    @overload
    @classmethod
    def apply_easing(cls, commands: List[StoryboardCommand], kind: StoryboardCommandKind, easing: Union[OsbEasing, CubicBezierEasing, Easing], *, samples: Optional[int] = None) -> List[StoryboardCommand]:
        """Re-ease command spans using the requested easing function.

        Args:
            commands: The input commands.
            kind: The command kind.
            easing: The easing function.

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
    def create_anchor(cls, time: float, anchor: Vector2) -> StoryboardCommand:
        """Build an `anchor` command from start and end anchor offsets.

        Args:
            time: The command start time in milliseconds.
            anchor: The start field of CommandVectorCreateRequest.

        Returns:
            The new `anchor` command
        """
        ...

    @overload
    @classmethod
    def create_anchor(cls, startTime: float, endTime: float, startAnchor: Vector2, endAnchor: Vector2) -> StoryboardCommand:
        """Build an `anchor` command from start and end anchor offsets.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startAnchor: The start field of CommandVectorCreateRequest.
            endAnchor: The end field of CommandVectorCreateRequest.

        Returns:
            The new `anchor` command
        """
        ...

    @overload
    @classmethod
    def create_anchor(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startAnchor: Vector2, endAnchor: Vector2) -> StoryboardCommand:
        """Build an `anchor` command from start and end anchor offsets.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startAnchor: The start field of CommandVectorCreateRequest.
            endAnchor: The end field of CommandVectorCreateRequest.

        Returns:
            The new `anchor` command
        """
        ...

    @overload
    @classmethod
    def create_anchor(cls, options: CommandVectorCreateOptions) -> StoryboardCommand:
        """Build an `anchor` command from start and end anchor offsets.

        Args:
            options: A request to build a vector command (move, scaleVec, anchor).

        Returns:
            The new `anchor` command
        """
        ...

    @classmethod
    def create_anchor(cls, *args: object, **kwargs: object) -> StoryboardCommand:
        """Build an `anchor` command from start and end anchor offsets.

        Returns:
            The new `anchor` command
        """
        if len(args) == 1 and isinstance(args[0], CommandVectorCreateOptions):
            options = args[0]
        elif len(args) == 2:
            options = CommandVectorCreateOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = CommandVectorCreateOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = CommandVectorCreateOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = CommandVectorCreateOptions(**kwargs)
        else:
            raise TypeError("create_anchor: unsupported arguments")
        return CommandAPI(cls._configuration()).create_anchor(CommandVectorCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color(cls, time: float, color: Color4) -> StoryboardCommand:
        """Build a `color` command from start and end RGB colors.

        Args:
            time: The command start time in milliseconds.
            color: The start field of CommandColorCreateRequest.

        Returns:
            The new `color` command
        """
        ...

    @overload
    @classmethod
    def create_color(cls, startTime: float, endTime: float, startColor: Color4, endColor: Color4) -> StoryboardCommand:
        """Build a `color` command from start and end RGB colors.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startColor: The start field of CommandColorCreateRequest.
            endColor: The end field of CommandColorCreateRequest.

        Returns:
            The new `color` command
        """
        ...

    @overload
    @classmethod
    def create_color(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startColor: Color4, endColor: Color4) -> StoryboardCommand:
        """Build a `color` command from start and end RGB colors.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startColor: The start field of CommandColorCreateRequest.
            endColor: The end field of CommandColorCreateRequest.

        Returns:
            The new `color` command
        """
        ...

    @overload
    @classmethod
    def create_color(cls, options: CommandColorCreateOptions) -> StoryboardCommand:
        """Build a `color` command from start and end RGB colors.

        Args:
            options: A request to build a color command (color, colorHsb).

        Returns:
            The new `color` command
        """
        ...

    @classmethod
    def create_color(cls, *args: object, **kwargs: object) -> StoryboardCommand:
        """Build a `color` command from start and end RGB colors.

        Returns:
            The new `color` command
        """
        if len(args) == 1 and isinstance(args[0], CommandColorCreateOptions):
            options = args[0]
        elif len(args) == 2:
            options = CommandColorCreateOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = CommandColorCreateOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = CommandColorCreateOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = CommandColorCreateOptions(**kwargs)
        else:
            raise TypeError("create_color: unsupported arguments")
        return CommandAPI(cls._configuration()).create_color(CommandColorCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color_hsb(cls, time: float, color: Color4) -> StoryboardCommand:
        """Build a `colorHsb` command from start and end HSB colors.

        Args:
            time: The command start time in milliseconds.
            color: The start field of CommandColorCreateRequest.

        Returns:
            The new `colorHsb` command
        """
        ...

    @overload
    @classmethod
    def create_color_hsb(cls, startTime: float, endTime: float, startColor: Color4, endColor: Color4) -> StoryboardCommand:
        """Build a `colorHsb` command from start and end HSB colors.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startColor: The start field of CommandColorCreateRequest.
            endColor: The end field of CommandColorCreateRequest.

        Returns:
            The new `colorHsb` command
        """
        ...

    @overload
    @classmethod
    def create_color_hsb(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startColor: Color4, endColor: Color4) -> StoryboardCommand:
        """Build a `colorHsb` command from start and end HSB colors.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startColor: The start field of CommandColorCreateRequest.
            endColor: The end field of CommandColorCreateRequest.

        Returns:
            The new `colorHsb` command
        """
        ...

    @overload
    @classmethod
    def create_color_hsb(cls, options: CommandColorCreateOptions) -> StoryboardCommand:
        """Build a `colorHsb` command from start and end HSB colors.

        Args:
            options: A request to build a color command (color, colorHsb).

        Returns:
            The new `colorHsb` command
        """
        ...

    @classmethod
    def create_color_hsb(cls, *args: object, **kwargs: object) -> StoryboardCommand:
        """Build a `colorHsb` command from start and end HSB colors.

        Returns:
            The new `colorHsb` command
        """
        if len(args) == 1 and isinstance(args[0], CommandColorCreateOptions):
            options = args[0]
        elif len(args) == 2:
            options = CommandColorCreateOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = CommandColorCreateOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = CommandColorCreateOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = CommandColorCreateOptions(**kwargs)
        else:
            raise TypeError("create_color_hsb: unsupported arguments")
        return CommandAPI(cls._configuration()).create_color_hsb(CommandColorCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_command(cls, kind: StoryboardCommandKind, time: float, value: CommandValue) -> StoryboardCommand:
        """Build a storyboard command of any kind from typed start and end values.

        Args:
            kind: The command kind.
            time: The command start time in milliseconds.
            value: The value at the start time.

        Returns:
            The new command
        """
        ...

    @overload
    @classmethod
    def create_command(cls, kind: StoryboardCommandKind, startTime: float, endTime: float, startValue: CommandValue, endValue: CommandValue) -> StoryboardCommand:
        """Build a storyboard command of any kind from typed start and end values.

        Args:
            kind: The command kind.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startValue: The value at the start time.
            endValue: The value at the end time; defaults to `start`.

        Returns:
            The new command
        """
        ...

    @overload
    @classmethod
    def create_command(cls, kind: StoryboardCommandKind, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startValue: CommandValue, endValue: CommandValue) -> StoryboardCommand:
        """Build a storyboard command of any kind from typed start and end values.

        Args:
            kind: The command kind.
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startValue: The value at the start time.
            endValue: The value at the end time; defaults to `start`.

        Returns:
            The new command
        """
        ...

    @overload
    @classmethod
    def create_command(cls, options: CommandCreateOptions) -> StoryboardCommand:
        """Build a storyboard command of any kind from typed start and end values.

        Args:
            options: A request to build a command of any kind from typed endpoint values.

        Returns:
            The new command
        """
        ...

    @classmethod
    def create_command(cls, *args: object, **kwargs: object) -> StoryboardCommand:
        """Build a storyboard command of any kind from typed start and end values.

        Returns:
            The new command
        """
        if len(args) == 1 and isinstance(args[0], CommandCreateOptions):
            options = args[0]
        elif len(args) == 3:
            options = CommandCreateOptions(kind=args[0], startTime=args[1], endTime=args[1], start=args[2], end=args[2])
        elif len(args) == 5:
            options = CommandCreateOptions(kind=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif len(args) == 6:
            options = CommandCreateOptions(kind=args[0], easing=args[1], startTime=args[2], endTime=args[3], start=args[4], end=args[5])
        elif not args:
            options = CommandCreateOptions(**kwargs)
        else:
            raise TypeError("create_command: unsupported arguments")
        return CommandAPI(cls._configuration()).create_command(CommandCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_fade(cls, time: float, fade: float) -> StoryboardCommand:
        """Build a `fade` command from start and end opacities.

        Args:
            time: The command start time in milliseconds.
            fade: The start field of CommandScalarCreateRequest.

        Returns:
            The new `fade` command
        """
        ...

    @overload
    @classmethod
    def create_fade(cls, startTime: float, endTime: float, startFade: float, endFade: float) -> StoryboardCommand:
        """Build a `fade` command from start and end opacities.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startFade: The start field of CommandScalarCreateRequest.
            endFade: The end field of CommandScalarCreateRequest.

        Returns:
            The new `fade` command
        """
        ...

    @overload
    @classmethod
    def create_fade(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startFade: float, endFade: float) -> StoryboardCommand:
        """Build a `fade` command from start and end opacities.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startFade: The start field of CommandScalarCreateRequest.
            endFade: The end field of CommandScalarCreateRequest.

        Returns:
            The new `fade` command
        """
        ...

    @overload
    @classmethod
    def create_fade(cls, options: CommandScalarCreateOptions) -> StoryboardCommand:
        """Build a `fade` command from start and end opacities.

        Args:
            options: A request to build a scalar command (moveX, moveY, scale, rotate, fade).

        Returns:
            The new `fade` command
        """
        ...

    @classmethod
    def create_fade(cls, *args: object, **kwargs: object) -> StoryboardCommand:
        """Build a `fade` command from start and end opacities.

        Returns:
            The new `fade` command
        """
        if len(args) == 1 and isinstance(args[0], CommandScalarCreateOptions):
            options = args[0]
        elif len(args) == 2:
            options = CommandScalarCreateOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = CommandScalarCreateOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = CommandScalarCreateOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = CommandScalarCreateOptions(**kwargs)
        else:
            raise TypeError("create_fade: unsupported arguments")
        return CommandAPI(cls._configuration()).create_fade(CommandScalarCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_move(cls, time: float, position: Vector2) -> StoryboardCommand:
        """Build a `move` command from start and end positions.

        Args:
            time: The command start time in milliseconds.
            position: The start field of CommandVectorCreateRequest.

        Returns:
            The new `move` command
        """
        ...

    @overload
    @classmethod
    def create_move(cls, startTime: float, endTime: float, startPosition: Vector2, endPosition: Vector2) -> StoryboardCommand:
        """Build a `move` command from start and end positions.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startPosition: The start field of CommandVectorCreateRequest.
            endPosition: The end field of CommandVectorCreateRequest.

        Returns:
            The new `move` command
        """
        ...

    @overload
    @classmethod
    def create_move(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startPosition: Vector2, endPosition: Vector2) -> StoryboardCommand:
        """Build a `move` command from start and end positions.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startPosition: The start field of CommandVectorCreateRequest.
            endPosition: The end field of CommandVectorCreateRequest.

        Returns:
            The new `move` command
        """
        ...

    @overload
    @classmethod
    def create_move(cls, options: CommandVectorCreateOptions) -> StoryboardCommand:
        """Build a `move` command from start and end positions.

        Args:
            options: A request to build a vector command (move, scaleVec, anchor).

        Returns:
            The new `move` command
        """
        ...

    @classmethod
    def create_move(cls, *args: object, **kwargs: object) -> StoryboardCommand:
        """Build a `move` command from start and end positions.

        Returns:
            The new `move` command
        """
        if len(args) == 1 and isinstance(args[0], CommandVectorCreateOptions):
            options = args[0]
        elif len(args) == 2:
            options = CommandVectorCreateOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = CommandVectorCreateOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = CommandVectorCreateOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = CommandVectorCreateOptions(**kwargs)
        else:
            raise TypeError("create_move: unsupported arguments")
        return CommandAPI(cls._configuration()).create_move(CommandVectorCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_move_x(cls, time: float, x: float) -> StoryboardCommand:
        """Build a `moveX` command from start and end X positions.

        Args:
            time: The command start time in milliseconds.
            x: The start field of CommandScalarCreateRequest.

        Returns:
            The new `moveX` command
        """
        ...

    @overload
    @classmethod
    def create_move_x(cls, startTime: float, endTime: float, startX: float, endX: float) -> StoryboardCommand:
        """Build a `moveX` command from start and end X positions.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startX: The start field of CommandScalarCreateRequest.
            endX: The end field of CommandScalarCreateRequest.

        Returns:
            The new `moveX` command
        """
        ...

    @overload
    @classmethod
    def create_move_x(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startX: float, endX: float) -> StoryboardCommand:
        """Build a `moveX` command from start and end X positions.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startX: The start field of CommandScalarCreateRequest.
            endX: The end field of CommandScalarCreateRequest.

        Returns:
            The new `moveX` command
        """
        ...

    @overload
    @classmethod
    def create_move_x(cls, options: CommandScalarCreateOptions) -> StoryboardCommand:
        """Build a `moveX` command from start and end X positions.

        Args:
            options: A request to build a scalar command (moveX, moveY, scale, rotate, fade).

        Returns:
            The new `moveX` command
        """
        ...

    @classmethod
    def create_move_x(cls, *args: object, **kwargs: object) -> StoryboardCommand:
        """Build a `moveX` command from start and end X positions.

        Returns:
            The new `moveX` command
        """
        if len(args) == 1 and isinstance(args[0], CommandScalarCreateOptions):
            options = args[0]
        elif len(args) == 2:
            options = CommandScalarCreateOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = CommandScalarCreateOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = CommandScalarCreateOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = CommandScalarCreateOptions(**kwargs)
        else:
            raise TypeError("create_move_x: unsupported arguments")
        return CommandAPI(cls._configuration()).create_move_x(CommandScalarCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_move_y(cls, time: float, y: float) -> StoryboardCommand:
        """Build a `moveY` command from start and end Y positions.

        Args:
            time: The command start time in milliseconds.
            y: The start field of CommandScalarCreateRequest.

        Returns:
            The new `moveY` command
        """
        ...

    @overload
    @classmethod
    def create_move_y(cls, startTime: float, endTime: float, startY: float, endY: float) -> StoryboardCommand:
        """Build a `moveY` command from start and end Y positions.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startY: The start field of CommandScalarCreateRequest.
            endY: The end field of CommandScalarCreateRequest.

        Returns:
            The new `moveY` command
        """
        ...

    @overload
    @classmethod
    def create_move_y(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startY: float, endY: float) -> StoryboardCommand:
        """Build a `moveY` command from start and end Y positions.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startY: The start field of CommandScalarCreateRequest.
            endY: The end field of CommandScalarCreateRequest.

        Returns:
            The new `moveY` command
        """
        ...

    @overload
    @classmethod
    def create_move_y(cls, options: CommandScalarCreateOptions) -> StoryboardCommand:
        """Build a `moveY` command from start and end Y positions.

        Args:
            options: A request to build a scalar command (moveX, moveY, scale, rotate, fade).

        Returns:
            The new `moveY` command
        """
        ...

    @classmethod
    def create_move_y(cls, *args: object, **kwargs: object) -> StoryboardCommand:
        """Build a `moveY` command from start and end Y positions.

        Returns:
            The new `moveY` command
        """
        if len(args) == 1 and isinstance(args[0], CommandScalarCreateOptions):
            options = args[0]
        elif len(args) == 2:
            options = CommandScalarCreateOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = CommandScalarCreateOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = CommandScalarCreateOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = CommandScalarCreateOptions(**kwargs)
        else:
            raise TypeError("create_move_y: unsupported arguments")
        return CommandAPI(cls._configuration()).create_move_y(CommandScalarCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_parameter(cls, time: float, parameter: ParameterType) -> StoryboardCommand:
        """Build a `parameter` command (additive, flipH or flipV) over a time range.

        Args:
            time: The command start time in milliseconds.
            parameter: The parameter to apply.

        Returns:
            The new parameter command
        """
        ...

    @overload
    @classmethod
    def create_parameter(cls, startTime: float, endTime: float, parameter: ParameterType) -> StoryboardCommand:
        """Build a `parameter` command (additive, flipH or flipV) over a time range.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            parameter: The parameter to apply.

        Returns:
            The new parameter command
        """
        ...

    @overload
    @classmethod
    def create_parameter(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, parameter: ParameterType) -> StoryboardCommand:
        """Build a `parameter` command (additive, flipH or flipV) over a time range.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            parameter: The parameter to apply.

        Returns:
            The new parameter command
        """
        ...

    @overload
    @classmethod
    def create_parameter(cls, options: CommandParameterCreateOptions) -> StoryboardCommand:
        """Build a `parameter` command (additive, flipH or flipV) over a time range.

        Args:
            options: A request to build a parameter command (additive, flipH, flipV).

        Returns:
            The new parameter command
        """
        ...

    @classmethod
    def create_parameter(cls, *args: object, **kwargs: object) -> StoryboardCommand:
        """Build a `parameter` command (additive, flipH or flipV) over a time range.

        Returns:
            The new parameter command
        """
        if len(args) == 1 and isinstance(args[0], CommandParameterCreateOptions):
            options = args[0]
        elif len(args) == 2:
            options = CommandParameterCreateOptions(startTime=args[0], endTime=args[0], parameter=args[1])
        elif len(args) == 3:
            options = CommandParameterCreateOptions(startTime=args[0], endTime=args[1], parameter=args[2])
        elif len(args) == 4:
            options = CommandParameterCreateOptions(easing=args[0], startTime=args[1], endTime=args[2], parameter=args[3])
        elif not args:
            options = CommandParameterCreateOptions(**kwargs)
        else:
            raise TypeError("create_parameter: unsupported arguments")
        return CommandAPI(cls._configuration()).create_parameter(CommandParameterCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_rotate(cls, time: float, rotation: float) -> StoryboardCommand:
        """Build a `rotate` command from start and end rotations in radians.

        Args:
            time: The command start time in milliseconds.
            rotation: The start field of CommandScalarCreateRequest.

        Returns:
            The new `rotate` command
        """
        ...

    @overload
    @classmethod
    def create_rotate(cls, startTime: float, endTime: float, startRotation: float, endRotation: float) -> StoryboardCommand:
        """Build a `rotate` command from start and end rotations in radians.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startRotation: The start field of CommandScalarCreateRequest.
            endRotation: The end field of CommandScalarCreateRequest.

        Returns:
            The new `rotate` command
        """
        ...

    @overload
    @classmethod
    def create_rotate(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startRotation: float, endRotation: float) -> StoryboardCommand:
        """Build a `rotate` command from start and end rotations in radians.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startRotation: The start field of CommandScalarCreateRequest.
            endRotation: The end field of CommandScalarCreateRequest.

        Returns:
            The new `rotate` command
        """
        ...

    @overload
    @classmethod
    def create_rotate(cls, options: CommandScalarCreateOptions) -> StoryboardCommand:
        """Build a `rotate` command from start and end rotations in radians.

        Args:
            options: A request to build a scalar command (moveX, moveY, scale, rotate, fade).

        Returns:
            The new `rotate` command
        """
        ...

    @classmethod
    def create_rotate(cls, *args: object, **kwargs: object) -> StoryboardCommand:
        """Build a `rotate` command from start and end rotations in radians.

        Returns:
            The new `rotate` command
        """
        if len(args) == 1 and isinstance(args[0], CommandScalarCreateOptions):
            options = args[0]
        elif len(args) == 2:
            options = CommandScalarCreateOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = CommandScalarCreateOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = CommandScalarCreateOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = CommandScalarCreateOptions(**kwargs)
        else:
            raise TypeError("create_rotate: unsupported arguments")
        return CommandAPI(cls._configuration()).create_rotate(CommandScalarCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_scale(cls, time: float, scale: float) -> StoryboardCommand:
        """Build a uniform `scale` command from start and end scales.

        Args:
            time: The command start time in milliseconds.
            scale: The start field of CommandScalarCreateRequest.

        Returns:
            The new `scale` command
        """
        ...

    @overload
    @classmethod
    def create_scale(cls, startTime: float, endTime: float, startScale: float, endScale: float) -> StoryboardCommand:
        """Build a uniform `scale` command from start and end scales.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startScale: The start field of CommandScalarCreateRequest.
            endScale: The end field of CommandScalarCreateRequest.

        Returns:
            The new `scale` command
        """
        ...

    @overload
    @classmethod
    def create_scale(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startScale: float, endScale: float) -> StoryboardCommand:
        """Build a uniform `scale` command from start and end scales.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startScale: The start field of CommandScalarCreateRequest.
            endScale: The end field of CommandScalarCreateRequest.

        Returns:
            The new `scale` command
        """
        ...

    @overload
    @classmethod
    def create_scale(cls, options: CommandScalarCreateOptions) -> StoryboardCommand:
        """Build a uniform `scale` command from start and end scales.

        Args:
            options: A request to build a scalar command (moveX, moveY, scale, rotate, fade).

        Returns:
            The new `scale` command
        """
        ...

    @classmethod
    def create_scale(cls, *args: object, **kwargs: object) -> StoryboardCommand:
        """Build a uniform `scale` command from start and end scales.

        Returns:
            The new `scale` command
        """
        if len(args) == 1 and isinstance(args[0], CommandScalarCreateOptions):
            options = args[0]
        elif len(args) == 2:
            options = CommandScalarCreateOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = CommandScalarCreateOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = CommandScalarCreateOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = CommandScalarCreateOptions(**kwargs)
        else:
            raise TypeError("create_scale: unsupported arguments")
        return CommandAPI(cls._configuration()).create_scale(CommandScalarCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_scale_vec(cls, time: float, scale: Vector2) -> StoryboardCommand:
        """Build a `scaleVec` command from start and end per-axis scales.

        Args:
            time: The command start time in milliseconds.
            scale: The start field of CommandVectorCreateRequest.

        Returns:
            The new `scaleVec` command
        """
        ...

    @overload
    @classmethod
    def create_scale_vec(cls, startTime: float, endTime: float, startScale: Vector2, endScale: Vector2) -> StoryboardCommand:
        """Build a `scaleVec` command from start and end per-axis scales.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startScale: The start field of CommandVectorCreateRequest.
            endScale: The end field of CommandVectorCreateRequest.

        Returns:
            The new `scaleVec` command
        """
        ...

    @overload
    @classmethod
    def create_scale_vec(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startScale: Vector2, endScale: Vector2) -> StoryboardCommand:
        """Build a `scaleVec` command from start and end per-axis scales.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds; defaults to `startTime`.
            startScale: The start field of CommandVectorCreateRequest.
            endScale: The end field of CommandVectorCreateRequest.

        Returns:
            The new `scaleVec` command
        """
        ...

    @overload
    @classmethod
    def create_scale_vec(cls, options: CommandVectorCreateOptions) -> StoryboardCommand:
        """Build a `scaleVec` command from start and end per-axis scales.

        Args:
            options: A request to build a vector command (move, scaleVec, anchor).

        Returns:
            The new `scaleVec` command
        """
        ...

    @classmethod
    def create_scale_vec(cls, *args: object, **kwargs: object) -> StoryboardCommand:
        """Build a `scaleVec` command from start and end per-axis scales.

        Returns:
            The new `scaleVec` command
        """
        if len(args) == 1 and isinstance(args[0], CommandVectorCreateOptions):
            options = args[0]
        elif len(args) == 2:
            options = CommandVectorCreateOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = CommandVectorCreateOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = CommandVectorCreateOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = CommandVectorCreateOptions(**kwargs)
        else:
            raise TypeError("create_scale_vec: unsupported arguments")
        return CommandAPI(cls._configuration()).create_scale_vec(CommandVectorCreateRequest(**to_kwargs(options)))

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
    def duplicate_commands(cls, commands: List[StoryboardCommand], *, count: Optional[int] = None, offset: Optional[float] = None) -> List[StoryboardCommand]:
        """Clone a command set several times, shifting each copy by an offset in milliseconds.

        Args:
            commands: The input commands.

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
    def filter_commands(cls, commands: List[StoryboardCommand], *, end: Optional[float] = None, kind: Optional[StoryboardCommandKind] = None, start: Optional[float] = None) -> List[StoryboardCommand]:
        """Keep only commands matching the kind or time range.

        Args:
            commands: The input commands.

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
    def flatten_commands(cls, commands: List[StoryboardCommand], *, kind: Optional[StoryboardCommandKind] = None, mode: Optional[FlattenMode] = None, value: Optional[float] = None) -> List[StoryboardCommand]:
        """Collapse commands to a single constant span using the chosen flatten mode.

        Args:
            commands: The input commands.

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
    def map_commands(cls, commands: List[StoryboardCommand], *, valueOffset: Optional[float] = None, valueScale: Optional[float] = None) -> List[StoryboardCommand]:
        """Map scalar command values through a scale and offset transform.

        Args:
            commands: The input commands.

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
    def merge_commands(cls, commands: List[StoryboardCommand], *, tolerance: Optional[float] = None) -> List[StoryboardCommand]:
        """Merge adjacent continuous commands of the same kind within a tolerance.

        Args:
            commands: The input commands.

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
    def quantize_commands(cls, commands: List[StoryboardCommand], *, timeStep: Optional[float] = None, valueStep: Optional[float] = None) -> List[StoryboardCommand]:
        """Round command times and scalar values to the requested steps.

        Args:
            commands: The input commands.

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
    def randomize_commands(cls, commands: List[StoryboardCommand], *, max: Optional[float] = None, min: Optional[float] = None, seed: Optional[int] = None) -> List[StoryboardCommand]:
        """Add seeded jitter to command endpoint values within a range.

        Args:
            commands: The input commands.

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
    def remove_commands(cls, commands: List[StoryboardCommand], *, end: Optional[float] = None, kind: Optional[StoryboardCommandKind] = None, start: Optional[float] = None) -> List[StoryboardCommand]:
        """Remove commands matching the kind or time range.

        Args:
            commands: The input commands.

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
    def reverse_commands(cls, commands: List[StoryboardCommand], start: float, end: float) -> List[StoryboardCommand]:
        """Reverse command order and values in time about a span.

        Args:
            commands: The input commands.
            start: The range start.
            end: The range end.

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
    def scale_commands(cls, commands: List[StoryboardCommand], factor: float, *, anchor: Optional[float] = None) -> List[StoryboardCommand]:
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
    def select_commands(cls, commands: List[StoryboardCommand], *, end: Optional[float] = None, kind: Optional[StoryboardCommandKind] = None, start: Optional[float] = None) -> List[StoryboardCommand]:
        """Select commands matching a kind and/or time range without mutating the input.

        Args:
            commands: The input commands.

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
    def split_commands(cls, commands: List[StoryboardCommand], at: float) -> List[StoryboardCommand]:
        """Split commands spanning a time into two linear pieces.

        Args:
            commands: The input commands.
            at: The split time.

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
