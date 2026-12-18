// A minimal, runnable storyboard authored through the C++ osb_client runtime
// clients: a generator subclass, layers, sprites, typed animation/sample
// handles, commands, loop/trigger groups, nested groups, diagnostics,
// `.osb` export and IO.
#include "../shared/helpers.hpp"

using examples::Vector2;
using osbtk::osb_client::Animation;
using osbtk::osb_client::CommandOptions;
using osbtk::osb_client::CreateAnimationOptions;
using osbtk::osb_client::CreateSampleOptions;
using osbtk::osb_client::CreateSpriteOptions;
using osbtk::osb_client::Group;
using osbtk::osb_client::Layer;
using osbtk::osb_client::Sprite;

namespace {

std::string point_json(Vector2 point) {
    return "{\"x\":" + osbtk::sdk::detail::number(point.x) + ",\"y\":" +
           osbtk::sdk::detail::number(point.y) + "}";
}

void fade(osbtk::osb_client::detail::SpriteBase& sprite, osbtk::sdk::OsbEasing easing, double start, double end, double from,
          double to) {
    CommandOptions command;
    command.kind = osbtk::sdk::CommandRequestKind::Fade;
    command.start_time = start;
    command.end_time = end;
    command.easing = easing;
    command.start = osbtk::sdk::CommandValue::from_scalar(from);
    command.end = osbtk::sdk::CommandValue::from_scalar(to);
    sprite.command(command);
}

void scale(osbtk::osb_client::detail::SpriteBase& sprite, osbtk::sdk::OsbEasing easing, double start, double end, double from,
           double to) {
    CommandOptions command;
    command.kind = osbtk::sdk::CommandRequestKind::Scale;
    command.start_time = start;
    command.end_time = end;
    command.easing = easing;
    command.start = osbtk::sdk::CommandValue::from_scalar(from);
    command.end = osbtk::sdk::CommandValue::from_scalar(to);
    sprite.command(command);
}

void move(osbtk::osb_client::detail::SpriteBase& sprite, osbtk::sdk::OsbEasing easing, double start, double end, Vector2 from,
          Vector2 to) {
    CommandOptions command;
    command.kind = osbtk::sdk::CommandRequestKind::Move;
    command.start_time = start;
    command.end_time = end;
    command.easing = easing;
    command.start = osbtk::sdk::CommandValue::from_vector2(from);
    command.end = osbtk::sdk::CommandValue::from_vector2(to);
    sprite.command(command);
}

void anchor(osbtk::osb_client::detail::SpriteBase& sprite, osbtk::sdk::OsbEasing easing, double start, double end, Vector2 from,
            Vector2 to) {
    CommandOptions command;
    command.kind = osbtk::sdk::CommandRequestKind::Anchor;
    command.start_time = start;
    command.end_time = end;
    command.easing = easing;
    command.start = osbtk::sdk::CommandValue::from_vector2(from);
    command.end = osbtk::sdk::CommandValue::from_vector2(to);
    sprite.command(command);
}

void scale_vec(osbtk::osb_client::detail::SpriteBase& sprite, double time, Vector2 value) {
    CommandOptions command;
    command.kind = osbtk::sdk::CommandRequestKind::ScaleVec;
    command.start_time = time;
    command.end_time = time;
    command.easing = osbtk::sdk::OsbEasing::None;
    command.start = osbtk::sdk::CommandValue::from_vector2(value);
    command.end = osbtk::sdk::CommandValue::from_vector2(value);
    sprite.command(command);
}

}  // namespace

