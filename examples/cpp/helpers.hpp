#pragma once
// Shared fixtures, native-library discovery and host helpers for the C++ SDK
// examples. The examples compile against the header-only bindings in
// packages/cpp and load target/*/osb_native at runtime.

#include <algorithm>
#include <cmath>
#include <cstdint>
#include <cstdlib>
#include <filesystem>
#include <fstream>
#include <iostream>
#include <optional>
#include <sstream>
#include <stdexcept>
#include <string>
#include <type_traits>
#include <utility>
#include <vector>

#include "osbtk_osb_client.hpp"

namespace examples {
namespace fs = std::filesystem;
using osbtk::Library;
using osbtk::sdk::Box2;
using osbtk::sdk::Color4;
using osbtk::sdk::Json;
using osbtk::sdk::Vector2;
using osbtk::sdk::Vector3;

inline const char* OSU = R"(osu file format v14

[General]
AudioFilename: audio/song.mp3
Mode: 0

[Metadata]
Title:TypeScript Examples
Artist:osbTK
Creator:T0chi
Version:Normal

[TimingPoints]
0,500,4,2,1,100,1,0
2000,-50,4,2,1,100,0,0

[HitObjects]
256,192,1000,1,0
)";

inline const char* OSB = R"([Events]
Sprite,Foreground,Centre,"sb/dot.png",320,240
 F,0,0,1000,0,1
 M,0,0,1000,320,240,420,240
)";

inline Color4 rgb() { return Color4::from_rgb(1.0, 0.5, 0.25); }

inline const std::vector<double>& identity_matrix_values() {
    static const std::vector<double> values = {
        1, 0, 0, 0,
        0, 1, 0, 0,
        0, 0, 1, 0,
        0, 0, 0, 1,
    };

    return values;
}

inline osbtk::osb_client::ProjectionContext camera_context() {
    osbtk::osb_client::ProjectionContext context;
    context.wvp = osbtk::osb_client::Matrix4::identity();
    context.camera.view_projection = osbtk::osb_client::Matrix4::identity();
    context.camera.aspect_ratio = 1.0;
    context.camera.focus_distance = 1.0;
    context.camera.resolution_scale = 1.0;
    context.camera.near_clip = 0.0;
    context.camera.near_fade = 0.0;
    context.camera.far_fade = 100.0;
    context.camera.far_clip = 100.0;
    context.camera.dof_focus = 0.0;
    context.camera.dof_range = 0.0;
    context.camera.dof_max_blur = 0.0;
    context.sprite_scale = Vector2::One;
    context.world_scale = Vector3::One;
    context.rotation_xyz = Vector3::Zero;
    context.w = 1.0;
    return context;
}

/// Locates the repository's showcase storyboard mapset directory.
inline std::string mapset_directory() {
    fs::path directory = fs::current_path();

    for (int depth = 0; depth < 8; ++depth) {
        const fs::path candidate = directory / "fixtures" / "storyboards" / "2301567";

        if (fs::exists(candidate) && fs::is_directory(candidate)) {
            return candidate.string();
        }

        if (!directory.has_parent_path()) {
            break;
        }

        directory = directory.parent_path();
    }

    throw std::runtime_error(
        "storyboard fixture fixtures/storyboards/2301567 not found (run from the repository root)");
}

/// Resolves a path relative to the showcase storyboard mapset directory.
inline std::string mapset_file(const std::string& relative) {
    return (fs::path(mapset_directory()) / relative).string();
}

inline std::string find_library() {
    if (const char* configured = std::getenv("OSBTK_NATIVE_LIB")) {
        if (configured[0] != '\0' && fs::exists(configured)) {
            return configured;
        }
    }

    fs::path directory = fs::current_path();

    for (int depth = 0; depth < 8; ++depth) {
        for (const char* name : {"osb_native.dll", "libosb_native.so", "libosb_native.dylib"}) {
            for (const char* profile : {"debug", "release"}) {
                fs::path candidate = directory / "target" / profile / name;

                if (fs::exists(candidate)) {
                    return candidate.string();
                }
            }
        }

        if (!directory.has_parent_path()) {
            break;
        }

        directory = directory.parent_path();
    }

    throw std::runtime_error(
        "osb_native library not found (run from the repository root or set OSBTK_NATIVE_LIB)");
}

template <typename T>
struct AttemptResult {
    bool ok = false;
    T value{};
    std::string error;
};

/// Captures host/runtime failures so file-backed examples can report
/// `unavailable` instead of aborting, mirroring the TypeScript helper.
template <typename Fn>
auto attempt(const std::string& label, Fn&& run) -> AttemptResult<std::invoke_result_t<Fn>> {
    using Value = std::invoke_result_t<Fn>;

    try {
        return AttemptResult<Value>{true, run(), {}};
    } catch (const std::exception& error) {
        return AttemptResult<Value>{false, Value{}, label + ": " + error.what()};
    }
}

