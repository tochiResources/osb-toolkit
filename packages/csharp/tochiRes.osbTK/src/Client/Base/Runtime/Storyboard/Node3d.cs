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
    /// <param name="Easing">The easing function.</param>
    public void Additive(Model.EasingValue Easing) =>
        this.Additive(new Node3dParameterCommandOptions { Easing = Easing });

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Additive(Model.EasingValue Easing, double StartTime) =>
        this.Additive(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Additive(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.Additive(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    public void Additive(Model.EasingValue Easing, double StartTime, double EndTime, Model.ParameterType? Parameter) =>
        this.Additive(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Parameter = Parameter });

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    public void Additive(Model.EasingValue Easing, double StartTime, double EndTime, Model.ParameterType? Parameter, double Start) =>
        this.Additive(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Parameter = Parameter, Start = Start });

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    /// <param name="End">The ending scalar amount.</param>
    public void Additive(Model.EasingValue Easing, double StartTime, double EndTime, Model.ParameterType? Parameter, double Start, double End) =>
        this.Additive(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Parameter = Parameter, Start = Start, End = End });

    /// <summary>
    /// Append an additive-blend parameter command to the 3d node.
    /// </summary>
    /// <param name="options">A parameter command request for a 3D node.</param>
    public void Additive(Node3dParameterCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Additive(new Model.Node3dParameterCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
    }

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    public void Anchor() =>
        this.Anchor(new Node3dVectorCommandOptions {  });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void Anchor(Model.EasingValue Easing) =>
        this.Anchor(new Node3dVectorCommandOptions { Easing = Easing });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Anchor(Model.EasingValue Easing, double StartTime) =>
        this.Anchor(new Node3dVectorCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Anchor(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.Anchor(new Node3dVectorCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    public void Anchor(Model.EasingValue Easing, double StartTime, double EndTime, Model.Vector3 Start) =>
        this.Anchor(new Node3dVectorCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    /// <param name="End">The ending vector value.</param>
    public void Anchor(Model.EasingValue Easing, double StartTime, double EndTime, Model.Vector3 Start, Model.Vector3 End) =>
        this.Anchor(new Node3dVectorCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="options">A vector command request for a 3D node.</param>
    public void Anchor(Node3dVectorCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Anchor(new Model.Node3dVectorCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    public void AnchorX() =>
        this.AnchorX(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void AnchorX(Model.EasingValue Easing) =>
        this.AnchorX(new Node3dScalarCommandOptions { Easing = Easing });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void AnchorX(Model.EasingValue Easing, double StartTime) =>
        this.AnchorX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void AnchorX(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.AnchorX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void AnchorX(Model.EasingValue Easing, double StartTime, double EndTime, double Start) =>
        this.AnchorX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="End">The ending scalar value.</param>
    public void AnchorX(Model.EasingValue Easing, double StartTime, double EndTime, double Start, double End) =>
        this.AnchorX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void AnchorX(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorX(new Model.Node3dScalarCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    public void AnchorY() =>
        this.AnchorY(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void AnchorY(Model.EasingValue Easing) =>
        this.AnchorY(new Node3dScalarCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void AnchorY(Model.EasingValue Easing, double StartTime) =>
        this.AnchorY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void AnchorY(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.AnchorY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void AnchorY(Model.EasingValue Easing, double StartTime, double EndTime, double Start) =>
        this.AnchorY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="End">The ending scalar value.</param>
    public void AnchorY(Model.EasingValue Easing, double StartTime, double EndTime, double Start, double End) =>
        this.AnchorY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void AnchorY(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorY(new Model.Node3dScalarCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    public void AnchorZ() =>
        this.AnchorZ(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void AnchorZ(Model.EasingValue Easing) =>
        this.AnchorZ(new Node3dScalarCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void AnchorZ(Model.EasingValue Easing, double StartTime) =>
        this.AnchorZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void AnchorZ(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.AnchorZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void AnchorZ(Model.EasingValue Easing, double StartTime, double EndTime, double Start) =>
        this.AnchorZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="End">The ending scalar value.</param>
    public void AnchorZ(Model.EasingValue Easing, double StartTime, double EndTime, double Start, double End) =>
        this.AnchorZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void AnchorZ(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorZ(new Model.Node3dScalarCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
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
    /// <param name="Easing">The easing function.</param>
    public void Command(Model.EasingValue Easing) =>
        this.Command(new Node3dCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Command(Model.EasingValue Easing, double StartTime) =>
        this.Command(new Node3dCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Command(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.Command(new Node3dCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The command's start value payload.</param>
    public void Command(Model.EasingValue Easing, double StartTime, double EndTime, Model.CommandValue Start) =>
        this.Command(new Node3dCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The command's start value payload.</param>
    /// <param name="End">The command's end value payload.</param>
    public void Command(Model.EasingValue Easing, double StartTime, double EndTime, Model.CommandValue Start, Model.CommandValue End) =>
        this.Command(new Node3dCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The command's start value payload.</param>
    /// <param name="End">The command's end value payload.</param>
    /// <param name="Parameter">The parameter kind for a parameter command.</param>
    public void Command(Model.EasingValue Easing, double StartTime, double EndTime, Model.CommandValue Start, Model.CommandValue End, Model.ParameterType? Parameter) =>
        this.Command(new Node3dCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End, Parameter = Parameter });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The command's start value payload.</param>
    /// <param name="End">The command's end value payload.</param>
    /// <param name="Parameter">The parameter kind for a parameter command.</param>
    /// <param name="Kind">The command kind.</param>
    public void Command(Model.EasingValue Easing, double StartTime, double EndTime, Model.CommandValue Start, Model.CommandValue End, Model.ParameterType? Parameter, Model.StoryboardCommandKind Kind) =>
        this.Command(new Node3dCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End, Parameter = Parameter, Kind = Kind });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="options">A 3D node command request.</param>
    public void Command(Node3dCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Command(new Model.Node3dCommandRequest(options.Easing, options.End, options.EndTime, options.Kind, BindModel<Model.Object3d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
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
    /// <param name="options">Update a 3D node's state and flags.</param>
    /// <returns>Configure the 3d node's state and flags and return its information.</returns>
    public Model.Node3dInfo Configure(Node3dConfigureOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Node3dConfigureRequest(options.CommandSplitThreshold, options.Dimensions, options.DofDisabled, options.DofLevel, options.Exclude, options.Layer, options.LodDisabled, options.LodLevel, options.Name, BindModel<Model.Object3d>(this.RawValue), options.Opacity, options.Orientation, options.Origin, options.Pivot, options.Position, options.Rotation, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.SortIndex, options.Sorter, options.TexturePath, options.ZDepth));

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
    /// <param name="Easing">The easing function.</param>
    public void FlipH(Model.EasingValue Easing) =>
        this.FlipH(new Node3dParameterCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void FlipH(Model.EasingValue Easing, double StartTime) =>
        this.FlipH(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void FlipH(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.FlipH(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    public void FlipH(Model.EasingValue Easing, double StartTime, double EndTime, Model.ParameterType? Parameter) =>
        this.FlipH(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Parameter = Parameter });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    public void FlipH(Model.EasingValue Easing, double StartTime, double EndTime, Model.ParameterType? Parameter, double Start) =>
        this.FlipH(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Parameter = Parameter, Start = Start });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    /// <param name="End">The ending scalar amount.</param>
    public void FlipH(Model.EasingValue Easing, double StartTime, double EndTime, Model.ParameterType? Parameter, double Start, double End) =>
        this.FlipH(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Parameter = Parameter, Start = Start, End = End });

    /// <summary>
    /// Append a horizontal-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="options">A parameter command request for a 3D node.</param>
    public void FlipH(Node3dParameterCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FlipH(new Model.Node3dParameterCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    public void FlipV() =>
        this.FlipV(new Node3dParameterCommandOptions {  });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void FlipV(Model.EasingValue Easing) =>
        this.FlipV(new Node3dParameterCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void FlipV(Model.EasingValue Easing, double StartTime) =>
        this.FlipV(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void FlipV(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.FlipV(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    public void FlipV(Model.EasingValue Easing, double StartTime, double EndTime, Model.ParameterType? Parameter) =>
        this.FlipV(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Parameter = Parameter });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    public void FlipV(Model.EasingValue Easing, double StartTime, double EndTime, Model.ParameterType? Parameter, double Start) =>
        this.FlipV(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Parameter = Parameter, Start = Start });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    /// <param name="End">The ending scalar amount.</param>
    public void FlipV(Model.EasingValue Easing, double StartTime, double EndTime, Model.ParameterType? Parameter, double Start, double End) =>
        this.FlipV(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Parameter = Parameter, Start = Start, End = End });

    /// <summary>
    /// Append a vertical-flip parameter command to the 3d node.
    /// </summary>
    /// <param name="options">A parameter command request for a 3D node.</param>
    public void FlipV(Node3dParameterCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FlipV(new Model.Node3dParameterCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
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
    /// <param name="Easing">The easing function.</param>
    public void Move(Model.EasingValue Easing) =>
        this.Move(new Node3dVectorCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Move(Model.EasingValue Easing, double StartTime) =>
        this.Move(new Node3dVectorCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Move(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.Move(new Node3dVectorCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    public void Move(Model.EasingValue Easing, double StartTime, double EndTime, Model.Vector3 Start) =>
        this.Move(new Node3dVectorCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    /// <param name="End">The ending vector value.</param>
    public void Move(Model.EasingValue Easing, double StartTime, double EndTime, Model.Vector3 Start, Model.Vector3 End) =>
        this.Move(new Node3dVectorCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="options">A vector command request for a 3D node.</param>
    public void Move(Node3dVectorCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Move(new Model.Node3dVectorCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    public void MoveX() =>
        this.MoveX(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void MoveX(Model.EasingValue Easing) =>
        this.MoveX(new Node3dScalarCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void MoveX(Model.EasingValue Easing, double StartTime) =>
        this.MoveX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void MoveX(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.MoveX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void MoveX(Model.EasingValue Easing, double StartTime, double EndTime, double Start) =>
        this.MoveX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="End">The ending scalar value.</param>
    public void MoveX(Model.EasingValue Easing, double StartTime, double EndTime, double Start, double End) =>
        this.MoveX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void MoveX(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveX(new Model.Node3dScalarCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    public void MoveY() =>
        this.MoveY(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void MoveY(Model.EasingValue Easing) =>
        this.MoveY(new Node3dScalarCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void MoveY(Model.EasingValue Easing, double StartTime) =>
        this.MoveY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void MoveY(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.MoveY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void MoveY(Model.EasingValue Easing, double StartTime, double EndTime, double Start) =>
        this.MoveY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="End">The ending scalar value.</param>
    public void MoveY(Model.EasingValue Easing, double StartTime, double EndTime, double Start, double End) =>
        this.MoveY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void MoveY(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveY(new Model.Node3dScalarCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    public void MoveZ() =>
        this.MoveZ(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void MoveZ(Model.EasingValue Easing) =>
        this.MoveZ(new Node3dScalarCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void MoveZ(Model.EasingValue Easing, double StartTime) =>
        this.MoveZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void MoveZ(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.MoveZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void MoveZ(Model.EasingValue Easing, double StartTime, double EndTime, double Start) =>
        this.MoveZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="End">The ending scalar value.</param>
    public void MoveZ(Model.EasingValue Easing, double StartTime, double EndTime, double Start, double End) =>
        this.MoveZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void MoveZ(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveZ(new Model.Node3dScalarCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    public void Orientation() =>
        this.Orientation(new Node3dOrientationOptions {  });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void Orientation(Model.EasingValue Easing) =>
        this.Orientation(new Node3dOrientationOptions { Easing = Easing });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Orientation(Model.EasingValue Easing, double StartTime) =>
        this.Orientation(new Node3dOrientationOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Orientation(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.Orientation(new Node3dOrientationOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting orientation quaternion.</param>
    public void Orientation(Model.EasingValue Easing, double StartTime, double EndTime, Model.Vector4 Start) =>
        this.Orientation(new Node3dOrientationOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting orientation quaternion.</param>
    /// <param name="End">The ending orientation quaternion.</param>
    public void Orientation(Model.EasingValue Easing, double StartTime, double EndTime, Model.Vector4 Start, Model.Vector4 End) =>
        this.Orientation(new Node3dOrientationOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting orientation quaternion.</param>
    /// <param name="End">The ending orientation quaternion.</param>
    /// <param name="LockedAxes">The axes locked during quaternion interpolation.</param>
    public void Orientation(Model.EasingValue Easing, double StartTime, double EndTime, Model.Vector4 Start, Model.Vector4 End, List<Model.ChannelAxis> LockedAxes) =>
        this.Orientation(new Node3dOrientationOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End, LockedAxes = LockedAxes });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="options">An orientation command request for a 3D node using quaternion interpolation.</param>
    public void Orientation(Node3dOrientationOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Orientation(new Model.Node3dOrientationRequest(options.Easing, options.End, options.EndTime, options.LockedAxes, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Sample the 3d node's orientation quaternion at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's orientation quaternion at a time.</returns>
    public Model.Vector4 OrientationAt(double Time) =>
        this.OrientationAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Sample the 3d node's orientation quaternion at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d node's orientation quaternion at a time.</returns>
    public Model.Vector4 OrientationAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OrientationAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    public void Parameter() =>
        this.Parameter(new Node3dParameterCommandOptions {  });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void Parameter(Model.EasingValue Easing) =>
        this.Parameter(new Node3dParameterCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Parameter(Model.EasingValue Easing, double StartTime) =>
        this.Parameter(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Parameter(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.Parameter(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    public void Parameter(Model.EasingValue Easing, double StartTime, double EndTime, Model.ParameterType? Parameter) =>
        this.Parameter(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Parameter = Parameter });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    public void Parameter(Model.EasingValue Easing, double StartTime, double EndTime, Model.ParameterType? Parameter, double Start) =>
        this.Parameter(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Parameter = Parameter, Start = Start });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Parameter">The parameter kind.</param>
    /// <param name="Start">The starting scalar amount.</param>
    /// <param name="End">The ending scalar amount.</param>
    public void Parameter(Model.EasingValue Easing, double StartTime, double EndTime, Model.ParameterType? Parameter, double Start, double End) =>
        this.Parameter(new Node3dParameterCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Parameter = Parameter, Start = Start, End = End });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="options">A parameter command request for a 3D node.</param>
    public void Parameter(Node3dParameterCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CallParameter(new Model.Node3dParameterCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Parameter, options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    public void Rotate() =>
        this.Rotate(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void Rotate(Model.EasingValue Easing) =>
        this.Rotate(new Node3dScalarCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Rotate(Model.EasingValue Easing, double StartTime) =>
        this.Rotate(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Rotate(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.Rotate(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void Rotate(Model.EasingValue Easing, double StartTime, double EndTime, double Start) =>
        this.Rotate(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="End">The ending scalar value.</param>
    public void Rotate(Model.EasingValue Easing, double StartTime, double EndTime, double Start, double End) =>
        this.Rotate(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void Rotate(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Rotate(new Model.Node3dScalarCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    public void RotateX() =>
        this.RotateX(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void RotateX(Model.EasingValue Easing) =>
        this.RotateX(new Node3dScalarCommandOptions { Easing = Easing });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void RotateX(Model.EasingValue Easing, double StartTime) =>
        this.RotateX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void RotateX(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.RotateX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void RotateX(Model.EasingValue Easing, double StartTime, double EndTime, double Start) =>
        this.RotateX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="End">The ending scalar value.</param>
    public void RotateX(Model.EasingValue Easing, double StartTime, double EndTime, double Start, double End) =>
        this.RotateX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void RotateX(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateX(new Model.Node3dScalarCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    public void RotateY() =>
        this.RotateY(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void RotateY(Model.EasingValue Easing) =>
        this.RotateY(new Node3dScalarCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void RotateY(Model.EasingValue Easing, double StartTime) =>
        this.RotateY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void RotateY(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.RotateY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void RotateY(Model.EasingValue Easing, double StartTime, double EndTime, double Start) =>
        this.RotateY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="End">The ending scalar value.</param>
    public void RotateY(Model.EasingValue Easing, double StartTime, double EndTime, double Start, double End) =>
        this.RotateY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void RotateY(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateY(new Model.Node3dScalarCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    public void RotateZ() =>
        this.RotateZ(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void RotateZ(Model.EasingValue Easing) =>
        this.RotateZ(new Node3dScalarCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void RotateZ(Model.EasingValue Easing, double StartTime) =>
        this.RotateZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void RotateZ(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.RotateZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void RotateZ(Model.EasingValue Easing, double StartTime, double EndTime, double Start) =>
        this.RotateZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="End">The ending scalar value.</param>
    public void RotateZ(Model.EasingValue Easing, double StartTime, double EndTime, double Start, double End) =>
        this.RotateZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void RotateZ(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateZ(new Model.Node3dScalarCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    public void Scale() =>
        this.Scale(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void Scale(Model.EasingValue Easing) =>
        this.Scale(new Node3dScalarCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Scale(Model.EasingValue Easing, double StartTime) =>
        this.Scale(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Scale(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.Scale(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void Scale(Model.EasingValue Easing, double StartTime, double EndTime, double Start) =>
        this.Scale(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="End">The ending scalar value.</param>
    public void Scale(Model.EasingValue Easing, double StartTime, double EndTime, double Start, double End) =>
        this.Scale(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void Scale(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Scale(new Model.Node3dScalarCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    public void ScaleVec() =>
        this.ScaleVec(new Node3dVectorCommandOptions {  });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void ScaleVec(Model.EasingValue Easing) =>
        this.ScaleVec(new Node3dVectorCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void ScaleVec(Model.EasingValue Easing, double StartTime) =>
        this.ScaleVec(new Node3dVectorCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void ScaleVec(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.ScaleVec(new Node3dVectorCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    public void ScaleVec(Model.EasingValue Easing, double StartTime, double EndTime, Model.Vector3 Start) =>
        this.ScaleVec(new Node3dVectorCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting vector value.</param>
    /// <param name="End">The ending vector value.</param>
    public void ScaleVec(Model.EasingValue Easing, double StartTime, double EndTime, Model.Vector3 Start, Model.Vector3 End) =>
        this.ScaleVec(new Node3dVectorCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="options">A vector command request for a 3D node.</param>
    public void ScaleVec(Node3dVectorCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleVec(new Model.Node3dVectorCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    public void ScaleX() =>
        this.ScaleX(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void ScaleX(Model.EasingValue Easing) =>
        this.ScaleX(new Node3dScalarCommandOptions { Easing = Easing });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void ScaleX(Model.EasingValue Easing, double StartTime) =>
        this.ScaleX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void ScaleX(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.ScaleX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void ScaleX(Model.EasingValue Easing, double StartTime, double EndTime, double Start) =>
        this.ScaleX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="End">The ending scalar value.</param>
    public void ScaleX(Model.EasingValue Easing, double StartTime, double EndTime, double Start, double End) =>
        this.ScaleX(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void ScaleX(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleX(new Model.Node3dScalarCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    public void ScaleY() =>
        this.ScaleY(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void ScaleY(Model.EasingValue Easing) =>
        this.ScaleY(new Node3dScalarCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void ScaleY(Model.EasingValue Easing, double StartTime) =>
        this.ScaleY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void ScaleY(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.ScaleY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void ScaleY(Model.EasingValue Easing, double StartTime, double EndTime, double Start) =>
        this.ScaleY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="End">The ending scalar value.</param>
    public void ScaleY(Model.EasingValue Easing, double StartTime, double EndTime, double Start, double End) =>
        this.ScaleY(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void ScaleY(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleY(new Model.Node3dScalarCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    public void ScaleZ() =>
        this.ScaleZ(new Node3dScalarCommandOptions {  });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    public void ScaleZ(Model.EasingValue Easing) =>
        this.ScaleZ(new Node3dScalarCommandOptions { Easing = Easing });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void ScaleZ(Model.EasingValue Easing, double StartTime) =>
        this.ScaleZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void ScaleZ(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.ScaleZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    public void ScaleZ(Model.EasingValue Easing, double StartTime, double EndTime, double Start) =>
        this.ScaleZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Start">The starting scalar value.</param>
    /// <param name="End">The ending scalar value.</param>
    public void ScaleZ(Model.EasingValue Easing, double StartTime, double EndTime, double Start, double End) =>
        this.ScaleZ(new Node3dScalarCommandOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Start = Start, End = End });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void ScaleZ(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleZ(new Model.Node3dScalarCommandRequest(options.Easing, options.End, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.Start, options.StartTime));
    }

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
