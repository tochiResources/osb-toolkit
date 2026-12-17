#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using SpriteBase = global::tochiRes.osbTK.Client.Base.Runtime.Sprite;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The abstract OsbClient `Sprite` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
/// </summary>
public abstract class Sprite : SpriteBase, IDisposable
{
    private Sprite(Configuration configuration, SpriteAPI api, ClientLease lease, int layer, int sprite)
        : base(configuration, api, layer, sprite)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static Sprite CreateClient(Configuration configuration, int layer, int sprite) =>
        new SpriteImpl(ClientSessions.Runtime(configuration), layer, sprite);

    /// <summary>
    /// Returns whether `value` is a `Sprite` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is SpriteBase;



    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Sprite MoveX(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.MoveX, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Sprite MoveX(double[] easing, double startTime, double endTime, double start, double end) =>
        MoveX(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Sprite MoveX(double startTime, double endTime, double start, double end) =>
        MoveX(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Sprite MoveX(double time, double value) =>
        MoveX(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Sprite MoveY(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.MoveY, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Sprite MoveY(double[] easing, double startTime, double endTime, double start, double end) =>
        MoveY(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Sprite MoveY(double startTime, double endTime, double start, double end) =>
        MoveY(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Sprite MoveY(double time, double value) =>
        MoveY(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite Scale(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Scale, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite Scale(double[] easing, double startTime, double endTime, double start, double end) =>
        Scale(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite Scale(double startTime, double endTime, double start, double end) =>
        Scale(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite Scale(double time, double value) =>
        Scale(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite ScaleX(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Scale, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite ScaleX(double[] easing, double startTime, double endTime, double start, double end) =>
        ScaleX(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite ScaleX(double startTime, double endTime, double start, double end) =>
        ScaleX(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite ScaleX(double time, double value) =>
        ScaleX(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite ScaleY(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Scale, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite ScaleY(double[] easing, double startTime, double endTime, double start, double end) =>
        ScaleY(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite ScaleY(double startTime, double endTime, double start, double end) =>
        ScaleY(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite ScaleY(double time, double value) =>
        ScaleY(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite Rotate(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Rotate, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite Rotate(double[] easing, double startTime, double endTime, double start, double end) =>
        Rotate(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite Rotate(double startTime, double endTime, double start, double end) =>
        Rotate(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite Rotate(double time, double value) =>
        Rotate(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite RotateX(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Rotate, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite RotateX(double[] easing, double startTime, double endTime, double start, double end) =>
        RotateX(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite RotateX(double startTime, double endTime, double start, double end) =>
        RotateX(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite RotateX(double time, double value) =>
        RotateX(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite RotateY(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Rotate, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite RotateY(double[] easing, double startTime, double endTime, double start, double end) =>
        RotateY(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite RotateY(double startTime, double endTime, double start, double end) =>
        RotateY(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite RotateY(double time, double value) =>
        RotateY(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Sprite Fade(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Fade, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Sprite Fade(double[] easing, double startTime, double endTime, double start, double end) =>
        Fade(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Sprite Fade(double startTime, double endTime, double start, double end) =>
        Fade(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Sprite Fade(double time, double value) =>
        Fade(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Sprite Move(Model.EasingValue easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Move, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end) });
        return this;
    }

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Sprite Move(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Move(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Sprite Move(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Move(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Sprite Move(double time, Vector2 value) =>
        Move(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Sprite ScaleVec(Model.EasingValue easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.ScaleVec, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end) });
        return this;
    }

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Sprite ScaleVec(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        ScaleVec(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Sprite ScaleVec(double startTime, double endTime, Vector2 start, Vector2 end) =>
        ScaleVec(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Sprite ScaleVec(double time, Vector2 value) =>
        ScaleVec(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `anchor` command on the X axis.
    /// </summary>
    public Sprite AnchorX(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Anchor, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(new Vector2(start, 0)), End = Model.CommandValue.FromVector2(new Vector2(end, 0)) });
        return this;
    }

    /// <summary>
    /// Adds a `anchor` command on the X axis.
    /// </summary>
    public Sprite AnchorX(double startTime, double endTime, double start, double end) =>
        AnchorX(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `anchor` command on the X axis.
    /// </summary>
    public Sprite AnchorX(double time, double value) =>
        AnchorX(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `anchor` command on the Y axis.
    /// </summary>
    public Sprite AnchorY(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Anchor, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(new Vector2(0, start)), End = Model.CommandValue.FromVector2(new Vector2(0, end)) });
        return this;
    }

    /// <summary>
    /// Adds a `anchor` command on the Y axis.
    /// </summary>
    public Sprite AnchorY(double startTime, double endTime, double start, double end) =>
        AnchorY(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `anchor` command on the Y axis.
    /// </summary>
    public Sprite AnchorY(double time, double value) =>
        AnchorY(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Sprite Anchor(Model.EasingValue easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Anchor, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end) });
        return this;
    }

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Sprite Anchor(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Anchor(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Sprite Anchor(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Anchor(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Sprite Anchor(double time, Vector2 value) =>
        Anchor(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Sprite Color(Model.EasingValue easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Color, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromColor(start), End = Model.CommandValue.FromColor(end) });
        return this;
    }

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Sprite Color(double[] easing, double startTime, double endTime, Color4 start, Color4 end) =>
        Color(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Sprite Color(double startTime, double endTime, Color4 start, Color4 end) =>
        Color(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Sprite Color(double time, Color4 value) =>
        Color(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Sprite ColorHsb(Model.EasingValue easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.ColorHsb, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromColor(start), End = Model.CommandValue.FromColor(end) });
        return this;
    }

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Sprite ColorHsb(double[] easing, double startTime, double endTime, Color4 start, Color4 end) =>
        ColorHsb(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Sprite ColorHsb(double startTime, double endTime, Color4 start, Color4 end) =>
        ColorHsb(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Sprite ColorHsb(double time, Color4 value) =>
        ColorHsb(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `Additive` parameter command.
    /// </summary>
    public Sprite Additive(double startTime, double endTime)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Parameter, Easing = Model.OsbEasing.None, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = ParameterType.Additive });
        return this;
    }

    /// <summary>
    /// Adds a `Additive` parameter command.
    /// </summary>
    public Sprite Additive(double time) =>
        Additive(time, time);

    /// <summary>
    /// Adds a `FlipHorizontal` parameter command.
    /// </summary>
    public Sprite FlipH(double startTime, double endTime)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Parameter, Easing = Model.OsbEasing.None, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = ParameterType.FlipHorizontal });
        return this;
    }

    /// <summary>
    /// Adds a `FlipHorizontal` parameter command.
    /// </summary>
    public Sprite FlipH(double time) =>
        FlipH(time, time);

    /// <summary>
    /// Adds a `FlipVertical` parameter command.
    /// </summary>
    public Sprite FlipV(double startTime, double endTime)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Parameter, Easing = Model.OsbEasing.None, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = ParameterType.FlipVertical });
        return this;
    }

    /// <summary>
    /// Adds a `FlipVertical` parameter command.
    /// </summary>
    public Sprite FlipV(double time) =>
        FlipV(time, time);

    /// <summary>
    /// Adds a parameter command with an explicit parameter kind.
    /// </summary>
    public Sprite Parameter(Model.EasingValue easing, double startTime, double endTime, ParameterType parameter)
    {
        Command(new CommandOptions { Kind = Model.CommandRequestKind.Parameter, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = parameter });
        return this;
    }

    /// <summary>
    /// Creates a cubic-bezier easing from [x1, y1, x2, y2].
    /// </summary>
    private static Model.CubicBezierEasing CubicBezierEasingFromPoints(double[] points)
    {
        if (points.Length != 4) throw new ArgumentException("Cubic-bezier easing needs four control points", nameof(points));
        return new Model.CubicBezierEasing(points[0], points[1], points[2], points[3]);
    }

    /// <summary>
    /// The sprite position at `time`.
    /// </summary>
    public Model.Vector2 PositionAt(double time) => StateAt(time).Position;

    /// <summary>
    /// The sprite X position at `time`.
    /// </summary>
    public double PositionXAt(double time) => StateAt(time).Position.X;

    /// <summary>
    /// The sprite Y position at `time`.
    /// </summary>
    public double PositionYAt(double time) => StateAt(time).Position.Y;

    /// <summary>
    /// The sprite scale at `time`.
    /// </summary>
    public Model.Vector2 ScaleAt(double time) => StateAt(time).Scale;

    /// <summary>
    /// The sprite X scale at `time`.
    /// </summary>
    public double ScaleXAt(double time) => StateAt(time).Scale.X;

    /// <summary>
    /// The sprite Y scale at `time`.
    /// </summary>
    public double ScaleYAt(double time) => StateAt(time).Scale.Y;

    /// <summary>
    /// The sprite rotation at `time` in radians.
    /// </summary>
    public double RotationAt(double time) => StateAt(time).Rotation;

    /// <summary>
    /// The sprite rotation at `time` in radians.
    /// </summary>
    public double RotationXAt(double time) => StateAt(time).Rotation;

    /// <summary>
    /// The sprite rotation at `time` in radians.
    /// </summary>
    public double RotationYAt(double time) => StateAt(time).Rotation;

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
    /// The sprite X anchor offset at `time`.
    /// </summary>
    public double AnchorXAt(double time) => StateAt(time).Anchor.X;

    /// <summary>
    /// The sprite Y anchor offset at `time`.
    /// </summary>
    public double AnchorYAt(double time) => StateAt(time).Anchor.Y;

    /// <summary>
    /// Sets the sprite origin anchor offset from time zero.
    /// </summary>
    public Sprite SetAnchor(Model.Vector2 anchor) => Anchor(0, anchor);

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

    private sealed class SpriteImpl : Sprite
    {
        internal SpriteImpl(ClientLease lease, int layer, int sprite)
            : base(lease.Configuration, new SpriteAPI(lease.Transport, lease.Transport, lease.Configuration), lease, layer, sprite)
        {
        }
    }
}
