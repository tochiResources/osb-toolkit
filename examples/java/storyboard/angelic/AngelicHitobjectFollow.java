package storyboard.angelic;

import static moe.tochi.osbtk.client.core.Math.radians;

import java.util.List;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.client.Layer2dSpriteCreateOptions;
import moe.tochi.osbtk.client.core.OsuPlayfield;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.Layer2d;
import moe.tochi.osbtk.client.runtime.Sprite2d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.HitObject;
import moe.tochi.osbtk.model.HitObjectKind;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;

/**
 * Beatmap-driven spotlight sprites that follow hit objects and sliders.
 *
 * <p>Mirrors the Storybrew HitobjectFollow effect: each time window turns the
 * active hit objects into spotlight sprites that fade in/out, optionally
 * rotate, and slide along slider paths sampled by the runtime generator.
 */
final class AngelicHitobjectFollow {
    private AngelicHitobjectFollow() {}

    static void addHitobjectFollow(Generator generator, List<HitObject> hitObjects)
            throws ApiException {
        generator.seed(0L);
        Layer2d layer = generator.getLayer2d("spotlights follow", OsbLayer.BACKGROUND);

        // ## Follow windows

        // Short intro/break flashes.
        follow(
                generator,
                layer,
                hitObjects,
                75431.0,
                77022.0,
                250.0,
                0.8,
                0.1,
                false,
                null,
                0.0,
                0.0);

        follow(
                generator,
                layer,
                hitObjects,
                79976.0,
                80772.0,
                150.0,
                0.8,
                0.1,
                false,
                null,
                0.0,
                0.0);

        follow(
                generator,
                layer,
                hitObjects,
                82704.0,
                84181.0,
                250.0,
                0.8,
                0.1,
                false,
                null,
                0.0,
                0.0);

        follow(
                generator,
                layer,
                hitObjects,
                86795.0,
                88045.0,
                250.0,
                0.8,
                0.1,
                false,
                null,
                0.0,
                0.0);

        // First highlight phrase and its shifted repeat.
        List<String> spotlight = List.of("sb/spotlight.png");

        follow(
                generator,
                layer,
                hitObjects,
                91795.0,
                92590.0,
                200.0,
                0.8,
                0.02,
                false,
                spotlight,
                2.0,
                0.0);

        follow(
                generator,
                layer,
                hitObjects,
                92704.0,
                93499.0,
                200.0,
                0.8,
                0.02,
                false,
                spotlight,
                2.0,
                0.0);

        follow(
                generator,
                layer,
                hitObjects,
                93613.0,
                94408.0,
                200.0,
                0.8,
                0.02,
                false,
                spotlight,
                2.0,
                0.0);

        follow(
                generator,
                layer,
                hitObjects,
                94522.0,
                95317.0,
                200.0,
                0.8,
                0.02,
                false,
                null,
                0.0,
                0.0);

        follow(
                generator,
                layer,
                hitObjects,
                95431.0,
                96795.0,
                200.0,
                0.8,
                0.02,
                false,
                spotlight,
                2.0,
                0.0);

        double offset = 14545.0;

        follow(
                generator,
                layer,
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
                generator,
                layer,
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
                generator,
                layer,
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
                generator,
                layer,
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
                generator,
                layer,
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

        // Post-kiai passage and outro.
        follow(
                generator,
                layer,
                hitObjects,
                262704.0,
                284522.0,
                50.0,
                0.8,
                0.04,
                false,
                spotlight,
                3.0,
                150.0);

        follow(
                generator,
                layer,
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

        follow(
                generator,
                layer,
                hitObjects,
                285885.0,
                291795.0,
                50.0,
                0.8,
                0.04,
                false,
                spotlight,
                3.0,
                150.0);
    }

    private static void follow(
            Generator generator,
            Layer2d layer,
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
            throws ApiException {
        for (int index = 0; index < hitObjects.size(); index++) {
            HitObject hit = hitObjects.get(index);

            if (hit.getStartTime() < startTime - 5.0 || endTime - 5.0 <= hit.getStartTime()) {
                continue;
            }

            boolean fadeOutDisabled = hit.getEndTime() < endTime - fadeOutThreshold;

            HitObject next =
                    !fadeOutDisabled || index == hitObjects.size() - 1
                            ? null
                            : hitObjects.get(index + 1);

            double realEnd =
                    next != null
                            ? next.getStartTime()
                            : hit.getEndTime() + (fadeTime > 0.0 ? fadeTime : 500.0);

            String path;

            if (paths != null) {
                path = paths.get(
                        generator.randomInt(0L, (long) paths.size()).getValue().intValue());
            } else {
                path =
                        ("sb/spotlight" + generator.randomInt(0L, 3L).getValue() + ".png")
                                .replace("0", "");
            }

            Sprite2d sprite =
                    layer.createSprite(
                            Layer2dSpriteCreateOptions.builder()
                                    .texturePath(path)
                                    .origin(OsbOrigin.CENTRE)
                                    .build());

            sprite.move(0.0, new Vector2(hit.getX(), hit.getY()));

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
                sprite.color(hit.getStartTime(), Color4.BLACK);
            }

            sprite.rotate(
                    hit.getStartTime(),
                    radians(generator.random(-70.0, 70.0)));

            if (hit.getKind() == HitObjectKind.SLIDER) {
                double timestep = generator.beatDurationAt(hit.getStartTime()) / 8.0;
                double time = hit.getStartTime();

                while (true) {
                    double segmentEnd = time + timestep;
                    boolean complete = hit.getEndTime() - segmentEnd < 5.0;

                    if (complete) {
                        segmentEnd = hit.getEndTime();
                    }

                    sprite.move(
                            time,
                            segmentEnd,
                            OsuPlayfield.hitObjectPositionAt(hit, time),
                            OsuPlayfield.hitObjectPositionAt(hit, segmentEnd));

                    if (complete) {
                        break;
                    }

                    time += timestep;
                }
            }
        }
    }
}
