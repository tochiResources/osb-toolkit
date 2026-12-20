package shared

import (
	"context"
	"fmt"
	"math"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
)

// authorTrademark authors the intro trademark logo, masks and orbiting
// particles.
func authorTrademark(ctx context.Context, generator *osbClientRuntime.Generator) {
	seedAngelicRng(0)
	layer := angelicLayer(ctx, generator, "trademark", osb.OSBLAYER_BACKGROUND)
	const (
		startTime  = 0.0
		logoWidth  = 258.0
		logoHeight = 120.0
	)
	bg := angelicSprite(ctx, layer, "sb/trademark/p.png", osb.OSBORIGIN_CENTRE, 320, 240)
	logo := angelicSprite(ctx, layer, "sb/trademark/tochi.png", osb.OSBORIGIN_CENTRE, 0, 0)
	logo2 := angelicSprite(ctx, layer, "sb/trademark/tochi2.png", osb.OSBORIGIN_CENTRE, 0, 0)
	mask := angelicSprite(ctx, layer, "sb/trademark/p.png", osb.OSBORIGIN_CENTRE, 0, 0)
	mask2 := angelicSprite(ctx, layer, "sb/trademark/p.png", osb.OSBORIGIN_CENTRE, 0, 0)
	angelicSample(ctx, layer, "sb/trademark/voicetag2.ogg", startTime-10000, 90)

	spriteScaleVecTo(ctx, bg, startTime-10000, vec2{X: angelicWidth, Y: angelicHeight})
	spriteFade(ctx, bg, startTime-10000, startTime-9000, 0, 1)
	spriteFade(ctx, bg, startTime-800, startTime, 1, 0)
	position := vec2{X: 320, Y: 240}
	spriteMoveTo(ctx, logo2, startTime-7200, position)
	spriteColorTo(ctx, logo2, startTime-7200, colorBlack)
	spriteScaleEase(ctx, logo2, osb.OSBEASING_OUT_SINE, startTime-7200, startTime-6300, 0.4, 0.5)
	spriteFade(ctx, logo2, startTime-7200, startTime-6800, 0, 0.4)
	spriteFade(ctx, logo2, startTime-7200, startTime-6300, 0.4, 0)
	spriteMoveTo(ctx, logo, startTime-7200, position)
	spriteScaleEase(ctx, logo, osb.OSBEASING_OUT_BACK, startTime-7200, startTime-6300, 0.6, 0.5)
	spriteFade(ctx, logo, startTime-7200, startTime-6300, 0, 1)
	spriteFade(ctx, logo, startTime-1300, startTime-800, 1, 0)

	const (
		sTime = startTime - 9000
		stop  = startTime - 7200
	)
	particleLayer := angelicLayer(ctx, generator, "trademark particles", osb.OSBLAYER_BACKGROUND)
	for index := 0; index < 50; index++ {
		sprite := angelicSprite(ctx, particleLayer, "sb/trademark/c.png", osb.OSBORIGIN_CENTRE, 0, 0)
		radiusStart := float64(ri(600, 854))
		radiusEnd := float64(ri(200, 400))
		angle := rnd(0, math.Pi*2)
		startPos := vec2{
			X: 320 + math.Cos(angle)*radiusStart,
			Y: 240 + math.Sin(angle)*radiusStart,
		}
		center := vec2{
			X: 320 + math.Cos(angle),
			Y: 240 + math.Sin(angle),
		}
		endPos := vec2{
			X: 320 + math.Cos(angle)*radiusEnd,
			Y: 240 + math.Sin(angle)*radiusEnd,
		}
		fade := rnd(0.2, 1)
		scale := rnd(0.1, 0.5)
		delay := float64(ri(0, 2000))
		spriteScaleTo(ctx, sprite, sTime-1000, scale)
		spriteScale(ctx, sprite, sTime+delay, stop, scale, scale*rnd(1.5, 4))
		spriteScaleTo(ctx, sprite, stop, scale)
		spriteColorTo(ctx, sprite, sTime-1000, colorBlack)
		spriteMoveEase(ctx, sprite, osb.OSBEASING_OUT_SINE, sTime-1000, sTime+delay, startPos, center)
		spriteMoveEase(ctx, sprite, osb.OSBEASING_OUT_ELASTIC, stop, stop+2000, center, endPos)
		spriteFade(ctx, sprite, sTime-float64(ri(500, 1000)), sTime, 0, fade)
		spriteFade(ctx, sprite, startTime-1300, startTime-800, fade, 0)
		spriteRotateTo(ctx, mask, stop+1400, deg(20))
		spriteScaleVecTo(ctx, mask, stop+1400, vec2{X: 30, Y: logoHeight*0.5 + 30})
		spriteMoveEase(ctx, mask, osb.OSBEASING_IN_OUT_EXPO, stop+1400, stop+2900,
			vec2{X: 320 + logoWidth/2.7, Y: 235},
			vec2{X: 320 - logoWidth/2.7, Y: 235})
		spriteRotateTo(ctx, mask2, stop+2500, deg(100))
		spriteScaleVecTo(ctx, mask2, stop+2500, vec2{X: 30, Y: logoWidth*0.5 + 30})
		spriteMoveEase(ctx, mask2, osb.OSBEASING_IN_OUT_EXPO, stop+2500, stop+4000,
			vec2{X: 320, Y: 235 - logoHeight*0.5},
			vec2{X: 320, Y: 235 + logoHeight*0.5})
	}
}

