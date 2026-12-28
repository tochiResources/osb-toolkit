// Typed motion-graphics helper namespaces and the generated Helpers client.

using Newtonsoft.Json.Linq;

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

namespace OsbExamples.Libraries;

public static class Helpers
{
    public static void Main()
    {
        Channel2d channel = new(
            [
                new ChannelKeyframe(time: 0, value: [0, 0]),
                new ChannelKeyframe(time: 1000, value: [100, 50]),
            ]
        );

        List<StoryboardCommand> commands =
        [
            new StoryboardCommand(
                easing: OsbEasing.None,
                start: 0,
                end: 1,
                startTime: 0,
                endTime: 100,
                kind: StoryboardCommandKind.Fade
            ),

            new StoryboardCommand(
                easing: OsbEasing.None,
                start: 1,
                end: 0,
                startTime: 200,
                endTime: 300,
                kind: StoryboardCommandKind.Fade
            ),
        ];

        TimelineTree timeline = new();

        var helperResults = new
        {
            // `call` runs any helper by its operation name; the typed helpers below call one
            // directly.
            call = osb.Helpers.Call(
                "easing.stretchEasing",
                new JObject
                {
                    ["easing"] = JToken.FromObject(OsbEasing.InQuad),
                    ["t"] = 50,
                    ["from"] = 0,
                    ["to"] = 100,
                }
            ),

            keyframeCall = tochiRes.osbTK.Client.Core.Keyframe.ScaleKeyframes(
                new KeyframeScaleKeyframesOptions { Channel = channel, Factor = 2 }
            ),

            commandCall = tochiRes.osbTK.Client.Core.Command.ShiftCommands(
                new CommandShiftCommandsOptions { Commands = commands, Delta = 50 }
            ),

            colorCall = tochiRes.osbTK.Client.Core.Color.Lighten(
                new ColorLightenOptions { Color = ExampleHelpers.Rgb, Amount = 0.2 }
            ),

            originCall = osb.Helpers.ResolveAnchor(
                OsbOrigin.Centre,
                new Vector2(10, -5),
                100,
                100
            ),

            easingCall = tochiRes.osbTK.Client.Core.Easing.StretchEasing(
                new EasingStretchEasingOptions
                {
                    Easing = OsbEasing.InQuad,
                    T = 50,
                    From = 0,
                    To = 100,
                }
            ),

            timelineCall = osb.Helpers.TimelineDuration(JToken.FromObject(timeline)),
            scene2dCall = osb.Helpers.ResolveScene2d(
                new JObject
                {
                    ["root"] = new JObject
                    {
                        ["name"] = "root",
                        ["children"] = new JArray(),
                    },
                }
            ),

            scene3dCall = osb.Storyboarding3d.Helpers.Orbit(
                radiusX: 10,
                radiusY: 10,
                count: 5
            ),
        };

        var helperService = new
        {
            call = tochiRes.osbTK.Client.Libraries.Helpers.Call(
                new HelperOptions
                {
                    Name = "easing.stretchEasing",
                    Input = new JObject
                    {
                        ["easing"] = JToken.FromObject(OsbEasing.InQuad),
                        ["t"] = 50,
                        ["from"] = 0,
                        ["to"] = 100,
                    },
                }
            ),

            commands = tochiRes.osbTK.Client.Libraries.Helpers.Commands(
                new HelperOptions
                {
                    Name = "command.shiftCommands",
                    Input = new JObject
                    {
                        ["commands"] = JArray.FromObject(commands),
                        ["delta"] = 50,
                    },
                }
            ),

            keyframes = tochiRes.osbTK.Client.Libraries.Helpers.Keyframes(
                new HelperOptions
                {
                    Name = "keyframe.scaleKeyframes",
                    Input = new JObject
                    {
                        ["channel"] = JToken.FromObject(channel),
                        ["factor"] = 2,
                    },
                }
            ),
        };

        ExampleHelpers.Print(new { helperResults, helperService });
    }
}
