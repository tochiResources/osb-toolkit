package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Layer is the handle-bound OsbClient layer.
type Layer struct {
	api        *osbtk.LayerService
	sprites    *osbtk.SpriteService
	animations *osbtk.AnimationService
	samples    *osbtk.SampleService
	handle     int32
}

// NewLayer creates a layer client bound to the given handle.
func NewLayer(api *osbtk.LayerService, sprites *osbtk.SpriteService, handle int32) *Layer {
	return &Layer{api: api, sprites: sprites, handle: handle}
}

// NewLayerWithServices creates a layer client bound to the given handle with animation and sample services.
func NewLayerWithServices(api *osbtk.LayerService, sprites *osbtk.SpriteService, handle int32, animations *osbtk.AnimationService, samples *osbtk.SampleService) *Layer {
	return &Layer{api: api, sprites: sprites, animations: animations, samples: samples, handle: handle}
}

// IsLayer reports whether `value` is a `*Layer` client.
func IsLayer(value any) bool {
	_, ok := value.(*Layer)
	return ok
}

// AddIndex: Acknowledged
//
// ctx: The request context.
// options: Record a depth index on a segment.
//
// returns: Acknowledged
func (c *Layer) AddIndex(ctx context.Context, options osbClient.SegmentAddIndexOptions) (*http.Response, error) {
	body := osbtk.NewSegmentAddIndexRequest(options.Index, c.handle)
	_, resp, err := c.api.AddIndex(ctx).SegmentAddIndexRequest(*body).Execute()
	return resp, err
}

// ChangePosition: Acknowledged
//
// ctx: The request context.
// options: Move a segment to another osu! layer (`ChangePosition`).
//
// returns: Acknowledged
func (c *Layer) ChangePosition(ctx context.Context, options osbClient.SegmentChangePositionOptions) (*http.Response, error) {
	body := osbtk.NewSegmentChangePositionRequest(c.handle, options.OsbLayer)
	_, resp, err := c.api.ChangePosition(ctx).SegmentChangePositionRequest(*body).Execute()
	return resp, err
}

// Clean: The number of sprites removed
//
// ctx: The request context.
//
// returns: The number of sprites removed
func (c *Layer) Clean(ctx context.Context) (int32, *http.Response, error) {
	body := osbtk.NewSegmentRequest(c.handle)
	value, resp, err := c.api.Clean(ctx).SegmentRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Removed, resp, nil
}

// CreateAnimation: The new animation handle
//
// ctx: The request context.
// options: Create an animation sprite.
//
// returns: The new animation handle
func (c *Layer) CreateAnimation(ctx context.Context, options osbClient.CreateAnimationOptions) (*Animation, *http.Response, error) {
	body := osbtk.NewCreateAnimationRequest(options.FrameDelay, options.Frames, options.LoopType, options.Origin, options.Path, options.Position)
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	body.SetLayerHandle(c.handle)
	handle, resp, err := c.api.CreateAnimation(ctx).CreateAnimationRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return NewAnimation(c.animations, handle.Layer, handle.Sprite), resp, nil
}

// CreateSample: The new sample handle
//
// ctx: The request context.
// options: Create a sound sample on a layer.
//
// returns: The new sample handle
func (c *Layer) CreateSample(ctx context.Context, options osbClient.CreateSampleOptions) (*Sample, *http.Response, error) {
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
	return NewSample(c.samples, handle.Layer, handle.Sample), resp, nil
}

// CreateSegment: The new segment handle
//
// ctx: The request context.
//
// returns: The new segment handle
func (c *Layer) CreateSegment(ctx context.Context) (*Layer, *http.Response, error) {
	body := osbtk.NewSegmentRequest(c.handle)
	handle, resp, err := c.api.CreateSegment(ctx).SegmentRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return NewLayerWithServices(c.api, c.sprites, handle.Layer, c.animations, c.samples), resp, nil
}

// CreateSprite: The new sprite handle
//
// ctx: The request context.
// options: Create a sprite.
//
// returns: The new sprite handle
func (c *Layer) CreateSprite(ctx context.Context, options osbClient.CreateSpriteOptions) (*Sprite, *http.Response, error) {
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
	return NewSprite(c.sprites, handle.Layer, handle.Sprite), resp, nil
}

// Discard: The remaining top-level layer count
//
// ctx: The request context.
//
// returns: The remaining top-level layer count
func (c *Layer) Discard(ctx context.Context) (int32, *http.Response, error) {
	body := osbtk.NewSegmentRequest(c.handle)
	value, resp, err := c.api.Discard(ctx).SegmentRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.LayerCount, resp, nil
}

// DiscardSprite: Whether the sprite was discarded
//
// ctx: The request context.
// sprite: The sprite handle.
//
// returns: Whether the sprite was discarded
func (c *Layer) DiscardSprite(ctx context.Context, sprite int32) (bool, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.handle, sprite)
	value, resp, err := c.api.DiscardSprite(ctx).HandleRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Indexes: The segment's indexes and bounds
//
// ctx: The request context.
//
// returns: The segment's indexes and bounds
func (c *Layer) Indexes(ctx context.Context) (*osbtk.SegmentIndexesResult, *http.Response, error) {
	body := osbtk.NewSegmentRequest(c.handle)
	return c.api.Indexes(ctx).SegmentRequest(*body).Execute()
}

// MoveToBottom: Acknowledged
//
// ctx: The request context.
//
// returns: Acknowledged
func (c *Layer) MoveToBottom(ctx context.Context) (*http.Response, error) {
	body := osbtk.NewSegmentRequest(c.handle)
	_, resp, err := c.api.MoveToBottom(ctx).SegmentRequest(*body).Execute()
	return resp, err
}

// MoveToTop: Acknowledged
//
// ctx: The request context.
//
// returns: Acknowledged
func (c *Layer) MoveToTop(ctx context.Context) (*http.Response, error) {
	body := osbtk.NewSegmentRequest(c.handle)
	_, resp, err := c.api.MoveToTop(ctx).SegmentRequest(*body).Execute()
	return resp, err
}

// ReverseDepth: Acknowledged
//
// ctx: The request context.
// options: Set a segment's reverse-depth flag.
//
// returns: Acknowledged
func (c *Layer) ReverseDepth(ctx context.Context, options osbClient.SegmentReverseDepthOptions) (*http.Response, error) {
	body := osbtk.NewSegmentReverseDepthRequest(c.handle, options.Value)
	_, resp, err := c.api.ReverseDepth(ctx).SegmentReverseDepthRequest(*body).Execute()
	return resp, err
}

// Samples: The layer's sound samples
//
// ctx: The request context.
//
// returns: The layer's sound samples
func (c *Layer) Samples(ctx context.Context) (*osbtk.SamplesResult, *http.Response, error) {
	body := osbtk.NewSegmentRequest(c.handle)
	return c.api.Samples(ctx).SegmentRequest(*body).Execute()
}

// Sprites: The layer's sprites
//
// ctx: The request context.
//
// returns: The layer's sprites
func (c *Layer) Sprites(ctx context.Context) (*osbtk.SpritesResult, *http.Response, error) {
	body := osbtk.NewSegmentRequest(c.handle)
	return c.api.Sprites(ctx).SegmentRequest(*body).Execute()
}
