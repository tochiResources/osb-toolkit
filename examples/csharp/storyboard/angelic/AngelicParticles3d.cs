// 3D particle field for the Angelic Layer pipeline.
//
// Recreates Storybrew's 3D particle tunnel: additive particles moving through
// depth around a rotating parent group. The sprite tree is authored on the
// SDK's 3D layer and node APIs, then baked through a world with a 3D camera.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using CoreMath = tochiRes.osbTK.Client.Core.Math;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using Layer2d = tochiRes.osbTK.Client.Runtime.Layer2d;
using Layer3dRuntime = tochiRes.osbTK.Client.Runtime.Layer3d;
using Node3dRuntime = tochiRes.osbTK.Client.Runtime.Node3d;
using Object3dRuntime = tochiRes.osbTK.Client.Runtime.Object3d;
using Sprite2d = tochiRes.osbTK.Client.Runtime.Sprite2d;
using Sprite3d = tochiRes.osbTK.Client.Runtime.Sprite3d;
using WorldRuntime = tochiRes.osbTK.Client.Runtime.World;
using World3dRuntime = tochiRes.osbTK.Client.Runtime.World3d;
using Camera3dRuntime = tochiRes.osbTK.Client.Runtime.Camera3d;
using Camera3dModel = tochiRes.osbTK.Model.Camera3d;
using Node3dModel = tochiRes.osbTK.Model.Node3d;
using Scene3dModel = tochiRes.osbTK.Model.Scene3d;
using SceneModel = tochiRes.osbTK.Model.Scene;
using StoryboardModel = tochiRes.osbTK.Model.Storyboard;
using StoryboardField = tochiRes.osbTK.Client.Core.StoryboardField;

namespace OsbExamples.Storyboard.Angelic;

