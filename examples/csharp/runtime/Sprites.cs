// Sprite commands, loop/trigger groups, state queries and command editing.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using Sprite = tochiRes.osbTK.Client.Runtime.Sprite;

using OsbExamples;

namespace OsbExamples.Runtime;

public static class Sprites
{
    public static void Main()
    {
        Storyboarding.CreateStoryboard(
            new Storyboarding.StoryboardOptions { Width = 640, Height = 480 },
            sb =>
            {
                tochiRes.osbTK.Client.Runtime.Layer foreground = sb.GetLayer("Foreground");

                // Create a sprite on the Foreground layer, centred on the playfield.
                Sprite sprite = foreground.CreateSprite(
                    "sb/dot.png",
                    OsbOrigin.Centre,
                    new Vector2(320, 240)
                );

                // `command` is the generic form: a command kind, easing, start/end times and typed
                // start/end values.
                sprite.Command(new CommandOptions
                {
                    Kind = CommandRequestKind.Move,
                    StartTime = 0,
                    EndTime = 1000,
                    Easing = OsbEasing.OutQuad,
                    Start = new Vector2(0, 0),
                    End = new Vector2(100, 0),
                });

                sprite.Command(
                    new CommandOptions
                    {
                        Kind = CommandRequestKind.Fade,
                        StartTime = 0,
                        EndTime = 1000,
                        Easing = OsbEasing.None,
                        Start = 0.0,
                        End = 1.0,
                        }
                );

                sprite.Move(OsbEasing.OutQuad, 0, 1000, new Vector2(0, 0), new Vector2(200, 0));
                sprite.MoveX(0, 10);
                sprite.MoveY(0, 20);
                sprite.Scale(0, 1.2);
                sprite.ScaleVec(OsbEasing.None, 0, 1000, new Vector2(1, 1), new Vector2(2, 2));
                sprite.Rotate(0, 0.5);
                sprite.Fade(0, 1);
                sprite.Color(0, new Color4(a: 1, b: 1, g: 1, r: 1));
                sprite.ColorHsb(0, new Color4(a: 1, b: 0, g: 0, r: 1));
                sprite.Anchor(0, new Vector2(10, 10));
                sprite.Additive(0, 500);
                sprite.FlipH(0, 500);
                sprite.FlipV(0, 500);
                sprite.Parameter(OsbEasing.None, 0, 500, ParameterType.Additive);

                // Loop and trigger groups: the commands added until `endGroup` belong to the group,
                // timed relative to its start.
                sprite.StartLoopGroup(1000, 2);
                sprite.Fade(0, 1);
                sprite.EndGroup();
                sprite.StartTriggerGroup("Passing", 1000, 2000, 1);
                sprite.Fade(0, 1);
                sprite.EndGroup();

                // Read the sprite back: its state at a time, metadata, commands, command statistics
                // and the time range they cover.
                SpriteState state = sprite.StateAt(500);
                SpriteInfo spriteInfo = sprite.Info();
                SpriteCommandsResult spriteCommands = sprite.Commands();
                SpriteCommandStats spriteStats = sprite.CommandStats();
                TimeRangeResult spriteTimeRange = sprite.TimeRange();
                bool active = sprite.IsActive(500);
                bool inBounds = sprite.InScreenBounds(500, new Vector2(100, 100));

                // Edit the sprite itself: its initial state, name and export flag, then write it as
                // `.osb` text.
                SpriteInfo initialState = sprite.SetInitialState(
                    new SpriteInitialStateOptions
                    {
                        Name = "Dot",
                        Position = new Vector2(320, 240),
                        Exclude = false,
                    }
                );

                sprite.SetName("DotRenamed");
                sprite.SetExclude(false);

                string osbText = sprite.WriteOsb(
                    new SpriteWriteOsbOptions
                    {
                        ExportSettings = new ExportSettings(numberPrecision: 3),
                    }
                );

                // Remove the fade commands inside a time window (cutting the ones that cross it),
                // then every command.
                sprite.ClearCommands(
                    new SpriteClearCommandsOptions
                    {
                        Kind = StoryboardCommandKind.Fade,
                        CleanCut = true,
                        FromTime = 0,
                        ToTime = 500,
                    }
                );

                sprite.ClearAllCommands();

                // Sample single channels at a time: anchor, position, scale, rotation, opacity,
                // colour and the parameter flags.
                Vector2 anchor = sprite.AnchorAt(0);
                sprite.SetAnchor(anchor);
                Vector2 positionAt = sprite.PositionAt(0);
                Vector2 scaleAt = sprite.ScaleAt(0);
                double rotateAt = sprite.RotationAt(0);
                double opacityAt = sprite.OpacityAt(0);
                Color4 colorAt = sprite.ColorAt(0);
                bool additiveAt = sprite.AdditiveAt(0);
                bool flipHAt = sprite.FlipHAt(0);
                bool flipVAt = sprite.FlipVAt(0);

                ExampleHelpers.Print(
                    new
                    {
                        state = state.Position,
                        info = spriteInfo.Name,
                        commands = spriteCommands.Commands.Count,
                        stats = spriteStats.CommandCount,
                        timeRange = spriteTimeRange,
                        active,
                        inBounds,
                        initialState = initialState.Name,
                        writeOsbBytes = osbText.Length,
                        anchor,
                        positionAt,
                        scaleAt,
                        rotateAt,
                        opacityAt,
                        colorAt,
                        additiveAt,
                        flipHAt,
                        flipVAt,
                    }
                );
            }
        );
    }
}
