#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Node2d` base client.
/// </summary>
public abstract class Node2d : Object2d
{
    private readonly Node2dAPI api;

    /// <summary>
    /// Creates a new abstract `Node2d` base client.
    /// </summary>
    protected Node2d(Configuration configuration, Node2dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Node2d();
    }

    /// <summary>
    /// Append an additive-blend parameter command to the 2d node.
    /// </summary>
    public void Additive() =>
        this.Additive(new Node2dParameterCommandOptions {  });

    /// <summary>
    /// Append an additive-blend parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Additive(Model.CubicBezierEasing CubicBezier) =>
        this.Additive(new Node2dParameterCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append an additive-blend parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Additive(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Additive(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append an additive-blend parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    public void Additive(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.Additive(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append an additive-blend parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Additive(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.Additive(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append an additive-blend parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    public void Additive(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter) =>
        this.Additive(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter });

    /// <summary>
    /// Append an additive-blend parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    public void Additive(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start) =>
        this.Additive(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start });

    /// <summary>
    /// Append an additive-blend parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Additive(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start, double StartTime) =>
        this.Additive(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append an additive-blend parameter command to the 2d node.
    /// </summary>
    /// <param name="options">A parameter command request for a 2D node.</param>
    public void Additive(Node2dParameterCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Additive(new Model.Node2dParameterCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
    }

    /// <summary>
    /// Append an anchor command to the 2d node.
    /// </summary>
    public void Anchor() =>
        this.Anchor(new Node2dVectorCommandOptions {  });

    /// <summary>
    /// Append an anchor command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Anchor(Model.CubicBezierEasing CubicBezier) =>
        this.Anchor(new Node2dVectorCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append an anchor command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Anchor(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Anchor(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append an anchor command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    public void Anchor(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector2 End) =>
        this.Anchor(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append an anchor command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Anchor(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector2 End, double EndTime) =>
        this.Anchor(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append an anchor command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    public void Anchor(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector2 End, double EndTime, Model.Vector2 Start) =>
        this.Anchor(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append an anchor command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Anchor(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector2 End, double EndTime, Model.Vector2 Start, double StartTime) =>
        this.Anchor(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append an anchor command to the 2d node.
    /// </summary>
    /// <param name="options">A vector command request for a 2D node.</param>
    public void Anchor(Node2dVectorCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Anchor(new Model.Node2dVectorCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Remove all commands from the 2d node.
    /// </summary>
    /// <returns>Remove all commands from the 2d node.</returns>
    public bool ClearAllCommands() =>
        this.ClearAllCommands(new Node2dClearOptions {  });

    /// <summary>
    /// Remove all commands from the 2d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <returns>Remove all commands from the 2d node.</returns>
    public bool ClearAllCommands(bool? CleanCut) =>
        this.ClearAllCommands(new Node2dClearOptions { CleanCut = CleanCut });

    /// <summary>
    /// Remove all commands from the 2d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="FromTime">The range start in milliseconds.</param>
    /// <returns>Remove all commands from the 2d node.</returns>
    public bool ClearAllCommands(bool? CleanCut, double? FromTime) =>
        this.ClearAllCommands(new Node2dClearOptions { CleanCut = CleanCut, FromTime = FromTime });

    /// <summary>
    /// Remove all commands from the 2d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="FromTime">The range start in milliseconds.</param>
    /// <param name="Kind">The optional command kind to clear.</param>
    /// <returns>Remove all commands from the 2d node.</returns>
    public bool ClearAllCommands(bool? CleanCut, double? FromTime, Model.StoryboardCommandKind? Kind) =>
        this.ClearAllCommands(new Node2dClearOptions { CleanCut = CleanCut, FromTime = FromTime, Kind = Kind });

    /// <summary>
    /// Remove all commands from the 2d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="FromTime">The range start in milliseconds.</param>
    /// <param name="Kind">The optional command kind to clear.</param>
    /// <param name="ToTime">The range end in milliseconds.</param>
    /// <returns>Remove all commands from the 2d node.</returns>
    public bool ClearAllCommands(bool? CleanCut, double? FromTime, Model.StoryboardCommandKind? Kind, double? ToTime) =>
        this.ClearAllCommands(new Node2dClearOptions { CleanCut = CleanCut, FromTime = FromTime, Kind = Kind, ToTime = ToTime });

    /// <summary>
    /// Remove all commands from the 2d node.
    /// </summary>
    /// <param name="options">A node command-clear request.</param>
    /// <returns>Remove all commands from the 2d node.</returns>
    public bool ClearAllCommands(Node2dClearOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ClearAllCommands(new Model.Node2dClearRequest(options.CleanCut, options.FromTime, options.Kind, BindModel<Model.Object2d>(this.RawValue), options.ToTime)).Value;

    /// <summary>
    /// Clear matching commands from the 2d node.
    /// </summary>
    /// <returns>Clear matching commands from the 2d node.</returns>
    public bool ClearCommands() =>
        this.ClearCommands(new Node2dClearOptions {  });

    /// <summary>
    /// Clear matching commands from the 2d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <returns>Clear matching commands from the 2d node.</returns>
    public bool ClearCommands(bool? CleanCut) =>
        this.ClearCommands(new Node2dClearOptions { CleanCut = CleanCut });

    /// <summary>
    /// Clear matching commands from the 2d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="FromTime">The range start in milliseconds.</param>
    /// <returns>Clear matching commands from the 2d node.</returns>
    public bool ClearCommands(bool? CleanCut, double? FromTime) =>
        this.ClearCommands(new Node2dClearOptions { CleanCut = CleanCut, FromTime = FromTime });

    /// <summary>
    /// Clear matching commands from the 2d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="FromTime">The range start in milliseconds.</param>
    /// <param name="Kind">The optional command kind to clear.</param>
    /// <returns>Clear matching commands from the 2d node.</returns>
    public bool ClearCommands(bool? CleanCut, double? FromTime, Model.StoryboardCommandKind? Kind) =>
        this.ClearCommands(new Node2dClearOptions { CleanCut = CleanCut, FromTime = FromTime, Kind = Kind });

    /// <summary>
    /// Clear matching commands from the 2d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="FromTime">The range start in milliseconds.</param>
    /// <param name="Kind">The optional command kind to clear.</param>
    /// <param name="ToTime">The range end in milliseconds.</param>
    /// <returns>Clear matching commands from the 2d node.</returns>
    public bool ClearCommands(bool? CleanCut, double? FromTime, Model.StoryboardCommandKind? Kind, double? ToTime) =>
        this.ClearCommands(new Node2dClearOptions { CleanCut = CleanCut, FromTime = FromTime, Kind = Kind, ToTime = ToTime });

    /// <summary>
    /// Clear matching commands from the 2d node.
    /// </summary>
    /// <param name="options">A node command-clear request.</param>
    /// <returns>Clear matching commands from the 2d node.</returns>
    public bool ClearCommands(Node2dClearOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ClearCommands(new Model.Node2dClearRequest(options.CleanCut, options.FromTime, options.Kind, BindModel<Model.Object2d>(this.RawValue), options.ToTime)).Value;

    /// <summary>
    /// Append a transform command to the 2d node.
    /// </summary>
    public void Command() =>
        this.Command(new Node2dCommandOptions {  });

    /// <summary>
    /// Append a transform command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Command(Model.CubicBezierEasing CubicBezier) =>
        this.Command(new Node2dCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a transform command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Command(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Command(new Node2dCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a transform command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The command's end value payload.</param>
    public void Command(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.CommandValue End) =>
        this.Command(new Node2dCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a transform command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The command's end value payload.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Command(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.CommandValue End, double EndTime) =>
        this.Command(new Node2dCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a transform command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The command's end value payload.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Kind">The command kind.</param>
    public void Command(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.CommandValue End, double EndTime, Model.StoryboardCommandKind Kind) =>
        this.Command(new Node2dCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Kind = Kind });

    /// <summary>
    /// Append a transform command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The command's end value payload.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Kind">The command kind.</param>
    /// <param name="Parameter">The parameter kind for a parameter command.</param>
    public void Command(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.CommandValue End, double EndTime, Model.StoryboardCommandKind Kind, Model.ParameterType? Parameter) =>
        this.Command(new Node2dCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Kind = Kind, Parameter = Parameter });

    /// <summary>
    /// Append a transform command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The command's end value payload.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Kind">The command kind.</param>
    /// <param name="Parameter">The parameter kind for a parameter command.</param>
    /// <param name="Start">The command's start value payload.</param>
    public void Command(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.CommandValue End, double EndTime, Model.StoryboardCommandKind Kind, Model.ParameterType? Parameter, Model.CommandValue Start) =>
        this.Command(new Node2dCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Kind = Kind, Parameter = Parameter, Start = Start });

    /// <summary>
    /// Append a transform command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The command's end value payload.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Kind">The command kind.</param>
    /// <param name="Parameter">The parameter kind for a parameter command.</param>
    /// <param name="Start">The command's start value payload.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Command(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.CommandValue End, double EndTime, Model.StoryboardCommandKind Kind, Model.ParameterType? Parameter, Model.CommandValue Start, double StartTime) =>
        this.Command(new Node2dCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Kind = Kind, Parameter = Parameter, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a transform command to the 2d node.
    /// </summary>
    /// <param name="options">A 2D node command request (also used by scene-embedded nodes).</param>
    public void Command(Node2dCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Command(new Model.Node2dCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, options.Kind, BindModel<Model.Object2d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
    }

    /// <summary>
    /// Return command statistics for the 2d node.
    /// </summary>
    /// <returns>Return command statistics for the 2d node.</returns>
    public Model.SpriteCommandStats CommandStats() => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CommandStats(new Model.Node2dRequest(BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Return the 2d node's commands, loops and triggers.
    /// </summary>
    /// <returns>Return the 2d node's commands, loops and triggers.</returns>
    public Model.SpriteCommandsResult Commands() => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Commands(new Model.Node2dRequest(BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Configure the 2d node's state and flags and return its information.
    /// </summary>
    /// <param name="options">Update a 2D object's initial state and flags.</param>
    /// <returns>Configure the 2d node's state and flags and return its information.</returns>
    public new Model.Node2dInfo Configure(Object2dConfigureOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Object2dConfigureRequest(options.Additive, options.Anchor, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Points, options.Position, options.Rotation, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices));

    /// <summary>
    /// Close the most recent loop or trigger command group on the 2d node.
    /// </summary>
    public void EndGroup()
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).EndGroup(new Model.Node2dRequest(BindModel<Model.Object2d>(this.RawValue)));
    }

    /// <summary>
    /// Append a horizontal-flip parameter command to the 2d node.
    /// </summary>
    public void FlipH() =>
        this.FlipH(new Node2dParameterCommandOptions {  });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void FlipH(Model.CubicBezierEasing CubicBezier) =>
        this.FlipH(new Node2dParameterCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void FlipH(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.FlipH(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    public void FlipH(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.FlipH(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void FlipH(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.FlipH(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    public void FlipH(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter) =>
        this.FlipH(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    public void FlipH(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start) =>
        this.FlipH(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void FlipH(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start, double StartTime) =>
        this.FlipH(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="options">A parameter command request for a 2D node.</param>
    public void FlipH(Node2dParameterCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FlipH(new Model.Node2dParameterCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a vertical-flip parameter command to the 2d node.
    /// </summary>
    public void FlipV() =>
        this.FlipV(new Node2dParameterCommandOptions {  });

    /// <summary>
    /// Append a vertical-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void FlipV(Model.CubicBezierEasing CubicBezier) =>
        this.FlipV(new Node2dParameterCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a vertical-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void FlipV(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.FlipV(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a vertical-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    public void FlipV(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.FlipV(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a vertical-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void FlipV(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.FlipV(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a vertical-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    public void FlipV(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter) =>
        this.FlipV(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter });

    /// <summary>
    /// Append a vertical-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    public void FlipV(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start) =>
        this.FlipV(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start });

    /// <summary>
    /// Append a vertical-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void FlipV(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start, double StartTime) =>
        this.FlipV(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a vertical-flip parameter command to the 2d node.
    /// </summary>
    /// <param name="options">A parameter command request for a 2D node.</param>
    public void FlipV(Node2dParameterCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FlipV(new Model.Node2dParameterCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
    }

    /// <summary>
    /// Check whether the 2d node's sampled bounds intersect the screen.
    /// </summary>
    /// <param name="Size">The sprite size including depth.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Check whether the 2d node's sampled bounds intersect the screen.</returns>
    public bool InScreenBounds(Model.Vector3 Size, double Time) =>
        this.InScreenBounds(new Node2dBoundsOptions { Size = Size, Time = Time });

    /// <summary>
    /// Check whether the 2d node's sampled bounds intersect the screen.
    /// </summary>
    /// <param name="Size">The sprite size including depth.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Bounds">A custom bounds rectangle.</param>
    /// <returns>Check whether the 2d node's sampled bounds intersect the screen.</returns>
    public bool InScreenBounds(Model.Vector3 Size, double Time, Model.Box2 Bounds) =>
        this.InScreenBounds(new Node2dBoundsOptions { Size = Size, Time = Time, Bounds = Bounds });

    /// <summary>
    /// Check whether the 2d node's sampled bounds intersect the screen.
    /// </summary>
    /// <param name="Size">The sprite size including depth.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Bounds">A custom bounds rectangle.</param>
    /// <param name="OriginOffset">An additional origin offset.</param>
    /// <returns>Check whether the 2d node's sampled bounds intersect the screen.</returns>
    public bool InScreenBounds(Model.Vector3 Size, double Time, Model.Box2 Bounds, Model.Vector2 OriginOffset) =>
        this.InScreenBounds(new Node2dBoundsOptions { Size = Size, Time = Time, Bounds = Bounds, OriginOffset = OriginOffset });

    /// <summary>
    /// Check whether the 2d node's sampled bounds intersect the screen.
    /// </summary>
    /// <param name="options">A node screen-bounds query.</param>
    /// <returns>Check whether the 2d node's sampled bounds intersect the screen.</returns>
    public bool InScreenBounds(Node2dBoundsOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).InScreenBounds(new Model.Node2dBoundsRequest(options.Bounds, BindModel<Model.Object2d>(this.RawValue), options.OriginOffset, options.Size, options.Time)).Value;

    /// <summary>
    /// Return the 2d node's identity, hierarchy and transform information.
    /// </summary>
    /// <returns>Return the 2d node's identity, hierarchy and transform information.</returns>
    public new Model.Node2dInfo Info() => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object2dRequest(BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Append a move command to the 2d node.
    /// </summary>
    public void Move() =>
        this.Move(new Node2dVectorCommandOptions {  });

    /// <summary>
    /// Append a move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Move(Model.CubicBezierEasing CubicBezier) =>
        this.Move(new Node2dVectorCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Move(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Move(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    public void Move(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector2 End) =>
        this.Move(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Move(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector2 End, double EndTime) =>
        this.Move(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    public void Move(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector2 End, double EndTime, Model.Vector2 Start) =>
        this.Move(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Move(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector2 End, double EndTime, Model.Vector2 Start, double StartTime) =>
        this.Move(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a move command to the 2d node.
    /// </summary>
    /// <param name="options">A vector command request for a 2D node.</param>
    public void Move(Node2dVectorCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Move(new Model.Node2dVectorCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a horizontal move command to the 2d node.
    /// </summary>
    public void MoveX() =>
        this.MoveX(new Node2dScalarCommandOptions {  });

    /// <summary>
    /// Append a horizontal move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void MoveX(Model.CubicBezierEasing CubicBezier) =>
        this.MoveX(new Node2dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a horizontal move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void MoveX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.MoveX(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a horizontal move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void MoveX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.MoveX(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a horizontal move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void MoveX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.MoveX(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a horizontal move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void MoveX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.MoveX(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a horizontal move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void MoveX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.MoveX(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a horizontal move command to the 2d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 2D node.</param>
    public void MoveX(Node2dScalarCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveX(new Model.Node2dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a vertical move command to the 2d node.
    /// </summary>
    public void MoveY() =>
        this.MoveY(new Node2dScalarCommandOptions {  });

    /// <summary>
    /// Append a vertical move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void MoveY(Model.CubicBezierEasing CubicBezier) =>
        this.MoveY(new Node2dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a vertical move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void MoveY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.MoveY(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a vertical move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void MoveY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.MoveY(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a vertical move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void MoveY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.MoveY(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a vertical move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void MoveY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.MoveY(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a vertical move command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void MoveY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.MoveY(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a vertical move command to the 2d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 2D node.</param>
    public void MoveY(Node2dScalarCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveY(new Model.Node2dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a quaternion orientation command to the 2d node.
    /// </summary>
    public void Orientation() =>
        this.Orientation(new Node2dOrientationOptions {  });

    /// <summary>
    /// Append a quaternion orientation command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Orientation(Model.CubicBezierEasing CubicBezier) =>
        this.Orientation(new Node2dOrientationOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a quaternion orientation command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Orientation(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Orientation(new Node2dOrientationOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a quaternion orientation command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending orientation quaternion.</param>
    public void Orientation(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector4 End) =>
        this.Orientation(new Node2dOrientationOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a quaternion orientation command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending orientation quaternion.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Orientation(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector4 End, double EndTime) =>
        this.Orientation(new Node2dOrientationOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a quaternion orientation command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending orientation quaternion.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="LockedAxes">The axes locked during quaternion interpolation.</param>
    public void Orientation(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector4 End, double EndTime, List<Model.ChannelAxis> LockedAxes) =>
        this.Orientation(new Node2dOrientationOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, LockedAxes = LockedAxes });

    /// <summary>
    /// Append a quaternion orientation command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending orientation quaternion.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="LockedAxes">The axes locked during quaternion interpolation.</param>
    /// <param name="Start">The starting orientation quaternion.</param>
    public void Orientation(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector4 End, double EndTime, List<Model.ChannelAxis> LockedAxes, Model.Vector4 Start) =>
        this.Orientation(new Node2dOrientationOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, LockedAxes = LockedAxes, Start = Start });

    /// <summary>
    /// Append a quaternion orientation command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending orientation quaternion.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="LockedAxes">The axes locked during quaternion interpolation.</param>
    /// <param name="Start">The starting orientation quaternion.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Orientation(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector4 End, double EndTime, List<Model.ChannelAxis> LockedAxes, Model.Vector4 Start, double StartTime) =>
        this.Orientation(new Node2dOrientationOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, LockedAxes = LockedAxes, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a quaternion orientation command to the 2d node.
    /// </summary>
    /// <param name="options">An orientation command request for a 2D node using quaternion interpolation.</param>
    public void Orientation(Node2dOrientationOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Orientation(new Model.Node2dOrientationRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, options.LockedAxes, BindModel<Model.Object2d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a parameter command to the 2d node.
    /// </summary>
    public void Parameter() =>
        this.Parameter(new Node2dParameterCommandOptions {  });

    /// <summary>
    /// Append a parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Parameter(Model.CubicBezierEasing CubicBezier) =>
        this.Parameter(new Node2dParameterCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Parameter(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Parameter(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    public void Parameter(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.Parameter(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Parameter(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.Parameter(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    public void Parameter(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter) =>
        this.Parameter(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter });

    /// <summary>
    /// Append a parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    public void Parameter(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start) =>
        this.Parameter(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start });

    /// <summary>
    /// Append a parameter command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Parameter(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start, double StartTime) =>
        this.Parameter(new Node2dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a parameter command to the 2d node.
    /// </summary>
    /// <param name="options">A parameter command request for a 2D node.</param>
    public void Parameter(Node2dParameterCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CallParameter(new Model.Node2dParameterCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a rotation command to the 2d node.
    /// </summary>
    public void Rotate() =>
        this.Rotate(new Node2dScalarCommandOptions {  });

    /// <summary>
    /// Append a rotation command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Rotate(Model.CubicBezierEasing CubicBezier) =>
        this.Rotate(new Node2dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a rotation command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Rotate(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Rotate(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a rotation command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void Rotate(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.Rotate(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a rotation command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Rotate(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.Rotate(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a rotation command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void Rotate(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.Rotate(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a rotation command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Rotate(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.Rotate(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a rotation command to the 2d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 2D node.</param>
    public void Rotate(Node2dScalarCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Rotate(new Model.Node2dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a uniform scale command to the 2d node.
    /// </summary>
    public void Scale() =>
        this.Scale(new Node2dScalarCommandOptions {  });

    /// <summary>
    /// Append a uniform scale command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Scale(Model.CubicBezierEasing CubicBezier) =>
        this.Scale(new Node2dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a uniform scale command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Scale(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Scale(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a uniform scale command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void Scale(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.Scale(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a uniform scale command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Scale(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.Scale(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a uniform scale command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void Scale(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.Scale(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a uniform scale command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Scale(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.Scale(new Node2dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a uniform scale command to the 2d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 2D node.</param>
    public void Scale(Node2dScalarCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Scale(new Model.Node2dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a per-axis scale command to the 2d node.
    /// </summary>
    public void ScaleVec() =>
        this.ScaleVec(new Node2dVectorCommandOptions {  });

    /// <summary>
    /// Append a per-axis scale command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void ScaleVec(Model.CubicBezierEasing CubicBezier) =>
        this.ScaleVec(new Node2dVectorCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a per-axis scale command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void ScaleVec(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.ScaleVec(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a per-axis scale command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    public void ScaleVec(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector2 End) =>
        this.ScaleVec(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a per-axis scale command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void ScaleVec(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector2 End, double EndTime) =>
        this.ScaleVec(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a per-axis scale command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    public void ScaleVec(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector2 End, double EndTime, Model.Vector2 Start) =>
        this.ScaleVec(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a per-axis scale command to the 2d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void ScaleVec(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector2 End, double EndTime, Model.Vector2 Start, double StartTime) =>
        this.ScaleVec(new Node2dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a per-axis scale command to the 2d node.
    /// </summary>
    /// <param name="options">A vector command request for a 2D node.</param>
    public void ScaleVec(Node2dVectorCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleVec(new Model.Node2dVectorCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState() =>
        this.SetInitialState(new Object2dConfigureOptions {  });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start channel.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start channel.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start channel.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <param name="Thickness">The line thickness channel.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath, Model.Channel2d Thickness) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the sprite starts additive.</param>
    /// <param name="Anchor">The initial anchor offset.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end channel.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="FlipH">Whether the object starts horizontally flipped.</param>
    /// <param name="FlipV">Whether the object starts vertically flipped.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation in radians.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start channel.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <param name="Thickness">The line thickness channel.</param>
    /// <param name="Vertices">The mesh vertices.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(bool? Additive, Model.Vector2 Anchor, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Model.Channel2d End, bool? Exclude, List<Model.MeshFace> Faces, bool? FlipH, bool? FlipV, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.OsbOrigin? Origin, List<Model.Channel2d> Points, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, Model.Channel2d Start, string TexturePath, Model.Channel2d Thickness, List<Model.Vector2> Vertices) =>
        this.SetInitialState(new Object2dConfigureOptions { Additive = Additive, Anchor = Anchor, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, FlipH = FlipH, FlipV = FlipV, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Origin = Origin, Points = Points, Position = Position, Rotation = Rotation, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness, Vertices = Vertices });

    /// <summary>
    /// Update the 2d node's initial state and return its information.
    /// </summary>
    /// <param name="options">Update a 2D object's initial state and flags.</param>
    /// <returns>Update the 2d node's initial state and return its information.</returns>
    public new Model.Node2dInfo SetInitialState(Object2dConfigureOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).SetInitialState(new Model.Object2dConfigureRequest(options.Additive, options.Anchor, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Points, options.Position, options.Rotation, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices));

    /// <summary>
    /// Set the 2d node's display name.
    /// </summary>
    public void SetName() =>
        this.SetName(new Node2dNameOptions {  });

    /// <summary>
    /// Set the 2d node's display name.
    /// </summary>
    /// <param name="Name">The new display name.</param>
    public void SetName(string Name) =>
        this.SetName(new Node2dNameOptions { Name = Name });

    /// <summary>
    /// Set the 2d node's display name.
    /// </summary>
    /// <param name="options">A node name update request.</param>
    public void SetName(Node2dNameOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).SetName(new Model.Node2dNameRequest(options.Name, BindModel<Model.Object2d>(this.RawValue)));
    }

    /// <summary>
    /// Start a loop command group on the 2d node.
    /// </summary>
    public void StartLoopGroup() =>
        this.StartLoopGroup(new Node2dLoopOptions {  });

    /// <summary>
    /// Start a loop command group on the 2d node.
    /// </summary>
    /// <param name="Count">The number of iterations.</param>
    public void StartLoopGroup(double Count) =>
        this.StartLoopGroup(new Node2dLoopOptions { Count = Count });

    /// <summary>
    /// Start a loop command group on the 2d node.
    /// </summary>
    /// <param name="Count">The number of iterations.</param>
    /// <param name="StartTime">The loop start time in milliseconds.</param>
    public void StartLoopGroup(double Count, double StartTime) =>
        this.StartLoopGroup(new Node2dLoopOptions { Count = Count, StartTime = StartTime });

    /// <summary>
    /// Start a loop command group on the 2d node.
    /// </summary>
    /// <param name="options">A node loop-group start request.</param>
    public void StartLoopGroup(Node2dLoopOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StartLoopGroup(new Model.Node2dLoopRequest(options.Count, BindModel<Model.Object2d>(this.RawValue), options.StartTime));
    }

    /// <summary>
    /// Start a trigger command group on the 2d node.
    /// </summary>
    public void StartTriggerGroup() =>
        this.StartTriggerGroup(new Node2dTriggerOptions {  });

    /// <summary>
    /// Start a trigger command group on the 2d node.
    /// </summary>
    /// <param name="EndTime">The trigger end time in milliseconds.</param>
    public void StartTriggerGroup(double EndTime) =>
        this.StartTriggerGroup(new Node2dTriggerOptions { EndTime = EndTime });

    /// <summary>
    /// Start a trigger command group on the 2d node.
    /// </summary>
    /// <param name="EndTime">The trigger end time in milliseconds.</param>
    /// <param name="Group">The trigger group index.</param>
    public void StartTriggerGroup(double EndTime, int Group) =>
        this.StartTriggerGroup(new Node2dTriggerOptions { EndTime = EndTime, Group = Group });

    /// <summary>
    /// Start a trigger command group on the 2d node.
    /// </summary>
    /// <param name="EndTime">The trigger end time in milliseconds.</param>
    /// <param name="Group">The trigger group index.</param>
    /// <param name="Name">The trigger name.</param>
    public void StartTriggerGroup(double EndTime, int Group, string Name) =>
        this.StartTriggerGroup(new Node2dTriggerOptions { EndTime = EndTime, Group = Group, Name = Name });

    /// <summary>
    /// Start a trigger command group on the 2d node.
    /// </summary>
    /// <param name="EndTime">The trigger end time in milliseconds.</param>
    /// <param name="Group">The trigger group index.</param>
    /// <param name="Name">The trigger name.</param>
    /// <param name="StartTime">The trigger start time in milliseconds.</param>
    public void StartTriggerGroup(double EndTime, int Group, string Name, double StartTime) =>
        this.StartTriggerGroup(new Node2dTriggerOptions { EndTime = EndTime, Group = Group, Name = Name, StartTime = StartTime });

    /// <summary>
    /// Start a trigger command group on the 2d node.
    /// </summary>
    /// <param name="options">A node trigger-group start request.</param>
    public void StartTriggerGroup(Node2dTriggerOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StartTriggerGroup(new Model.Node2dTriggerRequest(options.EndTime, options.Group, options.Name, BindModel<Model.Object2d>(this.RawValue), options.StartTime));
    }

    /// <summary>
    /// Sample the 2d node's transform and object state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d node's transform and object state at a time.</returns>
    public new Model.Node2dState StateAt(double Time) =>
        this.StateAt(new Object2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d node's transform and object state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D node.</param>
    /// <returns>Sample the 2d node's transform and object state at a time.</returns>
    public new Model.Node2dState StateAt(Object2dStateOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object2dStateRequest(BindModel<Model.Node2d>(this.RawValue), options.Time));
}
