package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Layer2dAPI;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.GameplayOptions;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.Layer2dAutopilotCursorCreateRequest;
import moe.tochi.osbtk.model.Layer2dHitobjectsCreateRequest;
import moe.tochi.osbtk.model.Layer2dLineCreateRequest;
import moe.tochi.osbtk.model.Layer2dMeshCreateRequest;
import moe.tochi.osbtk.model.Layer2dObjectRequest;
import moe.tochi.osbtk.model.Layer2dSpinnerCreateRequest;
import moe.tochi.osbtk.model.Layer2dSpriteCreateRequest;
import moe.tochi.osbtk.model.Layer2dTextCreateRequest;
import moe.tochi.osbtk.model.Layer2dTriangleCreateRequest;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.ReplayMode;
import moe.tochi.osbtk.model.TextStyle;
import moe.tochi.osbtk.model.TextUnit;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.Layer2dAutopilotCursorCreateOptions;
import moe.tochi.osbtk.client.Layer2dHitobjectsCreateOptions;
import moe.tochi.osbtk.client.Layer2dLineCreateOptions;
import moe.tochi.osbtk.client.Layer2dMeshCreateOptions;
import moe.tochi.osbtk.client.Layer2dObjectOptions;
import moe.tochi.osbtk.client.Layer2dSpinnerCreateOptions;
import moe.tochi.osbtk.client.Layer2dSpriteCreateOptions;
import moe.tochi.osbtk.client.Layer2dTextCreateOptions;
import moe.tochi.osbtk.client.Layer2dTriangleCreateOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Layer2d` base client.
 */
public abstract class Layer2d implements AutoCloseable {
    /** The bound runtime value model. */
    protected Object value;

    private final Layer2dAPI api;

    /**
     * Creates a Layer2d base client.
     *
     * @param configuration the client configuration
     * @param api the Layer2d API
     * @param value the bound runtime value model
     */
    protected Layer2d(ApiClient configuration, Layer2dAPI api, Object value) {
        this.clientConfiguration = configuration;
        this.api = api;
        this.value = value;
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

    /** Wraps a runtime value factory result as its public client. */
    protected Object createValueClient(String tag, Object value) {
        return value;
    }

    /** Wraps a scene camera lookup result as its public client. */
    protected Object cameraValueClient(Object value) {
        return value;
    }

    /** Coerces the bound runtime value model to a generated request property model. */
    protected static <T> T bindValue(Class<T> model, Object value) {
        if (value == null) {
            return null;
        }
        if (model.isInstance(value)) {
            return model.cast(value);
        }
        com.google.gson.Gson gson = moe.tochi.osbtk.JSON.getGson();
        com.google.gson.JsonObject source = gson.toJsonTree(value).getAsJsonObject();
        com.google.gson.JsonObject merged;
        try {
            java.lang.reflect.Field field = model.getField("openapiFields");
            @SuppressWarnings("unchecked")
            java.util.Set<String> allowed = (java.util.Set<String>) field.get(null);
            merged = gson.toJsonTree(model.getDeclaredConstructor().newInstance()).getAsJsonObject();
            for (java.util.Map.Entry<String, com.google.gson.JsonElement> entry : source.entrySet()) {
                if (allowed.contains(entry.getKey()) && !entry.getValue().isJsonNull()) {
                    merged.add(entry.getKey(), entry.getValue());
                }
            }
        } catch (Exception error) {
            throw new IllegalStateException("Cannot bind runtime value to " + model.getName(), error);
        }
        return gson.fromJson(merged, model);
    }

    /**
     * Create a 2D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     *
     * @return Create a 2D animation on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation(String texturePath) throws ApiException {
        return createAnimation(Layer2dSpriteCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 2D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 2D anchor origin.
     *
     * @return Create a 2D animation on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation(String texturePath, OsbOrigin origin) throws ApiException {
        return createAnimation(Layer2dSpriteCreateOptions.builder().texturePath(texturePath).origin(origin).build());
    }

    /**
     * Create a 2D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 2D anchor origin.
     * @param name An optional sprite node name for generator lookups.
     *
     * @return Create a 2D animation on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation(String texturePath, OsbOrigin origin, String name) throws ApiException {
        return createAnimation(Layer2dSpriteCreateOptions.builder().texturePath(texturePath).origin(origin).name(name).build());
    }

    /**
     * Create a 2D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 2D anchor origin.
     * @param name An optional sprite node name for generator lookups.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create a 2D animation on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation(String texturePath, OsbOrigin origin, String name, Layer2dSpriteCreateOptions.Builder options) throws ApiException {
        return createAnimation(options.texturePath(texturePath).origin(origin).name(name).build());
    }

    /**
     * Create a 2D animation on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D sprite or animation on a layer.
     *
     * @return Create a 2D animation on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation(Layer2dSpriteCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Animation2d) createValueClient("Animation2d", api.createAnimation(new Layer2dSpriteCreateRequest()
            .additive(options.additive)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .dofSprites(options.dofSprites)
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value))
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .lodSprites(options.lodSprites)
            .loopType(options.loopType)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @return Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayCursor2d() throws ApiException {
        return createGameplayCursor2d(Layer2dAutopilotCursorCreateOptions.builder().build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @return Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayCursor2d(Beatmap beatmap) throws ApiException {
        return createGameplayCursor2d(Layer2dAutopilotCursorCreateOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     *
     * @return Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayCursor2d(Beatmap beatmap, String replayPath) throws ApiException {
        return createGameplayCursor2d(Layer2dAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     *
     * @return Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayCursor2d(Beatmap beatmap, String replayPath, ReplayMode replayMode) throws ApiException {
        return createGameplayCursor2d(Layer2dAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @return Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayCursor2d(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay) throws ApiException {
        return createGameplayCursor2d(Layer2dAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @return Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayCursor2d(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods) throws ApiException {
        return createGameplayCursor2d(Layer2dAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).mods(mods).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @return Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayCursor2d(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods, String skinPath) throws ApiException {
        return createGameplayCursor2d(Layer2dAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).mods(mods).skinPath(skinPath).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @return Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayCursor2d(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods, String skinPath, String directory) throws ApiException {
        return createGameplayCursor2d(Layer2dAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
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
     * @return Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayCursor2d(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods, String skinPath, String directory, String name) throws ApiException {
        return createGameplayCursor2d(Layer2dAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).name(name).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create an autopilot/replay cursor on a 2D layer as one node of sprite children.
     *
     * @return Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayCursor2d(Layer2dAutopilotCursorCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node2d) createValueClient("Node2d", api.createGameplayCursor2d(new Layer2dAutopilotCursorCreateRequest()
            .beatmap(options.beatmap)
            .directory(options.directory)
            .gameplay(options.gameplay)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value))
            .mods(options.mods)
            .name(options.name)
            .replayMode(options.replayMode)
            .replayPath(options.replayPath)
            .skinPath(options.skinPath)));
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayHitobjects2d() throws ApiException {
        return createGameplayHitobjects2d(Layer2dHitobjectsCreateOptions.builder().build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayHitobjects2d(Beatmap beatmap) throws ApiException {
        return createGameplayHitobjects2d(Layer2dHitobjectsCreateOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayHitobjects2d(Beatmap beatmap, GameplayOptions gameplay) throws ApiException {
        return createGameplayHitobjects2d(Layer2dHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayHitobjects2d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods) throws ApiException {
        return createGameplayHitobjects2d(Layer2dHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayHitobjects2d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath) throws ApiException {
        return createGameplayHitobjects2d(Layer2dHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayHitobjects2d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath, String directory) throws ApiException {
        return createGameplayHitobjects2d(Layer2dHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     * @param name An optional group/node label for `Layer2d`/`Layer3d` operations.
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayHitobjects2d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath, String directory, String name) throws ApiException {
        return createGameplayHitobjects2d(Layer2dHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).name(name).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create the beatmap's hit objects on a 2D layer as one node of sprite children.
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplayHitobjects2d(Layer2dHitobjectsCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node2d) createValueClient("Node2d", api.createGameplayHitobjects2d(new Layer2dHitobjectsCreateRequest()
            .beatmap(options.beatmap)
            .directory(options.directory)
            .gameplay(options.gameplay)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value))
            .mods(options.mods)
            .name(options.name)
            .skinPath(options.skinPath)));
    }

    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @return Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplaySpinners2d() throws ApiException {
        return createGameplaySpinners2d(Layer2dSpinnerCreateOptions.builder().build());
    }

    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @return Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplaySpinners2d(Beatmap beatmap) throws ApiException {
        return createGameplaySpinners2d(Layer2dSpinnerCreateOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @return Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplaySpinners2d(Beatmap beatmap, GameplayOptions gameplay) throws ApiException {
        return createGameplaySpinners2d(Layer2dSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).build());
    }

    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @return Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplaySpinners2d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods) throws ApiException {
        return createGameplaySpinners2d(Layer2dSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).build());
    }

    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @return Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplaySpinners2d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath) throws ApiException {
        return createGameplaySpinners2d(Layer2dSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).build());
    }

    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @return Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplaySpinners2d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath, String directory) throws ApiException {
        return createGameplaySpinners2d(Layer2dSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).build());
    }

    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     * @param name An optional group/node label for `Layer2d`/`Layer3d` operations.
     *
     * @return Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplaySpinners2d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath, String directory, String name) throws ApiException {
        return createGameplaySpinners2d(Layer2dSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).name(name).build());
    }

    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create the beatmap's spinners on a 2D layer as one node of sprite children.
     *
     * @return Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createGameplaySpinners2d(Layer2dSpinnerCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node2d) createValueClient("Node2d", api.createGameplaySpinners2d(new Layer2dSpinnerCreateRequest()
            .beatmap(options.beatmap)
            .directory(options.directory)
            .gameplay(options.gameplay)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value))
            .mods(options.mods)
            .name(options.name)
            .skinPath(options.skinPath)));
    }

    /**
     * Create a 2D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     *
     * @return Create a 2D line on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine(String texturePath) throws ApiException {
        return createLine(Layer2dLineCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 2D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create a 2D line on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createLine(Layer2dLineCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 2D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     *
     * @return Create a 2D line on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine(String texturePath, List<Double> bitmapSize, OsbOrigin origin) throws ApiException {
        return createLine(Layer2dLineCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a 2D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     * @param name An optional line node name for generator lookups.
     *
     * @return Create a 2D line on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine(String texturePath, List<Double> bitmapSize, OsbOrigin origin, String name) throws ApiException {
        return createLine(Layer2dLineCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).name(name).build());
    }

    /**
     * Create a 2D line on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D line on a layer.
     *
     * @return Create a 2D line on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine(Layer2dLineCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line2d) createValueClient("Line2d", api.createLine(new Layer2dLineCreateRequest()
            .bitmapSize(options.bitmapSize)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value))
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a 2D mesh on the layer; the layer is assigned from this layer.
     *
     * @return Create a 2D mesh on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh() throws ApiException {
        return createMesh(Layer2dMeshCreateOptions.builder().build());
    }

    /**
     * Create a 2D mesh on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The default texture path.
     *
     * @return Create a 2D mesh on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh(String texturePath) throws ApiException {
        return createMesh(Layer2dMeshCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 2D mesh on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The default texture path.
     * @param origin The texture anchor origin.
     *
     * @return Create a 2D mesh on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh(String texturePath, OsbOrigin origin) throws ApiException {
        return createMesh(Layer2dMeshCreateOptions.builder().texturePath(texturePath).origin(origin).build());
    }

    /**
     * Create a 2D mesh on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The default texture path.
     * @param origin The texture anchor origin.
     * @param name A label for debugging.
     *
     * @return Create a 2D mesh on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh(String texturePath, OsbOrigin origin, String name) throws ApiException {
        return createMesh(Layer2dMeshCreateOptions.builder().texturePath(texturePath).origin(origin).name(name).build());
    }

    /**
     * Create a 2D mesh on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The default texture path.
     * @param origin The texture anchor origin.
     * @param name A label for debugging.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create a 2D mesh on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh(String texturePath, OsbOrigin origin, String name, Layer2dMeshCreateOptions.Builder options) throws ApiException {
        return createMesh(options.texturePath(texturePath).origin(origin).name(name).build());
    }

    /**
     * Create a 2D mesh on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D mesh on a layer.
     *
     * @return Create a 2D mesh on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh(Layer2dMeshCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Mesh2d) createValueClient("Mesh2d", api.createMesh(new Layer2dMeshCreateRequest()
            .bitmapSize(options.bitmapSize)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value))
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a 2D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     *
     * @return Create a 2D sprite on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite(String texturePath) throws ApiException {
        return createSprite(Layer2dSpriteCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 2D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 2D anchor origin.
     *
     * @return Create a 2D sprite on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite(String texturePath, OsbOrigin origin) throws ApiException {
        return createSprite(Layer2dSpriteCreateOptions.builder().texturePath(texturePath).origin(origin).build());
    }

    /**
     * Create a 2D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 2D anchor origin.
     * @param name An optional sprite node name for generator lookups.
     *
     * @return Create a 2D sprite on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite(String texturePath, OsbOrigin origin, String name) throws ApiException {
        return createSprite(Layer2dSpriteCreateOptions.builder().texturePath(texturePath).origin(origin).name(name).build());
    }

    /**
     * Create a 2D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 2D anchor origin.
     * @param name An optional sprite node name for generator lookups.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create a 2D sprite on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite(String texturePath, OsbOrigin origin, String name, Layer2dSpriteCreateOptions.Builder options) throws ApiException {
        return createSprite(options.texturePath(texturePath).origin(origin).name(name).build());
    }

    /**
     * Create a 2D sprite on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D sprite or animation on a layer.
     *
     * @return Create a 2D sprite on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite(Layer2dSpriteCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Sprite2d) createValueClient("Sprite2d", api.createSprite(new Layer2dSpriteCreateRequest()
            .additive(options.additive)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .dofSprites(options.dofSprites)
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value))
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .lodSprites(options.lodSprites)
            .loopType(options.loopType)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     *
     * @return Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createText(String text) throws ApiException {
        return createText(Layer2dTextCreateOptions.builder().text(text).build());
    }

    /**
     * Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     *
     * @return Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createText(String text, Vector2 position) throws ApiException {
        return createText(Layer2dTextCreateOptions.builder().text(text).position(position).build());
    }

    /**
     * Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     * @param unit Which units become separate sprites.
     *
     * @return Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createText(String text, Vector2 position, TextUnit unit) throws ApiException {
        return createText(Layer2dTextCreateOptions.builder().text(text).position(position).unit(unit).build());
    }

    /**
     * Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     * @param unit Which units become separate sprites.
     * @param style The text style.
     *
     * @return Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createText(String text, Vector2 position, TextUnit unit, TextStyle style) throws ApiException {
        return createText(Layer2dTextCreateOptions.builder().text(text).position(position).unit(unit).style(style).build());
    }

    /**
     * Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     * @param unit Which units become separate sprites.
     * @param style The text style.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createText(String text, Vector2 position, TextUnit unit, TextStyle style, Layer2dTextCreateOptions.Builder options) throws ApiException {
        return createText(options.text(text).position(position).unit(unit).style(style).build());
    }

    /**
     * Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param options Create a text on a 2D layer: a parent node at `position` holding one centred sprite child per letter, word, sentence, line or paragraph, in reading order.
     *
     * @return Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createText(Layer2dTextCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node2d) createValueClient("Node2d", api.createText(new Layer2dTextCreateRequest()
            .anchor(options.anchor)
            .directory(options.directory)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value))
            .name(options.name)
            .position(options.position)
            .style(options.style)
            .text(options.text)
            .unit(options.unit)));
    }

    /**
     * Create a 2D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     *
     * @return Create a 2D triangle on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle(String texturePath) throws ApiException {
        return createTriangle(Layer2dTriangleCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 2D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create a 2D triangle on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createTriangle(Layer2dTriangleCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 2D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     *
     * @return Create a 2D triangle on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle(String texturePath, List<Double> bitmapSize, OsbOrigin origin) throws ApiException {
        return createTriangle(Layer2dTriangleCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a 2D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     * @param name An optional triangle node name for generator lookups.
     *
     * @return Create a 2D triangle on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle(String texturePath, List<Double> bitmapSize, OsbOrigin origin, String name) throws ApiException {
        return createTriangle(Layer2dTriangleCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).name(name).build());
    }

    /**
     * Create a 2D triangle on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D triangle on a layer.
     *
     * @return Create a 2D triangle on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle(Layer2dTriangleCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Triangle2d) createValueClient("Triangle2d", api.createTriangle(new Layer2dTriangleCreateRequest()
            .bitmapSize(options.bitmapSize)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value))
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Look up a 2D animation created on the layer by index or name.
     *
     * @return Look up a 2D animation created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d getAnimation() throws ApiException {
        return getAnimation(Layer2dObjectOptions.builder().build());
    }

    /**
     * Look up a 2D animation created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @return Look up a 2D animation created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d getAnimation(Integer index) throws ApiException {
        return getAnimation(Layer2dObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a 2D animation created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Look up a 2D animation created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d getAnimation(Integer index, Layer2dObjectOptions.Builder options) throws ApiException {
        return getAnimation(options.index(index).build());
    }

    /**
     * Look up a 2D animation created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @return Look up a 2D animation created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d getAnimation(Layer2dObjectOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Animation2d) createValueClient("Animation2d", api.getAnimation(new Layer2dObjectRequest()
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value))
            .name(options.name)));
    }

    /**
     * Look up a 2D line created on the layer by index or name.
     *
     * @return Look up a 2D line created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line2d getLine() throws ApiException {
        return getLine(Layer2dObjectOptions.builder().build());
    }

    /**
     * Look up a 2D line created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @return Look up a 2D line created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line2d getLine(Integer index) throws ApiException {
        return getLine(Layer2dObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a 2D line created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Look up a 2D line created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line2d getLine(Integer index, Layer2dObjectOptions.Builder options) throws ApiException {
        return getLine(options.index(index).build());
    }

    /**
     * Look up a 2D line created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @return Look up a 2D line created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line2d getLine(Layer2dObjectOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line2d) createValueClient("Line2d", api.getLine(new Layer2dObjectRequest()
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value))
            .name(options.name)));
    }

    /**
     * Look up a 2D mesh created on the layer by index or name.
     *
     * @return Look up a 2D mesh created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d getMesh() throws ApiException {
        return getMesh(Layer2dObjectOptions.builder().build());
    }

    /**
     * Look up a 2D mesh created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @return Look up a 2D mesh created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d getMesh(Integer index) throws ApiException {
        return getMesh(Layer2dObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a 2D mesh created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Look up a 2D mesh created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d getMesh(Integer index, Layer2dObjectOptions.Builder options) throws ApiException {
        return getMesh(options.index(index).build());
    }

    /**
     * Look up a 2D mesh created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @return Look up a 2D mesh created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d getMesh(Layer2dObjectOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Mesh2d) createValueClient("Mesh2d", api.getMesh(new Layer2dObjectRequest()
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value))
            .name(options.name)));
    }

    /**
     * Look up a 2D sprite created on the layer by index or name.
     *
     * @return Look up a 2D sprite created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d getSprite() throws ApiException {
        return getSprite(Layer2dObjectOptions.builder().build());
    }

    /**
     * Look up a 2D sprite created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @return Look up a 2D sprite created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d getSprite(Integer index) throws ApiException {
        return getSprite(Layer2dObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a 2D sprite created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Look up a 2D sprite created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d getSprite(Integer index, Layer2dObjectOptions.Builder options) throws ApiException {
        return getSprite(options.index(index).build());
    }

    /**
     * Look up a 2D sprite created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @return Look up a 2D sprite created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d getSprite(Layer2dObjectOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Sprite2d) createValueClient("Sprite2d", api.getSprite(new Layer2dObjectRequest()
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value))
            .name(options.name)));
    }

    /**
     * Look up a 2D triangle created on the layer by index or name.
     *
     * @return Look up a 2D triangle created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d getTriangle() throws ApiException {
        return getTriangle(Layer2dObjectOptions.builder().build());
    }

    /**
     * Look up a 2D triangle created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @return Look up a 2D triangle created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d getTriangle(Integer index) throws ApiException {
        return getTriangle(Layer2dObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a 2D triangle created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Look up a 2D triangle created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d getTriangle(Integer index, Layer2dObjectOptions.Builder options) throws ApiException {
        return getTriangle(options.index(index).build());
    }

    /**
     * Look up a 2D triangle created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @return Look up a 2D triangle created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d getTriangle(Layer2dObjectOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Triangle2d) createValueClient("Triangle2d", api.getTriangle(new Layer2dObjectRequest()
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value))
            .name(options.name)));
    }
}
