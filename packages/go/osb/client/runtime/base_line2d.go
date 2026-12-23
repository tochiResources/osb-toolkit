package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// line2dBase is the abstract generated base client for Line2d.
type line2dBase struct {
	sprite2dBase
	api         *osb.Line2dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newLine2dBase(api *osb.Line2dService, session *osb.ClientSession, owns bool, values ...any) *line2dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &line2dBase{sprite2dBase: *newSprite2dBase(session.API.Sprite2dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *line2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *line2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Configure: Set the 2d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
//
// ctx: The request context.
// options: Set a 2D line's static configuration and geometry.
//
// returns: Set the 2d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
func (c *line2dBase) Configure(ctx context.Context, options osbClient.Line2dConfigureOptions) (*osb.Line2dInfo, *http.Response, error) {
	body := osb.NewLine2dConfigureRequest()
	if options.ActiveSpans != nil {
		body.SetActiveSpans(options.ActiveSpans)
	}
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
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
	if options.DofSprites != nil {
		body.SetDofSprites(options.DofSprites)
	}
	if options.Effects != nil {
		body.SetEffects(options.Effects)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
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
	if options.LodSprites != nil {
		body.SetLodSprites(options.LodSprites)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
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
	return c.api.Configure(ctx).Line2dConfigureRequest(*body).Execute()
}

// EndAt: Sample the 2d line's end point at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2d line's end point at a time.
func (c *line2dBase) EndAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.EndAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Info: Return the 2d line's identity, sprite, endpoint and thickness information.
//
// ctx: The request context.
//
// returns: Return the 2d line's identity, sprite, endpoint and thickness information.
func (c *line2dBase) Info(ctx context.Context) (*osb.Line2dInfo, *http.Response, error) {
	body := osb.NewObject2dRequest(runtimeBindingValue[osb.Object2d](c.value))
	return c.api.Info(ctx).Object2dRequest(*body).Execute()
}

// StartAt: Sample the 2d line's start point at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2d line's start point at a time.
func (c *line2dBase) StartAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.StartAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// StateAt: Sample the 2d line's full sprite and line state at a time.
//
// ctx: The request context.
// options: A request to sample a 2D node.
//
// returns: Sample the 2d line's full sprite and line state at a time.
func (c *line2dBase) StateAt(ctx context.Context, options osbClient.Object2dStateOptions) (*osb.Line2dState, *http.Response, error) {
	body := osb.NewObject2dStateRequest(runtimeBindingValue[osb.Node2d](c.value), options.Time)
	return c.api.StateAt(ctx).Object2dStateRequest(*body).Execute()
}

// ThicknessAt: Sample the 2d line's thickness at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2d line's thickness at a time.
func (c *line2dBase) ThicknessAt(ctx context.Context, options osbClient.Object2dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.ThicknessAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}
