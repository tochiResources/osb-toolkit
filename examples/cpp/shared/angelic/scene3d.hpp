#pragma once
// 3D scene effects (abstract feathers, particle field and credits lyrics),
// authored as osbTK world/scene inputs and baked through the SDK helper.
#include "beatmap.hpp"

#include <cmath>
#include <optional>
#include <stdexcept>
#include <string>
#include <utility>
#include <vector>

namespace examples::angelic {

using osbtk::osb_client::BakeOptions;
using osbtk::osb_client::Camera3dModel;
using osbtk::osb_client::Keyframe1;
using osbtk::osb_client::Keyframe2;
using osbtk::osb_client::Keyframe3;
using osbtk::osb_client::Keyframe4;
using osbtk::osb_client::Node3dModel;
using osbtk::sdk::LegacyAxis;

inline std::vector<Keyframe3> to_keyframes3(const std::vector<VecKey>& keys) {
    std::vector<Keyframe3> result;
    result.reserve(keys.size());
    for (const auto& key : keys) result.push_back(Keyframe3{key.time, key.value});
    return result;
}

inline std::vector<Keyframe2> to_keyframes2(const std::vector<VecKey>& keys) {
    std::vector<Keyframe2> result;
    result.reserve(keys.size());
    for (const auto& key : keys) result.push_back(Keyframe2{key.time, key.value});
    return result;
}

inline std::vector<Keyframe4> to_keyframes4(const std::vector<VecKey>& keys) {
    std::vector<Keyframe4> result;
    result.reserve(keys.size());
    for (const auto& key : keys) result.push_back(Keyframe4{key.time, key.value});
    return result;
}

inline std::vector<Keyframe1> to_keyframes1(const std::vector<ScalarKey>& keys) {
    std::vector<Keyframe1> result;
    result.reserve(keys.size());
    for (const auto& key : keys) result.push_back(Keyframe1{key.time, key.value});
    return result;
}

inline std::vector<Keyframe3> to_keyframes3(const std::vector<ScalarKey>& keys) {
    std::vector<Keyframe3> result;
    result.reserve(keys.size());
    for (const auto& key : keys) result.push_back(Keyframe3{key.time, {key.value}});
    return result;
}

class SpriteNodeBuilder {
public:
    SpriteNodeBuilder(std::string path, OsbLayer layer) {
        node_.sprite = std::move(path);
        node_.origin = 4;
        node_.layer = layer;
        node_.additive = false;
        node_.rotation_mode = LegacyAxis::UnitX;
        node_.use_distance_fade = true;
    }

    SpriteNodeBuilder& additive(bool value) {
        node_.additive = value;
        return *this;
    }
    SpriteNodeBuilder& rotation_mode(LegacyAxis value) {
        node_.rotation_mode = value;
        return *this;
    }
    SpriteNodeBuilder& origin(int value) {
        node_.origin = value;
        return *this;
    }
    SpriteNodeBuilder& position(const Channel3& channel) {
        node_.position = to_keyframes3(position_keys(channel));
        return *this;
    }
    SpriteNodeBuilder& sprite_scale(const Channel<std::vector<double>>& channel) {
        node_.sprite_scale = to_keyframes2(vector2_keys(channel));
        return *this;
    }
    SpriteNodeBuilder& sprite_rotation(const Channel<double>& channel) {
        node_.sprite_rotation = to_keyframes1(scalar_keys(channel));
        return *this;
    }
    SpriteNodeBuilder& color(const Channel<std::vector<double>>& channel) {
        node_.color = to_keyframes4(color_keys(channel));
        return *this;
    }
    SpriteNodeBuilder& opacity(const Channel<double>& channel) {
        node_.opacity = to_keyframes1(scalar_keys(channel));
        return *this;
    }

