package shared;

import static shared.AngelicCore.BEAT;
import static shared.AngelicCore.BLACK;
import static shared.AngelicCore.clamp;
import static shared.AngelicCore.deg;
import static shared.AngelicCore.lerp;
import static shared.AngelicCore.ri;
import static shared.AngelicCore.rnd;
import static shared.AngelicCore.seedRng;
import static shared.AngelicCore.toColor4;
import static shared.AngelicCore.toVector;
import static shared.AngelicCore.vec;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.Layer;
import moe.tochi.osbtk.client.runtime.Sprite;
import moe.tochi.osbtk.model.HitObject;
import moe.tochi.osbtk.model.HitObjectKind;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;

/** Authors the hit-object follow spotlights and section highlight sliders. */
final class AngelicBeatmapEffects {
    private AngelicBeatmapEffects() {}

    private static AngelicCore.Vec2 sliderPositionAt(HitObject hit, double time) {
        double duration = Math.max(1.0, hit.getEndTime() - hit.getStartTime());
        double t = clamp((time - hit.getStartTime()) / duration, 0.0, 1.0);
        Vector2 end = hit.getEndPosition();
        return new AngelicCore.Vec2(
                lerp(hit.getX(), end.getX(), t),
                lerp(hit.getY(), end.getY(), t));
    }

    static void authorBeatmapEffects(Generator generator, List<HitObject> hitObjects)
            throws Exception {
        // HitobjectFollow
        seedRng(0);
        Layer followLayer = generator.getLayer("spotlights follow", OsbLayer.BACKGROUND);
        follow(followLayer, hitObjects, 75431.0, 77022.0, 250.0, 0.8, 0.1, false, null, 0.0, 0.0);
        follow(followLayer, hitObjects, 79976.0, 80772.0, 150.0, 0.8, 0.1, false, null, 0.0, 0.0);
        follow(followLayer, hitObjects, 82704.0, 84181.0, 250.0, 0.8, 0.1, false, null, 0.0, 0.0);
        follow(followLayer, hitObjects, 86795.0, 88045.0, 250.0, 0.8, 0.1, false, null, 0.0, 0.0);
        List<String> spotlight = List.of("sb/spotlight.png");
        follow(followLayer, hitObjects, 91795.0, 92590.0, 200.0, 0.8, 0.02, false, spotlight, 2.0, 0.0);
        follow(followLayer, hitObjects, 92704.0, 93499.0, 200.0, 0.8, 0.02, false, spotlight, 2.0, 0.0);
        follow(followLayer, hitObjects, 93613.0, 94408.0, 200.0, 0.8, 0.02, false, spotlight, 2.0, 0.0);
        follow(followLayer, hitObjects, 94522.0, 95317.0, 200.0, 0.8, 0.02, false, null, 0.0, 0.0);
        follow(followLayer, hitObjects, 95431.0, 96795.0, 200.0, 0.8, 0.02, false, spotlight, 2.0, 0.0);
        double offset = 14545.0;
        follow(
                followLayer,
                hitObjects,
                91795.0 + offset,
                92590.0 + offset,
                200.0,
                0.8,
                0.02,
                false,
                spotlight,
                2.0,
                0.0);
        follow(
                followLayer,
                hitObjects,
                92704.0 + offset,
                93499.0 + offset,
                200.0,
                0.8,
                0.02,
                false,
                spotlight,
                2.0,
                0.0);
        follow(
                followLayer,
                hitObjects,
                93613.0 + offset,
                94408.0 + offset,
                200.0,
                0.8,
                0.02,
                false,
                spotlight,
                2.0,
                0.0);
        follow(
                followLayer,
                hitObjects,
                94522.0 + offset,
                95317.0 + offset,
                200.0,
                0.8,
                0.02,
                false,
                null,
                0.0,
                0.0);
        follow(
                followLayer,
                hitObjects,
                95431.0 + offset,
                96795.0 + offset,
                200.0,
                0.8,
                0.02,
                false,
                spotlight,
                2.0,
                0.0);
        follow(followLayer, hitObjects, 262704.0, 284522.0, 50.0, 0.8, 0.04, false, spotlight, 3.0, 150.0);
        follow(
                followLayer,
                hitObjects,
                284522.0,
                285885.0,
                200.0,
                0.8,
                0.02,
                false,
                List.of("sb/spotlight1.png", "sb/spotlight2.png"),
                0.0,
                0.0);
        follow(followLayer, hitObjects, 285885.0, 291795.0, 50.0, 0.8, 0.04, false, spotlight, 3.0, 150.0);

        // HitObjectHighlight
        seedRng(0);
        Layer highlightLayer = generator.getLayer("spotlights highlight", OsbLayer.FOREGROUND);
        int[][] sections = {
            {233613, 236795},
            {237249, 240431},
            {240886, 244067},
            {244522, 247931},
            {248158, 251340},
            {251795, 254976},
            {255431, 258613},
            {259067, 262476},
        };
        for (int[] section : sections) {
            double startTime = section[0];
            double endTime = section[1];
            Sprite sprite =
                    highlightLayer.createSprite(
                            "sb/spotlight.png", OsbOrigin.CENTRE, vec(0.0, 0.0));
            sprite.scale(startTime, 3.0);
            sprite.fade(startTime, startTime + 200.0, 0.0, 0.9);
            sprite.fade(endTime, endTime + 200.0, 0.9, 0.0);
            sprite.color(startTime, toColor4(BLACK));
            TreeMap<Double, AngelicCore.Vec2> positions = new TreeMap<>();
            for (HitObject hit : hitObjects) {
                if (startTime != 0.0 || endTime != 0.0) {
                    if (hit.getStartTime() < startTime - 5.0 || endTime - 5.0 <= hit.getStartTime()) {
                        continue;
                    }
                }
                Vector2 stack = hit.getStackOffset();
                double offsetX = stack == null ? 0.0 : stack.getX();
                double offsetY = stack == null ? 0.0 : stack.getY();
                if (hit.getKind() == HitObjectKind.SLIDER) {
                    double timestep = BEAT / 16.0;
                    double time = hit.getStartTime();
                    while (true) {
                        double segmentEnd = time + timestep;
                        boolean complete = hit.getEndTime() - segmentEnd < 5.0;
                        if (complete) {
                            segmentEnd = hit.getEndTime();
                        }
                        positions.put(time, highlightPositionAt(positions, time));
                        AngelicCore.Vec2 end = sliderPositionAt(hit, segmentEnd);
                        positions.put(
                                time,
                                new AngelicCore.Vec2(end.x() + offsetX, end.y() + offsetY));
                        if (complete) {
                            break;
                        }
                        time += timestep;
                    }
                } else {
                    AngelicCore.Vec2 pos = sliderPositionAt(hit, hit.getStartTime());
                    positions.put(
                            hit.getStartTime(),
                            new AngelicCore.Vec2(pos.x() + offsetX, pos.y() + offsetY));
                }
            }
            List<Map.Entry<Double, AngelicCore.Vec2>> keys =
                    new ArrayList<>(positions.entrySet());
            for (int index = 0; index < keys.size() - 1; index++) {
                Map.Entry<Double, AngelicCore.Vec2> a = keys.get(index);
                Map.Entry<Double, AngelicCore.Vec2> b = keys.get(index + 1);
                sprite.move(
                        a.getKey(),
                        b.getKey(),
                        toVector(a.getValue()),
                        toVector(b.getValue()));
            }
        }
    }

