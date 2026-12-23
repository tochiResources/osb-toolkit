package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// paintEffectsBase is the stateless generated base client for PaintEffects.
type paintEffectsBase struct{}

// api returns the generated PaintEffects service bound to the shared stateless native bridge.
func (c paintEffectsBase) api() *osb.PaintEffectsService {
	return osb.StatelessAPI().PaintEffectsAPI
}

// CreatePaint: Create a configured `Paint` Paint effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Paint` Paint effect.
//
// returns: The configured effect model
func (c paintEffectsBase) CreatePaint(ctx context.Context, options osbClient.CreatePaintOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreatePaintRequest()
	if options.OnTransparent != nil {
		body.SetOnTransparent(*options.OnTransparent)
	}
	return c.api().CreatePaint(ctx).CreatePaintRequest(*body).Execute()
}
