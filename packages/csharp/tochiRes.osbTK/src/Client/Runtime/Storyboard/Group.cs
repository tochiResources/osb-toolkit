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
    /// Adds a `moveX` command with scalar startX/endX values.
    /// </summary>
    public Group MoveX(Model.EasingValue easing, double startTime, double endTime, double startX, double endX)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.MoveX, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(startX), End = Model.CommandValue.FromScalar(endX) });
        return this;
    }

    /// <summary>
    /// Adds a `moveX` command with scalar startX/endX values.
    /// </summary>
    public Group MoveX(double[] easing, double startTime, double endTime, double startX, double endX) =>
        MoveX(CubicBezierEasingFromPoints(easing), startTime, endTime, startX, endX);

    /// <summary>
    /// Adds a `moveX` command with scalar startX/endX values.
    /// </summary>
    public Group MoveX(double startTime, double endTime, double startX, double endX) =>
        MoveX(Model.OsbEasing.None, startTime, endTime, startX, endX);

    /// <summary>
    /// Adds a `moveX` command with scalar startX/endX values.
    /// </summary>
    public Group MoveX(double time, double x) =>
        MoveX(Model.OsbEasing.None, time, time, x, x);

    /// <summary>
    /// Adds a `moveY` command with scalar startY/endY values.
    /// </summary>
    public Group MoveY(Model.EasingValue easing, double startTime, double endTime, double startY, double endY)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.MoveY, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(startY), End = Model.CommandValue.FromScalar(endY) });
        return this;
    }

    /// <summary>
    /// Adds a `moveY` command with scalar startY/endY values.
    /// </summary>
    public Group MoveY(double[] easing, double startTime, double endTime, double startY, double endY) =>
        MoveY(CubicBezierEasingFromPoints(easing), startTime, endTime, startY, endY);

    /// <summary>
    /// Adds a `moveY` command with scalar startY/endY values.
    /// </summary>
    public Group MoveY(double startTime, double endTime, double startY, double endY) =>
        MoveY(Model.OsbEasing.None, startTime, endTime, startY, endY);

    /// <summary>
    /// Adds a `moveY` command with scalar startY/endY values.
    /// </summary>
    public Group MoveY(double time, double y) =>
        MoveY(Model.OsbEasing.None, time, time, y, y);

    /// <summary>
    /// Adds a `scale` command with scalar startScale/endScale values.
    /// </summary>
    public Group Scale(Model.EasingValue easing, double startTime, double endTime, double startScale, double endScale)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Scale, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(startScale), End = Model.CommandValue.FromScalar(endScale) });
        return this;
    }

    /// <summary>
    /// Adds a `scale` command with scalar startScale/endScale values.
    /// </summary>
    public Group Scale(double[] easing, double startTime, double endTime, double startScale, double endScale) =>
        Scale(CubicBezierEasingFromPoints(easing), startTime, endTime, startScale, endScale);

    /// <summary>
    /// Adds a `scale` command with scalar startScale/endScale values.
    /// </summary>
    public Group Scale(double startTime, double endTime, double startScale, double endScale) =>
        Scale(Model.OsbEasing.None, startTime, endTime, startScale, endScale);

    /// <summary>
    /// Adds a `scale` command with scalar startScale/endScale values.
    /// </summary>
    public Group Scale(double time, double scale) =>
        Scale(Model.OsbEasing.None, time, time, scale, scale);

    /// <summary>
    /// Adds a `scale` command with scalar startScaleX/endScaleX values.
    /// </summary>
    public Group ScaleX(Model.EasingValue easing, double startTime, double endTime, double startScaleX, double endScaleX)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Scale, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(startScaleX), End = Model.CommandValue.FromScalar(endScaleX) });
        return this;
    }

    /// <summary>
    /// Adds a `scale` command with scalar startScaleX/endScaleX values.
    /// </summary>
    public Group ScaleX(double[] easing, double startTime, double endTime, double startScaleX, double endScaleX) =>
        ScaleX(CubicBezierEasingFromPoints(easing), startTime, endTime, startScaleX, endScaleX);

    /// <summary>
    /// Adds a `scale` command with scalar startScaleX/endScaleX values.
    /// </summary>
    public Group ScaleX(double startTime, double endTime, double startScaleX, double endScaleX) =>
        ScaleX(Model.OsbEasing.None, startTime, endTime, startScaleX, endScaleX);

    /// <summary>
    /// Adds a `scale` command with scalar startScaleX/endScaleX values.
    /// </summary>
    public Group ScaleX(double time, double scaleX) =>
        ScaleX(Model.OsbEasing.None, time, time, scaleX, scaleX);

    /// <summary>
    /// Adds a `scale` command with scalar startScaleY/endScaleY values.
    /// </summary>
    public Group ScaleY(Model.EasingValue easing, double startTime, double endTime, double startScaleY, double endScaleY)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Scale, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(startScaleY), End = Model.CommandValue.FromScalar(endScaleY) });
        return this;
    }

    /// <summary>
    /// Adds a `scale` command with scalar startScaleY/endScaleY values.
    /// </summary>
    public Group ScaleY(double[] easing, double startTime, double endTime, double startScaleY, double endScaleY) =>
        ScaleY(CubicBezierEasingFromPoints(easing), startTime, endTime, startScaleY, endScaleY);

    /// <summary>
    /// Adds a `scale` command with scalar startScaleY/endScaleY values.
    /// </summary>
    public Group ScaleY(double startTime, double endTime, double startScaleY, double endScaleY) =>
        ScaleY(Model.OsbEasing.None, startTime, endTime, startScaleY, endScaleY);

    /// <summary>
    /// Adds a `scale` command with scalar startScaleY/endScaleY values.
    /// </summary>
    public Group ScaleY(double time, double scaleY) =>
        ScaleY(Model.OsbEasing.None, time, time, scaleY, scaleY);

    /// <summary>
    /// Adds a `rotate` command with scalar startRotation/endRotation values.
    /// </summary>
    public Group Rotate(Model.EasingValue easing, double startTime, double endTime, double startRotation, double endRotation)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Rotate, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(startRotation), End = Model.CommandValue.FromScalar(endRotation) });
        return this;
    }

    /// <summary>
    /// Adds a `rotate` command with scalar startRotation/endRotation values.
    /// </summary>
    public Group Rotate(double[] easing, double startTime, double endTime, double startRotation, double endRotation) =>
        Rotate(CubicBezierEasingFromPoints(easing), startTime, endTime, startRotation, endRotation);

    /// <summary>
    /// Adds a `rotate` command with scalar startRotation/endRotation values.
    /// </summary>
    public Group Rotate(double startTime, double endTime, double startRotation, double endRotation) =>
        Rotate(Model.OsbEasing.None, startTime, endTime, startRotation, endRotation);

    /// <summary>
    /// Adds a `rotate` command with scalar startRotation/endRotation values.
    /// </summary>
    public Group Rotate(double time, double rotation) =>
        Rotate(Model.OsbEasing.None, time, time, rotation, rotation);

    /// <summary>
    /// Adds a `rotate` command with scalar startRotationX/endRotationX values.
    /// </summary>
    public Group RotateX(Model.EasingValue easing, double startTime, double endTime, double startRotationX, double endRotationX)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Rotate, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(startRotationX), End = Model.CommandValue.FromScalar(endRotationX) });
        return this;
    }

    /// <summary>
    /// Adds a `rotate` command with scalar startRotationX/endRotationX values.
    /// </summary>
    public Group RotateX(double[] easing, double startTime, double endTime, double startRotationX, double endRotationX) =>
        RotateX(CubicBezierEasingFromPoints(easing), startTime, endTime, startRotationX, endRotationX);

    /// <summary>
    /// Adds a `rotate` command with scalar startRotationX/endRotationX values.
    /// </summary>
    public Group RotateX(double startTime, double endTime, double startRotationX, double endRotationX) =>
        RotateX(Model.OsbEasing.None, startTime, endTime, startRotationX, endRotationX);

    /// <summary>
    /// Adds a `rotate` command with scalar startRotationX/endRotationX values.
    /// </summary>
    public Group RotateX(double time, double rotationX) =>
        RotateX(Model.OsbEasing.None, time, time, rotationX, rotationX);

    /// <summary>
    /// Adds a `rotate` command with scalar startRotationY/endRotationY values.
    /// </summary>
    public Group RotateY(Model.EasingValue easing, double startTime, double endTime, double startRotationY, double endRotationY)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Rotate, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(startRotationY), End = Model.CommandValue.FromScalar(endRotationY) });
        return this;
    }

    /// <summary>
    /// Adds a `rotate` command with scalar startRotationY/endRotationY values.
    /// </summary>
    public Group RotateY(double[] easing, double startTime, double endTime, double startRotationY, double endRotationY) =>
        RotateY(CubicBezierEasingFromPoints(easing), startTime, endTime, startRotationY, endRotationY);

    /// <summary>
    /// Adds a `rotate` command with scalar startRotationY/endRotationY values.
    /// </summary>
    public Group RotateY(double startTime, double endTime, double startRotationY, double endRotationY) =>
        RotateY(Model.OsbEasing.None, startTime, endTime, startRotationY, endRotationY);

    /// <summary>
    /// Adds a `rotate` command with scalar startRotationY/endRotationY values.
    /// </summary>
    public Group RotateY(double time, double rotationY) =>
        RotateY(Model.OsbEasing.None, time, time, rotationY, rotationY);

    /// <summary>
    /// Adds a `fade` command with scalar startFade/endFade values.
    /// </summary>
    public Group Fade(Model.EasingValue easing, double startTime, double endTime, double startFade, double endFade)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Fade, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromScalar(startFade), End = Model.CommandValue.FromScalar(endFade) });
        return this;
    }

    /// <summary>
    /// Adds a `fade` command with scalar startFade/endFade values.
    /// </summary>
    public Group Fade(double[] easing, double startTime, double endTime, double startFade, double endFade) =>
        Fade(CubicBezierEasingFromPoints(easing), startTime, endTime, startFade, endFade);

    /// <summary>
    /// Adds a `fade` command with scalar startFade/endFade values.
    /// </summary>
    public Group Fade(double startTime, double endTime, double startFade, double endFade) =>
        Fade(Model.OsbEasing.None, startTime, endTime, startFade, endFade);

    /// <summary>
    /// Adds a `fade` command with scalar startFade/endFade values.
    /// </summary>
    public Group Fade(double time, double fade) =>
        Fade(Model.OsbEasing.None, time, time, fade, fade);

    /// <summary>
    /// Adds a `move` command with vector startPosition/endPosition values.
    /// </summary>
    public Group Move(Model.EasingValue easing, double startTime, double endTime, Vector2 startPosition, Vector2 endPosition)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Move, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(startPosition), End = Model.CommandValue.FromVector2(endPosition) });
        return this;
    }

    /// <summary>
    /// Adds a `move` command with vector startPosition/endPosition values.
    /// </summary>
    public Group Move(double[] easing, double startTime, double endTime, Vector2 startPosition, Vector2 endPosition) =>
        Move(CubicBezierEasingFromPoints(easing), startTime, endTime, startPosition, endPosition);

    /// <summary>
    /// Adds a `move` command with vector startPosition/endPosition values.
    /// </summary>
    public Group Move(double startTime, double endTime, Vector2 startPosition, Vector2 endPosition) =>
        Move(Model.OsbEasing.None, startTime, endTime, startPosition, endPosition);

    /// <summary>
    /// Adds a `move` command with vector startPosition/endPosition values.
    /// </summary>
    public Group Move(double time, Vector2 position) =>
        Move(Model.OsbEasing.None, time, time, position, position);

    /// <summary>
    /// Adds a `scaleVec` command with vector startScale/endScale values.
    /// </summary>
    public Group ScaleVec(Model.EasingValue easing, double startTime, double endTime, Vector2 startScale, Vector2 endScale)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.ScaleVec, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(startScale), End = Model.CommandValue.FromVector2(endScale) });
        return this;
    }

    /// <summary>
    /// Adds a `scaleVec` command with vector startScale/endScale values.
    /// </summary>
    public Group ScaleVec(double[] easing, double startTime, double endTime, Vector2 startScale, Vector2 endScale) =>
        ScaleVec(CubicBezierEasingFromPoints(easing), startTime, endTime, startScale, endScale);

    /// <summary>
    /// Adds a `scaleVec` command with vector startScale/endScale values.
    /// </summary>
    public Group ScaleVec(double startTime, double endTime, Vector2 startScale, Vector2 endScale) =>
        ScaleVec(Model.OsbEasing.None, startTime, endTime, startScale, endScale);

    /// <summary>
    /// Adds a `scaleVec` command with vector startScale/endScale values.
    /// </summary>
    public Group ScaleVec(double time, Vector2 scale) =>
        ScaleVec(Model.OsbEasing.None, time, time, scale, scale);

    /// <summary>
    /// Adds a `anchor` command on the X axis.
    /// </summary>
    public Group AnchorX(Model.EasingValue easing, double startTime, double endTime, double startAnchorX, double endAnchorX)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Anchor, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(new Vector2(startAnchorX, 0)), End = Model.CommandValue.FromVector2(new Vector2(endAnchorX, 0)) });
        return this;
    }

    /// <summary>
    /// Adds a `anchor` command on the X axis.
    /// </summary>
    public Group AnchorX(double startTime, double endTime, double startAnchorX, double endAnchorX) =>
        AnchorX(Model.OsbEasing.None, startTime, endTime, startAnchorX, endAnchorX);

    /// <summary>
    /// Adds a `anchor` command on the X axis.
    /// </summary>
    public Group AnchorX(double time, double anchorX) =>
        AnchorX(Model.OsbEasing.None, time, time, anchorX, anchorX);

    /// <summary>
    /// Adds a `anchor` command on the Y axis.
    /// </summary>
    public Group AnchorY(Model.EasingValue easing, double startTime, double endTime, double startAnchorY, double endAnchorY)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Anchor, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(new Vector2(0, startAnchorY)), End = Model.CommandValue.FromVector2(new Vector2(0, endAnchorY)) });
        return this;
    }

    /// <summary>
    /// Adds a `anchor` command on the Y axis.
    /// </summary>
    public Group AnchorY(double startTime, double endTime, double startAnchorY, double endAnchorY) =>
        AnchorY(Model.OsbEasing.None, startTime, endTime, startAnchorY, endAnchorY);

    /// <summary>
    /// Adds a `anchor` command on the Y axis.
    /// </summary>
    public Group AnchorY(double time, double anchorY) =>
        AnchorY(Model.OsbEasing.None, time, time, anchorY, anchorY);

    /// <summary>
    /// Adds a `anchor` command with vector startAnchor/endAnchor values.
    /// </summary>
    public Group Anchor(Model.EasingValue easing, double startTime, double endTime, Vector2 startAnchor, Vector2 endAnchor)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Anchor, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromVector2(startAnchor), End = Model.CommandValue.FromVector2(endAnchor) });
        return this;
    }

    /// <summary>
    /// Adds a `anchor` command with vector startAnchor/endAnchor values.
    /// </summary>
    public Group Anchor(double[] easing, double startTime, double endTime, Vector2 startAnchor, Vector2 endAnchor) =>
        Anchor(CubicBezierEasingFromPoints(easing), startTime, endTime, startAnchor, endAnchor);

    /// <summary>
    /// Adds a `anchor` command with vector startAnchor/endAnchor values.
    /// </summary>
    public Group Anchor(double startTime, double endTime, Vector2 startAnchor, Vector2 endAnchor) =>
        Anchor(Model.OsbEasing.None, startTime, endTime, startAnchor, endAnchor);

    /// <summary>
    /// Adds a `anchor` command with vector startAnchor/endAnchor values.
    /// </summary>
    public Group Anchor(double time, Vector2 anchor) =>
        Anchor(Model.OsbEasing.None, time, time, anchor, anchor);

    /// <summary>
    /// Adds a `color` command with color startColor/endColor values.
    /// </summary>
    public Group Color(Model.EasingValue easing, double startTime, double endTime, Color4 startColor, Color4 endColor)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.Color, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromColor(startColor), End = Model.CommandValue.FromColor(endColor) });
        return this;
    }

    /// <summary>
    /// Adds a `color` command with color startColor/endColor values.
    /// </summary>
    public Group Color(double[] easing, double startTime, double endTime, Color4 startColor, Color4 endColor) =>
        Color(CubicBezierEasingFromPoints(easing), startTime, endTime, startColor, endColor);

    /// <summary>
    /// Adds a `color` command with color startColor/endColor values.
    /// </summary>
    public Group Color(double startTime, double endTime, Color4 startColor, Color4 endColor) =>
        Color(Model.OsbEasing.None, startTime, endTime, startColor, endColor);

    /// <summary>
    /// Adds a `color` command with color startColor/endColor values.
    /// </summary>
    public Group Color(double time, Color4 color) =>
        Color(Model.OsbEasing.None, time, time, color, color);

    /// <summary>
    /// Adds a `colorHsb` command with color startColor/endColor values.
    /// </summary>
    public Group ColorHsb(Model.EasingValue easing, double startTime, double endTime, Color4 startColor, Color4 endColor)
    {
        Command(new GroupCommandOptions { Kind = Model.CommandRequestKind.ColorHsb, Easing = easing, StartTime = startTime, EndTime = endTime, Start = Model.CommandValue.FromColor(startColor), End = Model.CommandValue.FromColor(endColor) });
        return this;
    }

    /// <summary>
    /// Adds a `colorHsb` command with color startColor/endColor values.
    /// </summary>
    public Group ColorHsb(double[] easing, double startTime, double endTime, Color4 startColor, Color4 endColor) =>
        ColorHsb(CubicBezierEasingFromPoints(easing), startTime, endTime, startColor, endColor);

    /// <summary>
    /// Adds a `colorHsb` command with color startColor/endColor values.
    /// </summary>
    public Group ColorHsb(double startTime, double endTime, Color4 startColor, Color4 endColor) =>
        ColorHsb(Model.OsbEasing.None, startTime, endTime, startColor, endColor);

    /// <summary>
    /// Adds a `colorHsb` command with color startColor/endColor values.
    /// </summary>
    public Group ColorHsb(double time, Color4 color) =>
        ColorHsb(Model.OsbEasing.None, time, time, color, color);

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
