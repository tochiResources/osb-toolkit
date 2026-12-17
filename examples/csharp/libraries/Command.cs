// Command helper client: selection, transforms, easing, quantization and generic call.

using Newtonsoft.Json.Linq;

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

using EasingValue = tochiRes.osbTK.Model.Easing;

namespace OsbExamples.Libraries;

public static class Command
{
    public static void Main()
    {
        List<StoryboardCommand> commands = ExampleHelpers.FadeCommands();

        var results = new
        {
            align = tochiRes.osbTK.Client.Core.Command.AlignCommands(
                new CommandAlignCommandsOptions
                {
                    Commands = commands,
                    Beat = 500,
                    Offset = 0,
                    Subdivision = 4,
                    ValueStep = 0,
                }
            ),
            applyBezier = tochiRes.osbTK.Client.Core.Command.ApplyBezier(
                new CommandApplyBezierOptions
                {
                    Commands = commands,
                    Kind = StoryboardCommandKind.Fade,
                    X1 = 0.42,
                    Y1 = 0,
                    X2 = 0.58,
                    Y2 = 1,
                    Samples = 4,
                }
            ),
            applyEasing = tochiRes.osbTK.Client.Core.Command.ApplyEasing(
                new CommandApplyEasingOptions
                {
                    Commands = commands,
                    Kind = StoryboardCommandKind.Fade,
                    Easing = EasingValue.OutQuad,
                    Samples = 4,
                }
            ),
            call = tochiRes.osbTK.Client.Core.Command.Call(
                "command.shiftCommands",
                new JObject
                {
                    ["commands"] = JArray.FromObject(commands),
                    ["delta"] = 50,
                }
            ),
            duplicate = tochiRes.osbTK.Client.Core.Command.DuplicateCommands(
                new CommandDuplicateCommandsOptions
                {
                    Commands = commands,
                    Offset = 1000,
                    Count = 2,
                }
            ),
            filter = tochiRes.osbTK.Client.Core.Command.FilterCommands(
                new CommandFilterCommandsOptions
                {
                    Commands = commands,
                    Kind = StoryboardCommandKind.Fade,
                    Start = 0,
                    End = 150,
                }
            ),
            flatten = tochiRes.osbTK.Client.Core.Command.FlattenCommands(
                new CommandFlattenCommandsOptions { Commands = commands, Mode = FlattenMode.Mean }
            ),
            map = tochiRes.osbTK.Client.Core.Command.MapCommands(
                new CommandMapCommandsOptions
                {
                    Commands = commands,
                    ValueScale = 2,
                    ValueOffset = 0,
                }
            ),
            merge = tochiRes.osbTK.Client.Core.Command.MergeCommands(
                new CommandMergeCommandsOptions { Commands = commands, Tolerance = 0 }
            ),
            quantize = tochiRes.osbTK.Client.Core.Command.QuantizeCommands(
                new CommandQuantizeCommandsOptions
                {
                    Commands = commands,
                    TimeStep = 50,
                    ValueStep = 0.1,
                }
            ),
            randomize = tochiRes.osbTK.Client.Core.Command.RandomizeCommands(
                new CommandRandomizeCommandsOptions
                {
                    Commands = commands,
                    Seed = 1,
                    Min = 0,
                    Max = 1,
                }
            ),
            remove = tochiRes.osbTK.Client.Core.Command.RemoveCommands(
                new CommandRemoveCommandsOptions
                {
                    Commands = commands,
                    Kind = StoryboardCommandKind.Fade,
                    Start = 0,
                    End = 100,
                }
            ),
            reverse = tochiRes.osbTK.Client.Core.Command.ReverseCommands(
                new CommandReverseCommandsOptions
                {
                    Commands = commands,
                    Start = 0,
                    End = 300,
                }
            ),
            scale = tochiRes.osbTK.Client.Core.Command.ScaleCommands(
                new CommandScaleCommandsOptions
                {
                    Commands = commands,
                    Factor = 2,
                    Anchor = 0,
                }
            ),
            select = tochiRes.osbTK.Client.Core.Command.SelectCommands(
                new CommandSelectCommandsOptions { Commands = commands, Start = 150 }
            ),
            setEasing = tochiRes.osbTK.Client.Core.Command.SetEasing(
                new CommandSetEasingOptions
                {
                    Commands = commands,
                    Easing = EasingValue.OutQuad,
                }
            ),
            shift = tochiRes.osbTK.Client.Core.Command.ShiftCommands(
                new CommandShiftCommandsOptions { Commands = commands, Delta = 100 }
            ),
            split = tochiRes.osbTK.Client.Core.Command.SplitCommands(
                new CommandSplitCommandsOptions { Commands = commands, At = 150 }
            ),
        };

        ExampleHelpers.Print(results);
    }
}
