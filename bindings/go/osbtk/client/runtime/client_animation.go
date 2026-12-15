package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Animation is the handle-bound OsbClient.
type Animation struct {
	api    *osbtk.AnimationService
	layer  int32
	sprite int32
}

// NewAnimation creates a Animation client bound to a layer/sprite handle pair.
func NewAnimation(api *osbtk.AnimationService, layer int32, sprite int32) *Animation {
	return &Animation{api: api, layer: layer, sprite: sprite}
}

// IsAnimation reports whether `value` is a `*Animation` client.
func IsAnimation(value any) bool {
	_, ok := value.(*Animation)
	return ok
}

// EndTime: Return the effective end time of the animation sprite in milliseconds.
//
// ctx: The request context.
//
// returns: The animation's effective end time in milliseconds
func (c *Animation) EndTime(ctx context.Context) (float64, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	value, resp, err := c.api.EndTime(ctx).HandleRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// FrameAt: Return the frame index active at the requested time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The active animation frame
func (c *Animation) FrameAt(ctx context.Context, options osbClient.SpriteTimeOptions) (*osbtk.FrameIndexResult, *http.Response, error) {
	body := osbtk.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	return c.api.FrameAt(ctx).SpriteTimeRequest(*body).Execute()
}

// Info: Return the animation sprite's initial state and frame metadata.
//
// ctx: The request context.
//
// returns: The animation sprite's initial state and animation metadata
func (c *Animation) Info(ctx context.Context) (*osbtk.SpriteInfo, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	return c.api.Info(ctx).HandleRequest(*body).Execute()
}

// LoopDuration: Return the duration of one complete animation loop in milliseconds.
//
// ctx: The request context.
//
// returns: The duration of one animation loop in milliseconds
func (c *Animation) LoopDuration(ctx context.Context) (float64, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	value, resp, err := c.api.LoopDuration(ctx).HandleRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// TexturePathAt: Return the frame-numbered texture path active at the requested time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The frame-numbered texture path at the time
func (c *Animation) TexturePathAt(ctx context.Context, options osbClient.SpriteTimeOptions) (string, *http.Response, error) {
	body := osbtk.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.TexturePathAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}
