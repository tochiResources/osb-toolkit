// 2D scene value clients: sprite, triangle, line, mesh, node and object.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto& generator = sb;
                osbtk::osb_client::GeneratorSpriteCreateOptions sprite_options;
                sprite_options.dimension = "scene2d";
                sprite_options.texture_path = "sb/dot.png";
                sprite_options.origin = osbtk::sdk::OsbOrigin::Centre;
                const osbtk::sdk::Json sprite2d = generator.create_sprite(sprite_options).at("node2d");

                osbtk::osb_client::Triangle2dCreateOptions triangle_options;
                triangle_options.texture_path = "sb/tri.png";
                triangle_options.origin = osbtk::sdk::OsbOrigin::TopLeft;
                triangle_options.bitmap_size = std::vector<double>{100.0, 100.0};
                const osbtk::sdk::Json triangle2d = osbtk::osb_client::Triangle2d::create(triangle_options);

                osbtk::osb_client::Line2dCreateOptions line_options;
                line_options.texture_path = "sb/line.png";
                line_options.origin = osbtk::sdk::OsbOrigin::CentreLeft;
                line_options.bitmap_size = std::vector<double>{100.0, 100.0};
                const osbtk::sdk::Json line2d = osbtk::osb_client::Line2d::create(line_options);

                osbtk::osb_client::Mesh2dCreateOptions mesh_options;
                mesh_options.texture_path = "sb/mesh.png";
                mesh_options.origin = osbtk::sdk::OsbOrigin::TopLeft;
                mesh_options.bitmap_size = std::vector<double>{100.0, 100.0};
                const osbtk::sdk::Json mesh2d = osbtk::osb_client::Mesh2d::create(mesh_options);

                osbtk::osb_client::Node2dCreateOptions node_options;
                node_options.layer = osbtk::sdk::OsbLayer::Foreground;
                node_options.name = "root";
                const osbtk::sdk::Json node2d = osbtk::osb_client::Node2d::create(node_options);

                osbtk::osb_client::Node2dInput root;
                root.layer = osbtk::sdk::OsbLayer::Foreground;
                root.name = "root";
                osbtk::osb_client::Node2dInput child;
                osbtk::osb_client::Sprite2dInput sprite_leaf;
                sprite_leaf.texture_path = "sb/dot.png";
                sprite_leaf.origin = osbtk::sdk::OsbOrigin::Centre;
                sprite_leaf.additive = false;
                child.sprite = sprite_leaf;

                osbtk::osb_client::Node2dAddChildOptions add_child;
                add_child.node = root;
                add_child.child = child;
                const osbtk::sdk::Json node2d_with_child = osbtk::osb_client::Node2d::add_child(add_child);

                osbtk::osb_client::Node2dInput root_with_child = root;
                root_with_child.children = std::vector<osbtk::osb_client::Node2dInput>{child};
                osbtk::osb_client::Node2dTimeRangeOptions range_options;
                range_options.node = root_with_child;
                const osbtk::sdk::Json node2d_range = osbtk::osb_client::Node2d::time_range(range_options);

                osbtk::osb_client::Object2dStateOptions state_options;
                state_options.node = root_with_child;
                state_options.time = 0.0;
                const osbtk::sdk::Json object2d_state = osbtk::osb_client::Object2d::state_at(state_options);
                osbtk::osb_client::Node2dAddChildOptions object_add_child;
                object_add_child.node = root;
                object_add_child.child = child;
                const osbtk::sdk::Json object2d_with_child =
                    osbtk::osb_client::Object2d::add_child(object_add_child);

                examples::print_field("sprite", sprite2d.find("sprite") != nullptr);
                examples::print_field("triangle", triangle2d.find("triangle") != nullptr);
                examples::print_field("line", line2d.find("line") != nullptr);
                examples::print_field("mesh", mesh2d.find("mesh") != nullptr);
                examples::print_field("node", node2d.is_object());
                examples::print_field("node2dWithChild", node2d_with_child.is_object());
                examples::print_field("node2dRange", node2d_range);
                examples::print_field("object2dWithChild", object2d_with_child.is_object());
                examples::print_field("object2dState", object2d_state);
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
