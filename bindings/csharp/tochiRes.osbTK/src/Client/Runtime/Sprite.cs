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
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing) =>
        Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing });

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start) =>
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
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End) =>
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
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter) =>
        Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End, Parameter = Parameter });

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="options">A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.</param>
    public Sprite Command(CommandOptions options)
    {
        api.Command(new Model.CommandRequest(options.Easing, options.End, options.EndTime, options.Kind, this.layer, options.Parameter, this.sprite, options.Start, options.StartTime));
        return this;
    }

    /// <summary>
    /// A sprite handle pair.
    /// </summary>
    public Sprite EndGroup()
    {
        api.EndGroup(new Model.HandleRequest(this.layer, this.sprite));
        return this;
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
    public Sprite StartLoopGroup(double StartTime, double Count) =>
        StartLoopGroup(new StartLoopGroupOptions { StartTime = StartTime, Count = Count });

    /// <summary>
    /// Start a loop group.
    /// </summary>
    /// <param name="options">Start a loop group.</param>
    public Sprite StartLoopGroup(StartLoopGroupOptions options)
    {
        api.StartLoopGroup(new Model.StartLoopGroupRequest(options.Count, this.layer, this.sprite, options.StartTime));
        return this;
    }

    /// <summary>
    /// Start a trigger group.
    /// </summary>
    /// <param name="Name">The trigger name (matches a hit object).</param>
    /// <param name="StartTime">The trigger start time in milliseconds.</param>
    /// <param name="EndTime">The trigger end time in milliseconds.</param>
    /// <param name="Group">The trigger group index.</param>
    public Sprite StartTriggerGroup(string Name, double StartTime, double EndTime, int Group) =>
        StartTriggerGroup(new StartTriggerGroupOptions { Name = Name, StartTime = StartTime, EndTime = EndTime, Group = Group });

    /// <summary>
    /// Start a trigger group.
    /// </summary>
    /// <param name="options">Start a trigger group.</param>
    public Sprite StartTriggerGroup(StartTriggerGroupOptions options)
    {
        api.StartTriggerGroup(new Model.StartTriggerGroupRequest(options.EndTime, options.Group, this.layer, options.Name, this.sprite, options.StartTime));
        return this;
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

    public Sprite MoveX(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("moveX", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite MoveX(double startTime, double endTime, double start, double end) =>
        MoveX(Easing.None, startTime, endTime, start, end);

    public Sprite MoveX(double time, double value) =>
        MoveX(Easing.None, time, time, value, value);

    public Sprite MoveY(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("moveY", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite MoveY(double startTime, double endTime, double start, double end) =>
        MoveY(Easing.None, startTime, endTime, start, end);

    public Sprite MoveY(double time, double value) =>
        MoveY(Easing.None, time, time, value, value);

    public Sprite Scale(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("scale", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite Scale(double startTime, double endTime, double start, double end) =>
        Scale(Easing.None, startTime, endTime, start, end);

    public Sprite Scale(double time, double value) =>
        Scale(Easing.None, time, time, value, value);

    public Sprite Rotate(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("rotate", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite Rotate(double startTime, double endTime, double start, double end) =>
        Rotate(Easing.None, startTime, endTime, start, end);

    public Sprite Rotate(double time, double value) =>
        Rotate(Easing.None, time, time, value, value);

    public Sprite Fade(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("fade", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite Fade(double startTime, double endTime, double start, double end) =>
        Fade(Easing.None, startTime, endTime, start, end);

    public Sprite Fade(double time, double value) =>
        Fade(Easing.None, time, time, value, value);

    public Sprite Move(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command("move", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite Move(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Move(Easing.None, startTime, endTime, start, end);

    public Sprite Move(double time, Vector2 value) =>
        Move(Easing.None, time, time, value, value);

    public Sprite ScaleVec(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command("scaleVec", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite ScaleVec(double startTime, double endTime, Vector2 start, Vector2 end) =>
        ScaleVec(Easing.None, startTime, endTime, start, end);

    public Sprite ScaleVec(double time, Vector2 value) =>
        ScaleVec(Easing.None, time, time, value, value);

    public Sprite Anchor(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command("anchor", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite Anchor(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Anchor(Easing.None, startTime, endTime, start, end);

    public Sprite Anchor(double time, Vector2 value) =>
        Anchor(Easing.None, time, time, value, value);

    public Sprite Color(Easing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command("color", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite Color(double startTime, double endTime, Color4 start, Color4 end) =>
        Color(Easing.None, startTime, endTime, start, end);

    public Sprite Color(double time, Color4 value) =>
        Color(Easing.None, time, time, value, value);

    public Sprite ColorHsb(Easing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command("colorHsb", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite ColorHsb(double startTime, double endTime, Color4 start, Color4 end) =>
        ColorHsb(Easing.None, startTime, endTime, start, end);

    public Sprite ColorHsb(double time, Color4 value) =>
        ColorHsb(Easing.None, time, time, value, value);

    public Sprite Additive(double startTime, double endTime)
    {
        Command("parameter", startTime, endTime, Easing.None, 1, 1, ParameterType.Additive);
        return this;
    }

    public Sprite Additive(double time) =>
        Additive(time, time);

    public Sprite FlipH(double startTime, double endTime)
    {
        Command("parameter", startTime, endTime, Easing.None, 1, 1, ParameterType.FlipHorizontal);
        return this;
    }

    public Sprite FlipH(double time) =>
        FlipH(time, time);

    public Sprite FlipV(double startTime, double endTime)
    {
        Command("parameter", startTime, endTime, Easing.None, 1, 1, ParameterType.FlipVertical);
        return this;
    }

    public Sprite FlipV(double time) =>
        FlipV(time, time);

    public Sprite Parameter(Easing easing, double startTime, double endTime, ParameterType parameter)
    {
        Command("parameter", startTime, endTime, easing, 1, 1, parameter);
        return this;
    }

    public Model.Vector2 PositionAt(double time) => StateAt(time).Position;

    public Model.Vector2 ScaleAt(double time) => StateAt(time).Scale;

    public double RotationAt(double time) => StateAt(time).Rotation;

    public double OpacityAt(double time) => StateAt(time).Opacity;

    public Model.Color4 ColorAt(double time) => StateAt(time).Color;

    public Model.Vector2 AnchorAt(double time) => StateAt(time).Anchor;

    public Sprite SetAnchor(Model.Vector2 anchor) => Anchor(0, anchor);

    public bool AdditiveAt(double time) => StateAt(time).Additive;

    public bool FlipHAt(double time) => StateAt(time).FlipH;

    public bool FlipVAt(double time) => StateAt(time).FlipV;
}
