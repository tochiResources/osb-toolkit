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
// OSBTK_BENCH_VERSION_CALLS (default 10,000) set the timing. Prints one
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

#include "../shared/helpers.hpp"

namespace {

int setting(const char* name, int fallback) {
    const char* value = std::getenv(name);
    return value != nullptr && *value != '\0' ? std::atoi(value) : fallback;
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
        time = std::chrono::duration<double, std::milli>(std::chrono::steady_clock::now() - start).count();
    }
    std::sort(times.begin(), times.end());
    return times[runs / 2];
}

}  // namespace

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        const std::string osb = storyboard();

        osbtk::osb_client::TextRequestOptions text_options;
        text_options.text = osb;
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
        const double parse_ms = median([&] { osbtk::osb_client::Parsing::parse_osb(text_options); });
        const double diagnose_ms = median([&] { osbtk::osb_client::Diagnostics::diagnose_osb(text_options); });
        const double optimize_ms = median([&] { osbtk::osb_client::Optimize::optimize_osb(optimize_options); });

        // The export starts from the parsed model, the way a script that builds
        // or edits a storyboard ends: model -> .osb text -> file. The model stays
        // the JSON the engine returned, since the C++ JSON type has no writer.
        const std::string model =
            lib.exec("{\"op\":\"Parsing.parseStoryboard\",\"text\":" + osbtk::sdk::detail::quote(osb) + "}");
        const std::string export_request = "{\"storyboard\":" + model + "}";
        osbtk::osb_client::IoWriteTextOptions write_options;
        write_options.path = (std::filesystem::temp_directory_path() / "osbtk-bench-cpp.osb").string();
        const double export_ms = median([&] {
            write_options.content = examples::raw_call(lib, "IO.exportStoryboard", export_request).at("value").string();
            osbtk::osb_client::IO::write_string(write_options);
        });
        std::filesystem::remove(write_options.path);

        std::printf(
            "BENCH {\"sdk\":\"cpp\",\"versionUs\":%.2f,\"parseOsbMs\":%.1f,\"diagnoseOsbMs\":%.1f,"
            "\"optimizeOsbMs\":%.1f,\"exportOsbMs\":%.1f}\n",
            version_ms * 1000 / version_calls, parse_ms, diagnose_ms, optimize_ms, export_ms);
        return 0;
    } catch (const std::exception& error) {
        std::fprintf(stderr, "%s\n", error.what());
        return 1;
    }
}
