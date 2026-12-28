// Timeline helper client: composition, slicing, transforms and generic call.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        const osbtk::osb_client::Channel2d channel = {
            {osbtk::osb_client::ChannelKeyframe{std::nullopt, 0.0, {0.0, 0.0}},
             osbtk::osb_client::ChannelKeyframe{std::nullopt, 1000.0, {100.0, 50.0}}}};

        const osbtk::osb_client::TimelineTree timeline = {
            std::nullopt,
            std::vector<osbtk::osb_client::TimelineClipItem>{
                osbtk::osb_client::TimelineClipItem{
                    osbtk::osb_client::Channel2d{{osbtk::osb_client::ChannelKeyframe{
                        std::nullopt, 0.0, {0.0}}}},

                    0.0},

                osbtk::osb_client::TimelineClipItem{channel, 200.0},
            }};

        osbtk::osb_client::TimelineAddOptions add;
        add.timeline = timeline;
        add.channel = channel;
        add.start = 500.0;

        // A timeline holds clips (channels placed at a start time) and child timelines. `add`
        // places a channel at 500 ms.
        examples::print_field("add", osbtk::osb_client::Timeline::add(add));

        osbtk::osb_client::TimelineAllClipsOptions all_clips;
        all_clips.timeline = timeline;

        // Queries: every clip (children included), the child and clip counts and the total
        // duration.
        examples::print_field("allClips", osbtk::osb_client::Timeline::all_clips(all_clips));
        osbtk::osb_client::TimelineChildCountOptions child_count;
        child_count.timeline = timeline;
        examples::print_field("childCount", osbtk::osb_client::Timeline::child_count(child_count));
        osbtk::osb_client::TimelineClipCountOptions clip_count;
        clip_count.timeline = timeline;
        examples::print_field("clipCount", osbtk::osb_client::Timeline::clip_count(clip_count));
        osbtk::osb_client::TimelineDurationOptions duration;
        duration.timeline = timeline;
        examples::print_field("duration", osbtk::osb_client::Timeline::duration(duration));
        osbtk::osb_client::TimelineFlushOptions flush;
        flush.timeline = timeline;

        // `flush` bakes the clips into a single timeline; `group` nests one as a child and `merge`
        // joins two.
        examples::print_field("flush", osbtk::osb_client::Timeline::flush(flush));

        osbtk::osb_client::TimelineGroupOptions group;
        group.timeline = timeline;
        group.child = timeline;
        examples::print_field("group", osbtk::osb_client::Timeline::group(group));

        osbtk::osb_client::TimelineMergeOptions merge;
        merge.timeline = timeline;
        merge.other = timeline;
        examples::print_field("merge", osbtk::osb_client::Timeline::merge(merge));

        examples::print_field("create", osbtk::osb_client::Timeline::new_());

        osbtk::osb_client::TimelineRepeatOptions repeat;
        repeat.timeline = timeline;
        repeat.count = 2;

        // Time edits on the whole tree: repeat, reverse, scale, shift, slice a window and stagger
        // the clips `step` ms apart.
        examples::print_field("repeat", osbtk::osb_client::Timeline::repeat(repeat));

        osbtk::osb_client::TimelineReverseOptions reverse;
        reverse.timeline = timeline;
        examples::print_field("reverse", osbtk::osb_client::Timeline::reverse(reverse));

        osbtk::osb_client::TimelineScaleOptions scale;
        scale.timeline = timeline;
        scale.factor = 2.0;
        examples::print_field("scale", osbtk::osb_client::Timeline::scale(scale));

        osbtk::osb_client::TimelineShiftOptions shift;
        shift.timeline = timeline;
        shift.delta = 100.0;
        examples::print_field("shift", osbtk::osb_client::Timeline::shift(shift));

        osbtk::osb_client::TimelineSliceOptions slice;
        slice.timeline = timeline;
        slice.start = 0.0;
        slice.end = 100.0;
        examples::print_field("slice", osbtk::osb_client::Timeline::slice(slice));

        osbtk::osb_client::TimelineStaggerOptions stagger;
        stagger.timeline = timeline;
        stagger.step = 100.0;
        examples::print_field("stagger", osbtk::osb_client::Timeline::stagger(stagger));

        osbtk::osb_client::TimelineTimeRangeOptions time_range;
        time_range.timeline = timeline;
        examples::print_field("timeRange", osbtk::osb_client::Timeline::time_range(time_range));

        osbtk::osb_client::HelperOptions call;
        call.name = "timeline.durationOf";
        call.input_json = "{\"timeline\":" + osbtk::osb_client::json(timeline) + "}";
        examples::print_field("call", osbtk::osb_client::Timeline::call(call));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
