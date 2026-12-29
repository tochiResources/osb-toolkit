// Core concepts: version, easing, origin vectors, bounds and typed math.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        examples::print_field("version", osbtk::osb_client::Engine::version());

        osbtk::osb_client::ApplyEasingOptions easing;
        easing.easing = "InQuad";
        easing.t = 0.5;

        // Evaluate a named easing, or a custom cubic bezier one, at a progress from 0 to 1.
        examples::print_field("eased", osbtk::osb_client::Easing::apply_easing(easing));

        osbtk::osb_client::EasingValueOptions custom;
        custom.t = 0.5;
        custom.easing = osbtk::sdk::CubicBezierEasing(0.42, 0.0, 0.58, 1.0);
        examples::print_field("customEased", osbtk::osb_client::Easing::easing_value(custom));

        osbtk::osb_client::OriginGetOriginVectorOptions origin_options;
        origin_options.origin = osbtk::sdk::OsbOrigin::Centre;
        origin_options.width = 100.0;
        origin_options.height = 100.0;

        // Origins: the offset an origin puts on a sprite of a given size, and whether a sprite is
        // on screen.
        const osbtk::sdk::Vector2 origin_vector =
            osbtk::osb_client::Origin::get_origin_vector(origin_options);

        examples::print_field("originVector", origin_vector);

        osbtk::osb_client::OriginInScreenBoundsOptions bounds;
        bounds.position = {427.0, 240.0};
        bounds.size = {100.0, 100.0};
        bounds.rotation = 0.0;
        bounds.origin = origin_vector;
        examples::print_field("inBounds", osbtk::osb_client::Origin::in_screen_bounds(bounds));

        osbtk::osb_client::MathClampOptions clamp;
        clamp.value = 5.0;
        clamp.min = 0.0;
        clamp.max = 1.0;
        examples::print_field("clamp", osbtk::osb_client::Math::clamp(clamp));

        // Vectors and colors have their own bridge classes next to Math.
        examples::print_field("vec2Add",
                              osbtk::osb_client::core::Vector2::add(
                                  osbtk::sdk::Vector2::One,
                                  osbtk::sdk::Vector2{3.0, 4.0}
                              ));

        examples::print_field(
            "vec2Dot",
            osbtk::sdk::Vector2{1.0, 2.0}.dot(osbtk::sdk::Vector2{3.0, 4.0})
        );

        examples::print_field("vec2Length", osbtk::sdk::Vector2{3.0, 4.0}.length());

        examples::print_field("colorLerp",
                              osbtk::osb_client::Color::lerp(
                                  osbtk::sdk::Color4::Red,
                                  osbtk::sdk::Color4::Blue,
                                  0.5
                              ));

        examples::print_field(
            "colorMix",
            osbtk::sdk::Color4::Red.lerp(osbtk::sdk::Color4::Blue, 0.5)
        );

        examples::print_field("pi", osbtk::osb_client::Math::PI);
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
