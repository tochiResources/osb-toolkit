// Generator scene-value factories and stateless scene baking.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Runtime& runtime) {
                auto generator = runtime.generator();

                osbtk::osb_client::GeneratorSpriteCreateOptions sprite_options;
                sprite_options.dimension = "scene2d";
                sprite_options.texture_path = "sb/dot.png";
                sprite_options.origin = osbtk::sdk::OsbOrigin::Centre;
                const osbtk::sdk::Json sprite = generator.create_sprite(sprite_options);

                osbtk::osb_client::Line3dCreateOptions line_options;
                line_options.texture_path = "sb/line.png";
                const osbtk::sdk::Json line = generator.create_line(line_options);

                osbtk::osb_client::Triangle3dCreateOptions triangle_options;
                triangle_options.texture_path = "sb/tri.png";
                const osbtk::sdk::Json triangle = generator.create_triangle(triangle_options);

                osbtk::osb_client::Mesh3dCreateOptions mesh_options;
                mesh_options.name = "mesh";
                const osbtk::sdk::Json mesh = generator.create_mesh(mesh_options);

                osbtk::osb_client::GeneratorNodeCreateOptions node_options;
                node_options.dimension = "scene3d";
                node_options.name = "root";
                const osbtk::sdk::Json node = generator.create_node(node_options);

                osbtk::osb_client::GeneratorCameraCreateOptions camera_options;
                camera_options.dimension = "scene3d";
                const osbtk::sdk::Json camera = generator.create_camera(camera_options);

                osbtk::osb_client::SceneCreateOptions scene_options;
                scene_options.kind = "scene2d";
                const osbtk::sdk::Json scene2d = generator.create_scene(scene_options);
                osbtk::osb_client::WorldCreateOptions world_options;
                world_options.kind = "scene3d";
                const osbtk::sdk::Json world = generator.create_world(world_options);

                osbtk::osb_client::SceneGenerateOptions generated_options;
                osbtk::osb_client::Scene2dInput scene_input;
                osbtk::osb_client::Node2dInput root;
                root.name = "root";
                osbtk::osb_client::Sprite2dInput sprite_input;
                sprite_input.texture_path = "sb/dot.png";
                sprite_input.origin = osbtk::sdk::OsbOrigin::Centre;
                osbtk::osb_client::Node2dInput child;
                child.sprite = sprite_input;
                root.children = std::vector<osbtk::osb_client::Node2dInput>{child};
                scene_input.root = root;
                generated_options.scene.scene2d = scene_input;
                const osbtk::sdk::Json generated_scene = generator.generate_scene(generated_options);

                examples::print_field("sprite", sprite.find("node2d") != nullptr);
                examples::print_field("line", line.find("kind") != nullptr);
                examples::print_field("triangle", triangle.find("kind") != nullptr);
                examples::print_field("mesh", mesh.find("kind") != nullptr);
                examples::print_field("node", node.find("node3d") != nullptr);
                examples::print_field("camera", camera.find("camera3d") != nullptr);
                examples::print_field("scene2d", scene2d.find("scene2d") != nullptr);
                examples::print_field("world", world.find("space") != nullptr);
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
