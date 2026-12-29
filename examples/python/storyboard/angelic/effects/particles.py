"""Reusable 2D particle effect (slow particles and feather bursts).

The effect culls off-screen spawns with the SDK image metadata and origin
bounds helpers, and samples beat durations and audio length from the runtime.
"""

from __future__ import annotations

from dataclasses import dataclass, replace

from osbtk import Generator, Math, Origin, client

from osbtk.models import (
    Color4,
    OsbEasing,
    OsbLayer,
    OsbOrigin,
    Vector2,
    Vector4,
)

from ..beatmap import MAPSET_DIRECTORY


@dataclass(frozen=True)
class ParticleOptions:
    path: str
    origin: OsbOrigin
    scale: Vector2
    rotation: float
    color: Color4
    color_variance: float
    additive: bool
    particle_count: int
    lifetime: float
    spawn_origin: Vector2
    spawn_spread: float
    angle: float
    cutoff_at_y: float
    angle_spread: float
    speed: float
    easing: OsbEasing
    layer_name: str
    osb_layer: OsbLayer
    varying_speed: bool = False
    feather: bool = False


# ## Particle presets

FEATHER_A = ParticleOptions(
    path="sb/feather/feather1.png",
    origin=OsbOrigin.CENTRE,
    scale=Vector2(0.05, 0.05),
    rotation=360,
    color=Color4(0.7372549, 0.9333334, 1, 0.1),
    color_variance=0.2,
    additive=True,
    particle_count=200,
    lifetime=5000,
    spawn_origin=Vector2(320, 200),
    spawn_spread=100,
    angle=-20,
    cutoff_at_y=0,
    angle_spread=20,
    speed=50,
    easing=OsbEasing.NONE,
    layer_name="feathers",
    osb_layer=OsbLayer.FOREGROUND,
    varying_speed=True,
    feather=True,
)

FEATHER_B = replace(
    FEATHER_A,
    color=Color4(0.7399999, 0.93500006, 1, 0.10333328),
    color_variance=0.6,
    angle=-160,
)

SLOW_OPTIONS = ParticleOptions(
    path="sb/p.png",
    origin=OsbOrigin.CENTRE,
    scale=Vector2(0.01, 0.01),
    rotation=0,
    color=Color4.White,
    color_variance=0,
    additive=True,
    particle_count=150,
    lifetime=10000,
    spawn_origin=Vector2(320, 480),
    spawn_spread=360,
    angle=-90,
    cutoff_at_y=300,
    angle_spread=60,
    speed=10,
    easing=OsbEasing.NONE,
    layer_name="",
    osb_layer=OsbLayer.BACKGROUND,
)

PARTICLE_BOTTOM = replace(
    SLOW_OPTIONS,
    path="sb/p.png",
    scale=Vector2(0.005, 0.005),
    particle_count=200,
    speed=50,
    layer_name="particles bottom",
    osb_layer=OsbLayer.BACKGROUND,
)

PARTICLE_TOP = replace(
    PARTICLE_BOTTOM,
    scale=Vector2(0.01, 0.01),
    particle_count=100,
    layer_name="particles top",
    osb_layer=OsbLayer.OVERLAY,
)


