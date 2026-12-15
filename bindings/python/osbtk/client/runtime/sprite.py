from __future__ import annotations

from ...api.sprite_api import SpriteAPI
from ...models.box2 import Box2
from ...models.color4 import Color4
from ...models.command_request import CommandRequest
from ...models.command_value import CommandValue
from ...models.easing import Easing
from ...models.export_settings_input import ExportSettingsInput
from ...models.handle_request import HandleRequest
from ...models.osb_origin import OsbOrigin
from ...models.parameter_type import ParameterType
from ...models.sprite_bounds_request import SpriteBoundsRequest
from ...models.sprite_clear_commands_request import SpriteClearCommandsRequest
from ...models.sprite_clear_request import SpriteClearRequest
from ...models.sprite_command_stats import SpriteCommandStats
from ...models.sprite_commands_result import SpriteCommandsResult
from ...models.sprite_exclude_request import SpriteExcludeRequest
from ...models.sprite_info import SpriteInfo
from ...models.sprite_initial_state_request import SpriteInitialStateRequest
from ...models.sprite_name_request import SpriteNameRequest
from ...models.sprite_state import SpriteState
from ...models.sprite_time_request import SpriteTimeRequest
from ...models.sprite_write_osb_request import SpriteWriteOsbRequest
from ...models.start_loop_group_request import StartLoopGroupRequest
from ...models.start_trigger_group_request import StartTriggerGroupRequest
from ...models.storyboard_command_kind import StoryboardCommandKind
from ...models.time_range_result import TimeRangeResult
from ...models.vector2 import Vector2
from ..options import CommandOptions, SpriteBoundsOptions, SpriteClearCommandsOptions, SpriteClearOptions, SpriteExcludeOptions, SpriteInitialStateOptions, SpriteNameOptions, SpriteTimeOptions, SpriteWriteOsbOptions, StartLoopGroupOptions, StartTriggerGroupOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Sprite:
    """The osb_client `Sprite` client."""

    def __init__(self, api: SpriteAPI, layer: int, sprite: int) -> None:
        """Binds this client to a layer/sprite handle pair."""
        self._api = api
        self._layer = layer
        self._sprite = sprite

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Sprite` client."""
        return isinstance(value, Sprite)

    @overload
    def clear_all_commands(self) -> bool:
        """Whether any commands were cleared

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool]) -> bool:
        """Whether any commands were cleared

        Args:
            cleanCut: Split/trim overlapping commands at the cut boundaries (default `true`).

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool], fromTime: Optional[float]) -> bool:
        """Whether any commands were cleared

        Args:
            cleanCut: Split/trim overlapping commands at the cut boundaries (default `true`).
            fromTime: The range start in milliseconds (unbounded when omitted).

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool], fromTime: Optional[float], toTime: Optional[float]) -> bool:
        """Whether any commands were cleared

        Args:
            cleanCut: Split/trim overlapping commands at the cut boundaries (default `true`).
            fromTime: The range start in milliseconds (unbounded when omitted).
            toTime: The range end in milliseconds (unbounded when omitted).

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_all_commands(self, options: SpriteClearOptions) -> bool:
        """Whether any commands were cleared

        Args:
            options: Clear all commands on a sprite, optionally within a time range.

        Returns:
            Whether any commands were cleared
        """
        ...

    def clear_all_commands(self, *args: object, **kwargs: object) -> bool:
        """Whether any commands were cleared

        Returns:
            Whether any commands were cleared
        """
        options = args[0] if args and isinstance(args[0], SpriteClearOptions) else SpriteClearOptions(*args, **kwargs)
        return self._api.clear_all_commands(SpriteClearRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options))).value

    @overload
    def clear_commands(self, kind: StoryboardCommandKind) -> bool:
        """Whether any commands were cleared

        Args:
            kind: The command kind to clear.

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_commands(self, kind: StoryboardCommandKind, cleanCut: Optional[bool]) -> bool:
        """Whether any commands were cleared

        Args:
            kind: The command kind to clear.
            cleanCut: Split/trim overlapping commands at the cut boundaries (default `true`).

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_commands(self, kind: StoryboardCommandKind, cleanCut: Optional[bool], fromTime: Optional[float]) -> bool:
        """Whether any commands were cleared

        Args:
            kind: The command kind to clear.
            cleanCut: Split/trim overlapping commands at the cut boundaries (default `true`).
            fromTime: The range start in milliseconds (unbounded when omitted).

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_commands(self, kind: StoryboardCommandKind, cleanCut: Optional[bool], fromTime: Optional[float], toTime: Optional[float]) -> bool:
        """Whether any commands were cleared

        Args:
            kind: The command kind to clear.
            cleanCut: Split/trim overlapping commands at the cut boundaries (default `true`).
            fromTime: The range start in milliseconds (unbounded when omitted).
            toTime: The range end in milliseconds (unbounded when omitted).

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_commands(self, options: SpriteClearCommandsOptions) -> bool:
        """Whether any commands were cleared

        Args:
            options: Clear commands of one kind on a sprite, optionally within a time range.

        Returns:
            Whether any commands were cleared
        """
        ...

    def clear_commands(self, *args: object, **kwargs: object) -> bool:
        """Whether any commands were cleared

        Returns:
            Whether any commands were cleared
        """
        options = args[0] if args and isinstance(args[0], SpriteClearCommandsOptions) else SpriteClearCommandsOptions(*args, **kwargs)
        return self._api.clear_commands(SpriteClearCommandsRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options))).value

    @overload
    def command(self, kind: str, startTime: float, endTime: float, easing: Easing) -> None:
        """Acknowledged

        Args:
            kind: The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            easing: The easing function.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def command(self, kind: str, startTime: float, endTime: float, easing: Easing, start: Optional[Any]) -> None:
        """Acknowledged

        Args:
            kind: The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            easing: The easing function.
            start: The start value (scalar, point or color).

        Returns:
            Acknowledged
        """
        ...

    @overload
    def command(self, kind: str, startTime: float, endTime: float, easing: Easing, start: Optional[Any], end: Optional[Any]) -> None:
        """Acknowledged

        Args:
            kind: The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            easing: The easing function.
            start: The start value (scalar, point or color).
            end: The end value (scalar, point or color).

        Returns:
            Acknowledged
        """
        ...

    @overload
    def command(self, kind: str, startTime: float, endTime: float, easing: Easing, start: Optional[Any], end: Optional[Any], parameter: Optional[ParameterType]) -> None:
        """Acknowledged

        Args:
            kind: The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            easing: The easing function.
            start: The start value (scalar, point or color).
            end: The end value (scalar, point or color).
            parameter: The `parameter` value.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def command(self, kind: str, startTime: float, endTime: float, easing: Easing, start: Optional[Any], end: Optional[Any], parameter: Optional[ParameterType], cubicBezier: Optional[List[float]]) -> None:
        """Acknowledged

        Args:
            kind: The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            easing: The easing function.
            start: The start value (scalar, point or color).
            end: The end value (scalar, point or color).
            parameter: The `parameter` value.
            cubicBezier: An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def command(self, kind: str, startTime: float, endTime: float, easing: Easing, start: Optional[Any], end: Optional[Any], parameter: Optional[ParameterType], cubicBezier: Optional[List[float]], endValue: Optional[CommandValue]) -> None:
        """Acknowledged

        Args:
            kind: The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            easing: The easing function.
            start: The start value (scalar, point or color).
            end: The end value (scalar, point or color).
            parameter: The `parameter` value.
            cubicBezier: An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.
            endValue: The `endValue` value.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def command(self, kind: str, startTime: float, endTime: float, easing: Easing, start: Optional[Any], end: Optional[Any], parameter: Optional[ParameterType], cubicBezier: Optional[List[float]], endValue: Optional[CommandValue], startValue: Optional[CommandValue]) -> None:
        """Acknowledged

        Args:
            kind: The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            easing: The easing function.
            start: The start value (scalar, point or color).
            end: The end value (scalar, point or color).
            parameter: The `parameter` value.
            cubicBezier: An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.
            endValue: The `endValue` value.
            startValue: The `startValue` value.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def command(self, options: CommandOptions) -> None:
        """Acknowledged

        Args:
            options: A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.

        Returns:
            Acknowledged
        """
        ...

    def command(self, *args: object, **kwargs: object) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        options = args[0] if args and isinstance(args[0], CommandOptions) else CommandOptions(*args, **kwargs)
        self._api.command(CommandRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    def command_stats(self) -> SpriteCommandStats:
        """The sprite's command counts, costs, bounds and diagnostics

        Returns:
            The sprite's command counts, costs, bounds and diagnostics
        """
        return self._api.command_stats(HandleRequest(layer=self._layer, sprite=self._sprite))

    def commands(self) -> SpriteCommandsResult:
        """The sprite's commands, loops and triggers

        Returns:
            The sprite's commands, loops and triggers
        """
        return self._api.commands(HandleRequest(layer=self._layer, sprite=self._sprite))

    def end_group(self) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        self._api.end_group(HandleRequest(layer=self._layer, sprite=self._sprite))

    @overload
    def in_screen_bounds(self, size: Vector2, time: float) -> bool:
        """Whether the sprite's sampled bounds intersect the screen

        Args:
            size: The sprite's bitmap size in pixels.
            time: The sample time in milliseconds.

        Returns:
            Whether the sprite's sampled bounds intersect the screen
        """
        ...

    @overload
    def in_screen_bounds(self, size: Vector2, time: float, bounds: Optional[Box2]) -> bool:
        """Whether the sprite's sampled bounds intersect the screen

        Args:
            size: The sprite's bitmap size in pixels.
            time: The sample time in milliseconds.
            bounds: The `bounds` value.

        Returns:
            Whether the sprite's sampled bounds intersect the screen
        """
        ...

    @overload
    def in_screen_bounds(self, size: Vector2, time: float, bounds: Optional[Box2], originOffset: Optional[Vector2]) -> bool:
        """Whether the sprite's sampled bounds intersect the screen

        Args:
            size: The sprite's bitmap size in pixels.
            time: The sample time in milliseconds.
            bounds: The `bounds` value.
            originOffset: The `originOffset` value.

        Returns:
            Whether the sprite's sampled bounds intersect the screen
        """
        ...

    @overload
    def in_screen_bounds(self, options: SpriteBoundsOptions) -> bool:
        """Whether the sprite's sampled bounds intersect the screen

        Args:
            options: An instance screen-bounds query.

        Returns:
            Whether the sprite's sampled bounds intersect the screen
        """
        ...

    def in_screen_bounds(self, *args: object, **kwargs: object) -> bool:
        """Whether the sprite's sampled bounds intersect the screen

        Returns:
            Whether the sprite's sampled bounds intersect the screen
        """
        options = args[0] if args and isinstance(args[0], SpriteBoundsOptions) else SpriteBoundsOptions(*args, **kwargs)
        return self._api.in_screen_bounds(SpriteBoundsRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options))).value

    def info(self) -> SpriteInfo:
        """The sprite's initial state

        Returns:
            The sprite's initial state
        """
        return self._api.info(HandleRequest(layer=self._layer, sprite=self._sprite))

    @overload
    def is_active(self, time: float) -> bool:
        """Whether any command is active at the time

        Args:
            time: The sample time in milliseconds.

        Returns:
            Whether any command is active at the time
        """
        ...

    @overload
    def is_active(self, options: SpriteTimeOptions) -> bool:
        """Whether any command is active at the time

        Args:
            options: A sprite handle pair plus a sample time.

        Returns:
            Whether any command is active at the time
        """
        ...

    def is_active(self, *args: object, **kwargs: object) -> bool:
        """Whether any command is active at the time

        Returns:
            Whether any command is active at the time
        """
        options = args[0] if args and isinstance(args[0], SpriteTimeOptions) else SpriteTimeOptions(*args, **kwargs)
        return self._api.is_active(SpriteTimeRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options))).value

    @overload
    def set_exclude(self, exclude: bool) -> None:
        """Acknowledged

        Args:
            exclude: Whether the sprite is excluded from output.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def set_exclude(self, options: SpriteExcludeOptions) -> None:
        """Acknowledged

        Args:
            options: Set a sprite's excluded flag.

        Returns:
            Acknowledged
        """
        ...

    def set_exclude(self, *args: object, **kwargs: object) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        options = args[0] if args and isinstance(args[0], SpriteExcludeOptions) else SpriteExcludeOptions(*args, **kwargs)
        self._api.set_exclude(SpriteExcludeRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    @overload
    def set_initial_state(self) -> SpriteInfo:
        """The updated sprite state

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool]) -> SpriteInfo:
        """The updated sprite state

        Args:
            additive: The new initial additive flag.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4]) -> SpriteInfo:
        """The updated sprite state

        Args:
            additive: The new initial additive flag.
            color: The `color` value.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float]) -> SpriteInfo:
        """The updated sprite state

        Args:
            additive: The new initial additive flag.
            color: The `color` value.
            commandSplitThreshold: The new command split threshold.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool]) -> SpriteInfo:
        """The updated sprite state

        Args:
            additive: The new initial additive flag.
            color: The `color` value.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool]) -> SpriteInfo:
        """The updated sprite state

        Args:
            additive: The new initial additive flag.
            color: The `color` value.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool], flipV: Optional[bool]) -> SpriteInfo:
        """The updated sprite state

        Args:
            additive: The new initial additive flag.
            color: The `color` value.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.
            flipV: The new initial vertical-flip flag.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool], flipV: Optional[bool], name: Optional[str]) -> SpriteInfo:
        """The updated sprite state

        Args:
            additive: The new initial additive flag.
            color: The `color` value.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.
            flipV: The new initial vertical-flip flag.
            name: The new sprite name.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool], flipV: Optional[bool], name: Optional[str], opacity: Optional[float]) -> SpriteInfo:
        """The updated sprite state

        Args:
            additive: The new initial additive flag.
            color: The `color` value.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.
            flipV: The new initial vertical-flip flag.
            name: The new sprite name.
            opacity: The new initial opacity in `0..=1`.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool], flipV: Optional[bool], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin]) -> SpriteInfo:
        """The updated sprite state

        Args:
            additive: The new initial additive flag.
            color: The `color` value.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.
            flipV: The new initial vertical-flip flag.
            name: The new sprite name.
            opacity: The new initial opacity in `0..=1`.
            origin: The `origin` value.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool], flipV: Optional[bool], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], position: Optional[Vector2]) -> SpriteInfo:
        """The updated sprite state

        Args:
            additive: The new initial additive flag.
            color: The `color` value.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.
            flipV: The new initial vertical-flip flag.
            name: The new sprite name.
            opacity: The new initial opacity in `0..=1`.
            origin: The `origin` value.
            position: The `position` value.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool], flipV: Optional[bool], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], position: Optional[Vector2], rotation: Optional[float]) -> SpriteInfo:
        """The updated sprite state

        Args:
            additive: The new initial additive flag.
            color: The `color` value.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.
            flipV: The new initial vertical-flip flag.
            name: The new sprite name.
            opacity: The new initial opacity in `0..=1`.
            origin: The `origin` value.
            position: The `position` value.
            rotation: The new initial rotation in radians.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool], flipV: Optional[bool], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2]) -> SpriteInfo:
        """The updated sprite state

        Args:
            additive: The new initial additive flag.
            color: The `color` value.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.
            flipV: The new initial vertical-flip flag.
            name: The new sprite name.
            opacity: The new initial opacity in `0..=1`.
            origin: The `origin` value.
            position: The `position` value.
            rotation: The new initial rotation in radians.
            scale: The `scale` value.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool], flipV: Optional[bool], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], texturePath: Optional[str]) -> SpriteInfo:
        """The updated sprite state

        Args:
            additive: The new initial additive flag.
            color: The `color` value.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.
            flipV: The new initial vertical-flip flag.
            name: The new sprite name.
            opacity: The new initial opacity in `0..=1`.
            origin: The `origin` value.
            position: The `position` value.
            rotation: The new initial rotation in radians.
            scale: The `scale` value.
            texturePath: The new texture path.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, options: SpriteInitialStateOptions) -> SpriteInfo:
        """The updated sprite state

        Args:
            options: Update a sprite's initial state, name or exclusion flag.

        Returns:
            The updated sprite state
        """
        ...

    def set_initial_state(self, *args: object, **kwargs: object) -> SpriteInfo:
        """The updated sprite state

        Returns:
            The updated sprite state
        """
        options = args[0] if args and isinstance(args[0], SpriteInitialStateOptions) else SpriteInitialStateOptions(*args, **kwargs)
        return self._api.set_initial_state(SpriteInitialStateRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    @overload
    def set_name(self, name: str) -> None:
        """Acknowledged

        Args:
            name: The new sprite name.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def set_name(self, options: SpriteNameOptions) -> None:
        """Acknowledged

        Args:
            options: Set a sprite's name.

        Returns:
            Acknowledged
        """
        ...

    def set_name(self, *args: object, **kwargs: object) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        options = args[0] if args and isinstance(args[0], SpriteNameOptions) else SpriteNameOptions(*args, **kwargs)
        self._api.set_name(SpriteNameRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    @overload
    def start_loop_group(self, startTime: float, count: float) -> None:
        """Acknowledged

        Args:
            startTime: The loop start time in milliseconds.
            count: The number of iterations.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def start_loop_group(self, options: StartLoopGroupOptions) -> None:
        """Acknowledged

        Args:
            options: Start a loop group.

        Returns:
            Acknowledged
        """
        ...

    def start_loop_group(self, *args: object, **kwargs: object) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        options = args[0] if args and isinstance(args[0], StartLoopGroupOptions) else StartLoopGroupOptions(*args, **kwargs)
        self._api.start_loop_group(StartLoopGroupRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    @overload
    def start_trigger_group(self, name: str, startTime: float, endTime: float, group: int) -> None:
        """Acknowledged

        Args:
            name: The trigger name (matches a hit object).
            startTime: The trigger start time in milliseconds.
            endTime: The trigger end time in milliseconds.
            group: The trigger group index.

        Returns:
            Acknowledged
        """
        ...

    @overload
    def start_trigger_group(self, options: StartTriggerGroupOptions) -> None:
        """Acknowledged

        Args:
            options: Start a trigger group.

        Returns:
            Acknowledged
        """
        ...

    def start_trigger_group(self, *args: object, **kwargs: object) -> None:
        """Acknowledged

        Returns:
            Acknowledged
        """
        options = args[0] if args and isinstance(args[0], StartTriggerGroupOptions) else StartTriggerGroupOptions(*args, **kwargs)
        self._api.start_trigger_group(StartTriggerGroupRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    @overload
    def state_at(self, time: float) -> SpriteState:
        """The sampled sprite state

        Args:
            time: The sample time in milliseconds.

        Returns:
            The sampled sprite state
        """
        ...

    @overload
    def state_at(self, options: SpriteTimeOptions) -> SpriteState:
        """The sampled sprite state

        Args:
            options: A sprite handle pair plus a sample time.

        Returns:
            The sampled sprite state
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> SpriteState:
        """The sampled sprite state

        Returns:
            The sampled sprite state
        """
        options = args[0] if args and isinstance(args[0], SpriteTimeOptions) else SpriteTimeOptions(*args, **kwargs)
        return self._api.state_at(SpriteTimeRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    def time_range(self) -> TimeRangeResult:
        """The sprite's command time span

        Returns:
            The sprite's command time span
        """
        return self._api.time_range(HandleRequest(layer=self._layer, sprite=self._sprite))

    @overload
    def write_osb(self) -> str:
        """The sprite's `.osb` text

        Returns:
            The sprite's `.osb` text
        """
        ...

    @overload
    def write_osb(self, exportSettings: Optional[ExportSettingsInput]) -> str:
        """The sprite's `.osb` text

        Args:
            exportSettings: The `exportSettings` value.

        Returns:
            The sprite's `.osb` text
        """
        ...

    @overload
    def write_osb(self, options: SpriteWriteOsbOptions) -> str:
        """The sprite's `.osb` text

        Args:
            options: Write one sprite to its `.osb` text form with writer settings.

        Returns:
            The sprite's `.osb` text
        """
        ...

    def write_osb(self, *args: object, **kwargs: object) -> str:
        """The sprite's `.osb` text

        Returns:
            The sprite's `.osb` text
        """
        options = args[0] if args and isinstance(args[0], SpriteWriteOsbOptions) else SpriteWriteOsbOptions(*args, **kwargs)
        return self._api.write_osb(SpriteWriteOsbRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options))).value

    def move_x(self, *args: object) -> None:
        """Adds a `moveX` command to the sprite."""
        if isinstance(args[0], Easing):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = Easing.NONE
            start_time, end_time, start, end = args
        else:
            easing = Easing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="moveX", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def move_y(self, *args: object) -> None:
        """Adds a `moveY` command to the sprite."""
        if isinstance(args[0], Easing):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = Easing.NONE
            start_time, end_time, start, end = args
        else:
            easing = Easing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="moveY", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def scale(self, *args: object) -> None:
        """Adds a `scale` command to the sprite."""
        if isinstance(args[0], Easing):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = Easing.NONE
            start_time, end_time, start, end = args
        else:
            easing = Easing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="scale", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def rotate(self, *args: object) -> None:
        """Adds a `rotate` command to the sprite."""
        if isinstance(args[0], Easing):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = Easing.NONE
            start_time, end_time, start, end = args
        else:
            easing = Easing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="rotate", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def fade(self, *args: object) -> None:
        """Adds a `fade` command to the sprite."""
        if isinstance(args[0], Easing):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = Easing.NONE
            start_time, end_time, start, end = args
        else:
            easing = Easing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="fade", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def move(self, *args: object) -> None:
        """Adds a `move` command to the sprite."""
        if isinstance(args[0], Easing):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = Easing.NONE
            start_time, end_time, start, end = args
        else:
            easing = Easing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="move", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def scale_vec(self, *args: object) -> None:
        """Adds a `scaleVec` command to the sprite."""
        if isinstance(args[0], Easing):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = Easing.NONE
            start_time, end_time, start, end = args
        else:
            easing = Easing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="scaleVec", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def anchor(self, *args: object) -> None:
        """Adds a `anchor` command to the sprite."""
        if isinstance(args[0], Easing):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = Easing.NONE
            start_time, end_time, start, end = args
        else:
            easing = Easing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="anchor", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def color(self, *args: object) -> None:
        """Adds a `color` command to the sprite."""
        if isinstance(args[0], Easing):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = Easing.NONE
            start_time, end_time, start, end = args
        else:
            easing = Easing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="color", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def color_hsb(self, *args: object) -> None:
        """Adds a `colorHsb` command to the sprite."""
        if isinstance(args[0], Easing):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = Easing.NONE
            start_time, end_time, start, end = args
        else:
            easing = Easing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="colorHsb", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def additive(self, start_time: float, end_time: Optional[float] = None) -> None:
        """Adds a `ADDITIVE` parameter command to the sprite."""
        self.command(
            CommandOptions(
                kind="parameter",
                easing=Easing.NONE,
                startTime=start_time,
                endTime=start_time if end_time is None else end_time,
                start=1,
                end=1,
                parameter=ParameterType.ADDITIVE,
            )
        )

    def flip_h(self, start_time: float, end_time: Optional[float] = None) -> None:
        """Adds a `FLIPHORIZONTAL` parameter command to the sprite."""
        self.command(
            CommandOptions(
                kind="parameter",
                easing=Easing.NONE,
                startTime=start_time,
                endTime=start_time if end_time is None else end_time,
                start=1,
                end=1,
                parameter=ParameterType.FLIPHORIZONTAL,
            )
        )

    def flip_v(self, start_time: float, end_time: Optional[float] = None) -> None:
        """Adds a `FLIPVERTICAL` parameter command to the sprite."""
        self.command(
            CommandOptions(
                kind="parameter",
                easing=Easing.NONE,
                startTime=start_time,
                endTime=start_time if end_time is None else end_time,
                start=1,
                end=1,
                parameter=ParameterType.FLIPVERTICAL,
            )
        )

    def parameter(self, easing: Easing, start_time: float, end_time: float, parameter: ParameterType) -> None:
        """Adds a `parameter` command to the sprite."""
        self.command(CommandOptions(kind="parameter", easing=easing, startTime=start_time, endTime=end_time, start=1, end=1, parameter=parameter))
