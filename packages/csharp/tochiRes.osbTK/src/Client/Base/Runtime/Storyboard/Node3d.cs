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
    /// Toggle additive blending on to the 3d node.
    /// </summary>
    /// <param name="time">The time the toggle starts in milliseconds.</param>
    public void Additive(double time) =>
        this.Additive(new Node3dToggleCommandOptions { StartTime = time, EndTime = time });

    /// <summary>
    /// Toggle additive blending on to the 3d node.
    /// </summary>
    /// <param name="startTime">The time the toggle starts in milliseconds.</param>
    /// <param name="endTime">The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.</param>
    public void Additive(double startTime, double endTime) =>
        this.Additive(new Node3dToggleCommandOptions { StartTime = startTime, EndTime = endTime });

    /// <summary>
    /// Toggle additive blending on to the 3d node.
    /// </summary>
    /// <param name="options">A toggle command request (additive, flipH, flipV) for a 3D node.</param>
    public void Additive(Node3dToggleCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Additive(new Model.Node3dToggleCommandRequest(endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.</returns>
    public double AdditiveEasingAt(double time) =>
        this.AdditiveEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.</returns>
    public double AdditiveEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AdditiveEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="anchor">The starting vector value.</param>
    public void Anchor(double time, Model.Vector3 anchor) =>
        this.Anchor(new Node3dVectorCommandOptions { StartTime = time, EndTime = time, Start = anchor, End = anchor });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startAnchor">The starting vector value.</param>
    /// <param name="endAnchor">The ending vector value.</param>
    public void Anchor(double startTime, double endTime, Model.Vector3 startAnchor, Model.Vector3 endAnchor) =>
        this.Anchor(new Node3dVectorCommandOptions { StartTime = startTime, EndTime = endTime, Start = startAnchor, End = endAnchor });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startAnchor">The starting vector value.</param>
    /// <param name="endAnchor">The ending vector value.</param>
    public void Anchor(Model.EasingValue easing, double startTime, double endTime, Model.Vector3 startAnchor, Model.Vector3 endAnchor) =>
        this.Anchor(new Node3dVectorCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startAnchor, End = endAnchor });

    /// <summary>
    /// Append an anchor command to the 3d node.
    /// </summary>
    /// <param name="options">A vector command request for a 3D node.</param>
    public void Anchor(Node3dVectorCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Anchor(new Model.Node3dVectorCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.</returns>
    public double AnchorEasingAt(double time) =>
        this.AnchorEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.</returns>
    public double AnchorEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="anchorX">The starting scalar value.</param>
    public void AnchorX(double time, double anchorX) =>
        this.AnchorX(new Node3dScalarCommandOptions { StartTime = time, EndTime = time, Start = anchorX, End = anchorX });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startAnchorX">The starting scalar value.</param>
    /// <param name="endAnchorX">The ending scalar value.</param>
    public void AnchorX(double startTime, double endTime, double startAnchorX, double endAnchorX) =>
        this.AnchorX(new Node3dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startAnchorX, End = endAnchorX });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startAnchorX">The starting scalar value.</param>
    /// <param name="endAnchorX">The ending scalar value.</param>
    public void AnchorX(Model.EasingValue easing, double startTime, double endTime, double startAnchorX, double endAnchorX) =>
        this.AnchorX(new Node3dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startAnchorX, End = endAnchorX });

    /// <summary>
    /// Append an X-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void AnchorX(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorX(new Model.Node3dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.</returns>
    public double AnchorXEasingAt(double time) =>
        this.AnchorXEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.</returns>
    public double AnchorXEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorXEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="anchorY">The starting scalar value.</param>
    public void AnchorY(double time, double anchorY) =>
        this.AnchorY(new Node3dScalarCommandOptions { StartTime = time, EndTime = time, Start = anchorY, End = anchorY });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startAnchorY">The starting scalar value.</param>
    /// <param name="endAnchorY">The ending scalar value.</param>
    public void AnchorY(double startTime, double endTime, double startAnchorY, double endAnchorY) =>
        this.AnchorY(new Node3dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startAnchorY, End = endAnchorY });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startAnchorY">The starting scalar value.</param>
    /// <param name="endAnchorY">The ending scalar value.</param>
    public void AnchorY(Model.EasingValue easing, double startTime, double endTime, double startAnchorY, double endAnchorY) =>
        this.AnchorY(new Node3dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startAnchorY, End = endAnchorY });

    /// <summary>
    /// Append a Y-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void AnchorY(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorY(new Model.Node3dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.</returns>
    public double AnchorYEasingAt(double time) =>
        this.AnchorYEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.</returns>
    public double AnchorYEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorYEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="anchorZ">The starting scalar value.</param>
    public void AnchorZ(double time, double anchorZ) =>
        this.AnchorZ(new Node3dScalarCommandOptions { StartTime = time, EndTime = time, Start = anchorZ, End = anchorZ });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startAnchorZ">The starting scalar value.</param>
    /// <param name="endAnchorZ">The ending scalar value.</param>
    public void AnchorZ(double startTime, double endTime, double startAnchorZ, double endAnchorZ) =>
        this.AnchorZ(new Node3dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startAnchorZ, End = endAnchorZ });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startAnchorZ">The starting scalar value.</param>
    /// <param name="endAnchorZ">The ending scalar value.</param>
    public void AnchorZ(Model.EasingValue easing, double startTime, double endTime, double startAnchorZ, double endAnchorZ) =>
        this.AnchorZ(new Node3dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startAnchorZ, End = endAnchorZ });

    /// <summary>
    /// Append a Z-axis anchor command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void AnchorZ(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorZ(new Model.Node3dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.</returns>
    public double AnchorZEasingAt(double time) =>
        this.AnchorZEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.</returns>
    public double AnchorZEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorZEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Remove all commands from the 3d node.
    /// </summary>
    /// <returns>Remove all commands from the 3d node.</returns>
    public bool ClearAllCommands() =>
        this.ClearAllCommands(new Node3dClearOptions {  });

    /// <summary>
    /// Remove all commands from the 3d node.
    /// </summary>
    /// <param name="cleanCut">Whether overlapping commands are trimmed.</param>
    /// <returns>Remove all commands from the 3d node.</returns>
    public bool ClearAllCommands(bool? cleanCut) =>
        this.ClearAllCommands(new Node3dClearOptions { CleanCut = cleanCut });

    /// <summary>
    /// Remove all commands from the 3d node.
    /// </summary>
    /// <param name="cleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Remove all commands from the 3d node.</returns>
    public bool ClearAllCommands(bool? cleanCut, Node3dClearOptions options)
    {
        options.CleanCut = cleanCut;
        return this.ClearAllCommands(options);
    }

    /// <summary>
    /// Remove all commands from the 3d node.
    /// </summary>
    /// <param name="options">A 3D node command-clear request.</param>
    /// <returns>Remove all commands from the 3d node.</returns>
    public bool ClearAllCommands(Node3dClearOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ClearAllCommands(new Model.Node3dClearRequest(cleanCut: options.CleanCut, fromTime: options.FromTime, kind: options.Kind, varObject: BindModel<Model.Object3d>(this.RawValue), toTime: options.ToTime)).Value;

    /// <summary>
    /// Clear matching commands from the 3d node.
    /// </summary>
    /// <returns>Clear matching commands from the 3d node.</returns>
    public bool ClearCommands() =>
        this.ClearCommands(new Node3dClearOptions {  });

    /// <summary>
    /// Clear matching commands from the 3d node.
    /// </summary>
    /// <param name="cleanCut">Whether overlapping commands are trimmed.</param>
    /// <returns>Clear matching commands from the 3d node.</returns>
    public bool ClearCommands(bool? cleanCut) =>
        this.ClearCommands(new Node3dClearOptions { CleanCut = cleanCut });

    /// <summary>
    /// Clear matching commands from the 3d node.
    /// </summary>
    /// <param name="cleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Clear matching commands from the 3d node.</returns>
    public bool ClearCommands(bool? cleanCut, Node3dClearOptions options)
    {
        options.CleanCut = cleanCut;
        return this.ClearCommands(options);
    }

    /// <summary>
    /// Clear matching commands from the 3d node.
    /// </summary>
    /// <param name="options">A 3D node command-clear request.</param>
    /// <returns>Clear matching commands from the 3d node.</returns>
    public bool ClearCommands(Node3dClearOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ClearCommands(new Model.Node3dClearRequest(cleanCut: options.CleanCut, fromTime: options.FromTime, kind: options.Kind, varObject: BindModel<Model.Object3d>(this.RawValue), toTime: options.ToTime)).Value;

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="value">The command's start value payload.</param>
    public void Command(Model.StoryboardCommandKind kind, double time, Model.CommandValue value) =>
        this.Command(new Node3dCommandOptions { Kind = kind, StartTime = time, EndTime = time, Start = value, End = value });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startValue">The command's start value payload.</param>
    /// <param name="endValue">The command's end value payload.</param>
    public void Command(Model.StoryboardCommandKind kind, double startTime, double endTime, Model.CommandValue startValue, Model.CommandValue endValue) =>
        this.Command(new Node3dCommandOptions { Kind = kind, StartTime = startTime, EndTime = endTime, Start = startValue, End = endValue });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startValue">The command's start value payload.</param>
    /// <param name="endValue">The command's end value payload.</param>
    public void Command(Model.StoryboardCommandKind kind, Model.EasingValue easing, double startTime, double endTime, Model.CommandValue startValue, Model.CommandValue endValue) =>
        this.Command(new Node3dCommandOptions { Kind = kind, Easing = easing, StartTime = startTime, EndTime = endTime, Start = startValue, End = endValue });

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startValue">The command's start value payload.</param>
    /// <param name="endValue">The command's end value payload.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    public void Command(Model.StoryboardCommandKind kind, Model.EasingValue easing, double startTime, double endTime, Model.CommandValue startValue, Model.CommandValue endValue, Node3dCommandOptions options)
    {
        options.Kind = kind;
        options.Easing = easing;
        options.StartTime = startTime;
        options.EndTime = endTime;
        options.Start = startValue;
        options.End = endValue;
        this.Command(options);
    }

    /// <summary>
    /// Append a transform command to the 3d node.
    /// </summary>
    /// <param name="options">A 3D node command request.</param>
    public void Command(Node3dCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Command(new Model.Node3dCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, kind: options.Kind, varObject: BindModel<Model.Object3d>(this.RawValue), varParameter: options.Parameter, start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Return command statistics for the 3d node.
    /// </summary>
    /// <returns>Return command statistics for the 3d node.</returns>
    public Model.SpriteCommandStats CommandStats() => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CommandStats(new Model.Node3dRequest(varObject: BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Return the 3d node's commands, loops and triggers.
    /// </summary>
    /// <returns>Return the 3d node's commands, loops and triggers.</returns>
    public Model.SpriteCommandsResult Commands() => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Commands(new Model.Node3dRequest(varObject: BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
    /// </summary>
    /// <param name="options">Set a 3D node's static configuration (the shared object configuration plus origin, pivot, depth and sorting).</param>
    /// <returns>Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.</returns>
    public Model.Node3dInfo Configure(Node3dConfigureOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Node3dConfigureRequest(activeSpans: options.ActiveSpans, commandSplitThreshold: options.CommandSplitThreshold, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, dofSprites: options.DofSprites, effects: options.Effects, exclude: options.Exclude, layer: options.Layer, lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, lodSprites: options.LodSprites, name: options.Name, varObject: BindModel<Model.Object3d>(this.RawValue), origin: options.Origin, pivot: options.Pivot, sortIndex: options.SortIndex, sorter: options.Sorter, zDepth: options.ZDepth));

    /// <summary>
    /// Sample the 3d node's dimensions at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's dimensions at a time.</returns>
    public Model.Vector3 DimensionsAt(double time) =>
        this.DimensionsAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 3d node's dimensions at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d node's dimensions at a time.</returns>
    public Model.Vector3 DimensionsAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).DimensionsAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Close the most recent loop or trigger command group on the 3d node.
    /// </summary>
    public void EndGroup()
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).EndGroup(new Model.Node3dRequest(varObject: BindModel<Model.Object3d>(this.RawValue)));
    }

    /// <summary>
    /// Toggle horizontal flipping on to the 3d node.
    /// </summary>
    /// <param name="time">The time the toggle starts in milliseconds.</param>
    public void FlipH(double time) =>
        this.FlipH(new Node3dToggleCommandOptions { StartTime = time, EndTime = time });

    /// <summary>
    /// Toggle horizontal flipping on to the 3d node.
    /// </summary>
    /// <param name="startTime">The time the toggle starts in milliseconds.</param>
    /// <param name="endTime">The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.</param>
    public void FlipH(double startTime, double endTime) =>
        this.FlipH(new Node3dToggleCommandOptions { StartTime = startTime, EndTime = endTime });

    /// <summary>
    /// Toggle horizontal flipping on to the 3d node.
    /// </summary>
    /// <param name="options">A toggle command request (additive, flipH, flipV) for a 3D node.</param>
    public void FlipH(Node3dToggleCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FlipH(new Model.Node3dToggleCommandRequest(endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.</returns>
    public double FlipHEasingAt(double time) =>
        this.FlipHEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.</returns>
    public double FlipHEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FlipHEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Toggle vertical flipping on to the 3d node.
    /// </summary>
    /// <param name="time">The time the toggle starts in milliseconds.</param>
    public void FlipV(double time) =>
        this.FlipV(new Node3dToggleCommandOptions { StartTime = time, EndTime = time });

    /// <summary>
    /// Toggle vertical flipping on to the 3d node.
    /// </summary>
    /// <param name="startTime">The time the toggle starts in milliseconds.</param>
    /// <param name="endTime">The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.</param>
    public void FlipV(double startTime, double endTime) =>
        this.FlipV(new Node3dToggleCommandOptions { StartTime = startTime, EndTime = endTime });

    /// <summary>
    /// Toggle vertical flipping on to the 3d node.
    /// </summary>
    /// <param name="options">A toggle command request (additive, flipH, flipV) for a 3D node.</param>
    public void FlipV(Node3dToggleCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FlipV(new Model.Node3dToggleCommandRequest(endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.</returns>
    public double FlipVEasingAt(double time) =>
        this.FlipVEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.</returns>
    public double FlipVEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FlipVEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Check whether the 3d node's sampled bounds intersect the screen.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <param name="size">The sprite size including depth.</param>
    /// <returns>Check whether the 3d node's sampled bounds intersect the screen.</returns>
    public bool InScreenBounds(double time, Model.Vector3 size) =>
        this.InScreenBounds(new Node3dBoundsOptions { Time = time, Size = size });

    /// <summary>
    /// Check whether the 3d node's sampled bounds intersect the screen.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <param name="size">The sprite size including depth.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Check whether the 3d node's sampled bounds intersect the screen.</returns>
    public bool InScreenBounds(double time, Model.Vector3 size, Node3dBoundsOptions options)
    {
        options.Time = time;
        options.Size = size;
        return this.InScreenBounds(options);
    }

    /// <summary>
    /// Check whether the 3d node's sampled bounds intersect the screen.
    /// </summary>
    /// <param name="options">A node screen-bounds query in 3D.</param>
    /// <returns>Check whether the 3d node's sampled bounds intersect the screen.</returns>
    public bool InScreenBounds(Node3dBoundsOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).InScreenBounds(new Model.Node3dBoundsRequest(bounds: options.Bounds, varObject: BindModel<Model.Object3d>(this.RawValue), originOffset: options.OriginOffset, size: options.Size, time: options.Time)).Value;

    /// <summary>
    /// Return the 3d node's identity, hierarchy and transform information.
    /// </summary>
    /// <returns>Return the 3d node's identity, hierarchy and transform information.</returns>
    public new Model.Node3dInfo Info() => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object3dRequest(varObject: BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="position">The starting vector value.</param>
    public void Move(double time, Model.Vector3 position) =>
        this.Move(new Node3dVectorCommandOptions { StartTime = time, EndTime = time, Start = position, End = position });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startPosition">The starting vector value.</param>
    /// <param name="endPosition">The ending vector value.</param>
    public void Move(double startTime, double endTime, Model.Vector3 startPosition, Model.Vector3 endPosition) =>
        this.Move(new Node3dVectorCommandOptions { StartTime = startTime, EndTime = endTime, Start = startPosition, End = endPosition });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startPosition">The starting vector value.</param>
    /// <param name="endPosition">The ending vector value.</param>
    public void Move(Model.EasingValue easing, double startTime, double endTime, Model.Vector3 startPosition, Model.Vector3 endPosition) =>
        this.Move(new Node3dVectorCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startPosition, End = endPosition });

    /// <summary>
    /// Append a move command to the 3d node.
    /// </summary>
    /// <param name="options">A vector command request for a 3D node.</param>
    public void Move(Node3dVectorCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Move(new Model.Node3dVectorCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.</returns>
    public double MoveEasingAt(double time) =>
        this.MoveEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.</returns>
    public double MoveEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="x">The starting scalar value.</param>
    public void MoveX(double time, double x) =>
        this.MoveX(new Node3dScalarCommandOptions { StartTime = time, EndTime = time, Start = x, End = x });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startX">The starting scalar value.</param>
    /// <param name="endX">The ending scalar value.</param>
    public void MoveX(double startTime, double endTime, double startX, double endX) =>
        this.MoveX(new Node3dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startX, End = endX });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startX">The starting scalar value.</param>
    /// <param name="endX">The ending scalar value.</param>
    public void MoveX(Model.EasingValue easing, double startTime, double endTime, double startX, double endX) =>
        this.MoveX(new Node3dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startX, End = endX });

    /// <summary>
    /// Append a horizontal move command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void MoveX(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveX(new Model.Node3dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.</returns>
    public double MoveXEasingAt(double time) =>
        this.MoveXEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.</returns>
    public double MoveXEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveXEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="y">The starting scalar value.</param>
    public void MoveY(double time, double y) =>
        this.MoveY(new Node3dScalarCommandOptions { StartTime = time, EndTime = time, Start = y, End = y });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startY">The starting scalar value.</param>
    /// <param name="endY">The ending scalar value.</param>
    public void MoveY(double startTime, double endTime, double startY, double endY) =>
        this.MoveY(new Node3dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startY, End = endY });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startY">The starting scalar value.</param>
    /// <param name="endY">The ending scalar value.</param>
    public void MoveY(Model.EasingValue easing, double startTime, double endTime, double startY, double endY) =>
        this.MoveY(new Node3dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startY, End = endY });

    /// <summary>
    /// Append a vertical move command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void MoveY(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveY(new Model.Node3dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.</returns>
    public double MoveYEasingAt(double time) =>
        this.MoveYEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.</returns>
    public double MoveYEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveYEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="z">The starting scalar value.</param>
    public void MoveZ(double time, double z) =>
        this.MoveZ(new Node3dScalarCommandOptions { StartTime = time, EndTime = time, Start = z, End = z });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startZ">The starting scalar value.</param>
    /// <param name="endZ">The ending scalar value.</param>
    public void MoveZ(double startTime, double endTime, double startZ, double endZ) =>
        this.MoveZ(new Node3dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startZ, End = endZ });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startZ">The starting scalar value.</param>
    /// <param name="endZ">The ending scalar value.</param>
    public void MoveZ(Model.EasingValue easing, double startTime, double endTime, double startZ, double endZ) =>
        this.MoveZ(new Node3dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startZ, End = endZ });

    /// <summary>
    /// Append a Z-axis move command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void MoveZ(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveZ(new Model.Node3dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.</returns>
    public double MoveZEasingAt(double time) =>
        this.MoveZEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.</returns>
    public double MoveZEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveZEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="orientation">The starting orientation quaternion.</param>
    public void Orientation(double time, Model.Vector4 orientation) =>
        this.Orientation(new Node3dOrientationOptions { StartTime = time, EndTime = time, Start = orientation, End = orientation });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startOrientation">The starting orientation quaternion.</param>
    /// <param name="endOrientation">The ending orientation quaternion.</param>
    public void Orientation(double startTime, double endTime, Model.Vector4 startOrientation, Model.Vector4 endOrientation) =>
        this.Orientation(new Node3dOrientationOptions { StartTime = startTime, EndTime = endTime, Start = startOrientation, End = endOrientation });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startOrientation">The starting orientation quaternion.</param>
    /// <param name="endOrientation">The ending orientation quaternion.</param>
    public void Orientation(Model.EasingValue easing, double startTime, double endTime, Model.Vector4 startOrientation, Model.Vector4 endOrientation) =>
        this.Orientation(new Node3dOrientationOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startOrientation, End = endOrientation });

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startOrientation">The starting orientation quaternion.</param>
    /// <param name="endOrientation">The ending orientation quaternion.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    public void Orientation(Model.EasingValue easing, double startTime, double endTime, Model.Vector4 startOrientation, Model.Vector4 endOrientation, Node3dOrientationOptions options)
    {
        options.Easing = easing;
        options.StartTime = startTime;
        options.EndTime = endTime;
        options.Start = startOrientation;
        options.End = endOrientation;
        this.Orientation(options);
    }

    /// <summary>
    /// Append a quaternion orientation command to the 3d node.
    /// </summary>
    /// <param name="options">An orientation command request for a 3D node using quaternion interpolation.</param>
    public void Orientation(Node3dOrientationOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Orientation(new Model.Node3dOrientationRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, lockedAxes: options.LockedAxes, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the 3d node's orientation quaternion at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's orientation quaternion at a time.</returns>
    public Model.Vector4 OrientationAt(double time) =>
        this.OrientationAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 3d node's orientation quaternion at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d node's orientation quaternion at a time.</returns>
    public Model.Vector4 OrientationAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OrientationAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.</returns>
    public double OrientationEasingAt(double time) =>
        this.OrientationEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.</returns>
    public double OrientationEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OrientationEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="parameter">The parameter kind.</param>
    public void Parameter(double time, Model.ParameterType? parameter) =>
        this.Parameter(new Node3dParameterCommandOptions { StartTime = time, EndTime = time, Parameter = parameter });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="parameter">The parameter kind.</param>
    public void Parameter(double startTime, double endTime, Model.ParameterType? parameter) =>
        this.Parameter(new Node3dParameterCommandOptions { StartTime = startTime, EndTime = endTime, Parameter = parameter });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="parameter">The parameter kind.</param>
    public void Parameter(Model.EasingValue easing, double startTime, double endTime, Model.ParameterType? parameter) =>
        this.Parameter(new Node3dParameterCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Parameter = parameter });

    /// <summary>
    /// Append a parameter command to the 3d node.
    /// </summary>
    /// <param name="options">A parameter command request for a 3D node.</param>
    public void Parameter(Node3dParameterCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CallParameter(new Model.Node3dParameterCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), varParameter: options.Parameter, start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.</returns>
    public double ParameterEasingAt(double time) =>
        this.ParameterEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.</returns>
    public double ParameterEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ParameterEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="rotation">The starting scalar value.</param>
    public void Rotate(double time, double rotation) =>
        this.Rotate(new Node3dScalarCommandOptions { StartTime = time, EndTime = time, Start = rotation, End = rotation });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startRotation">The starting scalar value.</param>
    /// <param name="endRotation">The ending scalar value.</param>
    public void Rotate(double startTime, double endTime, double startRotation, double endRotation) =>
        this.Rotate(new Node3dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startRotation, End = endRotation });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startRotation">The starting scalar value.</param>
    /// <param name="endRotation">The ending scalar value.</param>
    public void Rotate(Model.EasingValue easing, double startTime, double endTime, double startRotation, double endRotation) =>
        this.Rotate(new Node3dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startRotation, End = endRotation });

    /// <summary>
    /// Append a rotation command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void Rotate(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Rotate(new Model.Node3dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.</returns>
    public double RotateEasingAt(double time) =>
        this.RotateEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.</returns>
    public double RotateEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="rotationX">The starting scalar value.</param>
    public void RotateX(double time, double rotationX) =>
        this.RotateX(new Node3dScalarCommandOptions { StartTime = time, EndTime = time, Start = rotationX, End = rotationX });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startRotationX">The starting scalar value.</param>
    /// <param name="endRotationX">The ending scalar value.</param>
    public void RotateX(double startTime, double endTime, double startRotationX, double endRotationX) =>
        this.RotateX(new Node3dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startRotationX, End = endRotationX });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startRotationX">The starting scalar value.</param>
    /// <param name="endRotationX">The ending scalar value.</param>
    public void RotateX(Model.EasingValue easing, double startTime, double endTime, double startRotationX, double endRotationX) =>
        this.RotateX(new Node3dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startRotationX, End = endRotationX });

    /// <summary>
    /// Append an X-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void RotateX(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateX(new Model.Node3dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.</returns>
    public double RotateXEasingAt(double time) =>
        this.RotateXEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.</returns>
    public double RotateXEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateXEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="rotationY">The starting scalar value.</param>
    public void RotateY(double time, double rotationY) =>
        this.RotateY(new Node3dScalarCommandOptions { StartTime = time, EndTime = time, Start = rotationY, End = rotationY });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startRotationY">The starting scalar value.</param>
    /// <param name="endRotationY">The ending scalar value.</param>
    public void RotateY(double startTime, double endTime, double startRotationY, double endRotationY) =>
        this.RotateY(new Node3dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startRotationY, End = endRotationY });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startRotationY">The starting scalar value.</param>
    /// <param name="endRotationY">The ending scalar value.</param>
    public void RotateY(Model.EasingValue easing, double startTime, double endTime, double startRotationY, double endRotationY) =>
        this.RotateY(new Node3dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startRotationY, End = endRotationY });

    /// <summary>
    /// Append a Y-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void RotateY(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateY(new Model.Node3dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.</returns>
    public double RotateYEasingAt(double time) =>
        this.RotateYEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.</returns>
    public double RotateYEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateYEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="rotationZ">The starting scalar value.</param>
    public void RotateZ(double time, double rotationZ) =>
        this.RotateZ(new Node3dScalarCommandOptions { StartTime = time, EndTime = time, Start = rotationZ, End = rotationZ });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startRotationZ">The starting scalar value.</param>
    /// <param name="endRotationZ">The ending scalar value.</param>
    public void RotateZ(double startTime, double endTime, double startRotationZ, double endRotationZ) =>
        this.RotateZ(new Node3dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startRotationZ, End = endRotationZ });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startRotationZ">The starting scalar value.</param>
    /// <param name="endRotationZ">The ending scalar value.</param>
    public void RotateZ(Model.EasingValue easing, double startTime, double endTime, double startRotationZ, double endRotationZ) =>
        this.RotateZ(new Node3dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startRotationZ, End = endRotationZ });

    /// <summary>
    /// Append a Z-axis rotation command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void RotateZ(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateZ(new Model.Node3dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.</returns>
    public double RotateZEasingAt(double time) =>
        this.RotateZEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.</returns>
    public double RotateZEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateZEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="scale">The starting scalar value.</param>
    public void Scale(double time, double scale) =>
        this.Scale(new Node3dScalarCommandOptions { StartTime = time, EndTime = time, Start = scale, End = scale });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScale">The starting scalar value.</param>
    /// <param name="endScale">The ending scalar value.</param>
    public void Scale(double startTime, double endTime, double startScale, double endScale) =>
        this.Scale(new Node3dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startScale, End = endScale });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScale">The starting scalar value.</param>
    /// <param name="endScale">The ending scalar value.</param>
    public void Scale(Model.EasingValue easing, double startTime, double endTime, double startScale, double endScale) =>
        this.Scale(new Node3dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startScale, End = endScale });

    /// <summary>
    /// Append a uniform scale command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void Scale(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Scale(new Model.Node3dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.</returns>
    public double ScaleEasingAt(double time) =>
        this.ScaleEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.</returns>
    public double ScaleEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="scale">The starting vector value.</param>
    public void ScaleVec(double time, Model.Vector3 scale) =>
        this.ScaleVec(new Node3dVectorCommandOptions { StartTime = time, EndTime = time, Start = scale, End = scale });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScale">The starting vector value.</param>
    /// <param name="endScale">The ending vector value.</param>
    public void ScaleVec(double startTime, double endTime, Model.Vector3 startScale, Model.Vector3 endScale) =>
        this.ScaleVec(new Node3dVectorCommandOptions { StartTime = startTime, EndTime = endTime, Start = startScale, End = endScale });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScale">The starting vector value.</param>
    /// <param name="endScale">The ending vector value.</param>
    public void ScaleVec(Model.EasingValue easing, double startTime, double endTime, Model.Vector3 startScale, Model.Vector3 endScale) =>
        this.ScaleVec(new Node3dVectorCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startScale, End = endScale });

    /// <summary>
    /// Append a per-axis scale command to the 3d node.
    /// </summary>
    /// <param name="options">A vector command request for a 3D node.</param>
    public void ScaleVec(Node3dVectorCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleVec(new Model.Node3dVectorCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.</returns>
    public double ScaleVecEasingAt(double time) =>
        this.ScaleVecEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.</returns>
    public double ScaleVecEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleVecEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="scaleX">The starting scalar value.</param>
    public void ScaleX(double time, double scaleX) =>
        this.ScaleX(new Node3dScalarCommandOptions { StartTime = time, EndTime = time, Start = scaleX, End = scaleX });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScaleX">The starting scalar value.</param>
    /// <param name="endScaleX">The ending scalar value.</param>
    public void ScaleX(double startTime, double endTime, double startScaleX, double endScaleX) =>
        this.ScaleX(new Node3dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startScaleX, End = endScaleX });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScaleX">The starting scalar value.</param>
    /// <param name="endScaleX">The ending scalar value.</param>
    public void ScaleX(Model.EasingValue easing, double startTime, double endTime, double startScaleX, double endScaleX) =>
        this.ScaleX(new Node3dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startScaleX, End = endScaleX });

    /// <summary>
    /// Append an X-axis scale command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void ScaleX(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleX(new Model.Node3dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.</returns>
    public double ScaleXEasingAt(double time) =>
        this.ScaleXEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.</returns>
    public double ScaleXEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleXEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="scaleY">The starting scalar value.</param>
    public void ScaleY(double time, double scaleY) =>
        this.ScaleY(new Node3dScalarCommandOptions { StartTime = time, EndTime = time, Start = scaleY, End = scaleY });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScaleY">The starting scalar value.</param>
    /// <param name="endScaleY">The ending scalar value.</param>
    public void ScaleY(double startTime, double endTime, double startScaleY, double endScaleY) =>
        this.ScaleY(new Node3dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startScaleY, End = endScaleY });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScaleY">The starting scalar value.</param>
    /// <param name="endScaleY">The ending scalar value.</param>
    public void ScaleY(Model.EasingValue easing, double startTime, double endTime, double startScaleY, double endScaleY) =>
        this.ScaleY(new Node3dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startScaleY, End = endScaleY });

    /// <summary>
    /// Append a Y-axis scale command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void ScaleY(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleY(new Model.Node3dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.</returns>
    public double ScaleYEasingAt(double time) =>
        this.ScaleYEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.</returns>
    public double ScaleYEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleYEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="scaleZ">The starting scalar value.</param>
    public void ScaleZ(double time, double scaleZ) =>
        this.ScaleZ(new Node3dScalarCommandOptions { StartTime = time, EndTime = time, Start = scaleZ, End = scaleZ });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScaleZ">The starting scalar value.</param>
    /// <param name="endScaleZ">The ending scalar value.</param>
    public void ScaleZ(double startTime, double endTime, double startScaleZ, double endScaleZ) =>
        this.ScaleZ(new Node3dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startScaleZ, End = endScaleZ });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScaleZ">The starting scalar value.</param>
    /// <param name="endScaleZ">The ending scalar value.</param>
    public void ScaleZ(Model.EasingValue easing, double startTime, double endTime, double startScaleZ, double endScaleZ) =>
        this.ScaleZ(new Node3dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startScaleZ, End = endScaleZ });

    /// <summary>
    /// Append a Z-axis scale command to the 3d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 3D node.</param>
    public void ScaleZ(Node3dScalarCommandOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleZ(new Model.Node3dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.</returns>
    public double ScaleZEasingAt(double time) =>
        this.ScaleZEasingAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.</returns>
    public double ScaleZEasingAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleZEasingAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Set the 3d node's display name.
    /// </summary>
    public void SetName() =>
        this.SetName(new Node3dNameOptions {  });

    /// <summary>
    /// Set the 3d node's display name.
    /// </summary>
    /// <param name="name">The new display name.</param>
    public void SetName(string name) =>
        this.SetName(new Node3dNameOptions { Name = name });

    /// <summary>
    /// Set the 3d node's display name.
    /// </summary>
    /// <param name="options">A 3D node name update request.</param>
    public void SetName(Node3dNameOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).SetName(new Model.Node3dNameRequest(name: options.Name, varObject: BindModel<Model.Object3d>(this.RawValue)));
    }

    /// <summary>
    /// Start a loop command group on the 3d node.
    /// </summary>
    public void StartLoopGroup() =>
        this.StartLoopGroup(new Node3dLoopOptions {  });

    /// <summary>
    /// Start a loop command group on the 3d node.
    /// </summary>
    /// <param name="count">The number of iterations.</param>
    public void StartLoopGroup(double count) =>
        this.StartLoopGroup(new Node3dLoopOptions { Count = count });

    /// <summary>
    /// Start a loop command group on the 3d node.
    /// </summary>
    /// <param name="count">The number of iterations.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    public void StartLoopGroup(double count, Node3dLoopOptions options)
    {
        options.Count = count;
        this.StartLoopGroup(options);
    }

    /// <summary>
    /// Start a loop command group on the 3d node.
    /// </summary>
    /// <param name="options">A 3D node loop-group start request.</param>
    public void StartLoopGroup(Node3dLoopOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StartLoopGroup(new Model.Node3dLoopRequest(count: options.Count, varObject: BindModel<Model.Object3d>(this.RawValue), startTime: options.StartTime));
    }

    /// <summary>
    /// Start a trigger command group on the 3d node.
    /// </summary>
    public void StartTriggerGroup() =>
        this.StartTriggerGroup(new Node3dTriggerOptions {  });

    /// <summary>
    /// Start a trigger command group on the 3d node.
    /// </summary>
    /// <param name="endTime">The trigger end time in milliseconds.</param>
    public void StartTriggerGroup(double endTime) =>
        this.StartTriggerGroup(new Node3dTriggerOptions { EndTime = endTime });

    /// <summary>
    /// Start a trigger command group on the 3d node.
    /// </summary>
    /// <param name="endTime">The trigger end time in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    public void StartTriggerGroup(double endTime, Node3dTriggerOptions options)
    {
        options.EndTime = endTime;
        this.StartTriggerGroup(options);
    }

    /// <summary>
    /// Start a trigger command group on the 3d node.
    /// </summary>
    /// <param name="options">A 3D node trigger-group start request.</param>
    public void StartTriggerGroup(Node3dTriggerOptions options)
    {
        (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StartTriggerGroup(new Model.Node3dTriggerRequest(endTime: options.EndTime, group: options.Group, name: options.Name, varObject: BindModel<Model.Object3d>(this.RawValue), startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the 3d node's transform and object state at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's transform and object state at a time.</returns>
    public new Model.Node3dState StateAt(double time) =>
        this.StateAt(new Object3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d node's transform and object state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>Sample the 3d node's transform and object state at a time.</returns>
    public new Model.Node3dState StateAt(Object3dStateOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object3dStateRequest(node: BindModel<Model.Node3d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Sample the 3d node's world dimensions at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's world dimensions at a time.</returns>
    public Model.Vector3 WorldDimensionsAt(double time) =>
        this.WorldDimensionsAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 3d node's world dimensions at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d node's world dimensions at a time.</returns>
    public Model.Vector3 WorldDimensionsAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldDimensionsAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 3d node's world depth at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's world depth at a time.</returns>
    public double WorldZDepthAt(double time) =>
        this.WorldZDepthAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 3d node's world depth at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d node's world depth at a time.</returns>
    public double WorldZDepthAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WorldZDepthAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the 3d node's local depth at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d node's local depth at a time.</returns>
    public double ZDepthAt(double time) =>
        this.ZDepthAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 3d node's local depth at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Sample the 3d node's local depth at a time.</returns>
    public double ZDepthAt(Object3dTimeOptions options) => (new Node3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ZDepthAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;
}
