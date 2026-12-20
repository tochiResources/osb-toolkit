"""3D scene effects (abstract feathers, particle field and credits lyrics),
authored as osbTK world/scene inputs and baked through the SDK helper.
"""

from __future__ import annotations

import math
from typing import Any

import shared.helpers  # noqa: F401  (adds packages/python to sys.path)
from osbtk import Generator, client
from osbtk.models import OsbLayer, OsbOrigin, Storyboard, StoryboardLayer
from shared.helpers import as_model

from .beatmap import glyph_metrics
from .core import (
    BEAT,
    COLOR,
    HEIGHT,
    INT_BEAT,
    WIDTH,
    Channel,
    Channel3,
    channel3,
    color_keys,
    deg,
    lerp,
    make_sprite,
    position_keys,
    rgba,
    ri,
    rnd,
    rndf,
    scalar_keys,
    seed_rng,
    set_helper_scalar,
    set_helper_vector,
    vector2_keys,
)


def combine_storyboards(parts: list[Storyboard]) -> Storyboard:
    order = [
        OsbLayer.BACKGROUND,
        OsbLayer.FAIL,
        OsbLayer.PASS,
        OsbLayer.FOREGROUND,
        OsbLayer.OVERLAY,
    ]
    sprites_by_layer: dict[OsbLayer, list[Any]] = {osb_layer: [] for osb_layer in order}
    samples_by_layer: dict[OsbLayer, list[Any]] = {osb_layer: [] for osb_layer in order}
    for part in parts:
        for layer in part.layers:
            sprites_by_layer[layer.osb_layer] = sprites_by_layer[layer.osb_layer] + list(
                layer.sprites
            )
            samples_by_layer[layer.osb_layer] = samples_by_layer[layer.osb_layer] + list(
                layer.samples
            )
    layers = [
        StoryboardLayer(
            identifier=osb_layer.value,
            index=index,
            osb_layer=osb_layer,
            reverse_depth=False,
            sprites=sprites_by_layer[osb_layer],
            samples=samples_by_layer[osb_layer],
        )
        for index, osb_layer in enumerate(order)
    ]
    return Storyboard(layers=layers)


def make_sprite_node(
    path: str,
    layer: str,
    *,
    additive: bool = False,
    rotation_mode: str = "unitx",
    origin: int = 4,
    position: Channel3 | None = None,
    sprite_scale: Channel | None = None,
    sprite_rotation: Channel | None = None,
    color: Channel | None = None,
    opacity: Channel | None = None,
    children: list[Any] | None = None,
) -> dict[str, Any]:
    node: dict[str, Any] = {
        "sprite": path,
        "origin": origin,
        "layer": layer,
        "additive": additive,
        "rotationMode": rotation_mode,
        "useDistanceFade": True,
    }
    if position is not None:
        node["position"] = position_keys(position)
    if sprite_scale is not None:
        node["spriteScale"] = vector2_keys(sprite_scale)
    if sprite_rotation is not None:
        node["spriteRotation"] = scalar_keys(sprite_rotation)
    if color is not None:
        node["color"] = color_keys(color)
    if opacity is not None:
        node["opacity"] = scalar_keys(opacity)
    if children is not None:
        node["children"] = children
    return node


def bake_world(world: dict[str, Any]) -> Storyboard:
    return as_model(Storyboard, client.helpers.bake_world(world))


def camera_world(
    nodes: list[Any],
    options: dict[str, Any],
    camera: dict[str, Any],
) -> dict[str, Any]:
    return {"nodes": nodes, "camera": camera, "options": options}


def scene_options(
    start_time: float,
    end_time: float,
    time_step: float,
    tolerance2d: float,
    tolerance1d: float,
) -> dict[str, Any]:
    return {
        "startTime": start_time,
        "endTime": end_time,
        "timeStep": time_step,
        "adaptiveSampling": False,
        "tolerance2d": tolerance2d,
        "tolerance1d": tolerance1d,
        "decimals": 4,
        "multithreaded": True,
        "depthSort": False,
    }


