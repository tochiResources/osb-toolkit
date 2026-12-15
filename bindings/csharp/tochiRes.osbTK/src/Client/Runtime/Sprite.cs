#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Sprite` client.
/// </summary>
public class Sprite
{
    private readonly SpriteAPI api;
    protected readonly int layer;
    protected readonly int sprite;

    public Sprite(SpriteAPI api, int layer, int sprite)
    {
        this.api = api;
        this.layer = layer;
        this.sprite = sprite;
    }

    public static bool InstanceOf(object value) => value is Sprite;

    /// <summary>
    /// Clear all commands on a sprite, optionally within a time range.
    /// </summary>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands() =>
        this.ClearAllCommands(new SpriteClearOptions {  });

    /// <summary>
    /// Clear all commands on a sprite, optionally within a time range.
    /// </summary>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(bool? CleanCut) =>
        this.ClearAllCommands(new SpriteClearOptions { CleanCut = CleanCut });

    /// <summary>
    /// Clear all commands on a sprite, optionally within a time range.
    /// </summary>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <param name="FromTime">The range start in milliseconds (unbounded when omitted).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(bool? CleanCut, double? FromTime) =>
        this.ClearAllCommands(new SpriteClearOptions { CleanCut = CleanCut, FromTime = FromTime });

    /// <summary>
    /// Clear all commands on a sprite, optionally within a time range.
    /// </summary>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <param name="FromTime">The range start in milliseconds (unbounded when omitted).</param>
    /// <param name="ToTime">The range end in milliseconds (unbounded when omitted).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(bool? CleanCut, double? FromTime, double? ToTime) =>
        this.ClearAllCommands(new SpriteClearOptions { CleanCut = CleanCut, FromTime = FromTime, ToTime = ToTime });

    /// <summary>
    /// Clear all commands on a sprite, optionally within a time range.
    /// </summary>
    /// <param name="options">Clear all commands on a sprite, optionally within a time range.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(SpriteClearOptions options) => api.ClearAllCommands(new Model.SpriteClearRequest(options.CleanCut, options.FromTime, this.layer, this.sprite, options.ToTime)).Value;

    /// <summary>
    /// Clear commands of one kind on a sprite, optionally within a time range.
    /// </summary>
    /// <param name="Kind">The command kind to clear.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind Kind) =>
        this.ClearCommands(new SpriteClearCommandsOptions { Kind = Kind });

    /// <summary>
    /// Clear commands of one kind on a sprite, optionally within a time range.
    /// </summary>
    /// <param name="Kind">The command kind to clear.</param>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind Kind, bool? CleanCut) =>
        this.ClearCommands(new SpriteClearCommandsOptions { Kind = Kind, CleanCut = CleanCut });

    /// <summary>
    /// Clear commands of one kind on a sprite, optionally within a time range.
    /// </summary>
    /// <param name="Kind">The command kind to clear.</param>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <param name="FromTime">The range start in milliseconds (unbounded when omitted).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind Kind, bool? CleanCut, double? FromTime) =>
        this.ClearCommands(new SpriteClearCommandsOptions { Kind = Kind, CleanCut = CleanCut, FromTime = FromTime });

    /// <summary>
    /// Clear commands of one kind on a sprite, optionally within a time range.
    /// </summary>
    /// <param name="Kind">The command kind to clear.</param>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <param name="FromTime">The range start in milliseconds (unbounded when omitted).</param>
    /// <param name="ToTime">The range end in milliseconds (unbounded when omitted).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind Kind, bool? CleanCut, double? FromTime, double? ToTime) =>
        this.ClearCommands(new SpriteClearCommandsOptions { Kind = Kind, CleanCut = CleanCut, FromTime = FromTime, ToTime = ToTime });

