package libraries;

import java.util.List;
import java.util.Map;

import com.google.gson.reflect.TypeToken;

import moe.tochi.osbtk.JSON;
import moe.tochi.osbtk.api.CommandAPI;
import moe.tochi.osbtk.client.CommandAlignCommandsOptions;
import moe.tochi.osbtk.client.CommandApplyBezierOptions;
import moe.tochi.osbtk.client.CommandApplyEasingOptions;
import moe.tochi.osbtk.client.CommandDuplicateCommandsOptions;
import moe.tochi.osbtk.client.CommandFilterCommandsOptions;
import moe.tochi.osbtk.client.CommandFlattenCommandsOptions;
import moe.tochi.osbtk.client.CommandMapCommandsOptions;
import moe.tochi.osbtk.client.CommandMergeCommandsOptions;
import moe.tochi.osbtk.client.CommandQuantizeCommandsOptions;
import moe.tochi.osbtk.client.CommandRandomizeCommandsOptions;
import moe.tochi.osbtk.client.CommandRemoveCommandsOptions;
import moe.tochi.osbtk.client.CommandReverseCommandsOptions;
import moe.tochi.osbtk.client.CommandScaleCommandsOptions;
import moe.tochi.osbtk.client.CommandSelectCommandsOptions;
import moe.tochi.osbtk.client.CommandSetEasingOptions;
import moe.tochi.osbtk.client.CommandShiftCommandsOptions;
import moe.tochi.osbtk.client.CommandSplitCommandsOptions;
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
        Map<String, Object> results =
                Examples.map(
                        "align",
                                command.alignCommands(
                                        CommandAlignCommandsOptions.builder().commands(commands)
                                                .beat(500.0)
                                                .offset(0.0)
                                                .subdivision(4)
                                                .valueStep(0.0)
                                                .build()),
                        "applyBezier",
                                command.applyBezier(
                                        CommandApplyBezierOptions.builder().commands(commands)
                                                .kind(StoryboardCommandKind.FADE)
                                                .x1(0.42)
                                                .y1(0.0)
                                                .x2(0.58)
                                                .y2(1.0)
                                                .samples(4)
                                                .build()),
                        "applyEasing",
                                command.applyEasing(
                                        CommandApplyEasingOptions.builder().commands(commands)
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
                                        CommandDuplicateCommandsOptions.builder().commands(commands).offset(1000.0).count(2).build()),
                        "filter",
                                command.filterCommands(
                                        CommandFilterCommandsOptions.builder().commands(commands)
                                                .kind(StoryboardCommandKind.FADE)
                                                .start(0.0)
                                                .end(150.0)
                                                .build()),
                        "flatten",
                                command.flattenCommands(
                                        CommandFlattenCommandsOptions.builder().commands(commands).mode("mean").build()),
                        "map",
                                command.mapCommands(
                                        CommandMapCommandsOptions.builder().commands(commands)
                                                .valueScale(2.0)
                                                .valueOffset(0.0)
                                                .build()),
                        "merge",
                                command.mergeCommands(
                                        CommandMergeCommandsOptions.builder().commands(commands).tolerance(0.0).build()),
                        "quantize",
                                command.quantizeCommands(
                                        CommandQuantizeCommandsOptions.builder().commands(commands).timeStep(50.0).valueStep(0.1).build()),
                        "randomize",
                                command.randomizeCommands(
                                        CommandRandomizeCommandsOptions.builder().commands(commands).seed(1L).min(0.0).max(1.0).build()),
                        "remove",
                                command.removeCommands(
                                        CommandRemoveCommandsOptions.builder().commands(commands)
                                                .kind(StoryboardCommandKind.FADE)
                                                .start(0.0)
                                                .end(100.0)
                                                .build()),
                        "reverse", command.reverseCommands(CommandReverseCommandsOptions.builder().commands(commands).start(0.0).end(300.0).build()),
                        "scale",
                                command.scaleCommands(
                                        CommandScaleCommandsOptions.builder().commands(commands).factor(2.0).anchor(0.0).build()),
                        "select",
                                command.selectCommands(CommandSelectCommandsOptions.builder().commands(commands).start(150.0).build()),
                        "setEasing",
                                command.setEasing(CommandSetEasingOptions.builder().commands(commands).easing(Easing.OUT_QUAD).build()),
                        "shift", command.shiftCommands(CommandShiftCommandsOptions.builder().commands(commands).delta(100.0).build()),
                        "split", command.splitCommands(CommandSplitCommandsOptions.builder().commands(commands).at(150.0).build()));

        System.out.println(results);
    }
}
