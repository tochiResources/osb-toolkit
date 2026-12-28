#pragma once
// 3D abstract feather tunnel for the Angelic Layer pipeline.
//
// Recreates Storybrew's Abstract3D effect: a rotating depth-sorted tunnel of
// feather sprites whose scales and colors pulse on the beat. The 2D backdrop is
// authored on the generator; the 3D scene is baked through the shared world
// with a 3D camera.
#include <algorithm>
#include <cmath>
#include <string>
#include <vector>

#include "../../helpers.hpp"
#include "beatmap.hpp"

namespace examples::angelic {
using osbtk::osb_client::BakeOptions;
using osbtk::osb_client::Camera3dModel;
using osbtk::osb_client::Generator;
using osbtk::osb_client::Keyframe1;
using osbtk::osb_client::Keyframe3;
using osbtk::osb_client::Keyframe4;
using osbtk::osb_client::Layer;
using osbtk::osb_client::Math;
using osbtk::osb_client::Node3dModel;
using osbtk::osb_client::SceneCameraValue;
using osbtk::osb_client::Sprite;
using osbtk::osb_client::World;
using osbtk::osb_client::Scene;
using osbtk::osb_client::Scene3dModel;
using osbtk::osb_client::WorldAddCameraOptions;
using osbtk::osb_client::WorldAddSceneOptions;
using osbtk::osb_client::WorldGenerateOptions;
using osbtk::sdk::Color4;
using osbtk::sdk::CommandRequestKind;
using osbtk::sdk::LegacyAxis;
using osbtk::sdk::OsbLayer;
using osbtk::sdk::OsbOrigin;
using osbtk::sdk::Vector2;
using osbtk::sdk::Vector3;

/// Authors the 3D abstract feather tunnel and bakes it to a storyboard.
inline osbtk::sdk::Json addAbstract3D(Generator& generator, World& world) {
    // ## Backdrop

    generator.seed(1);
    Layer background_layer =
generator.get_layer("abstract feathers", OsbLayer::Background);
    Sprite bg = background_layer.create_sprite("sb/pixel.png", OsbOrigin::Centre);
    bg.command(CommandRequestKind::Move, 59067.0, Vector2{320.0, 240.0});

    bg.command(CommandRequestKind::ScaleVec, 59067.0,
       Vector2{osbtk::osb_client::StoryboardField::WidthWidescreen,
               osbtk::osb_client::StoryboardField::Height});

    bg.command(CommandRequestKind::Color, 59067.0, BEIGE);
    bg.command(CommandRequestKind::Fade, 117249.0, 117249.0 + 1500.0, 1.0, 0.0);
    Sprite depth_overlay =
background_layer.create_sprite("sb/highlight.png", OsbOrigin::Centre);
    depth_overlay.command(CommandRequestKind::Move, 59067.0, Vector2{320.0, 240.0});
    depth_overlay.command(CommandRequestKind::Scale, 59067.0, 0.6);
    depth_overlay.command(CommandRequestKind::Color, 59067.0, WHITE);
    depth_overlay.command(CommandRequestKind::Fade, 59067.0, 59067.0 + 1500.0, 0.0, 1.0);
    depth_overlay.command(CommandRequestKind::Fade, 117249.0, 117249.0 + 50.0, 1.0, 0.0);

    generator.seed(1);

    // ## World transforms

    const double beat_duration = generator.beat_duration_at(59067.0);
    const double int_beat = std::trunc(beat_duration);
    const double start_time = 59067.0;
    const double end_time = 117249.0;
    const double fade_time = 100.0;
    const int base_length = 50;
    const int depth = 5000;
    const int feathers_count = 30;
    const double duration = end_time - start_time;

    Node3dModel parent;
    parent.kind = "group";
    parent.layer = OsbLayer::Background;
    parent.name = "parent";

    const double parent_z_at_pulse = Math::lerp(
        -static_cast<double>(depth), static_cast<double>(depth),
        (103158.0 - start_time) / duration);

    parent.position = std::vector<Keyframe3>{
        {start_time, {0.0, 0.0, -static_cast<double>(depth)}},
        {end_time, {0.0, 0.0, static_cast<double>(depth)}},
        {103158.0, {0.0, 0.0, parent_z_at_pulse}},
        {103316.0, {0.0, 0.0, -1000.0}},
        {117022.0, {0.0, 0.0, -1000.0}},
    };

    const std::vector<Keyframe3> parent_rotation = {
        {start_time,
         {Math::radians(-5.0), Math::radians(-5.0), 0.0}},

        {73613.0, {Math::radians(-5.0), Math::radians(-5.0), 0.0}},
        {73771.0, {Math::radians(10.0), Math::radians(5.0), 0.0}},
        {88158.0, {Math::radians(10.0), 0.0, 0.0}},
        {95438.0, {Math::radians(10.0), 0.0, 0.0}},
        {103158.0, {0.0, Math::radians(5.0), 0.0}},
        {103316.0, {0.0, Math::radians(5.0), 0.0}},
        {117022.0, {0.0, 0.0, 0.0}},
        {117040.0, {0.0, 0.0, 0.0}},
        {end_time, {Math::radians(-5.0), Math::radians(-5.0), 0.0}},
        {end_time + 18.0, {Math::radians(5.0), Math::radians(5.0), 0.0}},
    };

    parent.rotation_x = std::vector<Keyframe1>{};
    parent.rotation_y = std::vector<Keyframe1>{};
    parent.rotation_z = std::vector<Keyframe1>{};

    for (const Keyframe3& key : parent_rotation) {
        parent.rotation_x->push_back({key.time, key.value[0]});
        parent.rotation_y->push_back({key.time, key.value[1]});
        parent.rotation_z->push_back({key.time, key.value[2]});
    }

    // ## Feather tunnel objects

    const auto fround = [](double value) {
        return static_cast<double>(static_cast<float>(value));
    };

    std::vector<Node3dModel> children;

    for (int object = 0; object < 30; ++object) {
        const int delay = static_cast<int>(
            generator.random_int(0, static_cast<int>(std::floor(duration / 2.0)))
                .at("value")
                .number());

        const int rand1_x = static_cast<int>(
            generator.random_int(-100, 0).at("value").number());

        const int rand1_y = static_cast<int>(
            generator.random_int(-200, 200).at("value").number());

        const int rand2_x = static_cast<int>(
            generator.random_int(0, 200).at("value").number());

        const int rand2_y = static_cast<int>(
            generator.random_int(-200, 200).at("value").number());

        const int rand3_x = static_cast<int>(
            generator.random_int(-200, -100).at("value").number());

        const int rand3_y = static_cast<int>(
            generator.random_int(-200, 200).at("value").number());

        (void)generator.random_int(1, 3);

        const int length = static_cast<int>(
            generator.random_int(base_length - 200, base_length + 200)
                .at("value")
                .number());

        const int start_x = static_cast<int>(
            generator.random_int(-300, 300).at("value").number());

        const int start_y = static_cast<int>(
            generator.random_int(-300, 300).at("value").number());

        const int start_position_z = static_cast<int>(
            generator.random_int(-depth, depth).at("value").number());

        const int final_feather_count =
            feathers_count +
            static_cast<int>(generator
                                 .random_int(-(feathers_count / 2),
                                             feathers_count / 2)
                                 .at("value")
                                 .number());

        for (int index = 0; index < final_feather_count; ++index) {
            const int feather_index = static_cast<int>(
                generator.random_int(2, 4).at("value").number());

            const std::string path =
                "sb/feather/feather" + std::to_string(feather_index) + ".png";

            const double s_time = delay + start_time + fade_time * index;

            const int color_num = static_cast<int>(
                generator.random_int(0, 2).at("value").number());

            const Color4 feather_color = color_num > 0 ? FEATHER1 : BLACK;
            const double delta = static_cast<double>(index) / (feathers_count - 1);

            const double x_value =
                start_x +
                (delta < 0.5
                     ? Math::lerp(static_cast<double>(rand1_x),
                                  static_cast<double>(rand2_x), delta * 2.0)
                     : Math::lerp(static_cast<double>(rand2_x),
                                  static_cast<double>(rand3_x), delta * 2.0 - 1.0));

            const double y_value =
                start_y +
                (delta < 0.5
                     ? Math::lerp(static_cast<double>(rand1_y),
                                  static_cast<double>(rand2_y), delta * 2.0)
                     : Math::lerp(static_cast<double>(rand2_y),
                                  static_cast<double>(rand3_y), delta * 2.0 - 1.0));

            const double rotation_start = static_cast<double>(
                static_cast<int>(generator.random_int(-1, 1).at("value").number()));

            const double rotation_end = static_cast<double>(
                static_cast<int>(generator.random_int(-1, 1).at("value").number()));

            const double start_scale =
                index % 2 == 0 ? -fround(generator.random(0.05, 0.5))
                               : fround(generator.random(0.05, 0.5));

            const double end_scale =
                index % 2 == 0 ? -fround(generator.random(0.05, 0.5))
                               : fround(generator.random(0.05, 0.5));

            const double pulse_base =
                Math::lerp(start_scale, end_scale, (73158.0 - start_time) / duration);

            const double reset_duration = 50.0 + 20.0 * index;

            std::vector<Keyframe3> scale_keys = {
                {start_time, {start_scale, start_scale, 1.0}},
                {end_time, {end_scale, end_scale, 1.0}},
                {73158.0, {pulse_base, pulse_base, 1.0}},
                {73176.0,
                 {fround(generator.random(0.5, 2.0)),
                  fround(generator.random(0.5, 2.0)), 1.0}},

                {73176.0 + reset_duration, {pulse_base, pulse_base, 1.0}},
            };

            const std::vector<Keyframe4> color_keys = {
                {0.0,
                 {feather_color.r, feather_color.g, feather_color.b,
                  feather_color.a}},

                {73158.0,
                 {feather_color.r, feather_color.g, feather_color.b,
                  feather_color.a}},

                {73176.0, {0.2549, 0.4118, 0.8824, 1.0}},
                {73176.0 + reset_duration,
                 {feather_color.r, feather_color.g, feather_color.b,
                  feather_color.a}},
            };

            if (index >=
                static_cast<int>(generator.random_int(0, final_feather_count)
                                     .at("value")
                                     .number())) {
                const double pulse_reset = std::trunc(beat_duration / 8.0);

                for (double time = start_time; time < end_time; time += int_beat) {
                    if (time >= 88158.0) continue;
                    if (time >= 73045.0 && time < 73499.0) continue;

                    const double base =
                        Math::lerp(start_scale, end_scale,
                                   (time - start_time) / duration);

                    scale_keys.push_back({time, {base, base, 1.0}});

                    scale_keys.push_back(
                        {time + 18.0, {base + 0.03, base + 0.03, 1.0}});

                    scale_keys.push_back(
                        {time + 18.0 + pulse_reset, {base, base, 1.0}});
                }
            }

            std::stable_sort(scale_keys.begin(), scale_keys.end(),
                             [](const Keyframe3& a, const Keyframe3& b) {
                                 return a.time < b.time;
                             });

            Node3dModel child;
            child.kind = "sprite";
            child.sprite = path;
            child.origin = 4;
            child.layer = OsbLayer::Background;
            child.rotation_mode = LegacyAxis::UnitX;
            child.use_distance_fade = true;

            child.position = std::vector<Keyframe3>{
                {s_time, {x_value, y_value,
                          static_cast<double>(start_position_z) + index * length}}};

            child.opacity = std::vector<Keyframe1>{
                {s_time, 0.0},
                {s_time + fade_time, 1.0},
            };

            child.sprite_rotation = std::vector<Keyframe1>{
                {start_time, rotation_start},
                {end_time, rotation_end},
            };

            child.scale = std::move(scale_keys);
            child.color = color_keys;
            children.push_back(std::move(child));
        }
    }

    parent.children = std::move(children);

    Scene3dModel scene_model;
    scene_model.nodes = std::vector<Node3dModel>{parent};
    Scene scene;
    scene.scene3d = scene_model;
    WorldAddSceneOptions add_scene;
    add_scene.scene = scene;
    World scene_world = world.add_scene(add_scene);

    Camera3dModel camera_model;
    camera_model.name = "abstract feathers camera";

    camera_model.position = std::vector<Keyframe3>{
        {start_time, {0.0, 0.0, 4000.0}},
        {end_time, {0.0, 0.0, 4000.0}},
    };

    camera_model.near_clip = std::vector<Keyframe1>{{start_time, 1000.0}};
    camera_model.near_fade = std::vector<Keyframe1>{{start_time, 3000.0}};
    camera_model.far_fade = std::vector<Keyframe1>{{start_time, 700000.0}};
    camera_model.far_clip = std::vector<Keyframe1>{{start_time, 800000.0}};
    camera_model.resolution = std::vector<double>{1366.0, 768.0};
    SceneCameraValue camera_value;
    camera_value.camera3d = camera_model;
    WorldAddCameraOptions add_camera;
    add_camera.camera = camera_value;
    World with_camera = scene_world.add_camera(add_camera);

    BakeOptions bake;
    bake.start_time = start_time;
    bake.end_time = end_time;
    bake.time_step = 500.0;
    bake.adaptive_sampling = false;
    bake.tolerance2d = 5.0;
    bake.tolerance1d = 0.001;
    bake.decimals = 4;
    bake.multithreaded = true;
    bake.depth_sort = false;
    WorldGenerateOptions generate;
    generate.options = bake;
    return with_camera.generate(generate);
}

}  // namespace examples::angelic
