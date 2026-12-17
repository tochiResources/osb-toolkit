// Part of the hand-written C++ SDK layered over the native `osbtk` binding.
// This header is intentionally split by concern; include `osbtk/sdk.hpp` or
// `osbtk_sdk.hpp` for the complete SDK surface.
#pragma once

#include <stdexcept>
#include <string>
#include <utility>
#include <vector>
#include "../types.hpp"
#include "osbtk.hpp"

namespace osbtk::sdk {

/// The interpolation a control-point list is interpreted as.
enum class CurveKind { Linear, Quadratic, Cubic, Bezier, CatmullRom, BSpline, Nurbs };

inline const char* to_string(CurveKind value) {
    switch (value) {
        case CurveKind::Linear: return "Linear";
        case CurveKind::Quadratic: return "Quadratic";
        case CurveKind::Cubic: return "Cubic";
        case CurveKind::Bezier: return "Bezier";
        case CurveKind::CatmullRom: return "CatmullRom";
        case CurveKind::BSpline: return "BSpline";
        case CurveKind::Nurbs: return "Nurbs";
    }
    return "Linear";
}

/// A polygon boolean operation.
enum class BooleanOperation { Union, Intersection, Difference };

inline const char* to_string(BooleanOperation value) {
    switch (value) {
        case BooleanOperation::Union: return "union";
        case BooleanOperation::Intersection: return "intersection";
        case BooleanOperation::Difference: return "difference";
    }
    return "union";
}

/// A curve: the interpolation plus its control points.
struct CurveSpec {
    CurveKind kind = CurveKind::Linear;
    std::vector<Vector2> points;
    std::vector<double> weights;
    int degree = -1;
};

/// An axis-aligned 2D bounding box.
struct Box2 {
    Vector2 min;
    Vector2 max;

    Box2() = default;
    Box2(Vector2 min_value, Vector2 max_value) : min(min_value), max(max_value) {}

    static const Box2 Zero;
    static Box2 from_center_size(const Vector2& center, const Vector2& size) {
        const Vector2 half = size * 0.5;
        return Box2{center - half, center + half};
    }
    static Box2 from_points(const std::vector<Vector2>& points) {
        if (points.empty()) return Zero;
        Vector2 minimum = points.front();
        Vector2 maximum = points.front();
        for (const Vector2& point : points) {
            minimum = minimum.min(point);
            maximum = maximum.max(point);
        }
        return Box2{minimum, maximum};
    }
    double width() const { return max.x - min.x; }
    double height() const { return max.y - min.y; }
    Vector2 size() const { return max - min; }
    Vector2 half_size() const { return size() * 0.5; }
    Vector2 center() const { return (min + max) * 0.5; }
    bool contains(const Vector2& point) const {
        return point.x >= min.x && point.x <= max.x && point.y >= min.y && point.y <= max.y;
    }
    bool intersects(const Box2& other) const {
        return min.x <= other.max.x && max.x >= other.min.x && min.y <= other.max.y && max.y >= other.min.y;
    }
    Box2 inflated(const Vector2& amount) const { return Box2{min - amount, max + amount}; }
    Box2 translated(const Vector2& offset) const { return Box2{min + offset, max + offset}; }
};
inline const Box2 Box2::Zero{Vector2::Zero, Vector2::Zero};

/// A list of points (a curve sample or a simplified polyline).
struct PointList {
    std::vector<Vector2> points;
};

/// osu! storyboard field conventions.
struct StoryboardField {
    /// The compact 4:3 storyboard canvas size (640x480).
    static inline const Vector2 SizeCompact{640.0, 480.0};
    /// The widescreen 16:9 storyboard canvas size (854x480).
    static inline const Vector2 SizeWidescreen{854.0, 480.0};
    /// The compact storyboard bounds (0, 0) to (640, 480).
    static inline const Box2 BoundsCompact{Vector2{0.0, 0.0}, Vector2{640.0, 480.0}};
    /// The widescreen storyboard bounds (-107, 0) to (747, 480).
    static inline const Box2 BoundsWidescreen{Vector2{-107.0, 0.0}, Vector2{747.0, 480.0}};
    /// The storyboard canvas centre (320, 240).
    static inline const Vector2 Centre{320.0, 240.0};
    /// The storyboard height in pixels (480).
    static constexpr double Height = 480.0;
    /// The horizontal widescreen margin on each side of the compact canvas (107).
    static constexpr double OffsetWidescreen = 107.0;
};

/// osu! playfield conventions.
struct OsuPlayfield {
    /// The osu! playfield (editor grid) size (512x384).
    static inline const Vector2 Size{512.0, 384.0};
    /// The compact storyboard size (640x480).
    static inline const Vector2 StoryboardSize{640.0, 480.0};
    /// The widescreen storyboard size (854x480).
    static inline const Vector2 StoryboardWidescreenSize{854.0, 480.0};
    /// The playfield-to-storyboard offset (64, 56).
    static inline const Vector2 StoryboardOffset{64.0, 56.0};
    /// The base stacking offset per stack step at object scale 1 (6.4).
    static constexpr double HitobjectStackingOffset = 6.4;
    /// The base hit-object radius before circle-size scaling (64).
    static constexpr double ObjectRadius = 64.0;
    /// The storyboard centre (320, 240).
    static inline const Vector2 Centre{320.0, 240.0};
    /// The playfield centre in playfield coordinates (256, 192).
    static inline const Vector2 PlayfieldCentre{256.0, 192.0};
    /// The compact storyboard bounds (0, 0) to (640, 480).
    static inline const Box2 StoryboardBounds{Vector2{0.0, 0.0}, Vector2{640.0, 480.0}};
    /// The widescreen storyboard bounds (-107, 0) to (747, 480).
    static inline const Box2 StoryboardWidescreenBounds{Vector2{-107.0, 0.0}, Vector2{747.0, 480.0}};
};

/// The curve library: Bezier/Catmull-Rom curves, sampling, arc length, tangents,
/// bounding boxes and Douglas-Peucker simplification.
class Curve {
public:
    explicit Curve(const Library& library) : library_(&library) {}

