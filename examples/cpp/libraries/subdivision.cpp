// Subdivision library: tessellating a quad sprite against a projected grid.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        const auto subdivided = examples::attempt("Subdivision.sprite", [&] {
            // The generated C++ option struct stores `projection` as a string;
            // use the raw bridge request so the tagged JSON object is preserved.
            const std::string fields =
                "{\"anchor\":[0.5,0.5],\"bitmapSize\":{\"x\":100,\"y\":100},\"context\":" +
                osbtk::osb_client::json(examples::camera_context()) +
                ",\"projection\":{\"mode\":\"grid\",\"slicesX\":2,\"slicesY\":2}}";
            const osbtk::sdk::Json result =
                examples::raw_call(lib, "Subdivision.sprite", fields);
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