// authorPulses authors the full-screen additive pixel pulses on the beat hits.
func authorPulses(ctx context.Context, generator *osbClientRuntime.Generator) {
	seedAngelicRng(0)
	pulsesLayer := angelicLayer(ctx, generator, "pulses", osb.OSBLAYER_OVERLAY)
	foreground := angelicLayer(ctx, generator, "pulses foreground", osb.OSBLAYER_FOREGROUND)
	scale := vec2{X: angelicWidth, Y: angelicHeight}
	pulseOut := func(layer *osbClientRuntime.Layer, hits []float64, fadeTime, fade float64, color osb.Color4, additive bool) {
		for _, hit := range hits {
			sprite := angelicSprite(ctx, layer, "sb/pixel.png", osb.OSBORIGIN_CENTRE, 320, 240)
			if color.R != 1 || color.G != 1 || color.B != 1 {
				spriteColorTo(ctx, sprite, hit, color)
			}
			if additive {
				spriteAdditive(ctx, sprite, hit, hit+fadeTime)
			}
			spriteFade(ctx, sprite, hit, hit+fadeTime, fade, 0)
			spriteScaleVecTo(ctx, sprite, hit, scale)
		}
	}
	pulseIn := func(layer *osbClientRuntime.Layer, hits []float64, fadeTime, fade float64, color osb.Color4, additive bool) {
		for _, hit := range hits {
			sprite := angelicSprite(ctx, layer, "sb/pixel.png", osb.OSBORIGIN_CENTRE, 320, 240)
			if color.R != 1 || color.G != 1 || color.B != 1 {
				spriteColorTo(ctx, sprite, hit, color)
			}
			if additive {
				spriteAdditive(ctx, sprite, hit-fadeTime, hit)
			}
			spriteFade(ctx, sprite, hit-fadeTime, hit, 0, fade)
			spriteScaleVecTo(ctx, sprite, hit, scale)
		}
	}
	pulseOut(pulsesLayer, []float64{73613, 88158, 103158, 219067, 233613, 248158, 277249, 291795}, 1000, 0.35, colorAntiqueWhite, true)
	pulseIn(pulsesLayer, []float64{117249}, 500, 0.35, colorAntiqueWhite, true)
	pulseOut(pulsesLayer, []float64{117249}, 3000, 0.35, colorAntiqueWhite, true)
	pulseOut(pulsesLayer, []float64{175431}, 5000, 0.15, colorAntiqueWhite, true)
	pulseOut(pulsesLayer, []float64{189976}, 5000, 0.05, colorAntiqueWhite, true)
	pulseIn(foreground, []float64{59067}, angelicIntBeat*4, 1, colorWhite, false)
	pulseOut(foreground, []float64{59067}, angelicIntBeat*4, 0.35, colorAntiqueWhite, true)
	pulseIn(foreground, []float64{204522}, angelicIntBeat*4, 1, colorWhite, false)
	pulseOut(foreground, []float64{204522}, angelicIntBeat*3, 1, colorWhite, false)
	pulseOut(pulsesLayer, []float64{204522}, angelicIntBeat*3, 0.35, colorAntiqueWhite, true)
}

