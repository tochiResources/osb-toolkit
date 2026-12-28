// 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::osb_client::Scene2d scene;
        osbtk::osb_client::Node2dCreateOptions node_options;
        node_options.layer = osbtk::sdk::OsbLayer::Foreground;
        node_options.name = "root";

        // A 2D scene is a tree of nodes; each passes its transform on to its children.
        const osbtk::osb_client::Node2d root = scene.create_node(node_options);

        osbtk::osb_client::Layer2dSpriteCreateOptions sprite_options;
        sprite_options.texture_path = "sb/dot.png";
        sprite_options.origin = osbtk::sdk::OsbOrigin::Centre;

        const osbtk::osb_client::Sprite2d sprite = scene.get_layer2d(
            "main"
        ).create_sprite(sprite_options);

        osbtk::osb_client::Layer2dLineCreateOptions line_options;
        line_options.texture_path = "sb/line.png";
        line_options.origin = osbtk::sdk::OsbOrigin::CentreLeft;
        line_options.bitmap_size = std::vector<double>{100.0, 100.0};
        const osbtk::osb_client::Line2d line = scene.get_layer2d("main").create_line(line_options);

        osbtk::osb_client::Layer2dTriangleCreateOptions triangle_options;
        triangle_options.texture_path = "sb/tri.png";
        triangle_options.origin = osbtk::sdk::OsbOrigin::TopLeft;
        triangle_options.bitmap_size = std::vector<double>{100.0, 100.0};

        const osbtk::osb_client::Triangle2d triangle = scene.get_layer2d(
            "main"
        ).create_triangle(triangle_options);

        osbtk::osb_client::Layer2dMeshCreateOptions mesh_options;
        mesh_options.texture_path = "sb/mesh.png";
        mesh_options.origin = osbtk::sdk::OsbOrigin::TopLeft;
        mesh_options.bitmap_size = std::vector<double>{100.0, 100.0};
        const osbtk::osb_client::Mesh2d mesh = scene.get_layer2d("main").create_mesh(mesh_options);

        osbtk::osb_client::Sprite2dModel sprite_model;
        sprite_model.texture_path = "sb/dot.png";
        sprite_model.origin = osbtk::sdk::OsbOrigin::Centre;
        osbtk::osb_client::Node2dModel sprite_child;
        sprite_child.sprite = sprite_model;

        osbtk::osb_client::Line2dModel line_model;
        line_model.texture_path = "sb/line.png";
        line_model.origin = osbtk::sdk::OsbOrigin::CentreLeft;
        line_model.bitmap_size = std::vector<double>{100.0, 100.0};
        osbtk::osb_client::Node2dModel line_child;
        line_child.line = line_model;

        osbtk::osb_client::Object2dModel root_model;
        root_model.layer = osbtk::sdk::OsbLayer::Foreground;
        root_model.name = "root";
        osbtk::osb_client::Object2dAddChildOptions add_sprite;
        add_sprite.child = sprite_child;
        osbtk::osb_client::Object2d root_object(root_model);
        osbtk::osb_client::Object2d with_sprite = root_object.add_child(add_sprite);
        osbtk::osb_client::Object2dAddChildOptions add_line;
        add_line.child = line_child;
        osbtk::osb_client::Object2d with_line = with_sprite.add_child(add_line);

        osbtk::osb_client::Scene2dModel scene_model;
        osbtk::osb_client::Node2dModel scene_root;
        scene_root.name = "root";
        scene_root.children = std::vector<osbtk::osb_client::Node2dModel>{sprite_child, line_child};
        scene_model.root = scene_root;
        osbtk::osb_client::Scene2d scene_client(scene_model);
        const osbtk::sdk::Json range = scene_client.time_range();

        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto& generator = sb;
                osbtk::osb_client::SceneGenerateOptions generate;
                generate.scene.scene2d = scene_model;

                // Bake the scene into storyboard sprites.
                const osbtk::sdk::Json baked = generator.generate_scene(generate);

                examples::print_field("root", root.value().is_object());
                examples::print_field("sprite", sprite.value().find("sprite") != nullptr);
                examples::print_field("line", line.value().find("line") != nullptr);
                examples::print_field("triangle", triangle.value().find("triangle") != nullptr);
                examples::print_field("mesh", mesh.value().find("mesh") != nullptr);

                examples::print_field(
                    "withSprite",
                    with_sprite.value().find("children") != nullptr
                );

                examples::print_field("withLine", with_line.value().find("children") != nullptr);

                examples::print_field(
                    "layers",
                    static_cast<int>(baked.at("layers").array().size())
                );

                examples::print_field("range", range);
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
