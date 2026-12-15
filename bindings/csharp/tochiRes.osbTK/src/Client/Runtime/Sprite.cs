#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Sprite` client.
/// </summary>
public class Sprite
{
    private readonly SpriteAPI api;
    /// <summary>
    /// The bound layer handle.
    /// </summary>
    protected readonly int layer;
    /// <summary>
    /// The bound sprite handle.
    /// </summary>
    protected readonly int sprite;

    /// <summary>
    /// Creates a new `Sprite` client.
    /// </summary>
    public Sprite(SpriteAPI api, int layer, int sprite)
    {
        this.api = api;
        this.layer = layer;
        this.sprite = sprite;
    }

    /// <summary>
    /// Returns whether `value` is a `Sprite` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Sprite;

    /// <summary>
    /// Remove all commands from the sprite and report whether any were cleared.
    /// </summary>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands() =>
        this.ClearAllCommands(new SpriteClearOptions {  });

    /// <summary>
    /// Remove all commands from the sprite and report whether any were cleared.
    /// </summary>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(bool? CleanCut) =>
        this.ClearAllCommands(new SpriteClearOptions { CleanCut = CleanCut });

    /// <summary>
    /// Remove all commands from the sprite and report whether any were cleared.
    /// </summary>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <param name="FromTime">The range start in milliseconds (unbounded when omitted).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(bool? CleanCut, double? FromTime) =>
        this.ClearAllCommands(new SpriteClearOptions { CleanCut = CleanCut, FromTime = FromTime });

    /// <summary>
    /// Remove all commands from the sprite and report whether any were cleared.
    /// </summary>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <param name="FromTime">The range start in milliseconds (unbounded when omitted).</param>
    /// <param name="ToTime">The range end in milliseconds (unbounded when omitted).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(bool? CleanCut, double? FromTime, double? ToTime) =>
        this.ClearAllCommands(new SpriteClearOptions { CleanCut = CleanCut, FromTime = FromTime, ToTime = ToTime });

    /// <summary>
    /// Remove all commands from the sprite and report whether any were cleared.
    /// </summary>
    /// <param name="options">Clear all commands on a sprite, optionally within a time range.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(SpriteClearOptions options) => api.ClearAllCommands(new Model.SpriteClearRequest(options.CleanCut, options.FromTime, this.layer, this.sprite, options.ToTime)).Value;

    /// <summary>
    /// Clear sprite commands matching a kind, time range or selector.
    /// </summary>
    /// <param name="Kind">The command kind to clear.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind Kind) =>
        this.ClearCommands(new SpriteClearCommandsOptions { Kind = Kind });

    /// <summary>
    /// Clear sprite commands matching a kind, time range or selector.
    /// </summary>
    /// <param name="Kind">The command kind to clear.</param>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind Kind, bool? CleanCut) =>
        this.ClearCommands(new SpriteClearCommandsOptions { Kind = Kind, CleanCut = CleanCut });

    /// <summary>
    /// Clear sprite commands matching a kind, time range or selector.
    /// </summary>
    /// <param name="Kind">The command kind to clear.</param>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <param name="FromTime">The range start in milliseconds (unbounded when omitted).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind Kind, bool? CleanCut, double? FromTime) =>
        this.ClearCommands(new SpriteClearCommandsOptions { Kind = Kind, CleanCut = CleanCut, FromTime = FromTime });

    /// <summary>
    /// Clear sprite commands matching a kind, time range or selector.
    /// </summary>
    /// <param name="Kind">The command kind to clear.</param>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <param name="FromTime">The range start in milliseconds (unbounded when omitted).</param>
    /// <param name="ToTime">The range end in milliseconds (unbounded when omitted).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind Kind, bool? CleanCut, double? FromTime, double? ToTime) =>
        this.ClearCommands(new SpriteClearCommandsOptions { Kind = Kind, CleanCut = CleanCut, FromTime = FromTime, ToTime = ToTime });

