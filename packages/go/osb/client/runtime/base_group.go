package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// groupBase is the abstract generated base client for Group.
type groupBase struct {
	api         *osb.GroupService
	handle      int32
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newGroupBase(api *osb.GroupService, session *osb.ClientSession, owns bool, handle int32) *groupBase {
	return &groupBase{api: api, session: session, ownsSession: owns, handle: handle}
}

// Close releases this client's native bridge if it owns one.
func (c *groupBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *groupBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Handle returns the bound group handle.
func (c *groupBase) Handle() int32 {
	return c.handle
}

// AddIndex: Record a depth index on the group for ordering diagnostics and exports.
//
// ctx: The request context.
// options: Record a depth index on a group.
//
// returns: The depth index was recorded on the group
func (c *groupBase) AddIndex(ctx context.Context, options osbClient.GroupAddIndexOptions) (*http.Response, error) {
	body := osb.NewGroupAddIndexRequest(options.Index, c.handle)
	_, resp, err := c.api.AddIndex(ctx).GroupAddIndexRequest(*body).Execute()
	return resp, err
}

// ChangePosition: Move the group to a different standard osu! layer.
//
// ctx: The request context.
// options: Move a group to another osu! layer (`ChangePosition`).
//
// returns: The group was moved to the requested osu! layer
func (c *groupBase) ChangePosition(ctx context.Context, options osbClient.GroupChangePositionOptions) (*http.Response, error) {
	body := osb.NewGroupChangePositionRequest(c.handle, options.OsbLayer)
	_, resp, err := c.api.ChangePosition(ctx).GroupChangePositionRequest(*body).Execute()
	return resp, err
}

// ClearAllCommands: Remove all transform commands from the group and report whether any were cleared.
//
// ctx: The request context.
// options: Clear all commands on a group, optionally within a time range.
//
// returns: Whether any commands were cleared
func (c *groupBase) ClearAllCommands(ctx context.Context, options osbClient.GroupClearOptions) (bool, *http.Response, error) {
	body := osb.NewGroupClearRequest(c.handle)
	if options.CleanCut != nil {
		body.SetCleanCut(*options.CleanCut)
	}
	if options.FromTime != nil {
		body.SetFromTime(*options.FromTime)
	}
	if options.ToTime != nil {
		body.SetToTime(*options.ToTime)
	}
	value, resp, err := c.api.ClearAllCommands(ctx).GroupClearRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// ClearCommands: Clear group transform commands matching a kind or time range.
//
// ctx: The request context.
// options: Clear commands of one kind on a group, optionally within a time range.
//
// returns: Whether any commands were cleared
func (c *groupBase) ClearCommands(ctx context.Context, options osbClient.GroupClearCommandsOptions) (bool, *http.Response, error) {
	body := osb.NewGroupClearCommandsRequest(options.Kind, c.handle)
	if options.CleanCut != nil {
		body.SetCleanCut(*options.CleanCut)
	}
	if options.FromTime != nil {
		body.SetFromTime(*options.FromTime)
	}
	if options.ToTime != nil {
		body.SetToTime(*options.ToTime)
	}
	value, resp, err := c.api.ClearCommands(ctx).GroupClearCommandsRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Command: Append a transform command to the group that applies vector math to all descendant sprites.
//
// ctx: The request context.
// options: Append a transform command to a group.
//
// returns: The transform command was appended to the group
func (c *groupBase) Command(ctx context.Context, options osbClient.GroupCommandOptions) (*http.Response, error) {
	body := osb.NewGroupCommandRequest(options.EndTime, options.Kind, c.handle, options.StartTime)
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Parameter != nil {
		body.SetParameter(*options.Parameter)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	_, resp, err := c.api.Command(ctx).GroupCommandRequest(*body).Execute()
	return resp, err
}

// CommandStats: Return command counts, costs, bounds and diagnostics for the group transform.
//
// ctx: The request context.
//
// returns: The group's command statistics
func (c *groupBase) CommandStats(ctx context.Context) (*osb.SpriteCommandStats, *http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	return c.api.CommandStats(ctx).GroupRequest(*body).Execute()
}

// Commands: Return the group's transform commands, loops and triggers.
//
// ctx: The request context.
//
// returns: The group's commands, loops and triggers
func (c *groupBase) Commands(ctx context.Context) (*osb.SpriteCommandsResult, *http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	return c.api.Commands(ctx).GroupRequest(*body).Execute()
}

// CreateAnimation: Create an animation sprite inside this group and return its layer/sprite handle.
//
// ctx: The request context.
// options: Create an animation sprite.
//
// returns: The new animation handle inside the group
func (c *groupBase) CreateAnimation(ctx context.Context, options osbClient.CreateAnimationOptions) (*Animation, *http.Response, error) {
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

// CreateGroup: Create a nested child group inside this group and return its handle.
//
// ctx: The request context.
//
// returns: The created nested group handle under the layer or group
func (c *groupBase) CreateGroup(ctx context.Context) (*Group, *http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	handle, resp, err := c.api.CreateGroup(ctx).GroupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newGroupFromSession(c.session, handle.Layer, false), resp, nil
}

// CreateSample: Create a sound sample inside this group and return its layer/sample handle.
//
// ctx: The request context.
// options: Create a sound sample on a layer.
//
// returns: The new sample handle inside the group
func (c *groupBase) CreateSample(ctx context.Context, options osbClient.CreateSampleOptions) (*Sample, *http.Response, error) {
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

// CreateSprite: Create a sprite inside this group and return its layer/sprite handle.
//
// ctx: The request context.
// options: Create a sprite.
//
// returns: The new sprite handle inside the group
func (c *groupBase) CreateSprite(ctx context.Context, options osbClient.CreateSpriteOptions) (*Sprite, *http.Response, error) {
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

// CreateText: Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
//
// ctx: The request context.
// options: A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.
//
// returns: The group holding the text's unit sprites, in reading order
func (c *groupBase) CreateText(ctx context.Context, options osbClient.LayerTextCreateOptions) (*Group, *http.Response, error) {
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

// Discard: Discard the group and its contents from the storyboard, returning the top-level layer count.
//
// ctx: The request context.
//
// returns: The remaining top-level layer count
func (c *groupBase) Discard(ctx context.Context) (int32, *http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	value, resp, err := c.api.Discard(ctx).GroupRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.LayerCount, resp, nil
}

// DiscardSprite: Exclude a direct child sprite of the group from output and report whether it existed.
//
// ctx: The request context.
// sprite: The sprite handle.
//
// returns: Whether the sprite was discarded
func (c *groupBase) DiscardSprite(ctx context.Context, sprite int32) (bool, *http.Response, error) {
	body := osb.NewHandleRequest(c.handle, sprite)
	value, resp, err := c.api.DiscardSprite(ctx).HandleRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Flush: Flush zero-duration sprites from the group and return the removed count.
//
// ctx: The request context.
//
// returns: The number of sprites removed
func (c *groupBase) Flush(ctx context.Context) (int32, *http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	value, resp, err := c.api.Flush(ctx).GroupRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Removed, resp, nil
}

// GetAnimation: Look up a animation on the group by index.
//
// ctx: The request context.
// options: Look up a sprite, animation or sample on a layer or group by index.
//
// returns: The animation handle
func (c *groupBase) GetAnimation(ctx context.Context, options osbClient.LayerObjectOptions) (*Animation, *http.Response, error) {
	body := osb.NewLayerObjectRequest(options.Index, c.handle)
	handle, resp, err := c.api.GetAnimation(ctx).LayerObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newAnimationFromSession(c.session, handle.Layer, handle.Sprite, false), resp, nil
}

// GetSample: Look up a sample on the group by index.
//
// ctx: The request context.
// options: Look up a sprite, animation or sample on a layer or group by index.
//
// returns: The sample handle
func (c *groupBase) GetSample(ctx context.Context, options osbClient.LayerObjectOptions) (*Sample, *http.Response, error) {
	body := osb.NewLayerObjectRequest(options.Index, c.handle)
	handle, resp, err := c.api.GetSample(ctx).LayerObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newSampleFromSession(c.session, handle.Layer, handle.Sample, false), resp, nil
}

// GetSprite: Look up a sprite (animations excluded) on the group by index.
//
// ctx: The request context.
// options: Look up a sprite, animation or sample on a layer or group by index.
//
// returns: The sprite handle
func (c *groupBase) GetSprite(ctx context.Context, options osbClient.LayerObjectOptions) (*Sprite, *http.Response, error) {
	body := osb.NewLayerObjectRequest(options.Index, c.handle)
	handle, resp, err := c.api.GetSprite(ctx).LayerObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newSpriteFromSession(c.session, handle.Layer, handle.Sprite, false), resp, nil
}

// InScreenBounds: Check whether the group's sampled bounds intersect the screen at a time.
//
// ctx: The request context.
// options: Check whether a group's sampled bounds intersect the screen.
//
// returns: Whether the group's bounds intersect the screen
func (c *groupBase) InScreenBounds(ctx context.Context, options osbClient.GroupBoundsOptions) (bool, *http.Response, error) {
	body := osb.NewGroupBoundsRequest(c.handle, options.Size, options.Time)
	if options.Bounds != nil {
		body.SetBounds(*options.Bounds)
	}
	if options.OriginOffset != nil {
		body.SetOriginOffset(*options.OriginOffset)
	}
	value, resp, err := c.api.InScreenBounds(ctx).GroupBoundsRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Indexes: Return the group's recorded depth indexes with their lowest and highest bounds.
//
// ctx: The request context.
//
// returns: The group's indexes and bounds
func (c *groupBase) Indexes(ctx context.Context) (*osb.GroupIndexesResult, *http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	return c.api.Indexes(ctx).GroupRequest(*body).Execute()
}

// IsActive: Return whether any group transform command is active at the requested time.
//
// ctx: The request context.
// options: Sample a group's transform at a time.
//
// returns: Whether a group command is active
func (c *groupBase) IsActive(ctx context.Context, options osbClient.GroupTimeOptions) (bool, *http.Response, error) {
	body := osb.NewGroupTimeRequest(c.handle, options.Time)
	value, resp, err := c.api.IsActive(ctx).GroupTimeRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// MoveToBottom: Move the group first among its siblings so it draws below them.
//
// ctx: The request context.
//
// returns: The group was moved to draw below its siblings
func (c *groupBase) MoveToBottom(ctx context.Context) (*http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	_, resp, err := c.api.MoveToBottom(ctx).GroupRequest(*body).Execute()
	return resp, err
}

// MoveToTop: Move the group last among its siblings so it draws above them.
//
// ctx: The request context.
//
// returns: The group was moved to draw above its siblings
func (c *groupBase) MoveToTop(ctx context.Context) (*http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	_, resp, err := c.api.MoveToTop(ctx).GroupRequest(*body).Execute()
	return resp, err
}

// ReverseDepth: Set whether the group's children are emitted in reverse depth order.
//
// ctx: The request context.
// options: Set a group's reverse-depth flag.
//
// returns: The group reverse-depth flag was updated
func (c *groupBase) ReverseDepth(ctx context.Context, options osbClient.GroupReverseDepthOptions) (*http.Response, error) {
	body := osb.NewGroupReverseDepthRequest(c.handle, options.Value)
	_, resp, err := c.api.ReverseDepth(ctx).GroupReverseDepthRequest(*body).Execute()
	return resp, err
}

// Samples: Return the sound samples directly attached to this group.
//
// ctx: The request context.
//
// returns: The group's sound samples
func (c *groupBase) Samples(ctx context.Context) (*osb.SamplesResult, *http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	return c.api.Samples(ctx).GroupRequest(*body).Execute()
}

// SetInitialState: Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
//
// ctx: The request context.
// options: Update a group's initial transform state.
//
// returns: The updated group state
func (c *groupBase) SetInitialState(ctx context.Context, options osbClient.GroupInitialStateOptions) (*osb.SpriteState, *http.Response, error) {
	body := osb.NewGroupInitialStateRequest(c.handle)
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.FlipH != nil {
		body.SetFlipH(*options.FlipH)
	}
	if options.FlipV != nil {
		body.SetFlipV(*options.FlipV)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	return c.api.SetInitialState(ctx).GroupInitialStateRequest(*body).Execute()
}

// Sprites: Return the sprites directly attached to this group.
//
// ctx: The request context.
//
// returns: The group's sprites
func (c *groupBase) Sprites(ctx context.Context) (*osb.SpritesResult, *http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	return c.api.Sprites(ctx).GroupRequest(*body).Execute()
}

// StateAt: Sample the group's transform state at a time.
//
// ctx: The request context.
// options: Sample a group's transform at a time.
//
// returns: The sampled group state
func (c *groupBase) StateAt(ctx context.Context, options osbClient.GroupTimeOptions) (*osb.SpriteState, *http.Response, error) {
	body := osb.NewGroupTimeRequest(c.handle, options.Time)
	return c.api.StateAt(ctx).GroupTimeRequest(*body).Execute()
}

// TimeRange: Return the group's transform command time span.
//
// ctx: The request context.
//
// returns: The group's transform time span
func (c *groupBase) TimeRange(ctx context.Context) (*osb.TimeRangeResult, *http.Response, error) {
	body := osb.NewGroupRequest(c.handle)
	return c.api.TimeRange(ctx).GroupRequest(*body).Execute()
}
