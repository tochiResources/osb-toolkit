package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// effectLayer2dBase is the abstract generated base client for EffectLayer2d.
type effectLayer2dBase struct {
	layer2dBase
	api         *osb.EffectLayer2dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newEffectLayer2dBase(api *osb.EffectLayer2dService, session *osb.ClientSession, owns bool, values ...any) *effectLayer2dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &effectLayer2dBase{layer2dBase: *newLayer2dBase(session.API.Layer2dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *effectLayer2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *effectLayer2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// AddEffect: Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
//
// ctx: The request context.
// options: Add one effect to a 2D layer (`EffectLayer2d.addEffect`).
//
// returns: Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
func (c *effectLayer2dBase) AddEffect(ctx context.Context, options osbClient.EffectLayer2dAddOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewEffectLayer2dAddRequest(options.Effect, runtimeBindingValue[osb.Layer2d](c.value))
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	return c.api.AddEffect(ctx).EffectLayer2dAddRequest(*body).Execute()
}

// AddEffects: Add several effects to a 2D effect layer and return its effects.
//
// ctx: The request context.
// options: Add several effects to a 2D layer (`EffectLayer2d.addEffects`).
//
// returns: Add several effects to a 2D effect layer and return its effects.
func (c *effectLayer2dBase) AddEffects(ctx context.Context, options osbClient.EffectLayer2dAddEffectsOptions) (*osb.EffectsResult, *http.Response, error) {
	body := osb.NewEffectLayer2dAddEffectsRequest(options.Effects, runtimeBindingValue[osb.Layer2d](c.value))
	return c.api.AddEffects(ctx).EffectLayer2dAddEffectsRequest(*body).Execute()
}

// GetEffect: Look up one effect on a 2D effect layer by index.
//
// ctx: The request context.
// options: Look up one effect on a 2D layer (`EffectLayer2d.getEffect`).
//
// returns: Look up one effect on a 2D effect layer by index.
func (c *effectLayer2dBase) GetEffect(ctx context.Context, options osbClient.EffectLayer2dGetOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewEffectLayer2dGetRequest(options.Index, runtimeBindingValue[osb.Layer2d](c.value))
	return c.api.GetEffect(ctx).EffectLayer2dGetRequest(*body).Execute()
}

// GetEffects: Read the effects attached to a 2D effect layer.
//
// ctx: The request context.
//
// returns: Read the effects attached to a 2D effect layer.
func (c *effectLayer2dBase) GetEffects(ctx context.Context) (*osb.EffectsResult, *http.Response, error) {
	body := osb.NewEffectLayer2dGetEffectsRequest(runtimeBindingValue[osb.Layer2d](c.value))
	return c.api.GetEffects(ctx).EffectLayer2dGetEffectsRequest(*body).Execute()
}

// RemoveEffect: Remove one effect from a 2D effect layer by index and return the removed effect.
//
// ctx: The request context.
// options: Remove one effect from a 2D layer (`EffectLayer2d.removeEffect`).
//
// returns: Remove one effect from a 2D effect layer by index and return the removed effect.
func (c *effectLayer2dBase) RemoveEffect(ctx context.Context, options osbClient.EffectLayer2dRemoveOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewEffectLayer2dRemoveRequest(options.Index, runtimeBindingValue[osb.Layer2d](c.value))
	return c.api.RemoveEffect(ctx).EffectLayer2dRemoveRequest(*body).Execute()
}

// RemoveEffects: Remove several effects from a 2D effect layer by index and return the removed effects.
//
// ctx: The request context.
// options: Remove several effects from a 2D layer (`EffectLayer2d.removeEffects`).
//
// returns: Remove several effects from a 2D effect layer by index and return the removed effects.
func (c *effectLayer2dBase) RemoveEffects(ctx context.Context, options osbClient.EffectLayer2dRemoveEffectsOptions) (*osb.EffectsResult, *http.Response, error) {
	body := osb.NewEffectLayer2dRemoveEffectsRequest(options.Indexes, runtimeBindingValue[osb.Layer2d](c.value))
	return c.api.RemoveEffects(ctx).EffectLayer2dRemoveEffectsRequest(*body).Execute()
}
