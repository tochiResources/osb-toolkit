// Runtime timeline context: mapset assignment, difficulty selection,
// timeline-hosted scenes and world baking.
#include "../helpers.hpp"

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

        const osbtk::sdk::Beatmap easy =
            osbtk::osb_client::Parsing::parse_osu(easy_text);

        const osbtk::sdk::Beatmap hard =
            osbtk::osb_client::Parsing::parse_osu(hard_text);

        osbtk::osb_client::Mapset mapset;
        mapset.name = "demo-mapset";

        mapset.beatmaps = std::vector<osbtk::osb_client::BeatmapModel>{
            osbtk::osb_client::BeatmapModel(easy),
            osbtk::osb_client::BeatmapModel(hard),
        };

        osbtk::osb_client::TimelineContextModel timeline;
        timeline.name = "runtime-timeline";
        timeline.start_time = 0.0;
        timeline.end_time = 4000.0;
        timeline.mapsets = std::vector<osbtk::osb_client::Mapset>{mapset};
        timeline.active_mapset = "demo-mapset";
        timeline.active_difficulty = "Hard";

        osbtk::osb_client::TimelineContextAssignMapsetOptions assign_options;
        assign_options.timeline = timeline;
        assign_options.mapset = mapset;
        assign_options.select = true;

        // Assign a mapset to the timeline and select the difficulty its queries read.
        const osbtk::sdk::Json assigned =
            osbtk::osb_client::TimelineContext::assign_mapset(assign_options);

        const osbtk::sdk::Json selected =
            osbtk::osb_client::TimelineContext::select_difficulty(timeline, "Hard");

        const osbtk::sdk::Json active =
            osbtk::osb_client::TimelineContext::active_beatmap(timeline);

        osbtk::osb_client::TimelineContextTimeOptions info_options;
        info_options.timeline = timeline;
        info_options.time = 1000.0;

        const osbtk::sdk::Json info =
            osbtk::osb_client::TimelineContext::context_info(info_options);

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
        osbtk::osb_client::Scene scene;
        scene.scene2d = scene_model;
        timeline.scenes = std::vector<osbtk::osb_client::Scene>{scene};

        // Timelines host scenes, and worlds host timelines.
        const osbtk::sdk::Json with_scene =
            osbtk::osb_client::TimelineContext::add_scene(timeline, scene);

        osbtk::osb_client::WorldCreateOptions world_options;
        world_options.name = "timeline-world";
        osbtk::osb_client::World2d world_factory;
        osbtk::osb_client::World2d world = world_factory.create(world_options);
        osbtk::osb_client::World with_timeline = world.add_timeline(timeline);
        osbtk::osb_client::WorldTimeOptions time_options;
        time_options.time = 1000.0;
        const osbtk::sdk::Json active_timeline = with_timeline.active_timeline(time_options);
        osbtk::osb_client::BakeOptions bake_options;
        bake_options.start_time = 0.0;
        bake_options.end_time = 0.0;
        osbtk::osb_client::WorldGenerateOptions generate_options;
        generate_options.options = bake_options;

        // Generate the world, then reduce the generated commands.
        const osbtk::sdk::Json baked = with_timeline.generate(generate_options);
        (void)assigned;
        (void)selected;
        (void)with_scene;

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
            std::string(active_timeline.at("found").boolean() ? "found" : "missing") + " (" +
                (active_timeline.find("name") != nullptr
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
