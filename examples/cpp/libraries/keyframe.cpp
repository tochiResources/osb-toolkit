// Keyframe helper client: constructors, channel transforms and generic call.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        auto& keyframe = client.keyframe;

        const std::string channel =
            R"({"keys":[{"time":0,"value":[0,0]},{"time":1000,"value":[100,50]}]})";

        osbtk::osb_client::KeyframeOptions options;
        options.channel = channel;

        options.beat = 250.0;
        examples::print_field("align", keyframe.align_keyframes(options));

        options = {};
        options.channel = channel;
        options.easing = "OutQuad";
        examples::print_field("ease", keyframe.ease_keyframes(options));

        options = {};
        options.channel = channel;
        options.mode = "mean";
        examples::print_field("flatten", keyframe.flatten(options));

        options = {};
        options.channel = channel;
        options.count = 2;
        examples::print_field("loop", keyframe.loop_keyframes(options));

        options = {};
        options.channel = channel;
        options.other = channel;
        examples::print_field("merge", keyframe.merge_keyframes(options));

        options = {};
        options.channel = channel;
        options.pivot = 100.0;
        examples::print_field("mirror", keyframe.mirror(options));

        options = {};
        options.channel = channel;
        options.delta = 10.0;
        examples::print_field("offset", keyframe.offset_keyframes(options));

        options = {};
        options.channel = channel;
        options.amplitude = 10.0;
        options.frequency = 2.0;
        examples::print_field("pulse", keyframe.pulse(options));

        options = {};
        options.channel = channel;
        options.seed = 1;
        options.min = "0";
        options.max = "10";
        examples::print_field("randomize", keyframe.randomize(options));

        options = {};
        options.channel = channel;
        options.count = 2;
        examples::print_field("repeat", keyframe.repeat_keyframes(options));

        options = {};
        options.channel = channel;
        options.count = 5;
        examples::print_field("resample", keyframe.resample_keyframes(options));

        options = {};
        options.channel = channel;
        examples::print_field("reverse", keyframe.reverse_keyframes(options));

        options = {};
        options.channel = channel;
        options.factor = 2.0;
        examples::print_field("scale", keyframe.scale_keyframes(options));

        options = {};
        options.seed = 1;
        options.count = 5;
        examples::print_field("scatter", keyframe.scatter(options));

        options = {};
        options.channel = channel;
        options.tolerance = 0.5;
        examples::print_field("simplify", keyframe.simplify_keyframes(options));

        options = {};
        options.channel = channel;
        options.window = 3;
        examples::print_field("smooth", keyframe.smooth_keyframes(options));

        options = {};
        options.index = 3;
        options.step = 100.0;
        examples::print_field("stagger", keyframe.stagger(options));

        osbtk::osb_client::HelperOptions call;
        call.name = "keyframe.scaleKeyframes";
        call.input_json = "{\"channel\":" + channel + ",\"factor\":2}";
        examples::print_field("call", keyframe.call(call));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
