package shared;

import static shared.AngelicCore.BEAT;
import static shared.AngelicCore.BEIGE;
import static shared.AngelicCore.BLACK;
import static shared.AngelicCore.FEATHER1;
import static shared.AngelicCore.HEIGHT;
import static shared.AngelicCore.INT_BEAT;
import static shared.AngelicCore.ROYAL_BLUE;
import static shared.AngelicCore.WIDTH;
import static shared.AngelicCore.channel3;
import static shared.AngelicCore.colorKeys;
import static shared.AngelicCore.deg;
import static shared.AngelicCore.lerp;
import static shared.AngelicCore.positionKeys;
import static shared.AngelicCore.ri;
import static shared.AngelicCore.rnd;
import static shared.AngelicCore.rndf;
import static shared.AngelicCore.rgba;
import static shared.AngelicCore.scalarKeys;
import static shared.AngelicCore.seedRng;
import static shared.AngelicCore.setHelperScalar;
import static shared.AngelicCore.setHelperVector;
import static shared.AngelicCore.toColor4;
import static shared.AngelicCore.vec;
import static shared.AngelicCore.vector2Keys;
import static shared.AngelicCore.vector3Keys;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.Layer;
import moe.tochi.osbtk.client.runtime.Sprite;
import moe.tochi.osbtk.model.BakeOptions;
import moe.tochi.osbtk.model.Camera3d;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.LegacyAxis;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.Node3dKind;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.StoryboardLayer;
import moe.tochi.osbtk.model.StoryboardSample;
import moe.tochi.osbtk.model.StoryboardSprite;
import moe.tochi.osbtk.osb;

/** 3D scene helpers, abstract feather tunnel and shared bake plumbing. */
final class AngelicScene3d {
    private AngelicScene3d() {}

    static Storyboard combineStoryboards(List<Storyboard> parts) {
        OsbLayer[] order = {
            OsbLayer.BACKGROUND,
            OsbLayer.FAIL,
            OsbLayer.PASS,
            OsbLayer.FOREGROUND,
            OsbLayer.OVERLAY,
        };
        List<List<StoryboardSprite>> sprites = new ArrayList<>();
        List<List<StoryboardSample>> samples = new ArrayList<>();
        for (int index = 0; index < order.length; index++) {
            sprites.add(new ArrayList<>());
            samples.add(new ArrayList<>());
        }
        for (Storyboard part : parts) {
            for (StoryboardLayer layer : part.getLayers()) {
                int targetIndex = indexOfLayer(order, layer.getOsbLayer());
                if (targetIndex < 0) {
                    continue;
                }
                sprites.get(targetIndex).addAll(layer.getSprites());
                samples.get(targetIndex).addAll(layer.getSamples());
            }
        }
        List<StoryboardLayer> layers = new ArrayList<>();
        for (int index = 0; index < order.length; index++) {
            OsbLayer osbLayer = order[index];
            layers.add(
                    new StoryboardLayer(
                            osbLayer.getValue(),
                            osbLayer,
                            false,
                            samples.get(index),
                            sprites.get(index)));
        }
        return new Storyboard(layers);
    }

    private static int indexOfLayer(OsbLayer[] order, OsbLayer target) {
        for (int index = 0; index < order.length; index++) {
            if (order[index] == target) {
                return index;
            }
        }
        return -1;
    }

    static Node3d makeSpriteNode(
            String path,
            OsbLayer layer,
            boolean additive,
            LegacyAxis rotationMode,
            int origin,
            AngelicCore.Channel3 position,
            AngelicCore.Channel<double[]> spriteScale,
            AngelicCore.Channel<Double> spriteRotation,
            AngelicCore.Channel<double[]> color,
            AngelicCore.Channel<Double> opacity,
            List<Node3d> children) {
        Node3d node =
                new Node3d()
                        .sprite(path)
                        .origin(origin)
                        .layer(layer)
                        .additive(additive)
                        .rotationMode(rotationMode)
                        .useDistanceFade(true);
        if (position != null) {
            node.position(positionKeys(position));
        }
        if (spriteScale != null) {
            node.spriteScale(vector2Keys(spriteScale));
        }
        if (spriteRotation != null) {
            node.spriteRotation(scalarKeys(spriteRotation));
        }
        if (color != null) {
            node.color(colorKeys(color));
        }
        if (opacity != null) {
            node.opacity(scalarKeys(opacity));
        }
        if (children != null) {
            node.children(children);
        }
        return node;
    }

