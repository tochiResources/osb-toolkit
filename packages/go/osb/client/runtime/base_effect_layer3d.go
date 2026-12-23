package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// effectLayer3dBase is the abstract generated base client for EffectLayer3d.
type effectLayer3dBase struct {
	layer3dBase
	api         *osb.EffectLayer3dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newEffectLayer3dBase(api *osb.EffectLayer3dService, session *osb.ClientSession, owns bool, values ...any) *effectLayer3dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &effectLayer3dBase{layer3dBase: *newLayer3dBase(session.API.Layer3dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *effectLayer3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *effectLayer3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// AddEffect: Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
//
// ctx: The request context.
// options: Add one effect to a 3D layer (`EffectLayer3d.addEffect`).
//
// returns: Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
func (c *effectLayer3dBase) AddEffect(ctx context.Context, options osbClient.EffectLayer3dAddOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewEffectLayer3dAddRequest(options.Effect, runtimeBindingValue[osb.Layer3d](c.value))
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	return c.api.AddEffect(ctx).EffectLayer3dAddRequest(*body).Execute()
}

// AddEffects: Add several effects to a 3D effect layer and return its effects.
//
// ctx: The request context.
// options: Add several effects to a 3D layer (`EffectLayer3d.addEffects`).
//
// returns: Add several effects to a 3D effect layer and return its effects.
func (c *effectLayer3dBase) AddEffects(ctx context.Context, options osbClient.EffectLayer3dAddEffectsOptions) (*osb.EffectsResult, *http.Response, error) {
	body := osb.NewEffectLayer3dAddEffectsRequest(options.Effects, runtimeBindingValue[osb.Layer3d](c.value))
	return c.api.AddEffects(ctx).EffectLayer3dAddEffectsRequest(*body).Execute()
}

// GetEffect: Look up one effect on a 3D effect layer by index.
//
// ctx: The request context.
// options: Look up one effect on a 3D layer (`EffectLayer3d.getEffect`).
//
// returns: Look up one effect on a 3D effect layer by index.
func (c *effectLayer3dBase) GetEffect(ctx context.Context, options osbClient.EffectLayer3dGetOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewEffectLayer3dGetRequest(options.Index, runtimeBindingValue[osb.Layer3d](c.value))
	return c.api.GetEffect(ctx).EffectLayer3dGetRequest(*body).Execute()
}

// GetEffects: Read the effects attached to a 3D effect layer.
//
// ctx: The request context.
//
// returns: Read the effects attached to a 3D effect layer.
func (c *effectLayer3dBase) GetEffects(ctx context.Context) (*osb.EffectsResult, *http.Response, error) {
	body := osb.NewEffectLayer3dGetEffectsRequest(runtimeBindingValue[osb.Layer3d](c.value))
	return c.api.GetEffects(ctx).EffectLayer3dGetEffectsRequest(*body).Execute()
}

// RemoveEffect: Remove one effect from a 3D effect layer by index and return the removed effect.
//
// ctx: The request context.
// options: Remove one effect from a 3D layer (`EffectLayer3d.removeEffect`).
//
// returns: Remove one effect from a 3D effect layer by index and return the removed effect.
func (c *effectLayer3dBase) RemoveEffect(ctx context.Context, options osbClient.EffectLayer3dRemoveOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewEffectLayer3dRemoveRequest(options.Index, runtimeBindingValue[osb.Layer3d](c.value))
	return c.api.RemoveEffect(ctx).EffectLayer3dRemoveRequest(*body).Execute()
}

// RemoveEffects: Remove several effects from a 3D effect layer by index and return the removed effects.
//
// ctx: The request context.
// options: Remove several effects from a 3D layer (`EffectLayer3d.removeEffects`).
//
// returns: Remove several effects from a 3D effect layer by index and return the removed effects.
func (c *effectLayer3dBase) RemoveEffects(ctx context.Context, options osbClient.EffectLayer3dRemoveEffectsOptions) (*osb.EffectsResult, *http.Response, error) {
	body := osb.NewEffectLayer3dRemoveEffectsRequest(options.Indexes, runtimeBindingValue[osb.Layer3d](c.value))
	return c.api.RemoveEffects(ctx).EffectLayer3dRemoveEffectsRequest(*body).Execute()
}
