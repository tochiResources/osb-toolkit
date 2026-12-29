// Easing helper client: amplification, blending, remapping, sampling and generic call.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::osb_client::EasingAmplifyEasingOptions amplify;
        amplify.easing = "InQuad";
        amplify.t = 0.5;
        amplify.amount = 2.0;

        // Every helper evaluates an easing at progress `t` (0 to 1) and returns the eased value.
        // `amplify` exaggerates the curve by an amount.
        examples::print_field("amplify", osbtk::osb_client::Easing::amplify_easing(amplify));

        osbtk::osb_client::EasingAmplifyBezierOptions amplify_bezier;
        amplify_bezier.x1 = 0.42;
        amplify_bezier.y1 = 0.0;
        amplify_bezier.x2 = 0.58;
        amplify_bezier.y2 = 1.0;
        amplify_bezier.t = 0.5;
        amplify_bezier.amount = 2.0;

        examples::print_field(
            "amplifyBezier",
            osbtk::osb_client::Easing::amplify_bezier(amplify_bezier)
        );

        osbtk::osb_client::EasingBezierValueOptions bezier;
        bezier.x1 = 0.42;
        bezier.y1 = 0.0;
        bezier.x2 = 0.58;
        bezier.y2 = 1.0;
        bezier.t = 0.5;

        // Cubic bezier easing from its two control points (x1, y1, x2, y2), like CSS
        // `cubic-bezier`.
        examples::print_field("bezier", osbtk::osb_client::Easing::bezier_value(bezier));

        osbtk::osb_client::EasingBlendEasingOptions blend;
        blend.a = "InQuad";
        blend.b = "OutQuad";
        blend.t = 0.5;
        blend.amount = 0.5;

        // `blendEasing` mixes two easings by an amount; `composeEasing` feeds the inner easing's
        // result into the outer one.
        examples::print_field("blend", osbtk::osb_client::Easing::blend_easing(blend));

        osbtk::osb_client::HelperOptions call;
        call.name = "easing.reverseEasing";
        call.input_json = R"({"easing":"InQuad","t":0.5})";
        examples::print_field("call", osbtk::osb_client::Easing::call(call));

        osbtk::osb_client::EasingComposeEasingOptions compose;
        compose.outer = "OutQuad";
        compose.inner = "InQuad";
        compose.t = 0.5;
        examples::print_field("compose", osbtk::osb_client::Easing::compose_easing(compose));

        osbtk::osb_client::EasingMirrorEasingOptions mirror;
        mirror.easing = "InQuad";
        mirror.t = 0.25;

        // `mirrorEasing` plays the easing forward then back; `pingPongEasing` keeps bouncing past t
        // = 1; `repeatEasing` restarts it `count` times.
        examples::print_field("mirror", osbtk::osb_client::Easing::mirror_easing(mirror));

        osbtk::osb_client::EasingPingPongEasingOptions ping_pong;
        ping_pong.easing = "InQuad";
        ping_pong.t = 0.75;
        examples::print_field("pingPong", osbtk::osb_client::Easing::ping_pong_easing(ping_pong));

        osbtk::osb_client::EasingSegment first;
        first.start = 0.0;
        first.end = 0.5;
        first.from = 0.0;
        first.to = 0.5;
        first.easing = "InQuad";
        osbtk::osb_client::EasingSegment second;
        second.start = 0.5;
        second.end = 1.0;
        second.from = 0.5;
        second.to = 1.0;
        second.easing = "OutQuad";
        osbtk::osb_client::EasingRemapEasingOptions remap;
        remap.segments = {first, second};
        remap.t = 0.5;

        // `remapEasing` builds one curve from segments, each mapping a slice of progress to a value
        // range with its own easing.
        examples::print_field("remap", osbtk::osb_client::Easing::remap_easing(remap));

        osbtk::osb_client::EasingRepeatEasingOptions repeat;
        repeat.easing = "InQuad";
        repeat.t = 1.25;
        repeat.count = 2;
        examples::print_field("repeat", osbtk::osb_client::Easing::repeat_easing(repeat));

        osbtk::osb_client::EasingReverseEasingOptions reverse;
        reverse.easing = "InQuad";
        reverse.t = 0.25;
        examples::print_field("reverse", osbtk::osb_client::Easing::reverse_easing(reverse));

        osbtk::osb_client::EasingSampleEasingOptions sample;
        sample.easing = "InQuad";
        sample.count = 5;

        // `sampleEasing` and `sampleBezier` return `count` evenly spaced values of the curve.
        examples::print_field("sample", osbtk::osb_client::Easing::sample_easing(sample));

        osbtk::osb_client::EasingSampleBezierOptions sample_bezier;
        sample_bezier.x1 = 0.42;
        sample_bezier.y1 = 0.0;
        sample_bezier.x2 = 0.58;
        sample_bezier.y2 = 1.0;
        sample_bezier.count = 5;

        examples::print_field(
            "sampleBezier",
            osbtk::osb_client::Easing::sample_bezier(sample_bezier)
        );

        osbtk::osb_client::EasingStaggerEasingOptions stagger;
        stagger.index = 3;
        stagger.step = 100.0;

        // `staggerEasing` gives the delay of item `index` when items start `step` ms apart;
        // `stretchEasing` evaluates the easing over a from..to range instead of 0..1.
        examples::print_field("stagger", osbtk::osb_client::Easing::stagger_easing(stagger));

        osbtk::osb_client::EasingStretchEasingOptions stretch;
        stretch.easing = "InQuad";
        stretch.t = 50.0;
        stretch.from = 0.0;
        stretch.to = 100.0;
        examples::print_field("stretch", osbtk::osb_client::Easing::stretch_easing(stretch));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
