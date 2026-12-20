#pragma once
// Live (2D) particle and phyllotaxis feather effects.
#include "beatmap.hpp"

#include <algorithm>
#include <cmath>
#include <optional>
#include <string>
#include <utility>
#include <vector>

namespace examples::angelic {

/// Authors one looping 2D particle effect with visibility culling.
inline void author_particle_effect(Generator& generator, std::optional<int> seed, double start,
                                   double end, const ParticleOptions& options) {
    if (seed) seed_rng(*seed);
    end = std::min(end, AUDIO_DURATION);
    start = std::min(start, end);
    const double duration = end - start;
    const double loop_count =
        std::max(1.0, std::floor(duration / static_cast<double>(options.lifetime)));
    Layer layer = get_layer(generator, options.layer_name, options.osb_layer);
    for (int index = 0; index < options.particle_count; ++index) {
        const double spawn_angle = rnd(0.0, 3.14159265358979323846 * 2.0);
        const double spawn_distance = options.spawn_spread * std::sqrt(rnd(0.0, 1.0));
        const double speed =
            options.varying_speed ? options.speed * rnd(0.5, 1.5) : options.speed;
        const double move_angle =
            deg(options.angle + rnd(-options.angle_spread, options.angle_spread) * 0.5);
        const double move_distance = speed * options.lifetime * 0.001;
        const double sprite_rotation = move_angle + deg(options.rotation);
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
            clamp(end_position_real.y, options.cutoff_at_y, 1000.0),
        };
        const double loop_duration = duration / loop_count;
        const double start_time =
            start + (static_cast<double>(index) * loop_duration) / options.particle_count;
        const double end_time = start_time + loop_duration * loop_count;
        Vector2 scale_value;
        if (options.feather) {
            const double scale_x = options.scale.x * rnd(0.5, 1.5);
            const double scale_y = options.scale.y * rnd(0.5, 1.5);
            scale_value = Vector2{scale_x, scale_y};
        } else {
            const double shift = rnd(0.5, 1.2);
            scale_value = Vector2{options.scale.x * shift, options.scale.y * shift};
        }
        const int feather_index = options.feather ? ri(1, 4) : 0;
        const int flip_h_value = options.feather ? ri(0, 20) : 0;
        const std::string path =
            options.feather
                ? "sb/feather/feather" + std::to_string(feather_index) + ".png"
                : options.path;
        const BitmapSize bitmap = bitmap_size(path);
        if (!in_screen_bounds(bitmap, start_position, end_position, sprite_rotation, scale_value,
                              options.origin, loop_duration)) {
            continue;
        }
        Color color_value = options.color;
        if (options.color_variance > 0.0) {
            const double variance = clamp(options.color_variance, 0.0, 1.0);
            const auto hsl = rgb_to_hsl(color_value);
            const double s_min = std::max(0.0, hsl[1] - variance * 0.5);
            const double s_max = std::min(s_min + variance, 1.0);
            const double v_min = std::max(0.0, hsl[2] - variance * 0.5);
            const double v_max = std::min(v_min + variance, 1.0);
            const double saturation = rnd(s_min, s_max);
            const double lightness = rnd(v_min, v_max);
            color_value = hsl_to_rgb(hsl[0], saturation, lightness, color_value.a);
        }
        Sprite sprite = create_sprite(layer, path, options.origin, 0.0, 0.0);
        if (options.feather) {
            if (sprite_rotation != 0.0) {
                const double from_rotation = rnd(-sprite_rotation, sprite_rotation);
                const double to_rotation = rnd(-sprite_rotation, sprite_rotation);
                rotate(sprite, start_time, end_time, from_rotation, to_rotation);
            }
        } else if (sprite_rotation != 0.0) {
            rotate(sprite, start_time, sprite_rotation);
        }
        if (color_value.r != 1.0 || color_value.g != 1.0 || color_value.b != 1.0) {
            color(sprite, start_time, color_value);
        }
        if (scale_value.x != 1.0 || scale_value.y != 1.0) {
            if (scale_value.x != scale_value.y) {
                scale_vec(sprite, start_time, scale_value);
            } else {
                scale(sprite, start_time, scale_value.x);
            }
        }
        if (options.additive) additive(sprite, start_time, end_time);
        if (options.feather && flip_h_value > 10) flip_h(sprite, start_time, end_time);
        start_loop_group(sprite, start_time, loop_count);
        fade(sprite, OsbEasing::Out, 0.0, loop_duration * 0.2, 0.0, color_value.a);
        fade(sprite, OsbEasing::In, loop_duration * 0.8, loop_duration, color_value.a, 0.0);
        move(sprite, options.easing, 0.0, loop_duration, start_position, end_position);
        end_group(sprite);
    }
}

