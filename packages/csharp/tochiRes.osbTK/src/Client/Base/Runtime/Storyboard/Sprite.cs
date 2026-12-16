#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using SpriteRuntime = global::tochiRes.osbTK.Client.Runtime.Sprite;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Sprite` base client.
/// </summary>
public abstract class Sprite : IDisposable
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
    /// Creates a new abstract `Sprite` base client.
    /// </summary>
    protected Sprite(Configuration configuration, SpriteAPI api, int layer, int sprite)
    {
        ClientConfiguration = configuration;
        this.api = api;
        this.layer = layer;
        this.sprite = sprite;
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; set; }

    /// <summary>
    /// Whether <see cref="Dispose"/> has released this client's native bridge.
    /// </summary>
    public bool IsDisposed { get; private set; }

    /// <summary>
    /// Registers the bridge session owned by this client.
    /// </summary>
    protected void InitializeClient(Configuration configuration, IDisposable lifetime)
    {
        ClientConfiguration = configuration;
        _clientLifetime = lifetime;
    }

    /// <summary>
    /// Releases the client's native bridge.
    /// </summary>
    public virtual void Dispose()
    {
        if (IsDisposed)
        {
            return;
        }
        IsDisposed = true;
        _clientLifetime?.Dispose();
        _clientLifetime = null!;
        GC.SuppressFinalize(this);
    }
    /// <summary>
    /// The layer handle.
    /// </summary>
    public int LayerIndex => layer;

    /// <summary>
    /// The sprite handle.
    /// </summary>
    public int SpriteIndex => sprite;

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
    public SpriteRuntime Command(string Kind, double StartTime, double EndTime, Model.Easing Easing) =>
        this.Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing });

    /// <summary>
    /// Append a typed sprite command such as move, scale, fade or parameter.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    public SpriteRuntime Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start) =>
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
    public SpriteRuntime Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End) =>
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
    public SpriteRuntime Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter) =>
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
    public SpriteRuntime Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter, Model.CubicBezierEasing CubicBezier) =>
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
    public SpriteRuntime Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter, Model.CubicBezierEasing CubicBezier, Model.CommandValue EndValue) =>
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
    public SpriteRuntime Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter, Model.CubicBezierEasing CubicBezier, Model.CommandValue EndValue, Model.CommandValue StartValue) =>
        this.Command(new CommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End, Parameter = Parameter, CubicBezier = CubicBezier, EndValue = EndValue, StartValue = StartValue });

    /// <summary>
    /// Append a typed sprite command such as move, scale, fade or parameter.
    /// </summary>
    /// <param name="options">A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.</param>
    public SpriteRuntime Command(CommandOptions options)
    {
        api.Command(new Model.CommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, options.EndValue, options.Kind, this.layer, options.Parameter, this.sprite, options.Start, options.StartTime, options.StartValue));
        return this is SpriteRuntime self ? self : SpriteRuntime.CreateClient(ClientConfiguration, layer, sprite);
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
    public SpriteRuntime EndGroup()
    {
        api.EndGroup(new Model.HandleRequest(this.layer, this.sprite));
        return this is SpriteRuntime self ? self : SpriteRuntime.CreateClient(ClientConfiguration, layer, sprite);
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
    public SpriteRuntime SetExclude(bool Exclude) =>
        this.SetExclude(new SpriteExcludeOptions { Exclude = Exclude });

    /// <summary>
    /// Set whether the sprite is excluded from storyboard output.
    /// </summary>
    /// <param name="options">Set a sprite's excluded flag.</param>
    public SpriteRuntime SetExclude(SpriteExcludeOptions options)
    {
        api.SetExclude(new Model.SpriteExcludeRequest(options.Exclude, this.layer, this.sprite));
        return this is SpriteRuntime self ? self : SpriteRuntime.CreateClient(ClientConfiguration, layer, sprite);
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
    public SpriteRuntime SetName(string Name) =>
        this.SetName(new SpriteNameOptions { Name = Name });

    /// <summary>
    /// Set the sprite's display name.
    /// </summary>
    /// <param name="options">Set a sprite's name.</param>
    public SpriteRuntime SetName(SpriteNameOptions options)
    {
        api.SetName(new Model.SpriteNameRequest(this.layer, options.Name, this.sprite));
        return this is SpriteRuntime self ? self : SpriteRuntime.CreateClient(ClientConfiguration, layer, sprite);
    }

    /// <summary>
    /// Start a loop command group on the sprite with a count and start time.
    /// </summary>
    /// <param name="StartTime">The loop start time in milliseconds.</param>
    /// <param name="Count">The number of iterations.</param>
    public SpriteRuntime StartLoopGroup(double StartTime, double Count) =>
        this.StartLoopGroup(new StartLoopGroupOptions { StartTime = StartTime, Count = Count });

    /// <summary>
    /// Start a loop command group on the sprite with a count and start time.
    /// </summary>
    /// <param name="options">Start a loop group.</param>
    public SpriteRuntime StartLoopGroup(StartLoopGroupOptions options)
    {
        api.StartLoopGroup(new Model.StartLoopGroupRequest(options.Count, this.layer, this.sprite, options.StartTime));
        return this is SpriteRuntime self ? self : SpriteRuntime.CreateClient(ClientConfiguration, layer, sprite);
    }

    /// <summary>
    /// Start a trigger command group on the sprite with a name, time span and group id.
    /// </summary>
    /// <param name="Name">The trigger name (matches a hit object).</param>
    /// <param name="StartTime">The trigger start time in milliseconds.</param>
    /// <param name="EndTime">The trigger end time in milliseconds.</param>
    /// <param name="Group">The trigger group index.</param>
    public SpriteRuntime StartTriggerGroup(string Name, double StartTime, double EndTime, int Group) =>
        this.StartTriggerGroup(new StartTriggerGroupOptions { Name = Name, StartTime = StartTime, EndTime = EndTime, Group = Group });

    /// <summary>
    /// Start a trigger command group on the sprite with a name, time span and group id.
    /// </summary>
    /// <param name="options">Start a trigger group.</param>
    public SpriteRuntime StartTriggerGroup(StartTriggerGroupOptions options)
    {
        api.StartTriggerGroup(new Model.StartTriggerGroupRequest(options.EndTime, options.Group, this.layer, options.Name, this.sprite, options.StartTime));
        return this is SpriteRuntime self ? self : SpriteRuntime.CreateClient(ClientConfiguration, layer, sprite);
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
    public string WriteOsb(Model.ExportSettings ExportSettings) =>
        this.WriteOsb(new SpriteWriteOsbOptions { ExportSettings = ExportSettings });

    /// <summary>
    /// Write the sprite as .osb text using optional writer settings.
    /// </summary>
    /// <param name="options">Write one sprite to its `.osb` text form with writer settings.</param>
    /// <returns>The sprite's `.osb` text</returns>
    public string WriteOsb(SpriteWriteOsbOptions options) => api.WriteOsb(new Model.SpriteWriteOsbRequest(options.ExportSettings, this.layer, this.sprite)).Value;
}
