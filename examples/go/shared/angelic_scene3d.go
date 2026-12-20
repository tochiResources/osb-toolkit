package shared

import (
	"context"
	"fmt"
	"math"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
)

// 3D scene effects (abstract feathers, particle field and credits lyrics),
// authored as osbTK world/scene inputs and baked through the SDK helper.

func combineStoryboards(parts []osb.Storyboard) osb.Storyboard {
	order := []osb.OsbLayer{
		osb.OSBLAYER_BACKGROUND,
		osb.OSBLAYER_FAIL,
		osb.OSBLAYER_PASS,
		osb.OSBLAYER_FOREGROUND,
		osb.OSBLAYER_OVERLAY,
	}
	layers := make([]osb.StoryboardLayer, len(order))
	indexByLayer := make(map[osb.OsbLayer]int, len(order))
	for index, osbLayer := range order {
		layers[index] = osb.StoryboardLayer{
			Identifier:   string(osbLayer),
			Index:        int32(index),
			OsbLayer:     osbLayer,
			ReverseDepth: false,
			Samples:      make([]osb.StoryboardSample, 0),
			Sprites:      make([]osb.StoryboardSprite, 0),
		}
		indexByLayer[osbLayer] = index
	}
	for _, part := range parts {
		for _, layer := range part.Layers {
			targetIndex, ok := indexByLayer[layer.OsbLayer]
			if !ok {
				panic(fmt.Sprintf("unknown storyboard layer %q", layer.OsbLayer))
			}
			target := &layers[targetIndex]
			target.Sprites = append(target.Sprites, layer.Sprites...)
			target.Samples = append(target.Samples, layer.Samples...)
		}
	}
	return osb.Storyboard{Layers: layers}
}

type spriteNodeOptions struct {
	Additive       *bool
	RotationMode   *string
	Origin         *int32
	Position       *channel3
	SpriteScale    *channel[[]float64]
	SpriteRotation *channel[float64]
	Color          *channel[[]float64]
	Opacity        *channel[float64]
	Children       []osb.Node3d
}

func makeSpriteNode(path string, layer osb.OsbLayer, opts spriteNodeOptions) osb.Node3d {
	node := osb.Node3d{}
	node.SetSprite(path)
	origin := int32(4)
	if opts.Origin != nil {
		origin = *opts.Origin
	}
	node.SetOrigin(origin)
	node.SetLayer(layer)
	additive := false
	if opts.Additive != nil {
		additive = *opts.Additive
	}
	node.SetAdditive(additive)
	rotationMode := "unitx"
	if opts.RotationMode != nil {
		rotationMode = *opts.RotationMode
	}
	node.SetRotationMode(osb.LegacyAxis(rotationMode))
	node.SetUseDistanceFade(true)
	if opts.Position != nil {
		node.SetPosition(positionKeys(opts.Position))
	}
	if opts.SpriteScale != nil {
		node.SetSpriteScale(vector2Keys(opts.SpriteScale))
	}
	if opts.SpriteRotation != nil {
		node.SetSpriteRotation(scalarKeys(opts.SpriteRotation))
	}
	if opts.Color != nil {
		node.SetColor(colorKeys(opts.Color))
	}
	if opts.Opacity != nil {
		node.SetOpacity(scalarKeys(opts.Opacity))
	}
	if opts.Children != nil {
		node.SetChildren(opts.Children)
	}
	return node
}

func bakeWorld(world map[string]any) osb.Storyboard {
	storyboard, err := osb.Helpers.BakeWorld(world, map[string]any{})
	if err != nil {
		panic(err)
	}
	return storyboard
}

func cameraWorld(nodes []osb.Node3d, options osb.BakeOptions, camera osb.Camera3d) map[string]any {
	return map[string]any{
		"nodes":   nodes,
		"camera":  camera,
		"options": options,
	}
}

func sceneOptions(startTime, endTime, timeStep, tolerance2d, tolerance1d float64) osb.BakeOptions {
	options := osb.NewBakeOptions()
	options.SetStartTime(startTime)
	options.SetEndTime(endTime)
	options.SetTimeStep(timeStep)
	options.SetAdaptiveSampling(false)
	options.SetTolerance2d(tolerance2d)
	options.SetTolerance1d(tolerance1d)
	options.SetDecimals(4)
	options.SetMultithreaded(true)
	options.SetDepthSort(false)
	return *options
}

