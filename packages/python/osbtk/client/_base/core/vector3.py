from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.core.vector3_api import Vector3API
from osbtk.models.core.vector3 import Vector3
from osbtk.models.api.core.vector3_add_request import Vector3AddRequest
from osbtk.models.api.core.vector3_cross_request import Vector3CrossRequest
from osbtk.models.api.core.vector3_dot_request import Vector3DotRequest
from osbtk.models.api.core.vector3_length_request import Vector3LengthRequest
from osbtk.models.api.core.vector3_lerp_request import Vector3LerpRequest
from osbtk.models.api.core.vector3_multiply_request import Vector3MultiplyRequest
from osbtk.models.api.core.vector3_negate_request import Vector3NegateRequest
from osbtk.models.api.core.vector3_normalize_request import Vector3NormalizeRequest
from osbtk.models.api.core.vector3_scale_request import Vector3ScaleRequest
from osbtk.models.api.core.vector3_subtract_request import Vector3SubtractRequest
from osbtk.models.api.core.vector3_xy_request import Vector3XyRequest
from osbtk.client.options import Vector3AddOptions, Vector3CrossOptions, Vector3DotOptions, Vector3LengthOptions, Vector3LerpOptions, Vector3MultiplyOptions, Vector3NegateOptions, Vector3NormalizeOptions, Vector3ScaleOptions, Vector3SubtractOptions, Vector3XyOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Vector3(ABC):
    """The stateless osb_client `Vector3` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Vector3` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Vector3API:
        """Returns the generated `Vector3` API bound to the stateless native bridge."""
        return Vector3API(cls._configuration())

    @overload
    @classmethod
    def add(cls, a: Vector3, b: Vector3) -> Vector3:
        """Add two 3D vectors.

        Args:
            a: The first 3D vector.
            b: The second 3D vector.

        Returns:
            Add two 3D vectors.
        """
        ...

    @overload
    @classmethod
    def add(cls, options: Vector3AddOptions) -> Vector3:
        """Add two 3D vectors.

        Args:
            options: Add two 3D vectors.

        Returns:
            Add two 3D vectors.
        """
        ...

    @classmethod
    def add(cls, *args: object, **kwargs: object) -> Vector3:
        """Add two 3D vectors.

        Returns:
            Add two 3D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector3AddOptions) else Vector3AddOptions(*args, **kwargs)
        return Vector3API(cls._configuration()).add(Vector3AddRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def cross(cls, a: Vector3, b: Vector3) -> Vector3:
        """Compute the cross product of two 3D vectors.

        Args:
            a: The first 3D vector.
            b: The second 3D vector.

        Returns:
            Compute the cross product of two 3D vectors.
        """
        ...

    @overload
    @classmethod
    def cross(cls, options: Vector3CrossOptions) -> Vector3:
        """Compute the cross product of two 3D vectors.

        Args:
            options: Compute the cross product of two 3D vectors.

        Returns:
            Compute the cross product of two 3D vectors.
        """
        ...

    @classmethod
    def cross(cls, *args: object, **kwargs: object) -> Vector3:
        """Compute the cross product of two 3D vectors.

        Returns:
            Compute the cross product of two 3D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector3CrossOptions) else Vector3CrossOptions(*args, **kwargs)
        return Vector3API(cls._configuration()).cross(Vector3CrossRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def dot(cls, a: Vector3, b: Vector3) -> Vector3:
        """Compute the dot product of two 3D vectors.

        Args:
            a: The first 3D vector.
            b: The second 3D vector.

        Returns:
            Compute the dot product of two 3D vectors.
        """
        ...

    @overload
    @classmethod
    def dot(cls, options: Vector3DotOptions) -> Vector3:
        """Compute the dot product of two 3D vectors.

        Args:
            options: Compute the dot product of two 3D vectors.

        Returns:
            Compute the dot product of two 3D vectors.
        """
        ...

    @classmethod
    def dot(cls, *args: object, **kwargs: object) -> Vector3:
        """Compute the dot product of two 3D vectors.

        Returns:
            Compute the dot product of two 3D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector3DotOptions) else Vector3DotOptions(*args, **kwargs)
        return Vector3API(cls._configuration()).dot(Vector3DotRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def length(cls, value: Vector3) -> Vector3:
        """Return the length of a 3D vector.

        Args:
            value: The input vector.

        Returns:
            Return the length of a 3D vector.
        """
        ...

    @overload
    @classmethod
    def length(cls, options: Vector3LengthOptions) -> Vector3:
        """Return the length of a 3D vector.

        Args:
            options: Return the length of a 3D vector.

        Returns:
            Return the length of a 3D vector.
        """
        ...

    @classmethod
    def length(cls, *args: object, **kwargs: object) -> Vector3:
        """Return the length of a 3D vector.

        Returns:
            Return the length of a 3D vector.
        """
        options = args[0] if args and isinstance(args[0], Vector3LengthOptions) else Vector3LengthOptions(*args, **kwargs)
        return Vector3API(cls._configuration()).length(Vector3LengthRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def lerp(cls, a: Vector3, b: Vector3, t: float) -> Vector3:
        """Linearly interpolate between two 3D vectors.

        Args:
            a: The vector at `t = 0`.
            b: The vector at `t = 1`.
            t: The interpolation factor.

        Returns:
            Linearly interpolate between two 3D vectors.
        """
        ...

    @overload
    @classmethod
    def lerp(cls, options: Vector3LerpOptions) -> Vector3:
        """Linearly interpolate between two 3D vectors.

        Args:
            options: Linearly interpolate between two 3D vectors.

        Returns:
            Linearly interpolate between two 3D vectors.
        """
        ...

    @classmethod
    def lerp(cls, *args: object, **kwargs: object) -> Vector3:
        """Linearly interpolate between two 3D vectors.

        Returns:
            Linearly interpolate between two 3D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector3LerpOptions) else Vector3LerpOptions(*args, **kwargs)
        return Vector3API(cls._configuration()).lerp(Vector3LerpRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def multiply(cls, a: Vector3, b: Vector3) -> Vector3:
        """Multiply two 3D vectors component-wise.

        Args:
            a: The first 3D vector.
            b: The second 3D vector.

        Returns:
            Multiply two 3D vectors component-wise.
        """
        ...

    @overload
    @classmethod
    def multiply(cls, options: Vector3MultiplyOptions) -> Vector3:
        """Multiply two 3D vectors component-wise.

        Args:
            options: Multiply two 3D vectors component-wise.

        Returns:
            Multiply two 3D vectors component-wise.
        """
        ...

    @classmethod
    def multiply(cls, *args: object, **kwargs: object) -> Vector3:
        """Multiply two 3D vectors component-wise.

        Returns:
            Multiply two 3D vectors component-wise.
        """
        options = args[0] if args and isinstance(args[0], Vector3MultiplyOptions) else Vector3MultiplyOptions(*args, **kwargs)
        return Vector3API(cls._configuration()).multiply(Vector3MultiplyRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def negate(cls, value: Vector3) -> Vector3:
        """Negate a 3D vector.

        Args:
            value: The vector to negate.

        Returns:
            Negate a 3D vector.
        """
        ...

    @overload
    @classmethod
    def negate(cls, options: Vector3NegateOptions) -> Vector3:
        """Negate a 3D vector.

        Args:
            options: Negate a 3D vector.

        Returns:
            Negate a 3D vector.
        """
        ...

    @classmethod
    def negate(cls, *args: object, **kwargs: object) -> Vector3:
        """Negate a 3D vector.

        Returns:
            Negate a 3D vector.
        """
        options = args[0] if args and isinstance(args[0], Vector3NegateOptions) else Vector3NegateOptions(*args, **kwargs)
        return Vector3API(cls._configuration()).negate(Vector3NegateRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def normalize(cls, value: Vector3) -> Vector3:
        """Normalize a 3D vector to unit length.

        Args:
            value: The vector to normalize.

        Returns:
            Normalize a 3D vector to unit length.
        """
        ...

    @overload
    @classmethod
    def normalize(cls, options: Vector3NormalizeOptions) -> Vector3:
        """Normalize a 3D vector to unit length.

        Args:
            options: Normalize a 3D vector to unit length.

        Returns:
            Normalize a 3D vector to unit length.
        """
        ...

    @classmethod
    def normalize(cls, *args: object, **kwargs: object) -> Vector3:
        """Normalize a 3D vector to unit length.

        Returns:
            Normalize a 3D vector to unit length.
        """
        options = args[0] if args and isinstance(args[0], Vector3NormalizeOptions) else Vector3NormalizeOptions(*args, **kwargs)
        return Vector3API(cls._configuration()).normalize(Vector3NormalizeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def scale(cls, value: Vector3, factor: float) -> Vector3:
        """Scale a 3D vector by a scalar.

        Args:
            value: The vector to scale.
            factor: The scale factor.

        Returns:
            Scale a 3D vector by a scalar.
        """
        ...

    @overload
    @classmethod
    def scale(cls, options: Vector3ScaleOptions) -> Vector3:
        """Scale a 3D vector by a scalar.

        Args:
            options: Scale a 3D vector by a scalar.

        Returns:
            Scale a 3D vector by a scalar.
        """
        ...

    @classmethod
    def scale(cls, *args: object, **kwargs: object) -> Vector3:
        """Scale a 3D vector by a scalar.

        Returns:
            Scale a 3D vector by a scalar.
        """
        options = args[0] if args and isinstance(args[0], Vector3ScaleOptions) else Vector3ScaleOptions(*args, **kwargs)
        return Vector3API(cls._configuration()).scale(Vector3ScaleRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def subtract(cls, a: Vector3, b: Vector3) -> Vector3:
        """Subtract two 3D vectors.

        Args:
            a: The first 3D vector.
            b: The second 3D vector.

        Returns:
            Subtract two 3D vectors.
        """
        ...

    @overload
    @classmethod
    def subtract(cls, options: Vector3SubtractOptions) -> Vector3:
        """Subtract two 3D vectors.

        Args:
            options: Subtract two 3D vectors.

        Returns:
            Subtract two 3D vectors.
        """
        ...

    @classmethod
    def subtract(cls, *args: object, **kwargs: object) -> Vector3:
        """Subtract two 3D vectors.

        Returns:
            Subtract two 3D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector3SubtractOptions) else Vector3SubtractOptions(*args, **kwargs)
        return Vector3API(cls._configuration()).subtract(Vector3SubtractRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def xy(cls, value: Vector3) -> Vector3:
        """Return the XY components of a 3D vector.

        Args:
            value: The input vector.

        Returns:
            Return the XY components of a 3D vector.
        """
        ...

    @overload
    @classmethod
    def xy(cls, options: Vector3XyOptions) -> Vector3:
        """Return the XY components of a 3D vector.

        Args:
            options: Return the XY components of a 3D vector.

        Returns:
            Return the XY components of a 3D vector.
        """
        ...

    @classmethod
    def xy(cls, *args: object, **kwargs: object) -> Vector3:
        """Return the XY components of a 3D vector.

        Returns:
            Return the XY components of a 3D vector.
        """
        options = args[0] if args and isinstance(args[0], Vector3XyOptions) else Vector3XyOptions(*args, **kwargs)
        return Vector3API(cls._configuration()).xy(Vector3XyRequest(**to_kwargs(options))).value
