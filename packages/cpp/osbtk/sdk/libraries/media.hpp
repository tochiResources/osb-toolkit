// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <stdexcept>
#include <string>
#include "../types.hpp"
#include "osbtk.hpp"

namespace osbtk::sdk {

/// The media library: probing, frame extraction/encoding and audio.
class Media {
public:
    explicit Media(const Library& library) : library_(&library) {}

    /// Probes a media file (the raw `MediaInfo` JSON).
    Json info(const std::string& path) const {
        return call("Media.info", "{\"path\":" + detail::quote(path) + "}");
    }

    /// Extracts frames (the request JSON minus `op`; returns `FrameResult`).
    Json extract_frames(const std::string& request_json) const {
        return call("Media.extractFrames", request_json);
    }

    /// Encodes an image sequence (the request JSON minus `op`; returns `MediaInfo`).
    Json encode_video(const std::string& request_json) const {
        return call("Media.encodeVideo", request_json);
    }

    /// Extracts the audio track of a media file.
    Json extract_audio(const std::string& input, const std::string& output) const {
        return call("Media.extractAudio", "{\"input\":" + detail::quote(input) + ",\"output\":" + detail::quote(output) + "}");
    }

    /// Renders a storyboard to a video (the request JSON minus `op`).
    Json export_storyboard(const std::string& request_json) const {
        return call("Media.exportStoryboardVideo", request_json);
    }

    /// Renders a storyboard to an animated GIF (the request JSON minus `op`).
    Json export_storyboard_gif(const std::string& request_json) const {
        return call("Media.exportStoryboardGIF", request_json);
    }

    /// Renders storyboard frames as PNG/JPEG images (the request JSON minus `op`).
    Json export_storyboard_frames(const std::string& request_json) const {
        return call("Media.exportStoryboardFrames", request_json);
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
