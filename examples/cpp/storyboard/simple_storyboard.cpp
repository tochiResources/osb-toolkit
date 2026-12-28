// A minimal, runnable storyboard authored through the C++ osb_client runtime
// clients: scoped generator setup, layers, sprites, typed animation/sample
// handles, commands, loop/trigger groups, nested groups, diagnostics, `.osb`
// export and IO.
#include "../helpers.hpp"

using osbtk::osb_client::Animation;
using osbtk::osb_client::CreateAnimationOptions;
using osbtk::osb_client::CreateSampleOptions;
using osbtk::osb_client::CreateSpriteOptions;
using osbtk::osb_client::Group;
using osbtk::osb_client::Layer;
using osbtk::osb_client::Sprite;
using osbtk::sdk::CommandRequestKind;
using osbtk::sdk::CubicBezierEasing;
using osbtk::sdk::OsbEasing;
using osbtk::sdk::OsbLoopType;
using osbtk::sdk::OsbOrigin;
using osbtk::sdk::Vector2;

namespace {
void build_storyboard(osbtk::osb_client::Generator& generator) {
    // ## Layers and sprites
    //
    // Sprites are created on 2D layers; commands follow the runtime sprite API.

    Layer background = generator.get_layer("Background");
    CreateSpriteOptions background_options;
    background_options.path = "sb/bg.png";
    background_options.origin = OsbOrigin::Centre;
    background_options.position = Vector2{320.0, 240.0};
    Sprite backdrop = background.create_sprite(background_options);
    backdrop.command(CommandRequestKind::Fade, OsbEasing::OutQuad, 0.0, 800.0, 0.0, 1.0);
    backdrop.command(CommandRequestKind::Scale, OsbEasing::OutSine, 0.0, 4000.0, 1.05, 1.0);

    backdrop.command(CommandRequestKind::Move, OsbEasing::OutQuad, 0.0, 4000.0,
                     Vector2{320.0, 245.0}, Vector2{320.0, 235.0});

    // The title pops in on the foreground layer.
    Layer foreground = generator.get_layer("Foreground");
    CreateSpriteOptions title_options;
    title_options.path = "sb/title.png";
    title_options.origin = OsbOrigin::Centre;
    title_options.position = Vector2{320.0, 220.0};
    Sprite title = foreground.create_sprite(title_options);
    title.command(CommandRequestKind::Fade, OsbEasing::OutBack, 500.0, 1200.0, 0.0, 1.0);
    title.command(CommandRequestKind::ScaleVec, 0.0, Vector2{0.8, 0.8});

    title.command(CommandRequestKind::Anchor, OsbEasing::OutQuad, 500.0, 1200.0, Vector2{0.0, 0.0},
                  Vector2{12.0, 6.0});

    // ## Loops and triggers
    //
    // A looping pulse, then a trigger-group flash.

    title.start_loop_group(1500.0, 3.0);
    title.command(CommandRequestKind::Fade, OsbEasing::OutQuad, 0.0, 250.0, 1.0, 0.35);
    title.command(CommandRequestKind::Fade, OsbEasing::InQuad, 250.0, 500.0, 0.35, 1.0);
    title.end_group();

    osbtk::osb_client::StartTriggerGroupOptions trigger;
    trigger.name = "Passing";
    trigger.start_time = 2500.0;
    trigger.end_time = 3200.0;
    trigger.group = 1;
    title.start_trigger_group(trigger);
    title.command(CommandRequestKind::Fade, OsbEasing::None, 0.0, 150.0, 1.0, 0.0);
    title.command(CommandRequestKind::Fade, OsbEasing::None, 150.0, 300.0, 0.0, 1.0);
    title.end_group();

    // ## Animations and samples
    //
    // A typed animation handle plus a typed sound sample.

    CreateAnimationOptions animation_options;
    animation_options.path = "sb/particle.png";
    animation_options.frames = 4;
    animation_options.frame_delay = 50.0;
    animation_options.loop_type = OsbLoopType::LoopForever;
    animation_options.origin = OsbOrigin::Centre;
    animation_options.position = Vector2{160.0, 320.0};
    Animation particle = foreground.create_animation(animation_options);

    particle.command(CommandRequestKind::Move, OsbEasing::OutExpo, 0.0, 3000.0,
                     Vector2{160.0, 320.0}, Vector2{500.0, 120.0});

    particle.command(CommandRequestKind::Scale, OsbEasing::InQuad, 0.0, 3000.0, 1.0, 0.0);
    particle.command(CommandRequestKind::Additive, 0.0, 3000.0, 1.0, 1.0);

    CreateSampleOptions sample_options;
    sample_options.path = "audio/hit.wav";
    sample_options.time = 2500.0;
    sample_options.volume = 80.0;
    foreground.create_sample(sample_options);

    // ## Groups
    //
    // A nested group with a transform, reversed depth and custom indices.

    Layer group = generator.get_layer("Group");
    Group child = group.create_group();
    child.command(CommandRequestKind::Rotate, 0.0, 1500.0, 0.0, 0.35);
    child.reverse_depth(true);
    child.add_index(3.0);
    child.add_index(-1.0);

    CreateSpriteOptions accent_options;
    accent_options.path = "sb/accent.png";
    accent_options.origin = OsbOrigin::Centre;
    accent_options.position = Vector2{320.0, 360.0};
    Sprite accent = child.create_sprite(accent_options);

    accent.command(CommandRequestKind::Move, CubicBezierEasing{0.42, 0.0, 0.58, 1.0}, 0.0, 1500.0,
                   Vector2{320.0, 360.0}, Vector2{320.0, 300.0});
}

}  // namespace

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::osb_client::create_storyboard(
            lib, osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& generator) {
                build_storyboard(generator);

                // Inspect the live model and typed handles.
                const osbtk::sdk::Json storyboard = generator.storyboard();
                const int sprite_count = generator.sprite_count();

                osbtk::osb_client::OptimizeStoryboardOptions optimize_options;

                optimize_options.storyboard_json =
                    osbtk::osb_client::detail::encode_json(storyboard);

                optimize_options.options_json = "{}";

                const osbtk::sdk::Json optimized =
                    osbtk::osb_client::Optimize::optimize_storyboard(optimize_options);

                osbtk::osb_client::ExportOsbOptions export_options;
                osbtk::osb_client::ExportSettings export_settings;
                export_settings.use_float_for_time = false;
                export_settings.number_precision = 3;
                export_options.export_settings = export_settings;

                const std::string exported_osb =
                    osbtk::osb_client::IO::export_osb(optimized.at("osb").string(), export_options);

                osbtk::osb_client::TextRequestOptions osb_text;
                osb_text.text = exported_osb;

                const osbtk::sdk::Json report = osbtk::osb_client::Diagnostics::diagnose_osb(
                    osb_text
                );

                const osbtk::sdk::Json parsed = osbtk::osb_client::Parsing::parse_osb(osb_text);

                osbtk::osb_client::TextRequestOptions osu_text;
                osu_text.text = examples::OSU;

                const osbtk::sdk::Beatmap beatmap =
                    osbtk::osb_client::Parsing::parse_osu(osu_text);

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
                examples::print_field("stats", optimized.at("stats"));

                examples::print_field(
                    "bytes", static_cast<double>(std::filesystem::file_size(output_path)));
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
