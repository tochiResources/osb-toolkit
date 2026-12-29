package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// line3dBase is the abstract generated base client for Line3d.
type line3dBase struct {
	sprite3dBase
	api         *osb.Line3dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newLine3dBase(api *osb.Line3dService, session *osb.ClientSession, owns bool, values ...any) *line3dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &line3dBase{sprite3dBase: *newSprite3dBase(session.API.Sprite3dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *line3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *line3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Configure: Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
//
// ctx: The request context.
// options: Set a 3D line's static configuration and geometry.
//
// returns: Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
func (c *line3dBase) Configure(ctx context.Context, options osbClient.Line3dConfigureOptions) (*osb.Line3dInfo, *http.Response, error) {
	body := osb.NewLine3dConfigureRequest()
	if options.ActiveSpans != nil {
		body.SetActiveSpans(options.ActiveSpans)
	}
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.CapOverlap != nil {
		body.SetCapOverlap(*options.CapOverlap)
	}
	if options.CapSprite != nil {
		body.SetCapSprite(*options.CapSprite)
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
	if options.EdgeOverlap != nil {
		body.SetEdgeOverlap(*options.EdgeOverlap)
	}
	if options.EdgeSprite != nil {
		body.SetEdgeSprite(*options.EdgeSprite)
	}
	if options.Effects != nil {
		body.SetEffects(options.Effects)
	}
	if options.EnableEndCap != nil {
		body.SetEnableEndCap(*options.EnableEndCap)
	}
	if options.EnableStartCap != nil {
		body.SetEnableStartCap(*options.EnableStartCap)
	}
	if options.End != nil {
		body.SetEnd(options.End)
	}
	if options.EndThickness != nil {
		body.SetEndThickness(options.EndThickness)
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
	if options.OrientedCaps != nil {
		body.SetOrientedCaps(*options.OrientedCaps)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.SortIndex != nil {
		body.SetSortIndex(*options.SortIndex)
	}
	if options.Sorter != nil {
		body.SetSorter(*options.Sorter)
	}
	if options.Start != nil {
		body.SetStart(options.Start)
	}
	if options.StartThickness != nil {
		body.SetStartThickness(options.StartThickness)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.Thickness != nil {
		body.SetThickness(options.Thickness)
	}
	if options.ZDepth != nil {
		body.SetZDepth(*options.ZDepth)
	}
	return c.api.Configure(ctx).Line3dConfigureRequest(*body).Execute()
}

// EndAt: Sample the 3d line's end point at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3d line's end point at a time.
func (c *line3dBase) EndAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.EndAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Info: Return the 3d line's identity, sprite, endpoint and thickness information.
//
// ctx: The request context.
//
// returns: Return the 3d line's identity, sprite, endpoint and thickness information.
func (c *line3dBase) Info(ctx context.Context) (*osb.Line3dInfo, *http.Response, error) {
	body := osb.NewObject3dRequest(runtimeBindingValue[osb.Object3d](c.value))
	return c.api.Info(ctx).Object3dRequest(*body).Execute()
}

// StartAt: Sample the 3d line's start point at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3d line's start point at a time.
func (c *line3dBase) StartAt(ctx context.Context, options osbClient.Object3dTimeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.StartAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// StateAt: Sample the 3d line's full sprite and line state at a time.
//
// ctx: The request context.
// options: A request to sample a 3D node.
//
// returns: Sample the 3d line's full sprite and line state at a time.
func (c *line3dBase) StateAt(ctx context.Context, options osbClient.Object3dStateOptions) (*osb.Line3dState, *http.Response, error) {
	body := osb.NewObject3dStateRequest(runtimeBindingValue[osb.Node3d](c.value), options.Time)
	return c.api.StateAt(ctx).Object3dStateRequest(*body).Execute()
}

// ThicknessAt: Sample the 3d line's thickness at a time.
//
// ctx: The request context.
// options: An active-state query for a 3D object.
//
// returns: Sample the 3d line's thickness at a time.
func (c *line3dBase) ThicknessAt(ctx context.Context, options osbClient.Object3dTimeOptions) (float64, *http.Response, error) {
	body := osb.NewObject3dTimeRequest(runtimeBindingValue[osb.Object3d](c.value), options.Time)
	value, resp, err := c.api.ThicknessAt(ctx).Object3dTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}
