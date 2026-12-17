from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.core.math_api import MathAPI
from osbtk.models.core.box2 import Box2
from osbtk.models.color.color4 import Color4
from osbtk.models.color.color_name import ColorName
from osbtk.models.api.core.math_abs_request import MathAbsRequest
from osbtk.models.api.core.math_acos_request import MathAcosRequest
from osbtk.models.api.core.math_asin_request import MathAsinRequest
from osbtk.models.api.core.math_atan2_request import MathAtan2Request
from osbtk.models.api.core.math_atan_request import MathAtanRequest
from osbtk.models.api.core.math_box_center_request import MathBoxCenterRequest
from osbtk.models.api.core.math_box_contains_request import MathBoxContainsRequest
from osbtk.models.api.core.math_box_from_center_size_request import MathBoxFromCenterSizeRequest
from osbtk.models.api.core.math_box_size_request import MathBoxSizeRequest
from osbtk.models.api.core.math_ceil_request import MathCeilRequest
from osbtk.models.api.core.math_clamp01_request import MathClamp01Request
from osbtk.models.api.core.math_clamp_request import MathClampRequest
from osbtk.models.api.core.math_color_from_hsb_request import MathColorFromHsbRequest
from osbtk.models.api.core.math_color_from_hsl_request import MathColorFromHslRequest
from osbtk.models.api.core.math_color_lerp_request import MathColorLerpRequest
from osbtk.models.api.core.math_color_multiply_rgb_request import MathColorMultiplyRgbRequest
from osbtk.models.api.core.math_color_named_request import MathColorNamedRequest
from osbtk.models.api.core.math_color_to_hsl_request import MathColorToHslRequest
from osbtk.models.api.core.math_color_to_rgba8_request import MathColorToRgba8Request
from osbtk.models.api.core.math_cos_request import MathCosRequest
from osbtk.models.api.core.math_degrees_request import MathDegreesRequest
from osbtk.models.api.core.math_exp_request import MathExpRequest
from osbtk.models.api.core.math_floor_request import MathFloorRequest
from osbtk.models.api.core.math_hypot_request import MathHypotRequest
from osbtk.models.api.core.math_lerp_request import MathLerpRequest
from osbtk.models.api.core.math_log10_request import MathLog10Request
from osbtk.models.api.core.math_log2_request import MathLog2Request
from osbtk.models.api.core.math_log_request import MathLogRequest
from osbtk.models.api.core.math_map_range_request import MathMapRangeRequest
from osbtk.models.api.core.math_matrix_determinant_request import MathMatrixDeterminantRequest
from osbtk.models.api.core.math_matrix_from_euler_request import MathMatrixFromEulerRequest
from osbtk.models.api.core.math_matrix_from_quaternion_request import MathMatrixFromQuaternionRequest
from osbtk.models.api.core.math_matrix_look_at_request import MathMatrixLookAtRequest
from osbtk.models.api.core.math_matrix_multiply_request import MathMatrixMultiplyRequest
from osbtk.models.api.core.math_matrix_orthographic_request import MathMatrixOrthographicRequest
from osbtk.models.api.core.math_matrix_perspective_request import MathMatrixPerspectiveRequest
from osbtk.models.api.core.math_matrix_rotation_x_request import MathMatrixRotationXRequest
from osbtk.models.api.core.math_matrix_rotation_y_request import MathMatrixRotationYRequest
from osbtk.models.api.core.math_matrix_rotation_z_request import MathMatrixRotationZRequest
from osbtk.models.api.core.math_matrix_scale_request import MathMatrixScaleRequest
from osbtk.models.api.core.math_matrix_transform_point_request import MathMatrixTransformPointRequest
from osbtk.models.api.core.math_matrix_transform_vector_request import MathMatrixTransformVectorRequest
from osbtk.models.api.core.math_matrix_translation_request import MathMatrixTranslationRequest
from osbtk.models.api.core.math_matrix_transpose_request import MathMatrixTransposeRequest
from osbtk.models.api.core.math_max_request import MathMaxRequest
from osbtk.models.api.core.math_min_request import MathMinRequest
from osbtk.models.api.core.math_pow_request import MathPowRequest
from osbtk.models.api.core.math_quaternion_conjugate_request import MathQuaternionConjugateRequest
from osbtk.models.api.core.math_quaternion_dot_request import MathQuaternionDotRequest
from osbtk.models.api.core.math_quaternion_from_axis_angle_request import MathQuaternionFromAxisAngleRequest
from osbtk.models.api.core.math_quaternion_from_euler_request import MathQuaternionFromEulerRequest
from osbtk.models.api.core.math_quaternion_length_request import MathQuaternionLengthRequest
from osbtk.models.api.core.math_quaternion_multiply_request import MathQuaternionMultiplyRequest
from osbtk.models.api.core.math_quaternion_normalize_request import MathQuaternionNormalizeRequest
from osbtk.models.api.core.math_quaternion_rotate_vector_request import MathQuaternionRotateVectorRequest
from osbtk.models.api.core.math_quaternion_slerp_request import MathQuaternionSlerpRequest
from osbtk.models.api.core.math_quaternion_to_matrix_request import MathQuaternionToMatrixRequest
from osbtk.models.api.core.math_radians_request import MathRadiansRequest
from osbtk.models.api.core.math_round_request import MathRoundRequest
from osbtk.models.api.core.math_round_to_request import MathRoundToRequest
from osbtk.models.api.core.math_sign_request import MathSignRequest
from osbtk.models.api.core.math_sin_request import MathSinRequest
from osbtk.models.api.core.math_smoothstep_request import MathSmoothstepRequest
from osbtk.models.api.core.math_sqrt_request import MathSqrtRequest
from osbtk.models.api.core.math_tan_request import MathTanRequest
from osbtk.models.api.core.math_trunc_request import MathTruncRequest
from osbtk.models.api.core.math_vec2_add_request import MathVec2AddRequest
from osbtk.models.api.core.math_vec2_distance_request import MathVec2DistanceRequest
from osbtk.models.api.core.math_vec2_dot_request import MathVec2DotRequest
from osbtk.models.api.core.math_vec2_length_request import MathVec2LengthRequest
from osbtk.models.api.core.math_vec2_length_squared_request import MathVec2LengthSquaredRequest
from osbtk.models.api.core.math_vec2_lerp_request import MathVec2LerpRequest
from osbtk.models.api.core.math_vec2_max_request import MathVec2MaxRequest
from osbtk.models.api.core.math_vec2_min_request import MathVec2MinRequest
from osbtk.models.api.core.math_vec2_multiply_request import MathVec2MultiplyRequest
from osbtk.models.api.core.math_vec2_negate_request import MathVec2NegateRequest
from osbtk.models.api.core.math_vec2_normalize_request import MathVec2NormalizeRequest
from osbtk.models.api.core.math_vec2_perpendicular_request import MathVec2PerpendicularRequest
from osbtk.models.api.core.math_vec2_reflect_request import MathVec2ReflectRequest
from osbtk.models.api.core.math_vec2_scale_request import MathVec2ScaleRequest
from osbtk.models.api.core.math_vec2_subtract_request import MathVec2SubtractRequest
from osbtk.models.api.core.math_vec3_add_request import MathVec3AddRequest
from osbtk.models.api.core.math_vec3_cross_request import MathVec3CrossRequest
from osbtk.models.api.core.math_vec3_dot_request import MathVec3DotRequest
from osbtk.models.api.core.math_vec3_length_request import MathVec3LengthRequest
from osbtk.models.api.core.math_vec3_lerp_request import MathVec3LerpRequest
from osbtk.models.api.core.math_vec3_multiply_request import MathVec3MultiplyRequest
from osbtk.models.api.core.math_vec3_negate_request import MathVec3NegateRequest
from osbtk.models.api.core.math_vec3_normalize_request import MathVec3NormalizeRequest
from osbtk.models.api.core.math_vec3_scale_request import MathVec3ScaleRequest
from osbtk.models.api.core.math_vec3_subtract_request import MathVec3SubtractRequest
from osbtk.models.api.core.math_vec3_xy_request import MathVec3XyRequest
from osbtk.models.api.core.math_vec4_add_request import MathVec4AddRequest
from osbtk.models.api.core.math_vec4_dot_request import MathVec4DotRequest
from osbtk.models.api.core.math_vec4_length_request import MathVec4LengthRequest
from osbtk.models.api.core.math_vec4_normalize_request import MathVec4NormalizeRequest
from osbtk.models.api.core.math_vec4_scale_request import MathVec4ScaleRequest
from osbtk.models.api.core.math_vec4_subtract_request import MathVec4SubtractRequest
from osbtk.models.core.matrix4 import Matrix4
from osbtk.models.core.quaternion import Quaternion
from osbtk.models.color.rgba_color import RgbaColor
from osbtk.models.core.vector2 import Vector2
from osbtk.models.core.vector3 import Vector3
from osbtk.models.core.vector4 import Vector4
from osbtk.client.options import MathAbsOptions, MathAcosOptions, MathAsinOptions, MathAtan2Options, MathAtanOptions, MathBoxCenterOptions, MathBoxContainsOptions, MathBoxFromCenterSizeOptions, MathBoxSizeOptions, MathCeilOptions, MathClamp01Options, MathClampOptions, MathColorFromHsbOptions, MathColorFromHslOptions, MathColorLerpOptions, MathColorMultiplyRgbOptions, MathColorNamedOptions, MathColorToHslOptions, MathColorToRgba8Options, MathCosOptions, MathDegreesOptions, MathExpOptions, MathFloorOptions, MathHypotOptions, MathLerpOptions, MathLog10Options, MathLog2Options, MathLogOptions, MathMapRangeOptions, MathMatrixDeterminantOptions, MathMatrixFromEulerOptions, MathMatrixFromQuaternionOptions, MathMatrixLookAtOptions, MathMatrixMultiplyOptions, MathMatrixOrthographicOptions, MathMatrixPerspectiveOptions, MathMatrixRotationXOptions, MathMatrixRotationYOptions, MathMatrixRotationZOptions, MathMatrixScaleOptions, MathMatrixTransformPointOptions, MathMatrixTransformVectorOptions, MathMatrixTranslationOptions, MathMatrixTransposeOptions, MathMaxOptions, MathMinOptions, MathPowOptions, MathQuaternionConjugateOptions, MathQuaternionDotOptions, MathQuaternionFromAxisAngleOptions, MathQuaternionFromEulerOptions, MathQuaternionLengthOptions, MathQuaternionMultiplyOptions, MathQuaternionNormalizeOptions, MathQuaternionRotateVectorOptions, MathQuaternionSlerpOptions, MathQuaternionToMatrixOptions, MathRadiansOptions, MathRoundOptions, MathRoundToOptions, MathSignOptions, MathSinOptions, MathSmoothstepOptions, MathSqrtOptions, MathTanOptions, MathTruncOptions, MathVec2AddOptions, MathVec2DistanceOptions, MathVec2DotOptions, MathVec2LengthOptions, MathVec2LengthSquaredOptions, MathVec2LerpOptions, MathVec2MaxOptions, MathVec2MinOptions, MathVec2MultiplyOptions, MathVec2NegateOptions, MathVec2NormalizeOptions, MathVec2PerpendicularOptions, MathVec2ReflectOptions, MathVec2ScaleOptions, MathVec2SubtractOptions, MathVec3AddOptions, MathVec3CrossOptions, MathVec3DotOptions, MathVec3LengthOptions, MathVec3LerpOptions, MathVec3MultiplyOptions, MathVec3NegateOptions, MathVec3NormalizeOptions, MathVec3ScaleOptions, MathVec3SubtractOptions, MathVec3XyOptions, MathVec4AddOptions, MathVec4DotOptions, MathVec4LengthOptions, MathVec4NormalizeOptions, MathVec4ScaleOptions, MathVec4SubtractOptions, to_kwargs
from typing import Any, ClassVar, Dict, List, Optional, Union
from typing import overload


