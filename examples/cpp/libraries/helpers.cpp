// Typed motion-graphics helper namespaces and the generated Helpers client.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::sdk::Client sdk(lib);
        osbtk::osb_client::Client client(lib);

        const std::string channel =
            R"({"keys":[{"time":0,"value":[0,0]},{"time":1000,"value":[100,50]}]})";

        const std::string commands = R"([
  {"kind":"fade","startTime":0,"endTime":100,"easing":"None","start":{"kind":"scalar","value":0},"end":{"kind":"scalar","value":1}}
])";
        const std::string timeline = R"({"clips":[]})";

        osbtk::osb_client::HelperOptions call;
        call.name = "easing.stretchEasing";
        call.input_json = R"({"easing":"InQuad","t":50,"from":0,"to":100})";

        // `call` runs any helper by its operation name; the typed helpers below call one directly.
        examples::print_field("call", osbtk::osb_client::Helpers::call(call));

        osbtk::osb_client::HelperOptions keyframe_call;
        keyframe_call.name = "keyframe.scaleKeyframes";
        keyframe_call.input_json = "{\"channel\":" + channel + ",\"factor\":2}";
        examples::print_field("keyframeCall", osbtk::osb_client::Helpers::call(keyframe_call));

        osbtk::osb_client::HelperOptions command_call;
        command_call.name = "command.shiftCommands";
        command_call.input_json = "{\"commands\":" + commands + ",\"delta\":50}";
        examples::print_field("commandCall", osbtk::osb_client::Helpers::call(command_call));

        osbtk::osb_client::HelperOptions color_call;
        color_call.name = "color.lighten";

        color_call.input_json = "{\"color\":" + osbtk::osb_client::json(examples::rgb()) +
                                ",\"amount\":0.2}";

        examples::print_field("colorCall", osbtk::osb_client::Helpers::call(color_call));

        osbtk::osb_client::HelperOptions origin_call;
        origin_call.name = "origin.resolveAnchor";

        origin_call.input_json =
            R"({"origin":"Centre","anchor":{"x":10,"y":-5},"width":100,"height":100})";

        examples::print_field("originCall", osbtk::osb_client::Helpers::call(origin_call));

        osbtk::osb_client::HelperOptions easing_call;
        easing_call.name = "easing.stretchEasing";
        easing_call.input_json = R"({"easing":"InQuad","t":50,"from":0,"to":100})";
        examples::print_field("easingCall", osbtk::osb_client::Helpers::call(easing_call));

        osbtk::osb_client::HelperOptions timeline_call;
        timeline_call.name = "timeline.durationOf";
        timeline_call.input_json = "{\"timeline\":" + timeline + "}";
        examples::print_field("timelineCall", osbtk::osb_client::Helpers::call(timeline_call));

        auto typed = sdk.helpers();

        examples::print_field(
            "scene2dCall",
            typed.resolve_scene2d(R"({"root":{"name":"root","children":[]}})")
        );

        const auto orbit = typed.orbit(10.0, 10.0, 0.0, 6.283185307179586, 5);
        examples::print_field("scene3dCall", static_cast<int>(orbit.keys.size()));

        osbtk::osb_client::HelperOptions service_call;
        service_call.name = "easing.stretchEasing";
        service_call.input_json = R"({"easing":"InQuad","t":50,"from":0,"to":100})";
        examples::print_field("serviceCall", osbtk::osb_client::Helpers::call(service_call));

        osbtk::osb_client::HelperOptions commands_service;
        commands_service.name = "command.shiftCommands";
        commands_service.input_json = "{\"commands\":" + commands + ",\"delta\":50}";

        examples::print_field(
            "serviceCommands",
            osbtk::osb_client::Helpers::commands(commands_service)
        );

        osbtk::osb_client::HelperOptions keyframes_service;
        keyframes_service.name = "keyframe.scaleKeyframes";
        keyframes_service.input_json = "{\"channel\":" + channel + ",\"factor\":2}";

        examples::print_field(
            "serviceKeyframes",
            osbtk::osb_client::Helpers::keyframes(keyframes_service)
        );
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
