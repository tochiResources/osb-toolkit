// 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::osb_client::Scene2dCreateNodeOptions node_options;
        node_options.layer = osbtk::sdk::OsbLayer::Foreground;
        node_options.name = "root";
        const osbtk::sdk::Json root = osbtk::osb_client::Scene2d::create_node(node_options);

        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto& generator = sb;
                osbtk::osb_client::GeneratorSpriteCreateOptions sprite_options;
                sprite_options.dimension = "scene2d";
                sprite_options.texture_path = "sb/dot.png";
                sprite_options.origin = osbtk::sdk::OsbOrigin::Centre;
                const osbtk::sdk::Json sprite = generator.create_sprite(sprite_options).at("node2d");
                // `Scene2d.createCamera` has no options; the raw request avoids the
                // generated wrapper passing an empty object body.
                const osbtk::sdk::Json camera =
                    examples::raw_call(lib, "Scene2d.createCamera", "{}");

                osbtk::osb_client::Line2dCreateOptions line_options;
                line_options.texture_path = "sb/line.png";
                line_options.origin = osbtk::sdk::OsbOrigin::CentreLeft;
                line_options.bitmap_size = std::vector<double>{100.0, 100.0};
                const osbtk::sdk::Json line = osbtk::osb_client::Line2d::create(line_options);

                osbtk::osb_client::Triangle2dCreateOptions triangle_options;
                triangle_options.texture_path = "sb/tri.png";
                triangle_options.origin = osbtk::sdk::OsbOrigin::TopLeft;
                triangle_options.bitmap_size = std::vector<double>{100.0, 100.0};
                const osbtk::sdk::Json triangle = osbtk::osb_client::Triangle2d::create(triangle_options);

                osbtk::osb_client::Mesh2dCreateOptions mesh_options;
                mesh_options.texture_path = "sb/mesh.png";
                mesh_options.origin = osbtk::sdk::OsbOrigin::TopLeft;
                mesh_options.bitmap_size = std::vector<double>{100.0, 100.0};
                const osbtk::sdk::Json mesh = osbtk::osb_client::Mesh2d::create(mesh_options);

                osbtk::osb_client::Scene2dAddChildOptions add_sprite;
                add_sprite.scene_json = "{\"root\":" + examples::json_text(root) + "}";
                add_sprite.child_json = examples::json_text(sprite);
                const osbtk::sdk::Json with_sprite = osbtk::osb_client::Scene2d::add_child(add_sprite);

                osbtk::osb_client::Scene2dAddChildOptions add_line;
                add_line.scene_json = examples::json_text(with_sprite);
                add_line.child_json = examples::json_text(line);
                const osbtk::sdk::Json with_line = osbtk::osb_client::Scene2d::add_child(add_line);

                osbtk::osb_client::Scene2dGenerateOptions generate;
                generate.input_json = examples::json_text(with_line);
                const osbtk::sdk::Json baked = osbtk::osb_client::Scene2d::generate(generate);

                osbtk::osb_client::Scene2dTimeRangeOptions range_options;
                range_options.scene_json = examples::json_text(with_line);
                const osbtk::sdk::Json range = osbtk::osb_client::Scene2d::time_range(range_options);

                examples::print_field("camera", camera.is_object());
                examples::print_field("triangle", triangle.find("triangle") != nullptr);
                examples::print_field("mesh", mesh.find("mesh") != nullptr);
                examples::print_field("layers", static_cast<int>(baked.at("layers").array().size()));
                examples::print_field("range", range);
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
