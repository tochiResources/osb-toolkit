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
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.FlattenMode;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import shared.Examples;

/** Command helper client: selection, transforms, easing, quantization and generic call. */
public final class Command {
    private Command() {}

    public static void main(String[] args) throws Exception {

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
                                moe.tochi.osbtk.client.core.Command.alignCommands(
                                        CommandAlignCommandsOptions.builder().commands(commands)
                                                .beat(500.0)
                                                .offset(0.0)
                                                .subdivision(4)
                                                .valueStep(0.0)
                                                .build()),
                        "applyBezier",
                                moe.tochi.osbtk.client.core.Command.applyBezier(
                                        CommandApplyBezierOptions.builder().commands(commands)
                                                .kind(StoryboardCommandKind.FADE)
                                                .x1(0.42)
                                                .y1(0.0)
                                                .x2(0.58)
                                                .y2(1.0)
                                                .samples(4)
                                                .build()),
                        "applyEasing",
                                moe.tochi.osbtk.client.core.Command.applyEasing(
                                        CommandApplyEasingOptions.builder().commands(commands)
                                                .kind(StoryboardCommandKind.FADE)
                                                .easing(OsbEasing.OUT_QUAD)
                                                .samples(4)
                                                .build()),
                        "call",
                                moe.tochi.osbtk.client.core.Command.call(
                                        "command.shiftCommands",
                                        Map.of("commands", commands, "delta", 50.0)),
                        "duplicate",
                                moe.tochi.osbtk.client.core.Command.duplicateCommands(
                                        CommandDuplicateCommandsOptions.builder().commands(commands).offset(1000.0).count(2).build()),
                        "filter",
                                moe.tochi.osbtk.client.core.Command.filterCommands(
                                        CommandFilterCommandsOptions.builder().commands(commands)
                                                .kind(StoryboardCommandKind.FADE)
                                                .start(0.0)
                                                .end(150.0)
                                                .build()),
                        "flatten",
                                moe.tochi.osbtk.client.core.Command.flattenCommands(
                                        CommandFlattenCommandsOptions.builder().commands(commands).mode(FlattenMode.MEAN).build()),
                        "map",
                                moe.tochi.osbtk.client.core.Command.mapCommands(
                                        CommandMapCommandsOptions.builder().commands(commands)
                                                .valueScale(2.0)
                                                .valueOffset(0.0)
                                                .build()),
                        "merge",
                                moe.tochi.osbtk.client.core.Command.mergeCommands(
                                        CommandMergeCommandsOptions.builder().commands(commands).tolerance(0.0).build()),
                        "quantize",
                                moe.tochi.osbtk.client.core.Command.quantizeCommands(
                                        CommandQuantizeCommandsOptions.builder().commands(commands).timeStep(50.0).valueStep(0.1).build()),
                        "randomize",
                                moe.tochi.osbtk.client.core.Command.randomizeCommands(
                                        CommandRandomizeCommandsOptions.builder().commands(commands).seed(1L).min(0.0).max(1.0).build()),
                        "remove",
                                moe.tochi.osbtk.client.core.Command.removeCommands(
                                        CommandRemoveCommandsOptions.builder().commands(commands)
                                                .kind(StoryboardCommandKind.FADE)
                                                .start(0.0)
                                                .end(100.0)
                                                .build()),
                        "reverse", moe.tochi.osbtk.client.core.Command.reverseCommands(CommandReverseCommandsOptions.builder().commands(commands).start(0.0).end(300.0).build()),
                        "scale",
                                moe.tochi.osbtk.client.core.Command.scaleCommands(
                                        CommandScaleCommandsOptions.builder().commands(commands).factor(2.0).anchor(0.0).build()),
                        "select",
                                moe.tochi.osbtk.client.core.Command.selectCommands(CommandSelectCommandsOptions.builder().commands(commands).start(150.0).build()),
                        "setEasing",
                                moe.tochi.osbtk.client.core.Command.setEasing(CommandSetEasingOptions.builder().commands(commands).easing(OsbEasing.OUT_QUAD).build()),
                        "shift", moe.tochi.osbtk.client.core.Command.shiftCommands(CommandShiftCommandsOptions.builder().commands(commands).delta(100.0).build()),
                        "split", moe.tochi.osbtk.client.core.Command.splitCommands(CommandSplitCommandsOptions.builder().commands(commands).at(150.0).build()));

        System.out.println(results);
    }
}
