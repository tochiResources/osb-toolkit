package libraries;

import java.util.List;
import java.util.Map;

import moe.tochi.osbtk.client.CommandAlignCommandsOptions;
import moe.tochi.osbtk.client.CommandApplyBezierOptions;
import moe.tochi.osbtk.client.CommandApplyEasingOptions;
import moe.tochi.osbtk.client.CommandDuplicateCommandsOptions;
import moe.tochi.osbtk.client.CommandFilterCommandsOptions;
import moe.tochi.osbtk.client.CommandFlattenCommandsOptions;
import moe.tochi.osbtk.client.CommandMapCommandsOptions;
import moe.tochi.osbtk.client.CommandQuantizeCommandsOptions;
import moe.tochi.osbtk.client.CommandRandomizeCommandsOptions;
import moe.tochi.osbtk.client.CommandRemoveCommandsOptions;
import moe.tochi.osbtk.client.CommandSelectCommandsOptions;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.FlattenMode;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.ParameterType;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import moe.tochi.osbtk.model.Vector2;
import examples.Examples;

/** Command factories and the command editing helpers. */
public final class Command {
    private Command() {}

    public static void main(String[] args) throws Exception {
        // Factories follow the OsbSprite argument order: easing, startTime, endTime, start, end.
        // Shorter forms drop the easing, or give one time and value for an instant command.
        List<StoryboardCommand> commands =
                List.of(
                        Commands.createFade(0.0, 100.0, 0.0, 1.0),
                        Commands.createFade(OsbEasing.OUT_QUAD, 200.0, 300.0, 1.0, 0.0),
                        Commands.createMove(0.0, new Vector2().x(320.0).y(240.0)),
                        Commands.createMoveX(OsbEasing.IN_OUT_SINE, 0.0, 500.0, 100.0, 540.0),
                        Commands.createColor(0.0, new Color4(1.0, 0.5, 0.2, 1.0)),
                        Commands.createParameter(0.0, 300.0, ParameterType.ADDITIVE),
                        Commands.createRotate(0.0, 0.5));

        StoryboardCommandKind fade = StoryboardCommandKind.FADE;

        // Select the fade commands; most helpers below edit only these.
        List<StoryboardCommand> fades =
                Commands.selectCommands(
                        commands, CommandSelectCommandsOptions.builder().kind(fade));

        // Editing helpers take the command list first, then their main values.
        Map<String, Object> results =
                Examples.map(
                        "created", commands.size(),
                        "fades", fades.size(),

                        // `alignCommands` snaps command times to a beat divided into subdivisions.
                        "align",
                                Commands.alignCommands(
                                                commands,
                                                CommandAlignCommandsOptions.builder()
                                                        .beat(500.0)
                                                        .subdivision(4))
                                        .size(),

                        // Bake an easing into a command: it is split into `samples` linear steps
                        // that follow the curve.
                        "applyBezier",
                                Commands.applyBezier(
                                                fades, fade, 0.42, 0.0, 0.58, 1.0,
                                                CommandApplyBezierOptions.builder().samples(4))
                                        .size(),

                        "applyEasing",
                                Commands.applyEasing(
                                                fades, fade, OsbEasing.OUT_QUAD,
                                                CommandApplyEasingOptions.builder().samples(4))
                                        .size(),

                        "call",
                                Commands.call(
                                                "command.shiftCommands",
                                                Map.of("commands", fades, "delta", 50))
                                        .size(),

                        // `duplicateCommands` repeats the commands `count` times, each copy
                        // `offset` ms later.
                        "duplicate",
                                Commands.duplicateCommands(
                                                fades, CommandDuplicateCommandsOptions.builder()
                                                        .offset(1000.0)
                                                        .count(2))
                                        .size(),

                        // `filterCommands` keeps and `removeCommands` drops the commands of a kind
                        // inside a time window.
                        "filter",
                                Commands.filterCommands(
                                                commands,
                                                CommandFilterCommandsOptions.builder()
                                                        .kind(fade)
                                                        .start(0.0)
                                                        .end(150.0))
                                        .size(),

                        // `flattenCommands` collapses the values to one (here their mean);
                        // `mapCommands` scales them; `mergeCommands` joins neighbours that continue
                        // each other.
                        "flatten",
                                Commands.flattenCommands(
                                                fades, CommandFlattenCommandsOptions.builder().mode(FlattenMode.MEAN))
                                        .size(),

                        "map",
                                Commands.mapCommands(
                                        fades, CommandMapCommandsOptions.builder().valueScale(2.0))
                                        .size(),

                        "merge", Commands.mergeCommands(fades).size(),

                        // `quantizeCommands` rounds times and values to steps; `randomizeCommands`
                        // replaces the values with seeded random ones between min and max.
                        "quantize",
                                Commands.quantizeCommands(
                                                fades,
                                                CommandQuantizeCommandsOptions.builder()
                                                        .timeStep(50.0)
                                                        .valueStep(0.1))
                                        .size(),

                        "randomize",
                                Commands.randomizeCommands(
                                                fades,
                                                CommandRandomizeCommandsOptions.builder()
                                                        .seed(1L)
                                                        .min(0.0)
                                                        .max(1.0))
                                        .size(),

                        "remove",
                                Commands.removeCommands(
                                                commands,
                                                CommandRemoveCommandsOptions.builder()
                                                        .kind(fade)
                                                        .start(0.0)
                                                        .end(100.0))
                                        .size(),

                        // Time edits: reverse inside a window, scale by a factor, change the
                        // easing, shift by a delta or split at a time.
                        "reverse", Commands.reverseCommands(fades, 0.0, 300.0).size(),
                        "scale", Commands.scaleCommands(fades, 2.0).size(),
                        "setEasing", Commands.setEasing(fades, OsbEasing.OUT_QUAD).size(),
                        "shift", Commands.shiftCommands(commands, 100.0).size(),
                        "split", Commands.splitCommands(fades, 150.0).size());

        System.out.println(results);
    }

    /** The SDK command client (this example class shares its name). */
    private abstract static class Commands extends moe.tochi.osbtk.client.core.Command {}
}
