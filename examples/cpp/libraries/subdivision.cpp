// Subdivision library: tessellating a quad sprite against a projected grid.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());

        // Split a sprite into a grid of smaller sprites, so each piece can be projected on its own
        // (for 3D or warps).
        const auto subdivided = examples::attempt("Subdivision.sprite", [&] {
            // The generated C++ option struct stores `projection` as a string;
            // send the tagged projection object directly through the public bridge.
            const std::string request =
                "{\"op\":\"Subdivision.sprite\",\"anchor\":[0.5,0.5],"
                "\"bitmapSize\":{\"x\":100,\"y\":100},\"context\":" +
                osbtk::osb_client::json(examples::camera_context()) +
                ",\"projection\":{\"mode\":\"grid\",\"slicesX\":2,\"slicesY\":2}}";

            const osbtk::sdk::Json result = osbtk::sdk::detail::parse_json(lib.exec(request));

            if (const osbtk::sdk::Json* error = result.find("error"); error != nullptr) {
                throw std::runtime_error("osbtk: " + error->string());
            }

            return static_cast<int>(result.at("cells").array().size());
        });

        if (subdivided.ok) {
            examples::print_field("subdivided", subdivided.value);
        } else {
            examples::print_field("subdivided", subdivided.error);
        }
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
