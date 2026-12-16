from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.line2d_api import Line2dAPI
from osbtk.client._base.libraries.scene.sprite2d import Sprite2d as Sprite2dBase
from osbtk.models.api.scene.line2d_create_request import Line2dCreateRequest
from osbtk.models.scene.node2d import Node2d
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.client.options import Line2dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Line2d(Sprite2dBase, ABC):
    """The stateless osb_client `Line2d` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Line2d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Line2dAPI:
        """Returns the generated `Line2d` API bound to the stateless native bridge."""
        return Line2dAPI(cls._configuration())

    @overload
    @classmethod
    def create(cls, texturePath: str) -> Node2d:
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.

        Returns:
            A new 2D line node
        """
        ...

    @overload
    @classmethod
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]]) -> Node2d:
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 2D line node
        """
        ...

    @overload
    @classmethod
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin]) -> Node2d:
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
    @classmethod
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin], name: Optional[str]) -> Node2d:
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin.
            name: An optional line node name for generator lookups.

        Returns:
            A new 2D line node
        """
        ...

    @overload
    @classmethod
    def create(cls, options: Line2dCreateOptions) -> Node2d:
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Args:
            options: Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            A new 2D line node
        """
        ...

    @classmethod
    def create(cls, *args: object, **kwargs: object) -> Node2d:
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            A new 2D line node
        """
        options = args[0] if args and isinstance(args[0], Line2dCreateOptions) else Line2dCreateOptions(*args, **kwargs)
        return Line2dAPI(cls._configuration()).create(Line2dCreateRequest(**to_kwargs(options)))
