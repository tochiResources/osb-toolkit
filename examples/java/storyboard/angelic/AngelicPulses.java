package storyboard.angelic;

import static moe.tochi.osbtk.client.core.Math.trunc;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.client.Layer2dSpriteCreateOptions;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.Layer2d;
import moe.tochi.osbtk.client.runtime.Sprite2d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.core.StoryboardField;

/** Full-screen additive pixel pulses for the Angelic Layer pipeline. */
final class AngelicPulses {
    private AngelicPulses() {}

    static void addPulses(Generator generator) throws ApiException {
        // ## Pulse builders

        generator.seed(0L);
        Color4 antiqueWhite = Color4.fromRgba8(250, 235, 215, 255);
        Layer2d pulsesLayer = generator.getLayer2d("pulses", OsbLayer.OVERLAY);
        Layer2d foreground = generator.getLayer2d("pulses foreground", OsbLayer.FOREGROUND);

        Vector2 scale =
                new Vector2(StoryboardField.WidthWidescreen, StoryboardField.Height);

        double beatDuration = trunc(generator.beatDurationAt(204522.0));

        // ## Pulse schedule

        pulseOut(
                pulsesLayer,
                new int[] {73613, 88158, 103158, 219067, 233613, 248158, 277249, 291795},
                1000.0,
                0.35,
                antiqueWhite,
                true,
                scale);

        pulseIn(pulsesLayer, new int[] {117249}, 500.0, 0.35, antiqueWhite, true, scale);
        pulseOut(pulsesLayer, new int[] {117249}, 3000.0, 0.35, antiqueWhite, true, scale);
        pulseOut(pulsesLayer, new int[] {175431}, 5000.0, 0.15, antiqueWhite, true, scale);
        pulseOut(pulsesLayer, new int[] {189976}, 5000.0, 0.05, antiqueWhite, true, scale);
        pulseIn(foreground, new int[] {59067}, beatDuration * 4.0, 1.0, Color4.WHITE, false, scale);

        pulseOut(
                foreground, new int[] {59067}, beatDuration * 4.0, 0.35, antiqueWhite, true, scale);

        pulseIn(
                foreground,
                new int[] {204522},
                beatDuration * 4.0,
                1.0,
                Color4.WHITE,
                false,
                scale);

        pulseOut(
                foreground,
                new int[] {204522},
                beatDuration * 3.0,
                1.0,
                Color4.WHITE,
                false,
                scale);

        pulseOut(
                pulsesLayer,
                new int[] {204522},
                beatDuration * 3.0,
                0.35,
                antiqueWhite,
                true,
                scale);
    }

    // A full-screen flash on each hit time that fades out.
    private static void pulseOut(
            Layer2d layer,
            int[] hits,
            double fadeTime,
            double fade,
            Color4 color,
            boolean additive,
            Vector2 scale)
            throws ApiException {
        for (int hit : hits) {
            Sprite2d sprite =
                    layer.createSprite(
                            Layer2dSpriteCreateOptions.builder()
                                    .texturePath("sb/pixel.png")
                                    .origin(OsbOrigin.CENTRE)
                                    .build());

            sprite.move(0.0, new Vector2(320.0, 240.0));

            if (color.getR() != 1.0 || color.getG() != 1.0 || color.getB() != 1.0) {
                sprite.color((double) hit, color);
            }

            if (additive) {
                sprite.additive((double) hit, hit + fadeTime);
            }

            sprite.fade((double) hit, hit + fadeTime, fade, 0.0);
            sprite.scaleVec((double) hit, scale);
        }
    }

    // A full-screen glow that fades in and ends on each hit time.
    private static void pulseIn(
            Layer2d layer,
            int[] hits,
            double fadeTime,
            double fade,
            Color4 color,
            boolean additive,
            Vector2 scale)
            throws ApiException {
        for (int hit : hits) {
            Sprite2d sprite =
                    layer.createSprite(
                            Layer2dSpriteCreateOptions.builder()
                                    .texturePath("sb/pixel.png")
                                    .origin(OsbOrigin.CENTRE)
                                    .build());

            sprite.move(0.0, new Vector2(320.0, 240.0));

            if (color.getR() != 1.0 || color.getG() != 1.0 || color.getB() != 1.0) {
                sprite.color((double) hit, color);
            }

            if (additive) {
                sprite.additive(hit - fadeTime, (double) hit);
            }

            sprite.fade(hit - fadeTime, (double) hit, 0.0, fade);
            sprite.scaleVec((double) hit, scale);
        }
    }
}
