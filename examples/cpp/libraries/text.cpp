// Text library: laying out glyphs into a layout and a 3D plane.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::osb_client::TextLayoutOptions options;
        options.text = "AB";
        options.atlas.line_height = 16.0;
        options.atlas.glyphs =
            R"({"A":{"sprite":"sb/a.png","advance":12,"width":10,"height":12},)"
            R"("B":{"sprite":"sb/b.png","advance":11,"width":10,"height":12}})";

        const osbtk::sdk::Json layout = osbtk::osb_client::Text::layout(options);
        const osbtk::sdk::Json plane = osbtk::osb_client::Text::plane(options);
        examples::print_field("layout", static_cast<int>(layout.at("glyphs").array().size()));
        if (const auto* kind = plane.find("kind"); kind != nullptr) {
            examples::print_field("plane", kind->string());
        } else {
            examples::print_field("plane", plane);
        }
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
