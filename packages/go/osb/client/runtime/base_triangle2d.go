package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// triangle2dBase is the abstract generated base client for Triangle2d.
type triangle2dBase struct {
	sprite2dBase
	api         *osb.Triangle2dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newTriangle2dBase(api *osb.Triangle2dService, session *osb.ClientSession, owns bool, values ...any) *triangle2dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &triangle2dBase{sprite2dBase: *newSprite2dBase(session.API.Sprite2dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *triangle2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *triangle2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Configure: Set the 2d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
//
// ctx: The request context.
// options: Set a 2D triangle's static configuration and geometry.
//
// returns: Set the 2d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
func (c *triangle2dBase) Configure(ctx context.Context, options osbClient.Triangle2dConfigureOptions) (*osb.Triangle2dInfo, *http.Response, error) {
	body := osb.NewTriangle2dConfigureRequest()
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
	if options.Points != nil {
		body.SetPoints(options.Points)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	return c.api.Configure(ctx).Triangle2dConfigureRequest(*body).Execute()
}

// Info: Return the 2d triangle's identity, sprite, points and bitmap-size information.
//
// ctx: The request context.
//
// returns: Return the 2d triangle's identity, sprite, points and bitmap-size information.
func (c *triangle2dBase) Info(ctx context.Context) (*osb.Triangle2dInfo, *http.Response, error) {
	body := osb.NewObject2dRequest(runtimeBindingValue[osb.Object2d](c.value))
	return c.api.Info(ctx).Object2dRequest(*body).Execute()
}

// PointsAt: Sample the 2d triangle's points at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Sample the 2d triangle's points at a time.
func (c *triangle2dBase) PointsAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.PointListResult, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	return c.api.PointsAt(ctx).Object2dTimeRequest(*body).Execute()
}

// StateAt: Sample the 2d triangle's full sprite and triangle state at a time.
//
// ctx: The request context.
// options: A request to sample a 2D node.
//
// returns: Sample the 2d triangle's full sprite and triangle state at a time.
func (c *triangle2dBase) StateAt(ctx context.Context, options osbClient.Object2dStateOptions) (*osb.Triangle2dState, *http.Response, error) {
	body := osb.NewObject2dStateRequest(runtimeBindingValue[osb.Node2d](c.value), options.Time)
	return c.api.StateAt(ctx).Object2dStateRequest(*body).Execute()
}
