// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <initializer_list>
#include <optional>
#include <stdexcept>
#include <string>
#include <vector>
#include "json.hpp"

namespace osbtk::sdk {

// --- Typed models -------------------------------------------------------------

struct Vector2 {
    double x = 0.0;
    double y = 0.0;
};

struct Vector3 {
    double x = 0.0;
    double y = 0.0;
    double z = 0.0;
};

struct Vector4 {
    double x = 0.0;
    double y = 0.0;
    double z = 0.0;
    double w = 0.0;
};

struct Color4 {
    double r = 1.0;
    double g = 1.0;
    double b = 1.0;
    double a = 1.0;
};

/// A CSS-style cubic-bezier easing with optional amplification about linear.
struct CubicBezierEasing {
    double x1 = 0.0;
    double y1 = 0.0;
    double x2 = 0.0;
    double y2 = 0.0;
    std::optional<double> amplify;

    CubicBezierEasing() = default;
    CubicBezierEasing(double x1_value, double y1_value, double x2_value, double y2_value,
                      std::optional<double> amplify_value = std::nullopt)
        : x1(x1_value), y1(y1_value), x2(x2_value), y2(y2_value), amplify(amplify_value) {}
};

/// Creates a cubic-bezier easing from an `{x1, y1, x2, y2}` initializer list.
inline CubicBezierEasing cubic_bezier_from_points(std::initializer_list<double> points) {
    if (points.size() != 4) {
        throw std::invalid_argument("cubic-bezier easing needs four control points");
    }
    const double* values = points.begin();
    return CubicBezierEasing(values[0], values[1], values[2], values[3]);
}

/// Serializes a cubic-bezier easing as a JSON object.
inline std::string cubic_bezier_json(const CubicBezierEasing& value) {
    std::string out = "{\"x1\":" + detail::number(value.x1) + ",\"y1\":" + detail::number(value.y1)
        + ",\"x2\":" + detail::number(value.x2) + ",\"y2\":" + detail::number(value.y2);
    if (value.amplify) out += ",\"amplify\":" + detail::number(*value.amplify);
    out += "}";
    return out;
}

/// Sprite anchor origin (the wire value is the canonical name, e.g. "Centre").
enum class OsbOrigin { TopLeft, TopCentre, TopRight, CentreLeft, Centre, CentreRight, BottomLeft, BottomCentre, BottomRight };
enum class OsbLoopType { LoopOnce, LoopForever };
enum class OsbLayer { Background, Fail, Pass, Foreground, Overlay };
enum class ParameterType { FlipHorizontal, FlipVertical, Additive };
enum class HitObjectKind { Circle, Slider, Spinner, Hold };

inline const char* to_string(OsbOrigin value) {
    switch (value) {
        case OsbOrigin::TopLeft: return "TopLeft";
        case OsbOrigin::TopCentre: return "TopCentre";
        case OsbOrigin::TopRight: return "TopRight";
        case OsbOrigin::CentreLeft: return "CentreLeft";
        case OsbOrigin::Centre: return "Centre";
        case OsbOrigin::CentreRight: return "CentreRight";
        case OsbOrigin::BottomLeft: return "BottomLeft";
        case OsbOrigin::BottomCentre: return "BottomCentre";
        case OsbOrigin::BottomRight: return "BottomRight";
    }
    return "Centre";
}

inline const char* to_string(OsbLoopType value) {
    return value == OsbLoopType::LoopForever ? "LoopForever" : "LoopOnce";
}

inline const char* to_string(OsbLayer value) {
    switch (value) {
        case OsbLayer::Background: return "Background";
        case OsbLayer::Fail: return "Fail";
        case OsbLayer::Pass: return "Pass";
        case OsbLayer::Foreground: return "Foreground";
        case OsbLayer::Overlay: return "Overlay";
    }
    return "Background";
}

inline HitObjectKind hit_object_kind_from(const std::string& value) {
    if (value == "Slider") return HitObjectKind::Slider;
    if (value == "Spinner") return HitObjectKind::Spinner;
    if (value == "Hold") return HitObjectKind::Hold;
    return HitObjectKind::Circle;
}

struct Handle {
    int layer = 0;
    int sprite = 0;
};

struct SpriteState {
    Vector2 position;
    Vector2 scale;
    double rotation = 0.0;
    double opacity = 1.0;
    bool additive = false;
    Color4 color;
    /// Sampled origin offset in texture pixels (`Origins3d`).
    Vector2 anchor;
};

struct ControlPoint {
    double time = 0.0;
    double beat_duration = 0.0;
    double bpm = 0.0;
    bool timing_change = false;
};

struct HitObject {
    double start_time = 0.0;
    double end_time = 0.0;
    double x = 0.0;
    double y = 0.0;
    HitObjectKind kind = HitObjectKind::Circle;
};

struct Beatmap {
    std::string audio_filename;
    std::string title;
    std::string artist;
    std::string version;
    double approach_rate = 0.0;
    double circle_size = 0.0;
    std::vector<ControlPoint> timing_points;
    std::vector<HitObject> hit_objects;
};

inline Vector2 parse_vec2(const Json& json) {
    return Vector2{json.find("x") != nullptr ? json.at("x").number() : 0.0,
                json.find("y") != nullptr ? json.at("y").number() : 0.0};
}

inline Color4 parse_color(const Json& json) {
    return Color4{json.find("r") != nullptr ? json.at("r").number() : 1.0,
                  json.find("g") != nullptr ? json.at("g").number() : 1.0,
                  json.find("b") != nullptr ? json.at("b").number() : 1.0,
                  json.find("a") != nullptr ? json.at("a").number() : 1.0};
}

inline SpriteState parse_state(const Json& json) {
    SpriteState state;
    state.position = parse_vec2(json.at("position"));
    state.scale = parse_vec2(json.at("scale"));
    state.rotation = json.at("rotation").number();
    state.opacity = json.at("opacity").number();
    state.additive = json.at("additive").boolean();
    state.color = parse_color(json.at("color"));
    if (json.find("anchor") != nullptr) {
        state.anchor = parse_vec2(json.at("anchor"));
    }
    return state;
}

inline Beatmap parse_beatmap_json(const Json& json) {
    Beatmap beatmap;
    beatmap.audio_filename = json.find("audioFilename") != nullptr ? json.at("audioFilename").string() : "";
    beatmap.title = json.find("title") != nullptr ? json.at("title").string() : "";
    beatmap.artist = json.find("artist") != nullptr ? json.at("artist").string() : "";
    beatmap.version = json.find("version") != nullptr ? json.at("version").string() : "";
    beatmap.approach_rate = json.find("approachRate") != nullptr ? json.at("approachRate").number() : 0.0;
    beatmap.circle_size = json.find("circleSize") != nullptr ? json.at("circleSize").number() : 0.0;
    if (const Json* points = json.find("timingPoints"); points != nullptr && points->is_array()) {
        for (const Json& point : points->array()) {
            beatmap.timing_points.push_back(ControlPoint{
                point.at("time").number(),
                point.at("beatDuration").number(),
                point.at("bpm").number(),
                point.find("timingChange") != nullptr ? point.at("timingChange").boolean() : false,
            });
        }
    }
    if (const Json* objects = json.find("hitObjects"); objects != nullptr && objects->is_array()) {
        for (const Json& object : objects->array()) {
            beatmap.hit_objects.push_back(HitObject{
                object.at("startTime").number(),
                object.at("endTime").number(),
                object.at("x").number(),
                object.at("y").number(),
                hit_object_kind_from(object.find("kind") != nullptr ? object.at("kind").string() : ""),
            });
        }
    }
    return beatmap;
}

}  // namespace osbtk::sdk