    /// The arc length of a curve.
    double length(const CurveSpec& curve) const {
        return call("Curve.length", "{\"curve\":" + spec(curve) + "}").at("value").number();
    }

    /// The axis-aligned bounding box of a curve.
    Box2 bounding_box(const CurveSpec& curve) const {
        Json json = call("Curve.boundingBox", "{\"curve\":" + spec(curve) + "}");
        return Box2{parse_vec2(json.at("min")), parse_vec2(json.at("max"))};
    }

    /// The point at `t`, parametrically or by arc length.
    Vector2 point(const CurveSpec& curve, double t, bool by_arc_length = false) const {
        Json json = call("Curve.point", "{\"curve\":" + spec(curve) + ",\"t\":" + detail::number(t)
                                          + ",\"byArcLength\":" + (by_arc_length ? "true" : "false") + "}");
        return parse_vec2(json);
    }

    /// The unit tangent at `t`.
    Vector2 tangent(const CurveSpec& curve, double t) const {
        Json json = call("Curve.tangent", "{\"curve\":" + spec(curve) + ",\"t\":" + detail::number(t) + "}");
        return parse_vec2(json);
    }

    /// `count` points along the curve, parametrically or by arc length.
    PointList sample(const CurveSpec& curve, int count, bool by_arc_length = false) const {
        Json json = call("Curve.sample", "{\"curve\":" + spec(curve) + ",\"count\":" + std::to_string(count)
                                           + ",\"byArcLength\":" + (by_arc_length ? "true" : "false") + "}");
        return parse_points(json);
    }

    /// Simplifies a polyline with the Douglas-Peucker algorithm.
    PointList simplify(const std::vector<Vector2>& points, double tolerance) const {
        std::string body = "{\"points\":[";
        for (std::size_t index = 0; index < points.size(); ++index) {
            if (index != 0) {
                body += ",";
            }
            body += vec(points[index]);
        }
        body += "],\"tolerance\":" + detail::number(tolerance) + "}";
        return parse_points(call("Parsing.simplify", body));
    }

    /// The unit normal at `t`.
    Vector2 normal(const CurveSpec& curve, double t) const {
        Json json = call("Curve.normal", "{\"curve\":" + spec(curve) + ",\"t\":" + detail::number(t) + "}");
        return parse_vec2(json);
    }

    /// The curvature at `t`.
    double curvature(const CurveSpec& curve, double t) const {
        return call("Curve.curvature", "{\"curve\":" + spec(curve) + ",\"t\":" + detail::number(t) + "}")
            .at("value")
            .number();
    }

    /// The distance from `point` to the curve.
    double distance_to(const CurveSpec& curve, Vector2 point) const {
        Json json =
            call("Curve.distanceTo", "{\"curve\":" + spec(curve) + ",\"point\":" + vec(point) + "}");
        return json.at("value").number();
    }

