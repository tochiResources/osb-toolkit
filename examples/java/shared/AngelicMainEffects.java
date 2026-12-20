package shared;

import static shared.AngelicCore.ANTIQUE_WHITE;
import static shared.AngelicCore.AUDIO_DURATION;
import static shared.AngelicCore.BEAT;
import static shared.AngelicCore.BLACK;
import static shared.AngelicCore.HEIGHT;
import static shared.AngelicCore.INT_BEAT;
import static shared.AngelicCore.SMOKE;
import static shared.AngelicCore.WHITE;
import static shared.AngelicCore.WIDTH;
import static shared.AngelicCore.clamp;
import static shared.AngelicCore.deg;
import static shared.AngelicCore.hslToRgb;
import static shared.AngelicCore.inScreenBounds;
import static shared.AngelicCore.lerp;
import static shared.AngelicCore.rgbToHsl;
import static shared.AngelicCore.ri;
import static shared.AngelicCore.rnd;
import static shared.AngelicCore.rndf;
import static shared.AngelicCore.seedRng;
import static shared.AngelicCore.toColor4;
import static shared.AngelicCore.vec;

import java.util.ArrayList;
import java.util.List;

import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.Layer;
import moe.tochi.osbtk.client.runtime.Sprite;

/** Live (2D) storyboard effects for the Angelic Layer pipeline. */
final class AngelicMainEffects {
    private AngelicMainEffects() {}

    /** Authors the main background, overlays, smoke, god rays and flares. */
    static void authorMain(Generator generator) throws Exception {
        seedRng(0);
        Layer mainLayer = generator.getLayer("main", OsbLayer.BACKGROUND);
        Sprite centered = mainLayer.createSprite("centered.jpg", OsbOrigin.CENTRE, vec(320.0, 240.0));
        centered.fade(0.0, 0.0);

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

        background(generator, introStart, introEnd, 0.1, false);
        background(generator, kiaiStart, kiaiEnd2, 1.0, true);
        background(generator, outroStart, outroEnd, 0.1, true);
        girl(generator, introStart, introEnd, 0.3, 3000.0, "girl intro", false);
        girl(generator, kiaiStart, kiaiEnd2, 1.0, 0.0, "girl", true);
        girl(generator, outroStart, outroEnd, 0.3, 0.0, "girl", true);
        lightFlareCenter(generator, introStart, introEnd, 0.8, 3000.0, 0.5, false, 1.5, false);
        lightFlareCenter(generator, kiaiStart, kiaiEnd2, 0.3, 0.0, 1.0, false, 1.5, true);
        lightFlareCenter(generator, outroStart, outroEnd, 0.8, 0.0, 0.5, true, 1.5, true);
        lightFlareHighlight(generator, kiaiStart, kiaiEnd);
        smoke(generator, introStart2, introEnd, smokeCount, 4, smokeSize, 0.6, "smoke top");
        smoke(generator, kiaiStart, kiaiEnd2, smokeCount, 4, smokeSize * 2.0, 1.0, "smoke bottom");
        smoke(generator, kiaiStart, kiaiEnd2, smokeCount, 4, smokeSize, 1.0, "smoke top");
        godRays(generator, kiaiStart, kiaiEnd2, "godrays", godraysWidth, godraysAngle, fadeTime);
        vignette(generator, kiaiStart, kiaiEnd2, INT_BEAT * 3.0, fadeTime, vignetteOpacity);
        vignette(generator, outroStart, outroEnd, INT_BEAT * 2.0, fadeTime, vignetteOpacity);
    }

    private static void background(
            Generator generator, double start, double end, double opacity, boolean fadeOut)
            throws Exception {
        Layer layer = generator.getLayer("bg", OsbLayer.BACKGROUND);
        Sprite sprite = layer.createSprite("sb/bg.jpg", OsbOrigin.CENTRE, vec(320.0, 240.0));
        double scale = HEIGHT / 1080.0;
        double realFadeTime = fadeOut ? 200.0 : 0.0;
        sprite.fade(start, opacity);
        sprite.fade(end, end + realFadeTime, opacity, 0.0);
        sprite.scale(start, scale);
    }

