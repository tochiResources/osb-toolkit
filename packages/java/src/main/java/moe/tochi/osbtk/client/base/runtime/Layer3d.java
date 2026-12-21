package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Layer3dAPI;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.GameplayOptions;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.Layer3dAutopilotCursorCreateRequest;
import moe.tochi.osbtk.model.Layer3dHitobjectsCreateRequest;
import moe.tochi.osbtk.model.Layer3dLineCreateRequest;
import moe.tochi.osbtk.model.Layer3dLineExCreateRequest;
import moe.tochi.osbtk.model.Layer3dMeshCreateRequest;
import moe.tochi.osbtk.model.Layer3dObjectRequest;
import moe.tochi.osbtk.model.Layer3dSpinnerCreateRequest;
import moe.tochi.osbtk.model.Layer3dSpriteCreateRequest;
import moe.tochi.osbtk.model.Layer3dTextCreateRequest;
import moe.tochi.osbtk.model.Layer3dTriangleCreateRequest;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.ReplayMode;
import moe.tochi.osbtk.model.TextStyle;
import moe.tochi.osbtk.model.TextUnit;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.client.Layer3dAutopilotCursorCreateOptions;
import moe.tochi.osbtk.client.Layer3dHitobjectsCreateOptions;
import moe.tochi.osbtk.client.Layer3dLineCreateOptions;
import moe.tochi.osbtk.client.Layer3dLineExCreateOptions;
import moe.tochi.osbtk.client.Layer3dMeshCreateOptions;
import moe.tochi.osbtk.client.Layer3dObjectOptions;
import moe.tochi.osbtk.client.Layer3dSpinnerCreateOptions;
import moe.tochi.osbtk.client.Layer3dSpriteCreateOptions;
import moe.tochi.osbtk.client.Layer3dTextCreateOptions;
import moe.tochi.osbtk.client.Layer3dTriangleCreateOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Layer3d` base client.
 */
public abstract class Layer3d implements AutoCloseable {
    /** The bound runtime value model. */
    protected Object value;

    private final Layer3dAPI api;

    /**
     * Creates a Layer3d base client.
     *
     * @param configuration the client configuration
     * @param api the Layer3d API
     * @param value the bound runtime value model
     */
    protected Layer3d(ApiClient configuration, Layer3dAPI api, Object value) {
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
     * Create a 3D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     *
     * @return Create a 3D animation on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation(String texturePath) throws ApiException {
        return createAnimation(Layer3dSpriteCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 3D anchor origin id (`0..8`).
     *
     * @return Create a 3D animation on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation(String texturePath, Integer origin) throws ApiException {
        return createAnimation(Layer3dSpriteCreateOptions.builder().texturePath(texturePath).origin(origin).build());
    }

    /**
     * Create a 3D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 3D anchor origin id (`0..8`).
     * @param name An optional sprite node name for generator lookups.
     *
     * @return Create a 3D animation on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation(String texturePath, Integer origin, String name) throws ApiException {
        return createAnimation(Layer3dSpriteCreateOptions.builder().texturePath(texturePath).origin(origin).name(name).build());
    }

    /**
     * Create a 3D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 3D anchor origin id (`0..8`).
     * @param name An optional sprite node name for generator lookups.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create a 3D animation on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation(String texturePath, Integer origin, String name, Layer3dSpriteCreateOptions.Builder options) throws ApiException {
        return createAnimation(options.texturePath(texturePath).origin(origin).name(name).build());
    }

    /**
     * Create a 3D animation on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D sprite or animation on a layer.
     *
     * @return Create a 3D animation on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation(Layer3dSpriteCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Animation3d) createValueClient("Animation3d", api.createAnimation(new Layer3dSpriteCreateRequest()
            .additive(options.additive)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .dofSprites(options.dofSprites)
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .lodSprites(options.lodSprites)
            .loopType(options.loopType)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @return Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayCursor3d() throws ApiException {
        return createGameplayCursor3d(Layer3dAutopilotCursorCreateOptions.builder().build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @return Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayCursor3d(Beatmap beatmap) throws ApiException {
        return createGameplayCursor3d(Layer3dAutopilotCursorCreateOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     *
     * @return Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayCursor3d(Beatmap beatmap, String replayPath) throws ApiException {
        return createGameplayCursor3d(Layer3dAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     *
     * @return Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayCursor3d(Beatmap beatmap, String replayPath, ReplayMode replayMode) throws ApiException {
        return createGameplayCursor3d(Layer3dAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @return Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayCursor3d(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay) throws ApiException {
        return createGameplayCursor3d(Layer3dAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @return Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayCursor3d(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods) throws ApiException {
        return createGameplayCursor3d(Layer3dAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).mods(mods).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @return Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayCursor3d(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods, String skinPath) throws ApiException {
        return createGameplayCursor3d(Layer3dAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).mods(mods).skinPath(skinPath).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @return Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayCursor3d(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods, String skinPath, String directory) throws ApiException {
        return createGameplayCursor3d(Layer3dAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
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
     * @return Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayCursor3d(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods, String skinPath, String directory, String name) throws ApiException {
        return createGameplayCursor3d(Layer3dAutopilotCursorCreateOptions.builder().beatmap(beatmap).replayPath(replayPath).replayMode(replayMode).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).name(name).build());
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create an autopilot/replay cursor on a 3D layer as one node of sprite children.
     *
     * @return Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayCursor3d(Layer3dAutopilotCursorCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node3d) createValueClient("Node3d", api.createGameplayCursor3d(new Layer3dAutopilotCursorCreateRequest()
            .beatmap(options.beatmap)
            .directory(options.directory)
            .gameplay(options.gameplay)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .mods(options.mods)
            .name(options.name)
            .replayMode(options.replayMode)
            .replayPath(options.replayPath)
            .skinPath(options.skinPath)));
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayHitobjects3d() throws ApiException {
        return createGameplayHitobjects3d(Layer3dHitobjectsCreateOptions.builder().build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayHitobjects3d(Beatmap beatmap) throws ApiException {
        return createGameplayHitobjects3d(Layer3dHitobjectsCreateOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayHitobjects3d(Beatmap beatmap, GameplayOptions gameplay) throws ApiException {
        return createGameplayHitobjects3d(Layer3dHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayHitobjects3d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods) throws ApiException {
        return createGameplayHitobjects3d(Layer3dHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayHitobjects3d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath) throws ApiException {
        return createGameplayHitobjects3d(Layer3dHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayHitobjects3d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath, String directory) throws ApiException {
        return createGameplayHitobjects3d(Layer3dHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     * @param name An optional group/node label for `Layer2d`/`Layer3d` operations.
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayHitobjects3d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath, String directory, String name) throws ApiException {
        return createGameplayHitobjects3d(Layer3dHitobjectsCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).name(name).build());
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create the beatmap's hit objects on a 3D layer as one node of sprite children.
     *
     * @return Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplayHitobjects3d(Layer3dHitobjectsCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node3d) createValueClient("Node3d", api.createGameplayHitobjects3d(new Layer3dHitobjectsCreateRequest()
            .beatmap(options.beatmap)
            .directory(options.directory)
            .gameplay(options.gameplay)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .mods(options.mods)
            .name(options.name)
            .skinPath(options.skinPath)));
    }

    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @return Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplaySpinners3d() throws ApiException {
        return createGameplaySpinners3d(Layer3dSpinnerCreateOptions.builder().build());
    }

    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @return Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplaySpinners3d(Beatmap beatmap) throws ApiException {
        return createGameplaySpinners3d(Layer3dSpinnerCreateOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @return Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplaySpinners3d(Beatmap beatmap, GameplayOptions gameplay) throws ApiException {
        return createGameplaySpinners3d(Layer3dSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).build());
    }

    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @return Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplaySpinners3d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods) throws ApiException {
        return createGameplaySpinners3d(Layer3dSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).build());
    }

    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @return Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplaySpinners3d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath) throws ApiException {
        return createGameplaySpinners3d(Layer3dSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).build());
    }

    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @return Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplaySpinners3d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath, String directory) throws ApiException {
        return createGameplaySpinners3d(Layer3dSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).build());
    }

    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     * @param name An optional group/node label for `Layer2d`/`Layer3d` operations.
     *
     * @return Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplaySpinners3d(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath, String directory, String name) throws ApiException {
        return createGameplaySpinners3d(Layer3dSpinnerCreateOptions.builder().beatmap(beatmap).gameplay(gameplay).mods(mods).skinPath(skinPath).directory(directory).name(name).build());
    }

    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create the beatmap's spinners on a 3D layer as one node of sprite children.
     *
     * @return Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createGameplaySpinners3d(Layer3dSpinnerCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node3d) createValueClient("Node3d", api.createGameplaySpinners3d(new Layer3dSpinnerCreateRequest()
            .beatmap(options.beatmap)
            .directory(options.directory)
            .gameplay(options.gameplay)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .mods(options.mods)
            .name(options.name)
            .skinPath(options.skinPath)));
    }

    /**
     * Create a 3D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     *
     * @return Create a 3D line on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine(String texturePath) throws ApiException {
        return createLine(Layer3dLineCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create a 3D line on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createLine(Layer3dLineCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 3D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @return Create a 3D line on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine(String texturePath, List<Double> bitmapSize, Integer origin) throws ApiException {
        return createLine(Layer3dLineCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a 3D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin id (`0..8`).
     * @param name An optional line node name for generator lookups.
     *
     * @return Create a 3D line on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine(String texturePath, List<Double> bitmapSize, Integer origin, String name) throws ApiException {
        return createLine(Layer3dLineCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).name(name).build());
    }

    /**
     * Create a 3D line on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D line on a layer.
     *
     * @return Create a 3D line on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine(Layer3dLineCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line3d) createValueClient("Line3d", api.createLine(new Layer3dLineCreateRequest()
            .bitmapSize(options.bitmapSize)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The body texture path.
     *
     * @return Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLineEx(String texturePath) throws ApiException {
        return createLineEx(Layer3dLineExCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The body texture path.
     * @param edgeSprite Optional edge texture path.
     *
     * @return Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLineEx(String texturePath, String edgeSprite) throws ApiException {
        return createLineEx(Layer3dLineExCreateOptions.builder().texturePath(texturePath).edgeSprite(edgeSprite).build());
    }

    /**
     * Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The body texture path.
     * @param edgeSprite Optional edge texture path.
     * @param capSprite Optional cap texture path.
     *
     * @return Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLineEx(String texturePath, String edgeSprite, String capSprite) throws ApiException {
        return createLineEx(Layer3dLineExCreateOptions.builder().texturePath(texturePath).edgeSprite(edgeSprite).capSprite(capSprite).build());
    }

    /**
     * Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The body texture path.
     * @param edgeSprite Optional edge texture path.
     * @param capSprite Optional cap texture path.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @return Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLineEx(String texturePath, String edgeSprite, String capSprite, Integer origin) throws ApiException {
        return createLineEx(Layer3dLineExCreateOptions.builder().texturePath(texturePath).edgeSprite(edgeSprite).capSprite(capSprite).origin(origin).build());
    }

    /**
     * Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The body texture path.
     * @param edgeSprite Optional edge texture path.
     * @param capSprite Optional cap texture path.
     * @param origin The line anchor origin id (`0..8`).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLineEx(String texturePath, String edgeSprite, String capSprite, Integer origin, Layer3dLineExCreateOptions.Builder options) throws ApiException {
        return createLineEx(options.texturePath(texturePath).edgeSprite(edgeSprite).capSprite(capSprite).origin(origin).build());
    }

    /**
     * Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     *
     * @param options Create an extended 3D line (edge/cap sprites) on a layer.
     *
     * @return Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLineEx(Layer3dLineExCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line3d) createValueClient("Line3d", api.createLineEx(new Layer3dLineExCreateRequest()
            .bitmapSize(options.bitmapSize)
            .capOverlap(options.capOverlap)
            .capSprite(options.capSprite)
            .edgeOverlap(options.edgeOverlap)
            .edgeSprite(options.edgeSprite)
            .enableEndCap(options.enableEndCap)
            .enableStartCap(options.enableStartCap)
            .endThickness(options.endThickness)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .orientedCaps(options.orientedCaps)
            .origin(options.origin)
            .startThickness(options.startThickness)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a 3D mesh on the layer; the layer is assigned from this layer.
     *
     * @return Create a 3D mesh on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d createMesh() throws ApiException {
        return createMesh(Layer3dMeshCreateOptions.builder().build());
    }

    /**
     * Create a 3D mesh on the layer; the layer is assigned from this layer.
     *
     * @param name A label for debugging.
     *
     * @return Create a 3D mesh on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d createMesh(String name) throws ApiException {
        return createMesh(Layer3dMeshCreateOptions.builder().name(name).build());
    }

    /**
     * Create a 3D mesh on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D mesh on a layer.
     *
     * @return Create a 3D mesh on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d createMesh(Layer3dMeshCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Mesh3d) createValueClient("Mesh3d", api.createMesh(new Layer3dMeshCreateRequest()
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .name(options.name)));
    }

    /**
     * Create a 3D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     *
     * @return Create a 3D sprite on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite(String texturePath) throws ApiException {
        return createSprite(Layer3dSpriteCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 3D anchor origin id (`0..8`).
     *
     * @return Create a 3D sprite on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite(String texturePath, Integer origin) throws ApiException {
        return createSprite(Layer3dSpriteCreateOptions.builder().texturePath(texturePath).origin(origin).build());
    }

    /**
     * Create a 3D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 3D anchor origin id (`0..8`).
     * @param name An optional sprite node name for generator lookups.
     *
     * @return Create a 3D sprite on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite(String texturePath, Integer origin, String name) throws ApiException {
        return createSprite(Layer3dSpriteCreateOptions.builder().texturePath(texturePath).origin(origin).name(name).build());
    }

    /**
     * Create a 3D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 3D anchor origin id (`0..8`).
     * @param name An optional sprite node name for generator lookups.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create a 3D sprite on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite(String texturePath, Integer origin, String name, Layer3dSpriteCreateOptions.Builder options) throws ApiException {
        return createSprite(options.texturePath(texturePath).origin(origin).name(name).build());
    }

    /**
     * Create a 3D sprite on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D sprite or animation on a layer.
     *
     * @return Create a 3D sprite on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite(Layer3dSpriteCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Sprite3d) createValueClient("Sprite3d", api.createSprite(new Layer3dSpriteCreateRequest()
            .additive(options.additive)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .dofSprites(options.dofSprites)
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .lodSprites(options.lodSprites)
            .loopType(options.loopType)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     *
     * @return Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createText(String text) throws ApiException {
        return createText(Layer3dTextCreateOptions.builder().text(text).build());
    }

    /**
     * Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     *
     * @return Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createText(String text, Vector3 position) throws ApiException {
        return createText(Layer3dTextCreateOptions.builder().text(text).position(position).build());
    }

    /**
     * Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     * @param unit Which units become separate sprites.
     *
     * @return Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createText(String text, Vector3 position, TextUnit unit) throws ApiException {
        return createText(Layer3dTextCreateOptions.builder().text(text).position(position).unit(unit).build());
    }

    /**
     * Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     * @param unit Which units become separate sprites.
     * @param style The text style.
     *
     * @return Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createText(String text, Vector3 position, TextUnit unit, TextStyle style) throws ApiException {
        return createText(Layer3dTextCreateOptions.builder().text(text).position(position).unit(unit).style(style).build());
    }

    /**
     * Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     * @param unit Which units become separate sprites.
     * @param style The text style.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createText(String text, Vector3 position, TextUnit unit, TextStyle style, Layer3dTextCreateOptions.Builder options) throws ApiException {
        return createText(options.text(text).position(position).unit(unit).style(style).build());
    }

    /**
     * Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param options Create a text on a 3D layer: a parent node at `position` holding one centred sprite child per letter, word, sentence, line or paragraph, in reading order, laid out on the node's XY plane.
     *
     * @return Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createText(Layer3dTextCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node3d) createValueClient("Node3d", api.createText(new Layer3dTextCreateRequest()
            .anchor(options.anchor)
            .directory(options.directory)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .name(options.name)
            .position(options.position)
            .style(options.style)
            .text(options.text)
            .unit(options.unit)));
    }

    /**
     * Create a 3D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     *
     * @return Create a 3D triangle on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle(String texturePath) throws ApiException {
        return createTriangle(Layer3dTriangleCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create a 3D triangle on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createTriangle(Layer3dTriangleCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 3D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @return Create a 3D triangle on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle(String texturePath, List<Double> bitmapSize, Integer origin) throws ApiException {
        return createTriangle(Layer3dTriangleCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a 3D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin id (`0..8`).
     * @param name An optional triangle node name for generator lookups.
     *
     * @return Create a 3D triangle on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle(String texturePath, List<Double> bitmapSize, Integer origin, String name) throws ApiException {
        return createTriangle(Layer3dTriangleCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).name(name).build());
    }

    /**
     * Create a 3D triangle on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D triangle on a layer.
     *
     * @return Create a 3D triangle on the layer; the layer is assigned from this layer.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle(Layer3dTriangleCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Triangle3d) createValueClient("Triangle3d", api.createTriangle(new Layer3dTriangleCreateRequest()
            .bitmapSize(options.bitmapSize)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Look up a 3D animation created on the layer by index or name.
     *
     * @return Look up a 3D animation created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d getAnimation() throws ApiException {
        return getAnimation(Layer3dObjectOptions.builder().build());
    }

    /**
     * Look up a 3D animation created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @return Look up a 3D animation created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d getAnimation(Integer index) throws ApiException {
        return getAnimation(Layer3dObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a 3D animation created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Look up a 3D animation created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d getAnimation(Integer index, Layer3dObjectOptions.Builder options) throws ApiException {
        return getAnimation(options.index(index).build());
    }

    /**
     * Look up a 3D animation created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @return Look up a 3D animation created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d getAnimation(Layer3dObjectOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Animation3d) createValueClient("Animation3d", api.getAnimation(new Layer3dObjectRequest()
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .name(options.name)));
    }

    /**
     * Look up a 3D line created on the layer by index or name.
     *
     * @return Look up a 3D line created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line3d getLine() throws ApiException {
        return getLine(Layer3dObjectOptions.builder().build());
    }

    /**
     * Look up a 3D line created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @return Look up a 3D line created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line3d getLine(Integer index) throws ApiException {
        return getLine(Layer3dObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a 3D line created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Look up a 3D line created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line3d getLine(Integer index, Layer3dObjectOptions.Builder options) throws ApiException {
        return getLine(options.index(index).build());
    }

    /**
     * Look up a 3D line created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @return Look up a 3D line created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line3d getLine(Layer3dObjectOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line3d) createValueClient("Line3d", api.getLine(new Layer3dObjectRequest()
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .name(options.name)));
    }

    /**
     * Look up a 3D mesh created on the layer by index or name.
     *
     * @return Look up a 3D mesh created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d getMesh() throws ApiException {
        return getMesh(Layer3dObjectOptions.builder().build());
    }

    /**
     * Look up a 3D mesh created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @return Look up a 3D mesh created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d getMesh(Integer index) throws ApiException {
        return getMesh(Layer3dObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a 3D mesh created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Look up a 3D mesh created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d getMesh(Integer index, Layer3dObjectOptions.Builder options) throws ApiException {
        return getMesh(options.index(index).build());
    }

    /**
     * Look up a 3D mesh created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @return Look up a 3D mesh created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d getMesh(Layer3dObjectOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Mesh3d) createValueClient("Mesh3d", api.getMesh(new Layer3dObjectRequest()
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .name(options.name)));
    }

    /**
     * Look up a 3D sprite created on the layer by index or name.
     *
     * @return Look up a 3D sprite created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d getSprite() throws ApiException {
        return getSprite(Layer3dObjectOptions.builder().build());
    }

    /**
     * Look up a 3D sprite created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @return Look up a 3D sprite created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d getSprite(Integer index) throws ApiException {
        return getSprite(Layer3dObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a 3D sprite created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Look up a 3D sprite created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d getSprite(Integer index, Layer3dObjectOptions.Builder options) throws ApiException {
        return getSprite(options.index(index).build());
    }

    /**
     * Look up a 3D sprite created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @return Look up a 3D sprite created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d getSprite(Layer3dObjectOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Sprite3d) createValueClient("Sprite3d", api.getSprite(new Layer3dObjectRequest()
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .name(options.name)));
    }

    /**
     * Look up a 3D triangle created on the layer by index or name.
     *
     * @return Look up a 3D triangle created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d getTriangle() throws ApiException {
        return getTriangle(Layer3dObjectOptions.builder().build());
    }

    /**
     * Look up a 3D triangle created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @return Look up a 3D triangle created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d getTriangle(Integer index) throws ApiException {
        return getTriangle(Layer3dObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a 3D triangle created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Look up a 3D triangle created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d getTriangle(Integer index, Layer3dObjectOptions.Builder options) throws ApiException {
        return getTriangle(options.index(index).build());
    }

    /**
     * Look up a 3D triangle created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @return Look up a 3D triangle created on the layer by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d getTriangle(Layer3dObjectOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Triangle3d) createValueClient("Triangle3d", api.getTriangle(new Layer3dObjectRequest()
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value))
            .name(options.name)));
    }
}
