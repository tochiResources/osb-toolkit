package core

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// quaternionBase is the stateless generated base client for Quaternion.
type quaternionBase struct{}

// api returns the generated Quaternion service bound to the shared stateless native bridge.
func (c quaternionBase) api() *osb.QuaternionService {
	return osb.StatelessAPI().QuaternionAPI
}

// Conjugate: Return the conjugate of a quaternion.
//
// ctx: The request context.
// options: Return the conjugate of a quaternion.
//
// returns: Return the conjugate of a quaternion.
func (c quaternionBase) Conjugate(ctx context.Context, options osbClient.QuaternionConjugateOptions) (*osb.Quaternion, *http.Response, error) {
	body := osb.NewQuaternionConjugateRequest(options.Quaternion)
	value, resp, err := c.api().Conjugate(ctx).QuaternionConjugateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Dot: Compute the dot product of two quaternions.
//
// ctx: The request context.
// options: Compute the dot product of two quaternions.
//
// returns: Compute the dot product of two quaternions.
func (c quaternionBase) Dot(ctx context.Context, options osbClient.QuaternionDotOptions) (float64, *http.Response, error) {
	body := osb.NewQuaternionDotRequest(options.A, options.B)
	value, resp, err := c.api().Dot(ctx).QuaternionDotRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// FromAxisAngle: Build a quaternion from an axis and an angle (radians).
//
// ctx: The request context.
// options: Build a quaternion from an axis and an angle (radians).
//
// returns: Build a quaternion from an axis and an angle (radians).
func (c quaternionBase) FromAxisAngle(ctx context.Context, options osbClient.QuaternionFromAxisAngleOptions) (*osb.Quaternion, *http.Response, error) {
	body := osb.NewQuaternionFromAxisAngleRequest(options.Angle, options.Axis)
	value, resp, err := c.api().FromAxisAngle(ctx).QuaternionFromAxisAngleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// FromEuler: Build a quaternion from intrinsic XYZ Euler angles (radians).
//
// ctx: The request context.
// options: Build a quaternion from intrinsic XYZ Euler angles (radians).
//
// returns: Build a quaternion from intrinsic XYZ Euler angles (radians).
func (c quaternionBase) FromEuler(ctx context.Context, options osbClient.QuaternionFromEulerOptions) (*osb.Quaternion, *http.Response, error) {
	body := osb.NewQuaternionFromEulerRequest(options.X, options.Y, options.Z)
	value, resp, err := c.api().FromEuler(ctx).QuaternionFromEulerRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Identity: Return the identity quaternion.
//
// ctx: The request context.
//
// returns: Return the identity quaternion.
func (c quaternionBase) Identity(ctx context.Context) (*osb.Quaternion, *http.Response, error) {
	body := map[string]interface{}{}
	value, resp, err := c.api().Identity(ctx).Body(body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Length: Return the length of a quaternion.
//
// ctx: The request context.
// options: Return the length of a quaternion.
//
// returns: Return the length of a quaternion.
func (c quaternionBase) Length(ctx context.Context, options osbClient.QuaternionLengthOptions) (float64, *http.Response, error) {
	body := osb.NewQuaternionLengthRequest(options.Quaternion)
	value, resp, err := c.api().Length(ctx).QuaternionLengthRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Multiply: Multiply two quaternions.
//
// ctx: The request context.
// options: Multiply two quaternions.
//
// returns: Multiply two quaternions.
func (c quaternionBase) Multiply(ctx context.Context, options osbClient.QuaternionMultiplyOptions) (*osb.Quaternion, *http.Response, error) {
	body := osb.NewQuaternionMultiplyRequest(options.A, options.B)
	value, resp, err := c.api().Multiply(ctx).QuaternionMultiplyRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Normalize: Normalize a quaternion to unit length.
//
// ctx: The request context.
// options: Normalize a quaternion to unit length.
//
// returns: Normalize a quaternion to unit length.
func (c quaternionBase) Normalize(ctx context.Context, options osbClient.QuaternionNormalizeOptions) (*osb.Quaternion, *http.Response, error) {
	body := osb.NewQuaternionNormalizeRequest(options.Quaternion)
	value, resp, err := c.api().Normalize(ctx).QuaternionNormalizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// RotateVector: Rotate a 3D vector by a quaternion.
//
// ctx: The request context.
// options: Rotate a 3D vector by a quaternion.
//
// returns: Rotate a 3D vector by a quaternion.
func (c quaternionBase) RotateVector(ctx context.Context, options osbClient.QuaternionRotateVectorOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewQuaternionRotateVectorRequest(options.Quaternion, options.Vector)
	value, resp, err := c.api().RotateVector(ctx).QuaternionRotateVectorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Slerp: Spherically interpolate between two quaternions.
//
// ctx: The request context.
// options: Spherically interpolate between two quaternions.
//
// returns: Spherically interpolate between two quaternions.
func (c quaternionBase) Slerp(ctx context.Context, options osbClient.QuaternionSlerpOptions) (*osb.Quaternion, *http.Response, error) {
	body := osb.NewQuaternionSlerpRequest(options.A, options.B, options.T)
	value, resp, err := c.api().Slerp(ctx).QuaternionSlerpRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ToMatrix: Convert a quaternion to a rotation matrix.
//
// ctx: The request context.
// options: Convert a quaternion to a rotation matrix.
//
// returns: Convert a quaternion to a rotation matrix.
func (c quaternionBase) ToMatrix(ctx context.Context, options osbClient.QuaternionToMatrixOptions) (*osb.Matrix4, *http.Response, error) {
	body := osb.NewQuaternionToMatrixRequest(options.Quaternion)
	value, resp, err := c.api().ToMatrix(ctx).QuaternionToMatrixRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
