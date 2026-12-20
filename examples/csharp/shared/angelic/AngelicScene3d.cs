// 3D scene effects (abstract feathers, particle field and credits lyrics),
// authored as osbTK world/scene inputs and baked through the SDK helper.

using Newtonsoft.Json;
using Newtonsoft.Json.Linq;

using tochiRes.osbTK;
using tochiRes.osbTK.Model;

using static OsbExamples.Shared.Angelic.AngelicCore;

using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using Layer = tochiRes.osbTK.Client.Runtime.Layer;
using Sprite = tochiRes.osbTK.Client.Runtime.Sprite;
using StoryboardModel = tochiRes.osbTK.Model.Storyboard;

namespace OsbExamples.Shared.Angelic;

public static class AngelicScene3d
{
    private static readonly JsonSerializer WorldSerializer = JsonSerializer.Create(
        new JsonSerializerSettings { NullValueHandling = NullValueHandling.Ignore }
    );

    public static StoryboardModel CombineStoryboards(StoryboardModel[] parts)
    {
        OsbLayer[] order =
        [
            OsbLayer.Background,
            OsbLayer.Fail,
            OsbLayer.Pass,
            OsbLayer.Foreground,
            OsbLayer.Overlay,
        ];
        List<StoryboardLayer> layers =
        [
            .. order.Select(osbLayer => new StoryboardLayer(
                identifier: osbLayer.ToString(),
                osbLayer: osbLayer,
                reverseDepth: false,
                samples: [],
                sprites: []
            )),
        ];
        foreach (StoryboardModel part in parts)
        {
            foreach (StoryboardLayer layer in part.Layers)
            {
                int targetIndex = Array.IndexOf(order, layer.OsbLayer);
                StoryboardLayer target = layers[targetIndex];
                target.Sprites.AddRange(layer.Sprites);
                target.Samples.AddRange(layer.Samples);
            }
        }
        return new StoryboardModel(layers: layers);
    }

    private sealed class SpriteNodeOptions
    {
        public bool? Additive { get; init; }
        public LegacyAxis? RotationMode { get; init; }
        public int? Origin { get; init; }
        public Channel3? Position { get; init; }
        public Channel<double[]>? SpriteScale { get; init; }
        public Channel<double>? SpriteRotation { get; init; }
        public Channel<double[]>? Color { get; init; }
        public Channel<double>? Opacity { get; init; }
        public List<Node3d>? Children { get; init; }
    }

    private static Node3d MakeSpriteNode(
        string path,
        OsbLayer layer,
        SpriteNodeOptions options
    )
    {
        return new Node3d(
            sprite: path,
            origin: options.Origin ?? 4,
            layer: layer,
            additive: options.Additive ?? false,
            rotationMode: options.RotationMode ?? LegacyAxis.UnitX,
            useDistanceFade: true,
            position: options.Position is not null ? PositionKeys(options.Position) : null,
            spriteScale: options.SpriteScale is not null ? Vector2Keys(options.SpriteScale) : null,
            spriteRotation: options.SpriteRotation is not null
                ? ScalarKeys(options.SpriteRotation)
                : null,
            color: options.Color is not null ? ColorKeys(options.Color) : null,
            opacity: options.Opacity is not null ? ScalarKeys(options.Opacity) : null,
            children: options.Children
        );
    }

    private static BakeOptions SceneOptions(
        double startTime,
        double endTime,
        double timeStep,
        double tolerance2d,
        double tolerance1d
    )
    {
        return new BakeOptions(
            startTime: startTime,
            endTime: endTime,
            timeStep: timeStep,
            adaptiveSampling: false,
            tolerance2d: tolerance2d,
            tolerance1d: tolerance1d,
            decimals: 4,
            multithreaded: true,
            depthSort: false
        );
    }

    private static JToken ToToken(object value) => JToken.FromObject(value, WorldSerializer);

    private static StoryboardModel BakeWorld(
        List<Node3d> nodes,
        Camera3d camera,
        BakeOptions options
    )
    {
        JObject world = new()
        {
            ["nodes"] = ToToken(nodes),
            ["camera"] = ToToken(camera),
            ["options"] = ToToken(options),
        };
        return osb.Helpers.BakeWorld(world);
    }

