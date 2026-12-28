// Generator context, logging, dependencies, deterministic RNG and audio metadata.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        examples::TempDir temp("runtime-context");
        const std::string wav_path = temp.file("tone.wav");
        examples::write_wav(wav_path);
        const std::string project_file = temp.file("project.txt");
        examples::write_text(project_file, "project metadata");

        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto& generator = sb;

                osbtk::osb_client::GeneratorContextOptions context_options;
                context_options.name = "ExampleEffect";
                context_options.base_name = "map";
                context_options.storyboard_folder = "sb";
                context_options.multithreaded = false;
                context_options.random_seed = 42;
                context_options.project_path = temp.path.string();
                context_options.mapset_path = temp.path.string();

                // The context names the effect and sets its folders, threading and random seed.
                const osbtk::sdk::Json context = generator.configure_context(context_options);
                const osbtk::sdk::Json info = generator.context_info();

                // Log lines are collected on the generator and can be read back or replaced.
                generator.log(osbtk::osb_client::TextRequestOptions{"runtime example"});
                generator.log(osbtk::osb_client::TextRequestOptions{"second line"});
                const std::string log_text = generator.log_text();
                generator.set_log(osbtk::osb_client::TextRequestOptions{"reset"});

                // Declare files the effect depends on, so a watcher can rebuild it when they
                // change.
                generator.add_dependency(osbtk::osb_client::PathOptions{"dep.txt"});

                const bool watched = generator.is_watched(osbtk::osb_client::PathOptions{
                    "dep.txt",
                });

                osbtk::osb_client::RandomSeedOptions seed_options;
                seed_options.seed = 123;

                // Seeded random numbers: the same seed always gives the same sequence.
                const osbtk::sdk::Json seeded = generator.seed(seed_options);
                const osbtk::sdk::Json seed = generator.random_seed();

                osbtk::osb_client::RandomOptions random_options;
                random_options.min = 0.0;
                random_options.max = 10.0;
                const double random = generator.random(random_options);

                osbtk::osb_client::RandomIntOptions int_options;
                int_options.min = 0;
                int_options.max = 10;
                const osbtk::sdk::Json random_int = generator.random_int(int_options);

                // Load the audio track and sample its spectrum (FFT) at a time.
                const auto audio_duration = examples::attempt("Generator.loadAudio", [&] {
                    return generator.load_audio(osbtk::osb_client::PathOptions{wav_path});
                });

                osbtk::osb_client::GetFftOptions fft_options;
                fft_options.time = 0.0;
                fft_options.magnitudes = 4;
                const osbtk::sdk::Json fft = generator.get_fft(fft_options);
                osbtk::osb_client::FftFrequencyOptions frequency_options;
                frequency_options.custom_frequency = 800.0;
                const double fft_frequency = generator.get_fft_frequency(frequency_options);

                // Read a file relative to the project folder.
                const auto project_text = examples::attempt("Generator.readProjectFile", [&] {
                    return generator.read_project_file(osbtk::osb_client::PathOptions{
                        project_file,
                    });
                });

                examples::print_field("context", context.at("name").string());
                examples::print_field("info", info.at("name").string());
                examples::print_field("logText", log_text);
                examples::print_field("watched", watched);
                examples::print_field("seeded", seeded.at("seed").number());
                examples::print_field("seed", seed.at("seed").number());
                examples::print_field("random", random);
                examples::print_field("randomInt", random_int.at("value").number());

                if (audio_duration.ok) {
                    examples::print_field("audioDuration", audio_duration.value);
                } else {
                    examples::print_field("audioDuration", "unavailable: " + audio_duration.error);
                }

                examples::print_field(
                    "fftBins",
                    static_cast<int>(fft.at("magnitudes").array().size())
                );

                examples::print_field("fftFrequency", fft_frequency);

                if (project_text.ok) {
                    examples::print_field("projectText", project_text.value);
                } else {
                    examples::print_field("projectText", "unavailable: " + project_text.error);
                }
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
