#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Node3d` base client.
/// </summary>
public abstract class Node3d : Object3d
{
    private readonly Node3dAPI api;

    /// <summary>
    /// Creates a new abstract `Node3d` base client.
    /// </summary>
    protected Node3d(Configuration configuration, Node3dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Node3d();
    }

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    public void Additive() =>
        this.Additive(new Node3dParameterCommandOptions {  });

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Additive(Model.CubicBezierEasing CubicBezier) =>
        this.Additive(new Node3dParameterCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Additive(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Additive(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    public void Additive(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.Additive(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Additive(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.Additive(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    public void Additive(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter) =>
        this.Additive(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter });

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    public void Additive(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start) =>
        this.Additive(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start });

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Additive(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start, double StartTime) =>
        this.Additive(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    /// <param name="options">A parameter command request for a 3D node.</param>
    public void Additive(Node3dParameterCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Additive(new Model.Node3dParameterCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
    }

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    public void Anchor() =>
        this.Anchor(new Node3dVectorCommandOptions {  });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Anchor(Model.CubicBezierEasing CubicBezier) =>
        this.Anchor(new Node3dVectorCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Anchor(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Anchor(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    public void Anchor(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector3 End) =>
        this.Anchor(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Anchor(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector3 End, double EndTime) =>
        this.Anchor(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    public void Anchor(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector3 End, double EndTime, Model.Vector3 Start) =>
        this.Anchor(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Anchor(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector3 End, double EndTime, Model.Vector3 Start, double StartTime) =>
        this.Anchor(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="options">A vector command request for a 3D node.</param>
    public void Anchor(Node3dVectorCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Anchor(new Model.Node3dVectorCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    public void AnchorX() =>
        this.AnchorX(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void AnchorX(Model.CubicBezierEasing CubicBezier) =>
        this.AnchorX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void AnchorX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.AnchorX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void AnchorX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.AnchorX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void AnchorX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.AnchorX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void AnchorX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.AnchorX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void AnchorX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.AnchorX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void AnchorX(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorX(new Model.Node3dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    public void AnchorY() =>
        this.AnchorY(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void AnchorY(Model.CubicBezierEasing CubicBezier) =>
        this.AnchorY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void AnchorY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.AnchorY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void AnchorY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.AnchorY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void AnchorY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.AnchorY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void AnchorY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.AnchorY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void AnchorY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.AnchorY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void AnchorY(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorY(new Model.Node3dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    public void AnchorZ() =>
        this.AnchorZ(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void AnchorZ(Model.CubicBezierEasing CubicBezier) =>
        this.AnchorZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void AnchorZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.AnchorZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void AnchorZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.AnchorZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void AnchorZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.AnchorZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void AnchorZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.AnchorZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void AnchorZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.AnchorZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void AnchorZ(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorZ(new Model.Node3dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Remove all commands from the 3d node.
    /// </summary>
    /// <returns>Remove all commands from the 3d node.</returns>
    public bool ClearAllCommands() =>
        this.ClearAllCommands(new Node3dClearOptions {  });

    /// <summary>
    /// Remove all commands from the 3d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <returns>Remove all commands from the 3d node.</returns>
    public bool ClearAllCommands(bool? CleanCut) =>
        this.ClearAllCommands(new Node3dClearOptions { CleanCut = CleanCut });

    /// <summary>
    /// Remove all commands from the 3d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="FromTime">The range start in milliseconds.</param>
    /// <returns>Remove all commands from the 3d node.</returns>
    public bool ClearAllCommands(bool? CleanCut, double? FromTime) =>
        this.ClearAllCommands(new Node3dClearOptions { CleanCut = CleanCut, FromTime = FromTime });

    /// <summary>
    /// Remove all commands from the 3d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="FromTime">The range start in milliseconds.</param>
    /// <param name="Kind">The optional command kind to clear.</param>
    /// <returns>Remove all commands from the 3d node.</returns>
    public bool ClearAllCommands(bool? CleanCut, double? FromTime, Model.StoryboardCommandKind? Kind) =>
        this.ClearAllCommands(new Node3dClearOptions { CleanCut = CleanCut, FromTime = FromTime, Kind = Kind });

    /// <summary>
    /// Remove all commands from the 3d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="FromTime">The range start in milliseconds.</param>
    /// <param name="Kind">The optional command kind to clear.</param>
    /// <param name="ToTime">The range end in milliseconds.</param>
    /// <returns>Remove all commands from the 3d node.</returns>
    public bool ClearAllCommands(bool? CleanCut, double? FromTime, Model.StoryboardCommandKind? Kind, double? ToTime) =>
        this.ClearAllCommands(new Node3dClearOptions { CleanCut = CleanCut, FromTime = FromTime, Kind = Kind, ToTime = ToTime });

    /// <summary>
    /// Remove all commands from the 3d node.
    /// </summary>
    /// <param name="options">A 3D node command-clear request.</param>
    /// <returns>Remove all commands from the 3d node.</returns>
    public bool ClearAllCommands(Node3dClearOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ClearAllCommands(new Model.Node3dClearRequest(options.CleanCut, options.FromTime, options.Kind, BindModel<Model.Object3d>(this.RawValue), options.ToTime)).Value;

    /// <summary>
    /// Clear matching commands from the 3d node.
    /// </summary>
    /// <returns>Clear matching commands from the 3d node.</returns>
    public bool ClearCommands() =>
        this.ClearCommands(new Node3dClearOptions {  });

    /// <summary>
    /// Clear matching commands from the 3d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <returns>Clear matching commands from the 3d node.</returns>
    public bool ClearCommands(bool? CleanCut) =>
        this.ClearCommands(new Node3dClearOptions { CleanCut = CleanCut });

    /// <summary>
    /// Clear matching commands from the 3d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="FromTime">The range start in milliseconds.</param>
    /// <returns>Clear matching commands from the 3d node.</returns>
    public bool ClearCommands(bool? CleanCut, double? FromTime) =>
        this.ClearCommands(new Node3dClearOptions { CleanCut = CleanCut, FromTime = FromTime });

    /// <summary>
    /// Clear matching commands from the 3d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="FromTime">The range start in milliseconds.</param>
    /// <param name="Kind">The optional command kind to clear.</param>
    /// <returns>Clear matching commands from the 3d node.</returns>
    public bool ClearCommands(bool? CleanCut, double? FromTime, Model.StoryboardCommandKind? Kind) =>
        this.ClearCommands(new Node3dClearOptions { CleanCut = CleanCut, FromTime = FromTime, Kind = Kind });

    /// <summary>
    /// Clear matching commands from the 3d node.
    /// </summary>
    /// <param name="CleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="FromTime">The range start in milliseconds.</param>
    /// <param name="Kind">The optional command kind to clear.</param>
    /// <param name="ToTime">The range end in milliseconds.</param>
    /// <returns>Clear matching commands from the 3d node.</returns>
    public bool ClearCommands(bool? CleanCut, double? FromTime, Model.StoryboardCommandKind? Kind, double? ToTime) =>
        this.ClearCommands(new Node3dClearOptions { CleanCut = CleanCut, FromTime = FromTime, Kind = Kind, ToTime = ToTime });

    /// <summary>
    /// Clear matching commands from the 3d node.
    /// </summary>
    /// <param name="options">A 3D node command-clear request.</param>
    /// <returns>Clear matching commands from the 3d node.</returns>
    public bool ClearCommands(Node3dClearOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ClearCommands(new Model.Node3dClearRequest(options.CleanCut, options.FromTime, options.Kind, BindModel<Model.Object3d>(this.RawValue), options.ToTime)).Value;

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    public void Command() =>
        this.Command(new Node3dCommandOptions {  });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Command(Model.CubicBezierEasing CubicBezier) =>
        this.Command(new Node3dCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Command(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Command(new Node3dCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The command's end value payload.</param>
    public void Command(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.CommandValue End) =>
        this.Command(new Node3dCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The command's end value payload.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Command(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.CommandValue End, double EndTime) =>
        this.Command(new Node3dCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The command's end value payload.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Kind">The command kind.</param>
    public void Command(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.CommandValue End, double EndTime, Model.StoryboardCommandKind Kind) =>
        this.Command(new Node3dCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Kind = Kind });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The command's end value payload.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Kind">The command kind.</param>
    /// <param name="Parameter">The parameter kind for a parameter command.</param>
    public void Command(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.CommandValue End, double EndTime, Model.StoryboardCommandKind Kind, Model.ParameterType? Parameter) =>
        this.Command(new Node3dCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Kind = Kind, Parameter = Parameter });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The command's end value payload.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Kind">The command kind.</param>
    /// <param name="Parameter">The parameter kind for a parameter command.</param>
    /// <param name="Start">The command's start value payload.</param>
    public void Command(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.CommandValue End, double EndTime, Model.StoryboardCommandKind Kind, Model.ParameterType? Parameter, Model.CommandValue Start) =>
        this.Command(new Node3dCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Kind = Kind, Parameter = Parameter, Start = Start });

    /// <summary>
    /// Append a transform command to the 3d node.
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
        this.Command(new Node3dCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Kind = Kind, Parameter = Parameter, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="options">A 3D node command request.</param>
    public void Command(Node3dCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Command(new Model.Node3dCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, options.Kind, BindModel<Model.Object3d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
    }

    /// <summary>
    /// Return command statistics for the 3d node.
    /// </summary>
    /// <returns>Return command statistics for the 3d node.</returns>
    public Model.SpriteCommandStats CommandStats() => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CommandStats(new Model.Node3dRequest(BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Return the 3d node's commands, loops and triggers.
    /// </summary>
    /// <returns>Return the 3d node's commands, loops and triggers.</returns>
    public Model.SpriteCommandsResult Commands() => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Commands(new Model.Node3dRequest(BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Configure the 3d node's state and flags and return its information.
    /// </summary>
    /// <param name="options">Update a 3D object's initial state and flags.</param>
    /// <returns>Configure the 3d node's state and flags and return its information.</returns>
    public new Model.Node3dInfo Configure(Object3dConfigureOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Object3dConfigureRequest(options.Additive, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.Dimensions, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object3d>(this.RawValue), options.Opacity, options.Orientation, options.Origin, options.Pivot, options.Points, options.Position, options.Rotation, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices, options.ZDepth));

    /// <summary>
    /// Sample the 3d node's dimensions at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's dimensions at a time.</returns>
    public Model.Vector3 DimensionsAt(double Time) =>
        this.DimensionsAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d node's dimensions at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d node's dimensions at a time.</returns>
    public Model.Vector3 DimensionsAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).DimensionsAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Close the most recent loop or trigger command group on the 3d node.
    /// </summary>
    public void EndGroup()
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).EndGroup(new Model.Node3dRequest(BindModel<Model.Object3d>(this.RawValue)));
    }

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    public void FlipH() =>
        this.FlipH(new Node3dParameterCommandOptions {  });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void FlipH(Model.CubicBezierEasing CubicBezier) =>
        this.FlipH(new Node3dParameterCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void FlipH(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.FlipH(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    public void FlipH(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.FlipH(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void FlipH(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.FlipH(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    public void FlipH(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter) =>
        this.FlipH(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    public void FlipH(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start) =>
        this.FlipH(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void FlipH(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start, double StartTime) =>
        this.FlipH(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="options">A parameter command request for a 3D node.</param>
    public void FlipH(Node3dParameterCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FlipH(new Model.Node3dParameterCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    public void FlipV() =>
        this.FlipV(new Node3dParameterCommandOptions {  });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void FlipV(Model.CubicBezierEasing CubicBezier) =>
        this.FlipV(new Node3dParameterCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void FlipV(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.FlipV(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    public void FlipV(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.FlipV(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void FlipV(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.FlipV(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    public void FlipV(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter) =>
        this.FlipV(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    public void FlipV(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start) =>
        this.FlipV(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void FlipV(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start, double StartTime) =>
        this.FlipV(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="options">A parameter command request for a 3D node.</param>
    public void FlipV(Node3dParameterCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FlipV(new Model.Node3dParameterCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
    }

    /// <summary>
    /// Check whether the 3d node's sampled bounds intersect the screen.
    /// </summary>
    /// <param name="Size">The sprite size including depth.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Check whether the 3d node's sampled bounds intersect the screen.</returns>
    public bool InScreenBounds(Model.Vector3 Size, double Time) =>
        this.InScreenBounds(new Node3dBoundsOptions { Size = Size, Time = Time });

    /// <summary>
    /// Check whether the 3d node's sampled bounds intersect the screen.
    /// </summary>
    /// <param name="Size">The sprite size including depth.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Bounds">A custom bounds rectangle.</param>
    /// <returns>Check whether the 3d node's sampled bounds intersect the screen.</returns>
    public bool InScreenBounds(Model.Vector3 Size, double Time, Model.Box2 Bounds) =>
        this.InScreenBounds(new Node3dBoundsOptions { Size = Size, Time = Time, Bounds = Bounds });

    /// <summary>
    /// Check whether the 3d node's sampled bounds intersect the screen.
    /// </summary>
    /// <param name="Size">The sprite size including depth.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Bounds">A custom bounds rectangle.</param>
    /// <param name="OriginOffset">An additional origin offset.</param>
    /// <returns>Check whether the 3d node's sampled bounds intersect the screen.</returns>
    public bool InScreenBounds(Model.Vector3 Size, double Time, Model.Box2 Bounds, Model.Vector2 OriginOffset) =>
        this.InScreenBounds(new Node3dBoundsOptions { Size = Size, Time = Time, Bounds = Bounds, OriginOffset = OriginOffset });

    /// <summary>
    /// Check whether the 3d node's sampled bounds intersect the screen.
    /// </summary>
    /// <param name="options">A node screen-bounds query in 3D.</param>
    /// <returns>Check whether the 3d node's sampled bounds intersect the screen.</returns>
    public bool InScreenBounds(Node3dBoundsOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).InScreenBounds(new Model.Node3dBoundsRequest(options.Bounds, BindModel<Model.Object3d>(this.RawValue), options.OriginOffset, options.Size, options.Time)).Value;

    /// <summary>
    /// Return the 3d node's identity, hierarchy and transform information.
    /// </summary>
    /// <returns>Return the 3d node's identity, hierarchy and transform information.</returns>
    public new Model.Node3dInfo Info() => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object3dRequest(BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    public void Move() =>
        this.Move(new Node3dVectorCommandOptions {  });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Move(Model.CubicBezierEasing CubicBezier) =>
        this.Move(new Node3dVectorCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Move(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Move(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    public void Move(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector3 End) =>
        this.Move(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Move(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector3 End, double EndTime) =>
        this.Move(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    public void Move(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector3 End, double EndTime, Model.Vector3 Start) =>
        this.Move(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Move(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector3 End, double EndTime, Model.Vector3 Start, double StartTime) =>
        this.Move(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="options">A vector command request for a 3D node.</param>
    public void Move(Node3dVectorCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Move(new Model.Node3dVectorCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    public void MoveX() =>
        this.MoveX(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void MoveX(Model.CubicBezierEasing CubicBezier) =>
        this.MoveX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void MoveX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.MoveX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void MoveX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.MoveX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void MoveX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.MoveX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void MoveX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.MoveX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void MoveX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.MoveX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void MoveX(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveX(new Model.Node3dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    public void MoveY() =>
        this.MoveY(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void MoveY(Model.CubicBezierEasing CubicBezier) =>
        this.MoveY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void MoveY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.MoveY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void MoveY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.MoveY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void MoveY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.MoveY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void MoveY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.MoveY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void MoveY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.MoveY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void MoveY(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveY(new Model.Node3dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    public void MoveZ() =>
        this.MoveZ(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void MoveZ(Model.CubicBezierEasing CubicBezier) =>
        this.MoveZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void MoveZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.MoveZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void MoveZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.MoveZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void MoveZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.MoveZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void MoveZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.MoveZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void MoveZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.MoveZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void MoveZ(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveZ(new Model.Node3dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    public void Orientation() =>
        this.Orientation(new Node3dOrientationOptions {  });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Orientation(Model.CubicBezierEasing CubicBezier) =>
        this.Orientation(new Node3dOrientationOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Orientation(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Orientation(new Node3dOrientationOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending orientation quaternion.</param>
    public void Orientation(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector4 End) =>
        this.Orientation(new Node3dOrientationOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending orientation quaternion.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Orientation(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector4 End, double EndTime) =>
        this.Orientation(new Node3dOrientationOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending orientation quaternion.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="LockedAxes">The axes locked during quaternion interpolation.</param>
    public void Orientation(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector4 End, double EndTime, List<Model.ChannelAxis> LockedAxes) =>
        this.Orientation(new Node3dOrientationOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, LockedAxes = LockedAxes });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending orientation quaternion.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="LockedAxes">The axes locked during quaternion interpolation.</param>
    /// <param name="Start">The starting orientation quaternion.</param>
    public void Orientation(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector4 End, double EndTime, List<Model.ChannelAxis> LockedAxes, Model.Vector4 Start) =>
        this.Orientation(new Node3dOrientationOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, LockedAxes = LockedAxes, Start = Start });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending orientation quaternion.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="LockedAxes">The axes locked during quaternion interpolation.</param>
    /// <param name="Start">The starting orientation quaternion.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Orientation(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector4 End, double EndTime, List<Model.ChannelAxis> LockedAxes, Model.Vector4 Start, double StartTime) =>
        this.Orientation(new Node3dOrientationOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, LockedAxes = LockedAxes, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="options">An orientation command request for a 3D node using quaternion interpolation.</param>
    public void Orientation(Node3dOrientationOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Orientation(new Model.Node3dOrientationRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, options.LockedAxes, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    public void Parameter() =>
        this.Parameter(new Node3dParameterCommandOptions {  });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Parameter(Model.CubicBezierEasing CubicBezier) =>
        this.Parameter(new Node3dParameterCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Parameter(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Parameter(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    public void Parameter(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.Parameter(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Parameter(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.Parameter(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    public void Parameter(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter) =>
        this.Parameter(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    public void Parameter(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start) =>
        this.Parameter(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar amount.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Parameter(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, Model.ParameterType? Parameter, double Start, double StartTime) =>
        this.Parameter(new Node3dParameterCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Parameter = Parameter, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="options">A parameter command request for a 3D node.</param>
    public void Parameter(Node3dParameterCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CallParameter(new Model.Node3dParameterCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    public void Rotate() =>
        this.Rotate(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Rotate(Model.CubicBezierEasing CubicBezier) =>
        this.Rotate(new Node3dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Rotate(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Rotate(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void Rotate(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.Rotate(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Rotate(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.Rotate(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void Rotate(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.Rotate(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Rotate(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.Rotate(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void Rotate(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Rotate(new Model.Node3dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    public void RotateX() =>
        this.RotateX(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void RotateX(Model.CubicBezierEasing CubicBezier) =>
        this.RotateX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void RotateX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.RotateX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void RotateX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.RotateX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void RotateX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.RotateX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void RotateX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.RotateX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void RotateX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.RotateX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void RotateX(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateX(new Model.Node3dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    public void RotateY() =>
        this.RotateY(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void RotateY(Model.CubicBezierEasing CubicBezier) =>
        this.RotateY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void RotateY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.RotateY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void RotateY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.RotateY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void RotateY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.RotateY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void RotateY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.RotateY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void RotateY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.RotateY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void RotateY(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateY(new Model.Node3dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    public void RotateZ() =>
        this.RotateZ(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void RotateZ(Model.CubicBezierEasing CubicBezier) =>
        this.RotateZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void RotateZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.RotateZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void RotateZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.RotateZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void RotateZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.RotateZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void RotateZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.RotateZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void RotateZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.RotateZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void RotateZ(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateZ(new Model.Node3dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Sample the 3d node's X rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's X rotation at a time.</returns>
    public double RotationXAt(double Time) =>
        this.RotationXAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d node's X rotation at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d node's X rotation at a time.</returns>
    public double RotationXAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationXAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d node's Y rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's Y rotation at a time.</returns>
    public double RotationYAt(double Time) =>
        this.RotationYAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d node's Y rotation at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d node's Y rotation at a time.</returns>
    public double RotationYAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationYAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d node's Z rotation at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's Z rotation at a time.</returns>
    public double RotationZAt(double Time) =>
        this.RotationZAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d node's Z rotation at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d node's Z rotation at a time.</returns>
    public double RotationZAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotationZAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    public void Scale() =>
        this.Scale(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void Scale(Model.CubicBezierEasing CubicBezier) =>
        this.Scale(new Node3dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void Scale(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.Scale(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void Scale(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.Scale(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Scale(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.Scale(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void Scale(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.Scale(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Scale(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.Scale(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void Scale(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Scale(new Model.Node3dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    public void ScaleVec() =>
        this.ScaleVec(new Node3dVectorCommandOptions {  });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void ScaleVec(Model.CubicBezierEasing CubicBezier) =>
        this.ScaleVec(new Node3dVectorCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void ScaleVec(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.ScaleVec(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    public void ScaleVec(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector3 End) =>
        this.ScaleVec(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void ScaleVec(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector3 End, double EndTime) =>
        this.ScaleVec(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    public void ScaleVec(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector3 End, double EndTime, Model.Vector3 Start) =>
        this.ScaleVec(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending vector value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void ScaleVec(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, Model.Vector3 End, double EndTime, Model.Vector3 Start, double StartTime) =>
        this.ScaleVec(new Node3dVectorCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="options">A vector command request for a 3D node.</param>
    public void ScaleVec(Node3dVectorCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleVec(new Model.Node3dVectorCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    public void ScaleX() =>
        this.ScaleX(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void ScaleX(Model.CubicBezierEasing CubicBezier) =>
        this.ScaleX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void ScaleX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.ScaleX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void ScaleX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.ScaleX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void ScaleX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.ScaleX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void ScaleX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.ScaleX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void ScaleX(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.ScaleX(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void ScaleX(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleX(new Model.Node3dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    public void ScaleY() =>
        this.ScaleY(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void ScaleY(Model.CubicBezierEasing CubicBezier) =>
        this.ScaleY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void ScaleY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.ScaleY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void ScaleY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.ScaleY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void ScaleY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.ScaleY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void ScaleY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.ScaleY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void ScaleY(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.ScaleY(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void ScaleY(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleY(new Model.Node3dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    public void ScaleZ() =>
        this.ScaleZ(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    public void ScaleZ(Model.CubicBezierEasing CubicBezier) =>
        this.ScaleZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    public void ScaleZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing) =>
        this.ScaleZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    public void ScaleZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End) =>
        this.ScaleZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void ScaleZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime) =>
        this.ScaleZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void ScaleZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start) =>
        this.ScaleZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="CubicBezier">An optional cubic-bezier easing.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="End">The ending scalar value.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void ScaleZ(Model.CubicBezierEasing CubicBezier, Model.Easing Easing, double End, double EndTime, double Start, double StartTime) =>
        this.ScaleZ(new Node3dScalarCommandOptions { CubicBezier = CubicBezier, Easing = Easing, End = End, EndTime = EndTime, Start = Start, StartTime = StartTime });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void ScaleZ(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleZ(new Model.Node3dScalarCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState() =>
        this.SetInitialState(new Object3dConfigureOptions {  });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <param name="RotationZ">The independent Z rotation.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <param name="RotationZ">The independent Z rotation.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <param name="RotationZ">The independent Z rotation.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start keyframes.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <param name="RotationZ">The independent Z rotation.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start keyframes.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start, string TexturePath) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start, TexturePath = TexturePath });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <param name="RotationZ">The independent Z rotation.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start keyframes.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <param name="Thickness">The line thickness keyframes.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start, string TexturePath, List<Model.Keyframe1> Thickness) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <param name="RotationZ">The independent Z rotation.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start keyframes.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <param name="Thickness">The line thickness keyframes.</param>
    /// <param name="Vertices">The mesh vertices.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start, string TexturePath, List<Model.Keyframe1> Thickness, List<Model.Vector3> Vertices) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness, Vertices = Vertices });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="Additive">Whether the object starts additive.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Color">The initial tint color.</param>
    /// <param name="CommandSplitThreshold">The command split threshold for `.osb` export.</param>
    /// <param name="Dimensions">The object dimensions.</param>
    /// <param name="DofDisabled">Whether depth-of-field processing is disabled.</param>
    /// <param name="DofLevel">The active depth-of-field level.</param>
    /// <param name="End">The line end keyframes.</param>
    /// <param name="Exclude">Whether the object is excluded from output.</param>
    /// <param name="Faces">The mesh faces.</param>
    /// <param name="Layer">The osu! layer assignment.</param>
    /// <param name="LodDisabled">Whether level-of-detail processing is disabled.</param>
    /// <param name="LodLevel">The active level-of-detail level.</param>
    /// <param name="Materials">Material name to sprite path.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Opacity">The initial opacity in `0..=1`.</param>
    /// <param name="Orientation">The orientation quaternion.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <param name="Pivot">The local pivot.</param>
    /// <param name="Points">The triangle point channels.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Rotation">The initial rotation.</param>
    /// <param name="RotationX">The independent X rotation.</param>
    /// <param name="RotationY">The independent Y rotation.</param>
    /// <param name="RotationZ">The independent Z rotation.</param>
    /// <param name="Scale">The initial scale.</param>
    /// <param name="Start">The line start keyframes.</param>
    /// <param name="TexturePath">The texture path.</param>
    /// <param name="Thickness">The line thickness keyframes.</param>
    /// <param name="Vertices">The mesh vertices.</param>
    /// <param name="ZDepth">The painter's-algorithm depth.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(bool? Additive, List<double> BitmapSize, Model.Color4 Color, double? CommandSplitThreshold, Model.Vector3 Dimensions, bool? DofDisabled, int? DofLevel, List<Model.Keyframe3> End, bool? Exclude, List<Model.MeshFace> Faces, Model.OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Model.Vector4 Orientation, int? Origin, Model.Vector3 Pivot, List<List<Model.Keyframe3>> Points, Model.Vector3 Position, Model.Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Model.Vector3 Scale, List<Model.Keyframe3> Start, string TexturePath, List<Model.Keyframe1> Thickness, List<Model.Vector3> Vertices, double? ZDepth) =>
        this.SetInitialState(new Object3dConfigureOptions { Additive = Additive, BitmapSize = BitmapSize, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Dimensions = Dimensions, DofDisabled = DofDisabled, DofLevel = DofLevel, End = End, Exclude = Exclude, Faces = Faces, Layer = Layer, LodDisabled = LodDisabled, LodLevel = LodLevel, Materials = Materials, Name = Name, Opacity = Opacity, Orientation = Orientation, Origin = Origin, Pivot = Pivot, Points = Points, Position = Position, Rotation = Rotation, RotationX = RotationX, RotationY = RotationY, RotationZ = RotationZ, Scale = Scale, Start = Start, TexturePath = TexturePath, Thickness = Thickness, Vertices = Vertices, ZDepth = ZDepth });

    /// <summary>
    /// Update the 3d node's initial state and return its information.
    /// </summary>
    /// <param name="options">Update a 3D object's initial state and flags.</param>
    /// <returns>Update the 3d node's initial state and return its information.</returns>
    public new Model.Node3dInfo SetInitialState(Object3dConfigureOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).SetInitialState(new Model.Object3dConfigureRequest(options.Additive, options.BitmapSize, options.Color, options.CommandSplitThreshold, options.Dimensions, options.DofDisabled, options.DofLevel, options.End, options.Exclude, options.Faces, options.Layer, options.LodDisabled, options.LodLevel, options.Materials, options.Name, BindModel<Model.Object3d>(this.RawValue), options.Opacity, options.Orientation, options.Origin, options.Pivot, options.Points, options.Position, options.Rotation, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.Start, options.TexturePath, options.Thickness, options.Vertices, options.ZDepth));

    /// <summary>
    /// Set the 3d node's display name.
    /// </summary>
    public void SetName() =>
        this.SetName(new Node3dNameOptions {  });

    /// <summary>
    /// Set the 3d node's display name.
    /// </summary>
    /// <param name="Name">The new display name.</param>
    public void SetName(string Name) =>
        this.SetName(new Node3dNameOptions { Name = Name });

    /// <summary>
    /// Set the 3d node's display name.
    /// </summary>
    /// <param name="options">A 3D node name update request.</param>
    public void SetName(Node3dNameOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).SetName(new Model.Node3dNameRequest(options.Name, BindModel<Model.Object3d>(this.RawValue)));
    }

    /// <summary>
    /// Start a loop command group on the 3d node.
    /// </summary>
    public void StartLoopGroup() =>
        this.StartLoopGroup(new Node3dLoopOptions {  });

    /// <summary>
    /// Start a loop command group on the 3d node.
    /// </summary>
    /// <param name="Count">The number of iterations.</param>
    public void StartLoopGroup(double Count) =>
        this.StartLoopGroup(new Node3dLoopOptions { Count = Count });

    /// <summary>
    /// Start a loop command group on the 3d node.
    /// </summary>
    /// <param name="Count">The number of iterations.</param>
    /// <param name="StartTime">The loop start time in milliseconds.</param>
    public void StartLoopGroup(double Count, double StartTime) =>
        this.StartLoopGroup(new Node3dLoopOptions { Count = Count, StartTime = StartTime });

    /// <summary>
    /// Start a loop command group on the 3d node.
    /// </summary>
    /// <param name="options">A 3D node loop-group start request.</param>
    public void StartLoopGroup(Node3dLoopOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StartLoopGroup(new Model.Node3dLoopRequest(options.Count, BindModel<Model.Object3d>(this.RawValue), options.StartTime));
    }

    /// <summary>
    /// Start a trigger command group on the 3d node.
    /// </summary>
    public void StartTriggerGroup() =>
        this.StartTriggerGroup(new Node3dTriggerOptions {  });

    /// <summary>
    /// Start a trigger command group on the 3d node.
    /// </summary>
    /// <param name="EndTime">The trigger end time in milliseconds.</param>
    public void StartTriggerGroup(double EndTime) =>
        this.StartTriggerGroup(new Node3dTriggerOptions { EndTime = EndTime });

    /// <summary>
    /// Start a trigger command group on the 3d node.
    /// </summary>
    /// <param name="EndTime">The trigger end time in milliseconds.</param>
    /// <param name="Group">The trigger group index.</param>
    public void StartTriggerGroup(double EndTime, int Group) =>
        this.StartTriggerGroup(new Node3dTriggerOptions { EndTime = EndTime, Group = Group });

    /// <summary>
    /// Start a trigger command group on the 3d node.
    /// </summary>
    /// <param name="EndTime">The trigger end time in milliseconds.</param>
    /// <param name="Group">The trigger group index.</param>
    /// <param name="Name">The trigger name.</param>
    public void StartTriggerGroup(double EndTime, int Group, string Name) =>
        this.StartTriggerGroup(new Node3dTriggerOptions { EndTime = EndTime, Group = Group, Name = Name });

    /// <summary>
    /// Start a trigger command group on the 3d node.
    /// </summary>
    /// <param name="EndTime">The trigger end time in milliseconds.</param>
    /// <param name="Group">The trigger group index.</param>
    /// <param name="Name">The trigger name.</param>
    /// <param name="StartTime">The trigger start time in milliseconds.</param>
    public void StartTriggerGroup(double EndTime, int Group, string Name, double StartTime) =>
        this.StartTriggerGroup(new Node3dTriggerOptions { EndTime = EndTime, Group = Group, Name = Name, StartTime = StartTime });

    /// <summary>
    /// Start a trigger command group on the 3d node.
    /// </summary>
    /// <param name="options">A 3D node trigger-group start request.</param>
    public void StartTriggerGroup(Node3dTriggerOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StartTriggerGroup(new Model.Node3dTriggerRequest(options.EndTime, options.Group, options.Name, BindModel<Model.Object3d>(this.RawValue), options.StartTime));
    }

    /// <summary>
    /// Sample the 3d node's transform and object state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's transform and object state at a time.</returns>
    public new Model.Node3dState StateAt(double Time) =>
        this.StateAt(new Object3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d node's transform and object state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>Sample the 3d node's transform and object state at a time.</returns>
    public new Model.Node3dState StateAt(Object3dStateOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object3dStateRequest(BindModel<Model.Node3d>(this.RawValue), options.Time));

    /// <summary>
    /// Sample the 3d node's world dimensions at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's world dimensions at a time.</returns>
    public Model.Vector3 WorldDimensionsAt(double Time) =>
        this.WorldDimensionsAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d node's world dimensions at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d node's world dimensions at a time.</returns>
    public Model.Vector3 WorldDimensionsAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldDimensionsAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d node's world depth at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's world depth at a time.</returns>
    public double WorldZDepthAt(double Time) =>
        this.WorldZDepthAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d node's world depth at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d node's world depth at a time.</returns>
    public double WorldZDepthAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldZDepthAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Sample the 3d node's local depth at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's local depth at a time.</returns>
    public double ZDepthAt(double Time) =>
        this.ZDepthAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d node's local depth at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d node's local depth at a time.</returns>
    public double ZDepthAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ZDepthAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time)).Value;
}