    private static void girl(
            Generator generator,
            double start,
            double end,
            double opacity,
            double fadeIn,
            String layerName,
            boolean fadeOut)
            throws Exception {
        Layer layer =
                generator.getLayer(
                        layerName,
                        layerName.equals("girl") ? OsbLayer.FOREGROUND : OsbLayer.BACKGROUND);
        Sprite sprite =
                layer.createSprite("sb/girl_faded.png", OsbOrigin.BOTTOM_CENTRE, vec(0.0, 0.0));
        double scale = (HEIGHT / 901.0) * 0.88;
        double realFadeTime = fadeOut ? 200.0 : 0.0;
        sprite.fade(start, start + fadeIn, 0.0, opacity);
        sprite.fade(end, end + realFadeTime, opacity, 0.0);
        sprite.scale(start, scale);
        sprite.move(start, vec(350.0, 480.0));
    }

    private static void lightFlareCenter(
            Generator generator,
            double start,
            double end,
            double opacity,
            double fadeIn,
            double scale,
            boolean flicker,
            double flickerIntensity,
            boolean fadeOut)
            throws Exception {
        Layer layer = generator.getLayer("flare center", OsbLayer.FOREGROUND);
        Sprite sprite = layer.createSprite("sb/flare1.jpg", OsbOrigin.CENTRE, vec(0.0, 0.0));
        double realFadeTime = fadeOut ? 200.0 : 0.0;
        sprite.additive(start, end + realFadeTime);
        sprite.rotate(start, end, 0.0, Math.PI * 2.0);
        if (flicker) {
            double flickerEnd = end - 200.0 > 319295.0 ? 319295.0 : end - 200.0;
            for (double time = start; time < flickerEnd; time += INT_BEAT) {
                sprite.fade(time, time + INT_BEAT, opacity, opacity / flickerIntensity);
            }
            sprite.fade(end - 200.0, end, opacity, 0.0);
        } else {
            sprite.fade(start, start + fadeIn, 0.0, opacity);
            sprite.fade(end, end + realFadeTime, opacity, 0.0);
        }
        sprite.scale(start, scale);
        sprite.move(start, vec(320.0, 200.0));
    }

    private static void lightFlareHighlight(Generator generator, double start, double end)
            throws Exception {
        double opacity = 0.8;
        double length = end - start;
        double loopCount = Math.max(1.0, Math.floor(length / BEAT));
        Layer layer = generator.getLayer("flare highlight", OsbLayer.OVERLAY);
        Sprite sprite = layer.createSprite("sb/flare2.jpg", OsbOrigin.CENTRE, vec(0.0, 0.0));
        sprite.additive(start, end);
        sprite.startLoopGroup(start, loopCount);
        sprite.fade(0.0, BEAT, opacity, opacity * 0.4);
        sprite.endGroup();
        sprite.scale(start, 1.5);
        sprite.move(start, vec(320.0, 450.0));
    }

    private static void smoke(
            Generator generator,
            double start,
            double end,
            int cloudCount,
            int divider,
            double scale,
            double opacity,
            String layerName)
            throws Exception {
        double duration = end - start;
        Layer target =
                generator.getLayer(
                        layerName,
                        layerName.equals("smoke top") ? OsbLayer.OVERLAY : OsbLayer.BACKGROUND);
        for (int index = 0; index < cloudCount; index++) {
            double randomFade = rnd(0.05, 0.2) * opacity;
            double randomizeScale = rnd(0.8, 1.5);
            int randomStartTime =
                    ri((int) start, (int) start + (int) Math.floor(duration / 2.0));
            int randomEndTime =
                    ri(
                            randomStartTime + 10000,
                            randomStartTime
                                    + 10000
                                    + (int) Math.floor(duration / divider));
            Sprite sprite =
                    target.createSprite(
                            "sb/smoke/s" + ri(0, 8) + ".png",
                            OsbOrigin.CENTRE,
                            vec(0.0, 0.0));
            sprite.additive((double) randomStartTime, (double) randomEndTime);
            sprite.color((double) randomStartTime, toColor4(SMOKE));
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
            int y = ri(300, 500);
            int x1 = ri(-107, 747);
            int x2 = ri(-107, 747);
            sprite.move(
                    (double) randomStartTime,
                    (double) randomEndTime,
                    vec(x1, y),
                    vec(x2, y));
        }
    }

