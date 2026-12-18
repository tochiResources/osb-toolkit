//go:build ignore

// Text: styled text rendered to PNGs, split into letters, words or lines, and
// placed as storyboard sprites. Glyph atlases cover prepared bitmap fonts.
//
// Run from examples/go:
//   go run ./libraries/text.go

package main

import (
	"context"
	"path/filepath"

	"github.com/tochiResources/osb-toolkit/examples/go/shared"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func must[T any](value T, _ any, err error) T {
	if err != nil {
		panic(err)
	}
	return value
}

func main() {
	ctx := context.Background()
	root := shared.CreateTempRoot("libraries-text")
	defer shared.RemoveDirAll(root)
	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	// An empty font uses the built-in bitmap font; effects apply to every image.
	black := osb.ImageColor{A: 255}
	outline := must(client.Image.CreateOutline(ctx, options.NewImageOutlineCreateOptions(2, black)))
	effects := osb.NewImageOptions()
	effects.SetOutline(*outline)
	style := osb.TextStyle{
		Size:          shared.Ptr(32.0),
		Color:         &osb.Color4{R: 1, G: 1, B: 1, A: 1},
		LetterSpacing: shared.Ptr(2.0),
	}
	style.SetEffects(*effects)

	measure := options.NewTextMeasureOptions("Hello osbTK")
	measure.Style = &style
	metrics := must(client.Text.Measure(ctx, measure))

	render := options.NewTextRenderOptions("Hello osbTK", filepath.Join(root, "title.png"))
	render.Style = &style
	image := must(client.Text.Render(ctx, render))

	// One PNG per word; Cleanup removes stale unit images from the folder.
	units := options.NewTextUnitsOptions("Hello wide world", filepath.Join(root, "words"))
	units.Unit = shared.Ptr(osb.TEXTUNIT_WORD)
	units.Style = &style
	units.Cleanup = shared.Ptr(true)
	words := must(client.Text.RenderUnits(ctx, units))

	// CreateText returns a new group holding one sprite per letter, in reading order.
	placed := map[string]any{}
	err = clientkit.CreateStoryboard(func(sb *osbClientRuntime.Generator) error {
		if _, _, err := sb.ConfigureContext(ctx, options.GeneratorContextOptions{MapsetPath: shared.Ptr(root)}); err != nil {
			return err
		}
		layer := must(sb.GetLayer(ctx, options.LayerHandleOptions{Name: shared.Ptr("Foreground")}))
		create := options.NewLayerTextCreateOptions("HELLO")
		create.Position = &osb.Vector2{X: 320, Y: 240}
		create.Unit = shared.Ptr(osb.TEXTUNIT_LETTER)
		create.Style = &style
		create.Anchor = shared.Ptr(osb.OSBORIGIN_CENTRE)
		text := must(layer.CreateText(ctx, create))
		defer text.Close()

		// Each letter is a sprite of the text's group; animate them one after another.
		units := must(text.Sprites(ctx)).Sprites
		for index := range units {
			start := float64(index) * 80
			letter := must(text.GetSprite(ctx, options.NewLayerObjectOptions(int32(index))))
			if _, err := letter.Command(ctx, options.CommandOptions{
				Kind: osb.COMMANDREQUESTKIND_FADE, StartTime: start, EndTime: start + 300,
				Easing: osb.OsbEasingValue(osb.OSBEASING_OUT_QUAD),
				Start:  shared.Ptr(shared.ScalarCommandValue(0)),
				End:    shared.Ptr(shared.ScalarCommandValue(1)),
			}); err != nil {
				return err
			}
			letter.Close()
		}
		placed["letters"] = len(units)
		placed["sprites"] = must(sb.SpriteCount(ctx))
		return nil
	})
	if err != nil {
		panic(err)
	}

	// A prepared glyph atlas lays out one sprite per glyph.
	atlas := osb.GlyphAtlas{
		LineHeight: shared.Ptr(16.0),
		Glyphs: map[string]osb.Glyph{
			"A": {Sprite: "sb/a.png", Advance: shared.Ptr(12.0), Width: shared.Ptr(10.0), Height: shared.Ptr(12.0)},
			"B": {Sprite: "sb/b.png", Advance: shared.Ptr(11.0), Width: shared.Ptr(10.0), Height: shared.Ptr(12.0)},
		},
	}
	layout := must(client.Text.Layout(ctx, options.NewTextLayoutOptions("AB", atlas)))

	wordTexts := make([]string, 0, len(words.Units))
	for _, unit := range words.Units {
		wordTexts = append(wordTexts, unit.Text)
	}
	shared.Print(map[string]any{
		"size":    []float64{metrics.Width, metrics.Height},
		"image":   []int32{image.Width, image.Height},
		"words":   wordTexts,
		"layout":  len(layout.Glyphs),
		"letters": placed["letters"],
		"sprites": placed["sprites"],
	})
}
