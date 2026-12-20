// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <algorithm>
#include <array>
#include <cmath>
#include <initializer_list>
#include <optional>
#include <stdexcept>
#include <string>
#include <variant>
#include <vector>
#include "json.hpp"

namespace osbtk::sdk {

// --- Typed models -------------------------------------------------------------

struct Vector2 {
    double x = 0.0;
    double y = 0.0;

    Vector2() = default;
    Vector2(double x_value, double y_value) : x(x_value), y(y_value) {}
    explicit Vector2(double value) : x(value), y(value) {}

    static const Vector2 Zero;
    static const Vector2 One;
    static const Vector2 UnitX;
    static const Vector2 UnitY;
    static Vector2 from_scalar(double value) { return Vector2{value, value}; }

    double length() const { return std::sqrt(x * x + y * y); }
    double length_squared() const { return x * x + y * y; }
    double dot(const Vector2& other) const { return x * other.x + y * other.y; }
    double distance(const Vector2& other) const { return (*this - other).length(); }
    Vector2 normalized() const { const double len = length(); return len == 0.0 ? *this : *this / len; }
    void normalize() { *this = normalized(); }
    Vector2 lerp(const Vector2& other, double amount) const {
        return Vector2{x + (other.x - x) * amount, y + (other.y - y) * amount};
    }
    Vector2 perpendicular() const { return Vector2{-y, x}; }
    Vector2 min(const Vector2& other) const { return Vector2{std::min(x, other.x), std::min(y, other.y)}; }
    Vector2 max(const Vector2& other) const { return Vector2{std::max(x, other.x), std::max(y, other.y)}; }
    Vector2 clamp(const Vector2& lower, const Vector2& upper) const {
        return Vector2{std::clamp(x, lower.x, upper.x), std::clamp(y, lower.y, upper.y)};
    }

    Vector2 operator+(const Vector2& rhs) const { return Vector2{x + rhs.x, y + rhs.y}; }
    Vector2 operator-(const Vector2& rhs) const { return Vector2{x - rhs.x, y - rhs.y}; }
    Vector2 operator-() const { return Vector2{-x, -y}; }
    Vector2 operator*(double factor) const { return Vector2{x * factor, y * factor}; }
    Vector2 operator*(const Vector2& rhs) const { return Vector2{x * rhs.x, y * rhs.y}; }
    Vector2 operator/(double factor) const { return Vector2{x / factor, y / factor}; }
};
inline const Vector2 Vector2::Zero{0.0, 0.0};
inline const Vector2 Vector2::One{1.0, 1.0};
inline const Vector2 Vector2::UnitX{1.0, 0.0};
inline const Vector2 Vector2::UnitY{0.0, 1.0};
inline Vector2 operator*(double factor, const Vector2& value) { return value * factor; }

struct Vector3 {
    double x = 0.0;
    double y = 0.0;
    double z = 0.0;

    Vector3() = default;
    Vector3(double x_value, double y_value, double z_value) : x(x_value), y(y_value), z(z_value) {}
    explicit Vector3(double value) : x(value), y(value), z(value) {}

    static const Vector3 Zero;
    static const Vector3 One;
    static const Vector3 UnitX;
    static const Vector3 UnitY;
    static const Vector3 UnitZ;
    static Vector3 from_scalar(double value) { return Vector3{value, value, value}; }

    double length() const { return std::sqrt(x * x + y * y + z * z); }
    double length_squared() const { return x * x + y * y + z * z; }
    double dot(const Vector3& other) const { return x * other.x + y * other.y + z * other.z; }
    Vector3 cross(const Vector3& other) const {
        return Vector3{y * other.z - z * other.y, z * other.x - x * other.z, x * other.y - y * other.x};
    }
    double distance(const Vector3& other) const { return (*this - other).length(); }
    Vector3 normalized() const { const double len = length(); return len == 0.0 ? *this : *this / len; }
    void normalize() { *this = normalized(); }
    Vector3 lerp(const Vector3& other, double amount) const {
        return Vector3{
            x + (other.x - x) * amount,
            y + (other.y - y) * amount,
            z + (other.z - z) * amount,
        };
    }
    Vector2 xy() const { return Vector2{x, y}; }

