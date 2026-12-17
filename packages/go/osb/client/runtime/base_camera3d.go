package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// camera3dBase is the abstract generated base client for Camera3d.
type camera3dBase struct {
	node3dBase
	api         *osb.Camera3dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newCamera3dBase(api *osb.Camera3dService, session *osb.ClientSession, owns bool, values ...any) *camera3dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &camera3dBase{node3dBase: *newNode3dBase(session.API.Node3dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *camera3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *camera3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// LinearizeZ: Linearize a normalized device depth value through the camera's clip planes.
//
// ctx: The request context.
// options: Linearize a normalized device depth value through the camera's clip planes.
//
// returns: The linearized depth
func (c *camera3dBase) LinearizeZ(ctx context.Context, options osbClient.Camera3dLinearizeZOptions) (float64, *http.Response, error) {
	body := osb.NewCamera3dLinearizeZRequest(options.Camera, options.Z)
	value, resp, err := c.api.LinearizeZ(ctx).Camera3dLinearizeZRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// StateAt: Sample a 3D camera's projection and view state at a time.
//
// ctx: The request context.
// options: A request to sample a 3D camera.
//
// returns: The sampled 3D camera
func (c *camera3dBase) StateAt(ctx context.Context, options osbClient.Camera3dStateOptions) (*osb.Camera3dState, *http.Response, error) {
	body := osb.NewCamera3dStateRequest(runtimeBindingValue[osb.Camera3d](c.value), options.Time)
	return c.api.StateAt(ctx).Camera3dStateRequest(*body).Execute()
}

// ToScreenSpace: Project a 3D point through the camera into screen-space x, y, depth and w.
//
// ctx: The request context.
// options: Project a 3D point through the camera into screen-space x, y, depth and w.
//
// returns: The projected screen-space point `(x, y, depth, w)`
func (c *camera3dBase) ToScreenSpace(ctx context.Context, options osbClient.Camera3dToScreenSpaceOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewCamera3dToScreenSpaceRequest(options.Camera, options.Point, options.Transform)
	return c.api.ToScreenSpace(ctx).Camera3dToScreenSpaceRequest(*body).Execute()
}

// AnchorAt: Sample the 3d camera's anchor at a time.
//
// ctx: The request context.
// options: A 3D camera time request.
//
// returns: Sample the 3d camera's anchor at a time.
func (c *camera3dBase) AnchorAt(ctx context.Context, options osbClient.Camera3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewCamera3dTimeRequest(runtimeBindingValue[osb.Camera3d](c.value), options.Time)
	value, resp, err := c.api.AnchorAt(ctx).Camera3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ColorAt: Sample the 3d camera's color at a time.
//
// ctx: The request context.
// options: A 3D camera time request.
//
// returns: Sample the 3d camera's color at a time.
func (c *camera3dBase) ColorAt(ctx context.Context, options osbClient.Camera3dTimeOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewCamera3dTimeRequest(runtimeBindingValue[osb.Camera3d](c.value), options.Time)
	value, resp, err := c.api.ColorAt(ctx).Camera3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Configure: Configure the 3d camera's state and return its information.
//
// ctx: The request context.
// options: Update a 3D object's initial state and flags.
//
// returns: Configure the 3d camera's state and return its information.
func (c *camera3dBase) Configure(ctx context.Context, options osbClient.Object3dConfigureOptions) (*osb.Camera3dInfo, *http.Response, error) {
	body := osb.NewObject3dConfigureRequest()
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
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
	if options.Dimensions != nil {
		body.SetDimensions(*options.Dimensions)
	}
	if options.DofDisabled != nil {
		body.SetDofDisabled(*options.DofDisabled)
	}
	if options.DofLevel != nil {
		body.SetDofLevel(*options.DofLevel)
	}
	if options.End != nil {
		body.SetEnd(options.End)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.Faces != nil {
		body.SetFaces(options.Faces)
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
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Orientation != nil {
		body.SetOrientation(*options.Orientation)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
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
	if options.RotationX != nil {
		body.SetRotationX(*options.RotationX)
	}
	if options.RotationY != nil {
		body.SetRotationY(*options.RotationY)
	}
	if options.RotationZ != nil {
		body.SetRotationZ(*options.RotationZ)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.Start != nil {
		body.SetStart(options.Start)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.Thickness != nil {
		body.SetThickness(options.Thickness)
	}
	if options.Vertices != nil {
		body.SetVertices(options.Vertices)
	}
	if options.ZDepth != nil {
		body.SetZDepth(*options.ZDepth)
	}
	return c.api.Configure(ctx).Object3dConfigureRequest(*body).Execute()
}

// DofAt: Sample depth-of-field opacity and blur for a 3d camera distance.
//
// ctx: The request context.
// options: A 3D camera distance query for DOF/LOD sampling.
//
// returns: Sample depth-of-field opacity and blur for a 3d camera distance.
func (c *camera3dBase) DofAt(ctx context.Context, options osbClient.Camera3dDistanceOptions) (*osb.WorldDofResult, *http.Response, error) {
	body := osb.NewCamera3dDistanceRequest(runtimeBindingValue[osb.Camera3d](c.value), options.Distance)
	return c.api.DofAt(ctx).Camera3dDistanceRequest(*body).Execute()
}

// Info: Return the 3d camera's identity, transform and projection information.
//
// ctx: The request context.
//
// returns: Return the 3d camera's identity, transform and projection information.
func (c *camera3dBase) Info(ctx context.Context) (*osb.Camera3dInfo, *http.Response, error) {
	body := osb.NewCamera3dRequest(runtimeBindingValue[osb.Camera3d](c.value))
	return c.api.Info(ctx).Camera3dRequest(*body).Execute()
}

// LodAt: Select the 3d camera LOD level for a distance.
//
// ctx: The request context.
// options: A 3D camera distance query for DOF/LOD sampling.
//
// returns: Select the 3d camera LOD level for a distance.
func (c *camera3dBase) LodAt(ctx context.Context, options osbClient.Camera3dDistanceOptions) (*osb.LodSampleResult, *http.Response, error) {
	body := osb.NewCamera3dDistanceRequest(runtimeBindingValue[osb.Camera3d](c.value), options.Distance)
	return c.api.LodAt(ctx).Camera3dDistanceRequest(*body).Execute()
}

// OpacityAt: Sample the 3d camera's opacity at a time.
//
// ctx: The request context.
// options: A 3D camera time request.
//
// returns: Sample the 3d camera's opacity at a time.
func (c *camera3dBase) OpacityAt(ctx context.Context, options osbClient.Camera3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewCamera3dTimeRequest(runtimeBindingValue[osb.Camera3d](c.value), options.Time)
	value, resp, err := c.api.OpacityAt(ctx).Camera3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// PositionAt: Sample the 3d camera's position at a time.
//
// ctx: The request context.
// options: A 3D camera time request.
//
// returns: Sample the 3d camera's position at a time.
func (c *camera3dBase) PositionAt(ctx context.Context, options osbClient.Camera3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewCamera3dTimeRequest(runtimeBindingValue[osb.Camera3d](c.value), options.Time)
	value, resp, err := c.api.PositionAt(ctx).Camera3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// RotationAt: Sample the 3d camera's rotation at a time.
//
// ctx: The request context.
// options: A 3D camera time request.
//
// returns: Sample the 3d camera's rotation at a time.
func (c *camera3dBase) RotationAt(ctx context.Context, options osbClient.Camera3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewCamera3dTimeRequest(runtimeBindingValue[osb.Camera3d](c.value), options.Time)
	value, resp, err := c.api.RotationAt(ctx).Camera3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RotationXAt: Sample the 3d camera's X rotation at a time.
//
// ctx: The request context.
// options: A 3D camera time request.
//
// returns: Sample the 3d camera's X rotation at a time.
func (c *camera3dBase) RotationXAt(ctx context.Context, options osbClient.Camera3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewCamera3dTimeRequest(runtimeBindingValue[osb.Camera3d](c.value), options.Time)
	value, resp, err := c.api.RotationXAt(ctx).Camera3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RotationYAt: Sample the 3d camera's Y rotation at a time.
//
// ctx: The request context.
// options: A 3D camera time request.
//
// returns: Sample the 3d camera's Y rotation at a time.
func (c *camera3dBase) RotationYAt(ctx context.Context, options osbClient.Camera3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewCamera3dTimeRequest(runtimeBindingValue[osb.Camera3d](c.value), options.Time)
	value, resp, err := c.api.RotationYAt(ctx).Camera3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RotationZAt: Sample the 3d camera's Z rotation at a time.
//
// ctx: The request context.
// options: A 3D camera time request.
//
// returns: Sample the 3d camera's Z rotation at a time.
func (c *camera3dBase) RotationZAt(ctx context.Context, options osbClient.Camera3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewCamera3dTimeRequest(runtimeBindingValue[osb.Camera3d](c.value), options.Time)
	value, resp, err := c.api.RotationZAt(ctx).Camera3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// SetInitialState: Update the 3d camera's initial state and return its information.
//
// ctx: The request context.
// options: Update a 3D object's initial state and flags.
//
// returns: Update the 3d camera's initial state and return its information.
func (c *camera3dBase) SetInitialState(ctx context.Context, options osbClient.Object3dConfigureOptions) (*osb.Camera3dInfo, *http.Response, error) {
	body := osb.NewObject3dConfigureRequest()
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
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
	if options.Dimensions != nil {
		body.SetDimensions(*options.Dimensions)
	}
	if options.DofDisabled != nil {
		body.SetDofDisabled(*options.DofDisabled)
	}
	if options.DofLevel != nil {
		body.SetDofLevel(*options.DofLevel)
	}
	if options.End != nil {
		body.SetEnd(options.End)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.Faces != nil {
		body.SetFaces(options.Faces)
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
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Orientation != nil {
		body.SetOrientation(*options.Orientation)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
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
	if options.RotationX != nil {
		body.SetRotationX(*options.RotationX)
	}
	if options.RotationY != nil {
		body.SetRotationY(*options.RotationY)
	}
	if options.RotationZ != nil {
		body.SetRotationZ(*options.RotationZ)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.Start != nil {
		body.SetStart(options.Start)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.Thickness != nil {
		body.SetThickness(options.Thickness)
	}
	if options.Vertices != nil {
		body.SetVertices(options.Vertices)
	}
	if options.ZDepth != nil {
		body.SetZDepth(*options.ZDepth)
	}
	return c.api.SetInitialState(ctx).Object3dConfigureRequest(*body).Execute()
}

// WorldPositionAt: Sample the 3d camera's world position at a time.
//
// ctx: The request context.
// options: A 3D camera time request.
//
// returns: Sample the 3d camera's world position at a time.
func (c *camera3dBase) WorldPositionAt(ctx context.Context, options osbClient.Camera3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewCamera3dTimeRequest(runtimeBindingValue[osb.Camera3d](c.value), options.Time)
	value, resp, err := c.api.WorldPositionAt(ctx).Camera3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WorldRotationAt: Sample the 3d camera's world rotation at a time.
//
// ctx: The request context.
// options: A 3D camera time request.
//
// returns: Sample the 3d camera's world rotation at a time.
func (c *camera3dBase) WorldRotationAt(ctx context.Context, options osbClient.Camera3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewCamera3dTimeRequest(runtimeBindingValue[osb.Camera3d](c.value), options.Time)
	value, resp, err := c.api.WorldRotationAt(ctx).Camera3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ZDepthAt: Sample the 3d camera's depth at a time.
//
// ctx: The request context.
// options: A 3D camera time request.
//
// returns: Sample the 3d camera's depth at a time.
func (c *camera3dBase) ZDepthAt(ctx context.Context, options osbClient.Camera3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewCamera3dTimeRequest(runtimeBindingValue[osb.Camera3d](c.value), options.Time)
	value, resp, err := c.api.ZDepthAt(ctx).Camera3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}
