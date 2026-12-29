from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.core.quaternion_api import QuaternionAPI
from osbtk.models.core.matrix4 import Matrix4
from osbtk.models.core.quaternion import Quaternion
from osbtk.models.api.core.quaternion_conjugate_request import QuaternionConjugateRequest
from osbtk.models.api.core.quaternion_dot_request import QuaternionDotRequest
from osbtk.models.api.core.quaternion_from_axis_angle_request import QuaternionFromAxisAngleRequest
from osbtk.models.api.core.quaternion_from_euler_request import QuaternionFromEulerRequest
from osbtk.models.api.core.quaternion_length_request import QuaternionLengthRequest
from osbtk.models.api.core.quaternion_multiply_request import QuaternionMultiplyRequest
from osbtk.models.api.core.quaternion_normalize_request import QuaternionNormalizeRequest
from osbtk.models.api.core.quaternion_rotate_vector_request import QuaternionRotateVectorRequest
from osbtk.models.api.core.quaternion_slerp_request import QuaternionSlerpRequest
from osbtk.models.api.core.quaternion_to_matrix_request import QuaternionToMatrixRequest
from osbtk.models.core.vector3 import Vector3
from osbtk.client.options import QuaternionConjugateOptions, QuaternionDotOptions, QuaternionFromAxisAngleOptions, QuaternionFromEulerOptions, QuaternionLengthOptions, QuaternionMultiplyOptions, QuaternionNormalizeOptions, QuaternionRotateVectorOptions, QuaternionSlerpOptions, QuaternionToMatrixOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Quaternion(ABC):
    """The stateless osb_client `Quaternion` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Quaternion` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> QuaternionAPI:
        """Returns the generated `Quaternion` API bound to the stateless native bridge."""
        return QuaternionAPI(cls._configuration())

    @overload
    @classmethod
    def conjugate(cls, quaternion: Quaternion) -> Quaternion:
        """Return the conjugate of a quaternion.

        Args:
            quaternion: The input quaternion.

        Returns:
            Return the conjugate of a quaternion.
        """
        ...

    @overload
    @classmethod
    def conjugate(cls, options: QuaternionConjugateOptions) -> Quaternion:
        """Return the conjugate of a quaternion.

        Args:
            options: Return the conjugate of a quaternion.

        Returns:
            Return the conjugate of a quaternion.
        """
        ...

    @classmethod
    def conjugate(cls, *args: object, **kwargs: object) -> Quaternion:
        """Return the conjugate of a quaternion.

        Returns:
            Return the conjugate of a quaternion.
        """
        options = args[0] if args and isinstance(args[0], QuaternionConjugateOptions) else QuaternionConjugateOptions(*args, **kwargs)
        return QuaternionAPI(cls._configuration()).conjugate(QuaternionConjugateRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def dot(cls, a: Quaternion, b: Quaternion) -> float:
        """Compute the dot product of two quaternions.

        Args:
            a: The first quaternion.
            b: The second quaternion.

        Returns:
            Compute the dot product of two quaternions.
        """
        ...

    @overload
    @classmethod
    def dot(cls, options: QuaternionDotOptions) -> float:
        """Compute the dot product of two quaternions.

        Args:
            options: Compute the dot product of two quaternions.

        Returns:
            Compute the dot product of two quaternions.
        """
        ...

    @classmethod
    def dot(cls, *args: object, **kwargs: object) -> float:
        """Compute the dot product of two quaternions.

        Returns:
            Compute the dot product of two quaternions.
        """
        options = args[0] if args and isinstance(args[0], QuaternionDotOptions) else QuaternionDotOptions(*args, **kwargs)
        return QuaternionAPI(cls._configuration()).dot(QuaternionDotRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def from_axis_angle(cls, axis: Vector3, angle: float) -> Quaternion:
        """Build a quaternion from an axis and an angle (radians).

        Args:
            axis: The rotation axis.
            angle: The rotation angle in radians.

        Returns:
            Build a quaternion from an axis and an angle (radians).
        """
        ...

    @overload
    @classmethod
    def from_axis_angle(cls, options: QuaternionFromAxisAngleOptions) -> Quaternion:
        """Build a quaternion from an axis and an angle (radians).

        Args:
            options: Build a quaternion from an axis and an angle (radians).

        Returns:
            Build a quaternion from an axis and an angle (radians).
        """
        ...

    @classmethod
    def from_axis_angle(cls, *args: object, **kwargs: object) -> Quaternion:
        """Build a quaternion from an axis and an angle (radians).

        Returns:
            Build a quaternion from an axis and an angle (radians).
        """
        options = args[0] if args and isinstance(args[0], QuaternionFromAxisAngleOptions) else QuaternionFromAxisAngleOptions(*args, **kwargs)
        return QuaternionAPI(cls._configuration()).from_axis_angle(QuaternionFromAxisAngleRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def from_euler(cls, x: float, y: float, z: float) -> Quaternion:
        """Build a quaternion from intrinsic XYZ Euler angles (radians).

        Args:
            x: The X rotation in radians.
            y: The Y rotation in radians.
            z: The Z rotation in radians.

        Returns:
            Build a quaternion from intrinsic XYZ Euler angles (radians).
        """
        ...

    @overload
    @classmethod
    def from_euler(cls, options: QuaternionFromEulerOptions) -> Quaternion:
        """Build a quaternion from intrinsic XYZ Euler angles (radians).

        Args:
            options: Build a quaternion from intrinsic XYZ Euler angles (radians).

        Returns:
            Build a quaternion from intrinsic XYZ Euler angles (radians).
        """
        ...

    @classmethod
    def from_euler(cls, *args: object, **kwargs: object) -> Quaternion:
        """Build a quaternion from intrinsic XYZ Euler angles (radians).

        Returns:
            Build a quaternion from intrinsic XYZ Euler angles (radians).
        """
        options = args[0] if args and isinstance(args[0], QuaternionFromEulerOptions) else QuaternionFromEulerOptions(*args, **kwargs)
        return QuaternionAPI(cls._configuration()).from_euler(QuaternionFromEulerRequest(**to_kwargs(options))).value

    @classmethod
    def identity(cls) -> Quaternion:
        """Return the identity quaternion.

        Returns:
            Return the identity quaternion.
        """
        return QuaternionAPI(cls._configuration()).identity({}).value

    @overload
    @classmethod
    def length(cls, quaternion: Quaternion) -> float:
        """Return the length of a quaternion.

        Args:
            quaternion: The input quaternion.

        Returns:
            Return the length of a quaternion.
        """
        ...

    @overload
    @classmethod
    def length(cls, options: QuaternionLengthOptions) -> float:
        """Return the length of a quaternion.

        Args:
            options: Return the length of a quaternion.

        Returns:
            Return the length of a quaternion.
        """
        ...

    @classmethod
    def length(cls, *args: object, **kwargs: object) -> float:
        """Return the length of a quaternion.

        Returns:
            Return the length of a quaternion.
        """
        options = args[0] if args and isinstance(args[0], QuaternionLengthOptions) else QuaternionLengthOptions(*args, **kwargs)
        return QuaternionAPI(cls._configuration()).length(QuaternionLengthRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def multiply(cls, a: Quaternion, b: Quaternion) -> Quaternion:
        """Multiply two quaternions.

        Args:
            a: The left quaternion.
            b: The right quaternion.

        Returns:
            Multiply two quaternions.
        """
        ...

    @overload
    @classmethod
    def multiply(cls, options: QuaternionMultiplyOptions) -> Quaternion:
        """Multiply two quaternions.

        Args:
            options: Multiply two quaternions.

        Returns:
            Multiply two quaternions.
        """
        ...

    @classmethod
    def multiply(cls, *args: object, **kwargs: object) -> Quaternion:
        """Multiply two quaternions.

        Returns:
            Multiply two quaternions.
        """
        options = args[0] if args and isinstance(args[0], QuaternionMultiplyOptions) else QuaternionMultiplyOptions(*args, **kwargs)
        return QuaternionAPI(cls._configuration()).multiply(QuaternionMultiplyRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def normalize(cls, quaternion: Quaternion) -> Quaternion:
        """Normalize a quaternion to unit length.

        Args:
            quaternion: The quaternion to normalize.

        Returns:
            Normalize a quaternion to unit length.
        """
        ...

    @overload
    @classmethod
    def normalize(cls, options: QuaternionNormalizeOptions) -> Quaternion:
        """Normalize a quaternion to unit length.

        Args:
            options: Normalize a quaternion to unit length.

        Returns:
            Normalize a quaternion to unit length.
        """
        ...

    @classmethod
    def normalize(cls, *args: object, **kwargs: object) -> Quaternion:
        """Normalize a quaternion to unit length.

        Returns:
            Normalize a quaternion to unit length.
        """
        options = args[0] if args and isinstance(args[0], QuaternionNormalizeOptions) else QuaternionNormalizeOptions(*args, **kwargs)
        return QuaternionAPI(cls._configuration()).normalize(QuaternionNormalizeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def rotate_vector(cls, quaternion: Quaternion, vector: Vector3) -> Vector3:
        """Rotate a 3D vector by a quaternion.

        Args:
            quaternion: The rotation quaternion.
            vector: The vector to rotate.

        Returns:
            Rotate a 3D vector by a quaternion.
        """
        ...

    @overload
    @classmethod
    def rotate_vector(cls, options: QuaternionRotateVectorOptions) -> Vector3:
        """Rotate a 3D vector by a quaternion.

        Args:
            options: Rotate a 3D vector by a quaternion.

        Returns:
            Rotate a 3D vector by a quaternion.
        """
        ...

    @classmethod
    def rotate_vector(cls, *args: object, **kwargs: object) -> Vector3:
        """Rotate a 3D vector by a quaternion.

        Returns:
            Rotate a 3D vector by a quaternion.
        """
        options = args[0] if args and isinstance(args[0], QuaternionRotateVectorOptions) else QuaternionRotateVectorOptions(*args, **kwargs)
        return QuaternionAPI(cls._configuration()).rotate_vector(QuaternionRotateVectorRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def slerp(cls, a: Quaternion, b: Quaternion, t: float) -> Quaternion:
        """Spherically interpolate between two quaternions.

        Args:
            a: The quaternion at `t = 0`.
            b: The quaternion at `t = 1`.
            t: The interpolation factor.

        Returns:
            Spherically interpolate between two quaternions.
        """
        ...

    @overload
    @classmethod
    def slerp(cls, options: QuaternionSlerpOptions) -> Quaternion:
        """Spherically interpolate between two quaternions.

        Args:
            options: Spherically interpolate between two quaternions.

        Returns:
            Spherically interpolate between two quaternions.
        """
        ...

    @classmethod
    def slerp(cls, *args: object, **kwargs: object) -> Quaternion:
        """Spherically interpolate between two quaternions.

        Returns:
            Spherically interpolate between two quaternions.
        """
        options = args[0] if args and isinstance(args[0], QuaternionSlerpOptions) else QuaternionSlerpOptions(*args, **kwargs)
        return QuaternionAPI(cls._configuration()).slerp(QuaternionSlerpRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def to_matrix(cls, quaternion: Quaternion) -> Matrix4:
        """Convert a quaternion to a rotation matrix.

        Args:
            quaternion: The quaternion to convert.

        Returns:
            Convert a quaternion to a rotation matrix.
        """
        ...

    @overload
    @classmethod
    def to_matrix(cls, options: QuaternionToMatrixOptions) -> Matrix4:
        """Convert a quaternion to a rotation matrix.

        Args:
            options: Convert a quaternion to a rotation matrix.

        Returns:
            Convert a quaternion to a rotation matrix.
        """
        ...

    @classmethod
    def to_matrix(cls, *args: object, **kwargs: object) -> Matrix4:
        """Convert a quaternion to a rotation matrix.

        Returns:
            Convert a quaternion to a rotation matrix.
        """
        options = args[0] if args and isinstance(args[0], QuaternionToMatrixOptions) else QuaternionToMatrixOptions(*args, **kwargs)
        return QuaternionAPI(cls._configuration()).to_matrix(QuaternionToMatrixRequest(**to_kwargs(options))).value