    Node3dModel build() { return std::move(node_); }

private:
    Node3dModel node_;
};

inline Node3dModel make_group_node(std::vector<Node3dModel> children,
                                   std::vector<Keyframe3> position,
                                   std::vector<Keyframe3> rotation,
                                   std::optional<std::vector<Keyframe1>> opacity = std::nullopt) {
    Node3dModel group;
    group.kind = "group";
    group.layer = OsbLayer::Background;
    group.children_inherit_layer = true;
    if (opacity) group.opacity = std::move(*opacity);
    group.position = std::move(position);
    group.rotation = std::move(rotation);
    group.children = std::move(children);
    return group;
}

inline BakeOptions scene_options(double start_time, double end_time, double time_step,
                                 double tolerance2d, double tolerance1d) {
    BakeOptions options;
    options.start_time = start_time;
    options.end_time = end_time;
    options.time_step = time_step;
    options.adaptive_sampling = false;
    options.tolerance2d = tolerance2d;
    options.tolerance1d = tolerance1d;
    options.decimals = 4;
    options.multithreaded = true;
    options.depth_sort = false;
    return options;
}

inline std::string camera_world(const std::vector<Node3dModel>& nodes, const BakeOptions& options,
                                const Camera3dModel& camera) {
    return "{\"nodes\":" + osbtk::osb_client::json(nodes) + ",\"camera\":" +
           osbtk::osb_client::json(camera) + ",\"options\":" + osbtk::osb_client::json(options) +
           "}";
}

inline Json bake_world(const osbtk::Library& library, const std::string& world_json) {
    osbtk::sdk::Client sdk(library);
    return sdk.helpers().bake_world(world_json);
}

inline Json parse_json_text(const std::string& text) {
    return osbtk::sdk::detail::parse_json(text);
}

inline Json combine_storyboards(const std::vector<Json>& parts) {
    const std::vector<std::string> order = {"Background", "Fail", "Pass", "Foreground", "Overlay"};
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
            if (const Json* layer_sprites = layer.find("sprites");
                layer_sprites != nullptr && layer_sprites->is_array()) {
                sprites[index].insert(sprites[index].end(), layer_sprites->array().begin(),
                                      layer_sprites->array().end());
            }
            if (const Json* layer_samples = layer.find("samples");
                layer_samples != nullptr && layer_samples->is_array()) {
                samples[index].insert(samples[index].end(), layer_samples->array().begin(),
                                      layer_samples->array().end());
            }
        }
    }
    std::string out = "{\"layers\":[";
    for (std::size_t index = 0; index < order.size(); ++index) {
        if (index > 0) out += ',';
        out += "{\"identifier\":" + osbtk::sdk::detail::quote(order[index]) +
               ",\"index\":" + std::to_string(index) +
               ",\"osbLayer\":" + osbtk::sdk::detail::quote(order[index]) +
               ",\"reverseDepth\":false,\"samples\":[";
        for (std::size_t i = 0; i < samples[index].size(); ++i) {
            if (i > 0) out += ',';
            out += examples::json_text(samples[index][i]);
        }
        out += "],\"sprites\":[";
        for (std::size_t i = 0; i < sprites[index].size(); ++i) {
            if (i > 0) out += ',';
            out += examples::json_text(sprites[index][i]);
        }
        out += "]}";
    }
    out += "]}";
    return parse_json_text(out);
}

inline void set_rotation(Channel<std::vector<double>>& channel, double time,
                         double command_duration, double pitch, double yaw, double roll) {
    // The source effect's pitch/yaw/roll order maps to [roll, yaw, pitch] in the
    // scene node's [x, y, z] Euler channels.
    set_helper_vector(channel, time, command_duration, {roll, yaw, pitch});
}