    Vector3 operator+(const Vector3& rhs) const { return Vector3{x + rhs.x, y + rhs.y, z + rhs.z}; }
    Vector3 operator-(const Vector3& rhs) const { return Vector3{x - rhs.x, y - rhs.y, z - rhs.z}; }
    Vector3 operator-() const { return Vector3{-x, -y, -z}; }
    Vector3 operator*(double factor) const { return Vector3{x * factor, y * factor, z * factor}; }
    Vector3 operator*(const Vector3& rhs) const { return Vector3{x * rhs.x, y * rhs.y, z * rhs.z}; }
    Vector3 operator/(double factor) const { return Vector3{x / factor, y / factor, z / factor}; }
};
inline const Vector3 Vector3::Zero{0.0, 0.0, 0.0};
inline const Vector3 Vector3::One{1.0, 1.0, 1.0};
inline const Vector3 Vector3::UnitX{1.0, 0.0, 0.0};
inline const Vector3 Vector3::UnitY{0.0, 1.0, 0.0};
inline const Vector3 Vector3::UnitZ{0.0, 0.0, 1.0};
inline Vector3 operator*(double factor, const Vector3& value) { return value * factor; }

struct Vector4 {
    double x = 0.0;
    double y = 0.0;
    double z = 0.0;
    double w = 0.0;

    Vector4() = default;
    Vector4(double x_value, double y_value, double z_value, double w_value)
        : x(x_value), y(y_value), z(z_value), w(w_value) {}
    explicit Vector4(double value) : x(value), y(value), z(value), w(value) {}

    static const Vector4 Zero;
    static const Vector4 One;
    static const Vector4 UnitX;
    static const Vector4 UnitY;
    static const Vector4 UnitZ;
    static const Vector4 UnitW;
    static Vector4 from_scalar(double value) { return Vector4{value, value, value, value}; }

    double length() const { return std::sqrt(x * x + y * y + z * z + w * w); }
    double length_squared() const { return x * x + y * y + z * z + w * w; }
    double dot(const Vector4& other) const { return x * other.x + y * other.y + z * other.z + w * other.w; }
    double distance(const Vector4& other) const { return (*this - other).length(); }
    Vector4 normalized() const { const double len = length(); return len == 0.0 ? *this : *this / len; }
    void normalize() { *this = normalized(); }
    Vector4 lerp(const Vector4& other, double amount) const {
        return Vector4{
            x + (other.x - x) * amount,
            y + (other.y - y) * amount,
            z + (other.z - z) * amount,
            w + (other.w - w) * amount,
        };
    }
    Vector3 xyz() const { return Vector3{x, y, z}; }

    Vector4 operator+(const Vector4& rhs) const { return Vector4{x + rhs.x, y + rhs.y, z + rhs.z, w + rhs.w}; }
    Vector4 operator-(const Vector4& rhs) const { return Vector4{x - rhs.x, y - rhs.y, z - rhs.z, w - rhs.w}; }
    Vector4 operator-() const { return Vector4{-x, -y, -z, -w}; }
    Vector4 operator*(double factor) const { return Vector4{x * factor, y * factor, z * factor, w * factor}; }
    Vector4 operator/(double factor) const { return Vector4{x / factor, y / factor, z / factor, w / factor}; }
};
inline const Vector4 Vector4::Zero{0.0, 0.0, 0.0, 0.0};
inline const Vector4 Vector4::One{1.0, 1.0, 1.0, 1.0};
inline const Vector4 Vector4::UnitX{1.0, 0.0, 0.0, 0.0};
inline const Vector4 Vector4::UnitY{0.0, 1.0, 0.0, 0.0};
inline const Vector4 Vector4::UnitZ{0.0, 0.0, 1.0, 0.0};
inline const Vector4 Vector4::UnitW{0.0, 0.0, 0.0, 1.0};
inline Vector4 operator*(double factor, const Vector4& value) { return value * factor; }

struct Color4 {
    double r = 1.0;
    double g = 1.0;
    double b = 1.0;
    double a = 1.0;

    Color4() = default;
    Color4(double r_value, double g_value, double b_value, double a_value = 1.0)
        : r(r_value), g(g_value), b(b_value), a(a_value) {}

