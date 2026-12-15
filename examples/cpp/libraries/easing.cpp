// Easing helper client: amplification, blending, remapping, sampling and generic call.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        auto& easing = client.easing;

        osbtk::osb_client::EasingHelperOptions options;
        options.easing = "InQuad";
        options.t = 0.5;
        options.amount = 2.0;
        examples::print_field("amplify", easing.amplify_easing(options));

        options = {};
        options.x1 = 0.42;
        options.y1 = 0.0;
        options.x2 = 0.58;
        options.y2 = 1.0;
        options.t = 0.5;
        options.amount = 2.0;
        examples::print_field("amplifyBezier", easing.amplify_bezier(options));

        options = {};
        options.x1 = 0.42;
        options.y1 = 0.0;
        options.x2 = 0.58;
        options.y2 = 1.0;
        options.t = 0.5;
        examples::print_field("bezier", easing.bezier_value(options));

        options = {};
        options.a = "InQuad";
        options.b = "OutQuad";
        options.t = 0.5;
        options.amount = 0.5;
        examples::print_field("blend", easing.blend_easing(options));

        osbtk::osb_client::HelperOptions call;
        call.name = "easing.reverseEasing";
        call.input_json = R"({"easing":"InQuad","t":0.5})";
        examples::print_field("call", easing.call(call));

        options = {};
        options.outer = "OutQuad";
        options.inner = "InQuad";
        options.t = 0.5;
        examples::print_field("compose", easing.compose_easing(options));

        options = {};
        options.easing = "InQuad";
        options.t = 0.25;
        examples::print_field("mirror", easing.mirror_easing(options));

        options = {};
        options.easing = "InQuad";
        options.t = 0.75;
        examples::print_field("pingPong", easing.ping_pong_easing(options));

        osbtk::osb_client::EasingSegmentInput first;
        first.start = 0.0;
        first.end = 0.5;
        first.from = 0.0;
        first.to = 0.5;
        first.easing = "InQuad";
        osbtk::osb_client::EasingSegmentInput second;
        second.start = 0.5;
        second.end = 1.0;
        second.from = 0.5;
        second.to = 1.0;
        second.easing = "OutQuad";
        options = {};
        options.segments = {first, second};
        options.t = 0.5;
        examples::print_field("remap", easing.remap_easing(options));

        options = {};
        options.easing = "InQuad";
        options.t = 1.25;
        options.count = 2;
        examples::print_field("repeat", easing.repeat_easing(options));

        options = {};
        options.easing = "InQuad";
        options.t = 0.25;
        examples::print_field("reverse", easing.reverse_easing(options));

        options = {};
        options.easing = "InQuad";
        options.count = 5;
        examples::print_field("sample", easing.sample_easing(options));

        options = {};
        options.x1 = 0.42;
        options.y1 = 0.0;
        options.x2 = 0.58;
        options.y2 = 1.0;
        options.count = 5;
        examples::print_field("sampleBezier", easing.sample_bezier(options));

        options = {};
        options.index = 3;
        options.step = 100.0;
        examples::print_field("stagger", easing.stagger_easing(options));

        options = {};
        options.easing = "InQuad";
        options.t = 50.0;
        options.to = 100.0;
        examples::print_field("stretch", easing.stretch_easing(options));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
