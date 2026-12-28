// Typed Animation and Sample handles: helpers, metadata and class guards.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());

        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto foreground = sb.get_layer("Foreground");

                osbtk::osb_client::CreateAnimationOptions animation_options;
                animation_options.path = "sb/frame.png";
                animation_options.frames = 4;
                animation_options.frame_delay = 50.0;
                animation_options.loop_type = osbtk::sdk::OsbLoopType::LoopForever;
                animation_options.origin = osbtk::sdk::OsbOrigin::Centre;
                animation_options.position = osbtk::sdk::Vector2{100.0, 100.0};

                // An animation is a sprite that cycles through numbered frame files (`frame0.png`,
                // `frame1.png`, ...).
                osbtk::osb_client::Animation animation =
                    foreground.create_animation(animation_options);

                osbtk::osb_client::SpriteTimeOptions frame_time{100.0};

                // Query the animation: when it ends, which frame and texture show at a time, and
                // its loop length.
                const double animation_end = animation.end_time();
                const osbtk::sdk::Json animation_frame = animation.frame_at(frame_time);
                const osbtk::sdk::Json animation_info = animation.info();
                const double loop_duration = animation.loop_duration();
                const std::string texture_path = animation.texture_path_at(frame_time);

                osbtk::osb_client::CreateSampleOptions sample_options;
                sample_options.path = "audio/hit.wav";
                sample_options.time = 500.0;
                sample_options.volume = 80.0;

                // A sample plays an audio file at a time and volume.
                osbtk::osb_client::Sample sample = foreground.create_sample(sample_options);
                const osbtk::sdk::Json sample_info = sample.info();
                osbtk::osb_client::SampleExcludeOptions exclude;
                exclude.exclude = false;
                sample.set_exclude(exclude);
                osbtk::osb_client::SampleWriteOsbOptions write_options;
                osbtk::osb_client::ExportSettings settings;
                settings.number_precision = 2;
                write_options.export_settings = settings;
                const std::string sample_line = sample.write_osb(write_options);

                osbtk::osb_client::CreateSampleOptions second_options;
                second_options.path = "audio/hit.wav";
                second_options.time = 750.0;
                second_options.volume = 70.0;
                second_options.layer = "Foreground";
                osbtk::osb_client::Sample sample2 = sample.create(second_options);

                const bool animation_is_sprite =
                    std::is_base_of<osbtk::osb_client::Sprite, osbtk::osb_client::Animation>::value;

                const bool sample_is_sample = std::is_same<decltype(
                    sample
                ), osbtk::osb_client::Sample>::value;

                const bool sample2_is_sample =
                    std::is_same<decltype(sample2), osbtk::osb_client::Sample>::value;

                examples::print_field("animationEnd", animation_end);
                examples::print_field("animationFrame", animation_frame.at("frame").number());
                examples::print_field("animationInfoName", animation_info.at("name").string());
                examples::print_field("loopDuration", loop_duration);
                examples::print_field("texturePath", texture_path);
                examples::print_field("sampleInfoPath", sample_info.at("path").string());
                examples::print_field("sampleLine", sample_line);
                examples::print_field("animationIsSprite", animation_is_sprite);
                examples::print_field("sampleIsSample", sample_is_sample);
                examples::print_field("sample2IsSample", sample2_is_sample);
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