    static const Color4 White;
    static const Color4 WHITE;
    static const Color4 Black;
    static const Color4 BLACK;
    static const Color4 Transparent;
    static const Color4 TRANSPARENT;
    static const Color4 Red;
    static const Color4 RED;
    static const Color4 Green;
    static const Color4 GREEN;
    static const Color4 Blue;
    static const Color4 BLUE;
    static const Color4 Yellow;
    static const Color4 Cyan;
    static const Color4 Magenta;
    static const Color4 Gray;

    static Color4 from_rgb(double r_value, double g_value, double b_value) {
        return Color4{r_value, g_value, b_value, 1.0};
    }
    static Color4 from_rgba8(int r_value, int g_value, int b_value, int a_value = 255) {
        return Color4{r_value / 255.0, g_value / 255.0, b_value / 255.0, a_value / 255.0};
    }
    static Color4 from_hsv(double hue, double saturation, double value, double alpha = 1.0) {
        if (saturation == 0.0) return Color4{value, value, value, alpha};
        const double h = (std::fmod(std::fmod(hue, 1.0) + 1.0, 1.0)) * 6.0;
        const int i = static_cast<int>(std::floor(h));
        const double f = h - i;
        const double p = value * (1.0 - saturation);
        const double q = value * (1.0 - saturation * f);
        const double t = value * (1.0 - saturation * (1.0 - f));
        switch (i % 6) {
            case 0: return Color4{value, t, p, alpha};
            case 1: return Color4{q, value, p, alpha};
            case 2: return Color4{p, value, t, alpha};
            case 3: return Color4{p, q, value, alpha};
            case 4: return Color4{t, p, value, alpha};
            default: return Color4{value, p, q, alpha};
        }
    }
    static Color4 from_hsb(double hue, double saturation, double brightness, double alpha = 1.0) {
        return from_hsv(hue, saturation, brightness, alpha);
    }
    Color4 lerp(const Color4& other, double amount) const {
        return Color4{
            r + (other.r - r) * amount,
            g + (other.g - g) * amount,
            b + (other.b - b) * amount,
            a + (other.a - a) * amount,
        };
    }
    std::array<int, 4> to_rgba8() const {
        return {
            static_cast<int>(std::lround(std::clamp(r, 0.0, 1.0) * 255.0)),
            static_cast<int>(std::lround(std::clamp(g, 0.0, 1.0) * 255.0)),
            static_cast<int>(std::lround(std::clamp(b, 0.0, 1.0) * 255.0)),
            static_cast<int>(std::lround(std::clamp(a, 0.0, 1.0) * 255.0)),
        };
    }
};
inline const Color4 Color4::White{1.0, 1.0, 1.0, 1.0};
inline const Color4 Color4::WHITE = Color4::White;
inline const Color4 Color4::Black{0.0, 0.0, 0.0, 1.0};
inline const Color4 Color4::BLACK = Color4::Black;
inline const Color4 Color4::Transparent{1.0, 1.0, 1.0, 0.0};
inline const Color4 Color4::TRANSPARENT = Color4::Transparent;
inline const Color4 Color4::Red{1.0, 0.0, 0.0, 1.0};
inline const Color4 Color4::RED = Color4::Red;
inline const Color4 Color4::Green{0.0, 1.0, 0.0, 1.0};
inline const Color4 Color4::GREEN = Color4::Green;
inline const Color4 Color4::Blue{0.0, 0.0, 1.0, 1.0};
inline const Color4 Color4::BLUE = Color4::Blue;
inline const Color4 Color4::Yellow{1.0, 1.0, 0.0, 1.0};
inline const Color4 Color4::Cyan{0.0, 1.0, 1.0, 1.0};
inline const Color4 Color4::Magenta{1.0, 0.0, 1.0, 1.0};
inline const Color4 Color4::Gray{0.5, 0.5, 0.5, 1.0};

/// A CSS-style cubic-bezier easing with an intensity multiplier about linear.
struct CubicBezierEasing {
    double x1 = 0.0;
    double y1 = 0.0;
    double x2 = 1.0;
    double y2 = 1.0;
    double intensity = 1.0;

