// Keyframe helper client: constructors, channel transforms and generic call.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        const osbtk::osb_client::Channel2d channel = {
            {osbtk::osb_client::ChannelKeyframe{std::nullopt, 0.0, {0.0, 0.0}},
             osbtk::osb_client::ChannelKeyframe{std::nullopt, 1000.0, {100.0, 50.0}}}};

        osbtk::osb_client::KeyframeAlignKeyframesOptions align;
        align.channel = channel;
        align.beat = 250.0;

        // A channel is a list of timed values. `alignKeyframes` snaps the times to a beat length;
        // `easeKeyframes` sets the easing between them.
        examples::print_field("align", osbtk::osb_client::Keyframe::align_keyframes(align));

        osbtk::osb_client::KeyframeEaseKeyframesOptions ease;
        ease.channel = channel;
        ease.easing = osbtk::sdk::OsbEasing::OutQuad;
        examples::print_field("ease", osbtk::osb_client::Keyframe::ease_keyframes(ease));

        osbtk::osb_client::KeyframeFlattenOptions flatten;
        flatten.channel = channel;
        flatten.mode = osbtk::sdk::FlattenMode::Mean;

        // `flatten` collapses the values to one (here their mean).
        examples::print_field("flatten", osbtk::osb_client::Keyframe::flatten(flatten));

        osbtk::osb_client::KeyframeLoopKeyframesOptions loop;
        loop.channel = channel;
        loop.count = 2;

        // `loopKeyframes` and `repeatKeyframes` play the channel `count` times; `mergeKeyframes`
        // joins two channels; `mirror` reflects the times around a pivot.
        examples::print_field("loop", osbtk::osb_client::Keyframe::loop_keyframes(loop));

        osbtk::osb_client::KeyframeMergeKeyframesOptions merge;
        merge.channel = channel;
        merge.other = channel;
        examples::print_field("merge", osbtk::osb_client::Keyframe::merge_keyframes(merge));

        osbtk::osb_client::KeyframeMirrorOptions mirror;
        mirror.channel = channel;
        mirror.pivot = 100.0;
        examples::print_field("mirror", osbtk::osb_client::Keyframe::mirror(mirror));

        osbtk::osb_client::KeyframeOffsetKeyframesOptions offset;
        offset.channel = channel;
        offset.delta = 10.0;
        examples::print_field("offset", osbtk::osb_client::Keyframe::offset_keyframes(offset));

        osbtk::osb_client::KeyframePulseOptions pulse;
        pulse.amplitude = 10.0;
        pulse.frequency = 2.0;

        // Generators: `pulse` builds a wave from an amplitude and frequency; `scatter` and
        // `stagger` build seeded or evenly delayed values.
        examples::print_field("pulse", osbtk::osb_client::Keyframe::pulse(pulse));

        osbtk::osb_client::KeyframeRandomizeOptions randomize;
        randomize.channel = channel;
        randomize.seed = 1;
        randomize.min = 0.0;
        randomize.max = 10.0;

        // `randomize` replaces the values with seeded random ones between min and max.
        examples::print_field("randomize", osbtk::osb_client::Keyframe::randomize(randomize));

        osbtk::osb_client::KeyframeRepeatKeyframesOptions repeat;
        repeat.channel = channel;
        repeat.count = 2;
        examples::print_field("repeat", osbtk::osb_client::Keyframe::repeat_keyframes(repeat));

        osbtk::osb_client::KeyframeResampleKeyframesOptions resample;
        resample.channel = channel;
        resample.count = 5;

        examples::print_field(
            // `resampleKeyframes` evaluates the channel at `count` even times; `simplifyKeyframes`
            // drops keys the curve does not need within a tolerance; `smoothKeyframes` averages
            // over a window.
            "resample",
            osbtk::osb_client::Keyframe::resample_keyframes(resample)
        );

        osbtk::osb_client::KeyframeReverseKeyframesOptions reverse;
        reverse.channel = channel;
        examples::print_field("reverse", osbtk::osb_client::Keyframe::reverse_keyframes(reverse));

        osbtk::osb_client::KeyframeScaleKeyframesOptions scale;
        scale.channel = channel;
        scale.factor = 2.0;
        examples::print_field("scale", osbtk::osb_client::Keyframe::scale_keyframes(scale));

        osbtk::osb_client::KeyframeScatterOptions scatter;
        scatter.seed = 1;
        scatter.count = 5;
        examples::print_field("scatter", osbtk::osb_client::Keyframe::scatter(scatter));

        osbtk::osb_client::KeyframeSimplifyKeyframesOptions simplify;
        simplify.channel = channel;
        simplify.tolerance = 0.5;

        examples::print_field(
            "simplify",
            osbtk::osb_client::Keyframe::simplify_keyframes(simplify)
        );

        osbtk::osb_client::KeyframeSmoothKeyframesOptions smooth;
        smooth.channel = channel;
        smooth.window = 3;
        examples::print_field("smooth", osbtk::osb_client::Keyframe::smooth_keyframes(smooth));

        osbtk::osb_client::KeyframeStaggerOptions stagger;
        stagger.index = 3;
        stagger.step = 100.0;
        examples::print_field("stagger", osbtk::osb_client::Keyframe::stagger(stagger));

        osbtk::osb_client::HelperOptions call;
        call.name = "keyframe.scaleKeyframes";

        call.input_json =
            "{\"channel\":" + osbtk::osb_client::json(channel) + ",\"factor\":2}";

        examples::print_field("call", osbtk::osb_client::Keyframe::call(call));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
