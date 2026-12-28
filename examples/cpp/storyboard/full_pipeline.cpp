// Full storyboard pipeline: recreates the "Angelic layer (Kurubukko Remix)"
// storyboard by tochiii (https://osu.ppy.sh/users/3664366) for
// https://osu.ppy.sh/beatmapsets/2301567 using only the C++ SDK, then
// diagnoses it, optimizes/exports the `.osb`, parses the result and writes it
// to a temporary file.
#include "angelic/angelic.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        // Generated runtime assets (for example lyric text units) are written
        // to a temporary asset root; beatmaps are still loaded from the fixture.
        const std::string asset_root = examples::persistent_temp_directory("angelic-layer");

        osbtk::sdk::Json storyboard;

        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{osbtk::osb_client::StoryboardField::WidthWidescreen,
                                          osbtk::osb_client::StoryboardField::Height},

            [&](osbtk::osb_client::Generator& generator) {
                storyboard = examples::angelic::build_angelic_layer(generator, asset_root);
            });

        const std::string storyboard_json = osbtk::osb_client::detail::encode_json(storyboard);
        osbtk::osb_client::OptimizeStoryboardOptions optimize_options;
        optimize_options.storyboard_json = storyboard_json;
        optimize_options.options_json = "{}";

        const osbtk::sdk::Json optimized =
            osbtk::osb_client::Optimize::optimize_storyboard(optimize_options);

        osbtk::osb_client::ExportOsbOptions export_options;
        osbtk::osb_client::ExportSettings export_settings;
        export_settings.use_float_for_time = false;
        export_settings.number_precision = 4;
        export_options.export_settings = export_settings;

        const std::string exported_osb =
            osbtk::osb_client::IO::export_osb(optimized.at("osb").string(), export_options);

        osbtk::osb_client::TextRequestOptions osb_text;
        osb_text.text = exported_osb;
        const osbtk::sdk::Json report = osbtk::osb_client::Diagnostics::diagnose_osb(osb_text);
        const osbtk::sdk::Json parsed = osbtk::osb_client::Parsing::parse_osb(osb_text);

        examples::TempDir temp("full-pipeline");
        const std::string output_path = temp.file("2301567.osb");
        examples::write_text(output_path, exported_osb);

        int sprites = 0;

        for (const auto& layer : storyboard.at("layers").array()) {
            sprites += static_cast<int>(layer.at("sprites").array().size());
        }

        examples::print_field("layers", static_cast<int>(storyboard.at("layers").array().size()));
        examples::print_field("sprites", sprites);
        examples::print_field("parsedSprites", parsed.at("spriteCount").number());
        examples::print_field("diagnosticsErrors", report.at("errorCount").number());
        examples::print_field("diagnosticsWarnings", report.at("warningCount").number());

        examples::print_field(
            "commandsBefore",
            optimized.at("stats").at("commandsBefore").number()
        );

        examples::print_field("commandsAfter", optimized.at("stats").at("commandsAfter").number());

        examples::print_field(
            "bytes", static_cast<double>(std::filesystem::file_size(output_path)));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
