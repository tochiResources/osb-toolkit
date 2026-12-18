from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.group_api import GroupAPI
from osbtk.models.easing.osb_easing import OsbEasing
from osbtk.models.easing.easing import Easing
from osbtk.models.easing.cubic_bezier_easing import CubicBezierEasing
from osbtk.models.core.box2 import Box2
from osbtk.models.color.color4 import Color4
from osbtk.models.command.command_request_kind import CommandRequestKind
from osbtk.models.command.command_value import CommandValue
from osbtk.models.api.storyboard.create_animation_request import CreateAnimationRequest
from osbtk.models.api.storyboard.create_sample_request import CreateSampleRequest
from osbtk.models.api.storyboard.create_sprite_request import CreateSpriteRequest
from osbtk.models.easing.easing_value import EasingValue
from osbtk.models.api.storyboard.group_add_index_request import GroupAddIndexRequest
from osbtk.models.api.storyboard.group_bounds_request import GroupBoundsRequest
from osbtk.models.api.storyboard.group_change_position_request import GroupChangePositionRequest
from osbtk.models.api.storyboard.group_clear_commands_request import GroupClearCommandsRequest
from osbtk.models.api.storyboard.group_clear_request import GroupClearRequest
from osbtk.models.api.storyboard.group_command_request import GroupCommandRequest
from osbtk.models.api.storyboard.group_indexes_result import GroupIndexesResult
from osbtk.models.api.storyboard.group_initial_state_request import GroupInitialStateRequest
from osbtk.models.api.storyboard.group_request import GroupRequest
from osbtk.models.api.storyboard.group_reverse_depth_request import GroupReverseDepthRequest
from osbtk.models.api.storyboard.group_time_request import GroupTimeRequest
from osbtk.models.api.storyboard.handle_request import HandleRequest
from osbtk.models.api.storyboard.layer_object_request import LayerObjectRequest
from osbtk.models.api.text.layer_text_create_request import LayerTextCreateRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.core.osb_loop_type import OsbLoopType
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.command.parameter_type import ParameterType
from osbtk.models.api.storyboard.samples_result import SamplesResult
from osbtk.models.storyboard.sprite_command_stats import SpriteCommandStats
from osbtk.models.api.storyboard.sprite_commands_result import SpriteCommandsResult
from osbtk.models.storyboard.sprite_state import SpriteState
from osbtk.models.api.storyboard.sprites_result import SpritesResult
from osbtk.models.command.storyboard_command_kind import StoryboardCommandKind
from osbtk.models.text.text_style import TextStyle
from osbtk.models.text.text_unit import TextUnit
from osbtk.models.api.timeline.time_range_result import TimeRangeResult
from osbtk.models.core.vector2 import Vector2
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import CreateAnimationOptions, CreateSampleOptions, CreateSpriteOptions, GroupAddIndexOptions, GroupBoundsOptions, GroupChangePositionOptions, GroupClearCommandsOptions, GroupClearOptions, GroupCommandOptions, GroupInitialStateOptions, GroupReverseDepthOptions, GroupTimeOptions, LayerObjectOptions, LayerTextCreateOptions, normalize_command_easing, normalize_command_kind, normalize_command_value, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from osbtk.client.runtime.storyboard.animation import Animation
    from osbtk.client.runtime.storyboard.group import Group as GroupRuntime
    from osbtk.client.runtime.storyboard.sample import Sample
    from osbtk.client.runtime.storyboard.sprite import Sprite


