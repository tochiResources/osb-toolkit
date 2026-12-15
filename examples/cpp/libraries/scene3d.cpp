// 3D scene value library: nodes, sprites, lines, triangles, meshes, cameras and baking.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        // The generated `Scene3d.createNode` wrapper sends an empty body; the
        // raw request preserves the layer and name options.
        const osbtk::sdk::Json node =
            examples::raw_call(lib, "Scene3d.createNode",
                               R"({"layer":"Foreground","name":"root3d"})");

        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto& generator = sb;
                osbtk::osb_client::GeneratorSpriteCreateOptions sprite_options;
                sprite_options.dimension = "scene3d";
                sprite_options.texture_path = "sb/dot3d.png";
                sprite_options.origin3d = 4;
                const osbtk::sdk::Json sprite = generator.create_sprite(sprite_options).at("node3d");

                osbtk::osb_client::Line3dCreateOptions line_options;
                line_options.texture_path = "sb/line3d.png";
                const osbtk::sdk::Json line = osbtk::osb_client::Scene3d::create_line(line_options);

                osbtk::osb_client::Triangle3dCreateOptions triangle_options;
                triangle_options.texture_path = "sb/tri3d.png";
                const osbtk::sdk::Json triangle = osbtk::osb_client::Scene3d::create_triangle(triangle_options);

                osbtk::osb_client::Mesh3dCreateOptions mesh_options;
                mesh_options.name = "mesh3d";
                const osbtk::sdk::Json mesh = osbtk::osb_client::Scene3d::create_mesh(mesh_options);

                const osbtk::sdk::Json camera =
                    examples::raw_call(lib, "Scene3d.createCamera", "{}");

                osbtk::osb_client::Scene3dAddChildOptions add_sprite;
                add_sprite.scene_json =
                    "{\"nodes\":[" + examples::json_text(node) + "],\"camera\":" +
                    examples::json_text(camera) + "}";
                add_sprite.child_json = examples::json_text(sprite);
                osbtk::sdk::Json scene = osbtk::osb_client::Scene3d::add_child(add_sprite);

                osbtk::osb_client::Scene3dAddChildOptions add_child;
                add_child.scene_json = examples::json_text(scene);
                add_child.child_json = examples::json_text(line);
                scene = osbtk::osb_client::Scene3d::add_child(add_child);
                add_child.scene_json = examples::json_text(scene);
                add_child.child_json = examples::json_text(triangle);
                scene = osbtk::osb_client::Scene3d::add_child(add_child);
                add_child.scene_json = examples::json_text(scene);
                add_child.child_json = examples::json_text(mesh);
                const osbtk::sdk::Json complete = osbtk::osb_client::Scene3d::add_child(add_child);

                osbtk::osb_client::Scene3dGenerateOptions generate;
                generate.input_json = examples::json_text(complete);
                const osbtk::sdk::Json baked = osbtk::osb_client::Scene3d::generate(generate);

                osbtk::osb_client::Scene3dTimeRangeOptions range_options;
                range_options.scene_json = examples::json_text(complete);
                const osbtk::sdk::Json range = osbtk::osb_client::Scene3d::time_range(range_options);

                examples::print_field("sprites", static_cast<int>(baked.at("sprites").array().size()));
                examples::print_field("range", range);
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
