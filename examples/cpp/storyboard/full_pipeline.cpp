// Full storyboard pipeline: recreates the "Angelic layer (Kurubukko Remix)"
// storyboard by tochiii (https://osu.ppy.sh/users/3664366) for
// https://osu.ppy.sh/beatmapsets/2301567 using only the C++ SDK, then
// diagnoses it, optimizes/exports the `.osb`, parses the result and writes it
// to a temporary file.
#include "../shared/angelic/angelic.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::sdk::Json storyboard;
        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{examples::angelic::WIDTH,
                                          examples::angelic::HEIGHT},
            [&](osbtk::osb_client::Generator& generator) {
                storyboard = examples::angelic::build_angelic_layer(generator, lib);
            });

        const std::string storyboard_json = examples::json_text(storyboard);
        const osbtk::sdk::Json report = examples::raw_call(
            lib, "Diagnostics.diagnoseStoryboard",
            "{\"storyboard\":" + storyboard_json + "}");
        const osbtk::sdk::Json exported = examples::raw_call(
            lib, "Optimize.optimizeStoryboard",
            "{\"storyboard\":" + storyboard_json +
                ",\"options\":{},\"exportSettings\":{\"useFloatForTime\":false,"
                "\"numberPrecision\":4}}");
        const std::string exported_osb = exported.at("osb").string();

        osbtk::osb_client::TextRequestOptions osb_text;
        osb_text.text = exported_osb;
        const osbtk::sdk::Json parsed = osbtk::osb_client::Parsing::parse_osb(osb_text);

        examples::TempDir temp("full-pipeline");
        const std::string output_path = temp.file("2301567.osb");
        examples::write_text(output_path, exported_osb);

        int sprites = 0;
        for (const auto& layer : storyboard.at("layers").array()) {
            sprites += static_cast<int>(layer.at("sprites").array().size());
        }
        examples::print_field(
            "layers", static_cast<int>(storyboard.at("layers").array().size()));
        examples::print_field("sprites", sprites);
        examples::print_field("parsedSprites", parsed.at("spriteCount").number());
        examples::print_field("diagnosticsErrors", report.at("errorCount").number());
        examples::print_field("diagnosticsWarnings", report.at("warningCount").number());
        examples::print_field("commandsBefore",
                              exported.at("stats").at("commandsBefore").number());
        examples::print_field("commandsAfter",
                              exported.at("stats").at("commandsAfter").number());
        examples::print_field(
            "bytes", static_cast<double>(std::filesystem::file_size(output_path)));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
