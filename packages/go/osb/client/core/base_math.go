package core

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// mathBase is the stateless generated base client for Math.
type mathBase struct{}

// api returns the generated Math service bound to the shared stateless native bridge.
func (c mathBase) api() *osb.MathService {
	return osb.StatelessAPI().MathAPI
}

// DEGREES_TO_RADIANS: The multiplier converting degrees to radians (PI / 180).
func (c mathBase) DEGREES_TO_RADIANS() float64 {
	return 0.017453292519943295
}

// E: Euler's number, the base of the natural logarithm.
func (c mathBase) E() float64 {
	return 2.718281828459045
}

// PI: The ratio of a circle's circumference to its diameter.
func (c mathBase) PI() float64 {
	return 3.141592653589793
}

// PI_OVER_2: A right angle in radians (PI / 2).
func (c mathBase) PI_OVER_2() float64 {
	return 1.5707963267948966
}

// RADIANS_TO_DEGREES: The multiplier converting radians to degrees (180 / PI).
func (c mathBase) RADIANS_TO_DEGREES() float64 {
	return 57.29577951308232
}

// TWO_PI: A full turn in radians (2 * PI).
func (c mathBase) TWO_PI() float64 {
	return 6.283185307179586
}

// Abs: Return the absolute value.
//
// ctx: The request context.
// options: Return the absolute value.
//
// returns: Return the absolute value.
func (c mathBase) Abs(ctx context.Context, options osbClient.MathAbsOptions) (float64, *http.Response, error) {
	body := osb.NewMathAbsRequest(options.Value)
	value, resp, err := c.api().Abs(ctx).MathAbsRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Acos: Return the arccosine in radians.
//
// ctx: The request context.
// options: Return the arccosine in radians.
//
// returns: Return the arccosine in radians.
func (c mathBase) Acos(ctx context.Context, options osbClient.MathAcosOptions) (float64, *http.Response, error) {
	body := osb.NewMathAcosRequest(options.Value)
	value, resp, err := c.api().Acos(ctx).MathAcosRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Asin: Return the arcsine in radians.
//
// ctx: The request context.
// options: Return the arcsine in radians.
//
// returns: Return the arcsine in radians.
func (c mathBase) Asin(ctx context.Context, options osbClient.MathAsinOptions) (float64, *http.Response, error) {
	body := osb.NewMathAsinRequest(options.Value)
	value, resp, err := c.api().Asin(ctx).MathAsinRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Atan: Return the arctangent in radians.
//
// ctx: The request context.
// options: Return the arctangent in radians.
//
// returns: Return the arctangent in radians.
func (c mathBase) Atan(ctx context.Context, options osbClient.MathAtanOptions) (float64, *http.Response, error) {
	body := osb.NewMathAtanRequest(options.Value)
	value, resp, err := c.api().Atan(ctx).MathAtanRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Atan2: Return the four-quadrant arctangent of `y / x`.
//
// ctx: The request context.
// options: Return the four-quadrant arctangent of `y / x`.
//
// returns: Return the four-quadrant arctangent of `y / x`.
func (c mathBase) Atan2(ctx context.Context, options osbClient.MathAtan2Options) (float64, *http.Response, error) {
	body := osb.NewMathAtan2Request(options.X, options.Y)
	value, resp, err := c.api().Atan2(ctx).MathAtan2Request(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Ceil: Round up to the nearest integer.
//
// ctx: The request context.
// options: Round up to the nearest integer.
//
// returns: Round up to the nearest integer.
func (c mathBase) Ceil(ctx context.Context, options osbClient.MathCeilOptions) (float64, *http.Response, error) {
	body := osb.NewMathCeilRequest(options.Value)
	value, resp, err := c.api().Ceil(ctx).MathCeilRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Clamp: Clamp a value to the inclusive range `min..=max`.
//
// ctx: The request context.
// options: Clamp a value to the inclusive range `min..=max`.
//
// returns: Clamp a value to the inclusive range `min..=max`.
func (c mathBase) Clamp(ctx context.Context, options osbClient.MathClampOptions) (float64, *http.Response, error) {
	body := osb.NewMathClampRequest(options.Max, options.Min, options.Value)
	value, resp, err := c.api().Clamp(ctx).MathClampRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Clamp01: Clamp a value to the interval `0.0..=1.0`.
//
// ctx: The request context.
// options: Clamp a value to the interval `0.0..=1.0`.
//
// returns: Clamp a value to the interval `0.0..=1.0`.
func (c mathBase) Clamp01(ctx context.Context, options osbClient.MathClamp01Options) (float64, *http.Response, error) {
	body := osb.NewMathClamp01Request(options.Value)
	value, resp, err := c.api().Clamp01(ctx).MathClamp01Request(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Cos: Return the cosine of an angle in radians.
//
// ctx: The request context.
// options: Return the cosine of an angle in radians.
//
// returns: Return the cosine of an angle in radians.
func (c mathBase) Cos(ctx context.Context, options osbClient.MathCosOptions) (float64, *http.Response, error) {
	body := osb.NewMathCosRequest(options.Value)
	value, resp, err := c.api().Cos(ctx).MathCosRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Degrees: Convert radians to degrees.
//
// ctx: The request context.
// options: Convert radians to degrees.
//
// returns: Convert radians to degrees.
func (c mathBase) Degrees(ctx context.Context, options osbClient.MathDegreesOptions) (float64, *http.Response, error) {
	body := osb.NewMathDegreesRequest(options.Radians)
	value, resp, err := c.api().Degrees(ctx).MathDegreesRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Exp: Return `e` raised to the value.
//
// ctx: The request context.
// options: Return `e` raised to the value.
//
// returns: Return `e` raised to the value.
func (c mathBase) Exp(ctx context.Context, options osbClient.MathExpOptions) (float64, *http.Response, error) {
	body := osb.NewMathExpRequest(options.Value)
	value, resp, err := c.api().Exp(ctx).MathExpRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Floor: Round down to the nearest integer.
//
// ctx: The request context.
// options: Round down to the nearest integer.
//
// returns: Round down to the nearest integer.
func (c mathBase) Floor(ctx context.Context, options osbClient.MathFloorOptions) (float64, *http.Response, error) {
	body := osb.NewMathFloorRequest(options.Value)
	value, resp, err := c.api().Floor(ctx).MathFloorRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Hypot: Return the Euclidean distance from the origin to the point `(a, b)`.
//
// ctx: The request context.
// options: Return the Euclidean distance from the origin to the point `(a, b)`.
//
// returns: Return the Euclidean distance from the origin to the point `(a, b)`.
func (c mathBase) Hypot(ctx context.Context, options osbClient.MathHypotOptions) (float64, *http.Response, error) {
	body := osb.NewMathHypotRequest(options.A, options.B)
	value, resp, err := c.api().Hypot(ctx).MathHypotRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Lerp: Linearly interpolate between two scalars by `t`.
//
// ctx: The request context.
// options: Linearly interpolate between two scalars by `t`.
//
// returns: Linearly interpolate between two scalars by `t`.
func (c mathBase) Lerp(ctx context.Context, options osbClient.MathLerpOptions) (float64, *http.Response, error) {
	body := osb.NewMathLerpRequest(options.A, options.B, options.T)
	value, resp, err := c.api().Lerp(ctx).MathLerpRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Log: Return the natural logarithm.
//
// ctx: The request context.
// options: Return the natural logarithm.
//
// returns: Return the natural logarithm.
func (c mathBase) Log(ctx context.Context, options osbClient.MathLogOptions) (float64, *http.Response, error) {
	body := osb.NewMathLogRequest(options.Value)
	value, resp, err := c.api().Log(ctx).MathLogRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Log10: Return the base-10 logarithm.
//
// ctx: The request context.
// options: Return the base-10 logarithm.
//
// returns: Return the base-10 logarithm.
func (c mathBase) Log10(ctx context.Context, options osbClient.MathLog10Options) (float64, *http.Response, error) {
	body := osb.NewMathLog10Request(options.Value)
	value, resp, err := c.api().Log10(ctx).MathLog10Request(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Log2: Return the base-2 logarithm.
//
// ctx: The request context.
// options: Return the base-2 logarithm.
//
// returns: Return the base-2 logarithm.
func (c mathBase) Log2(ctx context.Context, options osbClient.MathLog2Options) (float64, *http.Response, error) {
	body := osb.NewMathLog2Request(options.Value)
	value, resp, err := c.api().Log2(ctx).MathLog2Request(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// MapRange: Remap a value from one range to another.
//
// ctx: The request context.
// options: Remap a value from one range to another.
//
// returns: Remap a value from one range to another.
func (c mathBase) MapRange(ctx context.Context, options osbClient.MathMapRangeOptions) (float64, *http.Response, error) {
	body := osb.NewMathMapRangeRequest(options.InMax, options.InMin, options.OutMax, options.OutMin, options.Value)
	value, resp, err := c.api().MapRange(ctx).MathMapRangeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Max: Return the larger of two scalars.
//
// ctx: The request context.
// options: Return the larger of two scalars.
//
// returns: Return the larger of two scalars.
func (c mathBase) Max(ctx context.Context, options osbClient.MathMaxOptions) (float64, *http.Response, error) {
	body := osb.NewMathMaxRequest(options.A, options.B)
	value, resp, err := c.api().Max(ctx).MathMaxRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Min: Return the smaller of two scalars.
//
// ctx: The request context.
// options: Return the smaller of two scalars.
//
// returns: Return the smaller of two scalars.
func (c mathBase) Min(ctx context.Context, options osbClient.MathMinOptions) (float64, *http.Response, error) {
	body := osb.NewMathMinRequest(options.A, options.B)
	value, resp, err := c.api().Min(ctx).MathMinRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Pow: Raise `a` to the power `b`.
//
// ctx: The request context.
// options: Raise `a` to the power `b`.
//
// returns: Raise `a` to the power `b`.
func (c mathBase) Pow(ctx context.Context, options osbClient.MathPowOptions) (float64, *http.Response, error) {
	body := osb.NewMathPowRequest(options.A, options.B)
	value, resp, err := c.api().Pow(ctx).MathPowRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Radians: Convert degrees to radians.
//
// ctx: The request context.
// options: Convert degrees to radians.
//
// returns: Convert degrees to radians.
func (c mathBase) Radians(ctx context.Context, options osbClient.MathRadiansOptions) (float64, *http.Response, error) {
	body := osb.NewMathRadiansRequest(options.Degrees)
	value, resp, err := c.api().Radians(ctx).MathRadiansRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Round: Round to the nearest integer.
//
// ctx: The request context.
// options: Round to the nearest integer.
//
// returns: Round to the nearest integer.
func (c mathBase) Round(ctx context.Context, options osbClient.MathRoundOptions) (float64, *http.Response, error) {
	body := osb.NewMathRoundRequest(options.Value)
	value, resp, err := c.api().Round(ctx).MathRoundRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RoundTo: Round a value to the requested number of decimal digits.
//
// ctx: The request context.
// options: Round a value to the requested number of decimal digits.
//
// returns: Round a value to the requested number of decimal digits.
func (c mathBase) RoundTo(ctx context.Context, options osbClient.MathRoundToOptions) (float64, *http.Response, error) {
	body := osb.NewMathRoundToRequest(options.Digits, options.Value)
	value, resp, err := c.api().RoundTo(ctx).MathRoundToRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Sign: Return the sign of a value (`-1`, `0` or `1`).
//
// ctx: The request context.
// options: Return the sign of a value (`-1`, `0` or `1`).
//
// returns: Return the sign of a value (`-1`, `0` or `1`).
func (c mathBase) Sign(ctx context.Context, options osbClient.MathSignOptions) (float64, *http.Response, error) {
	body := osb.NewMathSignRequest(options.Value)
	value, resp, err := c.api().Sign(ctx).MathSignRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Sin: Return the sine of an angle in radians.
//
// ctx: The request context.
// options: Return the sine of an angle in radians.
//
// returns: Return the sine of an angle in radians.
func (c mathBase) Sin(ctx context.Context, options osbClient.MathSinOptions) (float64, *http.Response, error) {
	body := osb.NewMathSinRequest(options.Value)
	value, resp, err := c.api().Sin(ctx).MathSinRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Smoothstep: Evaluate a smooth Hermite interpolation between two edges.
//
// ctx: The request context.
// options: Evaluate a smooth Hermite interpolation between two edges.
//
// returns: Evaluate a smooth Hermite interpolation between two edges.
func (c mathBase) Smoothstep(ctx context.Context, options osbClient.MathSmoothstepOptions) (float64, *http.Response, error) {
	body := osb.NewMathSmoothstepRequest(options.Edge0, options.Edge1, options.X)
	value, resp, err := c.api().Smoothstep(ctx).MathSmoothstepRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Sqrt: Return the square root.
//
// ctx: The request context.
// options: Return the square root.
//
// returns: Return the square root.
func (c mathBase) Sqrt(ctx context.Context, options osbClient.MathSqrtOptions) (float64, *http.Response, error) {
	body := osb.NewMathSqrtRequest(options.Value)
	value, resp, err := c.api().Sqrt(ctx).MathSqrtRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Tan: Return the tangent of an angle in radians.
//
// ctx: The request context.
// options: Return the tangent of an angle in radians.
//
// returns: Return the tangent of an angle in radians.
func (c mathBase) Tan(ctx context.Context, options osbClient.MathTanOptions) (float64, *http.Response, error) {
	body := osb.NewMathTanRequest(options.Value)
	value, resp, err := c.api().Tan(ctx).MathTanRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Trunc: Truncate toward zero.
//
// ctx: The request context.
// options: Truncate toward zero.
//
// returns: Truncate toward zero.
func (c mathBase) Trunc(ctx context.Context, options osbClient.MathTruncOptions) (float64, *http.Response, error) {
	body := osb.NewMathTruncRequest(options.Value)
	value, resp, err := c.api().Trunc(ctx).MathTruncRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}
