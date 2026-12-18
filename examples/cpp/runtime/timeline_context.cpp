// Runtime timeline context: mapset assignment, difficulty selection,
// timeline-hosted scenes and world baking.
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
            "{\"name\":\"runtime-timeline\",\"startTime\":0,\"endTime\":4000}");
        timeline = examples::raw_call(
            lib, "TimelineContext.assignMapset",
            "{\"timeline\":" + examples::json_text(timeline) +
                ",\"mapset\":{\"name\":\"demo-mapset\",\"beatmaps\":[" +
                examples::json_text(easy) + "," + examples::json_text(hard) +
                "]},\"select\":true}");
        timeline = examples::raw_call(
            lib, "TimelineContext.selectDifficulty",
            "{\"timeline\":" + examples::json_text(timeline) +
                ",\"difficulty\":\"Hard\"}");
        const osbtk::sdk::Json active = examples::raw_call(
            lib, "TimelineContext.activeBeatmap",
            "{\"timeline\":" + examples::json_text(timeline) + "}");
        const osbtk::sdk::Json info = examples::raw_call(
            lib, "TimelineContext.contextInfo",
            "{\"timeline\":" + examples::json_text(timeline) + ",\"time\":1000}");

        osbtk::osb_client::Scene2d scene_factory;
        osbtk::osb_client::Layer2dSpriteCreateOptions sprite_options;
        sprite_options.texture_path = "sb/dot.png";
        sprite_options.name = "dot";
        sprite_options.origin = osbtk::sdk::OsbOrigin::Centre;
        const osbtk::osb_client::Sprite2d sprite =
            scene_factory.get_layer2d("main").create_sprite(sprite_options);
        osbtk::osb_client::Scene2dModel scene_model;
        scene_model.name = "timeline-scene";
        osbtk::osb_client::Node2dModel sprite_node;
        osbtk::osb_client::Sprite2dModel sprite_leaf;
        sprite_leaf.texture_path = "sb/dot.png";
        sprite_leaf.origin = osbtk::sdk::OsbOrigin::Centre;
        sprite_node.sprite = sprite_leaf;
        osbtk::osb_client::Node2dModel scene_root;
        scene_root.children = std::vector<osbtk::osb_client::Node2dModel>{sprite_node};
        scene_model.root = scene_root;
        const std::string scene_json = osbtk::osb_client::json(scene_model);
        timeline = examples::raw_call(
            lib, "TimelineContext.addScene",
            "{\"timeline\":" + examples::json_text(timeline) +
                ",\"scene\":{\"scene2d\":" + scene_json + "}}");
        (void)sprite;

        osbtk::sdk::Json world = examples::raw_call(
            lib, "World2d.create", "{\"name\":\"timeline-world\"}");
        world = examples::raw_call(
            lib, "World.addTimeline",
            "{\"world\":" + examples::json_text(world) +
                ",\"timeline\":" + examples::json_text(timeline) + "}");
        const osbtk::sdk::Json active_timeline = examples::raw_call(
            lib, "World.activeTimeline",
            "{\"world\":" + examples::json_text(world) + ",\"time\":1000}");
        const osbtk::sdk::Json baked = examples::raw_call(
            lib, "World.generate",
            "{\"world\":" + examples::json_text(world) +
                ",\"options\":{\"startTime\":0,\"endTime\":0}}");

        int sprites = 0;
        for (const auto& layer : baked.at("layers").array()) {
            sprites += static_cast<int>(layer.at("sprites").array().size());
        }
        examples::print_field("timeline", info.at("name").string());
        examples::print_field("mapset", info.at("activeMapset").string());
        examples::print_field("difficulty", info.at("activeDifficulty").string());
        examples::print_field(
            "activeBeatmap",
            active.find("beatmap") != nullptr ? active.at("beatmap").at("version").string() : "");
        examples::print_field("bpm", info.at("bpm").number());
        examples::print_field(
            "activeTimeline",
            std::string(active_timeline.at("found").boolean() ? "found" : "missing") +
                " (" + (active_timeline.find("name") != nullptr
                            ? active_timeline.at("name").string()
                            : "") +
                ")");
        examples::print_field("sprites", sprites);
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
