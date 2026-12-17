package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Scene3dAPI;
import moe.tochi.osbtk.model.Camera3dKind;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.Line3dCreateRequest;
import moe.tochi.osbtk.model.Mesh3dCreateRequest;
import moe.tochi.osbtk.model.MeshFace;
import moe.tochi.osbtk.model.Node3dCreateRequest;
import moe.tochi.osbtk.model.Object3dConfigureRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.RuntimeObjectLookupRequest;
import moe.tochi.osbtk.model.Scene3dAddTimelineRequest;
import moe.tochi.osbtk.model.Scene3dInfo;
import moe.tochi.osbtk.model.Scene3dRequest;
import moe.tochi.osbtk.model.Scene3dState;
import moe.tochi.osbtk.model.Scene3dStateRequest;
import moe.tochi.osbtk.model.SceneCamera3dCreateRequest;
import moe.tochi.osbtk.model.SceneCameraCreateRequest;
import moe.tochi.osbtk.model.SceneCameraLookupRequest;
import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.Sprite3dCreateRequest;
import moe.tochi.osbtk.model.TimelineContext;
import moe.tochi.osbtk.model.Triangle3dCreateRequest;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import moe.tochi.osbtk.client.Line3dCreateOptions;
import moe.tochi.osbtk.client.Mesh3dCreateOptions;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.Object3dConfigureOptions;
import moe.tochi.osbtk.client.RuntimeObjectLookupOptions;
import moe.tochi.osbtk.client.Scene3dAddTimelineOptions;
import moe.tochi.osbtk.client.Scene3dStateOptions;
import moe.tochi.osbtk.client.SceneCamera3dCreateOptions;
import moe.tochi.osbtk.client.SceneCameraCreateOptions;
import moe.tochi.osbtk.client.SceneCameraLookupOptions;
import moe.tochi.osbtk.client.Sprite3dCreateOptions;
import moe.tochi.osbtk.client.Triangle3dCreateOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Scene3d` base client.
 */
public abstract class Scene3d extends Object3d implements AutoCloseable {
    private final Scene3dAPI api;

    /**
     * Creates a Scene3d base client.
     *
     * @param configuration the client configuration
     * @param api the Scene3d API
     * @param value the bound runtime value model
     */
    protected Scene3d(ApiClient configuration, Scene3dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.Object3dAPI(configuration), value);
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
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param timeline The timeline to add.
     *
     * @return The scene with the timeline added
     */
    public moe.tochi.osbtk.client.runtime.Scene3d addTimeline(TimelineContext timeline) throws ApiException {
        return addTimeline(Scene3dAddTimelineOptions.builder().timeline(timeline).build());
    }

    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param options Wire request for `Scene3d.addTimeline` with its payload fields.
     *
     * @return The scene with the timeline added
     */
    public moe.tochi.osbtk.client.runtime.Scene3d addTimeline(Scene3dAddTimelineOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Scene3d) createValueClient("Scene3d", api.addTimeline(new Scene3dAddTimelineRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))
            .timeline(options.timeline)));
    }

    /**
     * Sample the 3d scene's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d scene's color at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorAt(Double time) throws ApiException {
        return colorAt(Scene3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d scene's color at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @return Sample the 3d scene's color at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorAt(Scene3dStateOptions options) throws ApiException {
        return api.colorAt(new Scene3dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Configure the 3d scene's state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @return Configure the 3d scene's state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo configure(Object3dConfigureOptions options) throws ApiException {
        return api.configure(new Object3dConfigureRequest()
            .additive(options.additive)
            .bitmapSize(options.bitmapSize)
            .color(options.color)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dimensions(options.dimensions)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .end(options.end)
            .exclude(options.exclude)
            .faces(options.faces)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .materials(options.materials)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .opacity(options.opacity)
            .orientation(options.orientation)
            .origin(options.origin)
            .pivot(options.pivot)
            .points(options.points)
            .position(options.position)
            .rotation(options.rotation)
            .rotationX(options.rotationX)
            .rotationY(options.rotationY)
            .rotationZ(options.rotationZ)
            .scale(options.scale)
            .start(options.start)
            .texturePath(options.texturePath)
            .thickness(options.thickness)
            .vertices(options.vertices)
            .zDepth(options.zDepth));
    }

    /**
     * Create an animation object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     *
     * @return Create an animation object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation(String texturePath) throws ApiException {
        return createAnimation(Sprite3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create an animation object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @return Create an animation object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation(String texturePath, Boolean additive) throws ApiException {
        return createAnimation(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).build());
    }

    /**
     * Create an animation object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @return Create an animation object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation(String texturePath, Boolean additive, Double frameDelay) throws ApiException {
        return createAnimation(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).build());
    }

    /**
     * Create an animation object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @return Create an animation object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation(String texturePath, Boolean additive, Double frameDelay, Integer frames) throws ApiException {
        return createAnimation(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).build());
    }

    /**
     * Create an animation object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @return Create an animation object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType) throws ApiException {
        return createAnimation(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).build());
    }

    /**
     * Create an animation object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @return Create an animation object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name) throws ApiException {
        return createAnimation(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).build());
    }

    /**
     * Create an animation object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 3D anchor origin id (`0..8`).
     *
     * @return Create an animation object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name, Integer origin) throws ApiException {
        return createAnimation(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).origin(origin).build());
    }

    /**
     * Create an animation object in the 3d scene.
     *
     * @param options Create a 3D sprite node value.
     *
     * @return Create an animation object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation(Sprite3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Animation3d) createValueClient("Animation3d", api.createAnimation(new Sprite3dCreateRequest()
            .additive(options.additive)
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .loopType(options.loopType)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @return Create a 2D camera value for the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d createCamera2d() throws ApiException {
        return createCamera2d(SceneCameraCreateOptions.builder().build());
    }

    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     *
     * @return Create a 2D camera value for the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d createCamera2d(Long index) throws ApiException {
        return createCamera2d(SceneCameraCreateOptions.builder().index(index).build());
    }

    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     * @param name An optional camera name.
     *
     * @return Create a 2D camera value for the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d createCamera2d(Long index, String name) throws ApiException {
        return createCamera2d(SceneCameraCreateOptions.builder().index(index).name(name).build());
    }

    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param options A 2D scene camera factory request.
     *
     * @return Create a 2D camera value for the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d createCamera2d(SceneCameraCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Camera2d) createValueClient("Camera2d", api.createCamera2d(new SceneCameraCreateRequest()
            .index(options.index)
            .name(options.name)));
    }

    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @return Create a 3D camera value for the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d() throws ApiException {
        return createCamera3d(SceneCamera3dCreateOptions.builder().build());
    }

    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     *
     * @return Create a 3D camera value for the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d(Long index) throws ApiException {
        return createCamera3d(SceneCamera3dCreateOptions.builder().index(index).build());
    }

    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     * @param kind The 3D projection kind.
     *
     * @return Create a 3D camera value for the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d(Long index, Camera3dKind kind) throws ApiException {
        return createCamera3d(SceneCamera3dCreateOptions.builder().index(index).kind(kind).build());
    }

    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     * @param kind The 3D projection kind.
     * @param name An optional camera name.
     *
     * @return Create a 3D camera value for the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d(Long index, Camera3dKind kind, String name) throws ApiException {
        return createCamera3d(SceneCamera3dCreateOptions.builder().index(index).kind(kind).name(name).build());
    }

    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param options A 3D scene camera factory request.
     *
     * @return Create a 3D camera value for the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d(SceneCamera3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Camera3d) createValueClient("Camera3d", api.createCamera3d(new SceneCamera3dCreateRequest()
            .index(options.index)
            .kind(options.kind)
            .name(options.name)));
    }

    /**
     * Create a line object in the 3d scene.
     *
     * @param texturePath The line texture path.
     *
     * @return Create a line object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine(String texturePath) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a line object in the 3d scene.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create a line object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a line object in the 3d scene.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     *
     * @return Create a line object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine(String texturePath, List<Double> bitmapSize, String name) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).name(name).build());
    }

    /**
     * Create a line object in the 3d scene.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @return Create a line object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine(String texturePath, List<Double> bitmapSize, String name, Integer origin) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).name(name).origin(origin).build());
    }

    /**
     * Create a line object in the 3d scene.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @return Create a line object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine(Line3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line3d) createValueClient("Line3d", api.createLine(new Line3dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a mesh object in the 3d scene.
     *
     * @return Create a mesh object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d createMesh() throws ApiException {
        return createMesh(Mesh3dCreateOptions.builder().build());
    }

    /**
     * Create a mesh object in the 3d scene.
     *
     * @param name A label for debugging.
     *
     * @return Create a mesh object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d createMesh(String name) throws ApiException {
        return createMesh(Mesh3dCreateOptions.builder().name(name).build());
    }

    /**
     * Create a mesh object in the 3d scene.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @return Create a mesh object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d createMesh(Mesh3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Mesh3d) createValueClient("Mesh3d", api.createMesh(new Mesh3dCreateRequest()
            .name(options.name)));
    }

    /**
     * Create a group node in the 3d scene.
     *
     * @return Create a group node in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createNode() throws ApiException {
        return createNode(Node3dCreateOptions.builder().build());
    }

    /**
     * Create a group node in the 3d scene.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @return Create a group node in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createNode(OsbLayer layer) throws ApiException {
        return createNode(Node3dCreateOptions.builder().layer(layer).build());
    }

    /**
     * Create a group node in the 3d scene.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @return Create a group node in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createNode(OsbLayer layer, String name) throws ApiException {
        return createNode(Node3dCreateOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create a group node in the 3d scene.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @return Create a group node in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Node3d createNode(Node3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node3d) createValueClient("Node3d", api.createNode(new Node3dCreateRequest()
            .layer(options.layer)
            .layerHandle(null)
            .name(options.name)));
    }

    /**
     * Create a sprite object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     *
     * @return Create a sprite object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite(String texturePath) throws ApiException {
        return createSprite(Sprite3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a sprite object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @return Create a sprite object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite(String texturePath, Boolean additive) throws ApiException {
        return createSprite(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).build());
    }

    /**
     * Create a sprite object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @return Create a sprite object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite(String texturePath, Boolean additive, Double frameDelay) throws ApiException {
        return createSprite(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).build());
    }

    /**
     * Create a sprite object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @return Create a sprite object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite(String texturePath, Boolean additive, Double frameDelay, Integer frames) throws ApiException {
        return createSprite(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).build());
    }

    /**
     * Create a sprite object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @return Create a sprite object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType) throws ApiException {
        return createSprite(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).build());
    }

    /**
     * Create a sprite object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @return Create a sprite object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name) throws ApiException {
        return createSprite(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).build());
    }

    /**
     * Create a sprite object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 3D anchor origin id (`0..8`).
     *
     * @return Create a sprite object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name, Integer origin) throws ApiException {
        return createSprite(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).origin(origin).build());
    }

    /**
     * Create a sprite object in the 3d scene.
     *
     * @param options Create a 3D sprite node value.
     *
     * @return Create a sprite object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite(Sprite3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Sprite3d) createValueClient("Sprite3d", api.createSprite(new Sprite3dCreateRequest()
            .additive(options.additive)
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .loopType(options.loopType)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a triangle object in the 3d scene.
     *
     * @param texturePath The triangle texture path.
     *
     * @return Create a triangle object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle(String texturePath) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a triangle object in the 3d scene.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create a triangle object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a triangle object in the 3d scene.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     *
     * @return Create a triangle object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle(String texturePath, List<Double> bitmapSize, String name) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).name(name).build());
    }

    /**
     * Create a triangle object in the 3d scene.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @return Create a triangle object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle(String texturePath, List<Double> bitmapSize, String name, Integer origin) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).name(name).origin(origin).build());
    }

    /**
     * Create a triangle object in the 3d scene.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @return Create a triangle object in the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle(Triangle3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Triangle3d) createValueClient("Triangle3d", api.createTriangle(new Triangle3dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Find an animation node in the 3d scene by index or name.
     *
     * @return Find an animation node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d getAnimation() throws ApiException {
        return getAnimation(RuntimeObjectLookupOptions.builder().build());
    }

    /**
     * Find an animation node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @return Find an animation node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d getAnimation(Integer index) throws ApiException {
        return getAnimation(RuntimeObjectLookupOptions.builder().index(index).build());
    }

    /**
     * Find an animation node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @return Find an animation node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d getAnimation(Integer index, String name) throws ApiException {
        return getAnimation(RuntimeObjectLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find an animation node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @return Find an animation node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d getAnimation(RuntimeObjectLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Animation3d) createValueClient("Animation3d", api.getAnimation(new RuntimeObjectLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(null)
            .scene3d(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))));
    }

    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @return Find a camera attached to the 3d scene by index or name.
     */
    public Object getCamera() throws ApiException {
        return getCamera(SceneCameraLookupOptions.builder().build());
    }

    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @return Find a camera attached to the 3d scene by index or name.
     */
    public Object getCamera(Integer index) throws ApiException {
        return getCamera(SceneCameraLookupOptions.builder().index(index).build());
    }

    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param name The camera name to look up.
     *
     * @return Find a camera attached to the 3d scene by index or name.
     */
    public Object getCamera(Integer index, String name) throws ApiException {
        return getCamera(SceneCameraLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @return Find a camera attached to the 3d scene by index or name.
     */
    public Object getCamera(SceneCameraLookupOptions options) throws ApiException {
        return cameraValueClient(api.getCamera(new SceneCameraLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(null)
            .scene3d(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))));
    }

    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @return Find a 2D camera attached to the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d getCamera2d() throws ApiException {
        return getCamera2d(SceneCameraLookupOptions.builder().build());
    }

    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @return Find a 2D camera attached to the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d getCamera2d(Integer index) throws ApiException {
        return getCamera2d(SceneCameraLookupOptions.builder().index(index).build());
    }

    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param name The camera name to look up.
     *
     * @return Find a 2D camera attached to the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d getCamera2d(Integer index, String name) throws ApiException {
        return getCamera2d(SceneCameraLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @return Find a 2D camera attached to the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d getCamera2d(SceneCameraLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Camera2d) createValueClient("Camera2d", api.getCamera2d(new SceneCameraLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(null)
            .scene3d(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))));
    }

    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @return Find a 3D camera attached to the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d getCamera3d() throws ApiException {
        return getCamera3d(SceneCameraLookupOptions.builder().build());
    }

    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @return Find a 3D camera attached to the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d getCamera3d(Integer index) throws ApiException {
        return getCamera3d(SceneCameraLookupOptions.builder().index(index).build());
    }

    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param name The camera name to look up.
     *
     * @return Find a 3D camera attached to the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d getCamera3d(Integer index, String name) throws ApiException {
        return getCamera3d(SceneCameraLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @return Find a 3D camera attached to the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d getCamera3d(SceneCameraLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Camera3d) createValueClient("Camera3d", api.getCamera3d(new SceneCameraLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(null)
            .scene3d(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))));
    }

    /**
     * Find a line node in the 3d scene by index or name.
     *
     * @return Find a line node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line3d getLine() throws ApiException {
        return getLine(RuntimeObjectLookupOptions.builder().build());
    }

    /**
     * Find a line node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @return Find a line node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line3d getLine(Integer index) throws ApiException {
        return getLine(RuntimeObjectLookupOptions.builder().index(index).build());
    }

    /**
     * Find a line node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @return Find a line node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line3d getLine(Integer index, String name) throws ApiException {
        return getLine(RuntimeObjectLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a line node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @return Find a line node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line3d getLine(RuntimeObjectLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line3d) createValueClient("Line3d", api.getLine(new RuntimeObjectLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(null)
            .scene3d(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))));
    }

    /**
     * Find a mesh node in the 3d scene by index or name.
     *
     * @return Find a mesh node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d getMesh() throws ApiException {
        return getMesh(RuntimeObjectLookupOptions.builder().build());
    }

    /**
     * Find a mesh node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @return Find a mesh node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d getMesh(Integer index) throws ApiException {
        return getMesh(RuntimeObjectLookupOptions.builder().index(index).build());
    }

    /**
     * Find a mesh node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @return Find a mesh node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d getMesh(Integer index, String name) throws ApiException {
        return getMesh(RuntimeObjectLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a mesh node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @return Find a mesh node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d getMesh(RuntimeObjectLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Mesh3d) createValueClient("Mesh3d", api.getMesh(new RuntimeObjectLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(null)
            .scene3d(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))));
    }

    /**
     * Find a node in the 3d scene by index or name.
     *
     * @return Find a node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Node3d getNode() throws ApiException {
        return getNode(RuntimeObjectLookupOptions.builder().build());
    }

    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @return Find a node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Node3d getNode(Integer index) throws ApiException {
        return getNode(RuntimeObjectLookupOptions.builder().index(index).build());
    }

    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @return Find a node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Node3d getNode(Integer index, String name) throws ApiException {
        return getNode(RuntimeObjectLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @return Find a node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Node3d getNode(RuntimeObjectLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node3d) createValueClient("Node3d", api.getNode(new RuntimeObjectLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(null)
            .scene3d(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))));
    }

    /**
     * Find a sprite node in the 3d scene by index or name.
     *
     * @return Find a sprite node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d getSprite() throws ApiException {
        return getSprite(RuntimeObjectLookupOptions.builder().build());
    }

    /**
     * Find a sprite node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @return Find a sprite node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d getSprite(Integer index) throws ApiException {
        return getSprite(RuntimeObjectLookupOptions.builder().index(index).build());
    }

    /**
     * Find a sprite node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @return Find a sprite node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d getSprite(Integer index, String name) throws ApiException {
        return getSprite(RuntimeObjectLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a sprite node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @return Find a sprite node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d getSprite(RuntimeObjectLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Sprite3d) createValueClient("Sprite3d", api.getSprite(new RuntimeObjectLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(null)
            .scene3d(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))));
    }

    /**
     * Find a triangle node in the 3d scene by index or name.
     *
     * @return Find a triangle node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d getTriangle() throws ApiException {
        return getTriangle(RuntimeObjectLookupOptions.builder().build());
    }

    /**
     * Find a triangle node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @return Find a triangle node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d getTriangle(Integer index) throws ApiException {
        return getTriangle(RuntimeObjectLookupOptions.builder().index(index).build());
    }

    /**
     * Find a triangle node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @return Find a triangle node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d getTriangle(Integer index, String name) throws ApiException {
        return getTriangle(RuntimeObjectLookupOptions.builder().index(index).name(name).build());
    }

    /**
     * Find a triangle node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @return Find a triangle node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d getTriangle(RuntimeObjectLookupOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Triangle3d) createValueClient("Triangle3d", api.getTriangle(new RuntimeObjectLookupRequest()
            .index(options.index)
            .name(options.name)
            .scene(null)
            .scene3d(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))));
    }

    /**
     * Return the 3d scene's identity, root, timeline and bake information.
     *
     * @return Return the 3d scene's identity, root, timeline and bake information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo info() throws ApiException {
        return api.info(new Scene3dRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value)));
    }

    /**
     * Sample the 3d scene's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d scene's opacity at a time.
     */
    public double opacityAt(Double time) throws ApiException {
        return opacityAt(Scene3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d scene's opacity at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @return Sample the 3d scene's opacity at a time.
     */
    public double opacityAt(Scene3dStateOptions options) throws ApiException {
        return api.opacityAt(new Scene3dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d scene's position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d scene's position at a time.
     */
    public moe.tochi.osbtk.model.Vector3 positionAt(Double time) throws ApiException {
        return positionAt(Scene3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d scene's position at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @return Sample the 3d scene's position at a time.
     */
    public moe.tochi.osbtk.model.Vector3 positionAt(Scene3dStateOptions options) throws ApiException {
        return api.positionAt(new Scene3dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d scene's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d scene's rotation at a time.
     */
    public double rotationAt(Double time) throws ApiException {
        return rotationAt(Scene3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d scene's rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @return Sample the 3d scene's rotation at a time.
     */
    public double rotationAt(Scene3dStateOptions options) throws ApiException {
        return api.rotationAt(new Scene3dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d scene's scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d scene's scale at a time.
     */
    public moe.tochi.osbtk.model.Vector3 scaleAt(Double time) throws ApiException {
        return scaleAt(Scene3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d scene's scale at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @return Sample the 3d scene's scale at a time.
     */
    public moe.tochi.osbtk.model.Vector3 scaleAt(Scene3dStateOptions options) throws ApiException {
        return api.scaleAt(new Scene3dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState() throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).thickness(thickness).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     * @param vertices The mesh vertices.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness, List<Vector3> vertices) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).thickness(thickness).vertices(vertices).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     * @param vertices The mesh vertices.
     * @param zDepth The painter's-algorithm depth.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness, List<Vector3> vertices, Double zDepth) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).thickness(thickness).vertices(vertices).zDepth(zDepth).build());
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @return Update the 3d scene's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Scene3dInfo setInitialState(Object3dConfigureOptions options) throws ApiException {
        return api.setInitialState(new Object3dConfigureRequest()
            .additive(options.additive)
            .bitmapSize(options.bitmapSize)
            .color(options.color)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dimensions(options.dimensions)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .end(options.end)
            .exclude(options.exclude)
            .faces(options.faces)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .materials(options.materials)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .opacity(options.opacity)
            .orientation(options.orientation)
            .origin(options.origin)
            .pivot(options.pivot)
            .points(options.points)
            .position(options.position)
            .rotation(options.rotation)
            .rotationX(options.rotationX)
            .rotationY(options.rotationY)
            .rotationZ(options.rotationZ)
            .scale(options.scale)
            .start(options.start)
            .texturePath(options.texturePath)
            .thickness(options.thickness)
            .vertices(options.vertices)
            .zDepth(options.zDepth));
    }

    /**
     * Sample the 3d scene's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d scene's state at a time.
     */
    public moe.tochi.osbtk.model.Scene3dState stateAt(Double time) throws ApiException {
        return stateAt(Scene3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d scene's state at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @return Sample the 3d scene's state at a time.
     */
    public moe.tochi.osbtk.model.Scene3dState stateAt(Scene3dStateOptions options) throws ApiException {
        return api.stateAt(new Scene3dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))
            .time(options.time));
    }

    /**
     * Sample the 3d scene's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d scene's world color at a time.
     */
    public moe.tochi.osbtk.model.Color4 worldColorAt(Double time) throws ApiException {
        return worldColorAt(Scene3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d scene's world color at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @return Sample the 3d scene's world color at a time.
     */
    public moe.tochi.osbtk.model.Color4 worldColorAt(Scene3dStateOptions options) throws ApiException {
        return api.worldColorAt(new Scene3dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d scene's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d scene's world opacity at a time.
     */
    public double worldOpacityAt(Double time) throws ApiException {
        return worldOpacityAt(Scene3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d scene's world opacity at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @return Sample the 3d scene's world opacity at a time.
     */
    public double worldOpacityAt(Scene3dStateOptions options) throws ApiException {
        return api.worldOpacityAt(new Scene3dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d scene's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d scene's world position at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldPositionAt(Double time) throws ApiException {
        return worldPositionAt(Scene3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d scene's world position at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @return Sample the 3d scene's world position at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldPositionAt(Scene3dStateOptions options) throws ApiException {
        return api.worldPositionAt(new Scene3dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d scene's world rotation at a time.
     */
    public double worldRotationAt(Double time) throws ApiException {
        return worldRotationAt(Scene3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @return Sample the 3d scene's world rotation at a time.
     */
    public double worldRotationAt(Scene3dStateOptions options) throws ApiException {
        return api.worldRotationAt(new Scene3dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d scene's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d scene's world scale at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldScaleAt(Double time) throws ApiException {
        return worldScaleAt(Scene3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d scene's world scale at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @return Sample the 3d scene's world scale at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldScaleAt(Scene3dStateOptions options) throws ApiException {
        return api.worldScaleAt(new Scene3dStateRequest()
            .scene(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value))
            .time(options.time)).getValue();
    }
}
