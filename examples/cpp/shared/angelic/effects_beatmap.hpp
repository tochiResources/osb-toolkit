#pragma once
// Live hit-object follow spotlights and section highlight sliders.
#include "beatmap.hpp"

#include <map>
#include <optional>
#include <string>
#include <utility>
#include <vector>

namespace examples::angelic {

inline bool ends_with(const std::string& value, const std::string& suffix) {
    return value.size() >= suffix.size() &&
           value.compare(value.size() - suffix.size(), suffix.size(), suffix) == 0;
}

inline std::string replace_all_zeroes(std::string value) {
    value.erase(std::remove(value.begin(), value.end(), '0'), value.end());
    return value;
}

/// Authors the hit-object follow spotlights and section highlight sliders.
inline void author_beatmap_effects(Generator& generator, const std::vector<Hit>& hit_objects) {
    const auto slider_position_at = [](const Hit& hit, double time) {
        const double duration = std::max(1.0, hit.end_time - hit.start_time);
        const double t = clamp((time - hit.start_time) / duration, 0.0, 1.0);
        return Vector2{
            lerp(hit.x, hit.end_position.x, t),
            lerp(hit.y, hit.end_position.y, t),
        };
    };

    // HitobjectFollow
    {
        seed_rng(0);
        Layer layer = get_layer(generator, "spotlights follow", OsbLayer::Background);
        const auto follow = [&](double start_time, double end_time, double fade_out_threshold,
                                double opacity, double flicker, bool use_color,
                                const std::optional<std::vector<std::string>>& paths,
                                double fixed_scale, double fade_time) {
            for (int index = 0; index < static_cast<int>(hit_objects.size()); ++index) {
                const Hit& hit = hit_objects[static_cast<std::size_t>(index)];
                if (hit.start_time < start_time - 5.0 || end_time - 5.0 <= hit.start_time) {
                    continue;
                }
                const bool fade_out_disabled = hit.end_time < end_time - fade_out_threshold;
                const Hit* next =
                    !fade_out_disabled || index == static_cast<int>(hit_objects.size()) - 1
                        ? nullptr
                        : &hit_objects[static_cast<std::size_t>(index + 1)];
                const double real_end =
                    next ? next->start_time
                         : hit.end_time + (fade_time > 0.0 ? fade_time : 500.0);
                std::string path;
                if (paths) {
                    path = (*paths)[static_cast<std::size_t>(
                        ri(0, static_cast<int>(paths->size())))];
                } else {
                    const std::string raw = "sb/spotlight" + std::to_string(ri(0, 3)) + ".png";
                    path = replace_all_zeroes(raw);
                }
                Sprite sprite =
                    create_sprite(layer, path, OsbOrigin::Centre, hit.x, hit.y);
                const double scale_value =
                    fixed_scale > 0.0 ? fixed_scale : (ends_with(path, "spotlight.png") ? 4.0 : 2.0);
                scale(sprite, hit.start_time, scale_value);
                fade(sprite, OsbEasing::InSine, hit.start_time, real_end, opacity,
                     fade_out_disabled ? opacity + flicker : 0.0);
                if (use_color) {
                    additive(sprite, hit.start_time, real_end);
                    color(sprite, hit.start_time, hit.color);
                } else {
                    color(sprite, hit.start_time, COLOR.black);
                }
                rotate(sprite, hit.start_time, deg(rnd(-70.0, 70.0)));
                if (hit.kind == "Slider") {
                    const double timestep = BEAT / 8.0;
                    double time = hit.start_time;
                    for (;;) {
                        double segment_end = time + timestep;
                        const bool complete = hit.end_time - segment_end < 5.0;
                        if (complete) segment_end = hit.end_time;
                        const Vector2 start_pos = slider_position_at(hit, time);
                        const Vector2 end_pos = slider_position_at(hit, segment_end);
                        move(sprite, time, segment_end, start_pos, end_pos);
                        if (complete) break;
                        time += timestep;
                    }
                }
            }
        };
        const auto one_path = []() {
            return std::optional<std::vector<std::string>>(
                std::vector<std::string>{"sb/spotlight.png"});
        };
        follow(75431.0, 77022.0, 250.0, 0.8, 0.1, false, std::nullopt, 0.0, 0.0);
        follow(79976.0, 80772.0, 150.0, 0.8, 0.1, false, std::nullopt, 0.0, 0.0);
        follow(82704.0, 84181.0, 250.0, 0.8, 0.1, false, std::nullopt, 0.0, 0.0);
        follow(86795.0, 88045.0, 250.0, 0.8, 0.1, false, std::nullopt, 0.0, 0.0);
        follow(91795.0, 92590.0, 200.0, 0.8, 0.02, false, one_path(), 2.0, 0.0);
        follow(92704.0, 93499.0, 200.0, 0.8, 0.02, false, one_path(), 2.0, 0.0);
        follow(93613.0, 94408.0, 200.0, 0.8, 0.02, false, one_path(), 2.0, 0.0);
        follow(94522.0, 95317.0, 200.0, 0.8, 0.02, false, std::nullopt, 0.0, 0.0);
        follow(95431.0, 96795.0, 200.0, 0.8, 0.02, false, one_path(), 2.0, 0.0);
        const double offset = 14545.0;
        follow(91795.0 + offset, 92590.0 + offset, 200.0, 0.8, 0.02, false, one_path(), 2.0,
               0.0);
        follow(92704.0 + offset, 93499.0 + offset, 200.0, 0.8, 0.02, false, one_path(), 2.0,
               0.0);
        follow(93613.0 + offset, 94408.0 + offset, 200.0, 0.8, 0.02, false, one_path(), 2.0,
               0.0);
        follow(94522.0 + offset, 95317.0 + offset, 200.0, 0.8, 0.02, false, std::nullopt, 0.0,
               0.0);
        follow(95431.0 + offset, 96795.0 + offset, 200.0, 0.8, 0.02, false, one_path(), 2.0,
               0.0);
        follow(262704.0, 284522.0, 50.0, 0.8, 0.04, false, one_path(), 3.0, 150.0);
        follow(284522.0, 285885.0, 200.0, 0.8, 0.02, false,
               std::optional<std::vector<std::string>>(
                   std::vector<std::string>{"sb/spotlight1.png", "sb/spotlight2.png"}),
               0.0, 0.0);
        follow(285885.0, 291795.0, 50.0, 0.8, 0.04, false, one_path(), 3.0, 150.0);
    }

    // HitObjectHighlight
    {
        seed_rng(0);
        Layer layer = get_layer(generator, "spotlights highlight", OsbLayer::Foreground);
        const std::vector<std::pair<double, double>> sections = {
            {233613.0, 236795.0}, {237249.0, 240431.0}, {240886.0, 244067.0},
            {244522.0, 247931.0}, {248158.0, 251340.0}, {251795.0, 254976.0},
            {255431.0, 258613.0}, {259067.0, 262476.0},
        };
        for (const auto& [start_time, end_time] : sections) {
            Sprite sprite =
                create_sprite(layer, "sb/spotlight.png", OsbOrigin::Centre, 0.0, 0.0);
            scale(sprite, start_time, 3.0);
            fade(sprite, start_time, start_time + 200.0, 0.0, 0.9);
            fade(sprite, end_time, end_time + 200.0, 0.9, 0.0);
            color(sprite, start_time, COLOR.black);
            std::map<double, Vector2> positions;
            const auto value_at = [&](double time) {
                if (positions.empty()) return Vector2{0.0, 0.0};
                const auto first = positions.begin();
                if (time <= first->first) return first->second;
                const auto last = std::prev(positions.end());
                if (time >= last->first) return last->second;
                for (auto it = positions.begin(); std::next(it) != positions.end(); ++it) {
                    const auto next = std::next(it);
                    if (time <= next->first) {
                        const double t = next->first == it->first
                                             ? 0.0
                                             : (time - it->first) / (next->first - it->first);
                        return Vector2{
                            lerp(it->second.x, next->second.x, t),
                            lerp(it->second.y, next->second.y, t),
                        };
                    }
                }
                return last->second;
            };
            for (const Hit& hit : hit_objects) {
                if (start_time != 0.0 || end_time != 0.0) {
                    if (hit.start_time < start_time - 5.0 || end_time - 5.0 <= hit.start_time) {
                        continue;
                    }
                }
                const Vector2 offset = hit.stack_offset;
                if (hit.kind == "Slider") {
                    const double timestep = BEAT / 16.0;
                    double time = hit.start_time;
                    for (;;) {
                        double segment_end = time + timestep;
                        const bool complete = hit.end_time - segment_end < 5.0;
                        if (complete) segment_end = hit.end_time;
                        const Vector2 previous = value_at(time);
                        positions[time] = previous;
                        const Vector2 end = slider_position_at(hit, segment_end);
                        positions[time] = Vector2{end.x + offset.x, end.y + offset.y};
                        if (complete) break;
                        time += timestep;
                    }
                } else {
                    const Vector2 pos = slider_position_at(hit, hit.start_time);
                    positions[hit.start_time] = Vector2{pos.x + offset.x, pos.y + offset.y};
                }
            }
            if (positions.size() >= 2) {
                for (auto it = positions.begin(); std::next(it) != positions.end(); ++it) {
                    const auto next = std::next(it);
                    move(sprite, it->first, next->first, it->second, next->second);
                }
            }
        }
    }
}

}  // namespace examples::angelic
