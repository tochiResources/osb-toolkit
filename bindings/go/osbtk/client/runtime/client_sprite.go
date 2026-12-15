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

// ClearAllCommands: Remove all commands from the sprite and report whether any were cleared.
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

// ClearCommands: Clear sprite commands matching a kind, time range or selector.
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

// Command: Append a typed sprite command such as move, scale, fade or parameter.
//
// ctx: The request context.
// options: A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
//
// returns: The command was appended to the sprite
func (c *Sprite) Command(ctx context.Context, options osbClient.CommandOptions) (*http.Response, error) {
	body := osbtk.NewCommandRequest(options.Easing, options.EndTime, options.Kind, c.layer, c.sprite, options.StartTime)
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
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

// CommandStats: Return command counts, costs, bounds and diagnostics for the sprite.
//
// ctx: The request context.
//
// returns: The sprite's command counts, costs, bounds and diagnostics
func (c *Sprite) CommandStats(ctx context.Context) (*osbtk.SpriteCommandStats, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	return c.api.CommandStats(ctx).HandleRequest(*body).Execute()
}

// Commands: Return the sprite's top-level commands, loop groups and trigger groups.
//
// ctx: The request context.
//
// returns: The sprite's commands, loops and triggers
func (c *Sprite) Commands(ctx context.Context) (*osbtk.SpriteCommandsResult, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	return c.api.Commands(ctx).HandleRequest(*body).Execute()
}

// EndGroup: Close the most recent loop or trigger command group on the sprite.
//
// ctx: The request context.
//
// returns: The active loop or trigger group was closed
func (c *Sprite) EndGroup(ctx context.Context) (*http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	_, resp, err := c.api.EndGroup(ctx).HandleRequest(*body).Execute()
	return resp, err
}

// InScreenBounds: Check whether the sprite's sampled bounds intersect the screen at a time.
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

// Info: Return the sprite's identifier, texture, origin and initial state.
//
// ctx: The request context.
//
// returns: The sprite's initial state
func (c *Sprite) Info(ctx context.Context) (*osbtk.SpriteInfo, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	return c.api.Info(ctx).HandleRequest(*body).Execute()
}

// IsActive: Return whether any sprite command is active at the requested time.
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

// SetExclude: Set whether the sprite is excluded from storyboard output.
//
// ctx: The request context.
// options: Set a sprite's excluded flag.
//
// returns: The sprite excluded flag was updated
func (c *Sprite) SetExclude(ctx context.Context, options osbClient.SpriteExcludeOptions) (*http.Response, error) {
	body := osbtk.NewSpriteExcludeRequest(options.Exclude, c.layer, c.sprite)
	_, resp, err := c.api.SetExclude(ctx).SpriteExcludeRequest(*body).Execute()
	return resp, err
}

// SetInitialState: Update the sprite's initial texture, origin, position, transform or flags.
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

// SetName: Set the sprite's display name.
//
// ctx: The request context.
// options: Set a sprite's name.
//
// returns: The sprite display name was updated
func (c *Sprite) SetName(ctx context.Context, options osbClient.SpriteNameOptions) (*http.Response, error) {
	body := osbtk.NewSpriteNameRequest(c.layer, options.Name, c.sprite)
	_, resp, err := c.api.SetName(ctx).SpriteNameRequest(*body).Execute()
	return resp, err
}

// StartLoopGroup: Start a loop command group on the sprite with a count and start time.
//
// ctx: The request context.
// options: Start a loop group.
//
// returns: The loop group was started on the sprite
func (c *Sprite) StartLoopGroup(ctx context.Context, options osbClient.StartLoopGroupOptions) (*http.Response, error) {
	body := osbtk.NewStartLoopGroupRequest(options.Count, c.layer, c.sprite, options.StartTime)
	_, resp, err := c.api.StartLoopGroup(ctx).StartLoopGroupRequest(*body).Execute()
	return resp, err
}

// StartTriggerGroup: Start a trigger command group on the sprite with a name, time span and group id.
//
// ctx: The request context.
// options: Start a trigger group.
//
// returns: The trigger group was started on the sprite
func (c *Sprite) StartTriggerGroup(ctx context.Context, options osbClient.StartTriggerGroupOptions) (*http.Response, error) {
	body := osbtk.NewStartTriggerGroupRequest(options.EndTime, options.Group, c.layer, options.Name, c.sprite, options.StartTime)
	_, resp, err := c.api.StartTriggerGroup(ctx).StartTriggerGroupRequest(*body).Execute()
	return resp, err
}

// StateAt: Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The sampled sprite state
func (c *Sprite) StateAt(ctx context.Context, options osbClient.SpriteTimeOptions) (*osbtk.SpriteState, *http.Response, error) {
	body := osbtk.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	return c.api.StateAt(ctx).SpriteTimeRequest(*body).Execute()
}

// TimeRange: Return the sprite's effective command time span.
//
// ctx: The request context.
//
// returns: The sprite's command time span
func (c *Sprite) TimeRange(ctx context.Context) (*osbtk.TimeRangeResult, *http.Response, error) {
	body := osbtk.NewHandleRequest(c.layer, c.sprite)
	return c.api.TimeRange(ctx).HandleRequest(*body).Execute()
}

// WriteOsb: Write the sprite as .osb text using optional writer settings.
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
