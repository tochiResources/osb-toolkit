// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <stdexcept>
#include <string>
#include <utility>
#include "sprite.hpp"

namespace osbtk::sdk {

/// A storyboard layer or group container. The handle is implicit.
class Layer {
public:
    Layer(Runtime& sb, std::string name, int handle)
        : sb_(&sb), name_(std::move(name)), handle_(handle) {}

    /// `CreateSprite`.
    Sprite create_sprite(const std::string& path, OsbOrigin origin = OsbOrigin::Centre) {
        Json handle = sb_->exec("Layer.createSprite", "{\"layerHandle\":" + std::to_string(handle_) + ",\"path\":" + detail::quote(path)
                                                        + ",\"origin\":" + detail::quote(to_string(origin)) + "}");
        return Sprite(*sb_, static_cast<int>(handle.at("layer").number()), static_cast<int>(handle.at("sprite").number()));
    }

    /// `CreateSample`.
    Layer& create_sample(const std::string& path, double time, double volume = 100.0) {
        sb_->exec("Layer.createSample", "{\"layerHandle\":" + std::to_string(handle_) + ",\"path\":" + detail::quote(path)
                                          + ",\"time\":" + detail::number(time) + ",\"volume\":" + detail::number(volume) + "}");
        return *this;
    }

    /// `CreateGroup`: a group nested in this layer or group.
    Layer create_group() {
        Json handle = sb_->exec("Layer.createGroup", "{\"layer\":" + std::to_string(handle_) + "}");
        return Layer(*sb_, std::string(), static_cast<int>(handle.at("layer").number()));
    }

    /// `ReverseDepth`.
    Layer& set_reverse_depth(bool value) {
        sb_->exec("Layer.reverseDepth", "{\"layer\":" + std::to_string(handle_) + ",\"value\":" + (value ? "true" : "false") + "}");
        return *this;
    }

    /// `AddIndex`.
    Layer& add_index(double index) {
        sb_->exec("Layer.addIndex", "{\"layer\":" + std::to_string(handle_) + ",\"index\":" + detail::number(index) + "}");
        return *this;
    }

    /// `Indexes`/`LowestIndex`/`HighestIndex`.
    Json indexes() { return sb_->exec("Layer.indexes", "{\"layer\":" + std::to_string(handle_) + "}"); }

    /// `ChangePosition`.
    Layer& change_position(OsbLayer layer) {
        sb_->exec("Layer.changePosition", "{\"layer\":" + std::to_string(handle_) + ",\"osbLayer\":" + detail::quote(to_string(layer)) + "}");
        return *this;
    }

    /// `MoveToTop`.
    Layer& move_to_top() {
        sb_->exec("Layer.moveToTop", "{\"layer\":" + std::to_string(handle_) + "}");
        return *this;
    }

    /// `MoveToBottom`.
    Layer& move_to_bottom() {
        sb_->exec("Layer.moveToBottom", "{\"layer\":" + std::to_string(handle_) + "}");
        return *this;
    }

    /// `Flush`.
    Json flush() { return sb_->exec("Layer.flush", "{\"layer\":" + std::to_string(handle_) + "}"); }

    /// `Discard`.
    Json discard() { return sb_->exec("Layer.discard", "{\"layer\":" + std::to_string(handle_) + "}"); }

    /// `DiscardSprite`.
    Layer& discard_sprite(const Sprite& sprite) {
        sb_->exec("Layer.discardSprite", "{\"layer\":" + std::to_string(handle_) + ",\"sprite\":" + std::to_string(sprite.sprite()) + "}");
        return *this;
    }

    const std::string& name() const { return name_; }

private:
    Runtime* sb_;
    std::string name_;
    int handle_;
};

}  // namespace osbtk::sdk