def set_rotation(
    channel: Channel,
    time: float,
    command_duration: float,
    pitch: float,
    yaw: float,
    roll: float,
) -> None:
    # The source effect's pitch/yaw/roll order maps to [roll, yaw, pitch] in the
    # scene node's [x, y, z] Euler channels.
    set_helper_vector(channel, time, command_duration, [roll, yaw, pitch])


def author_abstract_3d(generator: Generator) -> Storyboard:
    """Authors the 3D abstract feather tunnel."""
    seed_rng(1)
    background_layer = generator.get_layer("abstract feathers", OsbLayer.BACKGROUND)
    bg = make_sprite(background_layer, "sb/pixel.png", OsbOrigin.CENTRE, 320, 240)
    bg.scale_vec(59067, {"x": WIDTH, "y": HEIGHT})
    bg.color(59067, COLOR["beige"])
    bg.fade(117249, 117249 + 1500, 1, 0)
    depth_overlay = make_sprite(
        background_layer, "sb/highlight.png", OsbOrigin.CENTRE, 320, 240
    )
    depth_overlay.scale(59067, 0.6)
    depth_overlay.color(59067, COLOR["white"])
    depth_overlay.fade(59067, 59067 + 1500, 0, 1)
    depth_overlay.fade(117249, 117249 + 50, 1, 0)

    start_time = 59067
    end_time = 117249
    fade_time = 100
    base_length = 50
    depth = 5000
    feathers_count = 30
    duration = end_time - start_time
    parent_position = channel3()
    parent_rotation = Channel([0, 0, 0])
    parent_position["z"].add(start_time, -depth)
    parent_position["z"].add(end_time, depth)
    set_rotation(parent_rotation, start_time, 0, 0, deg(-5), deg(-5))
    set_rotation(parent_rotation, end_time, 0, 0, deg(5), deg(5))
    set_rotation(parent_rotation, 73613, 150, 0, deg(5), deg(10))
    set_rotation(parent_rotation, 88158, math.trunc(BEAT * 16), 0, 0, deg(10))
    set_rotation(parent_rotation, 103158, 150, 0, deg(5), 0)
    set_helper_scalar(parent_position["z"], 103158, 150, -1000)
    set_rotation(parent_rotation, 117022, 0, 0, 0, 0)
    parent_position["z"].add(117022, -1000)

    children: list[Any] = []
    for _ in range(30):
        delay = ri(0, math.floor(duration / 2))
        rand1 = {"x": ri(-100, 0), "y": ri(-200, 200)}
        rand2 = {"x": ri(0, 200), "y": ri(-200, 200)}
        rand3 = {"x": ri(-200, -100), "y": ri(-200, 200)}
        ri(1, 3)
        length = ri(base_length - 200, base_length + 200)
        start_position = {"x": ri(-300, 300), "y": ri(-300, 300)}
        start_position_z = ri(-depth, depth)
        final_feather_count = feathers_count + ri(
            -(feathers_count / 2), feathers_count / 2
        )
        feather_count = math.ceil(final_feather_count)
        for index in range(feather_count):
            path = f"sb/feather/feather{int(ri(2, 4))}.png"
            s_time = delay + start_time + fade_time * index
            color_num = ri(0, 2)
            position = channel3()
            scale = Channel([0.6, 0.6])
            color = Channel([1, 1, 1, 1])
            opacity = Channel(0)
            rotation = Channel(0)
            color.add(
                0,
                rgba(COLOR["feather1"] if color_num > 0 else COLOR["black"]),
            )
            opacity.add(s_time, 0)
            opacity.add(s_time + fade_time, 1)
            position["z"].add(s_time, start_position_z + index * length)
            delta = index / (feathers_count - 1)
            position["x"].add(
                s_time,
                start_position["x"]
                + (
                    lerp(rand1["x"], rand2["x"], delta * 2)
                    if delta < 0.5
                    else lerp(rand2["x"], rand3["x"], delta * 2 - 1)
                ),
            )
            position["y"].add(
                s_time,
                start_position["y"]
                + (
                    lerp(rand1["y"], rand2["y"], delta * 2)
                    if delta < 0.5
                    else lerp(rand2["y"], rand3["y"], delta * 2 - 1)
                ),
            )
            rotation.add(start_time, ri(-1, 1))
            rotation.add(end_time, ri(-1, 1))
            start_scale = (
                -rndf(0.05, 0.5) if index % 2 == 0 else rndf(0.05, 0.5)
            )
            scale.add(start_time, [start_scale, start_scale])
            end_scale = (
                -rndf(0.05, 0.5) if index % 2 == 0 else rndf(0.05, 0.5)
            )
            scale.add(end_time, [end_scale, end_scale])
            set_helper_vector(
                scale,
                73158,
                0,
                [rndf(0.5, 2), rndf(0.5, 2)],
                50 + 20 * index,
                False,
            )
            set_helper_vector(
                color,
                73158,
                0,
                [
                    COLOR["royalBlue"]["r"],
                    COLOR["royalBlue"]["g"],
                    COLOR["royalBlue"]["b"],
                    1,
                ],
                50 + 20 * index,
                False,
            )
            if index >= ri(0, final_feather_count):
                for time in range(start_time, end_time, INT_BEAT):
                    if time >= 88158:
                        continue
                    if time >= 73045 and time < 73499:
                        continue
                    last = scale.value_at(time - 10)
                    set_helper_vector(
                        scale,
                        time,
                        0,
                        [last[0] + 0.03, last[1] + 0.03],
                        math.trunc(BEAT / 8),
                        False,
                    )
            children.append(
                make_sprite_node(
                    path,
                    "Background",
                    position=position,
                    sprite_scale=scale,
                    sprite_rotation=rotation,
                    color=color,
                    opacity=opacity,
                )
            )
    group = {
        "kind": "group",
        "layer": "Background",
        "childrenInheritLayer": True,
        "position": position_keys(parent_position),
        "rotation": [
            {"time": time, "value": value}
            for time, value in parent_rotation.entries()
        ],
        "children": children,
    }
    camera = {
        "position": [
            {"time": start_time, "value": [0, 0, 4000]},
            {"time": end_time, "value": [0, 0, 4000]},
        ],
        "nearClip": [{"time": start_time, "value": 1000}],
        "nearFade": [{"time": start_time, "value": 3000}],
        "farFade": [{"time": start_time, "value": 700000}],
        "farClip": [{"time": start_time, "value": 800000}],
        "resolution": [1366, 768],
    }
    return bake_world(
        camera_world(
            [group],
            scene_options(start_time, end_time, 500, 5, 0.001),
            camera,
        )
    )


