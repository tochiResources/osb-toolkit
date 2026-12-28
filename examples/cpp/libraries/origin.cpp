// Origin helper client: vectors, bounds, anchor resolution and 3D anchors.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::osb_client::HelperOptions call;

        // Resolve an origin to an anchor point (0 to 1 on each axis), in 2D and 3D.
        call.name = "origin.resolveAnchor";

        call.input_json =
            R"({"origin":"Centre","anchorOffset":{"x":10,"y":-5},"width":100,"height":100})";

        const auto called = examples::attempt(
            "Origin.call",
            [&] { return osbtk::osb_client::Origin::call(call); }
        );

        if (called.ok) {
            examples::print_field("call", called.value);
        } else {
            examples::print_field("call", called.error);
        }

        osbtk::osb_client::OriginGetOriginVectorOptions get_origin_vector;
        get_origin_vector.origin = osbtk::sdk::OsbOrigin::Centre;
        get_origin_vector.width = 100.0;
        get_origin_vector.height = 100.0;

        // The offset from a sprite's top-left corner to its origin point, for a sprite of the given
        // size.
        examples::print_field(
            "getOriginVector", osbtk::osb_client::Origin::get_origin_vector(get_origin_vector));

        osbtk::osb_client::OriginInScreenBoundsOptions in_screen_bounds;
        in_screen_bounds.position = osbtk::sdk::Vector2{427.0, 240.0};
        in_screen_bounds.size = osbtk::sdk::Vector2{100.0, 100.0};
        in_screen_bounds.origin = osbtk::sdk::Vector2{50.0, 50.0};

        // Whether a sprite at a position, size and rotation shows on the widescreen playfield.
        examples::print_field(
            "inScreenBounds",
            osbtk::osb_client::Origin::in_screen_bounds(in_screen_bounds)
        );

        osbtk::osb_client::OriginResolveAnchorOptions resolve_anchor;
        resolve_anchor.origin = osbtk::sdk::OsbOrigin::Centre;
        resolve_anchor.anchor = osbtk::sdk::Vector2{10.0, -5.0};
        resolve_anchor.width = 100.0;
        resolve_anchor.height = 100.0;

        examples::print_field(
            "resolveAnchor",
            osbtk::osb_client::Origin::resolve_anchor(resolve_anchor)
        );

        osbtk::osb_client::OriginResolveAnchor3dOptions resolve_anchor_3d;
        resolve_anchor_3d.origin = osbtk::sdk::OsbOrigin::Centre;
        resolve_anchor_3d.anchor = osbtk::sdk::Vector3{10.0, -5.0, 42.0};
        resolve_anchor_3d.width = 100.0;
        resolve_anchor_3d.height = 100.0;

        examples::print_field(
            "resolveAnchor3d",
            osbtk::osb_client::Origin::resolve_anchor3d(resolve_anchor_3d)
        );
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
