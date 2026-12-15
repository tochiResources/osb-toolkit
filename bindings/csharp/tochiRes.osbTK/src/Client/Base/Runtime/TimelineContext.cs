#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The stateless OsbClient `TimelineContext` base client.
/// </summary>
public class TimelineContext
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `TimelineContext` API client bound to the stateless native bridge.</summary>
    protected static TimelineContextAPI Api =>
        new TimelineContextAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
    /// </summary>
    /// <param name="Timeline">The timeline to inspect.</param>
    /// <returns>The active beatmap selected by the timeline context</returns>
    public static Model.OptionalBeatmapResult ActiveBeatmap(Model.TimelineContextInput Timeline) =>
        ActiveBeatmap(new TimelineContextOptions { Timeline = Timeline });

    /// <summary>
    /// Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
    /// </summary>
    /// <param name="options">A timeline inspection request.</param>
    /// <returns>The active beatmap selected by the timeline context</returns>
    public static Model.OptionalBeatmapResult ActiveBeatmap(TimelineContextOptions options) => Api.ActiveBeatmap(new Model.TimelineContextRequest(options.Timeline));

    /// <summary>
    /// Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.
    /// </summary>
    /// <param name="Camera">The camera to add.</param>
    /// <param name="Timeline">The timeline to update.</param>
    /// <returns>The timeline with the camera added</returns>
    public static Model.TimelineContextInput AddCamera(Model.SceneCameraValue Camera, Model.TimelineContextInput Timeline) =>
        AddCamera(new TimelineContextAddCameraOptions { Camera = Camera, Timeline = Timeline });

    /// <summary>
    /// Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.
    /// </summary>
    /// <param name="options">Wire request for `TimelineContext.addCamera` with its payload fields.</param>
    /// <returns>The timeline with the camera added</returns>
    public static Model.TimelineContextInput AddCamera(TimelineContextAddCameraOptions options) => Api.AddCamera(new Model.TimelineContextAddCameraRequest(options.Camera, options.Timeline));

    /// <summary>
    /// Add a scene to a timeline context; scenes may belong to worlds and timelines.
    /// </summary>
    /// <param name="Scene">The scene to add.</param>
    /// <param name="Timeline">The timeline to update.</param>
    /// <returns>The timeline with the scene added</returns>
    public static Model.TimelineContextInput AddScene(Model.SceneInput Scene, Model.TimelineContextInput Timeline) =>
        AddScene(new TimelineContextAddSceneOptions { Scene = Scene, Timeline = Timeline });

    /// <summary>
    /// Add a scene to a timeline context; scenes may belong to worlds and timelines.
    /// </summary>
    /// <param name="options">Wire request for `TimelineContext.addScene` with its payload fields.</param>
    /// <returns>The timeline with the scene added</returns>
    public static Model.TimelineContextInput AddScene(TimelineContextAddSceneOptions options) => Api.AddScene(new Model.TimelineContextAddSceneRequest(options.Scene, options.Timeline));

    /// <summary>
    /// Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
    /// </summary>
    /// <param name="Beatmap">The `.osu` beatmap to assign as a difficulty.</param>
    /// <param name="Timeline">The timeline to update.</param>
    /// <returns>The timeline with the difficulty assigned</returns>
    public static Model.TimelineContextInput AssignDifficulty(Model.Beatmap Beatmap, Model.TimelineContextInput Timeline) =>
        AssignDifficulty(new TimelineContextAssignDifficultyOptions { Beatmap = Beatmap, Timeline = Timeline });

    /// <summary>
    /// Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
    /// </summary>
    /// <param name="Beatmap">The `.osu` beatmap to assign as a difficulty.</param>
    /// <param name="Timeline">The timeline to update.</param>
    /// <param name="Mapset">The target mapset name (defaults to the active mapset).</param>
    /// <returns>The timeline with the difficulty assigned</returns>
    public static Model.TimelineContextInput AssignDifficulty(Model.Beatmap Beatmap, Model.TimelineContextInput Timeline, string Mapset) =>
        AssignDifficulty(new TimelineContextAssignDifficultyOptions { Beatmap = Beatmap, Timeline = Timeline, Mapset = Mapset });

    /// <summary>
    /// Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
    /// </summary>
    /// <param name="Beatmap">The `.osu` beatmap to assign as a difficulty.</param>
    /// <param name="Timeline">The timeline to update.</param>
    /// <param name="Mapset">The target mapset name (defaults to the active mapset).</param>
    /// <param name="Select">Whether to select the newly assigned difficulty (default `true`).</param>
    /// <returns>The timeline with the difficulty assigned</returns>
    public static Model.TimelineContextInput AssignDifficulty(Model.Beatmap Beatmap, Model.TimelineContextInput Timeline, string Mapset, bool? Select) =>
        AssignDifficulty(new TimelineContextAssignDifficultyOptions { Beatmap = Beatmap, Timeline = Timeline, Mapset = Mapset, Select = Select });

    /// <summary>
    /// Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
    /// </summary>
    /// <param name="options">Wire request for `TimelineContext.assignDifficulty` with its payload fields.</param>
    /// <returns>The timeline with the difficulty assigned</returns>
    public static Model.TimelineContextInput AssignDifficulty(TimelineContextAssignDifficultyOptions options) => Api.AssignDifficulty(new Model.TimelineContextAssignDifficultyRequest(options.Beatmap, options.Mapset, options.Select, options.Timeline));

    /// <summary>
    /// Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
    /// </summary>
    /// <param name="Mapset">The mapset to assign (replaces a same-named mapset).</param>
    /// <param name="Timeline">The timeline to update.</param>
    /// <returns>The timeline with the mapset assigned</returns>
    public static Model.TimelineContextInput AssignMapset(Model.MapsetInput Mapset, Model.TimelineContextInput Timeline) =>
        AssignMapset(new TimelineContextAssignMapsetOptions { Mapset = Mapset, Timeline = Timeline });

    /// <summary>
    /// Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
    /// </summary>
    /// <param name="Mapset">The mapset to assign (replaces a same-named mapset).</param>
    /// <param name="Timeline">The timeline to update.</param>
    /// <param name="Select">Whether to select the newly assigned mapset (default `true`).</param>
    /// <returns>The timeline with the mapset assigned</returns>
    public static Model.TimelineContextInput AssignMapset(Model.MapsetInput Mapset, Model.TimelineContextInput Timeline, bool? Select) =>
        AssignMapset(new TimelineContextAssignMapsetOptions { Mapset = Mapset, Timeline = Timeline, Select = Select });

    /// <summary>
    /// Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
    /// </summary>
    /// <param name="options">Wire request for `TimelineContext.assignMapset` with its payload fields.</param>
    /// <returns>The timeline with the mapset assigned</returns>
    public static Model.TimelineContextInput AssignMapset(TimelineContextAssignMapsetOptions options) => Api.AssignMapset(new Model.TimelineContextAssignMapsetRequest(options.Mapset, options.Select, options.Timeline));

    /// <summary>
    /// Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
    /// </summary>
    /// <param name="Timeline">The timeline to inspect.</param>
    /// <returns>The timeline context information</returns>
    public static Model.TimelineContextInfo ContextInfo(Model.TimelineContextInput Timeline) =>
        ContextInfo(new TimelineContextTimeOptions { Timeline = Timeline });

    /// <summary>
    /// Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
    /// </summary>
    /// <param name="Timeline">The timeline to inspect.</param>
    /// <param name="Time">The time in milliseconds used for the BPM sample (default `0`).</param>
    /// <returns>The timeline context information</returns>
    public static Model.TimelineContextInfo ContextInfo(Model.TimelineContextInput Timeline, double? Time) =>
        ContextInfo(new TimelineContextTimeOptions { Timeline = Timeline, Time = Time });

    /// <summary>
    /// Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
    /// </summary>
    /// <param name="options">A timeline context info query at a time.</param>
    /// <returns>The timeline context information</returns>
    public static Model.TimelineContextInfo ContextInfo(TimelineContextTimeOptions options) => Api.ContextInfo(new Model.TimelineContextTimeRequest(options.Time, options.Timeline));

    /// <summary>
    /// Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
    /// </summary>
    /// <returns>The new timeline context</returns>
    public static Model.TimelineContextInput Create() =>
        Create(new TimelineContextCreateOptions {  });

    /// <summary>
    /// Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
    /// </summary>
    /// <param name="EndTime">The timeline's end time in milliseconds.</param>
    /// <returns>The new timeline context</returns>
    public static Model.TimelineContextInput Create(double? EndTime) =>
        Create(new TimelineContextCreateOptions { EndTime = EndTime });

    /// <summary>
    /// Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
    /// </summary>
    /// <param name="EndTime">The timeline's end time in milliseconds.</param>
    /// <param name="Index">The timeline's selection index.</param>
    /// <returns>The new timeline context</returns>
    public static Model.TimelineContextInput Create(double? EndTime, int? Index) =>
        Create(new TimelineContextCreateOptions { EndTime = EndTime, Index = Index });

    /// <summary>
    /// Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
    /// </summary>
    /// <param name="EndTime">The timeline's end time in milliseconds.</param>
    /// <param name="Index">The timeline's selection index.</param>
    /// <param name="Name">An optional label for the timeline.</param>
    /// <returns>The new timeline context</returns>
    public static Model.TimelineContextInput Create(double? EndTime, int? Index, string Name) =>
        Create(new TimelineContextCreateOptions { EndTime = EndTime, Index = Index, Name = Name });

    /// <summary>
    /// Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
    /// </summary>
    /// <param name="EndTime">The timeline's end time in milliseconds.</param>
    /// <param name="Index">The timeline's selection index.</param>
    /// <param name="Name">An optional label for the timeline.</param>
    /// <param name="StartTime">The timeline's start time in milliseconds.</param>
    /// <returns>The new timeline context</returns>
    public static Model.TimelineContextInput Create(double? EndTime, int? Index, string Name, double? StartTime) =>
        Create(new TimelineContextCreateOptions { EndTime = EndTime, Index = Index, Name = Name, StartTime = StartTime });

    /// <summary>
    /// Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
    /// </summary>
    /// <param name="options">Wire request for `TimelineContext.create` with its payload fields.</param>
    /// <returns>The new timeline context</returns>
    public static Model.TimelineContextInput Create(TimelineContextCreateOptions options) => Api.Create(new Model.TimelineContextCreateRequest(options.EndTime, options.Index, options.Name, options.StartTime));

    /// <summary>
    /// Switch a timeline's active .osu difficulty by name.
    /// </summary>
    /// <param name="Difficulty">The difficulty name (`.osu` `version`) to activate.</param>
    /// <param name="Timeline">The timeline to update.</param>
    /// <returns>The timeline with the difficulty selected</returns>
    public static Model.TimelineContextInput SelectDifficulty(string Difficulty, Model.TimelineContextInput Timeline) =>
        SelectDifficulty(new TimelineContextSelectDifficultyOptions { Difficulty = Difficulty, Timeline = Timeline });

    /// <summary>
    /// Switch a timeline's active .osu difficulty by name.
    /// </summary>
    /// <param name="Difficulty">The difficulty name (`.osu` `version`) to activate.</param>
    /// <param name="Timeline">The timeline to update.</param>
    /// <param name="Mapset">The mapset name (defaults to the active mapset).</param>
    /// <returns>The timeline with the difficulty selected</returns>
    public static Model.TimelineContextInput SelectDifficulty(string Difficulty, Model.TimelineContextInput Timeline, string Mapset) =>
        SelectDifficulty(new TimelineContextSelectDifficultyOptions { Difficulty = Difficulty, Timeline = Timeline, Mapset = Mapset });

    /// <summary>
    /// Switch a timeline's active .osu difficulty by name.
    /// </summary>
    /// <param name="options">Wire request for `TimelineContext.selectDifficulty` with its payload fields.</param>
    /// <returns>The timeline with the difficulty selected</returns>
    public static Model.TimelineContextInput SelectDifficulty(TimelineContextSelectDifficultyOptions options) => Api.SelectDifficulty(new Model.TimelineContextSelectDifficultyRequest(options.Difficulty, options.Mapset, options.Timeline));

    /// <summary>
    /// Switch a timeline's active mapset by name.
    /// </summary>
    /// <param name="Name">The mapset name to activate.</param>
    /// <param name="Timeline">The timeline to update.</param>
    /// <returns>The timeline with the mapset selected</returns>
    public static Model.TimelineContextInput SelectMapset(string Name, Model.TimelineContextInput Timeline) =>
        SelectMapset(new TimelineContextSelectMapsetOptions { Name = Name, Timeline = Timeline });

    /// <summary>
    /// Switch a timeline's active mapset by name.
    /// </summary>
    /// <param name="options">Wire request for `TimelineContext.selectMapset` with its payload fields.</param>
    /// <returns>The timeline with the mapset selected</returns>
    public static Model.TimelineContextInput SelectMapset(TimelineContextSelectMapsetOptions options) => Api.SelectMapset(new Model.TimelineContextSelectMapsetRequest(options.Name, options.Timeline));
}