    CubicBezierEasing() = default;
    CubicBezierEasing(double x1_value, double y1_value, double x2_value, double y2_value,
                      double intensity_value = 1.0)
        : x1(x1_value), y1(y1_value), x2(x2_value), y2(y2_value), intensity(intensity_value) {}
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
    return "{\"x1\":" + detail::number(value.x1) + ",\"y1\":" + detail::number(value.y1)
        + ",\"x2\":" + detail::number(value.x2) + ",\"y2\":" + detail::number(value.y2)
        + ",\"intensity\":" + detail::number(value.intensity) + "}";
}

/// The 35 osu! storyboard easing functions.
enum class OsbEasing {
    None, Out, In, InQuad, OutQuad, InOutQuad, InCubic, OutCubic, InOutCubic,
    InQuart, OutQuart, InOutQuart, InQuint, OutQuint, InOutQuint,
    InSine, OutSine, InOutSine, InExpo, OutExpo, InOutExpo,
    InCirc, OutCirc, InOutCirc, InElastic, OutElastic, OutElasticHalf,
    OutElasticQuarter, InOutElastic, InBack, OutBack, InOutBack,
    InBounce, OutBounce, InOutBounce
};

inline const char* to_string(OsbEasing value) {
    switch (value) {
        case OsbEasing::None: return "None";
        case OsbEasing::Out: return "Out";
        case OsbEasing::In: return "In";
        case OsbEasing::InQuad: return "InQuad";
        case OsbEasing::OutQuad: return "OutQuad";
        case OsbEasing::InOutQuad: return "InOutQuad";
        case OsbEasing::InCubic: return "InCubic";
        case OsbEasing::OutCubic: return "OutCubic";
        case OsbEasing::InOutCubic: return "InOutCubic";
        case OsbEasing::InQuart: return "InQuart";
        case OsbEasing::OutQuart: return "OutQuart";
        case OsbEasing::InOutQuart: return "InOutQuart";
        case OsbEasing::InQuint: return "InQuint";
        case OsbEasing::OutQuint: return "OutQuint";
        case OsbEasing::InOutQuint: return "InOutQuint";
        case OsbEasing::InSine: return "InSine";
        case OsbEasing::OutSine: return "OutSine";
        case OsbEasing::InOutSine: return "InOutSine";
        case OsbEasing::InExpo: return "InExpo";
        case OsbEasing::OutExpo: return "OutExpo";
        case OsbEasing::InOutExpo: return "InOutExpo";
        case OsbEasing::InCirc: return "InCirc";
        case OsbEasing::OutCirc: return "OutCirc";
        case OsbEasing::InOutCirc: return "InOutCirc";
        case OsbEasing::InElastic: return "InElastic";
        case OsbEasing::OutElastic: return "OutElastic";
        case OsbEasing::OutElasticHalf: return "OutElasticHalf";
        case OsbEasing::OutElasticQuarter: return "OutElasticQuarter";
        case OsbEasing::InOutElastic: return "InOutElastic";
        case OsbEasing::InBack: return "InBack";
        case OsbEasing::OutBack: return "OutBack";
        case OsbEasing::InOutBack: return "InOutBack";
        case OsbEasing::InBounce: return "InBounce";
        case OsbEasing::OutBounce: return "OutBounce";
        case OsbEasing::InOutBounce: return "InOutBounce";
    }
    return "None";
}

/// A named easing wrapper with an intensity multiplier.
struct Easing {
    OsbEasing value = OsbEasing::None;
    double intensity = 1.0;

