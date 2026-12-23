"""3D abstract feather tunnel for the Angelic Layer pipeline.

Recreates Storybrew's Abstract3D effect: a rotating depth-sorted tunnel of
feather sprites whose scales and colors pulse on the beat. The sprite tree is
authored on the SDK's 3D layer and node APIs, then baked through a world with
a 3D camera.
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
    Keyframe4,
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


def add_abstract_3d(generator: Generator, world: World) -> Storyboard:
    # ## Backdrop

    generator.seed(1)
    background_layer = generator.get_layer2d(
        "abstract feathers", OsbLayer.BACKGROUND
    )
    bg = background_layer.create_sprite("sb/pixel.png", OsbOrigin.CENTRE)
    bg.move(0, Vector2(320, 240))
    bg.scale_vec(
        59067,
        Vector2(StoryboardField.WidthWidescreen, StoryboardField.Height),
    )
    bg.color(59067, Color4(0.9137547, 0.9137547, 0.9137547, 1))
    bg.fade(117249, 117249 + 1500, 1, 0)
    depth_overlay = background_layer.create_sprite(
        "sb/highlight.png", OsbOrigin.CENTRE
    )
    depth_overlay.move(0, Vector2(320, 240))
    depth_overlay.scale(59067, 0.6)
    depth_overlay.color(59067, Color4.White)
    depth_overlay.fade(59067, 59067 + 1500, 0, 1)
    depth_overlay.fade(117249, 117249 + 50, 1, 0)

    def build_world(generator: Generator) -> Storyboard:
        generator.seed(1)

        # ## World transforms

        start_time = 59067
        end_time = 117249
        fade_time = 100
        base_length = 50
        depth = 5000
        feathers_count = 30
        duration = end_time - start_time

        beat_duration = generator.beat_duration_at(59067)
        int_beat = int(Math.trunc(beat_duration))
        parent_z_at_pulse = Math.lerp(
            -depth, depth, (103158 - start_time) / duration
        )
        parent_position: list[tuple[float, Vector3]] = [
            (start_time, Vector3(0, 0, -depth)),
            (end_time, Vector3(0, 0, depth)),
            (103158, Vector3(0, 0, parent_z_at_pulse)),
            (103316, Vector3(0, 0, -1000)),
            (117022, Vector3(0, 0, -1000)),
        ]
        parent_rotation: list[tuple[float, Vector3]] = [
            (start_time, Vector3(Math.radians(-5), Math.radians(-5), 0)),
            (73613, Vector3(Math.radians(-5), Math.radians(-5), 0)),
            (73771, Vector3(Math.radians(10), Math.radians(5), 0)),
            (88158, Vector3(Math.radians(10), 0, 0)),
            (95438, Vector3(Math.radians(10), 0, 0)),
            (103158, Vector3(0, Math.radians(5), 0)),
            (103316, Vector3(0, Math.radians(5), 0)),
            (117022, Vector3(0, 0, 0)),
            (117040, Vector3(0, 0, 0)),
            (end_time, Vector3(Math.radians(-5), Math.radians(-5), 0)),
            (end_time + 18, Vector3(Math.radians(5), Math.radians(5), 0)),
        ]

        parent = generator.create_node3d(name="parent", layer=OsbLayer.BACKGROUND)
        parent.value.position = [
            Keyframe3(time=time, value=[value.x, value.y, value.z])
            for time, value in parent_position
        ]
        parent.value.rotation_x = [
            Keyframe1(time=time, value=value.x)
            for time, value in parent_rotation
        ]
        parent.value.rotation_y = [
            Keyframe1(time=time, value=value.y)
            for time, value in parent_rotation
        ]
        parent.value.rotation_z = [
            Keyframe1(time=time, value=value.z)
            for time, value in parent_rotation
        ]

        # ## Feather tunnel objects

        objects = generator.get_layer3d("abstract feathers", OsbLayer.BACKGROUND)
        children: list[Node3d] = []
        for _object in range(30):
            delay = generator.random_int(
                0, int(Math.floor(duration / 2))
            ).value
            rand1 = Vector2(
                generator.random_int(-100, 0).value,
                generator.random_int(-200, 200).value,
            )
            rand2 = Vector2(
                generator.random_int(0, 200).value,
                generator.random_int(-200, 200).value,
            )
            rand3 = Vector2(
                generator.random_int(-200, -100).value,
                generator.random_int(-200, 200).value,
            )
            _ = generator.random_int(1, 3).value
            length = generator.random_int(
                base_length - 200, base_length + 200
            ).value
            start_position = Vector2(
                generator.random_int(-300, 300).value,
                generator.random_int(-300, 300).value,
            )
            start_position_z = generator.random_int(-depth, depth).value
            final_feather_count = feathers_count + generator.random_int(
                -(feathers_count // 2), feathers_count // 2
            ).value
            for index in range(int(final_feather_count)):
                path = f"sb/feather/feather{generator.random_int(2, 4).value}.png"
                s_time = delay + start_time + fade_time * index
                color_num = generator.random_int(0, 2).value
                feather_color = (
                    Color4(0.21321559, 0.2646741, 0.28693986, 1)
                    if color_num > 0
                    else Color4.Black
                )
                delta = index / (feathers_count - 1)
                position = Vector3(
                    start_position.x
                    + (
                        Math.lerp(rand1.x, rand2.x, delta * 2)
                        if delta < 0.5
                        else Math.lerp(rand2.x, rand3.x, delta * 2 - 1)
                    ),
                    start_position.y
                    + (
                        Math.lerp(rand1.y, rand2.y, delta * 2)
                        if delta < 0.5
                        else Math.lerp(rand2.y, rand3.y, delta * 2 - 1)
                    ),
                    start_position_z + index * length,
                )
                rotation_keys = [
                    Keyframe1(
                        time=start_time,
                        value=generator.random_int(-1, 1).value,
                    ),
                    Keyframe1(
                        time=end_time,
                        value=generator.random_int(-1, 1).value,
                    ),
                ]
                start_scale = (
                    -generator.random(0.05, 0.5)
                    if index % 2 == 0
                    else generator.random(0.05, 0.5)
                )
                end_scale = (
                    -generator.random(0.05, 0.5)
                    if index % 2 == 0
                    else generator.random(0.05, 0.5)
                )
                pulse_base = Math.lerp(
                    start_scale,
                    end_scale,
                    (73158 - start_time) / duration,
                )
                reset_duration = 50 + 20 * index
                random_scale_x = generator.random(0.5, 2)
                random_scale_y = generator.random(0.5, 2)
                scale_keys: list[tuple[float, tuple[float, float]]] = [
                    (start_time, (start_scale, start_scale)),
                    (end_time, (end_scale, end_scale)),
                    (73158, (pulse_base, pulse_base)),
                    (73176, (random_scale_x, random_scale_y)),
                    (73176 + reset_duration, (pulse_base, pulse_base)),
                ]
                feather_rgba = [
                    feather_color.r,
                    feather_color.g,
                    feather_color.b,
                    feather_color.a,
                ]
                blue_rgba = [0.2549, 0.4118, 0.8824, 1]
                color_keys: list[tuple[float, list[float]]] = [
                    (0, feather_rgba),
                    (73158, feather_rgba),
                    (73176, blue_rgba),
                    (73176 + reset_duration, feather_rgba),
                ]
                if index >= generator.random_int(0, final_feather_count).value:
                    pulse_reset = Math.trunc(beat_duration / 8)
                    for time in range(int(start_time), int(end_time), int_beat):
                        if time >= 88158:
                            continue
                        if 73045 <= time < 73499:
                            continue
                        base = Math.lerp(
                            start_scale,
                            end_scale,
                            (time - start_time) / duration,
                        )
                        scale_keys.append((time, (base, base)))
                        scale_keys.append((time + 18, (base + 0.03, base + 0.03)))
                        scale_keys.append(
                            (time + 18 + pulse_reset, (base, base))
                        )
                scale_keys.sort(key=lambda key: key[0])

                child = objects.create_sprite(path, 4)
                child.value.position = [
                    Keyframe3(
                        time=s_time,
                        value=[position.x, position.y, position.z],
                    )
                ]
                child.value.scale = [
                    Keyframe3(time=time, value=[value[0], value[1], 1])
                    for time, value in scale_keys
                ]
                child.value.sprite_rotation = rotation_keys
                child.value.color = [
                    Keyframe4(time=time, value=list(value))
                    for time, value in color_keys
                ]
                child.value.opacity = [
                    Keyframe1(time=s_time, value=0),
                    Keyframe1(time=s_time + fade_time, value=1),
                ]
                children.append(Node3d.from_dict(child.value.to_dict()))

        root = parent.add_children(children)
        scene_world = world.add_scene(
            Scene(
                scene3d=Scene3d(
                    nodes=[Node3d.from_dict(root.value.to_dict())],
                )
            )
        )
        camera = generator.create_camera3d(name="abstract feathers camera")
        camera.value.position = [
            Keyframe3(time=start_time, value=[0, 0, 4000]),
            Keyframe3(time=end_time, value=[0, 0, 4000]),
        ]
        camera.value.near_clip = [Keyframe1(time=start_time, value=1000)]
        camera.value.near_fade = [Keyframe1(time=start_time, value=3000)]
        camera.value.far_fade = [Keyframe1(time=start_time, value=700000)]
        camera.value.far_clip = [Keyframe1(time=start_time, value=800000)]
        camera.value.resolution = [1366, 768]
        with_camera = scene_world.add_camera(
            camera=SceneCameraValue(camera3d=camera.value)
        )
        return with_camera.generate(
            WorldGenerateOptions(
                options=BakeOptions(
                    start_time=start_time,
                    end_time=end_time,
                    time_step=500,
                    adaptive_sampling=False,
                    tolerance2d=5,
                    tolerance1d=0.001,
                    decimals=4,
                    multithreaded=True,
                    depth_sort=False,
                )
            )
        )

    return build_world(generator)
