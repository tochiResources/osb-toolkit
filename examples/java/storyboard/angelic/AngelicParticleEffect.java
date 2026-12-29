package storyboard.angelic;

import static moe.tochi.osbtk.client.core.Color.fromHsl;
import static moe.tochi.osbtk.client.core.Color.toHsl;
import static moe.tochi.osbtk.client.core.Math.PI;
import static moe.tochi.osbtk.client.core.Math.clamp;
import static moe.tochi.osbtk.client.core.Math.cos;
import static moe.tochi.osbtk.client.core.Math.floor;
import static moe.tochi.osbtk.client.core.Math.lerp;
import static moe.tochi.osbtk.client.core.Math.max;
import static moe.tochi.osbtk.client.core.Math.min;
import static moe.tochi.osbtk.client.core.Math.radians;
import static moe.tochi.osbtk.client.core.Math.sin;
import static moe.tochi.osbtk.client.core.Math.sqrt;
import static moe.tochi.osbtk.client.core.Origin.getOriginVector;
import static moe.tochi.osbtk.client.core.Origin.inScreenBounds;

import java.nio.file.Path;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.client.Layer2dSpriteCreateOptions;
import moe.tochi.osbtk.client.Node2dLoopOptions;
import moe.tochi.osbtk.client.libraries.Image;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.Layer2d;
import moe.tochi.osbtk.client.runtime.Sprite2d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ImageInfo;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector4;

/**
 * Reusable 2D particle effect (slow particles and feather bursts) for the
 * Angelic Layer pipeline.
 */
final class AngelicParticleEffect {
    private AngelicParticleEffect() {}

    static final class ParticleOptions {
        private final String path;
        private final OsbOrigin origin;
        private final Vector2 scale;
        private final double rotation;
        private final Color4 color;
        private final double colorVariance;
        private final boolean additive;
        private final int particleCount;
        private final double lifetime;
        private final Vector2 spawnOrigin;
        private final double spawnSpread;
        private final double angle;
        private final double cutoffAtY;
        private final double angleSpread;
        private final double speed;
        private final OsbEasing easing;
        private final String layerName;
        private final OsbLayer osbLayer;
        private final boolean varyingSpeed;
        private final boolean feather;

        private ParticleOptions(
                String path,
                OsbOrigin origin,
                Vector2 scale,
                double rotation,
                Color4 color,
                double colorVariance,
                boolean additive,
                int particleCount,
                double lifetime,
                Vector2 spawnOrigin,
                double spawnSpread,
                double angle,
                double cutoffAtY,
                double angleSpread,
                double speed,
                OsbEasing easing,
                String layerName,
                OsbLayer osbLayer,
                boolean varyingSpeed,
                boolean feather) {
            this.path = path;
            this.origin = origin;
            this.scale = scale;
            this.rotation = rotation;
            this.color = color;
            this.colorVariance = colorVariance;
            this.additive = additive;
            this.particleCount = particleCount;
            this.lifetime = lifetime;
            this.spawnOrigin = spawnOrigin;
            this.spawnSpread = spawnSpread;
            this.angle = angle;
            this.cutoffAtY = cutoffAtY;
            this.angleSpread = angleSpread;
            this.speed = speed;
            this.easing = easing;
            this.layerName = layerName;
            this.osbLayer = osbLayer;
            this.varyingSpeed = varyingSpeed;
            this.feather = feather;
        }

        private ParticleOptions with(
                Color4 color, double colorVariance, double angle) {
            return new ParticleOptions(
                    path,
                    origin,
                    scale,
                    rotation,
                    color,
                    colorVariance,
                    additive,
                    particleCount,
                    lifetime,
                    spawnOrigin,
                    spawnSpread,
                    angle,
                    cutoffAtY,
                    angleSpread,
                    speed,
                    easing,
                    layerName,
                    osbLayer,
                    varyingSpeed,
                    feather);
        }

        private ParticleOptions withParticleBottom() {
            return new ParticleOptions(
                    "sb/p.png",
                    origin,
                    new Vector2(0.005, 0.005),
                    rotation,
                    color,
                    colorVariance,
                    additive,
                    200,
                    lifetime,
                    spawnOrigin,
                    spawnSpread,
                    angle,
                    cutoffAtY,
                    angleSpread,
                    50.0,
                    easing,
                    "particles bottom",
                    OsbLayer.BACKGROUND,
                    varyingSpeed,
                    feather);
        }

