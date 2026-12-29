// 2D sprites and scene leaves: sprite, triangle, line, mesh, node and object.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        osbtk::osb_client::Scene2d scene;

        osbtk::osb_client::Layer2dSpriteCreateOptions sprite_options;
        sprite_options.texture_path = "sb/dot.png";
        sprite_options.origin = osbtk::sdk::OsbOrigin::Centre;

        const osbtk::osb_client::Sprite2d sprite2d = scene.get_layer2d(
            "main"

        // Every 2D object is created on a 2D layer and baked into storyboard sprites.
        ).create_sprite(sprite_options);

        osbtk::osb_client::Layer2dTriangleCreateOptions triangle_options;
        triangle_options.texture_path = "sb/tri.png";
        triangle_options.origin = osbtk::sdk::OsbOrigin::TopLeft;
        triangle_options.bitmap_size = std::vector<double>{100.0, 100.0};

        const osbtk::osb_client::Triangle2d triangle2d = scene.get_layer2d(
            "main"

        // Triangles, lines and meshes are drawn with stretched sprites.
        ).create_triangle(triangle_options);

        osbtk::osb_client::Layer2dLineCreateOptions line_options;
        line_options.texture_path = "sb/line.png";
        line_options.origin = osbtk::sdk::OsbOrigin::CentreLeft;
        line_options.bitmap_size = std::vector<double>{100.0, 100.0};

        const osbtk::osb_client::Line2d line2d = scene.get_layer2d(
            "main"
        ).create_line(line_options);

        osbtk::osb_client::Layer2dMeshCreateOptions mesh_options;
        mesh_options.texture_path = "sb/mesh.png";
        mesh_options.origin = osbtk::sdk::OsbOrigin::TopLeft;
        mesh_options.bitmap_size = std::vector<double>{100.0, 100.0};

        const osbtk::osb_client::Mesh2d mesh2d = scene.get_layer2d(
            "main"
        ).create_mesh(mesh_options);

        osbtk::osb_client::Node2dCreateOptions node_options;
        node_options.layer = osbtk::sdk::OsbLayer::Foreground;
        node_options.name = "root";

        // Nodes group objects and pass their transform on to their children.
        const osbtk::osb_client::Node2d node2d = scene.create_node(node_options);

        osbtk::osb_client::Object2dModel root_model;
        root_model.layer = osbtk::sdk::OsbLayer::Foreground;
        root_model.name = "root";
        osbtk::osb_client::Node2dModel child_model;
        osbtk::osb_client::Sprite2dModel sprite_leaf;
        sprite_leaf.texture_path = "sb/dot.png";
        sprite_leaf.origin = osbtk::sdk::OsbOrigin::Centre;
        sprite_leaf.additive = false;
        child_model.sprite = sprite_leaf;

        osbtk::osb_client::Object2dAddChildOptions add_child;
        add_child.child = child_model;
        osbtk::osb_client::Object2d root_object(root_model);
        const osbtk::osb_client::Object2d object2d_with_child = root_object.add_child(add_child);

        osbtk::osb_client::Node2dModel root_with_child;
        root_with_child.layer = osbtk::sdk::OsbLayer::Foreground;
        root_with_child.name = "root";
        root_with_child.children = std::vector<osbtk::osb_client::Node2dModel>{child_model};
        osbtk::osb_client::Node2d root_node(root_with_child);
        const osbtk::sdk::Json node2d_range = root_node.time_range();

        osbtk::osb_client::Object2dStateOptions state_options;
        state_options.time = 0.0;
        const osbtk::sdk::Json object2d_state = root_object.state_at(state_options);

        examples::print_field("sprite", sprite2d.value().find("sprite") != nullptr);
        examples::print_field("triangle", triangle2d.value().find("triangle") != nullptr);
        examples::print_field("line", line2d.value().find("line") != nullptr);
        examples::print_field("mesh", mesh2d.value().find("mesh") != nullptr);
        examples::print_field("node", node2d.value().is_object());
        examples::print_field("node2dWithChild", object2d_with_child.value().is_object());
        examples::print_field("node2dRange", node2d_range);
        examples::print_field("object2dWithChild", object2d_with_child.value().is_object());
        examples::print_field("object2dState", object2d_state);
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