inline void print_field(const std::string& label, const std::string& value) {
    std::cout << label << ": " << value << "\n";
}

inline void print_field(const std::string& label, const char* value) {
    std::cout << label << ": " << value << "\n";
}

inline void print_field(const std::string& label, double value) {
    std::cout << label << ": " << value << "\n";
}

inline void print_field(const std::string& label, int value) {
    std::cout << label << ": " << value << "\n";
}

inline void print_field(const std::string& label, bool value) {
    std::cout << label << ": " << (value ? "true" : "false") << "\n";
}

inline void print_field(const std::string& label, const Json& value) {
    std::cout << label << ": " << osbtk::osb_client::detail::encode_json(value) << "\n";
}

inline void print_field(const std::string& label, Vector2 value) {
    std::cout << label << ": {\"x\":" << value.x << ",\"y\":" << value.y << "}\n";
}

inline void print_field(const std::string& label, Color4 value) {
    std::cout << label << ": {\"r\":" << value.r << ",\"g\":" << value.g
              << ",\"b\":" << value.b << ",\"a\":" << value.a << "}\n";
}

struct TempDir {
    fs::path path;

    explicit TempDir(const std::string& name) {
        path = fs::temp_directory_path() / ("osbtk-cpp-" + name);
        std::error_code error;
        fs::remove_all(path, error);
        fs::create_directories(path);
    }

    ~TempDir() {
        std::error_code error;
        fs::remove_all(path, error);
    }

    std::string file(const std::string& name) const { return (path / name).string(); }
};

/// Creates and resets a temporary directory that outlives the example (used
/// for generated runtime assets whose relative paths are kept in output).
inline std::string persistent_temp_directory(const std::string& name) {
    const fs::path path = fs::temp_directory_path() / ("osbtk-cpp-" + name);
    std::error_code error;
    fs::remove_all(path, error);
    fs::create_directories(path);
    return path.string();
}

inline void write_text(const fs::path& path, const std::string& text) {
    fs::create_directories(path.parent_path());
    std::ofstream stream(path, std::ios::binary);

    if (!stream) {
        throw std::runtime_error("cannot write " + path.string());
    }

    stream << text;
}

inline void write_bytes(const fs::path& path, const std::vector<std::uint8_t>& bytes) {
    fs::create_directories(path.parent_path());
    std::ofstream stream(path, std::ios::binary);

    if (!stream) {
        throw std::runtime_error("cannot write " + path.string());
    }

    stream.write(reinterpret_cast<const char*>(bytes.data()),
                 static_cast<std::streamsize>(bytes.size()));
}

/// Writes a short mono 440 Hz WAV file for audio examples.
inline void write_wav(const fs::path& path) {
    const std::uint32_t sample_rate = 8000;
    const std::uint32_t samples = 800;
    std::vector<std::uint8_t> bytes(44 + samples * 2, 0);

    auto put32 = [&](std::size_t offset, std::uint32_t value) {
        bytes[offset] = static_cast<std::uint8_t>(value & 0xFF);
        bytes[offset + 1] = static_cast<std::uint8_t>((value >> 8) & 0xFF);
        bytes[offset + 2] = static_cast<std::uint8_t>((value >> 16) & 0xFF);
        bytes[offset + 3] = static_cast<std::uint8_t>((value >> 24) & 0xFF);
    };

    auto put16 = [&](std::size_t offset, std::uint16_t value) {
        bytes[offset] = static_cast<std::uint8_t>(value & 0xFF);
        bytes[offset + 1] = static_cast<std::uint8_t>((value >> 8) & 0xFF);
    };

    auto put_text = [&](std::size_t offset, const char* text) {
        for (std::size_t index = 0; text[index] != '\0'; ++index) {
            bytes[offset + index] = static_cast<std::uint8_t>(text[index]);
        }
    };

    put_text(0, "RIFF");
    put32(4, 36 + samples * 2);
    put_text(8, "WAVEfmt ");
    put32(16, 16);
    put16(20, 1);
    put16(22, 1);
    put32(24, sample_rate);
    put32(28, sample_rate * 2);
    put16(32, 2);
    put16(34, 16);
    put_text(36, "data");
    put32(40, samples * 2);

    for (std::uint32_t index = 0; index < samples; ++index) {
        const double time = static_cast<double>(index) / static_cast<double>(sample_rate);
        const double wave = std::sin(time * 2.0 * 3.14159265358979323846 * 440.0);
        const int value = static_cast<int>(std::lround(wave * 12000.0));
        put16(44 + index * 2, static_cast<std::uint16_t>(static_cast<std::int16_t>(value)));
    }

    write_bytes(path, bytes);
}

}  // namespace examples