    private static void vignette(
            Generator generator,
            double start,
            double end,
            double fadeInTime,
            double fadeOutTime,
            double opacity)
            throws Exception {
        Layer layer = generator.getLayer("vignette", OsbLayer.OVERLAY);
        Sprite sprite =
                layer.createSprite("sb/vignette.png", OsbOrigin.CENTRE, vec(320.0, 240.0));
        sprite.fade(start, start + fadeInTime, 0.0, opacity);
        sprite.fade(end - fadeOutTime, end, opacity, 0.0);
        sprite.scaleVec(start, vec(WIDTH / 1920.0, HEIGHT / 1080.0));
    }

    private static void godRays(
            Generator generator,
            double start,
            double end,
            String layerName,
            int godraysWidth,
            int godraysAngle,
            double fadeTime)
            throws Exception {
        int lightCount = 4;
        double length = end - start;
        double duration = ri(8000, 16000);
        for (int index = 0; index < lightCount; index++) {
            int posX = godraysWidth / lightCount;
            double posXOffset = Math.abs(854 - godraysWidth) / 2.0;
            double rotationStart = deg(90 + ri(-godraysAngle, godraysAngle));
            double rotationEnd = deg(90 + ri(-godraysAngle * 2, godraysAngle));
            Layer layer = generator.getLayer(layerName, OsbLayer.FOREGROUND);
            Sprite sprite =
                    layer.createSprite(
                            "sb/godray.png",
                            OsbOrigin.CENTRE_LEFT,
                            vec(posXOffset + posX * index, -50.0));
            sprite.scaleVec(start, vec(0.5 * 1.5, 1.0 * 1.5));
            sprite.additive(start, end);
            sprite.fade(start, start + fadeTime, 0.0, 0.35);
            sprite.fade(end - fadeTime, end, 0.35, 0.0);
            sprite.color(start, toColor4(WHITE));
            sprite.startLoopGroup(start, AngelicCore.trunc(length / duration));
            sprite.rotate(
                    OsbEasing.IN_OUT_SINE,
                    0.0,
                    duration / 2.0,
                    rotationStart,
                    rotationEnd);
            sprite.rotate(
                    OsbEasing.IN_OUT_SINE,
                    duration / 2.0,
                    duration,
                    rotationEnd,
                    rotationStart);
            sprite.endGroup();
        }
    }

