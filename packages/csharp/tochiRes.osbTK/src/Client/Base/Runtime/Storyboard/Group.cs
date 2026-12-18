#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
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
    /// <param name="index">The index to record.</param>
    public GroupRuntime AddIndex(double index) =>
        this.AddIndex(new GroupAddIndexOptions { Index = index });

    /// <summary>
    /// Record a depth index on the group for ordering diagnostics and exports.
    /// </summary>
    /// <param name="options">Record a depth index on a group.</param>
    public GroupRuntime AddIndex(GroupAddIndexOptions options)
    {
        api.AddIndex(new Model.GroupAddIndexRequest(index: options.Index, layer: this.handle));
        return (GroupRuntime)this;
    }

    /// <summary>
    /// Move the group to a different standard osu! layer.
    /// </summary>
    /// <param name="osbLayer">The destination osu! layer.</param>
    public GroupRuntime ChangePosition(Model.OsbLayer osbLayer) =>
        this.ChangePosition(new GroupChangePositionOptions { OsbLayer = osbLayer });

    /// <summary>
    /// Move the group to a different standard osu! layer.
    /// </summary>
    /// <param name="options">Move a group to another osu! layer (`ChangePosition`).</param>
    public GroupRuntime ChangePosition(GroupChangePositionOptions options)
    {
        api.ChangePosition(new Model.GroupChangePositionRequest(layer: this.handle, osbLayer: options.OsbLayer));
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
    /// <param name="cleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(bool? cleanCut) =>
        this.ClearAllCommands(new GroupClearOptions { CleanCut = cleanCut });

    /// <summary>
    /// Remove all transform commands from the group and report whether any were cleared.
    /// </summary>
    /// <param name="cleanCut">Split/trim overlapping commands at the cut boundaries (default `true`).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(bool? cleanCut, GroupClearOptions options)
    {
        options.CleanCut = cleanCut;
        return this.ClearAllCommands(options);
    }

    /// <summary>
    /// Remove all transform commands from the group and report whether any were cleared.
    /// </summary>
    /// <param name="options">Clear all commands on a group, optionally within a time range.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearAllCommands(GroupClearOptions options) => api.ClearAllCommands(new Model.GroupClearRequest(cleanCut: options.CleanCut, fromTime: options.FromTime, layer: this.handle, toTime: options.ToTime)).Value;

    /// <summary>
    /// Clear group transform commands matching a kind or time range.
    /// </summary>
    /// <param name="kind">The command kind to clear.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind kind) =>
        this.ClearCommands(new GroupClearCommandsOptions { Kind = kind });

    /// <summary>
    /// Clear group transform commands matching a kind or time range.
    /// </summary>
    /// <param name="kind">The command kind to clear.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(Model.StoryboardCommandKind kind, GroupClearCommandsOptions options)
    {
        options.Kind = kind;
        return this.ClearCommands(options);
    }

    /// <summary>
    /// Clear group transform commands matching a kind or time range.
    /// </summary>
    /// <param name="options">Clear commands of one kind on a group, optionally within a time range.</param>
    /// <returns>Whether any commands were cleared</returns>
    public bool ClearCommands(GroupClearCommandsOptions options) => api.ClearCommands(new Model.GroupClearCommandsRequest(cleanCut: options.CleanCut, fromTime: options.FromTime, kind: options.Kind, layer: this.handle, toTime: options.ToTime)).Value;

    /// <summary>
    /// Append a transform command to the group that applies vector math to all descendant sprites.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="time">The command start time in milliseconds.</param>
    /// <param name="value">The typed start value (scalar, point, color or parameter).</param>
    public GroupRuntime Command(Model.CommandRequestKind kind, double time, Model.CommandValue value) =>
        this.Command(new GroupCommandOptions { Kind = kind, StartTime = time, EndTime = time, Start = value, End = value });

    /// <summary>
    /// Append a transform command to the group that applies vector math to all descendant sprites.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startValue">The typed start value (scalar, point, color or parameter).</param>
    /// <param name="endValue">The typed end value (scalar, point, color or parameter).</param>
    public GroupRuntime Command(Model.CommandRequestKind kind, double startTime, double endTime, Model.CommandValue startValue, Model.CommandValue endValue) =>
        this.Command(new GroupCommandOptions { Kind = kind, StartTime = startTime, EndTime = endTime, Start = startValue, End = endValue });

    /// <summary>
    /// Append a transform command to the group that applies vector math to all descendant sprites.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="easing">The easing function or custom cubic-bezier curve.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startValue">The typed start value (scalar, point, color or parameter).</param>
    /// <param name="endValue">The typed end value (scalar, point, color or parameter).</param>
    public GroupRuntime Command(Model.CommandRequestKind kind, Model.EasingValue easing, double startTime, double endTime, Model.CommandValue startValue, Model.CommandValue endValue) =>
        this.Command(new GroupCommandOptions { Kind = kind, Easing = easing, StartTime = startTime, EndTime = endTime, Start = startValue, End = endValue });

    /// <summary>
    /// Append a transform command to the group that applies vector math to all descendant sprites.
    /// </summary>
    /// <param name="kind">The command kind.</param>
    /// <param name="easing">The easing function or custom cubic-bezier curve.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="startValue">The typed start value (scalar, point, color or parameter).</param>
    /// <param name="endValue">The typed end value (scalar, point, color or parameter).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    public GroupRuntime Command(Model.CommandRequestKind kind, Model.EasingValue easing, double startTime, double endTime, Model.CommandValue startValue, Model.CommandValue endValue, GroupCommandOptions options)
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
    /// Append a transform command to the group that applies vector math to all descendant sprites.
    /// </summary>
    /// <param name="options">Append a transform command to a group.</param>
    public GroupRuntime Command(GroupCommandOptions options)
    {
        api.Command(new Model.GroupCommandRequest(easing: options.Easing, end: options.End, endTime: options.EndTime, kind: options.Kind, layer: this.handle, varParameter: options.Parameter, start: options.Start, startTime: options.StartTime));
        return (GroupRuntime)this;
    }

    /// <summary>
    /// Return command counts, costs, bounds and diagnostics for the group transform.
    /// </summary>
    /// <returns>The group's command statistics</returns>
    public Model.SpriteCommandStats CommandStats() => api.CommandStats(new Model.GroupRequest(layer: this.handle));

    /// <summary>
    /// Return the group's transform commands, loops and triggers.
    /// </summary>
    /// <returns>The group's commands, loops and triggers</returns>
    public Model.SpriteCommandsResult Commands() => api.Commands(new Model.GroupRequest(layer: this.handle));

    /// <summary>
    /// Create an animation sprite inside this group and return its layer/sprite handle.
    /// </summary>
    /// <param name="path">The texture path (relative to the mapset).</param>
    /// <param name="frames">The number of frames.</param>
    /// <param name="frameDelay">Delay between frames, in milliseconds.</param>
    /// <param name="loopType">How the animation loops.</param>
    /// <param name="origin">The sprite anchor origin.</param>
    /// <param name="position">The initial position.</param>
    /// <returns>The new animation handle inside the group</returns>
    public AnimationRuntime CreateAnimation(string path, int frames, double frameDelay, Model.OsbLoopType loopType, Model.OsbOrigin origin, Model.Vector2 position) =>
        this.CreateAnimation(new CreateAnimationOptions { Path = path, Frames = frames, FrameDelay = frameDelay, LoopType = loopType, Origin = origin, Position = position });

    /// <summary>
    /// Create an animation sprite inside this group and return its layer/sprite handle.
    /// </summary>
    /// <param name="path">The texture path (relative to the mapset).</param>
    /// <param name="frames">The number of frames.</param>
    /// <param name="frameDelay">Delay between frames, in milliseconds.</param>
    /// <param name="loopType">How the animation loops.</param>
    /// <param name="origin">The sprite anchor origin.</param>
    /// <param name="position">The initial position.</param>
    /// <param name="layer">The target layer name.</param>
    /// <returns>The new animation handle inside the group</returns>
    public AnimationRuntime CreateAnimation(string path, int frames, double frameDelay, Model.OsbLoopType loopType, Model.OsbOrigin origin, Model.Vector2 position, string layer) =>
        this.CreateAnimation(new CreateAnimationOptions { Path = path, Frames = frames, FrameDelay = frameDelay, LoopType = loopType, Origin = origin, Position = position, Layer = layer });

    /// <summary>
    /// Create an animation sprite inside this group and return its layer/sprite handle.
    /// </summary>
    /// <param name="options">Create an animation sprite.</param>
    /// <returns>The new animation handle inside the group</returns>
    public AnimationRuntime CreateAnimation(CreateAnimationOptions options)
    {
        var handle = api.CreateAnimation(new Model.CreateAnimationRequest(frameDelay: options.FrameDelay, frames: options.Frames, layer: options.Layer, layerHandle: this.handle, loopType: options.LoopType, origin: options.Origin, path: options.Path, position: options.Position));
        return CreateAnimationClient(handle.Layer, handle.Sprite);
    }

    /// <summary>
    /// Create a nested child group inside this group and return its handle.
    /// </summary>
    /// <returns>The created nested group handle under the layer or group</returns>
    public GroupRuntime CreateGroup()
    {
        var handle = api.CreateGroup(new Model.GroupRequest(layer: this.handle));
        return CreateGroupClient(handle.Layer);
    }

    /// <summary>
    /// Create a sound sample inside this group and return its layer/sample handle.
    /// </summary>
    /// <param name="path">The sample path (relative to the mapset).</param>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The new sample handle inside the group</returns>
    public SampleRuntime CreateSample(string path, double time) =>
        this.CreateSample(new CreateSampleOptions { Path = path, Time = time });

    /// <summary>
    /// Create a sound sample inside this group and return its layer/sample handle.
    /// </summary>
    /// <param name="path">The sample path (relative to the mapset).</param>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <param name="volume">The sample volume (`0..=100`).</param>
    /// <returns>The new sample handle inside the group</returns>
    public SampleRuntime CreateSample(string path, double time, double? volume) =>
        this.CreateSample(new CreateSampleOptions { Path = path, Time = time, Volume = volume });

    /// <summary>
    /// Create a sound sample inside this group and return its layer/sample handle.
    /// </summary>
    /// <param name="path">The sample path (relative to the mapset).</param>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <param name="volume">The sample volume (`0..=100`).</param>
    /// <param name="layer">The target layer name.</param>
    /// <returns>The new sample handle inside the group</returns>
    public SampleRuntime CreateSample(string path, double time, double? volume, string layer) =>
        this.CreateSample(new CreateSampleOptions { Path = path, Time = time, Volume = volume, Layer = layer });

    /// <summary>
    /// Create a sound sample inside this group and return its layer/sample handle.
    /// </summary>
    /// <param name="options">Create a sound sample on a layer.</param>
    /// <returns>The new sample handle inside the group</returns>
    public SampleRuntime CreateSample(CreateSampleOptions options)
    {
        var handle = api.CreateSample(new Model.CreateSampleRequest(layer: options.Layer, layerHandle: this.handle, path: options.Path, time: options.Time, volume: options.Volume));
        return CreateSampleClient(handle.Layer, handle.Sample);
    }

    /// <summary>
    /// Create a sprite inside this group and return its layer/sprite handle.
    /// </summary>
    /// <param name="path">The texture path (relative to the mapset).</param>
    /// <param name="origin">The sprite anchor origin.</param>
    /// <returns>The new sprite handle inside the group</returns>
    public SpriteRuntime CreateSprite(string path, Model.OsbOrigin origin) =>
        this.CreateSprite(new CreateSpriteOptions { Path = path, Origin = origin });

    /// <summary>
    /// Create a sprite inside this group and return its layer/sprite handle.
    /// </summary>
    /// <param name="path">The texture path (relative to the mapset).</param>
    /// <param name="origin">The sprite anchor origin.</param>
    /// <param name="position">The initial position; omitted means the sprite's default.</param>
    /// <returns>The new sprite handle inside the group</returns>
    public SpriteRuntime CreateSprite(string path, Model.OsbOrigin origin, Model.Vector2 position) =>
        this.CreateSprite(new CreateSpriteOptions { Path = path, Origin = origin, Position = position });

    /// <summary>
    /// Create a sprite inside this group and return its layer/sprite handle.
    /// </summary>
    /// <param name="path">The texture path (relative to the mapset).</param>
    /// <param name="origin">The sprite anchor origin.</param>
    /// <param name="position">The initial position; omitted means the sprite's default.</param>
    /// <param name="layer">The target layer name.</param>
    /// <returns>The new sprite handle inside the group</returns>
    public SpriteRuntime CreateSprite(string path, Model.OsbOrigin origin, Model.Vector2 position, string layer) =>
        this.CreateSprite(new CreateSpriteOptions { Path = path, Origin = origin, Position = position, Layer = layer });

    /// <summary>
    /// Create a sprite inside this group and return its layer/sprite handle.
    /// </summary>
    /// <param name="options">Create a sprite.</param>
    /// <returns>The new sprite handle inside the group</returns>
    public SpriteRuntime CreateSprite(CreateSpriteOptions options)
    {
        var handle = api.CreateSprite(new Model.CreateSpriteRequest(layer: options.Layer, layerHandle: this.handle, origin: options.Origin, path: options.Path, position: options.Position));
        return CreateSpriteClient(handle.Layer, handle.Sprite);
    }

    /// <summary>
    /// Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <returns>The group holding the text's unit sprites, in reading order</returns>
    public GroupRuntime CreateText(string text) =>
        this.CreateText(new LayerTextCreateOptions { Text = text });

    /// <summary>
    /// Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="position">The group position in storyboard pixels.</param>
    /// <returns>The group holding the text's unit sprites, in reading order</returns>
    public GroupRuntime CreateText(string text, Model.Vector2 position) =>
        this.CreateText(new LayerTextCreateOptions { Text = text, Position = position });

    /// <summary>
    /// Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="position">The group position in storyboard pixels.</param>
    /// <param name="unit">How the text is split into sprites.</param>
    /// <returns>The group holding the text's unit sprites, in reading order</returns>
    public GroupRuntime CreateText(string text, Model.Vector2 position, Model.TextUnit? unit) =>
        this.CreateText(new LayerTextCreateOptions { Text = text, Position = position, Unit = unit });

    /// <summary>
    /// Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="position">The group position in storyboard pixels.</param>
    /// <param name="unit">How the text is split into sprites.</param>
    /// <param name="style">The style.</param>
    /// <returns>The group holding the text's unit sprites, in reading order</returns>
    public GroupRuntime CreateText(string text, Model.Vector2 position, Model.TextUnit? unit, Model.TextStyle style) =>
        this.CreateText(new LayerTextCreateOptions { Text = text, Position = position, Unit = unit, Style = style });

    /// <summary>
    /// Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="position">The group position in storyboard pixels.</param>
    /// <param name="unit">How the text is split into sprites.</param>
    /// <param name="style">The style.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The group holding the text's unit sprites, in reading order</returns>
    public GroupRuntime CreateText(string text, Model.Vector2 position, Model.TextUnit? unit, Model.TextStyle style, LayerTextCreateOptions options)
    {
        options.Text = text;
        options.Position = position;
        options.Unit = unit;
        options.Style = style;
        return this.CreateText(options);
    }

    /// <summary>
    /// Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
    /// </summary>
    /// <param name="options">A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.</param>
    /// <returns>The group holding the text's unit sprites, in reading order</returns>
    public GroupRuntime CreateText(LayerTextCreateOptions options)
    {
        var handle = api.CreateText(new Model.LayerTextCreateRequest(anchor: options.Anchor, directory: options.Directory, layer: this.handle, position: options.Position, style: options.Style, text: options.Text, unit: options.Unit));
        return CreateGroupClient(handle.Layer);
    }

    /// <summary>
    /// Discard the group and its contents from the storyboard, returning the top-level layer count.
    /// </summary>
    /// <returns>The remaining top-level layer count</returns>
    public int Discard() => api.Discard(new Model.GroupRequest(layer: this.handle)).LayerCount;

    /// <summary>
    /// Exclude a direct child sprite of the group from output and report whether it existed.
    /// </summary>
    /// <param name="sprite">The sprite handle.</param>
    /// <returns>Whether the sprite was discarded</returns>
    public bool DiscardSprite(int sprite) => api.DiscardSprite(new Model.HandleRequest(layer: this.handle, sprite: sprite)).Value;

    /// <summary>
    /// Flush zero-duration sprites from the group and return the removed count.
    /// </summary>
    /// <returns>The number of sprites removed</returns>
    public int Flush() => api.Flush(new Model.GroupRequest(layer: this.handle)).Removed;

    /// <summary>
    /// Look up a animation on the group by index.
    /// </summary>
    /// <param name="index">The index among the layer's sprites, animations or samples.</param>
    /// <returns>The animation handle</returns>
    public AnimationRuntime GetAnimation(int index) =>
        this.GetAnimation(new LayerObjectOptions { Index = index });

    /// <summary>
    /// Look up a animation on the group by index.
    /// </summary>
    /// <param name="options">Look up a sprite, animation or sample on a layer or group by index.</param>
    /// <returns>The animation handle</returns>
    public AnimationRuntime GetAnimation(LayerObjectOptions options)
    {
        var handle = api.GetAnimation(new Model.LayerObjectRequest(index: options.Index, layer: this.handle));
        return CreateAnimationClient(handle.Layer, handle.Sprite);
    }

    /// <summary>
    /// Look up a sample on the group by index.
    /// </summary>
    /// <param name="index">The index among the layer's sprites, animations or samples.</param>
    /// <returns>The sample handle</returns>
    public SampleRuntime GetSample(int index) =>
        this.GetSample(new LayerObjectOptions { Index = index });

    /// <summary>
    /// Look up a sample on the group by index.
    /// </summary>
    /// <param name="options">Look up a sprite, animation or sample on a layer or group by index.</param>
    /// <returns>The sample handle</returns>
    public SampleRuntime GetSample(LayerObjectOptions options)
    {
        var handle = api.GetSample(new Model.LayerObjectRequest(index: options.Index, layer: this.handle));
        return CreateSampleClient(handle.Layer, handle.Sample);
    }

    /// <summary>
    /// Look up a sprite (animations excluded) on the group by index.
    /// </summary>
    /// <param name="index">The index among the layer's sprites, animations or samples.</param>
    /// <returns>The sprite handle</returns>
    public SpriteRuntime GetSprite(int index) =>
        this.GetSprite(new LayerObjectOptions { Index = index });

    /// <summary>
    /// Look up a sprite (animations excluded) on the group by index.
    /// </summary>
    /// <param name="options">Look up a sprite, animation or sample on a layer or group by index.</param>
    /// <returns>The sprite handle</returns>
    public SpriteRuntime GetSprite(LayerObjectOptions options)
    {
        var handle = api.GetSprite(new Model.LayerObjectRequest(index: options.Index, layer: this.handle));
        return CreateSpriteClient(handle.Layer, handle.Sprite);
    }

    /// <summary>
    /// Check whether the group's sampled bounds intersect the screen at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <param name="size">The group bitmap size in pixels.</param>
    /// <returns>Whether the group's bounds intersect the screen</returns>
    public bool InScreenBounds(double time, Model.Vector2 size) =>
        this.InScreenBounds(new GroupBoundsOptions { Time = time, Size = size });

    /// <summary>
    /// Check whether the group's sampled bounds intersect the screen at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <param name="size">The group bitmap size in pixels.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Whether the group's bounds intersect the screen</returns>
    public bool InScreenBounds(double time, Model.Vector2 size, GroupBoundsOptions options)
    {
        options.Time = time;
        options.Size = size;
        return this.InScreenBounds(options);
    }

    /// <summary>
    /// Check whether the group's sampled bounds intersect the screen at a time.
    /// </summary>
    /// <param name="options">Check whether a group's sampled bounds intersect the screen.</param>
    /// <returns>Whether the group's bounds intersect the screen</returns>
    public bool InScreenBounds(GroupBoundsOptions options) => api.InScreenBounds(new Model.GroupBoundsRequest(bounds: options.Bounds, layer: this.handle, originOffset: options.OriginOffset, size: options.Size, time: options.Time)).Value;

    /// <summary>
    /// Return the group's recorded depth indexes with their lowest and highest bounds.
    /// </summary>
    /// <returns>The group's indexes and bounds</returns>
    public Model.GroupIndexesResult Indexes() => api.Indexes(new Model.GroupRequest(layer: this.handle));

    /// <summary>
    /// Return whether any group transform command is active at the requested time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Whether a group command is active</returns>
    public bool IsActive(double time) =>
        this.IsActive(new GroupTimeOptions { Time = time });

    /// <summary>
    /// Return whether any group transform command is active at the requested time.
    /// </summary>
    /// <param name="options">Sample a group's transform at a time.</param>
    /// <returns>Whether a group command is active</returns>
    public bool IsActive(GroupTimeOptions options) => api.IsActive(new Model.GroupTimeRequest(layer: this.handle, time: options.Time)).Value;

    /// <summary>
    /// Move the group first among its siblings so it draws below them.
    /// </summary>
    public GroupRuntime MoveToBottom()
    {
        api.MoveToBottom(new Model.GroupRequest(layer: this.handle));
        return (GroupRuntime)this;
    }

    /// <summary>
    /// Move the group last among its siblings so it draws above them.
    /// </summary>
    public GroupRuntime MoveToTop()
    {
        api.MoveToTop(new Model.GroupRequest(layer: this.handle));
        return (GroupRuntime)this;
    }

    /// <summary>
    /// Set whether the group's children are emitted in reverse depth order.
    /// </summary>
    /// <param name="value">Whether children are emitted in reverse order.</param>
    public GroupRuntime ReverseDepth(bool value) =>
        this.ReverseDepth(new GroupReverseDepthOptions { Value = value });

    /// <summary>
    /// Set whether the group's children are emitted in reverse depth order.
    /// </summary>
    /// <param name="options">Set a group's reverse-depth flag.</param>
    public GroupRuntime ReverseDepth(GroupReverseDepthOptions options)
    {
        api.ReverseDepth(new Model.GroupReverseDepthRequest(layer: this.handle, value: options.Value));
        return (GroupRuntime)this;
    }

    /// <summary>
    /// Return the sound samples directly attached to this group.
    /// </summary>
    /// <returns>The group's sound samples</returns>
    public Model.SamplesResult Samples() => api.Samples(new Model.GroupRequest(layer: this.handle));

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState() =>
        this.SetInitialState(new GroupInitialStateOptions {  });

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <param name="additive">The new initial additive flag.</param>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState(bool? additive) =>
        this.SetInitialState(new GroupInitialStateOptions { Additive = additive });

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <param name="additive">The new initial additive flag.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState(bool? additive, GroupInitialStateOptions options)
    {
        options.Additive = additive;
        return this.SetInitialState(options);
    }

    /// <summary>
    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    /// </summary>
    /// <param name="options">Update a group's initial transform state.</param>
    /// <returns>The updated group state</returns>
    public Model.SpriteState SetInitialState(GroupInitialStateOptions options) => api.SetInitialState(new Model.GroupInitialStateRequest(additive: options.Additive, anchor: options.Anchor, color: options.Color, flipH: options.FlipH, flipV: options.FlipV, layer: this.handle, opacity: options.Opacity, position: options.Position, rotation: options.Rotation, scale: options.Scale));

    /// <summary>
    /// Return the sprites directly attached to this group.
    /// </summary>
    /// <returns>The group's sprites</returns>
    public Model.SpritesResult Sprites() => api.Sprites(new Model.GroupRequest(layer: this.handle));

    /// <summary>
    /// Sample the group's transform state at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The sampled group state</returns>
    public Model.SpriteState StateAt(double time) =>
        this.StateAt(new GroupTimeOptions { Time = time });

    /// <summary>
    /// Sample the group's transform state at a time.
    /// </summary>
    /// <param name="options">Sample a group's transform at a time.</param>
    /// <returns>The sampled group state</returns>
    public Model.SpriteState StateAt(GroupTimeOptions options) => api.StateAt(new Model.GroupTimeRequest(layer: this.handle, time: options.Time));

    /// <summary>
    /// Return the group's transform command time span.
    /// </summary>
    /// <returns>The group's transform time span</returns>
    public Model.TimeRangeResult TimeRange() => api.TimeRange(new Model.GroupRequest(layer: this.handle));
}
