//go:build ignore

// Sprite commands, loop/trigger groups, state queries and command editing.
//
// Run from examples/go:
//   go run ./runtime/sprites.go

package main

import (
	"context"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func main() {
	ctx := context.Background()

	err := clientkit.CreateStoryboard(func(sb *osbClientRuntime.Generator) error {
		foreground, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{
			Name: helpers.Ptr("Foreground"),
		})

		if err != nil {
			panic(err)
		}

		// Create a sprite on the Foreground layer, centred on the playfield.
		sprite, _, err := foreground.CreateSprite(ctx, options.CreateSpriteOptions{
			Path:     "sb/dot.png",
			Origin:   osb.OSBORIGIN_CENTRE,
			Position: &osb.Vector2{X: 320, Y: 240},
		})

		if err != nil {
			panic(err)
		}

		// `command` is the generic form: a command kind, easing, start/end times and typed
		// start/end values.
		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_MOVE,
			StartTime: 0,
			EndTime:   1000,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_QUAD),
			Start: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 0, Y: 0},
			}},

			End: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 100, Y: 0},
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind: osb.COMMANDREQUESTKIND_FADE, StartTime: 0, EndTime: 1000,
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 0,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},

			Easing: osb.CubicBezierEasingValue(0.42, 0, 0.58, 1),
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_MOVE,
			StartTime: 0,
			EndTime:   1000,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_QUAD),
			Start: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 0, Y: 0},
			}},

			End: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 200, Y: 0},
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_MOVE_X,
			StartTime: 0,
			EndTime:   0,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 10,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 10,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_MOVE_Y,
			StartTime: 0,
			EndTime:   0,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 20,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 20,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_SCALE,
			StartTime: 0,
			EndTime:   0,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1.2,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1.2,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_SCALE_VEC,
			StartTime: 0,
			EndTime:   1000,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 1, Y: 1},
			}},

			End: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 2, Y: 2},
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_ROTATE,
			StartTime: 0,
			EndTime:   0,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 0.5,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 0.5,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_FADE,
			StartTime: 0,
			EndTime:   0,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_COLOR,
			StartTime: 0,
			EndTime:   0,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueColor: &osb.CommandValueColor{
				Kind:  "color",
				Value: osb.Color4{R: 1, G: 1, B: 1, A: 1},
			}},

			End: &osb.CommandValue{CommandValueColor: &osb.CommandValueColor{
				Kind:  "color",
				Value: osb.Color4{R: 1, G: 1, B: 1, A: 1},
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_COLOR_HSB,
			StartTime: 0,
			EndTime:   0,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueColor: &osb.CommandValueColor{
				Kind:  "color",
				Value: osb.Color4{R: 1, G: 0, B: 0, A: 1},
			}},

			End: &osb.CommandValue{CommandValueColor: &osb.CommandValueColor{
				Kind:  "color",
				Value: osb.Color4{R: 1, G: 0, B: 0, A: 1},
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_ANCHOR,
			StartTime: 0,
			EndTime:   0,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 10, Y: 10},
			}},

			End: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 10, Y: 10},
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_PARAMETER,
			StartTime: 0,
			EndTime:   500,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Parameter: helpers.Ptr(osb.PARAMETERTYPE_ADDITIVE),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_PARAMETER,
			StartTime: 0,
			EndTime:   500,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Parameter: helpers.Ptr(osb.PARAMETERTYPE_FLIP_HORIZONTAL),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_PARAMETER,
			StartTime: 0,
			EndTime:   500,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Parameter: helpers.Ptr(osb.PARAMETERTYPE_FLIP_VERTICAL),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},
		}); err != nil {
			panic(err)
		}

		// Loop and trigger groups: the commands added until `endGroup` belong to the group, timed
		// relative to its start.
		if _, err := sprite.StartLoopGroup(ctx, options.StartLoopGroupOptions{
			StartTime: 1000,
			Count:     2,
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_FADE,
			StartTime: 0,
			EndTime:   0,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.EndGroup(ctx); err != nil {
			panic(err)
		}

		if _, err := sprite.StartTriggerGroup(ctx, options.StartTriggerGroupOptions{
			Name: "Passing", StartTime: 1000, EndTime: 2000, Group: 1,
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_FADE,
			StartTime: 0,
			EndTime:   0,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.EndGroup(ctx); err != nil {
			panic(err)
		}

		// Read the sprite back: its state at a time, metadata, commands, command statistics and the
		// time range they cover.
		state, _, err := sprite.StateAt(ctx, options.SpriteTimeOptions{Time: 500})
		if err != nil {
			panic(err)
		}

		spriteInfo, _, err := sprite.Info(ctx)
		if err != nil {
			panic(err)
		}

		spriteCommands, _, err := sprite.Commands(ctx)
		if err != nil {
			panic(err)
		}

		spriteStats, _, err := sprite.CommandStats(ctx)
		if err != nil {
			panic(err)
		}

		spriteTimeRange, _, err := sprite.TimeRange(ctx)
		if err != nil {
			panic(err)
		}

		active, _, err := sprite.IsActive(ctx, options.SpriteTimeOptions{Time: 500})
		if err != nil {
			panic(err)
		}

		inBounds, _, err := sprite.InScreenBounds(ctx, options.SpriteBoundsOptions{
			Size: osb.Vector2{X: 100, Y: 100}, Time: 500,
		})

		if err != nil {
			panic(err)
		}

		// text.
		initialState, _, err := sprite.SetInitialState(ctx, options.SpriteInitialStateOptions{
			Name:     helpers.Ptr("Dot"),
			Position: &osb.Vector2{X: 320, Y: 240},
			Exclude:  helpers.Ptr(false),
		})

		if err != nil {
			panic(err)
		}

		if _, err := sprite.SetName(ctx, options.SpriteNameOptions{
			Name: "DotRenamed",
		}); err != nil {
			panic(err)
		}

		if _, err := sprite.SetExclude(ctx, options.SpriteExcludeOptions{
			Exclude: false,
		}); err != nil {
			panic(err)
		}

		var exportSettings osb.ExportSettings
		exportSettings.SetNumberPrecision(3)

		osbText, _, err := sprite.WriteOsb(ctx, options.SpriteWriteOsbOptions{
			ExportSettings: &exportSettings,
		})

		if err != nil {
			panic(err)
		}

		// Remove the fade commands inside a time window (cutting the ones that cross it), then
		// every command.
		if _, _, err := sprite.ClearCommands(ctx, options.SpriteClearCommandsOptions{
			Kind:     osb.STORYBOARDCOMMANDKIND_FADE,
			CleanCut: helpers.Ptr(true),
			FromTime: helpers.Ptr(0.0),
			ToTime:   helpers.Ptr(500.0),
		}); err != nil {
			panic(err)
		}

		if _, _, err := sprite.ClearAllCommands(ctx, options.SpriteClearOptions{}); err != nil {
			panic(err)
		}

		stateAtZero, _, err := sprite.StateAt(ctx, options.SpriteTimeOptions{Time: 0})
		if err != nil {
			panic(err)
		}

		anchor := stateAtZero.Anchor

		if _, err := sprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_ANCHOR,
			StartTime: 0,
			EndTime:   0,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: anchor.X, Y: anchor.Y},
			}},

			End: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: anchor.X, Y: anchor.Y},
			}},
		}); err != nil {
			panic(err)
		}

		helpers.Print(map[string]any{
			"state":         state.Position,
			"info":          spriteInfo.Name,
			"commands":      len(spriteCommands.Commands),
			"stats":         spriteStats.CommandCount,
			"timeRange":     spriteTimeRange,
			"active":        active,
			"inBounds":      inBounds,
			"initialState":  initialState.Name,
			"writeOsbBytes": len(osbText),
			"anchor":        anchor,
			"positionAt":    stateAtZero.Position,
			"scaleAt":       stateAtZero.Scale,
			"rotateAt":      stateAtZero.Rotation,
			"opacityAt":     stateAtZero.Opacity,
			"colorAt":       stateAtZero.Color,
			"additiveAt":    stateAtZero.Additive,
			"flipHAt":       stateAtZero.FlipH,
			"flipVAt":       stateAtZero.FlipV,
		})

		return nil
	})

	if err != nil {
		panic(err)
	}
}
