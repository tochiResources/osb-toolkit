from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.triangle3d_api import Triangle3dAPI
from osbtk.client._base.libraries.scene.sprite3d import Sprite3d as Sprite3dBase
from osbtk.models.scene.node3d import Node3d
from osbtk.models.api.scene.triangle3d_create_request import Triangle3dCreateRequest
from osbtk.client.options import Triangle3dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Triangle3d(Sprite3dBase, ABC):
    """The stateless osb_client `Triangle3d` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Triangle3d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Triangle3dAPI:
        """Returns the generated `Triangle3d` API bound to the stateless native bridge."""
        return Triangle3dAPI(cls._configuration())

    @overload
    @classmethod
    def create(cls, texturePath: str) -> Node3d:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    @classmethod
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3d:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    @classmethod
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str]) -> Node3d:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            name: An optional triangle node name for generator lookups.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    @classmethod
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[int]) -> Node3d:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            name: An optional triangle node name for generator lookups.
            origin: The triangle anchor origin id (`0..8`).

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    @classmethod
    def create(cls, options: Triangle3dCreateOptions) -> Node3d:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            options: Create a 3D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 3D triangle node
        """
        ...

    @classmethod
    def create(cls, *args: object, **kwargs: object) -> Node3d:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 3D triangle node
        """
        options = args[0] if args and isinstance(args[0], Triangle3dCreateOptions) else Triangle3dCreateOptions(*args, **kwargs)
        return Triangle3dAPI(cls._configuration()).create(Triangle3dCreateRequest(**to_kwargs(options)))
