// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <initializer_list>
#include <optional>
#include <stdexcept>
#include <string>
#include <utility>
#include <vector>
#include "runtime.hpp"

namespace osbtk::sdk {

/// A storyboard sprite (`OsbSprite`).
class Sprite {
public:
    Sprite(Runtime& sb, int layer, int sprite) : sb_(&sb), layer_(layer), sprite_(sprite) {}

    /// The sprite's initial state and metadata.
    Json info() { return sb_->exec("Sprite.info", handle_json()); }

    /// `Move`.
    Sprite& move(double start_time, double end_time, Vector2 start, Vector2 end, const std::string& easing = "None") {
        return add("move", start_time, end_time, easing, vec(start), vec(end));
    }

    /// `Move` (easing-first).
    Sprite& move(const std::string& easing, double start_time, double end_time, Vector2 start, Vector2 end) {
        return add("move", start_time, end_time, easing, vec(start), vec(end));
    }

    /// `Move` with a cubic-bezier easing.
    Sprite& move(const CubicBezierEasing& easing, double start_time, double end_time, Vector2 start, Vector2 end) {
        return add("move", start_time, end_time, easing, vec(start), vec(end));
    }

    /// `Move` with `{x1, y1, x2, y2}` cubic-bezier control points.
    Sprite& move(std::initializer_list<double> easing, double start_time, double end_time, Vector2 start, Vector2 end) {
        return move(cubic_bezier_from_points(easing), start_time, end_time, start, end);
    }

    /// `Move` (instant).
    Sprite& move(double time, Vector2 position) {
        return add("move", time, time, "None", vec(position), vec(position));
    }

