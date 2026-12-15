//go:build ignore

// Sprite commands, loop/trigger groups, state queries and command editing.
//
// Run from examples/go:
//   go run ./runtime/sprites.go

package main

import (
	"context"

	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/runtime"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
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
			Origin:   osbtk.OSBORIGIN_CENTRE,
			Position: &osbtk.Vector2{X: 320, Y: 240},
		})
		if err != nil {
			panic(err)
		}
		command := func(opts options.CommandOptions) {
			if _, err := sprite.Command(ctx, opts); err != nil {
				panic(err)
			}
		}
		instantScalar := func(kind string, time, value float64) {
			command(options.CommandOptions{
				Kind: kind, StartTime: time, EndTime: time, Easing: osbtk.EASING_NONE,
				StartValue: shared.Ptr(shared.ScalarCommandValue(value)),
				EndValue:   shared.Ptr(shared.ScalarCommandValue(value)),
			})
		}
		instantVector := func(kind string, time, x, y float64) {
			command(options.CommandOptions{
				Kind: kind, StartTime: time, EndTime: time, Easing: osbtk.EASING_NONE,
				StartValue: shared.Ptr(shared.VectorCommandValue(x, y)),
				EndValue:   shared.Ptr(shared.VectorCommandValue(x, y)),
			})
		}
		instantColor := func(kind string, time float64, color osbtk.Color4) {
			command(options.CommandOptions{
				Kind: kind, StartTime: time, EndTime: time, Easing: osbtk.EASING_NONE,
				StartValue: shared.Ptr(shared.ColorCommandValue(color)),
				EndValue:   shared.Ptr(shared.ColorCommandValue(color)),
			})
		}
		parameter := func(kind string, start, end float64, param osbtk.ParameterType) {
			command(options.CommandOptions{
				Kind: kind, StartTime: start, EndTime: end, Easing: osbtk.EASING_NONE,
				Parameter:  &param,
				StartValue: shared.Ptr(shared.ScalarCommandValue(1)),
				EndValue:   shared.Ptr(shared.ScalarCommandValue(1)),
			})
		}

		command(options.CommandOptions{
			Kind: "move", StartTime: 0, EndTime: 1000, Easing: osbtk.EASING_OUT_QUAD,
			StartValue: shared.Ptr(shared.VectorCommandValue(0, 0)),
			EndValue:   shared.Ptr(shared.VectorCommandValue(100, 0)),
		})
		command(options.CommandOptions{
			Kind: "fade", StartTime: 0, EndTime: 1000, Easing: osbtk.EASING_NONE,
			StartValue:  shared.Ptr(shared.ScalarCommandValue(0)),
			EndValue:    shared.Ptr(shared.ScalarCommandValue(1)),
			CubicBezier: osbtk.NewCubicBezierEasing(0.42, 0, 0.58, 1),
		})
		command(options.CommandOptions{
			Kind: "move", StartTime: 0, EndTime: 1000, Easing: osbtk.EASING_OUT_QUAD,
			StartValue: shared.Ptr(shared.VectorCommandValue(0, 0)),
			EndValue:   shared.Ptr(shared.VectorCommandValue(200, 0)),
		})
		instantScalar("moveX", 0, 10)
		instantScalar("moveY", 0, 20)
		instantScalar("scale", 0, 1.2)
		command(options.CommandOptions{
			Kind: "scaleVec", StartTime: 0, EndTime: 1000, Easing: osbtk.EASING_NONE,
			StartValue: shared.Ptr(shared.VectorCommandValue(1, 1)),
			EndValue:   shared.Ptr(shared.VectorCommandValue(2, 2)),
		})
		instantScalar("rotate", 0, 0.5)
		instantScalar("fade", 0, 1)
		instantColor("color", 0, osbtk.Color4{R: 1, G: 1, B: 1, A: 1})
		instantColor("colorHsb", 0, osbtk.Color4{R: 1, G: 0, B: 0, A: 1})
		instantVector("anchor", 0, 10, 10)
		parameter("parameter", 0, 500, osbtk.PARAMETERTYPE_ADDITIVE)
		parameter("parameter", 0, 500, osbtk.PARAMETERTYPE_FLIP_HORIZONTAL)
		parameter("parameter", 0, 500, osbtk.PARAMETERTYPE_FLIP_VERTICAL)

		if _, err := sprite.StartLoopGroup(ctx, options.StartLoopGroupOptions{StartTime: 1000, Count: 2}); err != nil {
			panic(err)
		}
		instantScalar("fade", 0, 1)
		if _, err := sprite.EndGroup(ctx); err != nil {
			panic(err)
		}
		if _, err := sprite.StartTriggerGroup(ctx, options.StartTriggerGroupOptions{
			Name: "Passing", StartTime: 1000, EndTime: 2000, Group: 1,
		}); err != nil {
			panic(err)
		}
		instantScalar("fade", 0, 1)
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
			Size: osbtk.Vector2{X: 100, Y: 100}, Time: 500,
		})
		if err != nil {
			panic(err)
		}
		initialState, _, err := sprite.SetInitialState(ctx, options.SpriteInitialStateOptions{
			Name:     shared.Ptr("Dot"),
			Position: &osbtk.Vector2{X: 320, Y: 240},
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
		var exportSettings osbtk.ExportSettingsInput
		exportSettings.SetNumberPrecision(3)
		osbText, _, err := sprite.WriteOsb(ctx, options.SpriteWriteOsbOptions{ExportSettings: &exportSettings})
		if err != nil {
			panic(err)
		}
		if _, _, err := sprite.ClearCommands(ctx, options.SpriteClearCommandsOptions{
			Kind:     osbtk.STORYBOARDCOMMANDKIND_FADE,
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
			Kind: "anchor", StartTime: 0, EndTime: 0, Easing: osbtk.EASING_NONE,
			StartValue: shared.Ptr(shared.VectorCommandValue(anchor.X, anchor.Y)),
			EndValue:   shared.Ptr(shared.VectorCommandValue(anchor.X, anchor.Y)),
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
