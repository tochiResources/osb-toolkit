// Procedural library: generating projected sprite cells from a source bitmap.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        examples::TempDir temp("libraries-procedural");
        const std::string shape_output = temp.file("shape.png");

        // Generate procedural sprite pieces from a source image: here a 2x2 grid projected through
        // the camera, written to the output folder.
        const auto procedural = examples::attempt("Procedural.generate", [&] {
            osbtk::osb_client::RenderShapesOptions render;
            render.width = 32;
            render.height = 32;
            render.output = shape_output;
            osbtk::osb_client::Shape shape;
            shape.kind = "Rect";
            shape.center = {16.0, 16.0};
            shape.size = {16.0, 16.0};
            osbtk::osb_client::RgbaColor fill;
            fill.r = 255;
            fill.g = 80;
            fill.b = 40;
            fill.a = 255;
            shape.fill = fill;
            render.shapes.push_back(shape);
            osbtk::osb_client::ImageGen::render_shapes(render);

            // The generated C++ option struct stores `projection` as a string;
            // send the tagged projection object directly through the public bridge.
            const std::string out_dir = temp.file("procedural");

            const std::string request =
                "{\"op\":\"Procedural.generate\",\"anchor\":[0.5,0.5],"
                "\"bitmapSize\":{\"x\":100,\"y\":100},\"context\":" +
                osbtk::osb_client::json(examples::camera_context()) +
                ",\"projection\":{\"mode\":\"grid\",\"slicesX\":2,\"slicesY\":2},"
                "\"sourcePath\":" +
                osbtk::sdk::detail::quote(shape_output) +
                ",\"outDir\":" + osbtk::sdk::detail::quote(out_dir) + "}";

            const osbtk::sdk::Json result = osbtk::sdk::detail::parse_json(lib.exec(request));

            if (const osbtk::sdk::Json* error = result.find("error"); error != nullptr) {
                throw std::runtime_error("osbtk: " + error->string());
            }

            return static_cast<int>(result.at("cells").array().size());
        });

        if (procedural.ok) {
            examples::print_field("procedural", procedural.value);
        } else {
            examples::print_field("procedural", procedural.error);
        }
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
