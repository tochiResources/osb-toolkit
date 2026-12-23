package storyboard.angelic;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.client.Layer2dSpriteCreateOptions;
import moe.tochi.osbtk.client.runtime.Beatmap;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.Layer2d;
import moe.tochi.osbtk.client.runtime.Sprite2d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.HitObject;
import moe.tochi.osbtk.model.HitObjectKind;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;

/**
 * Beatmap-driven section highlight sliders.
 *
 * <p>Mirrors the Storybrew HitObjectHighlight effect: one spotlight sprite per
 * section is animated through the positions of the hit objects inside that
 * section, with stack offsets and slider segments sampled at beat divisor 16.
 */
final class AngelicHitobjectHighlight {
    private AngelicHitobjectHighlight() {}

    static void addHitobjectHighlight(Generator generator, List<HitObject> hitObjects)
            throws ApiException {
        generator.seed(0L);
        Beatmap beatmap = generator.getBeatmap("Astral Voyager");
        Layer2d layer = generator.getLayer2d("spotlights highlight", OsbLayer.FOREGROUND);

        // ## Highlight sections

        double[][] sections = {
            {233613.0, 236795.0},
            {237249.0, 240431.0},
            {240886.0, 244067.0},
            {244522.0, 247931.0},
            {248158.0, 251340.0},
            {251795.0, 254976.0},
            {255431.0, 258613.0},
            {259067.0, 262476.0},
        };

        for (double[] section : sections) {
            double startTime = section[0];
            double endTime = section[1];
            Sprite2d sprite =
                    layer.createSprite(
                            Layer2dSpriteCreateOptions.builder()
                                    .texturePath("sb/spotlight.png")
                                    .origin(OsbOrigin.CENTRE)
                                    .build());
            sprite.move(0.0, new Vector2(0.0, 0.0));
            sprite.scale(startTime, 3.0);
            sprite.fade(startTime, startTime + 200.0, 0.0, 0.9);
            sprite.fade(endTime, endTime + 200.0, 0.9, 0.0);
            sprite.color(startTime, Color4.BLACK);

            TreeMap<Double, Vector2> positions = new TreeMap<>();
            for (int hitIndex = 0; hitIndex < hitObjects.size(); hitIndex++) {
                HitObject hit = hitObjects.get(hitIndex);
                if (startTime != 0.0 || endTime != 0.0) {
                    if (hit.getStartTime() < startTime - 5.0
                            || endTime - 5.0 <= hit.getStartTime()) {
                        continue;
                    }
                }
                Vector2 stack = hit.getStackOffset();
                double offsetX = stack == null ? 0.0 : stack.getX();
                double offsetY = stack == null ? 0.0 : stack.getY();
                if (hit.getKind() == HitObjectKind.SLIDER) {
                    double timestep = generator.beatDurationAt(hit.getStartTime()) / 16.0;
                    double time = hit.getStartTime();
                    while (true) {
                        boolean complete = hit.getEndTime() - (time + timestep) < 5.0;
                        double sampleTime = complete ? hit.getEndTime() : time + timestep;
                        Vector2 position = beatmap.hitObjectPositionAt(hitIndex, sampleTime);
                        positions.put(
                                time,
                                new Vector2(position.getX() + offsetX, position.getY() + offsetY));
                        if (complete) {
                            break;
                        }
                        time += timestep;
                    }
                } else {
                    Vector2 position =
                            beatmap.hitObjectPositionAt(hitIndex, hit.getStartTime());
                    positions.put(
                            hit.getStartTime(),
                            new Vector2(position.getX() + offsetX, position.getY() + offsetY));
                }
            }

            List<Map.Entry<Double, Vector2>> keys =
                    List.copyOf(positions.entrySet());
            for (int index = 0; index < keys.size() - 1; index++) {
                Map.Entry<Double, Vector2> a = keys.get(index);
                Map.Entry<Double, Vector2> b = keys.get(index + 1);
                sprite.move(
                        a.getKey(),
                        b.getKey(),
                        a.getValue(),
                        b.getValue());
            }
        }
    }
}
