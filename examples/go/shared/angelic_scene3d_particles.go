package shared

import (
	"context"
	"math"
	"strings"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
)

// authorParticles3D authors the 3D particle field and the floating credits
// lyrics.
func authorParticles3D(ctx context.Context, generator *osbClientRuntime.Generator) []osb.Storyboard {
	seedAngelicRng(5)
	const (
		startTime = 117249.0
		endTime   = 204522.0
		depth     = 50000.0
		count     = 700
	)
	layer := angelicLayer(ctx, generator, "particles 3d", osb.OSBLAYER_BACKGROUND)
	bg := angelicSprite(ctx, layer, "sb/pixel.png", osb.OSBORIGIN_CENTRE, 320, 240)
	spriteScaleVecTo(ctx, bg, startTime, vec2{X: angelicWidth, Y: angelicHeight})
	spriteColorTo(ctx, bg, startTime, colorBlack)
	spriteFade(ctx, bg, startTime, startTime+150, 0, 1)
	spriteFade(ctx, bg, startTime+150, endTime, 1, 1)
	overlay := angelicSprite(ctx, layer, "sb/highlight.png", osb.OSBORIGIN_CENTRE, 320, 240)
	spriteScaleTo(ctx, overlay, startTime, 1.2)
	spriteColorTo(ctx, overlay, startTime, osb.Color4{R: 0.06653965, G: 0.07356328, B: 0.07689026, A: 1})
	spriteFade(ctx, overlay, startTime, startTime+1500, 0, 0.6)
	spriteFade(ctx, overlay, endTime, endTime+500, 0.6, 0)

	parentZ := newScalarChannel(0)
	parentY := newScalarChannel(0)
	parentRotation := newVectorChannel([]float64{0, 0, 0})
	parentZ.add(startTime, -depth)
	parentZ.add(startTime+10000, -depth+50000)
	parentZ.add(146340-500, -depth+50000)
	parentZ.add(146340, -depth+10000)
	parentZ.add(175431, -depth+20000)
	parentZ.add(175431+(179067-175431), -(depth * 2))
	parentZ.add(endTime, depth*10)
	parentY.add(startTime, 500)
	parentY.add(endTime, -500)
	parentRotation.add(startTime, []float64{0, 0, deg(70)})
	parentRotation.add(202704, []float64{0, 0, 0})
	parentRotation.add(endTime, []float64{0, 0, deg(-170)})
	particleChildren := make([]osb.Node3d, 0)
	lyricChildren := make([]osb.Node3d, 0)

	particles := func(start, initialDepthMin, initialDepthMax, particlesFadeIn float64, particleCount int) {
		for index := 0; index < particleCount; index++ {
			scaleValue := rnd(0.1, 0.6)
			scale := newVectorChannel([]float64{scaleValue, scaleValue})
			scale.add(189976, []float64{scaleValue, scaleValue})
			endFactor := ri(2, 5)
			scale.add(endTime, []float64{scaleValue * float64(endFactor), scaleValue * float64(endFactor)})
			opacity := newScalarChannel(0)
			opacity.add(start, 0)
			fadeDelay := ri(int(math.Floor(particlesFadeIn/2)), int(particlesFadeIn*4))
			fadeValue := rnd(0.7, 1)
			opacity.add(start+particlesFadeIn+float64(fadeDelay), fadeValue)
			position := newChannel3()
			position.X.add(start, float64(ri(-3000, 3000)))
			position.Y.add(start, float64(ri(-3000, 3000)))
			position.Z.add(start, float64(ri(int(initialDepthMin), int(initialDepthMax))))
			additive := true
			rotationMode := "fixed"
			particleChildren = append(particleChildren, makeSpriteNode("sb/p2.png", osb.OSBLAYER_BACKGROUND, spriteNodeOptions{
				Additive:     &additive,
				RotationMode: &rotationMode,
				Position:     position,
				SpriteScale:  scale,
				Opacity:      opacity,
			}))
		}
	}
	particles(startTime, -depth, depth, 1000, count)
	particles(174976, depth, depth*2, 200, count)
	particles(175431, -(depth * 2), depth, 2000, count/2)
	particles(184522, -(depth * 3), -(depth * 2), 2000, count/2)
	particles(189976, -(depth * 4), -(depth * 3), 2000, count/2)
	particles(186340, -(depth * 5), -(depth * 4), 2000, count/2)
	particles(188158, -(depth * 6), -(depth * 5), 1000, count/3)
	particles(189976, -(depth * 7), -(depth * 6), 500, count/3)
	particles(191795, -(depth * 8), -(depth * 7), 200, count/4)
	particles(193613, -(depth * 9), -(depth * 8), 100, count/4)
	particles(195431, -(depth * 10), -(depth * 9), 50, count/4)

	// Lyrics
	sectionStart := 117249.0
	sectionEnd := 204522.0
	lyricsBeat := angelicIntBeat
	metrics := glyphMetrics()
	sentences := []struct {
		text     string
		position vec2
	}{
		{"beatmap : lince cosmico", vec2{X: 0, Y: 0}},
		{"storyboard : tochiii", vec2{X: 0, Y: 100}},
		{"hitsounds : ttmnzk", vec2{X: 0, Y: 200}},
	}
	for _, sentence := range sentences {
		controllerOpacity := newScalarChannel(0)
		controllerOpacity.add(sectionStart, 0)
		controllerOpacity.add(sectionStart+100, 1)
		controllerOpacity.add(sectionEnd-100, 1)
		controllerOpacity.add(sectionEnd, 0)
		controllerPosition := newChannel3()
		controllerPosition.X.add(sectionStart, -550)
		controllerPosition.Y.add(sectionStart, -250)
		controllerPosition.Z.add(sectionStart, -1000)
		const fontScale = 0.5
		letterSpacing := 4 * fontScale
		lineWidth := 0.0
		for _, letter := range sentence.text {
			metric, ok := metrics[string(letter)]
			if !ok {
				continue
			}
			lineWidth += metric.Advance*fontScale + letterSpacing
		}
		letterX := sentence.position.X - lineWidth*0.5
		glyphs := make([]osb.Node3d, 0)
		letterIndex := 0
		for _, letter := range sentence.text {
			metric, ok := metrics[string(letter)]
			if !ok {
				letterX += 20*fontScale + letterSpacing
				continue
			}
			initialX := letterX - (metric.Advance*fontScale)/2
			initialY := sentence.position.Y + metric.OffsetY*fontScale - 87*fontScale*0.5
			position := newChannel3()
			scale := newVectorChannel([]float64{0.5, 0.5})
			rotation := newScalarChannel(0)
			opacity := newScalarChannel(0)
			color := newVectorChannel([]float64{1, 1, 1, 1})
			position.X.add(sectionStart+60, initialX)
			position.Y.add(sectionStart+60, initialY)
			scale.add(sectionStart+60, []float64{fontScale, fontScale})
			opacity.add(sectionStart+60-100, 0)
			opacity.add(sectionStart+100+200+60, 1)
			colonIndex := strings.Index(sentence.text, ":") - 1
			colorValue := colorLyricsMax
			if letterIndex > colonIndex {
				colorValue = colorLyricsMin
			}
			color.add(sectionStart, rgba(colorValue))
			position.X.add(131795, initialX)
			xPulse := ri(-500, 500)
			position.X.add(160886, initialX+float64(xPulse))
			position.Y.add(131795, initialY)
			yPulse := ri(-500, 1000)
			position.Y.add(160886, initialY+float64(yPulse))
			position.Z.add(sectionStart, -1000)
			position.Z.add(131795, 0)
			zPulse := ri(30000, 45000)
			position.Z.add(160886, float64(zPulse))
			position.Z.add(160886+1000, position.Z.valueAt(160886))
			rotation.add(131795, 0)
			rotationPulse := ri(-720, 720)
			rotation.add(160886, float64(rotationPulse))
			pulseDelay := 13.0
			pulseDuration := 130.0
			pulseScale := []float64{fontScale * 10, fontScale * 10}
			pulse := func(time float64) {
				setHelperVector(scale, time, 0, pulseScale, pulseDuration, false)
				setHelperVector(color, time, 0, []float64{1, 1, 1, 1}, pulseDuration, false)
			}
			for _, base := range []float64{160886, 162022, 162476, 162704, 164522, 166340, 167476} {
				pulse(base + pulseDelay)
			}
			for time := 168158.0; time < 174295; time += lyricsBeat {
				pulse(time + pulseDelay)
			}
			additive := true
			origin := int32(4)
			glyphs = append(glyphs, makeSpriteNode(metric.Path, osb.OSBLAYER_BACKGROUND, spriteNodeOptions{
				Additive:       &additive,
				Origin:         &origin,
				Position:       position,
				SpriteScale:    scale,
				SpriteRotation: rotation,
				Color:          color,
				Opacity:        opacity,
			}))
			letterIndex++
			letterX += metric.Advance*fontScale + letterSpacing
		}
		lyricGroup := osb.Node3d{}
		lyricGroup.SetKind(osb.NODE3DKIND_GROUP)
		lyricGroup.SetLayer(osb.OSBLAYER_BACKGROUND)
		lyricGroup.SetChildrenInheritLayer(true)
		lyricGroup.SetOpacity(scalarKeys(controllerOpacity))
		lyricGroup.SetPosition(positionKeys(controllerPosition))
		lyricGroup.SetRotation([]osb.Keyframe3{{Time: sectionStart, Value: []float64{0, 0, deg(-65)}}})
		lyricGroup.SetChildren(glyphs)
		lyricChildren = append(lyricChildren, lyricGroup)
	}

	parentPosition := positionKeys(&channel3{
		X: newScalarChannel(0),
		Y: parentY,
		Z: parentZ,
	})
	parentRotationKeys := vector3Keys(parentRotation)
	camera := osb.Camera3d{
		Position: []osb.Keyframe3{
			{Time: startTime, Value: []float64{0, 0, 4000}},
			{Time: endTime, Value: []float64{0, 0, 4000}},
		},
		NearClip:   []osb.Keyframe1{{Time: startTime, Value: 500}},
		NearFade:   []osb.Keyframe1{{Time: startTime, Value: 1000}},
		FarFade:    []osb.Keyframe1{{Time: startTime, Value: 249500}},
		FarClip:    []osb.Keyframe1{{Time: startTime, Value: 250000}},
		Resolution: []float64{1366, 768},
	}
	particleGroup := osb.Node3d{}
	particleGroup.SetKind(osb.NODE3DKIND_GROUP)
	particleGroup.SetLayer(osb.OSBLAYER_BACKGROUND)
	particleGroup.SetChildrenInheritLayer(true)
	particleGroup.SetPosition(parentPosition)
	particleGroup.SetRotation(parentRotationKeys)
	particleGroup.SetChildren(particleChildren)
	particleStoryboard := bakeWorld(cameraWorld([]osb.Node3d{particleGroup}, sceneOptions(startTime, endTime, 2000, 5, 0.001), camera))
	lyricGroup := osb.Node3d{}
	lyricGroup.SetKind(osb.NODE3DKIND_GROUP)
	lyricGroup.SetLayer(osb.OSBLAYER_BACKGROUND)
	lyricGroup.SetChildrenInheritLayer(true)
	lyricGroup.SetPosition(parentPosition)
	lyricGroup.SetRotation(parentRotationKeys)
	lyricGroup.SetChildren(lyricChildren)
	lyricStoryboard := bakeWorld(cameraWorld([]osb.Node3d{lyricGroup}, sceneOptions(startTime, endTime, 500, 0.5, 0.001), camera))
	return []osb.Storyboard{particleStoryboard, lyricStoryboard}
}
