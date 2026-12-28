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

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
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
	root := helpers.CreateTempRoot("libraries-text")
	defer helpers.RemoveDirAll(root)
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
		Size:          helpers.Ptr(32.0),
		Color:         &osb.Color4{R: 1, G: 1, B: 1, A: 1},
		LetterSpacing: helpers.Ptr(2.0),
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
	units.Unit = helpers.Ptr(osb.TEXTUNIT_WORD)
	units.Style = &style
	units.Cleanup = helpers.Ptr(true)
	words := must(client.Text.RenderUnits(ctx, units))

	// CreateText returns a new group holding one sprite per letter, in reading order.
	placed := map[string]any{}

	err = clientkit.CreateStoryboard(func(sb *osbClientRuntime.Generator) error {
		if _, _, err := sb.ConfigureContext(ctx, options.GeneratorContextOptions{
			MapsetPath: helpers.Ptr(root),
		}); err != nil {
			return err
		}

		layer := must(sb.GetLayer(ctx, options.LayerHandleOptions{Name: helpers.Ptr("Foreground")}))
		create := options.NewLayerTextCreateOptions("HELLO")
		create.Position = &osb.Vector2{X: 320, Y: 240}
		create.Unit = helpers.Ptr(osb.TEXTUNIT_LETTER)
		create.Style = &style
		create.Anchor = helpers.Ptr(osb.OSBORIGIN_CENTRE)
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
				Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
					Kind:  "scalar",
					Value: 0,
				}},

				End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
					Kind:  "scalar",
					Value: 1,
				}},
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
		LineHeight: helpers.Ptr(16.0),
		Glyphs: map[string]osb.Glyph{
			"A": {Sprite: "sb/a.png", Advance: helpers.Ptr(12.0), Width: helpers.Ptr(10.0), Height: helpers.Ptr(12.0)},
			"B": {Sprite: "sb/b.png", Advance: helpers.Ptr(11.0), Width: helpers.Ptr(10.0), Height: helpers.Ptr(12.0)},
		},
	}

	layout := must(client.Text.Layout(ctx, options.NewTextLayoutOptions("AB", atlas)))

	wordTexts := make([]string, 0, len(words.Units))

	for _, unit := range words.Units {
		wordTexts = append(wordTexts, unit.Text)
	}

	helpers.Print(map[string]any{
		"size":    []float64{metrics.Width, metrics.Height},
		"image":   []int32{image.Width, image.Height},
		"words":   wordTexts,
		"layout":  len(layout.Glyphs),
		"letters": placed["letters"],
		"sprites": placed["sprites"],
	})
}
