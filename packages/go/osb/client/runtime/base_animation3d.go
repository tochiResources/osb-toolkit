package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// animation3dBase is the abstract generated base client for Animation3d.
type animation3dBase struct {
	sprite3dBase
	api         *osb.Animation3dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newAnimation3dBase(api *osb.Animation3dService, session *osb.ClientSession, owns bool, values ...any) *animation3dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &animation3dBase{sprite3dBase: *newSprite3dBase(session.API.Sprite3dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *animation3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *animation3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// AnimationFrameAt: Return the 3d animation's active frame index at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Return the 3d animation's active frame index at a time.
func (c *animation3dBase) AnimationFrameAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.IntResult, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	return c.api.AnimationFrameAt(ctx).Object3dTimeRequest(*body).Execute()
}

// AnimationFrameTexturePathAt: Return the 3d animation's active frame texture path at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Return the 3d animation's active frame texture path at a time.
func (c *animation3dBase) AnimationFrameTexturePathAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.OptionalStringResult, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	return c.api.AnimationFrameTexturePathAt(ctx).Object3dTimeRequest(*body).Execute()
}

// Configure: Configure the 3d animation sprite's state and return its information.
//
// ctx: The request context.
// options: Update a 3D object's initial state and flags.
//
// returns: Configure the 3d animation sprite's state and return its information.
func (c *animation3dBase) Configure(ctx context.Context, options osbClient.Object3dConfigureOptions) (*osb.Animation3dInfo, *http.Response, error) {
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

// EndTime: Return the effective end time of the 3d animation sprite.
//
// ctx: The request context.
//
// returns: Return the effective end time of the 3d animation sprite.
func (c *animation3dBase) EndTime(ctx context.Context) (float64, *http.Response, error) {
	body := osb.NewObject3dRequest(runtimeBindingValue[osb.Object3d](c.value))
	value, resp, err := c.api.EndTime(ctx).Object3dRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// FrameAt: Return the 3d animation frame active at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Return the 3d animation frame active at a time.
func (c *animation3dBase) FrameAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.IntResult, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	return c.api.FrameAt(ctx).Object3dTimeRequest(*body).Execute()
}

// Info: Return the 3d animation sprite's identity, animation and frame information.
//
// ctx: The request context.
//
// returns: Return the 3d animation sprite's identity, animation and frame information.
func (c *animation3dBase) Info(ctx context.Context) (*osb.Animation3dInfo, *http.Response, error) {
	body := osb.NewObject3dRequest(runtimeBindingValue[osb.Object3d](c.value))
	return c.api.Info(ctx).Object3dRequest(*body).Execute()
}

// LoopDuration: Return one 3d animation loop duration in milliseconds.
//
// ctx: The request context.
//
// returns: Return one 3d animation loop duration in milliseconds.
func (c *animation3dBase) LoopDuration(ctx context.Context) (float64, *http.Response, error) {
	body := osb.NewObject3dRequest(runtimeBindingValue[osb.Object3d](c.value))
	value, resp, err := c.api.LoopDuration(ctx).Object3dRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// SetInitialState: Update the 3d animation sprite's initial state and return its information.
//
// ctx: The request context.
// options: Update a 3D object's initial state and flags.
//
// returns: Update the 3d animation sprite's initial state and return its information.
func (c *animation3dBase) SetInitialState(ctx context.Context, options osbClient.Object3dConfigureOptions) (*osb.Animation3dInfo, *http.Response, error) {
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

// StateAt: Sample the 3d animation sprite's state at a time.
//
// ctx: The request context.
// options: A request to sample a 3D node.
//
// returns: Sample the 3d animation sprite's state at a time.
func (c *animation3dBase) StateAt(ctx context.Context, options osbClient.Object3dStateOptions) (*osb.Animation3dState, *http.Response, error) {
	body := osb.NewObject3dStateRequest(runtimeBindingValue[osb.Node3d](c.value), options.Time)
	return c.api.StateAt(ctx).Object3dStateRequest(*body).Execute()
}
