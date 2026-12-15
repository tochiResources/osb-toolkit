// Origin helper client: vectors, bounds, anchor resolution and 3D anchors.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        auto& origin = client.origin;

        osbtk::osb_client::HelperOptions call;
        call.name = "origin.resolveAnchor";
        call.input_json =
            R"({"origin":"Centre","anchorOffset":{"x":10,"y":-5},"width":100,"height":100})";
        const auto called = examples::attempt("Origin.call", [&] { return origin.call(call); });
        if (called.ok) {
            examples::print_field("call", called.value);
        } else {
            examples::print_field("call", called.error);
        }

        osbtk::osb_client::OriginHelperOptions options;
        options.origin = osbtk::sdk::OsbOrigin::Centre;
        options.width = 100.0;
        options.height = 100.0;
        examples::print_field("getOriginVector", origin.get_origin_vector(options));

        options = {};
        options.position = osbtk::sdk::Vector2{427.0, 240.0};
        options.size = osbtk::sdk::Vector2{100.0, 100.0};
        options.origin_offset = osbtk::sdk::Vector2{50.0, 50.0};
        examples::print_field("inScreenBounds", origin.in_screen_bounds(options));

        options = {};
        options.origin = osbtk::sdk::OsbOrigin::Centre;
        options.anchor = osbtk::sdk::Vector3{10.0, -5.0, 0.0};
        options.width = 100.0;
        options.height = 100.0;
        examples::print_field("resolveAnchor", origin.resolve_anchor(options));

        options = {};
        options.origin = osbtk::sdk::OsbOrigin::Centre;
        options.anchor = osbtk::sdk::Vector3{10.0, -5.0, 42.0};
        options.width = 100.0;
        options.height = 100.0;
        examples::print_field("resolveAnchor3d", origin.resolve_anchor3d(options));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
