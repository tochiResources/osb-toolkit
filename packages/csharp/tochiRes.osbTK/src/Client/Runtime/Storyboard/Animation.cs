#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using AnimationBase = global::tochiRes.osbTK.Client.Base.Runtime.Animation;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The abstract OsbClient `Animation` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
/// </summary>
public abstract class Animation : AnimationBase, IDisposable
{
    private Animation(Configuration configuration, AnimationAPI api, SpriteAPI sprites, ClientLease lease, int layer, int sprite)
        : base(configuration, api, sprites, layer, sprite)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static Animation CreateClient(Configuration configuration, int layer, int sprite) =>
        new AnimationImpl(ClientSessions.Runtime(configuration), layer, sprite);

    /// <summary>
    /// Returns whether `value` is a `Animation` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is AnimationBase;



    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Animation MoveX(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.MoveX, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Animation MoveX(double startTime, double endTime, double start, double end) =>
        MoveX(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Animation MoveX(double time, double value) =>
        MoveX(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Animation MoveX(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.MoveX, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Animation MoveX(double[] easing, double startTime, double endTime, double start, double end) =>
        MoveX(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Animation MoveY(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.MoveY, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Animation MoveY(double startTime, double endTime, double start, double end) =>
        MoveY(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Animation MoveY(double time, double value) =>
        MoveY(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Animation MoveY(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.MoveY, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Animation MoveY(double[] easing, double startTime, double endTime, double start, double end) =>
        MoveY(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Animation Scale(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Scale, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Animation Scale(double startTime, double endTime, double start, double end) =>
        Scale(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Animation Scale(double time, double value) =>
        Scale(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Animation Scale(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Scale, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Animation Scale(double[] easing, double startTime, double endTime, double start, double end) =>
        Scale(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Animation Rotate(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Rotate, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Animation Rotate(double startTime, double endTime, double start, double end) =>
        Rotate(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Animation Rotate(double time, double value) =>
        Rotate(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Animation Rotate(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Rotate, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Animation Rotate(double[] easing, double startTime, double endTime, double start, double end) =>
        Rotate(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Animation Fade(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Fade, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Animation Fade(double startTime, double endTime, double start, double end) =>
        Fade(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Animation Fade(double time, double value) =>
        Fade(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Animation Fade(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Fade, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Animation Fade(double[] easing, double startTime, double endTime, double start, double end) =>
        Fade(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Animation Move(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Move, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end) });
        return this;
    }

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Animation Move(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Move(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Animation Move(double time, Vector2 value) =>
        Move(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Animation Move(Model.CubicBezierEasing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Move, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Animation Move(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Move(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Animation ScaleVec(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.ScaleVec, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end) });
        return this;
    }

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Animation ScaleVec(double startTime, double endTime, Vector2 start, Vector2 end) =>
        ScaleVec(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Animation ScaleVec(double time, Vector2 value) =>
        ScaleVec(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Animation ScaleVec(Model.CubicBezierEasing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.ScaleVec, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Animation ScaleVec(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        ScaleVec(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Animation Anchor(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Anchor, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end) });
        return this;
    }

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Animation Anchor(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Anchor(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Animation Anchor(double time, Vector2 value) =>
        Anchor(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Animation Anchor(Model.CubicBezierEasing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Anchor, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Animation Anchor(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Anchor(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Animation Color(Easing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Color, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromColor(start), End = Model.CommandValue.FromColor(end) });
        return this;
    }

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Animation Color(double startTime, double endTime, Color4 start, Color4 end) =>
        Color(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Animation Color(double time, Color4 value) =>
        Color(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Animation Color(Model.CubicBezierEasing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Color, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromColor(start), End = Model.CommandValue.FromColor(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Animation Color(double[] easing, double startTime, double endTime, Color4 start, Color4 end) =>
        Color(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Animation ColorHsb(Easing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.ColorHsb, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromColor(start), End = Model.CommandValue.FromColor(end) });
        return this;
    }

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Animation ColorHsb(double startTime, double endTime, Color4 start, Color4 end) =>
        ColorHsb(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Animation ColorHsb(double time, Color4 value) =>
        ColorHsb(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Animation ColorHsb(Model.CubicBezierEasing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.ColorHsb, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromColor(start), End = Model.CommandValue.FromColor(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Animation ColorHsb(double[] easing, double startTime, double endTime, Color4 start, Color4 end) =>
        ColorHsb(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `Additive` parameter command.
    /// </summary>
    public Animation Additive(double startTime, double endTime)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Parameter, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = ParameterType.Additive });
        return this;
    }

    /// <summary>
    /// Adds a `Additive` parameter command.
    /// </summary>
    public Animation Additive(double time) =>
        Additive(time, time);

    /// <summary>
    /// Adds a `FlipHorizontal` parameter command.
    /// </summary>
    public Animation FlipH(double startTime, double endTime)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Parameter, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = ParameterType.FlipHorizontal });
        return this;
    }

    /// <summary>
    /// Adds a `FlipHorizontal` parameter command.
    /// </summary>
    public Animation FlipH(double time) =>
        FlipH(time, time);

    /// <summary>
    /// Adds a `FlipVertical` parameter command.
    /// </summary>
    public Animation FlipV(double startTime, double endTime)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Parameter, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = ParameterType.FlipVertical });
        return this;
    }

    /// <summary>
    /// Adds a `FlipVertical` parameter command.
    /// </summary>
    public Animation FlipV(double time) =>
        FlipV(time, time);

    /// <summary>
    /// Adds a parameter command with an explicit parameter kind.
    /// </summary>
    public Animation Parameter(Easing easing, double startTime, double endTime, ParameterType parameter)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Parameter, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = parameter });
        return this;
    }

    /// <summary>
    /// Adds a parameter command with a cubic-bezier easing.
    /// </summary>
    public Animation Parameter(Model.CubicBezierEasing easing, double startTime, double endTime, ParameterType parameter)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Parameter, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = parameter, CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Creates a cubic-bezier easing from [x1, y1, x2, y2].
    /// </summary>
    private static Model.CubicBezierEasing CubicBezierEasingFromPoints(double[] points)
    {
        if (points.Length != 4) throw new ArgumentException("Cubic-bezier easing needs four control points", nameof(points));
        return new Model.CubicBezierEasing { X1 = points[0], Y1 = points[1], X2 = points[2], Y2 = points[3] };
    }

    /// <summary>
    /// The sprite position at `time`.
    /// </summary>
    public Model.Vector2 PositionAt(double time) => StateAt(time).Position;

    /// <summary>
    /// The sprite scale at `time`.
    /// </summary>
    public Model.Vector2 ScaleAt(double time) => StateAt(time).Scale;

    /// <summary>
    /// The sprite rotation at `time` in radians.
    /// </summary>
    public double RotationAt(double time) => StateAt(time).Rotation;

    /// <summary>
    /// The sprite opacity at `time`.
    /// </summary>
    public double OpacityAt(double time) => StateAt(time).Opacity;

    /// <summary>
    /// The sprite color at `time`.
    /// </summary>
    public Model.Color4 ColorAt(double time) => StateAt(time).Color;

    /// <summary>
    /// The sprite origin anchor offset at `time`.
    /// </summary>
    public Model.Vector2 AnchorAt(double time) => StateAt(time).Anchor;

    /// <summary>
    /// Sets the sprite origin anchor offset from time zero.
    /// </summary>
    public Animation SetAnchor(Model.Vector2 anchor) => Anchor(0, anchor);

    /// <summary>
    /// Whether the sprite is additive at `time`.
    /// </summary>
    public bool AdditiveAt(double time) => StateAt(time).Additive;

    /// <summary>
    /// Whether the sprite is horizontally flipped at `time`.
    /// </summary>
    public bool FlipHAt(double time) => StateAt(time).FlipH;

    /// <summary>
    /// Whether the sprite is vertically flipped at `time`.
    /// </summary>
    public bool FlipVAt(double time) => StateAt(time).FlipV;

    private sealed class AnimationImpl : Animation
    {
        internal AnimationImpl(ClientLease lease, int layer, int sprite)
            : base(lease.Configuration, new AnimationAPI(lease.Transport, lease.Transport, lease.Configuration), new SpriteAPI(lease.Transport, lease.Transport, lease.Configuration), lease, layer, sprite)
        {
        }
    }
}
