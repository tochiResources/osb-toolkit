// Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::osb_client::TextRequestOptions osu_text;
        osu_text.text = examples::OSU;
        const osbtk::sdk::Beatmap beatmap = osbtk::osb_client::Parsing::parse_osu(osu_text);

        // Diagnostics check text or parsed objects and return warnings and errors, such as missing
        // files or commands that never show.
        examples::print_field("osu", osbtk::osb_client::Diagnostics::diagnose_osu(osu_text));

        osbtk::osb_client::TextRequestOptions osb_text;
        osb_text.text = examples::OSB;
        examples::print_field("osb", osbtk::osb_client::Diagnostics::diagnose_osb(osb_text));

        osbtk::osb_client::DiagnoseBeatmapOptions beatmap_options;
        beatmap_options.beatmap = osbtk::osb_client::BeatmapModel(beatmap);

        examples::print_field(
            "beatmap",
            osbtk::osb_client::Diagnostics::diagnose_beatmap(beatmap_options)
        );

        osbtk::osb_client::DiagnoseStoryboardOptions storyboard_options;

        examples::print_field("storyboard",
                              osbtk::osb_client::Diagnostics::diagnose_storyboard(
                                  storyboard_options
                              ));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
