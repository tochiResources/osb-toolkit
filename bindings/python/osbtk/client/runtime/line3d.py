from __future__ import annotations

from ...api.line3d_api import Line3dAPI
from ...models.line3d_create_request import Line3dCreateRequest
from ...models.node3d_input import Node3dInput
from ..options import Line3dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Line3d:
    """The clean `Line3d` client."""

    def __init__(self, api: Line3dAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Line3d)

    @overload
    def create(self, texturePath: str) -> Node3dInput:
        """A `Line3d.create` request.

        Args:
            texturePath: The line texture path.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """A `Line3d.create` request.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[int]) -> Node3dInput:
        """A `Line3d.create` request.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin id (`0..8`).

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create(self, options: Line3dCreateOptions) -> Node3dInput:
        """A `Line3d.create` request.

        Args:
            options: A `Line3d.create` request.

        Returns:
            A new 3D line node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node3dInput:
        """A `Line3d.create` request.

        Returns:
            A new 3D line node
        """
        options = args[0] if args and isinstance(args[0], Line3dCreateOptions) else Line3dCreateOptions(*args, **kwargs)
        return self._api.create(Line3dCreateRequest(**to_kwargs(options)))
