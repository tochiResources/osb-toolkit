// Orientation library: resolving sprite orientation against a 3D camera context.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        // The generated C++ option struct stores `orientation` as a string;
        // use the raw bridge request so the tagged JSON object is preserved.
        const std::string fields =
            "{\"orientation\":{\"mode\":\"legacy\",\"axis\":\"unitX\"},\"context\":" +
            osbtk::osb_client::json(examples::camera_context()) + "}";
        examples::print_field("orientation",
                              examples::raw_call(lib, "Orientation.resolve", fields));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
