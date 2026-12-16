from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.mesh2d_api import Mesh2dAPI
from osbtk.client._base.libraries.scene.sprite2d import Sprite2d as Sprite2dBase
from osbtk.models.api.scene.mesh2d_create_request import Mesh2dCreateRequest
from osbtk.models.scene.node2d import Node2d
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.client.options import Mesh2dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Mesh2d(Sprite2dBase, ABC):
    """The stateless osb_client `Mesh2d` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Mesh2d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Mesh2dAPI:
        """Returns the generated `Mesh2d` API bound to the stateless native bridge."""
        return Mesh2dAPI(cls._configuration())

    @overload
    @classmethod
    def create(cls) -> Node2d:
        """Create a 2D mesh node with optional texture, origin and bitmap size.

        Returns:
            A new 2D mesh node
        """
        ...

    @overload
    @classmethod
    def create(cls, bitmapSize: Optional[List[float]]) -> Node2d:
        """Create a 2D mesh node with optional texture, origin and bitmap size.

        Args:
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 2D mesh node
        """
        ...

    @overload
    @classmethod
    def create(cls, bitmapSize: Optional[List[float]], name: Optional[str]) -> Node2d:
        """Create a 2D mesh node with optional texture, origin and bitmap size.

        Args:
            bitmapSize: The texture size used for scale conversion.
            name: A label for debugging.

        Returns:
            A new 2D mesh node
        """
        ...

    @overload
    @classmethod
    def create(cls, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[OsbOrigin]) -> Node2d:
        """Create a 2D mesh node with optional texture, origin and bitmap size.

        Args:
            bitmapSize: The texture size used for scale conversion.
            name: A label for debugging.
            origin: The texture anchor origin.

        Returns:
            A new 2D mesh node
        """
        ...

    @overload
    @classmethod
    def create(cls, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[OsbOrigin], texturePath: Optional[str]) -> Node2d:
        """Create a 2D mesh node with optional texture, origin and bitmap size.

        Args:
            bitmapSize: The texture size used for scale conversion.
            name: A label for debugging.
            origin: The texture anchor origin.
            texturePath: The default texture path.

        Returns:
            A new 2D mesh node
        """
        ...

    @overload
    @classmethod
    def create(cls, options: Mesh2dCreateOptions) -> Node2d:
        """Create a 2D mesh node with optional texture, origin and bitmap size.

        Args:
            options: Create a 2D mesh node with optional texture, origin and bitmap size.

        Returns:
            A new 2D mesh node
        """
        ...

    @classmethod
    def create(cls, *args: object, **kwargs: object) -> Node2d:
        """Create a 2D mesh node with optional texture, origin and bitmap size.

        Returns:
            A new 2D mesh node
        """
        options = args[0] if args and isinstance(args[0], Mesh2dCreateOptions) else Mesh2dCreateOptions(*args, **kwargs)
        return Mesh2dAPI(cls._configuration()).create(Mesh2dCreateRequest(**to_kwargs(options)))
