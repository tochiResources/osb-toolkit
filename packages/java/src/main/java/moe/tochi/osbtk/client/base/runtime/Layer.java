package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.LayerAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.CreateAnimationRequest;
import moe.tochi.osbtk.model.CreateSampleRequest;
import moe.tochi.osbtk.model.CreateSpriteRequest;
import moe.tochi.osbtk.model.GameplayOptions;
import moe.tochi.osbtk.model.GroupAddIndexRequest;
import moe.tochi.osbtk.model.GroupChangePositionRequest;
import moe.tochi.osbtk.model.GroupIndexesResult;
import moe.tochi.osbtk.model.GroupRequest;
import moe.tochi.osbtk.model.GroupReverseDepthRequest;
import moe.tochi.osbtk.model.Handle;
import moe.tochi.osbtk.model.HandleRequest;
import moe.tochi.osbtk.model.LayerAutopilotCursorCreateRequest;
import moe.tochi.osbtk.model.LayerConfigureRequest;
import moe.tochi.osbtk.model.LayerHandle;
import moe.tochi.osbtk.model.LayerHitobjectsCreateRequest;
import moe.tochi.osbtk.model.LayerObjectRequest;
import moe.tochi.osbtk.model.LayerSpinnerCreateRequest;
import moe.tochi.osbtk.model.LayerTextCreateRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.ReplayMode;
import moe.tochi.osbtk.model.SampleHandle;
import moe.tochi.osbtk.model.SamplesResult;
import moe.tochi.osbtk.model.SpritesResult;
import moe.tochi.osbtk.model.TextStyle;
import moe.tochi.osbtk.model.TextUnit;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateAnimationOptions;
import moe.tochi.osbtk.client.CreateSampleOptions;
import moe.tochi.osbtk.client.CreateSpriteOptions;
import moe.tochi.osbtk.client.GroupAddIndexOptions;
import moe.tochi.osbtk.client.GroupChangePositionOptions;
import moe.tochi.osbtk.client.GroupReverseDepthOptions;
import moe.tochi.osbtk.client.LayerAutopilotCursorCreateOptions;
import moe.tochi.osbtk.client.LayerConfigureOptions;
import moe.tochi.osbtk.client.LayerHitobjectsCreateOptions;
import moe.tochi.osbtk.client.LayerObjectOptions;
import moe.tochi.osbtk.client.LayerSpinnerCreateOptions;
import moe.tochi.osbtk.client.LayerTextCreateOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Layer` base client.
 */
public abstract class Layer implements AutoCloseable {
    private final LayerAPI api;
    private final int handle;

    /**
     * Creates a layer base client bound to a layer handle.
     *
     * @param configuration the client configuration
     * @param api the layer API
     * @param handle the layer handle
     */
    protected Layer(ApiClient configuration, LayerAPI api, int handle) {
        this.clientConfiguration = configuration;
        this.api = api;
        this.handle = handle;
    }
    private ClientLease clientLease;
    private boolean clientClosed;

    /**
     * The API client used to construct child clients.
     */
    protected ApiClient clientConfiguration;

    /**
     * Registers the bridge session owned by this client.
     *
     * @param lease the client lease
     */
    protected void initializeClient(ClientLease lease) {
        this.clientLease = lease;
        this.clientConfiguration = lease.apiClient();
    }

    /**
     * Whether this client has been closed.
     *
     * @return true when closed
     */
    public boolean isClosed() {
        return clientClosed;
    }

    /**
     * Releases the native bridge session owned by this client.
     */
    @Override
    public void close() {
        if (clientClosed) {
            return;
        }
        clientClosed = true;
        if (clientLease != null) {
            clientLease.close();
        }
    }
    /**
     * Returns the layer handle.
     *
     * @return the handle
     */
    public int handle() {
        return this.handle;
    }

    /**
     * Creates the public sprite client for a layer/sprite handle pair.
     *
     * @param layer the layer handle
     * @param sprite the sprite handle
     * @return the public sprite client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Sprite createSpriteClient(int layer, int sprite);

    /**
     * Creates the public animation client for a layer/sprite handle pair.
     *
     * @param layer the layer handle
     * @param sprite the sprite handle
     * @return the public animation client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Animation createAnimationClient(int layer, int sprite);

    /**
     * Creates the public sample client for a layer/sample handle pair.
     *
     * @param layer the layer handle
     * @param sample the sample handle
     * @return the public sample client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Sample createSampleClient(int layer, int sample);

    /**
     * Creates the public group client for a child group handle.
     *
     * @param handle the child group handle
     * @return the public group client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Group createGroupClient(int handle);

    /**
     * Record a depth index on the layer or group for ordering diagnostics and exports.
     *
     * @param index The index to record.
     */
    public void addIndex(Double index) throws ApiException {
        addIndex(GroupAddIndexOptions.builder().index(index).build());
    }

    /**
     * Record a depth index on the layer or group for ordering diagnostics and exports.
     *
     * @param options Record a depth index on a group.
     */
    public void addIndex(GroupAddIndexOptions options) throws ApiException {
        api.addIndex(new GroupAddIndexRequest()
            .index(options.index)
            .layer(this.handle));
    }

    /**
     * Move the layer or group to a different standard osu! layer.
     *
     * @param osbLayer The destination osu! layer.
     */
    public void changePosition(OsbLayer osbLayer) throws ApiException {
        changePosition(GroupChangePositionOptions.builder().osbLayer(osbLayer).build());
    }

    /**
     * Move the layer or group to a different standard osu! layer.
     *
     * @param options Move a group to another osu! layer (`ChangePosition`).
     */
    public void changePosition(GroupChangePositionOptions options) throws ApiException {
        api.changePosition(new GroupChangePositionRequest()
            .layer(this.handle)
            .osbLayer(options.osbLayer));
    }

    /**
     * Set the layer's or group's static configuration: reverse depth and in/out points applied to every sprite and sample in it (intersected with their own).
     *
     * @param options Set a layer's or group's static configuration: reverse depth and in/out points applied to every sprite and sample in it (intersected with their own).
     */
    public void configure(LayerConfigureOptions options) throws ApiException {
        api.configure(new LayerConfigureRequest()
            .activeSpans(options.activeSpans)
            .layer(this.handle)
            .reverseDepth(options.reverseDepth));
    }

    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     *
     * @return The new animation handle on the layer or group
     */
    public moe.tochi.osbtk.client.runtime.Animation createAnimation(String path, Integer frames, Double frameDelay, OsbLoopType loopType, OsbOrigin origin, Vector2 position) throws ApiException {
        return createAnimation(CreateAnimationOptions.builder().path(path).frames(frames).frameDelay(frameDelay).loopType(loopType).origin(origin).position(position).build());
    }

    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     * @param layer The target layer name.
     *
     * @return The new animation handle on the layer or group
     */
    public moe.tochi.osbtk.client.runtime.Animation createAnimation(String path, Integer frames, Double frameDelay, OsbLoopType loopType, OsbOrigin origin, Vector2 position, String layer) throws ApiException {
        return createAnimation(CreateAnimationOptions.builder().path(path).frames(frames).frameDelay(frameDelay).loopType(loopType).origin(origin).position(position).layer(layer).build());
    }

    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param options Create an animation sprite.
     *
     * @return The new animation handle on the layer or group
     */
    public moe.tochi.osbtk.client.runtime.Animation createAnimation(CreateAnimationOptions options) throws ApiException {
        Handle handle = api.createAnimation(new CreateAnimationRequest()
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .layer(options.layer)
            .layerHandle(this.handle)
            .loopType(options.loopType)
            .origin(options.origin)
            .path(options.path)
            .position(options.position));
        return createAnimationClient(handle.getLayer(), handle.getSprite());
    }

    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @return The group holding the cursor's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayCursor() throws ApiException {
        return createGameplayCursor(LayerAutopilotCursorCreateOptions.builder().build());
    }

    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @return The group holding the cursor's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayCursor(Beatmap beatmap) throws ApiException {
        return createGameplayCursor(LayerAutopilotCursorCreateOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     *
     * @return The group holding the cursor's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayCursor(Beatmap beatmap, String replayPath) throws ApiException {
        return createGameplayCursor(LayerAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).build());
    }

    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     *
     * @return The group holding the cursor's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayCursor(Beatmap beatmap, String replayPath, ReplayMode replayMode) throws ApiException {
        return createGameplayCursor(LayerAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).build());
    }

    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @return The group holding the cursor's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayCursor(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay) throws ApiException {
        return createGameplayCursor(LayerAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).build());
    }

    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @return The group holding the cursor's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayCursor(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods) throws ApiException {
        return createGameplayCursor(LayerAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).mods(mods).build());
    }

    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @return The group holding the cursor's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayCursor(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods, String skinPath) throws ApiException {
        return createGameplayCursor(LayerAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).mods(mods).skinPath(skinPath).build());
    }

    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @return The group holding the cursor's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayCursor(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods, String skinPath, String directory) throws ApiException {
        return createGameplayCursor(LayerAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).build());
    }

    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     * @param name An optional group/node label for `Layer2d`/`Layer3d` operations.
     *
     * @return The group holding the cursor's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayCursor(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods, String skinPath, String directory, String name) throws ApiException {
        return createGameplayCursor(LayerAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).name(name).build());
    }

    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param options Create an autopilot/replay cursor on a layer.
     *
     * @return The group holding the cursor's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayCursor(LayerAutopilotCursorCreateOptions options) throws ApiException {
        LayerHandle handle = api.createGameplayCursor(new LayerAutopilotCursorCreateRequest()
            .beatmap(options.beatmap)
            .directory(options.directory)
            .gameplay(options.gameplay)
            .layer(this.handle)
            .mods(options.mods)
            .name(options.name)
            .replayMode(options.replayMode)
            .replayPath(options.replayPath)
            .skinPath(options.skinPath));
        return createGroupClient(handle.getLayer());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @return The group holding the gameplay's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayHitobjects() throws ApiException {
        return createGameplayHitobjects(LayerHitobjectsCreateOptions.builder().build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @return The group holding the gameplay's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayHitobjects(Beatmap beatmap) throws ApiException {
        return createGameplayHitobjects(LayerHitobjectsCreateOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @return The group holding the gameplay's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayHitobjects(Beatmap beatmap, GameplayOptions gameplay) throws ApiException {
        return createGameplayHitobjects(LayerHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @return The group holding the gameplay's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayHitobjects(Beatmap beatmap, GameplayOptions gameplay, List<String> mods) throws ApiException {
        return createGameplayHitobjects(LayerHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @return The group holding the gameplay's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayHitobjects(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath) throws ApiException {
        return createGameplayHitobjects(LayerHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @return The group holding the gameplay's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayHitobjects(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath, String directory) throws ApiException {
        return createGameplayHitobjects(LayerHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     * @param name An optional group/node label for `Layer2d`/`Layer3d` operations.
     *
     * @return The group holding the gameplay's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayHitobjects(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath, String directory, String name) throws ApiException {
        return createGameplayHitobjects(LayerHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).name(name).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param options Create the beatmap's hit objects (circles, sliders and spinners) on a layer.
     *
     * @return The group holding the gameplay's sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplayHitobjects(LayerHitobjectsCreateOptions options) throws ApiException {
        LayerHandle handle = api.createGameplayHitobjects(new LayerHitobjectsCreateRequest()
            .beatmap(options.beatmap)
            .directory(options.directory)
            .gameplay(options.gameplay)
            .layer(this.handle)
            .mods(options.mods)
            .name(options.name)
            .skinPath(options.skinPath));
        return createGroupClient(handle.getLayer());
    }

    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @return The group holding the spinner sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplaySpinners() throws ApiException {
        return createGameplaySpinners(LayerSpinnerCreateOptions.builder().build());
    }

    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @return The group holding the spinner sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplaySpinners(Beatmap beatmap) throws ApiException {
        return createGameplaySpinners(LayerSpinnerCreateOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @return The group holding the spinner sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplaySpinners(Beatmap beatmap, GameplayOptions gameplay) throws ApiException {
        return createGameplaySpinners(LayerSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).build());
    }

    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @return The group holding the spinner sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplaySpinners(Beatmap beatmap, GameplayOptions gameplay, List<String> mods) throws ApiException {
        return createGameplaySpinners(LayerSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).build());
    }

    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @return The group holding the spinner sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplaySpinners(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath) throws ApiException {
        return createGameplaySpinners(LayerSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).build());
    }

    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @return The group holding the spinner sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplaySpinners(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath, String directory) throws ApiException {
        return createGameplaySpinners(LayerSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).build());
    }

    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     * @param name An optional group/node label for `Layer2d`/`Layer3d` operations.
     *
     * @return The group holding the spinner sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplaySpinners(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath, String directory, String name) throws ApiException {
        return createGameplaySpinners(LayerSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).name(name).build());
    }

    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param options Create the beatmap's spinners on a layer.
     *
     * @return The group holding the spinner sprites and commands
     */
    public moe.tochi.osbtk.client.runtime.Group createGameplaySpinners(LayerSpinnerCreateOptions options) throws ApiException {
        LayerHandle handle = api.createGameplaySpinners(new LayerSpinnerCreateRequest()
            .beatmap(options.beatmap)
            .directory(options.directory)
            .gameplay(options.gameplay)
            .layer(this.handle)
            .mods(options.mods)
            .name(options.name)
            .skinPath(options.skinPath));
        return createGroupClient(handle.getLayer());
    }

    /**
     * Create a nested child group under this layer or group and return its handle.
     *
     * @return The created group handle inside the parent group
     */
    public moe.tochi.osbtk.client.runtime.Group createGroup() throws ApiException {
        LayerHandle handle = api.createGroup(new GroupRequest()
            .layer(this.handle));
        return createGroupClient(handle.getLayer());
    }

    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @return The new sample handle on the layer or group
     */
    public moe.tochi.osbtk.client.runtime.Sample createSample(String path, Double time) throws ApiException {
        return createSample(CreateSampleOptions.builder().path(path).time(time).build());
    }

    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @return The new sample handle on the layer or group
     */
    public moe.tochi.osbtk.client.runtime.Sample createSample(String path, Double time, Double volume) throws ApiException {
        return createSample(CreateSampleOptions.builder().path(path).time(time).volume(volume).build());
    }

    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name.
     *
     * @return The new sample handle on the layer or group
     */
    public moe.tochi.osbtk.client.runtime.Sample createSample(String path, Double time, Double volume, String layer) throws ApiException {
        return createSample(CreateSampleOptions.builder().path(path).time(time).volume(volume).layer(layer).build());
    }

    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @return The new sample handle on the layer or group
     */
    public moe.tochi.osbtk.client.runtime.Sample createSample(CreateSampleOptions options) throws ApiException {
        SampleHandle handle = api.createSample(new CreateSampleRequest()
            .layer(options.layer)
            .layerHandle(this.handle)
            .path(options.path)
            .time(options.time)
            .volume(options.volume));
        return createSampleClient(handle.getLayer(), handle.getSample());
    }

    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     *
     * @return The new sprite handle on the layer or group
     */
    public moe.tochi.osbtk.client.runtime.Sprite createSprite(String path, OsbOrigin origin) throws ApiException {
        return createSprite(CreateSpriteOptions.builder().path(path).origin(origin).build());
    }

    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     *
     * @return The new sprite handle on the layer or group
     */
    public moe.tochi.osbtk.client.runtime.Sprite createSprite(String path, OsbOrigin origin, Vector2 position) throws ApiException {
        return createSprite(CreateSpriteOptions.builder().path(path).origin(origin).position(position).build());
    }

    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     * @param layer The target layer name.
     *
     * @return The new sprite handle on the layer or group
     */
    public moe.tochi.osbtk.client.runtime.Sprite createSprite(String path, OsbOrigin origin, Vector2 position, String layer) throws ApiException {
        return createSprite(CreateSpriteOptions.builder().path(path).origin(origin).position(position).layer(layer).build());
    }

    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param options Create a sprite.
     *
     * @return The new sprite handle on the layer or group
     */
    public moe.tochi.osbtk.client.runtime.Sprite createSprite(CreateSpriteOptions options) throws ApiException {
        Handle handle = api.createSprite(new CreateSpriteRequest()
            .layer(options.layer)
            .layerHandle(this.handle)
            .origin(options.origin)
            .path(options.path)
            .position(options.position));
        return createSpriteClient(handle.getLayer(), handle.getSprite());
    }

    /**
     * Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     *
     * @return The group holding the text's unit sprites, in reading order
     */
    public moe.tochi.osbtk.client.runtime.Group createText(String text) throws ApiException {
        return createText(LayerTextCreateOptions.builder().text(text).build());
    }

    /**
     * Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     *
     * @return The group holding the text's unit sprites, in reading order
     */
    public moe.tochi.osbtk.client.runtime.Group createText(String text, Vector2 position) throws ApiException {
        return createText(LayerTextCreateOptions.builder().text(text).position(position).build());
    }

    /**
     * Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     *
     * @return The group holding the text's unit sprites, in reading order
     */
    public moe.tochi.osbtk.client.runtime.Group createText(String text, Vector2 position, TextUnit unit) throws ApiException {
        return createText(LayerTextCreateOptions.builder().text(text).position(position).unit(unit).build());
    }

    /**
     * Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     * @param style The style.
     *
     * @return The group holding the text's unit sprites, in reading order
     */
    public moe.tochi.osbtk.client.runtime.Group createText(String text, Vector2 position, TextUnit unit, TextStyle style) throws ApiException {
        return createText(LayerTextCreateOptions.builder().text(text).position(position).unit(unit).style(style).build());
    }

    /**
     * Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     * @param style The style.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The group holding the text's unit sprites, in reading order
     */
    public moe.tochi.osbtk.client.runtime.Group createText(String text, Vector2 position, TextUnit unit, TextStyle style, LayerTextCreateOptions.Builder options) throws ApiException {
        return createText(options.text(text).position(position).unit(unit).style(style).build());
    }

    /**
     * Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param options A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.
     *
     * @return The group holding the text's unit sprites, in reading order
     */
    public moe.tochi.osbtk.client.runtime.Group createText(LayerTextCreateOptions options) throws ApiException {
        LayerHandle handle = api.createText(new LayerTextCreateRequest()
            .anchor(options.anchor)
            .directory(options.directory)
            .layer(this.handle)
            .position(options.position)
            .style(options.style)
            .text(options.text)
            .unit(options.unit));
        return createGroupClient(handle.getLayer());
    }

    /**
     * Discard the layer or group and its contents from the storyboard, returning the top-level layer count.
     *
     * @return The remaining top-level layer count
     */
    public int discard() throws ApiException {
        return api.discard(new GroupRequest()
            .layer(this.handle)).getLayerCount();
    }

    /**
     * Exclude a sprite from storyboard output and report whether it existed.
     *
     * @param sprite The sprite handle.
     *
     * @return Whether the sprite was discarded
     */
    public boolean discardSprite(int sprite) throws ApiException {
        return api.discardSprite(new HandleRequest()
            .layer(this.handle)
            .sprite(sprite)).getValue();
    }

    /**
     * Flush zero-duration sprites from the layer or group and return the removed count.
     *
     * @return The number of sprites removed
     */
    public int flush() throws ApiException {
        return api.flush(new GroupRequest()
            .layer(this.handle)).getRemoved();
    }

    /**
     * Look up a animation on the layer by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @return The animation handle
     */
    public moe.tochi.osbtk.client.runtime.Animation getAnimation(Integer index) throws ApiException {
        return getAnimation(LayerObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a animation on the layer by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @return The animation handle
     */
    public moe.tochi.osbtk.client.runtime.Animation getAnimation(LayerObjectOptions options) throws ApiException {
        Handle handle = api.getAnimation(new LayerObjectRequest()
            .index(options.index)
            .layer(this.handle));
        return createAnimationClient(handle.getLayer(), handle.getSprite());
    }

    /**
     * Look up a sample on the layer by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @return The sample handle
     */
    public moe.tochi.osbtk.client.runtime.Sample getSample(Integer index) throws ApiException {
        return getSample(LayerObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a sample on the layer by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @return The sample handle
     */
    public moe.tochi.osbtk.client.runtime.Sample getSample(LayerObjectOptions options) throws ApiException {
        SampleHandle handle = api.getSample(new LayerObjectRequest()
            .index(options.index)
            .layer(this.handle));
        return createSampleClient(handle.getLayer(), handle.getSample());
    }

    /**
     * Look up a sprite (animations excluded) on the layer by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @return The sprite handle
     */
    public moe.tochi.osbtk.client.runtime.Sprite getSprite(Integer index) throws ApiException {
        return getSprite(LayerObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a sprite (animations excluded) on the layer by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @return The sprite handle
     */
    public moe.tochi.osbtk.client.runtime.Sprite getSprite(LayerObjectOptions options) throws ApiException {
        Handle handle = api.getSprite(new LayerObjectRequest()
            .index(options.index)
            .layer(this.handle));
        return createSpriteClient(handle.getLayer(), handle.getSprite());
    }

    /**
     * Return the layer or group's recorded depth indexes with their lowest and highest bounds.
     *
     * @return The layer or group's indexes and bounds
     */
    public moe.tochi.osbtk.model.GroupIndexesResult indexes() throws ApiException {
        return api.indexes(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Move the layer or group first among its siblings so it draws below them.
     */
    public void moveToBottom() throws ApiException {
        api.moveToBottom(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Move the layer or group last among its siblings so it draws above them.
     */
    public void moveToTop() throws ApiException {
        api.moveToTop(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Set whether the layer or group emits its children in reverse depth order.
     *
     * @param value Whether children are emitted in reverse order.
     */
    public void reverseDepth(Boolean value) throws ApiException {
        reverseDepth(GroupReverseDepthOptions.builder().value(value).build());
    }

    /**
     * Set whether the layer or group emits its children in reverse depth order.
     *
     * @param options Set a group's reverse-depth flag.
     */
    public void reverseDepth(GroupReverseDepthOptions options) throws ApiException {
        api.reverseDepth(new GroupReverseDepthRequest()
            .layer(this.handle)
            .value(options.value));
    }

    /**
     * Return the sound samples attached to the layer or group.
     *
     * @return The layer or group's sound samples
     */
    public moe.tochi.osbtk.model.SamplesResult samples() throws ApiException {
        return api.samples(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Return the sprites attached to the layer or group.
     *
     * @return The layer or group's sprites
     */
    public moe.tochi.osbtk.model.SpritesResult sprites() throws ApiException {
        return api.sprites(new GroupRequest()
            .layer(this.handle));
    }
}
