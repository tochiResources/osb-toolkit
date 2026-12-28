#pragma once
// 3D particle field for the Angelic Layer pipeline.
//
// Recreates Storybrew's 3D particle tunnel: additive particles moving through
// depth around a rotating parent group. The 2D backdrop is authored on the
// generator; the 3D scene is baked through the shared world with a 3D camera.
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

/// Authors the 3D particle field and bakes it to a storyboard.
inline osbtk::sdk::Json addParticles3D(Generator& generator, World& world) {
    // ## Backdrop

    generator.seed(5);
    const double start_time = 117249.0;
    const double end_time = 204522.0;
    const int depth = 50000;
    const int count = 700;
    Layer layer = generator.get_layer("particles 3d", OsbLayer::Background);
    Sprite bg = layer.create_sprite("sb/pixel.png", OsbOrigin::Centre);
    bg.command(CommandRequestKind::Move, start_time, Vector2{320.0, 240.0});

    bg.command(CommandRequestKind::ScaleVec, start_time,
       Vector2{osbtk::osb_client::StoryboardField::WidthWidescreen,
               osbtk::osb_client::StoryboardField::Height});

    bg.command(CommandRequestKind::Color, start_time, BLACK);
    bg.command(CommandRequestKind::Fade, start_time, start_time + 150.0, 0.0, 1.0);
    bg.command(CommandRequestKind::Fade, start_time + 150.0, end_time, 1.0, 1.0);
    Sprite overlay = layer.create_sprite("sb/highlight.png", OsbOrigin::Centre);
    overlay.command(CommandRequestKind::Move, start_time, Vector2{320.0, 240.0});
    overlay.command(CommandRequestKind::Scale, start_time, 1.2);

    overlay.command(CommandRequestKind::Color, start_time,
            Color4{0.06653965, 0.07356328, 0.07689026, 1.0});

    overlay.command(CommandRequestKind::Fade, start_time, start_time + 1500.0, 0.0, 0.6);
    overlay.command(CommandRequestKind::Fade, end_time, end_time + 500.0, 0.6, 0.0);

    generator.seed(5);

    // ## World transforms

    const std::vector<std::pair<double, double>> parent_z_keys = {
        {start_time, -static_cast<double>(depth)},
        {start_time + 10000.0, -static_cast<double>(depth) + 50000.0},
        {146340.0 - 500.0, -static_cast<double>(depth) + 50000.0},
        {146340.0, -static_cast<double>(depth) + 10000.0},
        {175431.0, -static_cast<double>(depth) + 20000.0},
        {179067.0, -static_cast<double>(depth) * 2.0},
        {end_time, static_cast<double>(depth) * 10.0},
    };

    const double duration = end_time - start_time;
    Node3dModel parent;
    parent.kind = "group";
    parent.layer = OsbLayer::Background;
    parent.name = "particle group";
    parent.position = std::vector<Keyframe3>{};

    for (const auto& [time, z] : parent_z_keys) {
        parent.position->push_back(
            {time,
             {0.0, Math::lerp(500.0, -500.0, (time - start_time) / duration), z}});
    }

    parent.rotation_x = std::vector<Keyframe1>{
        {start_time, 0.0}, {202704.0, 0.0}, {end_time, 0.0}};

    parent.rotation_y = std::vector<Keyframe1>{
        {start_time, 0.0}, {202704.0, 0.0}, {end_time, 0.0}};

    parent.rotation_z = std::vector<Keyframe1>{
        {start_time, Math::radians(70.0)},
        {202704.0, 0.0},
        {end_time, Math::radians(-170.0)},
    };

    // ## Particle batches

    const auto particles = [&](double start, int initial_depth_min,
                               int initial_depth_max, int particles_fade_in,
                               int particle_count) {
        for (int index = 0; index < particle_count; ++index) {
            const double scale_value = generator.random(0.1, 0.6);

            const int end_factor = static_cast<int>(
                generator.random_int(2, 5).at("value").number());

            const double fade_delay = static_cast<int>(
                generator
                    .random_int(static_cast<int>(std::floor(particles_fade_in / 2.0)),
                                particles_fade_in * 4)
                    .at("value")
                    .number());

            const double fade_opacity = generator.random(0.7, 1.0);

            const int x_value = static_cast<int>(
                generator.random_int(-3000, 3000).at("value").number());

            const int y_value = static_cast<int>(
                generator.random_int(-3000, 3000).at("value").number());

            const int z_value = static_cast<int>(
                generator.random_int(initial_depth_min, initial_depth_max)
                    .at("value")
                    .number());

            Node3dModel child;
            child.kind = "sprite";
            child.sprite = "sb/p2.png";
            child.origin = 4;
            child.layer = OsbLayer::Background;
            child.additive = true;
            child.rotation_mode = LegacyAxis::Fixed;
            child.use_distance_fade = true;

            child.position = std::vector<Keyframe3>{
                {start,
                 {static_cast<double>(x_value), static_cast<double>(y_value),
                  static_cast<double>(z_value)}},
            };

            child.scale = std::vector<Keyframe3>{
                {189976.0, {scale_value, scale_value, 1.0}},
                {end_time,
                 {scale_value * end_factor, scale_value * end_factor, 1.0}},
            };

            child.opacity = std::vector<Keyframe1>{
                {start, 0.0},
                {start + particles_fade_in + fade_delay, fade_opacity},
            };

            parent.children->push_back(std::move(child));
        }
    };

    parent.children = std::vector<Node3dModel>{};
    particles(start_time, -depth, depth, 1000, count);
    particles(174976.0, depth, depth * 2, 200, count);
    particles(175431.0, -(depth * 2), depth, 2000, count / 2);
    particles(184522.0, -(depth * 3), -(depth * 2), 2000, count / 2);
    particles(189976.0, -(depth * 4), -(depth * 3), 2000, count / 2);
    particles(186340.0, -(depth * 5), -(depth * 4), 2000, count / 2);
    particles(188158.0, -(depth * 6), -(depth * 5), 1000, count / 3);
    particles(189976.0, -(depth * 7), -(depth * 6), 500, count / 3);
    particles(191795.0, -(depth * 8), -(depth * 7), 200, count / 4);
    particles(193613.0, -(depth * 9), -(depth * 8), 100, count / 4);
    particles(195431.0, -(depth * 10), -(depth * 9), 50, count / 4);

    Scene3dModel scene_model;
    scene_model.nodes = std::vector<Node3dModel>{parent};
    Scene scene;
    scene.scene3d = scene_model;
    WorldAddSceneOptions add_scene;
    add_scene.scene = scene;
    World scene_world = world.add_scene(add_scene);

    Camera3dModel camera_model;
    camera_model.name = "particles camera";

    camera_model.position = std::vector<Keyframe3>{
        {start_time, {0.0, 0.0, 4000.0}},
        {end_time, {0.0, 0.0, 4000.0}},
    };

    camera_model.near_clip = std::vector<Keyframe1>{{start_time, 500.0}};
    camera_model.near_fade = std::vector<Keyframe1>{{start_time, 1000.0}};
    camera_model.far_fade = std::vector<Keyframe1>{{start_time, 249500.0}};
    camera_model.far_clip = std::vector<Keyframe1>{{start_time, 250000.0}};
    camera_model.resolution = std::vector<double>{1366.0, 768.0};
    SceneCameraValue camera_value;
    camera_value.camera3d = camera_model;
    WorldAddCameraOptions add_camera;
    add_camera.camera = camera_value;
    World with_camera = scene_world.add_camera(add_camera);

    BakeOptions bake;
    bake.start_time = start_time;
    bake.end_time = end_time;
    bake.time_step = 2000.0;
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
