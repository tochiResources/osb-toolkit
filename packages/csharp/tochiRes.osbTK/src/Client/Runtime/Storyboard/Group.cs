#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using GroupBase = global::tochiRes.osbTK.Client.Base.Runtime.Group;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The abstract OsbClient `Group` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
/// </summary>
public abstract class Group : GroupBase, IDisposable
{
    private Group(Configuration configuration, GroupAPI api, ClientLease lease, int handle)
        : base(configuration, api, handle)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static Group CreateClient(Configuration configuration, int handle) =>
        new GroupImpl(ClientSessions.Runtime(configuration), handle);

    /// <summary>
    /// Returns whether `value` is a `Group` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is GroupBase;

    /// <summary>Creates the public sprite client for a layer/sprite handle pair.</summary>
    protected override Sprite CreateSpriteClient(int layer, int sprite) => Sprite.CreateClient(ClientConfiguration, layer, sprite);

    /// <summary>Creates the public animation client for a layer/sprite handle pair.</summary>
    protected override Animation CreateAnimationClient(int layer, int sprite) => Animation.CreateClient(ClientConfiguration, layer, sprite);

    /// <summary>Creates the public sample client for a layer/sample handle pair.</summary>
    protected override Sample CreateSampleClient(int layer, int sample) => Sample.CreateClient(ClientConfiguration, layer, sample);

