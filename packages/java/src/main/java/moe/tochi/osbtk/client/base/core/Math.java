package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.MathAPI;
import moe.tochi.osbtk.model.MathAbsRequest;
import moe.tochi.osbtk.model.MathAcosRequest;
import moe.tochi.osbtk.model.MathAsinRequest;
import moe.tochi.osbtk.model.MathAtan2Request;
import moe.tochi.osbtk.model.MathAtanRequest;
import moe.tochi.osbtk.model.MathCeilRequest;
import moe.tochi.osbtk.model.MathClamp01Request;
import moe.tochi.osbtk.model.MathClampRequest;
import moe.tochi.osbtk.model.MathCosRequest;
import moe.tochi.osbtk.model.MathDegreesRequest;
import moe.tochi.osbtk.model.MathExpRequest;
import moe.tochi.osbtk.model.MathFloorRequest;
import moe.tochi.osbtk.model.MathHypotRequest;
import moe.tochi.osbtk.model.MathLerpRequest;
import moe.tochi.osbtk.model.MathLog10Request;
import moe.tochi.osbtk.model.MathLog2Request;
import moe.tochi.osbtk.model.MathLogRequest;
import moe.tochi.osbtk.model.MathMapRangeRequest;
import moe.tochi.osbtk.model.MathMaxRequest;
import moe.tochi.osbtk.model.MathMinRequest;
import moe.tochi.osbtk.model.MathPowRequest;
import moe.tochi.osbtk.model.MathRadiansRequest;
import moe.tochi.osbtk.model.MathRoundRequest;
import moe.tochi.osbtk.model.MathRoundToRequest;
import moe.tochi.osbtk.model.MathSignRequest;
import moe.tochi.osbtk.model.MathSinRequest;
import moe.tochi.osbtk.model.MathSmoothstepRequest;
import moe.tochi.osbtk.model.MathSqrtRequest;
import moe.tochi.osbtk.model.MathTanRequest;
import moe.tochi.osbtk.model.MathTruncRequest;
import moe.tochi.osbtk.client.MathAbsOptions;
import moe.tochi.osbtk.client.MathAcosOptions;
import moe.tochi.osbtk.client.MathAsinOptions;
import moe.tochi.osbtk.client.MathAtan2Options;
import moe.tochi.osbtk.client.MathAtanOptions;
import moe.tochi.osbtk.client.MathCeilOptions;
import moe.tochi.osbtk.client.MathClamp01Options;
import moe.tochi.osbtk.client.MathClampOptions;
import moe.tochi.osbtk.client.MathCosOptions;
import moe.tochi.osbtk.client.MathDegreesOptions;
import moe.tochi.osbtk.client.MathExpOptions;
import moe.tochi.osbtk.client.MathFloorOptions;
import moe.tochi.osbtk.client.MathHypotOptions;
import moe.tochi.osbtk.client.MathLerpOptions;
import moe.tochi.osbtk.client.MathLog10Options;
import moe.tochi.osbtk.client.MathLog2Options;
import moe.tochi.osbtk.client.MathLogOptions;
import moe.tochi.osbtk.client.MathMapRangeOptions;
import moe.tochi.osbtk.client.MathMaxOptions;
import moe.tochi.osbtk.client.MathMinOptions;
import moe.tochi.osbtk.client.MathPowOptions;
import moe.tochi.osbtk.client.MathRadiansOptions;
import moe.tochi.osbtk.client.MathRoundOptions;
import moe.tochi.osbtk.client.MathRoundToOptions;
import moe.tochi.osbtk.client.MathSignOptions;
import moe.tochi.osbtk.client.MathSinOptions;
import moe.tochi.osbtk.client.MathSmoothstepOptions;
import moe.tochi.osbtk.client.MathSqrtOptions;
import moe.tochi.osbtk.client.MathTanOptions;
import moe.tochi.osbtk.client.MathTruncOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Math` base client.
 */
public abstract class Math {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * The multiplier converting degrees to radians (PI / 180).
     */
    public static final double DEGREES_TO_RADIANS = 0.017453292519943295;

    /**
     * Euler's number, the base of the natural logarithm.
     */
    public static final double E = 2.718281828459045;

    /**
     * The ratio of a circle's circumference to its diameter.
     */
    public static final double PI = 3.141592653589793;

    /**
     * A right angle in radians (PI / 2).
     */
    public static final double PI_OVER_2 = 1.5707963267948966;

    /**
     * The multiplier converting radians to degrees (180 / PI).
     */
    public static final double RADIANS_TO_DEGREES = 57.29577951308232;

    /**
     * A full turn in radians (2 * PI).
     */
    public static final double TWO_PI = 6.283185307179586;

    /**
     * Return the absolute value.
     *
     * @param value The scalar operand.
     *
     * @return Return the absolute value.
     */
    public static double abs(Double value) throws ApiException {
        return abs(MathAbsOptions.builder().value(value).build());
    }

    /**
     * Return the absolute value.
     *
     * @param options Return the absolute value.
     *
     * @return Return the absolute value.
     */
    public static double abs(MathAbsOptions options) throws ApiException {
        return new MathAPI(configuration()).abs(new MathAbsRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the arccosine in radians.
     *
     * @param value The scalar operand.
     *
     * @return Return the arccosine in radians.
     */
    public static double acos(Double value) throws ApiException {
        return acos(MathAcosOptions.builder().value(value).build());
    }

    /**
     * Return the arccosine in radians.
     *
     * @param options Return the arccosine in radians.
     *
     * @return Return the arccosine in radians.
     */
    public static double acos(MathAcosOptions options) throws ApiException {
        return new MathAPI(configuration()).acos(new MathAcosRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the arcsine in radians.
     *
     * @param value The scalar operand.
     *
     * @return Return the arcsine in radians.
     */
    public static double asin(Double value) throws ApiException {
        return asin(MathAsinOptions.builder().value(value).build());
    }

    /**
     * Return the arcsine in radians.
     *
     * @param options Return the arcsine in radians.
     *
     * @return Return the arcsine in radians.
     */
    public static double asin(MathAsinOptions options) throws ApiException {
        return new MathAPI(configuration()).asin(new MathAsinRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the arctangent in radians.
     *
     * @param value The scalar operand.
     *
     * @return Return the arctangent in radians.
     */
    public static double atan(Double value) throws ApiException {
        return atan(MathAtanOptions.builder().value(value).build());
    }

    /**
     * Return the arctangent in radians.
     *
     * @param options Return the arctangent in radians.
     *
     * @return Return the arctangent in radians.
     */
    public static double atan(MathAtanOptions options) throws ApiException {
        return new MathAPI(configuration()).atan(new MathAtanRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the four-quadrant arctangent of `y / x`.
     *
     * @param y The numerator (Y coordinate).
     * @param x The denominator (X coordinate).
     *
     * @return Return the four-quadrant arctangent of `y / x`.
     */
    public static double atan2(Double y, Double x) throws ApiException {
        return atan2(MathAtan2Options.builder().y(y).x(x).build());
    }

    /**
     * Return the four-quadrant arctangent of `y / x`.
     *
     * @param options Return the four-quadrant arctangent of `y / x`.
     *
     * @return Return the four-quadrant arctangent of `y / x`.
     */
    public static double atan2(MathAtan2Options options) throws ApiException {
        return new MathAPI(configuration()).atan2(new MathAtan2Request()
            .x(options.x)
            .y(options.y)).getValue();
    }

    /**
     * Round up to the nearest integer.
     *
     * @param value The scalar operand.
     *
     * @return Round up to the nearest integer.
     */
    public static double ceil(Double value) throws ApiException {
        return ceil(MathCeilOptions.builder().value(value).build());
    }

    /**
     * Round up to the nearest integer.
     *
     * @param options Round up to the nearest integer.
     *
     * @return Round up to the nearest integer.
     */
    public static double ceil(MathCeilOptions options) throws ApiException {
        return new MathAPI(configuration()).ceil(new MathCeilRequest()
            .value(options.value)).getValue();
    }

    /**
     * Clamp a value to the inclusive range `min..=max`.
     *
     * @param value The value to clamp.
     * @param min The lower bound.
     * @param max The upper bound.
     *
     * @return Clamp a value to the inclusive range `min..=max`.
     */
    public static double clamp(Double value, Double min, Double max) throws ApiException {
        return clamp(MathClampOptions.builder().value(value).min(min).max(max).build());
    }

    /**
     * Clamp a value to the inclusive range `min..=max`.
     *
     * @param options Clamp a value to the inclusive range `min..=max`.
     *
     * @return Clamp a value to the inclusive range `min..=max`.
     */
    public static double clamp(MathClampOptions options) throws ApiException {
        return new MathAPI(configuration()).clamp(new MathClampRequest()
            .max(options.max)
            .min(options.min)
            .value(options.value)).getValue();
    }

    /**
     * Clamp a value to the interval `0.0..=1.0`.
     *
     * @param value The value to clamp.
     *
     * @return Clamp a value to the interval `0.0..=1.0`.
     */
    public static double clamp01(Double value) throws ApiException {
        return clamp01(MathClamp01Options.builder().value(value).build());
    }

    /**
     * Clamp a value to the interval `0.0..=1.0`.
     *
     * @param options Clamp a value to the interval `0.0..=1.0`.
     *
     * @return Clamp a value to the interval `0.0..=1.0`.
     */
    public static double clamp01(MathClamp01Options options) throws ApiException {
        return new MathAPI(configuration()).clamp01(new MathClamp01Request()
            .value(options.value)).getValue();
    }

    /**
     * Return the cosine of an angle in radians.
     *
     * @param value The scalar operand.
     *
     * @return Return the cosine of an angle in radians.
     */
    public static double cos(Double value) throws ApiException {
        return cos(MathCosOptions.builder().value(value).build());
    }

    /**
     * Return the cosine of an angle in radians.
     *
     * @param options Return the cosine of an angle in radians.
     *
     * @return Return the cosine of an angle in radians.
     */
    public static double cos(MathCosOptions options) throws ApiException {
        return new MathAPI(configuration()).cos(new MathCosRequest()
            .value(options.value)).getValue();
    }

    /**
     * Convert radians to degrees.
     *
     * @param radians The angle in radians.
     *
     * @return Convert radians to degrees.
     */
    public static double degrees(Double radians) throws ApiException {
        return degrees(MathDegreesOptions.builder().radians(radians).build());
    }

    /**
     * Convert radians to degrees.
     *
     * @param options Convert radians to degrees.
     *
     * @return Convert radians to degrees.
     */
    public static double degrees(MathDegreesOptions options) throws ApiException {
        return new MathAPI(configuration()).degrees(new MathDegreesRequest()
            .radians(options.radians)).getValue();
    }

    /**
     * Return `e` raised to the value.
     *
     * @param value The scalar operand.
     *
     * @return Return `e` raised to the value.
     */
    public static double exp(Double value) throws ApiException {
        return exp(MathExpOptions.builder().value(value).build());
    }

    /**
     * Return `e` raised to the value.
     *
     * @param options Return `e` raised to the value.
     *
     * @return Return `e` raised to the value.
     */
    public static double exp(MathExpOptions options) throws ApiException {
        return new MathAPI(configuration()).exp(new MathExpRequest()
            .value(options.value)).getValue();
    }

    /**
     * Round down to the nearest integer.
     *
     * @param value The scalar operand.
     *
     * @return Round down to the nearest integer.
     */
    public static double floor(Double value) throws ApiException {
        return floor(MathFloorOptions.builder().value(value).build());
    }

    /**
     * Round down to the nearest integer.
     *
     * @param options Round down to the nearest integer.
     *
     * @return Round down to the nearest integer.
     */
    public static double floor(MathFloorOptions options) throws ApiException {
        return new MathAPI(configuration()).floor(new MathFloorRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @param a The first leg.
     * @param b The second leg.
     *
     * @return Return the Euclidean distance from the origin to the point `(a, b)`.
     */
    public static double hypot(Double a, Double b) throws ApiException {
        return hypot(MathHypotOptions.builder().a(a).b(b).build());
    }

    /**
     * Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @param options Return the Euclidean distance from the origin to the point `(a, b)`.
     *
     * @return Return the Euclidean distance from the origin to the point `(a, b)`.
     */
    public static double hypot(MathHypotOptions options) throws ApiException {
        return new MathAPI(configuration()).hypot(new MathHypotRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Linearly interpolate between two scalars by `t`.
     *
     * @param a The value at `t = 0`.
     * @param b The value at `t = 1`.
     * @param t The interpolation factor.
     *
     * @return Linearly interpolate between two scalars by `t`.
     */
    public static double lerp(Double a, Double b, Double t) throws ApiException {
        return lerp(MathLerpOptions.builder().a(a).b(b).t(t).build());
    }

    /**
     * Linearly interpolate between two scalars by `t`.
     *
     * @param options Linearly interpolate between two scalars by `t`.
     *
     * @return Linearly interpolate between two scalars by `t`.
     */
    public static double lerp(MathLerpOptions options) throws ApiException {
        return new MathAPI(configuration()).lerp(new MathLerpRequest()
            .a(options.a)
            .b(options.b)
            .t(options.t)).getValue();
    }

    /**
     * Return the natural logarithm.
     *
     * @param value The scalar operand.
     *
     * @return Return the natural logarithm.
     */
    public static double log(Double value) throws ApiException {
        return log(MathLogOptions.builder().value(value).build());
    }

    /**
     * Return the natural logarithm.
     *
     * @param options Return the natural logarithm.
     *
     * @return Return the natural logarithm.
     */
    public static double log(MathLogOptions options) throws ApiException {
        return new MathAPI(configuration()).log(new MathLogRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the base-10 logarithm.
     *
     * @param value The scalar operand.
     *
     * @return Return the base-10 logarithm.
     */
    public static double log10(Double value) throws ApiException {
        return log10(MathLog10Options.builder().value(value).build());
    }

    /**
     * Return the base-10 logarithm.
     *
     * @param options Return the base-10 logarithm.
     *
     * @return Return the base-10 logarithm.
     */
    public static double log10(MathLog10Options options) throws ApiException {
        return new MathAPI(configuration()).log10(new MathLog10Request()
            .value(options.value)).getValue();
    }

    /**
     * Return the base-2 logarithm.
     *
     * @param value The scalar operand.
     *
     * @return Return the base-2 logarithm.
     */
    public static double log2(Double value) throws ApiException {
        return log2(MathLog2Options.builder().value(value).build());
    }

    /**
     * Return the base-2 logarithm.
     *
     * @param options Return the base-2 logarithm.
     *
     * @return Return the base-2 logarithm.
     */
    public static double log2(MathLog2Options options) throws ApiException {
        return new MathAPI(configuration()).log2(new MathLog2Request()
            .value(options.value)).getValue();
    }

    /**
     * Remap a value from one range to another.
     *
     * @param value The value to remap.
     * @param inMin The input range start.
     * @param inMax The input range end.
     * @param outMin The output value at `inMin`.
     * @param outMax The output value at `inMax`.
     *
     * @return Remap a value from one range to another.
     */
    public static double mapRange(Double value, Double inMin, Double inMax, Double outMin, Double outMax) throws ApiException {
        return mapRange(MathMapRangeOptions.builder().value(value).inMin(inMin).inMax(inMax).outMin(outMin).outMax(outMax).build());
    }

    /**
     * Remap a value from one range to another.
     *
     * @param options Remap a value from one range to another.
     *
     * @return Remap a value from one range to another.
     */
    public static double mapRange(MathMapRangeOptions options) throws ApiException {
        return new MathAPI(configuration()).mapRange(new MathMapRangeRequest()
            .inMax(options.inMax)
            .inMin(options.inMin)
            .outMax(options.outMax)
            .outMin(options.outMin)
            .value(options.value)).getValue();
    }

    /**
     * Return the larger of two scalars.
     *
     * @param a The first scalar operand.
     * @param b The second scalar operand.
     *
     * @return Return the larger of two scalars.
     */
    public static double max(Double a, Double b) throws ApiException {
        return max(MathMaxOptions.builder().a(a).b(b).build());
    }

    /**
     * Return the larger of two scalars.
     *
     * @param options Return the larger of two scalars.
     *
     * @return Return the larger of two scalars.
     */
    public static double max(MathMaxOptions options) throws ApiException {
        return new MathAPI(configuration()).max(new MathMaxRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the smaller of two scalars.
     *
     * @param a The first scalar operand.
     * @param b The second scalar operand.
     *
     * @return Return the smaller of two scalars.
     */
    public static double min(Double a, Double b) throws ApiException {
        return min(MathMinOptions.builder().a(a).b(b).build());
    }

    /**
     * Return the smaller of two scalars.
     *
     * @param options Return the smaller of two scalars.
     *
     * @return Return the smaller of two scalars.
     */
    public static double min(MathMinOptions options) throws ApiException {
        return new MathAPI(configuration()).min(new MathMinRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Raise `a` to the power `b`.
     *
     * @param a The base.
     * @param b The exponent.
     *
     * @return Raise `a` to the power `b`.
     */
    public static double pow(Double a, Double b) throws ApiException {
        return pow(MathPowOptions.builder().a(a).b(b).build());
    }

    /**
     * Raise `a` to the power `b`.
     *
     * @param options Raise `a` to the power `b`.
     *
     * @return Raise `a` to the power `b`.
     */
    public static double pow(MathPowOptions options) throws ApiException {
        return new MathAPI(configuration()).pow(new MathPowRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Convert degrees to radians.
     *
     * @param degrees The angle in degrees.
     *
     * @return Convert degrees to radians.
     */
    public static double radians(Double degrees) throws ApiException {
        return radians(MathRadiansOptions.builder().degrees(degrees).build());
    }

    /**
     * Convert degrees to radians.
     *
     * @param options Convert degrees to radians.
     *
     * @return Convert degrees to radians.
     */
    public static double radians(MathRadiansOptions options) throws ApiException {
        return new MathAPI(configuration()).radians(new MathRadiansRequest()
            .degrees(options.degrees)).getValue();
    }

    /**
     * Round to the nearest integer.
     *
     * @param value The scalar operand.
     *
     * @return Round to the nearest integer.
     */
    public static double round(Double value) throws ApiException {
        return round(MathRoundOptions.builder().value(value).build());
    }

    /**
     * Round to the nearest integer.
     *
     * @param options Round to the nearest integer.
     *
     * @return Round to the nearest integer.
     */
    public static double round(MathRoundOptions options) throws ApiException {
        return new MathAPI(configuration()).round(new MathRoundRequest()
            .value(options.value)).getValue();
    }

    /**
     * Round a value to the requested number of decimal digits.
     *
     * @param value The value to round.
     * @param digits The number of decimal places.
     *
     * @return Round a value to the requested number of decimal digits.
     */
    public static double roundTo(Double value, Integer digits) throws ApiException {
        return roundTo(MathRoundToOptions.builder().value(value).digits(digits).build());
    }

    /**
     * Round a value to the requested number of decimal digits.
     *
     * @param options Round a value to the requested number of decimal digits.
     *
     * @return Round a value to the requested number of decimal digits.
     */
    public static double roundTo(MathRoundToOptions options) throws ApiException {
        return new MathAPI(configuration()).roundTo(new MathRoundToRequest()
            .digits(options.digits)
            .value(options.value)).getValue();
    }

    /**
     * Return the sign of a value (`-1`, `0` or `1`).
     *
     * @param value The scalar operand.
     *
     * @return Return the sign of a value (`-1`, `0` or `1`).
     */
    public static double sign(Double value) throws ApiException {
        return sign(MathSignOptions.builder().value(value).build());
    }

    /**
     * Return the sign of a value (`-1`, `0` or `1`).
     *
     * @param options Return the sign of a value (`-1`, `0` or `1`).
     *
     * @return Return the sign of a value (`-1`, `0` or `1`).
     */
    public static double sign(MathSignOptions options) throws ApiException {
        return new MathAPI(configuration()).sign(new MathSignRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the sine of an angle in radians.
     *
     * @param value The scalar operand.
     *
     * @return Return the sine of an angle in radians.
     */
    public static double sin(Double value) throws ApiException {
        return sin(MathSinOptions.builder().value(value).build());
    }

    /**
     * Return the sine of an angle in radians.
     *
     * @param options Return the sine of an angle in radians.
     *
     * @return Return the sine of an angle in radians.
     */
    public static double sin(MathSinOptions options) throws ApiException {
        return new MathAPI(configuration()).sin(new MathSinRequest()
            .value(options.value)).getValue();
    }

    /**
     * Evaluate a smooth Hermite interpolation between two edges.
     *
     * @param edge0 The lower edge.
     * @param edge1 The upper edge.
     * @param x The sample point.
     *
     * @return Evaluate a smooth Hermite interpolation between two edges.
     */
    public static double smoothstep(Double edge0, Double edge1, Double x) throws ApiException {
        return smoothstep(MathSmoothstepOptions.builder().edge0(edge0).edge1(edge1).x(x).build());
    }

    /**
     * Evaluate a smooth Hermite interpolation between two edges.
     *
     * @param options Evaluate a smooth Hermite interpolation between two edges.
     *
     * @return Evaluate a smooth Hermite interpolation between two edges.
     */
    public static double smoothstep(MathSmoothstepOptions options) throws ApiException {
        return new MathAPI(configuration()).smoothstep(new MathSmoothstepRequest()
            .edge0(options.edge0)
            .edge1(options.edge1)
            .x(options.x)).getValue();
    }

    /**
     * Return the square root.
     *
     * @param value The scalar operand.
     *
     * @return Return the square root.
     */
    public static double sqrt(Double value) throws ApiException {
        return sqrt(MathSqrtOptions.builder().value(value).build());
    }

    /**
     * Return the square root.
     *
     * @param options Return the square root.
     *
     * @return Return the square root.
     */
    public static double sqrt(MathSqrtOptions options) throws ApiException {
        return new MathAPI(configuration()).sqrt(new MathSqrtRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the tangent of an angle in radians.
     *
     * @param value The scalar operand.
     *
     * @return Return the tangent of an angle in radians.
     */
    public static double tan(Double value) throws ApiException {
        return tan(MathTanOptions.builder().value(value).build());
    }

    /**
     * Return the tangent of an angle in radians.
     *
     * @param options Return the tangent of an angle in radians.
     *
     * @return Return the tangent of an angle in radians.
     */
    public static double tan(MathTanOptions options) throws ApiException {
        return new MathAPI(configuration()).tan(new MathTanRequest()
            .value(options.value)).getValue();
    }

    /**
     * Truncate toward zero.
     *
     * @param value The scalar operand.
     *
     * @return Truncate toward zero.
     */
    public static double trunc(Double value) throws ApiException {
        return trunc(MathTruncOptions.builder().value(value).build());
    }

    /**
     * Truncate toward zero.
     *
     * @param options Truncate toward zero.
     *
     * @return Truncate toward zero.
     */
    public static double trunc(MathTruncOptions options) throws ApiException {
        return new MathAPI(configuration()).trunc(new MathTruncRequest()
            .value(options.value)).getValue();
    }
}
