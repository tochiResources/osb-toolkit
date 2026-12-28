// Generator scene-value factories and scene baking.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());

        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto& generator = sb;

                osbtk::osb_client::Layer2dSpriteCreateOptions sprite_options;
                sprite_options.texture_path = "sb/dot.png";
                sprite_options.origin = osbtk::sdk::OsbOrigin::Centre;

                // 2D layers create sprites, lines, triangles and meshes that are baked when the
                // storyboard is generated.
                const osbtk::osb_client::Sprite2d sprite = generator.get_layer2d(
                    "Foreground"
                ).create_sprite(sprite_options);

                osbtk::osb_client::Layer2dLineCreateOptions line_options;
                line_options.texture_path = "sb/line.png";

                const osbtk::osb_client::Line2d line = generator.get_layer2d(
                    "Foreground"
                ).create_line(line_options);

                osbtk::osb_client::Layer2dTriangleCreateOptions triangle_options;
                triangle_options.texture_path = "sb/tri.png";

                const osbtk::osb_client::Triangle2d triangle = generator.get_layer2d(
                    "Foreground"
                ).create_triangle(triangle_options);

                osbtk::osb_client::Layer2dMeshCreateOptions mesh_options;
                mesh_options.name = "mesh";

                const osbtk::osb_client::Mesh2d mesh = generator.get_layer2d(
                    "Foreground"
                ).create_mesh(mesh_options);

                osbtk::osb_client::Node3dCreateOptions node_options;
                node_options.name = "root";

                // Scene values: 3D nodes, a camera, a 2D scene and the world that hosts them.
                const osbtk::osb_client::Node3d node = generator.create_node3d(node_options);

                osbtk::osb_client::GeneratorCamera3dCreateOptions camera_options;

                const osbtk::osb_client::Camera3d camera = generator.create_camera3d(
                    camera_options
                );

                osbtk::osb_client::SceneCreateOptions scene_options;
                const osbtk::osb_client::Scene2d scene2d = generator.create_scene2d(scene_options);

                const osbtk::osb_client::World3d world = generator.create_world3d(
                    osbtk::osb_client::WorldCreateOptions{}
                );

                osbtk::osb_client::SceneGenerateOptions generated_options;
                osbtk::osb_client::Scene2dModel scene_input;
                osbtk::osb_client::Node2dModel root;
                root.name = "root";
                osbtk::osb_client::Sprite2dModel sprite_input;
                sprite_input.texture_path = "sb/dot.png";
                sprite_input.origin = osbtk::sdk::OsbOrigin::Centre;
                osbtk::osb_client::Node2dModel child;
                child.sprite = sprite_input;
                root.children = std::vector<osbtk::osb_client::Node2dModel>{child};
                scene_input.root = root;
                generated_options.scene.scene2d = scene_input;

                // Bake a scene into storyboard sprites.
                const osbtk::sdk::Json generated_scene = generator.generate_scene(
                    generated_options
                );

                examples::print_field("sprite", sprite.value().find("sprite") != nullptr);
                examples::print_field("line", line.value().find("line") != nullptr);
                examples::print_field("triangle", triangle.value().find("triangle") != nullptr);
                examples::print_field("mesh", mesh.value().find("mesh") != nullptr);
                examples::print_field("node", node.value().find("name") != nullptr);
                examples::print_field("camera", camera.value().is_object());
                examples::print_field("scene2d", scene2d.value().find("root") != nullptr);
                examples::print_field("world", world.value().find("space") != nullptr);

                examples::print_field(
                    "generatedScene",
                    static_cast<int>(generated_scene.at("layers").array().size()));
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
