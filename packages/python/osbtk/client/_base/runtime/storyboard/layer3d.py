from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.layer3d_api import Layer3dAPI
from osbtk.models.beatmap.beatmap import Beatmap
from osbtk.models.storyboard.dof_sprite_info import DOFSpriteInfo
from osbtk.models.media.gameplay_options import GameplayOptions
from osbtk.models.storyboard.lod_sprite_info import LODSpriteInfo
from osbtk.models.storyboard.layer3d import Layer3d as Layer3dModel
from osbtk.models.api.text.layer3d_autopilot_cursor_create_request import Layer3dAutopilotCursorCreateRequest
from osbtk.models.api.text.layer3d_hitobjects_create_request import Layer3dHitobjectsCreateRequest
from osbtk.models.api.storyboard.layer3d_line_create_request import Layer3dLineCreateRequest
from osbtk.models.api.storyboard.layer3d_line_ex_create_request import Layer3dLineExCreateRequest
from osbtk.models.api.storyboard.layer3d_mesh_create_request import Layer3dMeshCreateRequest
from osbtk.models.api.storyboard.layer3d_object_request import Layer3dObjectRequest
from osbtk.models.api.text.layer3d_spinner_create_request import Layer3dSpinnerCreateRequest
from osbtk.models.api.storyboard.layer3d_sprite_create_request import Layer3dSpriteCreateRequest
from osbtk.models.api.text.layer3d_text_create_request import Layer3dTextCreateRequest
from osbtk.models.api.storyboard.layer3d_triangle_create_request import Layer3dTriangleCreateRequest
from osbtk.models.core.osb_loop_type import OsbLoopType
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.media.replay_mode import ReplayMode
from osbtk.models.text.text_style import TextStyle
from osbtk.models.text.text_unit import TextUnit
from osbtk.models.core.vector3 import Vector3
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import Layer3dAutopilotCursorCreateOptions, Layer3dHitobjectsCreateOptions, Layer3dLineCreateOptions, Layer3dLineExCreateOptions, Layer3dMeshCreateOptions, Layer3dObjectOptions, Layer3dSpinnerCreateOptions, Layer3dSpriteCreateOptions, Layer3dTextCreateOptions, Layer3dTriangleCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Layer3d(Disposable, ABC):
    """The osb_client `Layer3d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Layer3dAPI) -> None:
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

    def __enter__(self) -> "Layer3d":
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
    def create_animation(self, texturePath: str) -> Animation3d:
        """Create a 3D animation on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.

        Returns:
            Create a 3D animation on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, origin: Optional[int]) -> Animation3d:
        """Create a 3D animation on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 3D anchor origin id (`0..8`).

        Returns:
            Create a 3D animation on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, origin: Optional[int], name: Optional[str]) -> Animation3d:
        """Create a 3D animation on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 3D anchor origin id (`0..8`).
            name: An optional sprite node name for generator lookups.

        Returns:
            Create a 3D animation on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, origin: Optional[int], name: Optional[str], *, additive: Optional[bool] = None, dofDisabled: Optional[bool] = None, dofLevel: Optional[int] = None, dofSprites: Optional[List[DOFSpriteInfo]] = None, frameDelay: Optional[float] = None, frames: Optional[int] = None, lodDisabled: Optional[bool] = None, lodLevel: Optional[int] = None, lodSprites: Optional[List[LODSpriteInfo]] = None, loopType: Optional[OsbLoopType] = None) -> Animation3d:
        """Create a 3D animation on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 3D anchor origin id (`0..8`).
            name: An optional sprite node name for generator lookups.

        Returns:
            Create a 3D animation on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_animation(self, options: Layer3dSpriteCreateOptions) -> Animation3d:
        """Create a 3D animation on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 3D sprite or animation on a layer.

        Returns:
            Create a 3D animation on the layer; the layer is assigned from this layer.
        """
        ...

    def create_animation(self, *args: object, **kwargs: object) -> Animation3d:
        """Create a 3D animation on the layer; the layer is assigned from this layer.

        Returns:
            Create a 3D animation on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer3dSpriteCreateOptions) else Layer3dSpriteCreateOptions(*args, **kwargs)
        return self._create_value_client("Animation3d", Layer3dAPI(self._configuration).create_animation(Layer3dSpriteCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))

    @overload
    def create_gameplay_cursor3d(self) -> Node3d:
        """Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Returns:
            Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor3d(self, beatmap: Optional[Beatmap]) -> Node3d:
        """Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.

        Returns:
            Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor3d(self, beatmap: Optional[Beatmap], replayPath: Optional[str]) -> Node3d:
        """Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.

        Returns:
            Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor3d(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode]) -> Node3d:
        """Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).

        Returns:
            Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor3d(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions]) -> Node3d:
        """Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.

        Returns:
            Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor3d(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions], mods: Optional[List[str]]) -> Node3d:
        """Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.

        Returns:
            Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor3d(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str]) -> Node3d:
        """Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).

        Returns:
            Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor3d(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str]) -> Node3d:
        """Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            replayPath: An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
            replayMode: How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).

        Returns:
            Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor3d(self, beatmap: Optional[Beatmap], replayPath: Optional[str], replayMode: Optional[ReplayMode], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str], name: Optional[str]) -> Node3d:
        """Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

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
            Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_cursor3d(self, options: Layer3dAutopilotCursorCreateOptions) -> Node3d:
        """Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            options: Create an autopilot/replay cursor on a 3D layer as one node of sprite children.

        Returns:
            Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    def create_gameplay_cursor3d(self, *args: object, **kwargs: object) -> Node3d:
        """Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

        Returns:
            Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
        """
        options = args[0] if args and isinstance(args[0], Layer3dAutopilotCursorCreateOptions) else Layer3dAutopilotCursorCreateOptions(*args, **kwargs)
        return self._create_value_client("Node3d", Layer3dAPI(self._configuration).create_gameplay_cursor3d(Layer3dAutopilotCursorCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))

    @overload
    def create_gameplay_hitobjects3d(self) -> Node3d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_hitobjects3d(self, beatmap: Optional[Beatmap]) -> Node3d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_hitobjects3d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions]) -> Node3d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_hitobjects3d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]]) -> Node3d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_hitobjects3d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str]) -> Node3d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_hitobjects3d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str]) -> Node3d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_hitobjects3d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str], name: Optional[str]) -> Node3d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
            name: An optional group/node label for `Layer2d`/`Layer3d` operations.

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_hitobjects3d(self, options: Layer3dHitobjectsCreateOptions) -> Node3d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            options: Create the beatmap's hit objects on a 3D layer as one node of sprite children.

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    def create_gameplay_hitobjects3d(self, *args: object, **kwargs: object) -> Node3d:
        """Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

        Returns:
            Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
        """
        options = args[0] if args and isinstance(args[0], Layer3dHitobjectsCreateOptions) else Layer3dHitobjectsCreateOptions(*args, **kwargs)
        return self._create_value_client("Node3d", Layer3dAPI(self._configuration).create_gameplay_hitobjects3d(Layer3dHitobjectsCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))

    @overload
    def create_gameplay_spinners3d(self) -> Node3d:
        """Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Returns:
            Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_spinners3d(self, beatmap: Optional[Beatmap]) -> Node3d:
        """Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.

        Returns:
            Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_spinners3d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions]) -> Node3d:
        """Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.

        Returns:
            Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_spinners3d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]]) -> Node3d:
        """Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.

        Returns:
            Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_spinners3d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str]) -> Node3d:
        """Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).

        Returns:
            Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_spinners3d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str]) -> Node3d:
        """Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).

        Returns:
            Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_spinners3d(self, beatmap: Optional[Beatmap], gameplay: Optional[GameplayOptions], mods: Optional[List[str]], skinPath: Optional[str], directory: Optional[str], name: Optional[str]) -> Node3d:
        """Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            beatmap: The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
            gameplay: Gameplay appearance options shared with `Media.exportStoryboardVideo`.
            mods: Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
            skinPath: A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
            directory: The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
            name: An optional group/node label for `Layer2d`/`Layer3d` operations.

        Returns:
            Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    @overload
    def create_gameplay_spinners3d(self, options: Layer3dSpinnerCreateOptions) -> Node3d:
        """Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Args:
            options: Create the beatmap's spinners on a 3D layer as one node of sprite children.

        Returns:
            Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        ...

    def create_gameplay_spinners3d(self, *args: object, **kwargs: object) -> Node3d:
        """Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

        Returns:
            Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
        """
        options = args[0] if args and isinstance(args[0], Layer3dSpinnerCreateOptions) else Layer3dSpinnerCreateOptions(*args, **kwargs)
        return self._create_value_client("Node3d", Layer3dAPI(self._configuration).create_gameplay_spinners3d(Layer3dSpinnerCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))

    @overload
    def create_line(self, texturePath: str) -> Line3d:
        """Create a 3D line on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The line texture path.

        Returns:
            Create a 3D line on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Line3d:
        """Create a 3D line on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Create a 3D line on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[int]) -> Line3d:
        """Create a 3D line on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin id (`0..8`).

        Returns:
            Create a 3D line on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[int], name: Optional[str]) -> Line3d:
        """Create a 3D line on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin id (`0..8`).
            name: An optional line node name for generator lookups.

        Returns:
            Create a 3D line on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line(self, options: Layer3dLineCreateOptions) -> Line3d:
        """Create a 3D line on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 3D line on a layer.

        Returns:
            Create a 3D line on the layer; the layer is assigned from this layer.
        """
        ...

    def create_line(self, *args: object, **kwargs: object) -> Line3d:
        """Create a 3D line on the layer; the layer is assigned from this layer.

        Returns:
            Create a 3D line on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer3dLineCreateOptions) else Layer3dLineCreateOptions(*args, **kwargs)
        return self._create_value_client("Line3d", Layer3dAPI(self._configuration).create_line(Layer3dLineCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))

    @overload
    def create_line_ex(self, texturePath: str) -> Line3d:
        """Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The body texture path.

        Returns:
            Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line_ex(self, texturePath: str, edgeSprite: Optional[str]) -> Line3d:
        """Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The body texture path.
            edgeSprite: Optional edge texture path.

        Returns:
            Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line_ex(self, texturePath: str, edgeSprite: Optional[str], capSprite: Optional[str]) -> Line3d:
        """Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The body texture path.
            edgeSprite: Optional edge texture path.
            capSprite: Optional cap texture path.

        Returns:
            Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line_ex(self, texturePath: str, edgeSprite: Optional[str], capSprite: Optional[str], origin: Optional[int]) -> Line3d:
        """Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The body texture path.
            edgeSprite: Optional edge texture path.
            capSprite: Optional cap texture path.
            origin: The line anchor origin id (`0..8`).

        Returns:
            Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line_ex(self, texturePath: str, edgeSprite: Optional[str], capSprite: Optional[str], origin: Optional[int], *, bitmapSize: Optional[List[float]] = None, capOverlap: Optional[float] = None, edgeOverlap: Optional[float] = None, enableEndCap: Optional[bool] = None, enableStartCap: Optional[bool] = None, endThickness: Optional[float] = None, orientedCaps: Optional[bool] = None, startThickness: Optional[float] = None) -> Line3d:
        """Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The body texture path.
            edgeSprite: Optional edge texture path.
            capSprite: Optional cap texture path.
            origin: The line anchor origin id (`0..8`).

        Returns:
            Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_line_ex(self, options: Layer3dLineExCreateOptions) -> Line3d:
        """Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.

        Args:
            options: Create an extended 3D line (edge/cap sprites) on a layer.

        Returns:
            Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
        """
        ...

    def create_line_ex(self, *args: object, **kwargs: object) -> Line3d:
        """Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.

        Returns:
            Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer3dLineExCreateOptions) else Layer3dLineExCreateOptions(*args, **kwargs)
        return self._create_value_client("Line3d", Layer3dAPI(self._configuration).create_line_ex(Layer3dLineExCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))

    @overload
    def create_mesh(self) -> Mesh3d:
        """Create a 3D mesh on the layer; the layer is assigned from this layer.

        Returns:
            Create a 3D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_mesh(self, name: Optional[str]) -> Mesh3d:
        """Create a 3D mesh on the layer; the layer is assigned from this layer.

        Args:
            name: A label for debugging.

        Returns:
            Create a 3D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_mesh(self, options: Layer3dMeshCreateOptions) -> Mesh3d:
        """Create a 3D mesh on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 3D mesh on a layer.

        Returns:
            Create a 3D mesh on the layer; the layer is assigned from this layer.
        """
        ...

    def create_mesh(self, *args: object, **kwargs: object) -> Mesh3d:
        """Create a 3D mesh on the layer; the layer is assigned from this layer.

        Returns:
            Create a 3D mesh on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer3dMeshCreateOptions) else Layer3dMeshCreateOptions(*args, **kwargs)
        return self._create_value_client("Mesh3d", Layer3dAPI(self._configuration).create_mesh(Layer3dMeshCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))

    @overload
    def create_sprite(self, texturePath: str) -> Sprite3d:
        """Create a 3D sprite on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.

        Returns:
            Create a 3D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, origin: Optional[int]) -> Sprite3d:
        """Create a 3D sprite on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 3D anchor origin id (`0..8`).

        Returns:
            Create a 3D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, origin: Optional[int], name: Optional[str]) -> Sprite3d:
        """Create a 3D sprite on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 3D anchor origin id (`0..8`).
            name: An optional sprite node name for generator lookups.

        Returns:
            Create a 3D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, origin: Optional[int], name: Optional[str], *, additive: Optional[bool] = None, dofDisabled: Optional[bool] = None, dofLevel: Optional[int] = None, dofSprites: Optional[List[DOFSpriteInfo]] = None, frameDelay: Optional[float] = None, frames: Optional[int] = None, lodDisabled: Optional[bool] = None, lodLevel: Optional[int] = None, lodSprites: Optional[List[LODSpriteInfo]] = None, loopType: Optional[OsbLoopType] = None) -> Sprite3d:
        """Create a 3D sprite on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The sprite texture path.
            origin: The 3D anchor origin id (`0..8`).
            name: An optional sprite node name for generator lookups.

        Returns:
            Create a 3D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_sprite(self, options: Layer3dSpriteCreateOptions) -> Sprite3d:
        """Create a 3D sprite on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 3D sprite or animation on a layer.

        Returns:
            Create a 3D sprite on the layer; the layer is assigned from this layer.
        """
        ...

    def create_sprite(self, *args: object, **kwargs: object) -> Sprite3d:
        """Create a 3D sprite on the layer; the layer is assigned from this layer.

        Returns:
            Create a 3D sprite on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer3dSpriteCreateOptions) else Layer3dSpriteCreateOptions(*args, **kwargs)
        return self._create_value_client("Sprite3d", Layer3dAPI(self._configuration).create_sprite(Layer3dSpriteCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))

    @overload
    def create_text(self, text: str) -> Node3d:
        """Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.

        Returns:
            Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector3]) -> Node3d:
        """Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.
            position: Where the text's anchor is placed.

        Returns:
            Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector3], unit: Optional[TextUnit]) -> Node3d:
        """Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.
            position: Where the text's anchor is placed.
            unit: Which units become separate sprites.

        Returns:
            Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector3], unit: Optional[TextUnit], style: Optional[TextStyle]) -> Node3d:
        """Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.
            position: Where the text's anchor is placed.
            unit: Which units become separate sprites.
            style: The text style.

        Returns:
            Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, text: str, position: Optional[Vector3], unit: Optional[TextUnit], style: Optional[TextStyle], *, anchor: Optional[OsbOrigin] = None, directory: Optional[str] = None, name: Optional[str] = None) -> Node3d:
        """Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            text: The text to render.
            position: Where the text's anchor is placed.
            unit: Which units become separate sprites.
            style: The text style.

        Returns:
            Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    @overload
    def create_text(self, options: Layer3dTextCreateOptions) -> Node3d:
        """Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Args:
            options: Create a text on a 3D layer: a parent node at `position` holding one centred sprite child per letter, word, sentence, line or paragraph, in reading order, laid out on the node's XY plane.

        Returns:
            Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        ...

    def create_text(self, *args: object, **kwargs: object) -> Node3d:
        """Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.

        Returns:
            Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
        """
        options = args[0] if args and isinstance(args[0], Layer3dTextCreateOptions) else Layer3dTextCreateOptions(*args, **kwargs)
        return self._create_value_client("Node3d", Layer3dAPI(self._configuration).create_text(Layer3dTextCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))

    @overload
    def create_triangle(self, texturePath: str) -> Triangle3d:
        """Create a 3D triangle on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The triangle texture path.

        Returns:
            Create a 3D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Triangle3d:
        """Create a 3D triangle on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Create a 3D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[int]) -> Triangle3d:
        """Create a 3D triangle on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin id (`0..8`).

        Returns:
            Create a 3D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[int], name: Optional[str]) -> Triangle3d:
        """Create a 3D triangle on the layer; the layer is assigned from this layer.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin id (`0..8`).
            name: An optional triangle node name for generator lookups.

        Returns:
            Create a 3D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    @overload
    def create_triangle(self, options: Layer3dTriangleCreateOptions) -> Triangle3d:
        """Create a 3D triangle on the layer; the layer is assigned from this layer.

        Args:
            options: Create a 3D triangle on a layer.

        Returns:
            Create a 3D triangle on the layer; the layer is assigned from this layer.
        """
        ...

    def create_triangle(self, *args: object, **kwargs: object) -> Triangle3d:
        """Create a 3D triangle on the layer; the layer is assigned from this layer.

        Returns:
            Create a 3D triangle on the layer; the layer is assigned from this layer.
        """
        options = args[0] if args and isinstance(args[0], Layer3dTriangleCreateOptions) else Layer3dTriangleCreateOptions(*args, **kwargs)
        return self._create_value_client("Triangle3d", Layer3dAPI(self._configuration).create_triangle(Layer3dTriangleCreateRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))

    @overload
    def get_animation(self) -> Animation3d:
        """Look up a 3D animation created on the layer by index or name.

        Returns:
            Look up a 3D animation created on the layer by index or name.
        """
        ...

    @overload
    def get_animation(self, index: Optional[int]) -> Animation3d:
        """Look up a 3D animation created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 3D animation created on the layer by index or name.
        """
        ...

    @overload
    def get_animation(self, index: Optional[int], *, name: Optional[str] = None) -> Animation3d:
        """Look up a 3D animation created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 3D animation created on the layer by index or name.
        """
        ...

    @overload
    def get_animation(self, options: Layer3dObjectOptions) -> Animation3d:
        """Look up a 3D animation created on the layer by index or name.

        Args:
            options: Look up a 3D object created on a layer by index or name.

        Returns:
            Look up a 3D animation created on the layer by index or name.
        """
        ...

    def get_animation(self, *args: object, **kwargs: object) -> Animation3d:
        """Look up a 3D animation created on the layer by index or name.

        Returns:
            Look up a 3D animation created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer3dObjectOptions) else Layer3dObjectOptions(*args, **kwargs)
        return self._create_value_client("Animation3d", Layer3dAPI(self._configuration).get_animation(Layer3dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))

    @overload
    def get_line(self) -> Line3d:
        """Look up a 3D line created on the layer by index or name.

        Returns:
            Look up a 3D line created on the layer by index or name.
        """
        ...

    @overload
    def get_line(self, index: Optional[int]) -> Line3d:
        """Look up a 3D line created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 3D line created on the layer by index or name.
        """
        ...

    @overload
    def get_line(self, index: Optional[int], *, name: Optional[str] = None) -> Line3d:
        """Look up a 3D line created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 3D line created on the layer by index or name.
        """
        ...

    @overload
    def get_line(self, options: Layer3dObjectOptions) -> Line3d:
        """Look up a 3D line created on the layer by index or name.

        Args:
            options: Look up a 3D object created on a layer by index or name.

        Returns:
            Look up a 3D line created on the layer by index or name.
        """
        ...

    def get_line(self, *args: object, **kwargs: object) -> Line3d:
        """Look up a 3D line created on the layer by index or name.

        Returns:
            Look up a 3D line created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer3dObjectOptions) else Layer3dObjectOptions(*args, **kwargs)
        return self._create_value_client("Line3d", Layer3dAPI(self._configuration).get_line(Layer3dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))

    @overload
    def get_mesh(self) -> Mesh3d:
        """Look up a 3D mesh created on the layer by index or name.

        Returns:
            Look up a 3D mesh created on the layer by index or name.
        """
        ...

    @overload
    def get_mesh(self, index: Optional[int]) -> Mesh3d:
        """Look up a 3D mesh created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 3D mesh created on the layer by index or name.
        """
        ...

    @overload
    def get_mesh(self, index: Optional[int], *, name: Optional[str] = None) -> Mesh3d:
        """Look up a 3D mesh created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 3D mesh created on the layer by index or name.
        """
        ...

    @overload
    def get_mesh(self, options: Layer3dObjectOptions) -> Mesh3d:
        """Look up a 3D mesh created on the layer by index or name.

        Args:
            options: Look up a 3D object created on a layer by index or name.

        Returns:
            Look up a 3D mesh created on the layer by index or name.
        """
        ...

    def get_mesh(self, *args: object, **kwargs: object) -> Mesh3d:
        """Look up a 3D mesh created on the layer by index or name.

        Returns:
            Look up a 3D mesh created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer3dObjectOptions) else Layer3dObjectOptions(*args, **kwargs)
        return self._create_value_client("Mesh3d", Layer3dAPI(self._configuration).get_mesh(Layer3dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))

    @overload
    def get_sprite(self) -> Sprite3d:
        """Look up a 3D sprite created on the layer by index or name.

        Returns:
            Look up a 3D sprite created on the layer by index or name.
        """
        ...

    @overload
    def get_sprite(self, index: Optional[int]) -> Sprite3d:
        """Look up a 3D sprite created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 3D sprite created on the layer by index or name.
        """
        ...

    @overload
    def get_sprite(self, index: Optional[int], *, name: Optional[str] = None) -> Sprite3d:
        """Look up a 3D sprite created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 3D sprite created on the layer by index or name.
        """
        ...

    @overload
    def get_sprite(self, options: Layer3dObjectOptions) -> Sprite3d:
        """Look up a 3D sprite created on the layer by index or name.

        Args:
            options: Look up a 3D object created on a layer by index or name.

        Returns:
            Look up a 3D sprite created on the layer by index or name.
        """
        ...

    def get_sprite(self, *args: object, **kwargs: object) -> Sprite3d:
        """Look up a 3D sprite created on the layer by index or name.

        Returns:
            Look up a 3D sprite created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer3dObjectOptions) else Layer3dObjectOptions(*args, **kwargs)
        return self._create_value_client("Sprite3d", Layer3dAPI(self._configuration).get_sprite(Layer3dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))

    @overload
    def get_triangle(self) -> Triangle3d:
        """Look up a 3D triangle created on the layer by index or name.

        Returns:
            Look up a 3D triangle created on the layer by index or name.
        """
        ...

    @overload
    def get_triangle(self, index: Optional[int]) -> Triangle3d:
        """Look up a 3D triangle created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 3D triangle created on the layer by index or name.
        """
        ...

    @overload
    def get_triangle(self, index: Optional[int], *, name: Optional[str] = None) -> Triangle3d:
        """Look up a 3D triangle created on the layer by index or name.

        Args:
            index: The object index among the layer's objects of the requested kind.

        Returns:
            Look up a 3D triangle created on the layer by index or name.
        """
        ...

    @overload
    def get_triangle(self, options: Layer3dObjectOptions) -> Triangle3d:
        """Look up a 3D triangle created on the layer by index or name.

        Args:
            options: Look up a 3D object created on a layer by index or name.

        Returns:
            Look up a 3D triangle created on the layer by index or name.
        """
        ...

    def get_triangle(self, *args: object, **kwargs: object) -> Triangle3d:
        """Look up a 3D triangle created on the layer by index or name.

        Returns:
            Look up a 3D triangle created on the layer by index or name.
        """
        options = args[0] if args and isinstance(args[0], Layer3dObjectOptions) else Layer3dObjectOptions(*args, **kwargs)
        return self._create_value_client("Triangle3d", Layer3dAPI(self._configuration).get_triangle(Layer3dObjectRequest(**to_kwargs(options), layer=self._bind_value(Layer3dModel, self._value))))
