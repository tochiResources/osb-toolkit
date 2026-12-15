from __future__ import annotations

from ...api.line2d_api import Line2dAPI
from ...models.line2d_create_request import Line2dCreateRequest
from ...models.node2d_input import Node2dInput
from ...models.osb_origin import OsbOrigin
from ..options import Line2dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Line2d:
    """The osb_client `Line2d` client."""

    def __init__(self, api: Line2dAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Line2d` client."""
        return isinstance(value, Line2d)

    @overload
    def create(self, texturePath: str) -> Node2dInput:
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.

        Returns:
            A new 2D line node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node2dInput:
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 2D line node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin]) -> Node2dInput:
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin.

        Returns:
            A new 2D line node
        """
        ...

    @overload
    def create(self, options: Line2dCreateOptions) -> Node2dInput:
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Args:
            options: Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            A new 2D line node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node2dInput:
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            A new 2D line node
        """
        options = args[0] if args and isinstance(args[0], Line2dCreateOptions) else Line2dCreateOptions(*args, **kwargs)
        return self._api.create(Line2dCreateRequest(**to_kwargs(options)))
