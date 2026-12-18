// End-to-end storyboard pipeline: beatmap parsing -> timeline context ->
// scene graph -> world bake -> diagnostics -> optimized `.osb` export ->
// parser round-trip -> host file output.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        std::string easy_text = examples::OSU;
        const auto version = easy_text.find("Version:Normal");
        if (version != std::string::npos) easy_text.replace(version, 14, "Version:Easy");
        std::string hard_text = examples::OSU;
        for (const auto& [from, to] : std::vector<std::pair<std::string, std::string>>{
                 {"Version:Normal", "Version:Hard"}, {"0,500,4", "0,400,4"}}) {
            const auto position = hard_text.find(from);
            if (position != std::string::npos) hard_text.replace(position, from.size(), to);
        }
        const osbtk::sdk::Json easy = examples::raw_call(
            lib, "Parsing.parseOsu",
            "{\"text\":" + osbtk::sdk::detail::quote(easy_text) + "}");
        const osbtk::sdk::Json hard = examples::raw_call(
            lib, "Parsing.parseOsu",
            "{\"text\":" + osbtk::sdk::detail::quote(hard_text) + "}");

        osbtk::sdk::Json timeline = examples::raw_call(
            lib, "TimelineContext.create",
            "{\"name\":\"full-pipeline\",\"startTime\":0,\"endTime\":1000}");
        timeline = examples::raw_call(
            lib, "TimelineContext.assignMapset",
            "{\"timeline\":" + examples::json_text(timeline) +
                ",\"mapset\":{\"name\":\"pipeline-mapset\",\"beatmaps\":[" +
                examples::json_text(easy) + "," + examples::json_text(hard) +
                "]},\"select\":true}");
        timeline = examples::raw_call(
            lib, "TimelineContext.selectDifficulty",
            "{\"timeline\":" + examples::json_text(timeline) +
                ",\"difficulty\":\"Hard\"}");
        const osbtk::sdk::Json active_beatmap = examples::raw_call(
            lib, "TimelineContext.activeBeatmap",
            "{\"timeline\":" + examples::json_text(timeline) + "}");
        const osbtk::sdk::Json info = examples::raw_call(
            lib, "TimelineContext.contextInfo",
            "{\"timeline\":" + examples::json_text(timeline) + ",\"time\":500}");

        // Build the scene root with its children, then wrap it as a 2D scene.
        const osbtk::sdk::Json root = examples::raw_call(
            lib, "Object2d.addChildren",
            R"({"object":{"name":"root","layer":"Foreground"},"children":[)"
            R"({"name":"backdrop","sprite":{"texturePath":"sb/bg.png","origin":"Centre"},)"
            R"("transform":{"position":{"keys":[{"time":0,"value":[427,240]},{"time":1000,"value":[427,230]}]},)"
            R"("scale":{"keys":[{"time":0,"value":[1.05,1.05]},{"time":1000,"value":[1,1]}]},)"
            R"("opacity":{"keys":[{"time":0,"value":[1]}]}}},)"
            R"({"name":"title","sprite":{"texturePath":"sb/title.png","origin":"Centre"},)"
            R"("transform":{"position":{"keys":[{"time":0,"value":[427,220]}]},)"
            R"("opacity":{"keys":[{"time":0,"value":[0]},{"time":500,"value":[1]}]}}}]})");
        timeline = examples::raw_call(
            lib, "TimelineContext.addScene",
            "{\"timeline\":" + examples::json_text(timeline) +
                ",\"scene\":{\"scene2d\":{\"root\":" + examples::json_text(root) + "}}}");

        osbtk::sdk::Json world = examples::raw_call(
            lib, "World2d.create", "{\"name\":\"pipeline-world\"}");
        world = examples::raw_call(
            lib, "World.addTimeline",
            "{\"world\":" + examples::json_text(world) +
                ",\"timeline\":" + examples::json_text(timeline) + "}");
        const osbtk::sdk::Json storyboard = examples::raw_call(
            lib, "World.generate",
            "{\"world\":" + examples::json_text(world) +
                ",\"options\":{\"startTime\":0,\"endTime\":1000}}");
        const osbtk::sdk::Json report = examples::raw_call(
            lib, "Diagnostics.diagnoseStoryboard",
            "{\"storyboard\":" + examples::json_text(storyboard) + "}");
        const osbtk::sdk::Json exported = examples::raw_call(
            lib, "Optimize.optimizeStoryboard",
            "{\"storyboard\":" + examples::json_text(storyboard) +
                ",\"options\":{},\"exportSettings\":{\"useFloatForTime\":false,"
                "\"numberPrecision\":3}}");
        const std::string exported_osb = exported.at("osb").string();
        osbtk::osb_client::TextRequestOptions osb_text;
        osb_text.text = exported_osb;
        const osbtk::sdk::Json parsed = osbtk::osb_client::Parsing::parse_osb(osb_text);

        examples::TempDir temp("full-pipeline");
        const std::string output_path = temp.file("full-pipeline.osb");
        examples::write_text(output_path, exported_osb);

        int sprites = 0;
        for (const auto& layer : storyboard.at("layers").array()) {
            sprites += static_cast<int>(layer.at("sprites").array().size());
        }
        examples::print_field("difficulty", info.at("activeDifficulty").string());
        examples::print_field(
            "activeBeatmap",
            active_beatmap.find("beatmap") != nullptr
                ? active_beatmap.at("beatmap").at("version").string()
                : "");
        examples::print_field("bpm", info.at("bpm").number());
        examples::print_field(
            "layers", static_cast<int>(storyboard.at("layers").array().size()));
        examples::print_field("sprites", sprites);
        examples::print_field("parsedSprites", parsed.at("spriteCount").number());
        examples::print_field("diagnosticsErrors", report.at("errorCount").number());
        examples::print_field("diagnosticsWarnings", report.at("warningCount").number());
        examples::print_field("commandsBefore", exported.at("stats").at("commandsBefore").number());
        examples::print_field("commandsAfter", exported.at("stats").at("commandsAfter").number());
        examples::print_field("bytes", static_cast<double>(std::filesystem::file_size(output_path)));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
