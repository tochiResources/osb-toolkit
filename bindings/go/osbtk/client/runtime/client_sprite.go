package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Sprite is the handle-bound OsbClient.
type Sprite struct {
	api    *osbtk.SpriteService
	layer  int32
	sprite int32
}

// NewSprite creates a Sprite client bound to a layer/sprite handle pair.
func NewSprite(api *osbtk.SpriteService, layer int32, sprite int32) *Sprite {
	return &Sprite{api: api, layer: layer, sprite: sprite}
}

// IsSprite reports whether `value` is a `*Sprite` client.
func IsSprite(value any) bool {
	_, ok := value.(*Sprite)
	return ok
}

// ClearAllCommands: Whether any commands were cleared
//
// ctx: The request context.
// options: Clear all commands on a sprite, optionally within a time range.
//
// returns: Whether any commands were cleared
func (c *Sprite) ClearAllCommands(ctx context.Context, options osbClient.SpriteClearOptions) (bool, *http.Response, error) {
	body := osbtk.NewSpriteClearRequest(c.layer, c.sprite)
	if options.CleanCut != nil {
		body.SetCleanCut(*options.CleanCut)
	}
	if options.FromTime != nil {
		body.SetFromTime(*options.FromTime)
	}
	if options.ToTime != nil {
		body.SetToTime(*options.ToTime)
	}
	value, resp, err := c.api.ClearAllCommands(ctx).SpriteClearRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// ClearCommands: Whether any commands were cleared
//
// ctx: The request context.
// options: Clear commands of one kind on a sprite, optionally within a time range.
//
// returns: Whether any commands were cleared
func (c *Sprite) ClearCommands(ctx context.Context, options osbClient.SpriteClearCommandsOptions) (bool, *http.Response, error) {
	body := osbtk.NewSpriteClearCommandsRequest(options.Kind, c.layer, c.sprite)
	if options.CleanCut != nil {
		body.SetCleanCut(*options.CleanCut)
	}
	if options.FromTime != nil {
		body.SetFromTime(*options.FromTime)
	}
	if options.ToTime != nil {
		body.SetToTime(*options.ToTime)
	}
	value, resp, err := c.api.ClearCommands(ctx).SpriteClearCommandsRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Command: Acknowledged
//
// ctx: The request context.
// options: A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
//
// returns: Acknowledged
func (c *Sprite) Command(ctx context.Context, options osbClient.CommandOptions) (*http.Response, error) {
	body := osbtk.NewCommandRequest(options.Easing, options.EndTime, options.Kind, c.layer, c.sprite, options.StartTime)
	if options.CubicBezier != nil {
		body.SetCubicBezier(options.CubicBezier)
	}
	if options.End != nil {
		body.SetEnd(options.End)
	}
	if options.EndValue != nil {
		body.SetEndValue(*options.EndValue)
	}
	if options.Parameter != nil {
		body.SetParameter(*options.Parameter)
	}
	if options.Start != nil {
		body.SetStart(options.Start)
	}
	if options.StartValue != nil {
		body.SetStartValue(*options.StartValue)
	}
	_, resp, err := c.api.Command(ctx).CommandRequest(*body).Execute()
	return resp, err
}

// CommandStats: The sprite's command counts, costs, bounds and diagnostics
//
// ctx: The request context.
//
// returns: The sprite's command counts, costs, bounds and diagnostics
func (c *Sprite) CommandStats(ctx context.Context) (*osbtk.SpriteCommandStats, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	return c.api.CommandStats(ctx).HandleRequest(*body).Execute()
}

// Commands: The sprite's commands, loops and triggers
//
// ctx: The request context.
//
// returns: The sprite's commands, loops and triggers
func (c *Sprite) Commands(ctx context.Context) (*osbtk.SpriteCommandsResult, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	return c.api.Commands(ctx).HandleRequest(*body).Execute()
}

// EndGroup: Acknowledged
//
// ctx: The request context.
//
// returns: Acknowledged
func (c *Sprite) EndGroup(ctx context.Context) (*http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	_, resp, err := c.api.EndGroup(ctx).HandleRequest(*body).Execute()
	return resp, err
}

// InScreenBounds: Whether the sprite's sampled bounds intersect the screen
//
// ctx: The request context.
// options: An instance screen-bounds query.
//
// returns: Whether the sprite's sampled bounds intersect the screen
func (c *Sprite) InScreenBounds(ctx context.Context, options osbClient.SpriteBoundsOptions) (bool, *http.Response, error) {
	body := osbtk.NewSpriteBoundsRequest(c.layer, options.Size, c.sprite, options.Time)
	if options.Bounds != nil {
		body.SetBounds(*options.Bounds)
	}
	if options.OriginOffset != nil {
		body.SetOriginOffset(*options.OriginOffset)
	}
	value, resp, err := c.api.InScreenBounds(ctx).SpriteBoundsRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Info: The sprite's initial state
//
// ctx: The request context.
//
// returns: The sprite's initial state
func (c *Sprite) Info(ctx context.Context) (*osbtk.SpriteInfo, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	return c.api.Info(ctx).HandleRequest(*body).Execute()
}

// IsActive: Whether any command is active at the time
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: Whether any command is active at the time
func (c *Sprite) IsActive(ctx context.Context, options osbClient.SpriteTimeOptions) (bool, *http.Response, error) {
	body := osbtk.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.IsActive(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// SetExclude: Acknowledged
//
// ctx: The request context.
// options: Set a sprite's excluded flag.
//
// returns: Acknowledged
func (c *Sprite) SetExclude(ctx context.Context, options osbClient.SpriteExcludeOptions) (*http.Response, error) {
	body := osbtk.NewSpriteExcludeRequest(options.Exclude, c.layer, c.sprite)
	_, resp, err := c.api.SetExclude(ctx).SpriteExcludeRequest(*body).Execute()
	return resp, err
}

// SetInitialState: The updated sprite state
//
// ctx: The request context.
// options: Update a sprite's initial state, name or exclusion flag.
//
// returns: The updated sprite state
func (c *Sprite) SetInitialState(ctx context.Context, options osbClient.SpriteInitialStateOptions) (*osbtk.SpriteInfo, *http.Response, error) {
	body := osbtk.NewSpriteInitialStateRequest(c.layer, c.sprite)
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.CommandSplitThreshold != nil {
		body.SetCommandSplitThreshold(*options.CommandSplitThreshold)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.FlipH != nil {
		body.SetFlipH(*options.FlipH)
	}
	if options.FlipV != nil {
		body.SetFlipV(*options.FlipV)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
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
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	return c.api.SetInitialState(ctx).SpriteInitialStateRequest(*body).Execute()
}

// SetName: Acknowledged
//
// ctx: The request context.
// options: Set a sprite's name.
//
// returns: Acknowledged
func (c *Sprite) SetName(ctx context.Context, options osbClient.SpriteNameOptions) (*http.Response, error) {
	body := osbtk.NewSpriteNameRequest(c.layer, options.Name, c.sprite)
	_, resp, err := c.api.SetName(ctx).SpriteNameRequest(*body).Execute()
	return resp, err
}

// StartLoopGroup: Acknowledged
//
// ctx: The request context.
// options: Start a loop group.
//
// returns: Acknowledged
func (c *Sprite) StartLoopGroup(ctx context.Context, options osbClient.StartLoopGroupOptions) (*http.Response, error) {
	body := osbtk.NewStartLoopGroupRequest(options.Count, c.layer, c.sprite, options.StartTime)
	_, resp, err := c.api.StartLoopGroup(ctx).StartLoopGroupRequest(*body).Execute()
	return resp, err
}

// StartTriggerGroup: Acknowledged
//
// ctx: The request context.
// options: Start a trigger group.
//
// returns: Acknowledged
func (c *Sprite) StartTriggerGroup(ctx context.Context, options osbClient.StartTriggerGroupOptions) (*http.Response, error) {
	body := osbtk.NewStartTriggerGroupRequest(options.EndTime, options.Group, c.layer, options.Name, c.sprite, options.StartTime)
	_, resp, err := c.api.StartTriggerGroup(ctx).StartTriggerGroupRequest(*body).Execute()
	return resp, err
}

// StateAt: The sampled sprite state
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The sampled sprite state
func (c *Sprite) StateAt(ctx context.Context, options osbClient.SpriteTimeOptions) (*osbtk.SpriteState, *http.Response, error) {
	body := osbtk.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	return c.api.StateAt(ctx).SpriteTimeRequest(*body).Execute()
}

// TimeRange: The sprite's command time span
//
// ctx: The request context.
//
// returns: The sprite's command time span
func (c *Sprite) TimeRange(ctx context.Context) (*osbtk.TimeRangeResult, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	return c.api.TimeRange(ctx).HandleRequest(*body).Execute()
}

// WriteOsb: The sprite's `.osb` text
//
// ctx: The request context.
// options: Write one sprite to its `.osb` text form with writer settings.
//
// returns: The sprite's `.osb` text
func (c *Sprite) WriteOsb(ctx context.Context, options osbClient.SpriteWriteOsbOptions) (string, *http.Response, error) {
	body := osbtk.NewSpriteWriteOsbRequest(c.layer, c.sprite)
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	value, resp, err := c.api.WriteOsb(ctx).SpriteWriteOsbRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}
