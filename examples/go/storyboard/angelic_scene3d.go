// 3D abstract feather tunnel for the Angelic Layer pipeline.
//
// Recreates Storybrew's Abstract3D effect: a rotating depth-sorted tunnel of
// feather sprites whose scales and colors pulse on the beat. The sprite tree is
// authored on the SDK's 3D layer and node APIs, then baked through a world with
// a 3D camera.

package storyboard

import (
	"context"
	"fmt"
	"math"
	"sort"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

// AddAbstract3D authors the 3D abstract feather tunnel and returns its baked
// storyboard.
func AddAbstract3D(
	ctx context.Context,
	generator *osbClientRuntime.Generator,
	client *clientkit.Client,
	baseWorld *osbClientRuntime.World,
) (osb.Storyboard, error) {
	// ## Backdrop

	if _, _, err := generator.Seed(ctx, options.RandomSeedOptions{Seed: 1}); err != nil {
		return osb.Storyboard{}, err
	}

	backgroundLayerName := "abstract feathers"
	background := osb.OSBLAYER_BACKGROUND

	backgroundLayer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
		Name:     &backgroundLayerName,
		OsbLayer: &background,
	})

	if err != nil {
		return osb.Storyboard{}, err
	}

	centre := osb.OSBORIGIN_CENTRE

	// Presets: drifting feathers, and small dots rising from the bottom of the screen.
	featherA := osb.Color4{R: 0.21321559, G: 0.2646741, B: 0.28693986, A: 1}

	bg, _, err := backgroundLayer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
		TexturePath: "sb/pixel.png",
		Origin:      &centre,
	})

	if err != nil {
		return osb.Storyboard{}, err
	}

	if _, err := bg.Move(
		ctx,
		options.NewNode2dVectorCommandOptions(59067, osb.Vector2{X: 320, Y: 240}),
	); err != nil {
		return osb.Storyboard{}, err
	}

	bgScale := osb.Vector2{
		X: client.StoryboardField.WidthWidescreen(),
		Y: client.StoryboardField.Height(),
	}

	if _, err := bg.ScaleVec(
		ctx,
		options.NewNode2dVectorCommandOptions(59067, bgScale),
	); err != nil {
		return osb.Storyboard{}, err
	}

	beige := osb.Color4{R: 0.9137547, G: 0.9137547, B: 0.9137547, A: 1}

	if _, err := bg.Color(ctx, options.Object2dColorOptions{
		StartTime: 59067,
		EndTime:   helpers.Ptr(59067.0),
		Color:     &beige,
	}); err != nil {
		return osb.Storyboard{}, err
	}

	if _, err := bg.Fade(ctx, options.Object2dFadeOptions{
		StartTime: 117249,
		EndTime:   helpers.Ptr(117249.0 + 1500),
		Start:     helpers.Ptr(1.0),
		End:       helpers.Ptr(0.0),
	}); err != nil {
		return osb.Storyboard{}, err
	}

	depthOverlay, _, err := backgroundLayer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
		TexturePath: "sb/highlight.png",
		Origin:      &centre,
	})

	if err != nil {
		return osb.Storyboard{}, err
	}

	if _, err := depthOverlay.Move(
		ctx,
		options.NewNode2dVectorCommandOptions(59067, osb.Vector2{X: 320, Y: 240}),
	); err != nil {
		return osb.Storyboard{}, err
	}

	if _, err := depthOverlay.Scale(
		ctx,
		options.NewNode2dScalarCommandOptions(59067, 0.6),
	); err != nil {
		return osb.Storyboard{}, err
	}

	white := osb.Color4White

	if _, err := depthOverlay.Color(ctx, options.Object2dColorOptions{
		StartTime: 59067,
		EndTime:   helpers.Ptr(59067.0),
		Color:     &white,
	}); err != nil {
		return osb.Storyboard{}, err
	}

	if _, err := depthOverlay.Fade(ctx, options.Object2dFadeOptions{
		StartTime: 59067,
		EndTime:   helpers.Ptr(59067.0 + 1500),
		Start:     helpers.Ptr(0.0),
		End:       helpers.Ptr(1.0),
	}); err != nil {
		return osb.Storyboard{}, err
	}

	if _, err := depthOverlay.Fade(ctx, options.Object2dFadeOptions{
		StartTime: 117249,
		EndTime:   helpers.Ptr(117249.0 + 50),
		Start:     helpers.Ptr(1.0),
		End:       helpers.Ptr(0.0),
	}); err != nil {
		return osb.Storyboard{}, err
	}

	if _, _, err := generator.Seed(ctx, options.RandomSeedOptions{Seed: 1}); err != nil {
		return osb.Storyboard{}, err
	}

	// ## World transforms

	beatDuration, _, err := generator.BeatDurationAt(ctx, options.NewTimeOptions(59067))
	if err != nil {
		return osb.Storyboard{}, err
	}

	intBeat := math.Trunc(beatDuration)
	startTime := 59067.0
	endTime := 117249.0
	fadeTime := 100.0
	baseLength := 50
	depth := 5000.0
	feathersCount := 30
	duration := endTime - startTime

	parentZAtPulse, _, err := client.Math.Lerp(
		ctx,
		options.NewMathLerpOptions(-depth, depth, (103158-startTime)/duration),
	)

	if err != nil {
		return osb.Storyboard{}, err
	}

	parentPosition := []osb.Keyframe3{
		{Time: startTime, Value: []float64{0, 0, -depth}},
		{Time: endTime, Value: []float64{0, 0, depth}},
		{Time: 103158, Value: []float64{0, 0, parentZAtPulse}},
		{Time: 103316, Value: []float64{0, 0, -1000}},
		{Time: 117022, Value: []float64{0, 0, -1000}},
	}

	toRadians := client.Math.DEGREES_TO_RADIANS()

	parentRotation := []osb.Keyframe3{
		{Time: startTime, Value: []float64{-5 * toRadians, -5 * toRadians, 0}},
		{Time: 73613, Value: []float64{-5 * toRadians, -5 * toRadians, 0}},
		{Time: 73771, Value: []float64{10 * toRadians, 5 * toRadians, 0}},
		{Time: 88158, Value: []float64{10 * toRadians, 0, 0}},
		{Time: 95438, Value: []float64{10 * toRadians, 0, 0}},
		{Time: 103158, Value: []float64{0, 5 * toRadians, 0}},
		{Time: 103316, Value: []float64{0, 5 * toRadians, 0}},
		{Time: 117022, Value: []float64{0, 0, 0}},
		{Time: 117040, Value: []float64{0, 0, 0}},
		{Time: endTime, Value: []float64{-5 * toRadians, -5 * toRadians, 0}},
		{Time: endTime + 18, Value: []float64{5 * toRadians, 5 * toRadians, 0}},
	}

	parentName := "parent"
	nodeLayer := osb.OSBLAYER_BACKGROUND

	parent, _, err := generator.CreateNode3d(ctx, options.Node3dCreateOptions{
		Name:  &parentName,
		Layer: &nodeLayer,
	})

	if err != nil {
		return osb.Storyboard{}, err
	}

	for index := 0; index < len(parentPosition)-1; index++ {
		a := parentPosition[index]
		b := parentPosition[index+1]
		start := osb.Vector3{X: a.Value[0], Y: a.Value[1], Z: a.Value[2]}
		end := osb.Vector3{X: b.Value[0], Y: b.Value[1], Z: b.Value[2]}

		if _, err := parent.Move(ctx, options.Node3dVectorCommandOptions{
			StartTime: a.Time,
			Start:     start,
			EndTime:   &b.Time,
			End:       &end,
		}); err != nil {
			return osb.Storyboard{}, err
		}
	}

	for index := 0; index < len(parentRotation)-1; index++ {
		a := parentRotation[index]
		b := parentRotation[index+1]

		if _, err := parent.RotateX(ctx, options.Node3dScalarCommandOptions{
			StartTime: a.Time,
			Start:     a.Value[0],
			EndTime:   &b.Time,
			End:       &b.Value[0],
		}); err != nil {
			return osb.Storyboard{}, err
		}

		if _, err := parent.RotateY(ctx, options.Node3dScalarCommandOptions{
			StartTime: a.Time,
			Start:     a.Value[1],
			EndTime:   &b.Time,
			End:       &b.Value[1],
		}); err != nil {
			return osb.Storyboard{}, err
		}

		if _, err := parent.RotateZ(ctx, options.Node3dScalarCommandOptions{
			StartTime: a.Time,
			Start:     a.Value[2],
			EndTime:   &b.Time,
			End:       &b.Value[2],
		}); err != nil {
			return osb.Storyboard{}, err
		}
	}

	// ## Feather tunnel objects

	objects, _, err := generator.GetLayer3d(ctx, options.LayerHandleOptions{
		Name:     &backgroundLayerName,
		OsbLayer: &background,
	})

	if err != nil {
		return osb.Storyboard{}, err
	}

	origin4 := int32(4)
	models := make([]osb.Node3d, 0)

	for object := 0; object < 30; object++ {
		delayResult, _, err := generator.RandomInt(
			ctx,
			options.NewRandomIntOptions(0, int64(math.Floor(duration/2))),
		)

		if err != nil {
			return osb.Storyboard{}, err
		}

		delay := float64(delayResult.Value)
		rand1XResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(-100, 0))
		if err != nil {
			return osb.Storyboard{}, err
		}

		rand1YResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(-200, 200))
		if err != nil {
			return osb.Storyboard{}, err
		}

		rand2XResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(0, 200))
		if err != nil {
			return osb.Storyboard{}, err
		}

		rand2YResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(-200, 200))
		if err != nil {
			return osb.Storyboard{}, err
		}

		rand3XResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(-200, -100))
		if err != nil {
			return osb.Storyboard{}, err
		}

		rand3YResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(-200, 200))
		if err != nil {
			return osb.Storyboard{}, err
		}

		if _, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(1, 3)); err != nil {
			return osb.Storyboard{}, err
		}

		lengthResult, _, err := generator.RandomInt(
			ctx,
			options.NewRandomIntOptions(int64(baseLength-200), int64(baseLength+200)),
		)

		if err != nil {
			return osb.Storyboard{}, err
		}

		length := float64(lengthResult.Value)
		startPosXResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(-300, 300))
		if err != nil {
			return osb.Storyboard{}, err
		}

		startPosYResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(-300, 300))
		if err != nil {
			return osb.Storyboard{}, err
		}

		startPosition := osb.Vector2{
			X: float64(startPosXResult.Value),
			Y: float64(startPosYResult.Value),
		}

		startPositionZResult, _, err := generator.RandomInt(
			ctx,
			options.NewRandomIntOptions(int64(-depth), int64(depth)),
		)

		if err != nil {
			return osb.Storyboard{}, err
		}

		startPositionZ := float64(startPositionZResult.Value)

		finalFeatherCountResult, _, err := generator.RandomInt(
			ctx,
			options.NewRandomIntOptions(int64(-(feathersCount/2)), int64(feathersCount/2)),
		)

		if err != nil {
			return osb.Storyboard{}, err
		}

		finalFeatherCount := feathersCount + int(finalFeatherCountResult.Value)

		for index := 0; index < finalFeatherCount; index++ {
			featherIndexResult, _, err := generator.RandomInt(
				ctx,
				options.NewRandomIntOptions(2, 4),
			)

			if err != nil {
				return osb.Storyboard{}, err
			}

			path := fmt.Sprintf("sb/feather/feather%d.png", featherIndexResult.Value)
			sTime := delay + startTime + fadeTime*float64(index)
			colorNumResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(0, 2))
			if err != nil {
				return osb.Storyboard{}, err
			}

			featherColor := osb.Color4Black

			if colorNumResult.Value > 0 {
				featherColor = featherA
			}

			delta := float64(index) / float64(feathersCount-1)
			var offsetX, offsetY float64

			if delta < 0.5 {
				offsetX, _, err = client.Math.Lerp(
					ctx,
					options.NewMathLerpOptions(
						float64(rand1XResult.Value),
						float64(rand2XResult.Value),
						delta*2,
					),
				)

				if err != nil {
					return osb.Storyboard{}, err
				}

				offsetY, _, err = client.Math.Lerp(
					ctx,
					options.NewMathLerpOptions(
						float64(rand1YResult.Value),
						float64(rand2YResult.Value),
						delta*2,
					),
				)

				if err != nil {
					return osb.Storyboard{}, err
				}
			} else {
				offsetX, _, err = client.Math.Lerp(
					ctx,
					options.NewMathLerpOptions(
						float64(rand2XResult.Value),
						float64(rand3XResult.Value),
						delta*2-1,
					),
				)

				if err != nil {
					return osb.Storyboard{}, err
				}

				offsetY, _, err = client.Math.Lerp(
					ctx,
					options.NewMathLerpOptions(
						float64(rand2YResult.Value),
						float64(rand3YResult.Value),
						delta*2-1,
					),
				)

				if err != nil {
					return osb.Storyboard{}, err
				}
			}

			position := osb.Keyframe3{
				Time: sTime,
				Value: []float64{
					startPosition.X + offsetX,
					startPosition.Y + offsetY,
					startPositionZ + float64(index)*length,
				},
			}

			opacity := []osb.Keyframe1{
				{Time: sTime, Value: 0},
				{Time: sTime + fadeTime, Value: 1},
			}

			rotationStartResult, _, err := generator.RandomInt(
				ctx,
				options.NewRandomIntOptions(-1, 1),
			)

			if err != nil {
				return osb.Storyboard{}, err
			}

			rotationEndResult, _, err := generator.RandomInt(
				ctx,
				options.NewRandomIntOptions(-1, 1),
			)

			if err != nil {
				return osb.Storyboard{}, err
			}

			rotation := []osb.Keyframe1{
				{Time: startTime, Value: float64(rotationStartResult.Value)},
				{Time: endTime, Value: float64(rotationEndResult.Value)},
			}

			startScaleRandom, _, err := generator.Random(ctx, options.NewRandomOptions(0.05, 0.5))
			if err != nil {
				return osb.Storyboard{}, err
			}

			startScale := float64(float32(startScaleRandom))

			if index%2 == 0 {
				startScale = -startScale
			}

			endScaleRandom, _, err := generator.Random(ctx, options.NewRandomOptions(0.05, 0.5))
			if err != nil {
				return osb.Storyboard{}, err
			}

			endScale := float64(float32(endScaleRandom))

			if index%2 == 0 {
				endScale = -endScale
			}

			pulseBase, _, err := client.Math.Lerp(
				ctx,
				options.NewMathLerpOptions(startScale, endScale, (73158-startTime)/duration),
			)

			if err != nil {
				return osb.Storyboard{}, err
			}

			resetDuration := float64(50 + 20*index)
			pulseXRandom, _, err := generator.Random(ctx, options.NewRandomOptions(0.5, 2))
			if err != nil {
				return osb.Storyboard{}, err
			}

			pulseYRandom, _, err := generator.Random(ctx, options.NewRandomOptions(0.5, 2))
			if err != nil {
				return osb.Storyboard{}, err
			}

			scale := []osb.Keyframe2{
				{Time: startTime, Value: []float64{startScale, startScale}},
				{Time: endTime, Value: []float64{endScale, endScale}},
				{Time: 73158, Value: []float64{pulseBase, pulseBase}},
				{Time: 73176, Value: []float64{float64(float32(pulseXRandom)), float64(float32(pulseYRandom))}},
				{Time: 73176 + resetDuration, Value: []float64{pulseBase, pulseBase}},
			}

			featherRGBA := []float64{featherColor.R, featherColor.G, featherColor.B, featherColor.A}
			royalBlueRGBA := []float64{0.2549, 0.4118, 0.8824, 1}

			color := []osb.Keyframe4{
				{Time: 0, Value: append([]float64(nil), featherRGBA...)},
				{Time: 73158, Value: append([]float64(nil), featherRGBA...)},
				{Time: 73176, Value: append([]float64(nil), royalBlueRGBA...)},
				{Time: 73176 + resetDuration, Value: append([]float64(nil), featherRGBA...)},
			}

			thresholdResult, _, err := generator.RandomInt(
				ctx,
				options.NewRandomIntOptions(0, int64(finalFeatherCount)),
			)

			if err != nil {
				return osb.Storyboard{}, err
			}

			if int64(index) >= thresholdResult.Value {
				pulseReset := math.Trunc(beatDuration / 8)

				for time := startTime; time < endTime; time += intBeat {
					if time >= 88158 {
						continue
					}

					if time >= 73045 && time < 73499 {
						continue
					}

					base, _, err := client.Math.Lerp(
						ctx,
						options.NewMathLerpOptions(startScale, endScale, (time-startTime)/duration),
					)

					if err != nil {
						return osb.Storyboard{}, err
					}

					scale = append(scale,
						osb.Keyframe2{Time: time, Value: []float64{base, base}},
						osb.Keyframe2{Time: time + 18, Value: []float64{base + 0.03, base + 0.03}},
						osb.Keyframe2{Time: time + 18 + pulseReset, Value: []float64{base, base}},
					)
				}
			}

			sort.SliceStable(scale, func(i, j int) bool { return scale[i].Time < scale[j].Time })

			child, _, err := objects.CreateSprite(ctx, options.Layer3dSpriteCreateOptions{
				TexturePath: path,
				Origin:      &origin4,
			})

			if err != nil {
				return osb.Storyboard{}, err
			}

			childModel := helpers.AsModel[osb.Node3d](child.Value())
			childModel.Id.Unset()
			childModel.Position = []osb.Keyframe3{position}
			childModel.Opacity = opacity
			childModel.Scale = make([]osb.Keyframe3, len(scale))

			for key, frame := range scale {
				childModel.Scale[key] = osb.Keyframe3{
					Time:  frame.Time,
					Value: []float64{frame.Value[0], frame.Value[1], 1},
				}
			}

			childModel.SpriteRotation = rotation
			childModel.Color = color
			models = append(models, childModel)
		}
	}

	children := make([]osb.Node3dChild, len(models))

	for index := range models {
		children[index] = osb.Node3dAsNode3dChild(&models[index])
	}

	root, _, err := parent.AddChildren(ctx, options.Object3dAddChildrenOptions{Children: children})
	if err != nil {
		return osb.Storyboard{}, err
	}

	rootModel := helpers.AsModel[osb.Node3d](root.Value())
	rootModel.Id.Unset()
	scene := osb.NewScene()
	scene.SetScene3d(*osb.NewScene3d([]osb.Node3d{rootModel}))
	sceneWorld, _, err := baseWorld.AddScene(ctx, options.NewWorldAddSceneOptions(*scene))
	if err != nil {
		return osb.Storyboard{}, err
	}

	cameraName := "abstract feathers camera"

	camera, _, err := generator.CreateCamera3d(ctx, options.GeneratorCamera3dCreateOptions{
		Name: &cameraName,
	})

	if err != nil {
		return osb.Storyboard{}, err
	}

	cameraModel := helpers.AsModel[osb.Camera3d](camera.Value())

	cameraModel.Position = []osb.Keyframe3{
		{Time: startTime, Value: []float64{0, 0, 4000}},
		{Time: endTime, Value: []float64{0, 0, 4000}},
	}

	cameraModel.NearClip = []osb.Keyframe1{{Time: startTime, Value: 1000}}
	cameraModel.NearFade = []osb.Keyframe1{{Time: startTime, Value: 3000}}
	cameraModel.FarFade = []osb.Keyframe1{{Time: startTime, Value: 700000}}
	cameraModel.FarClip = []osb.Keyframe1{{Time: startTime, Value: 800000}}
	cameraModel.Resolution = []float64{1366, 768}
	var cameraValue osb.SceneCameraValue
	cameraValue.SetCamera3d(cameraModel)

	withCamera, _, err := sceneWorld.AddCamera(ctx, options.WorldAddCameraOptions{
		Camera: cameraValue,
	})

	if err != nil {
		return osb.Storyboard{}, err
	}

	bakeOptions := osb.NewBakeOptions()
	bakeOptions.SetStartTime(startTime)
	bakeOptions.SetEndTime(endTime)
	bakeOptions.SetTimeStep(500)
	bakeOptions.SetAdaptiveSampling(false)
	bakeOptions.SetTolerance2d(5)
	bakeOptions.SetTolerance1d(0.001)
	bakeOptions.SetDecimals(4)
	bakeOptions.SetMultithreaded(true)
	bakeOptions.SetDepthSort(false)
	baked, _, err := withCamera.Generate(ctx, options.WorldGenerateOptions{Options: bakeOptions})
	if err != nil {
		return osb.Storyboard{}, err
	}

	return *baked, nil
}
