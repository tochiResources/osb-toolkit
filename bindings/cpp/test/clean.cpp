// The clean C++ clients over the native bridge (osbtk_clean.hpp).
#include <cmath>
#include <filesystem>
#include <iostream>
#include <string>

#include "osbtk_clean.hpp"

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
    osbtk::clean::Client clean(lib);

    if (clean.core.version().empty()) {
        return fail("clean version");
    }
    if (std::abs(clean.core.apply_easing({"InQuad", 0.5}) - 0.25) > 1e-6) {
        return fail("clean easing");
    }
    if (std::abs(clean.core.easing_value({1.0, "None", {0.42, 0.0, 0.58, 1.0}}) - 1.0) >
        1e-6) {
        return fail("clean cubic bezier");
    }

    osbtk::sdk::CurveSpec curve;
    curve.kind = osbtk::sdk::CurveKind::Linear;
    curve.points = {{0.0, 0.0}, {100.0, 0.0}};
    if (std::abs(clean.curve.length({curve}) - 100.0) > 1e-6) {
        return fail("clean curve length");
    }
    if (std::abs(clean.curve.point({curve, 0.5, false}).x - 50.0) > 1e-6) {
        return fail("clean curve point");
    }
    if (clean.curve.sample({3, curve, false}).points.size() != 3) {
        return fail("clean curve sample");
    }
    if (clean.curve.arc({0.0, 0.0, 10.0, 0.0, 180.0, 3}).points.size() != 3) {
        return fail("clean curve arc");
    }

    osbtk::sdk::Beatmap beatmap =
        clean.parsing.parse_osu({"osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"});
    if (beatmap.audio_filename != "song.mp3") {
        return fail("clean parse");
    }
    osbtk::sdk::Vector2 origin =
        clean.core.get_origin_vector({osbtk::sdk::OsbOrigin::Centre, 100.0, 100.0});
    if (std::abs(origin.x - 50.0) > 1e-6) {
        return fail("clean origin");
    }

    osbtk::clean::Runtime runtime(lib);
    osbtk::clean::Generator generator = runtime.generator();
    if (generator.sprite_count() != 0) {
        return fail("clean runtime initial sprite count");
    }
    osbtk::clean::Layer layer = runtime.layer("Foreground");
    osbtk::clean::Sprite sprite =
        layer.create_sprite({"sb/dot.png", osbtk::sdk::OsbOrigin::Centre});
    sprite.command({"move", 0.0, 1000.0, "None", "{\"x\":0,\"y\":0}", "{\"x\":100,\"y\":0}", ""});
    osbtk::sdk::SpriteState state = sprite.state_at({500.0});
    if (std::abs(state.position.x - 50.0) > 0.1) {
        return fail("clean runtime sprite position");
    }
    if (generator.sprite_count() != 1) {
        return fail("clean runtime sprite count");
    }

    osbtk::clean::Animation animation = layer.create_animation(
        {"sb/anim.png", 2, 100.0, osbtk::sdk::OsbLoopType::LoopForever,
         osbtk::sdk::OsbOrigin::Centre, {0.0, 0.0}, ""});
    if (generator.sprite_count() != 2) {
        return fail("clean runtime animation count");
    }
    if (!animation.info().is_object() || animation.loop_duration() != 200.0 ||
        animation.frame_at({100.0}).find("frame") == nullptr ||
        animation.end_time() != 0.0 ||
        animation.texture_path_at({100.0}).find("anim") == std::string::npos) {
        return fail("clean runtime animation helpers");
    }

    osbtk::clean::Sample sample = layer.create_sample({"audio/hit.wav", 500.0, 80.0, ""});
    osbtk::sdk::Json sample_info = sample.info();
    if (sample_info.at("path").string() != "audio/hit.wav" ||
        sample_info.at("volume").number() != 80.0) {
        return fail("clean runtime sample info");
    }
    sample.set_exclude({true});
    if (sample.write_osb({}).find("audio/hit.wav") == std::string::npos ||
        layer.samples().at("samples").array().empty() ||
        layer.samples().at("samples").array()[0].at("exclude").boolean() != true) {
        return fail("clean runtime sample helpers");
    }
    if (layer.sprites().at("sprites").array().size() != 2) {
        return fail("clean runtime layer listings");
    }

    osbtk::sdk::Json commands = sprite.commands();
    osbtk::sdk::Json stats = sprite.command_stats();
    osbtk::clean::SpriteBoundsOptions bounds;
    bounds.size = {100.0, 100.0};
    bounds.time = 500.0;
    if (commands.at("commands").array().empty() || stats.at("commandCount").number() < 1 ||
        !sprite.is_active({500.0}) || sprite.time_range().find("end") == nullptr ||
        !sprite.in_screen_bounds(bounds) ||
        sprite.write_osb({}).find("sb/dot.png") == std::string::npos) {
        return fail("clean runtime sprite parity");
    }
    sprite.set_name({"Dot"});
    sprite.set_exclude({false});
    if (sprite.info().at("name").string() != "Dot" ||
        sprite.info().at("exclude").boolean() != false) {
        return fail("clean runtime sprite metadata");
    }

    osbtk::clean::EasingHelperOptions stretch;
    stretch.easing = "InQuad";
    stretch.t = 50.0;
    stretch.from = 0.0;
    stretch.to = 100.0;
    if (std::abs(clean.easing.stretch_easing(stretch).number() - 0.25) > 1e-6) {
        return fail("clean easing helper client");
    }

    osbtk::clean::KeyframeOptions scale;
    scale.channel = "{\"keys\":[{\"time\":0,\"value\":[1,2]},{\"time\":100,\"value\":[3,4]}]}";
    scale.factor = 2.0;
    osbtk::sdk::Json scaled_channel = clean.keyframe.scale_keyframes(scale);
    if (scaled_channel.at("keys").array()[1].at("value").array()[0].number() != 6.0) {
        return fail("clean keyframe helper client");
    }

    osbtk::clean::ControlPointModel control_point;
    control_point.time = 1000.0;
    control_point.beat_duration = 500.0;
    control_point.bpm = 120.0;
    control_point.speed_multiplier = 1.0;
    control_point.sample_set = "None";
    control_point.timing_change = true;
    if (std::abs(clean.control_point.bpm({control_point}) - 120.0) > 1e-6 ||
        clean.control_point.is_inherited({control_point})) {
        return fail("clean control point client");
    }
    osbtk::clean::BeatmapModel beatmap_model = clean.parsing.parse_osu(
        {"osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
         "[TimingPoints]\n0,500,4,2,1,100,1,0\n"
         "[HitObjects]\n256,192,1000,1,0\n"});
    if (std::abs(clean.beatmap.beat_duration_at({beatmap_model, 1000.0}) - 500.0) > 1e-6 ||
        clean.beatmap.info({beatmap_model}).audio_filename != "song.mp3" ||
        clean.beatmap.hit_object_count({beatmap_model}) != 1.0) {
        return fail("clean beatmap client");
    }
    osbtk::clean::Layer child = layer.create_segment();
    child.create_sprite({"sb/child.png", osbtk::sdk::OsbOrigin::Centre});
    if (generator.sprite_count() != 3) {
        return fail("clean runtime segment count");
    }
    if (!layer.discard_sprite(animation.sprite())) {
        return fail("clean runtime discard sprite");
    }

    osbtk::sdk::Json baked = clean.scene3d.generate(
        {"{\"nodes\":[{\"sprite\":\"sb/dot.png\"}],\"camera\":{\"position\":[{\"time\":0,\"value\":[0,0,5]}]}}"});
    if (baked.find("sprites") == nullptr || baked.at("sprites").array().size() != 1) {
        return fail("clean scene3d generate");
    }

    osbtk::clean::Scene2dCreateSpriteOptions sprite_options;
    sprite_options.origin = osbtk::sdk::OsbOrigin::Centre;
    sprite_options.texture_path = "sb/dot.png";
    osbtk::sdk::Json sprite_node = clean.scene2d.create_sprite(sprite_options);
    if (sprite_node.find("sprite") == nullptr) {
        return fail("clean scene2d create sprite");
    }

    osbtk::sdk::Json scene2d = clean.scene2d.generate(
        {R"({"root":{"children":[{"sprite":{"texturePath":"sb/dot.png","origin":"Centre"}}]},"startTime":0,"endTime":100})"});
    if (scene2d.find("layers") == nullptr) {
        return fail("clean scene2d generate");
    }

    osbtk::clean::Scene2dCreateNodeOptions node_options;
    node_options.name = "group";
    node_options.layer = osbtk::sdk::OsbLayer::Overlay;
    osbtk::sdk::Json group = clean.scene2d.create_node(node_options);
    if (group.at("name").string() != "group" || group.at("layer").string() != "Overlay") {
        return fail("clean scene2d create node");
    }

    osbtk::clean::Scene3dCreateSpriteOptions node3d_options;
    node3d_options.texture_path = "sb/3d.png";
    node3d_options.origin = 4;
    node3d_options.additive = true;
    osbtk::sdk::Json node3d = clean.scene3d.create_sprite(node3d_options);
    if (node3d.at("sprite").string() != "sb/3d.png" || !node3d.at("additive").boolean()) {
        return fail("clean scene3d create sprite");
    }

    osbtk::sdk::Json embedded = clean.scene3d.generate(
        {R"({"nodes":[{"sprite":"sb/3d.png","scene2d":{"root":{"children":[{"sprite":{"texturePath":"sb/2d.png","origin":"Centre"}}]}}}],"camera":{"position":[{"time":0,"value":[0,0,5]}]},"options":{"endTime":0}})"});
    const std::vector<osbtk::sdk::Json>& sprites = embedded.at("sprites").array();
    bool saw3d = false;
    bool saw2d = false;
    for (const osbtk::sdk::Json& baked_sprite : sprites) {
        const std::string& baked_path = baked_sprite.at("spritePath").string();
        saw3d = saw3d || baked_path == "sb/3d.png";
        saw2d = saw2d || baked_path == "sb/2d.png";
    }
    if (!saw3d || !saw2d) {
        return fail("clean scene3d embeds scene2d");
    }

    osbtk::clean::RenderShapesOptions shapes;
    shapes.width = 32;
    shapes.height = 32;
    shapes.output = (fs::temp_directory_path() / "osbtk_clean_shapes.png").string();
    osbtk::clean::Shape rect;
    rect.kind = "Rect";
    rect.center = {16.0, 16.0};
    rect.size = {16.0, 16.0};
    osbtk::clean::RgbaColor fill;
    fill.r = 255;
    fill.a = 255;
    rect.fill = fill;
    shapes.shapes.push_back(rect);
    osbtk::sdk::Json rendered = clean.image_gen.render_shapes(shapes);
    if (rendered.at("width").number() != 32) {
        return fail("clean render shapes");
    }

    osbtk::clean::ImageProcessOptions process;
    process.path = shapes.output;
    process.output = (fs::temp_directory_path() / "osbtk_clean_processed.png").string();
    process.options.grayscale = true;
    clean.image.process(process);
    osbtk::sdk::Json processed = clean.image.info({process.output});
    if (processed.at("format").string() != "PNG") {
        return fail("clean image process");
    }

    osbtk::sdk::Json report = clean.diagnostics.diagnose_osu(
        {"osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"});
    if (report.find("errorCount") == nullptr || report.at("errorCount").number() < 1) {
        return fail("clean diagnostics");
    }

    osbtk::sdk::Json optimized = clean.optimize.optimize_osb(
        {"[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n F,0,0,100,0,1\n",
         true});
    if (optimized.at("stats").at("deduplicated").number() != 1) {
        return fail("clean optimize");
    }

    osbtk::sdk::Json scaled = clean.helpers.call(
        {"keyframe.scaleKeyframes",
         "{\"channel\":{\"keys\":[{\"time\":0,\"value\":[1,2]},"
         "{\"time\":100,\"value\":[3,4]}]},\"factor\":2}"});
    if (scaled.at("keys").array()[1].at("value").array()[0].number() != 6) {
        return fail("clean helpers");
    }

    std::cout << "ok\n";
    return 0;
}








