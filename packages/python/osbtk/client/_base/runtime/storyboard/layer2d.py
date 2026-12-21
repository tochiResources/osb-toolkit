from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.layer2d_api import Layer2dAPI
from osbtk.models.beatmap.beatmap import Beatmap
from osbtk.models.storyboard.dof_sprite_info import DOFSpriteInfo
from osbtk.models.media.gameplay_options import GameplayOptions
from osbtk.models.storyboard.lod_sprite_info import LODSpriteInfo
from osbtk.models.storyboard.layer2d import Layer2d as Layer2dModel
from osbtk.models.api.text.layer2d_autopilot_cursor_create_request import Layer2dAutopilotCursorCreateRequest
from osbtk.models.api.text.layer2d_hitobjects_create_request import Layer2dHitobjectsCreateRequest
from osbtk.models.api.storyboard.layer2d_line_create_request import Layer2dLineCreateRequest
from osbtk.models.api.storyboard.layer2d_mesh_create_request import Layer2dMeshCreateRequest
from osbtk.models.api.storyboard.layer2d_object_request import Layer2dObjectRequest
from osbtk.models.api.text.layer2d_spinner_create_request import Layer2dSpinnerCreateRequest
from osbtk.models.api.storyboard.layer2d_sprite_create_request import Layer2dSpriteCreateRequest
from osbtk.models.api.text.layer2d_text_create_request import Layer2dTextCreateRequest
from osbtk.models.api.storyboard.layer2d_triangle_create_request import Layer2dTriangleCreateRequest
from osbtk.models.core.osb_loop_type import OsbLoopType
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.media.replay_mode import ReplayMode
from osbtk.models.text.text_style import TextStyle
from osbtk.models.text.text_unit import TextUnit
from osbtk.models.core.vector2 import Vector2
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import Layer2dAutopilotCursorCreateOptions, Layer2dHitobjectsCreateOptions, Layer2dLineCreateOptions, Layer2dMeshCreateOptions, Layer2dObjectOptions, Layer2dSpinnerCreateOptions, Layer2dSpriteCreateOptions, Layer2dTextCreateOptions, Layer2dTriangleCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Layer2d(Disposable, ABC):
    """The osb_client `Layer2d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Layer2dAPI) -> None:
        """Binds this client to its generated API client and runtime value."""
        self._configuration = configuration
        self._value = value
        self._api = api
        self._client_closed = False
        self._client_lease = None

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

    def __enter__(self) -> "Layer2d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        raise RuntimeError(f"Unsupported runtime value client: {tag}")

    @staticmethod
    def _bind_value(model: Any, value: Any) -> Any:
        """Coerces the bound runtime value model to a request property model."""
        if isinstance(value, model):
            return value
        data = value.to_dict() if hasattr(value, "to_dict") else value
        return model.from_dict(data)

    @overload
    def create_animation(self, texturePath: str) -> Animation2d:
        """Create a 2D animation on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.

        Returns:
            Create a 2D animation on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, origin: Optional[OsbOrigin]) -> Animation2d:
        """Create a 2D animation on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 2D anchor origin.

        Returns:
            Create a 2D animation on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, origin: Optional[OsbOrigin], name: Optional[str]) -> Animation2d:
        """Create a 2D animation on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 2D anchor origin.
            name: An optional sprite node name for generator lookups.

        Returns:
            Create a 2D animation on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, origin: Optional[OsbOrigin], name: Optional[str], *, additive: Optional[bool] = None, dofDisabled: Optional[bool] = None, dofLevel: Optional[int] = None, dofSprites: Optional[List[DOFSpriteInfo]] = None, frameDelay: Optional[float] = None, frames: Optional[int] = None, lodDisabled: Optional[bool] = None, lodLevel: Optional[int] = None, lodSprites: Optional[List[LODSpriteInfo]] = None, loopType: Optional[OsbLoopType] = None) -> Animation2d:
        """Create a 2D animation on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 2D anchor origin.
            name: An optional sprite node name for generator lookups.

        Returns:
            Create a 2D animation on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_animation(self, options: Layer2dSpriteCreateOptions) -> Animation2d:
        """Create a 2D animation on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 2D sprite or animation on a layer.

        Returns:
            Create a 2D animation on the layer; the layer is assigned from this layer.
        """
        ...

    def create_animation(self, *args: object, **kwargs: object) -> Animation2d:
        """Create a 2D animation on the layer; the layer is assigned from this layer.

        Returns:
            Create a 2D animation on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer2dSpriteCreateOptions) else Layer2dSpriteCreateOptions(*args, **kwargs)
        return self._create_value_client("Animation2d", Layer2dAPI(self._configuration).create_animation(Layer2dSpriteCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def create_gameplay_cursor2d(self) -> Node2d:
        """Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Returns:
            Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor2d(self, beatmap: Optional[Beatmap]) -> Node2d:
        """Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.

        Returns:
            Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor2d(self, beatmap: Optional[Beatmap], replayPath: Optional[str]) -> Node2d:
        """Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.

        Returns:
            Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor2d(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode]) -> Node2d:
        """Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).

        Returns:
            Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor2d(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions]) -> Node2d:
        """Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.

        Returns:
            Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor2d(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions], mods: Optional[List[str]]) -> Node2d:
        """Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.

        Returns:
            Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor2d(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str]) -> Node2d:
        """Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).

        Returns:
            Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor2d(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str]) -> Node2d:
        """Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).

        Returns:
            Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor2d(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str], name: Optional[str]) -> Node2d:
        """Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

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
            Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor2d(self, options: Layer2dAutopilotCursorCreateOptions) -> Node2d:
        """Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            options: Create an autopilot/replay cursor on a 2D layer as one node of sprite children.

        Returns:
            Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    def create_gameplay_cursor2d(self, *args: object, **kwargs: object) -> Node2d:
        """Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Returns:
            Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        options = args[0] if args and isinstance(args[0], Layer2dAutopilotCursorCreateOptions) else Layer2dAutopilotCursorCreateOptions(*args, **kwargs)
        return self._create_value_client("Node2d", Layer2dAPI(self._configuration).create_gameplay_cursor2d(Layer2dAutopilotCursorCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def create_gameplay_hitobjects2d(self) -> Node2d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_hitobjects2d(self, beatmap: Optional[Beatmap]) -> Node2d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_hitobjects2d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions]) -> Node2d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_hitobjects2d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]]) -> Node2d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_hitobjects2d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str]) -> Node2d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_hitobjects2d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str]) -> Node2d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_hitobjects2d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str], name: Optional[str]) -> Node2d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
            name: An optional group/node label for `Layer2d`/`Layer3d` operations.

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_hitobjects2d(self, options: Layer2dHitobjectsCreateOptions) -> Node2d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            options: Create the beatmap's hit objects on a 2D layer as one node of sprite children.

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    def create_gameplay_hitobjects2d(self, *args: object, **kwargs: object) -> Node2d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        options = args[0] if args and isinstance(args[0], Layer2dHitobjectsCreateOptions) else Layer2dHitobjectsCreateOptions(*args, **kwargs)
        return self._create_value_client("Node2d", Layer2dAPI(self._configuration).create_gameplay_hitobjects2d(Layer2dHitobjectsCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def create_gameplay_spinners2d(self) -> Node2d:
        """Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Returns:
            Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_spinners2d(self, beatmap: Optional[Beatmap]) -> Node2d:
        """Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.

        Returns:
            Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_spinners2d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions]) -> Node2d:
        """Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.

        Returns:
            Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_spinners2d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]]) -> Node2d:
        """Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.

        Returns:
            Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_spinners2d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str]) -> Node2d:
        """Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).

        Returns:
            Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_spinners2d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str]) -> Node2d:
        """Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).

        Returns:
            Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_spinners2d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str], name: Optional[str]) -> Node2d:
        """Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
            name: An optional group/node label for `Layer2d`/`Layer3d` operations.

        Returns:
            Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_spinners2d(self, options: Layer2dSpinnerCreateOptions) -> Node2d:
        """Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            options: Create the beatmap's spinners on a 2D layer as one node of sprite children.

        Returns:
            Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    def create_gameplay_spinners2d(self, *args: object, **kwargs: object) -> Node2d:
        """Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Returns:
            Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        options = args[0] if args and isinstance(args[0], Layer2dSpinnerCreateOptions) else Layer2dSpinnerCreateOptions(*args, **kwargs)
        return self._create_value_client("Node2d", Layer2dAPI(self._configuration).create_gameplay_spinners2d(Layer2dSpinnerCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def create_line(self, texturePath: str) -> Line2d:
        """Create a 2D line on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The line texture path.

        Returns:
            Create a 2D line on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Line2d:
        """Create a 2D line on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Create a 2D line on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin]) -> Line2d:
        """Create a 2D line on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin.

        Returns:
            Create a 2D line on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin], name: Optional[str]) -> Line2d:
        """Create a 2D line on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin.
            name: An optional line node name for generator lookups.

        Returns:
            Create a 2D line on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line(self, options: Layer2dLineCreateOptions) -> Line2d:
        """Create a 2D line on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 2D line on a layer.

        Returns:
            Create a 2D line on the layer; the layer is assigned from this layer.
        """
        ...

    def create_line(self, *args: object, **kwargs: object) -> Line2d:
        """Create a 2D line on the layer; the layer is assigned from this layer.

        Returns:
            Create a 2D line on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer2dLineCreateOptions) else Layer2dLineCreateOptions(*args, **kwargs)
        return self._create_value_client("Line2d", Layer2dAPI(self._configuration).create_line(Layer2dLineCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def create_mesh(self) -> Mesh2d:
        """Create a 2D mesh on the layer; the layer is assigned from this layer.

        Returns:
            Create a 2D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_mesh(self, texturePath: Optional[str]) -> Mesh2d:
        """Create a 2D mesh on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The default texture path.

        Returns:
            Create a 2D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_mesh(self, texturePath: Optional[str], origin: Optional[OsbOrigin]) -> Mesh2d:
        """Create a 2D mesh on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The default texture path.
            origin: The texture anchor origin.

        Returns:
            Create a 2D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_mesh(self, texturePath: Optional[str], origin: Optional[OsbOrigin], name: Optional[str]) -> Mesh2d:
        """Create a 2D mesh on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The default texture path.
            origin: The texture anchor origin.
            name: A label for debugging.

        Returns:
            Create a 2D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_mesh(self, texturePath: Optional[str], origin: Optional[OsbOrigin], name: Optional[str], *, bitmapSize: Optional[List[float]] = None) -> Mesh2d:
        """Create a 2D mesh on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The default texture path.
            origin: The texture anchor origin.
            name: A label for debugging.

        Returns:
            Create a 2D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_mesh(self, options: Layer2dMeshCreateOptions) -> Mesh2d:
        """Create a 2D mesh on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 2D mesh on a layer.

        Returns:
            Create a 2D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    def create_mesh(self, *args: object, **kwargs: object) -> Mesh2d:
        """Create a 2D mesh on the layer; the layer is assigned from this layer.

        Returns:
            Create a 2D mesh on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer2dMeshCreateOptions) else Layer2dMeshCreateOptions(*args, **kwargs)
        return self._create_value_client("Mesh2d", Layer2dAPI(self._configuration).create_mesh(Layer2dMeshCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def create_sprite(self, texturePath: str) -> Sprite2d:
        """Create a 2D sprite on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.

        Returns:
            Create a 2D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, origin: Optional[OsbOrigin]) -> Sprite2d:
        """Create a 2D sprite on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 2D anchor origin.

        Returns:
            Create a 2D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, origin: Optional[OsbOrigin], name: Optional[str]) -> Sprite2d:
        """Create a 2D sprite on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 2D anchor origin.
            name: An optional sprite node name for generator lookups.

        Returns:
            Create a 2D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, origin: Optional[OsbOrigin], name: Optional[str], *, additive: Optional[bool] = None, dofDisabled: Optional[bool] = None, dofLevel: Optional[int] = None, dofSprites: Optional[List[DOFSpriteInfo]] = None, frameDelay: Optional[float] = None, frames: Optional[int] = None, lodDisabled: Optional[bool] = None, lodLevel: Optional[int] = None, lodSprites: Optional[List[LODSpriteInfo]] = None, loopType: Optional[OsbLoopType] = None) -> Sprite2d:
        """Create a 2D sprite on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 2D anchor origin.
            name: An optional sprite node name for generator lookups.

        Returns:
            Create a 2D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_sprite(self, options: Layer2dSpriteCreateOptions) -> Sprite2d:
        """Create a 2D sprite on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 2D sprite or animation on a layer.

        Returns:
            Create a 2D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    def create_sprite(self, *args: object, **kwargs: object) -> Sprite2d:
        """Create a 2D sprite on the layer; the layer is assigned from this layer.

        Returns:
            Create a 2D sprite on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer2dSpriteCreateOptions) else Layer2dSpriteCreateOptions(*args, **kwargs)
        return self._create_value_client("Sprite2d", Layer2dAPI(self._configuration).create_sprite(Layer2dSpriteCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def create_text(self, text: str) -> Node2d:
        """Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.

        Returns:
            Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2]) -> Node2d:
        """Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.
            position: Where the text's anchor is placed.

        Returns:
            Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2], unit: Optional[TextUnit]) -> Node2d:
        """Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.
            position: Where the text's anchor is placed.
            unit: Which units become separate sprites.

        Returns:
            Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2], unit: Optional[TextUnit], style: Optional[TextStyle]) -> Node2d:
        """Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.
            position: Where the text's anchor is placed.
            unit: Which units become separate sprites.
            style: The text style.

        Returns:
            Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector2], unit: Optional[TextUnit], style: Optional[TextStyle], *, anchor: Optional[OsbOrigin] = None, directory: Optional[str] = None, name: Optional[str] = None) -> Node2d:
        """Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.
            position: Where the text's anchor is placed.
            unit: Which units become separate sprites.
            style: The text style.

        Returns:
            Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, options: Layer2dTextCreateOptions) -> Node2d:
        """Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            options: Create a text on a 2D layer: a parent node at `position` holding one centred sprite child per letter, word, sentence, line or paragraph, in reading order.

        Returns:
            Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    def create_text(self, *args: object, **kwargs: object) -> Node2d:
        """Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Returns:
            Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        options = args[0] if args and isinstance(args[0], Layer2dTextCreateOptions) else Layer2dTextCreateOptions(*args, **kwargs)
        return self._create_value_client("Node2d", Layer2dAPI(self._configuration).create_text(Layer2dTextCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def create_triangle(self, texturePath: str) -> Triangle2d:
        """Create a 2D triangle on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The triangle texture path.

        Returns:
            Create a 2D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Triangle2d:
        """Create a 2D triangle on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Create a 2D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin]) -> Triangle2d:
        """Create a 2D triangle on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin.

        Returns:
            Create a 2D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin], name: Optional[str]) -> Triangle2d:
        """Create a 2D triangle on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin.
            name: An optional triangle node name for generator lookups.

        Returns:
            Create a 2D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_triangle(self, options: Layer2dTriangleCreateOptions) -> Triangle2d:
        """Create a 2D triangle on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 2D triangle on a layer.

        Returns:
            Create a 2D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    def create_triangle(self, *args: object, **kwargs: object) -> Triangle2d:
        """Create a 2D triangle on the layer; the layer is assigned from this layer.

        Returns:
            Create a 2D triangle on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer2dTriangleCreateOptions) else Layer2dTriangleCreateOptions(*args, **kwargs)
        return self._create_value_client("Triangle2d", Layer2dAPI(self._configuration).create_triangle(Layer2dTriangleCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def get_animation(self) -> Animation2d:
        """Look up a 2D animation created on the layer by index or name.

        Returns:
            Look up a 2D animation created on the layer by index or name.
        """
        ...

    @overload
    def get_animation(self, index: Optional[int]) -> Animation2d:
        """Look up a 2D animation created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D animation created on the layer by index or name.
        """
        ...

    @overload
    def get_animation(self, index: Optional[int], *, name: Optional[str] = None) -> Animation2d:
        """Look up a 2D animation created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D animation created on the layer by index or name.
        """
        ...

    @overload
    def get_animation(self, options: Layer2dObjectOptions) -> Animation2d:
        """Look up a 2D animation created on the layer by index or name.

        Args:
            options: Look up a 2D object created on a layer by index or name.

        Returns:
            Look up a 2D animation created on the layer by index or name.
        """
        ...

    def get_animation(self, *args: object, **kwargs: object) -> Animation2d:
        """Look up a 2D animation created on the layer by index or name.

        Returns:
            Look up a 2D animation created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer2dObjectOptions) else Layer2dObjectOptions(*args, **kwargs)
        return self._create_value_client("Animation2d", Layer2dAPI(self._configuration).get_animation(Layer2dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def get_line(self) -> Line2d:
        """Look up a 2D line created on the layer by index or name.

        Returns:
            Look up a 2D line created on the layer by index or name.
        """
        ...

    @overload
    def get_line(self, index: Optional[int]) -> Line2d:
        """Look up a 2D line created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D line created on the layer by index or name.
        """
        ...

    @overload
    def get_line(self, index: Optional[int], *, name: Optional[str] = None) -> Line2d:
        """Look up a 2D line created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D line created on the layer by index or name.
        """
        ...

    @overload
    def get_line(self, options: Layer2dObjectOptions) -> Line2d:
        """Look up a 2D line created on the layer by index or name.

        Args:
            options: Look up a 2D object created on a layer by index or name.

        Returns:
            Look up a 2D line created on the layer by index or name.
        """
        ...

    def get_line(self, *args: object, **kwargs: object) -> Line2d:
        """Look up a 2D line created on the layer by index or name.

        Returns:
            Look up a 2D line created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer2dObjectOptions) else Layer2dObjectOptions(*args, **kwargs)
        return self._create_value_client("Line2d", Layer2dAPI(self._configuration).get_line(Layer2dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def get_mesh(self) -> Mesh2d:
        """Look up a 2D mesh created on the layer by index or name.

        Returns:
            Look up a 2D mesh created on the layer by index or name.
        """
        ...

    @overload
    def get_mesh(self, index: Optional[int]) -> Mesh2d:
        """Look up a 2D mesh created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D mesh created on the layer by index or name.
        """
        ...

    @overload
    def get_mesh(self, index: Optional[int], *, name: Optional[str] = None) -> Mesh2d:
        """Look up a 2D mesh created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D mesh created on the layer by index or name.
        """
        ...

    @overload
    def get_mesh(self, options: Layer2dObjectOptions) -> Mesh2d:
        """Look up a 2D mesh created on the layer by index or name.

        Args:
            options: Look up a 2D object created on a layer by index or name.

        Returns:
            Look up a 2D mesh created on the layer by index or name.
        """
        ...

    def get_mesh(self, *args: object, **kwargs: object) -> Mesh2d:
        """Look up a 2D mesh created on the layer by index or name.

        Returns:
            Look up a 2D mesh created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer2dObjectOptions) else Layer2dObjectOptions(*args, **kwargs)
        return self._create_value_client("Mesh2d", Layer2dAPI(self._configuration).get_mesh(Layer2dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def get_sprite(self) -> Sprite2d:
        """Look up a 2D sprite created on the layer by index or name.

        Returns:
            Look up a 2D sprite created on the layer by index or name.
        """
        ...

    @overload
    def get_sprite(self, index: Optional[int]) -> Sprite2d:
        """Look up a 2D sprite created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D sprite created on the layer by index or name.
        """
        ...

    @overload
    def get_sprite(self, index: Optional[int], *, name: Optional[str] = None) -> Sprite2d:
        """Look up a 2D sprite created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D sprite created on the layer by index or name.
        """
        ...

    @overload
    def get_sprite(self, options: Layer2dObjectOptions) -> Sprite2d:
        """Look up a 2D sprite created on the layer by index or name.

        Args:
            options: Look up a 2D object created on a layer by index or name.

        Returns:
            Look up a 2D sprite created on the layer by index or name.
        """
        ...

    def get_sprite(self, *args: object, **kwargs: object) -> Sprite2d:
        """Look up a 2D sprite created on the layer by index or name.

        Returns:
            Look up a 2D sprite created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer2dObjectOptions) else Layer2dObjectOptions(*args, **kwargs)
        return self._create_value_client("Sprite2d", Layer2dAPI(self._configuration).get_sprite(Layer2dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))

    @overload
    def get_triangle(self) -> Triangle2d:
        """Look up a 2D triangle created on the layer by index or name.

        Returns:
            Look up a 2D triangle created on the layer by index or name.
        """
        ...

    @overload
    def get_triangle(self, index: Optional[int]) -> Triangle2d:
        """Look up a 2D triangle created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D triangle created on the layer by index or name.
        """
        ...

    @overload
    def get_triangle(self, index: Optional[int], *, name: Optional[str] = None) -> Triangle2d:
        """Look up a 2D triangle created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 2D triangle created on the layer by index or name.
        """
        ...

    @overload
    def get_triangle(self, options: Layer2dObjectOptions) -> Triangle2d:
        """Look up a 2D triangle created on the layer by index or name.

        Args:
            options: Look up a 2D object created on a layer by index or name.

        Returns:
            Look up a 2D triangle created on the layer by index or name.
        """
        ...

    def get_triangle(self, *args: object, **kwargs: object) -> Triangle2d:
        """Look up a 2D triangle created on the layer by index or name.

        Returns:
            Look up a 2D triangle created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer2dObjectOptions) else Layer2dObjectOptions(*args, **kwargs)
        return self._create_value_client("Triangle2d", Layer2dAPI(self._configuration).get_triangle(Layer2dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer2dModel, self._value))))
