// 3D scene value library: nodes, sprites, lines, triangles, meshes and baking.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::osb_client::Scene3d scene;
        osbtk::osb_client::Node3dCreateOptions node_options;
        node_options.layer = osbtk::sdk::OsbLayer::Foreground;
        node_options.name = "root3d";

        // A 3D scene is a tree of nodes; each passes its transform on to its children.
        const osbtk::osb_client::Node3d node = scene.create_node(node_options);

        osbtk::osb_client::Layer3dSpriteCreateOptions sprite_options;
        sprite_options.texture_path = "sb/dot3d.png";
        sprite_options.origin = 4;

        // Leaves come from one of the scene's 3D layers and are projected through the camera when
        // baked.
        const osbtk::osb_client::Sprite3d sprite = scene.get_layer3d(
            "main"
        ).create_sprite(sprite_options);

        osbtk::osb_client::Layer3dLineCreateOptions line_options;
        line_options.texture_path = "sb/line3d.png";
        const osbtk::osb_client::Line3d line = scene.get_layer3d("main").create_line(line_options);

        osbtk::osb_client::Layer3dTriangleCreateOptions triangle_options;
        triangle_options.texture_path = "sb/tri3d.png";

        const osbtk::osb_client::Triangle3d triangle = scene.get_layer3d(
            "main"
        ).create_triangle(triangle_options);

        osbtk::osb_client::Layer3dMeshCreateOptions mesh_options;
        mesh_options.name = "mesh3d";
        const osbtk::osb_client::Mesh3d mesh = scene.get_layer3d("main").create_mesh(mesh_options);

        osbtk::osb_client::Node3dModel sprite_node;
        sprite_node.kind = "sprite";
        sprite_node.sprite = "sb/dot3d.png";
        sprite_node.origin = 4;
        osbtk::osb_client::Node3dModel line_node;
        line_node.kind = "line";
        line_node.sprite = "sb/line3d.png";
        osbtk::osb_client::Node3dModel triangle_node;
        triangle_node.kind = "triangle";
        triangle_node.sprite = "sb/tri3d.png";
        osbtk::osb_client::Node3dModel mesh_node;
        mesh_node.kind = "mesh";
        mesh_node.name = "mesh3d";

        osbtk::osb_client::Object3dModel root_model;
        root_model.kind = "group";
        root_model.layer = osbtk::sdk::OsbLayer::Foreground;
        root_model.name = "root3d";
        osbtk::osb_client::Object3d root_object(root_model);
        osbtk::osb_client::Object3dAddChildOptions add_child;
        add_child.child = sprite_node;
        osbtk::osb_client::Object3d complete = root_object.add_child(add_child);
        add_child.child = line_node;
        complete = complete.add_child(add_child);
        add_child.child = triangle_node;
        complete = complete.add_child(add_child);
        add_child.child = mesh_node;
        complete = complete.add_child(add_child);

        osbtk::osb_client::Scene3dModel scene_model;
        osbtk::osb_client::Node3dModel root_node;
        root_node.kind = "group";
        root_node.layer = osbtk::sdk::OsbLayer::Foreground;
        root_node.name = "root3d";

        root_node.children = std::vector<osbtk::osb_client::Node3dModel>{
            sprite_node, line_node, triangle_node, mesh_node};

        scene_model.nodes = std::vector<osbtk::osb_client::Node3dModel>{root_node};
        scene_model.options = osbtk::osb_client::BakeOptions{};
        scene_model.options->end_time = 0.0;
        osbtk::osb_client::Scene3d scene_client(scene_model);
        const osbtk::sdk::Json range = scene_client.time_range();

        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto& generator = sb;
                osbtk::osb_client::SceneGenerateOptions generate;
                generate.scene.scene3d = scene_model;

                // Bake the scene into storyboard sprites.
                const osbtk::sdk::Json baked = generator.generate_scene(generate);

                int sprites = 0;

                for (const auto& layer : baked.at("layers").array()) {
                    sprites += static_cast<int>(layer.at("sprites").array().size());
                }

                examples::print_field("node", node.value().is_object());
                examples::print_field("sprite", sprite.value().find("kind") != nullptr);
                examples::print_field("line", line.value().find("kind") != nullptr);
                examples::print_field("triangle", triangle.value().find("kind") != nullptr);
                examples::print_field("mesh", mesh.value().find("kind") != nullptr);

                examples::print_field("children",
                                      static_cast<int>(
                                          complete.value().at("children").array().size()
                                      ));

                examples::print_field("sprites", sprites);
                examples::print_field("range", range);
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
