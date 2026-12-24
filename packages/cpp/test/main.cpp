// Golden-vector parity for the C++ binding (header-only wrapper over the cdylib).
#include <filesystem>
#include <iostream>
#include <string>

#include "osbtk.hpp"
#include "osbtk/sdk/wire.hpp"

namespace fs = std::filesystem;

static std::string find_library() {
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
    return {};
}

static int fail(const std::string& message) {
    std::cerr << "FAIL: " << message << "\n";
    return 1;
}

static int json_int(const std::string& json, const std::string& key) {
    std::string needle = "\"" + key + "\":";
    std::size_t position = json.find(needle);
    if (position == std::string::npos) {
        return -1;
    }
    return std::stoi(json.substr(position + needle.size()));
}

int main() {
    std::string path = find_library();
    if (path.empty()) {
        return fail("osb_native library not found");
    }

    osbtk::Library lib(path);
    if (lib.version().empty()) {
        return fail("empty version");
    }

    std::string baked = lib.exec(
        R"({"op":"Helpers.call","name":"scene3d.bakeWorld","input":{"world":{"nodes":[{"sprite":"sb/dot.png"}],"camera":{"position":[{"time":0,"value":[0,0,5]}]},"options":{"endTime":0}}}})");
    if (baked.find("\"texturePath\":\"sb/dot.png\"") == std::string::npos) {
        return fail("scene3d.bakeWorld: " + baked);
    }

    std::string beatmap = lib.exec(
        R"({"op":"Parsing.parseOsu","text":"osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n[TimingPoints]\n0,500,4,2,1,100,1,0\n[HitObjects]\n256,192,1000,1,0\n"})");
    if (beatmap.find("\"audioFilename\":\"song.mp3\"") == std::string::npos) {
        return fail("parseOsu: " + beatmap);
    }

    osbtk::Runtime sb(lib);
    std::string created = sb.exec(R"({"op":"Layer.createSprite","layer":"Foreground","path":"sb/dot.png"})");
    int layer = json_int(created, "layer");
    int sprite = json_int(created, "sprite");
    sb.exec(
        "{\"op\":\"Sprite.command\",\"kind\":\"move\",\"layer\":" + std::to_string(layer)
        + ",\"sprite\":" + std::to_string(sprite)
        + ",\"startTime\":0,\"endTime\":1000,\"start\":{\"x\":0,\"y\":0},\"end\":{\"x\":100,\"y\":0}}");
    std::string state = sb.exec(
        "{\"op\":\"Sprite.stateAt\",\"layer\":" + std::to_string(layer)
        + ",\"sprite\":" + std::to_string(sprite) + ",\"time\":500}");
    if (state.find("\"x\":50") == std::string::npos) {
        return fail("runtime state: " + state);
    }

    auto hex = [](const std::vector<std::uint8_t>& bytes) {
        static const char* digits = "0123456789abcdef";
        std::string out;
        for (const std::uint8_t byte : bytes) {
            out.push_back(digits[byte >> 4]);
            out.push_back(digits[byte & 0x0f]);
        }
        return out;
    };
    using namespace osbtk::sdk;
    Json vector_value{Json::Object{
        {"a", Json{Json::Array{
            Json{1.0}, Json{"x"}, Json{true}, Json{nullptr}}}},
        {"b", Json{-2.0}},
        {"c", Json{1.5}},
    }};
    const std::string expected_vector =
        "0903000000010000006108040000000301000000000000000601000000780200010000006203feffffffffffffff010000006305000000000000f83f";
    if (hex(wire::encode(vector_value)) != expected_vector) {
        return fail("wire conformance vector");
    }

    RawClient raw(lib);
    Json version_request{Json::Object{{"op", Json{"Engine.version"}}}};
    Json version_result = raw.result(version_request);
    if (version_result.find("version") == nullptr) {
        return fail("raw binary Engine.version");
    }
    int frame_count = 0;
    {
        RawGenerator generator = raw.open(version_request);
        while (generator.has_next()) {
            generator.next();
            ++frame_count;
        }
    }
    if (frame_count == 0) {
        return fail("raw generator yielded no frames");
    }

    Json pack_request{Json::Object{
        {"op", Json{"Project.pack"}},
        {"entries", Json{Json::Array{Json{Json::Object{
            {"path", Json{"a.txt"}},
            {"bytes", Json{Json::Array{Json{1.0}, Json{2.0}, Json{3.0}}}},
        }}}}},
    }};
    Json packed = raw.result(pack_request);
    const Json* packed_bytes = packed.find("bytes");
    if (packed_bytes == nullptr || !packed_bytes->is_array() || packed_bytes->array().empty()) {
        return fail("binary Project.pack bytes");
    }
    Json list_request{Json::Object{
        {"op", Json{"Project.list"}},
        {"bytes", *packed_bytes},
    }};
    Json listed = raw.result(list_request);
    if (listed.find("entries") == nullptr) {
        return fail("binary Project.list bytes");
    }

    std::cout << "ok\n";
    return 0;
}
