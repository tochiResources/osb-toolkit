// 2D and 3D camera value clients: creation, sampling and projections.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        // `Camera2d.create` has no options; the raw request avoids the
        // generated wrapper passing an empty object body.
        const osbtk::sdk::Json camera2d_value =
            examples::raw_call(lib, "Camera2d.create", "{}");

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
        osbtk::osb_client::Camera2dModel camera2d;
        camera2d.position = position;
        camera2d.zoom = zoom;
        camera2d.rotation = rotation;
        camera2d.anchor = anchor;
        osbtk::osb_client::Camera2dStateOptions camera2d_options;
        camera2d_options.camera = camera2d;
        camera2d_options.time = 0.0;
        const osbtk::sdk::Json camera2d_state = osbtk::osb_client::Camera2d::state_at(camera2d_options);

        // `Camera3d.create` uses an empty option request; use the raw bridge
        // request and sample with the equivalent default camera input.
        const osbtk::sdk::Json camera3d_value =
            examples::raw_call(lib, "Camera3d.create", "{}");
        osbtk::osb_client::Camera3dModel camera3d;
        osbtk::osb_client::Camera3dStateOptions camera3d_options;
        camera3d_options.camera = camera3d;
        camera3d_options.time = 0.0;
        const osbtk::sdk::Json camera3d_state_json =
            osbtk::osb_client::Camera3d::state_at(camera3d_options);
        const osbtk::osb_client::Camera3dState camera3d_state =
            examples::parse_camera3d_state(camera3d_state_json);

        osbtk::osb_client::Camera3dToScreenSpaceOptions screen_options;
        screen_options.camera = camera3d_state;
        screen_options.point = osbtk::sdk::Vector3{0.0, 0.0, 0.0};
        screen_options.transform = camera3d_state.view_projection;
        const osbtk::sdk::Json screen = osbtk::osb_client::Camera3d::to_screen_space(screen_options);

        osbtk::osb_client::Camera3dLinearizeZOptions linear_options;
        linear_options.camera = camera3d_state;
        linear_options.z = 0.5;
        const double linear_z = osbtk::osb_client::Camera3d::linearize_z(linear_options);

        osbtk::osb_client::Camera3dOpacityAtOptions opacity_options;
        opacity_options.camera = camera3d_state;
        opacity_options.distance = 5.0;
        const double camera_opacity = osbtk::osb_client::Camera3d::opacity_at(opacity_options);

        examples::print_field("camera2dCreated", camera2d_value.is_object());
        examples::print_field("camera2dState", camera2d_state);
        examples::print_field("camera3dCreated", camera3d_value.is_object());
        examples::print_field("screen", screen);
        examples::print_field("linearZ", linear_z);
        examples::print_field("cameraOpacity", camera_opacity);
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
