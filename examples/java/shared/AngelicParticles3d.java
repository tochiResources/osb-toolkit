package shared;

import static shared.AngelicCore.BLACK;
import static shared.AngelicCore.HEIGHT;
import static shared.AngelicCore.INT_BEAT;
import static shared.AngelicCore.LYRICS_MAX;
import static shared.AngelicCore.LYRICS_MIN;
import static shared.AngelicCore.WIDTH;
import static shared.AngelicCore.channel3;
import static shared.AngelicCore.deg;
import static shared.AngelicCore.positionKeys;
import static shared.AngelicCore.ri;
import static shared.AngelicCore.rnd;
import static shared.AngelicCore.rgba;
import static shared.AngelicCore.scalarKeys;
import static shared.AngelicCore.seedRng;
import static shared.AngelicCore.setHelperVector;
import static shared.AngelicCore.toColor4;
import static shared.AngelicCore.vec;
import static shared.AngelicCore.vector3Keys;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.Layer;
import moe.tochi.osbtk.client.runtime.Sprite;
import moe.tochi.osbtk.model.Camera3d;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.LegacyAxis;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.Node3dKind;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Storyboard;

/** 3D particle field and floating credits lyrics. */
final class AngelicParticles3d {
    private AngelicParticles3d() {}

    private record Sentence(String text, double x, double y) {}

    private static void pulseGlyph(
            AngelicCore.Channel<double[]> scale,
            AngelicCore.Channel<double[]> color,
            double time,
            double[] pulseScale,
            double pulseDuration) {
        setHelperVector(scale, time, 0.0, pulseScale, pulseDuration, false);
        setHelperVector(color, time, 0.0, new double[] {1.0, 1.0, 1.0, 1.0}, pulseDuration, false);
    }

    private static void addParticles(
            List<Node3d> particleChildren,
            double start,
            double endTime,
            int initialDepthMin,
            int initialDepthMax,
            int particlesFadeIn,
            int particleCount) {
        for (int index = 0; index < particleCount; index++) {
            double scaleValue = rnd(0.1, 0.6);
            AngelicCore.Channel<double[]> scale =
                    new AngelicCore.Channel<>(
                            new double[] {scaleValue, scaleValue});
            scale.add(189976.0, new double[] {scaleValue, scaleValue});
            int endFactor = ri(2, 5);
            scale.add(
                    endTime,
                    new double[] {
                        scaleValue * endFactor, scaleValue * endFactor
                    });
            AngelicCore.Channel<Double> opacity = new AngelicCore.Channel<>(0.0);
            opacity.add(start, 0.0);
            double fadeEnd =
                    start
                            + particlesFadeIn
                            + ri(particlesFadeIn / 2, particlesFadeIn * 4);
            double fadeValue = rnd(0.7, 1.0);
            opacity.add(fadeEnd, fadeValue);
            AngelicCore.Channel3 position = channel3();
            position.x.add(start, (double) ri(-3000, 3000));
            position.y.add(start, (double) ri(-3000, 3000));
            position.z.add(start, (double) ri(initialDepthMin, initialDepthMax));
            particleChildren.add(
                    AngelicScene3d.makeSpriteNode(
                            "sb/p2.png",
                            OsbLayer.BACKGROUND,
                            true,
                            LegacyAxis.FIXED,
                            4,
                            position,
                            scale,
                            null,
                            null,
                            opacity,
                            null));
        }
    }

