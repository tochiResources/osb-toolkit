from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.core.matrix4_api import Matrix4API
from osbtk.models.core.matrix4 import Matrix4
from osbtk.models.api.core.matrix4_determinant_request import Matrix4DeterminantRequest
from osbtk.models.api.core.matrix4_from_euler_request import Matrix4FromEulerRequest
from osbtk.models.api.core.matrix4_from_quaternion_request import Matrix4FromQuaternionRequest
from osbtk.models.api.core.matrix4_look_at_request import Matrix4LookAtRequest
from osbtk.models.api.core.matrix4_multiply_request import Matrix4MultiplyRequest
from osbtk.models.api.core.matrix4_orthographic_request import Matrix4OrthographicRequest
from osbtk.models.api.core.matrix4_perspective_request import Matrix4PerspectiveRequest
from osbtk.models.api.core.matrix4_rotation_x_request import Matrix4RotationXRequest
from osbtk.models.api.core.matrix4_rotation_y_request import Matrix4RotationYRequest
from osbtk.models.api.core.matrix4_rotation_z_request import Matrix4RotationZRequest
from osbtk.models.api.core.matrix4_scale_request import Matrix4ScaleRequest
from osbtk.models.api.core.matrix4_transform_point_request import Matrix4TransformPointRequest
from osbtk.models.api.core.matrix4_transform_vector_request import Matrix4TransformVectorRequest
from osbtk.models.api.core.matrix4_translation_request import Matrix4TranslationRequest
from osbtk.models.api.core.matrix4_transpose_request import Matrix4TransposeRequest
from osbtk.models.core.quaternion import Quaternion
from osbtk.models.core.vector3 import Vector3
from osbtk.models.core.vector4 import Vector4
from osbtk.client.options import Matrix4DeterminantOptions, Matrix4FromEulerOptions, Matrix4FromQuaternionOptions, Matrix4LookAtOptions, Matrix4MultiplyOptions, Matrix4OrthographicOptions, Matrix4PerspectiveOptions, Matrix4RotationXOptions, Matrix4RotationYOptions, Matrix4RotationZOptions, Matrix4ScaleOptions, Matrix4TransformPointOptions, Matrix4TransformVectorOptions, Matrix4TranslationOptions, Matrix4TransposeOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Matrix4(ABC):
    """The stateless osb_client `Matrix4` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Matrix4` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Matrix4API:
        """Returns the generated `Matrix4` API bound to the stateless native bridge."""
        return Matrix4API(cls._configuration())

    @overload
    @classmethod
    def determinant(cls, value: Matrix4) -> float:
        """Compute the determinant of a 4x4 matrix.

        Args:
            value: The input matrix.

        Returns:
            Compute the determinant of a 4x4 matrix.
        """
        ...

    @overload
    @classmethod
    def determinant(cls, options: Matrix4DeterminantOptions) -> float:
        """Compute the determinant of a 4x4 matrix.

        Args:
            options: Compute the determinant of a 4x4 matrix.

        Returns:
            Compute the determinant of a 4x4 matrix.
        """
        ...

    @classmethod
    def determinant(cls, *args: object, **kwargs: object) -> float:
        """Compute the determinant of a 4x4 matrix.

        Returns:
            Compute the determinant of a 4x4 matrix.
        """
        options = args[0] if args and isinstance(args[0], Matrix4DeterminantOptions) else Matrix4DeterminantOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).determinant(Matrix4DeterminantRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def from_euler(cls, x: float, y: float, z: float) -> Matrix4:
        """Build a rotation matrix from intrinsic XYZ Euler angles (radians).

        Args:
            x: The X rotation in radians.
            y: The Y rotation in radians.
            z: The Z rotation in radians.

        Returns:
            Build a rotation matrix from intrinsic XYZ Euler angles (radians).
        """
        ...

    @overload
    @classmethod
    def from_euler(cls, options: Matrix4FromEulerOptions) -> Matrix4:
        """Build a rotation matrix from intrinsic XYZ Euler angles (radians).

        Args:
            options: Build a rotation matrix from intrinsic XYZ Euler angles (radians).

        Returns:
            Build a rotation matrix from intrinsic XYZ Euler angles (radians).
        """
        ...

    @classmethod
    def from_euler(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a rotation matrix from intrinsic XYZ Euler angles (radians).

        Returns:
            Build a rotation matrix from intrinsic XYZ Euler angles (radians).
        """
        options = args[0] if args and isinstance(args[0], Matrix4FromEulerOptions) else Matrix4FromEulerOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).from_euler(Matrix4FromEulerRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def from_quaternion(cls, quaternion: Quaternion) -> Matrix4:
        """Convert a quaternion to a rotation matrix.

        Args:
            quaternion: The quaternion to convert.

        Returns:
            Convert a quaternion to a rotation matrix.
        """
        ...

    @overload
    @classmethod
    def from_quaternion(cls, options: Matrix4FromQuaternionOptions) -> Matrix4:
        """Convert a quaternion to a rotation matrix.

        Args:
            options: Convert a quaternion to a rotation matrix.

        Returns:
            Convert a quaternion to a rotation matrix.
        """
        ...

    @classmethod
    def from_quaternion(cls, *args: object, **kwargs: object) -> Matrix4:
        """Convert a quaternion to a rotation matrix.

        Returns:
            Convert a quaternion to a rotation matrix.
        """
        options = args[0] if args and isinstance(args[0], Matrix4FromQuaternionOptions) else Matrix4FromQuaternionOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).from_quaternion(Matrix4FromQuaternionRequest(**to_kwargs(options))).value

    @classmethod
    def identity(cls) -> Matrix4:
        """Return the 4x4 identity matrix.

        Returns:
            Return the 4x4 identity matrix.
        """
        return Matrix4API(cls._configuration()).identity({}).value

    @overload
    @classmethod
    def look_at(cls, eye: Vector3, target: Vector3, up: Vector3) -> Matrix4:
        """Build a right-handed look-at view matrix.

        Args:
            eye: The eye position.
            target: The look-at target.
            up: The up vector.

        Returns:
            Build a right-handed look-at view matrix.
        """
        ...

    @overload
    @classmethod
    def look_at(cls, options: Matrix4LookAtOptions) -> Matrix4:
        """Build a right-handed look-at view matrix.

        Args:
            options: Build a right-handed look-at view matrix.

        Returns:
            Build a right-handed look-at view matrix.
        """
        ...

    @classmethod
    def look_at(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a right-handed look-at view matrix.

        Returns:
            Build a right-handed look-at view matrix.
        """
        options = args[0] if args and isinstance(args[0], Matrix4LookAtOptions) else Matrix4LookAtOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).look_at(Matrix4LookAtRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def multiply(cls, a: Matrix4, b: Matrix4) -> Matrix4:
        """Multiply two 4x4 matrices.

        Args:
            a: The left matrix.
            b: The right matrix.

        Returns:
            Multiply two 4x4 matrices.
        """
        ...

    @overload
    @classmethod
    def multiply(cls, options: Matrix4MultiplyOptions) -> Matrix4:
        """Multiply two 4x4 matrices.

        Args:
            options: Multiply two 4x4 matrices.

        Returns:
            Multiply two 4x4 matrices.
        """
        ...

    @classmethod
    def multiply(cls, *args: object, **kwargs: object) -> Matrix4:
        """Multiply two 4x4 matrices.

        Returns:
            Multiply two 4x4 matrices.
        """
        options = args[0] if args and isinstance(args[0], Matrix4MultiplyOptions) else Matrix4MultiplyOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).multiply(Matrix4MultiplyRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def orthographic(cls, left: float, right: float, bottom: float, top: float, near: float, far: float) -> Matrix4:
        """Build a right-handed orthographic projection matrix.

        Args:
            left: The left clip plane.
            right: The right clip plane.
            bottom: The bottom clip plane.
            top: The top clip plane.
            near: The near clip distance.
            far: The far clip distance.

        Returns:
            Build a right-handed orthographic projection matrix.
        """
        ...

    @overload
    @classmethod
    def orthographic(cls, options: Matrix4OrthographicOptions) -> Matrix4:
        """Build a right-handed orthographic projection matrix.

        Args:
            options: Build a right-handed orthographic projection matrix.

        Returns:
            Build a right-handed orthographic projection matrix.
        """
        ...

    @classmethod
    def orthographic(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a right-handed orthographic projection matrix.

        Returns:
            Build a right-handed orthographic projection matrix.
        """
        options = args[0] if args and isinstance(args[0], Matrix4OrthographicOptions) else Matrix4OrthographicOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).orthographic(Matrix4OrthographicRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def perspective(cls, fovY: float, aspect: float, near: float, far: float) -> Matrix4:
        """Build a right-handed perspective projection matrix.

        Args:
            fovY: The vertical field of view in radians.
            aspect: The aspect ratio (width / height).
            near: The near clip distance.
            far: The far clip distance.

        Returns:
            Build a right-handed perspective projection matrix.
        """
        ...

    @overload
    @classmethod
    def perspective(cls, options: Matrix4PerspectiveOptions) -> Matrix4:
        """Build a right-handed perspective projection matrix.

        Args:
            options: Build a right-handed perspective projection matrix.

        Returns:
            Build a right-handed perspective projection matrix.
        """
        ...

    @classmethod
    def perspective(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a right-handed perspective projection matrix.

        Returns:
            Build a right-handed perspective projection matrix.
        """
        options = args[0] if args and isinstance(args[0], Matrix4PerspectiveOptions) else Matrix4PerspectiveOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).perspective(Matrix4PerspectiveRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def rotation_x(cls, angle: float) -> Matrix4:
        """Build a rotation matrix around the X axis (radians).

        Args:
            angle: The rotation angle in radians.

        Returns:
            Build a rotation matrix around the X axis (radians).
        """
        ...

    @overload
    @classmethod
    def rotation_x(cls, options: Matrix4RotationXOptions) -> Matrix4:
        """Build a rotation matrix around the X axis (radians).

        Args:
            options: Build a rotation matrix around the X axis (radians).

        Returns:
            Build a rotation matrix around the X axis (radians).
        """
        ...

    @classmethod
    def rotation_x(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a rotation matrix around the X axis (radians).

        Returns:
            Build a rotation matrix around the X axis (radians).
        """
        options = args[0] if args and isinstance(args[0], Matrix4RotationXOptions) else Matrix4RotationXOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).rotation_x(Matrix4RotationXRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def rotation_y(cls, angle: float) -> Matrix4:
        """Build a rotation matrix around the Y axis (radians).

        Args:
            angle: The rotation angle in radians.

        Returns:
            Build a rotation matrix around the Y axis (radians).
        """
        ...

    @overload
    @classmethod
    def rotation_y(cls, options: Matrix4RotationYOptions) -> Matrix4:
        """Build a rotation matrix around the Y axis (radians).

        Args:
            options: Build a rotation matrix around the Y axis (radians).

        Returns:
            Build a rotation matrix around the Y axis (radians).
        """
        ...

    @classmethod
    def rotation_y(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a rotation matrix around the Y axis (radians).

        Returns:
            Build a rotation matrix around the Y axis (radians).
        """
        options = args[0] if args and isinstance(args[0], Matrix4RotationYOptions) else Matrix4RotationYOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).rotation_y(Matrix4RotationYRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def rotation_z(cls, angle: float) -> Matrix4:
        """Build a rotation matrix around the Z axis (radians).

        Args:
            angle: The rotation angle in radians.

        Returns:
            Build a rotation matrix around the Z axis (radians).
        """
        ...

    @overload
    @classmethod
    def rotation_z(cls, options: Matrix4RotationZOptions) -> Matrix4:
        """Build a rotation matrix around the Z axis (radians).

        Args:
            options: Build a rotation matrix around the Z axis (radians).

        Returns:
            Build a rotation matrix around the Z axis (radians).
        """
        ...

    @classmethod
    def rotation_z(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a rotation matrix around the Z axis (radians).

        Returns:
            Build a rotation matrix around the Z axis (radians).
        """
        options = args[0] if args and isinstance(args[0], Matrix4RotationZOptions) else Matrix4RotationZOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).rotation_z(Matrix4RotationZRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def scale(cls, scale: Vector3) -> Matrix4:
        """Build a scale matrix.

        Args:
            scale: The per-axis scale.

        Returns:
            Build a scale matrix.
        """
        ...

    @overload
    @classmethod
    def scale(cls, options: Matrix4ScaleOptions) -> Matrix4:
        """Build a scale matrix.

        Args:
            options: Build a scale matrix.

        Returns:
            Build a scale matrix.
        """
        ...

    @classmethod
    def scale(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a scale matrix.

        Returns:
            Build a scale matrix.
        """
        options = args[0] if args and isinstance(args[0], Matrix4ScaleOptions) else Matrix4ScaleOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).scale(Matrix4ScaleRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def transform_point(cls, matrix: Matrix4, point: Vector3) -> Vector3:
        """Project a 3D point through a 4x4 matrix.

        Args:
            matrix: The transform matrix.
            point: The point to transform.

        Returns:
            Project a 3D point through a 4x4 matrix.
        """
        ...

    @overload
    @classmethod
    def transform_point(cls, options: Matrix4TransformPointOptions) -> Vector3:
        """Project a 3D point through a 4x4 matrix.

        Args:
            options: Project a 3D point through a 4x4 matrix.

        Returns:
            Project a 3D point through a 4x4 matrix.
        """
        ...

    @classmethod
    def transform_point(cls, *args: object, **kwargs: object) -> Vector3:
        """Project a 3D point through a 4x4 matrix.

        Returns:
            Project a 3D point through a 4x4 matrix.
        """
        options = args[0] if args and isinstance(args[0], Matrix4TransformPointOptions) else Matrix4TransformPointOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).transform_point(Matrix4TransformPointRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def transform_vector(cls, matrix: Matrix4, vector: Vector4) -> Vector4:
        """Transform a 4D vector by a 4x4 matrix.

        Args:
            matrix: The transform matrix.
            vector: The vector to transform.

        Returns:
            Transform a 4D vector by a 4x4 matrix.
        """
        ...

    @overload
    @classmethod
    def transform_vector(cls, options: Matrix4TransformVectorOptions) -> Vector4:
        """Transform a 4D vector by a 4x4 matrix.

        Args:
            options: Transform a 4D vector by a 4x4 matrix.

        Returns:
            Transform a 4D vector by a 4x4 matrix.
        """
        ...

    @classmethod
    def transform_vector(cls, *args: object, **kwargs: object) -> Vector4:
        """Transform a 4D vector by a 4x4 matrix.

        Returns:
            Transform a 4D vector by a 4x4 matrix.
        """
        options = args[0] if args and isinstance(args[0], Matrix4TransformVectorOptions) else Matrix4TransformVectorOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).transform_vector(Matrix4TransformVectorRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def translation(cls, translation: Vector3) -> Matrix4:
        """Build a translation matrix.

        Args:
            translation: The translation vector.

        Returns:
            Build a translation matrix.
        """
        ...

    @overload
    @classmethod
    def translation(cls, options: Matrix4TranslationOptions) -> Matrix4:
        """Build a translation matrix.

        Args:
            options: Build a translation matrix.

        Returns:
            Build a translation matrix.
        """
        ...

    @classmethod
    def translation(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a translation matrix.

        Returns:
            Build a translation matrix.
        """
        options = args[0] if args and isinstance(args[0], Matrix4TranslationOptions) else Matrix4TranslationOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).translation(Matrix4TranslationRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def transpose(cls, value: Matrix4) -> Matrix4:
        """Transpose a 4x4 matrix.

        Args:
            value: The matrix to transpose.

        Returns:
            Transpose a 4x4 matrix.
        """
        ...

    @overload
    @classmethod
    def transpose(cls, options: Matrix4TransposeOptions) -> Matrix4:
        """Transpose a 4x4 matrix.

        Args:
            options: Transpose a 4x4 matrix.

        Returns:
            Transpose a 4x4 matrix.
        """
        ...

    @classmethod
    def transpose(cls, *args: object, **kwargs: object) -> Matrix4:
        """Transpose a 4x4 matrix.

        Returns:
            Transpose a 4x4 matrix.
        """
        options = args[0] if args and isinstance(args[0], Matrix4TransposeOptions) else Matrix4TransposeOptions(*args, **kwargs)
        return Matrix4API(cls._configuration()).transpose(Matrix4TransposeRequest(**to_kwargs(options))).value
