// Beatmap-driven spotlight sprites that follow hit objects and sliders.

package storyboard

import (
	"context"
	"fmt"
	"sort"
	"strings"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientCore "github.com/tochiResources/osb-toolkit/packages/go/osb/client/core"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

// AddHitobjectFollow authors the spotlight followers for every configured
// timing window in the showcase map.
func AddHitobjectFollow(
	ctx context.Context,
	generator *osbClientRuntime.Generator,
	client *clientkit.Client,
	hitObjects []osb.HitObject,
) error {
	if _, _, err := generator.Seed(ctx, options.RandomSeedOptions{Seed: 0}); err != nil {
		return err
	}

	layerName := "spotlights follow"
	background := osb.OSBLAYER_BACKGROUND

	layer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
		Name:     &layerName,
		OsbLayer: &background,
	})

	if err != nil {
		return err
	}

	centre := osb.OSBORIGIN_CENTRE

	follow := func(
		startTime, endTime, fadeOutThreshold float64,
		opacity, flicker float64,
		useColor bool,
		paths []string,
		fixedScale, fadeTime float64,
	) error {
		for index := 0; index < len(hitObjects); index++ {
			hit := hitObjects[index]

			if hit.StartTime < startTime-5 || endTime-5 <= hit.StartTime {
				continue
			}

			fadeOutDisabled := hit.EndTime < endTime-fadeOutThreshold
			var next *osb.HitObject

			if fadeOutDisabled && index != len(hitObjects)-1 {
				next = &hitObjects[index+1]
			}

			realEnd := hit.EndTime + 500

			if next != nil {
				realEnd = next.StartTime
			} else if fadeTime > 0 {
				realEnd = hit.EndTime + fadeTime
			}

			var path string

			if paths != nil {
				result, _, err := generator.RandomInt(
					ctx,
					options.NewRandomIntOptions(0, int64(len(paths))),
				)

				if err != nil {
					return err
				}

				path = paths[result.Value]
			} else {
				result, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(0, 3))
				if err != nil {
					return err
				}

				path = strings.ReplaceAll(fmt.Sprintf("sb/spotlight%d.png", result.Value), "0", "")
			}

			sprite, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
				TexturePath: path,
				Origin:      &centre,
			})

			if err != nil {
				return err
			}

			if hit.Kind != osb.HITOBJECTKIND_SLIDER {
				if _, err := sprite.Move(
					ctx,
					options.NewNode2dVectorCommandOptions(hit.StartTime, osb.Vector2{
						X: hit.X,
						Y: hit.Y,
					}),
				); err != nil {
					return err
				}
			}

			scaleValue := 2.0

			if fixedScale > 0 {
				scaleValue = fixedScale
			} else if strings.HasSuffix(path, "spotlight.png") {
				scaleValue = 4
			}

			if _, err := sprite.Scale(
				ctx,
				options.NewNode2dScalarCommandOptions(hit.StartTime, scaleValue),
			); err != nil {
				return err
			}

			endOpacity := 0.0

			if fadeOutDisabled {
				endOpacity = opacity + flicker
			}

			if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
				StartTime: hit.StartTime,
				EndTime:   helpers.Ptr(realEnd),
				Start:     helpers.Ptr(opacity),
				End:       helpers.Ptr(endOpacity),
				Easing:    osb.OsbEasingValue(osb.OSBEASING_IN_SINE),
			}); err != nil {
				return err
			}

			if useColor {
				if _, err := sprite.Additive(ctx, options.Object2dAdditiveOptions{
					Additive:  helpers.Ptr(true),
					StartTime: helpers.Ptr(hit.StartTime),
					EndTime:   helpers.Ptr(realEnd),
				}); err != nil {
					return err
				}

				hitColor := hit.Color

				if _, err := sprite.Color(ctx, options.Object2dColorOptions{
					StartTime: hit.StartTime,
					EndTime:   helpers.Ptr(hit.StartTime),
					Color:     &hitColor,
				}); err != nil {
					return err
				}
			} else {
				black := osb.Color4Black

				if _, err := sprite.Color(ctx, options.Object2dColorOptions{
					StartTime: hit.StartTime,
					EndTime:   helpers.Ptr(hit.StartTime),
					Color:     &black,
				}); err != nil {
					return err
				}
			}

			rotationDegrees, _, err := generator.Random(ctx, options.NewRandomOptions(-70, 70))
			if err != nil {
				return err
			}

			rotationRadians, _, err := client.Math.Radians(ctx, options.MathRadiansOptions{
				Degrees: rotationDegrees,
			})

			if err != nil {
				return err
			}

			if _, err := sprite.Rotate(
				ctx,
				options.NewNode2dScalarCommandOptions(hit.StartTime, rotationRadians),
			); err != nil {
				return err
			}

			if hit.Kind == osb.HITOBJECTKIND_SLIDER {
				beatDuration, _, err := generator.BeatDurationAt(
					ctx,
					options.NewTimeOptions(hit.StartTime),
				)

				if err != nil {
					return err
				}

				timestep := beatDuration / 8
				time := hit.StartTime

				for {
					segmentEnd := time + timestep
					complete := hit.EndTime-segmentEnd < 5

					if complete {
						segmentEnd = hit.EndTime
					}

					startPosition, _, err := client.OsuPlayfield.HitObjectPositionAt(
						ctx,
						options.NewHitObjectPositionOptions(hit, time),
					)

					if err != nil {
						return err
					}

					endPosition, _, err := client.OsuPlayfield.HitObjectPositionAt(
						ctx,
						options.NewHitObjectPositionOptions(hit, segmentEnd),
					)

					if err != nil {
						return err
					}

					if _, err := sprite.Move(ctx, options.Node2dVectorCommandOptions{
						StartTime: time,
						Start:     *startPosition,
						EndTime:   helpers.Ptr(segmentEnd),
						End:       endPosition,
					}); err != nil {
						return err
					}

					if complete {
						break
					}

					time += timestep
				}
			}
		}

		return nil
	}

	// ## Follow windows

	if err := follow(75431, 77022, 250, 0.8, 0.1, false, nil, 0, 0); err != nil {
		return err
	}

	if err := follow(79976, 80772, 150, 0.8, 0.1, false, nil, 0, 0); err != nil {
		return err
	}

	if err := follow(82704, 84181, 250, 0.8, 0.1, false, nil, 0, 0); err != nil {
		return err
	}

	if err := follow(86795, 88045, 250, 0.8, 0.1, false, nil, 0, 0); err != nil {
		return err
	}

	spotlightPath := []string{"sb/spotlight.png"}

	if err := follow(91795, 92590, 200, 0.8, 0.02, false, spotlightPath, 2, 0); err != nil {
		return err
	}

	if err := follow(92704, 93499, 200, 0.8, 0.02, false, spotlightPath, 2, 0); err != nil {
		return err
	}

	if err := follow(93613, 94408, 200, 0.8, 0.02, false, spotlightPath, 2, 0); err != nil {
		return err
	}

	if err := follow(94522, 95317, 200, 0.8, 0.02, false, nil, 0, 0); err != nil {
		return err
	}

	if err := follow(95431, 96795, 200, 0.8, 0.02, false, spotlightPath, 2, 0); err != nil {
		return err
	}

	offset := 14545.0

	if err := follow(
		91795+offset,
		92590+offset,
		200,
		0.8,
		0.02,
		false,
		spotlightPath,
		2,
		0,
	); err != nil {
		return err
	}

	if err := follow(
		92704+offset,
		93499+offset,
		200,
		0.8,
		0.02,
		false,
		spotlightPath,
		2,
		0,
	); err != nil {
		return err
	}

	if err := follow(
		93613+offset,
		94408+offset,
		200,
		0.8,
		0.02,
		false,
		spotlightPath,
		2,
		0,
	); err != nil {
		return err
	}

	if err := follow(94522+offset, 95317+offset, 200, 0.8, 0.02, false, nil, 0, 0); err != nil {
		return err
	}

	if err := follow(
		95431+offset,
		96795+offset,
		200,
		0.8,
		0.02,
		false,
		spotlightPath,
		2,
		0,
	); err != nil {
		return err
	}

	if err := follow(262704, 284522, 50, 0.8, 0.04, false, spotlightPath, 3, 150); err != nil {
		return err
	}

	if err := follow(
		284522,
		285885,
		200,
		0.8,
		0.02,
		false,
		[]string{"sb/spotlight1.png", "sb/spotlight2.png"},
		0,
		0,
	); err != nil {
		return err
	}

	if err := follow(285885, 291795, 50, 0.8, 0.04, false, spotlightPath, 3, 150); err != nil {
		return err
	}

	return nil
}