    /** Authors the intro trademark logo, masks and orbiting particles. */
    static void authorTrademark(Generator generator) throws Exception {
        seedRng(0);
        Layer layer = generator.getLayer("trademark", OsbLayer.BACKGROUND);
        double startTime = 0.0;
        double logoWidth = 258.0;
        double logoHeight = 120.0;
        Sprite bg =
                layer.createSprite(
                        "sb/trademark/p.png", OsbOrigin.CENTRE, vec(320.0, 240.0));
        Sprite logo =
                layer.createSprite(
                        "sb/trademark/tochi.png", OsbOrigin.CENTRE, vec(0.0, 0.0));
        Sprite logo2 =
                layer.createSprite(
                        "sb/trademark/tochi2.png", OsbOrigin.CENTRE, vec(0.0, 0.0));
        Sprite mask =
                layer.createSprite("sb/trademark/p.png", OsbOrigin.CENTRE, vec(0.0, 0.0));
        Sprite mask2 =
                layer.createSprite("sb/trademark/p.png", OsbOrigin.CENTRE, vec(0.0, 0.0));
        layer.createSample("sb/trademark/voicetag2.ogg", startTime - 10000.0, 90.0);

        bg.scaleVec(startTime - 10000.0, vec(WIDTH, HEIGHT));
        bg.fade(startTime - 10000.0, startTime - 9000.0, 0.0, 1.0);
        bg.fade(startTime - 800.0, startTime, 1.0, 0.0);
        Vector2 position = vec(320.0, 240.0);
        logo2.move(startTime - 7200.0, position);
        logo2.color(startTime - 7200.0, toColor4(BLACK));
        logo2.scale(
                OsbEasing.OUT_SINE, startTime - 7200.0, startTime - 6300.0, 0.4, 0.5);
        logo2.fade(startTime - 7200.0, startTime - 6800.0, 0.0, 0.4);
        logo2.fade(startTime - 7200.0, startTime - 6300.0, 0.4, 0.0);
        logo.move(startTime - 7200.0, position);
        logo.scale(OsbEasing.OUT_BACK, startTime - 7200.0, startTime - 6300.0, 0.6, 0.5);
        logo.fade(startTime - 7200.0, startTime - 6300.0, 0.0, 1.0);
        logo.fade(startTime - 1300.0, startTime - 800.0, 1.0, 0.0);

        double sTime = startTime - 9000.0;
        double stop = startTime - 7200.0;
        Layer particleLayer = generator.getLayer("trademark particles", OsbLayer.BACKGROUND);
        for (int index = 0; index < 50; index++) {
            Sprite sprite =
                    particleLayer.createSprite(
                            "sb/trademark/c.png", OsbOrigin.CENTRE, vec(0.0, 0.0));
            double radiusStart = ri(600, 854);
            double radiusEnd = ri(200, 400);
            double angle = rnd(0.0, Math.PI * 2.0);
            AngelicCore.Vec2 startPos =
                    new AngelicCore.Vec2(
                            320.0 + Math.cos(angle) * radiusStart,
                            240.0 + Math.sin(angle) * radiusStart);
            AngelicCore.Vec2 center =
                    new AngelicCore.Vec2(320.0 + Math.cos(angle), 240.0 + Math.sin(angle));
            AngelicCore.Vec2 endPos =
                    new AngelicCore.Vec2(
                            320.0 + Math.cos(angle) * radiusEnd,
                            240.0 + Math.sin(angle) * radiusEnd);
            double fade = rnd(0.2, 1.0);
            double scale = rnd(0.1, 0.5);
            int delay = ri(0, 2000);
            sprite.scale(sTime - 1000.0, scale);
            sprite.scale(sTime + delay, stop, scale, scale * rnd(1.5, 4.0));
            sprite.scale(stop, scale);
            sprite.color(sTime - 1000.0, toColor4(BLACK));
            sprite.move(
                    OsbEasing.OUT_SINE,
                    sTime - 1000.0,
                    sTime + delay,
                    AngelicCore.toVector(startPos),
                    AngelicCore.toVector(center));
            sprite.move(
                    OsbEasing.OUT_ELASTIC,
                    stop,
                    stop + 2000.0,
                    AngelicCore.toVector(center),
                    AngelicCore.toVector(endPos));
            double fadeStart = sTime - ri(500, 1000);
            sprite.fade(fadeStart, sTime, 0.0, fade);
            sprite.fade(startTime - 1300.0, startTime - 800.0, fade, 0.0);
            mask.rotate(stop + 1400.0, deg(20.0));
            mask.scaleVec(stop + 1400.0, vec(30.0, logoHeight * 0.5 + 30.0));
            mask.move(
                    OsbEasing.IN_OUT_EXPO,
                    stop + 1400.0,
                    stop + 2900.0,
                    vec(320.0 + logoWidth / 2.7, 235.0),
                    vec(320.0 - logoWidth / 2.7, 235.0));
            mask2.rotate(stop + 2500.0, deg(100.0));
            mask2.scaleVec(stop + 2500.0, vec(30.0, logoWidth * 0.5 + 30.0));
            mask2.move(
                    OsbEasing.IN_OUT_EXPO,
                    stop + 2500.0,
                    stop + 4000.0,
                    vec(320.0, 235.0 - logoHeight * 0.5),
                    vec(320.0, 235.0 + logoHeight * 0.5));
        }
    }

