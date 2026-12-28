package storyboard.angelic;

import static moe.tochi.osbtk.client.core.Math.floor;
import static moe.tochi.osbtk.client.core.Math.lerp;
import static moe.tochi.osbtk.client.core.Math.radians;
import static moe.tochi.osbtk.client.core.Math.trunc;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import examples.Examples;
import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.client.GeneratorCamera3dCreateOptions;
import moe.tochi.osbtk.client.Layer2dSpriteCreateOptions;
import moe.tochi.osbtk.client.Layer3dSpriteCreateOptions;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.WorldCreateOptions;
import moe.tochi.osbtk.client.core.StoryboardField;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.Layer2d;
import moe.tochi.osbtk.client.runtime.Layer3d;
import moe.tochi.osbtk.client.runtime.Object3d;
import moe.tochi.osbtk.client.runtime.Sprite2d;
import moe.tochi.osbtk.client.runtime.Sprite3d;
import moe.tochi.osbtk.client.runtime.World;
import moe.tochi.osbtk.client.runtime.World3d;
import moe.tochi.osbtk.model.BakeOptions;
import moe.tochi.osbtk.model.Camera3d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe2;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.Keyframe4;
import moe.tochi.osbtk.model.LegacyAxis;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.Node3dChild;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.Scene3d;
import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.osb;

/**
 * 3D abstract feather tunnel for the Angelic Layer pipeline.
 *
 * <p>Recreates Storybrew's Abstract3D effect: a rotating depth-sorted tunnel of
 * feather sprites whose scales and colors pulse on the beat. The sprite tree is
 * authored on the SDK's 3D layer and node APIs, then baked through a world with
 * a 3D camera.
 */
final class AngelicAbstract3d {
    private AngelicAbstract3d() {}

