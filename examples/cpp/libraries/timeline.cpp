// Timeline helper client: composition, slicing, transforms and generic call.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        auto& timeline_client = client.timeline;

        const osbtk::osb_client::Channel2d channel = {
            {osbtk::osb_client::Keyframe2d{std::nullopt, 0.0, {0.0, 0.0}},
             osbtk::osb_client::Keyframe2d{std::nullopt, 1000.0, {100.0, 50.0}}}};
        const osbtk::osb_client::TimelineTree timeline = {
            std::nullopt,
            std::vector<osbtk::osb_client::TimelineClipItem>{
                osbtk::osb_client::TimelineClipItem{
                    osbtk::osb_client::Channel2d{{osbtk::osb_client::Keyframe2d{
                        std::nullopt, 0.0, {0.0}}}},
                    0.0},
                osbtk::osb_client::TimelineClipItem{channel, 200.0},
            }};

        osbtk::osb_client::TimelineAddOptions add;
        add.timeline = timeline;
        add.channel = channel;
        add.start = 500.0;
        examples::print_field("add", timeline_client.add(add));

        osbtk::osb_client::TimelineAllClipsOptions all_clips;
        all_clips.timeline = timeline;
        examples::print_field("allClips", timeline_client.all_clips(all_clips));
        osbtk::osb_client::TimelineChildCountOptions child_count;
        child_count.timeline = timeline;
        examples::print_field("childCount", timeline_client.child_count(child_count));
        osbtk::osb_client::TimelineClipCountOptions clip_count;
        clip_count.timeline = timeline;
        examples::print_field("clipCount", timeline_client.clip_count(clip_count));
        osbtk::osb_client::TimelineDurationOptions duration;
        duration.timeline = timeline;
        examples::print_field("duration", timeline_client.duration(duration));
        osbtk::osb_client::TimelineFlushOptions flush;
        flush.timeline = timeline;
        examples::print_field("flush", timeline_client.flush(flush));

        osbtk::osb_client::TimelineGroupOptions group;
        group.timeline = timeline;
        group.child = timeline;
        examples::print_field("group", timeline_client.group(group));

        osbtk::osb_client::TimelineMergeOptions merge;
        merge.timeline = timeline;
        merge.other = timeline;
        examples::print_field("merge", timeline_client.merge(merge));

        examples::print_field("create", timeline_client.new_());

        osbtk::osb_client::TimelineRepeatOptions repeat;
        repeat.timeline = timeline;
        repeat.count = 2;
        examples::print_field("repeat", timeline_client.repeat(repeat));

        osbtk::osb_client::TimelineReverseOptions reverse;
        reverse.timeline = timeline;
        examples::print_field("reverse", timeline_client.reverse(reverse));

        osbtk::osb_client::TimelineScaleOptions scale;
        scale.timeline = timeline;
        scale.factor = 2.0;
        examples::print_field("scale", timeline_client.scale(scale));

        osbtk::osb_client::TimelineShiftOptions shift;
        shift.timeline = timeline;
        shift.delta = 100.0;
        examples::print_field("shift", timeline_client.shift(shift));

        osbtk::osb_client::TimelineSliceOptions slice;
        slice.timeline = timeline;
        slice.start = 0.0;
        slice.end = 100.0;
        examples::print_field("slice", timeline_client.slice(slice));

        osbtk::osb_client::TimelineStaggerOptions stagger;
        stagger.timeline = timeline;
        stagger.step = 100.0;
        examples::print_field("stagger", timeline_client.stagger(stagger));

        osbtk::osb_client::TimelineTimeRangeOptions time_range;
        time_range.timeline = timeline;
        examples::print_field("timeRange", timeline_client.time_range(time_range));

        osbtk::osb_client::HelperOptions call;
        call.name = "timeline.durationOf";
        call.input_json = "{\"timeline\":" + osbtk::osb_client::json(timeline) + "}";
        examples::print_field("call", timeline_client.call(call));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