    /** Authors the full-screen additive pixel pulses on the beat hits. */
    static void authorPulses(Generator generator) throws Exception {
        seedRng(0);
        Layer pulsesLayer = generator.getLayer("pulses", OsbLayer.OVERLAY);
        Layer foreground = generator.getLayer("pulses foreground", OsbLayer.FOREGROUND);
        Vector2 scale = vec(WIDTH, HEIGHT);
        pulseOut(
                pulsesLayer,
                new int[] {73613, 88158, 103158, 219067, 233613, 248158, 277249, 291795},
                1000.0,
                0.35,
                ANTIQUE_WHITE,
                true,
                scale);
        pulseIn(pulsesLayer, new int[] {117249}, 500.0, 0.35, ANTIQUE_WHITE, true, scale);
        pulseOut(pulsesLayer, new int[] {117249}, 3000.0, 0.35, ANTIQUE_WHITE, true, scale);
        pulseOut(pulsesLayer, new int[] {175431}, 5000.0, 0.15, ANTIQUE_WHITE, true, scale);
        pulseOut(pulsesLayer, new int[] {189976}, 5000.0, 0.05, ANTIQUE_WHITE, true, scale);
        pulseIn(foreground, new int[] {59067}, INT_BEAT * 4.0, 1.0, WHITE, false, scale);
        pulseOut(foreground, new int[] {59067}, INT_BEAT * 4.0, 0.35, ANTIQUE_WHITE, true, scale);
        pulseIn(foreground, new int[] {204522}, INT_BEAT * 4.0, 1.0, WHITE, false, scale);
        pulseOut(foreground, new int[] {204522}, INT_BEAT * 3.0, 1.0, WHITE, false, scale);
        pulseOut(pulsesLayer, new int[] {204522}, INT_BEAT * 3.0, 0.35, ANTIQUE_WHITE, true, scale);
    }

    private static void pulseOut(
            Layer layer,
            int[] hits,
            double fadeTime,
            double fade,
            AngelicCore.Color color,
            boolean additive,
            Vector2 scale)
            throws Exception {
        for (int hit : hits) {
            Sprite sprite =
                    layer.createSprite("sb/pixel.png", OsbOrigin.CENTRE, vec(320.0, 240.0));
            if (color.r() != 1.0 || color.g() != 1.0 || color.b() != 1.0) {
                sprite.color((double) hit, toColor4(color));
            }
            if (additive) {
                sprite.additive((double) hit, hit + fadeTime);
            }
            sprite.fade((double) hit, hit + fadeTime, fade, 0.0);
            sprite.scaleVec((double) hit, scale);
        }
    }

    private static void pulseIn(
            Layer layer,
            int[] hits,
            double fadeTime,
            double fade,
            AngelicCore.Color color,
            boolean additive,
            Vector2 scale)
            throws Exception {
        for (int hit : hits) {
            Sprite sprite =
                    layer.createSprite("sb/pixel.png", OsbOrigin.CENTRE, vec(320.0, 240.0));
            if (color.r() != 1.0 || color.g() != 1.0 || color.b() != 1.0) {
                sprite.color((double) hit, toColor4(color));
            }
            if (additive) {
                sprite.additive(hit - fadeTime, (double) hit);
            }
            sprite.fade(hit - fadeTime, (double) hit, 0.0, fade);
            sprite.scaleVec((double) hit, scale);
        }
    }

