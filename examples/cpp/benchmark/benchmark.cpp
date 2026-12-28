// Benchmark: per-call transport cost and four storyboard-sized native operations.
//
// Times Engine::version (the smallest call: what crossing into the native
// library and decoding the result costs) and Parsing::parse_osb,
// Diagnostics::diagnose_osb, Optimize::optimize_osb and the export (the parsed
// storyboard model back to `.osb` text with IO.exportStoryboard, then written
// to a file) on one storyboard: the
// `.osb` file at OSBTK_BENCH_OSB, or a generated one of OSBTK_BENCH_SPRITES
// sprites (default 4,000) with OSBTK_BENCH_COMMANDS commands each (default 24).
// OSBTK_BENCH_RUNS (default 7), OSBTK_BENCH_WARMUPS (default 1) and
// OSBTK_BENCH_VERSION_CALLS (default 10,000) set the timing.
// `OSBTK_BENCH_PIPELINE=1` builds the export model with the Angelic Layer
// pipeline instead of parsing the fixture, and `OSBTK_BENCH_OPTIMIZE=1` also
// times the optimization passes. Prints one
// `BENCH {json}` line; `yarn bench` runs every SDK's benchmark over several
// scenarios and tabulates them.
//
// Run from the repository root:
//   .\examples\cpp\build.ps1 benchmark/benchmark
#include <algorithm>
#include <chrono>
#include <cstdio>
#include <filesystem>
#include <functional>

#include "../helpers.hpp"
#include "../storyboard/angelic/angelic.hpp"