    /// `Scale`.
    Sprite& scale(double start_time, double end_time, double start, double end, const std::string& easing = "None") {
        return add("scale", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `Scale` (easing-first).
    Sprite& scale(const std::string& easing, double start_time, double end_time, double start, double end) {
        return add("scale", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `Scale` with a cubic-bezier easing.
    Sprite& scale(const CubicBezierEasing& easing, double start_time, double end_time, double start, double end) {
        return add("scale", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `Scale` with `{x1, y1, x2, y2}` cubic-bezier control points.
    Sprite& scale(std::initializer_list<double> easing, double start_time, double end_time, double start, double end) {
        return scale(cubic_bezier_from_points(easing), start_time, end_time, start, end);
    }

    /// `Scale` (instant).
    Sprite& scale(double time, double value) {
        return add("scale", time, time, "None", detail::number(value), detail::number(value));
    }

    /// `Rotate` (radians).
    Sprite& rotate(double start_time, double end_time, double start, double end, const std::string& easing = "None") {
        return add("rotate", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `Rotate` (easing-first).
    Sprite& rotate(const std::string& easing, double start_time, double end_time, double start, double end) {
        return add("rotate", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `Rotate` with a cubic-bezier easing.
    Sprite& rotate(const CubicBezierEasing& easing, double start_time, double end_time, double start, double end) {
        return add("rotate", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `Rotate` with `{x1, y1, x2, y2}` cubic-bezier control points.
    Sprite& rotate(std::initializer_list<double> easing, double start_time, double end_time, double start, double end) {
        return rotate(cubic_bezier_from_points(easing), start_time, end_time, start, end);
    }

    /// `Rotate` (instant).
    Sprite& rotate(double time, double value) {
        return add("rotate", time, time, "None", detail::number(value), detail::number(value));
    }

    /// `Fade`.
    Sprite& fade(double start_time, double end_time, double start, double end, const std::string& easing = "None") {
        return add("fade", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `Fade` (easing-first).
    Sprite& fade(const std::string& easing, double start_time, double end_time, double start, double end) {
        return add("fade", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `Fade` with a cubic-bezier easing.
    Sprite& fade(const CubicBezierEasing& easing, double start_time, double end_time, double start, double end) {
        return add("fade", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `Fade` with `{x1, y1, x2, y2}` cubic-bezier control points.
    Sprite& fade(std::initializer_list<double> easing, double start_time, double end_time, double start, double end) {
        return fade(cubic_bezier_from_points(easing), start_time, end_time, start, end);
    }

    /// `Fade` (instant).
    Sprite& fade(double time, double opacity) {
        return add("fade", time, time, "None", detail::number(opacity), detail::number(opacity));
    }

    /// `MoveX`.
    Sprite& move_x(double start_time, double end_time, double start, double end, const std::string& easing = "None") {
        return add("moveX", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `MoveX` (easing-first).
    Sprite& move_x(const std::string& easing, double start_time, double end_time, double start, double end) {
        return add("moveX", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `MoveX` with a cubic-bezier easing.
    Sprite& move_x(const CubicBezierEasing& easing, double start_time, double end_time, double start, double end) {
        return add("moveX", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `MoveX` with `{x1, y1, x2, y2}` cubic-bezier control points.
    Sprite& move_x(std::initializer_list<double> easing, double start_time, double end_time, double start, double end) {
        return move_x(cubic_bezier_from_points(easing), start_time, end_time, start, end);
    }

    /// `MoveX` (instant).
    Sprite& move_x(double time, double x) {
        return add("moveX", time, time, "None", detail::number(x), detail::number(x));
    }

    /// `MoveY`.
    Sprite& move_y(double start_time, double end_time, double start, double end, const std::string& easing = "None") {
        return add("moveY", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `MoveY` (easing-first).
    Sprite& move_y(const std::string& easing, double start_time, double end_time, double start, double end) {
        return add("moveY", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `MoveY` with a cubic-bezier easing.
    Sprite& move_y(const CubicBezierEasing& easing, double start_time, double end_time, double start, double end) {
        return add("moveY", start_time, end_time, easing, detail::number(start), detail::number(end));
    }

    /// `MoveY` with `{x1, y1, x2, y2}` cubic-bezier control points.
    Sprite& move_y(std::initializer_list<double> easing, double start_time, double end_time, double start, double end) {
        return move_y(cubic_bezier_from_points(easing), start_time, end_time, start, end);
    }

    /// `MoveY` (instant).
    Sprite& move_y(double time, double y) {
        return add("moveY", time, time, "None", detail::number(y), detail::number(y));
    }

    /// `ScaleVec`.
    Sprite& scale_vec(double start_time, double end_time, Vector2 start, Vector2 end, const std::string& easing = "None") {
        return add("scaleVec", start_time, end_time, easing, vec(start), vec(end));
    }

    /// `ScaleVec` (easing-first).
    Sprite& scale_vec(const std::string& easing, double start_time, double end_time, Vector2 start, Vector2 end) {
        return add("scaleVec", start_time, end_time, easing, vec(start), vec(end));
    }

    /// `ScaleVec` with a cubic-bezier easing.
    Sprite& scale_vec(const CubicBezierEasing& easing, double start_time, double end_time, Vector2 start, Vector2 end) {
        return add("scaleVec", start_time, end_time, easing, vec(start), vec(end));
    }

    /// `ScaleVec` with `{x1, y1, x2, y2}` cubic-bezier control points.
    Sprite& scale_vec(std::initializer_list<double> easing, double start_time, double end_time, Vector2 start, Vector2 end) {
        return scale_vec(cubic_bezier_from_points(easing), start_time, end_time, start, end);
    }

    /// `ScaleVec` (instant).
    Sprite& scale_vec(double time, Vector2 scale) {
        return add("scaleVec", time, time, "None", vec(scale), vec(scale));
    }

    /// `Color`.
    Sprite& color(double start_time, double end_time, Color4 start, Color4 end, const std::string& easing = "None") {
        return add("color", start_time, end_time, easing, color_json(start), color_json(end));
    }

    /// `Color` (easing-first).
    Sprite& color(const std::string& easing, double start_time, double end_time, Color4 start, Color4 end) {
        return add("color", start_time, end_time, easing, color_json(start), color_json(end));
    }

    /// `Color` with a cubic-bezier easing.
    Sprite& color(const CubicBezierEasing& easing, double start_time, double end_time, Color4 start, Color4 end) {
        return add("color", start_time, end_time, easing, color_json(start), color_json(end));
    }

    /// `Color` with `{x1, y1, x2, y2}` cubic-bezier control points.
    Sprite& color(std::initializer_list<double> easing, double start_time, double end_time, Color4 start, Color4 end) {
        return color(cubic_bezier_from_points(easing), start_time, end_time, start, end);
    }

    /// `Color` (instant).
    Sprite& color(double time, Color4 value) {
        return add("color", time, time, "None", color_json(value), color_json(value));
    }

    /// `ColorHsb`.
    Sprite& color_hsb(double start_time, double end_time, Color4 start, Color4 end, const std::string& easing = "None") {
        return add("colorHsb", start_time, end_time, easing, color_json(start), color_json(end));
    }

    /// `ColorHsb` (easing-first).
    Sprite& color_hsb(const std::string& easing, double start_time, double end_time, Color4 start, Color4 end) {
        return add("colorHsb", start_time, end_time, easing, color_json(start), color_json(end));
    }

    /// `ColorHsb` with a cubic-bezier easing.
    Sprite& color_hsb(const CubicBezierEasing& easing, double start_time, double end_time, Color4 start, Color4 end) {
        return add("colorHsb", start_time, end_time, easing, color_json(start), color_json(end));
    }

    /// `ColorHsb` with `{x1, y1, x2, y2}` cubic-bezier control points.
    Sprite& color_hsb(std::initializer_list<double> easing, double start_time, double end_time, Color4 start, Color4 end) {
        return color_hsb(cubic_bezier_from_points(easing), start_time, end_time, start, end);
    }

    /// `ColorHsb` (instant).
    Sprite& color_hsb(double time, Color4 value) {
        return add("colorHsb", time, time, "None", color_json(value), color_json(value));
    }

    /// `Parameter` with a cubic-bezier easing.
    Sprite& parameter(const std::string& parameter, const CubicBezierEasing& easing,
                      double start_time, double end_time) {
        return add_bezier("parameter", start_time, end_time, easing, "1", "1", parameter);
    }

    /// `Parameter` with `{x1, y1, x2, y2}` cubic-bezier control points.
    Sprite& parameter(const std::string& parameter, std::initializer_list<double> easing,
                      double start_time, double end_time) {
        return this->parameter(parameter, cubic_bezier_from_points(easing), start_time, end_time);
    }

    /// `Parameter`.
    Sprite& parameter(const std::string& parameter, double start_time, double end_time, const std::string& easing = "None") {
        std::string body = "{\"kind\":\"parameter\",\"layer\":" + std::to_string(layer_) + ",\"sprite\":" + std::to_string(sprite_)
                           + ",\"startTime\":" + detail::number(start_time) + ",\"endTime\":" + detail::number(end_time)
                           + ",\"easing\":" + detail::quote(easing) + ",\"start\":1,\"end\":1,\"parameter\":"
                           + detail::quote(parameter) + "}";
        sb_->exec("Sprite.command", body);
        return *this;
    }

    /// `FlipH`.
    Sprite& flip_h(double start_time, double end_time) {
        return parameter("FlipHorizontal", start_time, end_time);
    }

    /// `FlipH` (instant).
    Sprite& flip_h(double time) { return flip_h(time, time); }

    /// `FlipV`.
    Sprite& flip_v(double start_time, double end_time) {
        return parameter("FlipVertical", start_time, end_time);
    }

    /// `FlipV` (instant).
    Sprite& flip_v(double time) { return flip_v(time, time); }

    /// `Additive`.
    Sprite& additive(double start_time, double end_time) {
        return parameter("Additive", start_time, end_time);
    }

    /// `Additive` (instant).
    Sprite& additive(double time) { return additive(time, time); }

    /// `Anchor`: an animatable origin offset in texture pixels.
    Sprite& anchor(double start_time, double end_time, Vector2 start, Vector2 end, const std::string& easing = "None") {
        return add("anchor", start_time, end_time, easing, vec(start), vec(end));
    }

    /// `Anchor` (easing-first).
    Sprite& anchor(const std::string& easing, double start_time, double end_time, Vector2 start, Vector2 end) {
        return add("anchor", start_time, end_time, easing, vec(start), vec(end));
    }

    /// `Anchor` with a cubic-bezier easing.
    Sprite& anchor(const CubicBezierEasing& easing, double start_time, double end_time, Vector2 start, Vector2 end) {
        return add("anchor", start_time, end_time, easing, vec(start), vec(end));
    }

    /// `Anchor` with `{x1, y1, x2, y2}` cubic-bezier control points.
    Sprite& anchor(std::initializer_list<double> easing, double start_time, double end_time, Vector2 start, Vector2 end) {
        return anchor(cubic_bezier_from_points(easing), start_time, end_time, start, end);
    }

    /// `Anchor` (instant).
    Sprite& anchor(double time, Vector2 point) {
        return add("anchor", time, time, "None", vec(point), vec(point));
    }

    /// Sets a constant origin offset.
    Sprite& set_anchor(Vector2 point) {
        return add("anchor", 0, 0, "None", vec(point), vec(point));
    }

    /// The sampled origin offset at a time (`AnchorAt`).
    Vector2 anchor_at(double time) { return parse_vec2(state_at(time).at("anchor")); }

    /// `StartLoopGroup`.
    Sprite& start_loop_group(double start_time, double count) {
        sb_->exec("Sprite.startLoopGroup", "{\"layer\":" + std::to_string(layer_) + ",\"sprite\":" + std::to_string(sprite_)
                                             + ",\"startTime\":" + detail::number(start_time) + ",\"count\":" + detail::number(count) + "}");
        return *this;
    }

    /// `EndGroup`.
    Sprite& end_group() {
        sb_->exec("Sprite.endGroup", "{\"layer\":" + std::to_string(layer_) + ",\"sprite\":" + std::to_string(sprite_) + "}");
        return *this;
    }

    /// The sampled position at a time (`PositionAt`).
    Vector2 position_at(double time) { return parse_vec2(state_at(time).at("position")); }

    /// The sampled opacity at a time (`OpacityAt`).
    double opacity_at(double time) { return state_at(time).at("opacity").number(); }

    int layer() const { return layer_; }
    int sprite() const { return sprite_; }

private:
    std::string handle_json() const {
        return "{\"layer\":" + std::to_string(layer_) + ",\"sprite\":" + std::to_string(sprite_) + "}";
    }

    Json state_at(double time) {
        return sb_->exec("Sprite.stateAt", "{\"layer\":" + std::to_string(layer_) + ",\"sprite\":" + std::to_string(sprite_)
                                                   + ",\"time\":" + detail::number(time) + "}");
    }

    Sprite& add(const std::string& kind, double start_time, double end_time, const std::string& easing,
                const std::string& start, const std::string& end) {
        sb_->exec("Sprite.command", "{\"kind\":" + detail::quote(kind) + ",\"layer\":" + std::to_string(layer_)
                                     + ",\"sprite\":" + std::to_string(sprite_) + ",\"startTime\":" + detail::number(start_time)
                                     + ",\"endTime\":" + detail::number(end_time) + ",\"easing\":" + detail::quote(easing)
                                     + ",\"start\":" + start + ",\"end\":" + end + "}");
        return *this;
    }

    Sprite& add(const std::string& kind, double start_time, double end_time, const CubicBezierEasing& easing,
                const std::string& start, const std::string& end, const std::string& parameter = "") {
        return add_bezier(kind, start_time, end_time, easing, start, end, parameter);
    }

    Sprite& add_bezier(const std::string& kind, double start_time, double end_time, const CubicBezierEasing& easing,
                       const std::string& start, const std::string& end, const std::string& parameter) {
        std::string body = "{\"kind\":" + detail::quote(kind) + ",\"layer\":" + std::to_string(layer_)
            + ",\"sprite\":" + std::to_string(sprite_) + ",\"startTime\":" + detail::number(start_time)
            + ",\"endTime\":" + detail::number(end_time) + ",\"easing\":\"None\",\"cubicBezier\":"
            + cubic_bezier_json(easing) + ",\"start\":" + start + ",\"end\":" + end;
        if (!parameter.empty()) body += ",\"parameter\":" + detail::quote(parameter);
        body += "}";
        sb_->exec("Sprite.command", body);
        return *this;
    }

    static std::string vec(Vector2 value) {
        return "{\"x\":" + detail::number(value.x) + ",\"y\":" + detail::number(value.y) + "}";
    }

    static std::string color_json(Color4 value) {
        return "{\"r\":" + detail::number(value.r) + ",\"g\":" + detail::number(value.g)
               + ",\"b\":" + detail::number(value.b) + ",\"a\":" + detail::number(value.a) + "}";
    }

    Runtime* sb_;
    int layer_;
    int sprite_;
};

}  // namespace osbtk::sdk
