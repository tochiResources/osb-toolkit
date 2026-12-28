package storyboard.angelic;

import static moe.tochi.osbtk.client.core.Math.PI;
import static moe.tochi.osbtk.client.core.Math.abs;
import static moe.tochi.osbtk.client.core.Math.floor;
import static moe.tochi.osbtk.client.core.Math.max;
import static moe.tochi.osbtk.client.core.Math.radians;
import static moe.tochi.osbtk.client.core.Math.trunc;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.client.Layer2dSpriteCreateOptions;
import moe.tochi.osbtk.client.Node2dLoopOptions;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.Layer2d;
import moe.tochi.osbtk.client.runtime.Sprite2d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.core.StoryboardField;

/**
 * Live 2D main effect for the Angelic Layer pipeline: background swaps, flares,
 * god rays, smoke and the vignette.
 */
final class AngelicMain {
    private AngelicMain() {}

    static void addMain(Generator generator) throws ApiException {
        // ## Setup

        generator.seed(0L);
        Layer2d mainLayer = generator.getLayer2d("main", OsbLayer.BACKGROUND);

        Sprite2d centered =
                mainLayer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("centered.jpg")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        centered.move(0.0, new Vector2(320.0, 240.0));
        centered.fade(0.0, 0.0);

        // Section times in milliseconds: the intro, the kiai sections and the outro.
        double introStart = 885.0;
        double introStart2 = 26340.0;
        double introEnd = 59067.0;
        double outroStart = 291795.0;
        double outroEnd = 320885.0;
        double kiaiStart = 204522.0;
        double kiaiEnd = 233613.0;
        double kiaiEnd2 = 262704.0;
        double fadeTime = 200.0;
        int smokeCount = 100;
        double smokeSize = 0.5;
        int godraysWidth = 640;
        int godraysAngle = 10;
        double vignetteOpacity = 0.5;

        // ## Builders

        background(generator, introStart, introEnd, 0.1, false, fadeTime);
        background(generator, kiaiStart, kiaiEnd2, 1.0, true, fadeTime);
        background(generator, outroStart, outroEnd, 0.1, true, fadeTime);
        girl(generator, introStart, introEnd, 0.3, 3000.0, "girl intro", false, fadeTime);
        girl(generator, kiaiStart, kiaiEnd2, 1.0, 0.0, "girl", true, fadeTime);
        girl(generator, outroStart, outroEnd, 0.3, 0.0, "girl", true, fadeTime);

        lightFlareCenter(
                generator, introStart, introEnd, 0.8, 3000.0, 0.5, false, 1.5, false, fadeTime);

        lightFlareCenter(
                generator, kiaiStart, kiaiEnd2, 0.3, 0.0, 1.0, false, 1.5, true, fadeTime);

        lightFlareCenter(
                generator, outroStart, outroEnd, 0.8, 0.0, 0.5, true, 1.5, true, fadeTime);

        lightFlareHighlight(generator, kiaiStart, kiaiEnd);
        smoke(generator, introStart2, introEnd, smokeCount, 4, smokeSize, 0.6, "smoke top");
        smoke(generator, kiaiStart, kiaiEnd2, smokeCount, 4, smokeSize * 2.0, 1.0, "smoke bottom");
        smoke(generator, kiaiStart, kiaiEnd2, smokeCount, 4, smokeSize, 1.0, "smoke top");
        godRays(generator, kiaiStart, kiaiEnd2, "godrays", godraysWidth, godraysAngle, fadeTime);
        double beatDuration = trunc(generator.beatDurationAt(204522.0));
        vignette(generator, kiaiStart, kiaiEnd2, beatDuration * 3.0, fadeTime, vignetteOpacity);
        vignette(generator, outroStart, outroEnd, beatDuration * 2.0, fadeTime, vignetteOpacity);
    }

    // The background image, scaled from its 1080p source to the playfield height.
    private static void background(
            Generator generator,
            double start,
            double end,
            double opacity,
            boolean fadeOut,
            double fadeTime)
            throws ApiException {
        Layer2d layer = generator.getLayer2d("bg", OsbLayer.BACKGROUND);

        Sprite2d sprite =
                layer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/bg.jpg")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        sprite.move(0.0, new Vector2(320.0, 240.0));
        double scale = StoryboardField.Height / 1080.0;
        double realFadeTime = fadeOut ? fadeTime : 0.0;
        sprite.fade(start, opacity);
        sprite.fade(end, end + realFadeTime, opacity, 0.0);
        sprite.scale(start, scale);
    }

