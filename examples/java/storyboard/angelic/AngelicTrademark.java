package storyboard.angelic;

import static moe.tochi.osbtk.client.core.Math.PI;
import static moe.tochi.osbtk.client.core.Math.cos;
import static moe.tochi.osbtk.client.core.Math.radians;
import static moe.tochi.osbtk.client.core.Math.sin;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.client.Layer2dSpriteCreateOptions;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.Layer2d;
import moe.tochi.osbtk.client.runtime.Sprite2d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.core.StoryboardField;

/** Intro trademark card and its orbiting particles for the Angelic Layer pipeline. */
final class AngelicTrademark {
    private AngelicTrademark() {}

    static void addTrademark(Generator generator) throws ApiException {
        // ## Trademark card

        generator.seed(0L);
        Layer2d layer = generator.getLayer2d("trademark", OsbLayer.BACKGROUND);
        double startTime = 0.0;
        double logoWidth = 258.0;
        double logoHeight = 120.0;

        Sprite2d bg =
                layer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/trademark/p.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        bg.move(0.0, new Vector2(320.0, 240.0));

        Sprite2d logo =
                layer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/trademark/tochi.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        logo.move(0.0, new Vector2(0.0, 0.0));

        // The logo, a shadow copy behind it and two masks that wipe across it.
        Sprite2d logo2 =
                layer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/trademark/tochi2.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        logo2.move(0.0, new Vector2(0.0, 0.0));

        Sprite2d mask =
                layer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/trademark/p.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        mask.move(0.0, new Vector2(0.0, 0.0));

        Sprite2d mask2 =
                layer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/trademark/p.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        mask2.move(0.0, new Vector2(0.0, 0.0));

        generator
                .getLayer("trademark", OsbLayer.BACKGROUND)
                .createSample("sb/trademark/voicetag2.ogg", startTime - 10000.0, 90.0);

        bg.scaleVec(
                startTime - 10000.0,
                new Vector2(StoryboardField.WidthWidescreen, StoryboardField.Height));

        bg.fade(startTime - 10000.0, startTime - 9000.0, 0.0, 1.0);
        bg.fade(startTime - 800.0, startTime, 1.0, 0.0);
        Vector2 position = new Vector2(320.0, 240.0);
        logo2.move(startTime - 7200.0, position);
        logo2.color(startTime - 7200.0, Color4.BLACK);
        logo2.scale(OsbEasing.OUT_SINE, startTime - 7200.0, startTime - 6300.0, 0.4, 0.5);
        logo2.fade(startTime - 7200.0, startTime - 6800.0, 0.0, 0.4);
        logo2.fade(startTime - 7200.0, startTime - 6300.0, 0.4, 0.0);
        logo.move(startTime - 7200.0, position);
        logo.scale(OsbEasing.OUT_BACK, startTime - 7200.0, startTime - 6300.0, 0.6, 0.5);
        logo.fade(startTime - 7200.0, startTime - 6300.0, 0.0, 1.0);
        logo.fade(startTime - 1300.0, startTime - 800.0, 1.0, 0.0);

        // ## Orbiting particles

        double sTime = startTime - 9000.0;
        double stop = startTime - 7200.0;

        // Particles fly in from outside the screen, gather around the logo, then burst outward when
        // it appears.
        Layer2d particleLayer = generator.getLayer2d("trademark particles", OsbLayer.BACKGROUND);

        for (int index = 0; index < 50; index++) {
            Sprite2d sprite =
                    particleLayer.createSprite(
                            Layer2dSpriteCreateOptions.builder()
                                    .texturePath("sb/trademark/c.png")
                                    .origin(OsbOrigin.CENTRE)
                                    .build());

            sprite.move(0.0, new Vector2(0.0, 0.0));
            double radiusStart = generator.randomInt(600L, 854L).getValue();
            double radiusEnd = generator.randomInt(200L, 400L).getValue();
            double angle = generator.random(0.0, 2.0 * PI);

            Vector2 startPos =
                    new Vector2(
                            320.0 + cos(angle) * radiusStart,
                            240.0 + sin(angle) * radiusStart);

            Vector2 center = new Vector2(320.0 + cos(angle), 240.0 + sin(angle));

            Vector2 endPos =
                    new Vector2(
                            320.0 + cos(angle) * radiusEnd,
                            240.0 + sin(angle) * radiusEnd);

            double fade = generator.random(0.2, 1.0);
            double scale = generator.random(0.1, 0.5);
            long delay = generator.randomInt(0L, 2000L).getValue();
            sprite.scale(sTime - 1000.0, scale);

            sprite.scale(
                    sTime + delay,
                    stop,
                    scale,
                    scale * generator.random(1.5, 4.0));

            sprite.scale(stop, scale);
            sprite.color(sTime - 1000.0, Color4.BLACK);
            sprite.move(OsbEasing.OUT_SINE, sTime - 1000.0, sTime + delay, startPos, center);
            sprite.move(OsbEasing.OUT_ELASTIC, stop, stop + 2000.0, center, endPos);
            double fadeStart = sTime - generator.randomInt(500L, 1000L).getValue();
            sprite.fade(fadeStart, sTime, 0.0, fade);
            sprite.fade(startTime - 1300.0, startTime - 800.0, fade, 0.0);
            mask.rotate(stop + 1400.0, radians(20.0));
            mask.scaleVec(stop + 1400.0, new Vector2(30.0, logoHeight * 0.5 + 30.0));

            mask.move(
                    OsbEasing.IN_OUT_EXPO,
                    stop + 1400.0,
                    stop + 2900.0,
                    new Vector2(320.0 + logoWidth / 2.7, 235.0),
                    new Vector2(320.0 - logoWidth / 2.7, 235.0));

            mask2.rotate(stop + 2500.0, radians(100.0));
            mask2.scaleVec(stop + 2500.0, new Vector2(30.0, logoWidth * 0.5 + 30.0));

            mask2.move(
                    OsbEasing.IN_OUT_EXPO,
                    stop + 2500.0,
                    stop + 4000.0,
                    new Vector2(320.0, 235.0 - logoHeight * 0.5),
                    new Vector2(320.0, 235.0 + logoHeight * 0.5));
        }
    }
}
