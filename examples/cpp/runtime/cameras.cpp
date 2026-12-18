// 2D and 3D camera value clients: construction, sampling and projections.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        auto keyframe = [](double time, std::vector<double> value) {
            osbtk::osb_client::ChannelKeyframe key;
            key.time = time;
            key.value = std::move(value);
            return key;
        };
        osbtk::osb_client::Channel2d position;
        position.keys.push_back(keyframe(0.0, {0.0, 0.0}));
        osbtk::osb_client::Channel2d zoom;
        zoom.keys.push_back(keyframe(0.0, {1.0, 1.0}));
        osbtk::osb_client::Channel2d rotation;
        rotation.keys.push_back(keyframe(0.0, {0.0}));
        osbtk::osb_client::Channel2d anchor;
        anchor.keys.push_back(keyframe(0.0, {0.0, 0.0}));
        osbtk::osb_client::Camera2dModel camera2d_model;
        camera2d_model.position = position;
        camera2d_model.zoom = zoom;
        camera2d_model.rotation = rotation;
        camera2d_model.anchor = anchor;
        osbtk::osb_client::Camera2d camera2d_client(camera2d_model);
        osbtk::osb_client::Camera2dStateOptions camera2d_options;
        camera2d_options.time = 0.0;
        const osbtk::sdk::Json camera2d_state = camera2d_client.state_at(camera2d_options);

        osbtk::osb_client::Camera3dModel camera3d_model;
        osbtk::osb_client::Camera3d camera3d_client(camera3d_model);
        osbtk::osb_client::Camera3dStateOptions camera3d_options;
        camera3d_options.time = 0.0;
        const osbtk::sdk::Json camera3d_state_json = camera3d_client.state_at(camera3d_options);
        const osbtk::osb_client::Camera3dState camera3d_state =
            examples::parse_camera3d_state(camera3d_state_json);

        osbtk::osb_client::Camera3dToScreenSpaceOptions screen_options;
        screen_options.camera = camera3d_state;
        screen_options.point = osbtk::sdk::Vector3{0.0, 0.0, 0.0};
        screen_options.transform = *camera3d_state.view_projection;
        const osbtk::sdk::Json screen = camera3d_client.to_screen_space(screen_options);

        osbtk::osb_client::Camera3dLinearizeZOptions linear_options;
        linear_options.camera = camera3d_state;
        linear_options.z = 0.5;
        const double linear_z = camera3d_client.linearize_z(linear_options);

        osbtk::osb_client::Camera3dTimeOptions opacity_options;
        opacity_options.time = 0.0;
        const double camera_opacity = camera3d_client.opacity_at(opacity_options);

        examples::print_field("camera2dCreated", camera2d_client.value().is_object());
        examples::print_field("camera2dState", camera2d_state);
        examples::print_field("camera3dCreated", camera3d_client.value().is_object());
        examples::print_field("screen", screen);
        examples::print_field("linearZ", linear_z);
        examples::print_field("cameraOpacity", camera_opacity);
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
