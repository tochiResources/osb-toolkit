#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using AnimationRuntime = global::tochiRes.osbTK.Client.Runtime.Animation;
using GroupRuntime = global::tochiRes.osbTK.Client.Runtime.Group;
using LayerRuntime = global::tochiRes.osbTK.Client.Runtime.Layer;
using SampleRuntime = global::tochiRes.osbTK.Client.Runtime.Sample;
using SpriteRuntime = global::tochiRes.osbTK.Client.Runtime.Sprite;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Layer` base client.
/// </summary>
public abstract class Layer : IDisposable
{
    private readonly LayerAPI api;
    private readonly int handle;

    /// <summary>
    /// Creates a new abstract `Layer` base client.
    /// </summary>
    protected Layer(Configuration configuration, LayerAPI api, int handle)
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
    /// The layer handle.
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
    /// Record a depth index on the layer or group for ordering diagnostics and exports.
    /// </summary>
    /// <param name="index">The index to record.</param>
    public LayerRuntime AddIndex(double index) =>
        this.AddIndex(new GroupAddIndexOptions { Index = index });

    /// <summary>
    /// Record a depth index on the layer or group for ordering diagnostics and exports.
    /// </summary>
    /// <param name="options">Record a depth index on a group.</param>
    public LayerRuntime AddIndex(GroupAddIndexOptions options)
    {
        api.AddIndex(new Model.GroupAddIndexRequest(index: options.Index, layer: this.handle));
        return (LayerRuntime)this;
    }

    /// <summary>
    /// Move the layer or group to a different standard osu! layer.
    /// </summary>
    /// <param name="osbLayer">The destination osu! layer.</param>
    public LayerRuntime ChangePosition(Model.OsbLayer osbLayer) =>
        this.ChangePosition(new GroupChangePositionOptions { OsbLayer = osbLayer });

    /// <summary>
    /// Move the layer or group to a different standard osu! layer.
    /// </summary>
    /// <param name="options">Move a group to another osu! layer (`ChangePosition`).</param>
    public LayerRuntime ChangePosition(GroupChangePositionOptions options)
    {
        api.ChangePosition(new Model.GroupChangePositionRequest(layer: this.handle, osbLayer: options.OsbLayer));
        return (LayerRuntime)this;
    }

    /// <summary>
    /// Set the layer's or group's static configuration: reverse depth and in/out points applied to every sprite and sample in it (intersected with their own).
    /// </summary>
    /// <param name="options">Set a layer's or group's static configuration: reverse depth and in/out points applied to every sprite and sample in it (intersected with their own).</param>
    public LayerRuntime Configure(LayerConfigureOptions options)
    {
        api.Configure(new Model.LayerConfigureRequest(activeSpans: options.ActiveSpans, layer: this.handle, reverseDepth: options.ReverseDepth));
        return (LayerRuntime)this;
    }

    /// <summary>
    /// Create an animation sprite on a layer or group and return its layer/sprite handle.
    /// </summary>
    /// <param name="path">The texture path (relative to the mapset).</param>
    /// <param name="frames">The number of frames.</param>
    /// <param name="frameDelay">Delay between frames, in milliseconds.</param>
    /// <param name="loopType">How the animation loops.</param>
    /// <param name="origin">The sprite anchor origin.</param>
    /// <param name="position">The initial position.</param>
    /// <returns>The new animation handle on the layer or group</returns>
    public AnimationRuntime CreateAnimation(string path, int frames, double frameDelay, Model.OsbLoopType loopType, Model.OsbOrigin origin, Model.Vector2 position) =>
        this.CreateAnimation(new CreateAnimationOptions { Path = path, Frames = frames, FrameDelay = frameDelay, LoopType = loopType, Origin = origin, Position = position });

    /// <summary>
    /// Create an animation sprite on a layer or group and return its layer/sprite handle.
    /// </summary>
    /// <param name="path">The texture path (relative to the mapset).</param>
    /// <param name="frames">The number of frames.</param>
    /// <param name="frameDelay">Delay between frames, in milliseconds.</param>
    /// <param name="loopType">How the animation loops.</param>
    /// <param name="origin">The sprite anchor origin.</param>
    /// <param name="position">The initial position.</param>
    /// <param name="layer">The target layer name.</param>
    /// <returns>The new animation handle on the layer or group</returns>
    public AnimationRuntime CreateAnimation(string path, int frames, double frameDelay, Model.OsbLoopType loopType, Model.OsbOrigin origin, Model.Vector2 position, string layer) =>
        this.CreateAnimation(new CreateAnimationOptions { Path = path, Frames = frames, FrameDelay = frameDelay, LoopType = loopType, Origin = origin, Position = position, Layer = layer });

    /// <summary>
    /// Create an animation sprite on a layer or group and return its layer/sprite handle.
    /// </summary>
    /// <param name="options">Create an animation sprite.</param>
    /// <returns>The new animation handle on the layer or group</returns>
    public AnimationRuntime CreateAnimation(CreateAnimationOptions options)
    {
        var handle = api.CreateAnimation(new Model.CreateAnimationRequest(frameDelay: options.FrameDelay, frames: options.Frames, layer: options.Layer, layerHandle: this.handle, loopType: options.LoopType, origin: options.Origin, path: options.Path, position: options.Position));
        return CreateAnimationClient(handle.Layer, handle.Sprite);
    }

    /// <summary>
    /// Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
    /// </summary>
    /// <returns>The group holding the cursor's sprites and commands</returns>
    public GroupRuntime CreateGameplayCursor() =>
        this.CreateGameplayCursor(new LayerAutopilotCursorCreateOptions {  });

    /// <summary>
    /// Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <returns>The group holding the cursor's sprites and commands</returns>
    public GroupRuntime CreateGameplayCursor(Model.Beatmap beatmap) =>
        this.CreateGameplayCursor(new LayerAutopilotCursorCreateOptions { Beatmap = beatmap });

    /// <summary>
    /// Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="replayPath">An `.osr` replay file whose cursor is drawn; wins over `replayMode`.</param>
    /// <returns>The group holding the cursor's sprites and commands</returns>
    public GroupRuntime CreateGameplayCursor(Model.Beatmap beatmap, string replayPath) =>
        this.CreateGameplayCursor(new LayerAutopilotCursorCreateOptions { Beatmap = beatmap, ReplayPath = replayPath });

    /// <summary>
    /// Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="replayPath">An `.osr` replay file whose cursor is drawn; wins over `replayMode`.</param>
    /// <param name="replayMode">How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).</param>
    /// <returns>The group holding the cursor's sprites and commands</returns>
    public GroupRuntime CreateGameplayCursor(Model.Beatmap beatmap, string replayPath, Model.ReplayMode? replayMode) =>
        this.CreateGameplayCursor(new LayerAutopilotCursorCreateOptions { Beatmap = beatmap, ReplayPath = replayPath, ReplayMode = replayMode });

    /// <summary>
    /// Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="replayPath">An `.osr` replay file whose cursor is drawn; wins over `replayMode`.</param>
    /// <param name="replayMode">How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <returns>The group holding the cursor's sprites and commands</returns>
    public GroupRuntime CreateGameplayCursor(Model.Beatmap beatmap, string replayPath, Model.ReplayMode? replayMode, Model.GameplayOptions gameplay) =>
        this.CreateGameplayCursor(new LayerAutopilotCursorCreateOptions { Beatmap = beatmap, ReplayPath = replayPath, ReplayMode = replayMode, Gameplay = gameplay });

    /// <summary>
    /// Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="replayPath">An `.osr` replay file whose cursor is drawn; wins over `replayMode`.</param>
    /// <param name="replayMode">How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <returns>The group holding the cursor's sprites and commands</returns>
    public GroupRuntime CreateGameplayCursor(Model.Beatmap beatmap, string replayPath, Model.ReplayMode? replayMode, Model.GameplayOptions gameplay, List<string> mods) =>
        this.CreateGameplayCursor(new LayerAutopilotCursorCreateOptions { Beatmap = beatmap, ReplayPath = replayPath, ReplayMode = replayMode, Gameplay = gameplay, Mods = mods });

    /// <summary>
    /// Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="replayPath">An `.osr` replay file whose cursor is drawn; wins over `replayMode`.</param>
    /// <param name="replayMode">How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <returns>The group holding the cursor's sprites and commands</returns>
    public GroupRuntime CreateGameplayCursor(Model.Beatmap beatmap, string replayPath, Model.ReplayMode? replayMode, Model.GameplayOptions gameplay, List<string> mods, string skinPath) =>
        this.CreateGameplayCursor(new LayerAutopilotCursorCreateOptions { Beatmap = beatmap, ReplayPath = replayPath, ReplayMode = replayMode, Gameplay = gameplay, Mods = mods, SkinPath = skinPath });

    /// <summary>
    /// Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="replayPath">An `.osr` replay file whose cursor is drawn; wins over `replayMode`.</param>
    /// <param name="replayMode">How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <param name="directory">The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).</param>
    /// <returns>The group holding the cursor's sprites and commands</returns>
    public GroupRuntime CreateGameplayCursor(Model.Beatmap beatmap, string replayPath, Model.ReplayMode? replayMode, Model.GameplayOptions gameplay, List<string> mods, string skinPath, string directory) =>
        this.CreateGameplayCursor(new LayerAutopilotCursorCreateOptions { Beatmap = beatmap, ReplayPath = replayPath, ReplayMode = replayMode, Gameplay = gameplay, Mods = mods, SkinPath = skinPath, Directory = directory });

    /// <summary>
    /// Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="replayPath">An `.osr` replay file whose cursor is drawn; wins over `replayMode`.</param>
    /// <param name="replayMode">How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <param name="directory">The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).</param>
    /// <param name="name">An optional group/node label for `Layer2d`/`Layer3d` operations.</param>
    /// <returns>The group holding the cursor's sprites and commands</returns>
    public GroupRuntime CreateGameplayCursor(Model.Beatmap beatmap, string replayPath, Model.ReplayMode? replayMode, Model.GameplayOptions gameplay, List<string> mods, string skinPath, string directory, string name) =>
        this.CreateGameplayCursor(new LayerAutopilotCursorCreateOptions { Beatmap = beatmap, ReplayPath = replayPath, ReplayMode = replayMode, Gameplay = gameplay, Mods = mods, SkinPath = skinPath, Directory = directory, Name = name });

    /// <summary>
    /// Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
    /// </summary>
    /// <param name="options">Create an autopilot/replay cursor on a layer.</param>
    /// <returns>The group holding the cursor's sprites and commands</returns>
    public GroupRuntime CreateGameplayCursor(LayerAutopilotCursorCreateOptions options)
    {
        var handle = api.CreateGameplayCursor(new Model.LayerAutopilotCursorCreateRequest(beatmap: options.Beatmap, directory: options.Directory, gameplay: options.Gameplay, layer: this.handle, mods: options.Mods, name: options.Name, replayMode: options.ReplayMode, replayPath: options.ReplayPath, skinPath: options.SkinPath));
        return CreateGroupClient(handle.Layer);
    }

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <returns>The group holding the gameplay's sprites and commands</returns>
    public GroupRuntime CreateGameplayHitobjects() =>
        this.CreateGameplayHitobjects(new LayerHitobjectsCreateOptions {  });

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <returns>The group holding the gameplay's sprites and commands</returns>
    public GroupRuntime CreateGameplayHitobjects(Model.Beatmap beatmap) =>
        this.CreateGameplayHitobjects(new LayerHitobjectsCreateOptions { Beatmap = beatmap });

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <returns>The group holding the gameplay's sprites and commands</returns>
    public GroupRuntime CreateGameplayHitobjects(Model.Beatmap beatmap, Model.GameplayOptions gameplay) =>
        this.CreateGameplayHitobjects(new LayerHitobjectsCreateOptions { Beatmap = beatmap, Gameplay = gameplay });

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <returns>The group holding the gameplay's sprites and commands</returns>
    public GroupRuntime CreateGameplayHitobjects(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods) =>
        this.CreateGameplayHitobjects(new LayerHitobjectsCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods });

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <returns>The group holding the gameplay's sprites and commands</returns>
    public GroupRuntime CreateGameplayHitobjects(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods, string skinPath) =>
        this.CreateGameplayHitobjects(new LayerHitobjectsCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods, SkinPath = skinPath });

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <param name="directory">The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).</param>
    /// <returns>The group holding the gameplay's sprites and commands</returns>
    public GroupRuntime CreateGameplayHitobjects(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods, string skinPath, string directory) =>
        this.CreateGameplayHitobjects(new LayerHitobjectsCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods, SkinPath = skinPath, Directory = directory });

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <param name="directory">The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).</param>
    /// <param name="name">An optional group/node label for `Layer2d`/`Layer3d` operations.</param>
    /// <returns>The group holding the gameplay's sprites and commands</returns>
    public GroupRuntime CreateGameplayHitobjects(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods, string skinPath, string directory, string name) =>
        this.CreateGameplayHitobjects(new LayerHitobjectsCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods, SkinPath = skinPath, Directory = directory, Name = name });

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <param name="options">Create the beatmap's hit objects (circles, sliders and spinners) on a layer.</param>
    /// <returns>The group holding the gameplay's sprites and commands</returns>
    public GroupRuntime CreateGameplayHitobjects(LayerHitobjectsCreateOptions options)
    {
        var handle = api.CreateGameplayHitobjects(new Model.LayerHitobjectsCreateRequest(beatmap: options.Beatmap, directory: options.Directory, gameplay: options.Gameplay, layer: this.handle, mods: options.Mods, name: options.Name, skinPath: options.SkinPath));
        return CreateGroupClient(handle.Layer);
    }

    /// <summary>
    /// Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <returns>The group holding the spinner sprites and commands</returns>
    public GroupRuntime CreateGameplaySpinners() =>
        this.CreateGameplaySpinners(new LayerSpinnerCreateOptions {  });

    /// <summary>
    /// Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <returns>The group holding the spinner sprites and commands</returns>
    public GroupRuntime CreateGameplaySpinners(Model.Beatmap beatmap) =>
        this.CreateGameplaySpinners(new LayerSpinnerCreateOptions { Beatmap = beatmap });

    /// <summary>
    /// Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <returns>The group holding the spinner sprites and commands</returns>
    public GroupRuntime CreateGameplaySpinners(Model.Beatmap beatmap, Model.GameplayOptions gameplay) =>
        this.CreateGameplaySpinners(new LayerSpinnerCreateOptions { Beatmap = beatmap, Gameplay = gameplay });

    /// <summary>
    /// Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <returns>The group holding the spinner sprites and commands</returns>
    public GroupRuntime CreateGameplaySpinners(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods) =>
        this.CreateGameplaySpinners(new LayerSpinnerCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods });

    /// <summary>
    /// Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <returns>The group holding the spinner sprites and commands</returns>
    public GroupRuntime CreateGameplaySpinners(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods, string skinPath) =>
        this.CreateGameplaySpinners(new LayerSpinnerCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods, SkinPath = skinPath });

    /// <summary>
    /// Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <param name="directory">The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).</param>
    /// <returns>The group holding the spinner sprites and commands</returns>
    public GroupRuntime CreateGameplaySpinners(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods, string skinPath, string directory) =>
        this.CreateGameplaySpinners(new LayerSpinnerCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods, SkinPath = skinPath, Directory = directory });

    /// <summary>
    /// Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <param name="directory">The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).</param>
    /// <param name="name">An optional group/node label for `Layer2d`/`Layer3d` operations.</param>
    /// <returns>The group holding the spinner sprites and commands</returns>
    public GroupRuntime CreateGameplaySpinners(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods, string skinPath, string directory, string name) =>
        this.CreateGameplaySpinners(new LayerSpinnerCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods, SkinPath = skinPath, Directory = directory, Name = name });

    /// <summary>
    /// Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
    /// </summary>
    /// <param name="options">Create the beatmap's spinners on a layer.</param>
    /// <returns>The group holding the spinner sprites and commands</returns>
    public GroupRuntime CreateGameplaySpinners(LayerSpinnerCreateOptions options)
    {
        var handle = api.CreateGameplaySpinners(new Model.LayerSpinnerCreateRequest(beatmap: options.Beatmap, directory: options.Directory, gameplay: options.Gameplay, layer: this.handle, mods: options.Mods, name: options.Name, skinPath: options.SkinPath));
        return CreateGroupClient(handle.Layer);
    }

    /// <summary>
    /// Create a nested child group under this layer or group and return its handle.
    /// </summary>
    /// <returns>The created group handle inside the parent group</returns>
    public GroupRuntime CreateGroup()
    {
        var handle = api.CreateGroup(new Model.GroupRequest(layer: this.handle));
        return CreateGroupClient(handle.Layer);
    }

    /// <summary>
    /// Create a sound sample on a layer or group and return its layer/sample handle.
    /// </summary>
    /// <param name="path">The sample path (relative to the mapset).</param>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The new sample handle on the layer or group</returns>
    public SampleRuntime CreateSample(string path, double time) =>
        this.CreateSample(new CreateSampleOptions { Path = path, Time = time });

    /// <summary>
    /// Create a sound sample on a layer or group and return its layer/sample handle.
    /// </summary>
    /// <param name="path">The sample path (relative to the mapset).</param>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <param name="volume">The sample volume (`0..=100`).</param>
    /// <returns>The new sample handle on the layer or group</returns>
    public SampleRuntime CreateSample(string path, double time, double? volume) =>
        this.CreateSample(new CreateSampleOptions { Path = path, Time = time, Volume = volume });

    /// <summary>
    /// Create a sound sample on a layer or group and return its layer/sample handle.
    /// </summary>
    /// <param name="path">The sample path (relative to the mapset).</param>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <param name="volume">The sample volume (`0..=100`).</param>
    /// <param name="layer">The target layer name.</param>
    /// <returns>The new sample handle on the layer or group</returns>
    public SampleRuntime CreateSample(string path, double time, double? volume, string layer) =>
        this.CreateSample(new CreateSampleOptions { Path = path, Time = time, Volume = volume, Layer = layer });

    /// <summary>
    /// Create a sound sample on a layer or group and return its layer/sample handle.
    /// </summary>
    /// <param name="options">Create a sound sample on a layer.</param>
    /// <returns>The new sample handle on the layer or group</returns>
    public SampleRuntime CreateSample(CreateSampleOptions options)
    {
        var handle = api.CreateSample(new Model.CreateSampleRequest(layer: options.Layer, layerHandle: this.handle, path: options.Path, time: options.Time, volume: options.Volume));
        return CreateSampleClient(handle.Layer, handle.Sample);
    }

    /// <summary>
    /// Create a sprite on a layer or group and return its layer/sprite handle.
    /// </summary>
    /// <param name="path">The texture path (relative to the mapset).</param>
    /// <param name="origin">The sprite anchor origin.</param>
    /// <returns>The new sprite handle on the layer or group</returns>
    public SpriteRuntime CreateSprite(string path, Model.OsbOrigin origin) =>
        this.CreateSprite(new CreateSpriteOptions { Path = path, Origin = origin });

    /// <summary>
    /// Create a sprite on a layer or group and return its layer/sprite handle.
    /// </summary>
    /// <param name="path">The texture path (relative to the mapset).</param>
    /// <param name="origin">The sprite anchor origin.</param>
    /// <param name="position">The initial position; omitted means the sprite's default.</param>
    /// <returns>The new sprite handle on the layer or group</returns>
    public SpriteRuntime CreateSprite(string path, Model.OsbOrigin origin, Model.Vector2 position) =>
        this.CreateSprite(new CreateSpriteOptions { Path = path, Origin = origin, Position = position });

    /// <summary>
    /// Create a sprite on a layer or group and return its layer/sprite handle.
    /// </summary>
    /// <param name="path">The texture path (relative to the mapset).</param>
    /// <param name="origin">The sprite anchor origin.</param>
    /// <param name="position">The initial position; omitted means the sprite's default.</param>
    /// <param name="layer">The target layer name.</param>
    /// <returns>The new sprite handle on the layer or group</returns>
    public SpriteRuntime CreateSprite(string path, Model.OsbOrigin origin, Model.Vector2 position, string layer) =>
        this.CreateSprite(new CreateSpriteOptions { Path = path, Origin = origin, Position = position, Layer = layer });

    /// <summary>
    /// Create a sprite on a layer or group and return its layer/sprite handle.
    /// </summary>
    /// <param name="options">Create a sprite.</param>
    /// <returns>The new sprite handle on the layer or group</returns>
    public SpriteRuntime CreateSprite(CreateSpriteOptions options)
    {
        var handle = api.CreateSprite(new Model.CreateSpriteRequest(layer: options.Layer, layerHandle: this.handle, origin: options.Origin, path: options.Path, position: options.Position));
        return CreateSpriteClient(handle.Layer, handle.Sprite);
    }

    /// <summary>
    /// Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <returns>The group holding the text's unit sprites, in reading order</returns>
    public GroupRuntime CreateText(string text) =>
        this.CreateText(new LayerTextCreateOptions { Text = text });

    /// <summary>
    /// Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="position">The group position in storyboard pixels.</param>
    /// <returns>The group holding the text's unit sprites, in reading order</returns>
    public GroupRuntime CreateText(string text, Model.Vector2 position) =>
        this.CreateText(new LayerTextCreateOptions { Text = text, Position = position });

    /// <summary>
    /// Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="position">The group position in storyboard pixels.</param>
    /// <param name="unit">How the text is split into sprites.</param>
    /// <returns>The group holding the text's unit sprites, in reading order</returns>
    public GroupRuntime CreateText(string text, Model.Vector2 position, Model.TextUnit? unit) =>
        this.CreateText(new LayerTextCreateOptions { Text = text, Position = position, Unit = unit });

    /// <summary>
    /// Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="position">The group position in storyboard pixels.</param>
    /// <param name="unit">How the text is split into sprites.</param>
    /// <param name="style">The style.</param>
    /// <returns>The group holding the text's unit sprites, in reading order</returns>
    public GroupRuntime CreateText(string text, Model.Vector2 position, Model.TextUnit? unit, Model.TextStyle style) =>
        this.CreateText(new LayerTextCreateOptions { Text = text, Position = position, Unit = unit, Style = style });

    /// <summary>
    /// Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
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
    /// Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
    /// </summary>
    /// <param name="options">A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.</param>
    /// <returns>The group holding the text's unit sprites, in reading order</returns>
    public GroupRuntime CreateText(LayerTextCreateOptions options)
    {
        var handle = api.CreateText(new Model.LayerTextCreateRequest(anchor: options.Anchor, directory: options.Directory, layer: this.handle, position: options.Position, style: options.Style, text: options.Text, unit: options.Unit));
        return CreateGroupClient(handle.Layer);
    }

    /// <summary>
    /// Discard the layer or group and its contents from the storyboard, returning the top-level layer count.
    /// </summary>
    /// <returns>The remaining top-level layer count</returns>
    public int Discard() => api.Discard(new Model.GroupRequest(layer: this.handle)).LayerCount;

    /// <summary>
    /// Exclude a sprite from storyboard output and report whether it existed.
    /// </summary>
    /// <param name="sprite">The sprite handle.</param>
    /// <returns>Whether the sprite was discarded</returns>
    public bool DiscardSprite(int sprite) => api.DiscardSprite(new Model.HandleRequest(layer: this.handle, sprite: sprite)).Value;

    /// <summary>
    /// Flush zero-duration sprites from the layer or group and return the removed count.
    /// </summary>
    /// <returns>The number of sprites removed</returns>
    public int Flush() => api.Flush(new Model.GroupRequest(layer: this.handle)).Removed;

    /// <summary>
    /// Look up a animation on the layer by index.
    /// </summary>
    /// <param name="index">The index among the layer's sprites, animations or samples.</param>
    /// <returns>The animation handle</returns>
    public AnimationRuntime GetAnimation(int index) =>
        this.GetAnimation(new LayerObjectOptions { Index = index });

    /// <summary>
    /// Look up a animation on the layer by index.
    /// </summary>
    /// <param name="options">Look up a sprite, animation or sample on a layer or group by index.</param>
    /// <returns>The animation handle</returns>
    public AnimationRuntime GetAnimation(LayerObjectOptions options)
    {
        var handle = api.GetAnimation(new Model.LayerObjectRequest(index: options.Index, layer: this.handle));
        return CreateAnimationClient(handle.Layer, handle.Sprite);
    }

    /// <summary>
    /// Look up a sample on the layer by index.
    /// </summary>
    /// <param name="index">The index among the layer's sprites, animations or samples.</param>
    /// <returns>The sample handle</returns>
    public SampleRuntime GetSample(int index) =>
        this.GetSample(new LayerObjectOptions { Index = index });

    /// <summary>
    /// Look up a sample on the layer by index.
    /// </summary>
    /// <param name="options">Look up a sprite, animation or sample on a layer or group by index.</param>
    /// <returns>The sample handle</returns>
    public SampleRuntime GetSample(LayerObjectOptions options)
    {
        var handle = api.GetSample(new Model.LayerObjectRequest(index: options.Index, layer: this.handle));
        return CreateSampleClient(handle.Layer, handle.Sample);
    }

    /// <summary>
    /// Look up a sprite (animations excluded) on the layer by index.
    /// </summary>
    /// <param name="index">The index among the layer's sprites, animations or samples.</param>
    /// <returns>The sprite handle</returns>
    public SpriteRuntime GetSprite(int index) =>
        this.GetSprite(new LayerObjectOptions { Index = index });

    /// <summary>
    /// Look up a sprite (animations excluded) on the layer by index.
    /// </summary>
    /// <param name="options">Look up a sprite, animation or sample on a layer or group by index.</param>
    /// <returns>The sprite handle</returns>
    public SpriteRuntime GetSprite(LayerObjectOptions options)
    {
        var handle = api.GetSprite(new Model.LayerObjectRequest(index: options.Index, layer: this.handle));
        return CreateSpriteClient(handle.Layer, handle.Sprite);
    }

    /// <summary>
    /// Return the layer or group's recorded depth indexes with their lowest and highest bounds.
    /// </summary>
    /// <returns>The layer or group's indexes and bounds</returns>
    public Model.GroupIndexesResult Indexes() => api.Indexes(new Model.GroupRequest(layer: this.handle));

    /// <summary>
    /// Move the layer or group first among its siblings so it draws below them.
    /// </summary>
    public LayerRuntime MoveToBottom()
    {
        api.MoveToBottom(new Model.GroupRequest(layer: this.handle));
        return (LayerRuntime)this;
    }

    /// <summary>
    /// Move the layer or group last among its siblings so it draws above them.
    /// </summary>
    public LayerRuntime MoveToTop()
    {
        api.MoveToTop(new Model.GroupRequest(layer: this.handle));
        return (LayerRuntime)this;
    }

    /// <summary>
    /// Set whether the layer or group emits its children in reverse depth order.
    /// </summary>
    /// <param name="value">Whether children are emitted in reverse order.</param>
    public LayerRuntime ReverseDepth(bool value) =>
        this.ReverseDepth(new GroupReverseDepthOptions { Value = value });

    /// <summary>
    /// Set whether the layer or group emits its children in reverse depth order.
    /// </summary>
    /// <param name="options">Set a group's reverse-depth flag.</param>
    public LayerRuntime ReverseDepth(GroupReverseDepthOptions options)
    {
        api.ReverseDepth(new Model.GroupReverseDepthRequest(layer: this.handle, value: options.Value));
        return (LayerRuntime)this;
    }

    /// <summary>
    /// Return the sound samples attached to the layer or group.
    /// </summary>
    /// <returns>The layer or group's sound samples</returns>
    public Model.SamplesResult Samples() => api.Samples(new Model.GroupRequest(layer: this.handle));

    /// <summary>
    /// Return the sprites attached to the layer or group.
    /// </summary>
    /// <returns>The layer or group's sprites</returns>
    public Model.SpritesResult Sprites() => api.Sprites(new Model.GroupRequest(layer: this.handle));
}
