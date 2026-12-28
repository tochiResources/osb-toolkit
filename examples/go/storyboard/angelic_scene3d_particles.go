// 3D particle field for the Angelic Layer pipeline.
//
// Recreates Storybrew's 3D particle tunnel: additive particles moving through
// depth around a rotating parent group. The sprite tree is authored on the
// SDK's 3D layer and node APIs, then baked through a world with a 3D camera.

package storyboard

import (
	"context"
	"math"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

// AddParticles3D authors the 3D particle field and returns its baked
// storyboard.
func AddParticles3D(
	ctx context.Context,
	generator *osbClientRuntime.Generator,
	client *clientkit.Client,
	baseWorld *osbClientRuntime.World,
) (osb.Storyboard, error) {
	// ## Backdrop

	if _, _, err := generator.Seed(ctx, options.RandomSeedOptions{Seed: 5}); err != nil {
		return osb.Storyboard{}, err
	}

	startTime := 117249.0
	endTime := 204522.0
	depth := 50000.0
	count := 700
	layerName := "particles 3d"
	background := osb.OSBLAYER_BACKGROUND

	layer, _, err := generator.GetLayer2d(ctx, options.LayerHandleOptions{
		Name:     &layerName,
		OsbLayer: &background,
	})

	if err != nil {
		return osb.Storyboard{}, err
	}

	centre := osb.OSBORIGIN_CENTRE

	bg, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
		TexturePath: "sb/pixel.png",
		Origin:      &centre,
	})

	if err != nil {
		return osb.Storyboard{}, err
	}

	if _, err := bg.Move(
		ctx,
		options.NewNode2dVectorCommandOptions(startTime, osb.Vector2{X: 320, Y: 240}),
	); err != nil {
		return osb.Storyboard{}, err
	}

	bgScale := osb.Vector2{
		X: client.StoryboardField.WidthWidescreen(),
		Y: client.StoryboardField.Height(),
	}

	if _, err := bg.ScaleVec(
		ctx,
		options.NewNode2dVectorCommandOptions(startTime, bgScale),
	); err != nil {
		return osb.Storyboard{}, err
	}

	black := osb.Color4Black

	if _, err := bg.Color(ctx, options.Object2dColorOptions{
		StartTime: startTime,
		EndTime:   helpers.Ptr(startTime),
		Color:     &black,
	}); err != nil {
		return osb.Storyboard{}, err
	}

	if _, err := bg.Fade(ctx, options.Object2dFadeOptions{
		StartTime: startTime,
		EndTime:   helpers.Ptr(startTime + 150),
		Start:     helpers.Ptr(0.0),
		End:       helpers.Ptr(1.0),
	}); err != nil {
		return osb.Storyboard{}, err
	}

	if _, err := bg.Fade(ctx, options.Object2dFadeOptions{
		StartTime: startTime + 150,
		EndTime:   helpers.Ptr(endTime),
		Start:     helpers.Ptr(1.0),
		End:       helpers.Ptr(1.0),
	}); err != nil {
		return osb.Storyboard{}, err
	}

	overlay, _, err := layer.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
		TexturePath: "sb/highlight.png",
		Origin:      &centre,
	})

	if err != nil {
		return osb.Storyboard{}, err
	}

	if _, err := overlay.Move(
		ctx,
		options.NewNode2dVectorCommandOptions(startTime, osb.Vector2{X: 320, Y: 240}),
	); err != nil {
		return osb.Storyboard{}, err
	}

	if _, err := overlay.Scale(
		ctx,
		options.NewNode2dScalarCommandOptions(startTime, 1.2),
	); err != nil {
		return osb.Storyboard{}, err
	}

	overlayColor := osb.Color4{R: 0.06653965, G: 0.07356328, B: 0.07689026, A: 1}

	if _, err := overlay.Color(ctx, options.Object2dColorOptions{
		StartTime: startTime,
		EndTime:   helpers.Ptr(startTime),
		Color:     &overlayColor,
	}); err != nil {
		return osb.Storyboard{}, err
	}

	if _, err := overlay.Fade(ctx, options.Object2dFadeOptions{
		StartTime: startTime,
		EndTime:   helpers.Ptr(startTime + 1500),
		Start:     helpers.Ptr(0.0),
		End:       helpers.Ptr(0.6),
	}); err != nil {
		return osb.Storyboard{}, err
	}

	if _, err := overlay.Fade(ctx, options.Object2dFadeOptions{
		StartTime: endTime,
		EndTime:   helpers.Ptr(endTime + 500),
		Start:     helpers.Ptr(0.6),
		End:       helpers.Ptr(0.0),
	}); err != nil {
		return osb.Storyboard{}, err
	}

	if _, _, err := generator.Seed(ctx, options.RandomSeedOptions{Seed: 5}); err != nil {
		return osb.Storyboard{}, err
	}

	// ## World transforms

	parentZKeys := [][2]float64{
		{startTime, -depth},
		{startTime + 10000, -depth + 50000},
		{146340 - 500, -depth + 50000},
		{146340, -depth + 10000},
		{175431, -depth + 20000},
		{179067, -(depth * 2)},
		{endTime, depth * 10},
	}

	duration := endTime - startTime
	parentPosition := make([]osb.Keyframe3, 0, len(parentZKeys))

	for _, item := range parentZKeys {
		time, z := item[0], item[1]

		y, _, err := client.Math.Lerp(
			ctx,
			options.NewMathLerpOptions(500, -500, (time-startTime)/duration),
		)

		if err != nil {
			return osb.Storyboard{}, err
		}

		parentPosition = append(parentPosition, osb.Keyframe3{Time: time, Value: []float64{
			0,
			y,
			z,
		}})
	}

	toRadians := client.Math.DEGREES_TO_RADIANS()

	parentRotation := []osb.Keyframe3{
		{Time: startTime, Value: []float64{0, 0, 70 * toRadians}},
		{Time: 202704, Value: []float64{0, 0, 0}},
		{Time: endTime, Value: []float64{0, 0, -170 * toRadians}},
	}

	parentName := "particle group"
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

	// ## Particle batches

	particleLayer, _, err := generator.GetLayer3d(ctx, options.LayerHandleOptions{
		Name:     &layerName,
		OsbLayer: &background,
	})

	if err != nil {
		return osb.Storyboard{}, err
	}

	origin4 := int32(4)
	additive := true
	models := make([]osb.Node3d, 0)

	particles := func(
		start, initialDepthMin, initialDepthMax, particlesFadeIn float64,
		particleCount int,
	) error {
		for index := 0; index < particleCount; index++ {
			scaleValue, _, err := generator.Random(ctx, options.NewRandomOptions(0.1, 0.6))
			if err != nil {
				return err
			}

			endFactorResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(2, 5))
			if err != nil {
				return err
			}

			fadeDelayResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(
				int64(math.Floor(particlesFadeIn/2)),
				int64(particlesFadeIn*4),
			))

			if err != nil {
				return err
			}

			fadeValue, _, err := generator.Random(ctx, options.NewRandomOptions(0.7, 1))
			if err != nil {
				return err
			}

			posXResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(-3000, 3000))
			if err != nil {
				return err
			}

			posYResult, _, err := generator.RandomInt(ctx, options.NewRandomIntOptions(-3000, 3000))
			if err != nil {
				return err
			}

			posZResult, _, err := generator.RandomInt(
				ctx,
				options.NewRandomIntOptions(int64(initialDepthMin), int64(initialDepthMax)),
			)

			if err != nil {
				return err
			}

			child, _, err := particleLayer.CreateSprite(ctx, options.Layer3dSpriteCreateOptions{
				TexturePath: "sb/p2.png",
				Origin:      &origin4,
				Additive:    &additive,
			})

			if err != nil {
				return err
			}

			childModel := helpers.AsModel[osb.Node3d](child.Value())
			childModel.Id.Unset()
			childModel.SetAdditive(true)
			childModel.SetRotationMode(osb.LEGACYAXIS_FIXED)

			childModel.Position = []osb.Keyframe3{{
				Time: start,
				Value: []float64{
					float64(posXResult.Value),
					float64(posYResult.Value),
					float64(posZResult.Value),
				},
			}}

			scaleEndValue := scaleValue * float64(endFactorResult.Value)

			childModel.Scale = []osb.Keyframe3{
				{Time: 189976, Value: []float64{scaleValue, scaleValue, 1}},
				{Time: endTime, Value: []float64{scaleEndValue, scaleEndValue, 1}},
			}

			childModel.Opacity = []osb.Keyframe1{
				{Time: start, Value: 0},
				{Time: start + particlesFadeIn + float64(fadeDelayResult.Value), Value: fadeValue},
			}

			models = append(models, childModel)
		}

		return nil
	}

	if err := particles(startTime, -depth, depth, 1000, count); err != nil {
		return osb.Storyboard{}, err
	}

	if err := particles(174976, depth, depth*2, 200, count); err != nil {
		return osb.Storyboard{}, err
	}

	if err := particles(
		175431,
		-(depth * 2),
		depth,
		2000,
		int(math.Trunc(float64(count)/2)),
	); err != nil {
		return osb.Storyboard{}, err
	}

	if err := particles(
		184522,
		-(depth * 3),
		-(depth * 2),
		2000,
		int(math.Trunc(float64(count)/2)),
	); err != nil {
		return osb.Storyboard{}, err
	}

	if err := particles(
		189976,
		-(depth * 4),
		-(depth * 3),
		2000,
		int(math.Trunc(float64(count)/2)),
	); err != nil {
		return osb.Storyboard{}, err
	}

	if err := particles(
		186340,
		-(depth * 5),
		-(depth * 4),
		2000,
		int(math.Trunc(float64(count)/2)),
	); err != nil {
		return osb.Storyboard{}, err
	}

	if err := particles(
		188158,
		-(depth * 6),
		-(depth * 5),
		1000,
		int(math.Trunc(float64(count)/3)),
	); err != nil {
		return osb.Storyboard{}, err
	}

	if err := particles(
		189976,
		-(depth * 7),
		-(depth * 6),
		500,
		int(math.Trunc(float64(count)/3)),
	); err != nil {
		return osb.Storyboard{}, err
	}

	if err := particles(
		191795,
		-(depth * 8),
		-(depth * 7),
		200,
		int(math.Trunc(float64(count)/4)),
	); err != nil {
		return osb.Storyboard{}, err
	}

	if err := particles(
		193613,
		-(depth * 9),
		-(depth * 8),
		100,
		int(math.Trunc(float64(count)/4)),
	); err != nil {
		return osb.Storyboard{}, err
	}

	if err := particles(
		195431,
		-(depth * 10),
		-(depth * 9),
		50,
		int(math.Trunc(float64(count)/4)),
	); err != nil {
		return osb.Storyboard{}, err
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

	cameraName := "particles camera"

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

	cameraModel.NearClip = []osb.Keyframe1{{Time: startTime, Value: 500}}
	cameraModel.NearFade = []osb.Keyframe1{{Time: startTime, Value: 1000}}
	cameraModel.FarFade = []osb.Keyframe1{{Time: startTime, Value: 249500}}
	cameraModel.FarClip = []osb.Keyframe1{{Time: startTime, Value: 250000}}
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
	bakeOptions.SetTimeStep(2000)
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
