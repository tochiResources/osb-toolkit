package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Scene3dAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.Camera3dKind;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.Node3dCreateRequest;
import moe.tochi.osbtk.model.OcclusionOptions;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.RuntimeObjectLookupRequest;
import moe.tochi.osbtk.model.Scene3dAddTimelineRequest;
import moe.tochi.osbtk.model.Scene3dConfigureRequest;
import moe.tochi.osbtk.model.Scene3dInfo;
import moe.tochi.osbtk.model.Scene3dRequest;
import moe.tochi.osbtk.model.Scene3dState;
import moe.tochi.osbtk.model.Scene3dStateRequest;
import moe.tochi.osbtk.model.SceneCamera3dCreateRequest;
import moe.tochi.osbtk.model.SceneCameraCreateRequest;
import moe.tochi.osbtk.model.SceneCameraLookupRequest;
import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.TimelineContext;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.RuntimeObjectLookupOptions;
import moe.tochi.osbtk.client.Scene3dAddTimelineOptions;
import moe.tochi.osbtk.client.Scene3dConfigureOptions;
import moe.tochi.osbtk.client.Scene3dStateOptions;
import moe.tochi.osbtk.client.SceneCamera3dCreateOptions;
import moe.tochi.osbtk.client.SceneCameraCreateOptions;
import moe.tochi.osbtk.client.SceneCameraLookupOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Scene3d` base client.
 */
public abstract class Scene3d extends StoryboardObjectScene3d implements AutoCloseable {
    private final Scene3dAPI api;

    /**
     * Creates a Scene3d base client.
     *
     * @param configuration the client configuration
     * @param api the Scene3d API
     * @param value the bound runtime value model
     */
    protected Scene3d(ApiClient configuration, Scene3dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.StoryboardObjectScene3dAPI(configuration), value);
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
     * Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @param options Set a 3D scene's static configuration and return its information.
     *
     * @return Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    public moe.tochi.osbtk.model.Scene3dInfo configure(Scene3dConfigureOptions options) throws ApiException {
        return api.configure(new Scene3dConfigureRequest()
            .activeSpans(options.activeSpans)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .dofSprites(options.dofSprites)
            .effects(options.effects)
            .exclude(options.exclude)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .lodSprites(options.lodSprites)
            .name(options.name)
            .scene(bindValue(moe.tochi.osbtk.model.Scene3d.class, this.value)));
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create a 2D camera value for the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d createCamera2d(Long index, SceneCameraCreateOptions.Builder options) throws ApiException {
        return createCamera2d(options.index(index).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create a 3D camera value for the 3d scene.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d(Long index, SceneCamera3dCreateOptions.Builder options) throws ApiException {
        return createCamera3d(options.index(index).build());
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
            .name(options.name)
            .occlusion(options.occlusion)));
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Find a camera attached to the 3d scene by index or name.
     */
    public Object getCamera(Integer index, SceneCameraLookupOptions.Builder options) throws ApiException {
        return getCamera(options.index(index).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Find a 2D camera attached to the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera2d getCamera2d(Integer index, SceneCameraLookupOptions.Builder options) throws ApiException {
        return getCamera2d(options.index(index).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Find a 3D camera attached to the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Camera3d getCamera3d(Integer index, SceneCameraLookupOptions.Builder options) throws ApiException {
        return getCamera3d(options.index(index).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Find a node in the 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Node3d getNode(Integer index, RuntimeObjectLookupOptions.Builder options) throws ApiException {
        return getNode(options.index(index).build());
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
    public moe.tochi.osbtk.model.Vector3 rotationAt(Double time) throws ApiException {
        return rotationAt(Scene3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d scene's rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @return Sample the 3d scene's rotation at a time.
     */
    public moe.tochi.osbtk.model.Vector3 rotationAt(Scene3dStateOptions options) throws ApiException {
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
    public moe.tochi.osbtk.model.Vector3 worldRotationAt(Double time) throws ApiException {
        return worldRotationAt(Scene3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @return Sample the 3d scene's world rotation at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldRotationAt(Scene3dStateOptions options) throws ApiException {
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