    private static void SetRotation(
        Channel<double[]> channel,
        double time,
        double commandDuration,
        double pitch,
        double yaw,
        double roll
    )
    {
        // The source effect's pitch/yaw/roll order maps to [roll, yaw, pitch] in the
        // scene node's [x, y, z] Euler channels.
        SetHelperVector(channel, time, commandDuration, [roll, yaw, pitch]);
    }

    /// <summary>Authors the 3D abstract feather tunnel.</summary>
    public static StoryboardModel AuthorAbstract3D(Generator generator)
    {
        SeedRng(1);
        Layer backgroundLayer = generator.GetLayer("abstract feathers", OsbLayer.Background);
        Sprite bg = backgroundLayer.CreateSprite(
            "sb/pixel.png",
            OsbOrigin.Centre,
            new Vector2(320, 240)
        );
        bg.ScaleVec(59067, new Vector2(Width, Height));
        bg.Color(59067, ColorBeige);
        bg.Fade(117249, 117249 + 1500, 1, 0);
        Sprite depthOverlay = backgroundLayer.CreateSprite(
            "sb/highlight.png",
            OsbOrigin.Centre,
            new Vector2(320, 240)
        );
        depthOverlay.Scale(59067, 0.6);
        depthOverlay.Color(59067, ColorWhite);
        depthOverlay.Fade(59067, 59067 + 1500, 0, 1);
        depthOverlay.Fade(117249, 117249 + 50, 1, 0);

        double startTime = 59067;
        double endTime = 117249;
        double fadeTime = 100;
        double baseLength = 50;
        double depth = 5000;
        double feathersCount = 30;
        double duration = endTime - startTime;
        Channel3 parentPosition = new();
        Channel<double[]> parentRotation = VectorChannel(0, 0, 0);
        parentPosition.Z.Add(startTime, -depth);
        parentPosition.Z.Add(endTime, depth);
        SetRotation(parentRotation, startTime, 0, 0, Deg(-5), Deg(-5));
        SetRotation(parentRotation, endTime, 0, 0, Deg(5), Deg(5));
        SetRotation(parentRotation, 73613, 150, 0, Deg(5), Deg(10));
        SetRotation(parentRotation, 88158, Math.Truncate(Beat * 16), 0, 0, Deg(10));
        SetRotation(parentRotation, 103158, 150, 0, Deg(5), 0);
        SetHelperScalar(parentPosition.Z, 103158, 150, -1000);
        SetRotation(parentRotation, 117022, 0, 0, 0, 0);
        parentPosition.Z.Add(117022, -1000);

        List<Node3d> children = [];
        for (int obj = 0; obj < 30; obj++)
        {
            double delay = Ri(0, Math.Floor(duration / 2));
            double rand1X = Ri(-100, 0);
            double rand1Y = Ri(-200, 200);
            double rand2X = Ri(0, 200);
            double rand2Y = Ri(-200, 200);
            double rand3X = Ri(-200, -100);
            double rand3Y = Ri(-200, 200);
            Ri(1, 3);
            double length = Ri(baseLength - 200, baseLength + 200);
            double startPosX = Ri(-300, 300);
            double startPosY = Ri(-300, 300);
            double startPositionZ = Ri(-depth, depth);
            int finalFeatherCount =
                (int)feathersCount + Ri(-(feathersCount / 2), feathersCount / 2);
            for (int index = 0; index < finalFeatherCount; index++)
            {
                string path = $"sb/feather/feather{Ri(2, 4)}.png";
                double sTime = delay + startTime + (fadeTime * index);
                int colorNum = Ri(0, 2);
                Channel3 position = new();
                Channel<double[]> scale = VectorChannel(0.6, 0.6);
                Channel<double[]> color = VectorChannel(1, 1, 1, 1);
                Channel<double> opacity = ScalarChannel(0);
                Channel<double> rotation = ScalarChannel(0);
                color.Add(0, Rgba(colorNum > 0 ? ColorFeather1 : ColorBlack));
                opacity.Add(sTime, 0);
                opacity.Add(sTime + fadeTime, 1);
                position.Z.Add(sTime, startPositionZ + (index * length));
                double delta = index / (feathersCount - 1);
                position.X.Add(
                    sTime,
                    startPosX
                        + (
                            delta < 0.5
                                ? Lerp(rand1X, rand2X, delta * 2)
                                : Lerp(rand2X, rand3X, (delta * 2) - 1)
                        )
                );
                position.Y.Add(
                    sTime,
                    startPosY
                        + (
                            delta < 0.5
                                ? Lerp(rand1Y, rand2Y, delta * 2)
                                : Lerp(rand2Y, rand3Y, (delta * 2) - 1)
                        )
                );
                rotation.Add(startTime, Ri(-1, 1));
                rotation.Add(endTime, Ri(-1, 1));
                double startScale = index % 2 == 0 ? -Rndf(0.05, 0.5) : Rndf(0.05, 0.5);
                scale.Add(startTime, [startScale, startScale]);
                double endScale = index % 2 == 0 ? -Rndf(0.05, 0.5) : Rndf(0.05, 0.5);
                scale.Add(endTime, [endScale, endScale]);
                double boostX = Rndf(0.5, 2);
                double boostY = Rndf(0.5, 2);
                SetHelperVector(scale, 73158, 0, [boostX, boostY], 50 + (20 * index), false);
                SetHelperVector(
                    color,
                    73158,
                    0,
                    [ColorRoyalBlue.R, ColorRoyalBlue.G, ColorRoyalBlue.B, 1],
                    50 + (20 * index),
                    false
                );
                if (index >= Ri(0, finalFeatherCount))
                {
                    for (double time = startTime; time < endTime; time += IntBeat)
                    {
                        if (time >= 88158)
                        {
                            continue;
                        }
                        if (time >= 73045 && time < 73499)
                        {
                            continue;
                        }
                        double[] last = scale.ValueAt(time - 10);
                        SetHelperVector(
                            scale,
                            time,
                            0,
                            [last[0] + 0.03, last[1] + 0.03],
                            Math.Truncate(Beat / 8),
                            false
                        );
                    }
                }
                children.Add(
                    MakeSpriteNode(
                        path,
                        OsbLayer.Background,
                        new SpriteNodeOptions
                        {
                            Position = position,
                            SpriteScale = scale,
                            SpriteRotation = rotation,
                            Color = color,
                            Opacity = opacity,
                        }
                    )
                );
            }
        }
        Node3d group = new(
            kind: Node3dKind.Group,
            layer: OsbLayer.Background,
            childrenInheritLayer: true,
            position: PositionKeys(parentPosition),
            rotation: Vector3Keys(parentRotation),
            children: children
        );
        Camera3d camera = new(
            position:
            [
                new Keyframe3(startTime, [0, 0, 4000]),
                new Keyframe3(endTime, [0, 0, 4000]),
            ],
            nearClip: [new Keyframe1(startTime, 1000)],
            nearFade: [new Keyframe1(startTime, 3000)],
            farFade: [new Keyframe1(startTime, 700000)],
            farClip: [new Keyframe1(startTime, 800000)],
            resolution: [1366, 768]
        );
        return BakeWorld([group], camera, SceneOptions(startTime, endTime, 500, 5, 0.001));
    }