    /** Authors one looping 2D particle effect with visibility culling. */
    static void authorParticleEffect(
            Generator generator,
            Integer seed,
            double start,
            double end,
            AngelicBeatmap.ParticleOptions options)
            throws Exception {
        if (seed != null) {
            seedRng(seed);
        }
        end = Math.min(end, AUDIO_DURATION);
        start = Math.min(start, end);
        double duration = end - start;
        double loopCount = Math.max(1.0, Math.floor(duration / options.lifetime()));
        Layer layer = generator.getLayer(options.layerName(), options.osbLayer());
        for (int index = 0; index < options.particleCount(); index++) {
            double spawnAngle = rnd(0.0, Math.PI * 2.0);
            double spawnDistance = options.spawnSpread() * Math.sqrt(rnd(0.0, 1.0));
            double speed =
                    options.varyingSpeed()
                            ? options.speed() * rnd(0.5, 1.5)
                            : options.speed();
            double moveAngle =
                    deg(
                            options.angle()
                                    + rnd(-options.angleSpread(), options.angleSpread()) * 0.5);
            double moveDistance = speed * options.lifetime() * 0.001;
            double spriteRotation = moveAngle + deg(options.rotation());
            AngelicCore.Vec2 startPosition =
                    new AngelicCore.Vec2(
                            options.spawnOrigin().x() + Math.cos(spawnAngle) * spawnDistance,
                            options.spawnOrigin().y() + Math.sin(spawnAngle) * spawnDistance);
            AngelicCore.Vec2 endPositionReal =
                    new AngelicCore.Vec2(
                            startPosition.x() + Math.cos(moveAngle) * moveDistance,
                            startPosition.y() + Math.sin(moveAngle) * moveDistance);
            AngelicCore.Vec2 endPosition =
                    new AngelicCore.Vec2(
                            endPositionReal.x(),
                            clamp(endPositionReal.y(), options.cutoffAtY(), 1000.0));
            double loopDuration = duration / loopCount;
            double startTime = start + (index * loopDuration) / options.particleCount();
            double endTime = startTime + loopDuration * loopCount;
            double scaleX;
            double scaleY;
            if (options.feather()) {
                scaleX = options.scale().x() * rnd(0.5, 1.5);
                scaleY = options.scale().y() * rnd(0.5, 1.5);
            } else {
                double shift = rnd(0.5, 1.2);
                scaleX = options.scale().x() * shift;
                scaleY = options.scale().y() * shift;
            }
            int featherIndex = options.feather() ? ri(1, 4) : 0;
            int flipH = options.feather() ? ri(0, 20) : 0;
            String path =
                    options.feather()
                            ? "sb/feather/feather" + featherIndex + ".png"
                            : options.path();
            double[] bitmap = AngelicBeatmap.bitmapSize(path);
            if (!inScreenBounds(
                    bitmap[0],
                    bitmap[1],
                    startPosition,
                    endPosition,
                    spriteRotation,
                    new AngelicCore.Vec2(scaleX, scaleY),
                    options.origin(),
                    loopDuration)) {
                continue;
            }
            AngelicCore.Color color = options.color();
            if (options.colorVariance() > 0.0) {
                double variance = clamp(options.colorVariance(), 0.0, 1.0);
                double[] hsl = rgbToHsl(color);
                double h = hsl[0];
                double s = hsl[1];
                double l = hsl[2];
                double sMin = Math.max(0.0, s - variance * 0.5);
                double sMax = Math.min(sMin + variance, 1.0);
                double vMin = Math.max(0.0, l - variance * 0.5);
                double vMax = Math.min(vMin + variance, 1.0);
                double sRand = rnd(sMin, sMax);
                double vRand = rnd(vMin, vMax);
                color = hslToRgb(h, sRand, vRand, color.a());
            }
            Sprite sprite = layer.createSprite(path, options.origin(), vec(0.0, 0.0));
            if (options.feather()) {
                if (spriteRotation != 0.0) {
                    double rotStart = rnd(-spriteRotation, spriteRotation);
                    double rotEnd = rnd(-spriteRotation, spriteRotation);
                    sprite.rotate(startTime, endTime, rotStart, rotEnd);
                }
            } else if (spriteRotation != 0.0) {
                sprite.rotate(startTime, spriteRotation);
            }
            if (color.r() != 1.0 || color.g() != 1.0 || color.b() != 1.0) {
                sprite.color(startTime, toColor4(color));
            }
            if (scaleX != 1.0 || scaleY != 1.0) {
                if (scaleX != scaleY) {
                    sprite.scaleVec(startTime, vec(scaleX, scaleY));
                } else {
                    sprite.scale(startTime, scaleX);
                }
            }
            if (options.additive()) {
                sprite.additive(startTime, endTime);
            }
            if (options.feather() && flipH > 10) {
                sprite.flipH(startTime, endTime);
            }
            sprite.startLoopGroup(startTime, loopCount);
            sprite.fade(OsbEasing.OUT, 0.0, loopDuration * 0.2, 0.0, color.a());
            sprite.fade(OsbEasing.IN, loopDuration * 0.8, loopDuration, color.a(), 0.0);
            sprite.move(
                    options.easing(),
                    0.0,
                    loopDuration,
                    AngelicCore.toVector(startPosition),
                    AngelicCore.toVector(endPosition));
            sprite.endGroup();
        }
    }

