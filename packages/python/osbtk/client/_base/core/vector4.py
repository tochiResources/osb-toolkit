from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.core.vector4_api import Vector4API
from osbtk.models.core.vector4 import Vector4
from osbtk.models.api.core.vector4_add_request import Vector4AddRequest
from osbtk.models.api.core.vector4_dot_request import Vector4DotRequest
from osbtk.models.api.core.vector4_length_request import Vector4LengthRequest
from osbtk.models.api.core.vector4_normalize_request import Vector4NormalizeRequest
from osbtk.models.api.core.vector4_scale_request import Vector4ScaleRequest
from osbtk.models.api.core.vector4_subtract_request import Vector4SubtractRequest
from osbtk.client.options import Vector4AddOptions, Vector4DotOptions, Vector4LengthOptions, Vector4NormalizeOptions, Vector4ScaleOptions, Vector4SubtractOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Vector4(ABC):
    """The stateless osb_client `Vector4` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Vector4` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Vector4API:
        """Returns the generated `Vector4` API bound to the stateless native bridge."""
        return Vector4API(cls._configuration())

    @overload
    @classmethod
    def add(cls, a: Vector4, b: Vector4) -> Vector4:
        """Add two 4D vectors.

        Args:
            a: The first 4D vector.
            b: The second 4D vector.

        Returns:
            Add two 4D vectors.
        """
        ...

    @overload
    @classmethod
    def add(cls, options: Vector4AddOptions) -> Vector4:
        """Add two 4D vectors.

        Args:
            options: Add two 4D vectors.

        Returns:
            Add two 4D vectors.
        """
        ...

    @classmethod
    def add(cls, *args: object, **kwargs: object) -> Vector4:
        """Add two 4D vectors.

        Returns:
            Add two 4D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector4AddOptions) else Vector4AddOptions(*args, **kwargs)
        return Vector4API(cls._configuration()).add(Vector4AddRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def dot(cls, a: Vector4, b: Vector4) -> Vector4:
        """Compute the dot product of two 4D vectors.

        Args:
            a: The first 4D vector.
            b: The second 4D vector.

        Returns:
            Compute the dot product of two 4D vectors.
        """
        ...

    @overload
    @classmethod
    def dot(cls, options: Vector4DotOptions) -> Vector4:
        """Compute the dot product of two 4D vectors.

        Args:
            options: Compute the dot product of two 4D vectors.

        Returns:
            Compute the dot product of two 4D vectors.
        """
        ...

    @classmethod
    def dot(cls, *args: object, **kwargs: object) -> Vector4:
        """Compute the dot product of two 4D vectors.

        Returns:
            Compute the dot product of two 4D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector4DotOptions) else Vector4DotOptions(*args, **kwargs)
        return Vector4API(cls._configuration()).dot(Vector4DotRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def length(cls, value: Vector4) -> Vector4:
        """Return the length of a 4D vector.

        Args:
            value: The input vector.

        Returns:
            Return the length of a 4D vector.
        """
        ...

    @overload
    @classmethod
    def length(cls, options: Vector4LengthOptions) -> Vector4:
        """Return the length of a 4D vector.

        Args:
            options: Return the length of a 4D vector.

        Returns:
            Return the length of a 4D vector.
        """
        ...

    @classmethod
    def length(cls, *args: object, **kwargs: object) -> Vector4:
        """Return the length of a 4D vector.

        Returns:
            Return the length of a 4D vector.
        """
        options = args[0] if args and isinstance(args[0], Vector4LengthOptions) else Vector4LengthOptions(*args, **kwargs)
        return Vector4API(cls._configuration()).length(Vector4LengthRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def normalize(cls, value: Vector4) -> Vector4:
        """Normalize a 4D vector to unit length.

        Args:
            value: The vector to normalize.

        Returns:
            Normalize a 4D vector to unit length.
        """
        ...

    @overload
    @classmethod
    def normalize(cls, options: Vector4NormalizeOptions) -> Vector4:
        """Normalize a 4D vector to unit length.

        Args:
            options: Normalize a 4D vector to unit length.

        Returns:
            Normalize a 4D vector to unit length.
        """
        ...

    @classmethod
    def normalize(cls, *args: object, **kwargs: object) -> Vector4:
        """Normalize a 4D vector to unit length.

        Returns:
            Normalize a 4D vector to unit length.
        """
        options = args[0] if args and isinstance(args[0], Vector4NormalizeOptions) else Vector4NormalizeOptions(*args, **kwargs)
        return Vector4API(cls._configuration()).normalize(Vector4NormalizeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def scale(cls, value: Vector4, factor: float) -> Vector4:
        """Scale a 4D vector by a scalar.

        Args:
            value: The vector to scale.
            factor: The scale factor.

        Returns:
            Scale a 4D vector by a scalar.
        """
        ...

    @overload
    @classmethod
    def scale(cls, options: Vector4ScaleOptions) -> Vector4:
        """Scale a 4D vector by a scalar.

        Args:
            options: Scale a 4D vector by a scalar.

        Returns:
            Scale a 4D vector by a scalar.
        """
        ...

    @classmethod
    def scale(cls, *args: object, **kwargs: object) -> Vector4:
        """Scale a 4D vector by a scalar.

        Returns:
            Scale a 4D vector by a scalar.
        """
        options = args[0] if args and isinstance(args[0], Vector4ScaleOptions) else Vector4ScaleOptions(*args, **kwargs)
        return Vector4API(cls._configuration()).scale(Vector4ScaleRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def subtract(cls, a: Vector4, b: Vector4) -> Vector4:
        """Subtract two 4D vectors.

        Args:
            a: The first 4D vector.
            b: The second 4D vector.

        Returns:
            Subtract two 4D vectors.
        """
        ...

    @overload
    @classmethod
    def subtract(cls, options: Vector4SubtractOptions) -> Vector4:
        """Subtract two 4D vectors.

        Args:
            options: Subtract two 4D vectors.

        Returns:
            Subtract two 4D vectors.
        """
        ...

    @classmethod
    def subtract(cls, *args: object, **kwargs: object) -> Vector4:
        """Subtract two 4D vectors.

        Returns:
            Subtract two 4D vectors.
        """
        options = args[0] if args and isinstance(args[0], Vector4SubtractOptions) else Vector4SubtractOptions(*args, **kwargs)
        return Vector4API(cls._configuration()).subtract(Vector4SubtractRequest(**to_kwargs(options))).value