        private ParticleOptions withParticleTop() {
            return new ParticleOptions(
                    "sb/p.png",
                    origin,
                    new Vector2(0.01, 0.01),
                    rotation,
                    color,
                    colorVariance,
                    additive,
                    100,
                    lifetime,
                    spawnOrigin,
                    spawnSpread,
                    angle,
                    cutoffAtY,
                    angleSpread,
                    50.0,
                    easing,
                    "particles top",
                    OsbLayer.OVERLAY,
                    varyingSpeed,
                    feather);
        }

        String path() {
            return path;
        }

        OsbOrigin origin() {
            return origin;
        }

        Vector2 scale() {
            return scale;
        }

        double rotation() {
            return rotation;
        }

        Color4 color() {
            return color;
        }

        double colorVariance() {
            return colorVariance;
        }

        boolean additive() {
            return additive;
        }

        int particleCount() {
            return particleCount;
        }

        double lifetime() {
            return lifetime;
        }

        Vector2 spawnOrigin() {
            return spawnOrigin;
        }

        double spawnSpread() {
            return spawnSpread;
        }

        double angle() {
            return angle;
        }

        double cutoffAtY() {
            return cutoffAtY;
        }

        double angleSpread() {
            return angleSpread;
        }

        double speed() {
            return speed;
        }

        OsbEasing easing() {
            return easing;
        }

        String layerName() {
            return layerName;
        }

        OsbLayer osbLayer() {
            return osbLayer;
        }

        boolean varyingSpeed() {
            return varyingSpeed;
        }

        boolean feather() {
            return feather;
        }
    }

    // ## Particle presets

    static final ParticleOptions FEATHER_A =
            new ParticleOptions(
                    "sb/feather/feather1.png",
                    OsbOrigin.CENTRE,
                    new Vector2(0.05, 0.05),
                    360.0,
                    new Color4(0.7372549, 0.9333334, 1.0, 0.1),
                    0.2,
                    true,
                    200,
                    5000.0,
                    new Vector2(320.0, 200.0),
                    100.0,
                    -20.0,
                    0.0,
                    20.0,
                    50.0,
                    OsbEasing.NONE,
                    "feathers",
                    OsbLayer.FOREGROUND,
                    true,
                    true);

    static final ParticleOptions FEATHER_B =
            FEATHER_A.with(
                    new Color4(0.7399999, 0.93500006, 1.0, 0.10333328),
                    0.6,
                    -160.0);

    static final ParticleOptions SLOW_OPTIONS =
            new ParticleOptions(
                    "sb/p.png",
                    OsbOrigin.CENTRE,
                    new Vector2(0.01, 0.01),
                    0.0,
                    Color4.WHITE,
                    0.0,
                    true,
                    150,
                    10000.0,
                    new Vector2(320.0, 480.0),
                    360.0,
                    -90.0,
                    300.0,
                    60.0,
                    10.0,
                    OsbEasing.NONE,
                    "",
                    OsbLayer.BACKGROUND,
                    false,
                    false);

    static final ParticleOptions PARTICLE_BOTTOM =
            SLOW_OPTIONS.withParticleBottom();

    static final ParticleOptions PARTICLE_TOP =
            PARTICLE_BOTTOM.withParticleTop();

