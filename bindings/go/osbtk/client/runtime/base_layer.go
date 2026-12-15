package runtime

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// layerBase is the abstract generated base client for Layer.
type layerBase struct {
	api         *osbtk.LayerService
	handle      int32
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newLayerBase(api *osbtk.LayerService, session *osbtk.ClientSession, owns bool, handle int32) *layerBase {
	return &layerBase{api: api, session: session, ownsSession: owns, handle: handle}
}

// Close releases this client's native bridge if it owns one.
func (c *layerBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *layerBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Handle returns the bound layer handle.
func (c *layerBase) Handle() int32 {
	return c.handle
}

// AddIndex: Record a depth index on the layer or group for ordering diagnostics and exports.
//
// ctx: The request context.
// options: Record a depth index on a group.
//
// returns: The depth index was recorded on the layer or group
func (c *layerBase) AddIndex(ctx context.Context, options osbClient.GroupAddIndexOptions) (*http.Response, error) {
	body := osbtk.NewGroupAddIndexRequest(options.Index, c.handle)
	_, resp, err := c.api.AddIndex(ctx).GroupAddIndexRequest(*body).Execute()
	return resp, err
}

// ChangePosition: Move the layer or group to a different standard osu! layer.
//
// ctx: The request context.
// options: Move a group to another osu! layer (`ChangePosition`).
//
// returns: The layer or group was moved to the requested osu! layer
func (c *layerBase) ChangePosition(ctx context.Context, options osbClient.GroupChangePositionOptions) (*http.Response, error) {
	body := osbtk.NewGroupChangePositionRequest(c.handle, options.OsbLayer)
	_, resp, err := c.api.ChangePosition(ctx).GroupChangePositionRequest(*body).Execute()
	return resp, err
}

// CreateAnimation: Create an animation sprite on a layer or group and return its layer/sprite handle.
//
// ctx: The request context.
// options: Create an animation sprite.
//
// returns: The new animation handle on the layer or group
func (c *layerBase) CreateAnimation(ctx context.Context, options osbClient.CreateAnimationOptions) (*Animation, *http.Response, error) {
	body := osbtk.NewCreateAnimationRequest(options.FrameDelay, options.Frames, options.LoopType, options.Origin, options.Path, options.Position)
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	body.SetLayerHandle(c.handle)
	handle, resp, err := c.api.CreateAnimation(ctx).CreateAnimationRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newAnimationFromSession(c.session, handle.Layer, handle.Sprite, false), resp, nil
}

// CreateGroup: Create a nested child group under this layer or group and return its handle.
//
// ctx: The request context.
//
// returns: The created group handle inside the parent group
func (c *layerBase) CreateGroup(ctx context.Context) (*Group, *http.Response, error) {
	body := osbtk.NewGroupRequest(c.handle)
	handle, resp, err := c.api.CreateGroup(ctx).GroupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newGroupFromSession(c.session, handle.Layer, false), resp, nil
}

// CreateSample: Create a sound sample on a layer or group and return its layer/sample handle.
//
// ctx: The request context.
// options: Create a sound sample on a layer.
//
// returns: The new sample handle on the layer or group
func (c *layerBase) CreateSample(ctx context.Context, options osbClient.CreateSampleOptions) (*Sample, *http.Response, error) {
	body := osbtk.NewCreateSampleRequest(options.Path, options.Time)
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	body.SetLayerHandle(c.handle)
	if options.Volume != nil {
		body.SetVolume(*options.Volume)
	}
	handle, resp, err := c.api.CreateSample(ctx).CreateSampleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newSampleFromSession(c.session, handle.Layer, handle.Sample, false), resp, nil
}

// CreateSprite: Create a sprite on a layer or group and return its layer/sprite handle.
//
// ctx: The request context.
// options: Create a sprite.
//
// returns: The new sprite handle on the layer or group
func (c *layerBase) CreateSprite(ctx context.Context, options osbClient.CreateSpriteOptions) (*Sprite, *http.Response, error) {
	body := osbtk.NewCreateSpriteRequest(options.Origin, options.Path)
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	body.SetLayerHandle(c.handle)
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	handle, resp, err := c.api.CreateSprite(ctx).CreateSpriteRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newSpriteFromSession(c.session, handle.Layer, handle.Sprite, false), resp, nil
}

// Discard: Discard the layer or group and its contents from the storyboard, returning the top-level layer count.
//
// ctx: The request context.
//
// returns: The remaining top-level layer count
func (c *layerBase) Discard(ctx context.Context) (int32, *http.Response, error) {
	body := osbtk.NewGroupRequest(c.handle)
	value, resp, err := c.api.Discard(ctx).GroupRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.LayerCount, resp, nil
}

// DiscardSprite: Exclude a sprite from storyboard output and report whether it existed.
//
// ctx: The request context.
// sprite: The sprite handle.
//
// returns: Whether the sprite was discarded
func (c *layerBase) DiscardSprite(ctx context.Context, sprite int32) (bool, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.handle, sprite)
	value, resp, err := c.api.DiscardSprite(ctx).HandleRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Flush: Flush zero-duration sprites from the layer or group and return the removed count.
//
// ctx: The request context.
//
// returns: The number of sprites removed
func (c *layerBase) Flush(ctx context.Context) (int32, *http.Response, error) {
	body := osbtk.NewGroupRequest(c.handle)
	value, resp, err := c.api.Flush(ctx).GroupRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Removed, resp, nil
}

// Indexes: Return the layer or group's recorded depth indexes with their lowest and highest bounds.
//
// ctx: The request context.
//
// returns: The layer or group's indexes and bounds
func (c *layerBase) Indexes(ctx context.Context) (*osbtk.GroupIndexesResult, *http.Response, error) {
	body := osbtk.NewGroupRequest(c.handle)
	return c.api.Indexes(ctx).GroupRequest(*body).Execute()
}

// MoveToBottom: Move the layer or group first among its siblings so it draws below them.
//
// ctx: The request context.
//
// returns: The layer or group was moved to draw below its siblings
func (c *layerBase) MoveToBottom(ctx context.Context) (*http.Response, error) {
	body := osbtk.NewGroupRequest(c.handle)
	_, resp, err := c.api.MoveToBottom(ctx).GroupRequest(*body).Execute()
	return resp, err
}

// MoveToTop: Move the layer or group last among its siblings so it draws above them.
//
// ctx: The request context.
//
// returns: The layer or group was moved to draw above its siblings
func (c *layerBase) MoveToTop(ctx context.Context) (*http.Response, error) {
	body := osbtk.NewGroupRequest(c.handle)
	_, resp, err := c.api.MoveToTop(ctx).GroupRequest(*body).Execute()
	return resp, err
}

// ReverseDepth: Set whether the layer or group emits its children in reverse depth order.
//
// ctx: The request context.
// options: Set a group's reverse-depth flag.
//
// returns: The layer or group reverse-depth flag was updated
func (c *layerBase) ReverseDepth(ctx context.Context, options osbClient.GroupReverseDepthOptions) (*http.Response, error) {
	body := osbtk.NewGroupReverseDepthRequest(c.handle, options.Value)
	_, resp, err := c.api.ReverseDepth(ctx).GroupReverseDepthRequest(*body).Execute()
	return resp, err
}

// Samples: Return the sound samples attached to the layer or group.
//
// ctx: The request context.
//
// returns: The layer or group's sound samples
func (c *layerBase) Samples(ctx context.Context) (*osbtk.SamplesResult, *http.Response, error) {
	body := osbtk.NewGroupRequest(c.handle)
	return c.api.Samples(ctx).GroupRequest(*body).Execute()
}

// Sprites: Return the sprites attached to the layer or group.
//
// ctx: The request context.
//
// returns: The layer or group's sprites
func (c *layerBase) Sprites(ctx context.Context) (*osbtk.SpritesResult, *http.Response, error) {
	body := osbtk.NewGroupRequest(c.handle)
	return c.api.Sprites(ctx).GroupRequest(*body).Execute()
}
