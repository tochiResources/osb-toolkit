// Reusable 2D particle effect (slow particles and feather bursts) for the
// Angelic Layer pipeline.

package storyboard

import (
	"context"
	"fmt"
	"math"
	"path/filepath"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

type particleOptions struct {
	Path          string
	Origin        osb.OsbOrigin
	Scale         osb.Vector2
	Rotation      float64
	Color         osb.Color4
	ColorVariance float64
	Additive      bool
	ParticleCount int
	Lifetime      float64
	SpawnOrigin   osb.Vector2
	SpawnSpread   float64
	Angle         float64
	CutoffAtY     float64
	AngleSpread   float64
	Speed         float64
	Easing        osb.OsbEasing
	LayerName     string
	OsbLayer      osb.OsbLayer
	VaryingSpeed  bool
	Feather       bool
}

// ## Particle presets

var featherAOptions = particleOptions{
	Path:          "sb/feather/feather1.png",
	Origin:        osb.OSBORIGIN_CENTRE,
	Scale:         osb.Vector2{X: 0.05, Y: 0.05},
	Rotation:      360,
	Color:         osb.Color4{R: 0.7372549, G: 0.9333334, B: 1, A: 0.1},
	ColorVariance: 0.2,
	Additive:      true,
	ParticleCount: 200,
	Lifetime:      5000,
	SpawnOrigin:   osb.Vector2{X: 320, Y: 200},
	SpawnSpread:   100,
	Angle:         -20,
	CutoffAtY:     0,
	AngleSpread:   20,
	Speed:         50,
	Easing:        osb.OSBEASING_NONE,
	LayerName:     "feathers",
	OsbLayer:      osb.OSBLAYER_FOREGROUND,
	VaryingSpeed:  true,
	Feather:       true,
}

var featherBOptions = func() particleOptions {
	options := featherAOptions
	options.Color = osb.Color4{R: 0.7399999, G: 0.93500006, B: 1, A: 0.10333328}
	options.ColorVariance = 0.6
	options.Angle = -160
	return options
}()

var slowOptions = particleOptions{
	Path:          "sb/p.png",
	Origin:        osb.OSBORIGIN_CENTRE,
	Scale:         osb.Vector2{X: 0.01, Y: 0.01},
	Rotation:      0,
	Color:         osb.Color4White,
	ColorVariance: 0,
	Additive:      true,
	ParticleCount: 150,
	Lifetime:      10000,
	SpawnOrigin:   osb.Vector2{X: 320, Y: 480},
	SpawnSpread:   360,
	Angle:         -90,
	CutoffAtY:     300,
	AngleSpread:   60,
	Speed:         10,
	Easing:        osb.OSBEASING_NONE,
	LayerName:     "",
	OsbLayer:      osb.OSBLAYER_BACKGROUND,
}

var particleBottomOptions = func() particleOptions {
	options := slowOptions
	options.Path = "sb/p.png"
	options.Scale = osb.Vector2{X: 0.005, Y: 0.005}
	options.ParticleCount = 200
	options.Speed = 50
	options.LayerName = "particles bottom"
	options.OsbLayer = osb.OSBLAYER_BACKGROUND
	return options
}()

var particleTopOptions = func() particleOptions {
	options := particleBottomOptions
	options.Scale = osb.Vector2{X: 0.01, Y: 0.01}
	options.ParticleCount = 100
	options.LayerName = "particles top"
	options.OsbLayer = osb.OSBLAYER_OVERLAY
	return options
}()

// AddParticleEffect authors one looping 2D particle effect with visibility
// culling.
func AddParticleEffect(
	ctx context.Context,
	generator *osbClientRuntime.Generator,
	client *clientkit.Client,
	seed *int,
	start float64,
	end float64,
	opts particleOptions,
) error {
	if seed != nil {
		if _, _, err := generator.Seed(ctx, options.RandomSeedOptions{
			Seed: int64(*seed),
		}); err != nil {
			return err
		}
	}

	audioDuration, _, err := generator.AudioDuration(ctx)
	if err != nil {
		return err
	}

	if audioDuration > 0 {
		end = math.Min(end, audioDuration)
	}

	start = math.Min(start, end)
	duration := end - start
	// ## Particle loop

	loopCount := math.Max(1, math.Floor(duration/opts.Lifetime))
	layerName := opts.LayerName

	if layerName == "" {
		layerName = string(opts.OsbLayer)
	}

	osbLayerValue := opts.OsbLayer

	layer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
		Name:     &layerName,
		OsbLayer: &osbLayerValue,
	})

	if err != nil {
		return err
	}

	twoPi := client.Math.TWO_PI()

	for index := 0; index < opts.ParticleCount; index++ {
		// Spawn at a random point around the emitter and fly at the emitter's angle, give or take
		// half its spread.
		spawnAngle, _, err := generator.Random(ctx, options.NewRandomOptions(0, twoPi))
		if err != nil {
			return err
		}

		randomRadius, _, err := generator.Random(ctx, options.NewRandomOptions(0, 1))
		if err != nil {
			return err
		}

		sqrtRadius, _, err := client.Math.Sqrt(ctx, options.NewMathSqrtOptions(randomRadius))
		if err != nil {
			return err
		}

		spawnDistance := sqrtRadius * opts.SpawnSpread
		speed := opts.Speed

		if opts.VaryingSpeed {
			varying, _, err := generator.Random(ctx, options.NewRandomOptions(0.5, 1.5))
			if err != nil {
				return err
			}

			speed *= varying
		}

		angleSpread, _, err := generator.Random(
			ctx,
			options.NewRandomOptions(-opts.AngleSpread, opts.AngleSpread),
		)

		if err != nil {
			return err
		}

		moveAngleDegrees := opts.Angle + angleSpread*0.5

		moveAngle, _, err := client.Math.Radians(ctx, options.MathRadiansOptions{
			Degrees: moveAngleDegrees,
		})

		if err != nil {
			return err
		}

		moveDistance := speed * opts.Lifetime * 0.001

		rotationRadians, _, err := client.Math.Radians(ctx, options.MathRadiansOptions{
			Degrees: opts.Rotation,
		})

		if err != nil {
			return err
		}

		spriteRotation := moveAngle + rotationRadians
		spawnCos, _, err := client.Math.Cos(ctx, options.MathCosOptions{Value: spawnAngle})
		if err != nil {
			return err
		}

		spawnSin, _, err := client.Math.Sin(ctx, options.MathSinOptions{Value: spawnAngle})
		if err != nil {
			return err
		}

		startPosition := osb.Vector2{
			X: opts.SpawnOrigin.X + spawnCos*spawnDistance,
			Y: opts.SpawnOrigin.Y + spawnSin*spawnDistance,
		}

		moveCos, _, err := client.Math.Cos(ctx, options.MathCosOptions{Value: moveAngle})
		if err != nil {
			return err
		}

		moveSin, _, err := client.Math.Sin(ctx, options.MathSinOptions{Value: moveAngle})
		if err != nil {
			return err
		}

		endPositionReal := osb.Vector2{
			X: startPosition.X + moveCos*moveDistance,
			Y: startPosition.Y + moveSin*moveDistance,
		}

		endY, _, err := client.Math.Clamp(
			ctx,
			options.NewMathClampOptions(endPositionReal.Y, opts.CutoffAtY, 1000),
		)

		if err != nil {
			return err
		}

		endPosition := osb.Vector2{X: endPositionReal.X, Y: endY}
		loopDuration := duration / loopCount
		startTime := start + (float64(index)*loopDuration)/float64(opts.ParticleCount)
		endTime := startTime + loopDuration*loopCount
		var scale osb.Vector2

		if opts.Feather {
			scaleXRandom, _, err := generator.Random(ctx, options.NewRandomOptions(0.5, 1.5))
			if err != nil {
				return err
			}

			scaleYRandom, _, err := generator.Random(ctx, options.NewRandomOptions(0.5, 1.5))
			if err != nil {
				return err
			}

			scale = osb.Vector2{
				X: opts.Scale.X * scaleXRandom,
				Y: opts.Scale.Y * scaleYRandom,
			}
		} else {
			shift, _, err := generator.Random(ctx, options.NewRandomOptions(0.5, 1.2))
			if err != nil {
				return err
			}

			scale = osb.Vector2{X: opts.Scale.X * shift, Y: opts.Scale.Y * shift}
		}

		featherIndex := int64(0)

		if opts.Feather {
			result, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(1, 4))
			if err != nil {
				return err
			}

			featherIndex = result.Value
		}

		flipH := int64(0)

		if opts.Feather {
			result, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(0, 20))
			if err != nil {
				return err
			}

			flipH = result.Value
		}

		path := opts.Path

		if opts.Feather {
			path = fmt.Sprintf("sb/feather/feather%d.png", featherIndex)
		}

		bitmap, _, err := generator.GetBitmap(ctx, options.PathOptions{
			Path: filepath.Join(helpers.FixtureMapset(), path),
		})

		if err != nil {
			return err
		}

		size := osb.Vector2{X: bitmap.Width * scale.X, Y: bitmap.Height * scale.Y}

		originVector, _, err := client.Origin.GetOriginVector(
			ctx,
			options.NewOriginGetOriginVectorOptions(opts.Origin, size.X, size.Y),
		)

		if err != nil {
			return err
		}

		// Skip a particle whose whole flight stays off screen.
		visible := false

		for time := 0.0; time < loopDuration; time += 200 {
			progress := 0.0

			if loopDuration != 0 {
				progress = time / loopDuration
			}

			position := startPosition.Lerp(endPosition, progress)

			inBounds, _, err := client.Origin.InScreenBounds(
				ctx,
				options.NewOriginInScreenBoundsOptions(
					position,
					size,
					spriteRotation,
					*originVector,
				),
			)

			if err != nil {
				return err
			}

			if inBounds {
				visible = true
				break
			}
		}

		if !visible {
			continue
		}

		color := opts.Color

		// Vary the saturation and lightness around the base color, keeping the hue.
		if opts.ColorVariance > 0 {
			variance, _, err := client.Math.Clamp(
				ctx,
				options.NewMathClampOptions(opts.ColorVariance, 0, 1),
			)

			if err != nil {
				return err
			}

			hsba, _, err := client.Color.ToHsl(ctx, options.NewColorToHslOptions(color))
			if err != nil {
				return err
			}

			sMin := math.Max(0, hsba.Y-variance*0.5)
			sMax := math.Min(sMin+variance, 1)
			vMin := math.Max(0, hsba.Z-variance*0.5)
			vMax := math.Min(vMin+variance, 1)
			sValue, _, err := generator.Random(ctx, options.NewRandomOptions(sMin, sMax))
			if err != nil {
				return err
			}

			vValue, _, err := generator.Random(ctx, options.NewRandomOptions(vMin, vMax))
			if err != nil {
				return err
			}

			colorValue, _, err := client.Color.FromHsl(
				ctx,
				options.NewColorFromHslOptions(osb.Vector4{
					X: hsba.X,
					Y: sValue,
					Z: vValue,
					W: color.A,
				}),
			)

			if err != nil {
				return err
			}

			color = *colorValue
		}

		sprite, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
			TexturePath: path,
			Origin:      &opts.Origin,
		})

		if err != nil {
			return err
		}

		if opts.Feather {
			if spriteRotation != 0 {
				startRotation, _, err := generator.Random(
					ctx,
					options.NewRandomOptions(-spriteRotation, spriteRotation),
				)

				if err != nil {
					return err
				}

				endRotation, _, err := generator.Random(
					ctx,
					options.NewRandomOptions(-spriteRotation, spriteRotation),
				)

				if err != nil {
					return err
				}

				if _, err := sprite.Rotate(ctx, options.Node2dScalarCommandOptions{
					StartTime: startTime,
					Start:     startRotation,
					EndTime:   helpers.Ptr(endTime),
					End:       &endRotation,
				}); err != nil {
					return err
				}
			}
		} else if spriteRotation != 0 {
			if _, err := sprite.Rotate(
				ctx,
				options.NewNode2dScalarCommandOptions(startTime, spriteRotation),
			); err != nil {
				return err
			}
		}

		if color.R != 1 || color.G != 1 || color.B != 1 {
			if _, err := sprite.Color(ctx, options.Object2dColorOptions{
				StartTime: startTime,
				EndTime:   helpers.Ptr(startTime),
				Color:     &color,
			}); err != nil {
				return err
			}
		}

		if scale.X != 1 || scale.Y != 1 {
			if scale.X != scale.Y {
				if _, err := sprite.ScaleVec(
					ctx,
					options.NewNode2dVectorCommandOptions(startTime, scale),
				); err != nil {
					return err
				}
			} else {
				if _, err := sprite.Scale(
					ctx,
					options.NewNode2dScalarCommandOptions(startTime, scale.X),
				); err != nil {
					return err
				}
			}
		}

		if opts.Additive {
			if _, err := sprite.Additive(ctx, options.Object2dAdditiveOptions{
				Additive:  helpers.Ptr(true),
				StartTime: helpers.Ptr(startTime),
				EndTime:   helpers.Ptr(endTime),
			}); err != nil {
				return err
			}
		}

		if opts.Feather && flipH > 10 {
			if _, err := sprite.FlipH(ctx, options.Node2dToggleCommandOptions{
				StartTime: startTime,
				EndTime:   helpers.Ptr(endTime),
			}); err != nil {
				return err
			}
		}

		if _, err := sprite.StartLoopGroup(ctx, options.Node2dLoopOptions{
			Count:     &loopCount,
			StartTime: &startTime,
		}); err != nil {
			return err
		}

		if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
			StartTime: 0,
			EndTime:   helpers.Ptr(loopDuration * 0.2),
			Start:     helpers.Ptr(0.0),
			End:       helpers.Ptr(color.A),
			Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT),
		}); err != nil {
			return err
		}

		if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
			StartTime: loopDuration * 0.8,
			EndTime:   helpers.Ptr(loopDuration),
			Start:     helpers.Ptr(color.A),
			End:       helpers.Ptr(0.0),
			Easing:    osb.OsbEasingValue(osb.OSBEASING_IN),
		}); err != nil {
			return err
		}

		if _, err := sprite.Move(ctx, options.Node2dVectorCommandOptions{
			StartTime: 0,
			Start:     startPosition,
			EndTime:   helpers.Ptr(loopDuration),
			End:       &endPosition,
			Easing:    osb.OsbEasingValue(opts.Easing),
		}); err != nil {
			return err
		}

		if _, err := sprite.EndGroup(ctx); err != nil {
			return err
		}
	}

	return nil
}