class SimpleStoryboard {
public:
    static void generate(osbtk::osb_client::Generator& generator) {
        auto layer_for = [&](const std::string& name) {
            return generator.get_layer(name);
        };

        Layer background = layer_for("Background");
        CreateSpriteOptions background_options;
        background_options.path = "sb/bg.png";
        background_options.origin = osbtk::sdk::OsbOrigin::Centre;
        background_options.position = Vector2{320.0, 240.0};
        Sprite backdrop = background.create_sprite(background_options);
        fade(backdrop, osbtk::sdk::OsbEasing::OutQuad, 0.0, 800.0, 0.0, 1.0);
        scale(backdrop, osbtk::sdk::OsbEasing::OutSine, 0.0, 4000.0, 1.05, 1.0);
        move(backdrop, osbtk::sdk::OsbEasing::OutQuad, 0.0, 4000.0, {320.0, 245.0}, {320.0, 235.0});

        Layer foreground = layer_for("Foreground");
        CreateSpriteOptions title_options;
        title_options.path = "sb/title.png";
        title_options.origin = osbtk::sdk::OsbOrigin::Centre;
        title_options.position = Vector2{320.0, 220.0};
        Sprite title = foreground.create_sprite(title_options);
        fade(title, osbtk::sdk::OsbEasing::OutBack, 500.0, 1200.0, 0.0, 1.0);
        scale_vec(title, 0.0, {0.8, 0.8});
        anchor(title, osbtk::sdk::OsbEasing::OutQuad, 500.0, 1200.0, {0.0, 0.0}, {12.0, 6.0});

        // A looping pulse, then a trigger-group flash.
        osbtk::osb_client::StartLoopGroupOptions loop;
        loop.start_time = 1500.0;
        loop.count = 3.0;
        title.start_loop_group(loop);
        fade(title, osbtk::sdk::OsbEasing::OutQuad, 0.0, 250.0, 1.0, 0.35);
        fade(title, osbtk::sdk::OsbEasing::InQuad, 250.0, 500.0, 0.35, 1.0);
        title.end_group();

        osbtk::osb_client::StartTriggerGroupOptions trigger;
        trigger.name = "Passing";
        trigger.start_time = 2500.0;
        trigger.end_time = 3200.0;
        trigger.group = 1;
        title.start_trigger_group(trigger);
        fade(title, osbtk::sdk::OsbEasing::None, 0.0, 150.0, 1.0, 0.0);
        fade(title, osbtk::sdk::OsbEasing::None, 150.0, 300.0, 0.0, 1.0);
        title.end_group();

        // A typed animation handle plus a typed sound sample.
        CreateAnimationOptions animation_options;
        animation_options.path = "sb/particle.png";
        animation_options.frames = 4;
        animation_options.frame_delay = 50.0;
        animation_options.loop_type = osbtk::sdk::OsbLoopType::LoopForever;
        animation_options.origin = osbtk::sdk::OsbOrigin::Centre;
        animation_options.position = Vector2{160.0, 320.0};
        Animation particle = foreground.create_animation(animation_options);
        move(particle, osbtk::sdk::OsbEasing::OutExpo, 0.0, 3000.0, {160.0, 320.0}, {500.0, 120.0});
        scale(particle, osbtk::sdk::OsbEasing::InQuad, 0.0, 3000.0, 1.0, 0.0);
        CommandOptions additive;
        additive.kind = osbtk::sdk::CommandRequestKind::Parameter;
        additive.parameter = "Additive";
        additive.start_time = 0.0;
        additive.end_time = 3000.0;
        additive.easing = osbtk::sdk::OsbEasing::None;
        additive.start = osbtk::sdk::CommandValue::from_scalar(1.0);
        additive.end = osbtk::sdk::CommandValue::from_scalar(1.0);
        particle.command(additive);

        CreateSampleOptions sample_options;
        sample_options.path = "audio/hit.wav";
        sample_options.time = 2500.0;
        sample_options.volume = 80.0;
        foreground.create_sample(sample_options);

        // A nested group with a transform, reversed depth and custom indices.
        Layer group = layer_for("Group");
        Group child = group.create_group();
        osbtk::osb_client::GroupCommandOptions rotate;
        rotate.kind = osbtk::sdk::CommandRequestKind::Rotate;
        rotate.start_time = 0.0;
        rotate.end_time = 1500.0;
        rotate.easing = osbtk::sdk::OsbEasing::InOutSine;
        rotate.start = osbtk::sdk::CommandValue::from_scalar(0.0);
        rotate.end = osbtk::sdk::CommandValue::from_scalar(0.35);
        child.command(rotate);
        osbtk::osb_client::GroupReverseDepthOptions reverse;
        reverse.value = true;
        child.reverse_depth(reverse);
        osbtk::osb_client::GroupAddIndexOptions index;
        index.index = 3.0;
        child.add_index(index);
        index.index = -1.0;
        child.add_index(index);

        CreateSpriteOptions accent_options;
        accent_options.path = "sb/accent.png";
        accent_options.origin = osbtk::sdk::OsbOrigin::Centre;
        accent_options.position = Vector2{320.0, 360.0};
        Sprite accent = child.create_sprite(accent_options);
        // `Sprite.command` has no cubic-bezier field; the raw runtime request
        // adds `cubicBezier` alongside the standard move command fields.
        generator.native().exec(
            "Sprite.command",
            "{\"kind\":\"move\",\"layer\":" + std::to_string(accent.layer()) +
                ",\"sprite\":" + std::to_string(accent.sprite()) +
                ",\"startTime\":0,\"endTime\":1500,\"easing\":\"None\","
                "\"start\":{\"x\":320,\"y\":360},\"end\":{\"x\":320,\"y\":300},"
                "\"cubicBezier\":[0.42,0,0.58,1]}");
    }
};

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Generator generator(lib);
        SimpleStoryboard::generate(generator);

        // Inspect the live model and helper-created handles.
        const osbtk::sdk::Json storyboard = generator.storyboard();
        const int sprite_count = generator.sprite_count();

        osbtk::osb_client::Client client(lib);
        const osbtk::sdk::Json report =
            examples::raw_call(lib, "Diagnostics.diagnoseStoryboard",
                               "{\"storyboard\":" + examples::json_text(storyboard) + "}");
        const osbtk::sdk::Json exported =
            examples::raw_call(lib, "Optimize.optimizeStoryboard",
                               "{\"storyboard\":" + examples::json_text(storyboard) +
                                   ",\"options\":{},\"exportSettings\":{\"useFloatForTime\":false,"
                                   "\"numberPrecision\":3}}");
        const std::string exported_osb = exported.at("osb").string();

        osbtk::osb_client::TextRequestOptions osb_text;
        osb_text.text = exported_osb;
        const osbtk::sdk::Json parsed = osbtk::osb_client::Parsing::parse_osb(osb_text);

        osbtk::osb_client::TextRequestOptions osu_text;
        osu_text.text = examples::OSU;
        const osbtk::sdk::Beatmap beatmap = osbtk::osb_client::Parsing::parse_osu(osu_text);

        const osbtk::sdk::Json loaded = generator.load_beatmap(osu_text);
        const double beatmap_count = generator.beatmap_count();

        examples::TempDir temp("simple-storyboard");
        const std::string output_path = temp.file("osbtk-simple-storyboard.osb");
        examples::write_text(output_path, exported_osb);

        examples::print_field("outputPath", output_path);
        examples::print_field("sprites", sprite_count);
        examples::print_field("parsedSprites", parsed.at("spriteCount").number());
        examples::print_field("parsedBeatmap", beatmap.audio_filename);
        examples::print_field("loadedHitObjects", loaded.at("hitObjects").number());
        examples::print_field("beatmapCount", beatmap_count);
        examples::print_field("diagnosticsErrors", report.at("errorCount").number());
        examples::print_field("diagnosticsWarnings", report.at("warningCount").number());
        examples::print_field("stats", exported.at("stats"));
        examples::print_field("bytes",
                              static_cast<double>(std::filesystem::file_size(output_path)));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