internal static class AngelicParticles3d
{
    public static StoryboardModel AddParticles3D(Generator generator, WorldRuntime world)
    {
        // ## Backdrop

        generator.Seed(5);

const double startTime = 117249;
const double endTime = 204522;
const int depth = 50000;
const int count = 700;
Layer2d layer = generator.GetLayer2d("particles 3d", OsbLayer.Background);
Sprite2d bg = layer.CreateSprite("sb/pixel.png", OsbOrigin.Centre);
bg.Move(0, new Vector2(320, 240));

bg.ScaleVec(
    startTime,
    new Vector2(StoryboardField.WidthWidescreen, StoryboardField.Height)
);

bg.Color(startTime, Color4.Black);
bg.Fade(startTime, startTime + 150, 0, 1);
bg.Fade(startTime + 150, endTime, 1, 1);
Sprite2d overlay = layer.CreateSprite("sb/highlight.png", OsbOrigin.Centre);
overlay.Move(0, new Vector2(320, 240));
overlay.Scale(startTime, 1.2);
overlay.Color(startTime, new Color4(0.06653965, 0.07356328, 0.07689026, 1));
overlay.Fade(startTime, startTime + 1500, 0, 0.6);
overlay.Fade(endTime, endTime + 500, 0.6, 0);

generator.Seed(5);

        // ## World transforms

        (double Time, double Z)[] parentZKeys =
        [
            (startTime, -depth),
            (startTime + 10000, -depth + 50000),
            (146340 - 500, -depth + 50000),
            (146340, -depth + 10000),
            (175431, -depth + 20000),
            (179067, -(depth * 2)),
            (endTime, depth * 10),
        ];

        double duration = endTime - startTime;
        List<Keyframe3> parentPosition =
        [
            .. parentZKeys.Select(key => new Keyframe3(
                key.Time,
                [
                    0,
                    CoreMath.Lerp(500, -500, (key.Time - startTime) / duration),
                    key.Z,
                ]
            )),
        ];

        List<Keyframe3> parentRotation =
        [
            new Keyframe3(startTime, [0, 0, CoreMath.Radians(70)]),
            new Keyframe3(202704, [0, 0, 0]),
            new Keyframe3(endTime, [0, 0, CoreMath.Radians(-170)]),
        ];

        Node3dRuntime parent = generator.CreateNode3d(
            new Node3dCreateOptions
            {
                Name = "particle group",
                Layer = OsbLayer.Background,
            }
        );

        for (int index = 0; index < parentPosition.Count - 1; index++)
        {
            Keyframe3 a = parentPosition[index];
            Keyframe3 b = parentPosition[index + 1];

            parent.Move(
                a.Time,
                b.Time,
                new Vector3(a.Value[0], a.Value[1], a.Value[2]),
                new Vector3(b.Value[0], b.Value[1], b.Value[2])
            );
        }

        for (int index = 0; index < parentRotation.Count - 1; index++)
        {
            Keyframe3 a = parentRotation[index];
            Keyframe3 b = parentRotation[index + 1];
            parent.RotateX(a.Time, b.Time, a.Value[0], b.Value[0]);
            parent.RotateY(a.Time, b.Time, a.Value[1], b.Value[1]);
            parent.RotateZ(a.Time, b.Time, a.Value[2], b.Value[2]);
        }

        // ## Particle batches

        Layer3dRuntime particleLayer = generator.GetLayer3d(
            "particles 3d",
            OsbLayer.Background
        );

        List<Node3dChild> children = [];

        void Particles(
            double start,
            double initialDepthMin,
            double initialDepthMax,
            double particlesFadeIn,
            int particleCount
        )

        {
            for (int index = 0; index < particleCount; index++)
            {
                double scaleValue = generator.Random(0.1, 0.6);
                int endFactor = (int)generator.RandomInt(2, 5).Value;
                List<Keyframe2> scale =
                [
                    new Keyframe2(189976, [scaleValue, scaleValue]),
                    new Keyframe2(
                        endTime,
                        [scaleValue * endFactor, scaleValue * endFactor]
                    ),
                ];

                double opacityTime =
                    start
                    + particlesFadeIn
                    + generator
                        .RandomInt(
                            (int)CoreMath.Floor(particlesFadeIn / 2),
                            (int)(particlesFadeIn * 4)
                        )
                        .Value;

                double opacityValue = generator.Random(0.7, 1);
                double positionX = generator.RandomInt(-3000, 3000).Value;
                double positionY = generator.RandomInt(-3000, 3000).Value;

                double positionZ = generator
                    .RandomInt((int)initialDepthMin, (int)initialDepthMax)
                    .Value;

                List<Keyframe1> opacity =
                [
                    new Keyframe1(start, 0),
                    new Keyframe1(opacityTime, opacityValue),
                ];

                Sprite3d child = particleLayer.CreateSprite(
                    new Layer3dSpriteCreateOptions
                    {
                        TexturePath = "sb/p2.png",
                        Origin = 4,
                        Additive = true,
                    }
                );

                ((Object3d)child.Value).RotationMode = LegacyAxis.Fixed;
                child.Move(start, new Vector3(positionX, positionY, positionZ));
                for (int key = 0; key < scale.Count - 1; key++)
                {
                    Keyframe2 a = scale[key];
                    Keyframe2 b = scale[key + 1];

                    child.ScaleVec(
                        a.Time,
                        b.Time,
                        new Vector3(a.Value[0], a.Value[1], 1),
                        new Vector3(b.Value[0], b.Value[1], 1)
                    );
                }

                for (int key = 0; key < opacity.Count - 1; key++)
                {
                    Keyframe1 a = opacity[key];
                    Keyframe1 b = opacity[key + 1];
                    child.Fade(a.Time, b.Time, a.Value, b.Value);
                }

                Node3dModel childModel = ExampleHelpers.AsModel<Node3dModel>(
                    child.Value
                );

                children.Add(childModel);
            }
        }

        Particles(startTime, -depth, depth, 1000, count);
        Particles(174976, depth, depth * 2, 200, count);
        Particles(175431, -(depth * 2), depth, 2000, count / 2);
        Particles(184522, -(depth * 3), -(depth * 2), 2000, count / 2);
        Particles(189976, -(depth * 4), -(depth * 3), 2000, count / 2);
        Particles(186340, -(depth * 5), -(depth * 4), 2000, count / 2);
        Particles(188158, -(depth * 6), -(depth * 5), 1000, count / 3);
        Particles(189976, -(depth * 7), -(depth * 6), 500, count / 3);
        Particles(191795, -(depth * 8), -(depth * 7), 200, count / 4);
        Particles(193613, -(depth * 9), -(depth * 8), 100, count / 4);
        Particles(195431, -(depth * 10), -(depth * 9), 50, count / 4);

        Object3dRuntime root = parent.AddChild(children[0]);
        if (children.Count > 1)
        {
            root = root.AddChildren(children.GetRange(1, children.Count - 1));
        }

        Node3dModel rootModel = ExampleHelpers.AsModel<Node3dModel>(root.Value);

        WorldRuntime sceneWorld = world.AddScene(
            new SceneModel(scene3d: new Scene3dModel([rootModel]))
        );

        Camera3dRuntime camera = generator.CreateCamera3d(
            new GeneratorCamera3dCreateOptions { Name = "particles camera" }
        );

        Camera3dModel cameraModel = (Camera3dModel)camera.Value;
        cameraModel.Position =
        [
            new Keyframe3(startTime, [0, 0, 4000]),
            new Keyframe3(endTime, [0, 0, 4000]),
        ];

        cameraModel.NearClip = [new Keyframe1(startTime, 500)];
        cameraModel.NearFade = [new Keyframe1(startTime, 1000)];
        cameraModel.FarFade = [new Keyframe1(startTime, 249500)];
        cameraModel.FarClip = [new Keyframe1(startTime, 250000)];
        cameraModel.Resolution = [1366, 768];

        WorldRuntime withCamera = sceneWorld.AddCamera(
            new SceneCameraValue(camera3d: cameraModel)
        );

        return withCamera.Generate(
            new BakeOptions(
                startTime: startTime,
                endTime: endTime,
                timeStep: 2000,
                adaptiveSampling: false,
                tolerance2d: 5,
                tolerance1d: 0.001,
                decimals: 4,
                multithreaded: true,
                depthSort: false
            )
        );
    }
}
