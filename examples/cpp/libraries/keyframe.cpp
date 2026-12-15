// Keyframe helper client: constructors, channel transforms and generic call.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        auto& keyframe = client.keyframe;

        const osbtk::osb_client::Channel2d channel = {
            {osbtk::osb_client::Keyframe2d{std::nullopt, 0.0, {0.0, 0.0}},
             osbtk::osb_client::Keyframe2d{std::nullopt, 1000.0, {100.0, 50.0}}}};

        osbtk::osb_client::KeyframeAlignKeyframesOptions align;
        align.channel = channel;
        align.beat = 250.0;
        examples::print_field("align", keyframe.align_keyframes(align));

        osbtk::osb_client::KeyframeEaseKeyframesOptions ease;
        ease.channel = channel;
        ease.easing = "OutQuad";
        examples::print_field("ease", keyframe.ease_keyframes(ease));

        osbtk::osb_client::KeyframeFlattenOptions flatten;
        flatten.channel = channel;
        flatten.mode = "mean";
        examples::print_field("flatten", keyframe.flatten(flatten));

        osbtk::osb_client::KeyframeLoopKeyframesOptions loop;
        loop.channel = channel;
        loop.count = 2;
        examples::print_field("loop", keyframe.loop_keyframes(loop));

        osbtk::osb_client::KeyframeMergeKeyframesOptions merge;
        merge.channel = channel;
        merge.other = channel;
        examples::print_field("merge", keyframe.merge_keyframes(merge));

        osbtk::osb_client::KeyframeMirrorOptions mirror;
        mirror.channel = channel;
        mirror.pivot = 100.0;
        examples::print_field("mirror", keyframe.mirror(mirror));

        osbtk::osb_client::KeyframeOffsetKeyframesOptions offset;
        offset.channel = channel;
        offset.delta = 10.0;
        examples::print_field("offset", keyframe.offset_keyframes(offset));

        osbtk::osb_client::KeyframePulseOptions pulse;
        pulse.amplitude = 10.0;
        pulse.frequency = 2.0;
        examples::print_field("pulse", keyframe.pulse(pulse));

        osbtk::osb_client::KeyframeRandomizeOptions randomize;
        randomize.channel = channel;
        randomize.seed = 1;
        randomize.min = 0.0;
        randomize.max = 10.0;
        examples::print_field("randomize", keyframe.randomize(randomize));

        osbtk::osb_client::KeyframeRepeatKeyframesOptions repeat;
        repeat.channel = channel;
        repeat.count = 2;
        examples::print_field("repeat", keyframe.repeat_keyframes(repeat));

        osbtk::osb_client::KeyframeResampleKeyframesOptions resample;
        resample.channel = channel;
        resample.count = 5;
        examples::print_field("resample", keyframe.resample_keyframes(resample));

        osbtk::osb_client::KeyframeReverseKeyframesOptions reverse;
        reverse.channel = channel;
        examples::print_field("reverse", keyframe.reverse_keyframes(reverse));

        osbtk::osb_client::KeyframeScaleKeyframesOptions scale;
        scale.channel = channel;
        scale.factor = 2.0;
        examples::print_field("scale", keyframe.scale_keyframes(scale));

        osbtk::osb_client::KeyframeScatterOptions scatter;
        scatter.seed = 1;
        scatter.count = 5;
        examples::print_field("scatter", keyframe.scatter(scatter));

        osbtk::osb_client::KeyframeSimplifyKeyframesOptions simplify;
        simplify.channel = channel;
        simplify.tolerance = 0.5;
        examples::print_field("simplify", keyframe.simplify_keyframes(simplify));

        osbtk::osb_client::KeyframeSmoothKeyframesOptions smooth;
        smooth.channel = channel;
        smooth.window = 3;
        examples::print_field("smooth", keyframe.smooth_keyframes(smooth));

        osbtk::osb_client::KeyframeStaggerOptions stagger;
        stagger.index = 3;
        stagger.step = 100.0;
        examples::print_field("stagger", keyframe.stagger(stagger));

        osbtk::osb_client::HelperOptions call;
        call.name = "keyframe.scaleKeyframes";
        call.input_json =
            "{\"channel\":" + osbtk::osb_client::json(channel) + ",\"factor\":2}";
        examples::print_field("call", keyframe.call(call));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