def author_particles_3d(generator: Generator) -> list[Storyboard]:
    """Authors the 3D particle field and the floating credits lyrics."""
    seed_rng(5)
    start_time = 117249
    end_time = 204522
    depth = 50000
    count = 700
    layer = generator.get_layer("particles 3d", OsbLayer.BACKGROUND)
    bg = make_sprite(layer, "sb/pixel.png", OsbOrigin.CENTRE, 320, 240)
    bg.scale_vec(start_time, {"x": WIDTH, "y": HEIGHT})
    bg.color(start_time, COLOR["black"])
    bg.fade(start_time, start_time + 150, 0, 1)
    bg.fade(start_time + 150, end_time, 1, 1)
    overlay = make_sprite(layer, "sb/highlight.png", OsbOrigin.CENTRE, 320, 240)
    overlay.scale(start_time, 1.2)
    overlay.color(
        start_time, {"r": 0.06653965, "g": 0.07356328, "b": 0.07689026, "a": 1}
    )
    overlay.fade(start_time, start_time + 1500, 0, 0.6)
    overlay.fade(end_time, end_time + 500, 0.6, 0)

    parent_z = Channel(0)
    parent_y = Channel(0)
    parent_rotation = Channel([0, 0, 0])
    parent_z.add(start_time, -depth)
    parent_z.add(start_time + 10000, -depth + 50000)
    parent_z.add(146340 - 500, -depth + 50000)
    parent_z.add(146340, -depth + 10000)
    parent_z.add(175431, -depth + 20000)
    parent_z.add(175431 + (179067 - 175431), -(depth * 2))
    parent_z.add(end_time, depth * 10)
    parent_y.add(start_time, 500)
    parent_y.add(end_time, -500)
    parent_rotation.add(start_time, [0, 0, deg(70)])
    parent_rotation.add(202704, [0, 0, 0])
    parent_rotation.add(end_time, [0, 0, deg(-170)])
    particle_children: list[Any] = []
    lyric_children: list[Any] = []

    def particles(
        start: float,
        initial_depth_min: float,
        initial_depth_max: float,
        particles_fade_in: float,
        particle_count: int,
    ) -> None:
        for _ in range(particle_count):
            scale_value = rnd(0.1, 0.6)
            scale = Channel([scale_value, scale_value])
            scale.add(189976, [scale_value, scale_value])
            end_factor = ri(2, 5)
            scale.add(end_time, [scale_value * end_factor, scale_value * end_factor])
            opacity = Channel(0)
            opacity.add(start, 0)
            opacity.add(
                start
                + particles_fade_in
                + ri(math.floor(particles_fade_in / 2), particles_fade_in * 4),
                rnd(0.7, 1),
            )
            position = channel3()
            position["x"].add(start, ri(-3000, 3000))
            position["y"].add(start, ri(-3000, 3000))
            position["z"].add(start, ri(initial_depth_min, initial_depth_max))
            particle_children.append(
                make_sprite_node(
                    "sb/p2.png",
                    "Background",
                    additive=True,
                    rotation_mode="fixed",
                    position=position,
                    sprite_scale=scale,
                    opacity=opacity,
                )
            )

    particles(start_time, -depth, depth, 1000, count)
    particles(174976, depth, depth * 2, 200, count)
    particles(175431, -(depth * 2), depth, 2000, math.trunc(count / 2))
    particles(184522, -(depth * 3), -(depth * 2), 2000, math.trunc(count / 2))
    particles(189976, -(depth * 4), -(depth * 3), 2000, math.trunc(count / 2))
    particles(186340, -(depth * 5), -(depth * 4), 2000, math.trunc(count / 2))
    particles(188158, -(depth * 6), -(depth * 5), 1000, math.trunc(count / 3))
    particles(189976, -(depth * 7), -(depth * 6), 500, math.trunc(count / 3))
    particles(191795, -(depth * 8), -(depth * 7), 200, math.trunc(count / 4))
    particles(193613, -(depth * 9), -(depth * 8), 100, math.trunc(count / 4))
    particles(195431, -(depth * 10), -(depth * 9), 50, math.trunc(count / 4))

    # Lyrics
    section_start = 117249
    section_end = 204522
    lyrics_beat = INT_BEAT
    metrics = glyph_metrics()
    sentences = [
        {"text": "beatmap : lince cosmico", "position": {"x": 0, "y": 0}},
        {"text": "storyboard : tochiii", "position": {"x": 0, "y": 100}},
        {"text": "hitsounds : ttmnzk", "position": {"x": 0, "y": 200}},
    ]
    for sentence in sentences:
        controller_opacity = Channel(0)
        controller_opacity.add(section_start, 0)
        controller_opacity.add(section_start + 100, 1)
        controller_opacity.add(section_end - 100, 1)
        controller_opacity.add(section_end, 0)
        controller_position = channel3()
        controller_position["x"].add(section_start, -550)
        controller_position["y"].add(section_start, -250)
        controller_position["z"].add(section_start, -1000)
        font_scale = 0.5
        letter_spacing = 4 * font_scale
        line_width = 0.0
        for letter in sentence["text"]:
            metric = metrics.get(letter)
            if not metric:
                continue
            line_width += metric["advance"] * font_scale + letter_spacing
        letter_x = sentence["position"]["x"] - line_width * 0.5
        glyphs: list[Any] = []
        letter_index = 0
        for letter in sentence["text"]:
            metric = metrics.get(letter)
            if not metric:
                letter_x += 20 * font_scale + letter_spacing
                continue
            initial_x = letter_x - (metric["advance"] * font_scale) / 2
            initial_y = (
                sentence["position"]["y"]
                + metric["offsetY"] * font_scale
                - 87 * font_scale * 0.5
            )
            position = channel3()
            scale = Channel([0.5, 0.5])
            rotation = Channel(0)
            opacity = Channel(0)
            color = Channel([1, 1, 1, 1])
            position["x"].add(section_start + 60, initial_x)
            position["y"].add(section_start + 60, initial_y)
            scale.add(section_start + 60, [font_scale, font_scale])
            opacity.add(section_start + 60 - 100, 0)
            opacity.add(section_start + 100 + 200 + 60, 1)
            colon_index = sentence["text"].index(":") - 1
            color.add(
                section_start,
                rgba(
                    COLOR["lyricsMin"]
                    if letter_index > colon_index
                    else COLOR["lyricsMax"]
                ),
            )
            position["x"].add(131795, initial_x)
            position["x"].add(160886, initial_x + ri(-500, 500))
            position["y"].add(131795, initial_y)
            position["y"].add(160886, initial_y + ri(-500, 1000))
            position["z"].add(section_start, -1000)
            position["z"].add(131795, 0)
            position["z"].add(160886, ri(30000, 45000))
            position["z"].add(160886 + 1000, position["z"].value_at(160886))
            rotation.add(131795, 0)
            rotation.add(160886, ri(-720, 720))
            pulse_delay = 13
            pulse_duration = 130
            pulse_scale = [font_scale * 10, font_scale * 10]

            def pulse(time: float) -> None:
                set_helper_vector(scale, time, 0, pulse_scale, pulse_duration, False)
                set_helper_vector(color, time, 0, [1, 1, 1, 1], pulse_duration, False)

            for base in [160886, 162022, 162476, 162704, 164522, 166340, 167476]:
                pulse(base + pulse_delay)
            for time in range(168158, 174295, lyrics_beat):
                pulse(time + pulse_delay)
            glyphs.append(
                make_sprite_node(
                    metric["path"],
                    "Background",
                    additive=True,
                    origin=4,
                    position=position,
                    sprite_scale=scale,
                    sprite_rotation=rotation,
                    color=color,
                    opacity=opacity,
                )
            )
            letter_index += 1
            letter_x += metric["advance"] * font_scale + letter_spacing
        lyric_children.append(
            {
                "kind": "group",
                "layer": "Background",
                "childrenInheritLayer": True,
                "opacity": scalar_keys(controller_opacity),
                "position": position_keys(controller_position),
                "rotation": [{"time": section_start, "value": [0, 0, deg(-65)]}],
                "children": glyphs,
            }
        )

    parent_position = position_keys(
        {"x": Channel(0), "y": parent_y, "z": parent_z}
    )
    parent_rotation_keys = [
        {"time": time, "value": value} for time, value in parent_rotation.entries()
    ]
    camera = {
        "position": [
            {"time": start_time, "value": [0, 0, 4000]},
            {"time": end_time, "value": [0, 0, 4000]},
        ],
        "nearClip": [{"time": start_time, "value": 500}],
        "nearFade": [{"time": start_time, "value": 1000}],
        "farFade": [{"time": start_time, "value": 249500}],
        "farClip": [{"time": start_time, "value": 250000}],
        "resolution": [1366, 768],
    }
    particle_group = {
        "kind": "group",
        "layer": "Background",
        "childrenInheritLayer": True,
        "position": parent_position,
        "rotation": parent_rotation_keys,
        "children": particle_children,
    }
    particle_storyboard = bake_world(
        camera_world(
            [particle_group],
            scene_options(start_time, end_time, 2000, 5, 0.001),
            camera,
        )
    )
    lyric_group = {
        "kind": "group",
        "layer": "Background",
        "childrenInheritLayer": True,
        "position": parent_position,
        "rotation": parent_rotation_keys,
        "children": lyric_children,
    }
    lyric_storyboard = bake_world(
        camera_world(
            [lyric_group],
            scene_options(start_time, end_time, 500, 0.5, 0.001),
            camera,
        )
    )
    return [particle_storyboard, lyric_storyboard]
