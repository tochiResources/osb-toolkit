#pragma once
// Angelic Layer storyboard pipeline entry point.
//
// Recreates the "Angelic layer (Kurubukko Remix)" storyboard by tochiii
// (https://osu.ppy.sh/users/3664366) for
// https://osu.ppy.sh/beatmapsets/2301567 using the C++ SDK runtime, loading the
// showcase fixture mapset and merging the live 2D effects with the baked 3D
// scenes in osu! layer order.
#include <algorithm>
#include <filesystem>
#include <optional>
#include <string>
#include <utility>
#include <vector>

#include "../../helpers.hpp"
#include "abstract3d.hpp"
#include "beatmap.hpp"
#include "effects_beatmap.hpp"
#include "effects_lyrics.hpp"
#include "effects_main.hpp"
#include "effects_particles.hpp"
#include "particles3d.hpp"

namespace examples::angelic {
using osbtk::osb_client::Generator;
using osbtk::sdk::Json;

namespace detail {
inline Json copied_array(const Json& object, const char* key) {
    const Json* value = object.find(key);

    if (value != nullptr && value->is_array()) {
        return *value;
    }

    return Json{Json::Array{}};
}

}  // namespace detail

/// Merges baked storyboard models by osu! layer in Background..Overlay order.
inline Json merge_storyboards(const std::vector<Json>& parts) {
    const std::vector<std::string> order = {"Background", "Fail", "Pass", "Foreground",
                                            "Overlay"};

    std::vector<Json::Array> sprites(order.size());
    std::vector<Json::Array> samples(order.size());

    for (const Json& part : parts) {
        const Json* layers = part.find("layers");
        if (layers == nullptr || !layers->is_array()) continue;

        for (const Json& layer : layers->array()) {
            const Json* osb_layer = layer.find("osbLayer");
            if (osb_layer == nullptr) continue;
            const std::string name = osb_layer->string();
            const auto found = std::find(order.begin(), order.end(), name);

            if (found == order.end()) {
                throw std::runtime_error("unknown storyboard layer: " + name);
            }

            const std::size_t index = static_cast<std::size_t>(found - order.begin());
            const Json layer_sprites = detail::copied_array(layer, "sprites");

            sprites[index].insert(sprites[index].end(), layer_sprites.array().begin(),
                                  layer_sprites.array().end());

            const Json layer_samples = detail::copied_array(layer, "samples");

            samples[index].insert(samples[index].end(), layer_samples.array().begin(),
                                  layer_samples.array().end());
        }
    }

    Json::Array layers;

    for (std::size_t index = 0; index < order.size(); ++index) {
        Json::Object layer;
        layer.emplace_back("identifier", Json{order[index]});
        layer.emplace_back("index", Json{static_cast<double>(index)});
        layer.emplace_back("osbLayer", Json{order[index]});
        layer.emplace_back("reverseDepth", Json{false});
        layer.emplace_back("samples", Json{std::move(samples[index])});
        layer.emplace_back("sprites", Json{std::move(sprites[index])});
        layers.push_back(Json{std::move(layer)});
    }

    Json::Object storyboard;
    storyboard.emplace_back("layers", Json{std::move(layers)});
    return Json{std::move(storyboard)};
}

/// Builds the full Angelic Layer storyboard through the SDK runtime. Generated
/// text assets are written under `asset_root` while beatmap data is loaded
/// from the fixture mapset.
inline Json build_angelic_layer(Generator& generator, const std::string& asset_root) {
    std::filesystem::create_directories(asset_root);
    osbtk::osb_client::GeneratorContextOptions context;
    context.width = osbtk::osb_client::StoryboardField::WidthWidescreen;
    context.height = osbtk::osb_client::StoryboardField::Height;
    context.mapset_path = asset_root;
    context.random_seed = 0;
    generator.configure_context(context);
    generator.load_mapset(examples::mapset_directory());
    const std::vector<BeatmapHit> hit_objects = load_hit_objects(generator);

    osbtk::osb_client::World world =
        generator.create_world(osbtk::osb_client::WorldCreateOptions{});

    // ## Live 2D layers

    addMain(generator);
    addTrademark(generator);
    addPulses(generator);
    addLyrics(generator);

    // ## Particle presets and 3D scenes

    const Json particle3d = addParticles3D(generator, world);

    addParticleEffect(generator, 0, 204522.0, 262704.0, particle_bottom());
    addParticleEffect(generator, 10, 204522.0, 262704.0, particle_top());

    generator.seed(10);
    addParticleEffect(generator, std::nullopt, 44522.0, 51795.0, SLOW_OPTIONS);
    addParticleEffect(generator, std::nullopt, 291795.0, 306340.0, SLOW_OPTIONS);
    addParticleEffect(generator, 0, 204522.0, 233613.0, FEATHER_A);
    addParticleEffect(generator, 0, 204522.0, 233613.0, feather_b());

    // ## Remaining 2D effects

    addPhyllotaxis(generator);
    const Json abstract = addAbstract3D(generator, world);
    addHitobjectFollow(generator, hit_objects);
    addHitobjectHighlight(generator, hit_objects);

    // Merge the live storyboard with the baked 3D scenes in osu! layer order.
    const Json live = generator.storyboard();
    std::vector<Json> parts;
    parts.reserve(3);
    parts.push_back(live);
    parts.push_back(particle3d);
    parts.push_back(abstract);
    return merge_storyboards(parts);
}

}  // namespace examples::angelic
