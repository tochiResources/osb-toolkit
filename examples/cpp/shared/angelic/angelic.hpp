#pragma once
// Angelic Layer storyboard pipeline entry point. Every effect seeds the
// deterministic RNG explicitly, so all SDKs can reproduce the same structure.
#include "core.hpp"
#include "effects_beatmap.hpp"
#include "effects_main.hpp"
#include "effects_particles.hpp"
#include "scene3d.hpp"

#include <optional>
#include <string>
#include <vector>

namespace examples::angelic {

/// Recreates the "Angelic layer (Kurubukko Remix)" storyboard by tochiii
/// (https://osu.ppy.sh/users/3664366) for https://osu.ppy.sh/beatmapsets/2301567
/// using the live generator runtime and the SDK scene3d world bake helper.
inline Json build_angelic_layer(Generator& generator, const osbtk::Library& library) {
    osbtk::osb_client::GeneratorContextOptions context;
    context.width = WIDTH;
    context.height = HEIGHT;
    context.random_seed = 0;
    generator.configure_context(context);
    generator.load_beatmap(synthetic_beatmap());
    const Json hit_objects_json = generator.hit_objects();
    const std::vector<Hit> hit_objects = parse_hit_objects(hit_objects_json);

    author_main(generator);
    author_trademark(generator);
    author_pulses(generator);
    const std::vector<Json> particle3d = author_particles3d(generator, library);
    const ParticleOptions bottom = particle_bottom();
    const ParticleOptions top = particle_top();
    const ParticleOptions feather_b_options = feather_b();
    author_particle_effect(generator, 0, 204522.0, 262704.0, bottom);
    author_particle_effect(generator, 10, 204522.0, 262704.0, top);
    seed_rng(10);
    author_particle_effect(generator, std::nullopt, 44522.0, 51795.0, SLOW_OPTIONS);
    author_particle_effect(generator, std::nullopt, 291795.0, 306340.0, SLOW_OPTIONS);
    author_particle_effect(generator, 0, 204522.0, 233613.0, FEATHER_A);
    author_particle_effect(generator, 0, 204522.0, 233613.0, feather_b_options);
    author_phyllotaxis(generator);
    const Json abstract = author_abstract3d(generator, library);
    author_beatmap_effects(generator, hit_objects);

    const Json live = generator.generate();
    std::vector<Json> parts;
    parts.reserve(particle3d.size() + 2);
    parts.push_back(live);
    for (const Json& part : particle3d) parts.push_back(part);
    parts.push_back(abstract);
    return combine_storyboards(parts);
}

}  // namespace examples::angelic
