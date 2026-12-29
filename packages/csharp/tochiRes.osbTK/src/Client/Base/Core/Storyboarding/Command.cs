#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Command` base client.
/// </summary>
public abstract class Command
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Command` API client bound to the stateless native bridge.</summary>
    protected static CommandAPI Api =>
        new CommandAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Snap command times to a beat grid and quantize scalar values to a step.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <returns>The command list aligned to the beat grid and value step</returns>
    public static List<Model.StoryboardCommand> AlignCommands(List<Model.StoryboardCommand> commands) =>
        AlignCommands(new CommandAlignCommandsOptions { Commands = commands });

    /// <summary>
    /// Snap command times to a beat grid and quantize scalar values to a step.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The command list aligned to the beat grid and value step</returns>
    public static List<Model.StoryboardCommand> AlignCommands(List<Model.StoryboardCommand> commands, CommandAlignCommandsOptions options)
    {
        options.Commands = commands;
        return AlignCommands(options);
    }

    /// <summary>
    /// Snap command times to a beat grid and quantize scalar values to a step.
    /// </summary>
    /// <param name="options">Snap command times to a beat grid and quantize scalar values to a step.</param>
    /// <returns>The command list aligned to the beat grid and value step</returns>
    public static List<Model.StoryboardCommand> AlignCommands(CommandAlignCommandsOptions options) => Api.AlignCommands(new Model.CommandAlignCommandsRequest(beat: options.Beat, commands: options.Commands, offset: options.Offset, subdivision: options.Subdivision, valueStep: options.ValueStep)).Value;

    /// <summary>
    /// Re-ease command spans using a cubic-bezier control curve.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="kind">The command kind.</param>
    /// <param name="x1">The cubic-bezier x1 control point.</param>
    /// <param name="y1">The cubic-bezier y1 control point.</param>
    /// <param name="x2">The cubic-bezier x2 control point.</param>
    /// <param name="y2">The cubic-bezier y2 control point.</param>
    /// <returns>The command list re-eased with the cubic-bezier curve</returns>
    public static List<Model.StoryboardCommand> ApplyBezier(List<Model.StoryboardCommand> commands, Model.StoryboardCommandKind kind, double x1, double y1, double x2, double y2) =>
        ApplyBezier(new CommandApplyBezierOptions { Commands = commands, Kind = kind, X1 = x1, Y1 = y1, X2 = x2, Y2 = y2 });

    /// <summary>
    /// Re-ease command spans using a cubic-bezier control curve.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="kind">The command kind.</param>
    /// <param name="x1">The cubic-bezier x1 control point.</param>
    /// <param name="y1">The cubic-bezier y1 control point.</param>
    /// <param name="x2">The cubic-bezier x2 control point.</param>
    /// <param name="y2">The cubic-bezier y2 control point.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The command list re-eased with the cubic-bezier curve</returns>
    public static List<Model.StoryboardCommand> ApplyBezier(List<Model.StoryboardCommand> commands, Model.StoryboardCommandKind kind, double x1, double y1, double x2, double y2, CommandApplyBezierOptions options)
    {
        options.Commands = commands;
        options.Kind = kind;
        options.X1 = x1;
        options.Y1 = y1;
        options.X2 = x2;
        options.Y2 = y2;
        return ApplyBezier(options);
    }

    /// <summary>
    /// Re-ease command spans using a cubic-bezier control curve.
    /// </summary>
    /// <param name="options">Re-ease command spans using a cubic-bezier control curve.</param>
    /// <returns>The command list re-eased with the cubic-bezier curve</returns>
    public static List<Model.StoryboardCommand> ApplyBezier(CommandApplyBezierOptions options) => Api.ApplyBezier(new Model.CommandApplyBezierRequest(commands: options.Commands, kind: options.Kind, samples: options.Samples, x1: options.X1, x2: options.X2, y1: options.Y1, y2: options.Y2)).Value;

    /// <summary>
    /// Re-ease command spans using the requested easing function.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="kind">The command kind.</param>
    /// <param name="easing">The easing function.</param>
    /// <returns>The command list re-eased across the requested spans</returns>
    public static List<Model.StoryboardCommand> ApplyEasing(List<Model.StoryboardCommand> commands, Model.StoryboardCommandKind kind, Model.EasingValue easing) =>
        ApplyEasing(new CommandApplyEasingOptions { Commands = commands, Kind = kind, Easing = easing });

    /// <summary>
    /// Re-ease command spans using the requested easing function.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="kind">The command kind.</param>
    /// <param name="easing">The easing function.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The command list re-eased across the requested spans</returns>
    public static List<Model.StoryboardCommand> ApplyEasing(List<Model.StoryboardCommand> commands, Model.StoryboardCommandKind kind, Model.EasingValue easing, CommandApplyEasingOptions options)
    {
        options.Commands = commands;
        options.Kind = kind;
        options.Easing = easing;
        return ApplyEasing(options);
    }

    /// <summary>
    /// Re-ease command spans using the requested easing function.
    /// </summary>
    /// <param name="options">Re-ease command spans using the requested easing function.</param>
    /// <returns>The command list re-eased across the requested spans</returns>
    public static List<Model.StoryboardCommand> ApplyEasing(CommandApplyEasingOptions options) => Api.ApplyEasing(new Model.CommandApplyEasingRequest(commands: options.Commands, easing: options.Easing, kind: options.Kind, samples: options.Samples)).Value;

    /// <summary>
    /// Dispatch a raw storyboard command helper by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The transformed command list</returns>
    public static List<Model.StoryboardCommand> Call(string name) =>
        Call(new HelperOptions { Name = name });

    /// <summary>
    /// Dispatch a raw storyboard command helper by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The transformed command list</returns>
    public static List<Model.StoryboardCommand> Call(string name, object input) =>
        Call(new HelperOptions { Name = name, Input = input });

    /// <summary>
    /// Dispatch a raw storyboard command helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The transformed command list</returns>
    public static List<Model.StoryboardCommand> Call(HelperOptions options) => Api.Call(new Model.HelperRequest(input: options.Input, name: options.Name)).Value;

    /// <summary>
    /// Build an `anchor` command from start and end anchor offsets.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="anchor">The start field of CommandVectorCreateRequest.</param>
    /// <returns>The new `anchor` command</returns>
    public static Model.StoryboardCommand CreateAnchor(double time, Model.Vector2 anchor) =>
        CreateAnchor(new CommandVectorCreateOptions { StartTime = time, EndTime = time, Start = anchor, End = anchor });

    /// <summary>
    /// Build an `anchor` command from start and end anchor offsets.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startAnchor">The start field of CommandVectorCreateRequest.</param>
    /// <param name="endAnchor">The end field of CommandVectorCreateRequest.</param>
    /// <returns>The new `anchor` command</returns>
    public static Model.StoryboardCommand CreateAnchor(double startTime, double? endTime, Model.Vector2 startAnchor, Model.Vector2 endAnchor) =>
        CreateAnchor(new CommandVectorCreateOptions { StartTime = startTime, EndTime = endTime, Start = startAnchor, End = endAnchor });

    /// <summary>
    /// Build an `anchor` command from start and end anchor offsets.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startAnchor">The start field of CommandVectorCreateRequest.</param>
    /// <param name="endAnchor">The end field of CommandVectorCreateRequest.</param>
    /// <returns>The new `anchor` command</returns>
    public static Model.StoryboardCommand CreateAnchor(Model.EasingValue easing, double startTime, double? endTime, Model.Vector2 startAnchor, Model.Vector2 endAnchor) =>
        CreateAnchor(new CommandVectorCreateOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startAnchor, End = endAnchor });

    /// <summary>
    /// Build an `anchor` command from start and end anchor offsets.
    /// </summary>
    /// <param name="options">A request to build a vector command (move, scaleVec, anchor).</param>
    /// <returns>The new `anchor` command</returns>
    public static Model.StoryboardCommand CreateAnchor(CommandVectorCreateOptions options) => Api.CreateAnchor(new Model.CommandVectorCreateRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, start: options.Start, startTime: options.StartTime));

    /// <summary>
    /// Build a `color` command from start and end RGB colors.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="color">The start field of CommandColorCreateRequest.</param>
    /// <returns>The new `color` command</returns>
    public static Model.StoryboardCommand CreateColor(double time, Model.Color4 color) =>
        CreateColor(new CommandColorCreateOptions { StartTime = time, EndTime = time, Start = color, End = color });

    /// <summary>
    /// Build a `color` command from start and end RGB colors.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startColor">The start field of CommandColorCreateRequest.</param>
    /// <param name="endColor">The end field of CommandColorCreateRequest.</param>
    /// <returns>The new `color` command</returns>
    public static Model.StoryboardCommand CreateColor(double startTime, double? endTime, Model.Color4 startColor, Model.Color4 endColor) =>
        CreateColor(new CommandColorCreateOptions { StartTime = startTime, EndTime = endTime, Start = startColor, End = endColor });

    /// <summary>
    /// Build a `color` command from start and end RGB colors.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startColor">The start field of CommandColorCreateRequest.</param>
    /// <param name="endColor">The end field of CommandColorCreateRequest.</param>
    /// <returns>The new `color` command</returns>
    public static Model.StoryboardCommand CreateColor(Model.EasingValue easing, double startTime, double? endTime, Model.Color4 startColor, Model.Color4 endColor) =>
        CreateColor(new CommandColorCreateOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startColor, End = endColor });

    /// <summary>
    /// Build a `color` command from start and end RGB colors.
    /// </summary>
    /// <param name="options">A request to build a color command (color, colorHsb).</param>
    /// <returns>The new `color` command</returns>
    public static Model.StoryboardCommand CreateColor(CommandColorCreateOptions options) => Api.CreateColor(new Model.CommandColorCreateRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, start: options.Start, startTime: options.StartTime));

    /// <summary>
    /// Build a `colorHsb` command from start and end HSB colors.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="color">The start field of CommandColorCreateRequest.</param>
    /// <returns>The new `colorHsb` command</returns>
    public static Model.StoryboardCommand CreateColorHsb(double time, Model.Color4 color) =>
        CreateColorHsb(new CommandColorCreateOptions { StartTime = time, EndTime = time, Start = color, End = color });

    /// <summary>
    /// Build a `colorHsb` command from start and end HSB colors.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startColor">The start field of CommandColorCreateRequest.</param>
    /// <param name="endColor">The end field of CommandColorCreateRequest.</param>
    /// <returns>The new `colorHsb` command</returns>
    public static Model.StoryboardCommand CreateColorHsb(double startTime, double? endTime, Model.Color4 startColor, Model.Color4 endColor) =>
        CreateColorHsb(new CommandColorCreateOptions { StartTime = startTime, EndTime = endTime, Start = startColor, End = endColor });

    /// <summary>
    /// Build a `colorHsb` command from start and end HSB colors.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startColor">The start field of CommandColorCreateRequest.</param>
    /// <param name="endColor">The end field of CommandColorCreateRequest.</param>
    /// <returns>The new `colorHsb` command</returns>
    public static Model.StoryboardCommand CreateColorHsb(Model.EasingValue easing, double startTime, double? endTime, Model.Color4 startColor, Model.Color4 endColor) =>
        CreateColorHsb(new CommandColorCreateOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startColor, End = endColor });

    /// <summary>
    /// Build a `colorHsb` command from start and end HSB colors.
    /// </summary>
    /// <param name="options">A request to build a color command (color, colorHsb).</param>
    /// <returns>The new `colorHsb` command</returns>
    public static Model.StoryboardCommand CreateColorHsb(CommandColorCreateOptions options) => Api.CreateColorHsb(new Model.CommandColorCreateRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, start: options.Start, startTime: options.StartTime));

    /// <summary>
    /// Build a storyboard command of any kind from typed start and end values.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="value">The value at the start time.</param>
    /// <returns>The new command</returns>
    public static Model.StoryboardCommand CreateCommand(Model.StoryboardCommandKind kind, double time, Model.CommandValue value) =>
        CreateCommand(new CommandCreateOptions { Kind = kind, StartTime = time, EndTime = time, Start = value, End = value });

    /// <summary>
    /// Build a storyboard command of any kind from typed start and end values.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startValue">The value at the start time.</param>
    /// <param name="endValue">The value at the end time; defaults to `start`.</param>
    /// <returns>The new command</returns>
    public static Model.StoryboardCommand CreateCommand(Model.StoryboardCommandKind kind, double startTime, double? endTime, Model.CommandValue startValue, Model.CommandValue endValue) =>
        CreateCommand(new CommandCreateOptions { Kind = kind, StartTime = startTime, EndTime = endTime, Start = startValue, End = endValue });

    /// <summary>
    /// Build a storyboard command of any kind from typed start and end values.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startValue">The value at the start time.</param>
    /// <param name="endValue">The value at the end time; defaults to `start`.</param>
    /// <returns>The new command</returns>
    public static Model.StoryboardCommand CreateCommand(Model.StoryboardCommandKind kind, Model.EasingValue easing, double startTime, double? endTime, Model.CommandValue startValue, Model.CommandValue endValue) =>
        CreateCommand(new CommandCreateOptions { Kind = kind, Easing = easing, StartTime = startTime, EndTime = endTime, Start = startValue, End = endValue });

    /// <summary>
    /// Build a storyboard command of any kind from typed start and end values.
    /// </summary>
    /// <param name="options">A request to build a command of any kind from typed endpoint values.</param>
    /// <returns>The new command</returns>
    public static Model.StoryboardCommand CreateCommand(CommandCreateOptions options) => Api.CreateCommand(new Model.CommandCreateRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, kind: options.Kind, start: options.Start, startTime: options.StartTime));

    /// <summary>
    /// Build a `fade` command from start and end opacities.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="fade">The start field of CommandScalarCreateRequest.</param>
    /// <returns>The new `fade` command</returns>
    public static Model.StoryboardCommand CreateFade(double time, double fade) =>
        CreateFade(new CommandScalarCreateOptions { StartTime = time, EndTime = time, Start = fade, End = fade });

    /// <summary>
    /// Build a `fade` command from start and end opacities.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startFade">The start field of CommandScalarCreateRequest.</param>
    /// <param name="endFade">The end field of CommandScalarCreateRequest.</param>
    /// <returns>The new `fade` command</returns>
    public static Model.StoryboardCommand CreateFade(double startTime, double? endTime, double startFade, double? endFade) =>
        CreateFade(new CommandScalarCreateOptions { StartTime = startTime, EndTime = endTime, Start = startFade, End = endFade });

    /// <summary>
    /// Build a `fade` command from start and end opacities.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startFade">The start field of CommandScalarCreateRequest.</param>
    /// <param name="endFade">The end field of CommandScalarCreateRequest.</param>
    /// <returns>The new `fade` command</returns>
    public static Model.StoryboardCommand CreateFade(Model.EasingValue easing, double startTime, double? endTime, double startFade, double? endFade) =>
        CreateFade(new CommandScalarCreateOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startFade, End = endFade });

    /// <summary>
    /// Build a `fade` command from start and end opacities.
    /// </summary>
    /// <param name="options">A request to build a scalar command (moveX, moveY, scale, rotate, fade).</param>
    /// <returns>The new `fade` command</returns>
    public static Model.StoryboardCommand CreateFade(CommandScalarCreateOptions options) => Api.CreateFade(new Model.CommandScalarCreateRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, start: options.Start, startTime: options.StartTime));

    /// <summary>
    /// Build a `move` command from start and end positions.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="position">The start field of CommandVectorCreateRequest.</param>
    /// <returns>The new `move` command</returns>
    public static Model.StoryboardCommand CreateMove(double time, Model.Vector2 position) =>
        CreateMove(new CommandVectorCreateOptions { StartTime = time, EndTime = time, Start = position, End = position });

    /// <summary>
    /// Build a `move` command from start and end positions.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startPosition">The start field of CommandVectorCreateRequest.</param>
    /// <param name="endPosition">The end field of CommandVectorCreateRequest.</param>
    /// <returns>The new `move` command</returns>
    public static Model.StoryboardCommand CreateMove(double startTime, double? endTime, Model.Vector2 startPosition, Model.Vector2 endPosition) =>
        CreateMove(new CommandVectorCreateOptions { StartTime = startTime, EndTime = endTime, Start = startPosition, End = endPosition });

    /// <summary>
    /// Build a `move` command from start and end positions.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startPosition">The start field of CommandVectorCreateRequest.</param>
    /// <param name="endPosition">The end field of CommandVectorCreateRequest.</param>
    /// <returns>The new `move` command</returns>
    public static Model.StoryboardCommand CreateMove(Model.EasingValue easing, double startTime, double? endTime, Model.Vector2 startPosition, Model.Vector2 endPosition) =>
        CreateMove(new CommandVectorCreateOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startPosition, End = endPosition });

    /// <summary>
    /// Build a `move` command from start and end positions.
    /// </summary>
    /// <param name="options">A request to build a vector command (move, scaleVec, anchor).</param>
    /// <returns>The new `move` command</returns>
    public static Model.StoryboardCommand CreateMove(CommandVectorCreateOptions options) => Api.CreateMove(new Model.CommandVectorCreateRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, start: options.Start, startTime: options.StartTime));

    /// <summary>
    /// Build a `moveX` command from start and end X positions.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="x">The start field of CommandScalarCreateRequest.</param>
    /// <returns>The new `moveX` command</returns>
    public static Model.StoryboardCommand CreateMoveX(double time, double x) =>
        CreateMoveX(new CommandScalarCreateOptions { StartTime = time, EndTime = time, Start = x, End = x });

    /// <summary>
    /// Build a `moveX` command from start and end X positions.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startX">The start field of CommandScalarCreateRequest.</param>
    /// <param name="endX">The end field of CommandScalarCreateRequest.</param>
    /// <returns>The new `moveX` command</returns>
    public static Model.StoryboardCommand CreateMoveX(double startTime, double? endTime, double startX, double? endX) =>
        CreateMoveX(new CommandScalarCreateOptions { StartTime = startTime, EndTime = endTime, Start = startX, End = endX });

    /// <summary>
    /// Build a `moveX` command from start and end X positions.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startX">The start field of CommandScalarCreateRequest.</param>
    /// <param name="endX">The end field of CommandScalarCreateRequest.</param>
    /// <returns>The new `moveX` command</returns>
    public static Model.StoryboardCommand CreateMoveX(Model.EasingValue easing, double startTime, double? endTime, double startX, double? endX) =>
        CreateMoveX(new CommandScalarCreateOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startX, End = endX });

    /// <summary>
    /// Build a `moveX` command from start and end X positions.
    /// </summary>
    /// <param name="options">A request to build a scalar command (moveX, moveY, scale, rotate, fade).</param>
    /// <returns>The new `moveX` command</returns>
    public static Model.StoryboardCommand CreateMoveX(CommandScalarCreateOptions options) => Api.CreateMoveX(new Model.CommandScalarCreateRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, start: options.Start, startTime: options.StartTime));

    /// <summary>
    /// Build a `moveY` command from start and end Y positions.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="y">The start field of CommandScalarCreateRequest.</param>
    /// <returns>The new `moveY` command</returns>
    public static Model.StoryboardCommand CreateMoveY(double time, double y) =>
        CreateMoveY(new CommandScalarCreateOptions { StartTime = time, EndTime = time, Start = y, End = y });

    /// <summary>
    /// Build a `moveY` command from start and end Y positions.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startY">The start field of CommandScalarCreateRequest.</param>
    /// <param name="endY">The end field of CommandScalarCreateRequest.</param>
    /// <returns>The new `moveY` command</returns>
    public static Model.StoryboardCommand CreateMoveY(double startTime, double? endTime, double startY, double? endY) =>
        CreateMoveY(new CommandScalarCreateOptions { StartTime = startTime, EndTime = endTime, Start = startY, End = endY });

    /// <summary>
    /// Build a `moveY` command from start and end Y positions.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startY">The start field of CommandScalarCreateRequest.</param>
    /// <param name="endY">The end field of CommandScalarCreateRequest.</param>
    /// <returns>The new `moveY` command</returns>
    public static Model.StoryboardCommand CreateMoveY(Model.EasingValue easing, double startTime, double? endTime, double startY, double? endY) =>
        CreateMoveY(new CommandScalarCreateOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startY, End = endY });

    /// <summary>
    /// Build a `moveY` command from start and end Y positions.
    /// </summary>
    /// <param name="options">A request to build a scalar command (moveX, moveY, scale, rotate, fade).</param>
    /// <returns>The new `moveY` command</returns>
    public static Model.StoryboardCommand CreateMoveY(CommandScalarCreateOptions options) => Api.CreateMoveY(new Model.CommandScalarCreateRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, start: options.Start, startTime: options.StartTime));

    /// <summary>
    /// Build a `parameter` command (additive, flipH or flipV) over a time range.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="parameter">The parameter to apply.</param>
    /// <returns>The new parameter command</returns>
    public static Model.StoryboardCommand CreateParameter(double time, Model.ParameterType parameter) =>
        CreateParameter(new CommandParameterCreateOptions { StartTime = time, EndTime = time, Parameter = parameter });

    /// <summary>
    /// Build a `parameter` command (additive, flipH or flipV) over a time range.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="parameter">The parameter to apply.</param>
    /// <returns>The new parameter command</returns>
    public static Model.StoryboardCommand CreateParameter(double startTime, double? endTime, Model.ParameterType parameter) =>
        CreateParameter(new CommandParameterCreateOptions { StartTime = startTime, EndTime = endTime, Parameter = parameter });

    /// <summary>
    /// Build a `parameter` command (additive, flipH or flipV) over a time range.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="parameter">The parameter to apply.</param>
    /// <returns>The new parameter command</returns>
    public static Model.StoryboardCommand CreateParameter(Model.EasingValue easing, double startTime, double? endTime, Model.ParameterType parameter) =>
        CreateParameter(new CommandParameterCreateOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Parameter = parameter });

    /// <summary>
    /// Build a `parameter` command (additive, flipH or flipV) over a time range.
    /// </summary>
    /// <param name="options">A request to build a parameter command (additive, flipH, flipV).</param>
    /// <returns>The new parameter command</returns>
    public static Model.StoryboardCommand CreateParameter(CommandParameterCreateOptions options) => Api.CreateParameter(new Model.CommandParameterCreateRequest(easing: options.Easing, endTime: options.EndTime, varParameter: options.Parameter, startTime: options.StartTime));

    /// <summary>
    /// Build a `rotate` command from start and end rotations in radians.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="rotation">The start field of CommandScalarCreateRequest.</param>
    /// <returns>The new `rotate` command</returns>
    public static Model.StoryboardCommand CreateRotate(double time, double rotation) =>
        CreateRotate(new CommandScalarCreateOptions { StartTime = time, EndTime = time, Start = rotation, End = rotation });

    /// <summary>
    /// Build a `rotate` command from start and end rotations in radians.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startRotation">The start field of CommandScalarCreateRequest.</param>
    /// <param name="endRotation">The end field of CommandScalarCreateRequest.</param>
    /// <returns>The new `rotate` command</returns>
    public static Model.StoryboardCommand CreateRotate(double startTime, double? endTime, double startRotation, double? endRotation) =>
        CreateRotate(new CommandScalarCreateOptions { StartTime = startTime, EndTime = endTime, Start = startRotation, End = endRotation });

    /// <summary>
    /// Build a `rotate` command from start and end rotations in radians.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startRotation">The start field of CommandScalarCreateRequest.</param>
    /// <param name="endRotation">The end field of CommandScalarCreateRequest.</param>
    /// <returns>The new `rotate` command</returns>
    public static Model.StoryboardCommand CreateRotate(Model.EasingValue easing, double startTime, double? endTime, double startRotation, double? endRotation) =>
        CreateRotate(new CommandScalarCreateOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startRotation, End = endRotation });

    /// <summary>
    /// Build a `rotate` command from start and end rotations in radians.
    /// </summary>
    /// <param name="options">A request to build a scalar command (moveX, moveY, scale, rotate, fade).</param>
    /// <returns>The new `rotate` command</returns>
    public static Model.StoryboardCommand CreateRotate(CommandScalarCreateOptions options) => Api.CreateRotate(new Model.CommandScalarCreateRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, start: options.Start, startTime: options.StartTime));

    /// <summary>
    /// Build a uniform `scale` command from start and end scales.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="scale">The start field of CommandScalarCreateRequest.</param>
    /// <returns>The new `scale` command</returns>
    public static Model.StoryboardCommand CreateScale(double time, double scale) =>
        CreateScale(new CommandScalarCreateOptions { StartTime = time, EndTime = time, Start = scale, End = scale });

    /// <summary>
    /// Build a uniform `scale` command from start and end scales.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startScale">The start field of CommandScalarCreateRequest.</param>
    /// <param name="endScale">The end field of CommandScalarCreateRequest.</param>
    /// <returns>The new `scale` command</returns>
    public static Model.StoryboardCommand CreateScale(double startTime, double? endTime, double startScale, double? endScale) =>
        CreateScale(new CommandScalarCreateOptions { StartTime = startTime, EndTime = endTime, Start = startScale, End = endScale });

    /// <summary>
    /// Build a uniform `scale` command from start and end scales.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startScale">The start field of CommandScalarCreateRequest.</param>
    /// <param name="endScale">The end field of CommandScalarCreateRequest.</param>
    /// <returns>The new `scale` command</returns>
    public static Model.StoryboardCommand CreateScale(Model.EasingValue easing, double startTime, double? endTime, double startScale, double? endScale) =>
        CreateScale(new CommandScalarCreateOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startScale, End = endScale });

    /// <summary>
    /// Build a uniform `scale` command from start and end scales.
    /// </summary>
    /// <param name="options">A request to build a scalar command (moveX, moveY, scale, rotate, fade).</param>
    /// <returns>The new `scale` command</returns>
    public static Model.StoryboardCommand CreateScale(CommandScalarCreateOptions options) => Api.CreateScale(new Model.CommandScalarCreateRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, start: options.Start, startTime: options.StartTime));

    /// <summary>
    /// Build a `scaleVec` command from start and end per-axis scales.
    /// </summary>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="scale">The start field of CommandVectorCreateRequest.</param>
    /// <returns>The new `scaleVec` command</returns>
    public static Model.StoryboardCommand CreateScaleVec(double time, Model.Vector2 scale) =>
        CreateScaleVec(new CommandVectorCreateOptions { StartTime = time, EndTime = time, Start = scale, End = scale });

    /// <summary>
    /// Build a `scaleVec` command from start and end per-axis scales.
    /// </summary>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startScale">The start field of CommandVectorCreateRequest.</param>
    /// <param name="endScale">The end field of CommandVectorCreateRequest.</param>
    /// <returns>The new `scaleVec` command</returns>
    public static Model.StoryboardCommand CreateScaleVec(double startTime, double? endTime, Model.Vector2 startScale, Model.Vector2 endScale) =>
        CreateScaleVec(new CommandVectorCreateOptions { StartTime = startTime, EndTime = endTime, Start = startScale, End = endScale });

    /// <summary>
    /// Build a `scaleVec` command from start and end per-axis scales.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds; defaults to `startTime`.</param>
    /// <param name="startScale">The start field of CommandVectorCreateRequest.</param>
    /// <param name="endScale">The end field of CommandVectorCreateRequest.</param>
    /// <returns>The new `scaleVec` command</returns>
    public static Model.StoryboardCommand CreateScaleVec(Model.EasingValue easing, double startTime, double? endTime, Model.Vector2 startScale, Model.Vector2 endScale) =>
        CreateScaleVec(new CommandVectorCreateOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Start = startScale, End = endScale });

    /// <summary>
    /// Build a `scaleVec` command from start and end per-axis scales.
    /// </summary>
    /// <param name="options">A request to build a vector command (move, scaleVec, anchor).</param>
    /// <returns>The new `scaleVec` command</returns>
    public static Model.StoryboardCommand CreateScaleVec(CommandVectorCreateOptions options) => Api.CreateScaleVec(new Model.CommandVectorCreateRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, start: options.Start, startTime: options.StartTime));

    /// <summary>
    /// Clone a command set several times, shifting each copy by an offset in milliseconds.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <returns>The command list with duplicated copies appended</returns>
    public static List<Model.StoryboardCommand> DuplicateCommands(List<Model.StoryboardCommand> commands) =>
        DuplicateCommands(new CommandDuplicateCommandsOptions { Commands = commands });

    /// <summary>
    /// Clone a command set several times, shifting each copy by an offset in milliseconds.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The command list with duplicated copies appended</returns>
    public static List<Model.StoryboardCommand> DuplicateCommands(List<Model.StoryboardCommand> commands, CommandDuplicateCommandsOptions options)
    {
        options.Commands = commands;
        return DuplicateCommands(options);
    }

    /// <summary>
    /// Clone a command set several times, shifting each copy by an offset in milliseconds.
    /// </summary>
    /// <param name="options">Clone a command set several times, shifting each copy by an offset in milliseconds.</param>
    /// <returns>The command list with duplicated copies appended</returns>
    public static List<Model.StoryboardCommand> DuplicateCommands(CommandDuplicateCommandsOptions options) => Api.DuplicateCommands(new Model.CommandDuplicateCommandsRequest(commands: options.Commands, count: options.Count, offset: options.Offset)).Value;

    /// <summary>
    /// Keep only commands matching the kind or time range.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <returns>The command list after filtering matches</returns>
    public static List<Model.StoryboardCommand> FilterCommands(List<Model.StoryboardCommand> commands) =>
        FilterCommands(new CommandFilterCommandsOptions { Commands = commands });

    /// <summary>
    /// Keep only commands matching the kind or time range.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The command list after filtering matches</returns>
    public static List<Model.StoryboardCommand> FilterCommands(List<Model.StoryboardCommand> commands, CommandFilterCommandsOptions options)
    {
        options.Commands = commands;
        return FilterCommands(options);
    }

    /// <summary>
    /// Keep only commands matching the kind or time range.
    /// </summary>
    /// <param name="options">Keep only commands matching the kind or time range.</param>
    /// <returns>The command list after filtering matches</returns>
    public static List<Model.StoryboardCommand> FilterCommands(CommandFilterCommandsOptions options) => Api.FilterCommands(new Model.CommandFilterCommandsRequest(commands: options.Commands, end: options.End, kind: options.Kind, start: options.Start)).Value;

    /// <summary>
    /// Collapse commands to a single constant span using the chosen flatten mode.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <returns>The commands flattened to a constant value or mode</returns>
    public static List<Model.StoryboardCommand> FlattenCommands(List<Model.StoryboardCommand> commands) =>
        FlattenCommands(new CommandFlattenCommandsOptions { Commands = commands });

    /// <summary>
    /// Collapse commands to a single constant span using the chosen flatten mode.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The commands flattened to a constant value or mode</returns>
    public static List<Model.StoryboardCommand> FlattenCommands(List<Model.StoryboardCommand> commands, CommandFlattenCommandsOptions options)
    {
        options.Commands = commands;
        return FlattenCommands(options);
    }

    /// <summary>
    /// Collapse commands to a single constant span using the chosen flatten mode.
    /// </summary>
    /// <param name="options">Collapse commands to a single constant span using the chosen flatten mode.</param>
    /// <returns>The commands flattened to a constant value or mode</returns>
    public static List<Model.StoryboardCommand> FlattenCommands(CommandFlattenCommandsOptions options) => Api.FlattenCommands(new Model.CommandFlattenCommandsRequest(commands: options.Commands, kind: options.Kind, mode: options.Mode, value: options.Value)).Value;

    /// <summary>
    /// Map scalar command values through a scale and offset transform.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <returns>The command list with scalar values mapped</returns>
    public static List<Model.StoryboardCommand> MapCommands(List<Model.StoryboardCommand> commands) =>
        MapCommands(new CommandMapCommandsOptions { Commands = commands });

    /// <summary>
    /// Map scalar command values through a scale and offset transform.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The command list with scalar values mapped</returns>
    public static List<Model.StoryboardCommand> MapCommands(List<Model.StoryboardCommand> commands, CommandMapCommandsOptions options)
    {
        options.Commands = commands;
        return MapCommands(options);
    }

    /// <summary>
    /// Map scalar command values through a scale and offset transform.
    /// </summary>
    /// <param name="options">Map scalar command values through a scale and offset transform.</param>
    /// <returns>The command list with scalar values mapped</returns>
    public static List<Model.StoryboardCommand> MapCommands(CommandMapCommandsOptions options) => Api.MapCommands(new Model.CommandMapCommandsRequest(commands: options.Commands, valueOffset: options.ValueOffset, valueScale: options.ValueScale)).Value;

    /// <summary>
    /// Merge adjacent continuous commands of the same kind within a tolerance.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <returns>The command list with adjacent compatible commands merged</returns>
    public static List<Model.StoryboardCommand> MergeCommands(List<Model.StoryboardCommand> commands) =>
        MergeCommands(new CommandMergeCommandsOptions { Commands = commands });

    /// <summary>
    /// Merge adjacent continuous commands of the same kind within a tolerance.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The command list with adjacent compatible commands merged</returns>
    public static List<Model.StoryboardCommand> MergeCommands(List<Model.StoryboardCommand> commands, CommandMergeCommandsOptions options)
    {
        options.Commands = commands;
        return MergeCommands(options);
    }

    /// <summary>
    /// Merge adjacent continuous commands of the same kind within a tolerance.
    /// </summary>
    /// <param name="options">Merge adjacent continuous commands of the same kind within a tolerance.</param>
    /// <returns>The command list with adjacent compatible commands merged</returns>
    public static List<Model.StoryboardCommand> MergeCommands(CommandMergeCommandsOptions options) => Api.MergeCommands(new Model.CommandMergeCommandsRequest(commands: options.Commands, tolerance: options.Tolerance)).Value;

    /// <summary>
    /// Round command times and scalar values to the requested steps.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <returns>The command list quantized in time and value</returns>
    public static List<Model.StoryboardCommand> QuantizeCommands(List<Model.StoryboardCommand> commands) =>
        QuantizeCommands(new CommandQuantizeCommandsOptions { Commands = commands });

    /// <summary>
    /// Round command times and scalar values to the requested steps.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The command list quantized in time and value</returns>
    public static List<Model.StoryboardCommand> QuantizeCommands(List<Model.StoryboardCommand> commands, CommandQuantizeCommandsOptions options)
    {
        options.Commands = commands;
        return QuantizeCommands(options);
    }

    /// <summary>
    /// Round command times and scalar values to the requested steps.
    /// </summary>
    /// <param name="options">Round command times and scalar values to the requested steps.</param>
    /// <returns>The command list quantized in time and value</returns>
    public static List<Model.StoryboardCommand> QuantizeCommands(CommandQuantizeCommandsOptions options) => Api.QuantizeCommands(new Model.CommandQuantizeCommandsRequest(commands: options.Commands, timeStep: options.TimeStep, valueStep: options.ValueStep)).Value;

    /// <summary>
    /// Add seeded jitter to command endpoint values within a range.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <returns>The command list with seeded value jitter applied</returns>
    public static List<Model.StoryboardCommand> RandomizeCommands(List<Model.StoryboardCommand> commands) =>
        RandomizeCommands(new CommandRandomizeCommandsOptions { Commands = commands });

    /// <summary>
    /// Add seeded jitter to command endpoint values within a range.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The command list with seeded value jitter applied</returns>
    public static List<Model.StoryboardCommand> RandomizeCommands(List<Model.StoryboardCommand> commands, CommandRandomizeCommandsOptions options)
    {
        options.Commands = commands;
        return RandomizeCommands(options);
    }

    /// <summary>
    /// Add seeded jitter to command endpoint values within a range.
    /// </summary>
    /// <param name="options">Add seeded jitter to command endpoint values within a range.</param>
    /// <returns>The command list with seeded value jitter applied</returns>
    public static List<Model.StoryboardCommand> RandomizeCommands(CommandRandomizeCommandsOptions options) => Api.RandomizeCommands(new Model.CommandRandomizeCommandsRequest(commands: options.Commands, max: options.Max, min: options.Min, seed: options.Seed)).Value;

    /// <summary>
    /// Remove commands matching the kind or time range.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <returns>The command list with matching commands removed</returns>
    public static List<Model.StoryboardCommand> RemoveCommands(List<Model.StoryboardCommand> commands) =>
        RemoveCommands(new CommandRemoveCommandsOptions { Commands = commands });

    /// <summary>
    /// Remove commands matching the kind or time range.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The command list with matching commands removed</returns>
    public static List<Model.StoryboardCommand> RemoveCommands(List<Model.StoryboardCommand> commands, CommandRemoveCommandsOptions options)
    {
        options.Commands = commands;
        return RemoveCommands(options);
    }

    /// <summary>
    /// Remove commands matching the kind or time range.
    /// </summary>
    /// <param name="options">Remove commands matching the kind or time range.</param>
    /// <returns>The command list with matching commands removed</returns>
    public static List<Model.StoryboardCommand> RemoveCommands(CommandRemoveCommandsOptions options) => Api.RemoveCommands(new Model.CommandRemoveCommandsRequest(commands: options.Commands, end: options.End, kind: options.Kind, start: options.Start)).Value;

    /// <summary>
    /// Reverse command order and values in time about a span.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="start">The range start.</param>
    /// <param name="end">The range end.</param>
    /// <returns>The reversed command list</returns>
    public static List<Model.StoryboardCommand> ReverseCommands(List<Model.StoryboardCommand> commands, double start, double end) =>
        ReverseCommands(new CommandReverseCommandsOptions { Commands = commands, Start = start, End = end });

    /// <summary>
    /// Reverse command order and values in time about a span.
    /// </summary>
    /// <param name="options">Reverse command order and values in time about a span.</param>
    /// <returns>The reversed command list</returns>
    public static List<Model.StoryboardCommand> ReverseCommands(CommandReverseCommandsOptions options) => Api.ReverseCommands(new Model.CommandReverseCommandsRequest(commands: options.Commands, end: options.End, start: options.Start)).Value;

    /// <summary>
    /// Scale command times about an anchor by a factor.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="factor">The scaling factor.</param>
    /// <returns>The commands with times scaled around the anchor</returns>
    public static List<Model.StoryboardCommand> ScaleCommands(List<Model.StoryboardCommand> commands, double factor) =>
        ScaleCommands(new CommandScaleCommandsOptions { Commands = commands, Factor = factor });

    /// <summary>
    /// Scale command times about an anchor by a factor.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="factor">The scaling factor.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The commands with times scaled around the anchor</returns>
    public static List<Model.StoryboardCommand> ScaleCommands(List<Model.StoryboardCommand> commands, double factor, CommandScaleCommandsOptions options)
    {
        options.Commands = commands;
        options.Factor = factor;
        return ScaleCommands(options);
    }

    /// <summary>
    /// Scale command times about an anchor by a factor.
    /// </summary>
    /// <param name="options">Scale command times about an anchor by a factor.</param>
    /// <returns>The commands with times scaled around the anchor</returns>
    public static List<Model.StoryboardCommand> ScaleCommands(CommandScaleCommandsOptions options) => Api.ScaleCommands(new Model.CommandScaleCommandsRequest(anchor: options.Anchor, commands: options.Commands, factor: options.Factor)).Value;

    /// <summary>
    /// Select commands matching a kind and/or time range without mutating the input.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <returns>The commands matching the kind and time filter</returns>
    public static List<Model.StoryboardCommand> SelectCommands(List<Model.StoryboardCommand> commands) =>
        SelectCommands(new CommandSelectCommandsOptions { Commands = commands });

    /// <summary>
    /// Select commands matching a kind and/or time range without mutating the input.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The commands matching the kind and time filter</returns>
    public static List<Model.StoryboardCommand> SelectCommands(List<Model.StoryboardCommand> commands, CommandSelectCommandsOptions options)
    {
        options.Commands = commands;
        return SelectCommands(options);
    }

    /// <summary>
    /// Select commands matching a kind and/or time range without mutating the input.
    /// </summary>
    /// <param name="options">Select commands matching a kind and/or time range without mutating the input.</param>
    /// <returns>The commands matching the kind and time filter</returns>
    public static List<Model.StoryboardCommand> SelectCommands(CommandSelectCommandsOptions options) => Api.SelectCommands(new Model.CommandSelectCommandsRequest(commands: options.Commands, end: options.End, kind: options.Kind, start: options.Start)).Value;

    /// <summary>
    /// Set the easing function on every command in the set.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="easing">The easing function.</param>
    /// <returns>The command list with the easing updated</returns>
    public static List<Model.StoryboardCommand> SetEasing(List<Model.StoryboardCommand> commands, Model.EasingValue easing) =>
        SetEasing(new CommandSetEasingOptions { Commands = commands, Easing = easing });

    /// <summary>
    /// Set the easing function on every command in the set.
    /// </summary>
    /// <param name="options">Set the easing function on every command in the set.</param>
    /// <returns>The command list with the easing updated</returns>
    public static List<Model.StoryboardCommand> SetEasing(CommandSetEasingOptions options) => Api.SetEasing(new Model.CommandSetEasingRequest(commands: options.Commands, easing: options.Easing)).Value;

    /// <summary>
    /// Shift every command's start and end time by a delta in milliseconds.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="delta">The shift delta.</param>
    /// <returns>The commands with start and end times shifted</returns>
    public static List<Model.StoryboardCommand> ShiftCommands(List<Model.StoryboardCommand> commands, double delta) =>
        ShiftCommands(new CommandShiftCommandsOptions { Commands = commands, Delta = delta });

    /// <summary>
    /// Shift every command's start and end time by a delta in milliseconds.
    /// </summary>
    /// <param name="options">Shift every command's start and end time by a delta in milliseconds.</param>
    /// <returns>The commands with start and end times shifted</returns>
    public static List<Model.StoryboardCommand> ShiftCommands(CommandShiftCommandsOptions options) => Api.ShiftCommands(new Model.CommandShiftCommandsRequest(commands: options.Commands, delta: options.Delta)).Value;

    /// <summary>
    /// Split commands spanning a time into two linear pieces.
    /// </summary>
    /// <param name="commands">The input commands.</param>
    /// <param name="at">The split time.</param>
    /// <returns>The command list split at the requested time</returns>
    public static List<Model.StoryboardCommand> SplitCommands(List<Model.StoryboardCommand> commands, double at) =>
        SplitCommands(new CommandSplitCommandsOptions { Commands = commands, At = at });

    /// <summary>
    /// Split commands spanning a time into two linear pieces.
    /// </summary>
    /// <param name="options">Split commands spanning a time into two linear pieces.</param>
    /// <returns>The command list split at the requested time</returns>
    public static List<Model.StoryboardCommand> SplitCommands(CommandSplitCommandsOptions options) => Api.SplitCommands(new Model.CommandSplitCommandsRequest(at: options.At, commands: options.Commands)).Value;
}