    // The character art, anchored at the bottom. The intro copy sits on a background layer so the
    // flare draws over it.
    private static void girl(
            Generator generator,
            double start,
            double end,
            double opacity,
            double fadeIn,
            String layerName,
            boolean fadeOut,
            double fadeTime)
            throws ApiException {
        Layer2d layer =
                generator.getLayer2d(
                        layerName,
                        layerName.equals("girl") ? OsbLayer.FOREGROUND : OsbLayer.BACKGROUND);

        Sprite2d sprite =
                layer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/girl_faded.png")
                                .origin(OsbOrigin.BOTTOM_CENTRE)
                                .build());

        sprite.move(0.0, new Vector2(0.0, 0.0));
        double scale = (StoryboardField.Height / 901.0) * 0.88;
        double realFadeTime = fadeOut ? fadeTime : 0.0;
        sprite.fade(start, start + fadeIn, 0.0, opacity);
        sprite.fade(end, end + realFadeTime, opacity, 0.0);
        sprite.scale(start, scale);
        sprite.move(start, new Vector2(350.0, 480.0));
    }

    // A flare that turns once over its window. With `flicker`, it dims on every beat instead of
    // fading in.
    private static void lightFlareCenter(
            Generator generator,
            double start,
            double end,
            double opacity,
            double fadeIn,
            double scale,
            boolean flicker,
            double flickerIntensity,
            boolean fadeOut,
            double fadeTime)
            throws ApiException {
        Layer2d layer = generator.getLayer2d("flare center", OsbLayer.FOREGROUND);

        Sprite2d sprite =
                layer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/flare1.jpg")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        sprite.move(0.0, new Vector2(0.0, 0.0));
        double realFadeTime = fadeOut ? fadeTime : 0.0;
        sprite.additive(start, end + realFadeTime);
        sprite.rotate(start, end, 0.0, 2.0 * PI);

        if (flicker) {
            double timeStep = trunc(generator.beatDurationAt(start));
            double flickerEnd = end - fadeTime > 319295.0 ? 319295.0 : end - fadeTime;

            for (double time = start; time < flickerEnd; time += timeStep) {
                sprite.fade(time, time + timeStep, opacity, opacity / flickerIntensity);
            }

            sprite.fade(end - fadeTime, end, opacity, 0.0);
        } else {
            sprite.fade(start, start + fadeIn, 0.0, opacity);
            sprite.fade(end, end + realFadeTime, opacity, 0.0);
        }

        sprite.scale(start, scale);
        sprite.move(start, new Vector2(320.0, 200.0));
    }

    // A flare that pulses once per beat: a loop group repeats one fade for the length of the
    // window.
    private static void lightFlareHighlight(Generator generator, double start, double end)
            throws ApiException {
        double opacity = 0.8;
        double length = end - start;
        double beatDuration = generator.beatDurationAt(start);

        // Each particle loops its flight for the whole window; the particles start evenly spread
        // over one flight so the stream looks continuous.
        double loopCount = max(1.0, floor(length / beatDuration));
        Layer2d layer = generator.getLayer2d("flare highlight", OsbLayer.OVERLAY);

        Sprite2d sprite =
                layer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/flare2.jpg")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        sprite.move(0.0, new Vector2(0.0, 0.0));
        sprite.additive(start, end);

        sprite.startLoopGroup(
                Node2dLoopOptions.builder().count(loopCount).startTime(start).build());

        sprite.fade(0.0, beatDuration, opacity, opacity * 0.4);
        sprite.endGroup();
        sprite.scale(start, 1.5);
        sprite.move(start, new Vector2(320.0, 450.0));
    }

    // Smoke clouds: each gets a random texture, size, opacity, height and drift across the screen,
    // starting in the first half of the window.
    private static void smoke(
            Generator generator,
            double start,
            double end,
            int cloudCount,
            int divider,
            double scale,
            double opacity,
            String layerName)
            throws ApiException {
        double duration = end - start;

        Layer2d target =
                generator.getLayer2d(
                        layerName,
                        layerName.equals("smoke top") ? OsbLayer.OVERLAY : OsbLayer.BACKGROUND);

        for (int index = 0; index < cloudCount; index++) {
            double randomFade = generator.random(0.05, 0.2) * opacity;
            double randomizeScale = generator.random(0.8, 1.5);

            long randomStartTime =
                    generator
                            .randomInt((long) start, (long) (start + floor(duration / 2.0)))
                            .getValue();

            long randomEndTime =
                    generator
                            .randomInt(
                                    randomStartTime + 10000L,
                                    randomStartTime
                                            + 10000L
                                            + (long) floor(duration / divider))
                            .getValue();

            Sprite2d sprite =
                    target.createSprite(
                            Layer2dSpriteCreateOptions.builder()
                                    .texturePath(
                                            "sb/smoke/s"
                                                    + generator.randomInt(0L, 8L).getValue()
                                                    + ".png")
                                    .origin(OsbOrigin.CENTRE)
                                    .build());

            sprite.move(0.0, new Vector2(0.0, 0.0));
            sprite.additive((double) randomStartTime, (double) randomEndTime);

            sprite.color(
                    (double) randomStartTime,
                    new Color4(0.5266665, 0.8390663, 1.0, 1.0));

            sprite.scale((double) randomStartTime, scale * randomizeScale);

            sprite.fade(
                    (double) randomStartTime,
                    randomStartTime + 2000.0,
                    0.0,
                    randomFade);

            if (randomEndTime < end) {
                sprite.fade(
                        randomEndTime - 2000.0,
                        (double) randomEndTime,
                        randomFade,
                        0.0);
            } else {
                sprite.fade(end, end + 1000.0, randomFade, 0.0);
            }

            double y = generator.randomInt(300L, 500L).getValue();
            double x1 = generator.randomInt(-107L, 747L).getValue();
            double x2 = generator.randomInt(-107L, 747L).getValue();

            sprite.move(
                    (double) randomStartTime,
                    (double) randomEndTime,
                    new Vector2(x1, y),
                    new Vector2(x2, y));
        }
    }

    // Darkened screen edges, stretched to the widescreen playfield.
    private static void vignette(
            Generator generator,
            double start,
            double end,
            double fadeInTime,
            double fadeOutTime,
            double opacity)
            throws ApiException {
        Layer2d layer = generator.getLayer2d("vignette", OsbLayer.OVERLAY);

        Sprite2d sprite =
                layer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/vignette.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        sprite.move(0.0, new Vector2(320.0, 240.0));
        sprite.fade(start, start + fadeInTime, 0.0, opacity);
        sprite.fade(end - fadeOutTime, end, opacity, 0.0);

        sprite.scaleVec(
                start,
                new Vector2(
                        StoryboardField.WidthWidescreen / 1920.0,
                        StoryboardField.Height / 1080.0));
    }

    // Light rays hanging from the top edge, swinging side to side in a loop.
    private static void godRays(
            Generator generator,
            double start,
            double end,
            String layerName,
            int godraysWidth,
            int godraysAngle,
            double fadeTime)
            throws ApiException {
        int lightCount = 4;
        double length = end - start;
        double duration = generator.randomInt(8000L, 16000L).getValue();

        for (int index = 0; index < lightCount; index++) {
            int posX = godraysWidth / lightCount;
            double posXOffset = abs(854.0 - godraysWidth) / 2.0;

            double rotationStart =
                    radians(
                            90.0
                                    + generator
                                            .randomInt(
                                                    (long) -godraysAngle, (long) godraysAngle)
                                            .getValue());

            double rotationEnd =
                    radians(
                            90.0
                                    + generator
                                            .randomInt(
                                                    (long) (-godraysAngle * 2),
                                                    (long) godraysAngle)
                                            .getValue());

            Layer2d layer = generator.getLayer2d(layerName, OsbLayer.FOREGROUND);

            Sprite2d sprite =
                    layer.createSprite(
                            Layer2dSpriteCreateOptions.builder()
                                    .texturePath("sb/godray.png")
                                    .origin(OsbOrigin.CENTRE_LEFT)
                                    .build());

            sprite.move(0.0, new Vector2(posXOffset + posX * index, -50.0));
            sprite.scaleVec(start, new Vector2(0.5 * 1.5, 1.0 * 1.5));
            sprite.additive(start, end);
            sprite.fade(start, start + fadeTime, 0.0, 0.35);
            sprite.fade(end - fadeTime, end, 0.35, 0.0);
            sprite.color(start, Color4.WHITE);

            sprite.startLoopGroup(
                    Node2dLoopOptions.builder()
                            .count(trunc(length / duration))
                            .startTime(start)
                            .build());

            sprite.rotate(OsbEasing.IN_OUT_SINE, 0.0, duration / 2.0, rotationStart, rotationEnd);

            sprite.rotate(
                    OsbEasing.IN_OUT_SINE, duration / 2.0, duration, rotationEnd, rotationStart);

            sprite.endGroup();
        }
    }
}
