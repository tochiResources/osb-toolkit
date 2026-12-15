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
        CommandHelperOptions Base() => new() { Commands = commands };

        CommandHelperOptions Align()
        {
            CommandHelperOptions options = Base();
            options.Beat = 500;
            options.Offset = 0;
            options.Subdivision = 4;
            options.ValueStep = 0;
            return options;
        }

        CommandHelperOptions Bezier()
        {
            CommandHelperOptions options = Base();
            options.Kind = StoryboardCommandKind.Fade;
            options.X1 = 0.42;
            options.Y1 = 0;
            options.X2 = 0.58;
            options.Y2 = 1;
            options.Samples = 4;
            return options;
        }

        CommandHelperOptions Ease()
        {
            CommandHelperOptions options = Base();
            options.Kind = StoryboardCommandKind.Fade;
            options.Easing = EasingValue.OutQuad;
            options.Samples = 4;
            return options;
        }

        CommandHelperOptions Duplicate()
        {
            CommandHelperOptions options = Base();
            options.Offset = 1000;
            options.Count = 2;
            return options;
        }

        CommandHelperOptions Filter()
        {
            CommandHelperOptions options = Base();
            options.Kind = StoryboardCommandKind.Fade;
            options.Start = 0;
            options.End = 150;
            return options;
        }

        CommandHelperOptions Map()
        {
            CommandHelperOptions options = Base();
            options.Kind = StoryboardCommandKind.Fade;
            options.ValueScale = 2;
            options.ValueOffset = 0;
            return options;
        }

        CommandHelperOptions Quantize()
        {
            CommandHelperOptions options = Base();
            options.TimeStep = 50;
            options.ValueStep = 0.1;
            return options;
        }

        CommandHelperOptions Randomize()
        {
            CommandHelperOptions options = Base();
            options.Seed = 1;
            options.Min = 0;
            options.Max = 1;
            return options;
        }

        CommandHelperOptions Remove()
        {
            CommandHelperOptions options = Base();
            options.Kind = StoryboardCommandKind.Fade;
            options.Start = 0;
            options.End = 100;
            return options;
        }

        CommandHelperOptions Scale()
        {
            CommandHelperOptions options = Base();
            options.Factor = 2;
            options.Anchor = 0;
            return options;
        }

        CommandHelperOptions Select()
        {
            CommandHelperOptions options = Base();
            options.Start = 150;
            return options;
        }

        CommandHelperOptions SetEase()
        {
            CommandHelperOptions options = Base();
            options.Easing = EasingValue.OutQuad;
            return options;
        }

        CommandHelperOptions Shift()
        {
            CommandHelperOptions options = Base();
            options.Delta = 100;
            return options;
        }

        CommandHelperOptions Split()
        {
            CommandHelperOptions options = Base();
            options.At = 150;
            return options;
        }

        var results = new
        {
            align = osb.Command.AlignCommands(Align()),
            applyBezier = osb.Command.ApplyBezier(Bezier()),
            applyEasing = osb.Command.ApplyEasing(Ease()),
            call = osb.Command.Call(
                "command.shiftCommands",
                new JObject
                {
                    ["commands"] = JArray.FromObject(commands),
                    ["delta"] = 50,
                }
            ),
            duplicate = osb.Command.DuplicateCommands(Duplicate()),
            filter = osb.Command.FilterCommands(Filter()),
            flatten = osb.Command.FlattenCommands(
                new CommandHelperOptions { Commands = commands, Mode = "mean" }
            ),
            map = osb.Command.MapCommands(Map()),
            merge = osb.Command.MergeCommands(
                new CommandHelperOptions { Commands = commands, Tolerance = 0 }
            ),
            quantize = osb.Command.QuantizeCommands(Quantize()),
            randomize = osb.Command.RandomizeCommands(Randomize()),
            remove = osb.Command.RemoveCommands(Remove()),
            reverse = osb.Command.ReverseCommands(Base()),
            scale = osb.Command.ScaleCommands(Scale()),
            select = osb.Command.SelectCommands(Select()),
            setEasing = osb.Command.SetEasing(SetEase()),
            shift = osb.Command.ShiftCommands(Shift()),
            split = osb.Command.SplitCommands(Split()),
        };

        ExampleHelpers.Print(results);
    }
}
