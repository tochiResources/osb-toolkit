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

// BoxCenter: Return the center point of a 2D bounding box.
//
// ctx: The request context.
// options: Return the center point of a 2D bounding box.
//
// returns: Return the center point of a 2D bounding box.
func (c mathBase) BoxCenter(ctx context.Context, options osbClient.MathBoxCenterOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathBoxCenterRequest(options.Value)
	value, resp, err := c.api().BoxCenter(ctx).MathBoxCenterRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// BoxContains: Return whether a point lies inside or on a 2D bounding box.
//
// ctx: The request context.
// options: Return whether a point lies inside or on a 2D bounding box.
//
// returns: Return whether a point lies inside or on a 2D bounding box.
func (c mathBase) BoxContains(ctx context.Context, options osbClient.MathBoxContainsOptions) (bool, *http.Response, error) {
	body := osb.NewMathBoxContainsRequest(options.Point, options.Value)
	value, resp, err := c.api().BoxContains(ctx).MathBoxContainsRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// BoxFromCenterSize: Build a 2D bounding box from its center and size.
//
// ctx: The request context.
// options: Build a 2D bounding box from its center and size.
//
// returns: Build a 2D bounding box from its center and size.
func (c mathBase) BoxFromCenterSize(ctx context.Context, options osbClient.MathBoxFromCenterSizeOptions) (*osb.Box2, *http.Response, error) {
	body := osb.NewMathBoxFromCenterSizeRequest(options.Center, options.Size)
	value, resp, err := c.api().BoxFromCenterSize(ctx).MathBoxFromCenterSizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// BoxSize: Return the width and height of a 2D bounding box as a vector.
//
// ctx: The request context.
// options: Return the width and height of a 2D bounding box as a vector.
//
// returns: Return the width and height of a 2D bounding box as a vector.
func (c mathBase) BoxSize(ctx context.Context, options osbClient.MathBoxSizeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathBoxSizeRequest(options.Value)
	value, resp, err := c.api().BoxSize(ctx).MathBoxSizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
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

// ColorFromHsb: Build a color from hue/saturation/brightness/alpha components.
//
// ctx: The request context.
// options: Build a color from hue/saturation/brightness/alpha components.
//
// returns: Build a color from hue/saturation/brightness/alpha components.
func (c mathBase) ColorFromHsb(ctx context.Context, options osbClient.MathColorFromHsbOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewMathColorFromHsbRequest(options.Alpha, options.Brightness, options.Hue, options.Saturation)
	value, resp, err := c.api().ColorFromHsb(ctx).MathColorFromHsbRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ColorFromHsl: Build a color from an HSL vector `[h, s, l, a]`.
//
// ctx: The request context.
// options: Build a color from an HSL vector `[h, s, l, a]`.
//
// returns: Build a color from an HSL vector `[h, s, l, a]`.
func (c mathBase) ColorFromHsl(ctx context.Context, options osbClient.MathColorFromHslOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewMathColorFromHslRequest(options.Hsl)
	value, resp, err := c.api().ColorFromHsl(ctx).MathColorFromHslRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ColorLerp: Linearly interpolate between two colors.
//
// ctx: The request context.
// options: Linearly interpolate between two colors.
//
// returns: Linearly interpolate between two colors.
func (c mathBase) ColorLerp(ctx context.Context, options osbClient.MathColorLerpOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewMathColorLerpRequest(options.A, options.B, options.T)
	value, resp, err := c.api().ColorLerp(ctx).MathColorLerpRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ColorMultiplyRgb: Multiply a color RGB channels by a factor, preserving alpha.
//
// ctx: The request context.
// options: Multiply a color RGB channels by a factor, preserving alpha.
//
// returns: Multiply a color RGB channels by a factor, preserving alpha.
func (c mathBase) ColorMultiplyRgb(ctx context.Context, options osbClient.MathColorMultiplyRgbOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewMathColorMultiplyRgbRequest(options.Color, options.Factor)
	value, resp, err := c.api().ColorMultiplyRgb(ctx).MathColorMultiplyRgbRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ColorNamed: Return a named color from the OpenTK palette.
//
// ctx: The request context.
// options: Return a named color from the OpenTK palette.
//
// returns: Return a named color from the OpenTK palette.
func (c mathBase) ColorNamed(ctx context.Context, options osbClient.MathColorNamedOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewMathColorNamedRequest(options.Name)
	value, resp, err := c.api().ColorNamed(ctx).MathColorNamedRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ColorToHsl: Convert a color to its HSL vector `[h, s, l, a]`.
//
// ctx: The request context.
// options: Convert a color to its HSL vector `[h, s, l, a]`.
//
// returns: Convert a color to its HSL vector `[h, s, l, a]`.
func (c mathBase) ColorToHsl(ctx context.Context, options osbClient.MathColorToHslOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewMathColorToHslRequest(options.Color)
	value, resp, err := c.api().ColorToHsl(ctx).MathColorToHslRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ColorToRgba8: Convert a color to 8-bit RGBA channels.
//
// ctx: The request context.
// options: Convert a color to 8-bit RGBA channels.
//
// returns: Convert a color to 8-bit RGBA channels.
func (c mathBase) ColorToRgba8(ctx context.Context, options osbClient.MathColorToRgba8Options) (*osb.RgbaColor, *http.Response, error) {
	body := osb.NewMathColorToRgba8Request(options.Color)
	value, resp, err := c.api().ColorToRgba8(ctx).MathColorToRgba8Request(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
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

// MatrixDeterminant: Compute the determinant of a 4x4 matrix.
//
// ctx: The request context.
// options: Compute the determinant of a 4x4 matrix.
//
// returns: Compute the determinant of a 4x4 matrix.
func (c mathBase) MatrixDeterminant(ctx context.Context, options osbClient.MathMatrixDeterminantOptions) (float64, *http.Response, error) {
	body := osb.NewMathMatrixDeterminantRequest(options.Value)
	value, resp, err := c.api().MatrixDeterminant(ctx).MathMatrixDeterminantRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// MatrixFromEuler: Build a rotation matrix from intrinsic XYZ Euler angles (radians).
//
// ctx: The request context.
// options: Build a rotation matrix from intrinsic XYZ Euler angles (radians).
//
// returns: Build a rotation matrix from intrinsic XYZ Euler angles (radians).
func (c mathBase) MatrixFromEuler(ctx context.Context, options osbClient.MathMatrixFromEulerOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMathMatrixFromEulerRequest(options.X, options.Y, options.Z)
	value, resp, err := c.api().MatrixFromEuler(ctx).MathMatrixFromEulerRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MatrixFromQuaternion: Convert a quaternion to a rotation matrix.
//
// ctx: The request context.
// options: Convert a quaternion to a rotation matrix.
//
// returns: Convert a quaternion to a rotation matrix.
func (c mathBase) MatrixFromQuaternion(ctx context.Context, options osbClient.MathMatrixFromQuaternionOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMathMatrixFromQuaternionRequest(options.Quaternion)
	value, resp, err := c.api().MatrixFromQuaternion(ctx).MathMatrixFromQuaternionRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MatrixIdentity: Return the 4x4 identity matrix.
//
// ctx: The request context.
//
// returns: Return the 4x4 identity matrix.
func (c mathBase) MatrixIdentity(ctx context.Context) (*osb.Matrix4, *http.Response, error) {
	body := map[string]interface{}{}
	value, resp, err := c.api().MatrixIdentity(ctx).Body(body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MatrixLookAt: Build a right-handed look-at view matrix.
//
// ctx: The request context.
// options: Build a right-handed look-at view matrix.
//
// returns: Build a right-handed look-at view matrix.
func (c mathBase) MatrixLookAt(ctx context.Context, options osbClient.MathMatrixLookAtOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMathMatrixLookAtRequest(options.Eye, options.Target, options.Up)
	value, resp, err := c.api().MatrixLookAt(ctx).MathMatrixLookAtRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MatrixMultiply: Multiply two 4x4 matrices.
//
// ctx: The request context.
// options: Multiply two 4x4 matrices.
//
// returns: Multiply two 4x4 matrices.
func (c mathBase) MatrixMultiply(ctx context.Context, options osbClient.MathMatrixMultiplyOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMathMatrixMultiplyRequest(options.A, options.B)
	value, resp, err := c.api().MatrixMultiply(ctx).MathMatrixMultiplyRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MatrixOrthographic: Build a right-handed orthographic projection matrix.
//
// ctx: The request context.
// options: Build a right-handed orthographic projection matrix.
//
// returns: Build a right-handed orthographic projection matrix.
func (c mathBase) MatrixOrthographic(ctx context.Context, options osbClient.MathMatrixOrthographicOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMathMatrixOrthographicRequest(options.Bottom, options.Far, options.Left, options.Near, options.Right, options.Top)
	value, resp, err := c.api().MatrixOrthographic(ctx).MathMatrixOrthographicRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MatrixPerspective: Build a right-handed perspective projection matrix.
//
// ctx: The request context.
// options: Build a right-handed perspective projection matrix.
//
// returns: Build a right-handed perspective projection matrix.
func (c mathBase) MatrixPerspective(ctx context.Context, options osbClient.MathMatrixPerspectiveOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMathMatrixPerspectiveRequest(options.Aspect, options.Far, options.FovY, options.Near)
	value, resp, err := c.api().MatrixPerspective(ctx).MathMatrixPerspectiveRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MatrixRotationX: Build a rotation matrix around the X axis (radians).
//
// ctx: The request context.
// options: Build a rotation matrix around the X axis (radians).
//
// returns: Build a rotation matrix around the X axis (radians).
func (c mathBase) MatrixRotationX(ctx context.Context, options osbClient.MathMatrixRotationXOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMathMatrixRotationXRequest(options.Angle)
	value, resp, err := c.api().MatrixRotationX(ctx).MathMatrixRotationXRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MatrixRotationY: Build a rotation matrix around the Y axis (radians).
//
// ctx: The request context.
// options: Build a rotation matrix around the Y axis (radians).
//
// returns: Build a rotation matrix around the Y axis (radians).
func (c mathBase) MatrixRotationY(ctx context.Context, options osbClient.MathMatrixRotationYOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMathMatrixRotationYRequest(options.Angle)
	value, resp, err := c.api().MatrixRotationY(ctx).MathMatrixRotationYRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MatrixRotationZ: Build a rotation matrix around the Z axis (radians).
//
// ctx: The request context.
// options: Build a rotation matrix around the Z axis (radians).
//
// returns: Build a rotation matrix around the Z axis (radians).
func (c mathBase) MatrixRotationZ(ctx context.Context, options osbClient.MathMatrixRotationZOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMathMatrixRotationZRequest(options.Angle)
	value, resp, err := c.api().MatrixRotationZ(ctx).MathMatrixRotationZRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MatrixScale: Build a scale matrix.
//
// ctx: The request context.
// options: Build a scale matrix.
//
// returns: Build a scale matrix.
func (c mathBase) MatrixScale(ctx context.Context, options osbClient.MathMatrixScaleOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMathMatrixScaleRequest(options.Scale)
	value, resp, err := c.api().MatrixScale(ctx).MathMatrixScaleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MatrixTransformPoint: Project a 3D point through a 4x4 matrix.
//
// ctx: The request context.
// options: Project a 3D point through a 4x4 matrix.
//
// returns: Project a 3D point through a 4x4 matrix.
func (c mathBase) MatrixTransformPoint(ctx context.Context, options osbClient.MathMatrixTransformPointOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewMathMatrixTransformPointRequest(options.Matrix, options.Point)
	value, resp, err := c.api().MatrixTransformPoint(ctx).MathMatrixTransformPointRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MatrixTransformVector: Transform a 4D vector by a 4x4 matrix.
//
// ctx: The request context.
// options: Transform a 4D vector by a 4x4 matrix.
//
// returns: Transform a 4D vector by a 4x4 matrix.
func (c mathBase) MatrixTransformVector(ctx context.Context, options osbClient.MathMatrixTransformVectorOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewMathMatrixTransformVectorRequest(options.Matrix, options.Vector)
	value, resp, err := c.api().MatrixTransformVector(ctx).MathMatrixTransformVectorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MatrixTranslation: Build a translation matrix.
//
// ctx: The request context.
// options: Build a translation matrix.
//
// returns: Build a translation matrix.
func (c mathBase) MatrixTranslation(ctx context.Context, options osbClient.MathMatrixTranslationOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMathMatrixTranslationRequest(options.Translation)
	value, resp, err := c.api().MatrixTranslation(ctx).MathMatrixTranslationRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MatrixTranspose: Transpose a 4x4 matrix.
//
// ctx: The request context.
// options: Transpose a 4x4 matrix.
//
// returns: Transpose a 4x4 matrix.
func (c mathBase) MatrixTranspose(ctx context.Context, options osbClient.MathMatrixTransposeOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMathMatrixTransposeRequest(options.Value)
	value, resp, err := c.api().MatrixTranspose(ctx).MathMatrixTransposeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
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

// QuaternionConjugate: Return the conjugate of a quaternion.
//
// ctx: The request context.
// options: Return the conjugate of a quaternion.
//
// returns: Return the conjugate of a quaternion.
func (c mathBase) QuaternionConjugate(ctx context.Context, options osbClient.MathQuaternionConjugateOptions) (*osb.Quaternion, *http.Response, error) {
	body := osb.NewMathQuaternionConjugateRequest(options.Quaternion)
	value, resp, err := c.api().QuaternionConjugate(ctx).MathQuaternionConjugateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// QuaternionDot: Compute the dot product of two quaternions.
//
// ctx: The request context.
// options: Compute the dot product of two quaternions.
//
// returns: Compute the dot product of two quaternions.
func (c mathBase) QuaternionDot(ctx context.Context, options osbClient.MathQuaternionDotOptions) (float64, *http.Response, error) {
	body := osb.NewMathQuaternionDotRequest(options.A, options.B)
	value, resp, err := c.api().QuaternionDot(ctx).MathQuaternionDotRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// QuaternionFromAxisAngle: Build a quaternion from an axis and an angle (radians).
//
// ctx: The request context.
// options: Build a quaternion from an axis and an angle (radians).
//
// returns: Build a quaternion from an axis and an angle (radians).
func (c mathBase) QuaternionFromAxisAngle(ctx context.Context, options osbClient.MathQuaternionFromAxisAngleOptions) (*osb.Quaternion, *http.Response, error) {
	body := osb.NewMathQuaternionFromAxisAngleRequest(options.Angle, options.Axis)
	value, resp, err := c.api().QuaternionFromAxisAngle(ctx).MathQuaternionFromAxisAngleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// QuaternionFromEuler: Build a quaternion from intrinsic XYZ Euler angles (radians).
//
// ctx: The request context.
// options: Build a quaternion from intrinsic XYZ Euler angles (radians).
//
// returns: Build a quaternion from intrinsic XYZ Euler angles (radians).
func (c mathBase) QuaternionFromEuler(ctx context.Context, options osbClient.MathQuaternionFromEulerOptions) (*osb.Quaternion, *http.Response, error) {
	body := osb.NewMathQuaternionFromEulerRequest(options.X, options.Y, options.Z)
	value, resp, err := c.api().QuaternionFromEuler(ctx).MathQuaternionFromEulerRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// QuaternionIdentity: Return the identity quaternion.
//
// ctx: The request context.
//
// returns: Return the identity quaternion.
func (c mathBase) QuaternionIdentity(ctx context.Context) (*osb.Quaternion, *http.Response, error) {
	body := map[string]interface{}{}
	value, resp, err := c.api().QuaternionIdentity(ctx).Body(body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// QuaternionLength: Return the length of a quaternion.
//
// ctx: The request context.
// options: Return the length of a quaternion.
//
// returns: Return the length of a quaternion.
func (c mathBase) QuaternionLength(ctx context.Context, options osbClient.MathQuaternionLengthOptions) (float64, *http.Response, error) {
	body := osb.NewMathQuaternionLengthRequest(options.Quaternion)
	value, resp, err := c.api().QuaternionLength(ctx).MathQuaternionLengthRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// QuaternionMultiply: Multiply two quaternions.
//
// ctx: The request context.
// options: Multiply two quaternions.
//
// returns: Multiply two quaternions.
func (c mathBase) QuaternionMultiply(ctx context.Context, options osbClient.MathQuaternionMultiplyOptions) (*osb.Quaternion, *http.Response, error) {
	body := osb.NewMathQuaternionMultiplyRequest(options.A, options.B)
	value, resp, err := c.api().QuaternionMultiply(ctx).MathQuaternionMultiplyRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// QuaternionNormalize: Normalize a quaternion to unit length.
//
// ctx: The request context.
// options: Normalize a quaternion to unit length.
//
// returns: Normalize a quaternion to unit length.
func (c mathBase) QuaternionNormalize(ctx context.Context, options osbClient.MathQuaternionNormalizeOptions) (*osb.Quaternion, *http.Response, error) {
	body := osb.NewMathQuaternionNormalizeRequest(options.Quaternion)
	value, resp, err := c.api().QuaternionNormalize(ctx).MathQuaternionNormalizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// QuaternionRotateVector: Rotate a 3D vector by a quaternion.
//
// ctx: The request context.
// options: Rotate a 3D vector by a quaternion.
//
// returns: Rotate a 3D vector by a quaternion.
func (c mathBase) QuaternionRotateVector(ctx context.Context, options osbClient.MathQuaternionRotateVectorOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewMathQuaternionRotateVectorRequest(options.Quaternion, options.Vector)
	value, resp, err := c.api().QuaternionRotateVector(ctx).MathQuaternionRotateVectorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// QuaternionSlerp: Spherically interpolate between two quaternions.
//
// ctx: The request context.
// options: Spherically interpolate between two quaternions.
//
// returns: Spherically interpolate between two quaternions.
func (c mathBase) QuaternionSlerp(ctx context.Context, options osbClient.MathQuaternionSlerpOptions) (*osb.Quaternion, *http.Response, error) {
	body := osb.NewMathQuaternionSlerpRequest(options.A, options.B, options.T)
	value, resp, err := c.api().QuaternionSlerp(ctx).MathQuaternionSlerpRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// QuaternionToMatrix: Convert a quaternion to a rotation matrix.
//
// ctx: The request context.
// options: Convert a quaternion to a rotation matrix.
//
// returns: Convert a quaternion to a rotation matrix.
func (c mathBase) QuaternionToMatrix(ctx context.Context, options osbClient.MathQuaternionToMatrixOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMathQuaternionToMatrixRequest(options.Quaternion)
	value, resp, err := c.api().QuaternionToMatrix(ctx).MathQuaternionToMatrixRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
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

// Vec2Add: Add two 2D vectors.
//
// ctx: The request context.
// options: Add two 2D vectors.
//
// returns: Add two 2D vectors.
func (c mathBase) Vec2Add(ctx context.Context, options osbClient.MathVec2AddOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2AddRequest(options.A, options.B)
	value, resp, err := c.api().Vec2Add(ctx).MathVec2AddRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec2Distance: Return the distance between two 2D vectors.
//
// ctx: The request context.
// options: Return the distance between two 2D vectors.
//
// returns: Return the distance between two 2D vectors.
func (c mathBase) Vec2Distance(ctx context.Context, options osbClient.MathVec2DistanceOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2DistanceRequest(options.A, options.B)
	value, resp, err := c.api().Vec2Distance(ctx).MathVec2DistanceRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec2Dot: Compute the dot product of two 2D vectors.
//
// ctx: The request context.
// options: Compute the dot product of two 2D vectors.
//
// returns: Compute the dot product of two 2D vectors.
func (c mathBase) Vec2Dot(ctx context.Context, options osbClient.MathVec2DotOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2DotRequest(options.A, options.B)
	value, resp, err := c.api().Vec2Dot(ctx).MathVec2DotRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec2Length: Return the length of a 2D vector.
//
// ctx: The request context.
// options: Return the length of a 2D vector.
//
// returns: Return the length of a 2D vector.
func (c mathBase) Vec2Length(ctx context.Context, options osbClient.MathVec2LengthOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2LengthRequest(options.Value)
	value, resp, err := c.api().Vec2Length(ctx).MathVec2LengthRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec2LengthSquared: Return the squared length of a 2D vector.
//
// ctx: The request context.
// options: Return the squared length of a 2D vector.
//
// returns: Return the squared length of a 2D vector.
func (c mathBase) Vec2LengthSquared(ctx context.Context, options osbClient.MathVec2LengthSquaredOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2LengthSquaredRequest(options.Value)
	value, resp, err := c.api().Vec2LengthSquared(ctx).MathVec2LengthSquaredRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec2Lerp: Linearly interpolate between two 2D vectors.
//
// ctx: The request context.
// options: Linearly interpolate between two 2D vectors.
//
// returns: Linearly interpolate between two 2D vectors.
func (c mathBase) Vec2Lerp(ctx context.Context, options osbClient.MathVec2LerpOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2LerpRequest(options.A, options.B, options.T)
	value, resp, err := c.api().Vec2Lerp(ctx).MathVec2LerpRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec2Max: Return the component-wise maximum of two 2D vectors.
//
// ctx: The request context.
// options: Return the component-wise maximum of two 2D vectors.
//
// returns: Return the component-wise maximum of two 2D vectors.
func (c mathBase) Vec2Max(ctx context.Context, options osbClient.MathVec2MaxOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2MaxRequest(options.A, options.B)
	value, resp, err := c.api().Vec2Max(ctx).MathVec2MaxRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec2Min: Return the component-wise minimum of two 2D vectors.
//
// ctx: The request context.
// options: Return the component-wise minimum of two 2D vectors.
//
// returns: Return the component-wise minimum of two 2D vectors.
func (c mathBase) Vec2Min(ctx context.Context, options osbClient.MathVec2MinOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2MinRequest(options.A, options.B)
	value, resp, err := c.api().Vec2Min(ctx).MathVec2MinRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec2Multiply: Multiply two 2D vectors component-wise.
//
// ctx: The request context.
// options: Multiply two 2D vectors component-wise.
//
// returns: Multiply two 2D vectors component-wise.
func (c mathBase) Vec2Multiply(ctx context.Context, options osbClient.MathVec2MultiplyOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2MultiplyRequest(options.A, options.B)
	value, resp, err := c.api().Vec2Multiply(ctx).MathVec2MultiplyRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec2Negate: Negate a 2D vector.
//
// ctx: The request context.
// options: Negate a 2D vector.
//
// returns: Negate a 2D vector.
func (c mathBase) Vec2Negate(ctx context.Context, options osbClient.MathVec2NegateOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2NegateRequest(options.Value)
	value, resp, err := c.api().Vec2Negate(ctx).MathVec2NegateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec2Normalize: Normalize a 2D vector to unit length.
//
// ctx: The request context.
// options: Normalize a 2D vector to unit length.
//
// returns: Normalize a 2D vector to unit length.
func (c mathBase) Vec2Normalize(ctx context.Context, options osbClient.MathVec2NormalizeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2NormalizeRequest(options.Value)
	value, resp, err := c.api().Vec2Normalize(ctx).MathVec2NormalizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec2Perpendicular: Return a 2D vector rotated 90 degrees counter-clockwise.
//
// ctx: The request context.
// options: Return a 2D vector rotated 90 degrees counter-clockwise.
//
// returns: Return a 2D vector rotated 90 degrees counter-clockwise.
func (c mathBase) Vec2Perpendicular(ctx context.Context, options osbClient.MathVec2PerpendicularOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2PerpendicularRequest(options.Value)
	value, resp, err := c.api().Vec2Perpendicular(ctx).MathVec2PerpendicularRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec2Reflect: Reflect a 2D vector about a normal.
//
// ctx: The request context.
// options: Reflect a 2D vector about a normal.
//
// returns: Reflect a 2D vector about a normal.
func (c mathBase) Vec2Reflect(ctx context.Context, options osbClient.MathVec2ReflectOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2ReflectRequest(options.Normal, options.Vector)
	value, resp, err := c.api().Vec2Reflect(ctx).MathVec2ReflectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec2Scale: Scale a 2D vector by a scalar.
//
// ctx: The request context.
// options: Scale a 2D vector by a scalar.
//
// returns: Scale a 2D vector by a scalar.
func (c mathBase) Vec2Scale(ctx context.Context, options osbClient.MathVec2ScaleOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2ScaleRequest(options.Factor, options.Value)
	value, resp, err := c.api().Vec2Scale(ctx).MathVec2ScaleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec2Subtract: Subtract two 2D vectors.
//
// ctx: The request context.
// options: Subtract two 2D vectors.
//
// returns: Subtract two 2D vectors.
func (c mathBase) Vec2Subtract(ctx context.Context, options osbClient.MathVec2SubtractOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewMathVec2SubtractRequest(options.A, options.B)
	value, resp, err := c.api().Vec2Subtract(ctx).MathVec2SubtractRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec3Add: Add two 3D vectors.
//
// ctx: The request context.
// options: Add two 3D vectors.
//
// returns: Add two 3D vectors.
func (c mathBase) Vec3Add(ctx context.Context, options osbClient.MathVec3AddOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewMathVec3AddRequest(options.A, options.B)
	value, resp, err := c.api().Vec3Add(ctx).MathVec3AddRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec3Cross: Compute the cross product of two 3D vectors.
//
// ctx: The request context.
// options: Compute the cross product of two 3D vectors.
//
// returns: Compute the cross product of two 3D vectors.
func (c mathBase) Vec3Cross(ctx context.Context, options osbClient.MathVec3CrossOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewMathVec3CrossRequest(options.A, options.B)
	value, resp, err := c.api().Vec3Cross(ctx).MathVec3CrossRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec3Dot: Compute the dot product of two 3D vectors.
//
// ctx: The request context.
// options: Compute the dot product of two 3D vectors.
//
// returns: Compute the dot product of two 3D vectors.
func (c mathBase) Vec3Dot(ctx context.Context, options osbClient.MathVec3DotOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewMathVec3DotRequest(options.A, options.B)
	value, resp, err := c.api().Vec3Dot(ctx).MathVec3DotRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec3Length: Return the length of a 3D vector.
//
// ctx: The request context.
// options: Return the length of a 3D vector.
//
// returns: Return the length of a 3D vector.
func (c mathBase) Vec3Length(ctx context.Context, options osbClient.MathVec3LengthOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewMathVec3LengthRequest(options.Value)
	value, resp, err := c.api().Vec3Length(ctx).MathVec3LengthRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec3Lerp: Linearly interpolate between two 3D vectors.
//
// ctx: The request context.
// options: Linearly interpolate between two 3D vectors.
//
// returns: Linearly interpolate between two 3D vectors.
func (c mathBase) Vec3Lerp(ctx context.Context, options osbClient.MathVec3LerpOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewMathVec3LerpRequest(options.A, options.B, options.T)
	value, resp, err := c.api().Vec3Lerp(ctx).MathVec3LerpRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec3Multiply: Multiply two 3D vectors component-wise.
//
// ctx: The request context.
// options: Multiply two 3D vectors component-wise.
//
// returns: Multiply two 3D vectors component-wise.
func (c mathBase) Vec3Multiply(ctx context.Context, options osbClient.MathVec3MultiplyOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewMathVec3MultiplyRequest(options.A, options.B)
	value, resp, err := c.api().Vec3Multiply(ctx).MathVec3MultiplyRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec3Negate: Negate a 3D vector.
//
// ctx: The request context.
// options: Negate a 3D vector.
//
// returns: Negate a 3D vector.
func (c mathBase) Vec3Negate(ctx context.Context, options osbClient.MathVec3NegateOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewMathVec3NegateRequest(options.Value)
	value, resp, err := c.api().Vec3Negate(ctx).MathVec3NegateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec3Normalize: Normalize a 3D vector to unit length.
//
// ctx: The request context.
// options: Normalize a 3D vector to unit length.
//
// returns: Normalize a 3D vector to unit length.
func (c mathBase) Vec3Normalize(ctx context.Context, options osbClient.MathVec3NormalizeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewMathVec3NormalizeRequest(options.Value)
	value, resp, err := c.api().Vec3Normalize(ctx).MathVec3NormalizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec3Scale: Scale a 3D vector by a scalar.
//
// ctx: The request context.
// options: Scale a 3D vector by a scalar.
//
// returns: Scale a 3D vector by a scalar.
func (c mathBase) Vec3Scale(ctx context.Context, options osbClient.MathVec3ScaleOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewMathVec3ScaleRequest(options.Factor, options.Value)
	value, resp, err := c.api().Vec3Scale(ctx).MathVec3ScaleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec3Subtract: Subtract two 3D vectors.
//
// ctx: The request context.
// options: Subtract two 3D vectors.
//
// returns: Subtract two 3D vectors.
func (c mathBase) Vec3Subtract(ctx context.Context, options osbClient.MathVec3SubtractOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewMathVec3SubtractRequest(options.A, options.B)
	value, resp, err := c.api().Vec3Subtract(ctx).MathVec3SubtractRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec3Xy: Return the XY components of a 3D vector.
//
// ctx: The request context.
// options: Return the XY components of a 3D vector.
//
// returns: Return the XY components of a 3D vector.
func (c mathBase) Vec3Xy(ctx context.Context, options osbClient.MathVec3XyOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewMathVec3XyRequest(options.Value)
	value, resp, err := c.api().Vec3Xy(ctx).MathVec3XyRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec4Add: Add two 4D vectors.
//
// ctx: The request context.
// options: Add two 4D vectors.
//
// returns: Add two 4D vectors.
func (c mathBase) Vec4Add(ctx context.Context, options osbClient.MathVec4AddOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewMathVec4AddRequest(options.A, options.B)
	value, resp, err := c.api().Vec4Add(ctx).MathVec4AddRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec4Dot: Compute the dot product of two 4D vectors.
//
// ctx: The request context.
// options: Compute the dot product of two 4D vectors.
//
// returns: Compute the dot product of two 4D vectors.
func (c mathBase) Vec4Dot(ctx context.Context, options osbClient.MathVec4DotOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewMathVec4DotRequest(options.A, options.B)
	value, resp, err := c.api().Vec4Dot(ctx).MathVec4DotRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec4Length: Return the length of a 4D vector.
//
// ctx: The request context.
// options: Return the length of a 4D vector.
//
// returns: Return the length of a 4D vector.
func (c mathBase) Vec4Length(ctx context.Context, options osbClient.MathVec4LengthOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewMathVec4LengthRequest(options.Value)
	value, resp, err := c.api().Vec4Length(ctx).MathVec4LengthRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec4Normalize: Normalize a 4D vector to unit length.
//
// ctx: The request context.
// options: Normalize a 4D vector to unit length.
//
// returns: Normalize a 4D vector to unit length.
func (c mathBase) Vec4Normalize(ctx context.Context, options osbClient.MathVec4NormalizeOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewMathVec4NormalizeRequest(options.Value)
	value, resp, err := c.api().Vec4Normalize(ctx).MathVec4NormalizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec4Scale: Scale a 4D vector by a scalar.
//
// ctx: The request context.
// options: Scale a 4D vector by a scalar.
//
// returns: Scale a 4D vector by a scalar.
func (c mathBase) Vec4Scale(ctx context.Context, options osbClient.MathVec4ScaleOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewMathVec4ScaleRequest(options.Factor, options.Value)
	value, resp, err := c.api().Vec4Scale(ctx).MathVec4ScaleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Vec4Subtract: Subtract two 4D vectors.
//
// ctx: The request context.
// options: Subtract two 4D vectors.
//
// returns: Subtract two 4D vectors.
func (c mathBase) Vec4Subtract(ctx context.Context, options osbClient.MathVec4SubtractOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewMathVec4SubtractRequest(options.A, options.B)
	value, resp, err := c.api().Vec4Subtract(ctx).MathVec4SubtractRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