    static Storyboard addAbstract3D(Generator generator, World world) throws Exception {
        // ## Backdrop

        generator.seed(1L);
        Layer2d backgroundLayer = generator.getLayer2d("abstract feathers", OsbLayer.BACKGROUND);

        Sprite2d bg =
                backgroundLayer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/pixel.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        bg.move(0.0, new Vector2(320.0, 240.0));

        bg.scaleVec(
                59067.0,
                new Vector2(StoryboardField.WidthWidescreen, StoryboardField.Height));

        bg.color(59067.0, new Color4(0.9137547, 0.9137547, 0.9137547, 1.0));
        bg.fade(117249.0, 117249.0 + 1500.0, 1.0, 0.0);

        Sprite2d depthOverlay =
                backgroundLayer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/highlight.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        depthOverlay.move(0.0, new Vector2(320.0, 240.0));
        depthOverlay.scale(59067.0, 0.6);
        depthOverlay.color(59067.0, Color4.WHITE);
        depthOverlay.fade(59067.0, 59067.0 + 1500.0, 0.0, 1.0);
        depthOverlay.fade(117249.0, 117249.0 + 50.0, 1.0, 0.0);

        generator.seed(1L);

        // ## World transforms

        double beatDuration = generator.beatDurationAt(59067.0);
        double intBeat = trunc(beatDuration);
        double startTime = 59067.0;
        double endTime = 117249.0;
        double fadeTime = 100.0;
        int baseLength = 50;
        int depth = 5000;
        int feathersCount = 30;
        double duration = endTime - startTime;

        double parentZAtPulse =
                lerp(
                        -(double) depth,
                        (double) depth,
                        (103158.0 - startTime) / duration);

        List<Keyframe3> parentPosition =
                List.of(
                        new Keyframe3(startTime, List.of(0.0, 0.0, -(double) depth)),
                        new Keyframe3(endTime, List.of(0.0, 0.0, (double) depth)),
                        new Keyframe3(103158.0, List.of(0.0, 0.0, parentZAtPulse)),
                        new Keyframe3(103316.0, List.of(0.0, 0.0, -1000.0)),
                        new Keyframe3(117022.0, List.of(0.0, 0.0, -1000.0)));

        List<Keyframe3> parentRotation =
                List.of(
                        new Keyframe3(
                                startTime,
                                List.of(radians(-5.0), radians(-5.0), 0.0)),

                        new Keyframe3(
                                73613.0,
                                List.of(radians(-5.0), radians(-5.0), 0.0)),

                        new Keyframe3(
                                73771.0,
                                List.of(radians(10.0), radians(5.0), 0.0)),

                        new Keyframe3(88158.0, List.of(radians(10.0), 0.0, 0.0)),
                        new Keyframe3(95438.0, List.of(radians(10.0), 0.0, 0.0)),
                        new Keyframe3(103158.0, List.of(0.0, radians(5.0), 0.0)),
                        new Keyframe3(103316.0, List.of(0.0, radians(5.0), 0.0)),
                        new Keyframe3(117022.0, List.of(0.0, 0.0, 0.0)),
                        new Keyframe3(117040.0, List.of(0.0, 0.0, 0.0)),
                        new Keyframe3(
                                endTime,
                                List.of(radians(-5.0), radians(-5.0), 0.0)),

                        new Keyframe3(
                                endTime + 18.0,
                                List.of(radians(5.0), radians(5.0), 0.0)));

        moe.tochi.osbtk.client.runtime.Node3d parent =
                generator.createNode3d(
                        Node3dCreateOptions.builder()
                                .name("parent")
                                .layer(OsbLayer.BACKGROUND)
                                .build());

        for (int index = 0; index < parentPosition.size() - 1; index++) {
            Keyframe3 a = parentPosition.get(index);
            Keyframe3 b = parentPosition.get(index + 1);

            parent.move(
                    a.getTime(),
                    b.getTime(),
                    new Vector3(a.getValue().get(0), a.getValue().get(1), a.getValue().get(2)),
                    new Vector3(b.getValue().get(0), b.getValue().get(1), b.getValue().get(2)));
        }

        for (int index = 0; index < parentRotation.size() - 1; index++) {
            Keyframe3 a = parentRotation.get(index);
            Keyframe3 b = parentRotation.get(index + 1);
            parent.rotateX(a.getTime(), b.getTime(), a.getValue().get(0), b.getValue().get(0));
            parent.rotateY(a.getTime(), b.getTime(), a.getValue().get(1), b.getValue().get(1));
            parent.rotateZ(a.getTime(), b.getTime(), a.getValue().get(2), b.getValue().get(2));
        }

        // ## Feather tunnel objects

        Layer3d objects = generator.getLayer3d("abstract feathers", OsbLayer.BACKGROUND);
        List<Node3dChild> children = new ArrayList<>();

        for (int object = 0; object < 30; object++) {
            double delay =
                    generator
                            .randomInt(0L, (long) floor(duration / 2.0))
                            .getValue();

            int rand1x = generator.randomInt(-100L, 0L).getValue().intValue();
            int rand1y = generator.randomInt(-200L, 200L).getValue().intValue();
            int rand2x = generator.randomInt(0L, 200L).getValue().intValue();
            int rand2y = generator.randomInt(-200L, 200L).getValue().intValue();
            int rand3x = generator.randomInt(-200L, -100L).getValue().intValue();
            int rand3y = generator.randomInt(-200L, 200L).getValue().intValue();
            generator.randomInt(1L, 3L);

            int length = generator.randomInt(
                    baseLength - 200L, baseLength + 200L).getValue().intValue();

            int startPosX = generator.randomInt(-300L, 300L).getValue().intValue();
            int startPosY = generator.randomInt(-300L, 300L).getValue().intValue();

            int startPositionZ = generator.randomInt(
                    (long) -depth, (long) depth).getValue().intValue();

            int finalFeatherCount =
                    feathersCount
                            + generator
                                    .randomInt(
                                            -(feathersCount / 2L),
                                            feathersCount / 2L)
                                    .getValue()
                                    .intValue();

            for (int index = 0; index < finalFeatherCount; index++) {
                String path =
                        "sb/feather/feather"
                                + generator.randomInt(2L, 4L).getValue()
                                + ".png";

                double sTime = delay + startTime + fadeTime * index;
                long colorNum = generator.randomInt(0L, 2L).getValue();

                Color4 featherColor =
                        colorNum > 0
                                ? new Color4(0.21321559, 0.2646741, 0.28693986, 1.0)
                                : Color4.BLACK;

                double delta = index / (double) (feathersCount - 1);

                List<Keyframe3> position =
                        List.of(
                                new Keyframe3(
                                        sTime,
                                        List.of(
                                                startPosX
                                                        + (delta < 0.5
                                                                ? lerp(
                                                                        (double) rand1x,
                                                                        (double) rand2x,
                                                                        delta * 2.0)
                                                                : lerp(
                                                                        (double) rand2x,
                                                                        (double) rand3x,
                                                                        delta * 2.0 - 1.0)),

                                                startPosY
                                                        + (delta < 0.5
                                                                ? lerp(
                                                                        (double) rand1y,
                                                                        (double) rand2y,
                                                                        delta * 2.0)
                                                                : lerp(
                                                                        (double) rand2y,
                                                                        (double) rand3y,
                                                                        delta * 2.0 - 1.0)),

                                                startPositionZ
                                                        + index * (double) length)));

                List<Keyframe1> opacity =
                        List.of(
                                new Keyframe1(sTime, 0.0),
                                new Keyframe1(sTime + fadeTime, 1.0));

                List<Keyframe1> rotation =
                        List.of(
                                new Keyframe1(
                                        startTime,
                                        generator
                                                .randomInt(-1L, 1L)
                                                .getValue()
                                                .doubleValue()),

                                new Keyframe1(
                                        endTime,
                                        generator
                                                .randomInt(-1L, 1L)
                                                .getValue()
                                                .doubleValue()));

                double startScale =
                        index % 2 == 0
                                ? -(double)
                                        (float)
                                                generator.random(0.05, 0.5)
                                : (double)
                                        (float)
                                                generator.random(0.05, 0.5);

                double endScale =
                        index % 2 == 0
                                ? -(double)
                                        (float)
                                                generator.random(0.05, 0.5)
                                : (double)
                                        (float)
                                                generator.random(0.05, 0.5);

                double pulseBase =
                        lerp(
                                startScale,
                                endScale,
                                (73158.0 - startTime) / duration);

                double resetDuration = 50.0 + 20.0 * index;
                List<Keyframe2> scale = new ArrayList<>();

                scale.add(
                        new Keyframe2(
                                startTime, List.of(startScale, startScale)));

                scale.add(
                        new Keyframe2(endTime, List.of(endScale, endScale)));

                scale.add(
                        new Keyframe2(
                                73158.0, List.of(pulseBase, pulseBase)));

                scale.add(
                        new Keyframe2(
                                73176.0,
                                List.of(
                                        (double) (float) generator.random(0.5, 2.0),
                                        (double) (float) generator.random(0.5, 2.0))));

                scale.add(
                        new Keyframe2(
                                73176.0 + resetDuration,
                                List.of(pulseBase, pulseBase)));

                List<Keyframe4> color =
                        List.of(
                                new Keyframe4(
                                        0.0,
                                        List.of(
                                                featherColor.getR(),
                                                featherColor.getG(),
                                                featherColor.getB(),
                                                featherColor.getA())),

                                new Keyframe4(
                                        73158.0,
                                        List.of(
                                                featherColor.getR(),
                                                featherColor.getG(),
                                                featherColor.getB(),
                                                featherColor.getA())),

                                new Keyframe4(
                                        73176.0,
                                        List.of(0.2549, 0.4118, 0.8824, 1.0)),

                                new Keyframe4(
                                        73176.0 + resetDuration,
                                        List.of(
                                                featherColor.getR(),
                                                featherColor.getG(),
                                                featherColor.getB(),
                                                featherColor.getA())));

                if (index >= generator.randomInt(0L, (long) finalFeatherCount).getValue()) {
                    double pulseReset = trunc(beatDuration / 8.0);

                    for (double time = startTime; time < endTime; time += intBeat) {
                        if (time >= 88158.0) {
                            continue;
                        }

                        if (time >= 73045.0 && time < 73499.0) {
                            continue;
                        }

                        double base =
                                lerp(
                                        startScale,
                                        endScale,
                                        (time - startTime) / duration);

                        scale.add(
                                new Keyframe2(
                                        time, List.of(base, base)));

                        scale.add(
                                new Keyframe2(
                                        time + 18.0,
                                        List.of(base + 0.03, base + 0.03)));

                        scale.add(
                                new Keyframe2(
                                        time + 18.0 + pulseReset,
                                        List.of(base, base)));
                    }
                }

                scale.sort(Comparator.comparingDouble(Keyframe2::getTime));

                Sprite3d child =
                        objects.createSprite(
                                Layer3dSpriteCreateOptions.builder()
                                        .texturePath(path)
                                        .origin(OsbOrigin.CENTRE.ordinal())
                                        .build());

                Node3d childNode = Examples.asModel(child.value(), Node3d.class);

                childNode
                        .additive(false)
                        .rotationMode(LegacyAxis.UNIT_X)
                        .useDistanceFade(true)
                        .position(position)
                        .spriteScale(scale)
                        .spriteRotation(rotation)
                        .color(color)
                        .opacity(opacity);

                children.add(new Node3dChild(childNode));
            }
        }

        Object3d root = parent.addChildren(children);
        Node3d rootNode = Examples.asModel(root.value(), Node3d.class);
        rootNode.childrenInheritLayer(true);

        World sceneWorld =
                world.addScene(
                        new Scene()
                                .scene3d(new Scene3d(List.of(rootNode))));

        moe.tochi.osbtk.client.runtime.Camera3d camera =
                generator.createCamera3d(
                        GeneratorCamera3dCreateOptions.builder()
                                .name("abstract feathers camera")
                                .build());

        Camera3d cameraModel = (Camera3d) camera.value();

        cameraModel.position(
                List.of(
                        new Keyframe3(
                                startTime, List.of(0.0, 0.0, 4000.0)),

                        new Keyframe3(
                                endTime, List.of(0.0, 0.0, 4000.0))));

        cameraModel.nearClip(List.of(new Keyframe1(startTime, 1000.0)));
        cameraModel.nearFade(List.of(new Keyframe1(startTime, 3000.0)));
        cameraModel.farFade(List.of(new Keyframe1(startTime, 700000.0)));
        cameraModel.farClip(List.of(new Keyframe1(startTime, 800000.0)));
        cameraModel.resolution(List.of(1366.0, 768.0));

        World withCamera =
                sceneWorld.addCamera(
                        new SceneCameraValue().camera3d(cameraModel));

        return withCamera.generate(
                        new BakeOptions()
                                .startTime(startTime)
                                .endTime(endTime)
                                .timeStep(500.0)
                                .adaptiveSampling(false)
                                .tolerance2d(5.0)
                                .tolerance1d(0.001)
                                .decimals(4)
                                .multithreaded(true)
                                .depthSort(false));
    }
}
