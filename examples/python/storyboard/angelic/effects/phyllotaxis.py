"""2D phyllotaxis (golden-spiral) feather swirls for the Angelic Layer pipeline."""

from __future__ import annotations

from osbtk import Generator, Math, StoryboardField
from osbtk.models import Color4, OsbLayer, OsbOrigin, Vector2


def add_phyllotaxis(generator: Generator) -> None:
    # ## Backdrop

    generator.seed(2)
    layer = generator.get_layer2d("phyllotaxis", OsbLayer.BACKGROUND)
    start_time = 262704
    end_time = 291795
    bg = layer.create_sprite("sb/pixel.png", OsbOrigin.CENTRE)
    bg.move(0, Vector2(320, 240))

    bg.scale_vec(
        start_time,
        Vector2(StoryboardField.WidthWidescreen, StoryboardField.Height),
    )

    bg.fade(start_time, start_time + 150, 0, 1)
    bg.fade(end_time, end_time + 1500, 1, 0)
    overlay = layer.create_sprite("sb/highlight.png", OsbOrigin.CENTRE)
    overlay.move(0, Vector2(320, 240))
    overlay.scale(start_time, 0.6)
    overlay.color(start_time, Color4.from_rgba8(233, 233, 233))
    overlay.fade(start_time, start_time + 1500, 0, 1)
    overlay.fade(end_time, end_time + 50, 1, 0)

    # ## Feather spirals

    duration = end_time - start_time

    # Feather spirals: each spiral places its feathers like seeds in a sunflower (radius grows with
    # the square root of the index), turning slowly over time. The path is sampled every
    # `smoothness` ms.
    smoothness = 5000

    for _ in range(15):
        start = start_time + generator.random_int(0, int(Math.floor(duration / 6))).value
        end = end_time - generator.random_int(0, int(Math.floor(duration / 6))).value
        count = generator.random_int(40, 70).value
        angle = generator.random(-5.0, 6.0)
        angle_radians = Math.radians(angle)
        spacing = generator.random_int(5, 20).value

        center = Vector2(
            generator.random_int(100, 600).value,
            generator.random_int(50, 430).value,
        )

        points: list[list[tuple[float, Vector2]]] = [[] for _ in range(count)]
        opposite_angle = angle <= 0
        angle_step = 0.000001

        for index in range(count):
            radius = spacing * Math.sqrt(index)
            t = start

            while t < end:
                theta = index * (angle_radians + angle_step * (start - t))
                actual = -theta if opposite_angle else theta

                points[index].append(
                    (
                        t,
                        Vector2(
                            radius * Math.cos(actual) + center.x,
                            radius * Math.sin(actual) + center.y,
                        ),
                    )
                )

                t += smoothness
        for index in range(count):
            path = f"sb/feather/feather{generator.random_int(2, 4).value}.png"
            sprite = layer.create_sprite(path, OsbOrigin.CENTRE)
            sprite.move(0, Vector2(0, 0))

            # Feathers appear one after another, 10 ms apart, and leave in reverse order.
            time_per_sprite = 10

            sprite.fade(
                start + time_per_sprite * index - 200,
                start + time_per_sprite * index,
                0,
                1,
            )

            sprite.fade(
                end - time_per_sprite * index - 200,
                end - time_per_sprite * index,
                1,
                0,
            )

            frames = points[index]

            for frame in range(len(frames) - 1):
                a_time, a_pos = frames[frame]
                b_time, b_pos = frames[frame + 1]
                sprite.move(a_time, b_time, a_pos, b_pos)
            scale_multiplier = generator.random(0.1, 1)
            real_scaling = generator.random(0.03, 0.3)

            sprite.scale(
                start + time_per_sprite * index,
                start + time_per_sprite * index + 200,
                0.03 * scale_multiplier,
                real_scaling * scale_multiplier,
            )

            rotation_angle = generator.random(0, 360)
            rotation_radians = Math.radians(rotation_angle)
            sprite.rotate(start, end, rotation_radians, rotation_radians)
            black = generator.random(0, 0.25)
            sprite.color(index, Color4(black, black, black, 1))
