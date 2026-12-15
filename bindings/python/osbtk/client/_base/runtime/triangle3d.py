from __future__ import annotations

from ....api.triangle3d_api import Triangle3dAPI
from ....models.node3d_input import Node3dInput
from ....models.triangle3d_create_request import Triangle3dCreateRequest
from ...options import Triangle3dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Triangle3d:
    """The stateless osb_client `Triangle3d` base client."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Triangle3d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Triangle3dAPI:
        """Returns the generated `Triangle3d` API bound to the stateless native bridge."""
        return Triangle3dAPI(cls._configuration())

    @overload
    @classmethod
    def create(cls, texturePath: str) -> Node3dInput:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    @classmethod
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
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
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str]) -> Node3dInput:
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
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[int]) -> Node3dInput:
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
    def create(cls, options: Triangle3dCreateOptions) -> Node3dInput:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            options: Create a 3D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 3D triangle node
        """
        ...

    @classmethod
    def create(cls, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 3D triangle node
        """
        options = args[0] if args and isinstance(args[0], Triangle3dCreateOptions) else Triangle3dCreateOptions(*args, **kwargs)
        return cls._api().create(Triangle3dCreateRequest(**to_kwargs(options)))
