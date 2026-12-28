// 3D sprites and scene leaves: sprite, triangle, line, mesh, node and object.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto& generator = sb;
                osbtk::osb_client::Scene3d scene;

                osbtk::osb_client::Layer3dSpriteCreateOptions sprite_options;
                sprite_options.texture_path = "sb/3d.png";
                sprite_options.origin = 4;

                const osbtk::osb_client::Sprite3d sprite3d = scene.get_layer3d(
                    "main"

                // baked.
                ).create_sprite(sprite_options);

                osbtk::osb_client::Layer3dTriangleCreateOptions triangle_options;
                triangle_options.texture_path = "sb/tri3d.png";

                const osbtk::osb_client::Triangle3d triangle3d = scene.get_layer3d(
                    "main"

                // Triangles, lines and meshes are drawn with stretched sprites.
                ).create_triangle(triangle_options);

                osbtk::osb_client::Layer3dLineCreateOptions line_options;
                line_options.texture_path = "sb/body3d.png";

                const osbtk::osb_client::Line3d line3d_node = scene.get_layer3d(
                    "main"
                ).create_line(line_options);

                osbtk::osb_client::Layer3dLineExCreateOptions line_ex_options;
                line_ex_options.texture_path = "sb/body3d.png";
                line_ex_options.edge_sprite = "sb/edge.png";
                line_ex_options.cap_sprite = "sb/cap.png";
                line_ex_options.start_thickness = 1.0;
                line_ex_options.end_thickness = 3.0;
                line_ex_options.oriented_caps = true;

                const osbtk::osb_client::Line3d line3d_ex =
                    generator.get_layer3d("Foreground").create_line_ex(line_ex_options);

                osbtk::osb_client::Layer3dMeshCreateOptions mesh_options;
                mesh_options.name = "mesh";

                const osbtk::osb_client::Mesh3d mesh3d = scene.get_layer3d(
                    "main"

                // Meshes take their faces from an OBJ, STL or glTF model.
                ).create_mesh(mesh_options);

                osbtk::osb_client::Node3dCreateOptions node_options;
                node_options.layer = osbtk::sdk::OsbLayer::Foreground;
                node_options.name = "root3d";
                const osbtk::osb_client::Node3d node3d = scene.create_node(node_options);

                osbtk::osb_client::Object3dModel root_model;
                root_model.kind = "group";
                root_model.layer = osbtk::sdk::OsbLayer::Foreground;
                root_model.name = "root3d";
                osbtk::osb_client::Node3dModel child_model;
                child_model.kind = "sprite";
                child_model.sprite = "sb/3d.png";
                child_model.origin = 4;
                child_model.additive = false;

                osbtk::osb_client::Object3dAddChildOptions add_child;
                add_child.child = child_model;
                osbtk::osb_client::Object3d root_object(root_model);

                const osbtk::osb_client::Object3d object3d_with_child =
                    root_object.add_child(add_child);

                osbtk::osb_client::Object3dModel root_with_child_model = root_model;

                root_with_child_model.children = std::vector<osbtk::osb_client::Node3dModel>{
                    child_model,
                };

                osbtk::osb_client::Object3d root_with_child(root_with_child_model);
                const osbtk::sdk::Json node3d_range = root_with_child.time_range();

                osbtk::osb_client::Object3dStateOptions state_options;
                state_options.time = 0.0;
                const osbtk::sdk::Json object3d_state_json = root_object.state_at(state_options);
                osbtk::osb_client::Object3dState object3d_state;
                object3d_state.color = osbtk::sdk::Color4::White;
                object3d_state.determinant = 1.0;
                object3d_state.dof_disabled = false;
                object3d_state.dof_level = 0;
                object3d_state.lod_disabled = false;
                object3d_state.lod_level = 0;
                object3d_state.opacity = 1.0;
                object3d_state.position = osbtk::sdk::Vector3::Zero;
                object3d_state.rotation = osbtk::sdk::Vector3::Zero;
                object3d_state.rotation_before = osbtk::sdk::Vector3::Zero;
                object3d_state.rotation_xyz = osbtk::sdk::Vector3::Zero;
                object3d_state.scale = osbtk::sdk::Vector3::One;
                object3d_state.time = 0.0;
                object3d_state.world_transform = osbtk::osb_client::Matrix4::identity();
                object3d_state.z_depth = 0.0;
                osbtk::osb_client::Mesh3d mesh_client;
                osbtk::osb_client::Mesh3dRotationFlipOptions flip_options;
                flip_options.state = object3d_state;
                flip_options.flip = true;
                const osbtk::sdk::Json flipped = mesh_client.rotation_flip(flip_options);

                osbtk::osb_client::ParseObjOptions obj_options;
                obj_options.text = "v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n";

                const osbtk::sdk::Json parsed_obj = osbtk::osb_client::Parsing::parse_obj(
                    obj_options
                );

                const auto parsed_stl = examples::attempt("Parsing.parseStl", [&] {
                    osbtk::osb_client::ParseBytesOptions options;
                    options.bytes = {0};
                    return osbtk::osb_client::Parsing::parse_stl(options);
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
                const auto parsed_gltf = examples::attempt("Parsing.parseGltf", [&] {
                    osbtk::osb_client::ParseBytesOptions options;

                    for (const char character : gltf_json) {
                        options.bytes.push_back(static_cast<int>(character));
                    }

                    return osbtk::osb_client::Parsing::parse_gltf(options);
                });

                examples::print_field("sprite", sprite3d.value().find("kind") != nullptr);
                examples::print_field("triangle", triangle3d.value().find("kind") != nullptr);
                examples::print_field("line", line3d_node.value().find("kind") != nullptr);
                examples::print_field("lineEx", line3d_ex.value().find("kind") != nullptr);
                examples::print_field("mesh", mesh3d.value().find("kind") != nullptr);
                examples::print_field("node", node3d.value().is_object());
                examples::print_field("node3dWithChild", object3d_with_child.value().is_object());
                examples::print_field("node3dRange", node3d_range);
                examples::print_field("object3dWithChild", object3d_with_child.value().is_object());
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

                (void)root_object;
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
