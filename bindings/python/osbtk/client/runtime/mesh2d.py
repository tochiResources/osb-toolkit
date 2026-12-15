from __future__ import annotations

from ...api.mesh2d_api import Mesh2dAPI
from ...models.mesh2d_create_request import Mesh2dCreateRequest
from ...models.node2d_input import Node2dInput
from ...models.osb_origin import OsbOrigin
from ..options import Mesh2dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Mesh2d:
    """The osb_client `Mesh2d` client."""

    def __init__(self, api: Mesh2dAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Mesh2d` client."""
        return isinstance(value, Mesh2d)

    @overload
    def create(self) -> Node2dInput:
        """Create a 2D mesh node with optional texture, origin and bitmap size.

        Returns:
            A new 2D mesh node
        """
        ...

    @overload
    def create(self, bitmapSize: Optional[List[float]]) -> Node2dInput:
        """Create a 2D mesh node with optional texture, origin and bitmap size.

        Args:
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 2D mesh node
        """
        ...

    @overload
    def create(self, bitmapSize: Optional[List[float]], name: Optional[str]) -> Node2dInput:
        """Create a 2D mesh node with optional texture, origin and bitmap size.

        Args:
            bitmapSize: The texture size used for scale conversion.
            name: A label for debugging.

        Returns:
            A new 2D mesh node
        """
        ...

    @overload
    def create(self, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[OsbOrigin]) -> Node2dInput:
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
    def create(self, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[OsbOrigin], texturePath: Optional[str]) -> Node2dInput:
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
    def create(self, options: Mesh2dCreateOptions) -> Node2dInput:
        """Create a 2D mesh node with optional texture, origin and bitmap size.

        Args:
            options: Create a 2D mesh node with optional texture, origin and bitmap size.

        Returns:
            A new 2D mesh node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node2dInput:
        """Create a 2D mesh node with optional texture, origin and bitmap size.

        Returns:
            A new 2D mesh node
        """
        options = args[0] if args and isinstance(args[0], Mesh2dCreateOptions) else Mesh2dCreateOptions(*args, **kwargs)
        return self._api.create(Mesh2dCreateRequest(**to_kwargs(options)))