    static Map<String, Object> cameraWorld(
            List<Node3d> nodes, BakeOptions options, Camera3d camera) {
        Map<String, Object> world = new LinkedHashMap<>();
        world.put("nodes", nodes);
        world.put("camera", camera);
        world.put("options", options);
        return world;
    }

    static Storyboard bakeWorld(Map<String, Object> world) throws Exception {
        return osb.Helpers.bakeWorld(world, Map.of());
    }

    static BakeOptions sceneOptions(
            double startTime,
            double endTime,
            double timeStep,
            double tolerance2d,
            double tolerance1d) {
        return new BakeOptions()
                .startTime(startTime)
                .endTime(endTime)
                .timeStep(timeStep)
                .adaptiveSampling(false)
                .tolerance2d(tolerance2d)
                .tolerance1d(tolerance1d)
                .decimals(4)
                .multithreaded(true)
                .depthSort(false);
    }

    static void setRotation(
            AngelicCore.Channel<double[]> channel,
            double time,
            double commandDuration,
            double pitch,
            double yaw,
            double roll) {
        // The source effect's pitch/yaw/roll order maps to [roll, yaw, pitch] in the
        // scene node's [x, y, z] Euler channels.
        setHelperVector(channel, time, commandDuration, new double[] {roll, yaw, pitch}, 0.0, false);
    }