struct PhyllotaxisPoint {
    double time = 0.0;
    double x = 0.0;
    double y = 0.0;
};

/// Authors the 2D phyllotaxis (golden-spiral) feather swirls.
inline void author_phyllotaxis(Generator& generator) {
    seed_rng(2);
    Layer layer = get_layer(generator, "phyllotaxis", OsbLayer::Background);
    const double start_time = 262704.0;
    const double end_time = 291795.0;
    Sprite bg = create_sprite(layer, "sb/pixel.png", OsbOrigin::Centre, 320.0, 240.0);
    scale_vec(bg, start_time, Vector2{WIDTH, HEIGHT});
    fade(bg, start_time, start_time + 150.0, 0.0, 1.0);
    fade(bg, end_time, end_time + 1500.0, 1.0, 0.0);
    Sprite overlay = create_sprite(layer, "sb/highlight.png", OsbOrigin::Centre, 320.0, 240.0);
    scale(overlay, start_time, 0.6);
    color(overlay, start_time, Color{233.0 / 255.0, 233.0 / 255.0, 233.0 / 255.0, 1.0});
    fade(overlay, start_time, start_time + 1500.0, 0.0, 1.0);
    fade(overlay, end_time, end_time + 50.0, 1.0, 0.0);
    const double duration = end_time - start_time;
    const double smoothness = 5000.0;
    for (int amount = 0; amount < 15; ++amount) {
        const double start =
            start_time + ri(0, static_cast<int>(std::floor(duration / 6.0)));
        const double end =
            end_time - ri(0, static_cast<int>(std::floor(duration / 6.0)));
        const int count = ri(40, 70);
        const double angle = rnd(-5.0, 6.0);
        const int spacing = ri(5, 20);
        const int center_x = ri(100, 600);
        const int center_y = ri(50, 430);
        std::vector<std::vector<PhyllotaxisPoint>> points(static_cast<std::size_t>(count));
        const bool opposite_angle = angle <= 0.0;
        const double angle_step = 0.000001;
        for (int index = 0; index < count; ++index) {
            const double radius =
                static_cast<double>(spacing) * std::sqrt(static_cast<double>(index));
            for (double t = start; t < end; t += smoothness) {
                const double theta =
                    index * (deg(angle) + angle_step * (start - t));
                const double actual = opposite_angle ? -theta : theta;
                points[static_cast<std::size_t>(index)].push_back(PhyllotaxisPoint{
                    t,
                    radius * std::cos(actual) + center_x,
                    radius * std::sin(actual) + center_y,
                });
            }
        }
        for (int index = 0; index < count; ++index) {
            const int feather_index = ri(2, 4);
            Sprite sprite = create_sprite(
                layer, "sb/feather/feather" + std::to_string(feather_index) + ".png",
                OsbOrigin::Centre, 0.0, 0.0);
            const double time_per_sprite = 10.0;
            fade(sprite, start + time_per_sprite * index - 200.0,
                 start + time_per_sprite * index, 0.0, 1.0);
            fade(sprite, end - time_per_sprite * index - 200.0,
                 end - time_per_sprite * index, 1.0, 0.0);
            const auto& frames = points[static_cast<std::size_t>(index)];
            for (std::size_t frame = 0; frame + 1 < frames.size(); ++frame) {
                const auto& a = frames[frame];
                const auto& b = frames[frame + 1];
                move(sprite, a.time, b.time, Vector2{a.x, a.y}, Vector2{b.x, b.y});
            }
            const double scale_multiplier = rnd(0.1, 1.0);
            const double real_scaling = rnd(0.03, 0.3);
            scale(sprite, start + time_per_sprite * index,
                  start + time_per_sprite * index + 200.0, 0.03 * scale_multiplier,
                  real_scaling * scale_multiplier);
            const double rotation_angle = rnd(0.0, 360.0);
            rotate(sprite, start, end, deg(rotation_angle), deg(rotation_angle));
            const double black = rnd(0.0, 0.25);
            color(sprite, static_cast<double>(index), Color{black, black, black, 1.0});
        }
    }
}

}  // namespace examples::angelic
