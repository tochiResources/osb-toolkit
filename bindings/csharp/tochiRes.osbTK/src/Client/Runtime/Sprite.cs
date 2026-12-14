#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Sprite` client.
/// </summary>
public sealed class Sprite
{
    private readonly SpriteAPI api;
    private readonly int layer;
    private readonly int sprite;

    public Sprite(SpriteAPI api, int layer, int sprite)
    {
        this.api = api;
        this.layer = layer;
        this.sprite = sprite;
    }

    public static bool InstanceOf(object value) => value is Sprite;

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    public void Command(string Kind, double StartTime, double EndTime, Model.Easing Easing) =>
        Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing });

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    public void Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start) =>
        Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start });

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    /// <param name="End">The end value (scalar, point or color).</param>
    public void Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End) =>
        Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End });

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    /// <param name="End">The end value (scalar, point or color).</param>
    /// <param name="Parameter">The parameter kind for a `parameter` command.</param>
    public void Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter) =>
        Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End, Parameter = Parameter });

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="options">A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.</param>
    public void Command(CommandOptions options)
    {
        api.Command(new Model.CommandRequest(options.Easing, options.End, options.EndTime, options.Kind, this.layer, options.Parameter, this.sprite, options.Start, options.StartTime));
    }

    /// <summary>
    /// A sprite handle pair.
    /// </summary>
    public void EndGroup()
    {
        api.EndGroup(new Model.HandleRequest(this.layer, this.sprite));
    }

    /// <summary>
    /// A sprite handle pair.
    /// </summary>
    /// <returns>The sprite's initial state</returns>
    public Model.SpriteInfo Info() => api.Info(new Model.HandleRequest(this.layer, this.sprite));

    /// <summary>
    /// Start a loop group.
    /// </summary>
    /// <param name="StartTime">The loop start time in milliseconds.</param>
    /// <param name="Count">The number of iterations.</param>
    public void StartLoopGroup(double StartTime, double Count) =>
        StartLoopGroup(new StartLoopGroupOptions { StartTime = StartTime, Count = Count });

    /// <summary>
    /// Start a loop group.
    /// </summary>
    /// <param name="options">Start a loop group.</param>
    public void StartLoopGroup(StartLoopGroupOptions options)
    {
        api.StartLoopGroup(new Model.StartLoopGroupRequest(options.Count, this.layer, this.sprite, options.StartTime));
    }

    /// <summary>
    /// Start a trigger group.
    /// </summary>
    /// <param name="Name">The trigger name (matches a hit object).</param>
    /// <param name="StartTime">The trigger start time in milliseconds.</param>
    /// <param name="EndTime">The trigger end time in milliseconds.</param>
    /// <param name="Group">The trigger group index.</param>
    public void StartTriggerGroup(string Name, double StartTime, double EndTime, int Group) =>
        StartTriggerGroup(new StartTriggerGroupOptions { Name = Name, StartTime = StartTime, EndTime = EndTime, Group = Group });

    /// <summary>
    /// Start a trigger group.
    /// </summary>
    /// <param name="options">Start a trigger group.</param>
    public void StartTriggerGroup(StartTriggerGroupOptions options)
    {
        api.StartTriggerGroup(new Model.StartTriggerGroupRequest(options.EndTime, options.Group, this.layer, options.Name, this.sprite, options.StartTime));
    }

    /// <summary>
    /// A sprite handle pair plus a sample time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled sprite state</returns>
    public Model.SpriteState StateAt(double Time) =>
        StateAt(new SpriteTimeOptions { Time = Time });

    /// <summary>
    /// A sprite handle pair plus a sample time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The sampled sprite state</returns>
    public Model.SpriteState StateAt(SpriteTimeOptions options) => api.StateAt(new Model.SpriteTimeRequest(this.layer, this.sprite, options.Time));

    public void MoveX(Easing easing, double startTime, double endTime, double start, double end) =>
        Command("moveX", startTime, endTime, easing, start, end);

    public void MoveX(double startTime, double endTime, double start, double end) =>
        MoveX(Easing.None, startTime, endTime, start, end);

    public void MoveX(double time, double value) =>
        MoveX(Easing.None, time, time, value, value);

    public void MoveY(Easing easing, double startTime, double endTime, double start, double end) =>
        Command("moveY", startTime, endTime, easing, start, end);

    public void MoveY(double startTime, double endTime, double start, double end) =>
        MoveY(Easing.None, startTime, endTime, start, end);

    public void MoveY(double time, double value) =>
        MoveY(Easing.None, time, time, value, value);

    public void Scale(Easing easing, double startTime, double endTime, double start, double end) =>
        Command("scale", startTime, endTime, easing, start, end);

    public void Scale(double startTime, double endTime, double start, double end) =>
        Scale(Easing.None, startTime, endTime, start, end);

    public void Scale(double time, double value) =>
        Scale(Easing.None, time, time, value, value);

    public void Rotate(Easing easing, double startTime, double endTime, double start, double end) =>
        Command("rotate", startTime, endTime, easing, start, end);

    public void Rotate(double startTime, double endTime, double start, double end) =>
        Rotate(Easing.None, startTime, endTime, start, end);

    public void Rotate(double time, double value) =>
        Rotate(Easing.None, time, time, value, value);

    public void Fade(Easing easing, double startTime, double endTime, double start, double end) =>
        Command("fade", startTime, endTime, easing, start, end);

    public void Fade(double startTime, double endTime, double start, double end) =>
        Fade(Easing.None, startTime, endTime, start, end);

    public void Fade(double time, double value) =>
        Fade(Easing.None, time, time, value, value);

    public void Move(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Command("move", startTime, endTime, easing, start, end);

    public void Move(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Move(Easing.None, startTime, endTime, start, end);

    public void Move(double time, Vector2 value) =>
        Move(Easing.None, time, time, value, value);

    public void ScaleVec(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Command("scaleVec", startTime, endTime, easing, start, end);

    public void ScaleVec(double startTime, double endTime, Vector2 start, Vector2 end) =>
        ScaleVec(Easing.None, startTime, endTime, start, end);

    public void ScaleVec(double time, Vector2 value) =>
        ScaleVec(Easing.None, time, time, value, value);

    public void Anchor(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Command("anchor", startTime, endTime, easing, start, end);

    public void Anchor(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Anchor(Easing.None, startTime, endTime, start, end);

    public void Anchor(double time, Vector2 value) =>
        Anchor(Easing.None, time, time, value, value);

    public void Color(Easing easing, double startTime, double endTime, Color4 start, Color4 end) =>
        Command("color", startTime, endTime, easing, start, end);

    public void Color(double startTime, double endTime, Color4 start, Color4 end) =>
        Color(Easing.None, startTime, endTime, start, end);

    public void Color(double time, Color4 value) =>
        Color(Easing.None, time, time, value, value);

    public void ColorHsb(Easing easing, double startTime, double endTime, Color4 start, Color4 end) =>
        Command("colorHsb", startTime, endTime, easing, start, end);

    public void ColorHsb(double startTime, double endTime, Color4 start, Color4 end) =>
        ColorHsb(Easing.None, startTime, endTime, start, end);

    public void ColorHsb(double time, Color4 value) =>
        ColorHsb(Easing.None, time, time, value, value);

    public void Additive(double startTime, double endTime) =>
        Command("parameter", startTime, endTime, Easing.None, 1, 1, ParameterType.Additive);

    public void Additive(double time) =>
        Additive(time, time);

    public void FlipH(double startTime, double endTime) =>
        Command("parameter", startTime, endTime, Easing.None, 1, 1, ParameterType.FlipHorizontal);

    public void FlipH(double time) =>
        FlipH(time, time);

    public void FlipV(double startTime, double endTime) =>
        Command("parameter", startTime, endTime, Easing.None, 1, 1, ParameterType.FlipVertical);

    public void FlipV(double time) =>
        FlipV(time, time);

    public void Parameter(Easing easing, double startTime, double endTime, ParameterType parameter) =>
        Command("parameter", startTime, endTime, easing, 1, 1, parameter);

    public Model.Vector2 PositionAt(double time) => StateAt(time).Position;

    public Model.Vector2 ScaleAt(double time) => StateAt(time).Scale;

    public double RotationAt(double time) => StateAt(time).Rotation;

    public double OpacityAt(double time) => StateAt(time).Opacity;

    public Model.Color4 ColorAt(double time) => StateAt(time).Color;

    public Model.Vector2 AnchorAt(double time) => StateAt(time).Anchor;

    public bool AdditiveAt(double time) => StateAt(time).Additive;

    public bool FlipHAt(double time) => StateAt(time).FlipH;

    public bool FlipVAt(double time) => StateAt(time).FlipV;
}
