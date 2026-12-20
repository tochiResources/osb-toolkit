"""Angelic Layer storyboard pipeline entry point.

Recreates the "Angelic layer (Kurubukko Remix)" storyboard by tochiii
(https://osu.ppy.sh/users/3664366) for https://osu.ppy.sh/beatmapsets/2301567
using only the Python SDK. Every effect seeds the deterministic RNG explicitly,
so all SDKs can reproduce the same structure.
"""

from __future__ import annotations

import shared.helpers  # noqa: F401  (adds packages/python to sys.path)
from osbtk import Generator, StoryboardOptions, create_storyboard
from osbtk.client.options import GeneratorContextOptions, TextRequestOptions
from osbtk.models import Storyboard

from .beatmap import (
    FEATHER_A,
    FEATHER_B,
    PARTICLE_BOTTOM,
    PARTICLE_TOP,
    SLOW_OPTIONS,
    synthetic_beatmap,
)
from .beatmap_effects import author_beatmap_effects
from .core import HEIGHT, WIDTH, seed_rng
from .effects import (
    author_main,
    author_particle_effect,
    author_phyllotaxis,
    author_pulses,
    author_trademark,
)
from .scene3d import (
    author_abstract_3d,
    author_particles_3d,
    combine_storyboards,
)

__all__ = ["build_angelic_layer", "combine_storyboards"]


def build_angelic_layer() -> Storyboard:
    def author(generator: Generator) -> Storyboard:
        generator.configure_context(
            GeneratorContextOptions(width=WIDTH, height=HEIGHT, randomSeed=0)
        )
        generator.load_beatmap(TextRequestOptions(text=synthetic_beatmap()))
        hit_objects = generator.hit_objects().hit_objects

        author_main(generator)
        author_trademark(generator)
        author_pulses(generator)
        particle3d = author_particles_3d(generator)
        author_particle_effect(generator, 0, 204522, 262704, PARTICLE_BOTTOM)
        author_particle_effect(generator, 10, 204522, 262704, PARTICLE_TOP)
        seed_rng(10)
        author_particle_effect(generator, None, 44522, 51795, SLOW_OPTIONS)
        author_particle_effect(generator, None, 291795, 306340, SLOW_OPTIONS)
        author_particle_effect(generator, 0, 204522, 233613, FEATHER_A)
        author_particle_effect(generator, 0, 204522, 233613, FEATHER_B)
        author_phyllotaxis(generator)
        abstract = author_abstract_3d(generator)
        author_beatmap_effects(generator, hit_objects)

        live = generator.generate()
        return combine_storyboards([live, *particle3d, abstract])

    return create_storyboard(StoryboardOptions(width=WIDTH, height=HEIGHT), author)
