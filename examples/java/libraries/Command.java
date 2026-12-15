package libraries;

import java.util.List;
import java.util.Map;

import com.google.gson.reflect.TypeToken;

import moe.tochi.osbtk.JSON;
import moe.tochi.osbtk.api.CommandAPI;
import moe.tochi.osbtk.client.CommandHelperOptions;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import shared.Examples;

/** Command helper client: selection, transforms, easing, quantization and generic call. */
public final class Command {
    private Command() {}

    public static void main(String[] args) throws Exception {
        var command =
                new moe.tochi.osbtk.client.core.Command(
                        new CommandAPI(Examples.statelessClient()));
        String raw =
                "[{\"kind\":\"fade\",\"startTime\":0,\"endTime\":100,\"easing\":\"None\","
                        + "\"start\":{\"kind\":\"scalar\",\"value\":0},\"end\":{\"kind\":\"scalar\",\"value\":1}},"
                        + "{\"kind\":\"fade\",\"startTime\":200,\"endTime\":300,\"easing\":\"None\","
                        + "\"start\":{\"kind\":\"scalar\",\"value\":1},\"end\":{\"kind\":\"scalar\",\"value\":0}}]";
        List<StoryboardCommand> commands =
                JSON.getGson()
                        .fromJson(
                                raw, new TypeToken<List<StoryboardCommand>>() {}.getType());
        CommandHelperOptions.Builder commandsOption = CommandHelperOptions.builder().commands(commands);

        Map<String, Object> results =
                Examples.map(
                        "align",
                                command.alignCommands(
                                        commandsOption
                                                .beat(500.0)
                                                .offset(0.0)
                                                .subdivision(4)
                                                .valueStep(0.0)
                                                .build()),
                        "applyBezier",
                                command.applyBezier(
                                        commandsOption
                                                .kind(StoryboardCommandKind.FADE)
                                                .x1(0.42)
                                                .y1(0.0)
                                                .x2(0.58)
                                                .y2(1.0)
                                                .samples(4)
                                                .build()),
                        "applyEasing",
                                command.applyEasing(
                                        commandsOption
                                                .kind(StoryboardCommandKind.FADE)
                                                .easing(Easing.OUT_QUAD)
                                                .samples(4)
                                                .build()),
                        "call",
                                command.call(
                                        "command.shiftCommands",
                                        Map.of("commands", commands, "delta", 50.0)),
                        "duplicate",
                                command.duplicateCommands(
                                        commandsOption.offset(1000.0).count(2).build()),
                        "filter",
                                command.filterCommands(
                                        commandsOption
                                                .kind(StoryboardCommandKind.FADE)
                                                .start(0.0)
                                                .end(150.0)
                                                .build()),
                        "flatten",
                                command.flattenCommands(
                                        commandsOption.mode("mean").build()),
                        "map",
                                command.mapCommands(
                                        commandsOption
                                                .kind(StoryboardCommandKind.FADE)
                                                .valueScale(2.0)
                                                .valueOffset(0.0)
                                                .build()),
                        "merge",
                                command.mergeCommands(
                                        commandsOption.tolerance(0.0).build()),
                        "quantize",
                                command.quantizeCommands(
                                        commandsOption.timeStep(50.0).valueStep(0.1).build()),
                        "randomize",
                                command.randomizeCommands(
                                        commandsOption.seed(1L).min(0.0).max(1.0).build()),
                        "remove",
                                command.removeCommands(
                                        commandsOption
                                                .kind(StoryboardCommandKind.FADE)
                                                .start(0.0)
                                                .end(100.0)
                                                .build()),
                        "reverse", command.reverseCommands(commandsOption.build()),
                        "scale",
                                command.scaleCommands(
                                        commandsOption.factor(2.0).anchor(0.0).build()),
                        "select",
                                command.selectCommands(commandsOption.start(150.0).build()),
                        "setEasing",
                                command.setEasing(commandsOption.easing(Easing.OUT_QUAD).build()),
                        "shift", command.shiftCommands(commandsOption.delta(100.0).build()),
                        "split", command.splitCommands(commandsOption.at(150.0).build()));

        System.out.println(results);
    }
}
