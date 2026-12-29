from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.core.vector2_api import Vector2API
from osbtk.models.core.vector2 import Vector2
from osbtk.models.api.core.vector2_add_request import Vector2AddRequest
from osbtk.models.api.core.vector2_distance_request import Vector2DistanceRequest
from osbtk.models.api.core.vector2_dot_request import Vector2DotRequest
from osbtk.models.api.core.vector2_length_request import Vector2LengthRequest
from osbtk.models.api.core.vector2_length_squared_request import Vector2LengthSquaredRequest
from osbtk.models.api.core.vector2_lerp_request import Vector2LerpRequest
from osbtk.models.api.core.vector2_max_request import Vector2MaxRequest
from osbtk.models.api.core.vector2_min_request import Vector2MinRequest
from osbtk.models.api.core.vector2_multiply_request import Vector2MultiplyRequest
from osbtk.models.api.core.vector2_negate_request import Vector2NegateRequest
from osbtk.models.api.core.vector2_normalize_request import Vector2NormalizeRequest
from osbtk.models.api.core.vector2_perpendicular_request import Vector2PerpendicularRequest
from osbtk.models.api.core.vector2_reflect_request import Vector2ReflectRequest
from osbtk.models.api.core.vector2_scale_request import Vector2ScaleRequest
from osbtk.models.api.core.vector2_subtract_request import Vector2SubtractRequest
from osbtk.client.options import Vector2AddOptions, Vector2DistanceOptions, Vector2DotOptions, Vector2LengthOptions, Vector2LengthSquaredOptions, Vector2LerpOptions, Vector2MaxOptions, Vector2MinOptions, Vector2MultiplyOptions, Vector2NegateOptions, Vector2NormalizeOptions, Vector2PerpendicularOptions, Vector2ReflectOptions, Vector2ScaleOptions, Vector2SubtractOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Vector2(ABC):
    """The stateless osb_client `Vector2` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Vector2` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Vector2API:
        """Returns the generated `Vector2` API bound to the stateless native bridge."""
        return Vector2API(cls._configuration())

    @overload
    @classmethod
    def add(cls, a: Vector2, b: Vector2) -> Vector2:
        """Add two 2D vectors.

        Args:
            a: The first 2D vector.
            b: The second 2D vector.

        Returns:
            Add two 2D vectors.
        """
        ...

    @overload
    @classmethod
    def add(cls, options: Vector2AddOptions) -> Vector2:
        """Add two 2D vectors.

        Args:
            options: Add two 2D vectors.

        Returns:
            Add two 2D vectors.
        """
        ...

    @classmethod
    def add(cls, *args: object, **kwargs: object) -> Vector2:
        """Add two 2D vectors.

        Returns:
            Add two 2D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector2AddOptions) else Vector2AddOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).add(Vector2AddRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def distance(cls, a: Vector2, b: Vector2) -> Vector2:
        """Return the distance between two 2D vectors.

        Args:
            a: The first 2D vector.
            b: The second 2D vector.

        Returns:
            Return the distance between two 2D vectors.
        """
        ...

    @overload
    @classmethod
    def distance(cls, options: Vector2DistanceOptions) -> Vector2:
        """Return the distance between two 2D vectors.

        Args:
            options: Return the distance between two 2D vectors.

        Returns:
            Return the distance between two 2D vectors.
        """
        ...

    @classmethod
    def distance(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the distance between two 2D vectors.

        Returns:
            Return the distance between two 2D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector2DistanceOptions) else Vector2DistanceOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).distance(Vector2DistanceRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def dot(cls, a: Vector2, b: Vector2) -> Vector2:
        """Compute the dot product of two 2D vectors.

        Args:
            a: The first 2D vector.
            b: The second 2D vector.

        Returns:
            Compute the dot product of two 2D vectors.
        """
        ...

    @overload
    @classmethod
    def dot(cls, options: Vector2DotOptions) -> Vector2:
        """Compute the dot product of two 2D vectors.

        Args:
            options: Compute the dot product of two 2D vectors.

        Returns:
            Compute the dot product of two 2D vectors.
        """
        ...

    @classmethod
    def dot(cls, *args: object, **kwargs: object) -> Vector2:
        """Compute the dot product of two 2D vectors.

        Returns:
            Compute the dot product of two 2D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector2DotOptions) else Vector2DotOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).dot(Vector2DotRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def length(cls, value: Vector2) -> Vector2:
        """Return the length of a 2D vector.

        Args:
            value: The input vector.

        Returns:
            Return the length of a 2D vector.
        """
        ...

    @overload
    @classmethod
    def length(cls, options: Vector2LengthOptions) -> Vector2:
        """Return the length of a 2D vector.

        Args:
            options: Return the length of a 2D vector.

        Returns:
            Return the length of a 2D vector.
        """
        ...

    @classmethod
    def length(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the length of a 2D vector.

        Returns:
            Return the length of a 2D vector.
        """
        options = args[0] if args and isinstance(args[0], Vector2LengthOptions) else Vector2LengthOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).length(Vector2LengthRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def length_squared(cls, value: Vector2) -> Vector2:
        """Return the squared length of a 2D vector.

        Args:
            value: The input vector.

        Returns:
            Return the squared length of a 2D vector.
        """
        ...

    @overload
    @classmethod
    def length_squared(cls, options: Vector2LengthSquaredOptions) -> Vector2:
        """Return the squared length of a 2D vector.

        Args:
            options: Return the squared length of a 2D vector.

        Returns:
            Return the squared length of a 2D vector.
        """
        ...

    @classmethod
    def length_squared(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the squared length of a 2D vector.

        Returns:
            Return the squared length of a 2D vector.
        """
        options = args[0] if args and isinstance(args[0], Vector2LengthSquaredOptions) else Vector2LengthSquaredOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).length_squared(Vector2LengthSquaredRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def lerp(cls, a: Vector2, b: Vector2, t: float) -> Vector2:
        """Linearly interpolate between two 2D vectors.

        Args:
            a: The vector at `t = 0`.
            b: The vector at `t = 1`.
            t: The interpolation factor.

        Returns:
            Linearly interpolate between two 2D vectors.
        """
        ...

    @overload
    @classmethod
    def lerp(cls, options: Vector2LerpOptions) -> Vector2:
        """Linearly interpolate between two 2D vectors.

        Args:
            options: Linearly interpolate between two 2D vectors.

        Returns:
            Linearly interpolate between two 2D vectors.
        """
        ...

    @classmethod
    def lerp(cls, *args: object, **kwargs: object) -> Vector2:
        """Linearly interpolate between two 2D vectors.

        Returns:
            Linearly interpolate between two 2D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector2LerpOptions) else Vector2LerpOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).lerp(Vector2LerpRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def max(cls, a: Vector2, b: Vector2) -> Vector2:
        """Return the component-wise maximum of two 2D vectors.

        Args:
            a: The first 2D vector.
            b: The second 2D vector.

        Returns:
            Return the component-wise maximum of two 2D vectors.
        """
        ...

    @overload
    @classmethod
    def max(cls, options: Vector2MaxOptions) -> Vector2:
        """Return the component-wise maximum of two 2D vectors.

        Args:
            options: Return the component-wise maximum of two 2D vectors.

        Returns:
            Return the component-wise maximum of two 2D vectors.
        """
        ...

    @classmethod
    def max(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the component-wise maximum of two 2D vectors.

        Returns:
            Return the component-wise maximum of two 2D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector2MaxOptions) else Vector2MaxOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).max(Vector2MaxRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def min(cls, a: Vector2, b: Vector2) -> Vector2:
        """Return the component-wise minimum of two 2D vectors.

        Args:
            a: The first 2D vector.
            b: The second 2D vector.

        Returns:
            Return the component-wise minimum of two 2D vectors.
        """
        ...

    @overload
    @classmethod
    def min(cls, options: Vector2MinOptions) -> Vector2:
        """Return the component-wise minimum of two 2D vectors.

        Args:
            options: Return the component-wise minimum of two 2D vectors.

        Returns:
            Return the component-wise minimum of two 2D vectors.
        """
        ...

    @classmethod
    def min(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the component-wise minimum of two 2D vectors.

        Returns:
            Return the component-wise minimum of two 2D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector2MinOptions) else Vector2MinOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).min(Vector2MinRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def multiply(cls, a: Vector2, b: Vector2) -> Vector2:
        """Multiply two 2D vectors component-wise.

        Args:
            a: The first 2D vector.
            b: The second 2D vector.

        Returns:
            Multiply two 2D vectors component-wise.
        """
        ...

    @overload
    @classmethod
    def multiply(cls, options: Vector2MultiplyOptions) -> Vector2:
        """Multiply two 2D vectors component-wise.

        Args:
            options: Multiply two 2D vectors component-wise.

        Returns:
            Multiply two 2D vectors component-wise.
        """
        ...

    @classmethod
    def multiply(cls, *args: object, **kwargs: object) -> Vector2:
        """Multiply two 2D vectors component-wise.

        Returns:
            Multiply two 2D vectors component-wise.
        """
        options = args[0] if args and isinstance(args[0], Vector2MultiplyOptions) else Vector2MultiplyOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).multiply(Vector2MultiplyRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def negate(cls, value: Vector2) -> Vector2:
        """Negate a 2D vector.

        Args:
            value: The vector to negate.

        Returns:
            Negate a 2D vector.
        """
        ...

    @overload
    @classmethod
    def negate(cls, options: Vector2NegateOptions) -> Vector2:
        """Negate a 2D vector.

        Args:
            options: Negate a 2D vector.

        Returns:
            Negate a 2D vector.
        """
        ...

    @classmethod
    def negate(cls, *args: object, **kwargs: object) -> Vector2:
        """Negate a 2D vector.

        Returns:
            Negate a 2D vector.
        """
        options = args[0] if args and isinstance(args[0], Vector2NegateOptions) else Vector2NegateOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).negate(Vector2NegateRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def normalize(cls, value: Vector2) -> Vector2:
        """Normalize a 2D vector to unit length.

        Args:
            value: The vector to normalize.

        Returns:
            Normalize a 2D vector to unit length.
        """
        ...

    @overload
    @classmethod
    def normalize(cls, options: Vector2NormalizeOptions) -> Vector2:
        """Normalize a 2D vector to unit length.

        Args:
            options: Normalize a 2D vector to unit length.

        Returns:
            Normalize a 2D vector to unit length.
        """
        ...

    @classmethod
    def normalize(cls, *args: object, **kwargs: object) -> Vector2:
        """Normalize a 2D vector to unit length.

        Returns:
            Normalize a 2D vector to unit length.
        """
        options = args[0] if args and isinstance(args[0], Vector2NormalizeOptions) else Vector2NormalizeOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).normalize(Vector2NormalizeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def perpendicular(cls, value: Vector2) -> Vector2:
        """Return a 2D vector rotated 90 degrees counter-clockwise.

        Args:
            value: The input vector.

        Returns:
            Return a 2D vector rotated 90 degrees counter-clockwise.
        """
        ...

    @overload
    @classmethod
    def perpendicular(cls, options: Vector2PerpendicularOptions) -> Vector2:
        """Return a 2D vector rotated 90 degrees counter-clockwise.

        Args:
            options: Return a 2D vector rotated 90 degrees counter-clockwise.

        Returns:
            Return a 2D vector rotated 90 degrees counter-clockwise.
        """
        ...

    @classmethod
    def perpendicular(cls, *args: object, **kwargs: object) -> Vector2:
        """Return a 2D vector rotated 90 degrees counter-clockwise.

        Returns:
            Return a 2D vector rotated 90 degrees counter-clockwise.
        """
        options = args[0] if args and isinstance(args[0], Vector2PerpendicularOptions) else Vector2PerpendicularOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).perpendicular(Vector2PerpendicularRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def reflect(cls, vector: Vector2, normal: Vector2) -> Vector2:
        """Reflect a 2D vector about a normal.

        Args:
            vector: The vector to reflect.
            normal: The reflection normal.

        Returns:
            Reflect a 2D vector about a normal.
        """
        ...

    @overload
    @classmethod
    def reflect(cls, options: Vector2ReflectOptions) -> Vector2:
        """Reflect a 2D vector about a normal.

        Args:
            options: Reflect a 2D vector about a normal.

        Returns:
            Reflect a 2D vector about a normal.
        """
        ...

    @classmethod
    def reflect(cls, *args: object, **kwargs: object) -> Vector2:
        """Reflect a 2D vector about a normal.

        Returns:
            Reflect a 2D vector about a normal.
        """
        options = args[0] if args and isinstance(args[0], Vector2ReflectOptions) else Vector2ReflectOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).reflect(Vector2ReflectRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def scale(cls, value: Vector2, factor: float) -> Vector2:
        """Scale a 2D vector by a scalar.

        Args:
            value: The vector to scale.
            factor: The scale factor.

        Returns:
            Scale a 2D vector by a scalar.
        """
        ...

    @overload
    @classmethod
    def scale(cls, options: Vector2ScaleOptions) -> Vector2:
        """Scale a 2D vector by a scalar.

        Args:
            options: Scale a 2D vector by a scalar.

        Returns:
            Scale a 2D vector by a scalar.
        """
        ...

    @classmethod
    def scale(cls, *args: object, **kwargs: object) -> Vector2:
        """Scale a 2D vector by a scalar.

        Returns:
            Scale a 2D vector by a scalar.
        """
        options = args[0] if args and isinstance(args[0], Vector2ScaleOptions) else Vector2ScaleOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).scale(Vector2ScaleRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def subtract(cls, a: Vector2, b: Vector2) -> Vector2:
        """Subtract two 2D vectors.

        Args:
            a: The first 2D vector.
            b: The second 2D vector.

        Returns:
            Subtract two 2D vectors.
        """
        ...

    @overload
    @classmethod
    def subtract(cls, options: Vector2SubtractOptions) -> Vector2:
        """Subtract two 2D vectors.

        Args:
            options: Subtract two 2D vectors.

        Returns:
            Subtract two 2D vectors.
        """
        ...

    @classmethod
    def subtract(cls, *args: object, **kwargs: object) -> Vector2:
        """Subtract two 2D vectors.

        Returns:
            Subtract two 2D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector2SubtractOptions) else Vector2SubtractOptions(*args, **kwargs)
        return Vector2API(cls._configuration()).subtract(Vector2SubtractRequest(**to_kwargs(options))).value
