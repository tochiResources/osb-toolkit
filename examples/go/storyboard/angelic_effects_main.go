// Live 2D main effect for the Angelic Layer pipeline: background swaps,
// flares, god rays, smoke and the vignette.

package storyboard

import (
	"context"
	"math"
	"strconv"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

// AddMain authors the main background, overlays, smoke, god rays and flares.
func AddMain(
	ctx context.Context,
	generator *osbClientRuntime.Generator,
	client *clientkit.Client,
) error {
	// ## Setup

	if _, _, err := generator.Seed(ctx, options.RandomSeedOptions{Seed: 0}); err != nil {
		return err
	}

	mainLayerName := "main"
	backgroundLayer := osb.OSBLAYER_BACKGROUND

	mainLayer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
		Name:     &mainLayerName,
		OsbLayer: &backgroundLayer,
	})

	if err != nil {
		return err
	}

	centre := osb.OSBORIGIN_CENTRE

	centered, _, err := mainLayer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
		TexturePath: "centered.jpg",
		Origin:      &centre,
	})

	if err != nil {
		return err
	}

	if _, err := centered.Move(
		ctx,
		options.NewNode2dVectorCommandOptions(0, osb.Vector2{X: 320, Y: 240}),
	); err != nil {
		return err
	}

	if _, err := centered.Fade(ctx, options.Object2dFadeOptions{
		StartTime: 0,
		EndTime:   helpers.Ptr(0.0),
		Opacity:   helpers.Ptr(0.0),
	}); err != nil {
		return err
	}

	// Section times in milliseconds: the intro, the kiai sections and the outro.
	introStart := 885.0
	introStart2 := 26340.0
	introEnd := 59067.0
	outroStart := 291795.0
	outroEnd := 320885.0
	kiaiStart := 204522.0
	kiaiEnd := 233613.0
	kiaiEnd2 := 262704.0
	fadeTime := 200.0
	smokeCount := 100
	smokeSize := 0.5
	godraysWidth := 640.0
	godraysAngle := 10.0
	vignetteOpacity := 0.5

	// ## Builders

	background := func(start, end, opacity float64, fadeOut bool) error {
		layerName := "bg"

		layer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
			Name:     &layerName,
			OsbLayer: &backgroundLayer,
		})

		if err != nil {
			return err
		}

		sprite, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
			TexturePath: "sb/bg.jpg",
			Origin:      &centre,
		})

		if err != nil {
			return err
		}

		if _, err := sprite.Move(
			ctx,
			options.NewNode2dVectorCommandOptions(start, osb.Vector2{X: 320, Y: 240}),
		); err != nil {
			return err
		}

		scale := client.StoryboardField.Height() / 1080.0
		realFadeTime := 0.0

		if fadeOut {
			realFadeTime = fadeTime
		}

		if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
			StartTime: start,
			EndTime:   helpers.Ptr(start),
			Opacity:   helpers.Ptr(opacity),
		}); err != nil {
			return err
		}

		if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
			StartTime: end,
			EndTime:   helpers.Ptr(end + realFadeTime),
			Start:     helpers.Ptr(opacity),
			End:       helpers.Ptr(0.0),
		}); err != nil {
			return err
		}

		if _, err := sprite.Scale(
			ctx,
			options.NewNode2dScalarCommandOptions(start, scale),
		); err != nil {
			return err
		}

		return nil
	}

	// The character art, anchored at the bottom. The intro copy sits on a background layer so the
	// flare draws over it.
	girl := func(start, end, opacity, fadeIn float64, layerName string, fadeOut bool) error {
		layerOSBLayer := osb.OSBLAYER_BACKGROUND

		if layerName == "girl" {
			layerOSBLayer = osb.OSBLAYER_FOREGROUND
		}

		layer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
			Name:     &layerName,
			OsbLayer: &layerOSBLayer,
		})

		if err != nil {
			return err
		}

		bottomCentre := osb.OSBORIGIN_BOTTOM_CENTRE

		sprite, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
			TexturePath: "sb/girl_faded.png",
			Origin:      &bottomCentre,
		})

		if err != nil {
			return err
		}

		scale := (client.StoryboardField.Height() / 901.0) * 0.88
		realFadeTime := 0.0

		if fadeOut {
			realFadeTime = fadeTime
		}

		if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
			StartTime: start,
			EndTime:   helpers.Ptr(start + fadeIn),
			Start:     helpers.Ptr(0.0),
			End:       helpers.Ptr(opacity),
		}); err != nil {
			return err
		}

		if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
			StartTime: end,
			EndTime:   helpers.Ptr(end + realFadeTime),
			Start:     helpers.Ptr(opacity),
			End:       helpers.Ptr(0.0),
		}); err != nil {
			return err
		}

		if _, err := sprite.Scale(
			ctx,
			options.NewNode2dScalarCommandOptions(start, scale),
		); err != nil {
			return err
		}

		if _, err := sprite.Move(
			ctx,
			options.NewNode2dVectorCommandOptions(start, osb.Vector2{X: 350, Y: 480}),
		); err != nil {
			return err
		}

		return nil
	}

	// ## Flares and smoke

	lightFlareCenter := func(
		start,
		end,
		opacity,
		fadeIn,
		scaleValue,
		flickerIntensity float64,
		flicker,
		fadeOut bool,
	) error {
		layerName := "flare center"
		foreground := osb.OSBLAYER_FOREGROUND

		layer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
			Name:     &layerName,
			OsbLayer: &foreground,
		})

		if err != nil {
			return err
		}

		sprite, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
			TexturePath: "sb/flare1.jpg",
			Origin:      &centre,
		})

		if err != nil {
			return err
		}

		realFadeTime := 0.0

		if fadeOut {
			realFadeTime = fadeTime
		}

		if _, err := sprite.Additive(ctx, options.Object2dAdditiveOptions{
			Additive:  helpers.Ptr(true),
			StartTime: helpers.Ptr(start),
			EndTime:   helpers.Ptr(end + realFadeTime),
		}); err != nil {
			return err
		}

		twoPi := client.Math.TWO_PI()

		if _, err := sprite.Rotate(ctx, options.Node2dScalarCommandOptions{
			StartTime: start,
			Start:     0,
			EndTime:   helpers.Ptr(end),
			End:       helpers.Ptr(twoPi),
		}); err != nil {
			return err
		}

		if flicker {
			beatDuration, _, err := generator.BeatDurationAt(ctx, options.NewTimeOptions(start))
			if err != nil {
				return err
			}

			timeStep := math.Trunc(beatDuration)
			flickerEnd := end - fadeTime

			if flickerEnd > 319295 {
				flickerEnd = 319295
			}

			for moment := start; moment < flickerEnd; moment += timeStep {
				if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
					StartTime: moment,
					EndTime:   helpers.Ptr(moment + timeStep),
					Start:     helpers.Ptr(opacity),
					End:       helpers.Ptr(opacity / flickerIntensity),
				}); err != nil {
					return err
				}
			}

			if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
				StartTime: end - fadeTime,
				EndTime:   helpers.Ptr(end),
				Start:     helpers.Ptr(opacity),
				End:       helpers.Ptr(0.0),
			}); err != nil {
				return err
			}
		} else {
			if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
				StartTime: start,
				EndTime:   helpers.Ptr(start + fadeIn),
				Start:     helpers.Ptr(0.0),
				End:       helpers.Ptr(opacity),
			}); err != nil {
				return err
			}

			if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
				StartTime: end,
				EndTime:   helpers.Ptr(end + realFadeTime),
				Start:     helpers.Ptr(opacity),
				End:       helpers.Ptr(0.0),
			}); err != nil {
				return err
			}
		}

		if _, err := sprite.Scale(
			ctx,
			options.NewNode2dScalarCommandOptions(start, scaleValue),
		); err != nil {
			return err
		}

		if _, err := sprite.Move(
			ctx,
			options.NewNode2dVectorCommandOptions(start, osb.Vector2{X: 320, Y: 200}),
		); err != nil {
			return err
		}

		return nil
	}

	// A flare that pulses once per beat: a loop group repeats one fade for the length of the
	// window.
	lightFlareHighlight := func(start, end float64) error {
		opacity := 0.8
		length := end - start
		beatDuration, _, err := generator.BeatDurationAt(ctx, options.NewTimeOptions(start))
		if err != nil {
			return err
		}

		loopCount := math.Max(1, math.Floor(length/beatDuration))
		layerName := "flare highlight"
		overlay := osb.OSBLAYER_OVERLAY

		layer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
			Name:     &layerName,
			OsbLayer: &overlay,
		})

		if err != nil {
			return err
		}

		sprite, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
			TexturePath: "sb/flare2.jpg",
			Origin:      &centre,
		})

		if err != nil {
			return err
		}

		if _, err := sprite.Additive(ctx, options.Object2dAdditiveOptions{
			Additive:  helpers.Ptr(true),
			StartTime: helpers.Ptr(start),
			EndTime:   helpers.Ptr(end),
		}); err != nil {
			return err
		}

		if _, err := sprite.StartLoopGroup(ctx, options.Node2dLoopOptions{
			Count:     helpers.Ptr(loopCount),
			StartTime: helpers.Ptr(start),
		}); err != nil {
			return err
		}

		if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
			StartTime: 0,
			EndTime:   helpers.Ptr(beatDuration),
			Start:     helpers.Ptr(opacity),
			End:       helpers.Ptr(opacity * 0.4),
		}); err != nil {
			return err
		}

		if _, err := sprite.EndGroup(ctx); err != nil {
			return err
		}

		if _, err := sprite.Scale(
			ctx,
			options.NewNode2dScalarCommandOptions(start, 1.5),
		); err != nil {
			return err
		}

		if _, err := sprite.Move(
			ctx,
			options.NewNode2dVectorCommandOptions(start, osb.Vector2{X: 320, Y: 450}),
		); err != nil {
			return err
		}

		return nil
	}

	// Smoke clouds: each gets a random texture, size, opacity, height and drift across the screen,
	// starting in the first half of the window.
	smoke := func(
		start,
		end float64,
		cloudCount int,
		divider,
		scale,
		opacity float64,
		layerName string,
	) error {
		duration := end - start
		osbLayerValue := osb.OSBLAYER_BACKGROUND

		if layerName == "smoke top" {
			osbLayerValue = osb.OSBLAYER_OVERLAY
		}

		target, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
			Name:     &layerName,
			OsbLayer: &osbLayerValue,
		})

		if err != nil {
			return err
		}

		for index := 0; index < cloudCount; index++ {
			randomFade, _, err := generator.Random(ctx, options.NewRandomOptions(0.05, 0.2))
			if err != nil {
				return err
			}

			randomFade *= opacity
			randomizeScale, _, err := generator.Random(ctx, options.NewRandomOptions(0.8, 1.5))
			if err != nil {
				return err
			}

			randomStartResult, _, err := generator.RandomInt(
				ctx,
				options.NewRandomIntOptions(int64(start), int64(start+math.Floor(duration/2))),
			)

			if err != nil {
				return err
			}

			randomStartTime := float64(randomStartResult.Value)

			randomEndResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(
				int64(randomStartTime)+10000,
				int64(randomStartTime)+10000+int64(math.Floor(duration/divider)),
			))

			if err != nil {
				return err
			}

			randomEndTime := float64(randomEndResult.Value)
			smokeIndexResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(0, 8))
			if err != nil {
				return err
			}

			path := "sb/smoke/s" + strconv.FormatInt(smokeIndexResult.Value, 10) + ".png"

			sprite, _, err := target.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
				TexturePath: path,
				Origin:      &centre,
			})

			if err != nil {
				return err
			}

			if _, err := sprite.Additive(ctx, options.Object2dAdditiveOptions{
				Additive:  helpers.Ptr(true),
				StartTime: helpers.Ptr(randomStartTime),
				EndTime:   helpers.Ptr(randomEndTime),
			}); err != nil {
				return err
			}

			smokeColor := osb.Color4{R: 0.5266665, G: 0.8390663, B: 1, A: 1}

			if _, err := sprite.Color(ctx, options.Object2dColorOptions{
				StartTime: randomStartTime,
				EndTime:   helpers.Ptr(randomStartTime),
				Color:     &smokeColor,
			}); err != nil {
				return err
			}

			if _, err := sprite.Scale(
				ctx,
				options.NewNode2dScalarCommandOptions(randomStartTime, scale*randomizeScale),
			); err != nil {
				return err
			}

			if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
				StartTime: randomStartTime,
				EndTime:   helpers.Ptr(randomStartTime + 2000),
				Start:     helpers.Ptr(0.0),
				End:       &randomFade,
			}); err != nil {
				return err
			}

			if randomEndTime < end {
				if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
					StartTime: randomEndTime - 2000,
					EndTime:   helpers.Ptr(randomEndTime),
					Start:     &randomFade,
					End:       helpers.Ptr(0.0),
				}); err != nil {
					return err
				}
			} else {
				if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
					StartTime: end,
					EndTime:   helpers.Ptr(end + 1000),
					Start:     &randomFade,
					End:       helpers.Ptr(0.0),
				}); err != nil {
					return err
				}
			}

			yResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(300, 500))
			if err != nil {
				return err
			}

			y := float64(yResult.Value)
			startXResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(-107, 747))
			if err != nil {
				return err
			}

			endXResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(-107, 747))
			if err != nil {
				return err
			}

			if _, err := sprite.Move(ctx, options.Node2dVectorCommandOptions{
				StartTime: randomStartTime,
				Start:     osb.Vector2{X: float64(startXResult.Value), Y: y},
				EndTime:   helpers.Ptr(randomEndTime),
				End:       &osb.Vector2{X: float64(endXResult.Value), Y: y},
			}); err != nil {
				return err
			}
		}

		return nil
	}

	// Darkened screen edges, stretched to the widescreen playfield.
	vignette := func(start, end, fadeInTime, fadeOutTime float64) error {
		layerName := "vignette"
		overlay := osb.OSBLAYER_OVERLAY

		layer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
			Name:     &layerName,
			OsbLayer: &overlay,
		})

		if err != nil {
			return err
		}

		sprite, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
			TexturePath: "sb/vignette.png",
			Origin:      &centre,
		})

		if err != nil {
			return err
		}

		if _, err := sprite.Move(
			ctx,
			options.NewNode2dVectorCommandOptions(start, osb.Vector2{X: 320, Y: 240}),
		); err != nil {
			return err
		}

		if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
			StartTime: start,
			EndTime:   helpers.Ptr(start + fadeInTime),
			Start:     helpers.Ptr(0.0),
			End:       helpers.Ptr(vignetteOpacity),
		}); err != nil {
			return err
		}

		if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
			StartTime: end - fadeOutTime,
			EndTime:   helpers.Ptr(end),
			Start:     helpers.Ptr(vignetteOpacity),
			End:       helpers.Ptr(0.0),
		}); err != nil {
			return err
		}

		scaleVec := osb.Vector2{
			X: client.StoryboardField.WidthWidescreen() / 1920.0,
			Y: client.StoryboardField.Height() / 1080.0,
		}

		if _, err := sprite.ScaleVec(
			ctx,
			options.NewNode2dVectorCommandOptions(start, scaleVec),
		); err != nil {
			return err
		}

		return nil
	}

	// Light rays hanging from the top edge, swinging side to side in a loop.
	godRays := func(start, end float64, layerName string) error {
		lightCount := 4
		length := end - start
		durationResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(8000, 16000))
		if err != nil {
			return err
		}

		duration := float64(durationResult.Value)

		for index := 0; index < lightCount; index++ {
			posX := math.Trunc(godraysWidth / float64(lightCount))
			posXOffset := math.Abs(854-godraysWidth) / 2

			rotStartOffsetResult, _, err := generator.RandomInt(
				ctx,
				options.NewRandomIntOptions(-int64(godraysAngle), int64(godraysAngle)),
			)

			if err != nil {
				return err
			}

			rotStartDegrees := 90 + float64(rotStartOffsetResult.Value)

			rotationStart, _, err := client.Math.Radians(ctx, options.MathRadiansOptions{
				Degrees: rotStartDegrees,
			})

			if err != nil {
				return err
			}

			rotEndOffsetResult, _, err := generator.RandomInt(
				ctx,
				options.NewRandomIntOptions(-int64(godraysAngle*2), int64(godraysAngle)),
			)

			if err != nil {
				return err
			}

			rotEndDegrees := 90 + float64(rotEndOffsetResult.Value)

			rotationEnd, _, err := client.Math.Radians(ctx, options.MathRadiansOptions{
				Degrees: rotEndDegrees,
			})

			if err != nil {
				return err
			}

			foreground := osb.OSBLAYER_FOREGROUND

			layer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
				Name:     &layerName,
				OsbLayer: &foreground,
			})

			if err != nil {
				return err
			}

			centreLeft := osb.OSBORIGIN_CENTRE_LEFT

			sprite, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
				TexturePath: "sb/godray.png",
				Origin:      &centreLeft,
			})

			if err != nil {
				return err
			}

			if _, err := sprite.Move(
				ctx,
				options.NewNode2dVectorCommandOptions(start, osb.Vector2{
					X: posXOffset + posX*float64(index),
					Y: -50,
				}),
			); err != nil {
				return err
			}

			scaleVec := osb.Vector2{X: 0.5 * 1.5, Y: 1 * 1.5}

			if _, err := sprite.ScaleVec(
				ctx,
				options.NewNode2dVectorCommandOptions(start, scaleVec),
			); err != nil {
				return err
			}

			if _, err := sprite.Additive(ctx, options.Object2dAdditiveOptions{
				Additive:  helpers.Ptr(true),
				StartTime: helpers.Ptr(start),
				EndTime:   helpers.Ptr(end),
			}); err != nil {
				return err
			}

			if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
				StartTime: start,
				EndTime:   helpers.Ptr(start + fadeTime),
				Start:     helpers.Ptr(0.0),
				End:       helpers.Ptr(0.35),
			}); err != nil {
				return err
			}

			if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
				StartTime: end - fadeTime,
				EndTime:   helpers.Ptr(end),
				Start:     helpers.Ptr(0.35),
				End:       helpers.Ptr(0.0),
			}); err != nil {
				return err
			}

			white := osb.Color4White

			if _, err := sprite.Color(ctx, options.Object2dColorOptions{
				StartTime: start,
				EndTime:   helpers.Ptr(start),
				Color:     &white,
			}); err != nil {
				return err
			}

			if _, err := sprite.StartLoopGroup(ctx, options.Node2dLoopOptions{
				Count:     helpers.Ptr(math.Trunc(length / duration)),
				StartTime: helpers.Ptr(start),
			}); err != nil {
				return err
			}

			if _, err := sprite.Rotate(ctx, options.Node2dScalarCommandOptions{
				StartTime: 0,
				Start:     rotationStart,
				EndTime:   helpers.Ptr(duration / 2),
				End:       helpers.Ptr(rotationEnd),
				Easing:    osb.OsbEasingValue(osb.OSBEASING_IN_OUT_SINE),
			}); err != nil {
				return err
			}

			if _, err := sprite.Rotate(ctx, options.Node2dScalarCommandOptions{
				StartTime: duration / 2,
				Start:     rotationEnd,
				EndTime:   helpers.Ptr(duration),
				End:       helpers.Ptr(rotationStart),
				Easing:    osb.OsbEasingValue(osb.OSBEASING_IN_OUT_SINE),
			}); err != nil {
				return err
			}

			if _, err := sprite.EndGroup(ctx); err != nil {
				return err
			}
		}

		return nil
	}

	// ## Render calls

	if err := background(introStart, introEnd, 0.1, false); err != nil {
		return err
	}

	if err := background(kiaiStart, kiaiEnd2, 1, true); err != nil {
		return err
	}

	if err := background(outroStart, outroEnd, 0.1, true); err != nil {
		return err
	}

	if err := girl(introStart, introEnd, 0.3, 3000, "girl intro", false); err != nil {
		return err
	}

	if err := girl(kiaiStart, kiaiEnd2, 1, 0, "girl", true); err != nil {
		return err
	}

	if err := girl(outroStart, outroEnd, 0.3, 0, "girl", true); err != nil {
		return err
	}

	if err := lightFlareCenter(
		introStart,
		introEnd,
		0.8,
		3000,
		0.5,
		1.5,
		false,
		false,
	); err != nil {
		return err
	}

	if err := lightFlareCenter(kiaiStart, kiaiEnd2, 0.3, 0, 1, 1.5, false, true); err != nil {
		return err
	}

	if err := lightFlareCenter(outroStart, outroEnd, 0.8, 0, 0.5, 1.5, true, true); err != nil {
		return err
	}

	if err := lightFlareHighlight(kiaiStart, kiaiEnd); err != nil {
		return err
	}

	if err := smoke(introStart2, introEnd, smokeCount, 4, smokeSize, 0.6, "smoke top"); err != nil {
		return err
	}

	if err := smoke(
		kiaiStart,
		kiaiEnd2,
		smokeCount,
		4,
		smokeSize*2,
		1,
		"smoke bottom",
	); err != nil {
		return err
	}

	if err := smoke(kiaiStart, kiaiEnd2, smokeCount, 4, smokeSize, 1, "smoke top"); err != nil {
		return err
	}

	if err := godRays(kiaiStart, kiaiEnd2, "godrays"); err != nil {
		return err
	}

	beatDuration, _, err := generator.BeatDurationAt(ctx, options.NewTimeOptions(204522))
	if err != nil {
		return err
	}

	beatDuration = math.Trunc(beatDuration)

	if err := vignette(kiaiStart, kiaiEnd2, beatDuration*3, fadeTime); err != nil {
		return err
	}

	if err := vignette(outroStart, outroEnd, beatDuration*2, fadeTime); err != nil {
		return err
	}

	return nil
}
