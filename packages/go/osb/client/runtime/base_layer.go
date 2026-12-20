package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// layerBase is the abstract generated base client for Layer.
type layerBase struct {
	api         *osb.LayerService
	handle      int32
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newLayerBase(api *osb.LayerService, session *osb.ClientSession, owns bool, handle int32) *layerBase {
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
	body := osb.NewGroupAddIndexRequest(options.Index, c.handle)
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
	body := osb.NewGroupChangePositionRequest(c.handle, options.OsbLayer)
	_, resp, err := c.api.ChangePosition(ctx).GroupChangePositionRequest(*body).Execute()
	return resp, err
}

// Configure: Set the layer's or group's static configuration: reverse depth and in/out points applied to every sprite and sample in it (intersected with their own).
//
// ctx: The request context.
// options: Set a layer's or group's static configuration: reverse depth and in/out points applied to every sprite and sample in it (intersected with their own).
//
// returns: The layer configuration was updated
func (c *layerBase) Configure(ctx context.Context, options osbClient.LayerConfigureOptions) (*http.Response, error) {
	body := osb.NewLayerConfigureRequest(c.handle)
	if options.ActiveSpans != nil {
		body.SetActiveSpans(options.ActiveSpans)
	}
	if options.ReverseDepth != nil {
		body.SetReverseDepth(*options.ReverseDepth)
	}
	_, resp, err := c.api.Configure(ctx).LayerConfigureRequest(*body).Execute()
	return resp, err
}

// CreateAnimation: Create an animation sprite on a layer or group and return its layer/sprite handle.
//
// ctx: The request context.
// options: Create an animation sprite.
//
// returns: The new animation handle on the layer or group
func (c *layerBase) CreateAnimation(ctx context.Context, options osbClient.CreateAnimationOptions) (*Animation, *http.Response, error) {
	body := osb.NewCreateAnimationRequest(options.FrameDelay, options.Frames, options.LoopType, options.Origin, options.Path, options.Position)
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

// CreateGameplayCursor: Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
//
// ctx: The request context.
// options: Create an autopilot/replay cursor on a layer.
//
// returns: The group holding the cursor's sprites and commands
func (c *layerBase) CreateGameplayCursor(ctx context.Context, options osbClient.LayerAutopilotCursorCreateOptions) (*Group, *http.Response, error) {
	body := osb.NewLayerAutopilotCursorCreateRequest(c.handle)
	if options.Beatmap != nil {
		body.SetBeatmap(*options.Beatmap)
	}
	if options.Directory != nil {
		body.SetDirectory(*options.Directory)
	}
	if options.Gameplay != nil {
		body.SetGameplay(*options.Gameplay)
	}
	if options.Mods != nil {
		body.SetMods(options.Mods)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.ReplayMode != nil {
		body.SetReplayMode(*options.ReplayMode)
	}
	if options.ReplayPath != nil {
		body.SetReplayPath(*options.ReplayPath)
	}
	if options.SkinPath != nil {
		body.SetSkinPath(*options.SkinPath)
	}
	handle, resp, err := c.api.CreateGameplayCursor(ctx).LayerAutopilotCursorCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newGroupFromSession(c.session, handle.Layer, false), resp, nil
}

// CreateGameplayHitobjects: Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
//
// ctx: The request context.
// options: Create the beatmap's hit objects (circles, sliders and spinners) on a layer.
//
// returns: The group holding the gameplay's sprites and commands
func (c *layerBase) CreateGameplayHitobjects(ctx context.Context, options osbClient.LayerHitobjectsCreateOptions) (*Group, *http.Response, error) {
	body := osb.NewLayerHitobjectsCreateRequest(c.handle)
	if options.Beatmap != nil {
		body.SetBeatmap(*options.Beatmap)
	}
	if options.Directory != nil {
		body.SetDirectory(*options.Directory)
	}
	if options.Gameplay != nil {
		body.SetGameplay(*options.Gameplay)
	}
	if options.Mods != nil {
		body.SetMods(options.Mods)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.SkinPath != nil {
		body.SetSkinPath(*options.SkinPath)
	}
	handle, resp, err := c.api.CreateGameplayHitobjects(ctx).LayerHitobjectsCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newGroupFromSession(c.session, handle.Layer, false), resp, nil
}

// CreateGameplaySpinners: Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
//
// ctx: The request context.
// options: Create the beatmap's spinners on a layer.
//
// returns: The group holding the spinner sprites and commands
func (c *layerBase) CreateGameplaySpinners(ctx context.Context, options osbClient.LayerSpinnerCreateOptions) (*Group, *http.Response, error) {
	body := osb.NewLayerSpinnerCreateRequest(c.handle)
	if options.Beatmap != nil {
		body.SetBeatmap(*options.Beatmap)
	}
	if options.Directory != nil {
		body.SetDirectory(*options.Directory)
	}
	if options.Gameplay != nil {
		body.SetGameplay(*options.Gameplay)
	}
	if options.Mods != nil {
		body.SetMods(options.Mods)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.SkinPath != nil {
		body.SetSkinPath(*options.SkinPath)
	}
	handle, resp, err := c.api.CreateGameplaySpinners(ctx).LayerSpinnerCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newGroupFromSession(c.session, handle.Layer, false), resp, nil
}

// CreateGroup: Create a nested child group under this layer or group and return its handle.
//
// ctx: The request context.
//
// returns: The created group handle inside the parent group
func (c *layerBase) CreateGroup(ctx context.Context) (*Group, *http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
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
	body := osb.NewCreateSampleRequest(options.Path, options.Time)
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
	body := osb.NewCreateSpriteRequest(options.Origin, options.Path)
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

// CreateText: Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
//
// ctx: The request context.
// options: A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.
//
// returns: The group holding the text's unit sprites, in reading order
func (c *layerBase) CreateText(ctx context.Context, options osbClient.LayerTextCreateOptions) (*Group, *http.Response, error) {
	body := osb.NewLayerTextCreateRequest(c.handle, options.Text)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Directory != nil {
		body.SetDirectory(*options.Directory)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Style != nil {
		body.SetStyle(*options.Style)
	}
	if options.Unit != nil {
		body.SetUnit(*options.Unit)
	}
	handle, resp, err := c.api.CreateText(ctx).LayerTextCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newGroupFromSession(c.session, handle.Layer, false), resp, nil
}

// Discard: Discard the layer or group and its contents from the storyboard, returning the top-level layer count.
//
// ctx: The request context.
//
// returns: The remaining top-level layer count
func (c *layerBase) Discard(ctx context.Context) (int32, *http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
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
	body := osb.NewHandleRequest(c.handle, sprite)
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
	body := osb.NewGroupRequest(c.handle)
	value, resp, err := c.api.Flush(ctx).GroupRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Removed, resp, nil
}

// GetAnimation: Look up a animation on the layer by index.
//
// ctx: The request context.
// options: Look up a sprite, animation or sample on a layer or group by index.
//
// returns: The animation handle
func (c *layerBase) GetAnimation(ctx context.Context, options osbClient.LayerObjectOptions) (*Animation, *http.Response, error) {
	body := osb.NewLayerObjectRequest(options.Index, c.handle)
	handle, resp, err := c.api.GetAnimation(ctx).LayerObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newAnimationFromSession(c.session, handle.Layer, handle.Sprite, false), resp, nil
}

// GetSample: Look up a sample on the layer by index.
//
// ctx: The request context.
// options: Look up a sprite, animation or sample on a layer or group by index.
//
// returns: The sample handle
func (c *layerBase) GetSample(ctx context.Context, options osbClient.LayerObjectOptions) (*Sample, *http.Response, error) {
	body := osb.NewLayerObjectRequest(options.Index, c.handle)
	handle, resp, err := c.api.GetSample(ctx).LayerObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newSampleFromSession(c.session, handle.Layer, handle.Sample, false), resp, nil
}

// GetSprite: Look up a sprite (animations excluded) on the layer by index.
//
// ctx: The request context.
// options: Look up a sprite, animation or sample on a layer or group by index.
//
// returns: The sprite handle
func (c *layerBase) GetSprite(ctx context.Context, options osbClient.LayerObjectOptions) (*Sprite, *http.Response, error) {
	body := osb.NewLayerObjectRequest(options.Index, c.handle)
	handle, resp, err := c.api.GetSprite(ctx).LayerObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newSpriteFromSession(c.session, handle.Layer, handle.Sprite, false), resp, nil
}

// Indexes: Return the layer or group's recorded depth indexes with their lowest and highest bounds.
//
// ctx: The request context.
//
// returns: The layer or group's indexes and bounds
func (c *layerBase) Indexes(ctx context.Context) (*osb.GroupIndexesResult, *http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	return c.api.Indexes(ctx).GroupRequest(*body).Execute()
}

// MoveToBottom: Move the layer or group first among its siblings so it draws below them.
//
// ctx: The request context.
//
// returns: The layer or group was moved to draw below its siblings
func (c *layerBase) MoveToBottom(ctx context.Context) (*http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	_, resp, err := c.api.MoveToBottom(ctx).GroupRequest(*body).Execute()
	return resp, err
}

// MoveToTop: Move the layer or group last among its siblings so it draws above them.
//
// ctx: The request context.
//
// returns: The layer or group was moved to draw above its siblings
func (c *layerBase) MoveToTop(ctx context.Context) (*http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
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
	body := osb.NewGroupReverseDepthRequest(c.handle, options.Value)
	_, resp, err := c.api.ReverseDepth(ctx).GroupReverseDepthRequest(*body).Execute()
	return resp, err
}

// Samples: Return the sound samples attached to the layer or group.
//
// ctx: The request context.
//
// returns: The layer or group's sound samples
func (c *layerBase) Samples(ctx context.Context) (*osb.SamplesResult, *http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	return c.api.Samples(ctx).GroupRequest(*body).Execute()
}

// Sprites: Return the sprites attached to the layer or group.
//
// ctx: The request context.
//
// returns: The layer or group's sprites
func (c *layerBase) Sprites(ctx context.Context) (*osb.SpritesResult, *http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	return c.api.Sprites(ctx).GroupRequest(*body).Execute()
}
