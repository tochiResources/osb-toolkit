package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// effectLayerBase is the abstract generated base client for EffectLayer.
type effectLayerBase struct {
	layerBase
	api         *osb.EffectLayerService
	handle      int32
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newEffectLayerBase(api *osb.EffectLayerService, session *osb.ClientSession, owns bool, handle int32) *effectLayerBase {
	return &effectLayerBase{api: api, session: session, ownsSession: owns, handle: handle}
}

// Close releases this client's native bridge if it owns one.
func (c *effectLayerBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *effectLayerBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Handle returns the bound layer handle.
func (c *effectLayerBase) Handle() int32 {
	return c.handle
}

// AddEffect: Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
//
// ctx: The request context.
// options: Add one effect to a layer handle (`EffectLayer.addEffect`).
//
// returns: Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
func (c *effectLayerBase) AddEffect(ctx context.Context, options osbClient.EffectLayerAddOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewEffectLayerAddRequest(options.Effect)
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	body.SetLayer(c.handle)
	return c.api.AddEffect(ctx).EffectLayerAddRequest(*body).Execute()
}

// AddEffects: Add several effects to an effect layer and return its effects.
//
// ctx: The request context.
// options: Add several effects to a layer handle (`EffectLayer.addEffects`).
//
// returns: Add several effects to an effect layer and return its effects.
func (c *effectLayerBase) AddEffects(ctx context.Context, options osbClient.EffectLayerAddEffectsOptions) (*osb.EffectsResult, *http.Response, error) {
	body := osb.NewEffectLayerAddEffectsRequest(options.Effects)
	body.SetLayer(c.handle)
	return c.api.AddEffects(ctx).EffectLayerAddEffectsRequest(*body).Execute()
}

// GetEffect: Look up one effect on an effect layer by index.
//
// ctx: The request context.
// options: Look up one effect on a layer handle (`EffectLayer.getEffect`).
//
// returns: Look up one effect on an effect layer by index.
func (c *effectLayerBase) GetEffect(ctx context.Context, options osbClient.EffectLayerGetOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewEffectLayerGetRequest(options.Index)
	body.SetLayer(c.handle)
	return c.api.GetEffect(ctx).EffectLayerGetRequest(*body).Execute()
}

// GetEffects: Read the effects attached to an effect layer.
//
// ctx: The request context.
//
// returns: Read the effects attached to an effect layer.
func (c *effectLayerBase) GetEffects(ctx context.Context) (*osb.EffectsResult, *http.Response, error) {
	body := osb.NewEffectLayerGetEffectsRequest()
	body.SetLayer(c.handle)
	return c.api.GetEffects(ctx).EffectLayerGetEffectsRequest(*body).Execute()
}

// RemoveEffect: Remove one effect from an effect layer by index and return the removed effect.
//
// ctx: The request context.
// options: Remove one effect from a layer handle (`EffectLayer.removeEffect`).
//
// returns: Remove one effect from an effect layer by index and return the removed effect.
func (c *effectLayerBase) RemoveEffect(ctx context.Context, options osbClient.EffectLayerRemoveOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewEffectLayerRemoveRequest(options.Index)
	body.SetLayer(c.handle)
	return c.api.RemoveEffect(ctx).EffectLayerRemoveRequest(*body).Execute()
}

// RemoveEffects: Remove several effects from an effect layer by index and return the removed effects.
//
// ctx: The request context.
// options: Remove several effects from a layer handle (`EffectLayer.removeEffects`).
//
// returns: Remove several effects from an effect layer by index and return the removed effects.
func (c *effectLayerBase) RemoveEffects(ctx context.Context, options osbClient.EffectLayerRemoveEffectsOptions) (*osb.EffectsResult, *http.Response, error) {
	body := osb.NewEffectLayerRemoveEffectsRequest(options.Indexes)
	body.SetLayer(c.handle)
	return c.api.RemoveEffects(ctx).EffectLayerRemoveEffectsRequest(*body).Execute()
}
