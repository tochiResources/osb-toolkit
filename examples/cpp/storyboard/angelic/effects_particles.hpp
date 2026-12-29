#pragma once
// Live (2D) particle and phyllotaxis feather effects.
#include <algorithm>
#include <cmath>
#include <map>
#include <string>
#include <utility>
#include <vector>

#include "../../helpers.hpp"
#include "beatmap.hpp"

namespace examples::angelic {
using osbtk::osb_client::Color;
using osbtk::osb_client::Generator;
using osbtk::osb_client::Image;
using osbtk::osb_client::Layer;
using osbtk::osb_client::Math;
using osbtk::osb_client::Origin;
using osbtk::osb_client::Sprite;
using osbtk::sdk::Color4;
using osbtk::sdk::CommandRequestKind;
using osbtk::sdk::OsbEasing;
using osbtk::sdk::OsbOrigin;
using osbtk::sdk::Vector2;
using osbtk::sdk::Vector4;

inline osbtk::sdk::Vector2 image_size(const std::string& path);

struct ParticleOptions {
    std::string path;
    osbtk::sdk::OsbOrigin origin = osbtk::sdk::OsbOrigin::Centre;
    osbtk::sdk::Vector2 scale{1.0, 1.0};
    double rotation = 0.0;
    osbtk::sdk::Color4 color{1.0, 1.0, 1.0, 1.0};
    double color_variance = 0.0;
    bool additive = false;
    int particle_count = 0;
    int lifetime = 0;
    osbtk::sdk::Vector2 spawn_origin{0.0, 0.0};
    double spawn_spread = 0.0;
    double angle = 0.0;
    double cutoff_at_y = 0.0;
    double angle_spread = 0.0;
    double speed = 0.0;
    osbtk::sdk::OsbEasing easing = osbtk::sdk::OsbEasing::None;
    std::string layer_name;
    osbtk::sdk::OsbLayer osb_layer = osbtk::sdk::OsbLayer::Background;
    bool varying_speed = false;
    bool feather = false;
};

// Presets: drifting feathers, and small dots rising from the bottom of the screen.
inline const ParticleOptions FEATHER_A{
    "sb/feather/feather1.png",
    osbtk::sdk::OsbOrigin::Centre,
    {0.05, 0.05},
    360.0,
    FEATHER_A_COLOR,
    0.2,
    true,
    200,
    5000,
    {320.0, 200.0},
    100.0,
    -20.0,
    0.0,
    20.0,
    50.0,
    osbtk::sdk::OsbEasing::None,
    "feathers",
    osbtk::sdk::OsbLayer::Foreground,
    true,
    true,
};

inline ParticleOptions feather_b() {
    ParticleOptions options = FEATHER_A;
    options.color = FEATHER_B_COLOR;
    options.color_variance = 0.6;
    options.angle = -160.0;
    return options;
}

inline const ParticleOptions SLOW_OPTIONS{
    "sb/p.png",
    osbtk::sdk::OsbOrigin::Centre,
    {0.01, 0.01},
    0.0,
    WHITE,
    0.0,
    true,
    150,
    10000,
    {320.0, 480.0},
    360.0,
    -90.0,
    300.0,
    60.0,
    10.0,
    osbtk::sdk::OsbEasing::None,
    "",
    osbtk::sdk::OsbLayer::Background,
    false,
    false,
};

inline ParticleOptions particle_bottom() {
    ParticleOptions options = SLOW_OPTIONS;
    options.path = "sb/p.png";
    options.scale = {0.005, 0.005};
    options.particle_count = 200;
    options.speed = 50.0;
    options.layer_name = "particles bottom";
    options.osb_layer = osbtk::sdk::OsbLayer::Background;
    return options;
}

inline ParticleOptions particle_top() {
    ParticleOptions options = particle_bottom();
    options.scale = {0.01, 0.01};
    options.particle_count = 100;
    options.layer_name = "particles top";
    options.osb_layer = osbtk::sdk::OsbLayer::Overlay;
    return options;
}

/// Authors one looping 2D particle effect with visibility culling.
inline void addParticleEffect(Generator& generator, std::optional<int> seed, double start,
                              double end, const ParticleOptions& options) {
    if (seed) generator.seed(*seed);
    const double audio_duration = generator.audio_duration();
    if (audio_duration > 0.0) end = std::min(end, audio_duration);
    start = std::min(start, end);
    const double duration = end - start;
    // ## Particle loop

    const double loop_count =
        std::max(1.0, std::floor(duration / static_cast<double>(options.lifetime)));

    const std::string name =
        options.layer_name.empty() ? std::string(osbtk::sdk::to_string(options.osb_layer))
                                   : options.layer_name;

    Layer layer = generator.get_layer(name, options.osb_layer);

    for (int index = 0; index < options.particle_count; ++index) {
        // Spawn at a random point around the emitter and fly at the emitter's angle, give or take
        // half its spread.
        const double spawn_angle = generator.random(0.0, Math::TWO_PI);

        const double spawn_distance =
            Math::sqrt(generator.random(0.0, 1.0)) * options.spawn_spread;

        const double speed = options.varying_speed
                                 ? options.speed * generator.random(0.5, 1.5)
                                 : options.speed;

        const double move_angle =
            Math::radians(options.angle +
                          generator.random(-options.angle_spread, options.angle_spread) * 0.5);

        const double move_distance = speed * options.lifetime * 0.001;
        const double sprite_rotation = move_angle + Math::radians(options.rotation);

        const Vector2 start_position{
            options.spawn_origin.x + std::cos(spawn_angle) * spawn_distance,
            options.spawn_origin.y + std::sin(spawn_angle) * spawn_distance,
        };

        const Vector2 end_position_real{
            start_position.x + std::cos(move_angle) * move_distance,
            start_position.y + std::sin(move_angle) * move_distance,
        };

        const Vector2 end_position{
            end_position_real.x,
            Math::clamp(end_position_real.y, options.cutoff_at_y, 1000.0),
        };

        const double loop_duration = duration / loop_count;

        const double start_time =
            start + (static_cast<double>(index) * loop_duration) / options.particle_count;

        const double end_time = start_time + loop_duration * loop_count;
        Vector2 scale_value;

        if (options.feather) {
            scale_value = Vector2{options.scale.x * generator.random(0.5, 1.5),
                                  options.scale.y * generator.random(0.5, 1.5)};
        } else {
            const double shift = generator.random(0.5, 1.2);
            scale_value = Vector2{options.scale.x * shift, options.scale.y * shift};
        }

        const int feather_index = options.feather
                                      ? static_cast<int>(generator.random_int(1, 4)
                                                             .at("value")
                                                             .number())
                                      : 0;

        const int flip_h_value = options.feather
                                     ? static_cast<int>(generator.random_int(0, 20)
                                                            .at("value")
                                                            .number())
                                     : 0;

        const std::string path =
            options.feather ? "sb/feather/feather" + std::to_string(feather_index) + ".png"
                            : options.path;

        const Vector2 bitmap = image_size(path);
        const Vector2 size{bitmap.x * scale_value.x, bitmap.y * scale_value.y};

        const Vector2 origin_vector =
            Origin::get_origin_vector(options.origin, size.x, size.y);

        // Skip a particle whose whole flight stays off screen.
        bool visible = false;

        for (double time = 0.0; time < loop_duration; time += 200.0) {
            const double progress = loop_duration == 0.0 ? 0.0 : time / loop_duration;

            const Vector2 position{
                Math::lerp(start_position.x, end_position.x, progress),
                Math::lerp(start_position.y, end_position.y, progress),
            };

            if (Origin::in_screen_bounds(position, size, sprite_rotation, origin_vector)) {
                visible = true;
                break;
            }
        }

        if (!visible) continue;
        Color4 color_value = options.color;

        if (options.color_variance > 0.0) {
            // Vary the saturation and lightness around the base color, keeping the hue.
            const double variance = Math::clamp(options.color_variance, 0.0, 1.0);
            const osbtk::sdk::Json hsl_json = Color::to_hsl(color_value);

            const Vector4 hsla{hsl_json.at("x").number(), hsl_json.at("y").number(),
                               hsl_json.at("z").number(), hsl_json.at("w").number()};

            const double s_min = std::max(0.0, hsla.y - variance * 0.5);
            const double s_max = std::min(s_min + variance, 1.0);
            const double v_min = std::max(0.0, hsla.z - variance * 0.5);
            const double v_max = std::min(v_min + variance, 1.0);

            const Vector4 varied{hsla.x, generator.random(s_min, s_max),
                                 generator.random(v_min, v_max), color_value.a};

            color_value = osbtk::sdk::parse_color(Color::from_hsl(varied));
        }

        Sprite sprite = layer.create_sprite(path, options.origin);
        sprite.command(CommandRequestKind::Move, 0.0, Vector2{0.0, 0.0});

        if (options.feather) {
            if (sprite_rotation != 0.0) {
                sprite.command(CommandRequestKind::Rotate, start_time, end_time,
                               generator.random(-sprite_rotation, sprite_rotation),
                               generator.random(-sprite_rotation, sprite_rotation));
            }
        } else if (sprite_rotation != 0.0) {
            sprite.command(CommandRequestKind::Rotate, start_time, sprite_rotation);
        }

        if (color_value.r != 1.0 || color_value.g != 1.0 || color_value.b != 1.0) {
            sprite.command(CommandRequestKind::Color, start_time, color_value);
        }

        if (scale_value.x != 1.0 || scale_value.y != 1.0) {
            if (scale_value.x != scale_value.y) {
                sprite.command(CommandRequestKind::ScaleVec, start_time, scale_value);
            } else {
                sprite.command(CommandRequestKind::Scale, start_time, scale_value.x);
            }
        }

        if (options.additive) {
            sprite.command(CommandRequestKind::Additive, start_time, end_time, 1.0, 1.0);
        }

        if (options.feather && flip_h_value > 10) {
            sprite.command(CommandRequestKind::FlipH, start_time, end_time, 1.0, 1.0);
        }

        sprite.start_loop_group(start_time, loop_count);

        sprite.command(CommandRequestKind::Fade, OsbEasing::Out, 0.0, loop_duration * 0.2, 0.0,
                       color_value.a);

        sprite.command(CommandRequestKind::Fade, OsbEasing::In, loop_duration * 0.8, loop_duration,
                       color_value.a, 0.0);

        sprite.command(CommandRequestKind::Move, options.easing, 0.0, loop_duration, start_position,
                       end_position);

        sprite.end_group();
    }
}

/// Authors the 2D phyllotaxis (golden-spiral) feather swirls.
inline void addPhyllotaxis(Generator& generator) {
    // ## Backdrop

    generator.seed(2);
    Layer layer = generator.get_layer("phyllotaxis", osbtk::sdk::OsbLayer::Background);
    const double start_time = 262704.0;
    const double end_time = 291795.0;
    Sprite bg = layer.create_sprite("sb/pixel.png", OsbOrigin::Centre);
    bg.command(CommandRequestKind::Move, 0.0, Vector2{320.0, 240.0});

    bg.command(CommandRequestKind::ScaleVec, start_time,
               Vector2{osbtk::osb_client::StoryboardField::WidthWidescreen,
                       osbtk::osb_client::StoryboardField::Height});

    bg.command(CommandRequestKind::Fade, start_time, start_time + 150.0, 0.0, 1.0);
    bg.command(CommandRequestKind::Fade, end_time, end_time + 1500.0, 1.0, 0.0);
    Sprite overlay = layer.create_sprite("sb/highlight.png", OsbOrigin::Centre);
    overlay.command(CommandRequestKind::Move, 0.0, Vector2{320.0, 240.0});
    overlay.command(CommandRequestKind::Scale, start_time, 0.6);

    overlay.command(CommandRequestKind::Color, start_time,
                    Color4::from_rgba8(233, 233, 233));

    overlay.command(CommandRequestKind::Fade, start_time, start_time + 1500.0, 0.0, 1.0);
    overlay.command(CommandRequestKind::Fade, end_time, end_time + 50.0, 1.0, 0.0);

    // ## Feather spirals

    const double duration = end_time - start_time;

    // Feather spirals: each spiral places its feathers like seeds in a sunflower (radius grows with
    // the square root of the index), turning slowly over time. The path is sampled every
    // `smoothness` ms.
    const double smoothness = 5000.0;

    for (int amount = 0; amount < 15; ++amount) {
        const double start =
            start_time + static_cast<int>(generator
                                              .random_int(
                                                  0, static_cast<int>(std::floor(duration / 6.0)))
                                              .at("value")
                                              .number());

        const double end =
            end_time - static_cast<int>(generator
                                            .random_int(
                                                0, static_cast<int>(std::floor(duration / 6.0)))
                                            .at("value")
                                            .number());

        const int count =
            static_cast<int>(generator.random_int(40, 70).at("value").number());

        const double angle = generator.random(-5.0, 6.0);
        const double angle_radians = Math::radians(angle);

        const int spacing =
            static_cast<int>(generator.random_int(5, 20).at("value").number());

        const int center_x =
            static_cast<int>(generator.random_int(100, 600).at("value").number());

        const int center_y =
            static_cast<int>(generator.random_int(50, 430).at("value").number());

        std::vector<std::vector<std::pair<double, Vector2>>> points(
            static_cast<std::size_t>(count));

        const bool opposite_angle = angle <= 0.0;
        const double angle_step = 0.000001;

        for (int index = 0; index < count; ++index) {
            const double radius =
                static_cast<double>(spacing) * Math::sqrt(static_cast<double>(index));

            for (double t = start; t < end; t += smoothness) {
                const double theta =
                    index * (angle_radians + angle_step * (start - t));

                const double actual = opposite_angle ? -theta : theta;

                points[static_cast<std::size_t>(index)].push_back(
                    {t, Vector2{radius * Math::cos(actual) + center_x,
                                radius * Math::sin(actual) + center_y}});
            }
        }

        for (int index = 0; index < count; ++index) {
            const int feather_index =
                static_cast<int>(generator.random_int(2, 4).at("value").number());

            Sprite sprite = layer.create_sprite(
                "sb/feather/feather" + std::to_string(feather_index) + ".png",
                OsbOrigin::Centre);

            sprite.command(CommandRequestKind::Move, 0.0, Vector2{0.0, 0.0});

            // Feathers appear one after another, 10 ms apart, and leave in reverse order.
            const double time_per_sprite = 10.0;

            sprite.command(CommandRequestKind::Fade, start + time_per_sprite * index - 200.0,
                           start + time_per_sprite * index, 0.0, 1.0);

            sprite.command(CommandRequestKind::Fade, end - time_per_sprite * index - 200.0,
                           end - time_per_sprite * index, 1.0, 0.0);

            const auto& frames = points[static_cast<std::size_t>(index)];

            for (std::size_t frame = 0; frame + 1 < frames.size(); ++frame) {
                const auto& a = frames[frame];
                const auto& b = frames[frame + 1];
                sprite.command(CommandRequestKind::Move, a.first, b.first, a.second, b.second);
            }

            const double scale_multiplier = generator.random(0.1, 1.0);
            const double real_scaling = generator.random(0.03, 0.3);

            sprite.command(CommandRequestKind::Scale, start + time_per_sprite * index,
                           start + time_per_sprite * index + 200.0,
                           0.03 * scale_multiplier, real_scaling * scale_multiplier);

            const double rotation_angle = generator.random(0.0, 360.0);
            const double rotation_radians = Math::radians(rotation_angle);

            sprite.command(CommandRequestKind::Rotate, start, end, rotation_radians,
                           rotation_radians);

            const double black = generator.random(0.0, 0.25);

            sprite.command(CommandRequestKind::Color, static_cast<double>(index),
                           Color4{black, black, black, 1.0});
        }
    }
}

namespace detail {
inline Vector2 image_size_cached(const std::string& path) {
    static std::map<std::string, Vector2> cache;
    const auto found = cache.find(path);
    if (found != cache.end()) return found->second;
    const osbtk::sdk::Json info = Image::info(examples::mapset_file(path));
    const Vector2 size{info.at("width").number(), info.at("height").number()};
    cache.emplace(path, size);
    return size;
}

}  // namespace detail

inline Vector2 image_size(const std::string& path) {
    return detail::image_size_cached(path);
}

}  // namespace examples::angelic
