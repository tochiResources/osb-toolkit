package storyboard.angelic;

import static moe.tochi.osbtk.client.core.Math.cos;
import static moe.tochi.osbtk.client.core.Math.floor;
import static moe.tochi.osbtk.client.core.Math.radians;
import static moe.tochi.osbtk.client.core.Math.sin;
import static moe.tochi.osbtk.client.core.Math.sqrt;

import java.util.ArrayList;
import java.util.List;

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

/** 2D phyllotaxis (golden-spiral) feather swirls for the Angelic Layer pipeline. */
final class AngelicPhyllotaxis {
    private AngelicPhyllotaxis() {}

    private record Frame(double time, double x, double y) {}

    static void addPhyllotaxis(Generator generator) throws ApiException {
        // ## Backdrop

        generator.seed(2L);
        Layer2d layer = generator.getLayer2d("phyllotaxis", OsbLayer.BACKGROUND);
        double startTime = 262704.0;
        double endTime = 291795.0;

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

        bg.fade(startTime, startTime + 150.0, 0.0, 1.0);
        bg.fade(endTime, endTime + 1500.0, 1.0, 0.0);

        Sprite2d overlay =
                layer.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/highlight.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        overlay.move(0.0, new Vector2(320.0, 240.0));
        overlay.scale(startTime, 0.6);
        overlay.color(startTime, Color4.fromRgba8(233, 233, 233, 255));
        overlay.fade(startTime, startTime + 1500.0, 0.0, 1.0);
        overlay.fade(endTime, endTime + 50.0, 1.0, 0.0);

        // ## Feather spirals

        double duration = endTime - startTime;

        // Feather spirals: each spiral places its feathers like seeds in a sunflower (radius grows
        // with the square root of the index), turning slowly over time. The path is sampled every
        // `smoothness` ms.
        double smoothness = 5000.0;

        for (int amount = 0; amount < 15; amount++) {
            double start =
                    startTime
                            + generator
                                    .randomInt(0L, (long) floor(duration / 6.0))
                                    .getValue();

            double end =
                    endTime
                            - generator
                                    .randomInt(0L, (long) floor(duration / 6.0))
                                    .getValue();

            int count = generator.randomInt(40L, 70L).getValue().intValue();
            double angle = generator.random(-5.0, 6.0);
            double angleRadians = radians(angle);
            int spacing = generator.randomInt(5L, 20L).getValue().intValue();
            double centerX = generator.randomInt(100L, 600L).getValue();
            double centerY = generator.randomInt(50L, 430L).getValue();
            List<List<Frame>> points = new ArrayList<>(count);

            for (int index = 0; index < count; index++) {
                points.add(new ArrayList<>());
            }

            boolean oppositeAngle = angle <= 0.0;
            double angleStep = 0.000001;

            for (int index = 0; index < count; index++) {
                double radius = spacing * sqrt((double) index);

                for (double t = start; t < end; t += smoothness) {
                    double theta = index * (angleRadians + angleStep * (start - t));
                    double actual = oppositeAngle ? -theta : theta;

                    points.get(index)
                            .add(
                                    new Frame(
                                            t,
                                            radius * cos(actual) + centerX,
                                            radius * sin(actual) + centerY));
                }
            }

            for (int index = 0; index < count; index++) {
                Sprite2d sprite =
                        layer.createSprite(
                                Layer2dSpriteCreateOptions.builder()
                                        .texturePath(
                                                "sb/feather/feather"
                                                        + generator.randomInt(2L, 4L).getValue()
                                                        + ".png")
                                        .origin(OsbOrigin.CENTRE)
                                        .build());

                sprite.move(0.0, new Vector2(0.0, 0.0));

                // Feathers appear one after another, 10 ms apart, and leave in reverse order.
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

                List<Frame> frames = points.get(index);

                for (int frame = 0; frame < frames.size() - 1; frame++) {
                    Frame a = frames.get(frame);
                    Frame b = frames.get(frame + 1);

                    sprite.move(
                            a.time(),
                            b.time(),
                            new Vector2(a.x(), a.y()),
                            new Vector2(b.x(), b.y()));
                }

                double scaleMultiplier = generator.random(0.1, 1.0);
                double realScaling = generator.random(0.03, 0.3);

                sprite.scale(
                        start + timePerSprite * index,
                        start + timePerSprite * index + 200.0,
                        0.03 * scaleMultiplier,
                        realScaling * scaleMultiplier);

                double rotationAngle = generator.random(0.0, 360.0);
                double rotationRadians = radians(rotationAngle);
                sprite.rotate(start, end, rotationRadians, rotationRadians);
                double black = generator.random(0.0, 0.25);
                sprite.color((double) index, new Color4(black, black, black, 1.0));
            }
        }
    }
}
