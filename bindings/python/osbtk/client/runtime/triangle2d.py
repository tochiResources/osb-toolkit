from __future__ import annotations

from ...api.triangle2d_api import Triangle2dAPI
from ...models.node2d_input import Node2dInput
from ...models.osb_origin import OsbOrigin
from ...models.triangle2d_create_request import Triangle2dCreateRequest
from ..options import Triangle2dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Triangle2d:
    """The osb_client `Triangle2d` client."""

    def __init__(self, api: Triangle2dAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Triangle2d` client."""
        return isinstance(value, Triangle2d)

    @overload
    def create(self, texturePath: str) -> Node2dInput:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.

        Returns:
            A new 2D triangle node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node2dInput:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 2D triangle node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin]) -> Node2dInput:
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
    def create(self, options: Triangle2dCreateOptions) -> Node2dInput:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Args:
            options: Create a 2D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 2D triangle node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node2dInput:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 2D triangle node
        """
        options = args[0] if args and isinstance(args[0], Triangle2dCreateOptions) else Triangle2dCreateOptions(*args, **kwargs)
        return self._api.create(Triangle2dCreateRequest(**to_kwargs(options)))
