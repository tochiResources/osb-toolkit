// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <optional>
#include <stdexcept>
#include <string>
#include <utility>
#include "layer.hpp"

namespace osbtk::sdk {

/// A storyboard generator (the `StoryboardObjectGenerator` equivalent).
/// Subclass it and override `generate`.
class Generator {
public:
    explicit Generator(const Library& library, double width = 640.0, double height = 480.0)
        : sb_(library, width, height) {}

    /// `CreateSprite`.
    Handle create_sprite(const std::string& layer, const std::string& path, OsbOrigin origin = OsbOrigin::Centre) {
        return sb_.create_sprite(layer, path, origin);
    }

    /// `GetLayer`: a layer that creates sprites/animations/samples.
    Layer get_layer(const std::string& name, std::optional<OsbLayer> osb_layer = std::nullopt) {
        std::string body = "{\"name\":" + detail::quote(name);
        if (osb_layer) {
            body += ",\"osbLayer\":" + detail::quote(to_string(*osb_layer));
        }
        body += "}";
        Json handle = sb_.exec("Generator.getLayer", body);
        return Layer(sb_, name, static_cast<int>(handle.at("layer").number()));
    }

    /// `GetLayer`: resolves a layer by index with an optional osu! layer filter.
    Layer get_layer(int index, std::optional<OsbLayer> osb_layer = std::nullopt) {
        std::string body = "{\"index\":" + std::to_string(index);
        if (osb_layer) {
            body += ",\"osbLayer\":" + detail::quote(to_string(*osb_layer));
        }
        body += "}";
        Json handle = sb_.exec("Generator.getLayer", body);
        return Layer(sb_, "", static_cast<int>(handle.at("layer").number()));
    }

    /// Finds the generator runtime's world by index.
    Json get_world(int index) { return sb_.exec("Generator.getWorld", "{\"index\":" + std::to_string(index) + "}"); }

    /// Finds the generator runtime's world by name.
    Json get_world(const std::string& name) { return sb_.exec("Generator.getWorld", "{\"name\":" + detail::quote(name) + "}"); }

    /// Finds a storyboard group by index.
    Json get_group(int index) { return sb_.exec("Generator.getGroup", "{\"index\":" + std::to_string(index) + "}"); }

    /// Finds a storyboard group by name.
    Json get_group(const std::string& name) { return sb_.exec("Generator.getGroup", "{\"name\":" + detail::quote(name) + "}"); }

    /// Finds a generator or scene node by index.
    Json get_node(int index) { return sb_.exec("Generator.getNode", "{\"index\":" + std::to_string(index) + "}"); }

    /// Finds a generator or scene node by name.
    Json get_node(const std::string& name) { return sb_.exec("Generator.getNode", "{\"name\":" + detail::quote(name) + "}"); }

    /// Finds a 2D generator or scene node by index.
    Json get_node2d(int index) { return sb_.exec("Generator.getNode2d", "{\"index\":" + std::to_string(index) + "}"); }

    /// Finds a 2D generator or scene node by name.
    Json get_node2d(const std::string& name) { return sb_.exec("Generator.getNode2d", "{\"name\":" + detail::quote(name) + "}"); }

    /// Finds a generator scene by index.
    Json get_scene(int index) { return sb_.exec("Generator.getScene", "{\"index\":" + std::to_string(index) + "}"); }

    /// Finds a generator scene by name.
    Json get_scene(const std::string& name) { return sb_.exec("Generator.getScene", "{\"name\":" + detail::quote(name) + "}"); }

    /// Finds a generator or scene camera by index.
    Json get_camera(int index) { return sb_.exec("Generator.getCamera", "{\"index\":" + std::to_string(index) + "}"); }

    /// Finds a generator or scene camera by name.
    Json get_camera(const std::string& name) { return sb_.exec("Generator.getCamera", "{\"name\":" + detail::quote(name) + "}"); }

    /// Finds a 2D camera by index.
    Json get_camera2d(int index) { return sb_.exec("Generator.getCamera2d", "{\"index\":" + std::to_string(index) + "}"); }

    /// Finds a 2D camera by name.
    Json get_camera2d(const std::string& name) { return sb_.exec("Generator.getCamera2d", "{\"name\":" + detail::quote(name) + "}"); }

    /// Finds a 3D camera by index.
    Json get_camera3d(int index) { return sb_.exec("Generator.getCamera3d", "{\"index\":" + std::to_string(index) + "}"); }

    /// Finds a 3D camera by name.
    Json get_camera3d(const std::string& name) { return sb_.exec("Generator.getCamera3d", "{\"name\":" + detail::quote(name) + "}"); }

    /// The loaded audio duration in milliseconds.
    double audio_duration() { return sb_.exec("Generator.audioDuration", "{}").at("audioDuration").number(); }

    /// `CreateSample`.
    void create_sample(const std::string& layer, const std::string& path, double time, double volume) {
        sb_.create_sample(layer, path, time, volume);
    }

    /// The number of sprites on the storyboard.
    int sprite_count() { return sb_.sprite_count(); }

    /// The built storyboard model (`storyboard`).
    Json storyboard() { return sb_.storyboard(); }

    /// The underlying runtime (for command authoring).
    Runtime& sb() { return sb_; }

    /// `Generate`: build the storyboard.
    virtual void generate() = 0;

    virtual ~Generator() = default;

private:
    Runtime sb_;
};

}  // namespace osbtk::sdk
