// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <stdexcept>
#include <string>
#include "../types.hpp"
#include "osbtk.hpp"

namespace osbtk::sdk {

/// The optimization library: storyboard optimization and `.osb` round-trip.
class Optimize {
public:
    explicit Optimize(const Library& library) : library_(&library) {}

    /// Optimizes an `.osb` storyboard (the raw result JSON: `osb` + `stats`).
    Json optimize_osb(const std::string& osb_text, bool deduplicate = false) const {
        std::string options =
            "{\"deduplicate\":" + std::string(deduplicate ? "true" : "false") + "}";
        return optimize_osb_with_options(osb_text, options);
    }

    /// Optimizes an `.osb` storyboard with a raw `OptimizeOptions` JSON object.
    Json optimize_osb_with_options(const std::string& osb_text,
                                   const std::string& options_json = "{}") const {
        return call("Optimize.optimizeOsb",
                    "{\"text\":" + detail::quote(osb_text) + ",\"options\":" + options_json +
                        "}");
    }

    /// Removes duplicate timing points from `.osu` text (the raw result JSON).
    Json optimize_osu(const std::string& osu_text) const {
        return call("Optimize.optimizeOsu", "{\"text\":" + detail::quote(osu_text) + "}");
    }

    /// Optimizes a storyboard model and serializes it to `.osb` text.
    Json optimize_storyboard(const std::string& storyboard_json,
                             const std::string& options_json = "{}") const {
        return call("Optimize.optimizeStoryboard",
                    "{\"storyboard\":" + storyboard_json + ",\"options\":" + options_json + "}");
    }

private:
    const Library* library_;

    Json call(const std::string& op, const std::string& body) const {
        Json json = detail::parse_json(library_->exec("{\"op\":" + detail::quote(op) + "," + body.substr(1)));
        if (const Json* error = json.find("error"); error != nullptr) {
            throw std::runtime_error("osbtk: " + error->string());
        }
        return json;
    }
};

}  // namespace osbtk::sdk