    /** Authors the 3D particle field and the floating credits lyrics. */
    static Storyboard[] authorParticles3D(Generator generator) throws Exception {
        seedRng(5);
        double startTime = 117249.0;
        double endTime = 204522.0;
        int depth = 50000;
        int count = 700;
        Layer layer = generator.getLayer("particles 3d", OsbLayer.BACKGROUND);
        Sprite bg =
                layer.createSprite("sb/pixel.png", OsbOrigin.CENTRE, vec(320.0, 240.0));
        bg.scaleVec(startTime, vec(WIDTH, HEIGHT));
        bg.color(startTime, toColor4(BLACK));
        bg.fade(startTime, startTime + 150.0, 0.0, 1.0);
        bg.fade(startTime + 150.0, endTime, 1.0, 1.0);
        Sprite overlay =
                layer.createSprite("sb/highlight.png", OsbOrigin.CENTRE, vec(320.0, 240.0));
        overlay.scale(startTime, 1.2);
        overlay.color(
                startTime,
                new AngelicCore.Color(0.06653965, 0.07356328, 0.07689026, 1.0).toColor4());
        overlay.fade(startTime, startTime + 1500.0, 0.0, 0.6);
        overlay.fade(endTime, endTime + 500.0, 0.6, 0.0);

        AngelicCore.Channel<Double> parentZ = new AngelicCore.Channel<>(0.0);
        AngelicCore.Channel<Double> parentY = new AngelicCore.Channel<>(0.0);
        AngelicCore.Channel<double[]> parentRotation =
                new AngelicCore.Channel<>(new double[] {0.0, 0.0, 0.0});
        parentZ.add(startTime, -(double) depth);
        parentZ.add(startTime + 10000.0, -depth + 50000.0);
        parentZ.add(146340.0 - 500.0, -depth + 50000.0);
        parentZ.add(146340.0, -depth + 10000.0);
        parentZ.add(175431.0, -depth + 20000.0);
        parentZ.add(
                175431.0 + (179067.0 - 175431.0), -(depth * 2.0));
        parentZ.add(endTime, depth * 10.0);
        parentY.add(startTime, 500.0);
        parentY.add(endTime, -500.0);
        parentRotation.add(startTime, new double[] {0.0, 0.0, deg(70.0)});
        parentRotation.add(202704.0, new double[] {0.0, 0.0, 0.0});
        parentRotation.add(endTime, new double[] {0.0, 0.0, deg(-170.0)});
        List<Node3d> particleChildren = new ArrayList<>();
        List<Node3d> lyricChildren = new ArrayList<>();

        addParticles(particleChildren, startTime, endTime, -depth, depth, 1000, count);
        addParticles(particleChildren, 174976.0, endTime, depth, depth * 2, 200, count);
        addParticles(particleChildren, 175431.0, endTime, -(depth * 2), depth, 2000, count / 2);
        addParticles(
                particleChildren, 184522.0, endTime, -(depth * 3), -(depth * 2), 2000, count / 2);
        addParticles(
                particleChildren, 189976.0, endTime, -(depth * 4), -(depth * 3), 2000, count / 2);
        addParticles(
                particleChildren, 186340.0, endTime, -(depth * 5), -(depth * 4), 2000, count / 2);
        addParticles(
                particleChildren, 188158.0, endTime, -(depth * 6), -(depth * 5), 1000, count / 3);
        addParticles(
                particleChildren, 189976.0, endTime, -(depth * 7), -(depth * 6), 500, count / 3);
        addParticles(
                particleChildren, 191795.0, endTime, -(depth * 8), -(depth * 7), 200, count / 4);
        addParticles(
                particleChildren, 193613.0, endTime, -(depth * 9), -(depth * 8), 100, count / 4);
        addParticles(
                particleChildren, 195431.0, endTime, -(depth * 10), -(depth * 9), 50, count / 4);

        // Lyrics
        double sectionStart = 117249.0;
        double sectionEnd = 204522.0;
        double lyricsBeat = INT_BEAT;
        Map<String, AngelicBeatmap.GlyphMetric> metrics = AngelicBeatmap.glyphMetrics();
        List<Sentence> sentences =
                List.of(
                        new Sentence("beatmap : lince cosmico", 0.0, 0.0),
                        new Sentence("storyboard : tochiii", 0.0, 100.0),
                        new Sentence("hitsounds : ttmnzk", 0.0, 200.0));
        for (Sentence sentence : sentences) {
            AngelicCore.Channel<Double> controllerOpacity =
                    new AngelicCore.Channel<>(0.0);
            controllerOpacity.add(sectionStart, 0.0);
            controllerOpacity.add(sectionStart + 100.0, 1.0);
            controllerOpacity.add(sectionEnd - 100.0, 1.0);
            controllerOpacity.add(sectionEnd, 0.0);
            AngelicCore.Channel3 controllerPosition = channel3();
            controllerPosition.x.add(sectionStart, -550.0);
            controllerPosition.y.add(sectionStart, -250.0);
            controllerPosition.z.add(sectionStart, -1000.0);
            double fontScale = 0.5;
            double letterSpacing = 4.0 * fontScale;
            double lineWidth = 0.0;
            for (int index = 0; index < sentence.text().length(); index++) {
                String letter = String.valueOf(sentence.text().charAt(index));
                AngelicBeatmap.GlyphMetric metric = metrics.get(letter);
                if (metric == null) {
                    continue;
                }
                lineWidth += metric.advance() * fontScale + letterSpacing;
            }
            double letterX = sentence.x() - lineWidth * 0.5;
            List<Node3d> glyphs = new ArrayList<>();
            int letterIndex = 0;
            for (int index = 0; index < sentence.text().length(); index++) {
                String letter = String.valueOf(sentence.text().charAt(index));
                AngelicBeatmap.GlyphMetric metric = metrics.get(letter);
                if (metric == null) {
                    letterX += 20.0 * fontScale + letterSpacing;
                    continue;
                }
                double initialX = letterX - (metric.advance() * fontScale) / 2.0;
                double initialY =
                        sentence.y()
                                + metric.offsetY() * fontScale
                                - 87.0 * fontScale * 0.5;
                AngelicCore.Channel3 position = channel3();
                AngelicCore.Channel<double[]> scale =
                        new AngelicCore.Channel<>(new double[] {0.5, 0.5});
                AngelicCore.Channel<Double> rotation = new AngelicCore.Channel<>(0.0);
                AngelicCore.Channel<Double> opacity = new AngelicCore.Channel<>(0.0);
                AngelicCore.Channel<double[]> color =
                        new AngelicCore.Channel<>(new double[] {1.0, 1.0, 1.0, 1.0});
                position.x.add(sectionStart + 60.0, initialX);
                position.y.add(sectionStart + 60.0, initialY);
                scale.add(
                        sectionStart + 60.0,
                        new double[] {fontScale, fontScale});
                opacity.add(sectionStart + 60.0 - 100.0, 0.0);
                opacity.add(sectionStart + 100.0 + 200.0 + 60.0, 1.0);
                int colonIndex = sentence.text().indexOf(':') - 1;
                color.add(
                        sectionStart,
                        rgba(letterIndex > colonIndex ? LYRICS_MIN : LYRICS_MAX));
                position.x.add(131795.0, initialX);
                position.x.add(160886.0, initialX + ri(-500, 500));
                position.y.add(131795.0, initialY);
                position.y.add(160886.0, initialY + ri(-500, 1000));
                position.z.add(sectionStart, -1000.0);
                position.z.add(131795.0, 0.0);
                position.z.add(160886.0, (double) ri(30000, 45000));
                position.z.add(160886.0 + 1000.0, position.z.valueAt(160886.0));
                rotation.add(131795.0, 0.0);
                rotation.add(160886.0, (double) ri(-720, 720));
                double pulseDelay = 13.0;
                double pulseDuration = 130.0;
                double[] pulseScale = {fontScale * 10.0, fontScale * 10.0};
                double[] pulseBases = {
                    160886.0, 162022.0, 162476.0, 162704.0, 164522.0, 166340.0, 167476.0
                };
                for (double base : pulseBases) {
                    pulseGlyph(
                            scale,
                            color,
                            base + pulseDelay,
                            pulseScale,
                            pulseDuration);
                }
                for (double time = 168158.0; time < 174295.0; time += lyricsBeat) {
                    pulseGlyph(
                            scale,
                            color,
                            time + pulseDelay,
                            pulseScale,
                            pulseDuration);
                }
                glyphs.add(
                        AngelicScene3d.makeSpriteNode(
                                metric.path(),
                                OsbLayer.BACKGROUND,
                                true,
                                LegacyAxis.UNIT_X,
                                4,
                                position,
                                scale,
                                rotation,
                                color,
                                opacity,
                                null));
                letterIndex++;
                letterX += metric.advance() * fontScale + letterSpacing;
            }
            lyricChildren.add(
                    new Node3d()
                            .kind(Node3dKind.GROUP)
                            .layer(OsbLayer.BACKGROUND)
                            .childrenInheritLayer(true)
                            .opacity(scalarKeys(controllerOpacity))
                            .position(positionKeys(controllerPosition))
                            .rotation(
                                    List.of(
                                            new Keyframe3(
                                                    sectionStart,
                                                    List.of(0.0, 0.0, deg(-65.0)))))
                            .children(glyphs));
        }

        AngelicCore.Channel3 parentPosition =
                new AngelicCore.Channel3(
                        new AngelicCore.Channel<>(0.0), parentY, parentZ);
        List<Keyframe3> parentPositionKeys = positionKeys(parentPosition);
        List<Keyframe3> parentRotationKeys = vector3Keys(parentRotation);
        Camera3d camera =
                new Camera3d()
                        .position(
                                List.of(
                                        new Keyframe3(
                                                startTime, List.of(0.0, 0.0, 4000.0)),
                                        new Keyframe3(
                                                endTime, List.of(0.0, 0.0, 4000.0))))
                        .nearClip(List.of(new Keyframe1(startTime, 500.0)))
                        .nearFade(List.of(new Keyframe1(startTime, 1000.0)))
                        .farFade(List.of(new Keyframe1(startTime, 249500.0)))
                        .farClip(List.of(new Keyframe1(startTime, 250000.0)))
                        .resolution(List.of(1366.0, 768.0));
        Node3d particleGroup =
                new Node3d()
                        .kind(Node3dKind.GROUP)
                        .layer(OsbLayer.BACKGROUND)
                        .childrenInheritLayer(true)
                        .position(parentPositionKeys)
                        .rotation(parentRotationKeys)
                        .children(particleChildren);
        Storyboard particleStoryboard =
                AngelicScene3d.bakeWorld(
                        AngelicScene3d.cameraWorld(
                                List.of(particleGroup),
                                AngelicScene3d.sceneOptions(
                                        startTime, endTime, 2000.0, 5.0, 0.001),
                                camera));
        Node3d lyricGroup =
                new Node3d()
                        .kind(Node3dKind.GROUP)
                        .layer(OsbLayer.BACKGROUND)
                        .childrenInheritLayer(true)
                        .position(parentPositionKeys)
                        .rotation(parentRotationKeys)
                        .children(lyricChildren);
        Storyboard lyricStoryboard =
                AngelicScene3d.bakeWorld(
                        AngelicScene3d.cameraWorld(
                                List.of(lyricGroup),
                                AngelicScene3d.sceneOptions(
                                        startTime, endTime, 500.0, 0.5, 0.001),
                                camera));
        return new Storyboard[] {particleStoryboard, lyricStoryboard};
    }
}
