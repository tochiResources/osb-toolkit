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
// returns: The sprite's animation metadata
func (c *Animation) Info(ctx context.Context) (*osbtk.AnimationMeta, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	return c.api.Info(ctx).HandleRequest(*body).Execute()
}
