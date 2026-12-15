// Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::osb_client::TextOptions osu_text;
        osu_text.text = examples::OSU;
        const osbtk::sdk::Beatmap beatmap = client.parsing.parse_osu(osu_text);

        examples::print_field("osu", client.diagnostics.diagnose_osu(osu_text));

        osbtk::osb_client::TextOptions osb_text;
        osb_text.text = examples::OSB;
        examples::print_field("osb", client.diagnostics.diagnose_osb(osb_text));

        osbtk::osb_client::DiagnoseBeatmapOptions beatmap_options;
        beatmap_options.beatmap = osbtk::osb_client::BeatmapModel(beatmap);
        examples::print_field("beatmap", client.diagnostics.diagnose_beatmap(beatmap_options));

        osbtk::osb_client::DiagnoseStoryboardOptions storyboard_options;
        examples::print_field("storyboard",
                              client.diagnostics.diagnose_storyboard(storyboard_options));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
