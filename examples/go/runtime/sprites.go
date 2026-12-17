//go:build ignore

// Sprite commands, loop/trigger groups, state queries and command editing.
//
// Run from examples/go:
//   go run ./runtime/sprites.go

package main

import (
	"context"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	err := clientkit.CreateStoryboard(func(sb *osbClientRuntime.Generator) error {

		foreground, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{Name: shared.Ptr("Foreground")})
		if err != nil {
			panic(err)
		}
		sprite, _, err := foreground.CreateSprite(ctx, options.CreateSpriteOptions{
			Path:     "sb/dot.png",
			Origin:   osb.OSBORIGIN_CENTRE,
			Position: &osb.Vector2{X: 320, Y: 240},
		})
		if err != nil {
			panic(err)
		}
		command := func(opts options.CommandOptions) {
			if _, err := sprite.Command(ctx, opts); err != nil {
				panic(err)
			}
		}
		instantScalar := func(kind osb.CommandRequestKind, time, value float64) {
			command(options.CommandOptions{
				Kind: kind, StartTime: time, EndTime: time, Easing: osb.OsbEasingValue(osb.OSBEASING_NONE),
				Start: shared.Ptr(shared.ScalarCommandValue(value)),
				End:   shared.Ptr(shared.ScalarCommandValue(value)),
			})
		}
		instantVector := func(kind osb.CommandRequestKind, time, x, y float64) {
			command(options.CommandOptions{
				Kind: kind, StartTime: time, EndTime: time, Easing: osb.OsbEasingValue(osb.OSBEASING_NONE),
				Start: shared.Ptr(shared.VectorCommandValue(x, y)),
				End:   shared.Ptr(shared.VectorCommandValue(x, y)),
			})
		}
		instantColor := func(kind osb.CommandRequestKind, time float64, color osb.Color4) {
			command(options.CommandOptions{
				Kind: kind, StartTime: time, EndTime: time, Easing: osb.OsbEasingValue(osb.OSBEASING_NONE),
				Start: shared.Ptr(shared.ColorCommandValue(color)),
				End:   shared.Ptr(shared.ColorCommandValue(color)),
			})
		}
		parameter := func(kind osb.CommandRequestKind, start, end float64, param osb.ParameterType) {
			command(options.CommandOptions{
				Kind: kind, StartTime: start, EndTime: end, Easing: osb.OsbEasingValue(osb.OSBEASING_NONE),
				Parameter:  &param,
				Start: shared.Ptr(shared.ScalarCommandValue(1)),
				End:   shared.Ptr(shared.ScalarCommandValue(1)),
			})
		}

		command(options.CommandOptions{
			Kind: osb.COMMANDREQUESTKIND_MOVE, StartTime: 0, EndTime: 1000, Easing: osb.OsbEasingValue(osb.OSBEASING_OUT_QUAD),
			Start: shared.Ptr(shared.VectorCommandValue(0, 0)),
			End:   shared.Ptr(shared.VectorCommandValue(100, 0)),
		})
		command(options.CommandOptions{
			Kind: osb.COMMANDREQUESTKIND_FADE, StartTime: 0, EndTime: 1000,
			Start:  shared.Ptr(shared.ScalarCommandValue(0)),
			End:    shared.Ptr(shared.ScalarCommandValue(1)),
			Easing: osb.CubicBezierEasingValue(0.42, 0, 0.58, 1),
		})
		command(options.CommandOptions{
			Kind: osb.COMMANDREQUESTKIND_MOVE, StartTime: 0, EndTime: 1000, Easing: osb.OsbEasingValue(osb.OSBEASING_OUT_QUAD),
			Start: shared.Ptr(shared.VectorCommandValue(0, 0)),
			End:   shared.Ptr(shared.VectorCommandValue(200, 0)),
		})
		instantScalar(osb.COMMANDREQUESTKIND_MOVE_X, 0, 10)
		instantScalar(osb.COMMANDREQUESTKIND_MOVE_Y, 0, 20)
		instantScalar(osb.COMMANDREQUESTKIND_SCALE, 0, 1.2)
		command(options.CommandOptions{
			Kind: osb.COMMANDREQUESTKIND_SCALE_VEC, StartTime: 0, EndTime: 1000, Easing: osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: shared.Ptr(shared.VectorCommandValue(1, 1)),
			End:   shared.Ptr(shared.VectorCommandValue(2, 2)),
		})
		instantScalar(osb.COMMANDREQUESTKIND_ROTATE, 0, 0.5)
		instantScalar(osb.COMMANDREQUESTKIND_FADE, 0, 1)
		instantColor(osb.COMMANDREQUESTKIND_COLOR, 0, osb.Color4{R: 1, G: 1, B: 1, A: 1})
		instantColor(osb.COMMANDREQUESTKIND_COLOR_HSB, 0, osb.Color4{R: 1, G: 0, B: 0, A: 1})
		instantVector(osb.COMMANDREQUESTKIND_ANCHOR, 0, 10, 10)
		parameter(osb.COMMANDREQUESTKIND_PARAMETER, 0, 500, osb.PARAMETERTYPE_ADDITIVE)
		parameter(osb.COMMANDREQUESTKIND_PARAMETER, 0, 500, osb.PARAMETERTYPE_FLIP_HORIZONTAL)
		parameter(osb.COMMANDREQUESTKIND_PARAMETER, 0, 500, osb.PARAMETERTYPE_FLIP_VERTICAL)

		if _, err := sprite.StartLoopGroup(ctx, options.StartLoopGroupOptions{StartTime: 1000, Count: 2}); err != nil {
			panic(err)
		}
		instantScalar(osb.COMMANDREQUESTKIND_FADE, 0, 1)
		if _, err := sprite.EndGroup(ctx); err != nil {
			panic(err)
		}
		if _, err := sprite.StartTriggerGroup(ctx, options.StartTriggerGroupOptions{
			Name: "Passing", StartTime: 1000, EndTime: 2000, Group: 1,
		}); err != nil {
			panic(err)
		}
		instantScalar(osb.COMMANDREQUESTKIND_FADE, 0, 1)
		if _, err := sprite.EndGroup(ctx); err != nil {
			panic(err)
		}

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
		initialState, _, err := sprite.SetInitialState(ctx, options.SpriteInitialStateOptions{
			Name:     shared.Ptr("Dot"),
			Position: &osb.Vector2{X: 320, Y: 240},
			Exclude:  shared.Ptr(false),
		})
		if err != nil {
			panic(err)
		}
		if _, err := sprite.SetName(ctx, options.SpriteNameOptions{Name: "DotRenamed"}); err != nil {
			panic(err)
		}
		if _, err := sprite.SetExclude(ctx, options.SpriteExcludeOptions{Exclude: false}); err != nil {
			panic(err)
		}
		var exportSettings osb.ExportSettings
		exportSettings.SetNumberPrecision(3)
		osbText, _, err := sprite.WriteOsb(ctx, options.SpriteWriteOsbOptions{ExportSettings: &exportSettings})
		if err != nil {
			panic(err)
		}
		if _, _, err := sprite.ClearCommands(ctx, options.SpriteClearCommandsOptions{
			Kind:     osb.STORYBOARDCOMMANDKIND_FADE,
			CleanCut: shared.Ptr(true),
			FromTime: shared.Ptr(0.0),
			ToTime:   shared.Ptr(500.0),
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
		command(options.CommandOptions{
			Kind: osb.COMMANDREQUESTKIND_ANCHOR, StartTime: 0, EndTime: 0, Easing: osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: shared.Ptr(shared.VectorCommandValue(anchor.X, anchor.Y)),
			End:   shared.Ptr(shared.VectorCommandValue(anchor.X, anchor.Y)),
		})

		shared.Print(map[string]any{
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
