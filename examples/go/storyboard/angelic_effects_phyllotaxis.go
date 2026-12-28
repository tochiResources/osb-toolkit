// 2D phyllotaxis (golden-spiral) feather swirls for the Angelic Layer
// pipeline.

package storyboard

import (
	"context"
	"fmt"
	"math"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

type phylloPoint struct {
	time float64
	x    float64
	y    float64
}

// AddPhyllotaxis authors the 2D phyllotaxis (golden-spiral) feather swirls.
func AddPhyllotaxis(
	ctx context.Context,
	generator *osbClientRuntime.Generator,
	client *clientkit.Client,
) error {
	// ## Backdrop

	if _, _, err := generator.Seed(ctx, options.RandomSeedOptions{Seed: 2}); err != nil {
		return err
	}

	layerName := "phyllotaxis"
	background := osb.OSBLAYER_BACKGROUND

	layer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
		Name:     &layerName,
		OsbLayer: &background,
	})

	if err != nil {
		return err
	}

	startTime := 262704.0
	endTime := 291795.0
	centre := osb.OSBORIGIN_CENTRE

	bg, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
		TexturePath: "sb/pixel.png",
		Origin:      &centre,
	})

	if err != nil {
		return err
	}

	if _, err := bg.Move(
		ctx,
		options.NewNode2dVectorCommandOptions(startTime, osb.Vector2{X: 320, Y: 240}),
	); err != nil {
		return err
	}

	scaleVec := osb.Vector2{
		X: client.StoryboardField.WidthWidescreen(),
		Y: client.StoryboardField.Height(),
	}

	if _, err := bg.ScaleVec(
		ctx,
		options.NewNode2dVectorCommandOptions(startTime, scaleVec),
	); err != nil {
		return err
	}

	if _, err := bg.Fade(ctx, options.Object2dFadeOptions{
		StartTime: startTime,
		EndTime:   helpers.Ptr(startTime + 150),
		Start:     helpers.Ptr(0.0),
		End:       helpers.Ptr(1.0),
	}); err != nil {
		return err
	}

	if _, err := bg.Fade(ctx, options.Object2dFadeOptions{
		StartTime: endTime,
		EndTime:   helpers.Ptr(endTime + 1500),
		Start:     helpers.Ptr(1.0),
		End:       helpers.Ptr(0.0),
	}); err != nil {
		return err
	}

	overlay, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
		TexturePath: "sb/highlight.png",
		Origin:      &centre,
	})

	if err != nil {
		return err
	}

	if _, err := overlay.Move(
		ctx,
		options.NewNode2dVectorCommandOptions(startTime, osb.Vector2{X: 320, Y: 240}),
	); err != nil {
		return err
	}

	if _, err := overlay.Scale(
		ctx,
		options.NewNode2dScalarCommandOptions(startTime, 0.6),
	); err != nil {
		return err
	}

	overlayColor := osb.Color4FromRgba8(233, 233, 233, 255)

	if _, err := overlay.Color(ctx, options.Object2dColorOptions{
		StartTime: startTime,
		EndTime:   helpers.Ptr(startTime),
		Color:     &overlayColor,
	}); err != nil {
		return err
	}

	if _, err := overlay.Fade(ctx, options.Object2dFadeOptions{
		StartTime: startTime,
		EndTime:   helpers.Ptr(startTime + 1500),
		Start:     helpers.Ptr(0.0),
		End:       helpers.Ptr(1.0),
	}); err != nil {
		return err
	}

	if _, err := overlay.Fade(ctx, options.Object2dFadeOptions{
		StartTime: endTime,
		EndTime:   helpers.Ptr(endTime + 50),
		Start:     helpers.Ptr(1.0),
		End:       helpers.Ptr(0.0),
	}); err != nil {
		return err
	}

	// ## Feather spirals

	duration := endTime - startTime

	// Feather spirals: each spiral places its feathers like seeds in a sunflower (radius grows with
	// the square root of the index), turning slowly over time. The path is sampled every
	// `smoothness` ms.
	smoothness := 5000.0
	maxOffset := int64(math.Floor(duration / 6))

	for amount := 0; amount < 15; amount++ {
		startOffsetResult, _, err := generator.RandomInt(
			ctx,
			options.NewRandomIntOptions(0, maxOffset),
		)

		if err != nil {
			return err
		}

		start := startTime + float64(startOffsetResult.Value)

		endOffsetResult, _, err := generator.RandomInt(
			ctx,
			options.NewRandomIntOptions(0, maxOffset),
		)

		if err != nil {
			return err
		}

		end := endTime - float64(endOffsetResult.Value)
		countResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(40, 70))
		if err != nil {
			return err
		}

		count := int(countResult.Value)
		angle, _, err := generator.Random(ctx, options.NewRandomOptions(-5.0, 6.0))
		if err != nil {
			return err
		}

		angleRadians, _, err := client.Math.Radians(ctx, options.MathRadiansOptions{Degrees: angle})
		if err != nil {
			return err
		}

		spacingResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(5, 20))
		if err != nil {
			return err
		}

		spacing := float64(spacingResult.Value)
		centerXResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(100, 600))
		if err != nil {
			return err
		}

		centerYResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(50, 430))
		if err != nil {
			return err
		}

		center := osb.Vector2{X: float64(centerXResult.Value), Y: float64(centerYResult.Value)}
		points := make([][]phylloPoint, count)
		oppositeAngle := angle <= 0
		const angleStep = 0.000001

		for index := 0; index < count; index++ {
			radiusSqrt, _, err := client.Math.Sqrt(ctx, options.NewMathSqrtOptions(float64(index)))
			if err != nil {
				return err
			}

			radius := spacing * radiusSqrt

			for t := start; t < end; t += smoothness {
				theta := float64(index) * (angleRadians + angleStep*(start-t))
				actual := theta

				if oppositeAngle {
					actual = -theta
				}

				cosValue, _, err := client.Math.Cos(ctx, options.MathCosOptions{Value: actual})
				if err != nil {
					return err
				}

				sinValue, _, err := client.Math.Sin(ctx, options.MathSinOptions{Value: actual})
				if err != nil {
					return err
				}

				points[index] = append(points[index], phylloPoint{
					time: t,
					x:    radius*cosValue + center.X,
					y:    radius*sinValue + center.Y,
				})
			}
		}

		for index := 0; index < count; index++ {
			featherIndexResult, _, err := generator.RandomInt(
				ctx,
				options.NewRandomIntOptions(2, 4),
			)

			if err != nil {
				return err
			}

			sprite, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
				TexturePath: fmt.Sprintf("sb/feather/feather%d.png", featherIndexResult.Value),
				Origin:      &centre,
			})

			if err != nil {
				return err
			}

			// Feathers appear one after another, 10 ms apart, and leave in reverse order.
			timePerSprite := 10.0

			if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
				StartTime: start + timePerSprite*float64(index) - 200,
				EndTime:   helpers.Ptr(start + timePerSprite*float64(index)),
				Start:     helpers.Ptr(0.0),
				End:       helpers.Ptr(1.0),
			}); err != nil {
				return err
			}

			if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
				StartTime: end - timePerSprite*float64(index) - 200,
				EndTime:   helpers.Ptr(end - timePerSprite*float64(index)),
				Start:     helpers.Ptr(1.0),
				End:       helpers.Ptr(0.0),
			}); err != nil {
				return err
			}

			frames := points[index]

			for frame := 0; frame < len(frames)-1; frame++ {
				a := frames[frame]
				b := frames[frame+1]

				if _, err := sprite.Move(ctx, options.Node2dVectorCommandOptions{
					StartTime: a.time,
					Start:     osb.Vector2{X: a.x, Y: a.y},
					EndTime:   helpers.Ptr(b.time),
					End:       &osb.Vector2{X: b.x, Y: b.y},
				}); err != nil {
					return err
				}
			}

			scaleMultiplier, _, err := generator.Random(ctx, options.NewRandomOptions(0.1, 1))
			if err != nil {
				return err
			}

			realScaling, _, err := generator.Random(ctx, options.NewRandomOptions(0.03, 0.3))
			if err != nil {
				return err
			}

			if _, err := sprite.Scale(ctx, options.Node2dScalarCommandOptions{
				StartTime: start + timePerSprite*float64(index),
				Start:     0.03 * scaleMultiplier,
				EndTime:   helpers.Ptr(start + timePerSprite*float64(index) + 200),
				End:       helpers.Ptr(realScaling * scaleMultiplier),
			}); err != nil {
				return err
			}

			rotationAngle, _, err := generator.Random(ctx, options.NewRandomOptions(0, 360))
			if err != nil {
				return err
			}

			rotationRadians, _, err := client.Math.Radians(ctx, options.MathRadiansOptions{
				Degrees: rotationAngle,
			})

			if err != nil {
				return err
			}

			if _, err := sprite.Rotate(ctx, options.Node2dScalarCommandOptions{
				StartTime: start,
				Start:     rotationRadians,
				EndTime:   helpers.Ptr(end),
				End:       &rotationRadians,
			}); err != nil {
				return err
			}

			black, _, err := generator.Random(ctx, options.NewRandomOptions(0, 0.25))
			if err != nil {
				return err
			}

			blackColor := osb.Color4{R: black, G: black, B: black, A: 1}

			if _, err := sprite.Color(ctx, options.Object2dColorOptions{
				StartTime: float64(index),
				EndTime:   helpers.Ptr(float64(index)),
				Color:     &blackColor,
			}); err != nil {
				return err
			}
		}
	}

	return nil
}
