// Timeline helper client: composition, slicing, transforms and generic call.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        auto& timeline_client = client.timeline;

        const std::string channel =
            R"({"keys":[{"time":0,"value":[0,0]},{"time":1000,"value":[100,50]}]})";
        const std::string timeline = R"({"clips":[)"
            R"({"start":0,"channel":{"keys":[{"time":0,"value":[0]},{"time":100,"value":[1]}]}},)"
            R"({"start":200,"channel":)"
            R"({"keys":[{"time":0,"value":[0,0]},{"time":1000,"value":[100,50]}]}})"
            R"(]})";

        osbtk::osb_client::TimelineOptions options;
        options.timeline = timeline;
        options.channel = channel;
        options.start = 500.0;
        examples::print_field("add", timeline_client.add(options));

        options = {};
        options.timeline = timeline;
        examples::print_field("allClips", timeline_client.all_clips(options));
        examples::print_field("childCount", timeline_client.child_count(options));
        examples::print_field("clipCount", timeline_client.clip_count(options));
        examples::print_field("duration", timeline_client.duration(options));
        examples::print_field("flush", timeline_client.flush(options));

        options = {};
        options.child = timeline;
        examples::print_field("group", timeline_client.group(options));

        options = {};
        options.timeline = timeline;
        options.other = timeline;
        examples::print_field("merge", timeline_client.merge(options));

        options = {};
        options.channel = channel;
        examples::print_field("create", timeline_client.new_(options));

        options = {};
        options.timeline = timeline;
        options.count = 2;
        examples::print_field("repeat", timeline_client.repeat(options));

        options = {};
        options.timeline = timeline;
        examples::print_field("reverse", timeline_client.reverse(options));

        options = {};
        options.timeline = timeline;
        options.factor = 2.0;
        examples::print_field("scale", timeline_client.scale(options));

        options = {};
        options.timeline = timeline;
        options.delta = 100.0;
        examples::print_field("shift", timeline_client.shift(options));

        options = {};
        options.timeline = timeline;
        options.end = 100.0;
        examples::print_field("slice", timeline_client.slice(options));

        options = {};
        options.timeline = timeline;
        options.step = 100.0;
        options.count = 3;
        examples::print_field("stagger", timeline_client.stagger(options));

        options = {};
        options.timeline = timeline;
        examples::print_field("timeRange", timeline_client.time_range(options));

        osbtk::osb_client::HelperOptions call;
        call.name = "timeline.durationOf";
        call.input_json = "{\"timeline\":" + timeline + "}";
        examples::print_field("call", timeline_client.call(call));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