class Math(ABC):
    """The stateless osb_client `Math` base client."""

    # The multiplier converting degrees to radians (PI / 180).
    DEGREES_TO_RADIANS: ClassVar[float] = 0.017453292519943295

    # Euler's number, the base of the natural logarithm.
    E: ClassVar[float] = 2.718281828459045

    # The ratio of a circle's circumference to its diameter.
    PI: ClassVar[float] = 3.141592653589793

    # A right angle in radians (PI / 2).
    PI_OVER_2: ClassVar[float] = 1.5707963267948966

    # The multiplier converting radians to degrees (180 / PI).
    RADIANS_TO_DEGREES: ClassVar[float] = 57.29577951308232

    # A full turn in radians (2 * PI).
    TWO_PI: ClassVar[float] = 6.283185307179586

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Math` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> MathAPI:
        """Returns the generated `Math` API bound to the stateless native bridge."""
        return MathAPI(cls._configuration())

    @overload
    @classmethod
    def abs(cls, value: float) -> float:
        """Return the absolute value.

        Args:
            value: The scalar operand.

        Returns:
            Return the absolute value.
        """
        ...

    @overload
    @classmethod
    def abs(cls, options: MathAbsOptions) -> float:
        """Return the absolute value.

        Args:
            options: Return the absolute value.

        Returns:
            Return the absolute value.
        """
        ...

    @classmethod
    def abs(cls, *args: object, **kwargs: object) -> float:
        """Return the absolute value.

        Returns:
            Return the absolute value.
        """
        options = args[0] if args and isinstance(args[0], MathAbsOptions) else MathAbsOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).abs(MathAbsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def acos(cls, value: float) -> float:
        """Return the arccosine in radians.

        Args:
            value: The scalar operand.

        Returns:
            Return the arccosine in radians.
        """
        ...

    @overload
    @classmethod
    def acos(cls, options: MathAcosOptions) -> float:
        """Return the arccosine in radians.

        Args:
            options: Return the arccosine in radians.

        Returns:
            Return the arccosine in radians.
        """
        ...

    @classmethod
    def acos(cls, *args: object, **kwargs: object) -> float:
        """Return the arccosine in radians.

        Returns:
            Return the arccosine in radians.
        """
        options = args[0] if args and isinstance(args[0], MathAcosOptions) else MathAcosOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).acos(MathAcosRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def asin(cls, value: float) -> float:
        """Return the arcsine in radians.

        Args:
            value: The scalar operand.

        Returns:
            Return the arcsine in radians.
        """
        ...

    @overload
    @classmethod
    def asin(cls, options: MathAsinOptions) -> float:
        """Return the arcsine in radians.

        Args:
            options: Return the arcsine in radians.

        Returns:
            Return the arcsine in radians.
        """
        ...

    @classmethod
    def asin(cls, *args: object, **kwargs: object) -> float:
        """Return the arcsine in radians.

        Returns:
            Return the arcsine in radians.
        """
        options = args[0] if args and isinstance(args[0], MathAsinOptions) else MathAsinOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).asin(MathAsinRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def atan(cls, value: float) -> float:
        """Return the arctangent in radians.

        Args:
            value: The scalar operand.

        Returns:
            Return the arctangent in radians.
        """
        ...

    @overload
    @classmethod
    def atan(cls, options: MathAtanOptions) -> float:
        """Return the arctangent in radians.

        Args:
            options: Return the arctangent in radians.

        Returns:
            Return the arctangent in radians.
        """
        ...

    @classmethod
    def atan(cls, *args: object, **kwargs: object) -> float:
        """Return the arctangent in radians.

        Returns:
            Return the arctangent in radians.
        """
        options = args[0] if args and isinstance(args[0], MathAtanOptions) else MathAtanOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).atan(MathAtanRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def atan2(cls, y: float, x: float) -> float:
        """Return the four-quadrant arctangent of `y / x`.

        Args:
            y: The numerator (Y coordinate).
            x: The denominator (X coordinate).

        Returns:
            Return the four-quadrant arctangent of `y / x`.
        """
        ...

    @overload
    @classmethod
    def atan2(cls, options: MathAtan2Options) -> float:
        """Return the four-quadrant arctangent of `y / x`.

        Args:
            options: Return the four-quadrant arctangent of `y / x`.

        Returns:
            Return the four-quadrant arctangent of `y / x`.
        """
        ...

    @classmethod
    def atan2(cls, *args: object, **kwargs: object) -> float:
        """Return the four-quadrant arctangent of `y / x`.

        Returns:
            Return the four-quadrant arctangent of `y / x`.
        """
        options = args[0] if args and isinstance(args[0], MathAtan2Options) else MathAtan2Options(*args, **kwargs)
        return MathAPI(cls._configuration()).atan2(MathAtan2Request(**to_kwargs(options))).value

    @overload
    @classmethod
    def box_center(cls, value: Box2) -> Vector2:
        """Return the center point of a 2D bounding box.

        Args:
            value: The input box.

        Returns:
            Return the center point of a 2D bounding box.
        """
        ...

    @overload
    @classmethod
    def box_center(cls, options: MathBoxCenterOptions) -> Vector2:
        """Return the center point of a 2D bounding box.

        Args:
            options: Return the center point of a 2D bounding box.

        Returns:
            Return the center point of a 2D bounding box.
        """
        ...

    @classmethod
    def box_center(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the center point of a 2D bounding box.

        Returns:
            Return the center point of a 2D bounding box.
        """
        options = args[0] if args and isinstance(args[0], MathBoxCenterOptions) else MathBoxCenterOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).box_center(MathBoxCenterRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def box_contains(cls, point: Vector2, value: Box2) -> bool:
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
    def box_contains(cls, options: MathBoxContainsOptions) -> bool:
        """Return whether a point lies inside or on a 2D bounding box.

        Args:
            options: Return whether a point lies inside or on a 2D bounding box.

        Returns:
            Return whether a point lies inside or on a 2D bounding box.
        """
        ...

    @classmethod
    def box_contains(cls, *args: object, **kwargs: object) -> bool:
        """Return whether a point lies inside or on a 2D bounding box.

        Returns:
            Return whether a point lies inside or on a 2D bounding box.
        """
        options = args[0] if args and isinstance(args[0], MathBoxContainsOptions) else MathBoxContainsOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).box_contains(MathBoxContainsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def box_from_center_size(cls, center: Vector2, size: Vector2) -> Box2:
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
    def box_from_center_size(cls, options: MathBoxFromCenterSizeOptions) -> Box2:
        """Build a 2D bounding box from its center and size.

        Args:
            options: Build a 2D bounding box from its center and size.

        Returns:
            Build a 2D bounding box from its center and size.
        """
        ...

    @classmethod
    def box_from_center_size(cls, *args: object, **kwargs: object) -> Box2:
        """Build a 2D bounding box from its center and size.

        Returns:
            Build a 2D bounding box from its center and size.
        """
        options = args[0] if args and isinstance(args[0], MathBoxFromCenterSizeOptions) else MathBoxFromCenterSizeOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).box_from_center_size(MathBoxFromCenterSizeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def box_size(cls, value: Box2) -> Vector2:
        """Return the width and height of a 2D bounding box as a vector.

        Args:
            value: The input box.

        Returns:
            Return the width and height of a 2D bounding box as a vector.
        """
        ...

    @overload
    @classmethod
    def box_size(cls, options: MathBoxSizeOptions) -> Vector2:
        """Return the width and height of a 2D bounding box as a vector.

        Args:
            options: Return the width and height of a 2D bounding box as a vector.

        Returns:
            Return the width and height of a 2D bounding box as a vector.
        """
        ...

    @classmethod
    def box_size(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the width and height of a 2D bounding box as a vector.

        Returns:
            Return the width and height of a 2D bounding box as a vector.
        """
        options = args[0] if args and isinstance(args[0], MathBoxSizeOptions) else MathBoxSizeOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).box_size(MathBoxSizeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def ceil(cls, value: float) -> float:
        """Round up to the nearest integer.

        Args:
            value: The scalar operand.

        Returns:
            Round up to the nearest integer.
        """
        ...

    @overload
    @classmethod
    def ceil(cls, options: MathCeilOptions) -> float:
        """Round up to the nearest integer.

        Args:
            options: Round up to the nearest integer.

        Returns:
            Round up to the nearest integer.
        """
        ...

    @classmethod
    def ceil(cls, *args: object, **kwargs: object) -> float:
        """Round up to the nearest integer.

        Returns:
            Round up to the nearest integer.
        """
        options = args[0] if args and isinstance(args[0], MathCeilOptions) else MathCeilOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).ceil(MathCeilRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def clamp(cls, value: float, min: float, max: float) -> float:
        """Clamp a value to the inclusive range `min..=max`.

        Args:
            value: The value to clamp.
            min: The lower bound.
            max: The upper bound.

        Returns:
            Clamp a value to the inclusive range `min..=max`.
        """
        ...

    @overload
    @classmethod
    def clamp(cls, options: MathClampOptions) -> float:
        """Clamp a value to the inclusive range `min..=max`.

        Args:
            options: Clamp a value to the inclusive range `min..=max`.

        Returns:
            Clamp a value to the inclusive range `min..=max`.
        """
        ...

    @classmethod
    def clamp(cls, *args: object, **kwargs: object) -> float:
        """Clamp a value to the inclusive range `min..=max`.

        Returns:
            Clamp a value to the inclusive range `min..=max`.
        """
        options = args[0] if args and isinstance(args[0], MathClampOptions) else MathClampOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).clamp(MathClampRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def clamp01(cls, value: float) -> float:
        """Clamp a value to the interval `0.0..=1.0`.

        Args:
            value: The value to clamp.

        Returns:
            Clamp a value to the interval `0.0..=1.0`.
        """
        ...

    @overload
    @classmethod
    def clamp01(cls, options: MathClamp01Options) -> float:
        """Clamp a value to the interval `0.0..=1.0`.

        Args:
            options: Clamp a value to the interval `0.0..=1.0`.

        Returns:
            Clamp a value to the interval `0.0..=1.0`.
        """
        ...

    @classmethod
    def clamp01(cls, *args: object, **kwargs: object) -> float:
        """Clamp a value to the interval `0.0..=1.0`.

        Returns:
            Clamp a value to the interval `0.0..=1.0`.
        """
        options = args[0] if args and isinstance(args[0], MathClamp01Options) else MathClamp01Options(*args, **kwargs)
        return MathAPI(cls._configuration()).clamp01(MathClamp01Request(**to_kwargs(options))).value

    @overload
    @classmethod
    def color_from_hsb(cls, hue: float, saturation: float, brightness: float, alpha: float) -> Color4:
        """Build a color from hue/saturation/brightness/alpha components.

        Args:
            hue: The hue in turns.
            saturation: The saturation.
            brightness: The brightness.
            alpha: The alpha.

        Returns:
            Build a color from hue/saturation/brightness/alpha components.
        """
        ...

    @overload
    @classmethod
    def color_from_hsb(cls, options: MathColorFromHsbOptions) -> Color4:
        """Build a color from hue/saturation/brightness/alpha components.

        Args:
            options: Build a color from hue/saturation/brightness/alpha components.

        Returns:
            Build a color from hue/saturation/brightness/alpha components.
        """
        ...

    @classmethod
    def color_from_hsb(cls, *args: object, **kwargs: object) -> Color4:
        """Build a color from hue/saturation/brightness/alpha components.

        Returns:
            Build a color from hue/saturation/brightness/alpha components.
        """
        options = args[0] if args and isinstance(args[0], MathColorFromHsbOptions) else MathColorFromHsbOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).color_from_hsb(MathColorFromHsbRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def color_from_hsl(cls, hsl: Vector4) -> Color4:
        """Build a color from an HSL vector `[h, s, l, a]`.

        Args:
            hsl: The hue/saturation/lightness/alpha vector.

        Returns:
            Build a color from an HSL vector `[h, s, l, a]`.
        """
        ...

    @overload
    @classmethod
    def color_from_hsl(cls, options: MathColorFromHslOptions) -> Color4:
        """Build a color from an HSL vector `[h, s, l, a]`.

        Args:
            options: Build a color from an HSL vector `[h, s, l, a]`.

        Returns:
            Build a color from an HSL vector `[h, s, l, a]`.
        """
        ...

    @classmethod
    def color_from_hsl(cls, *args: object, **kwargs: object) -> Color4:
        """Build a color from an HSL vector `[h, s, l, a]`.

        Returns:
            Build a color from an HSL vector `[h, s, l, a]`.
        """
        options = args[0] if args and isinstance(args[0], MathColorFromHslOptions) else MathColorFromHslOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).color_from_hsl(MathColorFromHslRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def color_lerp(cls, a: Color4, b: Color4, t: float) -> Color4:
        """Linearly interpolate between two colors.

        Args:
            a: The color at `t = 0`.
            b: The color at `t = 1`.
            t: The interpolation factor.

        Returns:
            Linearly interpolate between two colors.
        """
        ...

    @overload
    @classmethod
    def color_lerp(cls, options: MathColorLerpOptions) -> Color4:
        """Linearly interpolate between two colors.

        Args:
            options: Linearly interpolate between two colors.

        Returns:
            Linearly interpolate between two colors.
        """
        ...

    @classmethod
    def color_lerp(cls, *args: object, **kwargs: object) -> Color4:
        """Linearly interpolate between two colors.

        Returns:
            Linearly interpolate between two colors.
        """
        options = args[0] if args and isinstance(args[0], MathColorLerpOptions) else MathColorLerpOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).color_lerp(MathColorLerpRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def color_multiply_rgb(cls, color: Color4, factor: float) -> Color4:
        """Multiply a color RGB channels by a factor, preserving alpha.

        Args:
            color: The input color.
            factor: The RGB multiplier.

        Returns:
            Multiply a color RGB channels by a factor, preserving alpha.
        """
        ...

    @overload
    @classmethod
    def color_multiply_rgb(cls, options: MathColorMultiplyRgbOptions) -> Color4:
        """Multiply a color RGB channels by a factor, preserving alpha.

        Args:
            options: Multiply a color RGB channels by a factor, preserving alpha.

        Returns:
            Multiply a color RGB channels by a factor, preserving alpha.
        """
        ...

    @classmethod
    def color_multiply_rgb(cls, *args: object, **kwargs: object) -> Color4:
        """Multiply a color RGB channels by a factor, preserving alpha.

        Returns:
            Multiply a color RGB channels by a factor, preserving alpha.
        """
        options = args[0] if args and isinstance(args[0], MathColorMultiplyRgbOptions) else MathColorMultiplyRgbOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).color_multiply_rgb(MathColorMultiplyRgbRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def color_named(cls, name: ColorName) -> Color4:
        """Return a named color from the OpenTK palette.

        Args:
            name: The palette color name.

        Returns:
            Return a named color from the OpenTK palette.
        """
        ...

    @overload
    @classmethod
    def color_named(cls, options: MathColorNamedOptions) -> Color4:
        """Return a named color from the OpenTK palette.

        Args:
            options: Return a named color from the OpenTK palette.

        Returns:
            Return a named color from the OpenTK palette.
        """
        ...

    @classmethod
    def color_named(cls, *args: object, **kwargs: object) -> Color4:
        """Return a named color from the OpenTK palette.

        Returns:
            Return a named color from the OpenTK palette.
        """
        options = args[0] if args and isinstance(args[0], MathColorNamedOptions) else MathColorNamedOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).color_named(MathColorNamedRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def color_to_hsl(cls, color: Color4) -> Vector4:
        """Convert a color to its HSL vector `[h, s, l, a]`.

        Args:
            color: The input color.

        Returns:
            Convert a color to its HSL vector `[h, s, l, a]`.
        """
        ...

    @overload
    @classmethod
    def color_to_hsl(cls, options: MathColorToHslOptions) -> Vector4:
        """Convert a color to its HSL vector `[h, s, l, a]`.

        Args:
            options: Convert a color to its HSL vector `[h, s, l, a]`.

        Returns:
            Convert a color to its HSL vector `[h, s, l, a]`.
        """
        ...

    @classmethod
    def color_to_hsl(cls, *args: object, **kwargs: object) -> Vector4:
        """Convert a color to its HSL vector `[h, s, l, a]`.

        Returns:
            Convert a color to its HSL vector `[h, s, l, a]`.
        """
        options = args[0] if args and isinstance(args[0], MathColorToHslOptions) else MathColorToHslOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).color_to_hsl(MathColorToHslRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def color_to_rgba8(cls, color: Color4) -> RgbaColor:
        """Convert a color to 8-bit RGBA channels.

        Args:
            color: The input color.

        Returns:
            Convert a color to 8-bit RGBA channels.
        """
        ...

    @overload
    @classmethod
    def color_to_rgba8(cls, options: MathColorToRgba8Options) -> RgbaColor:
        """Convert a color to 8-bit RGBA channels.

        Args:
            options: Convert a color to 8-bit RGBA channels.

        Returns:
            Convert a color to 8-bit RGBA channels.
        """
        ...

    @classmethod
    def color_to_rgba8(cls, *args: object, **kwargs: object) -> RgbaColor:
        """Convert a color to 8-bit RGBA channels.

        Returns:
            Convert a color to 8-bit RGBA channels.
        """
        options = args[0] if args and isinstance(args[0], MathColorToRgba8Options) else MathColorToRgba8Options(*args, **kwargs)
        return MathAPI(cls._configuration()).color_to_rgba8(MathColorToRgba8Request(**to_kwargs(options))).value

    @overload
    @classmethod
    def cos(cls, value: float) -> float:
        """Return the cosine of an angle in radians.

        Args:
            value: The scalar operand.

        Returns:
            Return the cosine of an angle in radians.
        """
        ...

    @overload
    @classmethod
    def cos(cls, options: MathCosOptions) -> float:
        """Return the cosine of an angle in radians.

        Args:
            options: Return the cosine of an angle in radians.

        Returns:
            Return the cosine of an angle in radians.
        """
        ...

    @classmethod
    def cos(cls, *args: object, **kwargs: object) -> float:
        """Return the cosine of an angle in radians.

        Returns:
            Return the cosine of an angle in radians.
        """
        options = args[0] if args and isinstance(args[0], MathCosOptions) else MathCosOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).cos(MathCosRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def degrees(cls, radians: float) -> float:
        """Convert radians to degrees.

        Args:
            radians: The angle in radians.

        Returns:
            Convert radians to degrees.
        """
        ...

    @overload
    @classmethod
    def degrees(cls, options: MathDegreesOptions) -> float:
        """Convert radians to degrees.

        Args:
            options: Convert radians to degrees.

        Returns:
            Convert radians to degrees.
        """
        ...

    @classmethod
    def degrees(cls, *args: object, **kwargs: object) -> float:
        """Convert radians to degrees.

        Returns:
            Convert radians to degrees.
        """
        options = args[0] if args and isinstance(args[0], MathDegreesOptions) else MathDegreesOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).degrees(MathDegreesRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def exp(cls, value: float) -> float:
        """Return `e` raised to the value.

        Args:
            value: The scalar operand.

        Returns:
            Return `e` raised to the value.
        """
        ...

    @overload
    @classmethod
    def exp(cls, options: MathExpOptions) -> float:
        """Return `e` raised to the value.

        Args:
            options: Return `e` raised to the value.

        Returns:
            Return `e` raised to the value.
        """
        ...

    @classmethod
    def exp(cls, *args: object, **kwargs: object) -> float:
        """Return `e` raised to the value.

        Returns:
            Return `e` raised to the value.
        """
        options = args[0] if args and isinstance(args[0], MathExpOptions) else MathExpOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).exp(MathExpRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def floor(cls, value: float) -> float:
        """Round down to the nearest integer.

        Args:
            value: The scalar operand.

        Returns:
            Round down to the nearest integer.
        """
        ...

    @overload
    @classmethod
    def floor(cls, options: MathFloorOptions) -> float:
        """Round down to the nearest integer.

        Args:
            options: Round down to the nearest integer.

        Returns:
            Round down to the nearest integer.
        """
        ...

    @classmethod
    def floor(cls, *args: object, **kwargs: object) -> float:
        """Round down to the nearest integer.

        Returns:
            Round down to the nearest integer.
        """
        options = args[0] if args and isinstance(args[0], MathFloorOptions) else MathFloorOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).floor(MathFloorRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def hypot(cls, a: float, b: float) -> float:
        """Return the Euclidean distance from the origin to the point `(a, b)`.

        Args:
            a: The first leg.
            b: The second leg.

        Returns:
            Return the Euclidean distance from the origin to the point `(a, b)`.
        """
        ...

    @overload
    @classmethod
    def hypot(cls, options: MathHypotOptions) -> float:
        """Return the Euclidean distance from the origin to the point `(a, b)`.

        Args:
            options: Return the Euclidean distance from the origin to the point `(a, b)`.

        Returns:
            Return the Euclidean distance from the origin to the point `(a, b)`.
        """
        ...

    @classmethod
    def hypot(cls, *args: object, **kwargs: object) -> float:
        """Return the Euclidean distance from the origin to the point `(a, b)`.

        Returns:
            Return the Euclidean distance from the origin to the point `(a, b)`.
        """
        options = args[0] if args and isinstance(args[0], MathHypotOptions) else MathHypotOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).hypot(MathHypotRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def lerp(cls, a: float, b: float, t: float) -> float:
        """Linearly interpolate between two scalars by `t`.

        Args:
            a: The value at `t = 0`.
            b: The value at `t = 1`.
            t: The interpolation factor.

        Returns:
            Linearly interpolate between two scalars by `t`.
        """
        ...

    @overload
    @classmethod
    def lerp(cls, options: MathLerpOptions) -> float:
        """Linearly interpolate between two scalars by `t`.

        Args:
            options: Linearly interpolate between two scalars by `t`.

        Returns:
            Linearly interpolate between two scalars by `t`.
        """
        ...

    @classmethod
    def lerp(cls, *args: object, **kwargs: object) -> float:
        """Linearly interpolate between two scalars by `t`.

        Returns:
            Linearly interpolate between two scalars by `t`.
        """
        options = args[0] if args and isinstance(args[0], MathLerpOptions) else MathLerpOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).lerp(MathLerpRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def log(cls, value: float) -> float:
        """Return the natural logarithm.

        Args:
            value: The scalar operand.

        Returns:
            Return the natural logarithm.
        """
        ...

    @overload
    @classmethod
    def log(cls, options: MathLogOptions) -> float:
        """Return the natural logarithm.

        Args:
            options: Return the natural logarithm.

        Returns:
            Return the natural logarithm.
        """
        ...

    @classmethod
    def log(cls, *args: object, **kwargs: object) -> float:
        """Return the natural logarithm.

        Returns:
            Return the natural logarithm.
        """
        options = args[0] if args and isinstance(args[0], MathLogOptions) else MathLogOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).log(MathLogRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def log10(cls, value: float) -> float:
        """Return the base-10 logarithm.

        Args:
            value: The scalar operand.

        Returns:
            Return the base-10 logarithm.
        """
        ...

    @overload
    @classmethod
    def log10(cls, options: MathLog10Options) -> float:
        """Return the base-10 logarithm.

        Args:
            options: Return the base-10 logarithm.

        Returns:
            Return the base-10 logarithm.
        """
        ...

    @classmethod
    def log10(cls, *args: object, **kwargs: object) -> float:
        """Return the base-10 logarithm.

        Returns:
            Return the base-10 logarithm.
        """
        options = args[0] if args and isinstance(args[0], MathLog10Options) else MathLog10Options(*args, **kwargs)
        return MathAPI(cls._configuration()).log10(MathLog10Request(**to_kwargs(options))).value

    @overload
    @classmethod
    def log2(cls, value: float) -> float:
        """Return the base-2 logarithm.

        Args:
            value: The scalar operand.

        Returns:
            Return the base-2 logarithm.
        """
        ...

    @overload
    @classmethod
    def log2(cls, options: MathLog2Options) -> float:
        """Return the base-2 logarithm.

        Args:
            options: Return the base-2 logarithm.

        Returns:
            Return the base-2 logarithm.
        """
        ...

    @classmethod
    def log2(cls, *args: object, **kwargs: object) -> float:
        """Return the base-2 logarithm.

        Returns:
            Return the base-2 logarithm.
        """
        options = args[0] if args and isinstance(args[0], MathLog2Options) else MathLog2Options(*args, **kwargs)
        return MathAPI(cls._configuration()).log2(MathLog2Request(**to_kwargs(options))).value

    @overload
    @classmethod
    def map_range(cls, value: float, inMin: float, inMax: float, outMin: float, outMax: float) -> float:
        """Remap a value from one range to another.

        Args:
            value: The value to remap.
            inMin: The input range start.
            inMax: The input range end.
            outMin: The output value at `inMin`.
            outMax: The output value at `inMax`.

        Returns:
            Remap a value from one range to another.
        """
        ...

    @overload
    @classmethod
    def map_range(cls, options: MathMapRangeOptions) -> float:
        """Remap a value from one range to another.

        Args:
            options: Remap a value from one range to another.

        Returns:
            Remap a value from one range to another.
        """
        ...

    @classmethod
    def map_range(cls, *args: object, **kwargs: object) -> float:
        """Remap a value from one range to another.

        Returns:
            Remap a value from one range to another.
        """
        options = args[0] if args and isinstance(args[0], MathMapRangeOptions) else MathMapRangeOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).map_range(MathMapRangeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def matrix_determinant(cls, value: Matrix4) -> float:
        """Compute the determinant of a 4x4 matrix.

        Args:
            value: The input matrix.

        Returns:
            Compute the determinant of a 4x4 matrix.
        """
        ...

    @overload
    @classmethod
    def matrix_determinant(cls, options: MathMatrixDeterminantOptions) -> float:
        """Compute the determinant of a 4x4 matrix.

        Args:
            options: Compute the determinant of a 4x4 matrix.

        Returns:
            Compute the determinant of a 4x4 matrix.
        """
        ...

    @classmethod
    def matrix_determinant(cls, *args: object, **kwargs: object) -> float:
        """Compute the determinant of a 4x4 matrix.

        Returns:
            Compute the determinant of a 4x4 matrix.
        """
        options = args[0] if args and isinstance(args[0], MathMatrixDeterminantOptions) else MathMatrixDeterminantOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_determinant(MathMatrixDeterminantRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def matrix_from_euler(cls, x: float, y: float, z: float) -> Matrix4:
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
    def matrix_from_euler(cls, options: MathMatrixFromEulerOptions) -> Matrix4:
        """Build a rotation matrix from intrinsic XYZ Euler angles (radians).

        Args:
            options: Build a rotation matrix from intrinsic XYZ Euler angles (radians).

        Returns:
            Build a rotation matrix from intrinsic XYZ Euler angles (radians).
        """
        ...

    @classmethod
    def matrix_from_euler(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a rotation matrix from intrinsic XYZ Euler angles (radians).

        Returns:
            Build a rotation matrix from intrinsic XYZ Euler angles (radians).
        """
        options = args[0] if args and isinstance(args[0], MathMatrixFromEulerOptions) else MathMatrixFromEulerOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_from_euler(MathMatrixFromEulerRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def matrix_from_quaternion(cls, quaternion: Quaternion) -> Matrix4:
        """Convert a quaternion to a rotation matrix.

        Args:
            quaternion: The quaternion to convert.

        Returns:
            Convert a quaternion to a rotation matrix.
        """
        ...

    @overload
    @classmethod
    def matrix_from_quaternion(cls, options: MathMatrixFromQuaternionOptions) -> Matrix4:
        """Convert a quaternion to a rotation matrix.

        Args:
            options: Convert a quaternion to a rotation matrix.

        Returns:
            Convert a quaternion to a rotation matrix.
        """
        ...

    @classmethod
    def matrix_from_quaternion(cls, *args: object, **kwargs: object) -> Matrix4:
        """Convert a quaternion to a rotation matrix.

        Returns:
            Convert a quaternion to a rotation matrix.
        """
        options = args[0] if args and isinstance(args[0], MathMatrixFromQuaternionOptions) else MathMatrixFromQuaternionOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_from_quaternion(MathMatrixFromQuaternionRequest(**to_kwargs(options))).value

    @classmethod
    def matrix_identity(cls) -> Matrix4:
        """Return the 4x4 identity matrix.

        Returns:
            Return the 4x4 identity matrix.
        """
        return MathAPI(cls._configuration()).matrix_identity({}).value

    @overload
    @classmethod
    def matrix_look_at(cls, eye: Vector3, target: Vector3, up: Vector3) -> Matrix4:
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
    def matrix_look_at(cls, options: MathMatrixLookAtOptions) -> Matrix4:
        """Build a right-handed look-at view matrix.

        Args:
            options: Build a right-handed look-at view matrix.

        Returns:
            Build a right-handed look-at view matrix.
        """
        ...

    @classmethod
    def matrix_look_at(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a right-handed look-at view matrix.

        Returns:
            Build a right-handed look-at view matrix.
        """
        options = args[0] if args and isinstance(args[0], MathMatrixLookAtOptions) else MathMatrixLookAtOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_look_at(MathMatrixLookAtRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def matrix_multiply(cls, a: Matrix4, b: Matrix4) -> Matrix4:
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
    def matrix_multiply(cls, options: MathMatrixMultiplyOptions) -> Matrix4:
        """Multiply two 4x4 matrices.

        Args:
            options: Multiply two 4x4 matrices.

        Returns:
            Multiply two 4x4 matrices.
        """
        ...

    @classmethod
    def matrix_multiply(cls, *args: object, **kwargs: object) -> Matrix4:
        """Multiply two 4x4 matrices.

        Returns:
            Multiply two 4x4 matrices.
        """
        options = args[0] if args and isinstance(args[0], MathMatrixMultiplyOptions) else MathMatrixMultiplyOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_multiply(MathMatrixMultiplyRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def matrix_orthographic(cls, left: float, right: float, bottom: float, top: float, near: float, far: float) -> Matrix4:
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
    def matrix_orthographic(cls, options: MathMatrixOrthographicOptions) -> Matrix4:
        """Build a right-handed orthographic projection matrix.

        Args:
            options: Build a right-handed orthographic projection matrix.

        Returns:
            Build a right-handed orthographic projection matrix.
        """
        ...

    @classmethod
    def matrix_orthographic(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a right-handed orthographic projection matrix.

        Returns:
            Build a right-handed orthographic projection matrix.
        """
        options = args[0] if args and isinstance(args[0], MathMatrixOrthographicOptions) else MathMatrixOrthographicOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_orthographic(MathMatrixOrthographicRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def matrix_perspective(cls, fovY: float, aspect: float, near: float, far: float) -> Matrix4:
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
    def matrix_perspective(cls, options: MathMatrixPerspectiveOptions) -> Matrix4:
        """Build a right-handed perspective projection matrix.

        Args:
            options: Build a right-handed perspective projection matrix.

        Returns:
            Build a right-handed perspective projection matrix.
        """
        ...

    @classmethod
    def matrix_perspective(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a right-handed perspective projection matrix.

        Returns:
            Build a right-handed perspective projection matrix.
        """
        options = args[0] if args and isinstance(args[0], MathMatrixPerspectiveOptions) else MathMatrixPerspectiveOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_perspective(MathMatrixPerspectiveRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def matrix_rotation_x(cls, angle: float) -> Matrix4:
        """Build a rotation matrix around the X axis (radians).

        Args:
            angle: The rotation angle in radians.

        Returns:
            Build a rotation matrix around the X axis (radians).
        """
        ...

    @overload
    @classmethod
    def matrix_rotation_x(cls, options: MathMatrixRotationXOptions) -> Matrix4:
        """Build a rotation matrix around the X axis (radians).

        Args:
            options: Build a rotation matrix around the X axis (radians).

        Returns:
            Build a rotation matrix around the X axis (radians).
        """
        ...

    @classmethod
    def matrix_rotation_x(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a rotation matrix around the X axis (radians).

        Returns:
            Build a rotation matrix around the X axis (radians).
        """
        options = args[0] if args and isinstance(args[0], MathMatrixRotationXOptions) else MathMatrixRotationXOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_rotation_x(MathMatrixRotationXRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def matrix_rotation_y(cls, angle: float) -> Matrix4:
        """Build a rotation matrix around the Y axis (radians).

        Args:
            angle: The rotation angle in radians.

        Returns:
            Build a rotation matrix around the Y axis (radians).
        """
        ...

    @overload
    @classmethod
    def matrix_rotation_y(cls, options: MathMatrixRotationYOptions) -> Matrix4:
        """Build a rotation matrix around the Y axis (radians).

        Args:
            options: Build a rotation matrix around the Y axis (radians).

        Returns:
            Build a rotation matrix around the Y axis (radians).
        """
        ...

    @classmethod
    def matrix_rotation_y(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a rotation matrix around the Y axis (radians).

        Returns:
            Build a rotation matrix around the Y axis (radians).
        """
        options = args[0] if args and isinstance(args[0], MathMatrixRotationYOptions) else MathMatrixRotationYOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_rotation_y(MathMatrixRotationYRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def matrix_rotation_z(cls, angle: float) -> Matrix4:
        """Build a rotation matrix around the Z axis (radians).

        Args:
            angle: The rotation angle in radians.

        Returns:
            Build a rotation matrix around the Z axis (radians).
        """
        ...

    @overload
    @classmethod
    def matrix_rotation_z(cls, options: MathMatrixRotationZOptions) -> Matrix4:
        """Build a rotation matrix around the Z axis (radians).

        Args:
            options: Build a rotation matrix around the Z axis (radians).

        Returns:
            Build a rotation matrix around the Z axis (radians).
        """
        ...

    @classmethod
    def matrix_rotation_z(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a rotation matrix around the Z axis (radians).

        Returns:
            Build a rotation matrix around the Z axis (radians).
        """
        options = args[0] if args and isinstance(args[0], MathMatrixRotationZOptions) else MathMatrixRotationZOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_rotation_z(MathMatrixRotationZRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def matrix_scale(cls, scale: Vector3) -> Matrix4:
        """Build a scale matrix.

        Args:
            scale: The per-axis scale.

        Returns:
            Build a scale matrix.
        """
        ...

    @overload
    @classmethod
    def matrix_scale(cls, options: MathMatrixScaleOptions) -> Matrix4:
        """Build a scale matrix.

        Args:
            options: Build a scale matrix.

        Returns:
            Build a scale matrix.
        """
        ...

    @classmethod
    def matrix_scale(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a scale matrix.

        Returns:
            Build a scale matrix.
        """
        options = args[0] if args and isinstance(args[0], MathMatrixScaleOptions) else MathMatrixScaleOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_scale(MathMatrixScaleRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def matrix_transform_point(cls, matrix: Matrix4, point: Vector3) -> Vector3:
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
    def matrix_transform_point(cls, options: MathMatrixTransformPointOptions) -> Vector3:
        """Project a 3D point through a 4x4 matrix.

        Args:
            options: Project a 3D point through a 4x4 matrix.

        Returns:
            Project a 3D point through a 4x4 matrix.
        """
        ...

    @classmethod
    def matrix_transform_point(cls, *args: object, **kwargs: object) -> Vector3:
        """Project a 3D point through a 4x4 matrix.

        Returns:
            Project a 3D point through a 4x4 matrix.
        """
        options = args[0] if args and isinstance(args[0], MathMatrixTransformPointOptions) else MathMatrixTransformPointOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_transform_point(MathMatrixTransformPointRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def matrix_transform_vector(cls, matrix: Matrix4, vector: Vector4) -> Vector4:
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
    def matrix_transform_vector(cls, options: MathMatrixTransformVectorOptions) -> Vector4:
        """Transform a 4D vector by a 4x4 matrix.

        Args:
            options: Transform a 4D vector by a 4x4 matrix.

        Returns:
            Transform a 4D vector by a 4x4 matrix.
        """
        ...

    @classmethod
    def matrix_transform_vector(cls, *args: object, **kwargs: object) -> Vector4:
        """Transform a 4D vector by a 4x4 matrix.

        Returns:
            Transform a 4D vector by a 4x4 matrix.
        """
        options = args[0] if args and isinstance(args[0], MathMatrixTransformVectorOptions) else MathMatrixTransformVectorOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_transform_vector(MathMatrixTransformVectorRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def matrix_translation(cls, translation: Vector3) -> Matrix4:
        """Build a translation matrix.

        Args:
            translation: The translation vector.

        Returns:
            Build a translation matrix.
        """
        ...

    @overload
    @classmethod
    def matrix_translation(cls, options: MathMatrixTranslationOptions) -> Matrix4:
        """Build a translation matrix.

        Args:
            options: Build a translation matrix.

        Returns:
            Build a translation matrix.
        """
        ...

    @classmethod
    def matrix_translation(cls, *args: object, **kwargs: object) -> Matrix4:
        """Build a translation matrix.

        Returns:
            Build a translation matrix.
        """
        options = args[0] if args and isinstance(args[0], MathMatrixTranslationOptions) else MathMatrixTranslationOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_translation(MathMatrixTranslationRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def matrix_transpose(cls, value: Matrix4) -> Matrix4:
        """Transpose a 4x4 matrix.

        Args:
            value: The matrix to transpose.

        Returns:
            Transpose a 4x4 matrix.
        """
        ...

    @overload
    @classmethod
    def matrix_transpose(cls, options: MathMatrixTransposeOptions) -> Matrix4:
        """Transpose a 4x4 matrix.

        Args:
            options: Transpose a 4x4 matrix.

        Returns:
            Transpose a 4x4 matrix.
        """
        ...

    @classmethod
    def matrix_transpose(cls, *args: object, **kwargs: object) -> Matrix4:
        """Transpose a 4x4 matrix.

        Returns:
            Transpose a 4x4 matrix.
        """
        options = args[0] if args and isinstance(args[0], MathMatrixTransposeOptions) else MathMatrixTransposeOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).matrix_transpose(MathMatrixTransposeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def max(cls, a: float, b: float) -> float:
        """Return the larger of two scalars.

        Args:
            a: The first scalar operand.
            b: The second scalar operand.

        Returns:
            Return the larger of two scalars.
        """
        ...

    @overload
    @classmethod
    def max(cls, options: MathMaxOptions) -> float:
        """Return the larger of two scalars.

        Args:
            options: Return the larger of two scalars.

        Returns:
            Return the larger of two scalars.
        """
        ...

    @classmethod
    def max(cls, *args: object, **kwargs: object) -> float:
        """Return the larger of two scalars.

        Returns:
            Return the larger of two scalars.
        """
        options = args[0] if args and isinstance(args[0], MathMaxOptions) else MathMaxOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).max(MathMaxRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def min(cls, a: float, b: float) -> float:
        """Return the smaller of two scalars.

        Args:
            a: The first scalar operand.
            b: The second scalar operand.

        Returns:
            Return the smaller of two scalars.
        """
        ...

    @overload
    @classmethod
    def min(cls, options: MathMinOptions) -> float:
        """Return the smaller of two scalars.

        Args:
            options: Return the smaller of two scalars.

        Returns:
            Return the smaller of two scalars.
        """
        ...

    @classmethod
    def min(cls, *args: object, **kwargs: object) -> float:
        """Return the smaller of two scalars.

        Returns:
            Return the smaller of two scalars.
        """
        options = args[0] if args and isinstance(args[0], MathMinOptions) else MathMinOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).min(MathMinRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def pow(cls, a: float, b: float) -> float:
        """Raise `a` to the power `b`.

        Args:
            a: The base.
            b: The exponent.

        Returns:
            Raise `a` to the power `b`.
        """
        ...

    @overload
    @classmethod
    def pow(cls, options: MathPowOptions) -> float:
        """Raise `a` to the power `b`.

        Args:
            options: Raise `a` to the power `b`.

        Returns:
            Raise `a` to the power `b`.
        """
        ...

    @classmethod
    def pow(cls, *args: object, **kwargs: object) -> float:
        """Raise `a` to the power `b`.

        Returns:
            Raise `a` to the power `b`.
        """
        options = args[0] if args and isinstance(args[0], MathPowOptions) else MathPowOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).pow(MathPowRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def quaternion_conjugate(cls, quaternion: Quaternion) -> Quaternion:
        """Return the conjugate of a quaternion.

        Args:
            quaternion: The input quaternion.

        Returns:
            Return the conjugate of a quaternion.
        """
        ...

    @overload
    @classmethod
    def quaternion_conjugate(cls, options: MathQuaternionConjugateOptions) -> Quaternion:
        """Return the conjugate of a quaternion.

        Args:
            options: Return the conjugate of a quaternion.

        Returns:
            Return the conjugate of a quaternion.
        """
        ...

    @classmethod
    def quaternion_conjugate(cls, *args: object, **kwargs: object) -> Quaternion:
        """Return the conjugate of a quaternion.

        Returns:
            Return the conjugate of a quaternion.
        """
        options = args[0] if args and isinstance(args[0], MathQuaternionConjugateOptions) else MathQuaternionConjugateOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).quaternion_conjugate(MathQuaternionConjugateRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def quaternion_dot(cls, a: Quaternion, b: Quaternion) -> float:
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
    def quaternion_dot(cls, options: MathQuaternionDotOptions) -> float:
        """Compute the dot product of two quaternions.

        Args:
            options: Compute the dot product of two quaternions.

        Returns:
            Compute the dot product of two quaternions.
        """
        ...

    @classmethod
    def quaternion_dot(cls, *args: object, **kwargs: object) -> float:
        """Compute the dot product of two quaternions.

        Returns:
            Compute the dot product of two quaternions.
        """
        options = args[0] if args and isinstance(args[0], MathQuaternionDotOptions) else MathQuaternionDotOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).quaternion_dot(MathQuaternionDotRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def quaternion_from_axis_angle(cls, axis: Vector3, angle: float) -> Quaternion:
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
    def quaternion_from_axis_angle(cls, options: MathQuaternionFromAxisAngleOptions) -> Quaternion:
        """Build a quaternion from an axis and an angle (radians).

        Args:
            options: Build a quaternion from an axis and an angle (radians).

        Returns:
            Build a quaternion from an axis and an angle (radians).
        """
        ...

    @classmethod
    def quaternion_from_axis_angle(cls, *args: object, **kwargs: object) -> Quaternion:
        """Build a quaternion from an axis and an angle (radians).

        Returns:
            Build a quaternion from an axis and an angle (radians).
        """
        options = args[0] if args and isinstance(args[0], MathQuaternionFromAxisAngleOptions) else MathQuaternionFromAxisAngleOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).quaternion_from_axis_angle(MathQuaternionFromAxisAngleRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def quaternion_from_euler(cls, x: float, y: float, z: float) -> Quaternion:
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
    def quaternion_from_euler(cls, options: MathQuaternionFromEulerOptions) -> Quaternion:
        """Build a quaternion from intrinsic XYZ Euler angles (radians).

        Args:
            options: Build a quaternion from intrinsic XYZ Euler angles (radians).

        Returns:
            Build a quaternion from intrinsic XYZ Euler angles (radians).
        """
        ...

    @classmethod
    def quaternion_from_euler(cls, *args: object, **kwargs: object) -> Quaternion:
        """Build a quaternion from intrinsic XYZ Euler angles (radians).

        Returns:
            Build a quaternion from intrinsic XYZ Euler angles (radians).
        """
        options = args[0] if args and isinstance(args[0], MathQuaternionFromEulerOptions) else MathQuaternionFromEulerOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).quaternion_from_euler(MathQuaternionFromEulerRequest(**to_kwargs(options))).value

    @classmethod
    def quaternion_identity(cls) -> Quaternion:
        """Return the identity quaternion.

        Returns:
            Return the identity quaternion.
        """
        return MathAPI(cls._configuration()).quaternion_identity({}).value

    @overload
    @classmethod
    def quaternion_length(cls, quaternion: Quaternion) -> float:
        """Return the length of a quaternion.

        Args:
            quaternion: The input quaternion.

        Returns:
            Return the length of a quaternion.
        """
        ...

    @overload
    @classmethod
    def quaternion_length(cls, options: MathQuaternionLengthOptions) -> float:
        """Return the length of a quaternion.

        Args:
            options: Return the length of a quaternion.

        Returns:
            Return the length of a quaternion.
        """
        ...

    @classmethod
    def quaternion_length(cls, *args: object, **kwargs: object) -> float:
        """Return the length of a quaternion.

        Returns:
            Return the length of a quaternion.
        """
        options = args[0] if args and isinstance(args[0], MathQuaternionLengthOptions) else MathQuaternionLengthOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).quaternion_length(MathQuaternionLengthRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def quaternion_multiply(cls, a: Quaternion, b: Quaternion) -> Quaternion:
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
    def quaternion_multiply(cls, options: MathQuaternionMultiplyOptions) -> Quaternion:
        """Multiply two quaternions.

        Args:
            options: Multiply two quaternions.

        Returns:
            Multiply two quaternions.
        """
        ...

    @classmethod
    def quaternion_multiply(cls, *args: object, **kwargs: object) -> Quaternion:
        """Multiply two quaternions.

        Returns:
            Multiply two quaternions.
        """
        options = args[0] if args and isinstance(args[0], MathQuaternionMultiplyOptions) else MathQuaternionMultiplyOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).quaternion_multiply(MathQuaternionMultiplyRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def quaternion_normalize(cls, quaternion: Quaternion) -> Quaternion:
        """Normalize a quaternion to unit length.

        Args:
            quaternion: The quaternion to normalize.

        Returns:
            Normalize a quaternion to unit length.
        """
        ...

    @overload
    @classmethod
    def quaternion_normalize(cls, options: MathQuaternionNormalizeOptions) -> Quaternion:
        """Normalize a quaternion to unit length.

        Args:
            options: Normalize a quaternion to unit length.

        Returns:
            Normalize a quaternion to unit length.
        """
        ...

    @classmethod
    def quaternion_normalize(cls, *args: object, **kwargs: object) -> Quaternion:
        """Normalize a quaternion to unit length.

        Returns:
            Normalize a quaternion to unit length.
        """
        options = args[0] if args and isinstance(args[0], MathQuaternionNormalizeOptions) else MathQuaternionNormalizeOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).quaternion_normalize(MathQuaternionNormalizeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def quaternion_rotate_vector(cls, quaternion: Quaternion, vector: Vector3) -> Vector3:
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
    def quaternion_rotate_vector(cls, options: MathQuaternionRotateVectorOptions) -> Vector3:
        """Rotate a 3D vector by a quaternion.

        Args:
            options: Rotate a 3D vector by a quaternion.

        Returns:
            Rotate a 3D vector by a quaternion.
        """
        ...

    @classmethod
    def quaternion_rotate_vector(cls, *args: object, **kwargs: object) -> Vector3:
        """Rotate a 3D vector by a quaternion.

        Returns:
            Rotate a 3D vector by a quaternion.
        """
        options = args[0] if args and isinstance(args[0], MathQuaternionRotateVectorOptions) else MathQuaternionRotateVectorOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).quaternion_rotate_vector(MathQuaternionRotateVectorRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def quaternion_slerp(cls, a: Quaternion, b: Quaternion, t: float) -> Quaternion:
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
    def quaternion_slerp(cls, options: MathQuaternionSlerpOptions) -> Quaternion:
        """Spherically interpolate between two quaternions.

        Args:
            options: Spherically interpolate between two quaternions.

        Returns:
            Spherically interpolate between two quaternions.
        """
        ...

    @classmethod
    def quaternion_slerp(cls, *args: object, **kwargs: object) -> Quaternion:
        """Spherically interpolate between two quaternions.

        Returns:
            Spherically interpolate between two quaternions.
        """
        options = args[0] if args and isinstance(args[0], MathQuaternionSlerpOptions) else MathQuaternionSlerpOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).quaternion_slerp(MathQuaternionSlerpRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def quaternion_to_matrix(cls, quaternion: Quaternion) -> Matrix4:
        """Convert a quaternion to a rotation matrix.

        Args:
            quaternion: The quaternion to convert.

        Returns:
            Convert a quaternion to a rotation matrix.
        """
        ...

    @overload
    @classmethod
    def quaternion_to_matrix(cls, options: MathQuaternionToMatrixOptions) -> Matrix4:
        """Convert a quaternion to a rotation matrix.

        Args:
            options: Convert a quaternion to a rotation matrix.

        Returns:
            Convert a quaternion to a rotation matrix.
        """
        ...

    @classmethod
    def quaternion_to_matrix(cls, *args: object, **kwargs: object) -> Matrix4:
        """Convert a quaternion to a rotation matrix.

        Returns:
            Convert a quaternion to a rotation matrix.
        """
        options = args[0] if args and isinstance(args[0], MathQuaternionToMatrixOptions) else MathQuaternionToMatrixOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).quaternion_to_matrix(MathQuaternionToMatrixRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def radians(cls, degrees: float) -> float:
        """Convert degrees to radians.

        Args:
            degrees: The angle in degrees.

        Returns:
            Convert degrees to radians.
        """
        ...

    @overload
    @classmethod
    def radians(cls, options: MathRadiansOptions) -> float:
        """Convert degrees to radians.

        Args:
            options: Convert degrees to radians.

        Returns:
            Convert degrees to radians.
        """
        ...

    @classmethod
    def radians(cls, *args: object, **kwargs: object) -> float:
        """Convert degrees to radians.

        Returns:
            Convert degrees to radians.
        """
        options = args[0] if args and isinstance(args[0], MathRadiansOptions) else MathRadiansOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).radians(MathRadiansRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def round(cls, value: float) -> float:
        """Round to the nearest integer.

        Args:
            value: The scalar operand.

        Returns:
            Round to the nearest integer.
        """
        ...

    @overload
    @classmethod
    def round(cls, options: MathRoundOptions) -> float:
        """Round to the nearest integer.

        Args:
            options: Round to the nearest integer.

        Returns:
            Round to the nearest integer.
        """
        ...

    @classmethod
    def round(cls, *args: object, **kwargs: object) -> float:
        """Round to the nearest integer.

        Returns:
            Round to the nearest integer.
        """
        options = args[0] if args and isinstance(args[0], MathRoundOptions) else MathRoundOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).round(MathRoundRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def round_to(cls, value: float, digits: int) -> float:
        """Round a value to the requested number of decimal digits.

        Args:
            value: The value to round.
            digits: The number of decimal places.

        Returns:
            Round a value to the requested number of decimal digits.
        """
        ...

    @overload
    @classmethod
    def round_to(cls, options: MathRoundToOptions) -> float:
        """Round a value to the requested number of decimal digits.

        Args:
            options: Round a value to the requested number of decimal digits.

        Returns:
            Round a value to the requested number of decimal digits.
        """
        ...

    @classmethod
    def round_to(cls, *args: object, **kwargs: object) -> float:
        """Round a value to the requested number of decimal digits.

        Returns:
            Round a value to the requested number of decimal digits.
        """
        options = args[0] if args and isinstance(args[0], MathRoundToOptions) else MathRoundToOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).round_to(MathRoundToRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def sign(cls, value: float) -> float:
        """Return the sign of a value (`-1`, `0` or `1`).

        Args:
            value: The scalar operand.

        Returns:
            Return the sign of a value (`-1`, `0` or `1`).
        """
        ...

    @overload
    @classmethod
    def sign(cls, options: MathSignOptions) -> float:
        """Return the sign of a value (`-1`, `0` or `1`).

        Args:
            options: Return the sign of a value (`-1`, `0` or `1`).

        Returns:
            Return the sign of a value (`-1`, `0` or `1`).
        """
        ...

    @classmethod
    def sign(cls, *args: object, **kwargs: object) -> float:
        """Return the sign of a value (`-1`, `0` or `1`).

        Returns:
            Return the sign of a value (`-1`, `0` or `1`).
        """
        options = args[0] if args and isinstance(args[0], MathSignOptions) else MathSignOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).sign(MathSignRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def sin(cls, value: float) -> float:
        """Return the sine of an angle in radians.

        Args:
            value: The scalar operand.

        Returns:
            Return the sine of an angle in radians.
        """
        ...

    @overload
    @classmethod
    def sin(cls, options: MathSinOptions) -> float:
        """Return the sine of an angle in radians.

        Args:
            options: Return the sine of an angle in radians.

        Returns:
            Return the sine of an angle in radians.
        """
        ...

    @classmethod
    def sin(cls, *args: object, **kwargs: object) -> float:
        """Return the sine of an angle in radians.

        Returns:
            Return the sine of an angle in radians.
        """
        options = args[0] if args and isinstance(args[0], MathSinOptions) else MathSinOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).sin(MathSinRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def smoothstep(cls, edge0: float, edge1: float, x: float) -> float:
        """Evaluate a smooth Hermite interpolation between two edges.

        Args:
            edge0: The lower edge.
            edge1: The upper edge.
            x: The sample point.

        Returns:
            Evaluate a smooth Hermite interpolation between two edges.
        """
        ...

    @overload
    @classmethod
    def smoothstep(cls, options: MathSmoothstepOptions) -> float:
        """Evaluate a smooth Hermite interpolation between two edges.

        Args:
            options: Evaluate a smooth Hermite interpolation between two edges.

        Returns:
            Evaluate a smooth Hermite interpolation between two edges.
        """
        ...

    @classmethod
    def smoothstep(cls, *args: object, **kwargs: object) -> float:
        """Evaluate a smooth Hermite interpolation between two edges.

        Returns:
            Evaluate a smooth Hermite interpolation between two edges.
        """
        options = args[0] if args and isinstance(args[0], MathSmoothstepOptions) else MathSmoothstepOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).smoothstep(MathSmoothstepRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def sqrt(cls, value: float) -> float:
        """Return the square root.

        Args:
            value: The scalar operand.

        Returns:
            Return the square root.
        """
        ...

    @overload
    @classmethod
    def sqrt(cls, options: MathSqrtOptions) -> float:
        """Return the square root.

        Args:
            options: Return the square root.

        Returns:
            Return the square root.
        """
        ...

    @classmethod
    def sqrt(cls, *args: object, **kwargs: object) -> float:
        """Return the square root.

        Returns:
            Return the square root.
        """
        options = args[0] if args and isinstance(args[0], MathSqrtOptions) else MathSqrtOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).sqrt(MathSqrtRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def tan(cls, value: float) -> float:
        """Return the tangent of an angle in radians.

        Args:
            value: The scalar operand.

        Returns:
            Return the tangent of an angle in radians.
        """
        ...

    @overload
    @classmethod
    def tan(cls, options: MathTanOptions) -> float:
        """Return the tangent of an angle in radians.

        Args:
            options: Return the tangent of an angle in radians.

        Returns:
            Return the tangent of an angle in radians.
        """
        ...

    @classmethod
    def tan(cls, *args: object, **kwargs: object) -> float:
        """Return the tangent of an angle in radians.

        Returns:
            Return the tangent of an angle in radians.
        """
        options = args[0] if args and isinstance(args[0], MathTanOptions) else MathTanOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).tan(MathTanRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def trunc(cls, value: float) -> float:
        """Truncate toward zero.

        Args:
            value: The scalar operand.

        Returns:
            Truncate toward zero.
        """
        ...

    @overload
    @classmethod
    def trunc(cls, options: MathTruncOptions) -> float:
        """Truncate toward zero.

        Args:
            options: Truncate toward zero.

        Returns:
            Truncate toward zero.
        """
        ...

    @classmethod
    def trunc(cls, *args: object, **kwargs: object) -> float:
        """Truncate toward zero.

        Returns:
            Truncate toward zero.
        """
        options = args[0] if args and isinstance(args[0], MathTruncOptions) else MathTruncOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).trunc(MathTruncRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_add(cls, a: Vector2, b: Vector2) -> Vector2:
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
    def vec2_add(cls, options: MathVec2AddOptions) -> Vector2:
        """Add two 2D vectors.

        Args:
            options: Add two 2D vectors.

        Returns:
            Add two 2D vectors.
        """
        ...

    @classmethod
    def vec2_add(cls, *args: object, **kwargs: object) -> Vector2:
        """Add two 2D vectors.

        Returns:
            Add two 2D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec2AddOptions) else MathVec2AddOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_add(MathVec2AddRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_distance(cls, a: Vector2, b: Vector2) -> Vector2:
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
    def vec2_distance(cls, options: MathVec2DistanceOptions) -> Vector2:
        """Return the distance between two 2D vectors.

        Args:
            options: Return the distance between two 2D vectors.

        Returns:
            Return the distance between two 2D vectors.
        """
        ...

    @classmethod
    def vec2_distance(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the distance between two 2D vectors.

        Returns:
            Return the distance between two 2D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec2DistanceOptions) else MathVec2DistanceOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_distance(MathVec2DistanceRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_dot(cls, a: Vector2, b: Vector2) -> Vector2:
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
    def vec2_dot(cls, options: MathVec2DotOptions) -> Vector2:
        """Compute the dot product of two 2D vectors.

        Args:
            options: Compute the dot product of two 2D vectors.

        Returns:
            Compute the dot product of two 2D vectors.
        """
        ...

    @classmethod
    def vec2_dot(cls, *args: object, **kwargs: object) -> Vector2:
        """Compute the dot product of two 2D vectors.

        Returns:
            Compute the dot product of two 2D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec2DotOptions) else MathVec2DotOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_dot(MathVec2DotRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_length(cls, value: Vector2) -> Vector2:
        """Return the length of a 2D vector.

        Args:
            value: The input vector.

        Returns:
            Return the length of a 2D vector.
        """
        ...

    @overload
    @classmethod
    def vec2_length(cls, options: MathVec2LengthOptions) -> Vector2:
        """Return the length of a 2D vector.

        Args:
            options: Return the length of a 2D vector.

        Returns:
            Return the length of a 2D vector.
        """
        ...

    @classmethod
    def vec2_length(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the length of a 2D vector.

        Returns:
            Return the length of a 2D vector.
        """
        options = args[0] if args and isinstance(args[0], MathVec2LengthOptions) else MathVec2LengthOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_length(MathVec2LengthRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_length_squared(cls, value: Vector2) -> Vector2:
        """Return the squared length of a 2D vector.

        Args:
            value: The input vector.

        Returns:
            Return the squared length of a 2D vector.
        """
        ...

    @overload
    @classmethod
    def vec2_length_squared(cls, options: MathVec2LengthSquaredOptions) -> Vector2:
        """Return the squared length of a 2D vector.

        Args:
            options: Return the squared length of a 2D vector.

        Returns:
            Return the squared length of a 2D vector.
        """
        ...

    @classmethod
    def vec2_length_squared(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the squared length of a 2D vector.

        Returns:
            Return the squared length of a 2D vector.
        """
        options = args[0] if args and isinstance(args[0], MathVec2LengthSquaredOptions) else MathVec2LengthSquaredOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_length_squared(MathVec2LengthSquaredRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_lerp(cls, a: Vector2, b: Vector2, t: float) -> Vector2:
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
    def vec2_lerp(cls, options: MathVec2LerpOptions) -> Vector2:
        """Linearly interpolate between two 2D vectors.

        Args:
            options: Linearly interpolate between two 2D vectors.

        Returns:
            Linearly interpolate between two 2D vectors.
        """
        ...

    @classmethod
    def vec2_lerp(cls, *args: object, **kwargs: object) -> Vector2:
        """Linearly interpolate between two 2D vectors.

        Returns:
            Linearly interpolate between two 2D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec2LerpOptions) else MathVec2LerpOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_lerp(MathVec2LerpRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_max(cls, a: Vector2, b: Vector2) -> Vector2:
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
    def vec2_max(cls, options: MathVec2MaxOptions) -> Vector2:
        """Return the component-wise maximum of two 2D vectors.

        Args:
            options: Return the component-wise maximum of two 2D vectors.

        Returns:
            Return the component-wise maximum of two 2D vectors.
        """
        ...

    @classmethod
    def vec2_max(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the component-wise maximum of two 2D vectors.

        Returns:
            Return the component-wise maximum of two 2D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec2MaxOptions) else MathVec2MaxOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_max(MathVec2MaxRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_min(cls, a: Vector2, b: Vector2) -> Vector2:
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
    def vec2_min(cls, options: MathVec2MinOptions) -> Vector2:
        """Return the component-wise minimum of two 2D vectors.

        Args:
            options: Return the component-wise minimum of two 2D vectors.

        Returns:
            Return the component-wise minimum of two 2D vectors.
        """
        ...

    @classmethod
    def vec2_min(cls, *args: object, **kwargs: object) -> Vector2:
        """Return the component-wise minimum of two 2D vectors.

        Returns:
            Return the component-wise minimum of two 2D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec2MinOptions) else MathVec2MinOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_min(MathVec2MinRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_multiply(cls, a: Vector2, b: Vector2) -> Vector2:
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
    def vec2_multiply(cls, options: MathVec2MultiplyOptions) -> Vector2:
        """Multiply two 2D vectors component-wise.

        Args:
            options: Multiply two 2D vectors component-wise.

        Returns:
            Multiply two 2D vectors component-wise.
        """
        ...

    @classmethod
    def vec2_multiply(cls, *args: object, **kwargs: object) -> Vector2:
        """Multiply two 2D vectors component-wise.

        Returns:
            Multiply two 2D vectors component-wise.
        """
        options = args[0] if args and isinstance(args[0], MathVec2MultiplyOptions) else MathVec2MultiplyOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_multiply(MathVec2MultiplyRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_negate(cls, value: Vector2) -> Vector2:
        """Negate a 2D vector.

        Args:
            value: The vector to negate.

        Returns:
            Negate a 2D vector.
        """
        ...

    @overload
    @classmethod
    def vec2_negate(cls, options: MathVec2NegateOptions) -> Vector2:
        """Negate a 2D vector.

        Args:
            options: Negate a 2D vector.

        Returns:
            Negate a 2D vector.
        """
        ...

    @classmethod
    def vec2_negate(cls, *args: object, **kwargs: object) -> Vector2:
        """Negate a 2D vector.

        Returns:
            Negate a 2D vector.
        """
        options = args[0] if args and isinstance(args[0], MathVec2NegateOptions) else MathVec2NegateOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_negate(MathVec2NegateRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_normalize(cls, value: Vector2) -> Vector2:
        """Normalize a 2D vector to unit length.

        Args:
            value: The vector to normalize.

        Returns:
            Normalize a 2D vector to unit length.
        """
        ...

    @overload
    @classmethod
    def vec2_normalize(cls, options: MathVec2NormalizeOptions) -> Vector2:
        """Normalize a 2D vector to unit length.

        Args:
            options: Normalize a 2D vector to unit length.

        Returns:
            Normalize a 2D vector to unit length.
        """
        ...

    @classmethod
    def vec2_normalize(cls, *args: object, **kwargs: object) -> Vector2:
        """Normalize a 2D vector to unit length.

        Returns:
            Normalize a 2D vector to unit length.
        """
        options = args[0] if args and isinstance(args[0], MathVec2NormalizeOptions) else MathVec2NormalizeOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_normalize(MathVec2NormalizeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_perpendicular(cls, value: Vector2) -> Vector2:
        """Return a 2D vector rotated 90 degrees counter-clockwise.

        Args:
            value: The input vector.

        Returns:
            Return a 2D vector rotated 90 degrees counter-clockwise.
        """
        ...

    @overload
    @classmethod
    def vec2_perpendicular(cls, options: MathVec2PerpendicularOptions) -> Vector2:
        """Return a 2D vector rotated 90 degrees counter-clockwise.

        Args:
            options: Return a 2D vector rotated 90 degrees counter-clockwise.

        Returns:
            Return a 2D vector rotated 90 degrees counter-clockwise.
        """
        ...

    @classmethod
    def vec2_perpendicular(cls, *args: object, **kwargs: object) -> Vector2:
        """Return a 2D vector rotated 90 degrees counter-clockwise.

        Returns:
            Return a 2D vector rotated 90 degrees counter-clockwise.
        """
        options = args[0] if args and isinstance(args[0], MathVec2PerpendicularOptions) else MathVec2PerpendicularOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_perpendicular(MathVec2PerpendicularRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_reflect(cls, vector: Vector2, normal: Vector2) -> Vector2:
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
    def vec2_reflect(cls, options: MathVec2ReflectOptions) -> Vector2:
        """Reflect a 2D vector about a normal.

        Args:
            options: Reflect a 2D vector about a normal.

        Returns:
            Reflect a 2D vector about a normal.
        """
        ...

    @classmethod
    def vec2_reflect(cls, *args: object, **kwargs: object) -> Vector2:
        """Reflect a 2D vector about a normal.

        Returns:
            Reflect a 2D vector about a normal.
        """
        options = args[0] if args and isinstance(args[0], MathVec2ReflectOptions) else MathVec2ReflectOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_reflect(MathVec2ReflectRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_scale(cls, value: Vector2, factor: float) -> Vector2:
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
    def vec2_scale(cls, options: MathVec2ScaleOptions) -> Vector2:
        """Scale a 2D vector by a scalar.

        Args:
            options: Scale a 2D vector by a scalar.

        Returns:
            Scale a 2D vector by a scalar.
        """
        ...

    @classmethod
    def vec2_scale(cls, *args: object, **kwargs: object) -> Vector2:
        """Scale a 2D vector by a scalar.

        Returns:
            Scale a 2D vector by a scalar.
        """
        options = args[0] if args and isinstance(args[0], MathVec2ScaleOptions) else MathVec2ScaleOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_scale(MathVec2ScaleRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec2_subtract(cls, a: Vector2, b: Vector2) -> Vector2:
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
    def vec2_subtract(cls, options: MathVec2SubtractOptions) -> Vector2:
        """Subtract two 2D vectors.

        Args:
            options: Subtract two 2D vectors.

        Returns:
            Subtract two 2D vectors.
        """
        ...

    @classmethod
    def vec2_subtract(cls, *args: object, **kwargs: object) -> Vector2:
        """Subtract two 2D vectors.

        Returns:
            Subtract two 2D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec2SubtractOptions) else MathVec2SubtractOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec2_subtract(MathVec2SubtractRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec3_add(cls, a: Vector3, b: Vector3) -> Vector3:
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
    def vec3_add(cls, options: MathVec3AddOptions) -> Vector3:
        """Add two 3D vectors.

        Args:
            options: Add two 3D vectors.

        Returns:
            Add two 3D vectors.
        """
        ...

    @classmethod
    def vec3_add(cls, *args: object, **kwargs: object) -> Vector3:
        """Add two 3D vectors.

        Returns:
            Add two 3D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec3AddOptions) else MathVec3AddOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec3_add(MathVec3AddRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec3_cross(cls, a: Vector3, b: Vector3) -> Vector3:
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
    def vec3_cross(cls, options: MathVec3CrossOptions) -> Vector3:
        """Compute the cross product of two 3D vectors.

        Args:
            options: Compute the cross product of two 3D vectors.

        Returns:
            Compute the cross product of two 3D vectors.
        """
        ...

    @classmethod
    def vec3_cross(cls, *args: object, **kwargs: object) -> Vector3:
        """Compute the cross product of two 3D vectors.

        Returns:
            Compute the cross product of two 3D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec3CrossOptions) else MathVec3CrossOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec3_cross(MathVec3CrossRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec3_dot(cls, a: Vector3, b: Vector3) -> Vector3:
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
    def vec3_dot(cls, options: MathVec3DotOptions) -> Vector3:
        """Compute the dot product of two 3D vectors.

        Args:
            options: Compute the dot product of two 3D vectors.

        Returns:
            Compute the dot product of two 3D vectors.
        """
        ...

    @classmethod
    def vec3_dot(cls, *args: object, **kwargs: object) -> Vector3:
        """Compute the dot product of two 3D vectors.

        Returns:
            Compute the dot product of two 3D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec3DotOptions) else MathVec3DotOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec3_dot(MathVec3DotRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec3_length(cls, value: Vector3) -> Vector3:
        """Return the length of a 3D vector.

        Args:
            value: The input vector.

        Returns:
            Return the length of a 3D vector.
        """
        ...

    @overload
    @classmethod
    def vec3_length(cls, options: MathVec3LengthOptions) -> Vector3:
        """Return the length of a 3D vector.

        Args:
            options: Return the length of a 3D vector.

        Returns:
            Return the length of a 3D vector.
        """
        ...

    @classmethod
    def vec3_length(cls, *args: object, **kwargs: object) -> Vector3:
        """Return the length of a 3D vector.

        Returns:
            Return the length of a 3D vector.
        """
        options = args[0] if args and isinstance(args[0], MathVec3LengthOptions) else MathVec3LengthOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec3_length(MathVec3LengthRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec3_lerp(cls, a: Vector3, b: Vector3, t: float) -> Vector3:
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
    def vec3_lerp(cls, options: MathVec3LerpOptions) -> Vector3:
        """Linearly interpolate between two 3D vectors.

        Args:
            options: Linearly interpolate between two 3D vectors.

        Returns:
            Linearly interpolate between two 3D vectors.
        """
        ...

    @classmethod
    def vec3_lerp(cls, *args: object, **kwargs: object) -> Vector3:
        """Linearly interpolate between two 3D vectors.

        Returns:
            Linearly interpolate between two 3D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec3LerpOptions) else MathVec3LerpOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec3_lerp(MathVec3LerpRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec3_multiply(cls, a: Vector3, b: Vector3) -> Vector3:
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
    def vec3_multiply(cls, options: MathVec3MultiplyOptions) -> Vector3:
        """Multiply two 3D vectors component-wise.

        Args:
            options: Multiply two 3D vectors component-wise.

        Returns:
            Multiply two 3D vectors component-wise.
        """
        ...

    @classmethod
    def vec3_multiply(cls, *args: object, **kwargs: object) -> Vector3:
        """Multiply two 3D vectors component-wise.

        Returns:
            Multiply two 3D vectors component-wise.
        """
        options = args[0] if args and isinstance(args[0], MathVec3MultiplyOptions) else MathVec3MultiplyOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec3_multiply(MathVec3MultiplyRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec3_negate(cls, value: Vector3) -> Vector3:
        """Negate a 3D vector.

        Args:
            value: The vector to negate.

        Returns:
            Negate a 3D vector.
        """
        ...

    @overload
    @classmethod
    def vec3_negate(cls, options: MathVec3NegateOptions) -> Vector3:
        """Negate a 3D vector.

        Args:
            options: Negate a 3D vector.

        Returns:
            Negate a 3D vector.
        """
        ...

    @classmethod
    def vec3_negate(cls, *args: object, **kwargs: object) -> Vector3:
        """Negate a 3D vector.

        Returns:
            Negate a 3D vector.
        """
        options = args[0] if args and isinstance(args[0], MathVec3NegateOptions) else MathVec3NegateOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec3_negate(MathVec3NegateRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec3_normalize(cls, value: Vector3) -> Vector3:
        """Normalize a 3D vector to unit length.

        Args:
            value: The vector to normalize.

        Returns:
            Normalize a 3D vector to unit length.
        """
        ...

    @overload
    @classmethod
    def vec3_normalize(cls, options: MathVec3NormalizeOptions) -> Vector3:
        """Normalize a 3D vector to unit length.

        Args:
            options: Normalize a 3D vector to unit length.

        Returns:
            Normalize a 3D vector to unit length.
        """
        ...

    @classmethod
    def vec3_normalize(cls, *args: object, **kwargs: object) -> Vector3:
        """Normalize a 3D vector to unit length.

        Returns:
            Normalize a 3D vector to unit length.
        """
        options = args[0] if args and isinstance(args[0], MathVec3NormalizeOptions) else MathVec3NormalizeOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec3_normalize(MathVec3NormalizeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec3_scale(cls, value: Vector3, factor: float) -> Vector3:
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
    def vec3_scale(cls, options: MathVec3ScaleOptions) -> Vector3:
        """Scale a 3D vector by a scalar.

        Args:
            options: Scale a 3D vector by a scalar.

        Returns:
            Scale a 3D vector by a scalar.
        """
        ...

    @classmethod
    def vec3_scale(cls, *args: object, **kwargs: object) -> Vector3:
        """Scale a 3D vector by a scalar.

        Returns:
            Scale a 3D vector by a scalar.
        """
        options = args[0] if args and isinstance(args[0], MathVec3ScaleOptions) else MathVec3ScaleOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec3_scale(MathVec3ScaleRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec3_subtract(cls, a: Vector3, b: Vector3) -> Vector3:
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
    def vec3_subtract(cls, options: MathVec3SubtractOptions) -> Vector3:
        """Subtract two 3D vectors.

        Args:
            options: Subtract two 3D vectors.

        Returns:
            Subtract two 3D vectors.
        """
        ...

    @classmethod
    def vec3_subtract(cls, *args: object, **kwargs: object) -> Vector3:
        """Subtract two 3D vectors.

        Returns:
            Subtract two 3D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec3SubtractOptions) else MathVec3SubtractOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec3_subtract(MathVec3SubtractRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec3_xy(cls, value: Vector3) -> Vector3:
        """Return the XY components of a 3D vector.

        Args:
            value: The input vector.

        Returns:
            Return the XY components of a 3D vector.
        """
        ...

    @overload
    @classmethod
    def vec3_xy(cls, options: MathVec3XyOptions) -> Vector3:
        """Return the XY components of a 3D vector.

        Args:
            options: Return the XY components of a 3D vector.

        Returns:
            Return the XY components of a 3D vector.
        """
        ...

    @classmethod
    def vec3_xy(cls, *args: object, **kwargs: object) -> Vector3:
        """Return the XY components of a 3D vector.

        Returns:
            Return the XY components of a 3D vector.
        """
        options = args[0] if args and isinstance(args[0], MathVec3XyOptions) else MathVec3XyOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec3_xy(MathVec3XyRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec4_add(cls, a: Vector4, b: Vector4) -> Vector4:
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
    def vec4_add(cls, options: MathVec4AddOptions) -> Vector4:
        """Add two 4D vectors.

        Args:
            options: Add two 4D vectors.

        Returns:
            Add two 4D vectors.
        """
        ...

    @classmethod
    def vec4_add(cls, *args: object, **kwargs: object) -> Vector4:
        """Add two 4D vectors.

        Returns:
            Add two 4D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec4AddOptions) else MathVec4AddOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec4_add(MathVec4AddRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec4_dot(cls, a: Vector4, b: Vector4) -> Vector4:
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
    def vec4_dot(cls, options: MathVec4DotOptions) -> Vector4:
        """Compute the dot product of two 4D vectors.

        Args:
            options: Compute the dot product of two 4D vectors.

        Returns:
            Compute the dot product of two 4D vectors.
        """
        ...

    @classmethod
    def vec4_dot(cls, *args: object, **kwargs: object) -> Vector4:
        """Compute the dot product of two 4D vectors.

        Returns:
            Compute the dot product of two 4D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec4DotOptions) else MathVec4DotOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec4_dot(MathVec4DotRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec4_length(cls, value: Vector4) -> Vector4:
        """Return the length of a 4D vector.

        Args:
            value: The input vector.

        Returns:
            Return the length of a 4D vector.
        """
        ...

    @overload
    @classmethod
    def vec4_length(cls, options: MathVec4LengthOptions) -> Vector4:
        """Return the length of a 4D vector.

        Args:
            options: Return the length of a 4D vector.

        Returns:
            Return the length of a 4D vector.
        """
        ...

    @classmethod
    def vec4_length(cls, *args: object, **kwargs: object) -> Vector4:
        """Return the length of a 4D vector.

        Returns:
            Return the length of a 4D vector.
        """
        options = args[0] if args and isinstance(args[0], MathVec4LengthOptions) else MathVec4LengthOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec4_length(MathVec4LengthRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec4_normalize(cls, value: Vector4) -> Vector4:
        """Normalize a 4D vector to unit length.

        Args:
            value: The vector to normalize.

        Returns:
            Normalize a 4D vector to unit length.
        """
        ...

    @overload
    @classmethod
    def vec4_normalize(cls, options: MathVec4NormalizeOptions) -> Vector4:
        """Normalize a 4D vector to unit length.

        Args:
            options: Normalize a 4D vector to unit length.

        Returns:
            Normalize a 4D vector to unit length.
        """
        ...

    @classmethod
    def vec4_normalize(cls, *args: object, **kwargs: object) -> Vector4:
        """Normalize a 4D vector to unit length.

        Returns:
            Normalize a 4D vector to unit length.
        """
        options = args[0] if args and isinstance(args[0], MathVec4NormalizeOptions) else MathVec4NormalizeOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec4_normalize(MathVec4NormalizeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec4_scale(cls, value: Vector4, factor: float) -> Vector4:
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
    def vec4_scale(cls, options: MathVec4ScaleOptions) -> Vector4:
        """Scale a 4D vector by a scalar.

        Args:
            options: Scale a 4D vector by a scalar.

        Returns:
            Scale a 4D vector by a scalar.
        """
        ...

    @classmethod
    def vec4_scale(cls, *args: object, **kwargs: object) -> Vector4:
        """Scale a 4D vector by a scalar.

        Returns:
            Scale a 4D vector by a scalar.
        """
        options = args[0] if args and isinstance(args[0], MathVec4ScaleOptions) else MathVec4ScaleOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec4_scale(MathVec4ScaleRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def vec4_subtract(cls, a: Vector4, b: Vector4) -> Vector4:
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
    def vec4_subtract(cls, options: MathVec4SubtractOptions) -> Vector4:
        """Subtract two 4D vectors.

        Args:
            options: Subtract two 4D vectors.

        Returns:
            Subtract two 4D vectors.
        """
        ...

    @classmethod
    def vec4_subtract(cls, *args: object, **kwargs: object) -> Vector4:
        """Subtract two 4D vectors.

        Returns:
            Subtract two 4D vectors.
        """
        options = args[0] if args and isinstance(args[0], MathVec4SubtractOptions) else MathVec4SubtractOptions(*args, **kwargs)
        return MathAPI(cls._configuration()).vec4_subtract(MathVec4SubtractRequest(**to_kwargs(options))).value
