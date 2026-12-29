from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.layer_api import LayerAPI
from osbtk.models.storyboard.active_span import ActiveSpan
from osbtk.models.beatmap.beatmap import Beatmap
from osbtk.models.api.storyboard.create_animation_request import CreateAnimationRequest
from osbtk.models.api.storyboard.create_sample_request import CreateSampleRequest
from osbtk.models.api.storyboard.create_sprite_request import CreateSpriteRequest
from osbtk.models.media.gameplay_options import GameplayOptions
from osbtk.models.api.storyboard.group_add_index_request import GroupAddIndexRequest
from osbtk.models.api.storyboard.group_change_position_request import GroupChangePositionRequest
from osbtk.models.api.storyboard.group_indexes_result import GroupIndexesResult
from osbtk.models.api.storyboard.group_request import GroupRequest
from osbtk.models.api.storyboard.group_reverse_depth_request import GroupReverseDepthRequest
from osbtk.models.api.storyboard.handle_request import HandleRequest
from osbtk.models.api.text.layer_autopilot_cursor_create_request import LayerAutopilotCursorCreateRequest
from osbtk.models.api.storyboard.layer_configure_request import LayerConfigureRequest
from osbtk.models.api.text.layer_hitobjects_create_request import LayerHitobjectsCreateRequest
from osbtk.models.api.storyboard.layer_object_request import LayerObjectRequest
from osbtk.models.api.text.layer_spinner_create_request import LayerSpinnerCreateRequest
from osbtk.models.api.text.layer_text_create_request import LayerTextCreateRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.core.osb_loop_type import OsbLoopType
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.media.replay_mode import ReplayMode
from osbtk.models.api.storyboard.samples_result import SamplesResult
from osbtk.models.api.storyboard.sprites_result import SpritesResult
from osbtk.models.text.text_style import TextStyle
from osbtk.models.text.text_unit import TextUnit
from osbtk.models.core.vector2 import Vector2
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import CreateAnimationOptions, CreateSampleOptions, CreateSpriteOptions, GroupAddIndexOptions, GroupChangePositionOptions, GroupReverseDepthOptions, LayerAutopilotCursorCreateOptions, LayerConfigureOptions, LayerHitobjectsCreateOptions, LayerObjectOptions, LayerSpinnerCreateOptions, LayerTextCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from osbtk.client.runtime.storyboard.animation import Animation
    from osbtk.client.runtime.storyboard.group import Group
    from osbtk.client.runtime.storyboard.sample import Sample
    from osbtk.client.runtime.storyboard.sprite import Sprite