    static void addParticleEffect(
            Generator generator,
            Integer seed,
            double start,
            double end,
            ParticleOptions options)
            throws ApiException {
        if (seed != null) {
            generator.seed(seed.longValue());
        }

        double audioDuration = generator.audioDuration();

        if (audioDuration > 0) {
            end = min(end, audioDuration);
        }

        start = min(start, end);
        double duration = end - start;
        double loopCount = max(1.0, floor(duration / options.lifetime()));

        String layerName =
                options.layerName().isEmpty()
                        ? options.osbLayer().getValue()
                        : options.layerName();

        Layer2d layer = generator.getLayer2d(layerName, options.osbLayer());

        for (int index = 0; index < options.particleCount(); index++) {
            // Spawn at a random point around the emitter and fly at the emitter's angle, give or
            // take half its spread.
            double spawnAngle = generator.random(0.0, PI * 2.0);
            double spawnDistance = sqrt(generator.random(0.0, 1.0)) * options.spawnSpread();

            double speed =
                    options.varyingSpeed()
                            ? options.speed() * generator.random(0.5, 1.5)
                            : options.speed();

            double moveAngle =
                    radians(
                            options.angle()
                                    + generator.random(
                                                    -options.angleSpread(),
                                                    options.angleSpread())
                                            * 0.5);
            double moveDistance = speed * options.lifetime() * 0.001;
            double spriteRotation = moveAngle + radians(options.rotation());

            double startX =
                    options.spawnOrigin().getX() + cos(spawnAngle) * spawnDistance;

            double startY =
                    options.spawnOrigin().getY() + sin(spawnAngle) * spawnDistance;

            double endPositionRealX = startX + cos(moveAngle) * moveDistance;
            double endPositionRealY = startY + sin(moveAngle) * moveDistance;
            double endX = endPositionRealX;
            double endY = clamp(endPositionRealY, options.cutoffAtY(), 1000.0);
            double loopDuration = duration / loopCount;
            double startTime = start + (index * loopDuration) / options.particleCount();
            double endTime = startTime + loopDuration * loopCount;
            double scaleX;
            double scaleY;

            if (options.feather()) {
                scaleX = options.scale().getX() * generator.random(0.5, 1.5);
                scaleY = options.scale().getY() * generator.random(0.5, 1.5);
            } else {
                double shift = generator.random(0.5, 1.2);
                scaleX = options.scale().getX() * shift;
                scaleY = options.scale().getY() * shift;
            }

            long featherIndex =
                    options.feather() ? generator.randomInt(1L, 4L).getValue() : 0L;

            long flipH = options.feather() ? generator.randomInt(0L, 20L).getValue() : 0L;

            String path =
                    options.feather()
                            ? "sb/feather/feather" + featherIndex + ".png"
                            : options.path();

            ImageInfo bitmap =
                    Image.info(Path.of(AngelicBeatmap.MAPSET_DIRECTORY).resolve(path).toString());

            double bitmapWidth = bitmap.getWidth();
            double bitmapHeight = bitmap.getHeight();

            Vector2 originVector =
                    getOriginVector(options.origin(), bitmapWidth, bitmapHeight);

            Vector2 size = new Vector2(bitmapWidth * scaleX, bitmapHeight * scaleY);

            // Skip a particle whose whole flight stays off screen.
            boolean visible = false;

            for (double time = 0.0; time < loopDuration; time += 200.0) {
                double progress = loopDuration == 0.0 ? 0.0 : time / loopDuration;

                Vector2 position = new Vector2(
                        lerp(startX, endX, progress), lerp(startY, endY, progress));

                if (inScreenBounds(position, size, spriteRotation, originVector)) {
                    visible = true;
                    break;
                }
            }

            if (!visible) {
                continue;
            }

            Color4 color = options.color();

            if (options.colorVariance() > 0.0) {
                // Vary the saturation and lightness around the base color, keeping the hue.
                double variance = clamp(options.colorVariance(), 0.0, 1.0);
                Vector4 hsl = toHsl(color);
                double sMin = max(0.0, hsl.getY() - variance * 0.5);
                double sMax = min(sMin + variance, 1.0);
                double vMin = max(0.0, hsl.getZ() - variance * 0.5);
                double vMax = min(vMin + variance, 1.0);

                color =
                        fromHsl(
                                new Vector4(
                                        hsl.getX(),
                                        generator.random(sMin, sMax),
                                        generator.random(vMin, vMax),
                                        color.getA()));
            }

            Sprite2d sprite =
                    layer.createSprite(
                            Layer2dSpriteCreateOptions.builder()
                                    .texturePath(path)
                                    .origin(options.origin())
                                    .build());

            sprite.move(0.0, new Vector2(0.0, 0.0));

            if (options.feather()) {
                if (spriteRotation != 0.0) {
                    double rotationStart = generator.random(-spriteRotation, spriteRotation);
                    double rotationEnd = generator.random(-spriteRotation, spriteRotation);
                    sprite.rotate(startTime, endTime, rotationStart, rotationEnd);
                }
            } else if (spriteRotation != 0.0) {
                sprite.rotate(startTime, spriteRotation);
            }

            if (color.getR() != 1.0 || color.getG() != 1.0 || color.getB() != 1.0) {
                sprite.color(startTime, color);
            }

            if (scaleX != 1.0 || scaleY != 1.0) {
                if (scaleX != scaleY) {
                    sprite.scaleVec(startTime, new Vector2(scaleX, scaleY));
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

            sprite.startLoopGroup(
                    Node2dLoopOptions.builder().count(loopCount).startTime(startTime).build());

            sprite.fade(OsbEasing.OUT, 0.0, loopDuration * 0.2, 0.0, color.getA());
            sprite.fade(OsbEasing.IN, loopDuration * 0.8, loopDuration, color.getA(), 0.0);

            sprite.move(
                    options.easing(),
                    0.0,
                    loopDuration,
                    new Vector2(startX, startY),
                    new Vector2(endX, endY));

            sprite.endGroup();
        }
    }
}