namespace {
int setting(const char* name, int fallback) {
    const char* value = std::getenv(name);
    return value != nullptr && *value != '\0' ? std::atoi(value) : fallback;
}

double positive_setting(const char* name, double fallback) {
    const char* value = std::getenv(name);
    if (value == nullptr || *value == '\0') return fallback;
    const double parsed = std::atof(value);
    return parsed > 0 ? parsed : fallback;
}

bool flag_enabled(const char* name) {
    const char* value = std::getenv(name);
    return value != nullptr && std::string(value) == "1";
}

const int runs = std::max(1, setting("OSBTK_BENCH_RUNS", 7));
const int warmups = setting("OSBTK_BENCH_WARMUPS", 1);
const int version_calls = setting("OSBTK_BENCH_VERSION_CALLS", 10000);

// The benchmark storyboard: the OSBTK_BENCH_OSB file, or the generated one every
// SDK's benchmark builds the same way.
std::string storyboard() {
    if (const char* path = std::getenv("OSBTK_BENCH_OSB"); path != nullptr && *path != '\0') {
        std::ifstream file(path, std::ios::binary);
        std::ostringstream text;
        text << file.rdbuf();
        return text.str();
    }

    const int sprites = setting("OSBTK_BENCH_SPRITES", 4000);
    const int commands = setting("OSBTK_BENCH_COMMANDS", 24);
    std::ostringstream osb;
    osb << "[Events]\n";

    for (int i = 0; i < sprites; ++i) {
        osb << "Sprite,Foreground,Centre,\"sb/p" << i % 50 << ".png\",320,240\n";

        for (int k = 0; k < commands; ++k) {
            const int c = k / 2;
            const int s = i * 10 + c * 500;

            if (k % 2 == 0) {
                osb << " F,0," << s << ',' << s + 500 << ",0,1\n";
            } else {
                osb << " M,1," << s << ',' << s + 500 << ',' << c << ',' << c * 2 << ',' << c + 10 << ','
                    << c * 3 << '\n';
            }
        }
    }

    return osb.str();
}

// The median of `runs` timed runs after the warm-ups, in milliseconds.
double median(const std::function<void()>& action) {
    for (int i = 0; i < warmups; ++i) action();
    std::vector<double> times(static_cast<std::size_t>(runs));

    for (double& time : times) {
        const auto start = std::chrono::steady_clock::now();
        action();

        time = std::chrono::duration<double, std::milli>(
            std::chrono::steady_clock::now() - start
        ).count();
    }

    std::sort(times.begin(), times.end());
    return times[runs / 2];
}

struct OptimizeProfile {
    const char* id;
    const char* options;
};

const OptimizeProfile OPTIMIZE_PROFILES[] = {
    {"removeRedundant", "{\"removeRedundant\":true}"},
    {"deduplicate", "{\"deduplicate\":true}"},
    {"mergeAdjacent", "{\"mergeAdjacent\":true}"},
    {"deduplicateSprites", "{\"deduplicateSprites\":true}"},
    {"removeInvisibleSprites", "{\"removeInvisibleSprites\":true}"},
    {"flattenLoops", "{\"flattenLoops\":true}"},
    {"flattenTriggers", "{\"flattenTriggers\":true}"},
    {"splitThreshold", "{\"splitThreshold\":1000}"},
    {"sortSprites", "{\"sortSprites\":true}"},
    {"all",
     "{\"removeRedundant\":true,\"deduplicate\":true,\"mergeAdjacent\":true,"
     "\"deduplicateSprites\":true,\"removeInvisibleSprites\":true,"
     "\"sortSprites\":true}"},
};

std::string optimization_profiles(const examples::Library& lib, const std::string& osb) {
    const unsigned long long bytes_before = static_cast<unsigned long long>(osb.size());
    osbtk::sdk::Optimize optimizer(lib);
    std::string json = "[";
    bool first = true;

    for (const OptimizeProfile& profile : OPTIMIZE_PROFILES) {
        osbtk::sdk::Json result;

        const double ms = median([&] {
            result = optimizer.optimize_osb_with_options(osb, profile.options);
        });

        if (!first) json += ',';
        first = false;
        const osbtk::sdk::Json& stats = result.at("stats");

        const long long commands_before =
            std::llround(stats.at("commandsBefore").number());

        const long long commands_after = std::llround(stats.at("commandsAfter").number());

        const unsigned long long bytes_after =
            static_cast<unsigned long long>(result.at("osb").string().size());

        char entry[512];

        std::snprintf(entry, sizeof(entry),
                      "{\"id\":\"%s\",\"ms\":%.1f,\"commandsBefore\":%lld,"
                      "\"commandsAfter\":%lld,\"bytesBefore\":%llu,\"bytesAfter\":%llu}",
                      profile.id, ms, commands_before, commands_after, bytes_before,
                      bytes_after);

        json += entry;
    }

    json += "]";
    return json;
}

std::string io_benchmarks(const std::string& osb) {
    const std::string native_path =
        (std::filesystem::temp_directory_path() / "osbtk-bench-io-cpp.osb").string();

    osbtk::filesystem_context() = "native";

    const double native_write = median([&] {
        osbtk::osb_client::IO::write_string(native_path, osb);
    });

    const double native_read = median([&] {
        const std::string text = osbtk::osb_client::IO::read_string(native_path);
        if (text.size() != osb.size()) throw std::runtime_error("IO read length mismatch");
    });

    std::error_code ignored;
    std::filesystem::remove(native_path, ignored);

    const std::string memory_path = "/osbtk-bench-io.osb";
    osbtk::filesystem_context() = "memory";

    const double memory_write = median([&] {
        osbtk::osb_client::IO::write_string(memory_path, osb);
    });

    const double memory_read = median([&] {
        const std::string text = osbtk::osb_client::IO::read_string(memory_path);
        if (text.size() != osb.size()) throw std::runtime_error("IO read length mismatch");
    });

    try {
        osbtk::osb_client::IO::remove_file(memory_path);
    } catch (...) {
        // The in-memory filesystem disappears with the process.
    }

    osbtk::filesystem_context() = "native";
    char buffer[256];

    std::snprintf(buffer, sizeof(buffer),
                  ",\"io\":{\"native\":{\"writeMs\":%.1f,\"readMs\":%.1f},"
                  "\"memory\":{\"writeMs\":%.1f,\"readMs\":%.1f}}",
                  native_write, native_read, memory_write, memory_read);

    return buffer;
}

}  // namespace

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        const std::string osb = storyboard();

        osbtk::osb_client::TextRequestOptions text_options;
        text_options.text = osb;
        osbtk::osb_client::ParseStoryboardOptions storyboard_options;
        storyboard_options.text = osb;
        osbtk::osb_client::OptimizeRequestOptions optimize_options;
        optimize_options.text = osb;
        optimize_options.deduplicate = true;
        optimize_options.remove_redundant = false;
        optimize_options.merge_adjacent = false;
        optimize_options.flatten_loops = false;
        optimize_options.flatten_triggers = false;
        optimize_options.deduplicate_sprites = false;
        optimize_options.sort_sprites = false;

        const double version_ms = median([] {
            for (int i = 0; i < version_calls; ++i) osbtk::osb_client::Engine::version();
        });

        const double parse_ms = median(
            [&] { osbtk::osb_client::Parsing::parse_osb(text_options); }
        );

        const double diagnose_ms = median(
            [&] { osbtk::osb_client::Diagnostics::diagnose_osb(text_options); }
        );

        const double optimize_ms = median(
            [&] { osbtk::osb_client::Optimize::optimize_osb(optimize_options); }
        );

        // The export starts from the storyboard model, the way a script that
        // builds or edits a storyboard ends: model -> .osb text -> file. The
        // Angelic Layer scenario can build that model through the pipeline instead
        // of parsing the fixture text.
        std::string model;

        if (flag_enabled("OSBTK_BENCH_PIPELINE")) {
            osbtk::sdk::Json pipeline_model;
            const std::string asset_root = examples::persistent_temp_directory("angelic-layer");

            osbtk::osb_client::create_storyboard(
                lib,
                osbtk::sdk::StoryboardOptions{
                    osbtk::osb_client::StoryboardField::WidthWidescreen,
                    osbtk::osb_client::StoryboardField::Height},

                [&](osbtk::osb_client::Generator& generator) {
                    pipeline_model = examples::angelic::build_angelic_layer(
                        generator, asset_root);
                });

            model = osbtk::osb_client::detail::encode_json(pipeline_model);
        } else {
            const osbtk::sdk::Json parsed =
                osbtk::osb_client::Parsing::parse_storyboard(storyboard_options);

            model = osbtk::osb_client::detail::encode_json(parsed);
        }

        osbtk::osb_client::IoWriteTextOptions write_options;

        write_options.path = (
            std::filesystem::temp_directory_path() / "osbtk-bench-cpp.osb"
        ).string();

        const double export_ms = median([&] {
            const osbtk::sdk::Json exported =
                osbtk::osb_client::Optimize::optimize_storyboard(model, "{}");

            write_options.content = exported.at("osb").string();
            osbtk::osb_client::IO::write_string(write_options);
        });

        std::filesystem::remove(write_options.path);

        const std::string video_output =
            (std::filesystem::temp_directory_path() / "osbtk-bench-video-cpp.mp4").string();

        std::string resource_dir = std::filesystem::current_path().string();

        if (
            const char* source = std::getenv(
                "OSBTK_BENCH_OSB"
            ); source != nullptr && *source != '\0'
        ) {
            const std::filesystem::path source_path = std::filesystem::absolute(source);
            if (source_path.has_parent_path()) resource_dir = source_path.parent_path().string();
        }

        const int video_width = static_cast<int>(
            std::max(1.0, std::round(positive_setting("OSBTK_BENCH_VIDEO_WIDTH", 320.0)))
        );

        const int video_height = static_cast<int>(
            std::max(1.0, std::round(positive_setting("OSBTK_BENCH_VIDEO_HEIGHT", 180.0)))
        );

        const double video_fps = positive_setting("OSBTK_BENCH_VIDEO_FPS", 24.0);
        const double video_seconds = positive_setting("OSBTK_BENCH_VIDEO_SECONDS", 0.0);
        osbtk::osb_client::BeatmapModel beatmap;
        bool has_beatmap = false;
        double preview_seconds = 0.0;

        if (
            const char* path = std::getenv("OSBTK_BENCH_BEATMAP"); path != nullptr && *path != '\0'
        ) {
            std::ifstream file(path, std::ios::binary);
            std::ostringstream beatmap_text;
            beatmap_text << file.rdbuf();

            const osbtk::sdk::Beatmap parsed =
                osbtk::osb_client::Parsing::parse_osu(beatmap_text.str());

            beatmap = osbtk::osb_client::BeatmapModel(parsed);
            has_beatmap = true;

            if (beatmap.preview_time && *beatmap.preview_time >= 0) {
                preview_seconds = *beatmap.preview_time / 1000.0;
            }
        }

        osbtk::osb_client::StoryboardVideoOptions video_options;
        video_options.text = osb;
        video_options.resource_dir = resource_dir;
        video_options.output = video_output;
        video_options.width = video_width;
        video_options.height = video_height;
        video_options.fps = video_fps;
        if (has_beatmap) video_options.beatmap = beatmap;
        if (video_seconds > 0) video_options.end = preview_seconds + video_seconds;
        video_options.crf = 40;
        video_options.preset = osbtk::sdk::VideoPreset::Ultrafast;
        double video_duration = 0.0;

        const double video_ms = median([&] {
            const osbtk::sdk::Json info =
                osbtk::osb_client::Media::export_storyboard_video(video_options);

            video_duration = info.at("duration").number();
        });

        std::filesystem::remove(video_output);

        const int video_frames = std::max(
            1,
            static_cast<int>(std::llround(video_duration * video_fps))
        );

        char video_buffer[200];

        std::snprintf(
            video_buffer, sizeof(video_buffer),
            ",\"videoExportMs\":%.1f,\"videoFrames\":%d,\"videoSeconds\":%.3f", video_ms,
            video_frames, video_duration);

        const std::string video_json = video_buffer;

        std::string optimization_json;

        if (flag_enabled("OSBTK_BENCH_OPTIMIZE")) {
            optimization_json =
                ",\"optimization\":" + optimization_profiles(lib, osb);
        }

        const std::string io_json = io_benchmarks(osb);

        std::printf(
            "BENCH {\"sdk\":\"cpp\",\"versionUs\":%.2f,\"parseOsbMs\":%.1f,\"diagnoseOsbMs\":%.1f,"
            "\"optimizeOsbMs\":%.1f,\"exportOsbMs\":%.1f%s%s%s}\n",
            version_ms * 1000 / version_calls, parse_ms, diagnose_ms, optimize_ms, export_ms,
            video_json.c_str(), optimization_json.c_str(), io_json.c_str());

        return 0;
    } catch (const std::exception& error) {
        std::fprintf(stderr, "%s\n", error.what());
        return 1;
    }
}
