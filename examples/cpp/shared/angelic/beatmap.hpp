#pragma once
// Synthetic beatmap, lyric glyph metrics and particle presets for the pipeline.
#include "core.hpp"

#include <algorithm>
#include <iomanip>
#include <map>
#include <sstream>
#include <string>
#include <utility>
#include <vector>

namespace examples::angelic {

struct FollowWindow {
    int start = 0;
    int end = 0;
};

inline const std::vector<FollowWindow>& follow_windows() {
    static const std::vector<FollowWindow> windows = {
        {75431, 77022},   {79976, 80772},   {82704, 84181},   {86795, 88045},
        {91795, 92590},   {92704, 93499},   {93613, 94408},   {94522, 95317},
        {95431, 96795},   {106340, 107135}, {107249, 108044}, {108158, 108953},
        {109067, 109862}, {109976, 111340}, {262704, 284522}, {284522, 285885},
        {285885, 291795},
    };
    return windows;
}

inline const std::vector<int>& follow_counts() {
    static const std::vector<int> counts = {8,  4,  8,  6,  6, 5, 6, 4, 8,
                                             10, 5,  6,  5,  4, 138, 3, 18};
    return counts;
}

inline const std::vector<FollowWindow>& highlight_windows() {
    static const std::vector<FollowWindow> windows = {
        {233613, 236795}, {237249, 240431}, {240886, 244067}, {244522, 247931},
        {248158, 251340}, {251795, 254976}, {255431, 258613}, {259067, 262476},
    };
    return windows;
}

inline const std::vector<int>& highlight_iterations() {
    static const std::vector<int> iterations = {67, 67, 67, 67, 67, 67, 67, 65};
    return iterations;
}

inline long long js_round(double value) {
    return static_cast<long long>(std::floor(value + 0.5));
}

inline std::string format_fixed_6(double value) {
    std::ostringstream stream;
    stream.setf(std::ios::fixed);
    stream << std::setprecision(6) << value;
    return stream.str();
}

/// Builds the synthetic beatmap: one timing point plus the follow/highlight objects.
inline std::string synthetic_beatmap() {
    std::vector<std::string> lines = {
        "osu file format v14",
        "",
        "[General]",
        "AudioFilename: audio.ogg",
        "Mode: 0",
        "StackLeniency: 0.1",
        "",
        "[Metadata]",
        "Title:Angelic layer (Kurubukko Remix)",
        "Artist:SHIKI",
        "Creator:Lince Cosmico",
        "Version:Astral Voyager",
        "BeatmapSetID:2301567",
        "",
        "[Difficulty]",
        "CircleSize:4",
        "OverallDifficulty:8.4",
        "ApproachRate:9",
        "SliderMultiplier:1.6",
        "SliderTickRate:1",
        "",
        "[TimingPoints]",
        "482,454.545454545455,4,2,1,30,1,0",
        "",
        "[HitObjects]",
    };
    bool first = true;
    struct HitLine {
        double time = 0.0;
        std::string line;
    };
    std::vector<HitLine> hits;
    const auto add_hit = [&](double x, double y, double time, bool circle, double length) {
        const long long cx = js_round(x);
        const long long cy = js_round(y);
        if (circle) {
            hits.push_back(HitLine{
                time,
                std::to_string(cx) + "," + std::to_string(cy) + "," +
                    std::to_string(js_round(time)) + ",1,0,0:0:0:0:",
            });
            return;
        }
        const long long ex = js_round(x + length);
        hits.push_back(HitLine{
            time,
            std::to_string(cx) + "," + std::to_string(cy) + "," +
                std::to_string(js_round(time)) + ",2,0,L|" + std::to_string(ex) + ":" +
                std::to_string(cy) + ",1," + format_fixed_6(length) + ",0|0,2:0|0,0:0:0:",
        });
    };
    const auto& windows = follow_windows();
    const auto& counts = follow_counts();
    for (std::size_t window_index = 0; window_index < windows.size(); ++window_index) {
        const auto& [start, end] = windows[window_index];
        const int count = counts[window_index];
        const int span = end - start - 12;
        for (int index = 0; index < count; ++index) {
            const double time =
                start + 6 + (static_cast<double>(span) * index) / std::max(1, count);
            const double x = 80 + ((index * 37 + static_cast<int>(window_index) * 23) % 440);
            const double y = 80 + ((index * 29 + static_cast<int>(window_index) * 17) % 300);
            add_hit(x, y, time, first, 8.0);
            first = false;
        }
    }
    const auto& highlights = highlight_windows();
    const auto& iterations = highlight_iterations();
    for (std::size_t window_index = 0; window_index < highlights.size(); ++window_index) {
        const int start = highlights[window_index].start;
        const int iteration_count = iterations[window_index];
        const double timestep = BEAT / 16.0;
        const double duration = 5.0 + (iteration_count - 1) * timestep + timestep / 2.0;
        const double pixel_length = (duration * 1.6 * 100.0) / BEAT;
        add_hit(120 + static_cast<int>(window_index) * 20,
                140 + static_cast<int>(window_index) * 24, start + 100, false, pixel_length);
    }
    std::stable_sort(hits.begin(), hits.end(),
                     [](const HitLine& a, const HitLine& b) { return a.time < b.time; });
    for (const auto& hit : hits) lines.push_back(hit.line);
    std::string text;
    for (const auto& line : lines) {
        text += line;
        text += '\n';
    }
    return text;
}

struct GlyphMetric {
    std::string path;
    int advance = 0;
    int offset_y = 0;
};

inline std::map<char, GlyphMetric> glyph_metrics() {
    struct Entry {
        char character;
        int advance;
        int offset_y;
    };
    const std::vector<Entry> entries = {
        {'b', 45, 16}, {'e', 42, 33}, {'a', 39, 33}, {'t', 31, 20}, {'m', 55, 33},
        {'p', 45, 33}, {':', 15, 35}, {'l', 17, 16}, {'i', 13, 16}, {'n', 44, 33},
        {'c', 41, 33}, {'o', 44, 33}, {'s', 37, 33}, {'r', 29, 33}, {'y', 39, 20},
        {'d', 45, 16}, {'h', 44, 16}, {'u', 44, 33}, {'z', 37, 33}, {'k', 39, 16},
    };
    std::map<char, GlyphMetric> metrics;
    for (const auto& entry : entries) {
        std::ostringstream hex;
        hex << std::hex << std::setw(4) << std::setfill('0')
            << static_cast<unsigned int>(static_cast<unsigned char>(entry.character));
        metrics.emplace(entry.character,
                        GlyphMetric{"sb/lyrics/" + hex.str() + ".png", entry.advance,
                                    entry.offset_y});
    }
    return metrics;
}

struct ParticleOptions {
    std::string path;
    OsbOrigin origin = OsbOrigin::Centre;
    Vector2 scale{1.0, 1.0};
    double rotation = 0.0;
    Color color{1.0, 1.0, 1.0, 1.0};
    double color_variance = 0.0;
    bool additive = false;
    int particle_count = 0;
    int lifetime = 0;
    Vector2 spawn_origin{0.0, 0.0};
    double spawn_spread = 0.0;
    double angle = 0.0;
    double cutoff_at_y = 0.0;
    double angle_spread = 0.0;
    double speed = 0.0;
    OsbEasing easing = OsbEasing::None;
    std::string layer_name;
    OsbLayer osb_layer = OsbLayer::Background;
    bool varying_speed = false;
    bool feather = false;
};

inline const ParticleOptions FEATHER_A{
    "sb/feather/feather1.png",
    OsbOrigin::Centre,
    {0.05, 0.05},
    360.0,
    COLOR.featherA,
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
    OsbEasing::None,
    "feathers",
    OsbLayer::Foreground,
    true,
    true,
};

inline ParticleOptions feather_b() {
    ParticleOptions options = FEATHER_A;
    options.color = COLOR.featherB;
    options.color_variance = 0.6;
    options.angle = -160.0;
    return options;
}

inline const ParticleOptions SLOW_OPTIONS{
    "sb/p.png",
    OsbOrigin::Centre,
    {0.01, 0.01},
    0.0,
    COLOR.white,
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
    OsbEasing::None,
    "",
    OsbLayer::Background,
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
    options.osb_layer = OsbLayer::Background;
    return options;
}

inline ParticleOptions particle_top() {
    ParticleOptions options = particle_bottom();
    options.scale = {0.01, 0.01};
    options.particle_count = 100;
    options.layer_name = "particles top";
    options.osb_layer = OsbLayer::Overlay;
    return options;
}

struct Hit {
    double start_time = 0.0;
    double end_time = 0.0;
    double x = 0.0;
    double y = 0.0;
    Vector2 end_position{0.0, 0.0};
    Vector2 stack_offset{0.0, 0.0};
    std::string kind;
    Color color{1.0, 1.0, 1.0, 1.0};
};

inline std::vector<Hit> parse_hit_objects(const Json& result) {
    std::vector<Hit> hits;
    const Json* list = result.find("hitObjects");
    if (list == nullptr || !list->is_array()) return hits;
    for (const Json& object : list->array()) {
        Hit hit;
        hit.start_time = object.at("startTime").number();
        hit.end_time = object.find("endTime") != nullptr ? object.at("endTime").number()
                                                          : hit.start_time;
        hit.x = object.at("x").number();
        hit.y = object.at("y").number();
        if (const Json* end_position = object.find("endPosition");
            end_position != nullptr && end_position->is_object()) {
            hit.end_position = osbtk::sdk::parse_vec2(*end_position);
        } else {
            hit.end_position = Vector2{hit.x, hit.y};
        }
        if (const Json* stack_offset = object.find("stackOffset");
            stack_offset != nullptr && stack_offset->is_object()) {
            hit.stack_offset = osbtk::sdk::parse_vec2(*stack_offset);
        }
        if (const Json* kind = object.find("kind"); kind != nullptr && kind->is_string()) {
            hit.kind = kind->string();
        }
        if (const Json* color = object.find("color"); color != nullptr && color->is_object()) {
            hit.color = osbtk::sdk::parse_color(*color);
        }
        hits.push_back(std::move(hit));
    }
    return hits;
}

}  // namespace examples::angelic
