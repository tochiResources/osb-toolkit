package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// sprite2dBase is the abstract generated base client for Sprite2d.
type sprite2dBase struct {
	node2dBase
	api         *osb.Sprite2dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newSprite2dBase(api *osb.Sprite2dService, session *osb.ClientSession, owns bool, values ...any) *sprite2dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &sprite2dBase{node2dBase: *newNode2dBase(session.API.Node2dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *sprite2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *sprite2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Additive: Apply an additive-blend command to the 2d sprite.
//
// ctx: The request context.
// options: An additive-blend mutation request for a 2D sprite.
//
// returns: Apply an additive-blend command to the 2d sprite.
func (c *sprite2dBase) Additive(ctx context.Context, options osbClient.Object2dAdditiveOptions) (*http.Response, error) {
	body := osb.NewObject2dAdditiveRequest()
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	_, resp, err := c.api.Additive(ctx).Object2dAdditiveRequest(*body).Execute()
	return resp, err
}

// AdditiveAt: Return whether the 2d sprite is additive at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Return whether the 2d sprite is additive at a time.
func (c *sprite2dBase) AdditiveAt(ctx context.Context, options osbClient.Object2dTimeOptions) (bool, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.AdditiveAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Configure: Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
//
// ctx: The request context.
// options: Set a 2D sprite's static configuration (the node configuration plus its texture).
//
// returns: Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
func (c *sprite2dBase) Configure(ctx context.Context, options osbClient.Sprite2dConfigureOptions) (*osb.Sprite2dInfo, *http.Response, error) {
	body := osb.NewSprite2dConfigureRequest()
	if options.ActiveSpans != nil {
		body.SetActiveSpans(options.ActiveSpans)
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
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	return c.api.Configure(ctx).Sprite2dConfigureRequest(*body).Execute()
}

// DofAt: Return the 2d sprite's depth-of-field fallback information at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Return the 2d sprite's depth-of-field fallback information at a time.
func (c *sprite2dBase) DofAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.DOFSpriteInfo, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	return c.api.DofAt(ctx).Object2dTimeRequest(*body).Execute()
}

// Info: Return the 2d sprite's identity, transform, texture and fallback information.
//
// ctx: The request context.
//
// returns: Return the 2d sprite's identity, transform, texture and fallback information.
func (c *sprite2dBase) Info(ctx context.Context) (*osb.Sprite2dInfo, *http.Response, error) {
	body := osb.NewObject2dRequest(runtimeBindingValue[osb.Object2d](c.value))
	return c.api.Info(ctx).Object2dRequest(*body).Execute()
}

// LodAt: Return the 2d sprite's level-of-detail fallback information at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Return the 2d sprite's level-of-detail fallback information at a time.
func (c *sprite2dBase) LodAt(ctx context.Context, options osbClient.Object2dTimeOptions) (*osb.LODSpriteInfo, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	return c.api.LodAt(ctx).Object2dTimeRequest(*body).Execute()
}

// StateAt: Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
//
// ctx: The request context.
// options: A request to sample a 2D node.
//
// returns: Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
func (c *sprite2dBase) StateAt(ctx context.Context, options osbClient.Object2dStateOptions) (*osb.Sprite2dState, *http.Response, error) {
	body := osb.NewObject2dStateRequest(runtimeBindingValue[osb.Node2d](c.value), options.Time)
	return c.api.StateAt(ctx).Object2dStateRequest(*body).Execute()
}

// TexturePathAt: Return the 2d sprite's active texture path at a time.
//
// ctx: The request context.
// options: An active-state query for a 2D object.
//
// returns: Return the 2d sprite's active texture path at a time.
func (c *sprite2dBase) TexturePathAt(ctx context.Context, options osbClient.Object2dTimeOptions) (string, *http.Response, error) {
	body := osb.NewObject2dTimeRequest(runtimeBindingValue[osb.Object2d](c.value), options.Time)
	value, resp, err := c.api.TexturePathAt(ctx).Object2dTimeRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// WriteOsb: Write the 2d sprite as .osb text.
//
// ctx: The request context.
// options: A `.osb` write request for a 2D object.
//
// returns: Write the 2d sprite as .osb text.
func (c *sprite2dBase) WriteOsb(ctx context.Context, options osbClient.Object2dWriteOsbOptions) (string, *http.Response, error) {
	body := osb.NewObject2dWriteOsbRequest()
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	value, resp, err := c.api.WriteOsb(ctx).Object2dWriteOsbRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}