// authorParticleEffect authors one looping 2D particle effect with visibility
// culling.
func authorParticleEffect(ctx context.Context, generator *osbClientRuntime.Generator, seed *int, start, end float64, opts particleOptions) {
	if seed != nil {
		seedAngelicRng(*seed)
	}
	end = math.Min(end, angelicAudioDuration)
	start = math.Min(start, end)
	duration := end - start
	loopCount := int(math.Max(1, math.Floor(duration/opts.Lifetime)))
	layer := angelicLayer(ctx, generator, opts.LayerName, opts.OsbLayer)
	for index := 0; index < opts.ParticleCount; index++ {
		spawnAngle := rnd(0, math.Pi*2)
		spawnDistance := opts.SpawnSpread * math.Sqrt(rnd(0, 1))
		speed := opts.Speed
		if opts.VaryingSpeed {
			speed = opts.Speed * rnd(0.5, 1.5)
		}
		moveAngle := deg(opts.Angle + rnd(-opts.AngleSpread, opts.AngleSpread)*0.5)
		moveDistance := speed * opts.Lifetime * 0.001
		spriteRotation := moveAngle + deg(opts.Rotation)
		startPosition := vec2{
			X: opts.SpawnOrigin.X + math.Cos(spawnAngle)*spawnDistance,
			Y: opts.SpawnOrigin.Y + math.Sin(spawnAngle)*spawnDistance,
		}
		endPositionReal := vec2{
			X: startPosition.X + math.Cos(moveAngle)*moveDistance,
			Y: startPosition.Y + math.Sin(moveAngle)*moveDistance,
		}
		endPosition := vec2{
			X: endPositionReal.X,
			Y: clamp(endPositionReal.Y, opts.CutoffAtY, 1000),
		}
		loopDuration := duration / float64(loopCount)
		startTime := start + (float64(index)*loopDuration)/float64(opts.ParticleCount)
		endTime := startTime + loopDuration*float64(loopCount)
		var scale vec2
		if opts.Feather {
			scale = vec2{
				X: opts.Scale.X * rnd(0.5, 1.5),
				Y: opts.Scale.Y * rnd(0.5, 1.5),
			}
		} else {
			shift := rnd(0.5, 1.2)
			scale = vec2{X: opts.Scale.X * shift, Y: opts.Scale.Y * shift}
		}
		featherIndex := 0
		if opts.Feather {
			featherIndex = ri(1, 4)
		}
		flipH := 0
		if opts.Feather {
			flipH = ri(0, 20)
		}
		path := opts.Path
		if opts.Feather {
			path = fmt.Sprintf("sb/feather/feather%d.png", featherIndex)
		}
		bitmap := angelicBitmaps[path]
		if !inScreenBounds(bitmap, startPosition, endPosition, spriteRotation, scale, opts.Origin, loopDuration) {
			continue
		}
		color := opts.Color
		if opts.ColorVariance > 0 {
			variance := clamp(opts.ColorVariance, 0, 1)
			h, s, l, _ := rgbToHsl(color)
			sMin := math.Max(0, s-variance*0.5)
			sMax := math.Min(sMin+variance, 1)
			vMin := math.Max(0, l-variance*0.5)
			vMax := math.Min(vMin+variance, 1)
			sValue := rnd(sMin, sMax)
			vValue := rnd(vMin, vMax)
			color = hslToRgb(h, sValue, vValue, color.A)
		}
		sprite := angelicSprite(ctx, layer, path, opts.Origin, 0, 0)
		if opts.Feather {
			if spriteRotation != 0 {
				startRotation := rnd(-spriteRotation, spriteRotation)
				endRotation := rnd(-spriteRotation, spriteRotation)
				spriteRotate(ctx, sprite, startTime, endTime, startRotation, endRotation)
			}
		} else if spriteRotation != 0 {
			spriteRotateTo(ctx, sprite, startTime, spriteRotation)
		}
		if color.R != 1 || color.G != 1 || color.B != 1 {
			spriteColorTo(ctx, sprite, startTime, color)
		}
		if scale.X != 1 || scale.Y != 1 {
			if scale.X != scale.Y {
				spriteScaleVecTo(ctx, sprite, startTime, scale)
			} else {
				spriteScaleTo(ctx, sprite, startTime, scale.X)
			}
		}
		if opts.Additive {
			spriteAdditive(ctx, sprite, startTime, endTime)
		}
		if opts.Feather && flipH > 10 {
			spriteFlipH(ctx, sprite, startTime, endTime)
		}
		spriteStartLoop(ctx, sprite, startTime, float64(loopCount))
		spriteFadeEase(ctx, sprite, osb.OSBEASING_OUT, 0, loopDuration*0.2, 0, color.A)
		spriteFadeEase(ctx, sprite, osb.OSBEASING_IN, loopDuration*0.8, loopDuration, color.A, 0)
		spriteMoveEase(ctx, sprite, opts.Easing, 0, loopDuration, startPosition, endPosition)
		spriteEndGroup(ctx, sprite)
	}
}