/// Authors the 3D abstract feather tunnel.
inline Json author_abstract3d(Generator& generator, const osbtk::Library& library) {
    seed_rng(1);
    Layer background_layer = get_layer(generator, "abstract feathers", OsbLayer::Background);
    Sprite bg = create_sprite(background_layer, "sb/pixel.png", OsbOrigin::Centre, 320.0, 240.0);
    scale_vec(bg, 59067.0, Vector2{WIDTH, HEIGHT});
    color(bg, 59067.0, COLOR.beige);
    fade(bg, 117249.0, 117249.0 + 1500.0, 1.0, 0.0);
    Sprite depth_overlay =
        create_sprite(background_layer, "sb/highlight.png", OsbOrigin::Centre, 320.0, 240.0);
    scale(depth_overlay, 59067.0, 0.6);
    color(depth_overlay, 59067.0, COLOR.white);
    fade(depth_overlay, 59067.0, 59067.0 + 1500.0, 0.0, 1.0);
    fade(depth_overlay, 117249.0, 117249.0 + 50.0, 1.0, 0.0);

    const double start_time = 59067.0;
    const double end_time = 117249.0;
    const double fade_time = 100.0;
    const int base_length = 50;
    const int depth = 5000;
    const int feathers_count = 30;
    const double duration = end_time - start_time;
    Channel3 parent_position = channel3();
    Channel<std::vector<double>> parent_rotation(std::vector<double>{0.0, 0.0, 0.0});
    parent_position.z.add(start_time, -static_cast<double>(depth));
    parent_position.z.add(end_time, static_cast<double>(depth));
    set_rotation(parent_rotation, start_time, 0.0, 0.0, deg(-5.0), deg(-5.0));
    set_rotation(parent_rotation, end_time, 0.0, 0.0, deg(5.0), deg(5.0));
    set_rotation(parent_rotation, 73613.0, 150.0, 0.0, deg(5.0), deg(10.0));
    set_rotation(parent_rotation, 88158.0, std::trunc(BEAT * 16.0), 0.0, 0.0, deg(10.0));
    set_rotation(parent_rotation, 103158.0, 150.0, 0.0, deg(5.0), 0.0);
    set_helper_scalar(parent_position.z, 103158.0, 150.0, -1000.0);
    set_rotation(parent_rotation, 117022.0, 0.0, 0.0, 0.0, 0.0);
    parent_position.z.add(117022.0, -1000.0);

    std::vector<Node3dModel> children;
    for (int object = 0; object < 30; ++object) {
        const int delay = ri(0, static_cast<int>(std::floor(duration / 2.0)));
        const int rand1_x = ri(-100, 0);
        const int rand1_y = ri(-200, 200);
        const int rand2_x = ri(0, 200);
        const int rand2_y = ri(-200, 200);
        const int rand3_x = ri(-200, -100);
        const int rand3_y = ri(-200, 200);
        (void)ri(1, 3);
        const int length = ri(base_length - 200, base_length + 200);
        const int start_x = ri(-300, 300);
        const int start_y = ri(-300, 300);
        const int start_position_z = ri(-depth, depth);
        const int final_feather_count =
            feathers_count + ri(-(feathers_count / 2), feathers_count / 2);
        for (int index = 0; index < final_feather_count; ++index) {
            const int feather_index = ri(2, 4);
            const std::string path =
                "sb/feather/feather" + std::to_string(feather_index) + ".png";
            const double s_time = delay + start_time + fade_time * index;
            const int color_num = ri(0, 2);
            Channel3 position = channel3();
            Channel<std::vector<double>> scale(std::vector<double>{0.6, 0.6});
            Channel<std::vector<double>> color(std::vector<double>{1.0, 1.0, 1.0, 1.0});
            Channel<double> opacity(0.0);
            Channel<double> rotation(0.0);
            color.add(0.0, rgba(color_num > 0 ? COLOR.feather1 : COLOR.black));
            opacity.add(s_time, 0.0);
            opacity.add(s_time + fade_time, 1.0);
            position.z.add(s_time, static_cast<double>(start_position_z) + index * length);
            const double delta = static_cast<double>(index) / (feathers_count - 1);
            const double x_value =
                start_x +
                (delta < 0.5 ? lerp(rand1_x, rand2_x, delta * 2.0)
                             : lerp(rand2_x, rand3_x, delta * 2.0 - 1.0));
            const double y_value =
                start_y +
                (delta < 0.5 ? lerp(rand1_y, rand2_y, delta * 2.0)
                             : lerp(rand2_y, rand3_y, delta * 2.0 - 1.0));
            position.x.add(s_time, x_value);
            position.y.add(s_time, y_value);
            rotation.add(start_time, static_cast<double>(ri(-1, 1)));
            rotation.add(end_time, static_cast<double>(ri(-1, 1)));
            const double start_scale =
                index % 2 == 0 ? -rndf(0.05, 0.5) : rndf(0.05, 0.5);
            scale.add(start_time, {start_scale, start_scale});
            const double end_scale =
                index % 2 == 0 ? -rndf(0.05, 0.5) : rndf(0.05, 0.5);
            scale.add(end_time, {end_scale, end_scale});
            const double helper_scale_x = rndf(0.5, 2.0);
            const double helper_scale_y = rndf(0.5, 2.0);
            set_helper_vector(scale, 73158.0, 0.0, {helper_scale_x, helper_scale_y},
                              50.0 + 20.0 * index, false);
            set_helper_vector(color, 73158.0, 0.0,
                              {COLOR.royalBlue.r, COLOR.royalBlue.g, COLOR.royalBlue.b, 1.0},
                              50.0 + 20.0 * index, false);
            if (index >= ri(0, final_feather_count)) {
                for (double time = start_time; time < end_time; time += INT_BEAT) {
                    if (time >= 88158.0) continue;
                    if (time >= 73045.0 && time < 73499.0) continue;
                    const auto last = scale.value_at(time - 10.0);
                    set_helper_vector(scale, time, 0.0, {last[0] + 0.03, last[1] + 0.03},
                                      std::trunc(BEAT / 8.0), false);
                }
            }
            children.push_back(SpriteNodeBuilder(path, OsbLayer::Background)
                                   .position(position)
                                   .sprite_scale(scale)
                                   .sprite_rotation(rotation)
                                   .color(color)
                                   .opacity(opacity)
                                   .build());
        }
    }
    const Node3dModel group =
        make_group_node(std::move(children), to_keyframes3(position_keys(parent_position)),
                        to_keyframes3(entries_keys(parent_rotation)));
    Camera3dModel camera;
    camera.position = std::vector<Keyframe3>{
        {start_time, {0.0, 0.0, 4000.0}},
        {end_time, {0.0, 0.0, 4000.0}},
    };
    camera.near_clip = std::vector<Keyframe1>{{start_time, 1000.0}};
    camera.near_fade = std::vector<Keyframe1>{{start_time, 3000.0}};
    camera.far_fade = std::vector<Keyframe1>{{start_time, 700000.0}};
    camera.far_clip = std::vector<Keyframe1>{{start_time, 800000.0}};
    camera.resolution = std::vector<double>{1366.0, 768.0};
    return bake_world(library,
                      camera_world({group}, scene_options(start_time, end_time, 500.0, 5.0, 0.001),
                                   camera));
}

