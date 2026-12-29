// Floating credit lines rendered through the runtime generator layer text API.

package storyboard

import (
	"context"
	"math"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
)

// AddLyrics authors the floating credit lines with per-letter beat pulses.
func AddLyrics(ctx context.Context, generator *osbClientRuntime.Generator) error {
	// ## Text lines

	layerName := "lyrics"
	background := osb.OSBLAYER_BACKGROUND

	layer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
		Name:     &layerName,
		OsbLayer: &background,
	})

	if err != nil {
		return err
	}

	sectionStart := 117249.0
	sectionEnd := 204522.0
	lyricsBeat, _, err := generator.BeatDurationAt(ctx, options.NewTimeOptions(168158))
	if err != nil {
		return err
	}

	lyricsBeat = math.Trunc(lyricsBeat)

	lines := []struct {
		text string
		y    float64
	}{
		{text: "beatmap : lince cosmico", y: 200},
		{text: "storyboard : tochiii", y: 260},
		{text: "hitsounds : ttmnzk", y: 320},
	}

	pulseTimes := []float64{160886, 162022, 162476, 162704, 164522, 166340, 167476}

	for time := 168158.0; time < 174295; time += lyricsBeat {
		pulseTimes = append(pulseTimes, time)
	}

	unit := osb.TEXTUNIT_LETTER
	anchor := osb.OSBORIGIN_CENTRE
	directory := "sb/lyrics"
	style := osb.TextStyle{Size: helpers.Ptr(20.0)}

	for _, line := range lines {
		text, _, err := layer.CreateText(ctx, options.Layer2dTextCreateOptions{
			Text:      line.text,
			Position:  &osb.Vector2{X: 320, Y: line.y},
			Unit:      &unit,
			Style:     &style,
			Anchor:    &anchor,
			Directory: &directory,
		})

		if err != nil {
			return err
		}

		if _, err := text.Fade(ctx, options.Object2dFadeOptions{
			StartTime: sectionStart,
			EndTime:   helpers.Ptr(sectionStart + 100),
			Start:     helpers.Ptr(0.0),
			End:       helpers.Ptr(1.0),
		}); err != nil {
			return err
		}

		if _, err := text.Fade(ctx, options.Object2dFadeOptions{
			StartTime: sectionEnd - 100,
			EndTime:   helpers.Ptr(sectionEnd),
			Start:     helpers.Ptr(1.0),
			End:       helpers.Ptr(0.0),
		}); err != nil {
			return err
		}

		if _, err := text.Move(ctx, options.Node2dVectorCommandOptions{
			StartTime: sectionStart,
			Start:     osb.Vector2{X: 340, Y: line.y + 20},
			EndTime:   helpers.Ptr(sectionStart + 600),
			End:       &osb.Vector2{X: 320, Y: line.y},
			Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_SINE),
		}); err != nil {
			return err
		}

		textModel := helpers.AsModel[osb.Node2d](text.Value())

		for index := 0; index < len(textModel.Children); index++ {
			letter, _, err := text.GetChild(ctx, options.Object2dGetChildOptions{
				Index: int32(index),
			})

			if err != nil {
				return err
			}

			for _, base := range pulseTimes {
				if _, err := letter.Scale(ctx, options.Node2dScalarCommandOptions{
					StartTime: base + 13,
					Start:     2.5,
					EndTime:   helpers.Ptr(base + 143),
					End:       helpers.Ptr(1.0),
					Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_EXPO),
				}); err != nil {
					return err
				}
			}
		}
	}

	return nil
}