// authorPhyllotaxis authors the 2D phyllotaxis (golden-spiral) feather swirls.
func authorPhyllotaxis(ctx context.Context, generator *osbClientRuntime.Generator) {
	seedAngelicRng(2)
	layer := angelicLayer(ctx, generator, "phyllotaxis", osb.OSBLAYER_BACKGROUND)
	const (
		startTime = 262704.0
		endTime   = 291795.0
	)
	bg := angelicSprite(ctx, layer, "sb/pixel.png", osb.OSBORIGIN_CENTRE, 320, 240)
	spriteScaleVecTo(ctx, bg, startTime, vec2{X: angelicWidth, Y: angelicHeight})
	spriteFade(ctx, bg, startTime, startTime+150, 0, 1)
	spriteFade(ctx, bg, endTime, endTime+1500, 1, 0)
	overlay := angelicSprite(ctx, layer, "sb/highlight.png", osb.OSBORIGIN_CENTRE, 320, 240)
	spriteScaleTo(ctx, overlay, startTime, 0.6)
	spriteColorTo(ctx, overlay, startTime, osb.Color4{R: 233.0 / 255.0, G: 233.0 / 255.0, B: 233.0 / 255.0, A: 1})
	spriteFade(ctx, overlay, startTime, startTime+1500, 0, 1)
	spriteFade(ctx, overlay, endTime, endTime+50, 1, 0)
	duration := endTime - startTime
	const smoothness = 5000.0
	type phylloPoint struct {
		time float64
		x    float64
		y    float64
	}
	for amount := 0; amount < 15; amount++ {
		maxOffset := int(math.Floor(duration / 6))
		start := startTime + float64(ri(0, maxOffset))
		end := endTime - float64(ri(0, maxOffset))
		count := ri(40, 70)
		angle := rnd(-5.0, 6.0)
		spacing := ri(5, 20)
		centerX := float64(ri(100, 600))
		centerY := float64(ri(50, 430))
		center := vec2{X: centerX, Y: centerY}
		points := make([][]phylloPoint, count)
		oppositeAngle := angle <= 0
		const angleStep = 0.000001
		for index := 0; index < count; index++ {
			radius := float64(spacing) * math.Sqrt(float64(index))
			for t := start; t < end; t += smoothness {
				theta := float64(index) * (deg(angle) + angleStep*(start-t))
				actual := theta
				if oppositeAngle {
					actual = -theta
				}
				points[index] = append(points[index], phylloPoint{
					time: t,
					x:    radius*math.Cos(actual) + center.X,
					y:    radius*math.Sin(actual) + center.Y,
				})
			}
		}
		for index := 0; index < count; index++ {
			featherIndex := ri(2, 4)
			sprite := angelicSprite(ctx, layer,
				fmt.Sprintf("sb/feather/feather%d.png", featherIndex),
				osb.OSBORIGIN_CENTRE, 0, 0)
			const timePerSprite = 10.0
			spriteFade(ctx, sprite, start+timePerSprite*float64(index)-200, start+timePerSprite*float64(index), 0, 1)
			spriteFade(ctx, sprite, end-timePerSprite*float64(index)-200, end-timePerSprite*float64(index), 1, 0)
			frames := points[index]
			for frame := 0; frame < len(frames)-1; frame++ {
				a := frames[frame]
				b := frames[frame+1]
				spriteMove(ctx, sprite, a.time, b.time, vec2{X: a.x, Y: a.y}, vec2{X: b.x, Y: b.y})
			}
			scaleMultiplier := rnd(0.1, 1)
			realScaling := rnd(0.03, 0.3)
			spriteScale(ctx, sprite,
				start+timePerSprite*float64(index),
				start+timePerSprite*float64(index)+200,
				0.03*scaleMultiplier,
				realScaling*scaleMultiplier)
			rotationAngle := rnd(0, 360)
			spriteRotate(ctx, sprite, start, end, deg(rotationAngle), deg(rotationAngle))
			black := rnd(0, 0.25)
			spriteColorTo(ctx, sprite, float64(index), osb.Color4{R: black, G: black, B: black, A: 1})
		}
	}
}
