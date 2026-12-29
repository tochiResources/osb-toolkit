// 3D abstract feather tunnel for the Angelic Layer pipeline.
//
// Recreates Storybrew's Abstract3D effect: a rotating depth-sorted tunnel of
// feather sprites whose scales and colors pulse on the beat. The sprite tree is
// authored on the SDK's 3D layer and node APIs, then baked through a world with
// a 3D camera.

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

internal static class AngelicAbstract3d
{
    public static StoryboardModel AddAbstract3D(Generator generator, WorldRuntime world)
    {
        // ## Backdrop

        generator.Seed(1);

Layer2d backgroundLayer = generator.GetLayer2d("abstract feathers", OsbLayer.Background);
Sprite2d bg = backgroundLayer.CreateSprite("sb/pixel.png", OsbOrigin.Centre);
bg.Move(0, new Vector2(320, 240));

bg.ScaleVec(
    59067,
    new Vector2(StoryboardField.WidthWidescreen, StoryboardField.Height)
);

bg.Color(59067, new Color4(0.9137547, 0.9137547, 0.9137547, 1));
bg.Fade(117249, 117249 + 1500, 1, 0);

Sprite2d depthOverlay = backgroundLayer.CreateSprite(
    "sb/highlight.png",
    OsbOrigin.Centre
);

depthOverlay.Move(0, new Vector2(320, 240));
depthOverlay.Scale(59067, 0.6);
depthOverlay.Color(59067, Color4.White);
depthOverlay.Fade(59067, 59067 + 1500, 0, 1);
depthOverlay.Fade(117249, 117249 + 50, 1, 0);

generator.Seed(1);

        // ## World transforms

        double beatDuration = generator.BeatDurationAt(59067);
        int intBeat = (int)beatDuration;
        const double startTime = 59067;
        const double endTime = 117249;
        const double fadeTime = 100;
        const int baseLength = 50;
        const int depth = 5000;
        const int feathersCount = 30;
        double duration = endTime - startTime;

        double parentZAtPulse = CoreMath.Lerp(
            -depth,
            depth,
            (103158 - startTime) / duration
        );

        List<Keyframe3> parentPosition =
        [
            new Keyframe3(startTime, [0, 0, -depth]),
            new Keyframe3(103158, [0, 0, parentZAtPulse]),
            new Keyframe3(103316, [0, 0, -1000]),
            new Keyframe3(117022, [0, 0, -1000]),
            new Keyframe3(endTime, [0, 0, depth]),
        ];

        List<Keyframe3> parentRotation =
        [
            new Keyframe3(
                startTime,
                [CoreMath.Radians(-5), CoreMath.Radians(-5), 0]
            ),

            new Keyframe3(
                73613,
                [CoreMath.Radians(-5), CoreMath.Radians(-5), 0]
            ),

            new Keyframe3(73771, [CoreMath.Radians(10), CoreMath.Radians(5), 0]),
            new Keyframe3(88158, [CoreMath.Radians(10), 0, 0]),
            new Keyframe3(95438, [CoreMath.Radians(10), 0, 0]),
            new Keyframe3(103158, [0, CoreMath.Radians(5), 0]),
            new Keyframe3(103316, [0, CoreMath.Radians(5), 0]),
            new Keyframe3(117022, [0, 0, 0]),
            new Keyframe3(117040, [0, 0, 0]),
            new Keyframe3(
                endTime,
                [CoreMath.Radians(-5), CoreMath.Radians(-5), 0]
            ),

            new Keyframe3(
                endTime + 18,
                [CoreMath.Radians(5), CoreMath.Radians(5), 0]
            ),
        ];

        Node3dRuntime parent = generator.CreateNode3d(
            new Node3dCreateOptions { Name = "parent", Layer = OsbLayer.Background }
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

        // ## Feather tunnel objects

        Layer3dRuntime objects = generator.GetLayer3d(
            "abstract feathers",
            OsbLayer.Background
        );

        List<Node3dChild> children = [];
        for (int obj = 0; obj < 30; obj++)
        {
            int delay = (int)
                generator
                    .RandomInt(0, (int)CoreMath.Floor(duration / 2))
                    .Value;

            int rand1X = (int)generator.RandomInt(-100, 0).Value;
            int rand1Y = (int)generator.RandomInt(-200, 200).Value;
            int rand2X = (int)generator.RandomInt(0, 200).Value;
            int rand2Y = (int)generator.RandomInt(-200, 200).Value;
            int rand3X = (int)generator.RandomInt(-200, -100).Value;
            int rand3Y = (int)generator.RandomInt(-200, 200).Value;
            _ = generator.RandomInt(1, 3).Value;

            int length = (int)
                generator.RandomInt(baseLength - 200, baseLength + 200).Value;

            int startPositionX = (int)generator.RandomInt(-300, 300).Value;
            int startPositionY = (int)generator.RandomInt(-300, 300).Value;
            int startPositionZ = (int)generator.RandomInt(-depth, depth).Value;

            int finalFeatherCount =
                feathersCount
                + (int)
                    generator
                        .RandomInt(-(feathersCount / 2), feathersCount / 2)
                        .Value;

            for (int index = 0; index < finalFeatherCount; index++)
            {
                string path = $"sb/feather/feather{generator.RandomInt(2, 4).Value}.png";
                double sTime = delay + startTime + (fadeTime * index);
                int colorNum = (int)generator.RandomInt(0, 2).Value;

                Color4 featherColor =
                    colorNum > 0
                        ? new Color4(0.21321559, 0.2646741, 0.28693986, 1)
                        : Color4.Black;

                double delta = index / (double)(feathersCount - 1);

                double positionX =
                    startPositionX
                    + (
                        delta < 0.5
                            ? CoreMath.Lerp(rand1X, rand2X, delta * 2)
                            : CoreMath.Lerp(rand2X, rand3X, (delta * 2) - 1)
                    );

                double positionY =
                    startPositionY
                    + (
                        delta < 0.5
                            ? CoreMath.Lerp(rand1Y, rand2Y, delta * 2)
                            : CoreMath.Lerp(rand2Y, rand3Y, (delta * 2) - 1)
                    );

                double positionZ = startPositionZ + (index * length);
                double rotationStart = generator.RandomInt(-1, 1).Value;
                double rotationEnd = generator.RandomInt(-1, 1).Value;

                double startScale =
                    index % 2 == 0
                        ? -(double)(float)generator.Random(0.05, 0.5)
                        : (double)(float)generator.Random(0.05, 0.5);

                double endScale =
                    index % 2 == 0
                        ? -(double)(float)generator.Random(0.05, 0.5)
                        : (double)(float)generator.Random(0.05, 0.5);

                double pulseBase = CoreMath.Lerp(
                    startScale,
                    endScale,
                    (73158 - startTime) / duration
                );

                int resetDuration = 50 + (20 * index);
                double boostX = (double)(float)generator.Random(0.5, 2);
                double boostY = (double)(float)generator.Random(0.5, 2);
                List<Keyframe2> scale =
                [
                    new Keyframe2(startTime, [startScale, startScale]),
                    new Keyframe2(endTime, [endScale, endScale]),
                    new Keyframe2(73158, [pulseBase, pulseBase]),
                    new Keyframe2(73176, [boostX, boostY]),
                    new Keyframe2(73176 + resetDuration, [pulseBase, pulseBase]),
                ];

                List<Keyframe4> color =
                [
                    new Keyframe4(
                        0,
                        [featherColor.R, featherColor.G, featherColor.B, featherColor.A]
                    ),

                    new Keyframe4(
                        73158,
                        [featherColor.R, featherColor.G, featherColor.B, featherColor.A]
                    ),

                    new Keyframe4(73176, [0.2549, 0.4118, 0.8824, 1]),
                    new Keyframe4(
                        73176 + resetDuration,
                        [featherColor.R, featherColor.G, featherColor.B, featherColor.A]
                    ),
                ];

                if (index >= generator.RandomInt(0, finalFeatherCount).Value)
                {
                    double pulseReset = CoreMath.Floor(beatDuration / 8);

                    for (
                        double time = startTime;
                        time < endTime;
                        time += intBeat
                    )

                    {
                        if (time >= 88158)
                        {
                            continue;
                        }

                        if (time >= 73045 && time < 73499)
                        {
                            continue;
                        }

                        double baseScale = CoreMath.Lerp(
                            startScale,
                            endScale,
                            (time - startTime) / duration
                        );

                        scale.Add(new Keyframe2(time, [baseScale, baseScale]));

                        scale.Add(
                            new Keyframe2(
                                time + 18,
                                [baseScale + 0.03, baseScale + 0.03]
                            )
                        );

                        scale.Add(
                            new Keyframe2(
                                time + 18 + pulseReset,
                                [baseScale, baseScale]
                            )
                        );
                    }
                }

                scale.Sort((a, b) => a.Time.CompareTo(b.Time));

                Sprite3d child = objects.CreateSprite(path, 4);
                child.Move(sTime, new Vector3(positionX, positionY, positionZ));
                List<Keyframe1> opacity =
                [
                    new Keyframe1(sTime, 0),
                    new Keyframe1(sTime + fadeTime, 1),
                ];

                for (int key = 0; key < opacity.Count - 1; key++)
                {
                    Keyframe1 a = opacity[key];
                    Keyframe1 b = opacity[key + 1];
                    child.Fade(a.Time, b.Time, a.Value, b.Value);
                }

                List<Keyframe1> rotation =
                [
                    new Keyframe1(startTime, rotationStart),
                    new Keyframe1(endTime, rotationEnd),
                ];

                for (int key = 0; key < rotation.Count - 1; key++)
                {
                    Keyframe1 a = rotation[key];
                    Keyframe1 b = rotation[key + 1];
                    child.Rotate(a.Time, b.Time, a.Value, b.Value);
                }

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

                for (int key = 0; key < color.Count - 1; key++)
                {
                    Keyframe4 a = color[key];
                    Keyframe4 b = color[key + 1];

                    child.Color(
                        a.Time,
                        b.Time,
                        new Color4(a.Value[0], a.Value[1], a.Value[2], a.Value[3]),
                        new Color4(b.Value[0], b.Value[1], b.Value[2], b.Value[3])
                    );
                }

                Node3dModel childModel = ExampleHelpers.AsModel<Node3dModel>(
                    child.Value
                );

                children.Add(childModel);
            }
        }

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
            new GeneratorCamera3dCreateOptions
            {
                Name = "abstract feathers camera",
            }
        );

        Camera3dModel cameraModel = (Camera3dModel)camera.Value;
        cameraModel.Position =
        [
            new Keyframe3(startTime, [0, 0, 4000]),
            new Keyframe3(endTime, [0, 0, 4000]),
        ];

        cameraModel.NearClip = [new Keyframe1(startTime, 1000)];
        cameraModel.NearFade = [new Keyframe1(startTime, 3000)];
        cameraModel.FarFade = [new Keyframe1(startTime, 700000)];
        cameraModel.FarClip = [new Keyframe1(startTime, 800000)];
        cameraModel.Resolution = [1366, 768];

        WorldRuntime withCamera = sceneWorld.AddCamera(
            new SceneCameraValue(camera3d: cameraModel)
        );

        return withCamera.Generate(
            new BakeOptions(
                startTime: startTime,
                endTime: endTime,
                timeStep: 500,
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
