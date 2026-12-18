package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// animationBase is the abstract generated base client for Animation.
type animationBase struct {
	*spriteBase
	api *osb.AnimationService
}

func newAnimationBase(api *osb.AnimationService, session *osb.ClientSession, owns bool, layer, sprite int32) *animationBase {
	return &animationBase{spriteBase: newSpriteBase(session.API.SpriteAPI, session, owns, layer, sprite), api: api}
}

// Configure: Set the animation's static configuration (name, export flags and After Effects-style in/out points) and return its information.
//
// ctx: The request context.
// options: Set a sprite's (or animation's) static configuration: name, export flags and After Effects-style in/out points. Output clips the commands to the points: commands crossing a point are split there and the state at the in point is held, like a texture switch, so motion stays continuous.
//
// returns: The configured animation information
func (c *animationBase) Configure(ctx context.Context, options osbClient.SpriteConfigureOptions) (*osb.AnimationInfo, *http.Response, error) {
	body := osb.NewSpriteConfigureRequest(c.layer, c.sprite)
	if options.CommandSplitThreshold != nil {
		body.SetCommandSplitThreshold(*options.CommandSplitThreshold)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.InPoint != nil {
		body.SetInPoint(*options.InPoint)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.OutPoint != nil {
		body.SetOutPoint(*options.OutPoint)
	}
	return c.api.Configure(ctx).SpriteConfigureRequest(*body).Execute()
}

// EndTime: Return the effective end time of the animation sprite in milliseconds.
//
// ctx: The request context.
//
// returns: The animation's effective end time in milliseconds
func (c *animationBase) EndTime(ctx context.Context) (float64, *http.Response, error) {
	body := osb.NewHandleRequest(c.layer, c.sprite)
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
func (c *animationBase) FrameAt(ctx context.Context, options osbClient.SpriteTimeOptions) (*osb.FrameIndexResult, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	return c.api.FrameAt(ctx).SpriteTimeRequest(*body).Execute()
}

// Info: Return the animation sprite's initial state and frame metadata.
//
// ctx: The request context.
//
// returns: The animation sprite's initial state and animation metadata
func (c *animationBase) Info(ctx context.Context) (*osb.AnimationInfo, *http.Response, error) {
	body := osb.NewHandleRequest(c.layer, c.sprite)
	return c.api.Info(ctx).HandleRequest(*body).Execute()
}

// LoopDuration: Return the duration of one complete animation loop in milliseconds.
//
// ctx: The request context.
//
// returns: The duration of one animation loop in milliseconds
func (c *animationBase) LoopDuration(ctx context.Context) (float64, *http.Response, error) {
	body := osb.NewHandleRequest(c.layer, c.sprite)
	value, resp, err := c.api.LoopDuration(ctx).HandleRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// StateAt: Sample the animation sprite's state at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The sampled animation sprite state
func (c *animationBase) StateAt(ctx context.Context, options osbClient.SpriteTimeOptions) (*osb.AnimationState, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	return c.api.StateAt(ctx).SpriteTimeRequest(*body).Execute()
}

// TexturePathAt: Return the frame-numbered texture path active at the requested time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The frame-numbered texture path at the time
func (c *animationBase) TexturePathAt(ctx context.Context, options osbClient.SpriteTimeOptions) (string, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.TexturePathAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}
