package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// maskBase is the stateless generated base client for Mask.
type maskBase struct{}

// api returns the generated Mask service bound to the shared stateless native bridge.
func (c maskBase) api() *osb.MaskService {
	return osb.StatelessAPI().MaskAPI
}

// Layer: Mask every sprite of a storyboard layer.
//
// ctx: The request context.
// options: `Mask.layer`.
//
// returns: The masked storyboard
func (c maskBase) Layer(ctx context.Context, options osbClient.MaskLayerOptions) (*osb.MaskLayerResult, *http.Response, error) {
	body := osb.NewMaskLayerRequest(options.Layer, options.Mask, options.Storyboard)
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	return c.api().Layer(ctx).MaskLayerRequest(*body).Execute()
}

// Sprite: Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
//
// ctx: The request context.
// options: `Mask.sprite`.
//
// returns: The masked sprite
func (c maskBase) Sprite(ctx context.Context, options osbClient.MaskSpriteOptions) (*osb.MaskSpriteResult, *http.Response, error) {
	body := osb.NewMaskSpriteRequest(options.Mask, options.Sprite)
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	return c.api().Sprite(ctx).MaskSpriteRequest(*body).Execute()
}
