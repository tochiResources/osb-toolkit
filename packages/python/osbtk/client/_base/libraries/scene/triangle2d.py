from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.triangle2d_api import Triangle2dAPI
from osbtk.client._base.libraries.scene.sprite2d import Sprite2d as Sprite2dBase
from osbtk.models.scene.node2d import Node2d
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.api.scene.triangle2d_create_request import Triangle2dCreateRequest
from osbtk.client.options import Triangle2dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Triangle2d(Sprite2dBase, ABC):
    """The stateless osb_client `Triangle2d` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Triangle2d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Triangle2dAPI:
        """Returns the generated `Triangle2d` API bound to the stateless native bridge."""
        return Triangle2dAPI(cls._configuration())

    @overload
    @classmethod
    def create(cls, texturePath: str) -> Node2d:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.

        Returns:
            A new 2D triangle node
        """
        ...

    @overload
    @classmethod
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]]) -> Node2d:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 2D triangle node
        """
        ...

    @overload
    @classmethod
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin]) -> Node2d:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin.

        Returns:
            A new 2D triangle node
        """
        ...

    @overload
    @classmethod
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin], name: Optional[str]) -> Node2d:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin.
            name: An optional triangle node name for generator lookups.

        Returns:
            A new 2D triangle node
        """
        ...

    @overload
    @classmethod
    def create(cls, options: Triangle2dCreateOptions) -> Node2d:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Args:
            options: Create a 2D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 2D triangle node
        """
        ...

    @classmethod
    def create(cls, *args: object, **kwargs: object) -> Node2d:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 2D triangle node
        """
        options = args[0] if args and isinstance(args[0], Triangle2dCreateOptions) else Triangle2dCreateOptions(*args, **kwargs)
        return Triangle2dAPI(cls._configuration()).create(Triangle2dCreateRequest(**to_kwargs(options)))
