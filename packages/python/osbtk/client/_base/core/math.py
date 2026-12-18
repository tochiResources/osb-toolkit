from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.core.math_api import MathAPI
from osbtk.models.api.core.math_abs_request import MathAbsRequest
from osbtk.models.api.core.math_acos_request import MathAcosRequest
from osbtk.models.api.core.math_asin_request import MathAsinRequest
from osbtk.models.api.core.math_atan2_request import MathAtan2Request
from osbtk.models.api.core.math_atan_request import MathAtanRequest
from osbtk.models.api.core.math_ceil_request import MathCeilRequest
from osbtk.models.api.core.math_clamp01_request import MathClamp01Request
from osbtk.models.api.core.math_clamp_request import MathClampRequest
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
from osbtk.models.api.core.math_max_request import MathMaxRequest
from osbtk.models.api.core.math_min_request import MathMinRequest
from osbtk.models.api.core.math_pow_request import MathPowRequest
from osbtk.models.api.core.math_radians_request import MathRadiansRequest
from osbtk.models.api.core.math_round_request import MathRoundRequest
from osbtk.models.api.core.math_round_to_request import MathRoundToRequest
from osbtk.models.api.core.math_sign_request import MathSignRequest
from osbtk.models.api.core.math_sin_request import MathSinRequest
from osbtk.models.api.core.math_smoothstep_request import MathSmoothstepRequest
from osbtk.models.api.core.math_sqrt_request import MathSqrtRequest
from osbtk.models.api.core.math_tan_request import MathTanRequest
from osbtk.models.api.core.math_trunc_request import MathTruncRequest
from osbtk.client.options import MathAbsOptions, MathAcosOptions, MathAsinOptions, MathAtan2Options, MathAtanOptions, MathCeilOptions, MathClamp01Options, MathClampOptions, MathCosOptions, MathDegreesOptions, MathExpOptions, MathFloorOptions, MathHypotOptions, MathLerpOptions, MathLog10Options, MathLog2Options, MathLogOptions, MathMapRangeOptions, MathMaxOptions, MathMinOptions, MathPowOptions, MathRadiansOptions, MathRoundOptions, MathRoundToOptions, MathSignOptions, MathSinOptions, MathSmoothstepOptions, MathSqrtOptions, MathTanOptions, MathTruncOptions, to_kwargs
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