    /// The polyline offset along the curve's local normal.
    PointList offset(const CurveSpec& curve, double distance) const {
        Json json = call("Curve.offset", "{\"curve\":" + spec(curve) + ",\"distance\":" + detail::number(distance) + "}");
        return parse_points(json);
    }

    /// Points along a circular arc.
    PointList arc(Vector2 center, double radius, double start_angle, double sweep_angle, int count) const {
        Json json = call("Curve.arc", "{\"center\":" + vec(center) + ",\"radius\":" + detail::number(radius)
                                         + ",\"startAngle\":" + detail::number(start_angle)
                                         + ",\"sweepAngle\":" + detail::number(sweep_angle)
                                         + ",\"count\":" + std::to_string(count) + "}");
        return parse_points(json);
    }

    /// Points around an ellipse.
    PointList ellipse(Vector2 center, double radius_x, double radius_y, int count) const {
        Json json = call("Curve.ellipse", "{\"center\":" + vec(center) + ",\"radiusX\":" + detail::number(radius_x)
                                             + ",\"radiusY\":" + detail::number(radius_y)
                                             + ",\"count\":" + std::to_string(count) + "}");
        return parse_points(json);
    }

    /// The intersection of two line segments (a JSON object with a nullable `point`).
    Json line_intersect(Vector2 a1, Vector2 a2, Vector2 b1, Vector2 b2) const {
        return call("Curve.lineIntersect", "{\"a1\":" + vec(a1) + ",\"a2\":" + vec(a2) + ",\"b1\":" + vec(b1)
                                         + ",\"b2\":" + vec(b2) + "}");
    }

    /// Fits cubic Bézier segments through a polyline (JSON with a `curves` array).
    Json fit(const std::vector<Vector2>& points, double tolerance) const {
        return call("Curve.fit", "{\"points\":" + point_array(points) + ",\"tolerance\":" + detail::number(tolerance) + "}");
    }

    /// Expands a polyline into a closed stroke outline.
    PointList stroke(const std::vector<Vector2>& points, double width, bool closed = false) const {
        return parse_points(call("Curve.stroke", "{\"points\":" + point_array(points) + ",\"width\":"
                                                      + detail::number(width) + ",\"closed\":"
                                                      + (closed ? "true" : "false") + "}"));
    }

    /// Applies a polygon boolean (JSON with a `contours` array).
    Json boolean(const std::vector<Vector2>& subject, const std::vector<Vector2>& clip,
                 BooleanOperation operation) const {
        return call("Curve.boolean", "{\"subject\":" + point_array(subject) + ",\"clip\":"
                                         + point_array(clip) + ",\"operation\":"
                                         + detail::quote(to_string(operation)) + "}");
    }

private:
    const Library* library_;

    static std::string vec(Vector2 value) {
        return "{\"x\":" + detail::number(value.x) + ",\"y\":" + detail::number(value.y) + "}";
    }

    static std::string spec(const CurveSpec& curve) {
        std::string body = "{\"kind\":" + detail::quote(to_string(curve.kind)) + ",\"points\":[";
        for (std::size_t index = 0; index < curve.points.size(); ++index) {
            if (index != 0) {
                body += ",";
            }
            body += vec(curve.points[index]);
        }
        body += "]";
        if (!curve.weights.empty()) {
            body += ",\"weights\":[";
            for (std::size_t index = 0; index < curve.weights.size(); ++index) {
                if (index != 0) {
                    body += ",";
                }
                body += detail::number(curve.weights[index]);
            }
            body += "]";
        }
        if (curve.degree >= 0) {
            body += ",\"degree\":" + std::to_string(curve.degree);
        }
        body += "}";
        return body;
    }

    static std::string point_array(const std::vector<Vector2>& points) {
        std::string body = "[";
        for (std::size_t index = 0; index < points.size(); ++index) {
            if (index != 0) {
                body += ",";
            }
            body += vec(points[index]);
        }
        body += "]";
        return body;
    }

    static PointList parse_points(const Json& json) {
        PointList list;
        if (const Json* points = json.find("points"); points != nullptr && points->is_array()) {
            for (const Json& point : points->array()) {
                list.points.push_back(parse_vec2(point));
            }
        }
        return list;
    }

    Json call(const std::string& op, const std::string& body) const {
        Json json = detail::parse_json(library_->exec("{\"op\":" + detail::quote(op) + "," + body.substr(1)));
        if (const Json* error = json.find("error"); error != nullptr) {
            throw std::runtime_error("osbtk: " + error->string());
        }
        return json;
    }
};

}  // namespace osbtk::sdk