    /// <summary>Creates the public group client for a child group handle.</summary>
    protected override Group CreateGroupClient(int handle) => Group.CreateClient(ClientConfiguration, handle);

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Group MoveX(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.MoveX, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Group MoveX(double startTime, double endTime, double start, double end) =>
        MoveX(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Group MoveX(double time, double value) =>
        MoveX(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Group MoveX(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.MoveX, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Group MoveX(double[] easing, double startTime, double endTime, double start, double end) =>
        MoveX(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Group MoveY(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.MoveY, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Group MoveY(double startTime, double endTime, double start, double end) =>
        MoveY(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Group MoveY(double time, double value) =>
        MoveY(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Group MoveY(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.MoveY, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Group MoveY(double[] easing, double startTime, double endTime, double start, double end) =>
        MoveY(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group Scale(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Scale, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group Scale(double startTime, double endTime, double start, double end) =>
        Scale(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group Scale(double time, double value) =>
        Scale(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group Scale(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Scale, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group Scale(double[] easing, double startTime, double endTime, double start, double end) =>
        Scale(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group Rotate(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Rotate, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group Rotate(double startTime, double endTime, double start, double end) =>
        Rotate(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group Rotate(double time, double value) =>
        Rotate(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group Rotate(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Rotate, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group Rotate(double[] easing, double startTime, double endTime, double start, double end) =>
        Rotate(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Group Fade(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Fade, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Group Fade(double startTime, double endTime, double start, double end) =>
        Fade(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Group Fade(double time, double value) =>
        Fade(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Group Fade(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Fade, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Group Fade(double[] easing, double startTime, double endTime, double start, double end) =>
        Fade(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Group Move(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Move, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end) });
        return this;
    }

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Group Move(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Move(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Group Move(double time, Vector2 value) =>
        Move(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Group Move(Model.CubicBezierEasing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Move, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Group Move(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Move(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Group ScaleVec(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.ScaleVec, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end) });
        return this;
    }

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Group ScaleVec(double startTime, double endTime, Vector2 start, Vector2 end) =>
        ScaleVec(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Group ScaleVec(double time, Vector2 value) =>
        ScaleVec(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Group ScaleVec(Model.CubicBezierEasing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.ScaleVec, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Group ScaleVec(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        ScaleVec(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Group Anchor(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Anchor, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end) });
        return this;
    }

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Group Anchor(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Anchor(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Group Anchor(double time, Vector2 value) =>
        Anchor(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Group Anchor(Model.CubicBezierEasing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Anchor, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Group Anchor(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Anchor(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Group Color(Easing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Color, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromColor(start), End = Model.CommandValue.FromColor(end) });
        return this;
    }

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Group Color(double startTime, double endTime, Color4 start, Color4 end) =>
        Color(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Group Color(double time, Color4 value) =>
        Color(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Group Color(Model.CubicBezierEasing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Color, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromColor(start), End = Model.CommandValue.FromColor(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Group Color(double[] easing, double startTime, double endTime, Color4 start, Color4 end) =>
        Color(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Group ColorHsb(Easing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.ColorHsb, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromColor(start), End = Model.CommandValue.FromColor(end) });
        return this;
    }

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Group ColorHsb(double startTime, double endTime, Color4 start, Color4 end) =>
        ColorHsb(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Group ColorHsb(double time, Color4 value) =>
        ColorHsb(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Group ColorHsb(Model.CubicBezierEasing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.ColorHsb, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromColor(start), End = Model.CommandValue.FromColor(end), CubicBezier = easing });
        return this;
    }

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Group ColorHsb(double[] easing, double startTime, double endTime, Color4 start, Color4 end) =>
        ColorHsb(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `Additive` parameter command.
    /// </summary>
    public Group Additive(double startTime, double endTime)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Parameter, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = ParameterType.Additive });
        return this;
    }

    /// <summary>
    /// Adds a `Additive` parameter command.
    /// </summary>
    public Group Additive(double time) =>
        Additive(time, time);

    /// <summary>
    /// Adds a `FlipHorizontal` parameter command.
    /// </summary>
    public Group FlipH(double startTime, double endTime)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Parameter, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = ParameterType.FlipHorizontal });
        return this;
    }

    /// <summary>
    /// Adds a `FlipHorizontal` parameter command.
    /// </summary>
    public Group FlipH(double time) =>
        FlipH(time, time);

    /// <summary>
    /// Adds a `FlipVertical` parameter command.
    /// </summary>
    public Group FlipV(double startTime, double endTime)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Parameter, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = ParameterType.FlipVertical });
        return this;
    }

    /// <summary>
    /// Adds a `FlipVertical` parameter command.
    /// </summary>
    public Group FlipV(double time) =>
        FlipV(time, time);

    /// <summary>
    /// Adds a parameter command with an explicit parameter kind.
    /// </summary>
    public Group Parameter(Easing easing, double startTime, double endTime, ParameterType parameter)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Parameter, StartTime = startTime, EndTime = endTime, Easing = easing, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = parameter });
        return this;
    }

    /// <summary>
    /// Adds a parameter command with a cubic-bezier easing.
    /// </summary>
    public Group Parameter(Model.CubicBezierEasing easing, double startTime, double endTime, ParameterType parameter)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Parameter, StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = parameter, CubicBezier = easing });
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
    /// The group position at `time`.
    /// </summary>
    public Model.Vector2 PositionAt(double time) => StateAt(time).Position;

    /// <summary>
    /// The group scale at `time`.
    /// </summary>
    public Model.Vector2 ScaleAt(double time) => StateAt(time).Scale;

    /// <summary>
    /// The group rotation at `time` in radians.
    /// </summary>
    public double RotationAt(double time) => StateAt(time).Rotation;

    /// <summary>
    /// The group opacity at `time`.
    /// </summary>
    public double OpacityAt(double time) => StateAt(time).Opacity;

    /// <summary>
    /// The group color at `time`.
    /// </summary>
    public Model.Color4 ColorAt(double time) => StateAt(time).Color;

    /// <summary>
    /// The group origin anchor offset at `time`.
    /// </summary>
    public Model.Vector2 AnchorAt(double time) => StateAt(time).Anchor;

    /// <summary>
    /// Sets the group origin anchor offset from time zero.
    /// </summary>
    public Group SetAnchor(Model.Vector2 anchor) => Anchor(0, anchor);

    /// <summary>
    /// Whether the group is additive at `time`.
    /// </summary>
    public bool AdditiveAt(double time) => StateAt(time).Additive;

    /// <summary>
    /// Whether the group is horizontally flipped at `time`.
    /// </summary>
    public bool FlipHAt(double time) => StateAt(time).FlipH;

    /// <summary>
    /// Whether the group is vertically flipped at `time`.
    /// </summary>
    public bool FlipVAt(double time) => StateAt(time).FlipV;

    private sealed class GroupImpl : Group
    {
        internal GroupImpl(ClientLease lease, int handle)
            : base(lease.Configuration, new GroupAPI(lease.Transport, lease.Transport, lease.Configuration), lease, handle)
        {
        }
    }
}
