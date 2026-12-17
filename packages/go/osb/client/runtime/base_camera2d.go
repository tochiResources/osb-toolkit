package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// camera2dBase is the abstract generated base client for Camera2d.
type camera2dBase struct {
	node2dBase
	api         *osb.Camera2dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newCamera2dBase(api *osb.Camera2dService, session *osb.ClientSession, owns bool, values ...any) *camera2dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &camera2dBase{node2dBase: *newNode2dBase(session.API.Node2dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *camera2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *camera2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// StateAt: Sample a 2D camera's position, zoom and rotation at a time.
//
// ctx: The request context.
// options: A request to sample a 2D camera.
//
// returns: The sampled 2D camera
func (c *camera2dBase) StateAt(ctx context.Context, options osbClient.Camera2dStateOptions) (*osb.Camera2dState, *http.Response, error) {
	body := osb.NewCamera2dStateRequest(runtimeBindingValue[osb.Camera2d](c.value), options.Time)
	return c.api.StateAt(ctx).Camera2dStateRequest(*body).Execute()
}

// AnchorAt: Sample the 2d camera's anchor at a time.
//
// ctx: The request context.
// options: A 2D camera time request.
//
// returns: Sample the 2d camera's anchor at a time.
func (c *camera2dBase) AnchorAt(ctx context.Context, options osbClient.Camera2dTimeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewCamera2dTimeRequest(runtimeBindingValue[osb.Camera2d](c.value), options.Time)
	value, resp, err := c.api.AnchorAt(ctx).Camera2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ColorAt: Sample the 2d camera's color at a time.
//
// ctx: The request context.
// options: A 2D camera time request.
//
// returns: Sample the 2d camera's color at a time.
func (c *camera2dBase) ColorAt(ctx context.Context, options osbClient.Camera2dTimeOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewCamera2dTimeRequest(runtimeBindingValue[osb.Camera2d](c.value), options.Time)
	value, resp, err := c.api.ColorAt(ctx).Camera2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Configure: Configure the 2d camera's state and return its information.
//
// ctx: The request context.
// options: Update a 2D object's initial state and flags.
//
// returns: Configure the 2d camera's state and return its information.
func (c *camera2dBase) Configure(ctx context.Context, options osbClient.Object2dConfigureOptions) (*osb.Camera2dInfo, *http.Response, error) {
	body := osb.NewObject2dConfigureRequest()
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.CommandSplitThreshold != nil {
		body.SetCommandSplitThreshold(*options.CommandSplitThreshold)
	}
	if options.DofDisabled != nil {
		body.SetDofDisabled(*options.DofDisabled)
	}
	if options.DofLevel != nil {
		body.SetDofLevel(*options.DofLevel)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.Faces != nil {
		body.SetFaces(options.Faces)
	}
	if options.FlipH != nil {
		body.SetFlipH(*options.FlipH)
	}
	if options.FlipV != nil {
		body.SetFlipV(*options.FlipV)
	}
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.LodDisabled != nil {
		body.SetLodDisabled(*options.LodDisabled)
	}
	if options.LodLevel != nil {
		body.SetLodLevel(*options.LodLevel)
	}
	if options.Materials != nil {
		body.SetMaterials(options.Materials)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Points != nil {
		body.SetPoints(options.Points)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.Thickness != nil {
		body.SetThickness(*options.Thickness)
	}
	if options.Vertices != nil {
		body.SetVertices(options.Vertices)
	}
	return c.api.Configure(ctx).Object2dConfigureRequest(*body).Execute()
}

// DofAt: Sample depth-of-field opacity and blur for a 2d camera distance.
//
// ctx: The request context.
// options: A 2D camera distance query for DOF/LOD sampling.
//
// returns: Sample depth-of-field opacity and blur for a 2d camera distance.
func (c *camera2dBase) DofAt(ctx context.Context, options osbClient.Camera2dDistanceOptions) (*osb.WorldDofResult, *http.Response, error) {
	body := osb.NewCamera2dDistanceRequest(runtimeBindingValue[osb.Camera2d](c.value), options.Distance)
	return c.api.DofAt(ctx).Camera2dDistanceRequest(*body).Execute()
}

// Info: Return the 2d camera's identity, transform and projection information.
//
// ctx: The request context.
//
// returns: Return the 2d camera's identity, transform and projection information.
func (c *camera2dBase) Info(ctx context.Context) (*osb.Camera2dInfo, *http.Response, error) {
	body := osb.NewCamera2dRequest(runtimeBindingValue[osb.Camera2d](c.value))
	return c.api.Info(ctx).Camera2dRequest(*body).Execute()
}

// LodAt: Select the 2d camera LOD level for a distance.
//
// ctx: The request context.
// options: A 2D camera distance query for DOF/LOD sampling.
//
// returns: Select the 2d camera LOD level for a distance.
func (c *camera2dBase) LodAt(ctx context.Context, options osbClient.Camera2dDistanceOptions) (*osb.LodSampleResult, *http.Response, error) {
	body := osb.NewCamera2dDistanceRequest(runtimeBindingValue[osb.Camera2d](c.value), options.Distance)
	return c.api.LodAt(ctx).Camera2dDistanceRequest(*body).Execute()
}

// OpacityAt: Sample the 2d camera's opacity at a time.
//
// ctx: The request context.
// options: A 2D camera time request.
//
// returns: Sample the 2d camera's opacity at a time.
func (c *camera2dBase) OpacityAt(ctx context.Context, options osbClient.Camera2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewCamera2dTimeRequest(runtimeBindingValue[osb.Camera2d](c.value), options.Time)
	value, resp, err := c.api.OpacityAt(ctx).Camera2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// PositionAt: Sample the 2d camera's position at a time.
//
// ctx: The request context.
// options: A 2D camera time request.
//
// returns: Sample the 2d camera's position at a time.
func (c *camera2dBase) PositionAt(ctx context.Context, options osbClient.Camera2dTimeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewCamera2dTimeRequest(runtimeBindingValue[osb.Camera2d](c.value), options.Time)
	value, resp, err := c.api.PositionAt(ctx).Camera2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// RotationAt: Sample the 2d camera's rotation at a time.
//
// ctx: The request context.
// options: A 2D camera time request.
//
// returns: Sample the 2d camera's rotation at a time.
func (c *camera2dBase) RotationAt(ctx context.Context, options osbClient.Camera2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewCamera2dTimeRequest(runtimeBindingValue[osb.Camera2d](c.value), options.Time)
	value, resp, err := c.api.RotationAt(ctx).Camera2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// SetInitialState: Update the 2d camera's initial state and return its information.
//
// ctx: The request context.
// options: Update a 2D object's initial state and flags.
//
// returns: Update the 2d camera's initial state and return its information.
func (c *camera2dBase) SetInitialState(ctx context.Context, options osbClient.Object2dConfigureOptions) (*osb.Camera2dInfo, *http.Response, error) {
	body := osb.NewObject2dConfigureRequest()
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.CommandSplitThreshold != nil {
		body.SetCommandSplitThreshold(*options.CommandSplitThreshold)
	}
	if options.DofDisabled != nil {
		body.SetDofDisabled(*options.DofDisabled)
	}
	if options.DofLevel != nil {
		body.SetDofLevel(*options.DofLevel)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.Faces != nil {
		body.SetFaces(options.Faces)
	}
	if options.FlipH != nil {
		body.SetFlipH(*options.FlipH)
	}
	if options.FlipV != nil {
		body.SetFlipV(*options.FlipV)
	}
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.LodDisabled != nil {
		body.SetLodDisabled(*options.LodDisabled)
	}
	if options.LodLevel != nil {
		body.SetLodLevel(*options.LodLevel)
	}
	if options.Materials != nil {
		body.SetMaterials(options.Materials)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Points != nil {
		body.SetPoints(options.Points)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.Thickness != nil {
		body.SetThickness(*options.Thickness)
	}
	if options.Vertices != nil {
		body.SetVertices(options.Vertices)
	}
	return c.api.SetInitialState(ctx).Object2dConfigureRequest(*body).Execute()
}

// WorldPositionAt: Sample the 2d camera's world position at a time.
//
// ctx: The request context.
// options: A 2D camera time request.
//
// returns: Sample the 2d camera's world position at a time.
func (c *camera2dBase) WorldPositionAt(ctx context.Context, options osbClient.Camera2dTimeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewCamera2dTimeRequest(runtimeBindingValue[osb.Camera2d](c.value), options.Time)
	value, resp, err := c.api.WorldPositionAt(ctx).Camera2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WorldRotationAt: Sample the 2d camera's world rotation at a time.
//
// ctx: The request context.
// options: A 2D camera time request.
//
// returns: Sample the 2d camera's world rotation at a time.
func (c *camera2dBase) WorldRotationAt(ctx context.Context, options osbClient.Camera2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewCamera2dTimeRequest(runtimeBindingValue[osb.Camera2d](c.value), options.Time)
	value, resp, err := c.api.WorldRotationAt(ctx).Camera2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ZoomAt: Sample the 2d camera's zoom at a time.
//
// ctx: The request context.
// options: A 2D camera time request.
//
// returns: Sample the 2d camera's zoom at a time.
func (c *camera2dBase) ZoomAt(ctx context.Context, options osbClient.Camera2dTimeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewCamera2dTimeRequest(runtimeBindingValue[osb.Camera2d](c.value), options.Time)
	value, resp, err := c.api.ZoomAt(ctx).Camera2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