    /// <summary>
    /// Clear sprite commands matching a kind, time range or selector.
    /// </summary>
    /// <param name="options">Clear commands of one kind on a sprite, optionally within a time range.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(SpriteClearCommandsOptions options) => api.ClearCommands(new Model.SpriteClearCommandsRequest(options.CleanCut, options.FromTime, options.Kind, this.layer, this.sprite, options.ToTime)).Value;

    /// <summary>
    /// Append a typed sprite command such as move, scale, fade or parameter.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing) =>
        this.Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing });

    /// <summary>
    /// Append a typed sprite command such as move, scale, fade or parameter.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start) =>
        this.Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start });

    /// <summary>
    /// Append a typed sprite command such as move, scale, fade or parameter.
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
    /// Append a typed sprite command such as move, scale, fade or parameter.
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
    /// Append a typed sprite command such as move, scale, fade or parameter.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    /// <param name="End">The end value (scalar, point or color).</param>
    /// <param name="Parameter">The parameter kind for a `parameter` command.</param>
    /// <param name="CubicBezier">An optional CSS-style cubic-bezier custom easing.</param>
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter, Model.CubicBezierEasing CubicBezier) =>
        this.Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End, Parameter = Parameter, CubicBezier = CubicBezier });

    /// <summary>
    /// Append a typed sprite command such as move, scale, fade or parameter.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    /// <param name="End">The end value (scalar, point or color).</param>
    /// <param name="Parameter">The parameter kind for a `parameter` command.</param>
    /// <param name="CubicBezier">An optional CSS-style cubic-bezier custom easing.</param>
    /// <param name="EndValue">A typed end value (preferred over the legacy raw `end` field).</param>
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter, Model.CubicBezierEasing CubicBezier, Model.CommandValue EndValue) =>
        this.Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End, Parameter = Parameter, CubicBezier = CubicBezier, EndValue = EndValue });

    /// <summary>
    /// Append a typed sprite command such as move, scale, fade or parameter.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    /// <param name="End">The end value (scalar, point or color).</param>
    /// <param name="Parameter">The parameter kind for a `parameter` command.</param>
    /// <param name="CubicBezier">An optional CSS-style cubic-bezier custom easing.</param>
    /// <param name="EndValue">A typed end value (preferred over the legacy raw `end` field).</param>
    /// <param name="StartValue">A typed start value (preferred over the legacy raw `start` field).</param>
    public Sprite Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter, Model.CubicBezierEasing CubicBezier, Model.CommandValue EndValue, Model.CommandValue StartValue) =>
        this.Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End, Parameter = Parameter, CubicBezier = CubicBezier, EndValue = EndValue, StartValue = StartValue });

    /// <summary>
    /// Append a typed sprite command such as move, scale, fade or parameter.
    /// </summary>
    /// <param name="options">A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.</param>
    public Sprite Command(CommandOptions options)
    {
        api.Command(new Model.CommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, options.EndValue, options.Kind, this.layer, options.Parameter, this.sprite, options.Start, options.StartTime, options.StartValue));
        return this;
    }

    /// <summary>
    /// Return command counts, costs, bounds and diagnostics for the sprite.
    /// </summary>
    /// <returns>The sprite's command counts, costs, bounds and diagnostics</returns>
    public Model.SpriteCommandStats CommandStats() => api.CommandStats(new Model.HandleRequest(this.layer, this.sprite));

    /// <summary>
    /// Return the sprite's top-level commands, loop groups and trigger groups.
    /// </summary>
    /// <returns>The sprite's commands, loops and triggers</returns>
    public Model.SpriteCommandsResult Commands() => api.Commands(new Model.HandleRequest(this.layer, this.sprite));

    /// <summary>
    /// Close the most recent loop or trigger command group on the sprite.
    /// </summary>
    public Sprite EndGroup()
    {
        api.EndGroup(new Model.HandleRequest(this.layer, this.sprite));
        return this;
    }

    /// <summary>
    /// Check whether the sprite's sampled bounds intersect the screen at a time.
    /// </summary>
    /// <param name="Size">The sprite's bitmap size in pixels.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Whether the sprite's sampled bounds intersect the screen</returns>
    public bool InScreenBounds(Model.Vector2 Size, double Time) =>
        this.InScreenBounds(new SpriteBoundsOptions { Size = Size, Time = Time });

    /// <summary>
    /// Check whether the sprite's sampled bounds intersect the screen at a time.
    /// </summary>
    /// <param name="Size">The sprite's bitmap size in pixels.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Bounds">A custom storyboard bounds rectangle (defaults to the widescreen area).</param>
    /// <returns>Whether the sprite's sampled bounds intersect the screen</returns>
    public bool InScreenBounds(Model.Vector2 Size, double Time, Model.Box2 Bounds) =>
        this.InScreenBounds(new SpriteBoundsOptions { Size = Size, Time = Time, Bounds = Bounds });

    /// <summary>
    /// Check whether the sprite's sampled bounds intersect the screen at a time.
    /// </summary>
    /// <param name="Size">The sprite's bitmap size in pixels.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Bounds">A custom storyboard bounds rectangle (defaults to the widescreen area).</param>
    /// <param name="OriginOffset">An additional origin offset in texture pixels.</param>
    /// <returns>Whether the sprite's sampled bounds intersect the screen</returns>
    public bool InScreenBounds(Model.Vector2 Size, double Time, Model.Box2 Bounds, Model.Vector2 OriginOffset) =>
        this.InScreenBounds(new SpriteBoundsOptions { Size = Size, Time = Time, Bounds = Bounds, OriginOffset = OriginOffset });

    /// <summary>
    /// Check whether the sprite's sampled bounds intersect the screen at a time.
    /// </summary>
    /// <param name="options">An instance screen-bounds query.</param>
    /// <returns>Whether the sprite's sampled bounds intersect the screen</returns>
    public bool InScreenBounds(SpriteBoundsOptions options) => api.InScreenBounds(new Model.SpriteBoundsRequest(options.Bounds, this.layer, options.OriginOffset, options.Size, this.sprite, options.Time)).Value;

    /// <summary>
    /// Return the sprite's identifier, texture, origin and initial state.
    /// </summary>
    /// <returns>The sprite's initial state</returns>
    public Model.SpriteInfo Info() => api.Info(new Model.HandleRequest(this.layer, this.sprite));

    /// <summary>
    /// Return whether any sprite command is active at the requested time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Whether any command is active at the time</returns>
    public bool IsActive(double Time) =>
        this.IsActive(new SpriteTimeOptions { Time = Time });

    /// <summary>
    /// Return whether any sprite command is active at the requested time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>Whether any command is active at the time</returns>
    public bool IsActive(SpriteTimeOptions options) => api.IsActive(new Model.SpriteTimeRequest(this.layer, this.sprite, options.Time)).Value;

    /// <summary>
    /// Set whether the sprite is excluded from storyboard output.
    /// </summary>
    /// <param name="Exclude">Whether the sprite is excluded from output.</param>
    public Sprite SetExclude(bool Exclude) =>
        this.SetExclude(new SpriteExcludeOptions { Exclude = Exclude });

    /// <summary>
    /// Set whether the sprite is excluded from storyboard output.
    /// </summary>
    /// <param name="options">Set a sprite's excluded flag.</param>
    public Sprite SetExclude(SpriteExcludeOptions options)
    {
        api.SetExclude(new Model.SpriteExcludeRequest(options.Exclude, this.layer, this.sprite));
        return this;
    }

    /// <summary>
    /// Update the sprite's initial texture, origin, position, transform or flags.
    /// </summary>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState() =>
        this.SetInitialState(new SpriteInitialStateOptions {  });

    /// <summary>
    /// Update the sprite's initial texture, origin, position, transform or flags.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive });

    /// <summary>
    /// Update the sprite's initial texture, origin, position, transform or flags.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color });

    /// <summary>
    /// Update the sprite's initial texture, origin, position, transform or flags.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <param name="CommandSplitThreshold">The new command split threshold.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color, double? CommandSplitThreshold) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color, CommandSplitThreshold = CommandSplitThreshold });

    /// <summary>
    /// Update the sprite's initial texture, origin, position, transform or flags.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Color">The new initial color.</param>
    /// <param name="CommandSplitThreshold">The new command split threshold.</param>
    /// <param name="Exclude">The new excluded flag.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? Additive, Model.Color4 Color, double? CommandSplitThreshold, bool? Exclude) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = Additive, Color = Color, CommandSplitThreshold = CommandSplitThreshold, Exclude = Exclude });

    /// <summary>
    /// Update the sprite's initial texture, origin, position, transform or flags.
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
    /// Update the sprite's initial texture, origin, position, transform or flags.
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
    /// Update the sprite's initial texture, origin, position, transform or flags.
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
    /// Update the sprite's initial texture, origin, position, transform or flags.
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
    /// Update the sprite's initial texture, origin, position, transform or flags.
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
    /// Update the sprite's initial texture, origin, position, transform or flags.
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
    /// Update the sprite's initial texture, origin, position, transform or flags.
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
    /// Update the sprite's initial texture, origin, position, transform or flags.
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
    /// Update the sprite's initial texture, origin, position, transform or flags.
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
    /// Update the sprite's initial texture, origin, position, transform or flags.
    /// </summary>
    /// <param name="options">Update a sprite's initial state, name or exclusion flag.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(SpriteInitialStateOptions options) => api.SetInitialState(new Model.SpriteInitialStateRequest(options.Additive, options.Color, options.CommandSplitThreshold, options.Exclude, options.FlipH, options.FlipV, this.layer, options.Name, options.Opacity, options.Origin, options.Position, options.Rotation, options.Scale, this.sprite, options.TexturePath));

    /// <summary>
    /// Set the sprite's display name.
    /// </summary>
    /// <param name="Name">The new sprite name.</param>
    public Sprite SetName(string Name) =>
        this.SetName(new SpriteNameOptions { Name = Name });

    /// <summary>
    /// Set the sprite's display name.
    /// </summary>
    /// <param name="options">Set a sprite's name.</param>
    public Sprite SetName(SpriteNameOptions options)
    {
        api.SetName(new Model.SpriteNameRequest(this.layer, options.Name, this.sprite));
        return this;
    }

    /// <summary>
    /// Start a loop command group on the sprite with a count and start time.
    /// </summary>
    /// <param name="StartTime">The loop start time in milliseconds.</param>
    /// <param name="Count">The number of iterations.</param>
    public Sprite StartLoopGroup(double StartTime, double Count) =>
        this.StartLoopGroup(new StartLoopGroupOptions { StartTime = StartTime, Count = Count });

    /// <summary>
    /// Start a loop command group on the sprite with a count and start time.
    /// </summary>
    /// <param name="options">Start a loop group.</param>
    public Sprite StartLoopGroup(StartLoopGroupOptions options)
    {
        api.StartLoopGroup(new Model.StartLoopGroupRequest(options.Count, this.layer, this.sprite, options.StartTime));
        return this;
    }

    /// <summary>
    /// Start a trigger command group on the sprite with a name, time span and group id.
    /// </summary>
    /// <param name="Name">The trigger name (matches a hit object).</param>
    /// <param name="StartTime">The trigger start time in milliseconds.</param>
    /// <param name="EndTime">The trigger end time in milliseconds.</param>
    /// <param name="Group">The trigger group index.</param>
    public Sprite StartTriggerGroup(string Name, double StartTime, double EndTime, int Group) =>
        this.StartTriggerGroup(new StartTriggerGroupOptions { Name = Name, StartTime = StartTime, EndTime = EndTime, Group = Group });

    /// <summary>
    /// Start a trigger command group on the sprite with a name, time span and group id.
    /// </summary>
    /// <param name="options">Start a trigger group.</param>
    public Sprite StartTriggerGroup(StartTriggerGroupOptions options)
    {
        api.StartTriggerGroup(new Model.StartTriggerGroupRequest(options.EndTime, options.Group, this.layer, options.Name, this.sprite, options.StartTime));
        return this;
    }

    /// <summary>
    /// Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled sprite state</returns>
    public Model.SpriteState StateAt(double Time) =>
        this.StateAt(new SpriteTimeOptions { Time = Time });

    /// <summary>
    /// Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The sampled sprite state</returns>
    public Model.SpriteState StateAt(SpriteTimeOptions options) => api.StateAt(new Model.SpriteTimeRequest(this.layer, this.sprite, options.Time));

    /// <summary>
    /// Return the sprite's effective command time span.
    /// </summary>
    /// <returns>The sprite's command time span</returns>
    public Model.TimeRangeResult TimeRange() => api.TimeRange(new Model.HandleRequest(this.layer, this.sprite));

    /// <summary>
    /// Write the sprite as .osb text using optional writer settings.
    /// </summary>
    /// <returns>The sprite's `.osb` text</returns>
    public string WriteOsb() =>
        this.WriteOsb(new SpriteWriteOsbOptions {  });

    /// <summary>
    /// Write the sprite as .osb text using optional writer settings.
    /// </summary>
    /// <param name="ExportSettings">Optional writer/export settings.</param>
    /// <returns>The sprite's `.osb` text</returns>
    public string WriteOsb(Model.ExportSettingsInput ExportSettings) =>
        this.WriteOsb(new SpriteWriteOsbOptions { ExportSettings = ExportSettings });

    /// <summary>
    /// Write the sprite as .osb text using optional writer settings.
    /// </summary>
    /// <param name="options">Write one sprite to its `.osb` text form with writer settings.</param>
    /// <returns>The sprite's `.osb` text</returns>
    public string WriteOsb(SpriteWriteOsbOptions options) => api.WriteOsb(new Model.SpriteWriteOsbRequest(options.ExportSettings, this.layer, this.sprite)).Value;

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Sprite MoveX(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("moveX", startTime, endTime, easing, start, end);
        return this;
    }

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Sprite MoveX(double startTime, double endTime, double start, double end) =>
        MoveX(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Sprite MoveX(double time, double value) =>
        MoveX(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Sprite MoveX(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end) =>
        Command(new CommandOptions { Kind = "moveX", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = start, End = end, CubicBezier = easing });

    /// <summary>
    /// Adds a `moveX` command with scalar start/end values.
    /// </summary>
    public Sprite MoveX(double[] easing, double startTime, double endTime, double start, double end) =>
        MoveX(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Sprite MoveY(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("moveY", startTime, endTime, easing, start, end);
        return this;
    }

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Sprite MoveY(double startTime, double endTime, double start, double end) =>
        MoveY(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Sprite MoveY(double time, double value) =>
        MoveY(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Sprite MoveY(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end) =>
        Command(new CommandOptions { Kind = "moveY", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = start, End = end, CubicBezier = easing });

    /// <summary>
    /// Adds a `moveY` command with scalar start/end values.
    /// </summary>
    public Sprite MoveY(double[] easing, double startTime, double endTime, double start, double end) =>
        MoveY(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite Scale(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("scale", startTime, endTime, easing, start, end);
        return this;
    }

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite Scale(double startTime, double endTime, double start, double end) =>
        Scale(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite Scale(double time, double value) =>
        Scale(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite Scale(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end) =>
        Command(new CommandOptions { Kind = "scale", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = start, End = end, CubicBezier = easing });

    /// <summary>
    /// Adds a `scale` command with scalar start/end values.
    /// </summary>
    public Sprite Scale(double[] easing, double startTime, double endTime, double start, double end) =>
        Scale(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite Rotate(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("rotate", startTime, endTime, easing, start, end);
        return this;
    }

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite Rotate(double startTime, double endTime, double start, double end) =>
        Rotate(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite Rotate(double time, double value) =>
        Rotate(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite Rotate(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end) =>
        Command(new CommandOptions { Kind = "rotate", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = start, End = end, CubicBezier = easing });

    /// <summary>
    /// Adds a `rotate` command with scalar start/end values.
    /// </summary>
    public Sprite Rotate(double[] easing, double startTime, double endTime, double start, double end) =>
        Rotate(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Sprite Fade(Easing easing, double startTime, double endTime, double start, double end)
    {
        Command("fade", startTime, endTime, easing, start, end);
        return this;
    }

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Sprite Fade(double startTime, double endTime, double start, double end) =>
        Fade(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Sprite Fade(double time, double value) =>
        Fade(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Sprite Fade(Model.CubicBezierEasing easing, double startTime, double endTime, double start, double end) =>
        Command(new CommandOptions { Kind = "fade", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = start, End = end, CubicBezier = easing });

    /// <summary>
    /// Adds a `fade` command with scalar start/end values.
    /// </summary>
    public Sprite Fade(double[] easing, double startTime, double endTime, double start, double end) =>
        Fade(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Sprite Move(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command("move", startTime, endTime, easing, start, end);
        return this;
    }

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Sprite Move(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Move(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Sprite Move(double time, Vector2 value) =>
        Move(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Sprite Move(Model.CubicBezierEasing easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Command(new CommandOptions { Kind = "move", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = start, End = end, CubicBezier = easing });

    /// <summary>
    /// Adds a `move` command with vector start/end values.
    /// </summary>
    public Sprite Move(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Move(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Sprite ScaleVec(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command("scaleVec", startTime, endTime, easing, start, end);
        return this;
    }

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Sprite ScaleVec(double startTime, double endTime, Vector2 start, Vector2 end) =>
        ScaleVec(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Sprite ScaleVec(double time, Vector2 value) =>
        ScaleVec(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Sprite ScaleVec(Model.CubicBezierEasing easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Command(new CommandOptions { Kind = "scaleVec", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = start, End = end, CubicBezier = easing });

    /// <summary>
    /// Adds a `scaleVec` command with vector start/end values.
    /// </summary>
    public Sprite ScaleVec(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        ScaleVec(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Sprite Anchor(Easing easing, double startTime, double endTime, Vector2 start, Vector2 end)
    {
        Command("anchor", startTime, endTime, easing, start, end);
        return this;
    }

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Sprite Anchor(double startTime, double endTime, Vector2 start, Vector2 end) =>
        Anchor(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Sprite Anchor(double time, Vector2 value) =>
        Anchor(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Sprite Anchor(Model.CubicBezierEasing easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Command(new CommandOptions { Kind = "anchor", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = start, End = end, CubicBezier = easing });

    /// <summary>
    /// Adds a `anchor` command with vector start/end values.
    /// </summary>
    public Sprite Anchor(double[] easing, double startTime, double endTime, Vector2 start, Vector2 end) =>
        Anchor(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Sprite Color(Easing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command("color", startTime, endTime, easing, start, end);
        return this;
    }

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Sprite Color(double startTime, double endTime, Color4 start, Color4 end) =>
        Color(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Sprite Color(double time, Color4 value) =>
        Color(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Sprite Color(Model.CubicBezierEasing easing, double startTime, double endTime, Color4 start, Color4 end) =>
        Command(new CommandOptions { Kind = "color", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = start, End = end, CubicBezier = easing });

    /// <summary>
    /// Adds a `color` command with color start/end values.
    /// </summary>
    public Sprite Color(double[] easing, double startTime, double endTime, Color4 start, Color4 end) =>
        Color(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Sprite ColorHsb(Easing easing, double startTime, double endTime, Color4 start, Color4 end)
    {
        Command("colorHsb", startTime, endTime, easing, start, end);
        return this;
    }

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Sprite ColorHsb(double startTime, double endTime, Color4 start, Color4 end) =>
        ColorHsb(Easing.None, startTime, endTime, start, end);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Sprite ColorHsb(double time, Color4 value) =>
        ColorHsb(Easing.None, time, time, value, value);

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Sprite ColorHsb(Model.CubicBezierEasing easing, double startTime, double endTime, Color4 start, Color4 end) =>
        Command(new CommandOptions { Kind = "colorHsb", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = start, End = end, CubicBezier = easing });

    /// <summary>
    /// Adds a `colorHsb` command with color start/end values.
    /// </summary>
    public Sprite ColorHsb(double[] easing, double startTime, double endTime, Color4 start, Color4 end) =>
        ColorHsb(CubicBezierEasingFromPoints(easing), startTime, endTime, start, end);

    /// <summary>
    /// Adds a `Additive` parameter command.
    /// </summary>
    public Sprite Additive(double startTime, double endTime)
    {
        Command("parameter", startTime, endTime, Easing.None, 1, 1, ParameterType.Additive);
        return this;
    }

    /// <summary>
    /// Adds a `Additive` parameter command.
    /// </summary>
    public Sprite Additive(double time) =>
        Additive(time, time);

    /// <summary>
    /// Adds a `FlipHorizontal` parameter command.
    /// </summary>
    public Sprite FlipH(double startTime, double endTime)
    {
        Command("parameter", startTime, endTime, Easing.None, 1, 1, ParameterType.FlipHorizontal);
        return this;
    }

    /// <summary>
    /// Adds a `FlipHorizontal` parameter command.
    /// </summary>
    public Sprite FlipH(double time) =>
        FlipH(time, time);

    /// <summary>
    /// Adds a `FlipVertical` parameter command.
    /// </summary>
    public Sprite FlipV(double startTime, double endTime)
    {
        Command("parameter", startTime, endTime, Easing.None, 1, 1, ParameterType.FlipVertical);
        return this;
    }

    /// <summary>
    /// Adds a `FlipVertical` parameter command.
    /// </summary>
    public Sprite FlipV(double time) =>
        FlipV(time, time);

    /// <summary>
    /// Adds a parameter command with an explicit parameter kind.
    /// </summary>
    public Sprite Parameter(Easing easing, double startTime, double endTime, ParameterType parameter)
    {
        Command("parameter", startTime, endTime, easing, 1, 1, parameter);
        return this;
    }

    /// <summary>
    /// Adds a parameter command with a cubic-bezier easing.
    /// </summary>
    public Sprite Parameter(Model.CubicBezierEasing easing, double startTime, double endTime, ParameterType parameter) =>
        Command(new CommandOptions { Kind = "parameter", StartTime = startTime, EndTime = endTime, Easing = Easing.None, Start = 1, End = 1, Parameter = parameter, CubicBezier = easing });

    /// <summary>
    /// Creates a cubic-bezier easing from [x1, y1, x2, y2].
    /// </summary>
    private static Model.CubicBezierEasing CubicBezierEasingFromPoints(double[] points)
    {
        if (points.Length != 4) throw new ArgumentException("Cubic-bezier easing needs four control points", nameof(points));
        return new Model.CubicBezierEasing { X1 = points[0], Y1 = points[1], X2 = points[2], Y2 = points[3] };
    }

    /// <summary>
    /// The sprite position at `time`.
    /// </summary>
    public Model.Vector2 PositionAt(double time) => StateAt(time).Position;

    /// <summary>
    /// The sprite scale at `time`.
    /// </summary>
    public Model.Vector2 ScaleAt(double time) => StateAt(time).Scale;

    /// <summary>
    /// The sprite rotation at `time` in radians.
    /// </summary>
    public double RotationAt(double time) => StateAt(time).Rotation;

    /// <summary>
    /// The sprite opacity at `time`.
    /// </summary>
    public double OpacityAt(double time) => StateAt(time).Opacity;

    /// <summary>
    /// The sprite color at `time`.
    /// </summary>
    public Model.Color4 ColorAt(double time) => StateAt(time).Color;

    /// <summary>
    /// The sprite origin anchor offset at `time`.
    /// </summary>
    public Model.Vector2 AnchorAt(double time) => StateAt(time).Anchor;

    /// <summary>
    /// Sets the sprite origin anchor offset from time zero.
    /// </summary>
    public Sprite SetAnchor(Model.Vector2 anchor) => Anchor(0, anchor);

    /// <summary>
    /// Whether the sprite is additive at `time`.
    /// </summary>
    public bool AdditiveAt(double time) => StateAt(time).Additive;

    /// <summary>
    /// Whether the sprite is horizontally flipped at `time`.
    /// </summary>
    public bool FlipHAt(double time) => StateAt(time).FlipH;

    /// <summary>
    /// Whether the sprite is vertically flipped at `time`.
    /// </summary>
    public bool FlipVAt(double time) => StateAt(time).FlipV;
}
