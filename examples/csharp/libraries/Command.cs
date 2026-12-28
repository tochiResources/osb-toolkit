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
            align = CommandLib.AlignCommands(
                commands,
                new CommandAlignCommandsOptions { Beat = 500, Subdivision = 4 }
            ).Count,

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

            duplicate = CommandLib.DuplicateCommands(
                fades,
                new CommandDuplicateCommandsOptions { Offset = 1000, Count = 2 }
            ).Count,

            filter = CommandLib.FilterCommands(
                commands,
                new CommandFilterCommandsOptions { Kind = fade, Start = 0, End = 150 }
            ).Count,

            flatten = CommandLib.FlattenCommands(
                fades,
                new CommandFlattenCommandsOptions { Mode = FlattenMode.Mean }
            ).Count,

            map = CommandLib.MapCommands(
                fades,
                new CommandMapCommandsOptions { ValueScale = 2 }
            ).Count,

            merge = CommandLib.MergeCommands(fades).Count,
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

            reverse = CommandLib.ReverseCommands(fades, 0, 300).Count,
            scale = CommandLib.ScaleCommands(fades, 2).Count,
            setEasing = CommandLib.SetEasing(fades, OsbEasing.OutQuad).Count,
            shift = CommandLib.ShiftCommands(commands, 100).Count,
            split = CommandLib.SplitCommands(fades, 150).Count,
        };

        ExampleHelpers.Print(results);
    }
}
