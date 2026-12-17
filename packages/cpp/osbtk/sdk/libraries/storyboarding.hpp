// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <stdexcept>
#include <string>
#include <utility>
#include <vector>
#include "../types.hpp"
#include "osbtk.hpp"

namespace osbtk::sdk {

// --- Libraries ----------------------------------------------------------------

/// The storyboarding library: `.osu`/`.osb` parsing.
class Storyboarding {
public:
    explicit Storyboarding(const Library& library) : library_(&library) {}

    /// Parses a `.osu` beatmap into the typed model.
    Beatmap parse_beatmap(const std::string& osu_text) const {
        return parse_beatmap_json(call("Parsing.parseOsu", "{\"text\":" + detail::quote(osu_text) + "}"));
    }

    /// Parses a `.osb` storyboard into a summary.
    Json parse_osb(const std::string& osb_text) const {
        return call("Parsing.parseOsb", "{\"text\":" + detail::quote(osb_text) + "}");
    }

    /// Serializes a beatmap back to `.osu` text (the request JSON minus `op`).
    Json export_osu(const std::string& request_json) const {
        return call("Parsing.exportOsu", request_json);
    }

    /// Extracts an `.osz` archive (the request JSON minus `op`).
    Json import_osz(const std::string& request_json) const {
        return call("Parsing.importOsz", request_json);
    }

    /// Packs files into an `.osz` archive (the request JSON minus `op`).
    Json export_osz(const std::string& request_json) const {
        return call("Parsing.exportOsz", request_json);
    }

    /// `OsbSprite.GetOriginVector`.
    Vector2 get_origin_vector(OsbOrigin origin, double width, double height) const {
        Json json = call("Origin.getOriginVector", "{\"origin\":" + detail::quote(to_string(origin))
                                                 + ",\"width\":" + detail::number(width)
                                                 + ",\"height\":" + detail::number(height) + "}");
        return parse_vec2(json.find("value") != nullptr ? json.at("value") : json);
    }

    /// `OsbSprite.InScreenBounds`.
    bool in_screen_bounds(Vector2 position, Vector2 size, double rotation, Vector2 origin) const {
        Json json = call("Origin.inScreenBounds", "{\"position\":" + vec(position) + ",\"size\":" + vec(size)
                                                 + ",\"rotation\":" + detail::number(rotation)
                                                 + ",\"origin\":" + vec(origin) + "}");
        return json.at("value").boolean();
    }

    /// The 2D storyboard command utilities: pure transforms over a
    /// `StoryboardCommand[]`, canonical in `osb_runtime::storyboarding::helpers`.
    class Commands {
    public:
        explicit Commands(const Library& library) : library_(&library) {}

        /// Calls any helper by name with a raw input object.
        Json call(const std::string& name, const std::string& input_json) const {
            Json json = detail::parse_json(library_->exec("{\"op\":\"Helpers.commands\",\"name\":"
                                                          + detail::quote(name) + ",\"input\":" + input_json + "}"));
            if (const Json* error = json.find("error"); error != nullptr) {
                throw std::runtime_error("osbtk: " + error->string());
            }
            return json.at("value");
        }

        Json select(const std::string& commands, const std::string& extra = "") const {
            return call("selectCommands", "{\"commands\":" + commands + extra + "}");
        }

        Json shift(const std::string& commands, double delta) const {
            return call("shiftCommands", "{\"commands\":" + commands + ",\"delta\":" + detail::number(delta) + "}");
        }

        Json scale(const std::string& commands, double factor, double anchor = 0.0) const {
            return call("scaleCommands", "{\"commands\":" + commands + ",\"factor\":" + detail::number(factor)
                                             + ",\"anchor\":" + detail::number(anchor) + "}");
        }

        Json reverse(const std::string& commands, double start, double end) const {
            return call("reverseCommands", "{\"commands\":" + commands + ",\"start\":" + detail::number(start)
                                               + ",\"end\":" + detail::number(end) + "}");
        }

        Json merge(const std::string& commands, double tolerance = 0.0) const {
            return call("mergeCommands", "{\"commands\":" + commands + ",\"tolerance\":" + detail::number(tolerance) + "}");
        }

        Json split(const std::string& commands, double at) const {
            return call("splitCommands", "{\"commands\":" + commands + ",\"at\":" + detail::number(at) + "}");
        }

        Json flatten(const std::string& commands, const std::string& mode = "mean") const {
            return call("flattenCommands", "{\"commands\":" + commands + ",\"mode\":" + detail::quote(mode) + "}");
        }

        Json randomize(const std::string& commands, double min, double max, long long seed = 0) const {
            return call("randomizeCommands", "{\"commands\":" + commands + ",\"min\":" + detail::number(min)
                                                 + ",\"max\":" + detail::number(max) + ",\"seed\":"
                                                 + std::to_string(seed) + "}");
        }

        Json filter(const std::string& commands, const std::string& extra = "") const {
            return call("filterCommands", "{\"commands\":" + commands + extra + "}");
        }

        Json remove(const std::string& commands, const std::string& extra = "") const {
            return call("removeCommands", "{\"commands\":" + commands + extra + "}");
        }

        Json map(const std::string& commands, double value_scale = 1.0, double value_offset = 0.0) const {
            return call("mapCommands", "{\"commands\":" + commands + ",\"valueScale\":" + detail::number(value_scale)
                                           + ",\"valueOffset\":" + detail::number(value_offset) + "}");
        }

        Json duplicate(const std::string& commands, double offset = 0.0, int count = 1) const {
            return call("duplicateCommands", "{\"commands\":" + commands + ",\"offset\":" + detail::number(offset)
                                                 + ",\"count\":" + std::to_string(count) + "}");
        }

        Json align(const std::string& commands, double beat = 500.0, double offset = 0.0,
                   int subdivision = 1, double value_step = 0.0) const {
            return call("alignCommands", "{\"commands\":" + commands + ",\"beat\":" + detail::number(beat)
                                             + ",\"offset\":" + detail::number(offset) + ",\"subdivision\":"
                                             + std::to_string(subdivision) + ",\"valueStep\":"
                                             + detail::number(value_step) + "}");
        }

        Json quantize(const std::string& commands, double time_step = 0.0, double value_step = 0.0) const {
            return call("quantizeCommands", "{\"commands\":" + commands + ",\"timeStep\":"
                                                + detail::number(time_step) + ",\"valueStep\":"
                                                + detail::number(value_step) + "}");
        }

    private:
        const Library* library_;
    };

    /// The 2D command utilities facade.
    Commands commands() const { return Commands(*library_); }

protected:
    const Library* library_;

    static std::string vec(Vector2 value) {
        return "{\"x\":" + detail::number(value.x) + ",\"y\":" + detail::number(value.y) + "}";
    }

    Json call(const std::string& op, const std::string& body) const {
        Json json = detail::parse_json(library_->exec("{\"op\":" + detail::quote(op) + "," + body.substr(1)));
        if (const Json* error = json.find("error"); error != nullptr) {
            throw std::runtime_error("osbtk: " + error->string());
        }
        return json;
    }
};

}  // namespace osbtk::sdk
