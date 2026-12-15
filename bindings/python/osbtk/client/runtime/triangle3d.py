from __future__ import annotations

from ...api.triangle3d_api import Triangle3dAPI
from ...models.node3d_input import Node3dInput
from ...models.triangle3d_create_request import Triangle3dCreateRequest
from ..options import Triangle3dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Triangle3d:
    """The osb_client `Triangle3d` client."""

    def __init__(self, api: Triangle3dAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Triangle3d` client."""
        return isinstance(value, Triangle3d)

    @overload
    def create(self, texturePath: str) -> Node3dInput:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str]) -> Node3dInput:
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
    def create(self, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[int]) -> Node3dInput:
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
    def create(self, options: Triangle3dCreateOptions) -> Node3dInput:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            options: Create a 3D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 3D triangle node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 3D triangle node
        """
        options = args[0] if args and isinstance(args[0], Triangle3dCreateOptions) else Triangle3dCreateOptions(*args, **kwargs)
        return self._api.create(Triangle3dCreateRequest(**to_kwargs(options)))
