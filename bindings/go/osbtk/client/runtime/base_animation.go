package runtime

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// animationBase is the abstract generated base client for Animation.
type animationBase struct {
	api         *osbtk.AnimationService
	layer       int32
	sprite      int32
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newAnimationBase(api *osbtk.AnimationService, session *osbtk.ClientSession, owns bool, layer, sprite int32) *animationBase {
	return &animationBase{api: api, session: session, ownsSession: owns, layer: layer, sprite: sprite}
}

// Close releases this client's native bridge if it owns one.
func (c *animationBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *animationBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Layer returns the bound layer handle.
func (c *animationBase) Layer() int32 {
	return c.layer
}

// Sprite returns the bound sprite handle.
func (c *animationBase) Sprite() int32 {
	return c.sprite
}

// EndTime: Return the effective end time of the animation sprite in milliseconds.
//
// ctx: The request context.
//
// returns: The animation's effective end time in milliseconds
func (c *animationBase) EndTime(ctx context.Context) (float64, *http.Response, error) {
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
func (c *animationBase) FrameAt(ctx context.Context, options osbClient.SpriteTimeOptions) (*osbtk.FrameIndexResult, *http.Response, error) {
	body := osbtk.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	return c.api.FrameAt(ctx).SpriteTimeRequest(*body).Execute()
}

// Info: Return the animation sprite's initial state and frame metadata.
//
// ctx: The request context.
//
// returns: The animation sprite's initial state and animation metadata
func (c *animationBase) Info(ctx context.Context) (*osbtk.SpriteInfo, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	return c.api.Info(ctx).HandleRequest(*body).Execute()
}

// LoopDuration: Return the duration of one complete animation loop in milliseconds.
//
// ctx: The request context.
//
// returns: The duration of one animation loop in milliseconds
func (c *animationBase) LoopDuration(ctx context.Context) (float64, *http.Response, error) {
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
func (c *animationBase) TexturePathAt(ctx context.Context, options osbClient.SpriteTimeOptions) (string, *http.Response, error) {
	body := osbtk.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.TexturePathAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}
