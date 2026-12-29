#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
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
    /// Sample the eased normalized progress (0..1) of the active additive command on the sprite at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double AdditiveEasingAt(double time) =>
        this.AdditiveEasingAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active additive command on the sprite at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double AdditiveEasingAt(SpriteTimeOptions options) => api.AdditiveEasingAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchor command on the sprite at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double AnchorEasingAt(double time) =>
        this.AnchorEasingAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active anchor command on the sprite at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double AnchorEasingAt(SpriteTimeOptions options) => api.AnchorEasingAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Remove all commands from the sprite and report whether any were cleared.
    /// </summary>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands() =>
        this.ClearAllCommands(new SpriteClearOptions {  });

    /// <summary>
    /// Remove all commands from the sprite and report whether any were cleared.
    /// </summary>
    /// <param name="cleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(bool? cleanCut) =>
        this.ClearAllCommands(new SpriteClearOptions { CleanCut = cleanCut });

    /// <summary>
    /// Remove all commands from the sprite and report whether any were cleared.
    /// </summary>
    /// <param name="cleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(bool? cleanCut, SpriteClearOptions options)
    {
        options.CleanCut = cleanCut;
        return this.ClearAllCommands(options);
    }

    /// <summary>
    /// Remove all commands from the sprite and report whether any were cleared.
    /// </summary>
    /// <param name="options">Clear all commands on a sprite, optionally within a time range.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(SpriteClearOptions options) => api.ClearAllCommands(new Model.SpriteClearRequest(cleanCut: options.CleanCut, fromTime: options.FromTime, layer: this.layer, sprite: this.sprite, toTime: options.ToTime)).Value;

    /// <summary>
    /// Clear sprite commands matching a kind, time range or selector.
    /// </summary>
    /// <param name="kind">The command kind to clear.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind kind) =>
        this.ClearCommands(new SpriteClearCommandsOptions { Kind = kind });

    /// <summary>
    /// Clear sprite commands matching a kind, time range or selector.
    /// </summary>
    /// <param name="kind">The command kind to clear.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind kind, SpriteClearCommandsOptions options)
    {
        options.Kind = kind;
        return this.ClearCommands(options);
    }

    /// <summary>
    /// Clear sprite commands matching a kind, time range or selector.
    /// </summary>
    /// <param name="options">Clear commands of one kind on a sprite, optionally within a time range.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(SpriteClearCommandsOptions options) => api.ClearCommands(new Model.SpriteClearCommandsRequest(cleanCut: options.CleanCut, fromTime: options.FromTime, kind: options.Kind, layer: this.layer, sprite: this.sprite, toTime: options.ToTime)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active color command on the sprite at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double ColorEasingAt(double time) =>
        this.ColorEasingAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active color command on the sprite at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double ColorEasingAt(SpriteTimeOptions options) => api.ColorEasingAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active colorHsb command on the sprite at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double ColorHsbEasingAt(double time) =>
        this.ColorHsbEasingAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active colorHsb command on the sprite at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double ColorHsbEasingAt(SpriteTimeOptions options) => api.ColorHsbEasingAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Append a typed sprite command such as move, scale, fade or parameter.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="value">The typed start value (scalar, point, color or parameter).</param>
    public SpriteRuntime Command(Model.CommandRequestKind kind, double time, Model.CommandValue value) =>
        this.Command(new CommandOptions { Kind = kind, StartTime = time, EndTime = time, Start = value, End = value });

    /// <summary>
    /// Append a typed sprite command such as move, scale, fade or parameter.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startValue">The typed start value (scalar, point, color or parameter).</param>
    /// <param name="endValue">The typed end value (scalar, point, color or parameter).</param>
    public SpriteRuntime Command(Model.CommandRequestKind kind, double startTime, double endTime, Model.CommandValue startValue, Model.CommandValue endValue) =>
        this.Command(new CommandOptions { Kind = kind, StartTime = startTime, EndTime = endTime, Start = startValue, End = endValue });

    /// <summary>
    /// Append a typed sprite command such as move, scale, fade or parameter.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="easing">The easing function or custom cubic-bezier curve.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startValue">The typed start value (scalar, point, color or parameter).</param>
    /// <param name="endValue">The typed end value (scalar, point, color or parameter).</param>
    public SpriteRuntime Command(Model.CommandRequestKind kind, Model.EasingValue easing, double startTime, double endTime, Model.CommandValue startValue, Model.CommandValue endValue) =>
        this.Command(new CommandOptions { Kind = kind, Easing = easing, StartTime = startTime, EndTime = endTime, Start = startValue, End = endValue });

    /// <summary>
    /// Append a typed sprite command such as move, scale, fade or parameter.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="easing">The easing function or custom cubic-bezier curve.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startValue">The typed start value (scalar, point, color or parameter).</param>
    /// <param name="endValue">The typed end value (scalar, point, color or parameter).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    public SpriteRuntime Command(Model.CommandRequestKind kind, Model.EasingValue easing, double startTime, double endTime, Model.CommandValue startValue, Model.CommandValue endValue, CommandOptions options)
    {
        options.Kind = kind;
        options.Easing = easing;
        options.StartTime = startTime;
        options.EndTime = endTime;
        options.Start = startValue;
        options.End = endValue;
        return this.Command(options);
    }

    /// <summary>
    /// Append a typed sprite command such as move, scale, fade or parameter.
    /// </summary>
    /// <param name="options">A sprite command with typed endpoint values.</param>
    public SpriteRuntime Command(CommandOptions options)
    {
        api.Command(new Model.CommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, kind: options.Kind, layer: this.layer, varParameter: options.Parameter, sprite: this.sprite, start: options.Start, startTime: options.StartTime));
        return this is SpriteRuntime self ? self : SpriteRuntime.CreateClient(ClientConfiguration, layer, sprite);
    }

    /// <summary>
    /// Return command counts, costs, bounds and diagnostics for the sprite.
    /// </summary>
    /// <returns>The sprite's command counts, costs, bounds and diagnostics</returns>
    public Model.SpriteCommandStats CommandStats() => api.CommandStats(new Model.HandleRequest(layer: this.layer, sprite: this.sprite));

    /// <summary>
    /// Return the sprite's top-level commands, loop groups and trigger groups.
    /// </summary>
    /// <returns>The sprite's commands, loops and triggers</returns>
    public Model.SpriteCommandsResult Commands() => api.Commands(new Model.HandleRequest(layer: this.layer, sprite: this.sprite));

    /// <summary>
    /// Set the sprite's static configuration (name, export flags and After Effects-style in/out points) and return its information. Output clips the commands to the in/out points like a texture switch: commands crossing a point are split there and the state at the in point is held.
    /// </summary>
    /// <param name="options">Set a sprite's (or animation's) static configuration: name, export flags and After Effects-style in/out points. Output clips the commands to the points: commands crossing a point are split there and the state at the in point is held, like a texture switch, so motion stays continuous.</param>
    /// <returns>The configured sprite information</returns>
    public Model.SpriteInfo Configure(SpriteConfigureOptions options) => api.Configure(new Model.SpriteConfigureRequest(activeSpans: options.ActiveSpans, commandSplitThreshold: options.CommandSplitThreshold, exclude: options.Exclude, layer: this.layer, name: options.Name, sprite: this.sprite));

    /// <summary>
    /// Close the most recent loop or trigger command group on the sprite.
    /// </summary>
    public SpriteRuntime EndGroup()
    {
        api.EndGroup(new Model.HandleRequest(layer: this.layer, sprite: this.sprite));
        return this is SpriteRuntime self ? self : SpriteRuntime.CreateClient(ClientConfiguration, layer, sprite);
    }

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active fade command on the sprite at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double FadeEasingAt(double time) =>
        this.FadeEasingAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active fade command on the sprite at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double FadeEasingAt(SpriteTimeOptions options) => api.FadeEasingAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active flipH command on the sprite at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double FlipHEasingAt(double time) =>
        this.FlipHEasingAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active flipH command on the sprite at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double FlipHEasingAt(SpriteTimeOptions options) => api.FlipHEasingAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active flipV command on the sprite at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double FlipVEasingAt(double time) =>
        this.FlipVEasingAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active flipV command on the sprite at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double FlipVEasingAt(SpriteTimeOptions options) => api.FlipVEasingAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Check whether the sprite's sampled bounds intersect the screen at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <param name="size">The sprite's bitmap size in pixels.</param>
    /// <returns>Whether the sprite's sampled bounds intersect the screen</returns>
    public bool InScreenBounds(double time, Model.Vector2 size) =>
        this.InScreenBounds(new SpriteBoundsOptions { Time = time, Size = size });

    /// <summary>
    /// Check whether the sprite's sampled bounds intersect the screen at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <param name="size">The sprite's bitmap size in pixels.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Whether the sprite's sampled bounds intersect the screen</returns>
    public bool InScreenBounds(double time, Model.Vector2 size, SpriteBoundsOptions options)
    {
        options.Time = time;
        options.Size = size;
        return this.InScreenBounds(options);
    }

    /// <summary>
    /// Check whether the sprite's sampled bounds intersect the screen at a time.
    /// </summary>
    /// <param name="options">An instance screen-bounds query.</param>
    /// <returns>Whether the sprite's sampled bounds intersect the screen</returns>
    public bool InScreenBounds(SpriteBoundsOptions options) => api.InScreenBounds(new Model.SpriteBoundsRequest(bounds: options.Bounds, layer: this.layer, originOffset: options.OriginOffset, size: options.Size, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Return the sprite's identifier, texture, origin and initial state.
    /// </summary>
    /// <returns>The sprite's initial state</returns>
    public Model.SpriteInfo Info() => api.Info(new Model.HandleRequest(layer: this.layer, sprite: this.sprite));

    /// <summary>
    /// Return whether any sprite command is active at the requested time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Whether any command is active at the time</returns>
    public bool IsActive(double time) =>
        this.IsActive(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Return whether any sprite command is active at the requested time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>Whether any command is active at the time</returns>
    public bool IsActive(SpriteTimeOptions options) => api.IsActive(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active move command on the sprite at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double MoveEasingAt(double time) =>
        this.MoveEasingAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active move command on the sprite at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double MoveEasingAt(SpriteTimeOptions options) => api.MoveEasingAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active moveX command on the sprite at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double MoveXEasingAt(double time) =>
        this.MoveXEasingAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active moveX command on the sprite at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double MoveXEasingAt(SpriteTimeOptions options) => api.MoveXEasingAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active moveY command on the sprite at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double MoveYEasingAt(double time) =>
        this.MoveYEasingAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active moveY command on the sprite at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double MoveYEasingAt(SpriteTimeOptions options) => api.MoveYEasingAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active parameter command on the sprite at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double ParameterEasingAt(double time) =>
        this.ParameterEasingAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active parameter command on the sprite at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double ParameterEasingAt(SpriteTimeOptions options) => api.ParameterEasingAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotate command on the sprite at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double RotateEasingAt(double time) =>
        this.RotateEasingAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active rotate command on the sprite at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double RotateEasingAt(SpriteTimeOptions options) => api.RotateEasingAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scale command on the sprite at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double ScaleEasingAt(double time) =>
        this.ScaleEasingAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scale command on the sprite at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double ScaleEasingAt(SpriteTimeOptions options) => api.ScaleEasingAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleVec command on the sprite at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double ScaleVecEasingAt(double time) =>
        this.ScaleVecEasingAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the eased normalized progress (0..1) of the active scaleVec command on the sprite at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The eased normalized progress at the requested time</returns>
    public double ScaleVecEasingAt(SpriteTimeOptions options) => api.ScaleVecEasingAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;

    /// <summary>
    /// Set whether the sprite is excluded from storyboard output.
    /// </summary>
    /// <param name="exclude">Whether the sprite is excluded from output.</param>
    public SpriteRuntime SetExclude(bool exclude) =>
        this.SetExclude(new SpriteExcludeOptions { Exclude = exclude });

    /// <summary>
    /// Set whether the sprite is excluded from storyboard output.
    /// </summary>
    /// <param name="options">Set a sprite's excluded flag.</param>
    public SpriteRuntime SetExclude(SpriteExcludeOptions options)
    {
        api.SetExclude(new Model.SpriteExcludeRequest(exclude: options.Exclude, layer: this.layer, sprite: this.sprite));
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
    /// <param name="additive">The new initial additive flag.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? additive) =>
        this.SetInitialState(new SpriteInitialStateOptions { Additive = additive });

    /// <summary>
    /// Update the sprite's initial texture, origin, position, transform or flags.
    /// </summary>
    /// <param name="additive">The new initial additive flag.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(bool? additive, SpriteInitialStateOptions options)
    {
        options.Additive = additive;
        return this.SetInitialState(options);
    }

    /// <summary>
    /// Update the sprite's initial texture, origin, position, transform or flags.
    /// </summary>
    /// <param name="options">Update a sprite's initial state, name or exclusion flag.</param>
    /// <returns>The updated sprite state</returns>
    public Model.SpriteInfo SetInitialState(SpriteInitialStateOptions options) => api.SetInitialState(new Model.SpriteInitialStateRequest(additive: options.Additive, color: options.Color, commandSplitThreshold: options.CommandSplitThreshold, exclude: options.Exclude, flipH: options.FlipH, flipV: options.FlipV, layer: this.layer, name: options.Name, opacity: options.Opacity, origin: options.Origin, position: options.Position, rotation: options.Rotation, scale: options.Scale, sprite: this.sprite, texturePath: options.TexturePath));

    /// <summary>
    /// Set the sprite's display name.
    /// </summary>
    /// <param name="name">The new sprite name.</param>
    public SpriteRuntime SetName(string name) =>
        this.SetName(new SpriteNameOptions { Name = name });

    /// <summary>
    /// Set the sprite's display name.
    /// </summary>
    /// <param name="options">Set a sprite's name.</param>
    public SpriteRuntime SetName(SpriteNameOptions options)
    {
        api.SetName(new Model.SpriteNameRequest(layer: this.layer, name: options.Name, sprite: this.sprite));
        return this is SpriteRuntime self ? self : SpriteRuntime.CreateClient(ClientConfiguration, layer, sprite);
    }

    /// <summary>
    /// Start a loop command group on the sprite with a count and start time.
    /// </summary>
    /// <param name="startTime">The loop start time in milliseconds.</param>
    /// <param name="count">The number of iterations.</param>
    public SpriteRuntime StartLoopGroup(double startTime, double count) =>
        this.StartLoopGroup(new StartLoopGroupOptions { StartTime = startTime, Count = count });

    /// <summary>
    /// Start a loop command group on the sprite with a count and start time.
    /// </summary>
    /// <param name="options">Start a loop group.</param>
    public SpriteRuntime StartLoopGroup(StartLoopGroupOptions options)
    {
        api.StartLoopGroup(new Model.StartLoopGroupRequest(count: options.Count, layer: this.layer, sprite: this.sprite, startTime: options.StartTime));
        return this is SpriteRuntime self ? self : SpriteRuntime.CreateClient(ClientConfiguration, layer, sprite);
    }

    /// <summary>
    /// Start a trigger command group on the sprite with a name, time span and group id.
    /// </summary>
    /// <param name="name">The trigger name (matches a hit object).</param>
    /// <param name="startTime">The trigger start time in milliseconds.</param>
    /// <param name="endTime">The trigger end time in milliseconds.</param>
    /// <param name="group">The trigger group index.</param>
    public SpriteRuntime StartTriggerGroup(string name, double startTime, double endTime, int group) =>
        this.StartTriggerGroup(new StartTriggerGroupOptions { Name = name, StartTime = startTime, EndTime = endTime, Group = group });

    /// <summary>
    /// Start a trigger command group on the sprite with a name, time span and group id.
    /// </summary>
    /// <param name="options">Start a trigger group.</param>
    public SpriteRuntime StartTriggerGroup(StartTriggerGroupOptions options)
    {
        api.StartTriggerGroup(new Model.StartTriggerGroupRequest(endTime: options.EndTime, group: options.Group, layer: this.layer, name: options.Name, sprite: this.sprite, startTime: options.StartTime));
        return this is SpriteRuntime self ? self : SpriteRuntime.CreateClient(ClientConfiguration, layer, sprite);
    }

    /// <summary>
    /// Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The sampled sprite state</returns>
    public Model.SpriteState StateAt(double time) =>
        this.StateAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The sampled sprite state</returns>
    public Model.SpriteState StateAt(SpriteTimeOptions options) => api.StateAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time));

    /// <summary>
    /// Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).
    /// </summary>
    /// <param name="time">The switch time in milliseconds.</param>
    /// <param name="texturePath">The new texture path (relative to the mapset).</param>
    /// <returns>The handle of the sprite showing the new texture</returns>
    public Model.Handle SwitchTexture(double time, string texturePath) =>
        this.SwitchTexture(new SpriteSwitchTextureOptions { Time = time, TexturePath = texturePath });

    /// <summary>
    /// Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).
    /// </summary>
    /// <param name="time">The switch time in milliseconds.</param>
    /// <param name="texturePath">The new texture path (relative to the mapset).</param>
    /// <param name="overlap">How long the old sprite keeps drawing after `time`, in milliseconds.</param>
    /// <returns>The handle of the sprite showing the new texture</returns>
    public Model.Handle SwitchTexture(double time, string texturePath, double overlap) =>
        this.SwitchTexture(new SpriteSwitchTextureOptions { Time = time, TexturePath = texturePath, Overlap = overlap });

    /// <summary>
    /// Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).
    /// </summary>
    /// <param name="options">A request to switch a sprite to another texture at a time with a hard cut.</param>
    /// <returns>The handle of the sprite showing the new texture</returns>
    public Model.Handle SwitchTexture(SpriteSwitchTextureOptions options) => api.SwitchTexture(new Model.SpriteSwitchTextureRequest(layer: this.layer, overlap: options.Overlap, sprite: this.sprite, texturePath: options.TexturePath, time: options.Time));

    /// <summary>
    /// Return the sprite's effective command time span.
    /// </summary>
    /// <returns>The sprite's command time span</returns>
    public Model.TimeRangeResult TimeRange() => api.TimeRange(new Model.HandleRequest(layer: this.layer, sprite: this.sprite));

    /// <summary>
    /// Write the sprite as .osb text using optional writer settings.
    /// </summary>
    /// <returns>The sprite's `.osb` text</returns>
    public string WriteOsb() =>
        this.WriteOsb(new SpriteWriteOsbOptions {  });

    /// <summary>
    /// Write the sprite as .osb text using optional writer settings.
    /// </summary>
    /// <param name="exportSettings">Optional writer/export settings.</param>
    /// <returns>The sprite's `.osb` text</returns>
    public string WriteOsb(Model.ExportSettings exportSettings) =>
        this.WriteOsb(new SpriteWriteOsbOptions { ExportSettings = exportSettings });

    /// <summary>
    /// Write the sprite as .osb text using optional writer settings.
    /// </summary>
    /// <param name="options">Write one sprite to its `.osb` text form with writer settings.</param>
    /// <returns>The sprite's `.osb` text</returns>
    public string WriteOsb(SpriteWriteOsbOptions options) => api.WriteOsb(new Model.SpriteWriteOsbRequest(exportSettings: options.ExportSettings, layer: this.layer, sprite: this.sprite)).Value;
}
