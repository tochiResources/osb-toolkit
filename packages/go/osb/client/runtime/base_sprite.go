package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// spriteBase is the abstract generated base client for Sprite.
type spriteBase struct {
	api         *osb.SpriteService
	layer       int32
	sprite      int32
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newSpriteBase(api *osb.SpriteService, session *osb.ClientSession, owns bool, layer, sprite int32) *spriteBase {
	return &spriteBase{api: api, session: session, ownsSession: owns, layer: layer, sprite: sprite}
}

// Close releases this client's native bridge if it owns one.
func (c *spriteBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *spriteBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Layer returns the bound layer handle.
func (c *spriteBase) Layer() int32 {
	return c.layer
}

// Sprite returns the bound sprite handle.
func (c *spriteBase) Sprite() int32 {
	return c.sprite
}

// AdditiveEasingAt: Sample the eased normalized progress (0..1) of the active additive command on the sprite at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The eased normalized progress at the requested time
func (c *spriteBase) AdditiveEasingAt(ctx context.Context, options osbClient.SpriteTimeOptions) (float64, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.AdditiveEasingAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// AnchorEasingAt: Sample the eased normalized progress (0..1) of the active anchor command on the sprite at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The eased normalized progress at the requested time
func (c *spriteBase) AnchorEasingAt(ctx context.Context, options osbClient.SpriteTimeOptions) (float64, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.AnchorEasingAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ClearAllCommands: Remove all commands from the sprite and report whether any were cleared.
//
// ctx: The request context.
// options: Clear all commands on a sprite, optionally within a time range.
//
// returns: Whether any commands were cleared
func (c *spriteBase) ClearAllCommands(ctx context.Context, options osbClient.SpriteClearOptions) (bool, *http.Response, error) {
	body := osb.NewSpriteClearRequest(c.layer, c.sprite)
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
func (c *spriteBase) ClearCommands(ctx context.Context, options osbClient.SpriteClearCommandsOptions) (bool, *http.Response, error) {
	body := osb.NewSpriteClearCommandsRequest(options.Kind, c.layer, c.sprite)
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

// ColorEasingAt: Sample the eased normalized progress (0..1) of the active color command on the sprite at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The eased normalized progress at the requested time
func (c *spriteBase) ColorEasingAt(ctx context.Context, options osbClient.SpriteTimeOptions) (float64, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.ColorEasingAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ColorHsbEasingAt: Sample the eased normalized progress (0..1) of the active colorHsb command on the sprite at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The eased normalized progress at the requested time
func (c *spriteBase) ColorHsbEasingAt(ctx context.Context, options osbClient.SpriteTimeOptions) (float64, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.ColorHsbEasingAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Command: Append a typed sprite command such as move, scale, fade or parameter.
//
// ctx: The request context.
// options: A sprite command with typed endpoint values.
//
// returns: The command was appended to the sprite
func (c *spriteBase) Command(ctx context.Context, options osbClient.CommandOptions) (*http.Response, error) {
	body := osb.NewCommandRequest(options.EndTime, options.Kind, c.layer, c.sprite, options.StartTime)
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
	_, resp, err := c.api.Command(ctx).CommandRequest(*body).Execute()
	return resp, err
}

// CommandStats: Return command counts, costs, bounds and diagnostics for the sprite.
//
// ctx: The request context.
//
// returns: The sprite's command counts, costs, bounds and diagnostics
func (c *spriteBase) CommandStats(ctx context.Context) (*osb.SpriteCommandStats, *http.Response, error) {
	body := osb.NewHandleRequest(c.layer, c.sprite)
	return c.api.CommandStats(ctx).HandleRequest(*body).Execute()
}

// Commands: Return the sprite's top-level commands, loop groups and trigger groups.
//
// ctx: The request context.
//
// returns: The sprite's commands, loops and triggers
func (c *spriteBase) Commands(ctx context.Context) (*osb.SpriteCommandsResult, *http.Response, error) {
	body := osb.NewHandleRequest(c.layer, c.sprite)
	return c.api.Commands(ctx).HandleRequest(*body).Execute()
}

// Configure: Set the sprite's static configuration (name, export flags and After Effects-style in/out points) and return its information. Output clips the commands to the in/out points like a texture switch: commands crossing a point are split there and the state at the in point is held.
//
// ctx: The request context.
// options: Set a sprite's (or animation's) static configuration: name, export flags and After Effects-style in/out points. Output clips the commands to the points: commands crossing a point are split there and the state at the in point is held, like a texture switch, so motion stays continuous.
//
// returns: The configured sprite information
func (c *spriteBase) Configure(ctx context.Context, options osbClient.SpriteConfigureOptions) (*osb.SpriteInfo, *http.Response, error) {
	body := osb.NewSpriteConfigureRequest(c.layer, c.sprite)
	if options.ActiveSpans != nil {
		body.SetActiveSpans(options.ActiveSpans)
	}
	if options.CommandSplitThreshold != nil {
		body.SetCommandSplitThreshold(*options.CommandSplitThreshold)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.Configure(ctx).SpriteConfigureRequest(*body).Execute()
}

// EndGroup: Close the most recent loop or trigger command group on the sprite.
//
// ctx: The request context.
//
// returns: The active loop or trigger group was closed
func (c *spriteBase) EndGroup(ctx context.Context) (*http.Response, error) {
	body := osb.NewHandleRequest(c.layer, c.sprite)
	_, resp, err := c.api.EndGroup(ctx).HandleRequest(*body).Execute()
	return resp, err
}

// FadeEasingAt: Sample the eased normalized progress (0..1) of the active fade command on the sprite at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The eased normalized progress at the requested time
func (c *spriteBase) FadeEasingAt(ctx context.Context, options osbClient.SpriteTimeOptions) (float64, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.FadeEasingAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// FlipHEasingAt: Sample the eased normalized progress (0..1) of the active flipH command on the sprite at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The eased normalized progress at the requested time
func (c *spriteBase) FlipHEasingAt(ctx context.Context, options osbClient.SpriteTimeOptions) (float64, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.FlipHEasingAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// FlipVEasingAt: Sample the eased normalized progress (0..1) of the active flipV command on the sprite at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The eased normalized progress at the requested time
func (c *spriteBase) FlipVEasingAt(ctx context.Context, options osbClient.SpriteTimeOptions) (float64, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.FlipVEasingAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// InScreenBounds: Check whether the sprite's sampled bounds intersect the screen at a time.
//
// ctx: The request context.
// options: An instance screen-bounds query.
//
// returns: Whether the sprite's sampled bounds intersect the screen
func (c *spriteBase) InScreenBounds(ctx context.Context, options osbClient.SpriteBoundsOptions) (bool, *http.Response, error) {
	body := osb.NewSpriteBoundsRequest(c.layer, options.Size, c.sprite, options.Time)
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
func (c *spriteBase) Info(ctx context.Context) (*osb.SpriteInfo, *http.Response, error) {
	body := osb.NewHandleRequest(c.layer, c.sprite)
	return c.api.Info(ctx).HandleRequest(*body).Execute()
}

// IsActive: Return whether any sprite command is active at the requested time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: Whether any command is active at the time
func (c *spriteBase) IsActive(ctx context.Context, options osbClient.SpriteTimeOptions) (bool, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.IsActive(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// MoveEasingAt: Sample the eased normalized progress (0..1) of the active move command on the sprite at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The eased normalized progress at the requested time
func (c *spriteBase) MoveEasingAt(ctx context.Context, options osbClient.SpriteTimeOptions) (float64, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.MoveEasingAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// MoveXEasingAt: Sample the eased normalized progress (0..1) of the active moveX command on the sprite at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The eased normalized progress at the requested time
func (c *spriteBase) MoveXEasingAt(ctx context.Context, options osbClient.SpriteTimeOptions) (float64, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.MoveXEasingAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// MoveYEasingAt: Sample the eased normalized progress (0..1) of the active moveY command on the sprite at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The eased normalized progress at the requested time
func (c *spriteBase) MoveYEasingAt(ctx context.Context, options osbClient.SpriteTimeOptions) (float64, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.MoveYEasingAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ParameterEasingAt: Sample the eased normalized progress (0..1) of the active parameter command on the sprite at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The eased normalized progress at the requested time
func (c *spriteBase) ParameterEasingAt(ctx context.Context, options osbClient.SpriteTimeOptions) (float64, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.ParameterEasingAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RotateEasingAt: Sample the eased normalized progress (0..1) of the active rotate command on the sprite at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The eased normalized progress at the requested time
func (c *spriteBase) RotateEasingAt(ctx context.Context, options osbClient.SpriteTimeOptions) (float64, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.RotateEasingAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleEasingAt: Sample the eased normalized progress (0..1) of the active scale command on the sprite at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The eased normalized progress at the requested time
func (c *spriteBase) ScaleEasingAt(ctx context.Context, options osbClient.SpriteTimeOptions) (float64, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.ScaleEasingAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleVecEasingAt: Sample the eased normalized progress (0..1) of the active scaleVec command on the sprite at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The eased normalized progress at the requested time
func (c *spriteBase) ScaleVecEasingAt(ctx context.Context, options osbClient.SpriteTimeOptions) (float64, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	value, resp, err := c.api.ScaleVecEasingAt(ctx).SpriteTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// SetExclude: Set whether the sprite is excluded from storyboard output.
//
// ctx: The request context.
// options: Set a sprite's excluded flag.
//
// returns: The sprite excluded flag was updated
func (c *spriteBase) SetExclude(ctx context.Context, options osbClient.SpriteExcludeOptions) (*http.Response, error) {
	body := osb.NewSpriteExcludeRequest(options.Exclude, c.layer, c.sprite)
	_, resp, err := c.api.SetExclude(ctx).SpriteExcludeRequest(*body).Execute()
	return resp, err
}

// SetInitialState: Update the sprite's initial texture, origin, position, transform or flags.
//
// ctx: The request context.
// options: Update a sprite's initial state, name or exclusion flag.
//
// returns: The updated sprite state
func (c *spriteBase) SetInitialState(ctx context.Context, options osbClient.SpriteInitialStateOptions) (*osb.SpriteInfo, *http.Response, error) {
	body := osb.NewSpriteInitialStateRequest(c.layer, c.sprite)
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
func (c *spriteBase) SetName(ctx context.Context, options osbClient.SpriteNameOptions) (*http.Response, error) {
	body := osb.NewSpriteNameRequest(c.layer, options.Name, c.sprite)
	_, resp, err := c.api.SetName(ctx).SpriteNameRequest(*body).Execute()
	return resp, err
}

// StartLoopGroup: Start a loop command group on the sprite with a count and start time.
//
// ctx: The request context.
// options: Start a loop group.
//
// returns: The loop group was started on the sprite
func (c *spriteBase) StartLoopGroup(ctx context.Context, options osbClient.StartLoopGroupOptions) (*http.Response, error) {
	body := osb.NewStartLoopGroupRequest(options.Count, c.layer, c.sprite, options.StartTime)
	_, resp, err := c.api.StartLoopGroup(ctx).StartLoopGroupRequest(*body).Execute()
	return resp, err
}

// StartTriggerGroup: Start a trigger command group on the sprite with a name, time span and group id.
//
// ctx: The request context.
// options: Start a trigger group.
//
// returns: The trigger group was started on the sprite
func (c *spriteBase) StartTriggerGroup(ctx context.Context, options osbClient.StartTriggerGroupOptions) (*http.Response, error) {
	body := osb.NewStartTriggerGroupRequest(options.EndTime, options.Group, c.layer, options.Name, c.sprite, options.StartTime)
	_, resp, err := c.api.StartTriggerGroup(ctx).StartTriggerGroupRequest(*body).Execute()
	return resp, err
}

// StateAt: Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
//
// ctx: The request context.
// options: A sprite handle pair plus a sample time.
//
// returns: The sampled sprite state
func (c *spriteBase) StateAt(ctx context.Context, options osbClient.SpriteTimeOptions) (*osb.SpriteState, *http.Response, error) {
	body := osb.NewSpriteTimeRequest(c.layer, c.sprite, options.Time)
	return c.api.StateAt(ctx).SpriteTimeRequest(*body).Execute()
}

// SwitchTexture: Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).
//
// ctx: The request context.
// options: A request to switch a sprite to another texture at a time with a hard cut.
//
// returns: The handle of the sprite showing the new texture
func (c *spriteBase) SwitchTexture(ctx context.Context, options osbClient.SpriteSwitchTextureOptions) (*osb.Handle, *http.Response, error) {
	body := osb.NewSpriteSwitchTextureRequest(c.layer, c.sprite, options.TexturePath, options.Time)
	if options.Overlap != nil {
		body.SetOverlap(*options.Overlap)
	}
	return c.api.SwitchTexture(ctx).SpriteSwitchTextureRequest(*body).Execute()
}

// TimeRange: Return the sprite's effective command time span.
//
// ctx: The request context.
//
// returns: The sprite's command time span
func (c *spriteBase) TimeRange(ctx context.Context) (*osb.TimeRangeResult, *http.Response, error) {
	body := osb.NewHandleRequest(c.layer, c.sprite)
	return c.api.TimeRange(ctx).HandleRequest(*body).Execute()
}

// WriteOsb: Write the sprite as .osb text using optional writer settings.
//
// ctx: The request context.
// options: Write one sprite to its `.osb` text form with writer settings.
//
// returns: The sprite's `.osb` text
func (c *spriteBase) WriteOsb(ctx context.Context, options osbClient.SpriteWriteOsbOptions) (string, *http.Response, error) {
	body := osb.NewSpriteWriteOsbRequest(c.layer, c.sprite)
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	value, resp, err := c.api.WriteOsb(ctx).SpriteWriteOsbRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}
