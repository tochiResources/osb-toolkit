package core

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// matrix4Base is the stateless generated base client for Matrix4.
type matrix4Base struct{}

// api returns the generated Matrix4 service bound to the shared stateless native bridge.
func (c matrix4Base) api() *osb.Matrix4Service {
	return osb.StatelessAPI().Matrix4API
}

// Determinant: Compute the determinant of a 4x4 matrix.
//
// ctx: The request context.
// options: Compute the determinant of a 4x4 matrix.
//
// returns: Compute the determinant of a 4x4 matrix.
func (c matrix4Base) Determinant(ctx context.Context, options osbClient.Matrix4DeterminantOptions) (float64, *http.Response, error) {
	body := osb.NewMatrix4DeterminantRequest(options.Value)
	value, resp, err := c.api().Determinant(ctx).Matrix4DeterminantRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// FromEuler: Build a rotation matrix from intrinsic XYZ Euler angles (radians).
//
// ctx: The request context.
// options: Build a rotation matrix from intrinsic XYZ Euler angles (radians).
//
// returns: Build a rotation matrix from intrinsic XYZ Euler angles (radians).
func (c matrix4Base) FromEuler(ctx context.Context, options osbClient.Matrix4FromEulerOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMatrix4FromEulerRequest(options.X, options.Y, options.Z)
	value, resp, err := c.api().FromEuler(ctx).Matrix4FromEulerRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// FromQuaternion: Convert a quaternion to a rotation matrix.
//
// ctx: The request context.
// options: Convert a quaternion to a rotation matrix.
//
// returns: Convert a quaternion to a rotation matrix.
func (c matrix4Base) FromQuaternion(ctx context.Context, options osbClient.Matrix4FromQuaternionOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMatrix4FromQuaternionRequest(options.Quaternion)
	value, resp, err := c.api().FromQuaternion(ctx).Matrix4FromQuaternionRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Identity: Return the 4x4 identity matrix.
//
// ctx: The request context.
//
// returns: Return the 4x4 identity matrix.
func (c matrix4Base) Identity(ctx context.Context) (*osb.Matrix4, *http.Response, error) {
	body := map[string]interface{}{}
	value, resp, err := c.api().Identity(ctx).Body(body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// LookAt: Build a right-handed look-at view matrix.
//
// ctx: The request context.
// options: Build a right-handed look-at view matrix.
//
// returns: Build a right-handed look-at view matrix.
func (c matrix4Base) LookAt(ctx context.Context, options osbClient.Matrix4LookAtOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMatrix4LookAtRequest(options.Eye, options.Target, options.Up)
	value, resp, err := c.api().LookAt(ctx).Matrix4LookAtRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Multiply: Multiply two 4x4 matrices.
//
// ctx: The request context.
// options: Multiply two 4x4 matrices.
//
// returns: Multiply two 4x4 matrices.
func (c matrix4Base) Multiply(ctx context.Context, options osbClient.Matrix4MultiplyOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMatrix4MultiplyRequest(options.A, options.B)
	value, resp, err := c.api().Multiply(ctx).Matrix4MultiplyRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Orthographic: Build a right-handed orthographic projection matrix.
//
// ctx: The request context.
// options: Build a right-handed orthographic projection matrix.
//
// returns: Build a right-handed orthographic projection matrix.
func (c matrix4Base) Orthographic(ctx context.Context, options osbClient.Matrix4OrthographicOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMatrix4OrthographicRequest(options.Bottom, options.Far, options.Left, options.Near, options.Right, options.Top)
	value, resp, err := c.api().Orthographic(ctx).Matrix4OrthographicRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Perspective: Build a right-handed perspective projection matrix.
//
// ctx: The request context.
// options: Build a right-handed perspective projection matrix.
//
// returns: Build a right-handed perspective projection matrix.
func (c matrix4Base) Perspective(ctx context.Context, options osbClient.Matrix4PerspectiveOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMatrix4PerspectiveRequest(options.Aspect, options.Far, options.FovY, options.Near)
	value, resp, err := c.api().Perspective(ctx).Matrix4PerspectiveRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// RotationX: Build a rotation matrix around the X axis (radians).
//
// ctx: The request context.
// options: Build a rotation matrix around the X axis (radians).
//
// returns: Build a rotation matrix around the X axis (radians).
func (c matrix4Base) RotationX(ctx context.Context, options osbClient.Matrix4RotationXOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMatrix4RotationXRequest(options.Angle)
	value, resp, err := c.api().RotationX(ctx).Matrix4RotationXRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// RotationY: Build a rotation matrix around the Y axis (radians).
//
// ctx: The request context.
// options: Build a rotation matrix around the Y axis (radians).
//
// returns: Build a rotation matrix around the Y axis (radians).
func (c matrix4Base) RotationY(ctx context.Context, options osbClient.Matrix4RotationYOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMatrix4RotationYRequest(options.Angle)
	value, resp, err := c.api().RotationY(ctx).Matrix4RotationYRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// RotationZ: Build a rotation matrix around the Z axis (radians).
//
// ctx: The request context.
// options: Build a rotation matrix around the Z axis (radians).
//
// returns: Build a rotation matrix around the Z axis (radians).
func (c matrix4Base) RotationZ(ctx context.Context, options osbClient.Matrix4RotationZOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMatrix4RotationZRequest(options.Angle)
	value, resp, err := c.api().RotationZ(ctx).Matrix4RotationZRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Scale: Build a scale matrix.
//
// ctx: The request context.
// options: Build a scale matrix.
//
// returns: Build a scale matrix.
func (c matrix4Base) Scale(ctx context.Context, options osbClient.Matrix4ScaleOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMatrix4ScaleRequest(options.Scale)
	value, resp, err := c.api().Scale(ctx).Matrix4ScaleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// TransformPoint: Project a 3D point through a 4x4 matrix.
//
// ctx: The request context.
// options: Project a 3D point through a 4x4 matrix.
//
// returns: Project a 3D point through a 4x4 matrix.
func (c matrix4Base) TransformPoint(ctx context.Context, options osbClient.Matrix4TransformPointOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewMatrix4TransformPointRequest(options.Matrix, options.Point)
	value, resp, err := c.api().TransformPoint(ctx).Matrix4TransformPointRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// TransformVector: Transform a 4D vector by a 4x4 matrix.
//
// ctx: The request context.
// options: Transform a 4D vector by a 4x4 matrix.
//
// returns: Transform a 4D vector by a 4x4 matrix.
func (c matrix4Base) TransformVector(ctx context.Context, options osbClient.Matrix4TransformVectorOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewMatrix4TransformVectorRequest(options.Matrix, options.Vector)
	value, resp, err := c.api().TransformVector(ctx).Matrix4TransformVectorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Translation: Build a translation matrix.
//
// ctx: The request context.
// options: Build a translation matrix.
//
// returns: Build a translation matrix.
func (c matrix4Base) Translation(ctx context.Context, options osbClient.Matrix4TranslationOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMatrix4TranslationRequest(options.Translation)
	value, resp, err := c.api().Translation(ctx).Matrix4TranslationRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Transpose: Transpose a 4x4 matrix.
//
// ctx: The request context.
// options: Transpose a 4x4 matrix.
//
// returns: Transpose a 4x4 matrix.
func (c matrix4Base) Transpose(ctx context.Context, options osbClient.Matrix4TransposeOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewMatrix4TransposeRequest(options.Value)
	value, resp, err := c.api().Transpose(ctx).Matrix4TransposeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