// AddHitobjectHighlight authors the eight highlight sprites across the kiai
// section of the showcase map.
func AddHitobjectHighlight(
	ctx context.Context,
	generator *osbClientRuntime.Generator,
	hitObjects []osb.HitObject,
) error {
	if _, _, err := generator.Seed(ctx, options.RandomSeedOptions{Seed: 0}); err != nil {
		return err
	}

	playfield := new(osbClientCore.OsuPlayfield)
	layerName := "spotlights highlight"
	foreground := osb.OSBLAYER_FOREGROUND

	layer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
		Name:     &layerName,
		OsbLayer: &foreground,
	})

	if err != nil {
		return err
	}

	// ## Highlight sections

	sections := [][2]float64{
		{233613, 236795},
		{237249, 240431},
		{240886, 244067},
		{244522, 247931},
		{248158, 251340},
		{251795, 254976},
		{255431, 258613},
		{259067, 262476},
	}

	centre := osb.OSBORIGIN_CENTRE

	for _, section := range sections {
		startTime, endTime := section[0], section[1]

		sprite, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
			TexturePath: "sb/spotlight.png",
			Origin:      &centre,
		})

		if err != nil {
			return err
		}

		if _, err := sprite.Scale(
			ctx,
			options.NewNode2dScalarCommandOptions(startTime, 3),
		); err != nil {
			return err
		}

		if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
			StartTime: startTime,
			EndTime:   helpers.Ptr(startTime + 200),
			Start:     helpers.Ptr(0.0),
			End:       helpers.Ptr(0.9),
		}); err != nil {
			return err
		}

		if _, err := sprite.Fade(ctx, options.Object2dFadeOptions{
			StartTime: endTime,
			EndTime:   helpers.Ptr(endTime + 200),
			Start:     helpers.Ptr(0.9),
			End:       helpers.Ptr(0.0),
		}); err != nil {
			return err
		}

		black := osb.Color4Black

		if _, err := sprite.Color(ctx, options.Object2dColorOptions{
			StartTime: startTime,
			EndTime:   helpers.Ptr(startTime),
			Color:     &black,
		}); err != nil {
			return err
		}

		positions := map[float64]osb.Vector2{}

		for _, hit := range hitObjects {
			if startTime != 0 || endTime != 0 {
				if hit.StartTime < startTime-5 || endTime-5 <= hit.StartTime {
					continue
				}
			}

			offset := hit.StackOffset

			positionAt := func(time float64) (osb.Vector2, error) {
				position, _, err := playfield.HitObjectPositionAt(
					ctx,
					options.NewHitObjectPositionOptions(hit, time),
				)

				if err != nil {
					return osb.Vector2{}, err
				}

				return osb.Vector2{X: position.X + offset.X, Y: position.Y + offset.Y}, nil
			}

			if hit.Kind == osb.HITOBJECTKIND_SLIDER {
				beatDuration, _, err := generator.BeatDurationAt(
					ctx,
					options.NewTimeOptions(hit.StartTime),
				)

				if err != nil {
					return err
				}

				timestep := beatDuration / 16
				time := hit.StartTime

				for {
					complete := hit.EndTime-(time+timestep) < 5
					positionTime := time + timestep

					if complete {
						positionTime = hit.EndTime
					}

					position, err := positionAt(positionTime)
					if err != nil {
						return err
					}

					positions[time] = position

					if complete {
						break
					}

					time += timestep
				}
			} else {
				position, err := positionAt(hit.StartTime)
				if err != nil {
					return err
				}

				positions[hit.StartTime] = position
			}
		}

		keys := make([]float64, 0, len(positions))

		for key := range positions {
			keys = append(keys, key)
		}

		sort.Float64s(keys)

		for index := 0; index < len(keys)-1; index++ {
			ta, pa := keys[index], positions[keys[index]]
			tb, pb := keys[index+1], positions[keys[index+1]]

			if _, err := sprite.Move(ctx, options.Node2dVectorCommandOptions{
				StartTime: ta,
				Start:     pa,
				EndTime:   helpers.Ptr(tb),
				End:       &pb,
			}); err != nil {
				return err
			}
		}
	}

	return nil
}
