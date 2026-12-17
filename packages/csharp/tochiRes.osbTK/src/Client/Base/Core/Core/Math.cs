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
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Return the absolute value.</returns>
    public static double Abs(double Value) =>
        Abs(new MathAbsOptions { Value = Value });

    /// <summary>
    /// Return the absolute value.
    /// </summary>
    /// <param name="options">Return the absolute value.</param>
    /// <returns>Return the absolute value.</returns>
    public static double Abs(MathAbsOptions options) => Api.Abs(new Model.MathAbsRequest(options.Value)).Value;

    /// <summary>
    /// Return the arccosine in radians.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Return the arccosine in radians.</returns>
    public static double Acos(double Value) =>
        Acos(new MathAcosOptions { Value = Value });

    /// <summary>
    /// Return the arccosine in radians.
    /// </summary>
    /// <param name="options">Return the arccosine in radians.</param>
    /// <returns>Return the arccosine in radians.</returns>
    public static double Acos(MathAcosOptions options) => Api.Acos(new Model.MathAcosRequest(options.Value)).Value;

    /// <summary>
    /// Return the arcsine in radians.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Return the arcsine in radians.</returns>
    public static double Asin(double Value) =>
        Asin(new MathAsinOptions { Value = Value });

    /// <summary>
    /// Return the arcsine in radians.
    /// </summary>
    /// <param name="options">Return the arcsine in radians.</param>
    /// <returns>Return the arcsine in radians.</returns>
    public static double Asin(MathAsinOptions options) => Api.Asin(new Model.MathAsinRequest(options.Value)).Value;

    /// <summary>
    /// Return the arctangent in radians.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Return the arctangent in radians.</returns>
    public static double Atan(double Value) =>
        Atan(new MathAtanOptions { Value = Value });

    /// <summary>
    /// Return the arctangent in radians.
    /// </summary>
    /// <param name="options">Return the arctangent in radians.</param>
    /// <returns>Return the arctangent in radians.</returns>
    public static double Atan(MathAtanOptions options) => Api.Atan(new Model.MathAtanRequest(options.Value)).Value;

    /// <summary>
    /// Return the four-quadrant arctangent of `y / x`.
    /// </summary>
    /// <param name="Y">The numerator (Y coordinate).</param>
    /// <param name="X">The denominator (X coordinate).</param>
    /// <returns>Return the four-quadrant arctangent of `y / x`.</returns>
    public static double Atan2(double Y, double X) =>
        Atan2(new MathAtan2Options { Y = Y, X = X });

    /// <summary>
    /// Return the four-quadrant arctangent of `y / x`.
    /// </summary>
    /// <param name="options">Return the four-quadrant arctangent of `y / x`.</param>
    /// <returns>Return the four-quadrant arctangent of `y / x`.</returns>
    public static double Atan2(MathAtan2Options options) => Api.Atan2(new Model.MathAtan2Request(options.X, options.Y)).Value;

    /// <summary>
    /// Return the center point of a 2D bounding box.
    /// </summary>
    /// <param name="Value">The input box.</param>
    /// <returns>Return the center point of a 2D bounding box.</returns>
    public static Model.Vector2 BoxCenter(Model.Box2 Value) =>
        BoxCenter(new MathBoxCenterOptions { Value = Value });

    /// <summary>
    /// Return the center point of a 2D bounding box.
    /// </summary>
    /// <param name="options">Return the center point of a 2D bounding box.</param>
    /// <returns>Return the center point of a 2D bounding box.</returns>
    public static Model.Vector2 BoxCenter(MathBoxCenterOptions options) => Api.BoxCenter(new Model.MathBoxCenterRequest(options.Value)).Value;

    /// <summary>
    /// Return whether a point lies inside or on a 2D bounding box.
    /// </summary>
    /// <param name="Point">The point to test.</param>
    /// <param name="Value">The input box.</param>
    /// <returns>Return whether a point lies inside or on a 2D bounding box.</returns>
    public static bool BoxContains(Model.Vector2 Point, Model.Box2 Value) =>
        BoxContains(new MathBoxContainsOptions { Point = Point, Value = Value });

    /// <summary>
    /// Return whether a point lies inside or on a 2D bounding box.
    /// </summary>
    /// <param name="options">Return whether a point lies inside or on a 2D bounding box.</param>
    /// <returns>Return whether a point lies inside or on a 2D bounding box.</returns>
    public static bool BoxContains(MathBoxContainsOptions options) => Api.BoxContains(new Model.MathBoxContainsRequest(options.Point, options.Value)).Value;

    /// <summary>
    /// Build a 2D bounding box from its center and size.
    /// </summary>
    /// <param name="Center">The box center.</param>
    /// <param name="Size">The box width and height.</param>
    /// <returns>Build a 2D bounding box from its center and size.</returns>
    public static Model.Box2 BoxFromCenterSize(Model.Vector2 Center, Model.Vector2 Size) =>
        BoxFromCenterSize(new MathBoxFromCenterSizeOptions { Center = Center, Size = Size });

    /// <summary>
    /// Build a 2D bounding box from its center and size.
    /// </summary>
    /// <param name="options">Build a 2D bounding box from its center and size.</param>
    /// <returns>Build a 2D bounding box from its center and size.</returns>
    public static Model.Box2 BoxFromCenterSize(MathBoxFromCenterSizeOptions options) => Api.BoxFromCenterSize(new Model.MathBoxFromCenterSizeRequest(options.Center, options.Size)).Value;

    /// <summary>
    /// Return the width and height of a 2D bounding box as a vector.
    /// </summary>
    /// <param name="Value">The input box.</param>
    /// <returns>Return the width and height of a 2D bounding box as a vector.</returns>
    public static Model.Vector2 BoxSize(Model.Box2 Value) =>
        BoxSize(new MathBoxSizeOptions { Value = Value });

    /// <summary>
    /// Return the width and height of a 2D bounding box as a vector.
    /// </summary>
    /// <param name="options">Return the width and height of a 2D bounding box as a vector.</param>
    /// <returns>Return the width and height of a 2D bounding box as a vector.</returns>
    public static Model.Vector2 BoxSize(MathBoxSizeOptions options) => Api.BoxSize(new Model.MathBoxSizeRequest(options.Value)).Value;

    /// <summary>
    /// Round up to the nearest integer.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Round up to the nearest integer.</returns>
    public static double Ceil(double Value) =>
        Ceil(new MathCeilOptions { Value = Value });

    /// <summary>
    /// Round up to the nearest integer.
    /// </summary>
    /// <param name="options">Round up to the nearest integer.</param>
    /// <returns>Round up to the nearest integer.</returns>
    public static double Ceil(MathCeilOptions options) => Api.Ceil(new Model.MathCeilRequest(options.Value)).Value;

    /// <summary>
    /// Clamp a value to the inclusive range `min..=max`.
    /// </summary>
    /// <param name="Value">The value to clamp.</param>
    /// <param name="Min">The lower bound.</param>
    /// <param name="Max">The upper bound.</param>
    /// <returns>Clamp a value to the inclusive range `min..=max`.</returns>
    public static double Clamp(double Value, double Min, double Max) =>
        Clamp(new MathClampOptions { Value = Value, Min = Min, Max = Max });

    /// <summary>
    /// Clamp a value to the inclusive range `min..=max`.
    /// </summary>
    /// <param name="options">Clamp a value to the inclusive range `min..=max`.</param>
    /// <returns>Clamp a value to the inclusive range `min..=max`.</returns>
    public static double Clamp(MathClampOptions options) => Api.Clamp(new Model.MathClampRequest(options.Max, options.Min, options.Value)).Value;

    /// <summary>
    /// Clamp a value to the interval `0.0..=1.0`.
    /// </summary>
    /// <param name="Value">The value to clamp.</param>
    /// <returns>Clamp a value to the interval `0.0..=1.0`.</returns>
    public static double Clamp01(double Value) =>
        Clamp01(new MathClamp01Options { Value = Value });

    /// <summary>
    /// Clamp a value to the interval `0.0..=1.0`.
    /// </summary>
    /// <param name="options">Clamp a value to the interval `0.0..=1.0`.</param>
    /// <returns>Clamp a value to the interval `0.0..=1.0`.</returns>
    public static double Clamp01(MathClamp01Options options) => Api.Clamp01(new Model.MathClamp01Request(options.Value)).Value;

    /// <summary>
    /// Build a color from hue/saturation/brightness/alpha components.
    /// </summary>
    /// <param name="Hue">The hue in turns.</param>
    /// <param name="Saturation">The saturation.</param>
    /// <param name="Brightness">The brightness.</param>
    /// <param name="Alpha">The alpha.</param>
    /// <returns>Build a color from hue/saturation/brightness/alpha components.</returns>
    public static Model.Color4 ColorFromHsb(double Hue, double Saturation, double Brightness, double Alpha) =>
        ColorFromHsb(new MathColorFromHsbOptions { Hue = Hue, Saturation = Saturation, Brightness = Brightness, Alpha = Alpha });

    /// <summary>
    /// Build a color from hue/saturation/brightness/alpha components.
    /// </summary>
    /// <param name="options">Build a color from hue/saturation/brightness/alpha components.</param>
    /// <returns>Build a color from hue/saturation/brightness/alpha components.</returns>
    public static Model.Color4 ColorFromHsb(MathColorFromHsbOptions options) => Api.ColorFromHsb(new Model.MathColorFromHsbRequest(options.Alpha, options.Brightness, options.Hue, options.Saturation)).Value;

    /// <summary>
    /// Build a color from an HSL vector `[h, s, l, a]`.
    /// </summary>
    /// <param name="Hsl">The hue/saturation/lightness/alpha vector.</param>
    /// <returns>Build a color from an HSL vector `[h, s, l, a]`.</returns>
    public static Model.Color4 ColorFromHsl(Model.Vector4 Hsl) =>
        ColorFromHsl(new MathColorFromHslOptions { Hsl = Hsl });

    /// <summary>
    /// Build a color from an HSL vector `[h, s, l, a]`.
    /// </summary>
    /// <param name="options">Build a color from an HSL vector `[h, s, l, a]`.</param>
    /// <returns>Build a color from an HSL vector `[h, s, l, a]`.</returns>
    public static Model.Color4 ColorFromHsl(MathColorFromHslOptions options) => Api.ColorFromHsl(new Model.MathColorFromHslRequest(options.Hsl)).Value;

    /// <summary>
    /// Linearly interpolate between two colors.
    /// </summary>
    /// <param name="A">The color at `t = 0`.</param>
    /// <param name="B">The color at `t = 1`.</param>
    /// <param name="T">The interpolation factor.</param>
    /// <returns>Linearly interpolate between two colors.</returns>
    public static Model.Color4 ColorLerp(Model.Color4 A, Model.Color4 B, double T) =>
        ColorLerp(new MathColorLerpOptions { A = A, B = B, T = T });

    /// <summary>
    /// Linearly interpolate between two colors.
    /// </summary>
    /// <param name="options">Linearly interpolate between two colors.</param>
    /// <returns>Linearly interpolate between two colors.</returns>
    public static Model.Color4 ColorLerp(MathColorLerpOptions options) => Api.ColorLerp(new Model.MathColorLerpRequest(options.A, options.B, options.T)).Value;

    /// <summary>
    /// Multiply a color RGB channels by a factor, preserving alpha.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Factor">The RGB multiplier.</param>
    /// <returns>Multiply a color RGB channels by a factor, preserving alpha.</returns>
    public static Model.Color4 ColorMultiplyRgb(Model.Color4 Color, double Factor) =>
        ColorMultiplyRgb(new MathColorMultiplyRgbOptions { Color = Color, Factor = Factor });

    /// <summary>
    /// Multiply a color RGB channels by a factor, preserving alpha.
    /// </summary>
    /// <param name="options">Multiply a color RGB channels by a factor, preserving alpha.</param>
    /// <returns>Multiply a color RGB channels by a factor, preserving alpha.</returns>
    public static Model.Color4 ColorMultiplyRgb(MathColorMultiplyRgbOptions options) => Api.ColorMultiplyRgb(new Model.MathColorMultiplyRgbRequest(options.Color, options.Factor)).Value;

    /// <summary>
    /// Return a named color from the OpenTK palette.
    /// </summary>
    /// <param name="Name">The palette color name.</param>
    /// <returns>Return a named color from the OpenTK palette.</returns>
    public static Model.Color4 ColorNamed(Model.ColorName Name) =>
        ColorNamed(new MathColorNamedOptions { Name = Name });

    /// <summary>
    /// Return a named color from the OpenTK palette.
    /// </summary>
    /// <param name="options">Return a named color from the OpenTK palette.</param>
    /// <returns>Return a named color from the OpenTK palette.</returns>
    public static Model.Color4 ColorNamed(MathColorNamedOptions options) => Api.ColorNamed(new Model.MathColorNamedRequest(options.Name)).Value;

    /// <summary>
    /// Convert a color to its HSL vector `[h, s, l, a]`.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>Convert a color to its HSL vector `[h, s, l, a]`.</returns>
    public static Model.Vector4 ColorToHsl(Model.Color4 Color) =>
        ColorToHsl(new MathColorToHslOptions { Color = Color });

    /// <summary>
    /// Convert a color to its HSL vector `[h, s, l, a]`.
    /// </summary>
    /// <param name="options">Convert a color to its HSL vector `[h, s, l, a]`.</param>
    /// <returns>Convert a color to its HSL vector `[h, s, l, a]`.</returns>
    public static Model.Vector4 ColorToHsl(MathColorToHslOptions options) => Api.ColorToHsl(new Model.MathColorToHslRequest(options.Color)).Value;

    /// <summary>
    /// Convert a color to 8-bit RGBA channels.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>Convert a color to 8-bit RGBA channels.</returns>
    public static Model.RgbaColor ColorToRgba8(Model.Color4 Color) =>
        ColorToRgba8(new MathColorToRgba8Options { Color = Color });

    /// <summary>
    /// Convert a color to 8-bit RGBA channels.
    /// </summary>
    /// <param name="options">Convert a color to 8-bit RGBA channels.</param>
    /// <returns>Convert a color to 8-bit RGBA channels.</returns>
    public static Model.RgbaColor ColorToRgba8(MathColorToRgba8Options options) => Api.ColorToRgba8(new Model.MathColorToRgba8Request(options.Color)).Value;

    /// <summary>
    /// Return the cosine of an angle in radians.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Return the cosine of an angle in radians.</returns>
    public static double Cos(double Value) =>
        Cos(new MathCosOptions { Value = Value });

    /// <summary>
    /// Return the cosine of an angle in radians.
    /// </summary>
    /// <param name="options">Return the cosine of an angle in radians.</param>
    /// <returns>Return the cosine of an angle in radians.</returns>
    public static double Cos(MathCosOptions options) => Api.Cos(new Model.MathCosRequest(options.Value)).Value;

    /// <summary>
    /// Convert radians to degrees.
    /// </summary>
    /// <param name="Radians">The angle in radians.</param>
    /// <returns>Convert radians to degrees.</returns>
    public static double Degrees(double Radians) =>
        Degrees(new MathDegreesOptions { Radians = Radians });

    /// <summary>
    /// Convert radians to degrees.
    /// </summary>
    /// <param name="options">Convert radians to degrees.</param>
    /// <returns>Convert radians to degrees.</returns>
    public static double Degrees(MathDegreesOptions options) => Api.Degrees(new Model.MathDegreesRequest(options.Radians)).Value;

    /// <summary>
    /// Return `e` raised to the value.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Return `e` raised to the value.</returns>
    public static double Exp(double Value) =>
        Exp(new MathExpOptions { Value = Value });

    /// <summary>
    /// Return `e` raised to the value.
    /// </summary>
    /// <param name="options">Return `e` raised to the value.</param>
    /// <returns>Return `e` raised to the value.</returns>
    public static double Exp(MathExpOptions options) => Api.Exp(new Model.MathExpRequest(options.Value)).Value;

    /// <summary>
    /// Round down to the nearest integer.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Round down to the nearest integer.</returns>
    public static double Floor(double Value) =>
        Floor(new MathFloorOptions { Value = Value });

    /// <summary>
    /// Round down to the nearest integer.
    /// </summary>
    /// <param name="options">Round down to the nearest integer.</param>
    /// <returns>Round down to the nearest integer.</returns>
    public static double Floor(MathFloorOptions options) => Api.Floor(new Model.MathFloorRequest(options.Value)).Value;

    /// <summary>
    /// Return the Euclidean distance from the origin to the point `(a, b)`.
    /// </summary>
    /// <param name="A">The first leg.</param>
    /// <param name="B">The second leg.</param>
    /// <returns>Return the Euclidean distance from the origin to the point `(a, b)`.</returns>
    public static double Hypot(double A, double B) =>
        Hypot(new MathHypotOptions { A = A, B = B });

    /// <summary>
    /// Return the Euclidean distance from the origin to the point `(a, b)`.
    /// </summary>
    /// <param name="options">Return the Euclidean distance from the origin to the point `(a, b)`.</param>
    /// <returns>Return the Euclidean distance from the origin to the point `(a, b)`.</returns>
    public static double Hypot(MathHypotOptions options) => Api.Hypot(new Model.MathHypotRequest(options.A, options.B)).Value;

    /// <summary>
    /// Linearly interpolate between two scalars by `t`.
    /// </summary>
    /// <param name="A">The value at `t = 0`.</param>
    /// <param name="B">The value at `t = 1`.</param>
    /// <param name="T">The interpolation factor.</param>
    /// <returns>Linearly interpolate between two scalars by `t`.</returns>
    public static double Lerp(double A, double B, double T) =>
        Lerp(new MathLerpOptions { A = A, B = B, T = T });

    /// <summary>
    /// Linearly interpolate between two scalars by `t`.
    /// </summary>
    /// <param name="options">Linearly interpolate between two scalars by `t`.</param>
    /// <returns>Linearly interpolate between two scalars by `t`.</returns>
    public static double Lerp(MathLerpOptions options) => Api.Lerp(new Model.MathLerpRequest(options.A, options.B, options.T)).Value;

    /// <summary>
    /// Return the natural logarithm.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Return the natural logarithm.</returns>
    public static double Log(double Value) =>
        Log(new MathLogOptions { Value = Value });

    /// <summary>
    /// Return the natural logarithm.
    /// </summary>
    /// <param name="options">Return the natural logarithm.</param>
    /// <returns>Return the natural logarithm.</returns>
    public static double Log(MathLogOptions options) => Api.Log(new Model.MathLogRequest(options.Value)).Value;

    /// <summary>
    /// Return the base-10 logarithm.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Return the base-10 logarithm.</returns>
    public static double Log10(double Value) =>
        Log10(new MathLog10Options { Value = Value });

    /// <summary>
    /// Return the base-10 logarithm.
    /// </summary>
    /// <param name="options">Return the base-10 logarithm.</param>
    /// <returns>Return the base-10 logarithm.</returns>
    public static double Log10(MathLog10Options options) => Api.Log10(new Model.MathLog10Request(options.Value)).Value;

    /// <summary>
    /// Return the base-2 logarithm.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Return the base-2 logarithm.</returns>
    public static double Log2(double Value) =>
        Log2(new MathLog2Options { Value = Value });

    /// <summary>
    /// Return the base-2 logarithm.
    /// </summary>
    /// <param name="options">Return the base-2 logarithm.</param>
    /// <returns>Return the base-2 logarithm.</returns>
    public static double Log2(MathLog2Options options) => Api.Log2(new Model.MathLog2Request(options.Value)).Value;

    /// <summary>
    /// Remap a value from one range to another.
    /// </summary>
    /// <param name="Value">The value to remap.</param>
    /// <param name="InMin">The input range start.</param>
    /// <param name="InMax">The input range end.</param>
    /// <param name="OutMin">The output value at `inMin`.</param>
    /// <param name="OutMax">The output value at `inMax`.</param>
    /// <returns>Remap a value from one range to another.</returns>
    public static double MapRange(double Value, double InMin, double InMax, double OutMin, double OutMax) =>
        MapRange(new MathMapRangeOptions { Value = Value, InMin = InMin, InMax = InMax, OutMin = OutMin, OutMax = OutMax });

    /// <summary>
    /// Remap a value from one range to another.
    /// </summary>
    /// <param name="options">Remap a value from one range to another.</param>
    /// <returns>Remap a value from one range to another.</returns>
    public static double MapRange(MathMapRangeOptions options) => Api.MapRange(new Model.MathMapRangeRequest(options.InMax, options.InMin, options.OutMax, options.OutMin, options.Value)).Value;

    /// <summary>
    /// Compute the determinant of a 4x4 matrix.
    /// </summary>
    /// <param name="Value">The input matrix.</param>
    /// <returns>Compute the determinant of a 4x4 matrix.</returns>
    public static double MatrixDeterminant(Model.Matrix4 Value) =>
        MatrixDeterminant(new MathMatrixDeterminantOptions { Value = Value });

    /// <summary>
    /// Compute the determinant of a 4x4 matrix.
    /// </summary>
    /// <param name="options">Compute the determinant of a 4x4 matrix.</param>
    /// <returns>Compute the determinant of a 4x4 matrix.</returns>
    public static double MatrixDeterminant(MathMatrixDeterminantOptions options) => Api.MatrixDeterminant(new Model.MathMatrixDeterminantRequest(options.Value)).Value;

    /// <summary>
    /// Build a rotation matrix from intrinsic XYZ Euler angles (radians).
    /// </summary>
    /// <param name="X">The X rotation in radians.</param>
    /// <param name="Y">The Y rotation in radians.</param>
    /// <param name="Z">The Z rotation in radians.</param>
    /// <returns>Build a rotation matrix from intrinsic XYZ Euler angles (radians).</returns>
    public static Model.Matrix4 MatrixFromEuler(double X, double Y, double Z) =>
        MatrixFromEuler(new MathMatrixFromEulerOptions { X = X, Y = Y, Z = Z });

    /// <summary>
    /// Build a rotation matrix from intrinsic XYZ Euler angles (radians).
    /// </summary>
    /// <param name="options">Build a rotation matrix from intrinsic XYZ Euler angles (radians).</param>
    /// <returns>Build a rotation matrix from intrinsic XYZ Euler angles (radians).</returns>
    public static Model.Matrix4 MatrixFromEuler(MathMatrixFromEulerOptions options) => Api.MatrixFromEuler(new Model.MathMatrixFromEulerRequest(options.X, options.Y, options.Z)).Value;

    /// <summary>
    /// Convert a quaternion to a rotation matrix.
    /// </summary>
    /// <param name="Quaternion">The quaternion to convert.</param>
    /// <returns>Convert a quaternion to a rotation matrix.</returns>
    public static Model.Matrix4 MatrixFromQuaternion(Model.Quaternion Quaternion) =>
        MatrixFromQuaternion(new MathMatrixFromQuaternionOptions { Quaternion = Quaternion });

    /// <summary>
    /// Convert a quaternion to a rotation matrix.
    /// </summary>
    /// <param name="options">Convert a quaternion to a rotation matrix.</param>
    /// <returns>Convert a quaternion to a rotation matrix.</returns>
    public static Model.Matrix4 MatrixFromQuaternion(MathMatrixFromQuaternionOptions options) => Api.MatrixFromQuaternion(new Model.MathMatrixFromQuaternionRequest(options.Quaternion)).Value;

    /// <summary>
    /// Return the 4x4 identity matrix.
    /// </summary>
    /// <returns>Return the 4x4 identity matrix.</returns>
    public static Model.Matrix4 MatrixIdentity() => Api.MatrixIdentity(new { }).Value;

    /// <summary>
    /// Build a right-handed look-at view matrix.
    /// </summary>
    /// <param name="Eye">The eye position.</param>
    /// <param name="Target">The look-at target.</param>
    /// <param name="Up">The up vector.</param>
    /// <returns>Build a right-handed look-at view matrix.</returns>
    public static Model.Matrix4 MatrixLookAt(Model.Vector3 Eye, Model.Vector3 Target, Model.Vector3 Up) =>
        MatrixLookAt(new MathMatrixLookAtOptions { Eye = Eye, Target = Target, Up = Up });

    /// <summary>
    /// Build a right-handed look-at view matrix.
    /// </summary>
    /// <param name="options">Build a right-handed look-at view matrix.</param>
    /// <returns>Build a right-handed look-at view matrix.</returns>
    public static Model.Matrix4 MatrixLookAt(MathMatrixLookAtOptions options) => Api.MatrixLookAt(new Model.MathMatrixLookAtRequest(options.Eye, options.Target, options.Up)).Value;

    /// <summary>
    /// Multiply two 4x4 matrices.
    /// </summary>
    /// <param name="A">The left matrix.</param>
    /// <param name="B">The right matrix.</param>
    /// <returns>Multiply two 4x4 matrices.</returns>
    public static Model.Matrix4 MatrixMultiply(Model.Matrix4 A, Model.Matrix4 B) =>
        MatrixMultiply(new MathMatrixMultiplyOptions { A = A, B = B });

    /// <summary>
    /// Multiply two 4x4 matrices.
    /// </summary>
    /// <param name="options">Multiply two 4x4 matrices.</param>
    /// <returns>Multiply two 4x4 matrices.</returns>
    public static Model.Matrix4 MatrixMultiply(MathMatrixMultiplyOptions options) => Api.MatrixMultiply(new Model.MathMatrixMultiplyRequest(options.A, options.B)).Value;

    /// <summary>
    /// Build a right-handed orthographic projection matrix.
    /// </summary>
    /// <param name="Left">The left clip plane.</param>
    /// <param name="Right">The right clip plane.</param>
    /// <param name="Bottom">The bottom clip plane.</param>
    /// <param name="Top">The top clip plane.</param>
    /// <param name="Near">The near clip distance.</param>
    /// <param name="Far">The far clip distance.</param>
    /// <returns>Build a right-handed orthographic projection matrix.</returns>
    public static Model.Matrix4 MatrixOrthographic(double Left, double Right, double Bottom, double Top, double Near, double Far) =>
        MatrixOrthographic(new MathMatrixOrthographicOptions { Left = Left, Right = Right, Bottom = Bottom, Top = Top, Near = Near, Far = Far });

    /// <summary>
    /// Build a right-handed orthographic projection matrix.
    /// </summary>
    /// <param name="options">Build a right-handed orthographic projection matrix.</param>
    /// <returns>Build a right-handed orthographic projection matrix.</returns>
    public static Model.Matrix4 MatrixOrthographic(MathMatrixOrthographicOptions options) => Api.MatrixOrthographic(new Model.MathMatrixOrthographicRequest(options.Bottom, options.Far, options.Left, options.Near, options.Right, options.Top)).Value;

    /// <summary>
    /// Build a right-handed perspective projection matrix.
    /// </summary>
    /// <param name="FovY">The vertical field of view in radians.</param>
    /// <param name="Aspect">The aspect ratio (width / height).</param>
    /// <param name="Near">The near clip distance.</param>
    /// <param name="Far">The far clip distance.</param>
    /// <returns>Build a right-handed perspective projection matrix.</returns>
    public static Model.Matrix4 MatrixPerspective(double FovY, double Aspect, double Near, double Far) =>
        MatrixPerspective(new MathMatrixPerspectiveOptions { FovY = FovY, Aspect = Aspect, Near = Near, Far = Far });

    /// <summary>
    /// Build a right-handed perspective projection matrix.
    /// </summary>
    /// <param name="options">Build a right-handed perspective projection matrix.</param>
    /// <returns>Build a right-handed perspective projection matrix.</returns>
    public static Model.Matrix4 MatrixPerspective(MathMatrixPerspectiveOptions options) => Api.MatrixPerspective(new Model.MathMatrixPerspectiveRequest(options.Aspect, options.Far, options.FovY, options.Near)).Value;

    /// <summary>
    /// Build a rotation matrix around the X axis (radians).
    /// </summary>
    /// <param name="Angle">The rotation angle in radians.</param>
    /// <returns>Build a rotation matrix around the X axis (radians).</returns>
    public static Model.Matrix4 MatrixRotationX(double Angle) =>
        MatrixRotationX(new MathMatrixRotationXOptions { Angle = Angle });

    /// <summary>
    /// Build a rotation matrix around the X axis (radians).
    /// </summary>
    /// <param name="options">Build a rotation matrix around the X axis (radians).</param>
    /// <returns>Build a rotation matrix around the X axis (radians).</returns>
    public static Model.Matrix4 MatrixRotationX(MathMatrixRotationXOptions options) => Api.MatrixRotationX(new Model.MathMatrixRotationXRequest(options.Angle)).Value;

    /// <summary>
    /// Build a rotation matrix around the Y axis (radians).
    /// </summary>
    /// <param name="Angle">The rotation angle in radians.</param>
    /// <returns>Build a rotation matrix around the Y axis (radians).</returns>
    public static Model.Matrix4 MatrixRotationY(double Angle) =>
        MatrixRotationY(new MathMatrixRotationYOptions { Angle = Angle });

    /// <summary>
    /// Build a rotation matrix around the Y axis (radians).
    /// </summary>
    /// <param name="options">Build a rotation matrix around the Y axis (radians).</param>
    /// <returns>Build a rotation matrix around the Y axis (radians).</returns>
    public static Model.Matrix4 MatrixRotationY(MathMatrixRotationYOptions options) => Api.MatrixRotationY(new Model.MathMatrixRotationYRequest(options.Angle)).Value;

    /// <summary>
    /// Build a rotation matrix around the Z axis (radians).
    /// </summary>
    /// <param name="Angle">The rotation angle in radians.</param>
    /// <returns>Build a rotation matrix around the Z axis (radians).</returns>
    public static Model.Matrix4 MatrixRotationZ(double Angle) =>
        MatrixRotationZ(new MathMatrixRotationZOptions { Angle = Angle });

    /// <summary>
    /// Build a rotation matrix around the Z axis (radians).
    /// </summary>
    /// <param name="options">Build a rotation matrix around the Z axis (radians).</param>
    /// <returns>Build a rotation matrix around the Z axis (radians).</returns>
    public static Model.Matrix4 MatrixRotationZ(MathMatrixRotationZOptions options) => Api.MatrixRotationZ(new Model.MathMatrixRotationZRequest(options.Angle)).Value;

    /// <summary>
    /// Build a scale matrix.
    /// </summary>
    /// <param name="Scale">The per-axis scale.</param>
    /// <returns>Build a scale matrix.</returns>
    public static Model.Matrix4 MatrixScale(Model.Vector3 Scale) =>
        MatrixScale(new MathMatrixScaleOptions { Scale = Scale });

    /// <summary>
    /// Build a scale matrix.
    /// </summary>
    /// <param name="options">Build a scale matrix.</param>
    /// <returns>Build a scale matrix.</returns>
    public static Model.Matrix4 MatrixScale(MathMatrixScaleOptions options) => Api.MatrixScale(new Model.MathMatrixScaleRequest(options.Scale)).Value;

    /// <summary>
    /// Project a 3D point through a 4x4 matrix.
    /// </summary>
    /// <param name="Matrix">The transform matrix.</param>
    /// <param name="Point">The point to transform.</param>
    /// <returns>Project a 3D point through a 4x4 matrix.</returns>
    public static Model.Vector3 MatrixTransformPoint(Model.Matrix4 Matrix, Model.Vector3 Point) =>
        MatrixTransformPoint(new MathMatrixTransformPointOptions { Matrix = Matrix, Point = Point });

    /// <summary>
    /// Project a 3D point through a 4x4 matrix.
    /// </summary>
    /// <param name="options">Project a 3D point through a 4x4 matrix.</param>
    /// <returns>Project a 3D point through a 4x4 matrix.</returns>
    public static Model.Vector3 MatrixTransformPoint(MathMatrixTransformPointOptions options) => Api.MatrixTransformPoint(new Model.MathMatrixTransformPointRequest(options.Matrix, options.Point)).Value;

    /// <summary>
    /// Transform a 4D vector by a 4x4 matrix.
    /// </summary>
    /// <param name="Matrix">The transform matrix.</param>
    /// <param name="Vector">The vector to transform.</param>
    /// <returns>Transform a 4D vector by a 4x4 matrix.</returns>
    public static Model.Vector4 MatrixTransformVector(Model.Matrix4 Matrix, Model.Vector4 Vector) =>
        MatrixTransformVector(new MathMatrixTransformVectorOptions { Matrix = Matrix, Vector = Vector });

    /// <summary>
    /// Transform a 4D vector by a 4x4 matrix.
    /// </summary>
    /// <param name="options">Transform a 4D vector by a 4x4 matrix.</param>
    /// <returns>Transform a 4D vector by a 4x4 matrix.</returns>
    public static Model.Vector4 MatrixTransformVector(MathMatrixTransformVectorOptions options) => Api.MatrixTransformVector(new Model.MathMatrixTransformVectorRequest(options.Matrix, options.Vector)).Value;

    /// <summary>
    /// Build a translation matrix.
    /// </summary>
    /// <param name="Translation">The translation vector.</param>
    /// <returns>Build a translation matrix.</returns>
    public static Model.Matrix4 MatrixTranslation(Model.Vector3 Translation) =>
        MatrixTranslation(new MathMatrixTranslationOptions { Translation = Translation });

    /// <summary>
    /// Build a translation matrix.
    /// </summary>
    /// <param name="options">Build a translation matrix.</param>
    /// <returns>Build a translation matrix.</returns>
    public static Model.Matrix4 MatrixTranslation(MathMatrixTranslationOptions options) => Api.MatrixTranslation(new Model.MathMatrixTranslationRequest(options.Translation)).Value;

    /// <summary>
    /// Transpose a 4x4 matrix.
    /// </summary>
    /// <param name="Value">The matrix to transpose.</param>
    /// <returns>Transpose a 4x4 matrix.</returns>
    public static Model.Matrix4 MatrixTranspose(Model.Matrix4 Value) =>
        MatrixTranspose(new MathMatrixTransposeOptions { Value = Value });

    /// <summary>
    /// Transpose a 4x4 matrix.
    /// </summary>
    /// <param name="options">Transpose a 4x4 matrix.</param>
    /// <returns>Transpose a 4x4 matrix.</returns>
    public static Model.Matrix4 MatrixTranspose(MathMatrixTransposeOptions options) => Api.MatrixTranspose(new Model.MathMatrixTransposeRequest(options.Value)).Value;

    /// <summary>
    /// Return the larger of two scalars.
    /// </summary>
    /// <param name="A">The first scalar operand.</param>
    /// <param name="B">The second scalar operand.</param>
    /// <returns>Return the larger of two scalars.</returns>
    public static double Max(double A, double B) =>
        Max(new MathMaxOptions { A = A, B = B });

    /// <summary>
    /// Return the larger of two scalars.
    /// </summary>
    /// <param name="options">Return the larger of two scalars.</param>
    /// <returns>Return the larger of two scalars.</returns>
    public static double Max(MathMaxOptions options) => Api.Max(new Model.MathMaxRequest(options.A, options.B)).Value;

    /// <summary>
    /// Return the smaller of two scalars.
    /// </summary>
    /// <param name="A">The first scalar operand.</param>
    /// <param name="B">The second scalar operand.</param>
    /// <returns>Return the smaller of two scalars.</returns>
    public static double Min(double A, double B) =>
        Min(new MathMinOptions { A = A, B = B });

    /// <summary>
    /// Return the smaller of two scalars.
    /// </summary>
    /// <param name="options">Return the smaller of two scalars.</param>
    /// <returns>Return the smaller of two scalars.</returns>
    public static double Min(MathMinOptions options) => Api.Min(new Model.MathMinRequest(options.A, options.B)).Value;

    /// <summary>
    /// Raise `a` to the power `b`.
    /// </summary>
    /// <param name="A">The base.</param>
    /// <param name="B">The exponent.</param>
    /// <returns>Raise `a` to the power `b`.</returns>
    public static double Pow(double A, double B) =>
        Pow(new MathPowOptions { A = A, B = B });

    /// <summary>
    /// Raise `a` to the power `b`.
    /// </summary>
    /// <param name="options">Raise `a` to the power `b`.</param>
    /// <returns>Raise `a` to the power `b`.</returns>
    public static double Pow(MathPowOptions options) => Api.Pow(new Model.MathPowRequest(options.A, options.B)).Value;

    /// <summary>
    /// Return the conjugate of a quaternion.
    /// </summary>
    /// <param name="Quaternion">The input quaternion.</param>
    /// <returns>Return the conjugate of a quaternion.</returns>
    public static Model.Quaternion QuaternionConjugate(Model.Quaternion Quaternion) =>
        QuaternionConjugate(new MathQuaternionConjugateOptions { Quaternion = Quaternion });

    /// <summary>
    /// Return the conjugate of a quaternion.
    /// </summary>
    /// <param name="options">Return the conjugate of a quaternion.</param>
    /// <returns>Return the conjugate of a quaternion.</returns>
    public static Model.Quaternion QuaternionConjugate(MathQuaternionConjugateOptions options) => Api.QuaternionConjugate(new Model.MathQuaternionConjugateRequest(options.Quaternion)).Value;

    /// <summary>
    /// Compute the dot product of two quaternions.
    /// </summary>
    /// <param name="A">The first quaternion.</param>
    /// <param name="B">The second quaternion.</param>
    /// <returns>Compute the dot product of two quaternions.</returns>
    public static double QuaternionDot(Model.Quaternion A, Model.Quaternion B) =>
        QuaternionDot(new MathQuaternionDotOptions { A = A, B = B });

    /// <summary>
    /// Compute the dot product of two quaternions.
    /// </summary>
    /// <param name="options">Compute the dot product of two quaternions.</param>
    /// <returns>Compute the dot product of two quaternions.</returns>
    public static double QuaternionDot(MathQuaternionDotOptions options) => Api.QuaternionDot(new Model.MathQuaternionDotRequest(options.A, options.B)).Value;

    /// <summary>
    /// Build a quaternion from an axis and an angle (radians).
    /// </summary>
    /// <param name="Axis">The rotation axis.</param>
    /// <param name="Angle">The rotation angle in radians.</param>
    /// <returns>Build a quaternion from an axis and an angle (radians).</returns>
    public static Model.Quaternion QuaternionFromAxisAngle(Model.Vector3 Axis, double Angle) =>
        QuaternionFromAxisAngle(new MathQuaternionFromAxisAngleOptions { Axis = Axis, Angle = Angle });

    /// <summary>
    /// Build a quaternion from an axis and an angle (radians).
    /// </summary>
    /// <param name="options">Build a quaternion from an axis and an angle (radians).</param>
    /// <returns>Build a quaternion from an axis and an angle (radians).</returns>
    public static Model.Quaternion QuaternionFromAxisAngle(MathQuaternionFromAxisAngleOptions options) => Api.QuaternionFromAxisAngle(new Model.MathQuaternionFromAxisAngleRequest(options.Angle, options.Axis)).Value;

    /// <summary>
    /// Build a quaternion from intrinsic XYZ Euler angles (radians).
    /// </summary>
    /// <param name="X">The X rotation in radians.</param>
    /// <param name="Y">The Y rotation in radians.</param>
    /// <param name="Z">The Z rotation in radians.</param>
    /// <returns>Build a quaternion from intrinsic XYZ Euler angles (radians).</returns>
    public static Model.Quaternion QuaternionFromEuler(double X, double Y, double Z) =>
        QuaternionFromEuler(new MathQuaternionFromEulerOptions { X = X, Y = Y, Z = Z });

    /// <summary>
    /// Build a quaternion from intrinsic XYZ Euler angles (radians).
    /// </summary>
    /// <param name="options">Build a quaternion from intrinsic XYZ Euler angles (radians).</param>
    /// <returns>Build a quaternion from intrinsic XYZ Euler angles (radians).</returns>
    public static Model.Quaternion QuaternionFromEuler(MathQuaternionFromEulerOptions options) => Api.QuaternionFromEuler(new Model.MathQuaternionFromEulerRequest(options.X, options.Y, options.Z)).Value;

    /// <summary>
    /// Return the identity quaternion.
    /// </summary>
    /// <returns>Return the identity quaternion.</returns>
    public static Model.Quaternion QuaternionIdentity() => Api.QuaternionIdentity(new { }).Value;

    /// <summary>
    /// Return the length of a quaternion.
    /// </summary>
    /// <param name="Quaternion">The input quaternion.</param>
    /// <returns>Return the length of a quaternion.</returns>
    public static double QuaternionLength(Model.Quaternion Quaternion) =>
        QuaternionLength(new MathQuaternionLengthOptions { Quaternion = Quaternion });

    /// <summary>
    /// Return the length of a quaternion.
    /// </summary>
    /// <param name="options">Return the length of a quaternion.</param>
    /// <returns>Return the length of a quaternion.</returns>
    public static double QuaternionLength(MathQuaternionLengthOptions options) => Api.QuaternionLength(new Model.MathQuaternionLengthRequest(options.Quaternion)).Value;

    /// <summary>
    /// Multiply two quaternions.
    /// </summary>
    /// <param name="A">The left quaternion.</param>
    /// <param name="B">The right quaternion.</param>
    /// <returns>Multiply two quaternions.</returns>
    public static Model.Quaternion QuaternionMultiply(Model.Quaternion A, Model.Quaternion B) =>
        QuaternionMultiply(new MathQuaternionMultiplyOptions { A = A, B = B });

    /// <summary>
    /// Multiply two quaternions.
    /// </summary>
    /// <param name="options">Multiply two quaternions.</param>
    /// <returns>Multiply two quaternions.</returns>
    public static Model.Quaternion QuaternionMultiply(MathQuaternionMultiplyOptions options) => Api.QuaternionMultiply(new Model.MathQuaternionMultiplyRequest(options.A, options.B)).Value;

    /// <summary>
    /// Normalize a quaternion to unit length.
    /// </summary>
    /// <param name="Quaternion">The quaternion to normalize.</param>
    /// <returns>Normalize a quaternion to unit length.</returns>
    public static Model.Quaternion QuaternionNormalize(Model.Quaternion Quaternion) =>
        QuaternionNormalize(new MathQuaternionNormalizeOptions { Quaternion = Quaternion });

    /// <summary>
    /// Normalize a quaternion to unit length.
    /// </summary>
    /// <param name="options">Normalize a quaternion to unit length.</param>
    /// <returns>Normalize a quaternion to unit length.</returns>
    public static Model.Quaternion QuaternionNormalize(MathQuaternionNormalizeOptions options) => Api.QuaternionNormalize(new Model.MathQuaternionNormalizeRequest(options.Quaternion)).Value;

    /// <summary>
    /// Rotate a 3D vector by a quaternion.
    /// </summary>
    /// <param name="Quaternion">The rotation quaternion.</param>
    /// <param name="Vector">The vector to rotate.</param>
    /// <returns>Rotate a 3D vector by a quaternion.</returns>
    public static Model.Vector3 QuaternionRotateVector(Model.Quaternion Quaternion, Model.Vector3 Vector) =>
        QuaternionRotateVector(new MathQuaternionRotateVectorOptions { Quaternion = Quaternion, Vector = Vector });

    /// <summary>
    /// Rotate a 3D vector by a quaternion.
    /// </summary>
    /// <param name="options">Rotate a 3D vector by a quaternion.</param>
    /// <returns>Rotate a 3D vector by a quaternion.</returns>
    public static Model.Vector3 QuaternionRotateVector(MathQuaternionRotateVectorOptions options) => Api.QuaternionRotateVector(new Model.MathQuaternionRotateVectorRequest(options.Quaternion, options.Vector)).Value;

    /// <summary>
    /// Spherically interpolate between two quaternions.
    /// </summary>
    /// <param name="A">The quaternion at `t = 0`.</param>
    /// <param name="B">The quaternion at `t = 1`.</param>
    /// <param name="T">The interpolation factor.</param>
    /// <returns>Spherically interpolate between two quaternions.</returns>
    public static Model.Quaternion QuaternionSlerp(Model.Quaternion A, Model.Quaternion B, double T) =>
        QuaternionSlerp(new MathQuaternionSlerpOptions { A = A, B = B, T = T });

    /// <summary>
    /// Spherically interpolate between two quaternions.
    /// </summary>
    /// <param name="options">Spherically interpolate between two quaternions.</param>
    /// <returns>Spherically interpolate between two quaternions.</returns>
    public static Model.Quaternion QuaternionSlerp(MathQuaternionSlerpOptions options) => Api.QuaternionSlerp(new Model.MathQuaternionSlerpRequest(options.A, options.B, options.T)).Value;

    /// <summary>
    /// Convert a quaternion to a rotation matrix.
    /// </summary>
    /// <param name="Quaternion">The quaternion to convert.</param>
    /// <returns>Convert a quaternion to a rotation matrix.</returns>
    public static Model.Matrix4 QuaternionToMatrix(Model.Quaternion Quaternion) =>
        QuaternionToMatrix(new MathQuaternionToMatrixOptions { Quaternion = Quaternion });

    /// <summary>
    /// Convert a quaternion to a rotation matrix.
    /// </summary>
    /// <param name="options">Convert a quaternion to a rotation matrix.</param>
    /// <returns>Convert a quaternion to a rotation matrix.</returns>
    public static Model.Matrix4 QuaternionToMatrix(MathQuaternionToMatrixOptions options) => Api.QuaternionToMatrix(new Model.MathQuaternionToMatrixRequest(options.Quaternion)).Value;

    /// <summary>
    /// Convert degrees to radians.
    /// </summary>
    /// <param name="Degrees">The angle in degrees.</param>
    /// <returns>Convert degrees to radians.</returns>
    public static double Radians(double Degrees) =>
        Radians(new MathRadiansOptions { Degrees = Degrees });

    /// <summary>
    /// Convert degrees to radians.
    /// </summary>
    /// <param name="options">Convert degrees to radians.</param>
    /// <returns>Convert degrees to radians.</returns>
    public static double Radians(MathRadiansOptions options) => Api.Radians(new Model.MathRadiansRequest(options.Degrees)).Value;

    /// <summary>
    /// Round to the nearest integer.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Round to the nearest integer.</returns>
    public static double Round(double Value) =>
        Round(new MathRoundOptions { Value = Value });

    /// <summary>
    /// Round to the nearest integer.
    /// </summary>
    /// <param name="options">Round to the nearest integer.</param>
    /// <returns>Round to the nearest integer.</returns>
    public static double Round(MathRoundOptions options) => Api.Round(new Model.MathRoundRequest(options.Value)).Value;

    /// <summary>
    /// Round a value to the requested number of decimal digits.
    /// </summary>
    /// <param name="Value">The value to round.</param>
    /// <param name="Digits">The number of decimal places.</param>
    /// <returns>Round a value to the requested number of decimal digits.</returns>
    public static double RoundTo(double Value, int Digits) =>
        RoundTo(new MathRoundToOptions { Value = Value, Digits = Digits });

    /// <summary>
    /// Round a value to the requested number of decimal digits.
    /// </summary>
    /// <param name="options">Round a value to the requested number of decimal digits.</param>
    /// <returns>Round a value to the requested number of decimal digits.</returns>
    public static double RoundTo(MathRoundToOptions options) => Api.RoundTo(new Model.MathRoundToRequest(options.Digits, options.Value)).Value;

    /// <summary>
    /// Return the sign of a value (`-1`, `0` or `1`).
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Return the sign of a value (`-1`, `0` or `1`).</returns>
    public static double Sign(double Value) =>
        Sign(new MathSignOptions { Value = Value });

    /// <summary>
    /// Return the sign of a value (`-1`, `0` or `1`).
    /// </summary>
    /// <param name="options">Return the sign of a value (`-1`, `0` or `1`).</param>
    /// <returns>Return the sign of a value (`-1`, `0` or `1`).</returns>
    public static double Sign(MathSignOptions options) => Api.Sign(new Model.MathSignRequest(options.Value)).Value;

    /// <summary>
    /// Return the sine of an angle in radians.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Return the sine of an angle in radians.</returns>
    public static double Sin(double Value) =>
        Sin(new MathSinOptions { Value = Value });

    /// <summary>
    /// Return the sine of an angle in radians.
    /// </summary>
    /// <param name="options">Return the sine of an angle in radians.</param>
    /// <returns>Return the sine of an angle in radians.</returns>
    public static double Sin(MathSinOptions options) => Api.Sin(new Model.MathSinRequest(options.Value)).Value;

    /// <summary>
    /// Evaluate a smooth Hermite interpolation between two edges.
    /// </summary>
    /// <param name="Edge0">The lower edge.</param>
    /// <param name="Edge1">The upper edge.</param>
    /// <param name="X">The sample point.</param>
    /// <returns>Evaluate a smooth Hermite interpolation between two edges.</returns>
    public static double Smoothstep(double Edge0, double Edge1, double X) =>
        Smoothstep(new MathSmoothstepOptions { Edge0 = Edge0, Edge1 = Edge1, X = X });

    /// <summary>
    /// Evaluate a smooth Hermite interpolation between two edges.
    /// </summary>
    /// <param name="options">Evaluate a smooth Hermite interpolation between two edges.</param>
    /// <returns>Evaluate a smooth Hermite interpolation between two edges.</returns>
    public static double Smoothstep(MathSmoothstepOptions options) => Api.Smoothstep(new Model.MathSmoothstepRequest(options.Edge0, options.Edge1, options.X)).Value;

    /// <summary>
    /// Return the square root.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Return the square root.</returns>
    public static double Sqrt(double Value) =>
        Sqrt(new MathSqrtOptions { Value = Value });

    /// <summary>
    /// Return the square root.
    /// </summary>
    /// <param name="options">Return the square root.</param>
    /// <returns>Return the square root.</returns>
    public static double Sqrt(MathSqrtOptions options) => Api.Sqrt(new Model.MathSqrtRequest(options.Value)).Value;

    /// <summary>
    /// Return the tangent of an angle in radians.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Return the tangent of an angle in radians.</returns>
    public static double Tan(double Value) =>
        Tan(new MathTanOptions { Value = Value });

    /// <summary>
    /// Return the tangent of an angle in radians.
    /// </summary>
    /// <param name="options">Return the tangent of an angle in radians.</param>
    /// <returns>Return the tangent of an angle in radians.</returns>
    public static double Tan(MathTanOptions options) => Api.Tan(new Model.MathTanRequest(options.Value)).Value;

    /// <summary>
    /// Truncate toward zero.
    /// </summary>
    /// <param name="Value">The scalar operand.</param>
    /// <returns>Truncate toward zero.</returns>
    public static double Trunc(double Value) =>
        Trunc(new MathTruncOptions { Value = Value });

    /// <summary>
    /// Truncate toward zero.
    /// </summary>
    /// <param name="options">Truncate toward zero.</param>
    /// <returns>Truncate toward zero.</returns>
    public static double Trunc(MathTruncOptions options) => Api.Trunc(new Model.MathTruncRequest(options.Value)).Value;

    /// <summary>
    /// Add two 2D vectors.
    /// </summary>
    /// <param name="A">The first 2D vector.</param>
    /// <param name="B">The second 2D vector.</param>
    /// <returns>Add two 2D vectors.</returns>
    public static Model.Vector2 Vec2Add(Model.Vector2 A, Model.Vector2 B) =>
        Vec2Add(new MathVec2AddOptions { A = A, B = B });

    /// <summary>
    /// Add two 2D vectors.
    /// </summary>
    /// <param name="options">Add two 2D vectors.</param>
    /// <returns>Add two 2D vectors.</returns>
    public static Model.Vector2 Vec2Add(MathVec2AddOptions options) => Api.Vec2Add(new Model.MathVec2AddRequest(options.A, options.B)).Value;

    /// <summary>
    /// Return the distance between two 2D vectors.
    /// </summary>
    /// <param name="A">The first 2D vector.</param>
    /// <param name="B">The second 2D vector.</param>
    /// <returns>Return the distance between two 2D vectors.</returns>
    public static Model.Vector2 Vec2Distance(Model.Vector2 A, Model.Vector2 B) =>
        Vec2Distance(new MathVec2DistanceOptions { A = A, B = B });

    /// <summary>
    /// Return the distance between two 2D vectors.
    /// </summary>
    /// <param name="options">Return the distance between two 2D vectors.</param>
    /// <returns>Return the distance between two 2D vectors.</returns>
    public static Model.Vector2 Vec2Distance(MathVec2DistanceOptions options) => Api.Vec2Distance(new Model.MathVec2DistanceRequest(options.A, options.B)).Value;

    /// <summary>
    /// Compute the dot product of two 2D vectors.
    /// </summary>
    /// <param name="A">The first 2D vector.</param>
    /// <param name="B">The second 2D vector.</param>
    /// <returns>Compute the dot product of two 2D vectors.</returns>
    public static Model.Vector2 Vec2Dot(Model.Vector2 A, Model.Vector2 B) =>
        Vec2Dot(new MathVec2DotOptions { A = A, B = B });

    /// <summary>
    /// Compute the dot product of two 2D vectors.
    /// </summary>
    /// <param name="options">Compute the dot product of two 2D vectors.</param>
    /// <returns>Compute the dot product of two 2D vectors.</returns>
    public static Model.Vector2 Vec2Dot(MathVec2DotOptions options) => Api.Vec2Dot(new Model.MathVec2DotRequest(options.A, options.B)).Value;

    /// <summary>
    /// Return the length of a 2D vector.
    /// </summary>
    /// <param name="Value">The input vector.</param>
    /// <returns>Return the length of a 2D vector.</returns>
    public static Model.Vector2 Vec2Length(Model.Vector2 Value) =>
        Vec2Length(new MathVec2LengthOptions { Value = Value });

    /// <summary>
    /// Return the length of a 2D vector.
    /// </summary>
    /// <param name="options">Return the length of a 2D vector.</param>
    /// <returns>Return the length of a 2D vector.</returns>
    public static Model.Vector2 Vec2Length(MathVec2LengthOptions options) => Api.Vec2Length(new Model.MathVec2LengthRequest(options.Value)).Value;

    /// <summary>
    /// Return the squared length of a 2D vector.
    /// </summary>
    /// <param name="Value">The input vector.</param>
    /// <returns>Return the squared length of a 2D vector.</returns>
    public static Model.Vector2 Vec2LengthSquared(Model.Vector2 Value) =>
        Vec2LengthSquared(new MathVec2LengthSquaredOptions { Value = Value });

    /// <summary>
    /// Return the squared length of a 2D vector.
    /// </summary>
    /// <param name="options">Return the squared length of a 2D vector.</param>
    /// <returns>Return the squared length of a 2D vector.</returns>
    public static Model.Vector2 Vec2LengthSquared(MathVec2LengthSquaredOptions options) => Api.Vec2LengthSquared(new Model.MathVec2LengthSquaredRequest(options.Value)).Value;

    /// <summary>
    /// Linearly interpolate between two 2D vectors.
    /// </summary>
    /// <param name="A">The vector at `t = 0`.</param>
    /// <param name="B">The vector at `t = 1`.</param>
    /// <param name="T">The interpolation factor.</param>
    /// <returns>Linearly interpolate between two 2D vectors.</returns>
    public static Model.Vector2 Vec2Lerp(Model.Vector2 A, Model.Vector2 B, double T) =>
        Vec2Lerp(new MathVec2LerpOptions { A = A, B = B, T = T });

    /// <summary>
    /// Linearly interpolate between two 2D vectors.
    /// </summary>
    /// <param name="options">Linearly interpolate between two 2D vectors.</param>
    /// <returns>Linearly interpolate between two 2D vectors.</returns>
    public static Model.Vector2 Vec2Lerp(MathVec2LerpOptions options) => Api.Vec2Lerp(new Model.MathVec2LerpRequest(options.A, options.B, options.T)).Value;

    /// <summary>
    /// Return the component-wise maximum of two 2D vectors.
    /// </summary>
    /// <param name="A">The first 2D vector.</param>
    /// <param name="B">The second 2D vector.</param>
    /// <returns>Return the component-wise maximum of two 2D vectors.</returns>
    public static Model.Vector2 Vec2Max(Model.Vector2 A, Model.Vector2 B) =>
        Vec2Max(new MathVec2MaxOptions { A = A, B = B });

    /// <summary>
    /// Return the component-wise maximum of two 2D vectors.
    /// </summary>
    /// <param name="options">Return the component-wise maximum of two 2D vectors.</param>
    /// <returns>Return the component-wise maximum of two 2D vectors.</returns>
    public static Model.Vector2 Vec2Max(MathVec2MaxOptions options) => Api.Vec2Max(new Model.MathVec2MaxRequest(options.A, options.B)).Value;

    /// <summary>
    /// Return the component-wise minimum of two 2D vectors.
    /// </summary>
    /// <param name="A">The first 2D vector.</param>
    /// <param name="B">The second 2D vector.</param>
    /// <returns>Return the component-wise minimum of two 2D vectors.</returns>
    public static Model.Vector2 Vec2Min(Model.Vector2 A, Model.Vector2 B) =>
        Vec2Min(new MathVec2MinOptions { A = A, B = B });

    /// <summary>
    /// Return the component-wise minimum of two 2D vectors.
    /// </summary>
    /// <param name="options">Return the component-wise minimum of two 2D vectors.</param>
    /// <returns>Return the component-wise minimum of two 2D vectors.</returns>
    public static Model.Vector2 Vec2Min(MathVec2MinOptions options) => Api.Vec2Min(new Model.MathVec2MinRequest(options.A, options.B)).Value;

    /// <summary>
    /// Multiply two 2D vectors component-wise.
    /// </summary>
    /// <param name="A">The first 2D vector.</param>
    /// <param name="B">The second 2D vector.</param>
    /// <returns>Multiply two 2D vectors component-wise.</returns>
    public static Model.Vector2 Vec2Multiply(Model.Vector2 A, Model.Vector2 B) =>
        Vec2Multiply(new MathVec2MultiplyOptions { A = A, B = B });

    /// <summary>
    /// Multiply two 2D vectors component-wise.
    /// </summary>
    /// <param name="options">Multiply two 2D vectors component-wise.</param>
    /// <returns>Multiply two 2D vectors component-wise.</returns>
    public static Model.Vector2 Vec2Multiply(MathVec2MultiplyOptions options) => Api.Vec2Multiply(new Model.MathVec2MultiplyRequest(options.A, options.B)).Value;

    /// <summary>
    /// Negate a 2D vector.
    /// </summary>
    /// <param name="Value">The vector to negate.</param>
    /// <returns>Negate a 2D vector.</returns>
    public static Model.Vector2 Vec2Negate(Model.Vector2 Value) =>
        Vec2Negate(new MathVec2NegateOptions { Value = Value });

    /// <summary>
    /// Negate a 2D vector.
    /// </summary>
    /// <param name="options">Negate a 2D vector.</param>
    /// <returns>Negate a 2D vector.</returns>
    public static Model.Vector2 Vec2Negate(MathVec2NegateOptions options) => Api.Vec2Negate(new Model.MathVec2NegateRequest(options.Value)).Value;

    /// <summary>
    /// Normalize a 2D vector to unit length.
    /// </summary>
    /// <param name="Value">The vector to normalize.</param>
    /// <returns>Normalize a 2D vector to unit length.</returns>
    public static Model.Vector2 Vec2Normalize(Model.Vector2 Value) =>
        Vec2Normalize(new MathVec2NormalizeOptions { Value = Value });

    /// <summary>
    /// Normalize a 2D vector to unit length.
    /// </summary>
    /// <param name="options">Normalize a 2D vector to unit length.</param>
    /// <returns>Normalize a 2D vector to unit length.</returns>
    public static Model.Vector2 Vec2Normalize(MathVec2NormalizeOptions options) => Api.Vec2Normalize(new Model.MathVec2NormalizeRequest(options.Value)).Value;

    /// <summary>
    /// Return a 2D vector rotated 90 degrees counter-clockwise.
    /// </summary>
    /// <param name="Value">The input vector.</param>
    /// <returns>Return a 2D vector rotated 90 degrees counter-clockwise.</returns>
    public static Model.Vector2 Vec2Perpendicular(Model.Vector2 Value) =>
        Vec2Perpendicular(new MathVec2PerpendicularOptions { Value = Value });

    /// <summary>
    /// Return a 2D vector rotated 90 degrees counter-clockwise.
    /// </summary>
    /// <param name="options">Return a 2D vector rotated 90 degrees counter-clockwise.</param>
    /// <returns>Return a 2D vector rotated 90 degrees counter-clockwise.</returns>
    public static Model.Vector2 Vec2Perpendicular(MathVec2PerpendicularOptions options) => Api.Vec2Perpendicular(new Model.MathVec2PerpendicularRequest(options.Value)).Value;

    /// <summary>
    /// Reflect a 2D vector about a normal.
    /// </summary>
    /// <param name="Vector">The vector to reflect.</param>
    /// <param name="Normal">The reflection normal.</param>
    /// <returns>Reflect a 2D vector about a normal.</returns>
    public static Model.Vector2 Vec2Reflect(Model.Vector2 Vector, Model.Vector2 Normal) =>
        Vec2Reflect(new MathVec2ReflectOptions { Vector = Vector, Normal = Normal });

    /// <summary>
    /// Reflect a 2D vector about a normal.
    /// </summary>
    /// <param name="options">Reflect a 2D vector about a normal.</param>
    /// <returns>Reflect a 2D vector about a normal.</returns>
    public static Model.Vector2 Vec2Reflect(MathVec2ReflectOptions options) => Api.Vec2Reflect(new Model.MathVec2ReflectRequest(options.Normal, options.Vector)).Value;

    /// <summary>
    /// Scale a 2D vector by a scalar.
    /// </summary>
    /// <param name="Value">The vector to scale.</param>
    /// <param name="Factor">The scale factor.</param>
    /// <returns>Scale a 2D vector by a scalar.</returns>
    public static Model.Vector2 Vec2Scale(Model.Vector2 Value, double Factor) =>
        Vec2Scale(new MathVec2ScaleOptions { Value = Value, Factor = Factor });

    /// <summary>
    /// Scale a 2D vector by a scalar.
    /// </summary>
    /// <param name="options">Scale a 2D vector by a scalar.</param>
    /// <returns>Scale a 2D vector by a scalar.</returns>
    public static Model.Vector2 Vec2Scale(MathVec2ScaleOptions options) => Api.Vec2Scale(new Model.MathVec2ScaleRequest(options.Factor, options.Value)).Value;

    /// <summary>
    /// Subtract two 2D vectors.
    /// </summary>
    /// <param name="A">The first 2D vector.</param>
    /// <param name="B">The second 2D vector.</param>
    /// <returns>Subtract two 2D vectors.</returns>
    public static Model.Vector2 Vec2Subtract(Model.Vector2 A, Model.Vector2 B) =>
        Vec2Subtract(new MathVec2SubtractOptions { A = A, B = B });

    /// <summary>
    /// Subtract two 2D vectors.
    /// </summary>
    /// <param name="options">Subtract two 2D vectors.</param>
    /// <returns>Subtract two 2D vectors.</returns>
    public static Model.Vector2 Vec2Subtract(MathVec2SubtractOptions options) => Api.Vec2Subtract(new Model.MathVec2SubtractRequest(options.A, options.B)).Value;

    /// <summary>
    /// Add two 3D vectors.
    /// </summary>
    /// <param name="A">The first 3D vector.</param>
    /// <param name="B">The second 3D vector.</param>
    /// <returns>Add two 3D vectors.</returns>
    public static Model.Vector3 Vec3Add(Model.Vector3 A, Model.Vector3 B) =>
        Vec3Add(new MathVec3AddOptions { A = A, B = B });

    /// <summary>
    /// Add two 3D vectors.
    /// </summary>
    /// <param name="options">Add two 3D vectors.</param>
    /// <returns>Add two 3D vectors.</returns>
    public static Model.Vector3 Vec3Add(MathVec3AddOptions options) => Api.Vec3Add(new Model.MathVec3AddRequest(options.A, options.B)).Value;

    /// <summary>
    /// Compute the cross product of two 3D vectors.
    /// </summary>
    /// <param name="A">The first 3D vector.</param>
    /// <param name="B">The second 3D vector.</param>
    /// <returns>Compute the cross product of two 3D vectors.</returns>
    public static Model.Vector3 Vec3Cross(Model.Vector3 A, Model.Vector3 B) =>
        Vec3Cross(new MathVec3CrossOptions { A = A, B = B });

    /// <summary>
    /// Compute the cross product of two 3D vectors.
    /// </summary>
    /// <param name="options">Compute the cross product of two 3D vectors.</param>
    /// <returns>Compute the cross product of two 3D vectors.</returns>
    public static Model.Vector3 Vec3Cross(MathVec3CrossOptions options) => Api.Vec3Cross(new Model.MathVec3CrossRequest(options.A, options.B)).Value;

    /// <summary>
    /// Compute the dot product of two 3D vectors.
    /// </summary>
    /// <param name="A">The first 3D vector.</param>
    /// <param name="B">The second 3D vector.</param>
    /// <returns>Compute the dot product of two 3D vectors.</returns>
    public static Model.Vector3 Vec3Dot(Model.Vector3 A, Model.Vector3 B) =>
        Vec3Dot(new MathVec3DotOptions { A = A, B = B });

    /// <summary>
    /// Compute the dot product of two 3D vectors.
    /// </summary>
    /// <param name="options">Compute the dot product of two 3D vectors.</param>
    /// <returns>Compute the dot product of two 3D vectors.</returns>
    public static Model.Vector3 Vec3Dot(MathVec3DotOptions options) => Api.Vec3Dot(new Model.MathVec3DotRequest(options.A, options.B)).Value;

    /// <summary>
    /// Return the length of a 3D vector.
    /// </summary>
    /// <param name="Value">The input vector.</param>
    /// <returns>Return the length of a 3D vector.</returns>
    public static Model.Vector3 Vec3Length(Model.Vector3 Value) =>
        Vec3Length(new MathVec3LengthOptions { Value = Value });

    /// <summary>
    /// Return the length of a 3D vector.
    /// </summary>
    /// <param name="options">Return the length of a 3D vector.</param>
    /// <returns>Return the length of a 3D vector.</returns>
    public static Model.Vector3 Vec3Length(MathVec3LengthOptions options) => Api.Vec3Length(new Model.MathVec3LengthRequest(options.Value)).Value;

    /// <summary>
    /// Linearly interpolate between two 3D vectors.
    /// </summary>
    /// <param name="A">The vector at `t = 0`.</param>
    /// <param name="B">The vector at `t = 1`.</param>
    /// <param name="T">The interpolation factor.</param>
    /// <returns>Linearly interpolate between two 3D vectors.</returns>
    public static Model.Vector3 Vec3Lerp(Model.Vector3 A, Model.Vector3 B, double T) =>
        Vec3Lerp(new MathVec3LerpOptions { A = A, B = B, T = T });

    /// <summary>
    /// Linearly interpolate between two 3D vectors.
    /// </summary>
    /// <param name="options">Linearly interpolate between two 3D vectors.</param>
    /// <returns>Linearly interpolate between two 3D vectors.</returns>
    public static Model.Vector3 Vec3Lerp(MathVec3LerpOptions options) => Api.Vec3Lerp(new Model.MathVec3LerpRequest(options.A, options.B, options.T)).Value;

    /// <summary>
    /// Multiply two 3D vectors component-wise.
    /// </summary>
    /// <param name="A">The first 3D vector.</param>
    /// <param name="B">The second 3D vector.</param>
    /// <returns>Multiply two 3D vectors component-wise.</returns>
    public static Model.Vector3 Vec3Multiply(Model.Vector3 A, Model.Vector3 B) =>
        Vec3Multiply(new MathVec3MultiplyOptions { A = A, B = B });

    /// <summary>
    /// Multiply two 3D vectors component-wise.
    /// </summary>
    /// <param name="options">Multiply two 3D vectors component-wise.</param>
    /// <returns>Multiply two 3D vectors component-wise.</returns>
    public static Model.Vector3 Vec3Multiply(MathVec3MultiplyOptions options) => Api.Vec3Multiply(new Model.MathVec3MultiplyRequest(options.A, options.B)).Value;

    /// <summary>
    /// Negate a 3D vector.
    /// </summary>
    /// <param name="Value">The vector to negate.</param>
    /// <returns>Negate a 3D vector.</returns>
    public static Model.Vector3 Vec3Negate(Model.Vector3 Value) =>
        Vec3Negate(new MathVec3NegateOptions { Value = Value });

    /// <summary>
    /// Negate a 3D vector.
    /// </summary>
    /// <param name="options">Negate a 3D vector.</param>
    /// <returns>Negate a 3D vector.</returns>
    public static Model.Vector3 Vec3Negate(MathVec3NegateOptions options) => Api.Vec3Negate(new Model.MathVec3NegateRequest(options.Value)).Value;

    /// <summary>
    /// Normalize a 3D vector to unit length.
    /// </summary>
    /// <param name="Value">The vector to normalize.</param>
    /// <returns>Normalize a 3D vector to unit length.</returns>
    public static Model.Vector3 Vec3Normalize(Model.Vector3 Value) =>
        Vec3Normalize(new MathVec3NormalizeOptions { Value = Value });

    /// <summary>
    /// Normalize a 3D vector to unit length.
    /// </summary>
    /// <param name="options">Normalize a 3D vector to unit length.</param>
    /// <returns>Normalize a 3D vector to unit length.</returns>
    public static Model.Vector3 Vec3Normalize(MathVec3NormalizeOptions options) => Api.Vec3Normalize(new Model.MathVec3NormalizeRequest(options.Value)).Value;

    /// <summary>
    /// Scale a 3D vector by a scalar.
    /// </summary>
    /// <param name="Value">The vector to scale.</param>
    /// <param name="Factor">The scale factor.</param>
    /// <returns>Scale a 3D vector by a scalar.</returns>
    public static Model.Vector3 Vec3Scale(Model.Vector3 Value, double Factor) =>
        Vec3Scale(new MathVec3ScaleOptions { Value = Value, Factor = Factor });

    /// <summary>
    /// Scale a 3D vector by a scalar.
    /// </summary>
    /// <param name="options">Scale a 3D vector by a scalar.</param>
    /// <returns>Scale a 3D vector by a scalar.</returns>
    public static Model.Vector3 Vec3Scale(MathVec3ScaleOptions options) => Api.Vec3Scale(new Model.MathVec3ScaleRequest(options.Factor, options.Value)).Value;

    /// <summary>
    /// Subtract two 3D vectors.
    /// </summary>
    /// <param name="A">The first 3D vector.</param>
    /// <param name="B">The second 3D vector.</param>
    /// <returns>Subtract two 3D vectors.</returns>
    public static Model.Vector3 Vec3Subtract(Model.Vector3 A, Model.Vector3 B) =>
        Vec3Subtract(new MathVec3SubtractOptions { A = A, B = B });

    /// <summary>
    /// Subtract two 3D vectors.
    /// </summary>
    /// <param name="options">Subtract two 3D vectors.</param>
    /// <returns>Subtract two 3D vectors.</returns>
    public static Model.Vector3 Vec3Subtract(MathVec3SubtractOptions options) => Api.Vec3Subtract(new Model.MathVec3SubtractRequest(options.A, options.B)).Value;

    /// <summary>
    /// Return the XY components of a 3D vector.
    /// </summary>
    /// <param name="Value">The input vector.</param>
    /// <returns>Return the XY components of a 3D vector.</returns>
    public static Model.Vector3 Vec3Xy(Model.Vector3 Value) =>
        Vec3Xy(new MathVec3XyOptions { Value = Value });

    /// <summary>
    /// Return the XY components of a 3D vector.
    /// </summary>
    /// <param name="options">Return the XY components of a 3D vector.</param>
    /// <returns>Return the XY components of a 3D vector.</returns>
    public static Model.Vector3 Vec3Xy(MathVec3XyOptions options) => Api.Vec3Xy(new Model.MathVec3XyRequest(options.Value)).Value;

    /// <summary>
    /// Add two 4D vectors.
    /// </summary>
    /// <param name="A">The first 4D vector.</param>
    /// <param name="B">The second 4D vector.</param>
    /// <returns>Add two 4D vectors.</returns>
    public static Model.Vector4 Vec4Add(Model.Vector4 A, Model.Vector4 B) =>
        Vec4Add(new MathVec4AddOptions { A = A, B = B });

    /// <summary>
    /// Add two 4D vectors.
    /// </summary>
    /// <param name="options">Add two 4D vectors.</param>
    /// <returns>Add two 4D vectors.</returns>
    public static Model.Vector4 Vec4Add(MathVec4AddOptions options) => Api.Vec4Add(new Model.MathVec4AddRequest(options.A, options.B)).Value;

    /// <summary>
    /// Compute the dot product of two 4D vectors.
    /// </summary>
    /// <param name="A">The first 4D vector.</param>
    /// <param name="B">The second 4D vector.</param>
    /// <returns>Compute the dot product of two 4D vectors.</returns>
    public static Model.Vector4 Vec4Dot(Model.Vector4 A, Model.Vector4 B) =>
        Vec4Dot(new MathVec4DotOptions { A = A, B = B });

    /// <summary>
    /// Compute the dot product of two 4D vectors.
    /// </summary>
    /// <param name="options">Compute the dot product of two 4D vectors.</param>
    /// <returns>Compute the dot product of two 4D vectors.</returns>
    public static Model.Vector4 Vec4Dot(MathVec4DotOptions options) => Api.Vec4Dot(new Model.MathVec4DotRequest(options.A, options.B)).Value;

    /// <summary>
    /// Return the length of a 4D vector.
    /// </summary>
    /// <param name="Value">The input vector.</param>
    /// <returns>Return the length of a 4D vector.</returns>
    public static Model.Vector4 Vec4Length(Model.Vector4 Value) =>
        Vec4Length(new MathVec4LengthOptions { Value = Value });

    /// <summary>
    /// Return the length of a 4D vector.
    /// </summary>
    /// <param name="options">Return the length of a 4D vector.</param>
    /// <returns>Return the length of a 4D vector.</returns>
    public static Model.Vector4 Vec4Length(MathVec4LengthOptions options) => Api.Vec4Length(new Model.MathVec4LengthRequest(options.Value)).Value;

    /// <summary>
    /// Normalize a 4D vector to unit length.
    /// </summary>
    /// <param name="Value">The vector to normalize.</param>
    /// <returns>Normalize a 4D vector to unit length.</returns>
    public static Model.Vector4 Vec4Normalize(Model.Vector4 Value) =>
        Vec4Normalize(new MathVec4NormalizeOptions { Value = Value });

    /// <summary>
    /// Normalize a 4D vector to unit length.
    /// </summary>
    /// <param name="options">Normalize a 4D vector to unit length.</param>
    /// <returns>Normalize a 4D vector to unit length.</returns>
    public static Model.Vector4 Vec4Normalize(MathVec4NormalizeOptions options) => Api.Vec4Normalize(new Model.MathVec4NormalizeRequest(options.Value)).Value;

    /// <summary>
    /// Scale a 4D vector by a scalar.
    /// </summary>
    /// <param name="Value">The vector to scale.</param>
    /// <param name="Factor">The scale factor.</param>
    /// <returns>Scale a 4D vector by a scalar.</returns>
    public static Model.Vector4 Vec4Scale(Model.Vector4 Value, double Factor) =>
        Vec4Scale(new MathVec4ScaleOptions { Value = Value, Factor = Factor });

    /// <summary>
    /// Scale a 4D vector by a scalar.
    /// </summary>
    /// <param name="options">Scale a 4D vector by a scalar.</param>
    /// <returns>Scale a 4D vector by a scalar.</returns>
    public static Model.Vector4 Vec4Scale(MathVec4ScaleOptions options) => Api.Vec4Scale(new Model.MathVec4ScaleRequest(options.Factor, options.Value)).Value;

    /// <summary>
    /// Subtract two 4D vectors.
    /// </summary>
    /// <param name="A">The first 4D vector.</param>
    /// <param name="B">The second 4D vector.</param>
    /// <returns>Subtract two 4D vectors.</returns>
    public static Model.Vector4 Vec4Subtract(Model.Vector4 A, Model.Vector4 B) =>
        Vec4Subtract(new MathVec4SubtractOptions { A = A, B = B });

    /// <summary>
    /// Subtract two 4D vectors.
    /// </summary>
    /// <param name="options">Subtract two 4D vectors.</param>
    /// <returns>Subtract two 4D vectors.</returns>
    public static Model.Vector4 Vec4Subtract(MathVec4SubtractOptions options) => Api.Vec4Subtract(new Model.MathVec4SubtractRequest(options.A, options.B)).Value;
}