class Layer(Disposable, ABC):
    """The osb_client `Layer` abstract base client."""

    def __init__(self, configuration: ApiClient, api: LayerAPI, handle: int) -> None:
        """Binds this client to a layer handle."""
        self._configuration = configuration
        self._api = api
        self._handle = handle
        self._client_closed = False
        self._client_lease = None
    @property
    def handle(self) -> int:
        """The layer handle."""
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

    def __enter__(self) -> "Layer":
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
    def _create_group_client(self, handle: int) -> Group:
        """Creates the public group client for a child group handle."""

    @overload
    def add_index(self, index: float) -> None:
        """Record a depth index on the layer or group for ordering diagnostics and exports.

        Args:
            index: The index to record.

        Returns:
            The depth index was recorded on the layer or group
        """
        ...

    @overload
    def add_index(self, options: GroupAddIndexOptions) -> None:
        """Record a depth index on the layer or group for ordering diagnostics and exports.

        Args:
            options: Record a depth index on a group.

        Returns:
            The depth index was recorded on the layer or group
        """
        ...

    def add_index(self, *args: object, **kwargs: object) -> None:
        """Record a depth index on the layer or group for ordering diagnostics and exports.

        Returns:
            The depth index was recorded on the layer or group
        """
        options = args[0] if args and isinstance(args[0], GroupAddIndexOptions) else GroupAddIndexOptions(*args, **kwargs)
        self._api.add_index(GroupAddIndexRequest(layer=self._handle, **to_kwargs(options)))

    @overload
    def change_position(self, osbLayer: OsbLayer) -> None:
        """Move the layer or group to a different standard osu! layer.

        Args:
            osbLayer: The destination osu! layer.

        Returns:
            The layer or group was moved to the requested osu! layer
        """
        ...

    @overload
    def change_position(self, options: GroupChangePositionOptions) -> None:
        """Move the layer or group to a different standard osu! layer.

        Args:
            options: Move a group to another osu! layer (`ChangePosition`).

        Returns:
            The layer or group was moved to the requested osu! layer
        """
        ...

    def change_position(self, *args: object, **kwargs: object) -> None:
        """Move the layer or group to a different standard osu! layer.

        Returns:
            The layer or group was moved to the requested osu! layer
        """
        options = args[0] if args and isinstance(args[0], GroupChangePositionOptions) else GroupChangePositionOptions(*args, **kwargs)
        self._api.change_position(GroupChangePositionRequest(layer=self._handle, **to_kwargs(options)))

    def configure(self, options: LayerConfigureOptions) -> None:
        """Set the layer's or group's static configuration: reverse depth and in/out points applied to every sprite and sample in it (intersected with their own).

        Returns:
            The layer configuration was updated
        """
        self._api.configure(LayerConfigureRequest(layer=self._handle, **to_kwargs(options)))

    @overload
    def create_animation(self, path: str, frames: int, frameDelay: float, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2) -> Animation:
        """Create an animation sprite on a layer or group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            frames: The number of frames.
            frameDelay: Delay between frames, in milliseconds.
            loopType: How the animation loops.
            origin: The sprite anchor origin.
            position: The initial position.

        Returns:
            The new animation handle on the layer or group
        """
        ...

    @overload
    def create_animation(self, path: str, frames: int, frameDelay: float, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2, layer: Optional[str]) -> Animation:
        """Create an animation sprite on a layer or group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            frames: The number of frames.
            frameDelay: Delay between frames, in milliseconds.
            loopType: How the animation loops.
            origin: The sprite anchor origin.
            position: The initial position.
            layer: The target layer name.

        Returns:
            The new animation handle on the layer or group
        """
        ...

    @overload
    def create_animation(self, options: CreateAnimationOptions) -> Animation:
        """Create an animation sprite on a layer or group and return its layer/sprite handle.

        Args:
            options: Create an animation sprite.

        Returns:
            The new animation handle on the layer or group
        """
        ...

    def create_animation(self, *args: object, **kwargs: object) -> Animation:
        """Create an animation sprite on a layer or group and return its layer/sprite handle.

        Returns:
            The new animation handle on the layer or group
        """
        options = args[0] if args and isinstance(args[0], CreateAnimationOptions) else CreateAnimationOptions(*args, **kwargs)
        handle = self._api.create_animation(CreateAnimationRequest(layer_handle=self._handle, **to_kwargs(options)))
        return self._create_animation_client(handle.layer, handle.sprite)

    @overload
    def create_gameplay_cursor(self) -> Group:
        """Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.

        Returns:
            The group holding the cursor's sprites and commands
        """
        ...

    @overload
    def create_gameplay_cursor(self, beatmap: Optional[Beatmap]) -> Group:
        """Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.

        Returns:
            The group holding the cursor's sprites and commands
        """
        ...

    @overload
    def create_gameplay_cursor(self, beatmap: Optional[Beatmap], replayPath: Optional[str]) -> Group:
        """Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.

        Returns:
            The group holding the cursor's sprites and commands
        """
        ...

    @overload
    def create_gameplay_cursor(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode]) -> Group:
        """Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).

        Returns:
            The group holding the cursor's sprites and commands
        """
        ...

    @overload
    def create_gameplay_cursor(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions]) -> Group:
        """Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.

        Returns:
            The group holding the cursor's sprites and commands
        """
        ...

    @overload
    def create_gameplay_cursor(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions], mods: Optional[List[str]]) -> Group:
        """Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.

        Returns:
            The group holding the cursor's sprites and commands
        """
        ...

    @overload
    def create_gameplay_cursor(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str]) -> Group:
        """Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).

        Returns:
            The group holding the cursor's sprites and commands
        """
        ...

    @overload
    def create_gameplay_cursor(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str]) -> Group:
        """Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).

        Returns:
            The group holding the cursor's sprites and commands
        """
        ...

    @overload
    def create_gameplay_cursor(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str], name: Optional[str]) -> Group:
        """Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
            name: An optional group/node label for `Layer2d`/`Layer3d` operations.

        Returns:
            The group holding the cursor's sprites and commands
        """
        ...

    @overload
    def create_gameplay_cursor(self, options: LayerAutopilotCursorCreateOptions) -> Group:
        """Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.

        Args:
            options: Create an autopilot/replay cursor on a layer.

        Returns:
            The group holding the cursor's sprites and commands
        """
        ...

    def create_gameplay_cursor(self, *args: object, **kwargs: object) -> Group:
        """Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.

        Returns:
            The group holding the cursor's sprites and commands
        """
        options = args[0] if args and isinstance(args[0], LayerAutopilotCursorCreateOptions) else LayerAutopilotCursorCreateOptions(*args, **kwargs)
        handle = self._api.create_gameplay_cursor(LayerAutopilotCursorCreateRequest(layer=self._handle, **to_kwargs(options)))
        return self._create_group_client(handle.layer)

    @overload
    def create_gameplay_hitobjects(self) -> Group:
        """Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Returns:
            The group holding the gameplay's sprites and commands
        """
        ...

    @overload
    def create_gameplay_hitobjects(self, beatmap: Optional[Beatmap]) -> Group:
        """Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.

        Returns:
            The group holding the gameplay's sprites and commands
        """
        ...

    @overload
    def create_gameplay_hitobjects(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions]) -> Group:
        """Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.

        Returns:
            The group holding the gameplay's sprites and commands
        """
        ...

    @overload
    def create_gameplay_hitobjects(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]]) -> Group:
        """Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.

        Returns:
            The group holding the gameplay's sprites and commands
        """
        ...

    @overload
    def create_gameplay_hitobjects(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str]) -> Group:
        """Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).

        Returns:
            The group holding the gameplay's sprites and commands
        """
        ...

    @overload
    def create_gameplay_hitobjects(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str]) -> Group:
        """Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).

        Returns:
            The group holding the gameplay's sprites and commands
        """
        ...

    @overload
    def create_gameplay_hitobjects(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str], name: Optional[str]) -> Group:
        """Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
            name: An optional group/node label for `Layer2d`/`Layer3d` operations.

        Returns:
            The group holding the gameplay's sprites and commands
        """
        ...

    @overload
    def create_gameplay_hitobjects(self, options: LayerHitobjectsCreateOptions) -> Group:
        """Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Args:
            options: Create the beatmap's hit objects (circles, sliders and spinners) on a layer.

        Returns:
            The group holding the gameplay's sprites and commands
        """
        ...

    def create_gameplay_hitobjects(self, *args: object, **kwargs: object) -> Group:
        """Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Returns:
            The group holding the gameplay's sprites and commands
        """
        options = args[0] if args and isinstance(args[0], LayerHitobjectsCreateOptions) else LayerHitobjectsCreateOptions(*args, **kwargs)
        handle = self._api.create_gameplay_hitobjects(LayerHitobjectsCreateRequest(layer=self._handle, **to_kwargs(options)))
        return self._create_group_client(handle.layer)

    @overload
    def create_gameplay_spinners(self) -> Group:
        """Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Returns:
            The group holding the spinner sprites and commands
        """
        ...

    @overload
    def create_gameplay_spinners(self, beatmap: Optional[Beatmap]) -> Group:
        """Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.

        Returns:
            The group holding the spinner sprites and commands
        """
        ...

    @overload
    def create_gameplay_spinners(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions]) -> Group:
        """Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.

        Returns:
            The group holding the spinner sprites and commands
        """
        ...

    @overload
    def create_gameplay_spinners(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]]) -> Group:
        """Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.

        Returns:
            The group holding the spinner sprites and commands
        """
        ...

    @overload
    def create_gameplay_spinners(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str]) -> Group:
        """Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).

        Returns:
            The group holding the spinner sprites and commands
        """
        ...

    @overload
    def create_gameplay_spinners(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str]) -> Group:
        """Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).

        Returns:
            The group holding the spinner sprites and commands
        """
        ...

    @overload
    def create_gameplay_spinners(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str], name: Optional[str]) -> Group:
        """Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
            name: An optional group/node label for `Layer2d`/`Layer3d` operations.

        Returns:
            The group holding the spinner sprites and commands
        """
        ...

    @overload
    def create_gameplay_spinners(self, options: LayerSpinnerCreateOptions) -> Group:
        """Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Args:
            options: Create the beatmap's spinners on a layer.

        Returns:
            The group holding the spinner sprites and commands
        """
        ...

    def create_gameplay_spinners(self, *args: object, **kwargs: object) -> Group:
        """Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

        Returns:
            The group holding the spinner sprites and commands
        """
        options = args[0] if args and isinstance(args[0], LayerSpinnerCreateOptions) else LayerSpinnerCreateOptions(*args, **kwargs)
        handle = self._api.create_gameplay_spinners(LayerSpinnerCreateRequest(layer=self._handle, **to_kwargs(options)))
        return self._create_group_client(handle.layer)

    def create_group(self) -> Group:
        """Create a nested child group under this layer or group and return its handle.

        Returns:
            The created group handle inside the parent group
        """
        handle = self._api.create_group(GroupRequest(layer=self._handle))
        return self._create_group_client(handle.layer)

    @overload
    def create_sample(self, path: str, time: float) -> Sample:
        """Create a sound sample on a layer or group and return its layer/sample handle.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.

        Returns:
            The new sample handle on the layer or group
        """
        ...

    @overload
    def create_sample(self, path: str, time: float, volume: Optional[float]) -> Sample:
        """Create a sound sample on a layer or group and return its layer/sample handle.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).

        Returns:
            The new sample handle on the layer or group
        """
        ...

    @overload
    def create_sample(self, path: str, time: float, volume: Optional[float], layer: Optional[str]) -> Sample:
        """Create a sound sample on a layer or group and return its layer/sample handle.

        Args:
            path: The sample path (relative to the mapset).
            time: The sample time in milliseconds.
            volume: The sample volume (`0..=100`).
            layer: The target layer name.

        Returns:
            The new sample handle on the layer or group
        """
        ...

    @overload
    def create_sample(self, options: CreateSampleOptions) -> Sample:
        """Create a sound sample on a layer or group and return its layer/sample handle.

        Args:
            options: Create a sound sample on a layer.

        Returns:
            The new sample handle on the layer or group
        """
        ...

    def create_sample(self, *args: object, **kwargs: object) -> Sample:
        """Create a sound sample on a layer or group and return its layer/sample handle.

        Returns:
            The new sample handle on the layer or group
        """
        options = args[0] if args and isinstance(args[0], CreateSampleOptions) else CreateSampleOptions(*args, **kwargs)
        handle = self._api.create_sample(CreateSampleRequest(layer_handle=self._handle, **to_kwargs(options)))
        return self._create_sample_client(handle.layer, handle.sample)

    @overload
    def create_sprite(self, path: str, origin: OsbOrigin) -> Sprite:
        """Create a sprite on a layer or group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            origin: The sprite anchor origin.

        Returns:
            The new sprite handle on the layer or group
        """
        ...

    @overload
    def create_sprite(self, path: str, origin: OsbOrigin, position: Optional[Vector2]) -> Sprite:
        """Create a sprite on a layer or group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            origin: The sprite anchor origin.
            position: The initial position; omitted means the sprite's default.

        Returns:
            The new sprite handle on the layer or group
        """
        ...

    @overload
    def create_sprite(self, path: str, origin: OsbOrigin, position: Optional[Vector2], layer: Optional[str]) -> Sprite:
        """Create a sprite on a layer or group and return its layer/sprite handle.

        Args:
            path: The texture path (relative to the mapset).
            origin: The sprite anchor origin.
            position: The initial position; omitted means the sprite's default.
            layer: The target layer name.

        Returns:
            The new sprite handle on the layer or group
        """
        ...

    @overload
    def create_sprite(self, options: CreateSpriteOptions) -> Sprite:
        """Create a sprite on a layer or group and return its layer/sprite handle.

        Args:
            options: Create a sprite.

        Returns:
            The new sprite handle on the layer or group
        """
        ...

    def create_sprite(self, *args: object, **kwargs: object) -> Sprite:
        """Create a sprite on a layer or group and return its layer/sprite handle.

        Returns:
            The new sprite handle on the layer or group
        """
        options = args[0] if args and isinstance(args[0], CreateSpriteOptions) else CreateSpriteOptions(*args, **kwargs)
        handle = self._api.create_sprite(CreateSpriteRequest(layer_handle=self._handle, **to_kwargs(options)))
        return self._create_sprite_client(handle.layer, handle.sprite)

    @overload
    def create_text(self, text: str) -> Group:
        """Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

        Args:
            text: The text.

        Returns:
            The group holding the text's unit sprites, in reading order
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2]) -> Group:
        """Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

        Args:
            text: The text.
            position: The group position in storyboard pixels.

        Returns:
            The group holding the text's unit sprites, in reading order
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2], unit: Optional[TextUnit]) -> Group:
        """Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

        Args:
            text: The text.
            position: The group position in storyboard pixels.
            unit: How the text is split into sprites.

        Returns:
            The group holding the text's unit sprites, in reading order
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2], unit: Optional[TextUnit], style: Optional[TextStyle]) -> Group:
        """Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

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
    def create_text(self, text: str, position: Optional[Vector2], unit: Optional[TextUnit], style: Optional[TextStyle], *, anchor: Optional[OsbOrigin] = None, directory: Optional[str] = None) -> Group:
        """Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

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
    def create_text(self, options: LayerTextCreateOptions) -> Group:
        """Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

        Args:
            options: A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.

        Returns:
            The group holding the text's unit sprites, in reading order
        """
        ...

    def create_text(self, *args: object, **kwargs: object) -> Group:
        """Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

        Returns:
            The group holding the text's unit sprites, in reading order
        """
        options = args[0] if args and isinstance(args[0], LayerTextCreateOptions) else LayerTextCreateOptions(*args, **kwargs)
        handle = self._api.create_text(LayerTextCreateRequest(layer=self._handle, **to_kwargs(options)))
        return self._create_group_client(handle.layer)

    def discard(self) -> int:
        """Discard the layer or group and its contents from the storyboard, returning the top-level layer count.

        Returns:
            The remaining top-level layer count
        """
        return self._api.discard(GroupRequest(layer=self._handle)).layer_count

    def discard_sprite(self, sprite: int) -> bool:
        """Exclude a sprite from storyboard output and report whether it existed.

        Args:
            sprite: The sprite handle.

        Returns:
            Whether the sprite was discarded
        """
        return self._api.discard_sprite(HandleRequest(layer=self._handle, sprite=sprite)).value

    def flush(self) -> int:
        """Flush zero-duration sprites from the layer or group and return the removed count.

        Returns:
            The number of sprites removed
        """
        return self._api.flush(GroupRequest(layer=self._handle)).removed

    @overload
    def get_animation(self, index: int) -> Animation:
        """Look up a animation on the layer by index.

        Args:
            index: The index among the layer's sprites, animations or samples.

        Returns:
            The animation handle
        """
        ...

    @overload
    def get_animation(self, options: LayerObjectOptions) -> Animation:
        """Look up a animation on the layer by index.

        Args:
            options: Look up a sprite, animation or sample on a layer or group by index.

        Returns:
            The animation handle
        """
        ...

    def get_animation(self, *args: object, **kwargs: object) -> Animation:
        """Look up a animation on the layer by index.

        Returns:
            The animation handle
        """
        options = args[0] if args and isinstance(args[0], LayerObjectOptions) else LayerObjectOptions(*args, **kwargs)
        handle = self._api.get_animation(LayerObjectRequest(layer=self._handle, **to_kwargs(options)))
        return self._create_animation_client(handle.layer, handle.sprite)

    @overload
    def get_sample(self, index: int) -> Sample:
        """Look up a sample on the layer by index.

        Args:
            index: The index among the layer's sprites, animations or samples.

        Returns:
            The sample handle
        """
        ...

    @overload
    def get_sample(self, options: LayerObjectOptions) -> Sample:
        """Look up a sample on the layer by index.

        Args:
            options: Look up a sprite, animation or sample on a layer or group by index.

        Returns:
            The sample handle
        """
        ...

    def get_sample(self, *args: object, **kwargs: object) -> Sample:
        """Look up a sample on the layer by index.

        Returns:
            The sample handle
        """
        options = args[0] if args and isinstance(args[0], LayerObjectOptions) else LayerObjectOptions(*args, **kwargs)
        handle = self._api.get_sample(LayerObjectRequest(layer=self._handle, **to_kwargs(options)))
        return self._create_sample_client(handle.layer, handle.sample)

    @overload
    def get_sprite(self, index: int) -> Sprite:
        """Look up a sprite (animations excluded) on the layer by index.

        Args:
            index: The index among the layer's sprites, animations or samples.

        Returns:
            The sprite handle
        """
        ...

    @overload
    def get_sprite(self, options: LayerObjectOptions) -> Sprite:
        """Look up a sprite (animations excluded) on the layer by index.

        Args:
            options: Look up a sprite, animation or sample on a layer or group by index.

        Returns:
            The sprite handle
        """
        ...

    def get_sprite(self, *args: object, **kwargs: object) -> Sprite:
        """Look up a sprite (animations excluded) on the layer by index.

        Returns:
            The sprite handle
        """
        options = args[0] if args and isinstance(args[0], LayerObjectOptions) else LayerObjectOptions(*args, **kwargs)
        handle = self._api.get_sprite(LayerObjectRequest(layer=self._handle, **to_kwargs(options)))
        return self._create_sprite_client(handle.layer, handle.sprite)

    def indexes(self) -> GroupIndexesResult:
        """Return the layer or group's recorded depth indexes with their lowest and highest bounds.

        Returns:
            The layer or group's indexes and bounds
        """
        return self._api.indexes(GroupRequest(layer=self._handle))

    def move_to_bottom(self) -> None:
        """Move the layer or group first among its siblings so it draws below them.

        Returns:
            The layer or group was moved to draw below its siblings
        """
        self._api.move_to_bottom(GroupRequest(layer=self._handle))

    def move_to_top(self) -> None:
        """Move the layer or group last among its siblings so it draws above them.

        Returns:
            The layer or group was moved to draw above its siblings
        """
        self._api.move_to_top(GroupRequest(layer=self._handle))

    @overload
    def reverse_depth(self, value: bool) -> None:
        """Set whether the layer or group emits its children in reverse depth order.

        Args:
            value: Whether children are emitted in reverse order.

        Returns:
            The layer or group reverse-depth flag was updated
        """
        ...

    @overload
    def reverse_depth(self, options: GroupReverseDepthOptions) -> None:
        """Set whether the layer or group emits its children in reverse depth order.

        Args:
            options: Set a group's reverse-depth flag.

        Returns:
            The layer or group reverse-depth flag was updated
        """
        ...

    def reverse_depth(self, *args: object, **kwargs: object) -> None:
        """Set whether the layer or group emits its children in reverse depth order.

        Returns:
            The layer or group reverse-depth flag was updated
        """
        options = args[0] if args and isinstance(args[0], GroupReverseDepthOptions) else GroupReverseDepthOptions(*args, **kwargs)
        self._api.reverse_depth(GroupReverseDepthRequest(layer=self._handle, **to_kwargs(options)))

    def samples(self) -> SamplesResult:
        """Return the sound samples attached to the layer or group.

        Returns:
            The layer or group's sound samples
        """
        return self._api.samples(GroupRequest(layer=self._handle))

    def sprites(self) -> SpritesResult:
        """Return the sprites attached to the layer or group.

        Returns:
            The layer or group's sprites
        """
        return self._api.sprites(GroupRequest(layer=self._handle))
