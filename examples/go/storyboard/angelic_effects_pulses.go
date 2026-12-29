// Full-screen additive pixel pulses for the Angelic Layer pipeline.

package storyboard

import (
	"context"
	"math"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

// AddPulses authors the full-screen additive pixel pulses on the beat hits.
func AddPulses(
	ctx context.Context,
	generator *osbClientRuntime.Generator,
	client *clientkit.Client,
) error {
	// ## Pulse builders

	if _, _, err := generator.Seed(ctx, options.RandomSeedOptions{Seed: 0}); err != nil {
		return err
	}

	antiqueWhite := osb.Color4FromRgba8(250, 235, 215, 255)
	pulsesLayerName := "pulses"
	overlay := osb.OSBLAYER_OVERLAY

	pulsesLayer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
		Name:     &pulsesLayerName,
		OsbLayer: &overlay,
	})

	if err != nil {
		return err
	}

	foregroundLayerName := "pulses foreground"
	foregroundOSBLayer := osb.OSBLAYER_FOREGROUND

	foreground, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
		Name:     &foregroundLayerName,
		OsbLayer: &foregroundOSBLayer,
	})

	if err != nil {
		return err
	}

	scale := osb.Vector2{
		X: client.StoryboardField.WidthWidescreen(),
		Y: client.StoryboardField.Height(),
	}

	centre := osb.OSBORIGIN_CENTRE

	// A full-screen flash on each hit time that fades out.
	pulseOut := func(
		layer *osbClientRuntime.Layer2d,
		hits []float64,
		fadeTime,
		fade float64,
		color osb.Color4,
		additive bool,
	) error {
		for _, hit := range hits {
			sprite, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
				TexturePath: "sb/pixel.png",
				Origin:      &centre,
			})

			if err != nil {
				return err
			}

			if _, err := sprite.Move(
				ctx,
				options.NewNode2dVectorCommandOptions(hit, osb.Vector2{X: 320, Y: 240}),
			); err != nil {
				return err
			}

			if color.R != 1 || color.G != 1 || color.B != 1 {
				if _, err := sprite.Color(ctx, options.Object2dColorOptions{
					StartTime: hit,
					EndTime:   helpers.Ptr(hit),
					Color:     &color,
				}); err != nil {
					return err
				}
			}

			if additive {
				if _, err := sprite.Additive(ctx, options.Object2dAdditiveOptions{
					Additive:  helpers.Ptr(true),
					StartTime: helpers.Ptr(hit),
					EndTime:   helpers.Ptr(hit + fadeTime),
				}); err != nil {
					return err
				}
			}

			if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
				StartTime: hit,
				EndTime:   helpers.Ptr(hit + fadeTime),
				Start:     helpers.Ptr(fade),
				End:       helpers.Ptr(0.0),
			}); err != nil {
				return err
			}

			if _, err := sprite.ScaleVec(
				ctx,
				options.NewNode2dVectorCommandOptions(hit, scale),
			); err != nil {
				return err
			}
		}

		return nil
	}

	// A full-screen glow that fades in and ends on each hit time.
	pulseIn := func(
		layer *osbClientRuntime.Layer2d,
		hits []float64,
		fadeTime,
		fade float64,
		color osb.Color4,
		additive bool,
	) error {
		for _, hit := range hits {
			sprite, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
				TexturePath: "sb/pixel.png",
				Origin:      &centre,
			})

			if err != nil {
				return err
			}

			if _, err := sprite.Move(
				ctx,
				options.NewNode2dVectorCommandOptions(hit-fadeTime, osb.Vector2{X: 320, Y: 240}),
			); err != nil {
				return err
			}

			if color.R != 1 || color.G != 1 || color.B != 1 {
				if _, err := sprite.Color(ctx, options.Object2dColorOptions{
					StartTime: hit,
					EndTime:   helpers.Ptr(hit),
					Color:     &color,
				}); err != nil {
					return err
				}
			}

			if additive {
				if _, err := sprite.Additive(ctx, options.Object2dAdditiveOptions{
					Additive:  helpers.Ptr(true),
					StartTime: helpers.Ptr(hit - fadeTime),
					EndTime:   helpers.Ptr(hit),
				}); err != nil {
					return err
				}
			}

			if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
				StartTime: hit - fadeTime,
				EndTime:   helpers.Ptr(hit),
				Start:     helpers.Ptr(0.0),
				End:       helpers.Ptr(fade),
			}); err != nil {
				return err
			}

			if _, err := sprite.ScaleVec(
				ctx,
				options.NewNode2dVectorCommandOptions(hit, scale),
			); err != nil {
				return err
			}
		}

		return nil
	}

	// ## Pulse schedule

	beatDuration, _, err := generator.BeatDurationAt(ctx, options.NewTimeOptions(204522))
	if err != nil {
		return err
	}

	beatDuration = math.Trunc(beatDuration)

	if err := pulseOut(
		pulsesLayer,
		[]float64{73613, 88158, 103158, 219067, 233613, 248158, 277249, 291795},
		1000,
		0.35,
		antiqueWhite,
		true,
	); err != nil {
		return err
	}

	if err := pulseIn(pulsesLayer, []float64{117249}, 500, 0.35, antiqueWhite, true); err != nil {
		return err
	}

	if err := pulseOut(pulsesLayer, []float64{117249}, 3000, 0.35, antiqueWhite, true); err != nil {
		return err
	}

	if err := pulseOut(pulsesLayer, []float64{175431}, 5000, 0.15, antiqueWhite, true); err != nil {
		return err
	}

	if err := pulseOut(pulsesLayer, []float64{189976}, 5000, 0.05, antiqueWhite, true); err != nil {
		return err
	}

	if err := pulseIn(
		foreground,
		[]float64{59067},
		beatDuration*4,
		1,
		osb.Color4White,
		false,
	); err != nil {
		return err
	}

	if err := pulseOut(
		foreground,
		[]float64{59067},
		beatDuration*4,
		0.35,
		antiqueWhite,
		true,
	); err != nil {
		return err
	}

	if err := pulseIn(
		foreground,
		[]float64{204522},
		beatDuration*4,
		1,
		osb.Color4White,
		false,
	); err != nil {
		return err
	}

	if err := pulseOut(
		foreground,
		[]float64{204522},
		beatDuration*3,
		1,
		osb.Color4White,
		false,
	); err != nil {
		return err
	}

	if err := pulseOut(
		pulsesLayer,
		[]float64{204522},
		beatDuration*3,
		0.35,
		antiqueWhite,
		true,
	); err != nil {
		return err
	}

	return nil
}
