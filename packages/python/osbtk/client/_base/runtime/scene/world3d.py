from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.world3d_api import World3dAPI
from osbtk.client._base.runtime.scene.world import World as WorldBase
from osbtk.models.keyframe.keyframe1 import Keyframe1
from osbtk.models.keyframe.keyframe3 import Keyframe3
from osbtk.models.keyframe.keyframe4 import Keyframe4
from osbtk.models.storyboard.node3d import Node3d
from osbtk.models.storyboard.transform_timeline3d import TransformTimeline3d
from osbtk.models.api.scene.world_create_request import WorldCreateRequest
from osbtk.models.scene.world_space import WorldSpace
from osbtk.api_client import ApiClient
from osbtk.client.options import WorldCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from osbtk.client.runtime.storyboard.effect_layer import EffectLayer


class World3d(WorldBase, ABC):
    """The osb_client `World3d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: World3dAPI) -> None:
        """Binds this client to its generated API client and runtime value."""
        super().__init__(configuration, value, api)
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

    def __enter__(self) -> "World3d":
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

    @overload
    def create(self) -> World3dRuntime:
        """Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.

        Returns:
            Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]]) -> World3dRuntime:
        """Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.

        Returns:
            Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], *, color: Optional[List[Keyframe4]] = None, name: Optional[str] = None, opacity: Optional[List[Keyframe1]] = None, orientation: Optional[List[Keyframe4]] = None, pivot: Optional[List[Keyframe3]] = None, position: Optional[List[Keyframe3]] = None, rotation: Optional[List[Keyframe3]] = None, rotationX: Optional[List[Keyframe1]] = None, rotationY: Optional[List[Keyframe1]] = None, rotationZ: Optional[List[Keyframe1]] = None, scale: Optional[List[Keyframe3]] = None, space: Optional[WorldSpace] = None, timeline: Optional[TransformTimeline3d] = None, zDepth: Optional[List[Keyframe1]] = None) -> World3dRuntime:
        """Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.

        Returns:
            Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
        """
        ...

    @overload
    def create(self, options: WorldCreateOptions) -> World3dRuntime:
        """Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.

        Args:
            options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.

        Returns:
            Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
        """
        ...

    def create(self, *args: object, **kwargs: object) -> World3dRuntime:
        """Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.

        Returns:
            Create a world value with an initial empty 3D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
        """
        options = args[0] if args and isinstance(args[0], WorldCreateOptions) else WorldCreateOptions(*args, **kwargs)
        return self._create_value_client("World3d", World3dAPI(self._configuration).create(WorldCreateRequest(**to_kwargs(options))))
