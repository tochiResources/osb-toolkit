#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using AnimationRuntime = global::tochiRes.osbTK.Client.Runtime.Animation;
using GroupRuntime = global::tochiRes.osbTK.Client.Runtime.Group;
using SampleRuntime = global::tochiRes.osbTK.Client.Runtime.Sample;
using SpriteRuntime = global::tochiRes.osbTK.Client.Runtime.Sprite;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Group` base client.
/// </summary>
public abstract class Group : IDisposable
{
    private readonly GroupAPI api;
    private readonly int handle;

    /// <summary>
    /// Creates a new abstract `Group` base client.
    /// </summary>
    protected Group(Configuration configuration, GroupAPI api, int handle)
    {
        ClientConfiguration = configuration;
        this.api = api;
        this.handle = handle;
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
    /// The group handle.
    /// </summary>
    public int Handle => handle;

    /// <summary>Creates the public sprite client for a layer/sprite handle pair.</summary>
    protected abstract SpriteRuntime CreateSpriteClient(int layer, int sprite);

    /// <summary>Creates the public animation client for a layer/sprite handle pair.</summary>
    protected abstract AnimationRuntime CreateAnimationClient(int layer, int sprite);

    /// <summary>Creates the public sample client for a layer/sample handle pair.</summary>
    protected abstract SampleRuntime CreateSampleClient(int layer, int sample);

    /// <summary>Creates the public group client for a child group handle.</summary>
    protected abstract GroupRuntime CreateGroupClient(int handle);

    /// <summary>
    /// Record a depth index on the group for ordering diagnostics and exports.
    /// </summary>
    /// <param name="Index">The index to record.</param>
    public GroupRuntime AddIndex(double Index) =>
        this.AddIndex(new GroupAddIndexOptions { Index = Index });

    /// <summary>
    /// Record a depth index on the group for ordering diagnostics and exports.
    /// </summary>
    /// <param name="options">Record a depth index on a group.</param>
    public GroupRuntime AddIndex(GroupAddIndexOptions options)
    {
        api.AddIndex(new Model.GroupAddIndexRequest(options.Index, this.handle));
        return (GroupRuntime)this;
    }

    /// <summary>
    /// Move the group to a different standard osu! layer.
    /// </summary>
    /// <param name="OsbLayer">The destination osu! layer.</param>
    public GroupRuntime ChangePosition(Model.OsbLayer OsbLayer) =>
        this.ChangePosition(new GroupChangePositionOptions { OsbLayer = OsbLayer });

    /// <summary>
    /// Move the group to a different standard osu! layer.
    /// </summary>
    /// <param name="options">Move a group to another osu! layer (`ChangePosition`).</param>
    public GroupRuntime ChangePosition(GroupChangePositionOptions options)
    {
        api.ChangePosition(new Model.GroupChangePositionRequest(this.handle, options.OsbLayer));
        return (GroupRuntime)this;
    }

    /// <summary>
    /// Remove all transform commands from the group and report whether any were cleared.
    /// </summary>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands() =>
        this.ClearAllCommands(new GroupClearOptions {  });

    /// <summary>
    /// Remove all transform commands from the group and report whether any were cleared.
    /// </summary>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(bool? CleanCut) =>
        this.ClearAllCommands(new GroupClearOptions { CleanCut = CleanCut });

    /// <summary>
    /// Remove all transform commands from the group and report whether any were cleared.
    /// </summary>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <param name="FromTime">The range start in milliseconds (unbounded when omitted).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(bool? CleanCut, double? FromTime) =>
        this.ClearAllCommands(new GroupClearOptions { CleanCut = CleanCut, FromTime = FromTime });

    /// <summary>
    /// Remove all transform commands from the group and report whether any were cleared.
    /// </summary>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <param name="FromTime">The range start in milliseconds (unbounded when omitted).</param>
    /// <param name="ToTime">The range end in milliseconds (unbounded when omitted).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(bool? CleanCut, double? FromTime, double? ToTime) =>
        this.ClearAllCommands(new GroupClearOptions { CleanCut = CleanCut, FromTime = FromTime, ToTime = ToTime });

    /// <summary>
    /// Remove all transform commands from the group and report whether any were cleared.
    /// </summary>
    /// <param name="options">Clear all commands on a group, optionally within a time range.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(GroupClearOptions options) => api.ClearAllCommands(new Model.GroupClearRequest(options.CleanCut, options.FromTime, this.handle, options.ToTime)).Value;

    /// <summary>
    /// Clear group transform commands matching a kind or time range.
    /// </summary>
    /// <param name="Kind">The command kind to clear.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind Kind) =>
        this.ClearCommands(new GroupClearCommandsOptions { Kind = Kind });

    /// <summary>
    /// Clear group transform commands matching a kind or time range.
    /// </summary>
    /// <param name="Kind">The command kind to clear.</param>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind Kind, bool? CleanCut) =>
        this.ClearCommands(new GroupClearCommandsOptions { Kind = Kind, CleanCut = CleanCut });

    /// <summary>
    /// Clear group transform commands matching a kind or time range.
    /// </summary>
    /// <param name="Kind">The command kind to clear.</param>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <param name="FromTime">The range start in milliseconds (unbounded when omitted).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind Kind, bool? CleanCut, double? FromTime) =>
        this.ClearCommands(new GroupClearCommandsOptions { Kind = Kind, CleanCut = CleanCut, FromTime = FromTime });

    /// <summary>
    /// Clear group transform commands matching a kind or time range.
    /// </summary>
    /// <param name="Kind">The command kind to clear.</param>
    /// <param name="CleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <param name="FromTime">The range start in milliseconds (unbounded when omitted).</param>
    /// <param name="ToTime">The range end in milliseconds (unbounded when omitted).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind Kind, bool? CleanCut, double? FromTime, double? ToTime) =>
        this.ClearCommands(new GroupClearCommandsOptions { Kind = Kind, CleanCut = CleanCut, FromTime = FromTime, ToTime = ToTime });

    /// <summary>
    /// Clear group transform commands matching a kind or time range.
    /// </summary>
    /// <param name="options">Clear commands of one kind on a group, optionally within a time range.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(GroupClearCommandsOptions options) => api.ClearCommands(new Model.GroupClearCommandsRequest(options.CleanCut, options.FromTime, options.Kind, this.handle, options.ToTime)).Value;

    /// <summary>
    /// Append a transform command to the group that applies vector math to all descendant sprites.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    public GroupRuntime Command(string Kind, double StartTime, double EndTime, Model.Easing Easing) =>
        this.Command(new GroupCommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing });

    /// <summary>
    /// Append a transform command to the group that applies vector math to all descendant sprites.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    public GroupRuntime Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start) =>
        this.Command(new GroupCommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start });

    /// <summary>
    /// Append a transform command to the group that applies vector math to all descendant sprites.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    /// <param name="End">The end value (scalar, point or color).</param>
    public GroupRuntime Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End) =>
        this.Command(new GroupCommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End });

    /// <summary>
    /// Append a transform command to the group that applies vector math to all descendant sprites.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    /// <param name="End">The end value (scalar, point or color).</param>
    /// <param name="Parameter">The parameter kind for a `parameter` command.</param>
    public GroupRuntime Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter) =>
        this.Command(new GroupCommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End, Parameter = Parameter });

    /// <summary>
    /// Append a transform command to the group that applies vector math to all descendant sprites.
    /// </summary>
    /// <param name="Kind">The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Start">The start value (scalar, point or color).</param>
    /// <param name="End">The end value (scalar, point or color).</param>
    /// <param name="Parameter">The parameter kind for a `parameter` command.</param>
    /// <param name="CubicBezier">An optional CSS-style cubic-bezier custom easing.</param>
    public GroupRuntime Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter, Model.CubicBezierEasing CubicBezier) =>
        this.Command(new GroupCommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End, Parameter = Parameter, CubicBezier = CubicBezier });

    /// <summary>
    /// Append a transform command to the group that applies vector math to all descendant sprites.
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
    public GroupRuntime Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter, Model.CubicBezierEasing CubicBezier, Model.CommandValue EndValue) =>
        this.Command(new GroupCommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End, Parameter = Parameter, CubicBezier = CubicBezier, EndValue = EndValue });

    /// <summary>
    /// Append a transform command to the group that applies vector math to all descendant sprites.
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
    public GroupRuntime Command(string Kind, double StartTime, double EndTime, Model.Easing Easing, object Start, object End, Model.ParameterType? Parameter, Model.CubicBezierEasing CubicBezier, Model.CommandValue EndValue, Model.CommandValue StartValue) =>
        this.Command(new GroupCommandOptions { Kind = Kind, StartTime = StartTime, EndTime = EndTime, Easing = Easing, Start = Start, End = End, Parameter = Parameter, CubicBezier = CubicBezier, EndValue = EndValue, StartValue = StartValue });

    /// <summary>
    /// Append a transform command to the group that applies vector math to all descendant sprites.
    /// </summary>
    /// <param name="options">Append a transform command to a group.</param>
    public GroupRuntime Command(GroupCommandOptions options)
    {
        api.Command(new Model.GroupCommandRequest(options.CubicBezier, options.Easing, options.End, options.EndTime, options.EndValue, options.Kind, this.handle, options.Parameter, options.Start, options.StartTime, options.StartValue));
        return (GroupRuntime)this;
    }

    /// <summary>
    /// Return command counts, costs, bounds and diagnostics for the group transform.
    /// </summary>
    /// <returns>The group's command statistics</returns>
    public Model.SpriteCommandStats CommandStats() => api.CommandStats(new Model.GroupRequest(this.handle));

    /// <summary>
    /// Return the group's transform commands, loops and triggers.
    /// </summary>
    /// <returns>The group's commands, loops and triggers</returns>
    public Model.SpriteCommandsResult Commands() => api.Commands(new Model.GroupRequest(this.handle));

    /// <summary>
    /// Create an animation sprite inside this group and return its layer/sprite handle.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Frames">The number of frames.</param>
    /// <param name="FrameDelay">Delay between frames, in milliseconds.</param>
    /// <param name="LoopType">How the animation loops.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Position">The initial position.</param>
    /// <returns>The new animation handle inside the group</returns>
    public AnimationRuntime CreateAnimation(string Path, int Frames, double FrameDelay, Model.OsbLoopType LoopType, Model.OsbOrigin Origin, Model.Vector2 Position) =>
        this.CreateAnimation(new CreateAnimationOptions { Path = Path, Frames = Frames, FrameDelay = FrameDelay, LoopType = LoopType, Origin = Origin, Position = Position });

    /// <summary>
    /// Create an animation sprite inside this group and return its layer/sprite handle.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Frames">The number of frames.</param>
    /// <param name="FrameDelay">Delay between frames, in milliseconds.</param>
    /// <param name="LoopType">How the animation loops.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Layer">The target layer name.</param>
    /// <returns>The new animation handle inside the group</returns>
    public AnimationRuntime CreateAnimation(string Path, int Frames, double FrameDelay, Model.OsbLoopType LoopType, Model.OsbOrigin Origin, Model.Vector2 Position, string Layer) =>
        this.CreateAnimation(new CreateAnimationOptions { Path = Path, Frames = Frames, FrameDelay = FrameDelay, LoopType = LoopType, Origin = Origin, Position = Position, Layer = Layer });

    /// <summary>
    /// Create an animation sprite inside this group and return its layer/sprite handle.
    /// </summary>
    /// <param name="options">Create an animation sprite.</param>
    /// <returns>The new animation handle inside the group</returns>
    public AnimationRuntime CreateAnimation(CreateAnimationOptions options)
    {
        var handle = api.CreateAnimation(new Model.CreateAnimationRequest(options.FrameDelay, options.Frames, options.Layer, this.handle, options.LoopType, options.Origin, options.Path, options.Position));
        return CreateAnimationClient(handle.Layer, handle.Sprite);
    }

    /// <summary>
    /// Create a nested child group inside this group and return its handle.
    /// </summary>
    /// <returns>The created nested group handle under the layer or group</returns>
    public GroupRuntime CreateGroup()
    {
        var handle = api.CreateGroup(new Model.GroupRequest(this.handle));
        return CreateGroupClient(handle.Layer);
    }

    /// <summary>
    /// Create a sound sample inside this group and return its layer/sample handle.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The new sample handle inside the group</returns>
    public SampleRuntime CreateSample(string Path, double Time) =>
        this.CreateSample(new CreateSampleOptions { Path = Path, Time = Time });

    /// <summary>
    /// Create a sound sample inside this group and return its layer/sample handle.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Volume">The sample volume (`0..=100`).</param>
    /// <returns>The new sample handle inside the group</returns>
    public SampleRuntime CreateSample(string Path, double Time, double? Volume) =>
        this.CreateSample(new CreateSampleOptions { Path = Path, Time = Time, Volume = Volume });

    /// <summary>
    /// Create a sound sample inside this group and return its layer/sample handle.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Volume">The sample volume (`0..=100`).</param>
    /// <param name="Layer">The target layer name.</param>
    /// <returns>The new sample handle inside the group</returns>
    public SampleRuntime CreateSample(string Path, double Time, double? Volume, string Layer) =>
        this.CreateSample(new CreateSampleOptions { Path = Path, Time = Time, Volume = Volume, Layer = Layer });

    /// <summary>
    /// Create a sound sample inside this group and return its layer/sample handle.
    /// </summary>
    /// <param name="options">Create a sound sample on a layer.</param>
    /// <returns>The new sample handle inside the group</returns>
    public SampleRuntime CreateSample(CreateSampleOptions options)
    {
        var handle = api.CreateSample(new Model.CreateSampleRequest(options.Layer, this.handle, options.Path, options.Time, options.Volume));
        return CreateSampleClient(handle.Layer, handle.Sample);
    }

    /// <summary>
    /// Create a sprite inside this group and return its layer/sprite handle.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <returns>The new sprite handle inside the group</returns>
    public SpriteRuntime CreateSprite(string Path, Model.OsbOrigin Origin) =>
        this.CreateSprite(new CreateSpriteOptions { Path = Path, Origin = Origin });

    /// <summary>
    /// Create a sprite inside this group and return its layer/sprite handle.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Position">The initial position; omitted means the sprite's default.</param>
    /// <returns>The new sprite handle inside the group</returns>
    public SpriteRuntime CreateSprite(string Path, Model.OsbOrigin Origin, Model.Vector2 Position) =>
        this.CreateSprite(new CreateSpriteOptions { Path = Path, Origin = Origin, Position = Position });

    /// <summary>
    /// Create a sprite inside this group and return its layer/sprite handle.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Position">The initial position; omitted means the sprite's default.</param>
    /// <param name="Layer">The target layer name.</param>
    /// <returns>The new sprite handle inside the group</returns>
    public SpriteRuntime CreateSprite(string Path, Model.OsbOrigin Origin, Model.Vector2 Position, string Layer) =>
        this.CreateSprite(new CreateSpriteOptions { Path = Path, Origin = Origin, Position = Position, Layer = Layer });

    /// <summary>
    /// Create a sprite inside this group and return its layer/sprite handle.
    /// </summary>
    /// <param name="options">Create a sprite.</param>
    /// <returns>The new sprite handle inside the group</returns>
    public SpriteRuntime CreateSprite(CreateSpriteOptions options)
    {
        var handle = api.CreateSprite(new Model.CreateSpriteRequest(options.Layer, this.handle, options.Origin, options.Path, options.Position));
        return CreateSpriteClient(handle.Layer, handle.Sprite);
    }

    /// <summary>
    /// Discard the group and its contents from the storyboard, returning the top-level layer count.
    /// </summary>
    /// <returns>The remaining top-level layer count</returns>
    public int Discard() => api.Discard(new Model.GroupRequest(this.handle)).LayerCount;

    /// <summary>
    /// Exclude a direct child sprite of the group from output and report whether it existed.
    /// </summary>
    /// <param name="sprite">The sprite handle.</param>
    /// <returns>Whether the sprite was discarded</returns>
    public bool DiscardSprite(int sprite) => api.DiscardSprite(new Model.HandleRequest(this.handle, sprite)).Value;

    /// <summary>
    /// Flush zero-duration sprites from the group and return the removed count.
    /// </summary>
    /// <returns>The number of sprites removed</returns>
    public int Flush() => api.Flush(new Model.GroupRequest(this.handle)).Removed;

    /// <summary>
    /// Check whether the group's sampled bounds intersect the screen at a time.
    /// </summary>
    /// <param name="Size">The group bitmap size in pixels.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Whether the group's bounds intersect the screen</returns>
    public bool InScreenBounds(Model.Vector2 Size, double Time) =>
        this.InScreenBounds(new GroupBoundsOptions { Size = Size, Time = Time });

    /// <summary>
    /// Check whether the group's sampled bounds intersect the screen at a time.
    /// </summary>
    /// <param name="Size">The group bitmap size in pixels.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Bounds">A custom storyboard bounds rectangle (defaults to the widescreen area).</param>
    /// <returns>Whether the group's bounds intersect the screen</returns>
    public bool InScreenBounds(Model.Vector2 Size, double Time, Model.Box2 Bounds) =>
        this.InScreenBounds(new GroupBoundsOptions { Size = Size, Time = Time, Bounds = Bounds });

    /// <summary>
    /// Check whether the group's sampled bounds intersect the screen at a time.
    /// </summary>
    /// <param name="Size">The group bitmap size in pixels.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Bounds">A custom storyboard bounds rectangle (defaults to the widescreen area).</param>
    /// <param name="OriginOffset">An additional origin offset in texture pixels.</param>
    /// <returns>Whether the group's bounds intersect the screen</returns>
    public bool InScreenBounds(Model.Vector2 Size, double Time, Model.Box2 Bounds, Model.Vector2 OriginOffset) =>
        this.InScreenBounds(new GroupBoundsOptions { Size = Size, Time = Time, Bounds = Bounds, OriginOffset = OriginOffset });

    /// <summary>
    /// Check whether the group's sampled bounds intersect the screen at a time.
    /// </summary>
    /// <param name="options">Check whether a group's sampled bounds intersect the screen.</param>
    /// <returns>Whether the group's bounds intersect the screen</returns>
    public bool InScreenBounds(GroupBoundsOptions options) => api.InScreenBounds(new Model.GroupBoundsRequest(options.Bounds, this.handle, options.OriginOffset, options.Size, options.Time)).Value;

    /// <summary>
    /// Return the group's recorded depth indexes with their lowest and highest bounds.
    /// </summary>
    /// <returns>The group's indexes and bounds</returns>
    public Model.GroupIndexesResult Indexes() => api.Indexes(new Model.GroupRequest(this.handle));

    /// <summary>
    /// Return whether any group transform command is active at the requested time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Whether a group command is active</returns>
    public bool IsActive(double Time) =>
        this.IsActive(new GroupTimeOptions { Time = Time });

    /// <summary>
    /// Return whether any group transform command is active at the requested time.
    /// </summary>
    /// <param name="options">Sample a group's transform at a time.</param>
    /// <returns>Whether a group command is active</returns>
    public bool IsActive(GroupTimeOptions options) => api.IsActive(new Model.GroupTimeRequest(this.handle, options.Time)).Value;

    /// <summary>
    /// Move the group first among its siblings so it draws below them.
    /// </summary>
    public GroupRuntime MoveToBottom()
    {
        api.MoveToBottom(new Model.GroupRequest(this.handle));
        return (GroupRuntime)this;
    }

    /// <summary>
    /// Move the group last among its siblings so it draws above them.
    /// </summary>
    public GroupRuntime MoveToTop()
    {
        api.MoveToTop(new Model.GroupRequest(this.handle));
        return (GroupRuntime)this;
    }

    /// <summary>
    /// Set whether the group's children are emitted in reverse depth order.
    /// </summary>
    /// <param name="Value">Whether children are emitted in reverse order.</param>
    public GroupRuntime ReverseDepth(bool Value) =>
        this.ReverseDepth(new GroupReverseDepthOptions { Value = Value });

    /// <summary>
    /// Set whether the group's children are emitted in reverse depth order.
    /// </summary>
    /// <param name="options">Set a group's reverse-depth flag.</param>
    public GroupRuntime ReverseDepth(GroupReverseDepthOptions options)
    {
        api.ReverseDepth(new Model.GroupReverseDepthRequest(this.handle, options.Value));
        return (GroupRuntime)this;
    }

    /// <summary>
    /// Return the sound samples directly attached to this group.
    /// </summary>
    /// <returns>The group's sound samples</returns>
    public Model.SamplesResult Samples() => api.Samples(new Model.GroupRequest(this.handle));

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState() =>
        this.SetInitialState(new GroupInitialStateOptions {  });

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState(bool? Additive) =>
        this.SetInitialState(new GroupInitialStateOptions { Additive = Additive });

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Anchor">The new initial origin anchor offset.</param>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState(bool? Additive, Model.Vector2 Anchor) =>
        this.SetInitialState(new GroupInitialStateOptions { Additive = Additive, Anchor = Anchor });

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Anchor">The new initial origin anchor offset.</param>
    /// <param name="Color">The new initial color tint.</param>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState(bool? Additive, Model.Vector2 Anchor, Model.Color4 Color) =>
        this.SetInitialState(new GroupInitialStateOptions { Additive = Additive, Anchor = Anchor, Color = Color });

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Anchor">The new initial origin anchor offset.</param>
    /// <param name="Color">The new initial color tint.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState(bool? Additive, Model.Vector2 Anchor, Model.Color4 Color, bool? FlipH) =>
        this.SetInitialState(new GroupInitialStateOptions { Additive = Additive, Anchor = Anchor, Color = Color, FlipH = FlipH });

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Anchor">The new initial origin anchor offset.</param>
    /// <param name="Color">The new initial color tint.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <param name="FlipV">The new initial vertical-flip flag.</param>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState(bool? Additive, Model.Vector2 Anchor, Model.Color4 Color, bool? FlipH, bool? FlipV) =>
        this.SetInitialState(new GroupInitialStateOptions { Additive = Additive, Anchor = Anchor, Color = Color, FlipH = FlipH, FlipV = FlipV });

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Anchor">The new initial origin anchor offset.</param>
    /// <param name="Color">The new initial color tint.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <param name="FlipV">The new initial vertical-flip flag.</param>
    /// <param name="Opacity">The new initial opacity in `0..=1`.</param>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState(bool? Additive, Model.Vector2 Anchor, Model.Color4 Color, bool? FlipH, bool? FlipV, double? Opacity) =>
        this.SetInitialState(new GroupInitialStateOptions { Additive = Additive, Anchor = Anchor, Color = Color, FlipH = FlipH, FlipV = FlipV, Opacity = Opacity });

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Anchor">The new initial origin anchor offset.</param>
    /// <param name="Color">The new initial color tint.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <param name="FlipV">The new initial vertical-flip flag.</param>
    /// <param name="Opacity">The new initial opacity in `0..=1`.</param>
    /// <param name="Position">The new initial position.</param>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState(bool? Additive, Model.Vector2 Anchor, Model.Color4 Color, bool? FlipH, bool? FlipV, double? Opacity, Model.Vector2 Position) =>
        this.SetInitialState(new GroupInitialStateOptions { Additive = Additive, Anchor = Anchor, Color = Color, FlipH = FlipH, FlipV = FlipV, Opacity = Opacity, Position = Position });

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Anchor">The new initial origin anchor offset.</param>
    /// <param name="Color">The new initial color tint.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <param name="FlipV">The new initial vertical-flip flag.</param>
    /// <param name="Opacity">The new initial opacity in `0..=1`.</param>
    /// <param name="Position">The new initial position.</param>
    /// <param name="Rotation">The new initial rotation in radians.</param>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState(bool? Additive, Model.Vector2 Anchor, Model.Color4 Color, bool? FlipH, bool? FlipV, double? Opacity, Model.Vector2 Position, double? Rotation) =>
        this.SetInitialState(new GroupInitialStateOptions { Additive = Additive, Anchor = Anchor, Color = Color, FlipH = FlipH, FlipV = FlipV, Opacity = Opacity, Position = Position, Rotation = Rotation });

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <param name="Additive">The new initial additive flag.</param>
    /// <param name="Anchor">The new initial origin anchor offset.</param>
    /// <param name="Color">The new initial color tint.</param>
    /// <param name="FlipH">The new initial horizontal-flip flag.</param>
    /// <param name="FlipV">The new initial vertical-flip flag.</param>
    /// <param name="Opacity">The new initial opacity in `0..=1`.</param>
    /// <param name="Position">The new initial position.</param>
    /// <param name="Rotation">The new initial rotation in radians.</param>
    /// <param name="Scale">The new initial scale.</param>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState(bool? Additive, Model.Vector2 Anchor, Model.Color4 Color, bool? FlipH, bool? FlipV, double? Opacity, Model.Vector2 Position, double? Rotation, Model.Vector2 Scale) =>
        this.SetInitialState(new GroupInitialStateOptions { Additive = Additive, Anchor = Anchor, Color = Color, FlipH = FlipH, FlipV = FlipV, Opacity = Opacity, Position = Position, Rotation = Rotation, Scale = Scale });

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <param name="options">Update a group's initial transform state.</param>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState(GroupInitialStateOptions options) => api.SetInitialState(new Model.GroupInitialStateRequest(options.Additive, options.Anchor, options.Color, options.FlipH, options.FlipV, this.handle, options.Opacity, options.Position, options.Rotation, options.Scale));

    /// <summary>
    /// Return the sprites directly attached to this group.
    /// </summary>
    /// <returns>The group's sprites</returns>
    public Model.SpritesResult Sprites() => api.Sprites(new Model.GroupRequest(this.handle));

    /// <summary>
    /// Sample the group's transform state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled group state</returns>
    public Model.SpriteState StateAt(double Time) =>
        this.StateAt(new GroupTimeOptions { Time = Time });

    /// <summary>
    /// Sample the group's transform state at a time.
    /// </summary>
    /// <param name="options">Sample a group's transform at a time.</param>
    /// <returns>The sampled group state</returns>
    public Model.SpriteState StateAt(GroupTimeOptions options) => api.StateAt(new Model.GroupTimeRequest(this.handle, options.Time));

    /// <summary>
    /// Return the group's transform command time span.
    /// </summary>
    /// <returns>The group's transform time span</returns>
    public Model.TimeRangeResult TimeRange() => api.TimeRange(new Model.GroupRequest(this.handle));
}
