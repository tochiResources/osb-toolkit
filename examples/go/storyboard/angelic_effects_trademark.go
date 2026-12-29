// Intro trademark card and its orbiting particles for the Angelic Layer
// pipeline.

package storyboard

import (
	"context"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

// AddTrademark authors the intro trademark logo, masks and orbiting particles.
func AddTrademark(
	ctx context.Context,
	generator *osbClientRuntime.Generator,
	client *clientkit.Client,
) error {
	// ## Trademark card

	if _, _, err := generator.Seed(ctx, options.RandomSeedOptions{Seed: 0}); err != nil {
		return err
	}

	layerName := "trademark"
	layerOSBLayer := osb.OSBLAYER_BACKGROUND

	layer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
		Name:     &layerName,
		OsbLayer: &layerOSBLayer,
	})

	if err != nil {
		return err
	}

	startTime := 0.0
	logoWidth := 258.0
	logoHeight := 120.0
	centre := osb.OSBORIGIN_CENTRE

	createSprite := func(path string) (*osbClientRuntime.Sprite2d, error) {
		sprite, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
			TexturePath: path,
			Origin:      &centre,
		})

		return sprite, err
	}

	bg, err := createSprite("sb/trademark/p.png")
	if err != nil {
		return err
	}

	if _, err := bg.Move(
		ctx,
		options.NewNode2dVectorCommandOptions(startTime-10000, osb.Vector2{X: 320, Y: 240}),
	); err != nil {
		return err
	}

	logo, err := createSprite("sb/trademark/tochi.png")
	if err != nil {
		return err
	}

	// The logo, a shadow copy behind it and two masks that wipe across it.
	logo2, err := createSprite("sb/trademark/tochi2.png")
	if err != nil {
		return err
	}

	mask, err := createSprite("sb/trademark/p.png")
	if err != nil {
		return err
	}

	mask2, err := createSprite("sb/trademark/p.png")
	if err != nil {
		return err
	}

	sampleLayerName := "trademark"

	sampleLayer, _, err := generator.GetLayer(ctx, options.LayerHandleOptions{
		Name:     &sampleLayerName,
		OsbLayer: &layerOSBLayer,
	})

	if err != nil {
		return err
	}

	if _, _, err := sampleLayer.CreateSample(ctx, options.CreateSampleOptions{
		Path:   "sb/trademark/voicetag2.ogg",
		Time:   startTime - 10000,
		Volume: helpers.Ptr(90.0),
	}); err != nil {
		return err
	}

	scaleVec := osb.Vector2{X: angelicWidth, Y: angelicHeight}

	if _, err := bg.ScaleVec(ctx, options.Node2dVectorCommandOptions{
		StartTime: startTime - 10000,
		Start:     scaleVec,
		EndTime:   helpers.Ptr(startTime - 10000),
		End:       &scaleVec,
	}); err != nil {
		return err
	}

	if _, err := bg.Fade(ctx, options.Object2dFadeOptions{
		StartTime: startTime - 10000,
		EndTime:   helpers.Ptr(startTime - 9000),
		Start:     helpers.Ptr(0.0),
		End:       helpers.Ptr(1.0),
	}); err != nil {
		return err
	}

	if _, err := bg.Fade(ctx, options.Object2dFadeOptions{
		StartTime: startTime - 800,
		EndTime:   helpers.Ptr(startTime),
		Start:     helpers.Ptr(1.0),
		End:       helpers.Ptr(0.0),
	}); err != nil {
		return err
	}

	position := osb.Vector2{X: 320, Y: 240}

	if _, err := logo2.Move(
		ctx,
		options.NewNode2dVectorCommandOptions(startTime-7200, position),
	); err != nil {
		return err
	}

	if _, err := logo2.Color(ctx, options.Object2dColorOptions{
		StartTime: startTime - 7200,
		EndTime:   helpers.Ptr(startTime - 7200),
		Color:     helpers.Ptr(osb.Color4Black),
	}); err != nil {
		return err
	}

	if _, err := logo2.Scale(ctx, options.Node2dScalarCommandOptions{
		StartTime: startTime - 7200,
		Start:     0.4,
		EndTime:   helpers.Ptr(startTime - 6300),
		End:       helpers.Ptr(0.5),
		Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_SINE),
	}); err != nil {
		return err
	}

	if _, err := logo2.Fade(ctx, options.Object2dFadeOptions{
		StartTime: startTime - 7200,
		EndTime:   helpers.Ptr(startTime - 6800),
		Start:     helpers.Ptr(0.0),
		End:       helpers.Ptr(0.4),
	}); err != nil {
		return err
	}

	if _, err := logo2.Fade(ctx, options.Object2dFadeOptions{
		StartTime: startTime - 7200,
		EndTime:   helpers.Ptr(startTime - 6300),
		Start:     helpers.Ptr(0.4),
		End:       helpers.Ptr(0.0),
	}); err != nil {
		return err
	}

	if _, err := logo.Move(
		ctx,
		options.NewNode2dVectorCommandOptions(startTime-7200, position),
	); err != nil {
		return err
	}

	if _, err := logo.Scale(ctx, options.Node2dScalarCommandOptions{
		StartTime: startTime - 7200,
		Start:     0.6,
		EndTime:   helpers.Ptr(startTime - 6300),
		End:       helpers.Ptr(0.5),
		Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_BACK),
	}); err != nil {
		return err
	}

	if _, err := logo.Fade(ctx, options.Object2dFadeOptions{
		StartTime: startTime - 7200,
		EndTime:   helpers.Ptr(startTime - 6300),
		Start:     helpers.Ptr(0.0),
		End:       helpers.Ptr(1.0),
	}); err != nil {
		return err
	}

	if _, err := logo.Fade(ctx, options.Object2dFadeOptions{
		StartTime: startTime - 1300,
		EndTime:   helpers.Ptr(startTime - 800),
		Start:     helpers.Ptr(1.0),
		End:       helpers.Ptr(0.0),
	}); err != nil {
		return err
	}

	// ## Orbiting particles

	sTime := startTime - 9000
	stop := startTime - 7200
	particleLayerName := "trademark particles"

	// Particles fly in from outside the screen, gather around the logo, then burst outward when it
	// appears.
	particleLayer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
		Name:     &particleLayerName,
		OsbLayer: &layerOSBLayer,
	})

	if err != nil {
		return err
	}

	twoPi := client.Math.TWO_PI()

	for index := 0; index < 50; index++ {
		sprite, _, err := particleLayer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
			TexturePath: "sb/trademark/c.png",
			Origin:      &centre,
		})

		if err != nil {
			return err
		}

		radiusStartResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(600, 854))
		if err != nil {
			return err
		}

		radiusEndResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(200, 400))
		if err != nil {
			return err
		}

		angle, _, err := generator.Random(ctx, options.NewRandomOptions(0, twoPi))
		if err != nil {
			return err
		}

		cosAngle, _, err := client.Math.Cos(ctx, options.MathCosOptions{Value: angle})
		if err != nil {
			return err
		}

		sinAngle, _, err := client.Math.Sin(ctx, options.MathSinOptions{Value: angle})
		if err != nil {
			return err
		}

		startPos := osb.Vector2{
			X: 320 + cosAngle*float64(radiusStartResult.Value),
			Y: 240 + sinAngle*float64(radiusStartResult.Value),
		}

		center := osb.Vector2{
			X: 320 + cosAngle,
			Y: 240 + sinAngle,
		}

		endPos := osb.Vector2{
			X: 320 + cosAngle*float64(radiusEndResult.Value),
			Y: 240 + sinAngle*float64(radiusEndResult.Value),
		}

		fade, _, err := generator.Random(ctx, options.NewRandomOptions(0.2, 1))
		if err != nil {
			return err
		}

		scale, _, err := generator.Random(ctx, options.NewRandomOptions(0.1, 0.5))
		if err != nil {
			return err
		}

		delayResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(0, 2000))
		if err != nil {
			return err
		}

		delay := float64(delayResult.Value)

		if _, err := sprite.Scale(
			ctx,
			options.NewNode2dScalarCommandOptions(sTime-1000, scale),
		); err != nil {
			return err
		}

		scaleEndFactor, _, err := generator.Random(ctx, options.NewRandomOptions(1.5, 4))
		if err != nil {
			return err
		}

		if _, err := sprite.Scale(ctx, options.Node2dScalarCommandOptions{
			StartTime: sTime + delay,
			Start:     scale,
			EndTime:   helpers.Ptr(stop),
			End:       helpers.Ptr(scale * scaleEndFactor),
		}); err != nil {
			return err
		}

		if _, err := sprite.Scale(
			ctx,
			options.NewNode2dScalarCommandOptions(stop, scale),
		); err != nil {
			return err
		}

		if _, err := sprite.Color(ctx, options.Object2dColorOptions{
			StartTime: sTime - 1000,
			EndTime:   helpers.Ptr(sTime - 1000),
			Color:     helpers.Ptr(osb.Color4Black),
		}); err != nil {
			return err
		}

		if _, err := sprite.Move(ctx, options.Node2dVectorCommandOptions{
			StartTime: sTime - 1000,
			Start:     startPos,
			EndTime:   helpers.Ptr(sTime + delay),
			End:       &center,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_SINE),
		}); err != nil {
			return err
		}

		if _, err := sprite.Move(ctx, options.Node2dVectorCommandOptions{
			StartTime: stop,
			Start:     center,
			EndTime:   helpers.Ptr(stop + 2000),
			End:       &endPos,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_ELASTIC),
		}); err != nil {
			return err
		}

		fadeDelayResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(500, 1000))
		if err != nil {
			return err
		}

		if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
			StartTime: sTime - float64(fadeDelayResult.Value),
			EndTime:   helpers.Ptr(sTime),
			Start:     helpers.Ptr(0.0),
			End:       &fade,
		}); err != nil {
			return err
		}

		if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
			StartTime: startTime - 1300,
			EndTime:   helpers.Ptr(startTime - 800),
			Start:     &fade,
			End:       helpers.Ptr(0.0),
		}); err != nil {
			return err
		}

		rotateAngle, _, err := client.Math.Radians(ctx, options.MathRadiansOptions{Degrees: 20})
		if err != nil {
			return err
		}

		if _, err := mask.Rotate(
			ctx,
			options.NewNode2dScalarCommandOptions(stop+1400, rotateAngle),
		); err != nil {
			return err
		}

		maskScale := osb.Vector2{X: 30, Y: logoHeight*0.5 + 30}

		if _, err := mask.ScaleVec(
			ctx,
			options.NewNode2dVectorCommandOptions(stop+1400, maskScale),
		); err != nil {
			return err
		}

		if _, err := mask.Move(ctx, options.Node2dVectorCommandOptions{
			StartTime: stop + 1400,
			Start:     osb.Vector2{X: 320 + logoWidth/2.7, Y: 235},
			EndTime:   helpers.Ptr(stop + 2900),
			End:       &osb.Vector2{X: 320 - logoWidth/2.7, Y: 235},
			Easing:    osb.OsbEasingValue(osb.OSBEASING_IN_OUT_EXPO),
		}); err != nil {
			return err
		}

		mask2Angle, _, err := client.Math.Radians(ctx, options.MathRadiansOptions{Degrees: 100})
		if err != nil {
			return err
		}

		if _, err := mask2.Rotate(
			ctx,
			options.NewNode2dScalarCommandOptions(stop+2500, mask2Angle),
		); err != nil {
			return err
		}

		mask2Scale := osb.Vector2{X: 30, Y: logoWidth*0.5 + 30}

		if _, err := mask2.ScaleVec(
			ctx,
			options.NewNode2dVectorCommandOptions(stop+2500, mask2Scale),
		); err != nil {
			return err
		}

		if _, err := mask2.Move(ctx, options.Node2dVectorCommandOptions{
			StartTime: stop + 2500,
			Start:     osb.Vector2{X: 320, Y: 235 - logoHeight*0.5},
			EndTime:   helpers.Ptr(stop + 4000),
			End:       &osb.Vector2{X: 320, Y: 235 + logoHeight*0.5},
			Easing:    osb.OsbEasingValue(osb.OSBEASING_IN_OUT_EXPO),
		}); err != nil {
			return err
		}
	}

	return nil
}
