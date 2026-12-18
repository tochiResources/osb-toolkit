// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <stdexcept>
#include <string>
#include "../types.hpp"
#include "osbtk.hpp"

namespace osbtk::sdk {

/// The image library: decode/encode and processing.
class Image {
public:
    explicit Image(const Library& library) : library_(&library) {}

    /// Reads image metadata (the raw `ImageInfo` JSON).
    Json info(const std::string& path) const {
        return call("Image.info", "{\"path\":" + detail::quote(path) + "}");
    }

    /// Processes an image (read, apply options, write).
    Json process(const std::string& path, const std::string& output, const std::string& options_json = "{}") const {
        return call("Image.process", "{\"path\":" + detail::quote(path) + ",\"output\":" + detail::quote(output)
                                        + ",\"options\":" + options_json + "}");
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

/// The image-generation library: draw primitive shapes.
class ImageGen {
public:
    explicit ImageGen(const Library& library) : library_(&library) {}

    /// Renders primitive shapes (the request JSON minus `op`; returns `ImageInfo`).
    Json render_shapes(const std::string& request_json) const {
        return call("ImageGen.renderShapes", request_json);
    }

    /// Packs frame images into an atlas (the request JSON minus `op`).
    Json pack_atlas(const std::string& request_json) const {
        return call("ImageGen.packAtlas", request_json);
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
