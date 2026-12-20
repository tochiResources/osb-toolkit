package shared

import (
	"context"
	"fmt"
	"math"
	"sort"
	"strings"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
)

type followOptions struct {
	Opacity    float64
	Flicker    float64
	UseColor   bool
	Paths      []string
	FixedScale float64
	FadeTime   float64
}

func defaultFollowOptions() followOptions {
	return followOptions{Opacity: 0.8, Flicker: 0.1}
}

// authorBeatmapEffects authors the hit-object follow spotlights and section
// highlight sliders.
func authorBeatmapEffects(ctx context.Context, generator *osbClientRuntime.Generator, hitObjects []osb.HitObject) {
	makeSpotlight := func(layerName string, osbLayer osb.OsbLayer) (*osbClientRuntime.Layer, func(osb.HitObject, float64) vec2) {
		seedAngelicRng(0)
		layer := angelicLayer(ctx, generator, layerName, osbLayer)
		sliderPositionAt := func(hit osb.HitObject, time float64) vec2 {
			duration := math.Max(1, hit.EndTime-hit.StartTime)
			t := clamp((time-hit.StartTime)/duration, 0, 1)
			return vec2{
				X: lerp(hit.X, hit.EndPosition.X, t),
				Y: lerp(hit.Y, hit.EndPosition.Y, t),
			}
		}
		return layer, sliderPositionAt
	}

	// HitobjectFollow
	{
		layer, sliderPositionAt := makeSpotlight("spotlights follow", osb.OSBLAYER_BACKGROUND)
		follow := func(startTime, endTime, fadeOutThreshold float64, opts followOptions) {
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
				} else if opts.FadeTime > 0 {
					realEnd = hit.EndTime + opts.FadeTime
				}
				var path string
				if opts.Paths != nil {
					path = opts.Paths[ri(0, len(opts.Paths))]
				} else {
					path = strings.ReplaceAll(fmt.Sprintf("sb/spotlight%d.png", ri(0, 3)), "0", "")
				}
				sprite := angelicSprite(ctx, layer, path, osb.OSBORIGIN_CENTRE, hit.X, hit.Y)
				scaleValue := 2.0
				if opts.FixedScale > 0 {
					scaleValue = opts.FixedScale
				} else if strings.HasSuffix(path, "spotlight.png") {
					scaleValue = 4
				}
				spriteScaleTo(ctx, sprite, hit.StartTime, scaleValue)
				endOpacity := 0.0
				if fadeOutDisabled {
					endOpacity = opts.Opacity + opts.Flicker
				}
				spriteFadeEase(ctx, sprite, osb.OSBEASING_IN_SINE, hit.StartTime, realEnd, opts.Opacity, endOpacity)
				if opts.UseColor {
					spriteAdditive(ctx, sprite, hit.StartTime, realEnd)
					spriteColorTo(ctx, sprite, hit.StartTime, hit.Color)
				} else {
					spriteColorTo(ctx, sprite, hit.StartTime, colorBlack)
				}
				spriteRotateTo(ctx, sprite, hit.StartTime, deg(rnd(-70, 70)))
				if hit.Kind == osb.HITOBJECTKIND_SLIDER {
					timestep := angelicBeat / 8
					moment := hit.StartTime
					for {
						segmentEnd := moment + timestep
						complete := hit.EndTime-segmentEnd < 5
						if complete {
							segmentEnd = hit.EndTime
						}
						startPos := sliderPositionAt(hit, moment)
						endPos := sliderPositionAt(hit, segmentEnd)
						spriteMove(ctx, sprite, moment, segmentEnd, startPos, endPos)
						if complete {
							break
						}
						moment += timestep
					}
				}
			}
		}
		follow(75431, 77022, 250, defaultFollowOptions())
		follow(79976, 80772, 150, defaultFollowOptions())
		follow(82704, 84181, 250, defaultFollowOptions())
		follow(86795, 88045, 250, defaultFollowOptions())
		spotlightPath := []string{"sb/spotlight.png"}
		fast := followOptions{Opacity: 0.8, Flicker: 0.02, Paths: spotlightPath, FixedScale: 2}
		follow(91795, 92590, 200, fast)
		follow(92704, 93499, 200, fast)
		follow(93613, 94408, 200, fast)
		follow(94522, 95317, 200, followOptions{Opacity: 0.8, Flicker: 0.02})
		follow(95431, 96795, 200, fast)
		const offset = 14545.0
		follow(91795+offset, 92590+offset, 200, fast)
		follow(92704+offset, 93499+offset, 200, fast)
		follow(93613+offset, 94408+offset, 200, fast)
		follow(94522+offset, 95317+offset, 200, followOptions{Opacity: 0.8, Flicker: 0.02})
		follow(95431+offset, 96795+offset, 200, fast)
		long := followOptions{Opacity: 0.8, Flicker: 0.04, Paths: spotlightPath, FixedScale: 3, FadeTime: 150}
		follow(262704, 284522, 50, long)
		follow(284522, 285885, 200, followOptions{Opacity: 0.8, Flicker: 0.02, Paths: []string{"sb/spotlight1.png", "sb/spotlight2.png"}})
		follow(285885, 291795, 50, long)
	}

	// HitObjectHighlight
	{
		layer, sliderPositionAt := makeSpotlight("spotlights highlight", osb.OSBLAYER_FOREGROUND)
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
		for _, section := range sections {
			startTime, endTime := section[0], section[1]
			sprite := angelicSprite(ctx, layer, "sb/spotlight.png", osb.OSBORIGIN_CENTRE, 0, 0)
			spriteScaleTo(ctx, sprite, startTime, 3)
			spriteFade(ctx, sprite, startTime, startTime+200, 0, 0.9)
			spriteFade(ctx, sprite, endTime, endTime+200, 0.9, 0)
			spriteColorTo(ctx, sprite, startTime, colorBlack)
			positions := map[float64]vec2{}
			valueAt := func(time float64) vec2 {
				if len(positions) == 0 {
					return vec2{X: 0, Y: 0}
				}
				keys := make([]float64, 0, len(positions))
				for key := range positions {
					keys = append(keys, key)
				}
				sort.Float64s(keys)
				if time <= keys[0] {
					return positions[keys[0]]
				}
				if time >= keys[len(keys)-1] {
					return positions[keys[len(keys)-1]]
				}
				for index := 0; index < len(keys)-1; index++ {
					t0, p0 := keys[index], positions[keys[index]]
					t1, p1 := keys[index+1], positions[keys[index+1]]
					if time <= t1 {
						t := 0.0
						if t1 != t0 {
							t = (time - t0) / (t1 - t0)
						}
						return vec2{X: lerp(p0.X, p1.X, t), Y: lerp(p0.Y, p1.Y, t)}
					}
				}
				return positions[keys[len(keys)-1]]
			}
			for _, hit := range hitObjects {
				if startTime != 0 || endTime != 0 {
					if hit.StartTime < startTime-5 || endTime-5 <= hit.StartTime {
						continue
					}
				}
				offset := vec2{X: hit.StackOffset.X, Y: hit.StackOffset.Y}
				if hit.Kind == osb.HITOBJECTKIND_SLIDER {
					timestep := angelicBeat / 16
					moment := hit.StartTime
					for {
						segmentEnd := moment + timestep
						complete := hit.EndTime-segmentEnd < 5
						if complete {
							segmentEnd = hit.EndTime
						}
						positions[moment] = valueAt(moment)
						end := sliderPositionAt(hit, segmentEnd)
						positions[moment] = vec2{X: end.X + offset.X, Y: end.Y + offset.Y}
						if complete {
							break
						}
						moment += timestep
					}
				} else {
					pos := sliderPositionAt(hit, hit.StartTime)
					positions[hit.StartTime] = vec2{X: pos.X + offset.X, Y: pos.Y + offset.Y}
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
				spriteMove(ctx, sprite, ta, tb, pa, pb)
			}
		}
	}
}
