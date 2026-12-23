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
    /// Toggle additive blending on to the 2d node.
    /// </summary>
    /// <param name="time">The time the toggle starts in milliseconds.</param>
    public void Additive(double time) =>
        this.Additive(new Node2dToggleCommandOptions { StartTime = time, EndTime = time });

    /// <summary>
    /// Toggle additive blending on to the 2d node.
    /// </summary>
    /// <param name="startTime">The time the toggle starts in milliseconds.</param>
    /// <param name="endTime">The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.</param>
    public void Additive(double startTime, double endTime) =>
        this.Additive(new Node2dToggleCommandOptions { StartTime = startTime, EndTime = endTime });

    /// <summary>
    /// Toggle additive blending on to the 2d node.
    /// </summary>
    /// <param name="options">A toggle command request (additive, flipH, flipV) for a 2D node.</param>
    public void Additive(Node2dToggleCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Additive(new Model.Node2dToggleCommandRequest(endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.</returns>
    public double AdditiveEasingAt(double time) =>
        this.AdditiveEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.</returns>
    public double AdditiveEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AdditiveEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append an anchor command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="anchor">The starting vector value.</param>
    public void Anchor(double time, Model.Vector2 anchor) =>
        this.Anchor(new Node2dVectorCommandOptions { StartTime = time, EndTime = time, Start = anchor, End = anchor });

    /// <summary>
    /// Append an anchor command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startAnchor">The starting vector value.</param>
    /// <param name="endAnchor">The ending vector value.</param>
    public void Anchor(double startTime, double endTime, Model.Vector2 startAnchor, Model.Vector2 endAnchor) =>
        this.Anchor(new Node2dVectorCommandOptions { StartTime = startTime, EndTime = endTime, Start = startAnchor, End = endAnchor });

    /// <summary>
    /// Append an anchor command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startAnchor">The starting vector value.</param>
    /// <param name="endAnchor">The ending vector value.</param>
    public void Anchor(Model.EasingValue easing, double startTime, double endTime, Model.Vector2 startAnchor, Model.Vector2 endAnchor) =>
        this.Anchor(new Node2dVectorCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startAnchor, End = endAnchor });

    /// <summary>
    /// Append an anchor command to the 2d node.
    /// </summary>
    /// <param name="options">A vector command request for a 2D node.</param>
    public void Anchor(Node2dVectorCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Anchor(new Model.Node2dVectorCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.</returns>
    public double AnchorEasingAt(double time) =>
        this.AnchorEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.</returns>
    public double AnchorEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append an X-axis anchor command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="anchorX">The starting scalar value.</param>
    public void AnchorX(double time, double anchorX) =>
        this.AnchorX(new Node2dScalarCommandOptions { StartTime = time, EndTime = time, Start = anchorX, End = anchorX });

    /// <summary>
    /// Append an X-axis anchor command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startAnchorX">The starting scalar value.</param>
    /// <param name="endAnchorX">The ending scalar value.</param>
    public void AnchorX(double startTime, double endTime, double startAnchorX, double endAnchorX) =>
        this.AnchorX(new Node2dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startAnchorX, End = endAnchorX });

    /// <summary>
    /// Append an X-axis anchor command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startAnchorX">The starting scalar value.</param>
    /// <param name="endAnchorX">The ending scalar value.</param>
    public void AnchorX(Model.EasingValue easing, double startTime, double endTime, double startAnchorX, double endAnchorX) =>
        this.AnchorX(new Node2dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startAnchorX, End = endAnchorX });

    /// <summary>
    /// Append an X-axis anchor command to the 2d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 2D node.</param>
    public void AnchorX(Node2dScalarCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorX(new Model.Node2dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.</returns>
    public double AnchorXEasingAt(double time) =>
        this.AnchorXEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.</returns>
    public double AnchorXEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorXEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a Y-axis anchor command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="anchorY">The starting scalar value.</param>
    public void AnchorY(double time, double anchorY) =>
        this.AnchorY(new Node2dScalarCommandOptions { StartTime = time, EndTime = time, Start = anchorY, End = anchorY });

    /// <summary>
    /// Append a Y-axis anchor command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startAnchorY">The starting scalar value.</param>
    /// <param name="endAnchorY">The ending scalar value.</param>
    public void AnchorY(double startTime, double endTime, double startAnchorY, double endAnchorY) =>
        this.AnchorY(new Node2dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startAnchorY, End = endAnchorY });

    /// <summary>
    /// Append a Y-axis anchor command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startAnchorY">The starting scalar value.</param>
    /// <param name="endAnchorY">The ending scalar value.</param>
    public void AnchorY(Model.EasingValue easing, double startTime, double endTime, double startAnchorY, double endAnchorY) =>
        this.AnchorY(new Node2dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startAnchorY, End = endAnchorY });

    /// <summary>
    /// Append a Y-axis anchor command to the 2d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 2D node.</param>
    public void AnchorY(Node2dScalarCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorY(new Model.Node2dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.</returns>
    public double AnchorYEasingAt(double time) =>
        this.AnchorYEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.</returns>
    public double AnchorYEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AnchorYEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Remove all commands from the 2d node.
    /// </summary>
    /// <returns>Remove all commands from the 2d node.</returns>
    public bool ClearAllCommands() =>
        this.ClearAllCommands(new Node2dClearOptions {  });

    /// <summary>
    /// Remove all commands from the 2d node.
    /// </summary>
    /// <param name="cleanCut">Whether overlapping commands are trimmed.</param>
    /// <returns>Remove all commands from the 2d node.</returns>
    public bool ClearAllCommands(bool? cleanCut) =>
        this.ClearAllCommands(new Node2dClearOptions { CleanCut = cleanCut });

    /// <summary>
    /// Remove all commands from the 2d node.
    /// </summary>
    /// <param name="cleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Remove all commands from the 2d node.</returns>
    public bool ClearAllCommands(bool? cleanCut, Node2dClearOptions options)
    {
        options.CleanCut = cleanCut;
        return this.ClearAllCommands(options);
    }

    /// <summary>
    /// Remove all commands from the 2d node.
    /// </summary>
    /// <param name="options">A node command-clear request.</param>
    /// <returns>Remove all commands from the 2d node.</returns>
    public bool ClearAllCommands(Node2dClearOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ClearAllCommands(new Model.Node2dClearRequest(cleanCut: options.CleanCut, fromTime: options.FromTime, kind: options.Kind, varObject: BindModel<Model.Object2d>(this.RawValue), toTime: options.ToTime)).Value;

    /// <summary>
    /// Clear matching commands from the 2d node.
    /// </summary>
    /// <returns>Clear matching commands from the 2d node.</returns>
    public bool ClearCommands() =>
        this.ClearCommands(new Node2dClearOptions {  });

    /// <summary>
    /// Clear matching commands from the 2d node.
    /// </summary>
    /// <param name="cleanCut">Whether overlapping commands are trimmed.</param>
    /// <returns>Clear matching commands from the 2d node.</returns>
    public bool ClearCommands(bool? cleanCut) =>
        this.ClearCommands(new Node2dClearOptions { CleanCut = cleanCut });

    /// <summary>
    /// Clear matching commands from the 2d node.
    /// </summary>
    /// <param name="cleanCut">Whether overlapping commands are trimmed.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Clear matching commands from the 2d node.</returns>
    public bool ClearCommands(bool? cleanCut, Node2dClearOptions options)
    {
        options.CleanCut = cleanCut;
        return this.ClearCommands(options);
    }

    /// <summary>
    /// Clear matching commands from the 2d node.
    /// </summary>
    /// <param name="options">A node command-clear request.</param>
    /// <returns>Clear matching commands from the 2d node.</returns>
    public bool ClearCommands(Node2dClearOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ClearCommands(new Model.Node2dClearRequest(cleanCut: options.CleanCut, fromTime: options.FromTime, kind: options.Kind, varObject: BindModel<Model.Object2d>(this.RawValue), toTime: options.ToTime)).Value;

    /// <summary>
    /// Append a transform command to the 2d node.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="value">The command's start value payload.</param>
    public void Command(Model.StoryboardCommandKind kind, double time, Model.CommandValue value) =>
        this.Command(new Node2dCommandOptions { Kind = kind, StartTime = time, EndTime = time, Start = value, End = value });

    /// <summary>
    /// Append a transform command to the 2d node.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startValue">The command's start value payload.</param>
    /// <param name="endValue">The command's end value payload.</param>
    public void Command(Model.StoryboardCommandKind kind, double startTime, double endTime, Model.CommandValue startValue, Model.CommandValue endValue) =>
        this.Command(new Node2dCommandOptions { Kind = kind, StartTime = startTime, EndTime = endTime, Start = startValue, End = endValue });

    /// <summary>
    /// Append a transform command to the 2d node.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startValue">The command's start value payload.</param>
    /// <param name="endValue">The command's end value payload.</param>
    public void Command(Model.StoryboardCommandKind kind, Model.EasingValue easing, double startTime, double endTime, Model.CommandValue startValue, Model.CommandValue endValue) =>
        this.Command(new Node2dCommandOptions { Kind = kind, Easing = easing, StartTime = startTime, EndTime = endTime, Start = startValue, End = endValue });

    /// <summary>
    /// Append a transform command to the 2d node.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startValue">The command's start value payload.</param>
    /// <param name="endValue">The command's end value payload.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    public void Command(Model.StoryboardCommandKind kind, Model.EasingValue easing, double startTime, double endTime, Model.CommandValue startValue, Model.CommandValue endValue, Node2dCommandOptions options)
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
    /// Append a transform command to the 2d node.
    /// </summary>
    /// <param name="options">A 2D node command request (also used by scene-embedded nodes).</param>
    public void Command(Node2dCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Command(new Model.Node2dCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, kind: options.Kind, varObject: BindModel<Model.Object2d>(this.RawValue), varParameter: options.Parameter, start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Return command statistics for the 2d node.
    /// </summary>
    /// <returns>Return command statistics for the 2d node.</returns>
    public Model.SpriteCommandStats CommandStats() => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CommandStats(new Model.Node2dRequest(varObject: BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Return the 2d node's commands, loops and triggers.
    /// </summary>
    /// <returns>Return the 2d node's commands, loops and triggers.</returns>
    public Model.SpriteCommandsResult Commands() => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Commands(new Model.Node2dRequest(varObject: BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
    /// </summary>
    /// <param name="options">Set a 2D node's static configuration (the shared object configuration plus its origin).</param>
    /// <returns>Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.</returns>
    public Model.Node2dInfo Configure(Node2dConfigureOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Node2dConfigureRequest(activeSpans: options.ActiveSpans, commandSplitThreshold: options.CommandSplitThreshold, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, dofSprites: options.DofSprites, effects: options.Effects, exclude: options.Exclude, layer: options.Layer, lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, lodSprites: options.LodSprites, name: options.Name, varObject: BindModel<Model.Object2d>(this.RawValue), origin: options.Origin));

    /// <summary>
    /// Close the most recent loop or trigger command group on the 2d node.
    /// </summary>
    public void EndGroup()
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).EndGroup(new Model.Node2dRequest(varObject: BindModel<Model.Object2d>(this.RawValue)));
    }

    /// <summary>
    /// Toggle horizontal flipping on to the 2d node.
    /// </summary>
    /// <param name="time">The time the toggle starts in milliseconds.</param>
    public void FlipH(double time) =>
        this.FlipH(new Node2dToggleCommandOptions { StartTime = time, EndTime = time });

    /// <summary>
    /// Toggle horizontal flipping on to the 2d node.
    /// </summary>
    /// <param name="startTime">The time the toggle starts in milliseconds.</param>
    /// <param name="endTime">The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.</param>
    public void FlipH(double startTime, double endTime) =>
        this.FlipH(new Node2dToggleCommandOptions { StartTime = startTime, EndTime = endTime });

    /// <summary>
    /// Toggle horizontal flipping on to the 2d node.
    /// </summary>
    /// <param name="options">A toggle command request (additive, flipH, flipV) for a 2D node.</param>
    public void FlipH(Node2dToggleCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FlipH(new Model.Node2dToggleCommandRequest(endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.</returns>
    public double FlipHEasingAt(double time) =>
        this.FlipHEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.</returns>
    public double FlipHEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FlipHEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Toggle vertical flipping on to the 2d node.
    /// </summary>
    /// <param name="time">The time the toggle starts in milliseconds.</param>
    public void FlipV(double time) =>
        this.FlipV(new Node2dToggleCommandOptions { StartTime = time, EndTime = time });

    /// <summary>
    /// Toggle vertical flipping on to the 2d node.
    /// </summary>
    /// <param name="startTime">The time the toggle starts in milliseconds.</param>
    /// <param name="endTime">The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.</param>
    public void FlipV(double startTime, double endTime) =>
        this.FlipV(new Node2dToggleCommandOptions { StartTime = startTime, EndTime = endTime });

    /// <summary>
    /// Toggle vertical flipping on to the 2d node.
    /// </summary>
    /// <param name="options">A toggle command request (additive, flipH, flipV) for a 2D node.</param>
    public void FlipV(Node2dToggleCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FlipV(new Model.Node2dToggleCommandRequest(endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.</returns>
    public double FlipVEasingAt(double time) =>
        this.FlipVEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.</returns>
    public double FlipVEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).FlipVEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Check whether the 2d node's sampled bounds intersect the screen.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <param name="size">The sprite size including depth.</param>
    /// <returns>Check whether the 2d node's sampled bounds intersect the screen.</returns>
    public bool InScreenBounds(double time, Model.Vector3 size) =>
        this.InScreenBounds(new Node2dBoundsOptions { Time = time, Size = size });

    /// <summary>
    /// Check whether the 2d node's sampled bounds intersect the screen.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <param name="size">The sprite size including depth.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Check whether the 2d node's sampled bounds intersect the screen.</returns>
    public bool InScreenBounds(double time, Model.Vector3 size, Node2dBoundsOptions options)
    {
        options.Time = time;
        options.Size = size;
        return this.InScreenBounds(options);
    }

    /// <summary>
    /// Check whether the 2d node's sampled bounds intersect the screen.
    /// </summary>
    /// <param name="options">A node screen-bounds query.</param>
    /// <returns>Check whether the 2d node's sampled bounds intersect the screen.</returns>
    public bool InScreenBounds(Node2dBoundsOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).InScreenBounds(new Model.Node2dBoundsRequest(bounds: options.Bounds, varObject: BindModel<Model.Object2d>(this.RawValue), originOffset: options.OriginOffset, size: options.Size, time: options.Time)).Value;

    /// <summary>
    /// Return the 2d node's identity, hierarchy and transform information.
    /// </summary>
    /// <returns>Return the 2d node's identity, hierarchy and transform information.</returns>
    public new Model.Node2dInfo Info() => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object2dRequest(varObject: BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Append a move command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="position">The starting vector value.</param>
    public void Move(double time, Model.Vector2 position) =>
        this.Move(new Node2dVectorCommandOptions { StartTime = time, EndTime = time, Start = position, End = position });

    /// <summary>
    /// Append a move command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startPosition">The starting vector value.</param>
    /// <param name="endPosition">The ending vector value.</param>
    public void Move(double startTime, double endTime, Model.Vector2 startPosition, Model.Vector2 endPosition) =>
        this.Move(new Node2dVectorCommandOptions { StartTime = startTime, EndTime = endTime, Start = startPosition, End = endPosition });

    /// <summary>
    /// Append a move command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startPosition">The starting vector value.</param>
    /// <param name="endPosition">The ending vector value.</param>
    public void Move(Model.EasingValue easing, double startTime, double endTime, Model.Vector2 startPosition, Model.Vector2 endPosition) =>
        this.Move(new Node2dVectorCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startPosition, End = endPosition });

    /// <summary>
    /// Append a move command to the 2d node.
    /// </summary>
    /// <param name="options">A vector command request for a 2D node.</param>
    public void Move(Node2dVectorCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Move(new Model.Node2dVectorCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.</returns>
    public double MoveEasingAt(double time) =>
        this.MoveEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.</returns>
    public double MoveEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a horizontal move command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="x">The starting scalar value.</param>
    public void MoveX(double time, double x) =>
        this.MoveX(new Node2dScalarCommandOptions { StartTime = time, EndTime = time, Start = x, End = x });

    /// <summary>
    /// Append a horizontal move command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startX">The starting scalar value.</param>
    /// <param name="endX">The ending scalar value.</param>
    public void MoveX(double startTime, double endTime, double startX, double endX) =>
        this.MoveX(new Node2dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startX, End = endX });

    /// <summary>
    /// Append a horizontal move command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startX">The starting scalar value.</param>
    /// <param name="endX">The ending scalar value.</param>
    public void MoveX(Model.EasingValue easing, double startTime, double endTime, double startX, double endX) =>
        this.MoveX(new Node2dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startX, End = endX });

    /// <summary>
    /// Append a horizontal move command to the 2d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 2D node.</param>
    public void MoveX(Node2dScalarCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveX(new Model.Node2dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.</returns>
    public double MoveXEasingAt(double time) =>
        this.MoveXEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.</returns>
    public double MoveXEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveXEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a vertical move command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="y">The starting scalar value.</param>
    public void MoveY(double time, double y) =>
        this.MoveY(new Node2dScalarCommandOptions { StartTime = time, EndTime = time, Start = y, End = y });

    /// <summary>
    /// Append a vertical move command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startY">The starting scalar value.</param>
    /// <param name="endY">The ending scalar value.</param>
    public void MoveY(double startTime, double endTime, double startY, double endY) =>
        this.MoveY(new Node2dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startY, End = endY });

    /// <summary>
    /// Append a vertical move command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startY">The starting scalar value.</param>
    /// <param name="endY">The ending scalar value.</param>
    public void MoveY(Model.EasingValue easing, double startTime, double endTime, double startY, double endY) =>
        this.MoveY(new Node2dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startY, End = endY });

    /// <summary>
    /// Append a vertical move command to the 2d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 2D node.</param>
    public void MoveY(Node2dScalarCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveY(new Model.Node2dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.</returns>
    public double MoveYEasingAt(double time) =>
        this.MoveYEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.</returns>
    public double MoveYEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).MoveYEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a quaternion orientation command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="orientation">The starting orientation quaternion.</param>
    public void Orientation(double time, Model.Vector4 orientation) =>
        this.Orientation(new Node2dOrientationOptions { StartTime = time, EndTime = time, Start = orientation, End = orientation });

    /// <summary>
    /// Append a quaternion orientation command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startOrientation">The starting orientation quaternion.</param>
    /// <param name="endOrientation">The ending orientation quaternion.</param>
    public void Orientation(double startTime, double endTime, Model.Vector4 startOrientation, Model.Vector4 endOrientation) =>
        this.Orientation(new Node2dOrientationOptions { StartTime = startTime, EndTime = endTime, Start = startOrientation, End = endOrientation });

    /// <summary>
    /// Append a quaternion orientation command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startOrientation">The starting orientation quaternion.</param>
    /// <param name="endOrientation">The ending orientation quaternion.</param>
    public void Orientation(Model.EasingValue easing, double startTime, double endTime, Model.Vector4 startOrientation, Model.Vector4 endOrientation) =>
        this.Orientation(new Node2dOrientationOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startOrientation, End = endOrientation });

    /// <summary>
    /// Append a quaternion orientation command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startOrientation">The starting orientation quaternion.</param>
    /// <param name="endOrientation">The ending orientation quaternion.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    public void Orientation(Model.EasingValue easing, double startTime, double endTime, Model.Vector4 startOrientation, Model.Vector4 endOrientation, Node2dOrientationOptions options)
    {
        options.Easing = easing;
        options.StartTime = startTime;
        options.EndTime = endTime;
        options.Start = startOrientation;
        options.End = endOrientation;
        this.Orientation(options);
    }

    /// <summary>
    /// Append a quaternion orientation command to the 2d node.
    /// </summary>
    /// <param name="options">An orientation command request for a 2D node using quaternion interpolation.</param>
    public void Orientation(Node2dOrientationOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Orientation(new Model.Node2dOrientationRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, lockedAxes: options.LockedAxes, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the 2d node's orientation quaternion at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d node's orientation quaternion at a time.</returns>
    public Model.Vector4 OrientationAt(double time) =>
        this.OrientationAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the 2d node's orientation quaternion at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the 2d node's orientation quaternion at a time.</returns>
    public Model.Vector4 OrientationAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OrientationAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.</returns>
    public double OrientationEasingAt(double time) =>
        this.OrientationEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.</returns>
    public double OrientationEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).OrientationEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a parameter command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="parameter">The parameter kind.</param>
    public void Parameter(double time, Model.ParameterType? parameter) =>
        this.Parameter(new Node2dParameterCommandOptions { StartTime = time, EndTime = time, Parameter = parameter });

    /// <summary>
    /// Append a parameter command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="parameter">The parameter kind.</param>
    public void Parameter(double startTime, double endTime, Model.ParameterType? parameter) =>
        this.Parameter(new Node2dParameterCommandOptions { StartTime = startTime, EndTime = endTime, Parameter = parameter });

    /// <summary>
    /// Append a parameter command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="parameter">The parameter kind.</param>
    public void Parameter(Model.EasingValue easing, double startTime, double endTime, Model.ParameterType? parameter) =>
        this.Parameter(new Node2dParameterCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Parameter = parameter });

    /// <summary>
    /// Append a parameter command to the 2d node.
    /// </summary>
    /// <param name="options">A parameter command request for a 2D node.</param>
    public void Parameter(Node2dParameterCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CallParameter(new Model.Node2dParameterCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), varParameter: options.Parameter, start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.</returns>
    public double ParameterEasingAt(double time) =>
        this.ParameterEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.</returns>
    public double ParameterEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ParameterEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a rotation command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="rotation">The starting scalar value.</param>
    public void Rotate(double time, double rotation) =>
        this.Rotate(new Node2dScalarCommandOptions { StartTime = time, EndTime = time, Start = rotation, End = rotation });

    /// <summary>
    /// Append a rotation command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startRotation">The starting scalar value.</param>
    /// <param name="endRotation">The ending scalar value.</param>
    public void Rotate(double startTime, double endTime, double startRotation, double endRotation) =>
        this.Rotate(new Node2dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startRotation, End = endRotation });

    /// <summary>
    /// Append a rotation command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startRotation">The starting scalar value.</param>
    /// <param name="endRotation">The ending scalar value.</param>
    public void Rotate(Model.EasingValue easing, double startTime, double endTime, double startRotation, double endRotation) =>
        this.Rotate(new Node2dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startRotation, End = endRotation });

    /// <summary>
    /// Append a rotation command to the 2d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 2D node.</param>
    public void Rotate(Node2dScalarCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Rotate(new Model.Node2dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.</returns>
    public double RotateEasingAt(double time) =>
        this.RotateEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.</returns>
    public double RotateEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append an X-axis rotation command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="rotationX">The starting scalar value.</param>
    public void RotateX(double time, double rotationX) =>
        this.RotateX(new Node2dScalarCommandOptions { StartTime = time, EndTime = time, Start = rotationX, End = rotationX });

    /// <summary>
    /// Append an X-axis rotation command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startRotationX">The starting scalar value.</param>
    /// <param name="endRotationX">The ending scalar value.</param>
    public void RotateX(double startTime, double endTime, double startRotationX, double endRotationX) =>
        this.RotateX(new Node2dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startRotationX, End = endRotationX });

    /// <summary>
    /// Append an X-axis rotation command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startRotationX">The starting scalar value.</param>
    /// <param name="endRotationX">The ending scalar value.</param>
    public void RotateX(Model.EasingValue easing, double startTime, double endTime, double startRotationX, double endRotationX) =>
        this.RotateX(new Node2dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startRotationX, End = endRotationX });

    /// <summary>
    /// Append an X-axis rotation command to the 2d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 2D node.</param>
    public void RotateX(Node2dScalarCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateX(new Model.Node2dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.</returns>
    public double RotateXEasingAt(double time) =>
        this.RotateXEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.</returns>
    public double RotateXEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateXEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a Y-axis rotation command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="rotationY">The starting scalar value.</param>
    public void RotateY(double time, double rotationY) =>
        this.RotateY(new Node2dScalarCommandOptions { StartTime = time, EndTime = time, Start = rotationY, End = rotationY });

    /// <summary>
    /// Append a Y-axis rotation command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startRotationY">The starting scalar value.</param>
    /// <param name="endRotationY">The ending scalar value.</param>
    public void RotateY(double startTime, double endTime, double startRotationY, double endRotationY) =>
        this.RotateY(new Node2dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startRotationY, End = endRotationY });

    /// <summary>
    /// Append a Y-axis rotation command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startRotationY">The starting scalar value.</param>
    /// <param name="endRotationY">The ending scalar value.</param>
    public void RotateY(Model.EasingValue easing, double startTime, double endTime, double startRotationY, double endRotationY) =>
        this.RotateY(new Node2dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startRotationY, End = endRotationY });

    /// <summary>
    /// Append a Y-axis rotation command to the 2d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 2D node.</param>
    public void RotateY(Node2dScalarCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateY(new Model.Node2dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.</returns>
    public double RotateYEasingAt(double time) =>
        this.RotateYEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.</returns>
    public double RotateYEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RotateYEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a uniform scale command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="scale">The starting scalar value.</param>
    public void Scale(double time, double scale) =>
        this.Scale(new Node2dScalarCommandOptions { StartTime = time, EndTime = time, Start = scale, End = scale });

    /// <summary>
    /// Append a uniform scale command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScale">The starting scalar value.</param>
    /// <param name="endScale">The ending scalar value.</param>
    public void Scale(double startTime, double endTime, double startScale, double endScale) =>
        this.Scale(new Node2dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startScale, End = endScale });

    /// <summary>
    /// Append a uniform scale command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScale">The starting scalar value.</param>
    /// <param name="endScale">The ending scalar value.</param>
    public void Scale(Model.EasingValue easing, double startTime, double endTime, double startScale, double endScale) =>
        this.Scale(new Node2dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startScale, End = endScale });

    /// <summary>
    /// Append a uniform scale command to the 2d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 2D node.</param>
    public void Scale(Node2dScalarCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Scale(new Model.Node2dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.</returns>
    public double ScaleEasingAt(double time) =>
        this.ScaleEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.</returns>
    public double ScaleEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a per-axis scale command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="scale">The starting vector value.</param>
    public void ScaleVec(double time, Model.Vector2 scale) =>
        this.ScaleVec(new Node2dVectorCommandOptions { StartTime = time, EndTime = time, Start = scale, End = scale });

    /// <summary>
    /// Append a per-axis scale command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScale">The starting vector value.</param>
    /// <param name="endScale">The ending vector value.</param>
    public void ScaleVec(double startTime, double endTime, Model.Vector2 startScale, Model.Vector2 endScale) =>
        this.ScaleVec(new Node2dVectorCommandOptions { StartTime = startTime, EndTime = endTime, Start = startScale, End = endScale });

    /// <summary>
    /// Append a per-axis scale command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScale">The starting vector value.</param>
    /// <param name="endScale">The ending vector value.</param>
    public void ScaleVec(Model.EasingValue easing, double startTime, double endTime, Model.Vector2 startScale, Model.Vector2 endScale) =>
        this.ScaleVec(new Node2dVectorCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startScale, End = endScale });

    /// <summary>
    /// Append a per-axis scale command to the 2d node.
    /// </summary>
    /// <param name="options">A vector command request for a 2D node.</param>
    public void ScaleVec(Node2dVectorCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleVec(new Model.Node2dVectorCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.</returns>
    public double ScaleVecEasingAt(double time) =>
        this.ScaleVecEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.</returns>
    public double ScaleVecEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleVecEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append an X-axis scale command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="scaleX">The starting scalar value.</param>
    public void ScaleX(double time, double scaleX) =>
        this.ScaleX(new Node2dScalarCommandOptions { StartTime = time, EndTime = time, Start = scaleX, End = scaleX });

    /// <summary>
    /// Append an X-axis scale command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScaleX">The starting scalar value.</param>
    /// <param name="endScaleX">The ending scalar value.</param>
    public void ScaleX(double startTime, double endTime, double startScaleX, double endScaleX) =>
        this.ScaleX(new Node2dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startScaleX, End = endScaleX });

    /// <summary>
    /// Append an X-axis scale command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScaleX">The starting scalar value.</param>
    /// <param name="endScaleX">The ending scalar value.</param>
    public void ScaleX(Model.EasingValue easing, double startTime, double endTime, double startScaleX, double endScaleX) =>
        this.ScaleX(new Node2dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startScaleX, End = endScaleX });

    /// <summary>
    /// Append an X-axis scale command to the 2d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 2D node.</param>
    public void ScaleX(Node2dScalarCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleX(new Model.Node2dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.</returns>
    public double ScaleXEasingAt(double time) =>
        this.ScaleXEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.</returns>
    public double ScaleXEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleXEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Append a Y-axis scale command to the 2d node.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="scaleY">The starting scalar value.</param>
    public void ScaleY(double time, double scaleY) =>
        this.ScaleY(new Node2dScalarCommandOptions { StartTime = time, EndTime = time, Start = scaleY, End = scaleY });

    /// <summary>
    /// Append a Y-axis scale command to the 2d node.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScaleY">The starting scalar value.</param>
    /// <param name="endScaleY">The ending scalar value.</param>
    public void ScaleY(double startTime, double endTime, double startScaleY, double endScaleY) =>
        this.ScaleY(new Node2dScalarCommandOptions { StartTime = startTime, EndTime = endTime, Start = startScaleY, End = endScaleY });

    /// <summary>
    /// Append a Y-axis scale command to the 2d node.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startScaleY">The starting scalar value.</param>
    /// <param name="endScaleY">The ending scalar value.</param>
    public void ScaleY(Model.EasingValue easing, double startTime, double endTime, double startScaleY, double endScaleY) =>
        this.ScaleY(new Node2dScalarCommandOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startScaleY, End = endScaleY });

    /// <summary>
    /// Append a Y-axis scale command to the 2d node.
    /// </summary>
    /// <param name="options">A scalar command request for a 2D node.</param>
    public void ScaleY(Node2dScalarCommandOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleY(new Model.Node2dScalarCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), start: options.Start, startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.</returns>
    public double ScaleYEasingAt(double time) =>
        this.ScaleYEasingAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.</returns>
    public double ScaleYEasingAt(Object2dTimeOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).ScaleYEasingAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Set the 2d node's display name.
    /// </summary>
    public void SetName() =>
        this.SetName(new Node2dNameOptions {  });

    /// <summary>
    /// Set the 2d node's display name.
    /// </summary>
    /// <param name="name">The new display name.</param>
    public void SetName(string name) =>
        this.SetName(new Node2dNameOptions { Name = name });

    /// <summary>
    /// Set the 2d node's display name.
    /// </summary>
    /// <param name="options">A node name update request.</param>
    public void SetName(Node2dNameOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).SetName(new Model.Node2dNameRequest(name: options.Name, varObject: BindModel<Model.Object2d>(this.RawValue)));
    }

    /// <summary>
    /// Start a loop command group on the 2d node.
    /// </summary>
    public void StartLoopGroup() =>
        this.StartLoopGroup(new Node2dLoopOptions {  });

    /// <summary>
    /// Start a loop command group on the 2d node.
    /// </summary>
    /// <param name="count">The number of iterations.</param>
    public void StartLoopGroup(double count) =>
        this.StartLoopGroup(new Node2dLoopOptions { Count = count });

    /// <summary>
    /// Start a loop command group on the 2d node.
    /// </summary>
    /// <param name="count">The number of iterations.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    public void StartLoopGroup(double count, Node2dLoopOptions options)
    {
        options.Count = count;
        this.StartLoopGroup(options);
    }

    /// <summary>
    /// Start a loop command group on the 2d node.
    /// </summary>
    /// <param name="options">A node loop-group start request.</param>
    public void StartLoopGroup(Node2dLoopOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StartLoopGroup(new Model.Node2dLoopRequest(count: options.Count, varObject: BindModel<Model.Object2d>(this.RawValue), startTime: options.StartTime));
    }

    /// <summary>
    /// Start a trigger command group on the 2d node.
    /// </summary>
    public void StartTriggerGroup() =>
        this.StartTriggerGroup(new Node2dTriggerOptions {  });

    /// <summary>
    /// Start a trigger command group on the 2d node.
    /// </summary>
    /// <param name="endTime">The trigger end time in milliseconds.</param>
    public void StartTriggerGroup(double endTime) =>
        this.StartTriggerGroup(new Node2dTriggerOptions { EndTime = endTime });

    /// <summary>
    /// Start a trigger command group on the 2d node.
    /// </summary>
    /// <param name="endTime">The trigger end time in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    public void StartTriggerGroup(double endTime, Node2dTriggerOptions options)
    {
        options.EndTime = endTime;
        this.StartTriggerGroup(options);
    }

    /// <summary>
    /// Start a trigger command group on the 2d node.
    /// </summary>
    /// <param name="options">A node trigger-group start request.</param>
    public void StartTriggerGroup(Node2dTriggerOptions options)
    {
        (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StartTriggerGroup(new Model.Node2dTriggerRequest(endTime: options.EndTime, group: options.Group, name: options.Name, varObject: BindModel<Model.Object2d>(this.RawValue), startTime: options.StartTime));
    }

    /// <summary>
    /// Sample the 2d node's transform and object state at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d node's transform and object state at a time.</returns>
    public new Model.Node2dState StateAt(double time) =>
        this.StateAt(new Object2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d node's transform and object state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D node.</param>
    /// <returns>Sample the 2d node's transform and object state at a time.</returns>
    public new Model.Node2dState StateAt(Object2dStateOptions options) => (new Node2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object2dStateRequest(node: BindModel<Model.Node2d>(this.RawValue), time: options.Time));
}
