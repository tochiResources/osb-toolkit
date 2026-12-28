package storyboard.angelic;

import static moe.tochi.osbtk.client.core.Math.floor;
import static moe.tochi.osbtk.client.core.Math.lerp;
import static moe.tochi.osbtk.client.core.Math.radians;

import java.util.ArrayList;
import java.util.List;

import examples.Examples;
import moe.tochi.osbtk.ApiException;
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
import moe.tochi.osbtk.model.LegacyAxis;
import moe.tochi.osbtk.model.Node3d;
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
 * 3D particle field for the Angelic Layer pipeline.
 *
 * <p>Recreates Storybrew's 3D particle tunnel: additive particles moving through
 * depth around a rotating parent group. The sprite tree is authored on the
 * SDK's 3D layer and node APIs, then baked through a world with a 3D camera.
 */
final class AngelicParticles3d {
    private AngelicParticles3d() {}

    static Storyboard addParticles3D(Generator generator, World world) throws Exception {
        // ## Backdrop

        generator.seed(5L);
        double startTime = 117249.0;
        double endTime = 204522.0;
        int depth = 50000;
        int count = 700;
        Layer2d layer = generator.getLayer2d("particles 3d", OsbLayer.BACKGROUND);

        Sprite2d bg =
                layer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/pixel.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        bg.move(0.0, new Vector2(320.0, 240.0));

        bg.scaleVec(
                startTime,
                new Vector2(StoryboardField.WidthWidescreen, StoryboardField.Height));

        bg.color(startTime, Color4.BLACK);
        bg.fade(startTime, startTime + 150.0, 0.0, 1.0);
        bg.fade(startTime + 150.0, endTime, 1.0, 1.0);

        Sprite2d overlay =
                layer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/highlight.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        overlay.move(0.0, new Vector2(320.0, 240.0));
        overlay.scale(startTime, 1.2);

        overlay.color(
                startTime,
                new Color4(0.06653965, 0.07356328, 0.07689026, 1.0));

        overlay.fade(startTime, startTime + 1500.0, 0.0, 0.6);
        overlay.fade(endTime, endTime + 500.0, 0.6, 0.0);

        generator.seed(5L);

        // ## World transforms

        double duration = endTime - startTime;

        List<Keyframe3> parentPosition =
                List.of(
                        new Keyframe3(
                                startTime,
                                List.of(
                                        0.0,
                                        lerp(
                                                500.0,
                                                -500.0,
                                                (startTime - startTime) / duration),
                                        -(double) depth)),

                        new Keyframe3(
                                startTime + 10000.0,
                                List.of(
                                        0.0,
                                        lerp(
                                                500.0,
                                                -500.0,
                                                (startTime + 10000.0 - startTime)
                                                        / duration),
                                        -(double) depth + 50000.0)),

                        new Keyframe3(
                                146340.0 - 500.0,
                                List.of(
                                        0.0,
                                        lerp(
                                                500.0,
                                                -500.0,
                                                (146340.0 - 500.0 - startTime)
                                                        / duration),
                                        -(double) depth + 50000.0)),

                        new Keyframe3(
                                146340.0,
                                List.of(
                                        0.0,
                                        lerp(
                                                500.0,
                                                -500.0,
                                                (146340.0 - startTime) / duration),
                                        -(double) depth + 10000.0)),

                        new Keyframe3(
                                175431.0,
                                List.of(
                                        0.0,
                                        lerp(
                                                500.0,
                                                -500.0,
                                                (175431.0 - startTime) / duration),
                                        -(double) depth + 20000.0)),

                        new Keyframe3(
                                179067.0,
                                List.of(
                                        0.0,
                                        lerp(
                                                500.0,
                                                -500.0,
                                                (179067.0 - startTime) / duration),
                                        -(depth * 2.0))),

                        new Keyframe3(
                                endTime,
                                List.of(
                                        0.0,
                                        lerp(500.0, -500.0, 1.0),
                                        depth * 10.0)));

        List<Keyframe3> parentRotation =
                List.of(
                        new Keyframe3(
                                startTime,
                                List.of(0.0, 0.0, radians(70.0))),

                        new Keyframe3(202704.0, List.of(0.0, 0.0, 0.0)),
                        new Keyframe3(
                                endTime,
                                List.of(0.0, 0.0, radians(-170.0))));

        moe.tochi.osbtk.client.runtime.Node3d parent =
                generator.createNode3d(
                        Node3dCreateOptions.builder()
                                .name("particle group")
                                .layer(OsbLayer.BACKGROUND)
                                .build());

        for (int index = 0; index < parentPosition.size() - 1; index++) {
            Keyframe3 a = parentPosition.get(index);
            Keyframe3 b = parentPosition.get(index + 1);

            parent.move(
                    a.getTime(),
                    b.getTime(),
                    new Vector3(
                            a.getValue().get(0),
                            a.getValue().get(1),
                            a.getValue().get(2)),

                    new Vector3(
                            b.getValue().get(0),
                            b.getValue().get(1),
                            b.getValue().get(2)));
        }

        for (int index = 0; index < parentRotation.size() - 1; index++) {
            Keyframe3 a = parentRotation.get(index);
            Keyframe3 b = parentRotation.get(index + 1);

            parent.rotateX(
                    a.getTime(), b.getTime(), a.getValue().get(0), b.getValue().get(0));

            parent.rotateY(
                    a.getTime(), b.getTime(), a.getValue().get(1), b.getValue().get(1));

            parent.rotateZ(
                    a.getTime(), b.getTime(), a.getValue().get(2), b.getValue().get(2));
        }

        // ## Particle batches

        Layer3d particleLayer =
                generator.getLayer3d("particles 3d", OsbLayer.BACKGROUND);

        List<moe.tochi.osbtk.model.Node3dChild> particleChildren = new ArrayList<>();

        addParticles(
                generator, particleLayer, particleChildren, startTime, endTime, -depth, depth, 1000, count);

        addParticles(
                generator, particleLayer, particleChildren, 174976.0, endTime, depth, depth * 2, 200, count);

        addParticles(
                generator, particleLayer, particleChildren, 175431.0, endTime, -(depth * 2), depth, 2000, count / 2);

        addParticles(
                generator, particleLayer, particleChildren, 184522.0, endTime, -(depth * 3), -(depth * 2), 2000, count / 2);

        addParticles(
                generator, particleLayer, particleChildren, 189976.0, endTime, -(depth * 4), -(depth * 3), 2000, count / 2);

        addParticles(
                generator, particleLayer, particleChildren, 186340.0, endTime, -(depth * 5), -(depth * 4), 2000, count / 2);

        addParticles(
                generator, particleLayer, particleChildren, 188158.0, endTime, -(depth * 6), -(depth * 5), 1000, count / 3);

        addParticles(
                generator, particleLayer, particleChildren, 189976.0, endTime, -(depth * 7), -(depth * 6), 500, count / 3);

        addParticles(
                generator, particleLayer, particleChildren, 191795.0, endTime, -(depth * 8), -(depth * 7), 200, count / 4);

        addParticles(
                generator, particleLayer, particleChildren, 193613.0, endTime, -(depth * 9), -(depth * 8), 100, count / 4);

        addParticles(
                generator, particleLayer, particleChildren, 195431.0, endTime, -(depth * 10), -(depth * 9), 50, count / 4);

        Object3d root = parent.addChildren(particleChildren);
        Node3d rootNode = Examples.asModel(root.value(), Node3d.class);
        rootNode.childrenInheritLayer(true);

        World sceneWorld =
                world.addScene(
                        new Scene()
                                .scene3d(new Scene3d(List.of(rootNode))));

        moe.tochi.osbtk.client.runtime.Camera3d camera =
                generator.createCamera3d(
                        GeneratorCamera3dCreateOptions.builder()
                                .name("particles camera")
                                .build());

        Camera3d cameraModel = (Camera3d) camera.value();

        cameraModel.position(
                List.of(
                        new Keyframe3(
                                startTime, List.of(0.0, 0.0, 4000.0)),

                        new Keyframe3(
                                endTime, List.of(0.0, 0.0, 4000.0))));

        cameraModel.nearClip(List.of(new Keyframe1(startTime, 500.0)));
        cameraModel.nearFade(List.of(new Keyframe1(startTime, 1000.0)));
        cameraModel.farFade(List.of(new Keyframe1(startTime, 249500.0)));
        cameraModel.farClip(List.of(new Keyframe1(startTime, 250000.0)));
        cameraModel.resolution(List.of(1366.0, 768.0));

        World withCamera =
                sceneWorld.addCamera(
                        new SceneCameraValue().camera3d(cameraModel));

        return withCamera.generate(
                        new BakeOptions()
                                .startTime(startTime)
                                .endTime(endTime)
                                .timeStep(2000.0)
                                .adaptiveSampling(false)
                                .tolerance2d(5.0)
                                .tolerance1d(0.001)
                                .decimals(4)
                                .multithreaded(true)
                                .depthSort(false));
    }