func setRotation(c *channel[[]float64], time, commandDuration, pitch, yaw, roll float64) {
	// The source effect's pitch/yaw/roll order maps to [roll, yaw, pitch] in
	// the scene node's [x, y, z] Euler channels.
	setHelperVector(c, time, commandDuration, []float64{roll, yaw, pitch}, 0, false)
}

// authorAbstract3D authors the 3D abstract feather tunnel.
func authorAbstract3D(ctx context.Context, generator *osbClientRuntime.Generator) osb.Storyboard {
	seedAngelicRng(1)
	backgroundLayer := angelicLayer(ctx, generator, "abstract feathers", osb.OSBLAYER_BACKGROUND)
	bg := angelicSprite(ctx, backgroundLayer, "sb/pixel.png", osb.OSBORIGIN_CENTRE, 320, 240)
	spriteScaleVecTo(ctx, bg, 59067, vec2{X: angelicWidth, Y: angelicHeight})
	spriteColorTo(ctx, bg, 59067, colorBeige)
	spriteFade(ctx, bg, 117249, 117249+1500, 1, 0)
	depthOverlay := angelicSprite(ctx, backgroundLayer, "sb/highlight.png", osb.OSBORIGIN_CENTRE, 320, 240)
	spriteScaleTo(ctx, depthOverlay, 59067, 0.6)
	spriteColorTo(ctx, depthOverlay, 59067, colorWhite)
	spriteFade(ctx, depthOverlay, 59067, 59067+1500, 0, 1)
	spriteFade(ctx, depthOverlay, 117249, 117249+50, 1, 0)

	const (
		startTime     = 59067.0
		endTime       = 117249.0
		fadeTime      = 100.0
		baseLength    = 50
		depth         = 5000.0
		feathersCount = 30
		objectCount   = 30
	)
	duration := endTime - startTime
	parentPosition := newChannel3()
	parentRotation := newVectorChannel([]float64{0, 0, 0})
	parentPosition.Z.add(startTime, -depth)
	parentPosition.Z.add(endTime, depth)
	setRotation(parentRotation, startTime, 0, 0, deg(-5), deg(-5))
	setRotation(parentRotation, endTime, 0, 0, deg(5), deg(5))
	setRotation(parentRotation, 73613, 150, 0, deg(5), deg(10))
	setRotation(parentRotation, 88158, math.Trunc(angelicBeat*16), 0, 0, deg(10))
	setRotation(parentRotation, 103158, 150, 0, deg(5), 0)
	setHelperScalar(parentPosition.Z, 103158, 150, -1000, 0, false)
	setRotation(parentRotation, 117022, 0, 0, 0, 0)
	parentPosition.Z.add(117022, -1000)

	children := make([]osb.Node3d, 0)
	for object := 0; object < objectCount; object++ {
		delay := float64(ri(0, int(math.Floor(duration/2))))
		rand1X := float64(ri(-100, 0))
		rand1Y := float64(ri(-200, 200))
		rand1 := vec2{X: rand1X, Y: rand1Y}
		rand2X := float64(ri(0, 200))
		rand2Y := float64(ri(-200, 200))
		rand2 := vec2{X: rand2X, Y: rand2Y}
		rand3X := float64(ri(-200, -100))
		rand3Y := float64(ri(-200, 200))
		rand3 := vec2{X: rand3X, Y: rand3Y}
		_ = ri(1, 3)
		length := float64(ri(baseLength-200, baseLength+200))
		startPosX := float64(ri(-300, 300))
		startPosY := float64(ri(-300, 300))
		startPosition := vec2{X: startPosX, Y: startPosY}
		startPositionZ := float64(ri(int(-depth), int(depth)))
		finalFeatherCount := feathersCount + ri(-(feathersCount/2), feathersCount/2)
		for index := 0; index < finalFeatherCount; index++ {
			path := fmt.Sprintf("sb/feather/feather%d.png", ri(2, 4))
			sTime := delay + startTime + fadeTime*float64(index)
			colorNum := ri(0, 2)
			position := newChannel3()
			scale := newVectorChannel([]float64{0.6, 0.6})
			color := newVectorChannel([]float64{1, 1, 1, 1})
			opacity := newScalarChannel(0)
			rotation := newScalarChannel(0)
			colorValue := colorBlack
			if colorNum > 0 {
				colorValue = colorFeather1
			}
			color.add(0, rgba(colorValue))
			opacity.add(sTime, 0)
			opacity.add(sTime+fadeTime, 1)
			position.Z.add(sTime, startPositionZ+float64(index)*length)
			delta := float64(index) / float64(feathersCount-1)
			var offsetX, offsetY float64
			if delta < 0.5 {
				offsetX = lerp(rand1.X, rand2.X, delta*2)
				offsetY = lerp(rand1.Y, rand2.Y, delta*2)
			} else {
				offsetX = lerp(rand2.X, rand3.X, delta*2-1)
				offsetY = lerp(rand2.Y, rand3.Y, delta*2-1)
			}
			position.X.add(sTime, startPosition.X+offsetX)
			position.Y.add(sTime, startPosition.Y+offsetY)
			rotation.add(startTime, float64(ri(-1, 1)))
			rotation.add(endTime, float64(ri(-1, 1)))
			var startScale float64
			if index%2 == 0 {
				startScale = -rndf(0.05, 0.5)
			} else {
				startScale = rndf(0.05, 0.5)
			}
			scale.add(startTime, []float64{startScale, startScale})
			var endScale float64
			if index%2 == 0 {
				endScale = -rndf(0.05, 0.5)
			} else {
				endScale = rndf(0.05, 0.5)
			}
			scale.add(endTime, []float64{endScale, endScale})
			helperScaleX := rndf(0.5, 2)
			helperScaleY := rndf(0.5, 2)
			setHelperVector(scale, 73158, 0, []float64{helperScaleX, helperScaleY}, float64(50+20*index), false)
			setHelperVector(color, 73158, 0,
				[]float64{colorRoyalBlue.R, colorRoyalBlue.G, colorRoyalBlue.B, 1},
				float64(50+20*index), false)
			threshold := ri(0, finalFeatherCount)
			if index >= threshold {
				for moment := startTime; moment < endTime; moment += angelicIntBeat {
					if moment >= 88158 {
						continue
					}
					if moment >= 73045 && moment < 73499 {
						continue
					}
					last := scale.valueAt(moment - 10)
					setHelperVector(scale, moment, 0,
						[]float64{last[0] + 0.03, last[1] + 0.03},
						math.Trunc(angelicBeat/8), false)
				}
			}
			children = append(children, makeSpriteNode(path, osb.OSBLAYER_BACKGROUND, spriteNodeOptions{
				Position:       position,
				SpriteScale:    scale,
				SpriteRotation: rotation,
				Color:          color,
				Opacity:        opacity,
			}))
		}
	}
	group := osb.Node3d{}
	group.SetKind(osb.NODE3DKIND_GROUP)
	group.SetLayer(osb.OSBLAYER_BACKGROUND)
	group.SetChildrenInheritLayer(true)
	group.SetPosition(positionKeys(parentPosition))
	group.SetRotation(vector3Keys(parentRotation))
	group.SetChildren(children)
	camera := osb.Camera3d{
		Position: []osb.Keyframe3{
			{Time: startTime, Value: []float64{0, 0, 4000}},
			{Time: endTime, Value: []float64{0, 0, 4000}},
		},
		NearClip:   []osb.Keyframe1{{Time: startTime, Value: 1000}},
		NearFade:   []osb.Keyframe1{{Time: startTime, Value: 3000}},
		FarFade:    []osb.Keyframe1{{Time: startTime, Value: 700000}},
		FarClip:    []osb.Keyframe1{{Time: startTime, Value: 800000}},
		Resolution: []float64{1366, 768},
	}
	return bakeWorld(cameraWorld([]osb.Node3d{group}, sceneOptions(startTime, endTime, 500, 5, 0.001), camera))
}
