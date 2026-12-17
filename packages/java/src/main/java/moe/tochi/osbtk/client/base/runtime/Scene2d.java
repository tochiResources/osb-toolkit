package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Scene2dAPI;
import moe.tochi.osbtk.model.Camera3dKind;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Line2dCreateRequest;
import moe.tochi.osbtk.model.Mesh2dCreateRequest;
import moe.tochi.osbtk.model.MeshFace;
import moe.tochi.osbtk.model.Node2dCreateRequest;
import moe.tochi.osbtk.model.Object2dConfigureRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.RuntimeObjectLookupRequest;
import moe.tochi.osbtk.model.Scene2dAddTimelineRequest;
import moe.tochi.osbtk.model.Scene2dInfo;
import moe.tochi.osbtk.model.Scene2dRequest;
import moe.tochi.osbtk.model.Scene2dState;
import moe.tochi.osbtk.model.Scene2dStateRequest;
import moe.tochi.osbtk.model.SceneCamera3dCreateRequest;
import moe.tochi.osbtk.model.SceneCameraCreateRequest;
import moe.tochi.osbtk.model.SceneCameraLookupRequest;
import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.Sprite2dCreateRequest;
import moe.tochi.osbtk.model.TimelineContext;
import moe.tochi.osbtk.model.Triangle2dCreateRequest;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.Line2dCreateOptions;
import moe.tochi.osbtk.client.Mesh2dCreateOptions;
import moe.tochi.osbtk.client.Node2dCreateOptions;
import moe.tochi.osbtk.client.Object2dConfigureOptions;
import moe.tochi.osbtk.client.RuntimeObjectLookupOptions;
import moe.tochi.osbtk.client.Scene2dAddTimelineOptions;
import moe.tochi.osbtk.client.Scene2dStateOptions;
import moe.tochi.osbtk.client.SceneCamera3dCreateOptions;
import moe.tochi.osbtk.client.SceneCameraCreateOptions;
import moe.tochi.osbtk.client.SceneCameraLookupOptions;
import moe.tochi.osbtk.client.Sprite2dCreateOptions;
import moe.tochi.osbtk.client.Triangle2dCreateOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Scene2d` base client.
 */
public abstract class Scene2d extends Object2d implements AutoCloseable {
    private final Scene2dAPI api;

    /**
     * Creates a Scene2d base client.
     *
     * @param configuration the client configuration
     * @param api the Scene2d API
     * @param value the bound runtime value model
     */
    protected Scene2d(ApiClient configuration, Scene2dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.Object2dAPI(configuration), value);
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

    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param timeline The timeline to add.
     *
     * @return The scene with the timeline added
     */
    public moe.tochi.osbtk.client.runtime.Scene2d addTimeline(TimelineContext timeline) throws ApiException {
        return addTimeline(Scene2dAddTimelineOptions.builder().timeline(timeline).build());
    }

    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addTimeline` with its payload fields.
     *
     * @return The scene with the timeline added
     */
    public moe.tochi.osbtk.client.runtime.Scene2d addTimeline(Scene2dAddTimelineOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Scene2d) createValueClient("Scene2d", api.addTimeline(new Scene2dAddTimelineRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .timeline(options.timeline)));
    }

    /**
     * Sample the 2d scene's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d scene's color at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorAt(Double time) throws ApiException {
        return colorAt(Scene2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d scene's color at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @return Sample the 2d scene's color at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorAt(Scene2dStateOptions options) throws ApiException {
        return api.colorAt(new Scene2dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Configure the 2d scene's state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @return Configure the 2d scene's state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo configure(Object2dConfigureOptions options) throws ApiException {
        return api.configure(new Object2dConfigureRequest()
            .additive(options.additive)
            .anchor(options.anchor)
            .bitmapSize(options.bitmapSize)
            .color(options.color)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .end(options.end)
            .exclude(options.exclude)
            .faces(options.faces)
            .flipH(options.flipH)
            .flipV(options.flipV)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .materials(options.materials)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .opacity(options.opacity)
            .origin(options.origin)
            .points(options.points)
            .position(options.position)
            .rotation(options.rotation)
            .scale(options.scale)
            .start(options.start)
            .texturePath(options.texturePath)
            .thickness(options.thickness)
            .vertices(options.vertices));
    }

    /**
     * Create an animation object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     *
     * @return Create an animation object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation(String texturePath) throws ApiException {
        return createAnimation(Sprite2dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create an animation object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @return Create an animation object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation(String texturePath, Boolean additive) throws ApiException {
        return createAnimation(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).build());
    }

    /**
     * Create an animation object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @return Create an animation object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation(String texturePath, Boolean additive, Double frameDelay) throws ApiException {
        return createAnimation(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).build());
    }

    /**
     * Create an animation object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @return Create an animation object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation(String texturePath, Boolean additive, Double frameDelay, Integer frames) throws ApiException {
        return createAnimation(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).build());
    }

    /**
     * Create an animation object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @return Create an animation object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType) throws ApiException {
        return createAnimation(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).build());
    }

    /**
     * Create an animation object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @return Create an animation object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name) throws ApiException {
        return createAnimation(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).build());
    }

    /**
     * Create an animation object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 2D anchor origin.
     *
     * @return Create an animation object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name, OsbOrigin origin) throws ApiException {
        return createAnimation(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).origin(origin).build());
    }

    /**
     * Create an animation object in the 2d scene.
     *
     * @param options Create a 2D sprite node value.
     *
     * @return Create an animation object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation(Sprite2dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Animation2d) createValueClient("Animation2d", api.createAnimation(new Sprite2dCreateRequest()
            .additive(options.additive)
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .loopType(options.loopType)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a 2D camera value for the 2d scene.
     *
     * @return Create a 2D camera value for the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d createCamera2d() throws ApiException {
        return createCamera2d(SceneCameraCreateOptions.builder().build());
    }

    /**
     * Create a 2D camera value for the 2d scene.
     *
     * @param index An optional camera selection index.
     *
     * @return Create a 2D camera value for the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d createCamera2d(Long index) throws ApiException {
        return createCamera2d(SceneCameraCreateOptions.builder().index(index).build());
    }

    /**
     * Create a 2D camera value for the 2d scene.
     *
     * @param index An optional camera selection index.
     * @param name An optional camera name.
     *
     * @return Create a 2D camera value for the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d createCamera2d(Long index, String name) throws ApiException {
        return createCamera2d(SceneCameraCreateOptions.builder().index(index).name(name).build());
    }

    /**
     * Create a 2D camera value for the 2d scene.
     *
     * @param options A 2D scene camera factory request.
     *
     * @return Create a 2D camera value for the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d createCamera2d(SceneCameraCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Camera2d) createValueClient("Camera2d", api.createCamera2d(new SceneCameraCreateRequest()
            .index(options.index)
            .name(options.name)));
    }

    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @return Create a 3D camera value for the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d() throws ApiException {
        return createCamera3d(SceneCamera3dCreateOptions.builder().build());
    }

    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @param index An optional camera selection index.
     *
     * @return Create a 3D camera value for the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d(Long index) throws ApiException {
        return createCamera3d(SceneCamera3dCreateOptions.builder().index(index).build());
    }

    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @param index An optional camera selection index.
     * @param kind The 3D projection kind.
     *
     * @return Create a 3D camera value for the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d(Long index, Camera3dKind kind) throws ApiException {
        return createCamera3d(SceneCamera3dCreateOptions.builder().index(index).kind(kind).build());
    }

    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @param index An optional camera selection index.
     * @param kind The 3D projection kind.
     * @param name An optional camera name.
     *
     * @return Create a 3D camera value for the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d(Long index, Camera3dKind kind, String name) throws ApiException {
        return createCamera3d(SceneCamera3dCreateOptions.builder().index(index).kind(kind).name(name).build());
    }

    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @param options A 3D scene camera factory request.
     *
     * @return Create a 3D camera value for the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d(SceneCamera3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Camera3d) createValueClient("Camera3d", api.createCamera3d(new SceneCamera3dCreateRequest()
            .index(options.index)
            .kind(options.kind)
            .name(options.name)));
    }

    /**
     * Create a line object in the 2d scene.
     *
     * @param texturePath The line texture path.
     *
     * @return Create a line object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine(String texturePath) throws ApiException {
        return createLine(Line2dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a line object in the 2d scene.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create a line object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createLine(Line2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a line object in the 2d scene.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     *
     * @return Create a line object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine(String texturePath, List<Double> bitmapSize, OsbOrigin origin) throws ApiException {
        return createLine(Line2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a line object in the 2d scene.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     * @param name An optional line node name for generator lookups.
     *
     * @return Create a line object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine(String texturePath, List<Double> bitmapSize, OsbOrigin origin, String name) throws ApiException {
        return createLine(Line2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).name(name).build());
    }

    /**
     * Create a line object in the 2d scene.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @return Create a line object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine(Line2dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line2d) createValueClient("Line2d", api.createLine(new Line2dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a mesh object in the 2d scene.
     *
     * @return Create a mesh object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh() throws ApiException {
        return createMesh(Mesh2dCreateOptions.builder().build());
    }

    /**
     * Create a mesh object in the 2d scene.
     *
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create a mesh object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh(List<Double> bitmapSize) throws ApiException {
        return createMesh(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).build());
    }

    /**
     * Create a mesh object in the 2d scene.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     *
     * @return Create a mesh object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh(List<Double> bitmapSize, String name) throws ApiException {
        return createMesh(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).name(name).build());
    }

    /**
     * Create a mesh object in the 2d scene.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     *
     * @return Create a mesh object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh(List<Double> bitmapSize, String name, OsbOrigin origin) throws ApiException {
        return createMesh(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).name(name).origin(origin).build());
    }

    /**
     * Create a mesh object in the 2d scene.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     * @param texturePath The default texture path.
     *
     * @return Create a mesh object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh(List<Double> bitmapSize, String name, OsbOrigin origin, String texturePath) throws ApiException {
        return createMesh(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).name(name).origin(origin).texturePath(texturePath).build());
    }

    /**
     * Create a mesh object in the 2d scene.
     *
     * @param options Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @return Create a mesh object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh(Mesh2dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Mesh2d) createValueClient("Mesh2d", api.createMesh(new Mesh2dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a group node in the 2d scene.
     *
     * @return Create a group node in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createNode() throws ApiException {
        return createNode(Node2dCreateOptions.builder().build());
    }

    /**
     * Create a group node in the 2d scene.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @return Create a group node in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createNode(OsbLayer layer) throws ApiException {
        return createNode(Node2dCreateOptions.builder().layer(layer).build());
    }

    /**
     * Create a group node in the 2d scene.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @return Create a group node in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createNode(OsbLayer layer, String name) throws ApiException {
        return createNode(Node2dCreateOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create a group node in the 2d scene.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @return Create a group node in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Node2d createNode(Node2dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node2d) createValueClient("Node2d", api.createNode(new Node2dCreateRequest()
            .layer(options.layer)
            .layerHandle(null)
            .name(options.name)));
    }

    /**
     * Create a sprite object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     *
     * @return Create a sprite object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite(String texturePath) throws ApiException {
        return createSprite(Sprite2dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a sprite object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @return Create a sprite object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite(String texturePath, Boolean additive) throws ApiException {
        return createSprite(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).build());
    }

    /**
     * Create a sprite object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @return Create a sprite object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite(String texturePath, Boolean additive, Double frameDelay) throws ApiException {
        return createSprite(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).build());
    }

    /**
     * Create a sprite object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @return Create a sprite object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite(String texturePath, Boolean additive, Double frameDelay, Integer frames) throws ApiException {
        return createSprite(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).build());
    }

    /**
     * Create a sprite object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @return Create a sprite object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType) throws ApiException {
        return createSprite(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).build());
    }

    /**
     * Create a sprite object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @return Create a sprite object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name) throws ApiException {
        return createSprite(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).build());
    }

    /**
     * Create a sprite object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 2D anchor origin.
     *
     * @return Create a sprite object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name, OsbOrigin origin) throws ApiException {
        return createSprite(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).origin(origin).build());
    }

    /**
     * Create a sprite object in the 2d scene.
     *
     * @param options Create a 2D sprite node value.
     *
     * @return Create a sprite object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite(Sprite2dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Sprite2d) createValueClient("Sprite2d", api.createSprite(new Sprite2dCreateRequest()
            .additive(options.additive)
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .loopType(options.loopType)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a triangle object in the 2d scene.
     *
     * @param texturePath The triangle texture path.
     *
     * @return Create a triangle object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle(String texturePath) throws ApiException {
        return createTriangle(Triangle2dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a triangle object in the 2d scene.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create a triangle object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createTriangle(Triangle2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a triangle object in the 2d scene.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     *
     * @return Create a triangle object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle(String texturePath, List<Double> bitmapSize, OsbOrigin origin) throws ApiException {
        return createTriangle(Triangle2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a triangle object in the 2d scene.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     * @param name An optional triangle node name for generator lookups.
     *
     * @return Create a triangle object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle(String texturePath, List<Double> bitmapSize, OsbOrigin origin, String name) throws ApiException {
        return createTriangle(Triangle2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).name(name).build());
    }

    /**
     * Create a triangle object in the 2d scene.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @return Create a triangle object in the 2d scene.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle(Triangle2dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Triangle2d) createValueClient("Triangle2d", api.createTriangle(new Triangle2dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Find an animation node in the 2d scene by index or name.
     *
     * @return Find an animation node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d getAnimation() throws ApiException {
        return getAnimation(RuntimeObjectLookupOptions.builder().build());
    }

    /**
     * Find an animation node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @return Find an animation node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d getAnimation(Integer index) throws ApiException {
        return getAnimation(RuntimeObjectLookupOptions.builder().index(index).build());
    }

    /**
     * Find an animation node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @return Find an animation node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d getAnimation(Integer index, String name) throws ApiException {
        return getAnimation(RuntimeObjectLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find an animation node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @return Find an animation node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d getAnimation(RuntimeObjectLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Animation2d) createValueClient("Animation2d", api.getAnimation(new RuntimeObjectLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .scene3d(null)));
    }

    /**
     * Find a camera attached to the 2d scene by index or name.
     *
     * @return Find a camera attached to the 2d scene by index or name.
     */
    public Object getCamera() throws ApiException {
        return getCamera(SceneCameraLookupOptions.builder().build());
    }

    /**
     * Find a camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @return Find a camera attached to the 2d scene by index or name.
     */
    public Object getCamera(Integer index) throws ApiException {
        return getCamera(SceneCameraLookupOptions.builder().index(index).build());
    }

    /**
     * Find a camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param name The camera name to look up.
     *
     * @return Find a camera attached to the 2d scene by index or name.
     */
    public Object getCamera(Integer index, String name) throws ApiException {
        return getCamera(SceneCameraLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @return Find a camera attached to the 2d scene by index or name.
     */
    public Object getCamera(SceneCameraLookupOptions options) throws ApiException {
        return cameraValueClient(api.getCamera(new SceneCameraLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .scene3d(null)));
    }

    /**
     * Find a 2D camera attached to the 2d scene by index or name.
     *
     * @return Find a 2D camera attached to the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d getCamera2d() throws ApiException {
        return getCamera2d(SceneCameraLookupOptions.builder().build());
    }

    /**
     * Find a 2D camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @return Find a 2D camera attached to the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d getCamera2d(Integer index) throws ApiException {
        return getCamera2d(SceneCameraLookupOptions.builder().index(index).build());
    }

    /**
     * Find a 2D camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param name The camera name to look up.
     *
     * @return Find a 2D camera attached to the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d getCamera2d(Integer index, String name) throws ApiException {
        return getCamera2d(SceneCameraLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a 2D camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @return Find a 2D camera attached to the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d getCamera2d(SceneCameraLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Camera2d) createValueClient("Camera2d", api.getCamera2d(new SceneCameraLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .scene3d(null)));
    }

    /**
     * Find a 3D camera attached to the 2d scene by index or name.
     *
     * @return Find a 3D camera attached to the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d getCamera3d() throws ApiException {
        return getCamera3d(SceneCameraLookupOptions.builder().build());
    }

    /**
     * Find a 3D camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @return Find a 3D camera attached to the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d getCamera3d(Integer index) throws ApiException {
        return getCamera3d(SceneCameraLookupOptions.builder().index(index).build());
    }

    /**
     * Find a 3D camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param name The camera name to look up.
     *
     * @return Find a 3D camera attached to the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d getCamera3d(Integer index, String name) throws ApiException {
        return getCamera3d(SceneCameraLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a 3D camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @return Find a 3D camera attached to the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d getCamera3d(SceneCameraLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Camera3d) createValueClient("Camera3d", api.getCamera3d(new SceneCameraLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .scene3d(null)));
    }

    /**
     * Find a line node in the 2d scene by index or name.
     *
     * @return Find a line node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line2d getLine() throws ApiException {
        return getLine(RuntimeObjectLookupOptions.builder().build());
    }

    /**
     * Find a line node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @return Find a line node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line2d getLine(Integer index) throws ApiException {
        return getLine(RuntimeObjectLookupOptions.builder().index(index).build());
    }

    /**
     * Find a line node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @return Find a line node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line2d getLine(Integer index, String name) throws ApiException {
        return getLine(RuntimeObjectLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a line node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @return Find a line node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line2d getLine(RuntimeObjectLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line2d) createValueClient("Line2d", api.getLine(new RuntimeObjectLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .scene3d(null)));
    }

    /**
     * Find a mesh node in the 2d scene by index or name.
     *
     * @return Find a mesh node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d getMesh() throws ApiException {
        return getMesh(RuntimeObjectLookupOptions.builder().build());
    }

    /**
     * Find a mesh node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @return Find a mesh node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d getMesh(Integer index) throws ApiException {
        return getMesh(RuntimeObjectLookupOptions.builder().index(index).build());
    }

    /**
     * Find a mesh node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @return Find a mesh node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d getMesh(Integer index, String name) throws ApiException {
        return getMesh(RuntimeObjectLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a mesh node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @return Find a mesh node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d getMesh(RuntimeObjectLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Mesh2d) createValueClient("Mesh2d", api.getMesh(new RuntimeObjectLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .scene3d(null)));
    }

    /**
     * Find a node in the 2d scene by index or name.
     *
     * @return Find a node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Node2d getNode() throws ApiException {
        return getNode(RuntimeObjectLookupOptions.builder().build());
    }

    /**
     * Find a node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @return Find a node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Node2d getNode(Integer index) throws ApiException {
        return getNode(RuntimeObjectLookupOptions.builder().index(index).build());
    }

    /**
     * Find a node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @return Find a node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Node2d getNode(Integer index, String name) throws ApiException {
        return getNode(RuntimeObjectLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @return Find a node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Node2d getNode(RuntimeObjectLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node2d) createValueClient("Node2d", api.getNode(new RuntimeObjectLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .scene3d(null)));
    }

    /**
     * Find a sprite node in the 2d scene by index or name.
     *
     * @return Find a sprite node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d getSprite() throws ApiException {
        return getSprite(RuntimeObjectLookupOptions.builder().build());
    }

    /**
     * Find a sprite node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @return Find a sprite node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d getSprite(Integer index) throws ApiException {
        return getSprite(RuntimeObjectLookupOptions.builder().index(index).build());
    }

    /**
     * Find a sprite node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @return Find a sprite node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d getSprite(Integer index, String name) throws ApiException {
        return getSprite(RuntimeObjectLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a sprite node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @return Find a sprite node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d getSprite(RuntimeObjectLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Sprite2d) createValueClient("Sprite2d", api.getSprite(new RuntimeObjectLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .scene3d(null)));
    }

    /**
     * Find a triangle node in the 2d scene by index or name.
     *
     * @return Find a triangle node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d getTriangle() throws ApiException {
        return getTriangle(RuntimeObjectLookupOptions.builder().build());
    }

    /**
     * Find a triangle node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @return Find a triangle node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d getTriangle(Integer index) throws ApiException {
        return getTriangle(RuntimeObjectLookupOptions.builder().index(index).build());
    }

    /**
     * Find a triangle node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @return Find a triangle node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d getTriangle(Integer index, String name) throws ApiException {
        return getTriangle(RuntimeObjectLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a triangle node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @return Find a triangle node in the 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d getTriangle(RuntimeObjectLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Triangle2d) createValueClient("Triangle2d", api.getTriangle(new RuntimeObjectLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .scene3d(null)));
    }

    /**
     * Return the 2d scene's identity, root, timeline and bake information.
     *
     * @return Return the 2d scene's identity, root, timeline and bake information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo info() throws ApiException {
        return api.info(new Scene2dRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value)));
    }

    /**
     * Sample the 2d scene's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d scene's opacity at a time.
     */
    public double opacityAt(Double time) throws ApiException {
        return opacityAt(Scene2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d scene's opacity at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @return Sample the 2d scene's opacity at a time.
     */
    public double opacityAt(Scene2dStateOptions options) throws ApiException {
        return api.opacityAt(new Scene2dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2d scene's position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d scene's position at a time.
     */
    public moe.tochi.osbtk.model.Vector2 positionAt(Double time) throws ApiException {
        return positionAt(Scene2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d scene's position at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @return Sample the 2d scene's position at a time.
     */
    public moe.tochi.osbtk.model.Vector2 positionAt(Scene2dStateOptions options) throws ApiException {
        return api.positionAt(new Scene2dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2d scene's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d scene's rotation at a time.
     */
    public double rotationAt(Double time) throws ApiException {
        return rotationAt(Scene2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d scene's rotation at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @return Sample the 2d scene's rotation at a time.
     */
    public double rotationAt(Scene2dStateOptions options) throws ApiException {
        return api.rotationAt(new Scene2dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2d scene's scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d scene's scale at a time.
     */
    public moe.tochi.osbtk.model.Vector2 scaleAt(Double time) throws ApiException {
        return scaleAt(Scene2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d scene's scale at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @return Sample the 2d scene's scale at a time.
     */
    public moe.tochi.osbtk.model.Vector2 scaleAt(Scene2dStateOptions options) throws ApiException {
        return api.scaleAt(new Scene2dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState() throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).start(start).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start, String texturePath) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).start(start).texturePath(texturePath).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     * @param thickness The line thickness channel.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start, String texturePath, Channel2d thickness) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).start(start).texturePath(texturePath).thickness(thickness).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     * @param thickness The line thickness channel.
     * @param vertices The mesh vertices.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start, String texturePath, Channel2d thickness, List<Vector2> vertices) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).start(start).texturePath(texturePath).thickness(thickness).vertices(vertices).build());
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @return Update the 2d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene2dInfo setInitialState(Object2dConfigureOptions options) throws ApiException {
        return api.setInitialState(new Object2dConfigureRequest()
            .additive(options.additive)
            .anchor(options.anchor)
            .bitmapSize(options.bitmapSize)
            .color(options.color)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .end(options.end)
            .exclude(options.exclude)
            .faces(options.faces)
            .flipH(options.flipH)
            .flipV(options.flipV)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .materials(options.materials)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .opacity(options.opacity)
            .origin(options.origin)
            .points(options.points)
            .position(options.position)
            .rotation(options.rotation)
            .scale(options.scale)
            .start(options.start)
            .texturePath(options.texturePath)
            .thickness(options.thickness)
            .vertices(options.vertices));
    }

    /**
     * Sample the 2d scene's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d scene's state at a time.
     */
    public moe.tochi.osbtk.model.Scene2dState stateAt(Double time) throws ApiException {
        return stateAt(Scene2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d scene's state at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @return Sample the 2d scene's state at a time.
     */
    public moe.tochi.osbtk.model.Scene2dState stateAt(Scene2dStateOptions options) throws ApiException {
        return api.stateAt(new Scene2dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .time(options.time));
    }

    /**
     * Sample the 2d scene's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d scene's world color at a time.
     */
    public moe.tochi.osbtk.model.Color4 worldColorAt(Double time) throws ApiException {
        return worldColorAt(Scene2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d scene's world color at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @return Sample the 2d scene's world color at a time.
     */
    public moe.tochi.osbtk.model.Color4 worldColorAt(Scene2dStateOptions options) throws ApiException {
        return api.worldColorAt(new Scene2dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2d scene's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d scene's world opacity at a time.
     */
    public double worldOpacityAt(Double time) throws ApiException {
        return worldOpacityAt(Scene2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d scene's world opacity at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @return Sample the 2d scene's world opacity at a time.
     */
    public double worldOpacityAt(Scene2dStateOptions options) throws ApiException {
        return api.worldOpacityAt(new Scene2dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2d scene's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d scene's world position at a time.
     */
    public moe.tochi.osbtk.model.Vector2 worldPositionAt(Double time) throws ApiException {
        return worldPositionAt(Scene2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d scene's world position at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @return Sample the 2d scene's world position at a time.
     */
    public moe.tochi.osbtk.model.Vector2 worldPositionAt(Scene2dStateOptions options) throws ApiException {
        return api.worldPositionAt(new Scene2dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2d scene's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d scene's world rotation at a time.
     */
    public double worldRotationAt(Double time) throws ApiException {
        return worldRotationAt(Scene2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d scene's world rotation at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @return Sample the 2d scene's world rotation at a time.
     */
    public double worldRotationAt(Scene2dStateOptions options) throws ApiException {
        return api.worldRotationAt(new Scene2dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2d scene's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d scene's world scale at a time.
     */
    public moe.tochi.osbtk.model.Vector2 worldScaleAt(Double time) throws ApiException {
        return worldScaleAt(Scene2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d scene's world scale at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @return Sample the 2d scene's world scale at a time.
     */
    public moe.tochi.osbtk.model.Vector2 worldScaleAt(Scene2dStateOptions options) throws ApiException {
        return api.worldScaleAt(new Scene2dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene2d.class, this.value))
            .time(options.time)).getValue();
    }
}