    private static void addParticles(
            Generator generator,
            Layer3d particleLayer,
            List<moe.tochi.osbtk.model.Node3dChild> particleChildren,
            double startTime,
            double endTime,
            int initialDepthMin,
            int initialDepthMax,
            int particlesFadeIn,
            int particleCount)
            throws ApiException {
        for (int index = 0; index < particleCount; index++) {
            double scaleValue = generator.random(0.1, 0.6);
            double endFactor = generator.randomInt(2L, 5L).getValue().doubleValue();

            List<Keyframe2> scale =
                    List.of(
                            new Keyframe2(189976.0, List.of(scaleValue, scaleValue)),
                            new Keyframe2(
                                    endTime,
                                    List.of(
                                            scaleValue * endFactor,
                                            scaleValue * endFactor)));

            double fadeEnd =
                    startTime
                            + particlesFadeIn
                            + generator
                                    .randomInt(
                                            (long) floor(particlesFadeIn / 2.0),
                                            particlesFadeIn * 4L)
                                    .getValue()
                                    .doubleValue();

            double fadeValue = generator.random(0.7, 1.0);

            List<Keyframe1> opacity =
                    List.of(
                            new Keyframe1(startTime, 0.0),
                            new Keyframe1(fadeEnd, fadeValue));

            List<Keyframe3> position =
                    List.of(
                            new Keyframe3(
                                    startTime,
                                    List.of(
                                            generator
                                                    .randomInt(-3000L, 3000L)
                                                    .getValue()
                                                    .doubleValue(),

                                            generator
                                                    .randomInt(-3000L, 3000L)
                                                    .getValue()
                                                    .doubleValue(),

                                            generator
                                                    .randomInt(
                                                            (long) initialDepthMin,
                                                            (long) initialDepthMax)
                                                    .getValue()
                                                    .doubleValue())));

            Sprite3d child =
                    particleLayer.createSprite(
                            Layer3dSpriteCreateOptions.builder()
                                    .texturePath("sb/p2.png")
                                    .origin(OsbOrigin.CENTRE.ordinal())
                                    .additive(true)
                                    .build());

            Node3d childNode = Examples.asModel(child.value(), Node3d.class);

            childNode
                    .additive(true)
                    .rotationMode(LegacyAxis.FIXED)
                    .useDistanceFade(true)
                    .position(position)
                    .spriteScale(scale)
                    .opacity(opacity);

            particleChildren.add(new moe.tochi.osbtk.model.Node3dChild(childNode));
        }
    }
}
