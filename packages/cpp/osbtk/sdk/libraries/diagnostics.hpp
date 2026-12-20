// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <stdexcept>
#include <string>
#include "../types.hpp"
#include "osbtk.hpp"

namespace osbtk::sdk {

/// The diagnostics library: storyboard and mapset analysis.
class Diagnostics {
public:
    explicit Diagnostics(const Library& library) : library_(&library) {}

    /// Diagnoses an `.osb` storyboard (the raw report JSON).
    Json diagnose_osb(const std::string& osb_text) const {
        return call("Diagnostics.diagnoseOsb", "{\"text\":" + detail::quote(osb_text) + "}");
    }

    /// Diagnoses an `.osu` beatmap (the raw report JSON).
    Json diagnose_osu(const std::string& osu_text) const {
        return call("Diagnostics.diagnoseOsu", "{\"text\":" + detail::quote(osu_text) + "}");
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
