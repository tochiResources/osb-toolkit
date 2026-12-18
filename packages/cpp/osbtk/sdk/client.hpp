// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <stdexcept>
#include <string>
#include "libraries/scene3d.hpp"

namespace osbtk::sdk {

/// The stateless SDK entry point: version and easing over the storyboarding and
/// 3D libraries (which it reuses by inheritance).
class Client : public Scene3d {
public:
    using Scene3d::Scene3d;

    std::string version() const { return library_->version(); }

    double apply_easing(const std::string& easing, double t) const {
        Json json = call("Easing.applyEasing", "{\"easing\":" + detail::quote(easing) + ",\"t\":" + detail::number(t) + "}");
        return json.at("value").number();
    }
};

}  // namespace osbtk::sdk