class Group(Disposable, ABC):
    """The osb_client `Group` abstract base client."""

    def __init__(self, configuration: ApiClient, api: GroupAPI, handle: int) -> None:
        """Binds this client to a group handle."""
        self._configuration = configuration
        self._api = api
        self._handle = handle
        self._client_closed = False
        self._client_lease = None
    @property
    def handle(self) -> int:
        """The group handle."""
        return self._handle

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

    def __enter__(self) -> "Group":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @abstractmethod
    def _create_sprite_client(self, layer: int, sprite: int) -> Sprite:
        """Creates the public sprite client for a layer/sprite handle pair."""

    @abstractmethod
    def _create_animation_client(self, layer: int, sprite: int) -> Animation:
        """Creates the public animation client for a layer/sprite handle pair."""

    @abstractmethod
    def _create_sample_client(self, layer: int, sample: int) -> Sample:
        """Creates the public sample client for a layer/sample handle pair."""

    @abstractmethod
    def _create_group_client(self, handle: int) -> GroupRuntime:
        """Creates the public group client for a child group handle."""

    @overload
    def add_index(self, index: float) -> None:
        """Record a depth index on the group for ordering diagnostics and exports.

        Args:
            index: The index to record.

        Returns:
            The depth index was recorded on the group
        """
        ...

    @overload
    def add_index(self, options: GroupAddIndexOptions) -> None:
        """Record a depth index on the group for ordering diagnostics and exports.

        Args:
            options: Record a depth index on a group.

        Returns:
            The depth index was recorded on the group
        """
        ...

    def add_index(self, *args: object, **kwargs: object) -> None:
        """Record a depth index on the group for ordering diagnostics and exports.

        Returns:
            The depth index was recorded on the group
        """
        options = args[0] if args and isinstance(args[0], GroupAddIndexOptions) else GroupAddIndexOptions(*args, **kwargs)
        self._api.add_index(GroupAddIndexRequest(layer=self._handle, **to_kwargs(options)))

    @overload
    def change_position(self, osbLayer: OsbLayer) -> None:
        """Move the group to a different standard osu! layer.

        Args:
            osbLayer: The destination osu! layer.

        Returns:
            The group was moved to the requested osu! layer
        """
        ...

    @overload
    def change_position(self, options: GroupChangePositionOptions) -> None:
        """Move the group to a different standard osu! layer.

        Args:
            options: Move a group to another osu! layer (`ChangePosition`).

        Returns:
            The group was moved to the requested osu! layer
        """
        ...

    def change_position(self, *args: object, **kwargs: object) -> None:
        """Move the group to a different standard osu! layer.

        Returns:
            The group was moved to the requested osu! layer
        """
        options = args[0] if args and isinstance(args[0], GroupChangePositionOptions) else GroupChangePositionOptions(*args, **kwargs)
        self._api.change_position(GroupChangePositionRequest(layer=self._handle, **to_kwargs(options)))

    @overload
    def clear_all_commands(self) -> bool:
        """Remove all transform commands from the group and report whether any were cleared.

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool]) -> bool:
        """Remove all transform commands from the group and report whether any were cleared.

        Args:
            cleanCut: Split/trim overlapping commands at the cut boundaries (default `true`).

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool], *, fromTime: Optional[float] = None, toTime: Optional[float] = None) -> bool:
        """Remove all transform commands from the group and report whether any were cleared.

        Args:
            cleanCut: Split/trim overlapping commands at the cut boundaries (default `true`).

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_all_commands(self, options: GroupClearOptions) -> bool:
        """Remove all transform commands from the group and report whether any were cleared.

        Args:
            options: Clear all commands on a group, optionally within a time range.

        Returns:
            Whether any commands were cleared
        """
        ...

    def clear_all_commands(self, *args: object, **kwargs: object) -> bool:
        """Remove all transform commands from the group and report whether any were cleared.

        Returns:
            Whether any commands were cleared
        """
        options = args[0] if args and isinstance(args[0], GroupClearOptions) else GroupClearOptions(*args, **kwargs)
        return self._api.clear_all_commands(GroupClearRequest(layer=self._handle, **to_kwargs(options))).value

    @overload
    def clear_commands(self, kind: StoryboardCommandKind) -> bool:
        """Clear group transform commands matching a kind or time range.

        Args:
            kind: The command kind to clear.

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_commands(self, kind: StoryboardCommandKind, *, cleanCut: Optional[bool] = None, fromTime: Optional[float] = None, toTime: Optional[float] = None) -> bool:
        """Clear group transform commands matching a kind or time range.

        Args:
            kind: The command kind to clear.

        Returns:
            Whether any commands were cleared
        """
        ...

    @overload
    def clear_commands(self, options: GroupClearCommandsOptions) -> bool:
        """Clear group transform commands matching a kind or time range.

        Args:
            options: Clear commands of one kind on a group, optionally within a time range.

        Returns:
            Whether any commands were cleared
        """
        ...

    def clear_commands(self, *args: object, **kwargs: object) -> bool:
        """Clear group transform commands matching a kind or time range.

        Returns:
            Whether any commands were cleared
        """
        options = args[0] if args and isinstance(args[0], GroupClearCommandsOptions) else GroupClearCommandsOptions(*args, **kwargs)
        return self._api.clear_commands(GroupClearCommandsRequest(layer=self._handle, **to_kwargs(options))).value

    @overload
    def command(self, kind: CommandRequestKind, time: float, value: CommandValue) -> None:
        """Append a transform command to the group that applies vector math to all descendant sprites.

        Args:
            kind: The command kind.
            time: The command start time in milliseconds.
            value: The typed start value (scalar, point, color or parameter).

        Returns:
            The transform command was appended to the group
        """
        ...

    @overload
    def command(self, kind: CommandRequestKind, startTime: float, endTime: float, startValue: CommandValue, endValue: CommandValue) -> None:
        """Append a transform command to the group that applies vector math to all descendant sprites.

        Args:
            kind: The command kind.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startValue: The typed start value (scalar, point, color or parameter).
            endValue: The typed end value (scalar, point, color or parameter).

        Returns:
            The transform command was appended to the group
        """
        ...

    @overload
    def command(self, kind: CommandRequestKind, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startValue: CommandValue, endValue: CommandValue) -> None:
        """Append a transform command to the group that applies vector math to all descendant sprites.

        Args:
            kind: The command kind.
            easing: The easing function or custom cubic-bezier curve.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startValue: The typed start value (scalar, point, color or parameter).
            endValue: The typed end value (scalar, point, color or parameter).

        Returns:
            The transform command was appended to the group
        """
        ...

    @overload
    def command(self, kind: CommandRequestKind, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startValue: CommandValue, endValue: CommandValue, *, parameter: Optional[ParameterType] = None) -> None:
        """Append a transform command to the group that applies vector math to all descendant sprites.

        Args:
            kind: The command kind.
            easing: The easing function or custom cubic-bezier curve.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startValue: The typed start value (scalar, point, color or parameter).
            endValue: The typed end value (scalar, point, color or parameter).

        Returns:
            The transform command was appended to the group
        """
        ...

    @overload
    def command(self, options: GroupCommandOptions) -> None:
        """Append a transform command to the group that applies vector math to all descendant sprites.

        Args:
            options: Append a transform command to a group.

        Returns:
            The transform command was appended to the group
        """
        ...

    def command(self, *args: object, **kwargs: object) -> None:
        """Append a transform command to the group that applies vector math to all descendant sprites.

        Returns:
            The transform command was appended to the group
        """
        if len(args) == 1 and isinstance(args[0], GroupCommandOptions):
            options = args[0]
        elif len(args) == 3:
            options = GroupCommandOptions(kind=args[0], startTime=args[1], endTime=args[1], start=args[2], end=args[2])
        elif len(args) == 5:
            options = GroupCommandOptions(kind=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif len(args) == 6:
            options = GroupCommandOptions(kind=args[0], easing=args[1], startTime=args[2], endTime=args[3], start=args[4], end=args[5])
        elif len(args) == 6:
            options = GroupCommandOptions(kind=args[0], easing=args[1], startTime=args[2], endTime=args[3], start=args[4], end=args[5])
        elif not args:
            options = GroupCommandOptions(**kwargs)
        else:
            raise TypeError("command: unsupported arguments")
        options.kind = normalize_command_kind(options.kind)
        options.start = normalize_command_value(options.start)
        options.end = normalize_command_value(options.end)
        options.easing = normalize_command_easing(options.easing)
        self._api.command(GroupCommandRequest(layer=self._handle, **to_kwargs(options)))

    def command_stats(self) -> SpriteCommandStats:
        """Return command counts, costs, bounds and diagnostics for the group transform.

        Returns:
            The group's command statistics
        """
        return self._api.command_stats(GroupRequest(layer=self._handle))

    def commands(self) -> SpriteCommandsResult:
        """Return the group's transform commands, loops and triggers.

        Returns:
            The group's commands, loops and triggers
        """
        return self._api.commands(GroupRequest(layer=self._handle))

    @overload
    def create_animation(self, path: str, frames: int, frameDelay: float, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2) -> Animation:
        """Create an animation sprite inside this group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            frames: The number of frames.
            frameDelay: Delay between frames, in milliseconds.
            loopType: How the animation loops.
            origin: The sprite anchor origin.
            position: The initial position.

        Returns:
            The new animation handle inside the group
        """
        ...

    @overload
    def create_animation(self, path: str, frames: int, frameDelay: float, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2, layer: Optional[str]) -> Animation:
        """Create an animation sprite inside this group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            frames: The number of frames.
            frameDelay: Delay between frames, in milliseconds.
            loopType: How the animation loops.
            origin: The sprite anchor origin.
            position: The initial position.
            layer: The target layer name.

        Returns:
            The new animation handle inside the group
        """
        ...

    @overload
    def create_animation(self, options: CreateAnimationOptions) -> Animation:
        """Create an animation sprite inside this group and return its layer/sprite handle.

        Args:
            options: Create an animation sprite.

        Returns:
            The new animation handle inside the group
        """
        ...

    def create_animation(self, *args: object, **kwargs: object) -> Animation:
        """Create an animation sprite inside this group and return its layer/sprite handle.

        Returns:
            The new animation handle inside the group
        """
        options = args[0] if args and isinstance(args[0], CreateAnimationOptions) else CreateAnimationOptions(*args, **kwargs)
        handle = self._api.create_animation(CreateAnimationRequest(layer_handle=self._handle, **to_kwargs(options)))
        return self._create_animation_client(handle.layer, handle.sprite)

    def create_group(self) -> GroupRuntime:
        """Create a nested child group inside this group and return its handle.

        Returns:
            The created nested group handle under the layer or group
        """
        handle = self._api.create_group(GroupRequest(layer=self._handle))
        return self._create_group_client(handle.layer)

    @overload
    def create_sample(self, path: str, time: float) -> Sample:
        """Create a sound sample inside this group and return its layer/sample handle.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.

        Returns:
            The new sample handle inside the group
        """
        ...

    @overload
    def create_sample(self, path: str, time: float, volume: Optional[float]) -> Sample:
        """Create a sound sample inside this group and return its layer/sample handle.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).

        Returns:
            The new sample handle inside the group
        """
        ...

    @overload
    def create_sample(self, path: str, time: float, volume: Optional[float], layer: Optional[str]) -> Sample:
        """Create a sound sample inside this group and return its layer/sample handle.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).
            layer: The target layer name.

        Returns:
            The new sample handle inside the group
        """
        ...

    @overload
    def create_sample(self, options: CreateSampleOptions) -> Sample:
        """Create a sound sample inside this group and return its layer/sample handle.

        Args:
            options: Create a sound sample on a layer.

        Returns:
            The new sample handle inside the group
        """
        ...

    def create_sample(self, *args: object, **kwargs: object) -> Sample:
        """Create a sound sample inside this group and return its layer/sample handle.

        Returns:
            The new sample handle inside the group
        """
        options = args[0] if args and isinstance(args[0], CreateSampleOptions) else CreateSampleOptions(*args, **kwargs)
        handle = self._api.create_sample(CreateSampleRequest(layer_handle=self._handle, **to_kwargs(options)))
        return self._create_sample_client(handle.layer, handle.sample)

    @overload
    def create_sprite(self, path: str, origin: OsbOrigin) -> Sprite:
        """Create a sprite inside this group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            origin: The sprite anchor origin.

        Returns:
            The new sprite handle inside the group
        """
        ...

    @overload
    def create_sprite(self, path: str, origin: OsbOrigin, position: Optional[Vector2]) -> Sprite:
        """Create a sprite inside this group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            origin: The sprite anchor origin.
            position: The initial position; omitted means the sprite's default.

        Returns:
            The new sprite handle inside the group
        """
        ...

    @overload
    def create_sprite(self, path: str, origin: OsbOrigin, position: Optional[Vector2], layer: Optional[str]) -> Sprite:
        """Create a sprite inside this group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            origin: The sprite anchor origin.
            position: The initial position; omitted means the sprite's default.
            layer: The target layer name.

        Returns:
            The new sprite handle inside the group
        """
        ...

    @overload
    def create_sprite(self, options: CreateSpriteOptions) -> Sprite:
        """Create a sprite inside this group and return its layer/sprite handle.

        Args:
            options: Create a sprite.

        Returns:
            The new sprite handle inside the group
        """
        ...

    def create_sprite(self, *args: object, **kwargs: object) -> Sprite:
        """Create a sprite inside this group and return its layer/sprite handle.

        Returns:
            The new sprite handle inside the group
        """
        options = args[0] if args and isinstance(args[0], CreateSpriteOptions) else CreateSpriteOptions(*args, **kwargs)
        handle = self._api.create_sprite(CreateSpriteRequest(layer_handle=self._handle, **to_kwargs(options)))
        return self._create_sprite_client(handle.layer, handle.sprite)

    @overload
    def create_text(self, text: str) -> GroupRuntime:
        """Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

        Args:
            text: The text.

        Returns:
            The group holding the text's unit sprites, in reading order
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2]) -> GroupRuntime:
        """Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

        Args:
            text: The text.
            position: The group position in storyboard pixels.

        Returns:
            The group holding the text's unit sprites, in reading order
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2], unit: Optional[TextUnit]) -> GroupRuntime:
        """Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

        Args:
            text: The text.
            position: The group position in storyboard pixels.
            unit: How the text is split into sprites.

        Returns:
            The group holding the text's unit sprites, in reading order
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2], unit: Optional[TextUnit], style: Optional[TextStyle]) -> GroupRuntime:
        """Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

        Args:
            text: The text.
            position: The group position in storyboard pixels.
            unit: How the text is split into sprites.
            style: The style.

        Returns:
            The group holding the text's unit sprites, in reading order
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2], unit: Optional[TextUnit], style: Optional[TextStyle], *, anchor: Optional[OsbOrigin] = None, directory: Optional[str] = None) -> GroupRuntime:
        """Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

        Args:
            text: The text.
            position: The group position in storyboard pixels.
            unit: How the text is split into sprites.
            style: The style.

        Returns:
            The group holding the text's unit sprites, in reading order
        """
        ...

    @overload
    def create_text(self, options: LayerTextCreateOptions) -> GroupRuntime:
        """Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

        Args:
            options: A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.

        Returns:
            The group holding the text's unit sprites, in reading order
        """
        ...

    def create_text(self, *args: object, **kwargs: object) -> GroupRuntime:
        """Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

        Returns:
            The group holding the text's unit sprites, in reading order
        """
        options = args[0] if args and isinstance(args[0], LayerTextCreateOptions) else LayerTextCreateOptions(*args, **kwargs)
        handle = self._api.create_text(LayerTextCreateRequest(layer=self._handle, **to_kwargs(options)))
        return self._create_group_client(handle.layer)

    def discard(self) -> int:
        """Discard the group and its contents from the storyboard, returning the top-level layer count.

        Returns:
            The remaining top-level layer count
        """
        return self._api.discard(GroupRequest(layer=self._handle)).layer_count

    def discard_sprite(self, sprite: int) -> bool:
        """Exclude a direct child sprite of the group from output and report whether it existed.

        Args:
            sprite: The sprite handle.

        Returns:
            Whether the sprite was discarded
        """
        return self._api.discard_sprite(HandleRequest(layer=self._handle, sprite=sprite)).value

    def flush(self) -> int:
        """Flush zero-duration sprites from the group and return the removed count.

        Returns:
            The number of sprites removed
        """
        return self._api.flush(GroupRequest(layer=self._handle)).removed

    @overload
    def get_animation(self, index: int) -> Animation:
        """Look up a animation on the group by index.

        Args:
            index: The index among the layer's sprites, animations or samples.

        Returns:
            The animation handle
        """
        ...

    @overload
    def get_animation(self, options: LayerObjectOptions) -> Animation:
        """Look up a animation on the group by index.

        Args:
            options: Look up a sprite, animation or sample on a layer or group by index.

        Returns:
            The animation handle
        """
        ...

    def get_animation(self, *args: object, **kwargs: object) -> Animation:
        """Look up a animation on the group by index.

        Returns:
            The animation handle
        """
        options = args[0] if args and isinstance(args[0], LayerObjectOptions) else LayerObjectOptions(*args, **kwargs)
        handle = self._api.get_animation(LayerObjectRequest(layer=self._handle, **to_kwargs(options)))
        return self._create_animation_client(handle.layer, handle.sprite)

    @overload
    def get_sample(self, index: int) -> Sample:
        """Look up a sample on the group by index.

        Args:
            index: The index among the layer's sprites, animations or samples.

        Returns:
            The sample handle
        """
        ...

    @overload
    def get_sample(self, options: LayerObjectOptions) -> Sample:
        """Look up a sample on the group by index.

        Args:
            options: Look up a sprite, animation or sample on a layer or group by index.

        Returns:
            The sample handle
        """
        ...

    def get_sample(self, *args: object, **kwargs: object) -> Sample:
        """Look up a sample on the group by index.

        Returns:
            The sample handle
        """
        options = args[0] if args and isinstance(args[0], LayerObjectOptions) else LayerObjectOptions(*args, **kwargs)
        handle = self._api.get_sample(LayerObjectRequest(layer=self._handle, **to_kwargs(options)))
        return self._create_sample_client(handle.layer, handle.sample)

    @overload
    def get_sprite(self, index: int) -> Sprite:
        """Look up a sprite (animations excluded) on the group by index.

        Args:
            index: The index among the layer's sprites, animations or samples.

        Returns:
            The sprite handle
        """
        ...

    @overload
    def get_sprite(self, options: LayerObjectOptions) -> Sprite:
        """Look up a sprite (animations excluded) on the group by index.

        Args:
            options: Look up a sprite, animation or sample on a layer or group by index.

        Returns:
            The sprite handle
        """
        ...

    def get_sprite(self, *args: object, **kwargs: object) -> Sprite:
        """Look up a sprite (animations excluded) on the group by index.

        Returns:
            The sprite handle
        """
        options = args[0] if args and isinstance(args[0], LayerObjectOptions) else LayerObjectOptions(*args, **kwargs)
        handle = self._api.get_sprite(LayerObjectRequest(layer=self._handle, **to_kwargs(options)))
        return self._create_sprite_client(handle.layer, handle.sprite)

    @overload
    def in_screen_bounds(self, time: float, size: Vector2) -> bool:
        """Check whether the group's sampled bounds intersect the screen at a time.

        Args:
            time: The sample time in milliseconds.
            size: The group bitmap size in pixels.

        Returns:
            Whether the group's bounds intersect the screen
        """
        ...

    @overload
    def in_screen_bounds(self, time: float, size: Vector2, *, bounds: Optional[Box2] = None, originOffset: Optional[Vector2] = None) -> bool:
        """Check whether the group's sampled bounds intersect the screen at a time.

        Args:
            time: The sample time in milliseconds.
            size: The group bitmap size in pixels.

        Returns:
            Whether the group's bounds intersect the screen
        """
        ...

    @overload
    def in_screen_bounds(self, options: GroupBoundsOptions) -> bool:
        """Check whether the group's sampled bounds intersect the screen at a time.

        Args:
            options: Check whether a group's sampled bounds intersect the screen.

        Returns:
            Whether the group's bounds intersect the screen
        """
        ...

    def in_screen_bounds(self, *args: object, **kwargs: object) -> bool:
        """Check whether the group's sampled bounds intersect the screen at a time.

        Returns:
            Whether the group's bounds intersect the screen
        """
        options = args[0] if args and isinstance(args[0], GroupBoundsOptions) else GroupBoundsOptions(*args, **kwargs)
        return self._api.in_screen_bounds(GroupBoundsRequest(layer=self._handle, **to_kwargs(options))).value

    def indexes(self) -> GroupIndexesResult:
        """Return the group's recorded depth indexes with their lowest and highest bounds.

        Returns:
            The group's indexes and bounds
        """
        return self._api.indexes(GroupRequest(layer=self._handle))

    @overload
    def is_active(self, time: float) -> bool:
        """Return whether any group transform command is active at the requested time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Whether a group command is active
        """
        ...

    @overload
    def is_active(self, options: GroupTimeOptions) -> bool:
        """Return whether any group transform command is active at the requested time.

        Args:
            options: Sample a group's transform at a time.

        Returns:
            Whether a group command is active
        """
        ...

    def is_active(self, *args: object, **kwargs: object) -> bool:
        """Return whether any group transform command is active at the requested time.

        Returns:
            Whether a group command is active
        """
        options = args[0] if args and isinstance(args[0], GroupTimeOptions) else GroupTimeOptions(*args, **kwargs)
        return self._api.is_active(GroupTimeRequest(layer=self._handle, **to_kwargs(options))).value

    def move_to_bottom(self) -> None:
        """Move the group first among its siblings so it draws below them.

        Returns:
            The group was moved to draw below its siblings
        """
        self._api.move_to_bottom(GroupRequest(layer=self._handle))

    def move_to_top(self) -> None:
        """Move the group last among its siblings so it draws above them.

        Returns:
            The group was moved to draw above its siblings
        """
        self._api.move_to_top(GroupRequest(layer=self._handle))

    @overload
    def reverse_depth(self, value: bool) -> None:
        """Set whether the group's children are emitted in reverse depth order.

        Args:
            value: Whether children are emitted in reverse order.

        Returns:
            The group reverse-depth flag was updated
        """
        ...

    @overload
    def reverse_depth(self, options: GroupReverseDepthOptions) -> None:
        """Set whether the group's children are emitted in reverse depth order.

        Args:
            options: Set a group's reverse-depth flag.

        Returns:
            The group reverse-depth flag was updated
        """
        ...

    def reverse_depth(self, *args: object, **kwargs: object) -> None:
        """Set whether the group's children are emitted in reverse depth order.

        Returns:
            The group reverse-depth flag was updated
        """
        options = args[0] if args and isinstance(args[0], GroupReverseDepthOptions) else GroupReverseDepthOptions(*args, **kwargs)
        self._api.reverse_depth(GroupReverseDepthRequest(layer=self._handle, **to_kwargs(options)))

    def samples(self) -> SamplesResult:
        """Return the sound samples directly attached to this group.

        Returns:
            The group's sound samples
        """
        return self._api.samples(GroupRequest(layer=self._handle))

    @overload
    def set_initial_state(self) -> SpriteState:
        """Update the group's initial position, scale, rotation, opacity, color, anchor or flags.

        Returns:
            The updated group state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool]) -> SpriteState:
        """Update the group's initial position, scale, rotation, opacity, color, anchor or flags.

        Args:
            additive: The new initial additive flag.

        Returns:
            The updated group state
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], *, anchor: Optional[Vector2] = None, color: Optional[Color4] = None, flipH: Optional[bool] = None, flipV: Optional[bool] = None, opacity: Optional[float] = None, position: Optional[Vector2] = None, rotation: Optional[float] = None, scale: Optional[Vector2] = None) -> SpriteState:
        """Update the group's initial position, scale, rotation, opacity, color, anchor or flags.

        Args:
            additive: The new initial additive flag.

        Returns:
            The updated group state
        """
        ...

    @overload
    def set_initial_state(self, options: GroupInitialStateOptions) -> SpriteState:
        """Update the group's initial position, scale, rotation, opacity, color, anchor or flags.

        Args:
            options: Update a group's initial transform state.

        Returns:
            The updated group state
        """
        ...

    def set_initial_state(self, *args: object, **kwargs: object) -> SpriteState:
        """Update the group's initial position, scale, rotation, opacity, color, anchor or flags.

        Returns:
            The updated group state
        """
        options = args[0] if args and isinstance(args[0], GroupInitialStateOptions) else GroupInitialStateOptions(*args, **kwargs)
        return self._api.set_initial_state(GroupInitialStateRequest(layer=self._handle, **to_kwargs(options)))

    def sprites(self) -> SpritesResult:
        """Return the sprites directly attached to this group.

        Returns:
            The group's sprites
        """
        return self._api.sprites(GroupRequest(layer=self._handle))

    @overload
    def state_at(self, time: float) -> SpriteState:
        """Sample the group's transform state at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            The sampled group state
        """
        ...

    @overload
    def state_at(self, options: GroupTimeOptions) -> SpriteState:
        """Sample the group's transform state at a time.

        Args:
            options: Sample a group's transform at a time.

        Returns:
            The sampled group state
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> SpriteState:
        """Sample the group's transform state at a time.

        Returns:
            The sampled group state
        """
        options = args[0] if args and isinstance(args[0], GroupTimeOptions) else GroupTimeOptions(*args, **kwargs)
        return self._api.state_at(GroupTimeRequest(layer=self._handle, **to_kwargs(options)))

    def time_range(self) -> TimeRangeResult:
        """Return the group's transform command time span.

        Returns:
            The group's transform time span
        """
        return self._api.time_range(GroupRequest(layer=self._handle))

    def move_x(self, *args: object) -> None:
        """Adds a `moveX` command to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(GroupCommandOptions(kind="moveX", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def move_y(self, *args: object) -> None:
        """Adds a `moveY` command to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(GroupCommandOptions(kind="moveY", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def scale(self, *args: object) -> None:
        """Adds a `scale` command to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(GroupCommandOptions(kind="scale", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def scale_x(self, *args: object) -> None:
        """Adds a `scale` command to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(GroupCommandOptions(kind="scale", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def scale_y(self, *args: object) -> None:
        """Adds a `scale` command to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(GroupCommandOptions(kind="scale", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def rotate(self, *args: object) -> None:
        """Adds a `rotate` command to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(GroupCommandOptions(kind="rotate", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def rotate_x(self, *args: object) -> None:
        """Adds a `rotate` command to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(GroupCommandOptions(kind="rotate", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def rotate_y(self, *args: object) -> None:
        """Adds a `rotate` command to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(GroupCommandOptions(kind="rotate", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def fade(self, *args: object) -> None:
        """Adds a `fade` command to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(GroupCommandOptions(kind="fade", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def move(self, *args: object) -> None:
        """Adds a `move` command to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(GroupCommandOptions(kind="move", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def scale_vec(self, *args: object) -> None:
        """Adds a `scaleVec` command to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(GroupCommandOptions(kind="scaleVec", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def anchor_x(self, *args: object) -> None:
        """Adds a `anchor` command on the X axis to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        point = lambda value: {"x": value if "x" == "x" else 0, "y": value if "x" == "y" else 0}
        self.command(GroupCommandOptions(kind="anchor", easing=easing, startTime=start_time, endTime=end_time, start=point(start), end=point(end)))

    def anchor_y(self, *args: object) -> None:
        """Adds a `anchor` command on the Y axis to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        point = lambda value: {"x": value if "y" == "x" else 0, "y": value if "y" == "y" else 0}
        self.command(GroupCommandOptions(kind="anchor", easing=easing, startTime=start_time, endTime=end_time, start=point(start), end=point(end)))

    def anchor(self, *args: object) -> None:
        """Adds a `anchor` command to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(GroupCommandOptions(kind="anchor", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def color(self, *args: object) -> None:
        """Adds a `color` command to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(GroupCommandOptions(kind="color", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def color_hsb(self, *args: object) -> None:
        """Adds a `colorHsb` command to the group."""
        if isinstance(args[0], (OsbEasing, Easing, CubicBezierEasing, list, tuple, str)) or (isinstance(args[0], dict) and "x1" in args[0]):
            easing, start_time, end_time, start, end = args
        elif len(args) == 4:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args
        else:
            easing = OsbEasing.NONE
            start_time, end_time, start, end = args[0], args[0], args[1], args[1]
        self.command(GroupCommandOptions(kind="colorHsb", easing=easing, startTime=start_time, endTime=end_time, start=start, end=end))

    def additive(self, start_time: float, end_time: Optional[float] = None) -> None:
        """Adds a `ADDITIVE` parameter command to the group."""
        self.command(
            GroupCommandOptions(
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
        """Adds a `FLIPHORIZONTAL` parameter command to the group."""
        self.command(
            GroupCommandOptions(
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
        """Adds a `FLIPVERTICAL` parameter command to the group."""
        self.command(
            GroupCommandOptions(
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
        """Adds a `parameter` command to the group."""
        self.command(GroupCommandOptions(kind="parameter", easing=easing, startTime=start_time, endTime=end_time, start=1, end=1, parameter=parameter))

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