def add_particle_effect(
    generator: Generator,
    seed: int | None,
    start: float,
    end: float,
    options: ParticleOptions,
) -> None:
    if seed is not None:
        generator.seed(seed)
    audio_duration = generator.audio_duration()

    if audio_duration > 0:
        end = min(end, audio_duration)
    start = min(start, end)
    duration = end - start

    # ## Particle loop

    loop_count = max(1, int(Math.floor(duration / options.lifetime)))
    layer_name = options.layer_name or options.osb_layer.value
    layer = generator.get_layer2d(layer_name, options.osb_layer)

    for index in range(options.particle_count):
        # Spawn at a random point around the emitter and fly at the emitter's angle, give or take
        # half its spread.
        spawn_angle = generator.random(0, Math.PI * 2)
        spawn_distance = Math.sqrt(generator.random(0, 1)) * options.spawn_spread

        speed = (
            options.speed * generator.random(0.5, 1.5) if options.varying_speed else options.speed
        )

        move_angle = Math.radians(
            options.angle + generator.random(-options.angle_spread, options.angle_spread) * 0.5
        )

        move_distance = speed * options.lifetime * 0.001
        sprite_rotation = move_angle + Math.radians(options.rotation)

        start_position = Vector2(
            options.spawn_origin.x + Math.cos(spawn_angle) * spawn_distance,
            options.spawn_origin.y + Math.sin(spawn_angle) * spawn_distance,
        )

        end_position_real = Vector2(
            start_position.x + Math.cos(move_angle) * move_distance,
            start_position.y + Math.sin(move_angle) * move_distance,
        )

        end_position = Vector2(
            end_position_real.x,
            Math.clamp(end_position_real.y, options.cutoff_at_y, 1000),
        )

        loop_duration = duration / loop_count
        start_time = start + (index * loop_duration) / options.particle_count
        end_time = start_time + loop_duration * loop_count

        if options.feather:
            scale = Vector2(
                options.scale.x * generator.random(0.5, 1.5),
                options.scale.y * generator.random(0.5, 1.5),
            )
        else:
            shift = generator.random(0.5, 1.2)
            scale = Vector2(options.scale.x * shift, options.scale.y * shift)
        feather_index = generator.random_int(1, 4).value if options.feather else 0
        flip_h = generator.random_int(0, 20).value if options.feather else 0
        path = f"sb/feather/feather{feather_index}.png" if options.feather else options.path
        bitmap = client.image.info(str(MAPSET_DIRECTORY / path))
        origin_vector = Origin.get_origin_vector(options.origin, bitmap.width, bitmap.height)
        size = Vector2(bitmap.width * scale.x, bitmap.height * scale.y)

        # Skip a particle whose whole flight stays off screen.
        visible = False
        time = 0

        while time < loop_duration:
            progress = 0 if loop_duration == 0 else time / loop_duration

            position = Vector2(
                Math.lerp(start_position.x, end_position.x, progress),
                Math.lerp(start_position.y, end_position.y, progress),
            )

            if Origin.in_screen_bounds(position, size, sprite_rotation, origin_vector):
                visible = True
                break
            time += 200
        if not visible:
            continue
        color = options.color

        if options.color_variance > 0:
            # Vary the saturation and lightness around the base color, keeping the hue.
            variance = Math.clamp(options.color_variance, 0, 1)
            hsba = client.color.to_hsl(color)
            s_min = max(0, hsba.y - variance * 0.5)
            s_max = min(s_min + variance, 1)
            v_min = max(0, hsba.z - variance * 0.5)
            v_max = min(v_min + variance, 1)

            color = client.color.from_hsl(
                Vector4(
                    x=hsba.x,
                    y=generator.random(s_min, s_max),
                    z=generator.random(v_min, v_max),
                    w=hsba.w,
                )
            )
        sprite = layer.create_sprite(path, options.origin)
        sprite.move(0, Vector2(0, 0))

        if options.feather:
            if sprite_rotation != 0:
                sprite.rotate(
                    start_time,
                    end_time,
                    generator.random(-sprite_rotation, sprite_rotation),
                    generator.random(-sprite_rotation, sprite_rotation),
                )
        elif sprite_rotation != 0:
            sprite.rotate(start_time, sprite_rotation)
        if color.r != 1 or color.g != 1 or color.b != 1:
            sprite.color(start_time, color)
        if scale.x != 1 or scale.y != 1:
            if scale.x != scale.y:
                sprite.scale_vec(start_time, scale)
            else:
                sprite.scale(start_time, scale.x)
        if options.additive:
            sprite.additive(start_time, end_time)
        if options.feather and flip_h > 10:
            sprite.flip_h(start_time, end_time)
        sprite.start_loop_group(loop_count, startTime=start_time)
        sprite.fade(OsbEasing.OUT, 0, loop_duration * 0.2, 0, color.a)
        sprite.fade(OsbEasing.IN, loop_duration * 0.8, loop_duration, color.a, 0)
        sprite.move(options.easing, 0, loop_duration, start_position, end_position)
        sprite.end_group()
