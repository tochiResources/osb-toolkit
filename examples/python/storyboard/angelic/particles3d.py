"""3D particle field for the Angelic Layer pipeline.

Recreates Storybrew's 3D particle tunnel: additive particles moving through
depth around a rotating parent group. The sprite tree is authored on the
SDK's 3D layer and node APIs, then baked through a world with a 3D camera.
"""

from __future__ import annotations

from osbtk import (
    Generator,
    Math,
    StoryboardField,
)
from osbtk.client.options import WorldGenerateOptions
from osbtk.client.runtime.scene.world import World
from osbtk.models import (
    BakeOptions,
    Color4,
    Keyframe1,
    Keyframe3,
    LegacyAxis,
    Node3d,
    OsbLayer,
    OsbOrigin,
    Scene,
    Scene3d,
    SceneCameraValue,
    Storyboard,
    Vector2,
    Vector3,
)


def build_particles_world(generator: Generator, world: World) -> Storyboard:
    generator.seed(5)

    # ## World transforms

    start_time = 117249
    end_time = 204522
    depth = 50000
    count = 700
    parent_z_keys: list[tuple[float, float]] = [
        (start_time, -depth),
        (start_time + 10000, -depth + 50000),
        (146340 - 500, -depth + 50000),
        (146340, -depth + 10000),
        (175431, -depth + 20000),
        (179067, -(depth * 2)),
        (end_time, depth * 10),
    ]
    duration = end_time - start_time
    parent_position: list[tuple[float, Vector3]] = [
        (
            time,
            Vector3(
                0,
                Math.lerp(500, -500, (time - start_time) / duration),
                z,
            ),
        )
        for time, z in parent_z_keys
    ]
    parent_rotation: list[tuple[float, Vector3]] = [
        (start_time, Vector3(0, 0, Math.radians(70))),
        (202704, Vector3(0, 0, 0)),
        (end_time, Vector3(0, 0, Math.radians(-170))),
    ]

    parent = generator.create_node3d(name="particle group", layer=OsbLayer.BACKGROUND)
    parent.value.position = [
        Keyframe3(time=time, value=[value.x, value.y, value.z])
        for time, value in parent_position
    ]
    parent.value.rotation_x = [
        Keyframe1(time=time, value=value.x) for time, value in parent_rotation
    ]
    parent.value.rotation_y = [
        Keyframe1(time=time, value=value.y) for time, value in parent_rotation
    ]
    parent.value.rotation_z = [
        Keyframe1(time=time, value=value.z) for time, value in parent_rotation
    ]

    # ## Particle batches

    particle_layer = generator.get_layer3d("particles 3d", OsbLayer.BACKGROUND)
    particle_children: list[Node3d] = []

    def particles(
        start: float,
        initial_depth_min: float,
        initial_depth_max: float,
        particles_fade_in: float,
        particle_count: int,
    ) -> None:
        for _ in range(particle_count):
            scale_value = generator.random(0.1, 0.6)
            end_factor = generator.random_int(2, 5).value
            scale = [
                (189976, Vector3(scale_value, scale_value, 1)),
                (
                    end_time,
                    Vector3(
                        scale_value * end_factor,
                        scale_value * end_factor,
                        1,
                    ),
                ),
            ]
            fade_in_end = (
                start
                + particles_fade_in
                + generator.random_int(
                    int(Math.floor(particles_fade_in / 2)),
                    int(particles_fade_in * 4),
                ).value
            )
            opacity_value = generator.random(0.7, 1)
            opacity = [
                (start, 0.0),
                (fade_in_end, opacity_value),
            ]
            position = Vector3(
                generator.random_int(-3000, 3000).value,
                generator.random_int(-3000, 3000).value,
                generator.random_int(
                    int(initial_depth_min), int(initial_depth_max)
                ).value,
            )
            child = particle_layer.create_sprite(
                "sb/p2.png", 4, additive=True
            )
            child.value.position = [
                Keyframe3(
                    time=start,
                    value=[position.x, position.y, position.z],
                )
            ]
            child.value.scale = [
                Keyframe3(time=time, value=[value.x, value.y, value.z])
                for time, value in scale
            ]
            child.value.opacity = [
                Keyframe1(time=time, value=value) for time, value in opacity
            ]
            child.value.additive = True
            child.value.rotation_mode = LegacyAxis.FIXED
            particle_children.append(Node3d.from_dict(child.value.to_dict()))

    particles(start_time, -depth, depth, 1000, count)
    particles(174976, depth, depth * 2, 200, count)
    particles(175431, -(depth * 2), depth, 2000, count // 2)
    particles(184522, -(depth * 3), -(depth * 2), 2000, count // 2)
    particles(189976, -(depth * 4), -(depth * 3), 2000, count // 2)
    particles(186340, -(depth * 5), -(depth * 4), 2000, count // 2)
    particles(188158, -(depth * 6), -(depth * 5), 1000, count // 3)
    particles(189976, -(depth * 7), -(depth * 6), 500, count // 3)
    particles(191795, -(depth * 8), -(depth * 7), 200, count // 4)
    particles(193613, -(depth * 9), -(depth * 8), 100, count // 4)
    particles(195431, -(depth * 10), -(depth * 9), 50, count // 4)

    root = parent.add_children(particle_children)
    scene_world = world.add_scene(
        Scene(
            scene3d=Scene3d(
                nodes=[Node3d.from_dict(root.value.to_dict())],
            )
        )
    )
    camera = generator.create_camera3d(name="particles camera")
    camera.value.position = [
        Keyframe3(time=start_time, value=[0, 0, 4000]),
        Keyframe3(time=end_time, value=[0, 0, 4000]),
    ]
    camera.value.near_clip = [Keyframe1(time=start_time, value=500)]
    camera.value.near_fade = [Keyframe1(time=start_time, value=1000)]
    camera.value.far_fade = [Keyframe1(time=start_time, value=249500)]
    camera.value.far_clip = [Keyframe1(time=start_time, value=250000)]
    camera.value.resolution = [1366, 768]
    with_camera = scene_world.add_camera(
        camera=SceneCameraValue(camera3d=camera.value)
    )
    return with_camera.generate(
        WorldGenerateOptions(
            options=BakeOptions(
                start_time=start_time,
                end_time=end_time,
                time_step=2000,
                adaptive_sampling=False,
                tolerance2d=5,
                tolerance1d=0.001,
                decimals=4,
                multithreaded=True,
                depth_sort=False,
            )
        )
    )


def add_particles_3d(generator: Generator, world: World) -> Storyboard:
    # ## Backdrop

    generator.seed(5)
    start_time = 117249
    end_time = 204522
    layer = generator.get_layer2d("particles 3d", OsbLayer.BACKGROUND)
    bg = layer.create_sprite("sb/pixel.png", OsbOrigin.CENTRE)
    bg.move(0, Vector2(320, 240))
    bg.scale_vec(
        start_time,
        Vector2(StoryboardField.WidthWidescreen, StoryboardField.Height),
    )
    bg.color(start_time, Color4.Black)
    bg.fade(start_time, start_time + 150, 0, 1)
    bg.fade(start_time + 150, end_time, 1, 1)
    overlay = layer.create_sprite("sb/highlight.png", OsbOrigin.CENTRE)
    overlay.move(0, Vector2(320, 240))
    overlay.scale(start_time, 1.2)
    overlay.color(start_time, Color4(0.06653965, 0.07356328, 0.07689026, 1))
    overlay.fade(start_time, start_time + 1500, 0, 0.6)
    overlay.fade(end_time, end_time + 500, 0.6, 0)

    generator.seed(5)
    return build_particles_world(generator, world)
