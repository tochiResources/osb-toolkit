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
    public Group MoveX(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.MoveX, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Group MoveX(double[] easing, double startTime, double endTime, double start, double end) =>
        MoveX(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Group MoveX(double startTime, double endTime, double start, double end) =>
        MoveX(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Group MoveX(double time, double value) =>
        MoveX(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Group MoveY(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.MoveY, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Group MoveY(double[] easing, double startTime, double endTime, double start, double end) =>
        MoveY(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Group MoveY(double startTime, double endTime, double start, double end) =>
        MoveY(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Group MoveY(double time, double value) =>
        MoveY(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group Scale(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Scale, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group Scale(double[] easing, double startTime, double endTime, double start, double end) =>
        Scale(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group Scale(double startTime, double endTime, double start, double end) =>
        Scale(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group Scale(double time, double value) =>
        Scale(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group ScaleX(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Scale, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group ScaleX(double[] easing, double startTime, double endTime, double start, double end) =>
        ScaleX(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group ScaleX(double startTime, double endTime, double start, double end) =>
        ScaleX(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group ScaleX(double time, double value) =>
        ScaleX(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group ScaleY(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Scale, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group ScaleY(double[] easing, double startTime, double endTime, double start, double end) =>
        ScaleY(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group ScaleY(double startTime, double endTime, double start, double end) =>
        ScaleY(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Group ScaleY(double time, double value) =>
        ScaleY(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group Rotate(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Rotate, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group Rotate(double[] easing, double startTime, double endTime, double start, double end) =>
        Rotate(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group Rotate(double startTime, double endTime, double start, double end) =>
        Rotate(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group Rotate(double time, double value) =>
        Rotate(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group RotateX(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Rotate, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group RotateX(double[] easing, double startTime, double endTime, double start, double end) =>
        RotateX(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group RotateX(double startTime, double endTime, double start, double end) =>
        RotateX(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group RotateX(double time, double value) =>
        RotateX(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group RotateY(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Rotate, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group RotateY(double[] easing, double startTime, double endTime, double start, double end) =>
        RotateY(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group RotateY(double startTime, double endTime, double start, double end) =>
        RotateY(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Group RotateY(double time, double value) =>
        RotateY(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Group Fade(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Fade, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(start), End = Model.CommandValue.FromScalar(end) });
        return this;
    }

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Group Fade(double[] easing, double startTime, double endTime, double start, double end) =>
        Fade(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Group Fade(double startTime, double endTime, double start, double end) =>
        Fade(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Group Fade(double time, double value) =>
        Fade(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Group Move(Model.EasingValue easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Move, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end) });
        return this;
    }

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Group Move(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Move(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Group Move(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Move(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Group Move(double time, Vector2 value) =>
        Move(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Group ScaleVec(Model.EasingValue easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.ScaleVec, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end) });
        return this;
    }

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Group ScaleVec(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        ScaleVec(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Group ScaleVec(double startTime, double endTime, Vector2 start, Vector2 end) =>
        ScaleVec(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Group ScaleVec(double time, Vector2 value) =>
        ScaleVec(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `anchor` command on the X axis.
    /// </summary>
    public Group AnchorX(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Anchor, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(new Vector2(start, 0)), End = Model.CommandValue.FromVector2(new Vector2(end, 0)) });
        return this;
    }

    /// <summary>
    /// Adds a `anchor` command on the X axis.
    /// </summary>
    public Group AnchorX(double startTime, double endTime, double start, double end) =>
        AnchorX(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `anchor` command on the X axis.
    /// </summary>
    public Group AnchorX(double time, double value) =>
        AnchorX(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `anchor` command on the Y axis.
    /// </summary>
    public Group AnchorY(Model.EasingValue easing, double startTime, double endTime, double start, double end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Anchor, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(new Vector2(0, start)), End = Model.CommandValue.FromVector2(new Vector2(0, end)) });
        return this;
    }

    /// <summary>
    /// Adds a `anchor` command on the Y axis.
    /// </summary>
    public Group AnchorY(double startTime, double endTime, double start, double end) =>
        AnchorY(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `anchor` command on the Y axis.
    /// </summary>
    public Group AnchorY(double time, double value) =>
        AnchorY(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Group Anchor(Model.EasingValue easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Anchor, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(start), End = Model.CommandValue.FromVector2(end) });
        return this;
    }

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Group Anchor(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Anchor(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Group Anchor(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Anchor(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Group Anchor(double time, Vector2 value) =>
        Anchor(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Group Color(Model.EasingValue easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Color, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromColor(start), End = Model.CommandValue.FromColor(end) });
        return this;
    }

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Group Color(double[] easing, double startTime, double endTime, Color4 start, Color4 end) =>
        Color(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Group Color(double startTime, double endTime, Color4 start, Color4 end) =>
        Color(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Group Color(double time, Color4 value) =>
        Color(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Group ColorHsb(Model.EasingValue easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.ColorHsb, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromColor(start), End = Model.CommandValue.FromColor(end) });
        return this;
    }

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Group ColorHsb(double[] easing, double startTime, double endTime, Color4 start, Color4 end) =>
        ColorHsb(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Group ColorHsb(double startTime, double endTime, Color4 start, Color4 end) =>
        ColorHsb(Model.OsbEasing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Group ColorHsb(double time, Color4 value) =>
        ColorHsb(Model.OsbEasing.None, time, time, value, value);

    /// <summary>
    /// Adds a `Additive` parameter command.
    /// </summary>
    public Group Additive(double startTime, double endTime)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Parameter, Easing = Model.OsbEasing.None, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = ParameterType.Additive });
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
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Parameter, Easing = Model.OsbEasing.None, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = ParameterType.FlipHorizontal });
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
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Parameter, Easing = Model.OsbEasing.None, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = ParameterType.FlipVertical });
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
    public Group Parameter(Model.EasingValue easing, double startTime, double endTime, ParameterType parameter)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Parameter, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(1), End = Model.CommandValue.FromScalar(1), Parameter = parameter });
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
    /// The group position at `time`.
    /// </summary>
    public Model.Vector2 PositionAt(double time) => StateAt(time).Position;

    /// <summary>
    /// The group X position at `time`.
    /// </summary>
    public double PositionXAt(double time) => StateAt(time).Position.X;

    /// <summary>
    /// The group Y position at `time`.
    /// </summary>
    public double PositionYAt(double time) => StateAt(time).Position.Y;

    /// <summary>
    /// The group scale at `time`.
    /// </summary>
    public Model.Vector2 ScaleAt(double time) => StateAt(time).Scale;

    /// <summary>
    /// The group X scale at `time`.
    /// </summary>
    public double ScaleXAt(double time) => StateAt(time).Scale.X;

    /// <summary>
    /// The group Y scale at `time`.
    /// </summary>
    public double ScaleYAt(double time) => StateAt(time).Scale.Y;

    /// <summary>
    /// The group rotation at `time` in radians.
    /// </summary>
    public double RotationAt(double time) => StateAt(time).Rotation;

    /// <summary>
    /// The group rotation at `time` in radians.
    /// </summary>
    public double RotationXAt(double time) => StateAt(time).Rotation;

    /// <summary>
    /// The group rotation at `time` in radians.
    /// </summary>
    public double RotationYAt(double time) => StateAt(time).Rotation;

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
    /// The group X anchor offset at `time`.
    /// </summary>
    public double AnchorXAt(double time) => StateAt(time).Anchor.X;

    /// <summary>
    /// The group Y anchor offset at `time`.
    /// </summary>
    public double AnchorYAt(double time) => StateAt(time).Anchor.Y;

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
