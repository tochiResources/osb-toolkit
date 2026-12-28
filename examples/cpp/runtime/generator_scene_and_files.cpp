// Live generator scene operations and file-backed mapset/project queries.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        examples::TempDir temp("runtime-generator");
        examples::write_text(temp.file("map.osu"), examples::OSU);
        const std::string project_file = temp.file("project.txt");
        examples::write_text(project_file, "project metadata");

        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto& generator = sb;

                const osbtk::sdk::Json generated = generator.generate();

                osbtk::osb_client::LayerHandleOptions foreground_options;
                foreground_options.name = "Foreground";
                const int layer_handle = generator.get_layer(foreground_options).handle();

                const int group_handle = generator.create_group(foreground_options).handle();

                osbtk::osb_client::LayerHandleOptions lyrics_options;
                lyrics_options.name = "Lyrics";
                lyrics_options.osb_layer = osbtk::sdk::OsbLayer::Overlay;
                const int created_layer = generator.get_layer(lyrics_options).handle();
                const int got_layer = generator.get_layer(created_layer).handle();

                // import_osb reads a .osb file from disk.
                const std::string osb_path = temp.file("import.osb");

                examples::write_text(osb_path,
                    "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n");

                // Import an existing `.osb` into the storyboard being built.
                const int imported = generator.import_osb(osb_path);
                const osbtk::sdk::Json storyboard = generator.storyboard();
                const int sprite_count = generator.sprite_count();

                // Audio helpers: the track length and its spectrum.
                const double audio_duration = generator.audio_duration();

                osbtk::osb_client::FftFrequencyOptions frequency_options;
                frequency_options.custom_frequency = 1000.0;

                const double generator_fft_frequency = generator.get_fft_frequency(
                    frequency_options
                );

                // Mapset and project files: read text files and load bitmaps relative to each
                // folder.
                const auto mapset = examples::attempt("Generator.loadMapset", [&] {
                    osbtk::osb_client::PathOptions options;
                    options.path = temp.path.string();

                    return generator.load_mapset(options);
                });

                const auto mapset_file = examples::attempt("Generator.readMapsetFile", [&] {
                    osbtk::osb_client::PathOptions options;
                    options.path = "map.osu";
                    return generator.read_mapset_file(options);
                });

                const auto mapset_bitmap = examples::attempt("Generator.getMapsetBitmap", [&] {
                    osbtk::osb_client::PathOptions options;
                    options.path = "bg.png";
                    return generator.get_mapset_bitmap(options);
                });

                const auto project_bitmap = examples::attempt("Generator.getProjectBitmap", [&] {
                    osbtk::osb_client::PathOptions options;
                    options.path = project_file;
                    return generator.get_project_bitmap(options);
                });

                const auto any_bitmap = examples::attempt("Generator.getBitmap", [&] {
                    osbtk::osb_client::PathOptions options;
                    options.path = project_file;
                    return generator.get_bitmap(options);
                });

                examples::print_field("generated",
                                      static_cast<int>(generated.at("layers").array().size()));

                examples::print_field("groupHandle", group_handle);
                examples::print_field("layerHandle", layer_handle);
                examples::print_field("createdLayer", created_layer);
                examples::print_field("gotLayer", got_layer);
                examples::print_field("imported", imported);

                examples::print_field("storyboard",
                                      static_cast<int>(storyboard.at("layers").array().size()));

                examples::print_field("spriteCount", sprite_count);
                examples::print_field("audioDuration", audio_duration);
                examples::print_field("generatorFftFrequency", generator_fft_frequency);

                if (mapset.ok) {
                    examples::print_field("mapset", mapset.value);
                } else {
                    examples::print_field("mapset", "unavailable: " + mapset.error);
                }

                if (mapset_file.ok) {
                    examples::print_field("mapsetFile", "available (" +
                                                            std::to_string(
                                                                mapset_file.value.size()
                                                            ) +

                                                            " bytes)");
                } else {
                    examples::print_field("mapsetFile", "unavailable: " + mapset_file.error);
                }

                if (mapset_bitmap.ok) {
                    examples::print_field("mapsetBitmap", mapset_bitmap.value);
                } else {
                    examples::print_field("mapsetBitmap", "unavailable: " + mapset_bitmap.error);
                }

                if (project_bitmap.ok) {
                    examples::print_field("projectBitmap", project_bitmap.value);
                } else {
                    examples::print_field("projectBitmap", "unavailable: " + project_bitmap.error);
                }

                if (any_bitmap.ok) {
                    examples::print_field("anyBitmap", any_bitmap.value);
                } else {
                    examples::print_field("anyBitmap", "unavailable: " + any_bitmap.error);
                }
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
