package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Animation is the handle-bound clean client.
type Animation struct {
	api    *osbtk.AnimationService
	layer  int32
	sprite int32
}

func NewAnimation(api *osbtk.AnimationService, layer int32, sprite int32) *Animation {
	return &Animation{api: api, layer: layer, sprite: sprite}
}

func IsAnimation(value any) bool {
	_, ok := value.(*Animation)
	return ok
}

// EndTime: A sprite handle pair.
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

// FrameAt: A sprite handle pair plus a sample time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The active animation frame
func (c *Animation) FrameAt(ctx context.Context, options clean.SpriteTimeOptions) (*osbtk.FrameIndexResult, *http.Response, error) {
	body := osbtk.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	return c.api.FrameAt(ctx).SpriteTimeRequest(*body).Execute()
}

// Info: A sprite handle pair.
//
// ctx: The request context.
//
// returns: The animation sprite's initial state and animation metadata
func (c *Animation) Info(ctx context.Context) (*osbtk.SpriteInfo, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	return c.api.Info(ctx).HandleRequest(*body).Execute()
}

// LoopDuration: A sprite handle pair.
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

// TexturePathAt: A sprite handle pair plus a sample time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The frame-numbered texture path at the time
func (c *Animation) TexturePathAt(ctx context.Context, options clean.SpriteTimeOptions) (string, *http.Response, error) {
	body := osbtk.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.TexturePathAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}
