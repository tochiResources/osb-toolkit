package shared

import (
	"context"
	"fmt"
	"math"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
)

// authorMain authors the main background, overlays, smoke, god rays and
// flares.
func authorMain(ctx context.Context, generator *osbClientRuntime.Generator) {
	seedAngelicRng(0)

	mainLayer := angelicLayer(ctx, generator, "main", osb.OSBLAYER_BACKGROUND)
	centered := angelicSprite(ctx, mainLayer, "centered.jpg", osb.OSBORIGIN_CENTRE, 320, 240)
	spriteFadeTo(ctx, centered, 0, 0)

	const (
		introStart      = 885.0
		introStart2     = 26340.0
		introEnd        = 59067.0
		outroStart      = 291795.0
		outroEnd        = 320885.0
		kiaiStart       = 204522.0
		kiaiEnd         = 233613.0
		kiaiEnd2        = 262704.0
		fadeTime        = 200.0
		smokeCount      = 100
		smokeSize       = 0.5
		godraysWidth    = 640.0
		godraysAngle    = 10.0
		vignetteOpacity = 0.5
	)

	background := func(start, end, opacity float64, fadeOut bool) {
		sprite := angelicSprite(ctx,
			angelicLayer(ctx, generator, "bg", osb.OSBLAYER_BACKGROUND),
			"sb/bg.jpg", osb.OSBORIGIN_CENTRE, 320, 240)
		scale := angelicHeight / 1080.0
		realFadeTime := 0.0
		if fadeOut {
			realFadeTime = fadeTime
		}
		spriteFadeTo(ctx, sprite, start, opacity)
		spriteFade(ctx, sprite, end, end+realFadeTime, opacity, 0)
		spriteScaleTo(ctx, sprite, start, scale)
	}

	girl := func(start, end, opacity, fadeIn float64, layerName string, fadeOut bool) {
		osbLayer := osb.OSBLAYER_BACKGROUND
		if layerName == "girl" {
			osbLayer = osb.OSBLAYER_FOREGROUND
		}
		sprite := angelicSprite(ctx,
			angelicLayer(ctx, generator, layerName, osbLayer),
			"sb/girl_faded.png", osb.OSBORIGIN_BOTTOM_CENTRE, 0, 0)
		scale := (angelicHeight / 901.0) * 0.88
		realFadeTime := 0.0
		if fadeOut {
			realFadeTime = fadeTime
		}
		spriteFade(ctx, sprite, start, start+fadeIn, 0, opacity)
		spriteFade(ctx, sprite, end, end+realFadeTime, opacity, 0)
		spriteScaleTo(ctx, sprite, start, scale)
		spriteMoveTo(ctx, sprite, start, vec2{X: 350, Y: 480})
	}

	lightFlareCenter := func(start, end, opacity, fadeIn, scaleValue, flickerIntensity float64, flicker, fadeOut bool) {
		sprite := angelicSprite(ctx,
			angelicLayer(ctx, generator, "flare center", osb.OSBLAYER_FOREGROUND),
			"sb/flare1.jpg", osb.OSBORIGIN_CENTRE, 0, 0)
		realFadeTime := 0.0
		if fadeOut {
			realFadeTime = fadeTime
		}
		spriteAdditive(ctx, sprite, start, end+realFadeTime)
		spriteRotate(ctx, sprite, start, end, 0, math.Pi*2)
		if flicker {
			flickerEnd := end - fadeTime
			if flickerEnd > 319295 {
				flickerEnd = 319295
			}
			for moment := start; moment < flickerEnd; moment += angelicIntBeat {
				spriteFade(ctx, sprite, moment, moment+angelicIntBeat, opacity, opacity/flickerIntensity)
			}
			spriteFade(ctx, sprite, end-fadeTime, end, opacity, 0)
		} else {
			spriteFade(ctx, sprite, start, start+fadeIn, 0, opacity)
			spriteFade(ctx, sprite, end, end+realFadeTime, opacity, 0)
		}
		spriteScaleTo(ctx, sprite, start, scaleValue)
		spriteMoveTo(ctx, sprite, start, vec2{X: 320, Y: 200})
	}

	lightFlareHighlight := func(start, end float64) {
		opacity := 0.8
		length := end - start
		loopCount := math.Max(1, math.Floor(length/angelicBeat))
		sprite := angelicSprite(ctx,
			angelicLayer(ctx, generator, "flare highlight", osb.OSBLAYER_OVERLAY),
			"sb/flare2.jpg", osb.OSBORIGIN_CENTRE, 0, 0)
		spriteAdditive(ctx, sprite, start, end)
		spriteStartLoop(ctx, sprite, start, loopCount)
		spriteFade(ctx, sprite, 0, angelicBeat, opacity, opacity*0.4)
		spriteEndGroup(ctx, sprite)
		spriteScaleTo(ctx, sprite, start, 1.5)
		spriteMoveTo(ctx, sprite, start, vec2{X: 320, Y: 450})
	}

	smoke := func(start, end float64, cloudCount int, divider, scale, opacity float64, layerName string) {
		duration := end - start
		osbLayer := osb.OSBLAYER_BACKGROUND
		if layerName == "smoke top" {
			osbLayer = osb.OSBLAYER_OVERLAY
		}
		target := angelicLayer(ctx, generator, layerName, osbLayer)
		for index := 0; index < cloudCount; index++ {
			randomFade := rnd(0.05, 0.2) * opacity
			randomizeScale := rnd(0.8, 1.5)
			randomStartTime := float64(ri(int(start), int(start)+int(math.Floor(duration/2))))
			randomEndTime := float64(ri(
				int(randomStartTime)+10000,
				int(randomStartTime)+10000+int(math.Floor(duration/divider)),
			))
			sprite := angelicSprite(ctx, target,
				fmt.Sprintf("sb/smoke/s%d.png", ri(0, 8)),
				osb.OSBORIGIN_CENTRE, 0, 0)
			spriteAdditive(ctx, sprite, randomStartTime, randomEndTime)
			spriteColorTo(ctx, sprite, randomStartTime, colorSmoke)
			spriteScaleTo(ctx, sprite, randomStartTime, scale*randomizeScale)
			spriteFade(ctx, sprite, randomStartTime, randomStartTime+2000, 0, randomFade)
			if randomEndTime < end {
				spriteFade(ctx, sprite, randomEndTime-2000, randomEndTime, randomFade, 0)
			} else {
				spriteFade(ctx, sprite, end, end+1000, randomFade, 0)
			}
			y := float64(ri(300, 500))
			startX := float64(ri(-107, 747))
			endX := float64(ri(-107, 747))
			spriteMove(ctx, sprite, randomStartTime, randomEndTime,
				vec2{X: startX, Y: y}, vec2{X: endX, Y: y})
		}
	}

	vignette := func(start, end, fadeInTime, fadeOutTime float64) {
		sprite := angelicSprite(ctx,
			angelicLayer(ctx, generator, "vignette", osb.OSBLAYER_OVERLAY),
			"sb/vignette.png", osb.OSBORIGIN_CENTRE, 320, 240)
		spriteFade(ctx, sprite, start, start+fadeInTime, 0, vignetteOpacity)
		spriteFade(ctx, sprite, end-fadeOutTime, end, vignetteOpacity, 0)
		spriteScaleVecTo(ctx, sprite, start, vec2{X: angelicWidth / 1920.0, Y: angelicHeight / 1080.0})
	}

	godRays := func(start, end float64, layerName string) {
		lightCount := 4
		length := end - start
		duration := float64(ri(8000, 16000))
		for index := 0; index < lightCount; index++ {
			posX := math.Trunc(godraysWidth / float64(lightCount))
			posXOffset := math.Abs(854-godraysWidth) / 2
			rotationStart := deg(90 + float64(ri(-int(godraysAngle), int(godraysAngle))))
			rotationEnd := deg(90 + float64(ri(-int(godraysAngle*2), int(godraysAngle))))
			sprite := angelicSprite(ctx,
				angelicLayer(ctx, generator, layerName, osb.OSBLAYER_FOREGROUND),
				"sb/godray.png", osb.OSBORIGIN_CENTRE_LEFT,
				posXOffset+posX*float64(index), -50)
			spriteScaleVecTo(ctx, sprite, start, vec2{X: 0.5 * 1.5, Y: 1 * 1.5})
			spriteAdditive(ctx, sprite, start, end)
			spriteFade(ctx, sprite, start, start+fadeTime, 0, 0.35)
			spriteFade(ctx, sprite, end-fadeTime, end, 0.35, 0)
			spriteColorTo(ctx, sprite, start, colorWhite)
			spriteStartLoop(ctx, sprite, start, math.Trunc(length/duration))
			spriteRotateEase(ctx, sprite, osb.OSBEASING_IN_OUT_SINE, 0, duration/2, rotationStart, rotationEnd)
			spriteRotateEase(ctx, sprite, osb.OSBEASING_IN_OUT_SINE, duration/2, duration, rotationEnd, rotationStart)
			spriteEndGroup(ctx, sprite)
		}
	}

	background(introStart, introEnd, 0.1, false)
	background(kiaiStart, kiaiEnd2, 1, true)
	background(outroStart, outroEnd, 0.1, true)
	girl(introStart, introEnd, 0.3, 3000, "girl intro", false)
	girl(kiaiStart, kiaiEnd2, 1, 0, "girl", true)
	girl(outroStart, outroEnd, 0.3, 0, "girl", true)
	lightFlareCenter(introStart, introEnd, 0.8, 3000, 0.5, 1.5, false, false)
	lightFlareCenter(kiaiStart, kiaiEnd2, 0.3, 0, 1, 1.5, false, true)
	lightFlareCenter(outroStart, outroEnd, 0.8, 0, 0.5, 1.5, true, true)
	lightFlareHighlight(kiaiStart, kiaiEnd)
	smoke(introStart2, introEnd, smokeCount, 4, smokeSize, 0.6, "smoke top")
	smoke(kiaiStart, kiaiEnd2, smokeCount, 4, smokeSize*2, 1, "smoke bottom")
	smoke(kiaiStart, kiaiEnd2, smokeCount, 4, smokeSize, 1, "smoke top")
	godRays(kiaiStart, kiaiEnd2, "godrays")
	vignette(kiaiStart, kiaiEnd2, angelicIntBeat*3, fadeTime)
	vignette(outroStart, outroEnd, angelicIntBeat*2, fadeTime)
}
