// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <optional>
#include <stdexcept>
#include <string>
#include <utility>
#include <vector>
#include "../types.hpp"
#include "osbtk.hpp"

namespace osbtk::sdk {

/// A live storyboard runtime bound to a native handle.
class Runtime {
public:
    Runtime(const Library& library, double width = 640.0, double height = 480.0)
        : native_(library, width, height) {}

    Handle create_sprite(const std::string& layer, const std::string& path, OsbOrigin origin = OsbOrigin::Centre) {
        Json json = call("Layer.createSprite",
                         "{\"layer\":" + detail::quote(layer) + ",\"path\":" + detail::quote(path)
                             + ",\"origin\":" + detail::quote(to_string(origin)) + "}");
        return Handle{static_cast<int>(json.at("layer").number()), static_cast<int>(json.at("sprite").number())};
    }

    void move(const Handle& handle, double start_time, double end_time, Vector2 start, Vector2 end) {
        call("Sprite.command",
             "{\"kind\":\"move\",\"layer\":" + std::to_string(handle.layer) + ",\"sprite\":"
                 + std::to_string(handle.sprite) + ",\"startTime\":" + detail::number(start_time)
                 + ",\"endTime\":" + detail::number(end_time) + ",\"start\":" + vec(start)
                 + ",\"end\":" + vec(end) + "}");
    }

    SpriteState sprite_state_at(const Handle& handle, double time) {
        Json json = call("Sprite.stateAt",
                         "{\"layer\":" + std::to_string(handle.layer) + ",\"sprite\":"
                             + std::to_string(handle.sprite) + ",\"time\":" + detail::number(time) + "}");
        return parse_state(json);
    }

    /// The number of sprites on the storyboard.
    int sprite_count() { return static_cast<int>(call("Generator.spriteCount", "{}").at("spriteCount").number()); }

    /// The built storyboard model (`storyboard`).
    Json storyboard() { return call("Generator.storyboard", "{}"); }


    /// Adds a sound sample to a layer (`CreateSample`).
    void create_sample(const std::string& layer, const std::string& path, double time, double volume) {
        call("Layer.createSample", "{\"layer\":" + detail::quote(layer) + ",\"path\":" + detail::quote(path)
                                 + ",\"time\":" + detail::number(time) + ",\"volume\":" + detail::number(volume) + "}");
    }

    /// The FFT magnitudes of the loaded audio (`GetFft`).
    Json get_fft(double time, int magnitudes) {
        return call("Audio.getFft", "{\"time\":" + detail::number(time) + ",\"magnitudes\":" + std::to_string(magnitudes) + "}");
    }

    /// The active red timing point (`GetTimingPointAt`).
    Json timing_point_at(double time) {
        return call("Generator.timingPointAt", "{\"time\":" + detail::number(time) + "}");
    }

    /// Runs a raw bridge request (`op` + a JSON body) against this runtime.
    Json exec(const std::string& op, const std::string& body) { return call(op, body); }

    /// Starts a transaction: changes can be rolled back or committed.
    void begin_transaction() { call("Generator.beginTransaction", "{}"); }

    /// Accepts the most recent transaction.
    bool commit_transaction() { return call("Generator.commitTransaction", "{}").at("value").boolean(); }

    /// Restores the storyboard to the most recent transaction's start.
    bool rollback_transaction() { return call("Generator.rollbackTransaction", "{}").at("value").boolean(); }

private:
    osbtk::Runtime native_;

    static std::string vec(Vector2 value) {
        return "{\"x\":" + detail::number(value.x) + ",\"y\":" + detail::number(value.y) + "}";
    }

    Json call(const std::string& op, const std::string& body) {
        std::string fields = body;
        if (!fields.empty() && fields.front() == '{' && fields.back() == '}') {
            fields = fields.substr(1, fields.size() - 2);
        }
        std::string request = "{\"op\":\"" + op + "\"";
        if (!fields.empty()) {
            request += "," + fields;
        }
        request += "}";
        Json json = detail::parse_json(native_.exec(request));
        if (const Json* error = json.find("error"); error != nullptr) {
            throw std::runtime_error("osbtk: " + error->string());
        }
        return json;
    }
};

namespace detail {

/// Owns a storyboard runtime for one callback scope.
struct StoryboardRuntimeGuard {
    /// The runtime to manage.
    Runtime* runtime;
    /// Whether to delete the runtime on scope exit.
    bool dispose;
    /// Deletes the runtime when `dispose` is true.
    ~StoryboardRuntimeGuard() {
        if (dispose) {
            delete runtime;
        }
    }
};

}  // namespace detail

/// Global options for the runtime initialized by `create_storyboard`.
struct StoryboardOptions {
    /// The storyboard width in pixels (default `640`).
    double width = 640.0;
    /// The storyboard height in pixels (default `480`).
    double height = 480.0;
    /// Whether to destroy the runtime after the callback completes (default
    /// `true`). Set to `false` to keep the runtime alive for the caller.
    bool dispose = true;
    /// The filesystem context (`native` or `memory`; default `native`).
    std::string filesystem = "native";
};

/// Creates a runtime with `options`, runs `callback` with it and destroys the
/// runtime afterwards unless `options.dispose` is false, including when
/// `callback` throws. Returns the callback's result.
template <typename Callback>
auto create_storyboard(const Library& library, const StoryboardOptions& options, Callback&& callback)
    -> decltype(callback(std::declval<Runtime&>())) {
    filesystem_context() = options.filesystem.empty() ? "native" : options.filesystem;
    detail::StoryboardRuntimeGuard guard{
        new Runtime(library, options.width, options.height),
        options.dispose,
    };
    return callback(*guard.runtime);
}

/// Creates a runtime of `width` by `height` pixels, runs `callback` with it and
/// destroys the runtime afterwards, including when `callback` throws.
template <typename Callback>
auto create_storyboard(const Library& library, double width, double height, Callback&& callback)
    -> decltype(callback(std::declval<Runtime&>())) {
    StoryboardOptions options;
    options.width = width;
    options.height = height;
    return create_storyboard(library, options, std::forward<Callback>(callback));
}

/// Creates a runtime of `width` pixels and the default height, runs `callback`
/// with it and destroys the runtime afterwards, including when `callback` throws.
template <typename Callback>
auto create_storyboard(const Library& library, double width, Callback&& callback)
    -> decltype(callback(std::declval<Runtime&>())) {
    return create_storyboard(library, width, 480.0, std::forward<Callback>(callback));
}

/// Creates a runtime, runs `callback` with it and destroys the runtime
/// afterwards, including when `callback` throws. Returns the callback's result.
template <typename Callback>
auto create_storyboard(const Library& library, Callback&& callback)
    -> decltype(callback(std::declval<Runtime&>())) {
    return create_storyboard(library, StoryboardOptions{}, std::forward<Callback>(callback));
}

}  // namespace osbtk::sdk
