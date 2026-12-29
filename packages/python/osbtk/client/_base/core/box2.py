from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.core.box2_api import Box2API
from osbtk.models.core.box2 import Box2
from osbtk.models.api.core.box2_center_request import Box2CenterRequest
from osbtk.models.api.core.box2_contains_request import Box2ContainsRequest
from osbtk.models.api.core.box2_from_center_size_request import Box2FromCenterSizeRequest
from osbtk.models.api.core.box2_size_request import Box2SizeRequest
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import Box2CenterOptions, Box2ContainsOptions, Box2FromCenterSizeOptions, Box2SizeOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Box2(ABC):
    """The stateless osb_client `Box2` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Box2` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Box2API:
        """Returns the generated `Box2` API bound to the stateless native bridge."""
        return Box2API(cls._configuration())

    @overload
    @classmethod
    def center(cls, value: Box2) -> Vector2:
        """Return the center point of a 2D bounding box.

        Args:
            value: The input box.

        Returns:
            Return the center point of a 2D bounding box.
        """
        ...

    @overload
    @classmethod
    def center(cls, options: Box2CenterOptions) -> Vector2:
        """Return the center point of a 2D bounding box.

        Args:
            options: Return the center point of a 2D bounding box.

        Returns:
            Return the center point of a 2D bounding box.
        """
        ...

    @classmethod
    def center(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the center point of a 2D bounding box.

        Returns:
            Return the center point of a 2D bounding box.
        """
        options = args[0] if args and isinstance(args[0], Box2CenterOptions) else Box2CenterOptions(*args, **kwargs)
        return Box2API(cls._configuration()).center(Box2CenterRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def contains(cls, point: Vector2, value: Box2) -> bool:
        """Return whether a point lies inside or on a 2D bounding box.

        Args:
            point: The point to test.
            value: The input box.

        Returns:
            Return whether a point lies inside or on a 2D bounding box.
        """
        ...

    @overload
    @classmethod
    def contains(cls, options: Box2ContainsOptions) -> bool:
        """Return whether a point lies inside or on a 2D bounding box.

        Args:
            options: Return whether a point lies inside or on a 2D bounding box.

        Returns:
            Return whether a point lies inside or on a 2D bounding box.
        """
        ...

    @classmethod
    def contains(cls, *args: object, **kwargs: object) -> bool:
        """Return whether a point lies inside or on a 2D bounding box.

        Returns:
            Return whether a point lies inside or on a 2D bounding box.
        """
        options = args[0] if args and isinstance(args[0], Box2ContainsOptions) else Box2ContainsOptions(*args, **kwargs)
        return Box2API(cls._configuration()).contains(Box2ContainsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def from_center_size(cls, center: Vector2, size: Vector2) -> Box2:
        """Build a 2D bounding box from its center and size.

        Args:
            center: The box center.
            size: The box width and height.

        Returns:
            Build a 2D bounding box from its center and size.
        """
        ...

    @overload
    @classmethod
    def from_center_size(cls, options: Box2FromCenterSizeOptions) -> Box2:
        """Build a 2D bounding box from its center and size.

        Args:
            options: Build a 2D bounding box from its center and size.

        Returns:
            Build a 2D bounding box from its center and size.
        """
        ...

    @classmethod
    def from_center_size(cls, *args: object, **kwargs: object) -> Box2:
        """Build a 2D bounding box from its center and size.

        Returns:
            Build a 2D bounding box from its center and size.
        """
        options = args[0] if args and isinstance(args[0], Box2FromCenterSizeOptions) else Box2FromCenterSizeOptions(*args, **kwargs)
        return Box2API(cls._configuration()).from_center_size(Box2FromCenterSizeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def size(cls, value: Box2) -> Vector2:
        """Return the width and height of a 2D bounding box as a vector.

        Args:
            value: The input box.

        Returns:
            Return the width and height of a 2D bounding box as a vector.
        """
        ...

    @overload
    @classmethod
    def size(cls, options: Box2SizeOptions) -> Vector2:
        """Return the width and height of a 2D bounding box as a vector.

        Args:
            options: Return the width and height of a 2D bounding box as a vector.

        Returns:
            Return the width and height of a 2D bounding box as a vector.
        """
        ...

    @classmethod
    def size(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the width and height of a 2D bounding box as a vector.

        Returns:
            Return the width and height of a 2D bounding box as a vector.
        """
        options = args[0] if args and isinstance(args[0], Box2SizeOptions) else Box2SizeOptions(*args, **kwargs)
        return Box2API(cls._configuration()).size(Box2SizeRequest(**to_kwargs(options))).value