    /// <summary>
    /// Clear commands of one kind on a sprite, optionally within a time range.
    /// </summary>
    /// <param name="options">Clear commands of one kind on a sprite, optionally within a time range.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(SpriteClearCommandsOptions options) => api.ClearCommands(new Model.SpriteClearCommandsRequest(options.CleanCut, options.FromTime, options.Kind, this.layer, this.sprite, options.ToTime)).Value;

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing) =>
        this.Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing });

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start) =>
        this.Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start });

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    /// <param name="End">The end value (scalar, point or color).</param>
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End) =>
        this.Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End });

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    /// <param name="End">The end value (scalar, point or color).</param>
    /// <param name="Parameter">The parameter kind for a `parameter` command.</param>
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter) =>
        this.Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End, Parameter = Parameter });

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    /// <param name="End">The end value (scalar, point or color).</param>
    /// <param name="Parameter">The parameter kind for a `parameter` command.</param>
    /// <param name="CubicBezier">An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.</param>
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter, List<double> CubicBezier) =>
        this.Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End, Parameter = Parameter, CubicBezier = CubicBezier });

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    /// <param name="End">The end value (scalar, point or color).</param>
    /// <param name="Parameter">The parameter kind for a `parameter` command.</param>
    /// <param name="CubicBezier">An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.</param>
    /// <param name="EndValue">A typed end value (preferred over the legacy raw `end` field).</param>
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter, List<double> CubicBezier, Model.CommandValue EndValue) =>
        this.Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End, Parameter = Parameter, CubicBezier = CubicBezier, EndValue = EndValue });

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    /// <param name="End">The end value (scalar, point or color).</param>
    /// <param name="Parameter">The parameter kind for a `parameter` command.</param>
    /// <param name="CubicBezier">An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.</param>
    /// <param name="EndValue">A typed end value (preferred over the legacy raw `end` field).</param>
    /// <param name="StartValue">A typed start value (preferred over the legacy raw `start` field).</param>
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter, List<double> CubicBezier, Model.CommandValue EndValue, Model.CommandValue StartValue) =>
        this.Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End, Parameter = Parameter, CubicBezier = CubicBezier, EndValue = EndValue, StartValue = StartValue });

    /// <summary>
    /// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
    /// </summary>
    /// <param name="options">A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.</param>
    public Sprite Command(CommandOptions options)
    {
        api.Command(new Model.CommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, options.EndValue, options.Kind, this.layer, options.Parameter, this.sprite, options.Start, options.StartTime, options.StartValue));
        return this;
    }

    /// <summary>
    /// A sprite handle pair.
    /// </summary>
    /// <returns>The sprite's command counts, costs, bounds and diagnostics</returns>
    public Model.SpriteCommandStats CommandStats() => api.CommandStats(new Model.HandleRequest(this.layer, this.sprite));

    /// <summary>
    /// A sprite handle pair.
    /// </summary>
    /// <returns>The sprite's commands, loops and triggers</returns>
    public Model.SpriteCommandsResult Commands() => api.Commands(new Model.HandleRequest(this.layer, this.sprite));

    /// <summary>
    /// A sprite handle pair.
    /// </summary>
    public Sprite EndGroup()
    {
        api.EndGroup(new Model.HandleRequest(this.layer, this.sprite));
        return this;
    }

    /// <summary>
    /// An instance screen-bounds query.
    /// </summary>
    /// <param name="Size">The sprite's bitmap size in pixels.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Whether the sprite's sampled bounds intersect the screen</returns>
    public bool InScreenBounds(Model.Vector2 Size, double Time) =>
        this.InScreenBounds(new SpriteBoundsOptions { Size = Size, Time = Time });

    /// <summary>
    /// An instance screen-bounds query.
    /// </summary>
    /// <param name="Size">The sprite's bitmap size in pixels.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Bounds">A custom storyboard bounds rectangle (defaults to the widescreen area).</param>
    /// <returns>Whether the sprite's sampled bounds intersect the screen</returns>
    public bool InScreenBounds(Model.Vector2 Size, double Time, Model.Box2 Bounds) =>
        this.InScreenBounds(new SpriteBoundsOptions { Size = Size, Time = Time, Bounds = Bounds });

    /// <summary>
    /// An instance screen-bounds query.
    /// </summary>
    /// <param name="Size">The sprite's bitmap size in pixels.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Bounds">A custom storyboard bounds rectangle (defaults to the widescreen area).</param>
    /// <param name="OriginOffset">An additional origin offset in texture pixels.</param>
    /// <returns>Whether the sprite's sampled bounds intersect the screen</returns>
    public bool InScreenBounds(Model.Vector2 Size, double Time, Model.Box2 Bounds, Model.Vector2 OriginOffset) =>
        this.InScreenBounds(new SpriteBoundsOptions { Size = Size, Time = Time, Bounds = Bounds, OriginOffset = OriginOffset });

    /// <summary>
    /// An instance screen-bounds query.
    /// </summary>
    /// <param name="options">An instance screen-bounds query.</param>
    /// <returns>Whether the sprite's sampled bounds intersect the screen</returns>
    public bool InScreenBounds(SpriteBoundsOptions options) => api.InScreenBounds(new Model.SpriteBoundsRequest(options.Bounds, this.layer, options.OriginOffset, options.Size, this.sprite, options.Time)).Value;

    /// <summary>
    /// A sprite handle pair.
    /// </summary>
    /// <returns>The sprite's initial state</returns>
    public Model.SpriteInfo Info() => api.Info(new Model.HandleRequest(this.layer, this.sprite));

    /// <summary>
    /// A sprite handle pair plus a sample time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Whether any command is active at the time</returns>
    public bool IsActive(double Time) =>
        this.IsActive(new SpriteTimeOptions { Time = Time });

    /// <summary>
    /// A sprite handle pair plus a sample time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>Whether any command is active at the time</returns>
    public bool IsActive(SpriteTimeOptions options) => api.IsActive(new Model.SpriteTimeRequest(this.layer, this.sprite, options.Time)).Value;

    /// <summary>
    /// Set a sprite's excluded flag.
    /// </summary>
    /// <param name="Exclude">Whether the sprite is excluded from output.</param>
    public Sprite SetExclude(bool Exclude) =>
        this.SetExclude(new SpriteExcludeOptions { Exclude = Exclude });

    /// <summary>
    /// Set a sprite's excluded flag.
    /// </summary>
    /// <param name="options">Set a sprite's excluded flag.</param>
    public Sprite SetExclude(SpriteExcludeOptions options)
    {
        api.SetExclude(new Model.SpriteExcludeRequest(options.Exclude, this.layer, this.sprite));
        return this;
    }

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState() =>
        this.SetInitialState(new SpriteInitialStateOptions {  });

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive });

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color });

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <param name="CommandSplitThreshold">The new command split threshold.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color, double? CommandSplitThreshold) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color, CommandSplitThreshold = CommandSplitThreshold });

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <param name="CommandSplitThreshold">The new command split threshold.</param>
    /// <param name="Exclude">The new excluded flag.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color, double? CommandSplitThreshold, bool? Exclude) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Exclude = Exclude });

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <param name="CommandSplitThreshold">The new command split threshold.</param>
    /// <param name="Exclude">The new excluded flag.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Exclude = Exclude, FlipH = FlipH });

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <param name="CommandSplitThreshold">The new command split threshold.</param>
    /// <param name="Exclude">The new excluded flag.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <param name="FlipV">The new initial vertical-flip flag.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Exclude = Exclude, FlipH = FlipH, FlipV = FlipV });

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <param name="CommandSplitThreshold">The new command split threshold.</param>
    /// <param name="Exclude">The new excluded flag.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <param name="FlipV">The new initial vertical-flip flag.</param>
    /// <param name="Name">The new sprite name.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV, string Name) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Exclude = Exclude, FlipH = FlipH, FlipV = FlipV, Name = Name });

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <param name="CommandSplitThreshold">The new command split threshold.</param>
    /// <param name="Exclude">The new excluded flag.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <param name="FlipV">The new initial vertical-flip flag.</param>
    /// <param name="Name">The new sprite name.</param>
    /// <param name="Opacity">The new initial opacity in `0..=1`.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV, string Name, double? Opacity) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Exclude = Exclude, FlipH = FlipH, FlipV = FlipV, Name = Name, Opacity = Opacity });

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <param name="CommandSplitThreshold">The new command split threshold.</param>
    /// <param name="Exclude">The new excluded flag.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <param name="FlipV">The new initial vertical-flip flag.</param>
    /// <param name="Name">The new sprite name.</param>
    /// <param name="Opacity">The new initial opacity in `0..=1`.</param>
    /// <param name="Origin">The new anchor origin.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV, string Name, double? Opacity, Model.OsbOrigin? Origin) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Exclude = Exclude, FlipH = FlipH, FlipV = FlipV, Name = Name, Opacity = Opacity, Origin = Origin });

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <param name="CommandSplitThreshold">The new command split threshold.</param>
    /// <param name="Exclude">The new excluded flag.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <param name="FlipV">The new initial vertical-flip flag.</param>
    /// <param name="Name">The new sprite name.</param>
    /// <param name="Opacity">The new initial opacity in `0..=1`.</param>
    /// <param name="Origin">The new anchor origin.</param>
    /// <param name="Position">The new initial position.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV, string Name, double? Opacity, Model.OsbOrigin? Origin, Model.Vector2 Position) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Exclude = Exclude, FlipH = FlipH, FlipV = FlipV, Name = Name, Opacity = Opacity, Origin = Origin, Position = Position });

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <param name="CommandSplitThreshold">The new command split threshold.</param>
    /// <param name="Exclude">The new excluded flag.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <param name="FlipV">The new initial vertical-flip flag.</param>
    /// <param name="Name">The new sprite name.</param>
    /// <param name="Opacity">The new initial opacity in `0..=1`.</param>
    /// <param name="Origin">The new anchor origin.</param>
    /// <param name="Position">The new initial position.</param>
    /// <param name="Rotation">The new initial rotation in radians.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV, string Name, double? Opacity, Model.OsbOrigin? Origin, Model.Vector2 Position, double? Rotation) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Exclude = Exclude, FlipH = FlipH, FlipV = FlipV, Name = Name, Opacity = Opacity, Origin = Origin, Position = Position, Rotation = Rotation });

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <param name="CommandSplitThreshold">The new command split threshold.</param>
    /// <param name="Exclude">The new excluded flag.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <param name="FlipV">The new initial vertical-flip flag.</param>
    /// <param name="Name">The new sprite name.</param>
    /// <param name="Opacity">The new initial opacity in `0..=1`.</param>
    /// <param name="Origin">The new anchor origin.</param>
    /// <param name="Position">The new initial position.</param>
    /// <param name="Rotation">The new initial rotation in radians.</param>
    /// <param name="Scale">The new initial scale.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV, string Name, double? Opacity, Model.OsbOrigin? Origin, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Exclude = Exclude, FlipH = FlipH, FlipV = FlipV, Name = Name, Opacity = Opacity, Origin = Origin, Position = Position, Rotation = Rotation, Scale = Scale });

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <param name="CommandSplitThreshold">The new command split threshold.</param>
    /// <param name="Exclude">The new excluded flag.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <param name="FlipV">The new initial vertical-flip flag.</param>
    /// <param name="Name">The new sprite name.</param>
    /// <param name="Opacity">The new initial opacity in `0..=1`.</param>
    /// <param name="Origin">The new anchor origin.</param>
    /// <param name="Position">The new initial position.</param>
    /// <param name="Rotation">The new initial rotation in radians.</param>
    /// <param name="Scale">The new initial scale.</param>
    /// <param name="TexturePath">The new texture path.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV, string Name, double? Opacity, Model.OsbOrigin? Origin, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale, string TexturePath) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Exclude = Exclude, FlipH = FlipH, FlipV = FlipV, Name = Name, Opacity = Opacity, Origin = Origin, Position = Position, Rotation = Rotation, Scale = Scale, TexturePath = TexturePath });

    /// <summary>
    /// Update a sprite's initial state, name or exclusion flag.
    /// </summary>
    /// <param name="options">Update a sprite's initial state, name or exclusion flag.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(SpriteInitialStateOptions options) => api.SetInitialState(new Model.SpriteInitialStateRequest(options.Additive, options.Color, options.CommandSplitThreshold, options.Exclude, options.FlipH, options.FlipV, this.layer, options.Name, options.Opacity, options.Origin, options.Position, options.Rotation, options.Scale, this.sprite, options.TexturePath));

    /// <summary>
    /// Set a sprite's name.
    /// </summary>
    /// <param name="Name">The new sprite name.</param>
    public Sprite SetName(string Name) =>
        this.SetName(new SpriteNameOptions { Name = Name });

    /// <summary>
    /// Set a sprite's name.
    /// </summary>
    /// <param name="options">Set a sprite's name.</param>
    public Sprite SetName(SpriteNameOptions options)
    {
        api.SetName(new Model.SpriteNameRequest(this.layer, options.Name, this.sprite));
        return this;
    }

    /// <summary>
    /// Start a loop group.
    /// </summary>
    /// <param name="StartTime">The loop start time in milliseconds.</param>
    /// <param name="Count">The number of iterations.</param>
    public Sprite StartLoopGroup(double StartTime, double Count) =>
        this.StartLoopGroup(new StartLoopGroupOptions { StartTime = StartTime, Count = Count });

    /// <summary>
    /// Start a loop group.
    /// </summary>
    /// <param name="options">Start a loop group.</param>
    public Sprite StartLoopGroup(StartLoopGroupOptions options)
    {
        api.StartLoopGroup(new Model.StartLoopGroupRequest(options.Count, this.layer, this.sprite, options.StartTime));
        return this;
    }

    /// <summary>
    /// Start a trigger group.
    /// </summary>
    /// <param name="Name">The trigger name (matches a hit object).</param>
    /// <param name="StartTime">The trigger start time in milliseconds.</param>
    /// <param name="EndTime">The trigger end time in milliseconds.</param>
    /// <param name="Group">The trigger group index.</param>
    public Sprite StartTriggerGroup(string Name, double StartTime, double EndTime, int Group) =>
        this.StartTriggerGroup(new StartTriggerGroupOptions { Name = Name, StartTime = StartTime, EndTime = EndTime, Group = Group });

    /// <summary>
    /// Start a trigger group.
    /// </summary>
    /// <param name="options">Start a trigger group.</param>
    public Sprite StartTriggerGroup(StartTriggerGroupOptions options)
    {
        api.StartTriggerGroup(new Model.StartTriggerGroupRequest(options.EndTime, options.Group, this.layer, options.Name, this.sprite, options.StartTime));
        return this;
    }

    /// <summary>
    /// A sprite handle pair plus a sample time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled sprite state</returns>
    public Model.SpriteState StateAt(double Time) =>
        this.StateAt(new SpriteTimeOptions { Time = Time });

    /// <summary>
    /// A sprite handle pair plus a sample time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The sampled sprite state</returns>
    public Model.SpriteState StateAt(SpriteTimeOptions options) => api.StateAt(new Model.SpriteTimeRequest(this.layer, this.sprite, options.Time));

    /// <summary>
    /// A sprite handle pair.
    /// </summary>
    /// <returns>The sprite's command time span</returns>
    public Model.TimeRangeResult TimeRange() => api.TimeRange(new Model.HandleRequest(this.layer, this.sprite));

    /// <summary>
    /// Write one sprite to its `.osb` text form with writer settings.
    /// </summary>
    /// <returns>The sprite's `.osb` text</returns>
    public string WriteOsb() =>
        this.WriteOsb(new SpriteWriteOsbOptions {  });

    /// <summary>
    /// Write one sprite to its `.osb` text form with writer settings.
    /// </summary>
    /// <param name="Export">Optional writer/export settings.</param>
    /// <returns>The sprite's `.osb` text</returns>
    public string WriteOsb(Model.ExportSettingsInput Export) =>
        this.WriteOsb(new SpriteWriteOsbOptions { Export = Export });

    /// <summary>
    /// Write one sprite to its `.osb` text form with writer settings.
    /// </summary>
    /// <param name="options">Write one sprite to its `.osb` text form with writer settings.</param>
    /// <returns>The sprite's `.osb` text</returns>
    public string WriteOsb(SpriteWriteOsbOptions options) => api.WriteOsb(new Model.SpriteWriteOsbRequest(options.Export, this.layer, this.sprite)).Value;

    public Sprite MoveX(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("moveX", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite MoveX(double startTime, double endTime, double start, double end) =>
        MoveX(Easing.None, startTime, endTime, start, end);

    public Sprite MoveX(double time, double value) =>
        MoveX(Easing.None, time, time, value, value);

    public Sprite MoveY(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("moveY", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite MoveY(double startTime, double endTime, double start, double end) =>
        MoveY(Easing.None, startTime, endTime, start, end);

    public Sprite MoveY(double time, double value) =>
        MoveY(Easing.None, time, time, value, value);

    public Sprite Scale(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("scale", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite Scale(double startTime, double endTime, double start, double end) =>
        Scale(Easing.None, startTime, endTime, start, end);

    public Sprite Scale(double time, double value) =>
        Scale(Easing.None, time, time, value, value);

    public Sprite Rotate(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("rotate", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite Rotate(double startTime, double endTime, double start, double end) =>
        Rotate(Easing.None, startTime, endTime, start, end);

    public Sprite Rotate(double time, double value) =>
        Rotate(Easing.None, time, time, value, value);

    public Sprite Fade(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("fade", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite Fade(double startTime, double endTime, double start, double end) =>
        Fade(Easing.None, startTime, endTime, start, end);

    public Sprite Fade(double time, double value) =>
        Fade(Easing.None, time, time, value, value);

    public Sprite Move(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command("move", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite Move(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Move(Easing.None, startTime, endTime, start, end);

    public Sprite Move(double time, Vector2 value) =>
        Move(Easing.None, time, time, value, value);

    public Sprite ScaleVec(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command("scaleVec", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite ScaleVec(double startTime, double endTime, Vector2 start, Vector2 end) =>
        ScaleVec(Easing.None, startTime, endTime, start, end);

    public Sprite ScaleVec(double time, Vector2 value) =>
        ScaleVec(Easing.None, time, time, value, value);

    public Sprite Anchor(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command("anchor", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite Anchor(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Anchor(Easing.None, startTime, endTime, start, end);

    public Sprite Anchor(double time, Vector2 value) =>
        Anchor(Easing.None, time, time, value, value);

    public Sprite Color(Easing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command("color", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite Color(double startTime, double endTime, Color4 start, Color4 end) =>
        Color(Easing.None, startTime, endTime, start, end);

    public Sprite Color(double time, Color4 value) =>
        Color(Easing.None, time, time, value, value);

    public Sprite ColorHsb(Easing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command("colorHsb", startTime, endTime, easing, start, end);
        return this;
    }

    public Sprite ColorHsb(double startTime, double endTime, Color4 start, Color4 end) =>
        ColorHsb(Easing.None, startTime, endTime, start, end);

    public Sprite ColorHsb(double time, Color4 value) =>
        ColorHsb(Easing.None, time, time, value, value);

    public Sprite Additive(double startTime, double endTime)
    {
        Command("parameter", startTime, endTime, Easing.None, 1, 1, ParameterType.Additive);
        return this;
    }

    public Sprite Additive(double time) =>
        Additive(time, time);

    public Sprite FlipH(double startTime, double endTime)
    {
        Command("parameter", startTime, endTime, Easing.None, 1, 1, ParameterType.FlipHorizontal);
        return this;
    }

    public Sprite FlipH(double time) =>
        FlipH(time, time);

    public Sprite FlipV(double startTime, double endTime)
    {
        Command("parameter", startTime, endTime, Easing.None, 1, 1, ParameterType.FlipVertical);
        return this;
    }

    public Sprite FlipV(double time) =>
        FlipV(time, time);

    public Sprite Parameter(Easing easing, double startTime, double endTime, ParameterType parameter)
    {
        Command("parameter", startTime, endTime, easing, 1, 1, parameter);
        return this;
    }

    public Model.Vector2 PositionAt(double time) => StateAt(time).Position;

    public Model.Vector2 ScaleAt(double time) => StateAt(time).Scale;

    public double RotationAt(double time) => StateAt(time).Rotation;

    public double OpacityAt(double time) => StateAt(time).Opacity;

    public Model.Color4 ColorAt(double time) => StateAt(time).Color;

    public Model.Vector2 AnchorAt(double time) => StateAt(time).Anchor;

    public Sprite SetAnchor(Model.Vector2 anchor) => Anchor(0, anchor);

    public bool AdditiveAt(double time) => StateAt(time).Additive;

    public bool FlipHAt(double time) => StateAt(time).FlipH;

    public bool FlipVAt(double time) => StateAt(time).FlipV;
}
