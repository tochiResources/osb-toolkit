// Command helper client: selection, transforms, easing, quantization and generic call.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::sdk::Client sdk(lib);

        // Command helper inputs are raw JSON arrays so the typed command value
        // shapes (`{kind, value}`) are preserved; the SDK `Commands` facade and
        // the 3D helpers accept the same wire shape.
        const std::string commands = R"([
  {"kind":"fade","startTime":0,"endTime":100,"easing":"None","start":{"kind":"scalar","value":0},"end":{"kind":"scalar","value":1}},
  {"kind":"fade","startTime":200,"endTime":300,"easing":"None","start":{"kind":"scalar","value":1},"end":{"kind":"scalar","value":0}}
])";
        auto command_lib = sdk.commands();
        auto helpers = sdk.helpers();

        // `alignCommands` snaps command times to a beat divided into subdivisions.
        examples::print_field("align", command_lib.align(commands, 500.0, 0.0, 4, 0.0));

        // Bake an easing into a command: it is split into `samples` linear steps that follow the
        // curve.
        examples::print_field("applyBezier",
                              helpers.apply_bezier(commands, "fade", 0.42, 0.0, 0.58, 1.0, 4));

        examples::print_field("applyEasing",
                              helpers.apply_easing(commands, "fade", "OutQuad", 4));

        examples::print_field("call",
                              helpers.call("command.shiftCommands",
                                           "{\"commands\":" + commands + ",\"delta\":50}"));

        // `duplicateCommands` repeats the commands `count` times, each copy `offset` ms later.
        examples::print_field("duplicate", command_lib.duplicate(commands, 1000.0, 2));

        // `filterCommands` keeps and `removeCommands` drops the commands of a kind inside a time
        // window.
        examples::print_field("filter",
                              command_lib.filter(commands,
                                                 ",\"kind\":\"fade\",\"start\":0,\"end\":150"));

        // `flattenCommands` collapses the values to one (here their mean); `mapCommands` scales
        // them; `mergeCommands` joins neighbours that continue each other.
        examples::print_field("flatten", command_lib.flatten(commands, "mean"));
        examples::print_field("map", command_lib.map(commands, 2.0, 0.0));
        examples::print_field("merge", command_lib.merge(commands, 0.0));

        // `quantizeCommands` rounds times and values to steps; `randomizeCommands` replaces the
        // values with seeded random ones between min and max.
        examples::print_field("quantize", command_lib.quantize(commands, 50.0, 0.1));
        examples::print_field("randomize", command_lib.randomize(commands, 0.0, 1.0, 1));

        examples::print_field("remove",
                              command_lib.remove(commands,
                                                 ",\"kind\":\"fade\",\"start\":0,\"end\":100"));

        // Time edits: reverse inside a window, scale by a factor, change the easing, shift by a
        // delta or split at a time.
        examples::print_field("reverse", command_lib.reverse(commands, 0.0, 0.0));
        examples::print_field("scale", command_lib.scale(commands, 2.0, 0.0));
        examples::print_field("select", command_lib.select(commands, ",\"start\":150"));
        examples::print_field("setEasing", helpers.set_easing(commands, "OutQuad"));
        examples::print_field("shift", command_lib.shift(commands, 100.0));
        examples::print_field("split", command_lib.split(commands, 150.0));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
