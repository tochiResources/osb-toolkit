// Generator scene-value factories and stateless scene baking.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto& generator = sb;

                osbtk::osb_client::Sprite2dCreateOptions sprite_options;
                sprite_options.texture_path = "sb/dot.png";
                sprite_options.origin = osbtk::sdk::OsbOrigin::Centre;
                const osbtk::sdk::Json sprite = osbtk::osb_client::Scene2d::create_sprite(sprite_options);

                osbtk::osb_client::Line2dCreateOptions line_options;
                line_options.texture_path = "sb/line.png";
                const osbtk::sdk::Json line = osbtk::osb_client::Scene2d::create_line(line_options);

                osbtk::osb_client::Triangle2dCreateOptions triangle_options;
                triangle_options.texture_path = "sb/tri.png";
                const osbtk::sdk::Json triangle = osbtk::osb_client::Scene2d::create_triangle(triangle_options);

                osbtk::osb_client::Mesh2dCreateOptions mesh_options;
                mesh_options.name = "mesh";
                const osbtk::sdk::Json mesh = osbtk::osb_client::Scene2d::create_mesh(mesh_options);

                osbtk::osb_client::Node3dCreateOptions node_options;
                node_options.name = "root";
                const osbtk::sdk::Json node = generator.create_node3d(node_options);

                osbtk::osb_client::GeneratorCamera3dCreateOptions camera_options;
                const osbtk::sdk::Json camera = generator.create_camera3d(camera_options);

                osbtk::osb_client::SceneCreateOptions scene_options;
                const osbtk::sdk::Json scene2d = generator.create_scene2d(scene_options);
                osbtk::osb_client::WorldCreateOptions world_options;
                world_options.kind = "3d";
                const osbtk::sdk::Json world = generator.create_world(world_options);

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
                const osbtk::sdk::Json generated_scene = generator.generate_scene(generated_options);

                examples::print_field("sprite", sprite.find("sprite") != nullptr);
                examples::print_field("line", line.find("line") != nullptr);
                examples::print_field("triangle", triangle.find("triangle") != nullptr);
                examples::print_field("mesh", mesh.find("mesh") != nullptr);
                examples::print_field("node", node.find("name") != nullptr);
                examples::print_field("camera", camera.is_object());
                examples::print_field("scene2d", scene2d.find("root") != nullptr);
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
