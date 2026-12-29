#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `TimelineContext` base client.
/// </summary>
public abstract class TimelineContext
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `TimelineContext` API client bound to the stateless native bridge.</summary>
    protected static TimelineContextAPI Api =>
        new TimelineContextAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
    /// </summary>
    /// <param name="timeline">The timeline to inspect.</param>
    /// <returns>The active beatmap selected by the timeline context</returns>
    public static Model.OptionalBeatmapResult ActiveBeatmap(Model.TimelineContext timeline) =>
        ActiveBeatmap(new TimelineContextOptions { Timeline = timeline });

    /// <summary>
    /// Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
    /// </summary>
    /// <param name="options">A timeline inspection request.</param>
    /// <returns>The active beatmap selected by the timeline context</returns>
    public static Model.OptionalBeatmapResult ActiveBeatmap(TimelineContextOptions options) => Api.ActiveBeatmap(new Model.TimelineContextRequest(timeline: options.Timeline));

    /// <summary>
    /// Add a scene to a timeline context; scenes may belong to worlds and timelines.
    /// </summary>
    /// <param name="timeline">The timeline to update.</param>
    /// <param name="scene">The scene to add.</param>
    /// <returns>The timeline with the scene added</returns>
    public static Model.TimelineContext AddScene(Model.TimelineContext timeline, Model.Scene scene) =>
        AddScene(new TimelineContextAddSceneOptions { Timeline = timeline, Scene = scene });

    /// <summary>
    /// Add a scene to a timeline context; scenes may belong to worlds and timelines.
    /// </summary>
    /// <param name="options">Wire request for `TimelineContext.addScene` with its payload fields.</param>
    /// <returns>The timeline with the scene added</returns>
    public static Model.TimelineContext AddScene(TimelineContextAddSceneOptions options) => Api.AddScene(new Model.TimelineContextAddSceneRequest(scene: options.Scene, timeline: options.Timeline));

    /// <summary>
    /// Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
    /// </summary>
    /// <param name="timeline">The timeline to update.</param>
    /// <param name="beatmap">The `.osu` beatmap to assign as a difficulty.</param>
    /// <returns>The timeline with the difficulty assigned</returns>
    public static Model.TimelineContext AssignDifficulty(Model.TimelineContext timeline, Model.Beatmap beatmap) =>
        AssignDifficulty(new TimelineContextAssignDifficultyOptions { Timeline = timeline, Beatmap = beatmap });

    /// <summary>
    /// Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
    /// </summary>
    /// <param name="timeline">The timeline to update.</param>
    /// <param name="beatmap">The `.osu` beatmap to assign as a difficulty.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The timeline with the difficulty assigned</returns>
    public static Model.TimelineContext AssignDifficulty(Model.TimelineContext timeline, Model.Beatmap beatmap, TimelineContextAssignDifficultyOptions options)
    {
        options.Timeline = timeline;
        options.Beatmap = beatmap;
        return AssignDifficulty(options);
    }

    /// <summary>
    /// Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
    /// </summary>
    /// <param name="options">Wire request for `TimelineContext.assignDifficulty` with its payload fields.</param>
    /// <returns>The timeline with the difficulty assigned</returns>
    public static Model.TimelineContext AssignDifficulty(TimelineContextAssignDifficultyOptions options) => Api.AssignDifficulty(new Model.TimelineContextAssignDifficultyRequest(beatmap: options.Beatmap, mapset: options.Mapset, select: options.Select, timeline: options.Timeline));

    /// <summary>
    /// Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
    /// </summary>
    /// <param name="timeline">The timeline to update.</param>
    /// <param name="mapset">The mapset to assign (replaces a same-named mapset).</param>
    /// <returns>The timeline with the mapset assigned</returns>
    public static Model.TimelineContext AssignMapset(Model.TimelineContext timeline, Model.Mapset mapset) =>
        AssignMapset(new TimelineContextAssignMapsetOptions { Timeline = timeline, Mapset = mapset });

    /// <summary>
    /// Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
    /// </summary>
    /// <param name="timeline">The timeline to update.</param>
    /// <param name="mapset">The mapset to assign (replaces a same-named mapset).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The timeline with the mapset assigned</returns>
    public static Model.TimelineContext AssignMapset(Model.TimelineContext timeline, Model.Mapset mapset, TimelineContextAssignMapsetOptions options)
    {
        options.Timeline = timeline;
        options.Mapset = mapset;
        return AssignMapset(options);
    }

    /// <summary>
    /// Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
    /// </summary>
    /// <param name="options">Wire request for `TimelineContext.assignMapset` with its payload fields.</param>
    /// <returns>The timeline with the mapset assigned</returns>
    public static Model.TimelineContext AssignMapset(TimelineContextAssignMapsetOptions options) => Api.AssignMapset(new Model.TimelineContextAssignMapsetRequest(mapset: options.Mapset, select: options.Select, timeline: options.Timeline));

    /// <summary>
    /// Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
    /// </summary>
    /// <param name="timeline">The timeline to inspect.</param>
    /// <returns>The timeline context information</returns>
    public static Model.TimelineContextInfo ContextInfo(Model.TimelineContext timeline) =>
        ContextInfo(new TimelineContextTimeOptions { Timeline = timeline });

    /// <summary>
    /// Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
    /// </summary>
    /// <param name="timeline">The timeline to inspect.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The timeline context information</returns>
    public static Model.TimelineContextInfo ContextInfo(Model.TimelineContext timeline, TimelineContextTimeOptions options)
    {
        options.Timeline = timeline;
        return ContextInfo(options);
    }

    /// <summary>
    /// Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
    /// </summary>
    /// <param name="options">A timeline context info query at a time.</param>
    /// <returns>The timeline context information</returns>
    public static Model.TimelineContextInfo ContextInfo(TimelineContextTimeOptions options) => Api.ContextInfo(new Model.TimelineContextTimeRequest(time: options.Time, timeline: options.Timeline));

    /// <summary>
    /// Create an empty timeline context that can host scenes, mapsets and difficulties.
    /// </summary>
    /// <returns>The new timeline context</returns>
    public static Model.TimelineContext Create() =>
        Create(new TimelineContextCreateOptions {  });

    /// <summary>
    /// Create an empty timeline context that can host scenes, mapsets and difficulties.
    /// </summary>
    /// <param name="endTime">The timeline's end time in milliseconds.</param>
    /// <returns>The new timeline context</returns>
    public static Model.TimelineContext Create(double? endTime) =>
        Create(new TimelineContextCreateOptions { EndTime = endTime });

    /// <summary>
    /// Create an empty timeline context that can host scenes, mapsets and difficulties.
    /// </summary>
    /// <param name="endTime">The timeline's end time in milliseconds.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The new timeline context</returns>
    public static Model.TimelineContext Create(double? endTime, TimelineContextCreateOptions options)
    {
        options.EndTime = endTime;
        return Create(options);
    }

    /// <summary>
    /// Create an empty timeline context that can host scenes, mapsets and difficulties.
    /// </summary>
    /// <param name="options">Wire request for `TimelineContext.create` with its payload fields.</param>
    /// <returns>The new timeline context</returns>
    public static Model.TimelineContext Create(TimelineContextCreateOptions options) => Api.Create(new Model.TimelineContextCreateRequest(endTime: options.EndTime, index: options.Index, name: options.Name, startTime: options.StartTime));

    /// <summary>
    /// Switch a timeline's active .osu difficulty by name.
    /// </summary>
    /// <param name="timeline">The timeline to update.</param>
    /// <param name="difficulty">The difficulty name (`.osu` `version`) to activate.</param>
    /// <returns>The timeline with the difficulty selected</returns>
    public static Model.TimelineContext SelectDifficulty(Model.TimelineContext timeline, string difficulty) =>
        SelectDifficulty(new TimelineContextSelectDifficultyOptions { Timeline = timeline, Difficulty = difficulty });

    /// <summary>
    /// Switch a timeline's active .osu difficulty by name.
    /// </summary>
    /// <param name="timeline">The timeline to update.</param>
    /// <param name="difficulty">The difficulty name (`.osu` `version`) to activate.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The timeline with the difficulty selected</returns>
    public static Model.TimelineContext SelectDifficulty(Model.TimelineContext timeline, string difficulty, TimelineContextSelectDifficultyOptions options)
    {
        options.Timeline = timeline;
        options.Difficulty = difficulty;
        return SelectDifficulty(options);
    }

    /// <summary>
    /// Switch a timeline's active .osu difficulty by name.
    /// </summary>
    /// <param name="options">Wire request for `TimelineContext.selectDifficulty` with its payload fields.</param>
    /// <returns>The timeline with the difficulty selected</returns>
    public static Model.TimelineContext SelectDifficulty(TimelineContextSelectDifficultyOptions options) => Api.SelectDifficulty(new Model.TimelineContextSelectDifficultyRequest(difficulty: options.Difficulty, mapset: options.Mapset, timeline: options.Timeline));

    /// <summary>
    /// Switch a timeline's active mapset by name.
    /// </summary>
    /// <param name="timeline">The timeline to update.</param>
    /// <param name="name">The mapset name to activate.</param>
    /// <returns>The timeline with the mapset selected</returns>
    public static Model.TimelineContext SelectMapset(Model.TimelineContext timeline, string name) =>
        SelectMapset(new TimelineContextSelectMapsetOptions { Timeline = timeline, Name = name });

    /// <summary>
    /// Switch a timeline's active mapset by name.
    /// </summary>
    /// <param name="options">Wire request for `TimelineContext.selectMapset` with its payload fields.</param>
    /// <returns>The timeline with the mapset selected</returns>
    public static Model.TimelineContext SelectMapset(TimelineContextSelectMapsetOptions options) => Api.SelectMapset(new Model.TimelineContextSelectMapsetRequest(name: options.Name, timeline: options.Timeline));
}