    /** Authors the 3D abstract feather tunnel. */
    static Storyboard authorAbstract3D(Generator generator) throws Exception {
        seedRng(1);
        Layer backgroundLayer = generator.getLayer("abstract feathers", OsbLayer.BACKGROUND);
        Sprite bg =
                backgroundLayer.createSprite("sb/pixel.png", OsbOrigin.CENTRE, vec(320.0, 240.0));
        bg.scaleVec(59067.0, vec(WIDTH, HEIGHT));
        bg.color(59067.0, toColor4(BEIGE));
        bg.fade(117249.0, 117249.0 + 1500.0, 1.0, 0.0);
        Sprite depthOverlay =
                backgroundLayer.createSprite(
                        "sb/highlight.png", OsbOrigin.CENTRE, vec(320.0, 240.0));
        depthOverlay.scale(59067.0, 0.6);
        depthOverlay.color(59067.0, toColor4(AngelicCore.WHITE));
        depthOverlay.fade(59067.0, 59067.0 + 1500.0, 0.0, 1.0);
        depthOverlay.fade(117249.0, 117249.0 + 50.0, 1.0, 0.0);

        double startTime = 59067.0;
        double endTime = 117249.0;
        double fadeTime = 100.0;
        int baseLength = 50;
        int depth = 5000;
        int feathersCount = 30;
        double duration = endTime - startTime;
        AngelicCore.Channel3 parentPosition = channel3();
        AngelicCore.Channel<double[]> parentRotation =
                new AngelicCore.Channel<>(new double[] {0.0, 0.0, 0.0});
        parentPosition.z.add(startTime, -(double) depth);
        parentPosition.z.add(endTime, (double) depth);
        setRotation(parentRotation, startTime, 0.0, 0.0, deg(-5.0), deg(-5.0));
        setRotation(parentRotation, endTime, 0.0, 0.0, deg(5.0), deg(5.0));
        setRotation(parentRotation, 73613.0, 150.0, 0.0, deg(5.0), deg(10.0));
        setRotation(
                parentRotation,
                88158.0,
                AngelicCore.trunc(BEAT * 16.0),
                0.0,
                0.0,
                deg(10.0));
        setRotation(parentRotation, 103158.0, 150.0, 0.0, deg(5.0), 0.0);
        setHelperScalar(parentPosition.z, 103158.0, 150.0, -1000.0);
        setRotation(parentRotation, 117022.0, 0.0, 0.0, 0.0, 0.0);
        parentPosition.z.add(117022.0, -1000.0);

        List<Node3d> children = new ArrayList<>();
        for (int object = 0; object < 30; object++) {
            int delay = ri(0, (int) Math.floor(duration / 2.0));
            int rand1x = ri(-100, 0);
            int rand1y = ri(-200, 200);
            int rand2x = ri(0, 200);
            int rand2y = ri(-200, 200);
            int rand3x = ri(-200, -100);
            int rand3y = ri(-200, 200);
            ri(1, 3);
            int length = ri(baseLength - 200, baseLength + 200);
            int startPosX = ri(-300, 300);
            int startPosY = ri(-300, 300);
            int startPositionZ = ri(-depth, depth);
            int finalFeatherCount =
                    feathersCount + ri(-(feathersCount / 2), feathersCount / 2);
            for (int index = 0; index < finalFeatherCount; index++) {
                String path = "sb/feather/feather" + ri(2, 4) + ".png";
                double sTime = delay + startTime + fadeTime * index;
                int colorNum = ri(0, 2);
                AngelicCore.Channel3 position = channel3();
                AngelicCore.Channel<double[]> scale =
                        new AngelicCore.Channel<>(new double[] {0.6, 0.6});
                AngelicCore.Channel<double[]> color =
                        new AngelicCore.Channel<>(new double[] {1.0, 1.0, 1.0, 1.0});
                AngelicCore.Channel<Double> opacity = new AngelicCore.Channel<>(0.0);
                AngelicCore.Channel<Double> rotation = new AngelicCore.Channel<>(0.0);
                color.add(0.0, rgba(colorNum > 0 ? FEATHER1 : BLACK));
                opacity.add(sTime, 0.0);
                opacity.add(sTime + fadeTime, 1.0);
                position.z.add(sTime, startPositionZ + index * (double) length);
                double delta = index / (double) (feathersCount - 1);
                position.x.add(
                        sTime,
                        startPosX
                                + (delta < 0.5
                                        ? lerp(rand1x, rand2x, delta * 2.0)
                                        : lerp(rand2x, rand3x, delta * 2.0 - 1.0)));
                position.y.add(
                        sTime,
                        startPosY
                                + (delta < 0.5
                                        ? lerp(rand1y, rand2y, delta * 2.0)
                                        : lerp(rand2y, rand3y, delta * 2.0 - 1.0)));
                rotation.add(startTime, (double) ri(-1, 1));
                rotation.add(endTime, (double) ri(-1, 1));
                double startScale =
                        index % 2 == 0 ? -rndf(0.05, 0.5) : rndf(0.05, 0.5);
                scale.add(startTime, new double[] {startScale, startScale});
                double endScale =
                        index % 2 == 0 ? -rndf(0.05, 0.5) : rndf(0.05, 0.5);
                scale.add(endTime, new double[] {endScale, endScale});
                double helperScaleX = rndf(0.5, 2.0);
                double helperScaleY = rndf(0.5, 2.0);
                setHelperVector(
                        scale,
                        73158.0,
                        0.0,
                        new double[] {helperScaleX, helperScaleY},
                        50.0 + 20.0 * index,
                        false);
                setHelperVector(
                        color,
                        73158.0,
                        0.0,
                        new double[] {
                            ROYAL_BLUE.r(), ROYAL_BLUE.g(), ROYAL_BLUE.b(), 1.0
                        },
                        50.0 + 20.0 * index,
                        false);
                if (index >= ri(0, finalFeatherCount)) {
                    for (double time = startTime; time < endTime; time += INT_BEAT) {
                        if (time >= 88158.0) {
                            continue;
                        }
                        if (time >= 73045.0 && time < 73499.0) {
                            continue;
                        }
                        double[] last = scale.valueAt(time - 10.0);
                        setHelperVector(
                                scale,
                                time,
                                0.0,
                                new double[] {last[0] + 0.03, last[1] + 0.03},
                                AngelicCore.trunc(BEAT / 8.0),
                                false);
                    }
                }
                children.add(
                        makeSpriteNode(
                                path,
                                OsbLayer.BACKGROUND,
                                false,
                                LegacyAxis.UNIT_X,
                                4,
                                position,
                                scale,
                                rotation,
                                color,
                                opacity,
                                null));
            }
        }
        Node3d group =
                new Node3d()
                        .kind(Node3dKind.GROUP)
                        .layer(OsbLayer.BACKGROUND)
                        .childrenInheritLayer(true)
                        .position(positionKeys(parentPosition))
                        .rotation(vector3Keys(parentRotation))
                        .children(children);
        Camera3d camera =
                new Camera3d()
                        .position(
                                List.of(
                                        new Keyframe3(
                                                startTime, List.of(0.0, 0.0, 4000.0)),
                                        new Keyframe3(
                                                endTime, List.of(0.0, 0.0, 4000.0))))
                        .nearClip(List.of(new Keyframe1(startTime, 1000.0)))
                        .nearFade(List.of(new Keyframe1(startTime, 3000.0)))
                        .farFade(List.of(new Keyframe1(startTime, 700000.0)))
                        .farClip(List.of(new Keyframe1(startTime, 800000.0)))
                        .resolution(List.of(1366.0, 768.0));
        return bakeWorld(
                cameraWorld(
                        List.of(group),
                        sceneOptions(startTime, endTime, 500.0, 5.0, 0.001),
                        camera));
    }
}
