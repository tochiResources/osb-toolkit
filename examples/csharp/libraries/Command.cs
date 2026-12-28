// Command factories and the command editing helpers.

using Newtonsoft.Json.Linq;

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

using CommandLib = tochiRes.osbTK.Client.Core.Command;

namespace OsbExamples.Libraries;

public static class Command
{
    public static void Main()
    {
        // Factories follow the OsbSprite argument order: easing, startTime, endTime, start, end.
        // Shorter forms drop the easing, or give one time and value for an instant command.
        List<StoryboardCommand> commands =
        [
            CommandLib.CreateFade(0, 100, 0, 1),
            CommandLib.CreateFade(OsbEasing.OutQuad, 200, 300, 1, 0),
            CommandLib.CreateMove(0, new Vector2(320, 240)),
            CommandLib.CreateMoveX(OsbEasing.InOutSine, 0, 500, 100, 540),
            CommandLib.CreateColor(0, new Color4(1, 0.5, 0.2, 1)),
            CommandLib.CreateParameter(0, 300, ParameterType.Additive),
            CommandLib.CreateRotate(0, 0.5),
        ];

        // Select the fade commands; most helpers below edit only these.
        List<StoryboardCommand> fades = CommandLib.SelectCommands(
            commands,
            new CommandSelectCommandsOptions { Kind = StoryboardCommandKind.Fade }
        );

        // Editing helpers take the command list first, then their main values.
        StoryboardCommandKind fade = StoryboardCommandKind.Fade;
        var results = new
        {
            created = commands.Count,
            fades = fades.Count,

            // `alignCommands` snaps command times to a beat divided into subdivisions.
            align = CommandLib.AlignCommands(
                commands,
                new CommandAlignCommandsOptions { Beat = 500, Subdivision = 4 }
            ).Count,

            // Bake an easing into a command: it is split into `samples` linear steps that follow
            // the curve.
            applyBezier = CommandLib.ApplyBezier(
                fades, fade, 0.42, 0, 0.58, 1,
                new CommandApplyBezierOptions { Samples = 4 }
            ).Count,

            applyEasing = CommandLib.ApplyEasing(
                fades, fade, OsbEasing.OutQuad,
                new CommandApplyEasingOptions { Samples = 4 }
            ).Count,

            call = CommandLib.Call(
                "command.shiftCommands",
                new JObject { ["commands"] = JArray.FromObject(fades), ["delta"] = 50 }
            ).Count,

            // `duplicateCommands` repeats the commands `count` times, each copy `offset` ms later.
            duplicate = CommandLib.DuplicateCommands(
                fades,
                new CommandDuplicateCommandsOptions { Offset = 1000, Count = 2 }
            ).Count,

            // `filterCommands` keeps and `removeCommands` drops the commands of a kind inside a
            // time window.
            filter = CommandLib.FilterCommands(
                commands,
                new CommandFilterCommandsOptions { Kind = fade, Start = 0, End = 150 }
            ).Count,

            // `flattenCommands` collapses the values to one (here their mean); `mapCommands` scales
            // them; `mergeCommands` joins neighbours that continue each other.
            flatten = CommandLib.FlattenCommands(
                fades,
                new CommandFlattenCommandsOptions { Mode = FlattenMode.Mean }
            ).Count,

            map = CommandLib.MapCommands(
                fades,
                new CommandMapCommandsOptions { ValueScale = 2 }
            ).Count,

            merge = CommandLib.MergeCommands(fades).Count,

            // `quantizeCommands` rounds times and values to steps; `randomizeCommands` replaces the
            // values with seeded random ones between min and max.
            quantize = CommandLib.QuantizeCommands(
                fades,
                new CommandQuantizeCommandsOptions { TimeStep = 50, ValueStep = 0.1 }
            ).Count,

            randomize = CommandLib.RandomizeCommands(
                fades,
                new CommandRandomizeCommandsOptions { Seed = 1, Min = 0, Max = 1 }
            ).Count,

            remove = CommandLib.RemoveCommands(
                commands,
                new CommandRemoveCommandsOptions { Kind = fade, Start = 0, End = 100 }
            ).Count,

            // Time edits: reverse inside a window, scale by a factor, change the easing, shift by a
            // delta or split at a time.
            reverse = CommandLib.ReverseCommands(fades, 0, 300).Count,
            scale = CommandLib.ScaleCommands(fades, 2).Count,
            setEasing = CommandLib.SetEasing(fades, OsbEasing.OutQuad).Count,
            shift = CommandLib.ShiftCommands(commands, 100).Count,
            split = CommandLib.SplitCommands(fades, 150).Count,
        };

        ExampleHelpers.Print(results);
    }
}