    /** Authors the 2D phyllotaxis (golden-spiral) feather swirls. */
    static void authorPhyllotaxis(Generator generator) throws Exception {
        seedRng(2);
        Layer layer = generator.getLayer("phyllotaxis", OsbLayer.BACKGROUND);
        double startTime = 262704.0;
        double endTime = 291795.0;
        Sprite bg =
                layer.createSprite("sb/pixel.png", OsbOrigin.CENTRE, vec(320.0, 240.0));
        bg.scaleVec(startTime, vec(WIDTH, HEIGHT));
        bg.fade(startTime, startTime + 150.0, 0.0, 1.0);
        bg.fade(endTime, endTime + 1500.0, 1.0, 0.0);
        Sprite overlay =
                layer.createSprite("sb/highlight.png", OsbOrigin.CENTRE, vec(320.0, 240.0));
        overlay.scale(startTime, 0.6);
        overlay.color(
                startTime,
                new AngelicCore.Color(233.0 / 255.0, 233.0 / 255.0, 233.0 / 255.0, 1.0)
                        .toColor4());
        overlay.fade(startTime, startTime + 1500.0, 0.0, 1.0);
        overlay.fade(endTime, endTime + 50.0, 1.0, 0.0);
        double duration = endTime - startTime;
        double smoothness = 5000.0;
        for (int amount = 0; amount < 15; amount++) {
            double start =
                    startTime + ri(0, (int) Math.floor(duration / 6.0));
            double end =
                    endTime - ri(0, (int) Math.floor(duration / 6.0));
            int count = ri(40, 70);
            double angle = rnd(-5.0, 6.0);
            int spacing = ri(5, 20);
            AngelicCore.Vec2 center = new AngelicCore.Vec2(ri(100, 600), ri(50, 430));
            boolean oppositeAngle = angle <= 0.0;
            double angleStep = 0.000001;
            for (int index = 0; index < count; index++) {
                List<double[]> frames = new ArrayList<>();
                double radius = spacing * Math.sqrt(index);
                for (double t = start; t < end; t += smoothness) {
                    double theta =
                            index * (deg(angle) + angleStep * (start - t));
                    double actual = oppositeAngle ? -theta : theta;
                    frames.add(
                            new double[] {
                                t,
                                radius * Math.cos(actual) + center.x(),
                                radius * Math.sin(actual) + center.y()
                            });
                }
                int featherVariant = ri(2, 4);
                String path = "sb/feather/feather" + featherVariant + ".png";
                Sprite sprite = layer.createSprite(path, OsbOrigin.CENTRE, vec(0.0, 0.0));
                double timePerSprite = 10.0;
                sprite.fade(
                        start + timePerSprite * index - 200.0,
                        start + timePerSprite * index,
                        0.0,
                        1.0);
                sprite.fade(
                        end - timePerSprite * index - 200.0,
                        end - timePerSprite * index,
                        1.0,
                        0.0);
                for (int frame = 0; frame < frames.size() - 1; frame++) {
                    double[] a = frames.get(frame);
                    double[] b = frames.get(frame + 1);
                    sprite.move(a[0], b[0], vec(a[1], a[2]), vec(b[1], b[2]));
                }
                double scaleMultiplier = rnd(0.1, 1.0);
                double realScaling = rnd(0.03, 0.3);
                sprite.scale(
                        start + timePerSprite * index,
                        start + timePerSprite * index + 200.0,
                        0.03 * scaleMultiplier,
                        realScaling * scaleMultiplier);
                double rotationAngle = rnd(0.0, 360.0);
                sprite.rotate(start, end, deg(rotationAngle), deg(rotationAngle));
                double black = rnd(0.0, 0.25);
                sprite.color(
                        (double) index,
                        new AngelicCore.Color(black, black, black, 1.0).toColor4());
            }
        }
    }
}
