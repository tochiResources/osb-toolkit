from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.sprite_api import SpriteAPI
from osbtk.models.easing.osb_easing import OsbEasing
from osbtk.models.easing.easing import Easing
from osbtk.models.easing.cubic_bezier_easing import CubicBezierEasing
from osbtk.models.core.box2 import Box2
from osbtk.models.color.color4 import Color4
from osbtk.models.api.command.command_request import CommandRequest
from osbtk.models.command.command_request_kind import CommandRequestKind
from osbtk.models.command.command_value import CommandValue
from osbtk.models.easing.easing_value import EasingValue
from osbtk.models.optimize.export_settings import ExportSettings
from osbtk.models.api.storyboard.handle_request import HandleRequest
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.command.parameter_type import ParameterType
from osbtk.models.api.storyboard.sprite_bounds_request import SpriteBoundsRequest
from osbtk.models.api.storyboard.sprite_clear_commands_request import SpriteClearCommandsRequest
from osbtk.models.api.storyboard.sprite_clear_request import SpriteClearRequest
from osbtk.models.storyboard.sprite_command_stats import SpriteCommandStats
from osbtk.models.api.storyboard.sprite_commands_result import SpriteCommandsResult
from osbtk.models.api.storyboard.sprite_exclude_request import SpriteExcludeRequest
from osbtk.models.storyboard.sprite_info import SpriteInfo
from osbtk.models.api.storyboard.sprite_initial_state_request import SpriteInitialStateRequest
from osbtk.models.api.storyboard.sprite_name_request import SpriteNameRequest
from osbtk.models.storyboard.sprite_state import SpriteState
from osbtk.models.api.storyboard.sprite_time_request import SpriteTimeRequest
from osbtk.models.api.storyboard.sprite_write_osb_request import SpriteWriteOsbRequest
from osbtk.models.api.storyboard.start_loop_group_request import StartLoopGroupRequest
from osbtk.models.api.storyboard.start_trigger_group_request import StartTriggerGroupRequest
from osbtk.models.command.storyboard_command_kind import StoryboardCommandKind
from osbtk.models.api.timeline.time_range_result import TimeRangeResult
from osbtk.models.core.vector2 import Vector2
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import CommandOptions, SpriteBoundsOptions, SpriteClearCommandsOptions, SpriteClearOptions, SpriteExcludeOptions, SpriteInitialStateOptions, SpriteNameOptions, SpriteTimeOptions, SpriteWriteOsbOptions, StartLoopGroupOptions, StartTriggerGroupOptions, normalize_command_easing, normalize_command_kind, normalize_command_value, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Sprite(Disposable, ABC):
    """The osb_client `Sprite` abstract base client."""

    def __init__(self, configuration: ApiClient, api: SpriteAPI, layer: int, sprite: int) -> None:
        """Binds this client to a layer/sprite handle pair."""
        self._configuration = configuration
        self._api = api
        self._layer = layer
        self._sprite = sprite
        self._client_closed = False
        self._client_lease = None
    @property
    def layer(self) -> int:
        """The sprite's layer handle."""
        return self._layer

    @property
    def sprite(self) -> int:
        """The sprite's index within its layer."""
        return self._sprite

    def close(self) -> None:
        """Releases this client's native bridge, if it owns one."""
        if self._client_closed:
            return
        self._client_closed = True
        lease = getattr(self, "_client_lease", None)
        if lease is not None:
            lease.close()

    def dispose(self) -> None:
        """Disposes this client. Alias for :meth:`close`."""
        self.close()

    @property
    def closed(self) -> bool:
        """Whether this client has been closed."""
        return self._client_closed

    def __enter__(self) -> "Sprite":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def clear_all_commands(self) -> bool:
        """Remove all commands from the sprite and report whether any were cleared.

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool]) -> bool:
        """Remove all commands from the sprite and report whether any were cleared.

        Args:
            cleanCut: Split/trim overlapping commands at the cut boundaries (default `true`).

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool], fromTime: Optional[float]) -> bool:
        """Remove all commands from the sprite and report whether any were cleared.

        Args:
            cleanCut: Split/trim overlapping commands at the cut boundaries (default `true`).
            fromTime: The range start in milliseconds (unbounded when omitted).

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool], fromTime: Optional[float], toTime: Optional[float]) -> bool:
        """Remove all commands from the sprite and report whether any were cleared.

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
        """Remove all commands from the sprite and report whether any were cleared.

        Args:
            options: Clear all commands on a sprite, optionally within a time range.

        Returns:
            Whether any commands were cleared
        """
        ...

    def clear_all_commands(self, *args: object, **kwargs: object) -> bool:
        """Remove all commands from the sprite and report whether any were cleared.

        Returns:
            Whether any commands were cleared
        """
        options = args[0] if args and isinstance(args[0], SpriteClearOptions) else SpriteClearOptions(*args, **kwargs)
        return self._api.clear_all_commands(SpriteClearRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options))).value

    @overload
    def clear_commands(self, kind: StoryboardCommandKind) -> bool:
        """Clear sprite commands matching a kind, time range or selector.

        Args:
            kind: The command kind to clear.

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_commands(self, kind: StoryboardCommandKind, cleanCut: Optional[bool]) -> bool:
        """Clear sprite commands matching a kind, time range or selector.

        Args:
            kind: The command kind to clear.
            cleanCut: Split/trim overlapping commands at the cut boundaries (default `true`).

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_commands(self, kind: StoryboardCommandKind, cleanCut: Optional[bool], fromTime: Optional[float]) -> bool:
        """Clear sprite commands matching a kind, time range or selector.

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
        """Clear sprite commands matching a kind, time range or selector.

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
        """Clear sprite commands matching a kind, time range or selector.

        Args:
            options: Clear commands of one kind on a sprite, optionally within a time range.

        Returns:
            Whether any commands were cleared
        """
        ...

    def clear_commands(self, *args: object, **kwargs: object) -> bool:
        """Clear sprite commands matching a kind, time range or selector.

        Returns:
            Whether any commands were cleared
        """
        options = args[0] if args and isinstance(args[0], SpriteClearCommandsOptions) else SpriteClearCommandsOptions(*args, **kwargs)
        return self._api.clear_commands(SpriteClearCommandsRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options))).value

    @overload
    def command(self, kind: CommandRequestKind, startTime: float, endTime: float) -> None:
        """Append a typed sprite command such as move, scale, fade or parameter.

        Args:
            kind: The command kind.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            The command was appended to the sprite
        """
        ...

    @overload
    def command(self, kind: CommandRequestKind, startTime: float, endTime: float, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a typed sprite command such as move, scale, fade or parameter.

        Args:
            kind: The command kind.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            easing: The easing function or custom cubic-bezier curve.

        Returns:
            The command was appended to the sprite
        """
        ...

    @overload
    def command(self, kind: CommandRequestKind, startTime: float, endTime: float, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], start: Optional[CommandValue]) -> None:
        """Append a typed sprite command such as move, scale, fade or parameter.

        Args:
            kind: The command kind.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            easing: The easing function or custom cubic-bezier curve.
            start: The typed start value (scalar, point, color or parameter).

        Returns:
            The command was appended to the sprite
        """
        ...

    @overload
    def command(self, kind: CommandRequestKind, startTime: float, endTime: float, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], start: Optional[CommandValue], end: Optional[CommandValue]) -> None:
        """Append a typed sprite command such as move, scale, fade or parameter.

        Args:
            kind: The command kind.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            easing: The easing function or custom cubic-bezier curve.
            start: The typed start value (scalar, point, color or parameter).
            end: The typed end value (scalar, point, color or parameter).

        Returns:
            The command was appended to the sprite
        """
        ...

    @overload
    def command(self, kind: CommandRequestKind, startTime: float, endTime: float, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], start: Optional[CommandValue], end: Optional[CommandValue], parameter: Optional[ParameterType]) -> None:
        """Append a typed sprite command such as move, scale, fade or parameter.

        Args:
            kind: The command kind.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            easing: The easing function or custom cubic-bezier curve.
            start: The typed start value (scalar, point, color or parameter).
            end: The typed end value (scalar, point, color or parameter).
            parameter: The parameter kind for a `parameter` command.

        Returns:
            The command was appended to the sprite
        """
        ...

    @overload
    def command(self, options: CommandOptions) -> None:
        """Append a typed sprite command such as move, scale, fade or parameter.

        Args:
            options: A sprite command with typed endpoint values.

        Returns:
            The command was appended to the sprite
        """
        ...

    def command(self, *args: object, **kwargs: object) -> None:
        """Append a typed sprite command such as move, scale, fade or parameter.

        Returns:
            The command was appended to the sprite
        """
        options = args[0] if args and isinstance(args[0], CommandOptions) else CommandOptions(*args, **kwargs)
        options.kind = normalize_command_kind(options.kind)
        options.start = normalize_command_value(options.start)
        options.end = normalize_command_value(options.end)
        options.easing = normalize_command_easing(options.easing)
        self._api.command(CommandRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    def command_stats(self) -> SpriteCommandStats:
        """Return command counts, costs, bounds and diagnostics for the sprite.

        Returns:
            The sprite's command counts, costs, bounds and diagnostics
        """
        return self._api.command_stats(HandleRequest(layer=self._layer, sprite=self._sprite))

    def commands(self) -> SpriteCommandsResult:
        """Return the sprite's top-level commands, loop groups and trigger groups.

        Returns:
            The sprite's commands, loops and triggers
        """
        return self._api.commands(HandleRequest(layer=self._layer, sprite=self._sprite))

    def end_group(self) -> None:
        """Close the most recent loop or trigger command group on the sprite.

        Returns:
            The active loop or trigger group was closed
        """
        self._api.end_group(HandleRequest(layer=self._layer, sprite=self._sprite))

    @overload
    def in_screen_bounds(self, size: Vector2, time: float) -> bool:
        """Check whether the sprite's sampled bounds intersect the screen at a time.

        Args:
            size: The sprite's bitmap size in pixels.
            time: The sample time in milliseconds.

        Returns:
            Whether the sprite's sampled bounds intersect the screen
        """
        ...

    @overload
    def in_screen_bounds(self, size: Vector2, time: float, bounds: Optional[Box2]) -> bool:
        """Check whether the sprite's sampled bounds intersect the screen at a time.

        Args:
            size: The sprite's bitmap size in pixels.
            time: The sample time in milliseconds.
            bounds: A custom storyboard bounds rectangle (defaults to the widescreen area).

        Returns:
            Whether the sprite's sampled bounds intersect the screen
        """
        ...

    @overload
    def in_screen_bounds(self, size: Vector2, time: float, bounds: Optional[Box2], originOffset: Optional[Vector2]) -> bool:
        """Check whether the sprite's sampled bounds intersect the screen at a time.

        Args:
            size: The sprite's bitmap size in pixels.
            time: The sample time in milliseconds.
            bounds: A custom storyboard bounds rectangle (defaults to the widescreen area).
            originOffset: An additional origin offset in texture pixels.

        Returns:
            Whether the sprite's sampled bounds intersect the screen
        """
        ...

    @overload
    def in_screen_bounds(self, options: SpriteBoundsOptions) -> bool:
        """Check whether the sprite's sampled bounds intersect the screen at a time.

        Args:
            options: An instance screen-bounds query.

        Returns:
            Whether the sprite's sampled bounds intersect the screen
        """
        ...

    def in_screen_bounds(self, *args: object, **kwargs: object) -> bool:
        """Check whether the sprite's sampled bounds intersect the screen at a time.

        Returns:
            Whether the sprite's sampled bounds intersect the screen
        """
        options = args[0] if args and isinstance(args[0], SpriteBoundsOptions) else SpriteBoundsOptions(*args, **kwargs)
        return self._api.in_screen_bounds(SpriteBoundsRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options))).value

    def info(self) -> SpriteInfo:
        """Return the sprite's identifier, texture, origin and initial state.

        Returns:
            The sprite's initial state
        """
        return self._api.info(HandleRequest(layer=self._layer, sprite=self._sprite))

    @overload
    def is_active(self, time: float) -> bool:
        """Return whether any sprite command is active at the requested time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Whether any command is active at the time
        """
        ...

    @overload
    def is_active(self, options: SpriteTimeOptions) -> bool:
        """Return whether any sprite command is active at the requested time.

        Args:
            options: A sprite handle pair plus a sample time.

        Returns:
            Whether any command is active at the time
        """
        ...

    def is_active(self, *args: object, **kwargs: object) -> bool:
        """Return whether any sprite command is active at the requested time.

        Returns:
            Whether any command is active at the time
        """
        options = args[0] if args and isinstance(args[0], SpriteTimeOptions) else SpriteTimeOptions(*args, **kwargs)
        return self._api.is_active(SpriteTimeRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options))).value

    @overload
    def set_exclude(self, exclude: bool) -> None:
        """Set whether the sprite is excluded from storyboard output.

        Args:
            exclude: Whether the sprite is excluded from output.

        Returns:
            The sprite excluded flag was updated
        """
        ...

    @overload
    def set_exclude(self, options: SpriteExcludeOptions) -> None:
        """Set whether the sprite is excluded from storyboard output.

        Args:
            options: Set a sprite's excluded flag.

        Returns:
            The sprite excluded flag was updated
        """
        ...

    def set_exclude(self, *args: object, **kwargs: object) -> None:
        """Set whether the sprite is excluded from storyboard output.

        Returns:
            The sprite excluded flag was updated
        """
        options = args[0] if args and isinstance(args[0], SpriteExcludeOptions) else SpriteExcludeOptions(*args, **kwargs)
        self._api.set_exclude(SpriteExcludeRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    @overload
    def set_initial_state(self) -> SpriteInfo:
        """Update the sprite's initial texture, origin, position, transform or flags.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool]) -> SpriteInfo:
        """Update the sprite's initial texture, origin, position, transform or flags.

        Args:
            additive: The new initial additive flag.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4]) -> SpriteInfo:
        """Update the sprite's initial texture, origin, position, transform or flags.

        Args:
            additive: The new initial additive flag.
            color: The new initial color.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float]) -> SpriteInfo:
        """Update the sprite's initial texture, origin, position, transform or flags.

        Args:
            additive: The new initial additive flag.
            color: The new initial color.
            commandSplitThreshold: The new command split threshold.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool]) -> SpriteInfo:
        """Update the sprite's initial texture, origin, position, transform or flags.

        Args:
            additive: The new initial additive flag.
            color: The new initial color.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool]) -> SpriteInfo:
        """Update the sprite's initial texture, origin, position, transform or flags.

        Args:
            additive: The new initial additive flag.
            color: The new initial color.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool], flipV: Optional[bool]) -> SpriteInfo:
        """Update the sprite's initial texture, origin, position, transform or flags.

        Args:
            additive: The new initial additive flag.
            color: The new initial color.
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
        """Update the sprite's initial texture, origin, position, transform or flags.

        Args:
            additive: The new initial additive flag.
            color: The new initial color.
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
        """Update the sprite's initial texture, origin, position, transform or flags.

        Args:
            additive: The new initial additive flag.
            color: The new initial color.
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
        """Update the sprite's initial texture, origin, position, transform or flags.

        Args:
            additive: The new initial additive flag.
            color: The new initial color.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.
            flipV: The new initial vertical-flip flag.
            name: The new sprite name.
            opacity: The new initial opacity in `0..=1`.
            origin: The new anchor origin.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool], flipV: Optional[bool], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], position: Optional[Vector2]) -> SpriteInfo:
        """Update the sprite's initial texture, origin, position, transform or flags.

        Args:
            additive: The new initial additive flag.
            color: The new initial color.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.
            flipV: The new initial vertical-flip flag.
            name: The new sprite name.
            opacity: The new initial opacity in `0..=1`.
            origin: The new anchor origin.
            position: The new initial position.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool], flipV: Optional[bool], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], position: Optional[Vector2], rotation: Optional[float]) -> SpriteInfo:
        """Update the sprite's initial texture, origin, position, transform or flags.

        Args:
            additive: The new initial additive flag.
            color: The new initial color.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.
            flipV: The new initial vertical-flip flag.
            name: The new sprite name.
            opacity: The new initial opacity in `0..=1`.
            origin: The new anchor origin.
            position: The new initial position.
            rotation: The new initial rotation in radians.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool], flipV: Optional[bool], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2]) -> SpriteInfo:
        """Update the sprite's initial texture, origin, position, transform or flags.

        Args:
            additive: The new initial additive flag.
            color: The new initial color.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.
            flipV: The new initial vertical-flip flag.
            name: The new sprite name.
            opacity: The new initial opacity in `0..=1`.
            origin: The new anchor origin.
            position: The new initial position.
            rotation: The new initial rotation in radians.
            scale: The new initial scale.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], color: Optional[Color4], commandSplitThreshold: Optional[float], exclude: Optional[bool], flipH: Optional[bool], flipV: Optional[bool], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], texturePath: Optional[str]) -> SpriteInfo:
        """Update the sprite's initial texture, origin, position, transform or flags.

        Args:
            additive: The new initial additive flag.
            color: The new initial color.
            commandSplitThreshold: The new command split threshold.
            exclude: The new excluded flag.
            flipH: The new initial horizontal-flip flag.
            flipV: The new initial vertical-flip flag.
            name: The new sprite name.
            opacity: The new initial opacity in `0..=1`.
            origin: The new anchor origin.
            position: The new initial position.
            rotation: The new initial rotation in radians.
            scale: The new initial scale.
            texturePath: The new texture path.

        Returns:
            The updated sprite state
        """
        ...

    @overload
    def set_initial_state(self, options: SpriteInitialStateOptions) -> SpriteInfo:
        """Update the sprite's initial texture, origin, position, transform or flags.

        Args:
            options: Update a sprite's initial state, name or exclusion flag.

        Returns:
            The updated sprite state
        """
        ...

    def set_initial_state(self, *args: object, **kwargs: object) -> SpriteInfo:
        """Update the sprite's initial texture, origin, position, transform or flags.

        Returns:
            The updated sprite state
        """
        options = args[0] if args and isinstance(args[0], SpriteInitialStateOptions) else SpriteInitialStateOptions(*args, **kwargs)
        return self._api.set_initial_state(SpriteInitialStateRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    @overload
    def set_name(self, name: str) -> None:
        """Set the sprite's display name.

        Args:
            name: The new sprite name.

        Returns:
            The sprite display name was updated
        """
        ...

    @overload
    def set_name(self, options: SpriteNameOptions) -> None:
        """Set the sprite's display name.

        Args:
            options: Set a sprite's name.

        Returns:
            The sprite display name was updated
        """
        ...

    def set_name(self, *args: object, **kwargs: object) -> None:
        """Set the sprite's display name.

        Returns:
            The sprite display name was updated
        """
        options = args[0] if args and isinstance(args[0], SpriteNameOptions) else SpriteNameOptions(*args, **kwargs)
        self._api.set_name(SpriteNameRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    @overload
    def start_loop_group(self, startTime: float, count: float) -> None:
        """Start a loop command group on the sprite with a count and start time.

        Args:
            startTime: The loop start time in milliseconds.
            count: The number of iterations.

        Returns:
            The loop group was started on the sprite
        """
        ...

    @overload
    def start_loop_group(self, options: StartLoopGroupOptions) -> None:
        """Start a loop command group on the sprite with a count and start time.

        Args:
            options: Start a loop group.

        Returns:
            The loop group was started on the sprite
        """
        ...

    def start_loop_group(self, *args: object, **kwargs: object) -> None:
        """Start a loop command group on the sprite with a count and start time.

        Returns:
            The loop group was started on the sprite
        """
        options = args[0] if args and isinstance(args[0], StartLoopGroupOptions) else StartLoopGroupOptions(*args, **kwargs)
        self._api.start_loop_group(StartLoopGroupRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    @overload
    def start_trigger_group(self, name: str, startTime: float, endTime: float, group: int) -> None:
        """Start a trigger command group on the sprite with a name, time span and group id.

        Args:
            name: The trigger name (matches a hit object).
            startTime: The trigger start time in milliseconds.
            endTime: The trigger end time in milliseconds.
            group: The trigger group index.

        Returns:
            The trigger group was started on the sprite
        """
        ...

    @overload
    def start_trigger_group(self, options: StartTriggerGroupOptions) -> None:
        """Start a trigger command group on the sprite with a name, time span and group id.

        Args:
            options: Start a trigger group.

        Returns:
            The trigger group was started on the sprite
        """
        ...

    def start_trigger_group(self, *args: object, **kwargs: object) -> None:
        """Start a trigger command group on the sprite with a name, time span and group id.

        Returns:
            The trigger group was started on the sprite
        """
        options = args[0] if args and isinstance(args[0], StartTriggerGroupOptions) else StartTriggerGroupOptions(*args, **kwargs)
        self._api.start_trigger_group(StartTriggerGroupRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    @overload
    def state_at(self, time: float) -> SpriteState:
        """Sample the sprite's position, scale, rotation, opacity, color and flags at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            The sampled sprite state
        """
        ...

    @overload
    def state_at(self, options: SpriteTimeOptions) -> SpriteState:
        """Sample the sprite's position, scale, rotation, opacity, color and flags at a time.

        Args:
            options: A sprite handle pair plus a sample time.

        Returns:
            The sampled sprite state
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> SpriteState:
        """Sample the sprite's position, scale, rotation, opacity, color and flags at a time.

        Returns:
            The sampled sprite state
        """
        options = args[0] if args and isinstance(args[0], SpriteTimeOptions) else SpriteTimeOptions(*args, **kwargs)
        return self._api.state_at(SpriteTimeRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    def time_range(self) -> TimeRangeResult:
        """Return the sprite's effective command time span.

        Returns:
            The sprite's command time span
        """
        return self._api.time_range(HandleRequest(layer=self._layer, sprite=self._sprite))

    @overload
    def write_osb(self) -> str:
        """Write the sprite as .osb text using optional writer settings.

        Returns:
            The sprite's `.osb` text
        """
        ...

    @overload
    def write_osb(self, exportSettings: Optional[ExportSettings]) -> str:
        """Write the sprite as .osb text using optional writer settings.

        Args:
            exportSettings: Optional writer/export settings.

        Returns:
            The sprite's `.osb` text
        """
        ...

    @overload
    def write_osb(self, options: SpriteWriteOsbOptions) -> str:
        """Write the sprite as .osb text using optional writer settings.

        Args:
            options: Write one sprite to its `.osb` text form with writer settings.

        Returns:
            The sprite's `.osb` text
        """
        ...

    def write_osb(self, *args: object, **kwargs: object) -> str:
        """Write the sprite as .osb text using optional writer settings.

        Returns:
            The sprite's `.osb` text
        """
        options = args[0] if args and isinstance(args[0], SpriteWriteOsbOptions) else SpriteWriteOsbOptions(*args, **kwargs)
        return self._api.write_osb(SpriteWriteOsbRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options))).value

    def move_x(self, *args: object) -> None:
        """Adds a `moveX` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="moveX", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def move_y(self, *args: object) -> None:
        """Adds a `moveY` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="moveY", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def scale(self, *args: object) -> None:
        """Adds a `scale` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="scale", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def scale_x(self, *args: object) -> None:
        """Adds a `scale` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="scale", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def scale_y(self, *args: object) -> None:
        """Adds a `scale` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="scale", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def rotate(self, *args: object) -> None:
        """Adds a `rotate` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="rotate", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def rotate_x(self, *args: object) -> None:
        """Adds a `rotate` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="rotate", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def rotate_y(self, *args: object) -> None:
        """Adds a `rotate` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="rotate", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def fade(self, *args: object) -> None:
        """Adds a `fade` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="fade", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def move(self, *args: object) -> None:
        """Adds a `move` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="move", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def scale_vec(self, *args: object) -> None:
        """Adds a `scaleVec` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="scaleVec", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def anchor_x(self, *args: object) -> None:
        """Adds a `anchor` command on the X axis to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        point = lambda value: {"x": value if "x" == "x" else 0, "y": value if "x" == "y" else 0}
        self.command(CommandOptions(kind="anchor", easing=easing, startTime=start_time, endTime=end_time, start=point(start), end=point(end)))

    def anchor_y(self, *args: object) -> None:
        """Adds a `anchor` command on the Y axis to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        point = lambda value: {"x": value if "y" == "x" else 0, "y": value if "y" == "y" else 0}
        self.command(CommandOptions(kind="anchor", easing=easing, startTime=start_time, endTime=end_time, start=point(start), end=point(end)))

    def anchor(self, *args: object) -> None:
        """Adds a `anchor` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="anchor", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def color(self, *args: object) -> None:
        """Adds a `color` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="color", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def color_hsb(self, *args: object) -> None:
        """Adds a `colorHsb` command to the sprite."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(CommandOptions(kind="colorHsb", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def additive(self, start_time: float, end_time: Optional[float] = None) -> None:
        """Adds a `ADDITIVE` parameter command to the sprite."""
        self.command(
            CommandOptions(
                kind="parameter",
                easing=OsbEasing.NONE,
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
                easing=OsbEasing.NONE,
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
                easing=OsbEasing.NONE,
                startTime=start_time,
                endTime=start_time if end_time is None else end_time,
                start=1,
                end=1,
                parameter=ParameterType.FLIPVERTICAL,
            )
        )

    def parameter(self, easing: Any, start_time: float, end_time: float, parameter: ParameterType) -> None:
        """Adds a `parameter` command to the sprite."""
        self.command(CommandOptions(kind="parameter", easing=easing, startTime=start_time, endTime=end_time, start=1, end=1, parameter=parameter))

    def position_at(self, time: float) -> Any:
        """Samples position at at `time`."""
        state = self.state_at(time)
        return state["position"]

    def position_x_at(self, time: float) -> Any:
        """Samples position x at at `time`."""
        state = self.state_at(time)
        return state["position"]["x"]

    def position_y_at(self, time: float) -> Any:
        """Samples position y at at `time`."""
        state = self.state_at(time)
        return state["position"]["y"]

    def scale_at(self, time: float) -> Any:
        """Samples scale at at `time`."""
        state = self.state_at(time)
        return state["scale"]

    def scale_x_at(self, time: float) -> Any:
        """Samples scale x at at `time`."""
        state = self.state_at(time)
        return state["scale"]["x"]

    def scale_y_at(self, time: float) -> Any:
        """Samples scale y at at `time`."""
        state = self.state_at(time)
        return state["scale"]["y"]

    def rotation_at(self, time: float) -> Any:
        """Samples rotation at at `time`."""
        state = self.state_at(time)
        return state["rotation"]

    def rotation_x_at(self, time: float) -> Any:
        """Samples rotation x at at `time`."""
        state = self.state_at(time)
        return state["rotation"]

    def rotation_y_at(self, time: float) -> Any:
        """Samples rotation y at at `time`."""
        state = self.state_at(time)
        return state["rotation"]

    def opacity_at(self, time: float) -> Any:
        """Samples opacity at at `time`."""
        state = self.state_at(time)
        return state["opacity"]

    def color_at(self, time: float) -> Any:
        """Samples color at at `time`."""
        state = self.state_at(time)
        return state["color"]

    def anchor_at(self, time: float) -> Any:
        """Samples anchor at at `time`."""
        state = self.state_at(time)
        return state["anchor"]

    def anchor_x_at(self, time: float) -> Any:
        """Samples anchor x at at `time`."""
        state = self.state_at(time)
        return state["anchor"]["x"]

    def anchor_y_at(self, time: float) -> Any:
        """Samples anchor y at at `time`."""
        state = self.state_at(time)
        return state["anchor"]["y"]

    def additive_at(self, time: float) -> Any:
        """Samples additive at at `time`."""
        state = self.state_at(time)
        return state["additive"]

    def flip_h_at(self, time: float) -> Any:
        """Samples flip h at at `time`."""
        state = self.state_at(time)
        return state["flipH"]

    def flip_v_at(self, time: float) -> Any:
        """Samples flip v at at `time`."""
        state = self.state_at(time)
        return state["flipV"]
