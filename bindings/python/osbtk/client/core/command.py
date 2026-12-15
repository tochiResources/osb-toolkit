from __future__ import annotations

from ...api.command_api import CommandAPI
from ...models.command_helper_request import CommandHelperRequest
from ...models.easing import Easing
from ...models.helper_request import HelperRequest
from ...models.storyboard_command import StoryboardCommand
from ...models.storyboard_command_kind import StoryboardCommandKind
from ..options import CommandHelperOptions, HelperOptions, to_kwargs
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
    def align_commands(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.alignCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    @overload
    def align_commands(self, options: CommandHelperOptions) -> Any:
        """The Command.alignCommands helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.alignCommands helper result
        """
        ...

    def align_commands(self, *args: object, **kwargs: object) -> Any:
        """The Command.alignCommands helper result

        Returns:
            The Command.alignCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.align_commands(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.applyBezier helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    @overload
    def apply_bezier(self, options: CommandHelperOptions) -> Any:
        """The Command.applyBezier helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.applyBezier helper result
        """
        ...

    def apply_bezier(self, *args: object, **kwargs: object) -> Any:
        """The Command.applyBezier helper result

        Returns:
            The Command.applyBezier helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.apply_bezier(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def apply_easing(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.applyEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    @overload
    def apply_easing(self, options: CommandHelperOptions) -> Any:
        """The Command.applyEasing helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.applyEasing helper result
        """
        ...

    def apply_easing(self, *args: object, **kwargs: object) -> Any:
        """The Command.applyEasing helper result

        Returns:
            The Command.applyEasing helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.apply_easing(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def call(self, name: str) -> Any:
        """The command helper result

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The command helper result
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """The command helper result

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The command helper result
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """The command helper result

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The command helper result
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """The command helper result

        Returns:
            The command helper result
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    @overload
    def duplicate_commands(self, options: CommandHelperOptions) -> Any:
        """The Command.duplicateCommands helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.duplicateCommands helper result
        """
        ...

    def duplicate_commands(self, *args: object, **kwargs: object) -> Any:
        """The Command.duplicateCommands helper result

        Returns:
            The Command.duplicateCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.duplicate_commands(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def filter_commands(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.filterCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    @overload
    def filter_commands(self, options: CommandHelperOptions) -> Any:
        """The Command.filterCommands helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.filterCommands helper result
        """
        ...

    def filter_commands(self, *args: object, **kwargs: object) -> Any:
        """The Command.filterCommands helper result

        Returns:
            The Command.filterCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.filter_commands(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.flattenCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    @overload
    def flatten_commands(self, options: CommandHelperOptions) -> Any:
        """The Command.flattenCommands helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.flattenCommands helper result
        """
        ...

    def flatten_commands(self, *args: object, **kwargs: object) -> Any:
        """The Command.flattenCommands helper result

        Returns:
            The Command.flattenCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.flatten_commands(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def map_commands(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.mapCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    @overload
    def map_commands(self, options: CommandHelperOptions) -> Any:
        """The Command.mapCommands helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.mapCommands helper result
        """
        ...

    def map_commands(self, *args: object, **kwargs: object) -> Any:
        """The Command.mapCommands helper result

        Returns:
            The Command.mapCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.map_commands(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def merge_commands(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.mergeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    @overload
    def merge_commands(self, options: CommandHelperOptions) -> Any:
        """The Command.mergeCommands helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.mergeCommands helper result
        """
        ...

    def merge_commands(self, *args: object, **kwargs: object) -> Any:
        """The Command.mergeCommands helper result

        Returns:
            The Command.mergeCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.merge_commands(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    @overload
    def quantize_commands(self, options: CommandHelperOptions) -> Any:
        """The Command.quantizeCommands helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.quantizeCommands helper result
        """
        ...

    def quantize_commands(self, *args: object, **kwargs: object) -> Any:
        """The Command.quantizeCommands helper result

        Returns:
            The Command.quantizeCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.quantize_commands(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    @overload
    def randomize_commands(self, options: CommandHelperOptions) -> Any:
        """The Command.randomizeCommands helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.randomizeCommands helper result
        """
        ...

    def randomize_commands(self, *args: object, **kwargs: object) -> Any:
        """The Command.randomizeCommands helper result

        Returns:
            The Command.randomizeCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.randomize_commands(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def remove_commands(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.removeCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    @overload
    def remove_commands(self, options: CommandHelperOptions) -> Any:
        """The Command.removeCommands helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.removeCommands helper result
        """
        ...

    def remove_commands(self, *args: object, **kwargs: object) -> Any:
        """The Command.removeCommands helper result

        Returns:
            The Command.removeCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.remove_commands(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.reverseCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    @overload
    def reverse_commands(self, options: CommandHelperOptions) -> Any:
        """The Command.reverseCommands helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.reverseCommands helper result
        """
        ...

    def reverse_commands(self, *args: object, **kwargs: object) -> Any:
        """The Command.reverseCommands helper result

        Returns:
            The Command.reverseCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.reverse_commands(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def scale_commands(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.scaleCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    @overload
    def scale_commands(self, options: CommandHelperOptions) -> Any:
        """The Command.scaleCommands helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.scaleCommands helper result
        """
        ...

    def scale_commands(self, *args: object, **kwargs: object) -> Any:
        """The Command.scaleCommands helper result

        Returns:
            The Command.scaleCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.scale_commands(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def select_commands(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.selectCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    @overload
    def select_commands(self, options: CommandHelperOptions) -> Any:
        """The Command.selectCommands helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.selectCommands helper result
        """
        ...

    def select_commands(self, *args: object, **kwargs: object) -> Any:
        """The Command.selectCommands helper result

        Returns:
            The Command.selectCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.select_commands(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def set_easing(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.setEasing helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.setEasing helper result
        """
        ...

    @overload
    def set_easing(self, options: CommandHelperOptions) -> Any:
        """The Command.setEasing helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.setEasing helper result
        """
        ...

    def set_easing(self, *args: object, **kwargs: object) -> Any:
        """The Command.setEasing helper result

        Returns:
            The Command.setEasing helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.set_easing(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def shift_commands(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.shiftCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    @overload
    def shift_commands(self, options: CommandHelperOptions) -> Any:
        """The Command.shiftCommands helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.shiftCommands helper result
        """
        ...

    def shift_commands(self, *args: object, **kwargs: object) -> Any:
        """The Command.shiftCommands helper result

        Returns:
            The Command.shiftCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.shift_commands(CommandHelperRequest(**to_kwargs(options))).value

    @overload
    def split_commands(self, commands: List[StoryboardCommand]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, commands: List[StoryboardCommand], anchor: Optional[float], at: Optional[float], beat: Optional[float], count: Optional[int], delta: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], mode: Optional[str], offset: Optional[float], samples: Optional[int], seed: Optional[int], start: Optional[float], subdivision: Optional[int], timeStep: Optional[float], tolerance: Optional[float], valueOffset: Optional[float], valueScale: Optional[float], valueStep: Optional[float], x1: Optional[float], x2: Optional[float], y1: Optional[float], y2: Optional[float]) -> Any:
        """The Command.splitCommands helper result

        Args:
            commands: The input commands.
            anchor: The scaling anchor time.
            at: The split time.
            beat: The alignment beat duration.
            count: The duplication count.
            delta: The shift delta.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            mode: The flatten mode.
            offset: The duplication time offset.
            samples: The easing sample count.
            seed: The randomization seed.
            start: The range start time.
            subdivision: The alignment subdivision.
            timeStep: The quantize time step.
            tolerance: The merge tolerance.
            valueOffset: The value offset for mapCommands.
            valueScale: The value scale for mapCommands.
            valueStep: The alignment/quantize value step.
            x1: The cubic-bezier x1 control point.
            x2: The cubic-bezier x2 control point.
            y1: The cubic-bezier y1 control point.
            y2: The cubic-bezier y2 control point.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    @overload
    def split_commands(self, options: CommandHelperOptions) -> Any:
        """The Command.splitCommands helper result

        Args:
            options: A 2D command helper's typed input.

        Returns:
            The Command.splitCommands helper result
        """
        ...

    def split_commands(self, *args: object, **kwargs: object) -> Any:
        """The Command.splitCommands helper result

        Returns:
            The Command.splitCommands helper result
        """
        options = args[0] if args and isinstance(args[0], CommandHelperOptions) else CommandHelperOptions(*args, **kwargs)
        return self._api.split_commands(CommandHelperRequest(**to_kwargs(options))).value
