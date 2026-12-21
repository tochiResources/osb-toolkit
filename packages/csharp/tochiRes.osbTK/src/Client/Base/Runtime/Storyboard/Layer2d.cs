#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Animation2dRuntime = global::tochiRes.osbTK.Client.Runtime.Animation2d;
using Line2dRuntime = global::tochiRes.osbTK.Client.Runtime.Line2d;
using Mesh2dRuntime = global::tochiRes.osbTK.Client.Runtime.Mesh2d;
using Node2dRuntime = global::tochiRes.osbTK.Client.Runtime.Node2d;
using Sprite2dRuntime = global::tochiRes.osbTK.Client.Runtime.Sprite2d;
using Triangle2dRuntime = global::tochiRes.osbTK.Client.Runtime.Triangle2d;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Layer2d` base client.
/// </summary>
public abstract class Layer2d : IDisposable
{
    private readonly Layer2dAPI api;
    /// <summary>The bound runtime value model.</summary>
    protected object RawValue { get; set; }

    /// <summary>
    /// Creates a new abstract `Layer2d` base client.
    /// </summary>
    protected Layer2d(Configuration configuration, Layer2dAPI api, object value = null)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Layer2d();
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

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected virtual object CreateValueClient(string tag, object value) => value;

    /// <summary>Coerces the bound value model to a generated request property model.</summary>
    protected static T BindModel<T>(object value)
    {
        if (value is T model)
        {
            return model;
        }
        return global::Newtonsoft.Json.JsonConvert.DeserializeObject<T>(
            global::Newtonsoft.Json.JsonConvert.SerializeObject(value),
            new global::Newtonsoft.Json.JsonSerializerSettings
            {
                NullValueHandling = global::Newtonsoft.Json.NullValueHandling.Ignore,
            });
    }

    /// <summary>
    /// Create a 2D animation on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <returns>Create a 2D animation on the layer; the layer is assigned from this layer.</returns>
    public Animation2dRuntime CreateAnimation(string texturePath) =>
        this.CreateAnimation(new Layer2dSpriteCreateOptions { TexturePath = texturePath });

    /// <summary>
    /// Create a 2D animation on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <param name="origin">The 2D anchor origin.</param>
    /// <returns>Create a 2D animation on the layer; the layer is assigned from this layer.</returns>
    public Animation2dRuntime CreateAnimation(string texturePath, Model.OsbOrigin? origin) =>
        this.CreateAnimation(new Layer2dSpriteCreateOptions { TexturePath = texturePath, Origin = origin });

    /// <summary>
    /// Create a 2D animation on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <param name="origin">The 2D anchor origin.</param>
    /// <param name="name">An optional sprite node name for generator lookups.</param>
    /// <returns>Create a 2D animation on the layer; the layer is assigned from this layer.</returns>
    public Animation2dRuntime CreateAnimation(string texturePath, Model.OsbOrigin? origin, string name) =>
        this.CreateAnimation(new Layer2dSpriteCreateOptions { TexturePath = texturePath, Origin = origin, Name = name });

    /// <summary>
    /// Create a 2D animation on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <param name="origin">The 2D anchor origin.</param>
    /// <param name="name">An optional sprite node name for generator lookups.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create a 2D animation on the layer; the layer is assigned from this layer.</returns>
    public Animation2dRuntime CreateAnimation(string texturePath, Model.OsbOrigin? origin, string name, Layer2dSpriteCreateOptions options)
    {
        options.TexturePath = texturePath;
        options.Origin = origin;
        options.Name = name;
        return this.CreateAnimation(options);
    }

    /// <summary>
    /// Create a 2D animation on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="options">Create a 2D sprite or animation on a layer.</param>
    /// <returns>Create a 2D animation on the layer; the layer is assigned from this layer.</returns>
    public Animation2dRuntime CreateAnimation(Layer2dSpriteCreateOptions options) => (Animation2dRuntime)CreateValueClient("Animation2d", (new Layer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateAnimation(new Model.Layer2dSpriteCreateRequest(additive: options.Additive, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, dofSprites: options.DofSprites, frameDelay: options.FrameDelay, frames: options.Frames, layer: BindModel<Model.Layer2d>(this.RawValue), lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, lodSprites: options.LodSprites, loopType: options.LoopType, name: options.Name, origin: options.Origin, texturePath: options.TexturePath)));

    /// <summary>
    /// Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <returns>Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayCursor2d() =>
        this.CreateGameplayCursor2d(new Layer2dAutopilotCursorCreateOptions {  });

    /// <summary>
    /// Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <returns>Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayCursor2d(Model.Beatmap beatmap) =>
        this.CreateGameplayCursor2d(new Layer2dAutopilotCursorCreateOptions { Beatmap = beatmap });

    /// <summary>
    /// Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="replayPath">An `.osr` replay file whose cursor is drawn; wins over `replayMode`.</param>
    /// <returns>Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayCursor2d(Model.Beatmap beatmap, string replayPath) =>
        this.CreateGameplayCursor2d(new Layer2dAutopilotCursorCreateOptions { Beatmap = beatmap, ReplayPath = replayPath });

    /// <summary>
    /// Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="replayPath">An `.osr` replay file whose cursor is drawn; wins over `replayMode`.</param>
    /// <param name="replayMode">How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).</param>
    /// <returns>Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayCursor2d(Model.Beatmap beatmap, string replayPath, Model.ReplayMode? replayMode) =>
        this.CreateGameplayCursor2d(new Layer2dAutopilotCursorCreateOptions { Beatmap = beatmap, ReplayPath = replayPath, ReplayMode = replayMode });

    /// <summary>
    /// Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="replayPath">An `.osr` replay file whose cursor is drawn; wins over `replayMode`.</param>
    /// <param name="replayMode">How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <returns>Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayCursor2d(Model.Beatmap beatmap, string replayPath, Model.ReplayMode? replayMode, Model.GameplayOptions gameplay) =>
        this.CreateGameplayCursor2d(new Layer2dAutopilotCursorCreateOptions { Beatmap = beatmap, ReplayPath = replayPath, ReplayMode = replayMode, Gameplay = gameplay });

    /// <summary>
    /// Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="replayPath">An `.osr` replay file whose cursor is drawn; wins over `replayMode`.</param>
    /// <param name="replayMode">How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <returns>Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayCursor2d(Model.Beatmap beatmap, string replayPath, Model.ReplayMode? replayMode, Model.GameplayOptions gameplay, List<string> mods) =>
        this.CreateGameplayCursor2d(new Layer2dAutopilotCursorCreateOptions { Beatmap = beatmap, ReplayPath = replayPath, ReplayMode = replayMode, Gameplay = gameplay, Mods = mods });

    /// <summary>
    /// Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="replayPath">An `.osr` replay file whose cursor is drawn; wins over `replayMode`.</param>
    /// <param name="replayMode">How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <returns>Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayCursor2d(Model.Beatmap beatmap, string replayPath, Model.ReplayMode? replayMode, Model.GameplayOptions gameplay, List<string> mods, string skinPath) =>
        this.CreateGameplayCursor2d(new Layer2dAutopilotCursorCreateOptions { Beatmap = beatmap, ReplayPath = replayPath, ReplayMode = replayMode, Gameplay = gameplay, Mods = mods, SkinPath = skinPath });

    /// <summary>
    /// Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="replayPath">An `.osr` replay file whose cursor is drawn; wins over `replayMode`.</param>
    /// <param name="replayMode">How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <param name="directory">The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).</param>
    /// <returns>Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayCursor2d(Model.Beatmap beatmap, string replayPath, Model.ReplayMode? replayMode, Model.GameplayOptions gameplay, List<string> mods, string skinPath, string directory) =>
        this.CreateGameplayCursor2d(new Layer2dAutopilotCursorCreateOptions { Beatmap = beatmap, ReplayPath = replayPath, ReplayMode = replayMode, Gameplay = gameplay, Mods = mods, SkinPath = skinPath, Directory = directory });

    /// <summary>
    /// Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="replayPath">An `.osr` replay file whose cursor is drawn; wins over `replayMode`.</param>
    /// <param name="replayMode">How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <param name="directory">The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).</param>
    /// <param name="name">An optional group/node label for `Layer2d`/`Layer3d` operations.</param>
    /// <returns>Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayCursor2d(Model.Beatmap beatmap, string replayPath, Model.ReplayMode? replayMode, Model.GameplayOptions gameplay, List<string> mods, string skinPath, string directory, string name) =>
        this.CreateGameplayCursor2d(new Layer2dAutopilotCursorCreateOptions { Beatmap = beatmap, ReplayPath = replayPath, ReplayMode = replayMode, Gameplay = gameplay, Mods = mods, SkinPath = skinPath, Directory = directory, Name = name });

    /// <summary>
    /// Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="options">Create an autopilot/replay cursor on a 2D layer as one node of sprite children.</param>
    /// <returns>Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayCursor2d(Layer2dAutopilotCursorCreateOptions options) => (Node2dRuntime)CreateValueClient("Node2d", (new Layer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateGameplayCursor2d(new Model.Layer2dAutopilotCursorCreateRequest(beatmap: options.Beatmap, directory: options.Directory, gameplay: options.Gameplay, layer: BindModel<Model.Layer2d>(this.RawValue), mods: options.Mods, name: options.Name, replayMode: options.ReplayMode, replayPath: options.ReplayPath, skinPath: options.SkinPath)));

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <returns>Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayHitobjects2d() =>
        this.CreateGameplayHitobjects2d(new Layer2dHitobjectsCreateOptions {  });

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <returns>Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayHitobjects2d(Model.Beatmap beatmap) =>
        this.CreateGameplayHitobjects2d(new Layer2dHitobjectsCreateOptions { Beatmap = beatmap });

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <returns>Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayHitobjects2d(Model.Beatmap beatmap, Model.GameplayOptions gameplay) =>
        this.CreateGameplayHitobjects2d(new Layer2dHitobjectsCreateOptions { Beatmap = beatmap, Gameplay = gameplay });

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <returns>Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayHitobjects2d(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods) =>
        this.CreateGameplayHitobjects2d(new Layer2dHitobjectsCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods });

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <returns>Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayHitobjects2d(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods, string skinPath) =>
        this.CreateGameplayHitobjects2d(new Layer2dHitobjectsCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods, SkinPath = skinPath });

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <param name="directory">The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).</param>
    /// <returns>Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayHitobjects2d(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods, string skinPath, string directory) =>
        this.CreateGameplayHitobjects2d(new Layer2dHitobjectsCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods, SkinPath = skinPath, Directory = directory });

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <param name="directory">The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).</param>
    /// <param name="name">An optional group/node label for `Layer2d`/`Layer3d` operations.</param>
    /// <returns>Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayHitobjects2d(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods, string skinPath, string directory, string name) =>
        this.CreateGameplayHitobjects2d(new Layer2dHitobjectsCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods, SkinPath = skinPath, Directory = directory, Name = name });

    /// <summary>
    /// Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="options">Create the beatmap's hit objects on a 2D layer as one node of sprite children.</param>
    /// <returns>Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplayHitobjects2d(Layer2dHitobjectsCreateOptions options) => (Node2dRuntime)CreateValueClient("Node2d", (new Layer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateGameplayHitobjects2d(new Model.Layer2dHitobjectsCreateRequest(beatmap: options.Beatmap, directory: options.Directory, gameplay: options.Gameplay, layer: BindModel<Model.Layer2d>(this.RawValue), mods: options.Mods, name: options.Name, skinPath: options.SkinPath)));

    /// <summary>
    /// Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <returns>Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplaySpinners2d() =>
        this.CreateGameplaySpinners2d(new Layer2dSpinnerCreateOptions {  });

    /// <summary>
    /// Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <returns>Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplaySpinners2d(Model.Beatmap beatmap) =>
        this.CreateGameplaySpinners2d(new Layer2dSpinnerCreateOptions { Beatmap = beatmap });

    /// <summary>
    /// Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <returns>Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplaySpinners2d(Model.Beatmap beatmap, Model.GameplayOptions gameplay) =>
        this.CreateGameplaySpinners2d(new Layer2dSpinnerCreateOptions { Beatmap = beatmap, Gameplay = gameplay });

    /// <summary>
    /// Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <returns>Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplaySpinners2d(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods) =>
        this.CreateGameplaySpinners2d(new Layer2dSpinnerCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods });

    /// <summary>
    /// Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <returns>Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplaySpinners2d(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods, string skinPath) =>
        this.CreateGameplaySpinners2d(new Layer2dSpinnerCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods, SkinPath = skinPath });

    /// <summary>
    /// Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <param name="directory">The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).</param>
    /// <returns>Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplaySpinners2d(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods, string skinPath, string directory) =>
        this.CreateGameplaySpinners2d(new Layer2dSpinnerCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods, SkinPath = skinPath, Directory = directory });

    /// <summary>
    /// Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="beatmap">The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.</param>
    /// <param name="gameplay">Gameplay appearance options shared with `Media.exportStoryboardVideo`.</param>
    /// <param name="mods">Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.</param>
    /// <param name="skinPath">A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).</param>
    /// <param name="directory">The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).</param>
    /// <param name="name">An optional group/node label for `Layer2d`/`Layer3d` operations.</param>
    /// <returns>Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplaySpinners2d(Model.Beatmap beatmap, Model.GameplayOptions gameplay, List<string> mods, string skinPath, string directory, string name) =>
        this.CreateGameplaySpinners2d(new Layer2dSpinnerCreateOptions { Beatmap = beatmap, Gameplay = gameplay, Mods = mods, SkinPath = skinPath, Directory = directory, Name = name });

    /// <summary>
    /// Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
    /// </summary>
    /// <param name="options">Create the beatmap's spinners on a 2D layer as one node of sprite children.</param>
    /// <returns>Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.</returns>
    public Node2dRuntime CreateGameplaySpinners2d(Layer2dSpinnerCreateOptions options) => (Node2dRuntime)CreateValueClient("Node2d", (new Layer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateGameplaySpinners2d(new Model.Layer2dSpinnerCreateRequest(beatmap: options.Beatmap, directory: options.Directory, gameplay: options.Gameplay, layer: BindModel<Model.Layer2d>(this.RawValue), mods: options.Mods, name: options.Name, skinPath: options.SkinPath)));

    /// <summary>
    /// Create a 2D line on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The line texture path.</param>
    /// <returns>Create a 2D line on the layer; the layer is assigned from this layer.</returns>
    public Line2dRuntime CreateLine(string texturePath) =>
        this.CreateLine(new Layer2dLineCreateOptions { TexturePath = texturePath });

    /// <summary>
    /// Create a 2D line on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The line texture path.</param>
    /// <param name="bitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Create a 2D line on the layer; the layer is assigned from this layer.</returns>
    public Line2dRuntime CreateLine(string texturePath, List<double> bitmapSize) =>
        this.CreateLine(new Layer2dLineCreateOptions { TexturePath = texturePath, BitmapSize = bitmapSize });

    /// <summary>
    /// Create a 2D line on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The line texture path.</param>
    /// <param name="bitmapSize">The texture size used for scale conversion.</param>
    /// <param name="origin">The line anchor origin.</param>
    /// <returns>Create a 2D line on the layer; the layer is assigned from this layer.</returns>
    public Line2dRuntime CreateLine(string texturePath, List<double> bitmapSize, Model.OsbOrigin? origin) =>
        this.CreateLine(new Layer2dLineCreateOptions { TexturePath = texturePath, BitmapSize = bitmapSize, Origin = origin });

    /// <summary>
    /// Create a 2D line on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The line texture path.</param>
    /// <param name="bitmapSize">The texture size used for scale conversion.</param>
    /// <param name="origin">The line anchor origin.</param>
    /// <param name="name">An optional line node name for generator lookups.</param>
    /// <returns>Create a 2D line on the layer; the layer is assigned from this layer.</returns>
    public Line2dRuntime CreateLine(string texturePath, List<double> bitmapSize, Model.OsbOrigin? origin, string name) =>
        this.CreateLine(new Layer2dLineCreateOptions { TexturePath = texturePath, BitmapSize = bitmapSize, Origin = origin, Name = name });

    /// <summary>
    /// Create a 2D line on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="options">Create a 2D line on a layer.</param>
    /// <returns>Create a 2D line on the layer; the layer is assigned from this layer.</returns>
    public Line2dRuntime CreateLine(Layer2dLineCreateOptions options) => (Line2dRuntime)CreateValueClient("Line2d", (new Layer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateLine(new Model.Layer2dLineCreateRequest(bitmapSize: options.BitmapSize, layer: BindModel<Model.Layer2d>(this.RawValue), name: options.Name, origin: options.Origin, texturePath: options.TexturePath)));

    /// <summary>
    /// Create a 2D mesh on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <returns>Create a 2D mesh on the layer; the layer is assigned from this layer.</returns>
    public Mesh2dRuntime CreateMesh() =>
        this.CreateMesh(new Layer2dMeshCreateOptions {  });

    /// <summary>
    /// Create a 2D mesh on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The default texture path.</param>
    /// <returns>Create a 2D mesh on the layer; the layer is assigned from this layer.</returns>
    public Mesh2dRuntime CreateMesh(string texturePath) =>
        this.CreateMesh(new Layer2dMeshCreateOptions { TexturePath = texturePath });

    /// <summary>
    /// Create a 2D mesh on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The default texture path.</param>
    /// <param name="origin">The texture anchor origin.</param>
    /// <returns>Create a 2D mesh on the layer; the layer is assigned from this layer.</returns>
    public Mesh2dRuntime CreateMesh(string texturePath, Model.OsbOrigin? origin) =>
        this.CreateMesh(new Layer2dMeshCreateOptions { TexturePath = texturePath, Origin = origin });

    /// <summary>
    /// Create a 2D mesh on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The default texture path.</param>
    /// <param name="origin">The texture anchor origin.</param>
    /// <param name="name">A label for debugging.</param>
    /// <returns>Create a 2D mesh on the layer; the layer is assigned from this layer.</returns>
    public Mesh2dRuntime CreateMesh(string texturePath, Model.OsbOrigin? origin, string name) =>
        this.CreateMesh(new Layer2dMeshCreateOptions { TexturePath = texturePath, Origin = origin, Name = name });

    /// <summary>
    /// Create a 2D mesh on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The default texture path.</param>
    /// <param name="origin">The texture anchor origin.</param>
    /// <param name="name">A label for debugging.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create a 2D mesh on the layer; the layer is assigned from this layer.</returns>
    public Mesh2dRuntime CreateMesh(string texturePath, Model.OsbOrigin? origin, string name, Layer2dMeshCreateOptions options)
    {
        options.TexturePath = texturePath;
        options.Origin = origin;
        options.Name = name;
        return this.CreateMesh(options);
    }

    /// <summary>
    /// Create a 2D mesh on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="options">Create a 2D mesh on a layer.</param>
    /// <returns>Create a 2D mesh on the layer; the layer is assigned from this layer.</returns>
    public Mesh2dRuntime CreateMesh(Layer2dMeshCreateOptions options) => (Mesh2dRuntime)CreateValueClient("Mesh2d", (new Layer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateMesh(new Model.Layer2dMeshCreateRequest(bitmapSize: options.BitmapSize, layer: BindModel<Model.Layer2d>(this.RawValue), name: options.Name, origin: options.Origin, texturePath: options.TexturePath)));

    /// <summary>
    /// Create a 2D sprite on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <returns>Create a 2D sprite on the layer; the layer is assigned from this layer.</returns>
    public Sprite2dRuntime CreateSprite(string texturePath) =>
        this.CreateSprite(new Layer2dSpriteCreateOptions { TexturePath = texturePath });

    /// <summary>
    /// Create a 2D sprite on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <param name="origin">The 2D anchor origin.</param>
    /// <returns>Create a 2D sprite on the layer; the layer is assigned from this layer.</returns>
    public Sprite2dRuntime CreateSprite(string texturePath, Model.OsbOrigin? origin) =>
        this.CreateSprite(new Layer2dSpriteCreateOptions { TexturePath = texturePath, Origin = origin });

    /// <summary>
    /// Create a 2D sprite on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <param name="origin">The 2D anchor origin.</param>
    /// <param name="name">An optional sprite node name for generator lookups.</param>
    /// <returns>Create a 2D sprite on the layer; the layer is assigned from this layer.</returns>
    public Sprite2dRuntime CreateSprite(string texturePath, Model.OsbOrigin? origin, string name) =>
        this.CreateSprite(new Layer2dSpriteCreateOptions { TexturePath = texturePath, Origin = origin, Name = name });

    /// <summary>
    /// Create a 2D sprite on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The sprite texture path.</param>
    /// <param name="origin">The 2D anchor origin.</param>
    /// <param name="name">An optional sprite node name for generator lookups.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create a 2D sprite on the layer; the layer is assigned from this layer.</returns>
    public Sprite2dRuntime CreateSprite(string texturePath, Model.OsbOrigin? origin, string name, Layer2dSpriteCreateOptions options)
    {
        options.TexturePath = texturePath;
        options.Origin = origin;
        options.Name = name;
        return this.CreateSprite(options);
    }

    /// <summary>
    /// Create a 2D sprite on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="options">Create a 2D sprite or animation on a layer.</param>
    /// <returns>Create a 2D sprite on the layer; the layer is assigned from this layer.</returns>
    public Sprite2dRuntime CreateSprite(Layer2dSpriteCreateOptions options) => (Sprite2dRuntime)CreateValueClient("Sprite2d", (new Layer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateSprite(new Model.Layer2dSpriteCreateRequest(additive: options.Additive, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, dofSprites: options.DofSprites, frameDelay: options.FrameDelay, frames: options.Frames, layer: BindModel<Model.Layer2d>(this.RawValue), lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, lodSprites: options.LodSprites, loopType: options.LoopType, name: options.Name, origin: options.Origin, texturePath: options.TexturePath)));

    /// <summary>
    /// Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
    /// </summary>
    /// <param name="text">The text to render.</param>
    /// <returns>Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.</returns>
    public Node2dRuntime CreateText(string text) =>
        this.CreateText(new Layer2dTextCreateOptions { Text = text });

    /// <summary>
    /// Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
    /// </summary>
    /// <param name="text">The text to render.</param>
    /// <param name="position">Where the text's anchor is placed.</param>
    /// <returns>Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.</returns>
    public Node2dRuntime CreateText(string text, Model.Vector2 position) =>
        this.CreateText(new Layer2dTextCreateOptions { Text = text, Position = position });

    /// <summary>
    /// Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
    /// </summary>
    /// <param name="text">The text to render.</param>
    /// <param name="position">Where the text's anchor is placed.</param>
    /// <param name="unit">Which units become separate sprites.</param>
    /// <returns>Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.</returns>
    public Node2dRuntime CreateText(string text, Model.Vector2 position, Model.TextUnit? unit) =>
        this.CreateText(new Layer2dTextCreateOptions { Text = text, Position = position, Unit = unit });

    /// <summary>
    /// Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
    /// </summary>
    /// <param name="text">The text to render.</param>
    /// <param name="position">Where the text's anchor is placed.</param>
    /// <param name="unit">Which units become separate sprites.</param>
    /// <param name="style">The text style.</param>
    /// <returns>Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.</returns>
    public Node2dRuntime CreateText(string text, Model.Vector2 position, Model.TextUnit? unit, Model.TextStyle style) =>
        this.CreateText(new Layer2dTextCreateOptions { Text = text, Position = position, Unit = unit, Style = style });

    /// <summary>
    /// Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
    /// </summary>
    /// <param name="text">The text to render.</param>
    /// <param name="position">Where the text's anchor is placed.</param>
    /// <param name="unit">Which units become separate sprites.</param>
    /// <param name="style">The text style.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.</returns>
    public Node2dRuntime CreateText(string text, Model.Vector2 position, Model.TextUnit? unit, Model.TextStyle style, Layer2dTextCreateOptions options)
    {
        options.Text = text;
        options.Position = position;
        options.Unit = unit;
        options.Style = style;
        return this.CreateText(options);
    }

    /// <summary>
    /// Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
    /// </summary>
    /// <param name="options">Create a text on a 2D layer: a parent node at `position` holding one centred sprite child per letter, word, sentence, line or paragraph, in reading order.</param>
    /// <returns>Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.</returns>
    public Node2dRuntime CreateText(Layer2dTextCreateOptions options) => (Node2dRuntime)CreateValueClient("Node2d", (new Layer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateText(new Model.Layer2dTextCreateRequest(anchor: options.Anchor, directory: options.Directory, layer: BindModel<Model.Layer2d>(this.RawValue), name: options.Name, position: options.Position, style: options.Style, text: options.Text, unit: options.Unit)));

    /// <summary>
    /// Create a 2D triangle on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The triangle texture path.</param>
    /// <returns>Create a 2D triangle on the layer; the layer is assigned from this layer.</returns>
    public Triangle2dRuntime CreateTriangle(string texturePath) =>
        this.CreateTriangle(new Layer2dTriangleCreateOptions { TexturePath = texturePath });

    /// <summary>
    /// Create a 2D triangle on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The triangle texture path.</param>
    /// <param name="bitmapSize">The texture size used for scale conversion.</param>
    /// <returns>Create a 2D triangle on the layer; the layer is assigned from this layer.</returns>
    public Triangle2dRuntime CreateTriangle(string texturePath, List<double> bitmapSize) =>
        this.CreateTriangle(new Layer2dTriangleCreateOptions { TexturePath = texturePath, BitmapSize = bitmapSize });

    /// <summary>
    /// Create a 2D triangle on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The triangle texture path.</param>
    /// <param name="bitmapSize">The texture size used for scale conversion.</param>
    /// <param name="origin">The triangle anchor origin.</param>
    /// <returns>Create a 2D triangle on the layer; the layer is assigned from this layer.</returns>
    public Triangle2dRuntime CreateTriangle(string texturePath, List<double> bitmapSize, Model.OsbOrigin? origin) =>
        this.CreateTriangle(new Layer2dTriangleCreateOptions { TexturePath = texturePath, BitmapSize = bitmapSize, Origin = origin });

    /// <summary>
    /// Create a 2D triangle on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="texturePath">The triangle texture path.</param>
    /// <param name="bitmapSize">The texture size used for scale conversion.</param>
    /// <param name="origin">The triangle anchor origin.</param>
    /// <param name="name">An optional triangle node name for generator lookups.</param>
    /// <returns>Create a 2D triangle on the layer; the layer is assigned from this layer.</returns>
    public Triangle2dRuntime CreateTriangle(string texturePath, List<double> bitmapSize, Model.OsbOrigin? origin, string name) =>
        this.CreateTriangle(new Layer2dTriangleCreateOptions { TexturePath = texturePath, BitmapSize = bitmapSize, Origin = origin, Name = name });

    /// <summary>
    /// Create a 2D triangle on the layer; the layer is assigned from this layer.
    /// </summary>
    /// <param name="options">Create a 2D triangle on a layer.</param>
    /// <returns>Create a 2D triangle on the layer; the layer is assigned from this layer.</returns>
    public Triangle2dRuntime CreateTriangle(Layer2dTriangleCreateOptions options) => (Triangle2dRuntime)CreateValueClient("Triangle2d", (new Layer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).CreateTriangle(new Model.Layer2dTriangleCreateRequest(bitmapSize: options.BitmapSize, layer: BindModel<Model.Layer2d>(this.RawValue), name: options.Name, origin: options.Origin, texturePath: options.TexturePath)));

    /// <summary>
    /// Look up a 2D animation created on the layer by index or name.
    /// </summary>
    /// <returns>Look up a 2D animation created on the layer by index or name.</returns>
    public Animation2dRuntime GetAnimation() =>
        this.GetAnimation(new Layer2dObjectOptions {  });

    /// <summary>
    /// Look up a 2D animation created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <returns>Look up a 2D animation created on the layer by index or name.</returns>
    public Animation2dRuntime GetAnimation(int? index) =>
        this.GetAnimation(new Layer2dObjectOptions { Index = index });

    /// <summary>
    /// Look up a 2D animation created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Look up a 2D animation created on the layer by index or name.</returns>
    public Animation2dRuntime GetAnimation(int? index, Layer2dObjectOptions options)
    {
        options.Index = index;
        return this.GetAnimation(options);
    }

    /// <summary>
    /// Look up a 2D animation created on the layer by index or name.
    /// </summary>
    /// <param name="options">Look up a 2D object created on a layer by index or name.</param>
    /// <returns>Look up a 2D animation created on the layer by index or name.</returns>
    public Animation2dRuntime GetAnimation(Layer2dObjectOptions options) => (Animation2dRuntime)CreateValueClient("Animation2d", (new Layer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetAnimation(new Model.Layer2dObjectRequest(index: options.Index, layer: BindModel<Model.Layer2d>(this.RawValue), name: options.Name)));

    /// <summary>
    /// Look up a 2D line created on the layer by index or name.
    /// </summary>
    /// <returns>Look up a 2D line created on the layer by index or name.</returns>
    public Line2dRuntime GetLine() =>
        this.GetLine(new Layer2dObjectOptions {  });

    /// <summary>
    /// Look up a 2D line created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <returns>Look up a 2D line created on the layer by index or name.</returns>
    public Line2dRuntime GetLine(int? index) =>
        this.GetLine(new Layer2dObjectOptions { Index = index });

    /// <summary>
    /// Look up a 2D line created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Look up a 2D line created on the layer by index or name.</returns>
    public Line2dRuntime GetLine(int? index, Layer2dObjectOptions options)
    {
        options.Index = index;
        return this.GetLine(options);
    }

    /// <summary>
    /// Look up a 2D line created on the layer by index or name.
    /// </summary>
    /// <param name="options">Look up a 2D object created on a layer by index or name.</param>
    /// <returns>Look up a 2D line created on the layer by index or name.</returns>
    public Line2dRuntime GetLine(Layer2dObjectOptions options) => (Line2dRuntime)CreateValueClient("Line2d", (new Layer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetLine(new Model.Layer2dObjectRequest(index: options.Index, layer: BindModel<Model.Layer2d>(this.RawValue), name: options.Name)));

    /// <summary>
    /// Look up a 2D mesh created on the layer by index or name.
    /// </summary>
    /// <returns>Look up a 2D mesh created on the layer by index or name.</returns>
    public Mesh2dRuntime GetMesh() =>
        this.GetMesh(new Layer2dObjectOptions {  });

    /// <summary>
    /// Look up a 2D mesh created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <returns>Look up a 2D mesh created on the layer by index or name.</returns>
    public Mesh2dRuntime GetMesh(int? index) =>
        this.GetMesh(new Layer2dObjectOptions { Index = index });

    /// <summary>
    /// Look up a 2D mesh created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Look up a 2D mesh created on the layer by index or name.</returns>
    public Mesh2dRuntime GetMesh(int? index, Layer2dObjectOptions options)
    {
        options.Index = index;
        return this.GetMesh(options);
    }

    /// <summary>
    /// Look up a 2D mesh created on the layer by index or name.
    /// </summary>
    /// <param name="options">Look up a 2D object created on a layer by index or name.</param>
    /// <returns>Look up a 2D mesh created on the layer by index or name.</returns>
    public Mesh2dRuntime GetMesh(Layer2dObjectOptions options) => (Mesh2dRuntime)CreateValueClient("Mesh2d", (new Layer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetMesh(new Model.Layer2dObjectRequest(index: options.Index, layer: BindModel<Model.Layer2d>(this.RawValue), name: options.Name)));

    /// <summary>
    /// Look up a 2D sprite created on the layer by index or name.
    /// </summary>
    /// <returns>Look up a 2D sprite created on the layer by index or name.</returns>
    public Sprite2dRuntime GetSprite() =>
        this.GetSprite(new Layer2dObjectOptions {  });

    /// <summary>
    /// Look up a 2D sprite created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <returns>Look up a 2D sprite created on the layer by index or name.</returns>
    public Sprite2dRuntime GetSprite(int? index) =>
        this.GetSprite(new Layer2dObjectOptions { Index = index });

    /// <summary>
    /// Look up a 2D sprite created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Look up a 2D sprite created on the layer by index or name.</returns>
    public Sprite2dRuntime GetSprite(int? index, Layer2dObjectOptions options)
    {
        options.Index = index;
        return this.GetSprite(options);
    }

    /// <summary>
    /// Look up a 2D sprite created on the layer by index or name.
    /// </summary>
    /// <param name="options">Look up a 2D object created on a layer by index or name.</param>
    /// <returns>Look up a 2D sprite created on the layer by index or name.</returns>
    public Sprite2dRuntime GetSprite(Layer2dObjectOptions options) => (Sprite2dRuntime)CreateValueClient("Sprite2d", (new Layer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetSprite(new Model.Layer2dObjectRequest(index: options.Index, layer: BindModel<Model.Layer2d>(this.RawValue), name: options.Name)));

    /// <summary>
    /// Look up a 2D triangle created on the layer by index or name.
    /// </summary>
    /// <returns>Look up a 2D triangle created on the layer by index or name.</returns>
    public Triangle2dRuntime GetTriangle() =>
        this.GetTriangle(new Layer2dObjectOptions {  });

    /// <summary>
    /// Look up a 2D triangle created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <returns>Look up a 2D triangle created on the layer by index or name.</returns>
    public Triangle2dRuntime GetTriangle(int? index) =>
        this.GetTriangle(new Layer2dObjectOptions { Index = index });

    /// <summary>
    /// Look up a 2D triangle created on the layer by index or name.
    /// </summary>
    /// <param name="index">The object index among the layer's objects of the requested kind.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Look up a 2D triangle created on the layer by index or name.</returns>
    public Triangle2dRuntime GetTriangle(int? index, Layer2dObjectOptions options)
    {
        options.Index = index;
        return this.GetTriangle(options);
    }

    /// <summary>
    /// Look up a 2D triangle created on the layer by index or name.
    /// </summary>
    /// <param name="options">Look up a 2D object created on a layer by index or name.</param>
    /// <returns>Look up a 2D triangle created on the layer by index or name.</returns>
    public Triangle2dRuntime GetTriangle(Layer2dObjectOptions options) => (Triangle2dRuntime)CreateValueClient("Triangle2d", (new Layer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetTriangle(new Model.Layer2dObjectRequest(index: options.Index, layer: BindModel<Model.Layer2d>(this.RawValue), name: options.Name)));
}
