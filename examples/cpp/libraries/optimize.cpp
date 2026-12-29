// Optimize library: storyboard/beatmap optimization, export and live-model export.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::osb_client::OptimizeRequestOptions optimize_options;
        optimize_options.text = examples::OSB;
        optimize_options.deduplicate = true;
        optimize_options.remove_redundant = false;
        optimize_options.merge_adjacent = false;
        optimize_options.flatten_loops = false;
        optimize_options.flatten_triggers = false;
        optimize_options.deduplicate_sprites = false;
        optimize_options.sort_sprites = false;

        // Each flag turns on one optimization pass; the rest stay off for this example.
        const osbtk::sdk::Json optimized_osb = osbtk::osb_client::Optimize::optimize_osb(
            optimize_options
        );

        examples::print_field("osb",
                              static_cast<int>(optimized_osb.at("osb").string().size()));

        osbtk::osb_client::OptimizeOsuOptions osu_options;
        osu_options.text = examples::OSU;

        const osbtk::sdk::Json optimized_osu = osbtk::osb_client::Optimize::optimize_osu(
            osu_options
        );

        examples::print_field("osu",
                              static_cast<int>(optimized_osu.at("text").string().size()));

        // Plain export (no optimization) lives on IO.
        osbtk::osb_client::ExportOsbOptions export_osb;
        osbtk::osb_client::ExportSettings export_settings;
        export_settings.number_precision = 3;
        export_osb.export_settings = export_settings;

        const std::string exported_osb = osbtk::osb_client::IO::export_osb(
            examples::OSB,
            export_osb
        );

        examples::print_field("exportedOsb", static_cast<int>(exported_osb.size()));

        osbtk::osb_client::ExportStoryboardOptions export_storyboard;
        osbtk::osb_client::ExportSettings move_settings;
        move_settings.use_float_for_move = true;
        export_storyboard.export_settings = move_settings;

        const std::string exported_storyboard = osbtk::osb_client::IO::export_storyboard(
            export_storyboard
        );

        examples::print_field("exportedStoryboard",
                              static_cast<int>(exported_storyboard.size()));

        osbtk::osb_client::OptimizeStoryboardOptions storyboard_options;
        storyboard_options.storyboard_json = "{\"layers\":[]}";

        storyboard_options.options_json =
            "{\"deduplicate\":true,\"removeRedundant\":false,\"mergeAdjacent\":false,"
            "\"flattenLoops\":false,\"flattenTriggers\":false,\"deduplicateSprites\":false,"
            "\"sortSprites\":false}";

        // `optimizeStoryboard` optimizes a storyboard object and writes it as `.osb` text.
        const osbtk::sdk::Json optimized_storyboard =
            osbtk::osb_client::Optimize::optimize_storyboard(storyboard_options);

        examples::print_field("optimizedStoryboard",
                              static_cast<int>(optimized_storyboard.at("osb").string().size()));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