    private static void follow(
            Layer layer,
            List<HitObject> hitObjects,
            double startTime,
            double endTime,
            double fadeOutThreshold,
            double opacity,
            double flicker,
            boolean useColor,
            List<String> paths,
            double fixedScale,
            double fadeTime)
            throws Exception {
        for (int index = 0; index < hitObjects.size(); index++) {
            HitObject hit = hitObjects.get(index);
            if (hit.getStartTime() < startTime - 5.0 || endTime - 5.0 <= hit.getStartTime()) {
                continue;
            }
            boolean fadeOutDisabled = hit.getEndTime() < endTime - fadeOutThreshold;
            HitObject next =
                    (!fadeOutDisabled || index == hitObjects.size() - 1)
                            ? null
                            : hitObjects.get(index + 1);
            double realEnd =
                    next != null
                            ? next.getStartTime()
                            : hit.getEndTime() + (fadeTime > 0.0 ? fadeTime : 500.0);
            String path;
            if (paths != null) {
                path = paths.get(ri(0, paths.size()));
            } else {
                path = ("sb/spotlight" + ri(0, 3) + ".png").replace("0", "");
            }
            Sprite sprite =
                    layer.createSprite(
                            path,
                            OsbOrigin.CENTRE,
                            vec(hit.getX(), hit.getY()));
            sprite.scale(
                    hit.getStartTime(),
                    fixedScale > 0.0
                            ? fixedScale
                            : (path.endsWith("spotlight.png") ? 4.0 : 2.0));
            sprite.fade(
                    OsbEasing.IN_SINE,
                    hit.getStartTime(),
                    realEnd,
                    opacity,
                    fadeOutDisabled ? opacity + flicker : 0.0);
            if (useColor) {
                sprite.additive(hit.getStartTime(), realEnd);
                sprite.color(hit.getStartTime(), hit.getColor());
            } else {
                sprite.color(hit.getStartTime(), toColor4(BLACK));
            }
            sprite.rotate(hit.getStartTime(), deg(rnd(-70.0, 70.0)));
            if (hit.getKind() == HitObjectKind.SLIDER) {
                double timestep = BEAT / 8.0;
                double time = hit.getStartTime();
                while (true) {
                    double segmentEnd = time + timestep;
                    boolean complete = hit.getEndTime() - segmentEnd < 5.0;
                    if (complete) {
                        segmentEnd = hit.getEndTime();
                    }
                    AngelicCore.Vec2 startPos = sliderPositionAt(hit, time);
                    AngelicCore.Vec2 endPos = sliderPositionAt(hit, segmentEnd);
                    sprite.move(
                            time,
                            segmentEnd,
                            toVector(startPos),
                            toVector(endPos));
                    if (complete) {
                        break;
                    }
                    time += timestep;
                }
            }
        }
    }

    private static AngelicCore.Vec2 highlightPositionAt(
            TreeMap<Double, AngelicCore.Vec2> positions, double time) {
        if (positions.isEmpty()) {
            return new AngelicCore.Vec2(0.0, 0.0);
        }
        List<Map.Entry<Double, AngelicCore.Vec2>> keys =
                new ArrayList<>(positions.entrySet());
        if (time <= keys.get(0).getKey()) {
            return keys.get(0).getValue();
        }
        if (time >= keys.get(keys.size() - 1).getKey()) {
            return keys.get(keys.size() - 1).getValue();
        }
        for (int index = 0; index < keys.size() - 1; index++) {
            double t0 = keys.get(index).getKey();
            AngelicCore.Vec2 p0 = keys.get(index).getValue();
            double t1 = keys.get(index + 1).getKey();
            AngelicCore.Vec2 p1 = keys.get(index + 1).getValue();
            if (time <= t1) {
                double t = t1 == t0 ? 0.0 : (time - t0) / (t1 - t0);
                return new AngelicCore.Vec2(
                        lerp(p0.x(), p1.x(), t),
                        lerp(p0.y(), p1.y(), t));
            }
        }
        return keys.get(keys.size() - 1).getValue();
    }
}
