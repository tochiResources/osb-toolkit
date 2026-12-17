package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// animation2dBase is the abstract generated base client for Animation2d.
type animation2dBase struct {
	sprite2dBase
	api         *osb.Animation2dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newAnimation2dBase(api *osb.Animation2dService, session *osb.ClientSession, owns bool, values ...any) *animation2dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &animation2dBase{sprite2dBase: *newSprite2dBase(session.API.Sprite2dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *animation2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *animation2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// AnimationFrameAt: Return the 2d animation's active frame index at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Return the 2d animation's active frame index at a time.
func (c *animation2dBase) AnimationFrameAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.IntResult, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	return c.api.AnimationFrameAt(ctx).Object2dTimeRequest(*body).Execute()
}

// AnimationFrameTexturePathAt: Return the 2d animation's active frame texture path at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Return the 2d animation's active frame texture path at a time.
func (c *animation2dBase) AnimationFrameTexturePathAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.OptionalStringResult, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	return c.api.AnimationFrameTexturePathAt(ctx).Object2dTimeRequest(*body).Execute()
}

// Configure: Configure the 2d animation sprite's state and return its information.
//
// ctx: The request context.
// options: Update a 2D object's initial state and flags.
//
// returns: Configure the 2d animation sprite's state and return its information.
func (c *animation2dBase) Configure(ctx context.Context, options osbClient.Object2dConfigureOptions) (*osb.Animation2dInfo, *http.Response, error) {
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

// EndTime: Return the effective end time of the 2d animation sprite.
//
// ctx: The request context.
//
// returns: Return the effective end time of the 2d animation sprite.
func (c *animation2dBase) EndTime(ctx context.Context) (float64, *http.Response, error) {
	body := osb.NewObject2dRequest(runtimeBindingValue[osb.Object2d](c.value))
	value, resp, err := c.api.EndTime(ctx).Object2dRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// FrameAt: Return the 2d animation frame active at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Return the 2d animation frame active at a time.
func (c *animation2dBase) FrameAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.IntResult, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	return c.api.FrameAt(ctx).Object2dTimeRequest(*body).Execute()
}

// Info: Return the 2d animation sprite's identity, animation and frame information.
//
// ctx: The request context.
//
// returns: Return the 2d animation sprite's identity, animation and frame information.
func (c *animation2dBase) Info(ctx context.Context) (*osb.Animation2dInfo, *http.Response, error) {
	body := osb.NewObject2dRequest(runtimeBindingValue[osb.Object2d](c.value))
	return c.api.Info(ctx).Object2dRequest(*body).Execute()
}

// LoopDuration: Return one 2d animation loop duration in milliseconds.
//
// ctx: The request context.
//
// returns: Return one 2d animation loop duration in milliseconds.
func (c *animation2dBase) LoopDuration(ctx context.Context) (float64, *http.Response, error) {
	body := osb.NewObject2dRequest(runtimeBindingValue[osb.Object2d](c.value))
	value, resp, err := c.api.LoopDuration(ctx).Object2dRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// SetInitialState: Update the 2d animation sprite's initial state and return its information.
//
// ctx: The request context.
// options: Update a 2D object's initial state and flags.
//
// returns: Update the 2d animation sprite's initial state and return its information.
func (c *animation2dBase) SetInitialState(ctx context.Context, options osbClient.Object2dConfigureOptions) (*osb.Animation2dInfo, *http.Response, error) {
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

// StateAt: Sample the 2d animation sprite's state at a time.
//
// ctx: The request context.
// options: A request to sample a 2D node.
//
// returns: Sample the 2d animation sprite's state at a time.
func (c *animation2dBase) StateAt(ctx context.Context, options osbClient.Object2dStateOptions) (*osb.Animation2dState, *http.Response, error) {
	body := osb.NewObject2dStateRequest(runtimeBindingValue[osb.Node2d](c.value), options.Time)
	return c.api.StateAt(ctx).Object2dStateRequest(*body).Execute()
}
