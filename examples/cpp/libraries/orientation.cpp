// Orientation library: resolving sprite orientation against a 3D camera context.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        // The generated C++ option struct stores `orientation` as a string;
        // send the tagged orientation object directly through the public bridge.
        const std::string request =
            "{\"op\":\"Orientation.resolve\",\"orientation\":{\"mode\":\"legacy\",\"axis\":\"unitX\"},"
            "\"context\":" +
            osbtk::osb_client::json(examples::camera_context()) + "}";

        const osbtk::sdk::Json result = osbtk::sdk::detail::parse_json(lib.exec(request));

        if (const osbtk::sdk::Json* error = result.find("error"); error != nullptr) {
            throw std::runtime_error("osbtk: " + error->string());
        }

        examples::print_field("orientation", result);
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