    Easing() = default;
    Easing(OsbEasing value_value, double intensity_value = 1.0)
        : value(value_value), intensity(intensity_value) {}
};

/// Serializes a named easing wrapper as a JSON object.
inline std::string easing_json(const Easing& value) {
    return "{\"value\":" + detail::quote(to_string(value.value))
        + ",\"intensity\":" + detail::number(value.intensity) + "}";
}

/// An easing value accepted by storyboard commands.
using EasingValue = std::variant<OsbEasing, Easing, CubicBezierEasing>;

/// Serializes an easing value as its wire JSON representation.
inline std::string easing_value_json(const EasingValue& value) {
    if (std::holds_alternative<OsbEasing>(value)) {
        return detail::quote(to_string(std::get<OsbEasing>(value)));
    }
    if (std::holds_alternative<Easing>(value)) {
        return easing_json(std::get<Easing>(value));
    }
    return cubic_bezier_json(std::get<CubicBezierEasing>(value));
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

/// The color space a color helper operates in.
enum class ColorSpace { Rgb, Hsl, Hsb, Hwb };

inline const char* to_string(ColorSpace value) {
    switch (value) {
        case ColorSpace::Rgb: return "rgb";
        case ColorSpace::Hsl: return "hsl";
        case ColorSpace::Hsb: return "hsb";
        case ColorSpace::Hwb: return "hwb";
    }
    return "rgb";
}

/// A named color operation accepted by Color.apply / Color.applyChannel.
enum class ColorApplyOp {
    Lighten, Darken, Saturate, Desaturate, AdjustHue, RotateHue, Complement, Grayscale, Invert,
    Mix, Tint, Shade, Opacify, FadeIn, Transparentize, FadeOut, WithAlpha, Fade, SetComponent
};

inline const char* to_string(ColorApplyOp value) {
    switch (value) {
        case ColorApplyOp::Lighten: return "lighten";
        case ColorApplyOp::Darken: return "darken";
        case ColorApplyOp::Saturate: return "saturate";
        case ColorApplyOp::Desaturate: return "desaturate";
        case ColorApplyOp::AdjustHue: return "adjustHue";
        case ColorApplyOp::RotateHue: return "rotateHue";
        case ColorApplyOp::Complement: return "complement";
        case ColorApplyOp::Grayscale: return "grayscale";
        case ColorApplyOp::Invert: return "invert";
        case ColorApplyOp::Mix: return "mix";
        case ColorApplyOp::Tint: return "tint";
        case ColorApplyOp::Shade: return "shade";
        case ColorApplyOp::Opacify: return "opacify";
        case ColorApplyOp::FadeIn: return "fadeIn";
        case ColorApplyOp::Transparentize: return "transparentize";
        case ColorApplyOp::FadeOut: return "fadeOut";
        case ColorApplyOp::WithAlpha: return "withAlpha";
        case ColorApplyOp::Fade: return "fade";
        case ColorApplyOp::SetComponent: return "setComponent";
    }
    return "lighten";
}

/// A named color in the OpenTK color palette.
enum class ColorName {
    White, Black, Transparent, Red, Green, Blue, Yellow, Cyan, Magenta, Orange, Purple, Gray,
    Pink, Brown, Lime, Teal, Navy, Maroon, Olive, Silver, Gold, Indigo, Violet, Crimson, Salmon,
    Turquoise, SkyBlue, RoyalBlue, SlateGray, Snow
};

inline const char* to_string(ColorName value) {
    switch (value) {
        case ColorName::White: return "White";
        case ColorName::Black: return "Black";
        case ColorName::Transparent: return "Transparent";
        case ColorName::Red: return "Red";
        case ColorName::Green: return "Green";
        case ColorName::Blue: return "Blue";
        case ColorName::Yellow: return "Yellow";
        case ColorName::Cyan: return "Cyan";
        case ColorName::Magenta: return "Magenta";
        case ColorName::Orange: return "Orange";
        case ColorName::Purple: return "Purple";
        case ColorName::Gray: return "Gray";
        case ColorName::Pink: return "Pink";
        case ColorName::Brown: return "Brown";
        case ColorName::Lime: return "Lime";
        case ColorName::Teal: return "Teal";
        case ColorName::Navy: return "Navy";
        case ColorName::Maroon: return "Maroon";
        case ColorName::Olive: return "Olive";
        case ColorName::Silver: return "Silver";
        case ColorName::Gold: return "Gold";
        case ColorName::Indigo: return "Indigo";
        case ColorName::Violet: return "Violet";
        case ColorName::Crimson: return "Crimson";
        case ColorName::Salmon: return "Salmon";
        case ColorName::Turquoise: return "Turquoise";
        case ColorName::SkyBlue: return "SkyBlue";
        case ColorName::RoyalBlue: return "RoyalBlue";
        case ColorName::SlateGray: return "SlateGray";
        case ColorName::Snow: return "Snow";
    }
    return "White";
}

/// The kind accepted by a sprite/group command request.
enum class CommandRequestKind {
    Move, MoveX, MoveY, Scale, ScaleVec, Rotate, Fade, Color, ColorHsb, Parameter, FlipH, FlipV,
    Additive, Anchor
};

inline const char* to_string(CommandRequestKind value) {
    switch (value) {
        case CommandRequestKind::Move: return "move";
        case CommandRequestKind::MoveX: return "moveX";
        case CommandRequestKind::MoveY: return "moveY";
        case CommandRequestKind::Scale: return "scale";
        case CommandRequestKind::ScaleVec: return "scaleVec";
        case CommandRequestKind::Rotate: return "rotate";
        case CommandRequestKind::Fade: return "fade";
        case CommandRequestKind::Color: return "color";
        case CommandRequestKind::ColorHsb: return "colorHsb";
        case CommandRequestKind::Parameter: return "parameter";
        case CommandRequestKind::FlipH: return "flipH";
        case CommandRequestKind::FlipV: return "flipV";
        case CommandRequestKind::Additive: return "additive";
        case CommandRequestKind::Anchor: return "anchor";
    }
    return "move";
}

/// How flatten operations reduce a command or keyframe channel to a constant.
enum class FlattenMode { Mean, First, Last, Value };

inline const char* to_string(FlattenMode value) {
    switch (value) {
        case FlattenMode::Mean: return "mean";
        case FlattenMode::First: return "first";
        case FlattenMode::Last: return "last";
        case FlattenMode::Value: return "value";
    }
    return "mean";
}

/// The component axis an axis-aware keyframe helper acts on.
enum class ChannelAxis { X, Y, Z, W };

inline const char* to_string(ChannelAxis value) {
    switch (value) {
        case ChannelAxis::X: return "x";
        case ChannelAxis::Y: return "y";
        case ChannelAxis::Z: return "z";
        case ChannelAxis::W: return "w";
    }
    return "x";
}

/// The filesystem context a generator request runs in.
enum class FilesystemContext { Native, Memory };

inline const char* to_string(FilesystemContext value) {
    return value == FilesystemContext::Memory ? "memory" : "native";
}

/// A slider curve type in .osu beatmap data.
enum class SliderCurveType { Linear, Bezier, Catmull, Perfect };

inline const char* to_string(SliderCurveType value) {
    switch (value) {
        case SliderCurveType::Linear: return "linear";
        case SliderCurveType::Bezier: return "bezier";
        case SliderCurveType::Catmull: return "catmull";
        case SliderCurveType::Perfect: return "perfect";
    }
    return "linear";
}

/// The legacy screen-orientation axis.
enum class LegacyAxis { Fixed, UnitX, UnitY };

inline const char* to_string(LegacyAxis value) {
    switch (value) {
        case LegacyAxis::Fixed: return "fixed";
        case LegacyAxis::UnitX: return "unitX";
        case LegacyAxis::UnitY: return "unitY";
    }
    return "unitX";
}

/// A video codec supported by the media encoder.
enum class VideoCodec {
    Libx264, Libx265, Libvpx, LibvpxVp9, LibaomAv1, H264Nvenc, HevcNvenc, Av1Nvenc, H264Qsv,
    HevcQsv, H264Amf, HevcAmf, Mpeg4, ProResKs, Gif
};

inline const char* to_string(VideoCodec value) {
    switch (value) {
        case VideoCodec::Libx264: return "libx264";
        case VideoCodec::Libx265: return "libx265";
        case VideoCodec::Libvpx: return "libvpx";
        case VideoCodec::LibvpxVp9: return "libvpx-vp9";
        case VideoCodec::LibaomAv1: return "libaom-av1";
        case VideoCodec::H264Nvenc: return "h264_nvenc";
        case VideoCodec::HevcNvenc: return "hevc_nvenc";
        case VideoCodec::Av1Nvenc: return "av1_nvenc";
        case VideoCodec::H264Qsv: return "h264_qsv";
        case VideoCodec::HevcQsv: return "hevc_qsv";
        case VideoCodec::H264Amf: return "h264_amf";
        case VideoCodec::HevcAmf: return "hevc_amf";
        case VideoCodec::Mpeg4: return "mpeg4";
        case VideoCodec::ProResKs: return "prores_ks";
        case VideoCodec::Gif: return "gif";
    }
    return "libx264";
}

/// An audio codec for an exported video's soundtrack.
enum class AudioCodec { Aac, Opus, Mp3, Flac, Pcm };

inline const char* to_string(AudioCodec value) {
    switch (value) {
        case AudioCodec::Aac: return "aac";
        case AudioCodec::Opus: return "opus";
        case AudioCodec::Mp3: return "mp3";
        case AudioCodec::Flac: return "flac";
        case AudioCodec::Pcm: return "pcm";
    }
    return "aac";
}

/// An encoder speed preset: faster encodes give bigger files at the same quality.
enum class VideoPreset {
    Ultrafast, Superfast, Veryfast, Faster, Fast, Medium, Slow, Slower, Veryslow
};

inline const char* to_string(VideoPreset value) {
    switch (value) {
        case VideoPreset::Ultrafast: return "ultrafast";
        case VideoPreset::Superfast: return "superfast";
        case VideoPreset::Veryfast: return "veryfast";
        case VideoPreset::Faster: return "faster";
        case VideoPreset::Fast: return "fast";
        case VideoPreset::Medium: return "medium";
        case VideoPreset::Slow: return "slow";
        case VideoPreset::Slower: return "slower";
        case VideoPreset::Veryslow: return "veryslow";
    }
    return "medium";
}

/// A pixel format accepted by the ffmpeg frame/video pipeline.
enum class PixelFormat {
    Yuv420p, Yuv422p, Yuv444p, Yuv420p10le, Yuv422p10le, Yuv444p10le, Nv12, Rgb24, Rgba, Bgra,
    Gray, Gray16le, Png
};

inline const char* to_string(PixelFormat value) {
    switch (value) {
        case PixelFormat::Yuv420p: return "yuv420p";
        case PixelFormat::Yuv422p: return "yuv422p";
        case PixelFormat::Yuv444p: return "yuv444p";
        case PixelFormat::Yuv420p10le: return "yuv420p10le";
        case PixelFormat::Yuv422p10le: return "yuv422p10le";
        case PixelFormat::Yuv444p10le: return "yuv444p10le";
        case PixelFormat::Nv12: return "nv12";
        case PixelFormat::Rgb24: return "rgb24";
        case PixelFormat::Rgba: return "rgba";
        case PixelFormat::Bgra: return "bgra";
        case PixelFormat::Gray: return "gray";
        case PixelFormat::Gray16le: return "gray16le";
        case PixelFormat::Png: return "png";
    }
    return "yuv420p";
}

/// A typed command endpoint value (`scalar`, `vector2` or `color`).
struct CommandValue {
    enum class Kind { Scalar, Vector2, Color };
    Kind kind = Kind::Scalar;
    double scalar = 0.0;
    Vector2 vector;
    Color4 color;

    CommandValue() = default;
    CommandValue(double value) : kind(Kind::Scalar), scalar(value) {}
    CommandValue(Vector2 value) : kind(Kind::Vector2), vector(value) {}
    CommandValue(Color4 value) : kind(Kind::Color), color(value) {}

    static CommandValue from_scalar(double value) { return CommandValue(value); }
    static CommandValue from_vector2(Vector2 value) { return CommandValue(value); }
    static CommandValue from_color(Color4 value) { return CommandValue(value); }
};

inline std::string command_value_json(const CommandValue& value) {
    switch (value.kind) {
        case CommandValue::Kind::Scalar:
            return "{\"kind\":\"scalar\",\"value\":" + detail::number(value.scalar) + "}";
        case CommandValue::Kind::Vector2:
            return "{\"kind\":\"vector2\",\"value\":{\"x\":" + detail::number(value.vector.x)
                + ",\"y\":" + detail::number(value.vector.y) + "}}";
        case CommandValue::Kind::Color:
            return "{\"kind\":\"color\",\"value\":{\"r\":" + detail::number(value.color.r)
                + ",\"g\":" + detail::number(value.color.g) + ",\"b\":" + detail::number(value.color.b)
                + ",\"a\":" + detail::number(value.color.a) + "}}";
    }
    return "{\"kind\":\"scalar\",\"value\":0}";
}

}  // namespace osbtk::sdk
