"""Angelic Layer storyboard pipeline entry point.

Recreates the "Angelic layer (Kurubukko Remix)" storyboard by tochiii
(https://osu.ppy.sh/users/3664366) for https://osu.ppy.sh/beatmapsets/2301567
using only the Python SDK.

The scoped `create_storyboard` runtime loads the showcase beatmap from the
repository fixtures, authors each 2D/3D effect, bakes the keyframed sources
and merges every result into one storyboard.
"""

from __future__ import annotations

import tempfile
from pathlib import Path

import helpers  # noqa: F401  (adds packages/python to sys.path)

from osbtk import (
    Generator,
    StoryboardField,
    StoryboardOptions,
    create_storyboard,
)

from osbtk.models import OsbLayer, Storyboard, StoryboardLayer

from .abstract3d import add_abstract_3d
from .beatmap import MAPSET_DIRECTORY

from .effects import (
    add_hitobject_follow,
    add_hitobject_highlight,
    add_lyrics,
    add_main,
    add_phyllotaxis,
    add_pulses,
    add_trademark,
)

from .effects.particles import (
    FEATHER_A,
    FEATHER_B,
    PARTICLE_BOTTOM,
    PARTICLE_TOP,
    SLOW_OPTIONS,
    add_particle_effect,
)

from .particles3d import add_particles_3d

GENERATED_MAPSET_DIRECTORY = Path(tempfile.gettempdir()) / "osbtk-angelic-layer"


def build_angelic_layer() -> Storyboard:
    """Builds the full Angelic Layer storyboard through the SDK runtime."""
    GENERATED_MAPSET_DIRECTORY.mkdir(parents=True, exist_ok=True)

    def build(generator: Generator) -> Storyboard:
        generator.configure_context(mapsetPath=str(GENERATED_MAPSET_DIRECTORY))
        generator.load_mapset(str(MAPSET_DIRECTORY))
        hit_objects = generator.hit_objects().hit_objects
        world = generator.create_world()

        # ## Live 2D layers

        add_main(generator)
        add_trademark(generator)
        add_pulses(generator)
        add_lyrics(generator)

        # ## Particle presets

        particle3d = add_particles_3d(generator, world)

        add_particle_effect(generator, 0, 204522, 262704, PARTICLE_BOTTOM)
        add_particle_effect(generator, 10, 204522, 262704, PARTICLE_TOP)

        generator.seed(10)
        add_particle_effect(generator, None, 44522, 51795, SLOW_OPTIONS)
        add_particle_effect(generator, None, 291795, 306340, SLOW_OPTIONS)
        add_particle_effect(generator, 0, 204522, 233613, FEATHER_A)
        add_particle_effect(generator, 0, 204522, 233613, FEATHER_B)

        # ## Remaining 2D effects

        add_phyllotaxis(generator)
        abstract = add_abstract_3d(generator, world)
        add_hitobject_follow(generator, hit_objects)
        add_hitobject_highlight(generator, hit_objects)

        # Merge the live storyboard with the baked 3D scenes in osu! layer order.

        live = generator.storyboard()
        parts = [live, particle3d, abstract]

        order = [
            OsbLayer.BACKGROUND,
            OsbLayer.FAIL,
            OsbLayer.PASS,
            OsbLayer.FOREGROUND,
            OsbLayer.OVERLAY,
        ]

        sprites_by_layer: dict[OsbLayer, list] = {layer: [] for layer in order}
        samples_by_layer: dict[OsbLayer, list] = {layer: [] for layer in order}

        for part in parts:
            for layer in part.layers:
                sprites_by_layer[layer.osb_layer].extend(layer.sprites)
                samples_by_layer[layer.osb_layer].extend(layer.samples)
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

    return create_storyboard(
        StoryboardOptions(
            width=StoryboardField.WidthWidescreen,
            height=StoryboardField.Height,
            randomSeed=0,
            mapsetPath=str(GENERATED_MAPSET_DIRECTORY),
        ),
        build,
    )
