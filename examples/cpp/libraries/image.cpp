// Image and ImageGen libraries: shape rendering, processing, info and atlases.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        examples::TempDir temp("libraries-image");
        const std::string shape_output = temp.file("shape.png");
        const std::string processed_path = temp.file("processed.png");

        const auto results = examples::attempt("Image/ImageGen", [&] {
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
            osbtk::osb_client::RgbaColor background;
            background.r = 0;
            background.g = 0;
            background.b = 0;
            background.a = 0;
            render.background = background;
            render.supersample = 2;

            // Draw a shape to a PNG to work on.
            const osbtk::sdk::Json rendered = osbtk::osb_client::ImageGen::render_shapes(render);

            osbtk::osb_client::ImageProcessOptions process;
            process.path = shape_output;
            process.output = processed_path;
            process.options.grayscale = true;
            const osbtk::sdk::Json processed = osbtk::osb_client::Image::process(process);

            osbtk::osb_client::PathOptions info_path;
            info_path.path = processed_path;
            const osbtk::sdk::Json info = osbtk::osb_client::Image::info(info_path);

            osbtk::osb_client::AtlasOptions atlas;
            atlas.max_width = 64;
            atlas.output = temp.file("atlas.png");
            atlas.paths = {shape_output, processed_path};
            atlas.padding = 1;

            // Pack several images into one atlas texture, with the position of each.
            const osbtk::sdk::Json packed = osbtk::osb_client::ImageGen::pack_atlas(atlas);

            std::string summary = "{\"rendered\":" +
                osbtk::sdk::detail::number(rendered.at("width").number()) +
                ",\"processed\":" +
                osbtk::sdk::detail::quote(processed.at("format").string()) +
                ",\"info\":" +
                osbtk::sdk::detail::number(info.at("width").number()) +
                ",\"atlas\":" + osbtk::osb_client::detail::encode_json(packed) + "}";

            return osbtk::sdk::detail::parse_json(summary);
        });

        if (results.ok) {
            examples::print_field("results", results.value);
        } else {
            examples::print_field("results", results.error);
        }
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
