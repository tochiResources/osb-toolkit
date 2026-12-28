#pragma once
// Live beatmap-driven effects: hit-object follow spotlights and section
// highlight sliders. Slider sampling comes from the generator runtime.
#include <algorithm>
#include <map>
#include <optional>
#include <string>
#include <utility>
#include <vector>

#include "../../helpers.hpp"
#include "beatmap.hpp"

namespace examples::angelic {
using osbtk::osb_client::Generator;
using osbtk::osb_client::Layer;
using osbtk::osb_client::Math;
using osbtk::osb_client::OsuPlayfield;
using osbtk::osb_client::Sprite;
using osbtk::sdk::Color4;
using osbtk::sdk::CommandRequestKind;
using osbtk::sdk::OsbEasing;
using osbtk::sdk::OsbOrigin;
using osbtk::sdk::Vector2;

struct BeatmapHit {
    double start_time = 0.0;
    double end_time = 0.0;
    double x = 0.0;
    double y = 0.0;
    Vector2 stack_offset = Vector2::Zero;
    std::string kind;
    Color4 color = Color4::White;
    /// The full SDK model, sent to `OsuPlayfield::hit_object_position_at`.
    osbtk::osb_client::HitObject model;
};

namespace detail {
/// Converts a hit object's JSON into the SDK model, keeping the fields that
/// position sampling reads (kind, timing, position and slider geometry).
inline osbtk::osb_client::HitObject hit_object_model(const osbtk::sdk::Json& object) {
    const auto number = [](const osbtk::sdk::Json& json, const char* key, double fallback) {
        const osbtk::sdk::Json* value = json.find(key);
        return value != nullptr && value->is_number() ? value->number() : fallback;
    };

    const auto curve_type = [](const osbtk::sdk::Json& json) {
        const osbtk::sdk::Json* value = json.find("curveType");

        return osbtk::sdk::slider_curve_type_from(
            value != nullptr && value->is_string() ? value->string() : "");
    };

    osbtk::osb_client::HitObject model;
    model.start_time = number(object, "startTime", 0.0);
    model.end_time = number(object, "endTime", model.start_time);
    model.x = number(object, "x", 0.0);
    model.y = number(object, "y", 0.0);

    if (const osbtk::sdk::Json* kind = object.find("kind"); kind != nullptr && kind->is_string()) {
        model.kind = kind->string();
    }

    if (
        const osbtk::sdk::Json* end = object.find("endPosition"); end != nullptr && end->is_object()
    ) {
        model.end_position = osbtk::sdk::parse_vec2(*end);
    }

    if (const osbtk::sdk::Json* slider = object.find("slider");
        slider != nullptr && slider->is_object()) {
        osbtk::osb_client::SliderData data;
        if (const osbtk::sdk::Json* points = slider->find("controlPoints");
            points != nullptr && points->is_array()) {
            for (const osbtk::sdk::Json& point : points->array()) {
                data.control_points.push_back(osbtk::sdk::parse_vec2(point));
            }
        }

        data.curve_type = curve_type(*slider);
        if (const osbtk::sdk::Json* segments = slider->find("segments");
            segments != nullptr && segments->is_array()) {
            std::vector<osbtk::osb_client::SliderSegment> parsed;

            for (const osbtk::sdk::Json& segment : segments->array()) {
                osbtk::osb_client::SliderSegment entry;
                entry.start_index = static_cast<int>(number(segment, "startIndex", 0.0));
                entry.curve_type = curve_type(segment);
                parsed.push_back(entry);
            }

            data.segments = std::move(parsed);
        }

        data.pixel_length = number(*slider, "pixelLength", 0.0);
        data.repeat_count = static_cast<int>(number(*slider, "repeatCount", 0.0));
        data.repeats = static_cast<int>(number(*slider, "repeats", 0.0));

        if (const osbtk::sdk::Json* tip = slider->find("tipPosition"); tip != nullptr) {
            data.tip_position = osbtk::sdk::parse_vec2(*tip);
        }

        data.travel_count = static_cast<int>(number(*slider, "travelCount", 0.0));
        data.travel_duration = number(*slider, "travelDuration", 0.0);
        model.slider = std::move(data);
    }

    return model;
}

}  // namespace detail

/// Reads the loaded beatmap's hit objects from the generator runtime.
inline std::vector<BeatmapHit> load_hit_objects(Generator& generator) {
    const osbtk::sdk::Json result = generator.hit_objects();
    std::vector<BeatmapHit> hits;
    const osbtk::sdk::Json* objects = result.find("hitObjects");
    if (objects == nullptr || !objects->is_array()) return hits;

    for (const osbtk::sdk::Json& object : objects->array()) {
        BeatmapHit hit;
        hit.start_time = object.at("startTime").number();

        hit.end_time = object.find("endTime") != nullptr
                           ? object.at("endTime").number()
                           : hit.start_time;

        hit.x = object.at("x").number();
        hit.y = object.at("y").number();
        if (const osbtk::sdk::Json* offset = object.find("stackOffset");
            offset != nullptr && offset->is_object()) {
            hit.stack_offset = osbtk::sdk::parse_vec2(*offset);
        }

        if (const osbtk::sdk::Json* kind = object.find("kind");
            kind != nullptr && kind->is_string()) {
            hit.kind = kind->string();
        }

        if (const osbtk::sdk::Json* color = object.find("color");
            color != nullptr && color->is_object()) {
            hit.color = osbtk::sdk::parse_color(*color);
        }

        hit.model = detail::hit_object_model(object);
        hits.push_back(std::move(hit));
    }

    return hits;
}

namespace detail {
inline bool ends_with(const std::string& value, const std::string& suffix) {
    return value.size() >= suffix.size() &&
           value.compare(value.size() - suffix.size(), suffix.size(), suffix) == 0;
}

inline std::string strip_zeroes(std::string value) {
    value.erase(std::remove(value.begin(), value.end(), '0'), value.end());
    return value;
}

}  // namespace detail

/// Authors the spotlight followers for every configured timing window in the
/// showcase map. Each window uses the same independent RNG seed as Storybrew.
inline void addHitobjectFollow(Generator& generator, const std::vector<BeatmapHit>& hit_objects) {
    generator.seed(0);
    Layer layer = generator.get_layer("spotlights follow", osbtk::sdk::OsbLayer::Background);

    const auto follow = [&](double start_time, double end_time, double fade_out_threshold,
                            double opacity, double flicker, bool use_color,
                            const std::optional<std::vector<std::string>>& paths,
                            double fixed_scale, double fade_time) {
        for (std::size_t index = 0; index < hit_objects.size(); ++index) {
            const BeatmapHit& hit = hit_objects[index];

            if (hit.start_time < start_time - 5.0 || end_time - 5.0 <= hit.start_time) {
                continue;
            }

            const bool fade_out_disabled = hit.end_time < end_time - fade_out_threshold;

            const BeatmapHit* next =
                !fade_out_disabled || index + 1 == hit_objects.size()
                    ? nullptr
                    : &hit_objects[index + 1];

            const double real_end =
                next != nullptr ? next->start_time
                                : hit.end_time + (fade_time > 0.0 ? fade_time : 500.0);

            std::string path;

            if (paths) {
                const int path_index = static_cast<int>(
                    generator.random_int(0, static_cast<int>(paths->size()))
                        .at("value")
                        .number());

                path = (*paths)[static_cast<std::size_t>(path_index)];
            } else {
                const int image_index = static_cast<int>(
                    generator.random_int(0, 3).at("value").number());

                path = detail::strip_zeroes("sb/spotlight" + std::to_string(image_index) + ".png");
            }

            Sprite sprite = layer.create_sprite(path, OsbOrigin::Centre);

            if (hit.kind != "Slider") {
                sprite.command(CommandRequestKind::Move, hit.start_time,
                               Vector2{hit.x, hit.y});
            }

            const double scale_value =
                fixed_scale > 0.0
                    ? fixed_scale
                    : (detail::ends_with(path, "spotlight.png") ? 4.0 : 2.0);

            sprite.command(CommandRequestKind::Scale, hit.start_time, scale_value);

            sprite.command(CommandRequestKind::Fade, OsbEasing::InSine, hit.start_time, real_end,
                           opacity, fade_out_disabled ? opacity + flicker : 0.0);

            if (use_color) {
                sprite.command(CommandRequestKind::Additive, hit.start_time, real_end, 1.0, 1.0);
                sprite.command(CommandRequestKind::Color, hit.start_time, hit.color);
            } else {
                sprite.command(CommandRequestKind::Color, hit.start_time, Color4::Black);
            }

            sprite.command(CommandRequestKind::Rotate, hit.start_time,
                           Math::radians(generator.random(-70.0, 70.0)));

            if (hit.kind == "Slider") {
                const double timestep = generator.beat_duration_at(hit.start_time) / 8.0;
                double time = hit.start_time;

                for (;;) {
                    double segment_end = time + timestep;
                    const bool complete = hit.end_time - segment_end < 5.0;
                    if (complete) segment_end = hit.end_time;

                    const Vector2 start_pos =
                        OsuPlayfield::hit_object_position_at(hit.model, time);

                    const Vector2 end_pos =
                        OsuPlayfield::hit_object_position_at(hit.model, segment_end);

                    sprite.command(CommandRequestKind::Move, time, segment_end, start_pos, end_pos);
                    if (complete) break;
                    time += timestep;
                }
            }
        }
    };

    // ## Follow windows

    follow(75431.0, 77022.0, 250.0, 0.8, 0.1, false, std::nullopt, 0.0, 0.0);
    follow(79976.0, 80772.0, 150.0, 0.8, 0.1, false, std::nullopt, 0.0, 0.0);
    follow(82704.0, 84181.0, 250.0, 0.8, 0.1, false, std::nullopt, 0.0, 0.0);
    follow(86795.0, 88045.0, 250.0, 0.8, 0.1, false, std::nullopt, 0.0, 0.0);

    const std::optional<std::vector<std::string>> one_path =
        std::vector<std::string>{"sb/spotlight.png"};

    follow(91795.0, 92590.0, 200.0, 0.8, 0.02, false, one_path, 2.0, 0.0);
    follow(92704.0, 93499.0, 200.0, 0.8, 0.02, false, one_path, 2.0, 0.0);
    follow(93613.0, 94408.0, 200.0, 0.8, 0.02, false, one_path, 2.0, 0.0);
    follow(94522.0, 95317.0, 200.0, 0.8, 0.02, false, std::nullopt, 2.0, 0.0);
    follow(95431.0, 96795.0, 200.0, 0.8, 0.02, false, one_path, 2.0, 0.0);

    const double offset = 14545.0;
    follow(91795.0 + offset, 92590.0 + offset, 200.0, 0.8, 0.02, false, one_path, 2.0, 0.0);
    follow(92704.0 + offset, 93499.0 + offset, 200.0, 0.8, 0.02, false, one_path, 2.0, 0.0);
    follow(93613.0 + offset, 94408.0 + offset, 200.0, 0.8, 0.02, false, one_path, 2.0, 0.0);
    follow(94522.0 + offset, 95317.0 + offset, 200.0, 0.8, 0.02, false, std::nullopt, 2.0, 0.0);
    follow(95431.0 + offset, 96795.0 + offset, 200.0, 0.8, 0.02, false, one_path, 2.0, 0.0);

    follow(262704.0, 284522.0, 50.0, 0.8, 0.04, false, one_path, 3.0, 150.0);

    const std::optional<std::vector<std::string>> two_paths =
        std::vector<std::string>{"sb/spotlight1.png", "sb/spotlight2.png"};

    follow(284522.0, 285885.0, 200.0, 0.8, 0.02, false, two_paths, 0.0, 0.0);
    follow(285885.0, 291795.0, 50.0, 0.8, 0.04, false, one_path, 3.0, 150.0);
}

/// Authors the eight highlight sprites across the kiai section of the map.
inline void addHitobjectHighlight(Generator& generator,
                                  const std::vector<BeatmapHit>& hit_objects) {
    generator.seed(0);

    Layer layer =
        generator.get_layer("spotlights highlight", osbtk::sdk::OsbLayer::Foreground);

    // ## Highlight sections

    const std::vector<std::pair<double, double>> sections = {
        {233613.0, 236795.0}, {237249.0, 240431.0}, {240886.0, 244067.0},
        {244522.0, 247931.0}, {248158.0, 251340.0}, {251795.0, 254976.0},
        {255431.0, 258613.0}, {259067.0, 262476.0},
    };

    for (const auto& [start_time, end_time] : sections) {
        Sprite sprite = layer.create_sprite("sb/spotlight.png", OsbOrigin::Centre);
        sprite.command(CommandRequestKind::Scale, start_time, 3.0);
        sprite.command(CommandRequestKind::Fade, start_time, start_time + 200.0, 0.0, 0.9);
        sprite.command(CommandRequestKind::Fade, end_time, end_time + 200.0, 0.9, 0.0);
        sprite.command(CommandRequestKind::Color, start_time, Color4::Black);

        std::map<double, Vector2> positions;

        const auto position_at = [](const BeatmapHit& hit, double time, const Vector2& offset) {
            const Vector2 position = OsuPlayfield::hit_object_position_at(hit.model, time);
            return Vector2{position.x + offset.x, position.y + offset.y};
        };

        for (const BeatmapHit& hit : hit_objects) {
            if (start_time != 0.0 || end_time != 0.0) {
                if (hit.start_time < start_time - 5.0 || end_time - 5.0 <= hit.start_time) {
                    continue;
                }
            }

            const Vector2 offset = hit.stack_offset;

            if (hit.kind == "Slider") {
                const double timestep = generator.beat_duration_at(hit.start_time) / 16.0;
                double time = hit.start_time;

                for (;;) {
                    const bool complete = hit.end_time - (time + timestep) < 5.0;

                    positions[time] = position_at(
                        hit, complete ? hit.end_time : time + timestep, offset);

                    if (complete) break;
                    time += timestep;
                }
            } else {
                positions[hit.start_time] = position_at(hit, hit.start_time, offset);
            }
        }

        for (auto it = positions.begin(); it != positions.end(); ++it) {
            const auto next = std::next(it);
            if (next == positions.end()) break;

            sprite.command(CommandRequestKind::Move, it->first, next->first, it->second,
                           next->second);
        }
    }
}

}  // namespace examples::angelic
