// Runtime beatmap loading, mapset context queries and the Beatmap/ControlPoint clients.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        examples::TempDir temp("runtime-beatmaps");
        const std::string osu_path = temp.file("map.osu");
        examples::write_text(osu_path, examples::OSU);

        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto& generator = sb;
                osbtk::osb_client::Client client(lib);

                osbtk::osb_client::TextRequestOptions osu_text;
                osu_text.text = examples::OSU;
                const osbtk::sdk::Json loaded = generator.load_beatmap(osu_text);
                const auto loaded_file = examples::attempt("Generator.loadBeatmapFile", [&] {
                    osbtk::osb_client::PathOptions path;
                    path.path = osu_path;
                    return generator.load_beatmap_file(path);
                });
                const double beatmap_count = generator.beatmap_count();
                const osbtk::sdk::Json beatmaps = generator.beatmaps();
                osbtk::osb_client::BeatmapNameOptions name_options;
                name_options.name = "Normal";
                const bool selected = generator.select_beatmap(name_options);
                const osbtk::sdk::Beatmap beatmap = generator.get_beatmap(name_options);
                const osbtk::sdk::Beatmap active_beatmap = generator.beatmap();
                const osbtk::sdk::Json hit_objects = generator.hit_objects();
                const osbtk::sdk::Json control_points = generator.control_points();
                const osbtk::sdk::Json timing_points = generator.timing_points();
                osbtk::osb_client::TimingTickSpanOptions tick_options;
                tick_options.start_time = 0.0;
                tick_options.end_time = 2000.0;
                tick_options.snap_divisor = 4;
                const osbtk::sdk::Json timing_ticks = generator.timing_ticks(tick_options);
                const osbtk::sdk::Json timing_point_at =
                    generator.timing_point_at(osbtk::osb_client::TimeOptions{1000.0});
                const osbtk::sdk::Json control_point_at =
                    generator.control_point_at(osbtk::osb_client::TimeOptions{1000.0});

                const osbtk::sdk::Beatmap parsed = osbtk::osb_client::Parsing::parse_osu(osu_text);
                osbtk::osb_client::BeatmapModel model = parsed;
                osbtk::osb_client::BeatmapValueOptions value_options;
                value_options.beatmap = model;
                const osbtk::sdk::Beatmap beatmap_info = osbtk::osb_client::Beatmap::info(value_options);

                osbtk::osb_client::DifficultyRangeOptions difficulty;
                difficulty.difficulty = 5.0;
                difficulty.min = 4.0;
                difficulty.mid = 6.0;
                difficulty.max = 10.0;
                const double beatmap_difficulty = osbtk::osb_client::Beatmap::difficulty_range(difficulty);

                osbtk::osb_client::BeatmapTimeOptions time_options;
                time_options.beatmap = model;
                time_options.time = 1000.0;
                const double bpm_at = osbtk::osb_client::Beatmap::bpm_at(time_options);
                const double beat_duration_at = osbtk::osb_client::Beatmap::beat_duration_at(time_options);
                const osbtk::sdk::Json beatmap_control_point = osbtk::osb_client::Beatmap::control_point_at(time_options);
                const osbtk::sdk::Json beatmap_control_points = osbtk::osb_client::Beatmap::control_points(value_options);
                const osbtk::sdk::Json beatmap_timing_point = osbtk::osb_client::Beatmap::timing_point_at(time_options);
                const osbtk::sdk::Json beatmap_timing_points = osbtk::osb_client::Beatmap::timing_points(value_options);
                const osbtk::sdk::Json beatmap_hit_objects = osbtk::osb_client::Beatmap::hit_objects(value_options);
                const double hit_object_count = osbtk::osb_client::Beatmap::hit_object_count(value_options);
                osbtk::osb_client::TimingTickOptions beatmap_ticks_options;
                beatmap_ticks_options.beatmap = model;
                beatmap_ticks_options.start_time = 0.0;
                beatmap_ticks_options.end_time = 1000.0;
                beatmap_ticks_options.snap_divisor = 4;
                const osbtk::sdk::Json beatmap_ticks =
                    osbtk::osb_client::Beatmap::timing_ticks(beatmap_ticks_options);

                osbtk::osb_client::ControlPointValueOptions control_point_options;
                control_point_options.control_point = osbtk::osb_client::ControlPointModel(
                    parsed.timing_points.at(0));
                const double cp_bpm = osbtk::osb_client::ControlPoint::bpm(control_point_options);
                const bool cp_inherited = osbtk::osb_client::ControlPoint::is_inherited(control_point_options);

                examples::print_field("loaded", loaded.at("hitObjects").number());
                if (loaded_file.ok) {
                    examples::print_field("loadedFile", loaded_file.value.at("hitObjects").number());
                } else {
                    examples::print_field("loadedFile", "unavailable: " + loaded_file.error);
                }
                examples::print_field("beatmapCount", beatmap_count);
                examples::print_field("beatmaps", beatmaps.at("count").number());
                examples::print_field("selected", selected);
                examples::print_field("title", beatmap_info.title);
                examples::print_field("active", active_beatmap.version);
                examples::print_field("hitObjects",
                                      static_cast<int>(hit_objects.at("hitObjects").array().size()));
                examples::print_field("controlPoints",
                                      static_cast<int>(control_points.at("controlPoints").array().size()));
                examples::print_field("timingPoints",
                                      static_cast<int>(timing_points.at("timingPoints").array().size()));
                examples::print_field("timingTicks",
                                      static_cast<int>(timing_ticks.at("ticks").array().size()));
                examples::print_field(
                    "timingPointAt",
                    timing_point_at.at("time").number());
                examples::print_field(
                    "controlPointAt",
                    control_point_at.at("time").number());
                examples::print_field("difficulty", beatmap_difficulty);
                examples::print_field("bpmAt", bpm_at);
                examples::print_field("beatDurationAt", beat_duration_at);
                if (const auto* point = beatmap_control_point.find("controlPoint");
                    point != nullptr && !std::holds_alternative<std::nullptr_t>(point->value)) {
                    examples::print_field("cp", point->at("time").number());
                } else {
                    examples::print_field("cp", "null");
                }
                examples::print_field(
                    "cpCount",
                    static_cast<int>(beatmap_control_points.at("controlPoints").array().size()));
                examples::print_field("timingPoint", beatmap_timing_point.at("time").number());
                examples::print_field(
                    "timingPointCount",
                    static_cast<int>(beatmap_timing_points.at("timingPoints").array().size()));
                examples::print_field(
                    "beatmapHitObjects",
                    static_cast<int>(beatmap_hit_objects.at("hitObjects").array().size()));
                examples::print_field("hitObjectCount", hit_object_count);
                examples::print_field("ticks",
                                      static_cast<int>(beatmap_ticks.at("ticks").array().size()));
                examples::print_field("cpBpm", cp_bpm);
                examples::print_field("cpInherited", cp_inherited);
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
