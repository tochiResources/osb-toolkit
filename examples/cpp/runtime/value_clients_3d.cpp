// 3D scene value clients: sprite, triangle, line, mesh, node and object.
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
                sprite_options.dimension = "scene3d";
                sprite_options.texture_path = "sb/3d.png";
                sprite_options.origin3d = 4;
                const osbtk::sdk::Json sprite3d = generator.create_sprite(sprite_options).at("node3d");

                osbtk::osb_client::Triangle3dCreateOptions triangle_options;
                triangle_options.texture_path = "sb/tri3d.png";
                const osbtk::sdk::Json triangle3d = osbtk::osb_client::Triangle3d::create(triangle_options);

                osbtk::osb_client::Line3dCreateOptions line_options;
                line_options.texture_path = "sb/body3d.png";
                const osbtk::sdk::Json line3d_node = osbtk::osb_client::Line3d::create(line_options);

                osbtk::osb_client::Line3dExCreateOptions line_ex_options;
                line_ex_options.texture_path = "sb/body3d.png";
                line_ex_options.edge_sprite = "sb/edge.png";
                line_ex_options.cap_sprite = "sb/cap.png";
                line_ex_options.start_thickness = 1.0;
                line_ex_options.end_thickness = 3.0;
                line_ex_options.oriented_caps = true;
                const osbtk::sdk::Json line3d_ex = osbtk::osb_client::Line3d::create_ex(line_ex_options);

                osbtk::osb_client::Mesh3dCreateOptions mesh_options;
                mesh_options.name = "mesh";
                const osbtk::sdk::Json mesh3d = osbtk::osb_client::Mesh3d::create(mesh_options);

                osbtk::osb_client::Node3dCreateOptions node_options;
                node_options.layer = osbtk::sdk::OsbLayer::Foreground;
                node_options.name = "root3d";
                const osbtk::sdk::Json node3d = osbtk::osb_client::Node3d::create(node_options);

                osbtk::osb_client::Node3dModel root;
                root.kind = "group";
                root.layer = osbtk::sdk::OsbLayer::Foreground;
                root.name = "root3d";
                osbtk::osb_client::Node3dModel child;
                child.kind = "sprite";
                child.sprite = "sb/3d.png";
                child.origin = 4;
                child.additive = false;

                osbtk::osb_client::Node3dAddChildOptions add_child;
                add_child.node = root;
                add_child.child = child;
                const osbtk::sdk::Json node3d_with_child = osbtk::osb_client::Node3d::add_child(add_child);

                osbtk::osb_client::Node3dModel root_with_child = root;
                root_with_child.children = std::vector<osbtk::osb_client::Node3dModel>{child};
                osbtk::osb_client::Node3dTimeRangeOptions range_options;
                range_options.node = root_with_child;
                const osbtk::sdk::Json node3d_range = osbtk::osb_client::Node3d::time_range(range_options);

                osbtk::osb_client::Node3dAddChildOptions object_add_child;
                object_add_child.node = root;
                object_add_child.child = child;
                const osbtk::sdk::Json object3d_with_child =
                    osbtk::osb_client::Object3d::add_child(object_add_child);

                osbtk::osb_client::Object3dStateOptions state_options;
                state_options.node = root_with_child;
                state_options.time = 0.0;
                const osbtk::sdk::Json object3d_state_json = osbtk::osb_client::Object3d::state_at(state_options);
                const osbtk::osb_client::Object3dState object3d_state =
                    examples::parse_object3d_state(object3d_state_json);
                osbtk::osb_client::Object3dRotationFlipOptions flip_options;
                flip_options.state = object3d_state;
                flip_options.flip = true;
                const osbtk::sdk::Json flipped = osbtk::osb_client::Object3d::rotation_flip(flip_options);

                osbtk::osb_client::ParseObjOptions obj_options;
                obj_options.text = "v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n";
                const osbtk::sdk::Json parsed_obj = osbtk::osb_client::Object3d::parse_obj(obj_options);

                const auto parsed_stl = examples::attempt("Object3d.parseStl", [&] {
                    osbtk::osb_client::ParseBytesOptions options;
                    options.bytes = {0};
                    return osbtk::osb_client::Object3d::parse_stl(options);
                });

                const std::string gltf_json = R"({
          "asset": {"version": "2.0"},
          "scenes": [{"nodes": [0]}],
          "nodes": [{"mesh": 0}],
          "meshes": [{"primitives": [{"attributes": {"POSITION": 0}}]}],
          "buffers": [{
            "byteLength": 36,
            "uri": "data:application/octet-stream;base64,AAAAAAAAAAAAAAAAAACAPwAAAAAAAAAAAAAAAAAAgD8AAAAAAA=="
          }],
          "bufferViews": [{"buffer": 0, "byteOffset": 0, "byteLength": 36}],
          "accessors": [{"bufferView": 0, "componentType": 5126, "count": 3, "type": "VEC3"}]
        })";
                const auto parsed_gltf = examples::attempt("Object3d.parseGltf", [&] {
                    osbtk::osb_client::ParseBytesOptions options;
                    for (const char character : gltf_json) {
                        options.bytes.push_back(static_cast<unsigned char>(character));
                    }
                    return osbtk::osb_client::Object3d::parse_gltf(options);
                });

                examples::print_field("sprite", sprite3d.find("kind") != nullptr);
                examples::print_field("triangle", triangle3d.find("kind") != nullptr);
                examples::print_field("line", line3d_node.find("kind") != nullptr);
                examples::print_field("lineEx", line3d_ex.find("kind") != nullptr);
                examples::print_field("mesh", mesh3d.find("kind") != nullptr);
                examples::print_field("node", node3d.is_object());
                examples::print_field("node3dWithChild", node3d_with_child.is_object());
                examples::print_field("node3dRange", node3d_range);
                examples::print_field("object3dWithChild", object3d_with_child.is_object());
                examples::print_field("object3dState", object3d_state_json);
                examples::print_field("flipped", flipped);
                examples::print_field("parsedObj", parsed_obj.at("kind").string());
                if (parsed_stl.ok) {
                    examples::print_field("parsedStl", parsed_stl.value.at("kind").string());
                } else {
                    examples::print_field("parsedStl", "unavailable");
                }
                if (parsed_gltf.ok) {
                    examples::print_field("parsedGltf", parsed_gltf.value.at("kind").string());
                } else {
                    examples::print_field("parsedGltf", "unavailable");
                }
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
