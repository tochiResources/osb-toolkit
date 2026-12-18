#pragma once
// Shared fixtures, native-library discovery and small host helpers for the C++
// SDK examples. The examples compile against the header-only bindings in
// packages/cpp and load target/*/osb_native at runtime.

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

inline Vector3 parse_vec3(const Json& json) {
    return Vector3{
        json.find("x") != nullptr ? json.at("x").number() : 0.0,
        json.find("y") != nullptr ? json.at("y").number() : 0.0,
        json.find("z") != nullptr ? json.at("z").number() : 0.0,
    };
}

inline osbtk::osb_client::Camera3dState parse_camera3d_state(const Json& json) {
    osbtk::osb_client::Camera3dState state;
    state.aspect_ratio = json.at("aspectRatio").number();
    state.dof_focus = json.at("dofFocus").number();
    state.dof_max_blur = json.at("dofMaxBlur").number();
    state.dof_range = json.at("dofRange").number();
    state.far_clip = json.at("farClip").number();
    state.far_fade = json.at("farFade").number();
    state.focus_distance = json.at("focusDistance").number();
    state.near_clip = json.at("nearClip").number();
    state.near_fade = json.at("nearFade").number();
    state.resolution_scale = json.at("resolutionScale").number();
    const Json& matrix = json.at("viewProjection").at("m");
    // Matrix4{} starts as the identity, so replace its elements instead of appending.
    state.view_projection = osbtk::osb_client::Matrix4{};
    state.view_projection->m.clear();
    for (const Json& element : matrix.array()) {
        state.view_projection->m.push_back(element.number());
    }
    return state;
}

inline osbtk::osb_client::Object3dState parse_object3d_state(const Json& json) {
    osbtk::osb_client::Object3dState state;
    state.color = osbtk::sdk::parse_color(json.at("color"));
    state.determinant = json.at("determinant").number();
    state.opacity = json.at("opacity").number();
    state.rotation_before = parse_vec3(json.at("rotationBefore"));
    state.rotation_xyz = parse_vec3(json.at("rotationXyz"));
    state.time = json.at("time").number();
    std::vector<double> matrix;
    for (const Json& element : json.at("worldTransform").at("m").array()) {
        matrix.push_back(element.number());
    }
    state.world_transform = osbtk::osb_client::Matrix4{};
    state.world_transform->m = matrix;
    state.z_depth = json.at("zDepth").number();
    return state;
}

inline std::string json_text(const Json& value) {
    if (std::holds_alternative<std::nullptr_t>(value.value)) {
        return "null";
    }
    if (const bool* boolean = std::get_if<bool>(&value.value)) {
        return *boolean ? "true" : "false";
    }
    if (const double* number = std::get_if<double>(&value.value)) {
        // Preserve integer-valued JSON fields (origin ids, frame counts, ...)
        // when round-tripping a parsed response into a request.
        if (std::isfinite(*number) && std::fabs(*number) < 9.0e15 &&
            std::floor(*number) == *number) {
            return std::to_string(static_cast<long long>(*number));
        }
        return std::to_string(*number);
    }
    if (const std::string* text = std::get_if<std::string>(&value.value)) {
        return osbtk::sdk::detail::quote(*text);
    }
    if (const Json::Array* array = std::get_if<Json::Array>(&value.value)) {
        std::string out = "[";
        for (std::size_t index = 0; index < array->size(); ++index) {
            if (index > 0) out += ",";
            out += json_text((*array)[index]);
        }
        return out + "]";
    }
    const Json::Object& object = value.object();
    std::string out = "{";
    for (std::size_t index = 0; index < object.size(); ++index) {
        if (index > 0) out += ",";
        out += osbtk::sdk::detail::quote(object[index].first) + ":" +
               json_text(object[index].second);
    }
    return out + "}";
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
            for (const char* profile : {"release", "debug"}) {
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

/// Calls a raw bridge operation with a JSON object body. The body must start
/// with `{`; it is merged with the `op` field.
inline Json raw_call(const Library& library, const std::string& op, const std::string& fields_json = "{}") {
    std::string request = "{\"op\":" + osbtk::sdk::detail::quote(op);
    if (fields_json != "{}" && !fields_json.empty()) {
        request += "," + fields_json.substr(1);
    } else {
        request += "}";
    }
    Json response = osbtk::sdk::detail::parse_json(library.exec(request));
    if (const Json* error = response.find("error"); error != nullptr) {
        throw std::runtime_error("osbtk: " + error->string());
    }
    return response;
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
    std::cout << label << ": " << json_text(value) << "\n";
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
