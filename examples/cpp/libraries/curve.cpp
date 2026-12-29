// Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::sdk::CurveSpec line;
        line.kind = osbtk::sdk::CurveKind::Bezier;

        line.points = {
            {0.0, 0.0},
            {25.0, 50.0},
            {75.0, 50.0},
            {100.0, 0.0},
        };

        osbtk::osb_client::CurveOptions curve_options;
        curve_options.curve = line;

        // Measure the curve: bounding box and length, then the point, tangent, normal and curvature
        // halfway along (t = 0.5).
        const osbtk::sdk::Box2 bounds = osbtk::osb_client::Curve::bounding_box(curve_options);

        examples::print_field("bounds", "{\"min\":{\"x\":" + std::to_string(bounds.min.x) +
                                            ",\"y\":" + std::to_string(bounds.min.y) +
                                            "},\"max\":{\"x\":" + std::to_string(bounds.max.x) +
                                            ",\"y\":" + std::to_string(bounds.max.y) + "}}");

        examples::print_field("length", osbtk::osb_client::Curve::length(curve_options));

        osbtk::osb_client::CurvePointOptions point_options;
        point_options.curve = line;
        point_options.t = 0.5;
        examples::print_field("point", osbtk::osb_client::Curve::point(point_options));
        examples::print_field("tangent", osbtk::osb_client::Curve::tangent(point_options));
        examples::print_field("normal", osbtk::osb_client::Curve::normal(point_options));
        examples::print_field("curvature", osbtk::osb_client::Curve::curvature(point_options));

        osbtk::osb_client::CurveSampleOptions sample_options;
        sample_options.curve = line;
        sample_options.count = 9;

        // `sample` returns evenly spaced points; `flatten` turns the curve into a polyline.
        const osbtk::sdk::PointList sample = osbtk::osb_client::Curve::sample(sample_options);
        examples::print_field("sample", static_cast<int>(sample.points.size()));

        examples::print_field("flatten",
                              static_cast<int>(
                                  osbtk::osb_client::Curve::flatten(curve_options).points.size()
                              ));

        osbtk::osb_client::CurveDistanceOptions distance_options;
        distance_options.curve = line;
        distance_options.point = {50.0, 20.0};

        // Distance from a point to the curve, and the curve offset sideways by a distance.
        examples::print_field("distance", osbtk::osb_client::Curve::distance_to(distance_options));

        osbtk::osb_client::CurveOffsetOptions offset_options;
        offset_options.curve = line;
        offset_options.distance = 4.0;

        examples::print_field("offset",
                              static_cast<int>(
                                  osbtk::osb_client::Curve::offset(offset_options).points.size()
                              ));

        osbtk::osb_client::ArcOptions arc_options;
        arc_options.center = {0.0, 0.0};
        arc_options.radius = 20.0;
        arc_options.start_angle = 0.0;
        arc_options.sweep_angle = 180.0;
        arc_options.count = 9;

        // Shape builders: an arc from a center, radius and angles, and an ellipse from its two
        // radii.
        examples::print_field(
            "arc",
            static_cast<int>(osbtk::osb_client::Curve::arc(arc_options).points.size())
        );

        osbtk::osb_client::EllipseOptions ellipse_options;
        ellipse_options.center = {0.0, 0.0};
        ellipse_options.radius_x = 20.0;
        ellipse_options.radius_y = 10.0;
        ellipse_options.count = 12;

        examples::print_field("ellipse",
                              static_cast<int>(
                                  osbtk::osb_client::Curve::ellipse(ellipse_options).points.size()
                              ));

        osbtk::osb_client::LineIntersectOptions intersect_options;
        intersect_options.a1 = {0.0, 0.0};
        intersect_options.a2 = {10.0, 10.0};
        intersect_options.b1 = {0.0, 10.0};
        intersect_options.b2 = {10.0, 0.0};

        examples::print_field(
            // Where two line segments cross.
            "intersection",
            osbtk::osb_client::Curve::line_intersect(intersect_options)
        );

        osbtk::osb_client::FitOptions fit_options;
        fit_options.points = sample.points;
        fit_options.tolerance = 0.5;

        // `fit` turns points back into a smooth bezier curve within a tolerance.
        const osbtk::sdk::Json fit = osbtk::osb_client::Curve::fit(fit_options);
        examples::print_field("fit", static_cast<int>(fit.at("curves").array().size()));

        osbtk::osb_client::StrokeOptions stroke_options;
        stroke_options.points = {{0.0, 0.0}, {10.0, 0.0}, {10.0, 10.0}};
        stroke_options.width = 2.0;
        stroke_options.closed = false;

        // `stroke` outlines a polyline at a width, giving the shape a sprite would cover.
        examples::print_field("stroke",
                              static_cast<int>(
                                  osbtk::osb_client::Curve::stroke(stroke_options).points.size()
                              ));

        const std::vector<osbtk::sdk::Vector2> subject = {
            {0.0, 0.0}, {10.0, 0.0}, {10.0, 10.0}, {0.0, 10.0}};

        const std::vector<osbtk::sdk::Vector2> clip = {
            {5.0, 0.0}, {15.0, 0.0}, {15.0, 10.0}, {5.0, 10.0}};

        osbtk::osb_client::BooleanOptions boolean_options;
        boolean_options.subject = subject;
        boolean_options.clip = clip;
        boolean_options.operation = osbtk::sdk::BooleanOperation::Intersection;

        // Polygon boolean operations (union, intersection, difference) between a subject and a clip
        // shape.
        const osbtk::sdk::Json boolean_result = osbtk::osb_client::Curve::boolean(boolean_options);

        examples::print_field("boolean",
                              static_cast<int>(boolean_result.at("contours").array().size()));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