    /// <summary>Authors the 3D particle field and the floating credits lyrics.</summary>
    public static StoryboardModel[] AuthorParticles3D(Generator generator)
    {
        SeedRng(5);
        double startTime = 117249;
        double endTime = 204522;
        double depth = 50000;
        int count = 700;
        Layer layer = generator.GetLayer("particles 3d", OsbLayer.Background);
        Sprite bg = layer.CreateSprite("sb/pixel.png", OsbOrigin.Centre, new Vector2(320, 240));
        bg.ScaleVec(startTime, new Vector2(Width, Height));
        bg.Color(startTime, ColorBlack);
        bg.Fade(startTime, startTime + 150, 0, 1);
        bg.Fade(startTime + 150, endTime, 1, 1);
        Sprite overlay = layer.CreateSprite(
            "sb/highlight.png",
            OsbOrigin.Centre,
            new Vector2(320, 240)
        );
        overlay.Scale(startTime, 1.2);
        overlay.Color(startTime, new Color4(0.06653965, 0.07356328, 0.07689026, 1));
        overlay.Fade(startTime, startTime + 1500, 0, 0.6);
        overlay.Fade(endTime, endTime + 500, 0.6, 0);

        Channel<double> parentZ = ScalarChannel(0);
        Channel<double> parentY = ScalarChannel(0);
        Channel<double[]> parentRotation = VectorChannel(0, 0, 0);
        parentZ.Add(startTime, -depth);
        parentZ.Add(startTime + 10000, -depth + 50000);
        parentZ.Add(146340 - 500, -depth + 50000);
        parentZ.Add(146340, -depth + 10000);
        parentZ.Add(175431, -depth + 20000);
        parentZ.Add(175431 + (179067 - 175431), -(depth * 2));
        parentZ.Add(endTime, depth * 10);
        parentY.Add(startTime, 500);
        parentY.Add(endTime, -500);
        parentRotation.Add(startTime, [0, 0, Deg(70)]);
        parentRotation.Add(202704, [0, 0, 0]);
        parentRotation.Add(endTime, [0, 0, Deg(-170)]);
        List<Node3d> particleChildren = [];
        List<Node3d> lyricChildren = [];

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
                double scaleValue = Rnd(0.1, 0.6);
                Channel<double[]> scale = VectorChannel(scaleValue, scaleValue);
                scale.Add(189976, [scaleValue, scaleValue]);
                int endFactor = Ri(2, 5);
                scale.Add(endTime, [scaleValue * endFactor, scaleValue * endFactor]);
                Channel<double> opacity = ScalarChannel(0);
                opacity.Add(start, 0);
                double opacityTime =
                    start
                    + particlesFadeIn
                    + Ri(Math.Floor(particlesFadeIn / 2), particlesFadeIn * 4);
                double opacityValue = Rnd(0.7, 1);
                opacity.Add(opacityTime, opacityValue);
                Channel3 position = new();
                position.X.Add(start, Ri(-3000, 3000));
                position.Y.Add(start, Ri(-3000, 3000));
                position.Z.Add(start, Ri(initialDepthMin, initialDepthMax));
                particleChildren.Add(
                    MakeSpriteNode(
                        "sb/p2.png",
                        OsbLayer.Background,
                        new SpriteNodeOptions
                        {
                            Additive = true,
                            RotationMode = LegacyAxis.Fixed,
                            Position = position,
                            SpriteScale = scale,
                            Opacity = opacity,
                        }
                    )
                );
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

        // Lyrics
        double sectionStart = 117249;
        double sectionEnd = 204522;
        double lyricsBeat = IntBeat;
        Dictionary<char, GlyphMetric> metrics = AngelicBeatmap.GlyphMetrics();
        (string Text, Vector2 Position)[] sentences =
        [
            ("beatmap : lince cosmico", new Vector2(0, 0)),
            ("storyboard : tochiii", new Vector2(0, 100)),
            ("hitsounds : ttmnzk", new Vector2(0, 200)),
        ];
        foreach ((string text, Vector2 sentencePosition) in sentences)
        {
            Channel<double> controllerOpacity = ScalarChannel(0);
            controllerOpacity.Add(sectionStart, 0);
            controllerOpacity.Add(sectionStart + 100, 1);
            controllerOpacity.Add(sectionEnd - 100, 1);
            controllerOpacity.Add(sectionEnd, 0);
            Channel3 controllerPosition = new();
            controllerPosition.X.Add(sectionStart, -550);
            controllerPosition.Y.Add(sectionStart, -250);
            controllerPosition.Z.Add(sectionStart, -1000);
            const double fontScale = 0.5;
            const double letterSpacing = 4 * fontScale;
            double lineWidth = 0;
            foreach (char letter in text)
            {
                if (!metrics.TryGetValue(letter, out GlyphMetric? metric) || metric is null)
                {
                    continue;
                }
                lineWidth += (metric.Advance * fontScale) + letterSpacing;
            }
            double letterX = sentencePosition.X - (lineWidth * 0.5);
            List<Node3d> glyphs = [];
            int letterIndex = 0;
            foreach (char letter in text)
            {
                if (!metrics.TryGetValue(letter, out GlyphMetric? metric) || metric is null)
                {
                    letterX += (20 * fontScale) + letterSpacing;
                    continue;
                }
                double initialX = letterX - ((metric.Advance * fontScale) / 2);
                double initialY =
                    sentencePosition.Y
                    + (metric.OffsetY * fontScale)
                    - (87 * fontScale * 0.5);
                Channel3 position = new();
                Channel<double[]> scale = VectorChannel(0.5, 0.5);
                Channel<double> rotation = ScalarChannel(0);
                Channel<double> opacity = ScalarChannel(0);
                Channel<double[]> color = VectorChannel(1, 1, 1, 1);
                position.X.Add(sectionStart + 60, initialX);
                position.Y.Add(sectionStart + 60, initialY);
                scale.Add(sectionStart + 60, [fontScale, fontScale]);
                opacity.Add(sectionStart + 60 - 100, 0);
                opacity.Add(sectionStart + 100 + 200 + 60, 1);
                int colonIndex = text.IndexOf(':') - 1;
                color.Add(
                    sectionStart,
                    Rgba(letterIndex > colonIndex ? ColorLyricsMin : ColorLyricsMax)
                );
                position.X.Add(131795, initialX);
                position.X.Add(160886, initialX + Ri(-500, 500));
                position.Y.Add(131795, initialY);
                position.Y.Add(160886, initialY + Ri(-500, 1000));
                position.Z.Add(sectionStart, -1000);
                position.Z.Add(131795, 0);
                position.Z.Add(160886, Ri(30000, 45000));
                position.Z.Add(160886 + 1000, position.Z.ValueAt(160886));
                rotation.Add(131795, 0);
                rotation.Add(160886, Ri(-720, 720));
                const double pulseDelay = 13;
                const double pulseDuration = 130;
                double[] pulseScale = [fontScale * 10, fontScale * 10];
                void Pulse(double time)
                {
                    SetHelperVector(scale, time, 0, pulseScale, pulseDuration, false);
                    SetHelperVector(color, time, 0, [1, 1, 1, 1], pulseDuration, false);
                }
                double[] pulseBases = [160886, 162022, 162476, 162704, 164522, 166340, 167476];
                foreach (double baseTime in pulseBases)
                {
                    Pulse(baseTime + pulseDelay);
                }
                for (double time = 168158; time < 174295; time += lyricsBeat)
                {
                    Pulse(time + pulseDelay);
                }
                glyphs.Add(
                    MakeSpriteNode(
                        metric.Path,
                        OsbLayer.Background,
                        new SpriteNodeOptions
                        {
                            Additive = true,
                            Origin = 4,
                            Position = position,
                            SpriteScale = scale,
                            SpriteRotation = rotation,
                            Color = color,
                            Opacity = opacity,
                        }
                    )
                );
                letterIndex++;
                letterX += (metric.Advance * fontScale) + letterSpacing;
            }
            lyricChildren.Add(
                new Node3d(
                    kind: Node3dKind.Group,
                    layer: OsbLayer.Background,
                    childrenInheritLayer: true,
                    opacity: ScalarKeys(controllerOpacity),
                    position: PositionKeys(controllerPosition),
                    rotation: [new Keyframe3(sectionStart, [0, 0, Deg(-65)])],
                    children: glyphs
                )
            );
        }

        List<Keyframe3> parentPosition = PositionKeys(
            new Channel3 { Y = parentY, Z = parentZ }
        );
        List<Keyframe3> parentRotationKeys = Vector3Keys(parentRotation);
        Camera3d camera = new(
            position:
            [
                new Keyframe3(startTime, [0, 0, 4000]),
                new Keyframe3(endTime, [0, 0, 4000]),
            ],
            nearClip: [new Keyframe1(startTime, 500)],
            nearFade: [new Keyframe1(startTime, 1000)],
            farFade: [new Keyframe1(startTime, 249500)],
            farClip: [new Keyframe1(startTime, 250000)],
            resolution: [1366, 768]
        );
        Node3d particleGroup = new(
            kind: Node3dKind.Group,
            layer: OsbLayer.Background,
            childrenInheritLayer: true,
            position: parentPosition,
            rotation: parentRotationKeys,
            children: particleChildren
        );
        StoryboardModel particleStoryboard = BakeWorld(
            [particleGroup],
            camera,
            SceneOptions(startTime, endTime, 2000, 5, 0.001)
        );
        Node3d lyricGroup = new(
            kind: Node3dKind.Group,
            layer: OsbLayer.Background,
            childrenInheritLayer: true,
            position: parentPosition,
            rotation: parentRotationKeys,
            children: lyricChildren
        );
        StoryboardModel lyricStoryboard = BakeWorld(
            [lyricGroup],
            camera,
            SceneOptions(startTime, endTime, 500, 0.5, 0.001)
        );
        return [particleStoryboard, lyricStoryboard];
    }
}
