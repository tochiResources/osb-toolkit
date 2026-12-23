package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// triangle3dBase is the abstract generated base client for Triangle3d.
type triangle3dBase struct {
	sprite3dBase
	api         *osb.Triangle3dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newTriangle3dBase(api *osb.Triangle3dService, session *osb.ClientSession, owns bool, values ...any) *triangle3dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &triangle3dBase{sprite3dBase: *newSprite3dBase(session.API.Sprite3dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *triangle3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *triangle3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Configure: Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
//
// ctx: The request context.
// options: Set a 3D triangle's static configuration and geometry.
//
// returns: Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
func (c *triangle3dBase) Configure(ctx context.Context, options osbClient.Triangle3dConfigureOptions) (*osb.Triangle3dInfo, *http.Response, error) {
	body := osb.NewTriangle3dConfigureRequest()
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
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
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
	if options.SortIndex != nil {
		body.SetSortIndex(*options.SortIndex)
	}
	if options.Sorter != nil {
		body.SetSorter(*options.Sorter)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.ZDepth != nil {
		body.SetZDepth(*options.ZDepth)
	}
	return c.api.Configure(ctx).Triangle3dConfigureRequest(*body).Execute()
}

// Info: Return the 3d triangle's identity, sprite, points and bitmap-size information.
//
// ctx: The request context.
//
// returns: Return the 3d triangle's identity, sprite, points and bitmap-size information.
func (c *triangle3dBase) Info(ctx context.Context) (*osb.Triangle3dInfo, *http.Response, error) {
	body := osb.NewObject3dRequest(runtimeBindingValue[osb.Object3d](c.value))
	return c.api.Info(ctx).Object3dRequest(*body).Execute()
}

// PointsAt: Sample the 3d triangle's points at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3d triangle's points at a time.
func (c *triangle3dBase) PointsAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.PointListResult, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	return c.api.PointsAt(ctx).Object3dTimeRequest(*body).Execute()
}

// StateAt: Sample the 3d triangle's full sprite and triangle state at a time.
//
// ctx: The request context.
// options: A request to sample a 3D node.
//
// returns: Sample the 3d triangle's full sprite and triangle state at a time.
func (c *triangle3dBase) StateAt(ctx context.Context, options osbClient.Object3dStateOptions) (*osb.Triangle3dState, *http.Response, error) {
	body := osb.NewObject3dStateRequest(runtimeBindingValue[osb.Node3d](c.value), options.Time)
	return c.api.StateAt(ctx).Object3dStateRequest(*body).Execute()
}
