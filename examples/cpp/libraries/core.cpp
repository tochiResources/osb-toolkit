// Core concepts: version, easing, origin vectors, bounds and raw math.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        examples::print_field("version", osbtk::osb_client::Core::version());

        osbtk::osb_client::ApplyEasingOptions easing;
        easing.easing = "InQuad";
        easing.t = 0.5;
        examples::print_field("eased", osbtk::osb_client::Core::apply_easing(easing));

        osbtk::osb_client::EasingValueOptions custom;
        custom.t = 0.5;
        custom.cubic_bezier = osbtk::sdk::CubicBezierEasing(0.42, 0.0, 0.58, 1.0);
        examples::print_field("customEased", osbtk::osb_client::Core::easing_value(custom));

        osbtk::osb_client::GetOriginVectorOptions origin_options;
        origin_options.origin = osbtk::sdk::OsbOrigin::Centre;
        origin_options.width = 100.0;
        origin_options.height = 100.0;
        const osbtk::sdk::Vector2 origin_vector =
            osbtk::osb_client::Core::get_origin_vector(origin_options);
        examples::print_field("originVector", origin_vector);

        osbtk::osb_client::InScreenBoundsOptions bounds;
        bounds.position = {427.0, 240.0};
        bounds.size = {100.0, 100.0};
        bounds.rotation = 0.0;
        bounds.origin = origin_vector;
        examples::print_field("inBounds", osbtk::osb_client::Core::in_screen_bounds(bounds));

        // The generated MathOptions stores args as strings; use the raw bridge
        // request so the numeric/vector JSON arguments are preserved.
        examples::print_field(
            "math",
            examples::raw_call(lib, "Core.math",
                               R"({"name":"vec2.add","args":[{"x":1,"y":2},{"x":3,"y":4}]})"));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
