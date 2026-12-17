// The osb_client C++ clients over the native bridge (osbtk_osb_client.hpp).
#include <cmath>
#include <filesystem>
#include <iostream>
#include <string>

#include "osbtk_osb_client.hpp"

namespace fs = std::filesystem;

static std::string find_library() {
    fs::path directory = fs::current_path();
    for (int depth = 0; depth < 8; ++depth) {
        for (const char* name : {"osb_native.dll", "libosb_native.so", "libosb_native.dylib"}) {
            for (const char* profile : {"release", "debug"}) {
                fs::path candidate = directory / "target" / profile / name;
                if (fs::exists(candidate)) {
                    return candidate.string();
                }
            }
        }
        if (!directory.has_parent_path()) {
            break;
        }
        directory = directory.parent_path();
    }
    return {};
}

static int fail(const std::string& message) {
    std::cerr << "FAIL: " << message << "\n";
    return 1;
}

int main() {
    std::string path = find_library();
    if (path.empty()) {
        return fail("osb_native library not found");
    }

    osbtk::Library lib(path);
    osbtk::osb_client::Client client(lib);

    if (osbtk::osb_client::Core::version().empty()) {
        return fail("client version");
    }
    if (std::abs(osbtk::osb_client::Core::apply_easing({"InQuad", 0.5}) - 0.25) > 1e-6) {
        return fail("client easing");
    }
    if (std::abs(osbtk::osb_client::Core::apply_easing("InQuad", 0.5) - 0.25) > 1e-6) {
        return fail("client easing positional overload");
    }
    if (osbtk::osb_client::Parsing::parse_osu(
            std::string("osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"))
            .audio_filename != "song.mp3") {
        return fail("client parse positional overload");
    }
    int sized_storyboard = osbtk::osb_client::create_storyboard(
        lib, 320.0, 240.0, [](osbtk::osb_client::Generator& sb) { return sb.sprite_count(); });
    if (sized_storyboard != 0) {
        return fail("client create_storyboard positional overload");
    }
    osbtk::osb_client::EasingValueOptions bezier_easing;
    bezier_easing.t = 1.0;
    bezier_easing.cubic_bezier = osbtk::sdk::CubicBezierEasing(0.42, 0.0, 0.58, 1.0);
    if (std::abs(osbtk::osb_client::Core::easing_value(bezier_easing) - 1.0) > 1e-6) {
        return fail("client cubic bezier");
    }

    osbtk::sdk::CurveSpec curve;
    curve.kind = osbtk::sdk::CurveKind::Linear;
    curve.points = {{0.0, 0.0}, {100.0, 0.0}};
    if (std::abs(osbtk::osb_client::Curve::length({curve}) - 100.0) > 1e-6) {
        return fail("client curve length");
    }
    if (std::abs(osbtk::osb_client::Curve::point({curve, 0.5, false}).x - 50.0) > 1e-6) {
        return fail("client curve point");
    }
    if (osbtk::osb_client::Curve::sample({3, curve, false}).points.size() != 3) {
        return fail("client curve sample");
    }
    if (osbtk::osb_client::Curve::arc({0.0, 0.0, 10.0, 0.0, 180.0, 3}).points.size() != 3) {
        return fail("client curve arc");
    }

    osbtk::sdk::Beatmap beatmap =
        osbtk::osb_client::Parsing::parse_osu({"osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"});
    if (beatmap.audio_filename != "song.mp3") {
        return fail("client parse");
    }
    osbtk::sdk::Vector2 origin =
        osbtk::osb_client::Core::get_origin_vector({osbtk::sdk::OsbOrigin::Centre, 100.0, 100.0});
    if (std::abs(origin.x - 50.0) > 1e-6) {
        return fail("client origin");
    }

    if (osbtk::osb_client::StoryboardField::SizeCompact.x != 640.0 ||
        osbtk::osb_client::StoryboardField::SizeCompact.y != 480.0 ||
        osbtk::osb_client::StoryboardField::SizeWidescreen.x != 854.0 ||
        osbtk::osb_client::OsuPlayfield::Size.x != 512.0 ||
        osbtk::osb_client::OsuPlayfield::StoryboardSize.x != 640.0 ||
        osbtk::osb_client::OsuPlayfield::StoryboardWidescreenSize.x != 854.0 ||
        osbtk::osb_client::OsuPlayfield::StoryboardOffset.x != 64.0 ||
        osbtk::osb_client::OsuPlayfield::StoryboardOffset.y != 56.0 ||
        osbtk::osb_client::OsuPlayfield::HitobjectStackingOffset != 6.4) {
        return fail("client storyboard conventions");
    }
    osbtk::sdk::Vector2 offset = osbtk::osb_client::OsuPlayfield::get_storyboard_offset();
    if (std::abs(offset.x - 64.0) > 1e-6 || std::abs(offset.y - 56.0) > 1e-6) {
        return fail("client storyboard offset operation");
    }
    if (std::abs(osbtk::osb_client::OsuPlayfield::get_hitobject_stacking_offset() - 6.4) > 1e-6) {
        return fail("client stacking offset operation");
    }
    osbtk::sdk::Box2 widescreen_bounds =
        osbtk::osb_client::OsuPlayfield::get_storyboard_widescreen_bounds();
    if (widescreen_bounds.min.x != -107.0 || widescreen_bounds.max.x != 747.0) {
        return fail("client widescreen bounds operation");
    }
    if (osbtk::sdk::StoryboardField::SizeCompact.x != 640.0 ||
        osbtk::sdk::StoryboardField::SizeWidescreen.x != 854.0 ||
        osbtk::sdk::OsuPlayfield::Size.y != 384.0 ||
        osbtk::sdk::OsuPlayfield::StoryboardOffset.x != 64.0 ||
        osbtk::sdk::OsuPlayfield::StoryboardOffset.y != 56.0 ||
        osbtk::sdk::OsuPlayfield::HitobjectStackingOffset != 6.4) {
        return fail("sdk storyboard conventions");
    }

    osbtk::osb_client::Generator generator(lib);
    if (generator.sprite_count() != 0) {
        return fail("client runtime initial sprite count");
    }
    osbtk::osb_client::Layer lyrics =
        generator.get_layer("Lyrics", osbtk::sdk::OsbLayer::Overlay);
    if (generator.storyboard().at("layers").array().back().at("identifier").string() !=
            "Lyrics" ||
        generator.storyboard().at("layers").array().back().at("osbLayer").string() !=
            "Overlay") {
        return fail("client layer osb assignment");
    }
    osbtk::osb_client::Layer lyrics_again = generator.get_layer("Lyrics");
    (void)lyrics_again;
    if (generator.get_layer(0).handle() != generator.get_layer("Background").handle() ||
        generator.get_layer(0, osbtk::sdk::OsbLayer::Foreground).handle() !=
            generator.get_layer("Foreground").handle()) {
        return fail("client layer index lookup");
    }
    osbtk::osb_client::LayerHandleOptions hud_options;
    hud_options.name = "Hud";
    hud_options.osb_layer = osbtk::sdk::OsbLayer::Pass;
    int hud = generator.get_layer(hud_options).handle();
    hud_options.osb_layer = osbtk::sdk::OsbLayer::Fail;
    if (generator.get_layer(hud_options).handle() != hud ||
        generator.storyboard().at("layers").array().back().at("osbLayer").string() !=
            "Pass") {
        return fail("client first-use layer assignment");
    }
    osbtk::osb_client::Layer layer = generator.get_layer("Foreground");
    osbtk::osb_client::Sprite sprite =
        layer.create_sprite({"sb/dot.png", osbtk::sdk::OsbOrigin::Centre});
    osbtk::osb_client::CommandOptions move_command;
    move_command.kind = osbtk::sdk::CommandRequestKind::Move;
    move_command.start_time = 0.0;
    move_command.end_time = 1000.0;
    move_command.easing = "None";
    move_command.start = osbtk::sdk::CommandValue::from_vector2({0.0, 0.0});
    move_command.end = osbtk::sdk::CommandValue::from_vector2({100.0, 0.0});
    sprite.command(move_command);
    osbtk::sdk::SpriteState state = sprite.state_at({500.0});
    if (std::abs(state.position.x - 50.0) > 0.1) {
        return fail("client runtime sprite position");
    }
    if (generator.sprite_count() != 1) {
        return fail("client runtime sprite count");
    }

    osbtk::osb_client::Animation animation = layer.create_animation(
        {"sb/anim.png", 2, 100.0, osbtk::sdk::OsbLoopType::LoopForever,
         osbtk::sdk::OsbOrigin::Centre, {0.0, 0.0}, ""});
    if (generator.sprite_count() != 2) {
        return fail("client runtime animation count");
    }
    if (!animation.info().is_object() || animation.loop_duration() != 200.0 ||
        animation.frame_at({100.0}).find("frame") == nullptr ||
        animation.end_time() != 0.0 ||
        animation.texture_path_at({100.0}).find("anim") == std::string::npos) {
        return fail("client runtime animation helpers");
    }

    osbtk::osb_client::Sample sample = layer.create_sample({"audio/hit.wav", 500.0, 80.0, ""});
    osbtk::sdk::Json sample_info = sample.info();
    if (sample_info.at("path").string() != "audio/hit.wav" ||
        sample_info.at("volume").number() != 80.0) {
        return fail("client runtime sample info");
    }
    sample.set_exclude({true});
    if (sample.write_osb({}).find("audio/hit.wav") == std::string::npos ||
        layer.samples().at("samples").array().empty() ||
        layer.samples().at("samples").array()[0].at("exclude").boolean() != true) {
        return fail("client runtime sample helpers");
    }
    if (layer.sprites().at("sprites").array().size() != 2 ||
        layer.sprites().at("sprites").array()[0].at("index").number() != 0 ||
        layer.sprites().at("sprites").array()[1].at("index").number() != 1 ||
        animation.info().at("index").number() != 1) {
        return fail("client runtime layer listings indexes");
    }
    const std::vector<osbtk::sdk::Json>& layers = generator.storyboard().at("layers").array();
    for (std::size_t index = 0; index < layers.size(); index++) {
        if (layers[index].at("index").number() != static_cast<double>(index)) {
            return fail("client runtime storyboard layer index");
        }
        const std::vector<osbtk::sdk::Json>& layer_sprites =
            layers[index].at("sprites").array();
        for (std::size_t sprite_index = 0; sprite_index < layer_sprites.size(); sprite_index++) {
            if (layer_sprites[sprite_index].at("index").number() !=
                static_cast<double>(sprite_index)) {
                return fail("client runtime storyboard sprite index");
            }
        }
    }
    osbtk::osb_client::Node2dModel node_model;
    node_model.index = 5;
    node_model.name = "node";
    const std::string node_json = osbtk::osb_client::json(node_model);
    if (node_json.find("\"index\"") != std::string::npos ||
        node_json.find("\"name\":\"node\"") == std::string::npos) {
        return fail("client readonly node model serialization");
    }

    osbtk::sdk::Json commands = sprite.commands();
    osbtk::sdk::Json stats = sprite.command_stats();
    osbtk::osb_client::SpriteBoundsOptions bounds;
    bounds.size = {100.0, 100.0};
    bounds.time = 500.0;
    if (commands.at("commands").array().empty() || stats.at("commandCount").number() < 1 ||
        !sprite.is_active({500.0}) || sprite.time_range().find("end") == nullptr ||
        !sprite.in_screen_bounds(bounds) ||
        sprite.write_osb({}).find("sb/dot.png") == std::string::npos) {
        return fail("client runtime sprite parity");
    }
    sprite.set_name({"Dot"});
    sprite.set_exclude({false});
    if (sprite.info().at("name").string() != "Dot" ||
        sprite.info().at("exclude").boolean() != false) {
        return fail("client runtime sprite metadata");
    }

    osbtk::osb_client::EasingStretchEasingOptions stretch;
    stretch.easing = "InQuad";
    stretch.t = 50.0;
    stretch.from = 0.0;
    stretch.to = 100.0;
    if (std::abs(osbtk::osb_client::Easing::stretch_easing(stretch) - 0.25) > 1e-6) {
        return fail("client easing helper client");
    }

    osbtk::osb_client::KeyframeScaleKeyframesOptions scale;
    scale.channel = osbtk::osb_client::Channel2d{
        {osbtk::osb_client::ChannelKeyframe{std::nullopt, 0.0, {1.0, 2.0}},
         osbtk::osb_client::ChannelKeyframe{std::nullopt, 100.0, {3.0, 4.0}}}};
    scale.factor = 2.0;
    osbtk::sdk::Json scaled_channel = osbtk::osb_client::Keyframe::scale_keyframes(scale);
    if (scaled_channel.at("keys").array()[1].at("value").array()[0].number() != 6.0) {
        return fail("client keyframe helper client");
    }

    osbtk::osb_client::ControlPointModel control_point;
    control_point.time = 1000.0;
    control_point.beat_duration = 500.0;
    control_point.bpm = 120.0;
    control_point.speed_multiplier = 1.0;
    control_point.sample_set = "None";
    control_point.timing_change = true;
    if (std::abs(osbtk::osb_client::ControlPoint::bpm({control_point}) - 120.0) > 1e-6 ||
        osbtk::osb_client::ControlPoint::is_inherited({control_point})) {
        return fail("client control point client");
    }
    osbtk::osb_client::BeatmapModel beatmap_model = osbtk::osb_client::Parsing::parse_osu(
        {"osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
         "[TimingPoints]\n0,500,4,2,1,100,1,0\n"
         "[HitObjects]\n256,192,1000,1,0\n"});
    if (std::abs(osbtk::osb_client::Beatmap::beat_duration_at({beatmap_model, 1000.0}) - 500.0) > 1e-6 ||
        osbtk::osb_client::Beatmap::info({beatmap_model}).audio_filename != "song.mp3" ||
        osbtk::osb_client::Beatmap::hit_object_count({beatmap_model}) != 1.0) {
        return fail("client beatmap client");
    }
    osbtk::osb_client::Group child = layer.create_group();
    child.create_sprite({"sb/child.png", osbtk::sdk::OsbOrigin::Centre});
    if (generator.sprite_count() != 3) {
        return fail("client runtime group count");
    }
    if (!layer.discard_sprite(animation.sprite())) {
        return fail("client runtime discard sprite");
    }

    osbtk::sdk::Json baked = osbtk::osb_client::Scene3d::generate(
        {"{\"nodes\":[{\"sprite\":\"sb/dot.png\"}],\"options\":{\"endTime\":0}}"});
    if (baked.find("sprites") == nullptr || baked.at("sprites").array().size() != 1) {
        return fail("client scene3d generate");
    }

    osbtk::osb_client::Sprite2dCreateOptions sprite_options;
    sprite_options.origin = osbtk::sdk::OsbOrigin::Centre;
    sprite_options.texture_path = "sb/dot.png";
    osbtk::sdk::Json sprite_node = osbtk::osb_client::Scene2d::create_sprite(sprite_options);
    if (sprite_node.find("sprite") == nullptr) {
        return fail("client scene2d create sprite");
    }

    osbtk::sdk::Json scene2d = osbtk::osb_client::Scene2d::generate(
        {R"({"root":{"children":[{"sprite":{"texturePath":"sb/dot.png","origin":"Centre"}}]},"startTime":0,"endTime":100})"});
    if (scene2d.find("layers") == nullptr) {
        return fail("client scene2d generate");
    }

    osbtk::osb_client::Scene2dCreateNodeOptions node_options;
    node_options.name = "group";
    node_options.layer = osbtk::sdk::OsbLayer::Overlay;
    osbtk::sdk::Json group = osbtk::osb_client::Scene2d::create_node(node_options);
    if (group.at("name").string() != "group" || group.at("layer").string() != "Overlay") {
        return fail("client scene2d create node");
    }

    osbtk::osb_client::StoryboardSprite generic_sprite;
    generic_sprite.texture_path = "sb/dot.png";
    generic_sprite.origin = osbtk::sdk::OsbOrigin::Centre;
    generic_sprite.position = {10.0, 20.0};
    generic_sprite.scale = {1.0, 1.0};
    generic_sprite.opacity = 1.0;
    generic_sprite.color = {1.0, 1.0, 1.0, 1.0};
    osbtk::osb_client::StoryboardSprite second_sprite = generic_sprite;
    second_sprite.texture_path = "sb/second.png";
    osbtk::osb_client::StoryboardLayer generic_layer;
    generic_layer.identifier = "Group";
    generic_layer.osb_layer = osbtk::sdk::OsbLayer::Overlay;
    generic_layer.reverse_depth = true;
    generic_layer.sprites = {generic_sprite, second_sprite};

    osbtk::osb_client::Scene2dAddChildrenOptions scene2d_children;
    scene2d_children.children = {generic_sprite, generic_layer};
    scene2d_children.scene.root = osbtk::osb_client::Node2dModel{};
    osbtk::sdk::Json added_scene2d =
        osbtk::osb_client::Scene2d::add_children(scene2d_children);
    const std::vector<osbtk::sdk::Json>& scene2d_children_json =
        added_scene2d.at("root").at("children").array();
    if (scene2d_children_json.size() != 2 ||
        scene2d_children_json[0].at("index").number() != 0 ||
        scene2d_children_json[0].at("sprite").at("texturePath").string() != "sb/dot.png" ||
        scene2d_children_json[1].at("index").number() != 1 ||
        scene2d_children_json[1].at("layer").string() != "Overlay" ||
        scene2d_children_json[1].at("children").array().size() != 2 ||
        scene2d_children_json[1].at("children").array()[0].at("sprite").at("texturePath").string() !=
            "sb/second.png") {
        return fail("client scene2d add children conversion");
    }
    osbtk::osb_client::Node2dAddChildrenOptions node2d_children;
    node2d_children.children = {generic_sprite};
    osbtk::osb_client::Node2dModel node2d_root;
    node2d_root.name = "root";
    node2d_children.node = node2d_root;
    osbtk::sdk::Json added_node2d = osbtk::osb_client::Node2d::add_children(node2d_children);
    if (added_node2d.at("children").array().size() != 1 ||
        added_node2d.at("children").array()[0].at("sprite").at("texturePath").string() !=
            "sb/dot.png") {
        return fail("client node2d add children conversion");
    }
    osbtk::osb_client::Node2dAddChildOptions node2d_child;
    node2d_child.child = generic_layer;
    node2d_child.node = node2d_root;
    osbtk::sdk::Json added_object2d = osbtk::osb_client::Object2d::add_child(node2d_child);
    if (added_object2d.at("children").array()[0].at("layer").string() != "Overlay") {
        return fail("client object2d add child conversion");
    }

    osbtk::osb_client::Scene3dAddChildrenOptions scene3d_children;
    scene3d_children.children = {generic_sprite, generic_layer};
    scene3d_children.scene.nodes = {};
    osbtk::sdk::Json added_scene3d =
        osbtk::osb_client::Scene3d::add_children(scene3d_children);
    const std::vector<osbtk::sdk::Json>& scene3d_nodes =
        added_scene3d.at("nodes").array();
    if (scene3d_nodes.size() != 2 ||
        scene3d_nodes[0].at("kind").string() != "sprite" ||
        scene3d_nodes[0].at("sprite").string() != "sb/dot.png" ||
        scene3d_nodes[1].at("kind").string() != "group" ||
        scene3d_nodes[1].at("layer").string() != "Overlay" ||
        scene3d_nodes[1].at("childrenInheritLayer").boolean() != true ||
        scene3d_nodes[1].at("children").array().size() != 2 ||
        scene3d_nodes[1].at("children").array()[0].at("sprite").string() != "sb/second.png") {
        return fail("client scene3d add children conversion");
    }
    osbtk::osb_client::Node3dAddChildrenOptions node3d_children;
    node3d_children.children = {generic_sprite};
    osbtk::osb_client::Node3dModel node3d_root;
    node3d_root.kind = "group";
    node3d_children.node = node3d_root;
    osbtk::sdk::Json added_node3d = osbtk::osb_client::Node3d::add_children(node3d_children);
    if (added_node3d.at("children").array().size() != 1 ||
        added_node3d.at("children").array()[0].at("kind").string() != "sprite") {
        return fail("client node3d add children conversion");
    }
    osbtk::osb_client::Node3dAddChildOptions node3d_child;
    node3d_child.child = generic_layer;
    node3d_child.node = node3d_root;
    osbtk::sdk::Json added_object3d = osbtk::osb_client::Object3d::add_child(node3d_child);
    if (added_object3d.at("children").array()[0].at("kind").string() != "group") {
        return fail("client object3d add child conversion");
    }
    osbtk::osb_client::Node3dModel camera_child;
    camera_child.is_camera = true;
    osbtk::osb_client::Node3dAddChildrenOptions invalid_children;
    invalid_children.children = {camera_child};
    invalid_children.node = node3d_root;
    bool rejected = false;
    try {
        osbtk::osb_client::Node3d::add_children(invalid_children);
    } catch (const std::runtime_error&) {
        rejected = true;
    }
    if (!rejected) {
        return fail("client node3d add children camera rejection");
    }

    osbtk::osb_client::Sprite3dCreateOptions node3d_options;
    node3d_options.texture_path = "sb/3d.png";
    node3d_options.origin = 4;
    node3d_options.additive = true;
    osbtk::sdk::Json node3d = osbtk::osb_client::Scene3d::create_sprite(node3d_options);
    if (node3d.find("sprite") == nullptr) {
        return fail("client scene3d create sprite");
    }
    if (node3d.at("sprite").string() != "sb/3d.png" || !node3d.at("additive").boolean()) {
        return fail("client scene3d create sprite content");
    }

    osbtk::sdk::Json embedded = osbtk::osb_client::Scene3d::generate(
        {R"({"nodes":[{"sprite":"sb/3d.png","scene2d":{"root":{"children":[{"sprite":{"texturePath":"sb/2d.png","origin":"Centre"}}]}}}],"options":{"endTime":0}})"});
    const std::vector<osbtk::sdk::Json>& sprites = embedded.at("sprites").array();
    bool saw3d = false;
    bool saw2d = false;
    for (const osbtk::sdk::Json& baked_sprite : sprites) {
        const std::string& baked_path = baked_sprite.at("spritePath").string();
        saw3d = saw3d || baked_path == "sb/3d.png";
        saw2d = saw2d || baked_path == "sb/2d.png";
    }
    if (!saw3d || !saw2d) {
        return fail("client scene3d embeds scene2d");
    }

    osbtk::osb_client::RenderShapesOptions shapes;
    shapes.width = 32;
    shapes.height = 32;
    shapes.output = (fs::temp_directory_path() / "osbtk_osb_client_shapes.png").string();
    osbtk::osb_client::Shape rect;
    rect.kind = "Rect";
    rect.center = {16.0, 16.0};
    rect.size = {16.0, 16.0};
    osbtk::osb_client::RgbaColor fill;
    fill.r = 255;
    fill.a = 255;
    rect.fill = fill;
    shapes.shapes.push_back(rect);
    osbtk::sdk::Json rendered = osbtk::osb_client::ImageGen::render_shapes(shapes);
    if (rendered.at("width").number() != 32) {
        return fail("client render shapes");
    }

    osbtk::osb_client::ImageProcessOptions process;
    process.path = shapes.output;
    process.output = (fs::temp_directory_path() / "osbtk_osb_client_processed.png").string();
    process.options.grayscale = true;
    osbtk::osb_client::Image::process(process);
    osbtk::sdk::Json processed = osbtk::osb_client::Image::info({process.output});
    if (processed.at("format").string() != "PNG") {
        return fail("client image process");
    }

    osbtk::sdk::Json report = osbtk::osb_client::Diagnostics::diagnose_osu(
        {"osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"});
    if (report.find("errorCount") == nullptr || report.at("errorCount").number() < 1) {
        return fail("client diagnostics");
    }

    osbtk::sdk::Json optimized = osbtk::osb_client::Optimize::optimize_osb(
        {"[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n F,0,0,100,0,1\n",
         true});
    if (optimized.at("stats").at("deduplicated").number() != 1) {
        return fail("client optimize");
    }

    osbtk::sdk::Json scaled = osbtk::osb_client::Helpers::call(
        {"keyframe.scaleKeyframes",
         "{\"channel\":{\"keys\":[{\"time\":0,\"value\":[1,2]},"
         "{\"time\":100,\"value\":[3,4]}]},\"factor\":2}"});
    if (scaled.at("keys").array()[1].at("value").array()[0].number() != 6) {
        return fail("client helpers");
    }

    std::cout << "ok\n";
    return 0;
}