/// Authors the 3D particle field and the floating credits lyrics.
inline std::vector<Json> author_particles3d(Generator& generator,
                                            const osbtk::Library& library) {
    seed_rng(5);
    const int start_time = 117249;
    const int end_time = 204522;
    const int depth = 50000;
    const int count = 700;
    Layer layer = get_layer(generator, "particles 3d", OsbLayer::Background);
    Sprite bg = create_sprite(layer, "sb/pixel.png", OsbOrigin::Centre, 320.0, 240.0);
    scale_vec(bg, start_time, Vector2{WIDTH, HEIGHT});
    color(bg, start_time, COLOR.black);
    fade(bg, start_time, start_time + 150.0, 0.0, 1.0);
    fade(bg, start_time + 150.0, end_time, 1.0, 1.0);
    Sprite overlay = create_sprite(layer, "sb/highlight.png", OsbOrigin::Centre, 320.0, 240.0);
    scale(overlay, start_time, 1.2);
    color(overlay, start_time, Color{0.06653965, 0.07356328, 0.07689026, 1.0});
    fade(overlay, start_time, start_time + 1500.0, 0.0, 0.6);
    fade(overlay, end_time, end_time + 500.0, 0.6, 0.0);

    Channel<double> parent_z(0.0);
    Channel<double> parent_y(0.0);
    Channel<std::vector<double>> parent_rotation(std::vector<double>{0.0, 0.0, 0.0});
    parent_z.add(start_time, -static_cast<double>(depth));
    parent_z.add(start_time + 10000.0, -static_cast<double>(depth) + 50000.0);
    parent_z.add(146340.0 - 500.0, -static_cast<double>(depth) + 50000.0);
    parent_z.add(146340.0, -static_cast<double>(depth) + 10000.0);
    parent_z.add(175431.0, -static_cast<double>(depth) + 20000.0);
    parent_z.add(175431.0 + (179067.0 - 175431.0), -static_cast<double>(depth) * 2.0);
    parent_z.add(end_time, static_cast<double>(depth) * 10.0);
    parent_y.add(start_time, 500.0);
    parent_y.add(end_time, -500.0);
    parent_rotation.add(start_time, {0.0, 0.0, deg(70.0)});
    parent_rotation.add(202704.0, {0.0, 0.0, 0.0});
    parent_rotation.add(end_time, {0.0, 0.0, deg(-170.0)});
    std::vector<Node3dModel> particle_children;
    std::vector<Node3dModel> lyric_children;

    const auto particles = [&](int start, int initial_depth_min, int initial_depth_max,
                               int particles_fade_in, int particle_count) {
        for (int index = 0; index < particle_count; ++index) {
            const double scale_value = rnd(0.1, 0.6);
            Channel<std::vector<double>> scale(std::vector<double>{scale_value, scale_value});
            scale.add(189976.0, {scale_value, scale_value});
            const int end_factor = ri(2, 5);
            scale.add(end_time,
                      {scale_value * end_factor, scale_value * end_factor});
            Channel<double> opacity(0.0);
            opacity.add(start, 0.0);
            const int fade_delay = ri(static_cast<int>(std::floor(particles_fade_in / 2.0)),
                                      particles_fade_in * 4);
            const double fade_opacity = rnd(0.7, 1.0);
            opacity.add(start + particles_fade_in + fade_delay, fade_opacity);
            Channel3 position = channel3();
            const int x_value = ri(-3000, 3000);
            const int y_value = ri(-3000, 3000);
            const int z_value = ri(initial_depth_min, initial_depth_max);
            position.x.add(start, static_cast<double>(x_value));
            position.y.add(start, static_cast<double>(y_value));
            position.z.add(start, static_cast<double>(z_value));
            particle_children.push_back(SpriteNodeBuilder("sb/p2.png", OsbLayer::Background)
                                            .additive(true)
                                            .rotation_mode(LegacyAxis::Fixed)
                                            .position(position)
                                            .sprite_scale(scale)
                                            .opacity(opacity)
                                            .build());
        }
    };
    particles(start_time, -depth, depth, 1000, count);
    particles(174976, depth, depth * 2, 200, count);
    particles(175431, -(depth * 2), depth, 2000, count / 2);
    particles(184522, -(depth * 3), -(depth * 2), 2000, count / 2);
    particles(189976, -(depth * 4), -(depth * 3), 2000, count / 2);
    particles(186340, -(depth * 5), -(depth * 4), 2000, count / 2);
    particles(188158, -(depth * 6), -(depth * 5), 1000, count / 3);
    particles(189976, -(depth * 7), -(depth * 6), 500, count / 3);
    particles(191795, -(depth * 8), -(depth * 7), 200, count / 4);
    particles(193613, -(depth * 9), -(depth * 8), 100, count / 4);
    particles(195431, -(depth * 10), -(depth * 9), 50, count / 4);

    // Lyrics
    const int section_start = 117249;
    const int section_end = 204522;
    const int lyrics_beat = INT_BEAT;
    const auto metrics = glyph_metrics();
    struct Sentence {
        std::string text;
        Vector2 position;
    };
    const std::vector<Sentence> sentences = {
        {"beatmap : lince cosmico", {0.0, 0.0}},
        {"storyboard : tochiii", {0.0, 100.0}},
        {"hitsounds : ttmnzk", {0.0, 200.0}},
    };
    for (const Sentence& sentence : sentences) {
        Channel<double> controller_opacity(0.0);
        controller_opacity.add(section_start, 0.0);
        controller_opacity.add(section_start + 100.0, 1.0);
        controller_opacity.add(section_end - 100.0, 1.0);
        controller_opacity.add(section_end, 0.0);
        Channel3 controller_position = channel3();
        controller_position.x.add(section_start, -550.0);
        controller_position.y.add(section_start, -250.0);
        controller_position.z.add(section_start, -1000.0);
        const double font_scale = 0.5;
        const double letter_spacing = 4.0 * font_scale;
        double line_width = 0.0;
        for (const char letter : sentence.text) {
            const auto metric = metrics.find(letter);
            if (metric == metrics.end()) continue;
            line_width += metric->second.advance * font_scale + letter_spacing;
        }
        double letter_x = sentence.position.x - line_width * 0.5;
        std::vector<Node3dModel> glyphs;
        int letter_index = 0;
        const int colon_index =
            static_cast<int>(sentence.text.find(':')) - 1;
        for (const char letter : sentence.text) {
            const auto found = metrics.find(letter);
            if (found == metrics.end()) {
                letter_x += 20.0 * font_scale + letter_spacing;
                continue;
            }
            const GlyphMetric& metric = found->second;
            const double initial_x = letter_x - (metric.advance * font_scale) / 2.0;
            const double initial_y = sentence.position.y + metric.offset_y * font_scale -
                                     87.0 * font_scale * 0.5;
            Channel3 position = channel3();
            Channel<std::vector<double>> scale(std::vector<double>{0.5, 0.5});
            Channel<double> rotation(0.0);
            Channel<double> opacity(0.0);
            Channel<std::vector<double>> color(std::vector<double>{1.0, 1.0, 1.0, 1.0});
            position.x.add(section_start + 60.0, initial_x);
            position.y.add(section_start + 60.0, initial_y);
            scale.add(section_start + 60.0, {font_scale, font_scale});
            opacity.add(section_start + 60.0 - 100.0, 0.0);
            opacity.add(section_start + 100.0 + 200.0 + 60.0, 1.0);
            color.add(section_start, rgba(letter_index > colon_index ? COLOR.lyricsMin
                                                                     : COLOR.lyricsMax));
            position.x.add(131795.0, initial_x);
            const double offset_x = ri(-500, 500);
            position.x.add(160886.0, initial_x + offset_x);
            position.y.add(131795.0, initial_y);
            const double offset_y = ri(-500, 1000);
            position.y.add(160886.0, initial_y + offset_y);
            position.z.add(section_start, -1000.0);
            position.z.add(131795.0, 0.0);
            const double z_value = ri(30000, 45000);
            position.z.add(160886.0, z_value);
            const double z_held = position.z.value_at(160886.0);
            position.z.add(160886.0 + 1000.0, z_held);
            rotation.add(131795.0, 0.0);
            const double rotation_value = ri(-720, 720);
            rotation.add(160886.0, rotation_value);
            const double pulse_delay = 13.0;
            const double pulse_duration = 130.0;
            const std::vector<double> pulse_scale{font_scale * 10.0, font_scale * 10.0};
            const auto pulse = [&](double time) {
                set_helper_vector(scale, time, 0.0, pulse_scale, pulse_duration, false);
                set_helper_vector(color, time, 0.0, {1.0, 1.0, 1.0, 1.0}, pulse_duration, false);
            };
            for (const double base : {160886.0, 162022.0, 162476.0, 162704.0, 164522.0,
                                      166340.0, 167476.0}) {
                pulse(base + pulse_delay);
            }
            for (double time = 168158.0; time < 174295.0; time += lyrics_beat) {
                pulse(time + pulse_delay);
            }
            glyphs.push_back(SpriteNodeBuilder(metric.path, OsbLayer::Background)
                                 .additive(true)
                                 .origin(4)
                                 .position(position)
                                 .sprite_scale(scale)
                                 .sprite_rotation(rotation)
                                 .color(color)
                                 .opacity(opacity)
                                 .build());
            ++letter_index;
            letter_x += metric.advance * font_scale + letter_spacing;
        }
        lyric_children.push_back(make_group_node(
            std::move(glyphs), to_keyframes3(position_keys(controller_position)),
            to_keyframes3(std::vector<VecKey>{{static_cast<double>(section_start),
                                               {0.0, 0.0, deg(-65.0)}}}),
            to_keyframes1(scalar_keys(controller_opacity))));
    }

    Channel3 parent_position_channel = channel3();
    parent_position_channel.y = parent_y;
    parent_position_channel.z = parent_z;
    const std::vector<Keyframe3> parent_position_keys =
        to_keyframes3(position_keys(parent_position_channel));
    const std::vector<Keyframe3> parent_rotation_keys =
        to_keyframes3(entries_keys(parent_rotation));
    Camera3dModel camera;
    camera.position = std::vector<Keyframe3>{
        {static_cast<double>(start_time), {0.0, 0.0, 4000.0}},
        {static_cast<double>(end_time), {0.0, 0.0, 4000.0}},
    };
    camera.near_clip = std::vector<Keyframe1>{{static_cast<double>(start_time), 500.0}};
    camera.near_fade = std::vector<Keyframe1>{{static_cast<double>(start_time), 1000.0}};
    camera.far_fade = std::vector<Keyframe1>{{static_cast<double>(start_time), 249500.0}};
    camera.far_clip = std::vector<Keyframe1>{{static_cast<double>(start_time), 250000.0}};
    camera.resolution = std::vector<double>{1366.0, 768.0};
    const Node3dModel particle_group =
        make_group_node(std::move(particle_children), parent_position_keys, parent_rotation_keys);
    const Json particle_storyboard = bake_world(
        library,
        camera_world({particle_group},
                     scene_options(start_time, end_time, 2000.0, 5.0, 0.001), camera));
    const Node3dModel lyric_group =
        make_group_node(std::move(lyric_children), parent_position_keys, parent_rotation_keys);
    const Json lyric_storyboard = bake_world(
        library,
        camera_world({lyric_group},
                     scene_options(start_time, end_time, 500.0, 0.5, 0.001), camera));
    return {particle_storyboard, lyric_storyboard};
}

}  // namespace examples::angelic
