#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Math` base client.
/// </summary>
public abstract class Math
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Math` API client bound to the stateless native bridge.</summary>
    protected static MathAPI Api =>
        new MathAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// The multiplier converting degrees to radians (PI / 180).
    /// </summary>
    public static readonly double DEGREES_TO_RADIANS = 0.017453292519943295;

    /// <summary>
    /// Euler's number, the base of the natural logarithm.
    /// </summary>
    public static readonly double E = 2.718281828459045;

    /// <summary>
    /// The ratio of a circle's circumference to its diameter.
    /// </summary>
    public static readonly double PI = 3.141592653589793;

    /// <summary>
    /// A right angle in radians (PI / 2).
    /// </summary>
    public static readonly double PI_OVER_2 = 1.5707963267948966;

    /// <summary>
    /// The multiplier converting radians to degrees (180 / PI).
    /// </summary>
    public static readonly double RADIANS_TO_DEGREES = 57.29577951308232;

    /// <summary>
    /// A full turn in radians (2 * PI).
    /// </summary>
    public static readonly double TWO_PI = 6.283185307179586;

    /// <summary>
    /// Return the absolute value.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Return the absolute value.</returns>
    public static double Abs(double value) =>
        Abs(new MathAbsOptions { Value = value });

    /// <summary>
    /// Return the absolute value.
    /// </summary>
    /// <param name="options">Return the absolute value.</param>
    /// <returns>Return the absolute value.</returns>
    public static double Abs(MathAbsOptions options) => Api.Abs(new Model.MathAbsRequest(value: options.Value)).Value;

    /// <summary>
    /// Return the arccosine in radians.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Return the arccosine in radians.</returns>
    public static double Acos(double value) =>
        Acos(new MathAcosOptions { Value = value });

    /// <summary>
    /// Return the arccosine in radians.
    /// </summary>
    /// <param name="options">Return the arccosine in radians.</param>
    /// <returns>Return the arccosine in radians.</returns>
    public static double Acos(MathAcosOptions options) => Api.Acos(new Model.MathAcosRequest(value: options.Value)).Value;

    /// <summary>
    /// Return the arcsine in radians.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Return the arcsine in radians.</returns>
    public static double Asin(double value) =>
        Asin(new MathAsinOptions { Value = value });

    /// <summary>
    /// Return the arcsine in radians.
    /// </summary>
    /// <param name="options">Return the arcsine in radians.</param>
    /// <returns>Return the arcsine in radians.</returns>
    public static double Asin(MathAsinOptions options) => Api.Asin(new Model.MathAsinRequest(value: options.Value)).Value;

    /// <summary>
    /// Return the arctangent in radians.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Return the arctangent in radians.</returns>
    public static double Atan(double value) =>
        Atan(new MathAtanOptions { Value = value });

    /// <summary>
    /// Return the arctangent in radians.
    /// </summary>
    /// <param name="options">Return the arctangent in radians.</param>
    /// <returns>Return the arctangent in radians.</returns>
    public static double Atan(MathAtanOptions options) => Api.Atan(new Model.MathAtanRequest(value: options.Value)).Value;

    /// <summary>
    /// Return the four-quadrant arctangent of `y / x`.
    /// </summary>
    /// <param name="y">The numerator (Y coordinate).</param>
    /// <param name="x">The denominator (X coordinate).</param>
    /// <returns>Return the four-quadrant arctangent of `y / x`.</returns>
    public static double Atan2(double y, double x) =>
        Atan2(new MathAtan2Options { Y = y, X = x });

    /// <summary>
    /// Return the four-quadrant arctangent of `y / x`.
    /// </summary>
    /// <param name="options">Return the four-quadrant arctangent of `y / x`.</param>
    /// <returns>Return the four-quadrant arctangent of `y / x`.</returns>
    public static double Atan2(MathAtan2Options options) => Api.Atan2(new Model.MathAtan2Request(x: options.X, y: options.Y)).Value;

    /// <summary>
    /// Round up to the nearest integer.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Round up to the nearest integer.</returns>
    public static double Ceil(double value) =>
        Ceil(new MathCeilOptions { Value = value });

    /// <summary>
    /// Round up to the nearest integer.
    /// </summary>
    /// <param name="options">Round up to the nearest integer.</param>
    /// <returns>Round up to the nearest integer.</returns>
    public static double Ceil(MathCeilOptions options) => Api.Ceil(new Model.MathCeilRequest(value: options.Value)).Value;

    /// <summary>
    /// Clamp a value to the inclusive range `min..=max`.
    /// </summary>
    /// <param name="value">The value to clamp.</param>
    /// <param name="min">The lower bound.</param>
    /// <param name="max">The upper bound.</param>
    /// <returns>Clamp a value to the inclusive range `min..=max`.</returns>
    public static double Clamp(double value, double min, double max) =>
        Clamp(new MathClampOptions { Value = value, Min = min, Max = max });

    /// <summary>
    /// Clamp a value to the inclusive range `min..=max`.
    /// </summary>
    /// <param name="options">Clamp a value to the inclusive range `min..=max`.</param>
    /// <returns>Clamp a value to the inclusive range `min..=max`.</returns>
    public static double Clamp(MathClampOptions options) => Api.Clamp(new Model.MathClampRequest(max: options.Max, min: options.Min, value: options.Value)).Value;

    /// <summary>
    /// Clamp a value to the interval `0.0..=1.0`.
    /// </summary>
    /// <param name="value">The value to clamp.</param>
    /// <returns>Clamp a value to the interval `0.0..=1.0`.</returns>
    public static double Clamp01(double value) =>
        Clamp01(new MathClamp01Options { Value = value });

    /// <summary>
    /// Clamp a value to the interval `0.0..=1.0`.
    /// </summary>
    /// <param name="options">Clamp a value to the interval `0.0..=1.0`.</param>
    /// <returns>Clamp a value to the interval `0.0..=1.0`.</returns>
    public static double Clamp01(MathClamp01Options options) => Api.Clamp01(new Model.MathClamp01Request(value: options.Value)).Value;

    /// <summary>
    /// Return the cosine of an angle in radians.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Return the cosine of an angle in radians.</returns>
    public static double Cos(double value) =>
        Cos(new MathCosOptions { Value = value });

    /// <summary>
    /// Return the cosine of an angle in radians.
    /// </summary>
    /// <param name="options">Return the cosine of an angle in radians.</param>
    /// <returns>Return the cosine of an angle in radians.</returns>
    public static double Cos(MathCosOptions options) => Api.Cos(new Model.MathCosRequest(value: options.Value)).Value;

    /// <summary>
    /// Convert radians to degrees.
    /// </summary>
    /// <param name="radians">The angle in radians.</param>
    /// <returns>Convert radians to degrees.</returns>
    public static double Degrees(double radians) =>
        Degrees(new MathDegreesOptions { Radians = radians });

    /// <summary>
    /// Convert radians to degrees.
    /// </summary>
    /// <param name="options">Convert radians to degrees.</param>
    /// <returns>Convert radians to degrees.</returns>
    public static double Degrees(MathDegreesOptions options) => Api.Degrees(new Model.MathDegreesRequest(radians: options.Radians)).Value;

    /// <summary>
    /// Return `e` raised to the value.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Return `e` raised to the value.</returns>
    public static double Exp(double value) =>
        Exp(new MathExpOptions { Value = value });

    /// <summary>
    /// Return `e` raised to the value.
    /// </summary>
    /// <param name="options">Return `e` raised to the value.</param>
    /// <returns>Return `e` raised to the value.</returns>
    public static double Exp(MathExpOptions options) => Api.Exp(new Model.MathExpRequest(value: options.Value)).Value;

    /// <summary>
    /// Round down to the nearest integer.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Round down to the nearest integer.</returns>
    public static double Floor(double value) =>
        Floor(new MathFloorOptions { Value = value });

    /// <summary>
    /// Round down to the nearest integer.
    /// </summary>
    /// <param name="options">Round down to the nearest integer.</param>
    /// <returns>Round down to the nearest integer.</returns>
    public static double Floor(MathFloorOptions options) => Api.Floor(new Model.MathFloorRequest(value: options.Value)).Value;

    /// <summary>
    /// Return the Euclidean distance from the origin to the point `(a, b)`.
    /// </summary>
    /// <param name="a">The first leg.</param>
    /// <param name="b">The second leg.</param>
    /// <returns>Return the Euclidean distance from the origin to the point `(a, b)`.</returns>
    public static double Hypot(double a, double b) =>
        Hypot(new MathHypotOptions { A = a, B = b });

    /// <summary>
    /// Return the Euclidean distance from the origin to the point `(a, b)`.
    /// </summary>
    /// <param name="options">Return the Euclidean distance from the origin to the point `(a, b)`.</param>
    /// <returns>Return the Euclidean distance from the origin to the point `(a, b)`.</returns>
    public static double Hypot(MathHypotOptions options) => Api.Hypot(new Model.MathHypotRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Linearly interpolate between two scalars by `t`.
    /// </summary>
    /// <param name="a">The value at `t = 0`.</param>
    /// <param name="b">The value at `t = 1`.</param>
    /// <param name="t">The interpolation factor.</param>
    /// <returns>Linearly interpolate between two scalars by `t`.</returns>
    public static double Lerp(double a, double b, double t) =>
        Lerp(new MathLerpOptions { A = a, B = b, T = t });

    /// <summary>
    /// Linearly interpolate between two scalars by `t`.
    /// </summary>
    /// <param name="options">Linearly interpolate between two scalars by `t`.</param>
    /// <returns>Linearly interpolate between two scalars by `t`.</returns>
    public static double Lerp(MathLerpOptions options) => Api.Lerp(new Model.MathLerpRequest(a: options.A, b: options.B, t: options.T)).Value;

    /// <summary>
    /// Return the natural logarithm.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Return the natural logarithm.</returns>
    public static double Log(double value) =>
        Log(new MathLogOptions { Value = value });

    /// <summary>
    /// Return the natural logarithm.
    /// </summary>
    /// <param name="options">Return the natural logarithm.</param>
    /// <returns>Return the natural logarithm.</returns>
    public static double Log(MathLogOptions options) => Api.Log(new Model.MathLogRequest(value: options.Value)).Value;

    /// <summary>
    /// Return the base-10 logarithm.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Return the base-10 logarithm.</returns>
    public static double Log10(double value) =>
        Log10(new MathLog10Options { Value = value });

    /// <summary>
    /// Return the base-10 logarithm.
    /// </summary>
    /// <param name="options">Return the base-10 logarithm.</param>
    /// <returns>Return the base-10 logarithm.</returns>
    public static double Log10(MathLog10Options options) => Api.Log10(new Model.MathLog10Request(value: options.Value)).Value;

    /// <summary>
    /// Return the base-2 logarithm.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Return the base-2 logarithm.</returns>
    public static double Log2(double value) =>
        Log2(new MathLog2Options { Value = value });

    /// <summary>
    /// Return the base-2 logarithm.
    /// </summary>
    /// <param name="options">Return the base-2 logarithm.</param>
    /// <returns>Return the base-2 logarithm.</returns>
    public static double Log2(MathLog2Options options) => Api.Log2(new Model.MathLog2Request(value: options.Value)).Value;

    /// <summary>
    /// Remap a value from one range to another.
    /// </summary>
    /// <param name="value">The value to remap.</param>
    /// <param name="inMin">The input range start.</param>
    /// <param name="inMax">The input range end.</param>
    /// <param name="outMin">The output value at `inMin`.</param>
    /// <param name="outMax">The output value at `inMax`.</param>
    /// <returns>Remap a value from one range to another.</returns>
    public static double MapRange(double value, double inMin, double inMax, double outMin, double outMax) =>
        MapRange(new MathMapRangeOptions { Value = value, InMin = inMin, InMax = inMax, OutMin = outMin, OutMax = outMax });

    /// <summary>
    /// Remap a value from one range to another.
    /// </summary>
    /// <param name="options">Remap a value from one range to another.</param>
    /// <returns>Remap a value from one range to another.</returns>
    public static double MapRange(MathMapRangeOptions options) => Api.MapRange(new Model.MathMapRangeRequest(inMax: options.InMax, inMin: options.InMin, outMax: options.OutMax, outMin: options.OutMin, value: options.Value)).Value;

    /// <summary>
    /// Return the larger of two scalars.
    /// </summary>
    /// <param name="a">The first scalar operand.</param>
    /// <param name="b">The second scalar operand.</param>
    /// <returns>Return the larger of two scalars.</returns>
    public static double Max(double a, double b) =>
        Max(new MathMaxOptions { A = a, B = b });

    /// <summary>
    /// Return the larger of two scalars.
    /// </summary>
    /// <param name="options">Return the larger of two scalars.</param>
    /// <returns>Return the larger of two scalars.</returns>
    public static double Max(MathMaxOptions options) => Api.Max(new Model.MathMaxRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Return the smaller of two scalars.
    /// </summary>
    /// <param name="a">The first scalar operand.</param>
    /// <param name="b">The second scalar operand.</param>
    /// <returns>Return the smaller of two scalars.</returns>
    public static double Min(double a, double b) =>
        Min(new MathMinOptions { A = a, B = b });

    /// <summary>
    /// Return the smaller of two scalars.
    /// </summary>
    /// <param name="options">Return the smaller of two scalars.</param>
    /// <returns>Return the smaller of two scalars.</returns>
    public static double Min(MathMinOptions options) => Api.Min(new Model.MathMinRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Raise `a` to the power `b`.
    /// </summary>
    /// <param name="a">The base.</param>
    /// <param name="b">The exponent.</param>
    /// <returns>Raise `a` to the power `b`.</returns>
    public static double Pow(double a, double b) =>
        Pow(new MathPowOptions { A = a, B = b });

    /// <summary>
    /// Raise `a` to the power `b`.
    /// </summary>
    /// <param name="options">Raise `a` to the power `b`.</param>
    /// <returns>Raise `a` to the power `b`.</returns>
    public static double Pow(MathPowOptions options) => Api.Pow(new Model.MathPowRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Convert degrees to radians.
    /// </summary>
    /// <param name="degrees">The angle in degrees.</param>
    /// <returns>Convert degrees to radians.</returns>
    public static double Radians(double degrees) =>
        Radians(new MathRadiansOptions { Degrees = degrees });

    /// <summary>
    /// Convert degrees to radians.
    /// </summary>
    /// <param name="options">Convert degrees to radians.</param>
    /// <returns>Convert degrees to radians.</returns>
    public static double Radians(MathRadiansOptions options) => Api.Radians(new Model.MathRadiansRequest(degrees: options.Degrees)).Value;

    /// <summary>
    /// Round to the nearest integer.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Round to the nearest integer.</returns>
    public static double Round(double value) =>
        Round(new MathRoundOptions { Value = value });

    /// <summary>
    /// Round to the nearest integer.
    /// </summary>
    /// <param name="options">Round to the nearest integer.</param>
    /// <returns>Round to the nearest integer.</returns>
    public static double Round(MathRoundOptions options) => Api.Round(new Model.MathRoundRequest(value: options.Value)).Value;

    /// <summary>
    /// Round a value to the requested number of decimal digits.
    /// </summary>
    /// <param name="value">The value to round.</param>
    /// <param name="digits">The number of decimal places.</param>
    /// <returns>Round a value to the requested number of decimal digits.</returns>
    public static double RoundTo(double value, int digits) =>
        RoundTo(new MathRoundToOptions { Value = value, Digits = digits });

    /// <summary>
    /// Round a value to the requested number of decimal digits.
    /// </summary>
    /// <param name="options">Round a value to the requested number of decimal digits.</param>
    /// <returns>Round a value to the requested number of decimal digits.</returns>
    public static double RoundTo(MathRoundToOptions options) => Api.RoundTo(new Model.MathRoundToRequest(digits: options.Digits, value: options.Value)).Value;

    /// <summary>
    /// Return the sign of a value (`-1`, `0` or `1`).
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Return the sign of a value (`-1`, `0` or `1`).</returns>
    public static double Sign(double value) =>
        Sign(new MathSignOptions { Value = value });

    /// <summary>
    /// Return the sign of a value (`-1`, `0` or `1`).
    /// </summary>
    /// <param name="options">Return the sign of a value (`-1`, `0` or `1`).</param>
    /// <returns>Return the sign of a value (`-1`, `0` or `1`).</returns>
    public static double Sign(MathSignOptions options) => Api.Sign(new Model.MathSignRequest(value: options.Value)).Value;

    /// <summary>
    /// Return the sine of an angle in radians.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Return the sine of an angle in radians.</returns>
    public static double Sin(double value) =>
        Sin(new MathSinOptions { Value = value });

    /// <summary>
    /// Return the sine of an angle in radians.
    /// </summary>
    /// <param name="options">Return the sine of an angle in radians.</param>
    /// <returns>Return the sine of an angle in radians.</returns>
    public static double Sin(MathSinOptions options) => Api.Sin(new Model.MathSinRequest(value: options.Value)).Value;

    /// <summary>
    /// Evaluate a smooth Hermite interpolation between two edges.
    /// </summary>
    /// <param name="edge0">The lower edge.</param>
    /// <param name="edge1">The upper edge.</param>
    /// <param name="x">The sample point.</param>
    /// <returns>Evaluate a smooth Hermite interpolation between two edges.</returns>
    public static double Smoothstep(double edge0, double edge1, double x) =>
        Smoothstep(new MathSmoothstepOptions { Edge0 = edge0, Edge1 = edge1, X = x });

    /// <summary>
    /// Evaluate a smooth Hermite interpolation between two edges.
    /// </summary>
    /// <param name="options">Evaluate a smooth Hermite interpolation between two edges.</param>
    /// <returns>Evaluate a smooth Hermite interpolation between two edges.</returns>
    public static double Smoothstep(MathSmoothstepOptions options) => Api.Smoothstep(new Model.MathSmoothstepRequest(edge0: options.Edge0, edge1: options.Edge1, x: options.X)).Value;

    /// <summary>
    /// Return the square root.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Return the square root.</returns>
    public static double Sqrt(double value) =>
        Sqrt(new MathSqrtOptions { Value = value });

    /// <summary>
    /// Return the square root.
    /// </summary>
    /// <param name="options">Return the square root.</param>
    /// <returns>Return the square root.</returns>
    public static double Sqrt(MathSqrtOptions options) => Api.Sqrt(new Model.MathSqrtRequest(value: options.Value)).Value;

    /// <summary>
    /// Return the tangent of an angle in radians.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Return the tangent of an angle in radians.</returns>
    public static double Tan(double value) =>
        Tan(new MathTanOptions { Value = value });

    /// <summary>
    /// Return the tangent of an angle in radians.
    /// </summary>
    /// <param name="options">Return the tangent of an angle in radians.</param>
    /// <returns>Return the tangent of an angle in radians.</returns>
    public static double Tan(MathTanOptions options) => Api.Tan(new Model.MathTanRequest(value: options.Value)).Value;

    /// <summary>
    /// Truncate toward zero.
    /// </summary>
    /// <param name="value">The scalar operand.</param>
    /// <returns>Truncate toward zero.</returns>
    public static double Trunc(double value) =>
        Trunc(new MathTruncOptions { Value = value });

    /// <summary>
    /// Truncate toward zero.
    /// </summary>
    /// <param name="options">Truncate toward zero.</param>
    /// <returns>Truncate toward zero.</returns>
    public static double Trunc(MathTruncOptions options) => Api.Trunc(new Model.MathTruncRequest(value: options.Value)).Value;
}
