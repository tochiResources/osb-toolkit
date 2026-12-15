package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.Scene2dAPI;
import moe.tochi.osbtk.model.ActiveItemResult;
import moe.tochi.osbtk.model.Camera2dInput;
import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.Scene2dActiveCameraRequest;
import moe.tochi.osbtk.model.Scene2dAddCameraRequest;
import moe.tochi.osbtk.model.Scene2dAddChildRequest;
import moe.tochi.osbtk.model.Scene2dAddTimelineRequest;
import moe.tochi.osbtk.model.Scene2dCreateNodeRequest;
import moe.tochi.osbtk.model.Scene2dGenerateRequest;
import moe.tochi.osbtk.model.Scene2dInput;
import moe.tochi.osbtk.model.Scene2dTimeRangeRequest;
import moe.tochi.osbtk.model.Scene2dTimeRangeResult;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TimelineContextInput;
import moe.tochi.osbtk.client.Scene2dActiveCameraOptions;
import moe.tochi.osbtk.client.Scene2dAddCameraOptions;
import moe.tochi.osbtk.client.Scene2dAddChildOptions;
import moe.tochi.osbtk.client.Scene2dAddTimelineOptions;
import moe.tochi.osbtk.client.Scene2dCreateNodeOptions;
import moe.tochi.osbtk.client.Scene2dGenerateOptions;
import moe.tochi.osbtk.client.Scene2dTimeRangeOptions;
import java.util.List;

/**
 * The abstract OsbClient `Scene2d` base client.
 */
public abstract class Scene2d implements AutoCloseable {
    private final Scene2dAPI api;

    /**
     * Creates a Scene2d base client.
     *
     * @param api the Scene2d API
     */
    protected Scene2d(Scene2dAPI api) {
        this.api = api;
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
     * Select a 2D scene's active camera: the active-command camera with the largest index.
     *
     * @param scene The scene to inspect.
     *
     * @return The active 2D scene camera selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeCamera(Scene2dInput scene) throws ApiException {
        return activeCamera(Scene2dActiveCameraOptions.builder().scene(scene).build());
    }

    /**
     * Select a 2D scene's active camera: the active-command camera with the largest index.
     *
     * @param scene The scene to inspect.
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @return The active 2D scene camera selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeCamera(Scene2dInput scene, Double time) throws ApiException {
        return activeCamera(Scene2dActiveCameraOptions.builder().scene(scene).time(time).build());
    }

    /**
     * Select a 2D scene's active camera: the active-command camera with the largest index.
     *
     * @param options Wire request for `Scene2d.activeCamera` with its payload fields.
     *
     * @return The active 2D scene camera selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeCamera(Scene2dActiveCameraOptions options) throws ApiException {
        return api.activeCamera(new Scene2dActiveCameraRequest()
            .scene(options.scene)
            .time(options.time));
    }

    /**
     * Add a 2D camera node to a scene and return the updated scene.
     *
     * @param camera The camera to add.
     * @param scene The scene to update.
     *
     * @return The scene with the camera added
     */
    public moe.tochi.osbtk.model.Scene2dInput addCamera(Camera2dInput camera, Scene2dInput scene) throws ApiException {
        return addCamera(Scene2dAddCameraOptions.builder().camera(camera).scene(scene).build());
    }

    /**
     * Add a 2D camera node to a scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addCamera` with its payload fields.
     *
     * @return The scene with the camera added
     */
    public moe.tochi.osbtk.model.Scene2dInput addCamera(Scene2dAddCameraOptions options) throws ApiException {
        return api.addCamera(new Scene2dAddCameraRequest()
            .camera(options.camera)
            .scene(options.scene));
    }

    /**
     * Append a child node to a 2D scene and return the updated scene.
     *
     * @param child The node to append.
     * @param scene The scene to update.
     *
     * @return The updated scene
     */
    public moe.tochi.osbtk.model.Scene2dInput addChild(Node2dInput child, Scene2dInput scene) throws ApiException {
        return addChild(Scene2dAddChildOptions.builder().child(child).scene(scene).build());
    }

    /**
     * Append a child node to a 2D scene and return the updated scene.
     *
     * @param options A `Scene2d.addChild` request: append a node to a scene's root.
     *
     * @return The updated scene
     */
    public moe.tochi.osbtk.model.Scene2dInput addChild(Scene2dAddChildOptions options) throws ApiException {
        return api.addChild(new Scene2dAddChildRequest()
            .child(options.child)
            .scene(options.scene));
    }

    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param scene The scene to update.
     * @param timeline The timeline to add.
     *
     * @return The scene with the timeline added
     */
    public moe.tochi.osbtk.model.Scene2dInput addTimeline(Scene2dInput scene, TimelineContextInput timeline) throws ApiException {
        return addTimeline(Scene2dAddTimelineOptions.builder().scene(scene).timeline(timeline).build());
    }

    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addTimeline` with its payload fields.
     *
     * @return The scene with the timeline added
     */
    public moe.tochi.osbtk.model.Scene2dInput addTimeline(Scene2dAddTimelineOptions options) throws ApiException {
        return api.addTimeline(new Scene2dAddTimelineRequest()
            .scene(options.scene)
            .timeline(options.timeline));
    }

    /**
     * Create an empty 2D camera value for a 2D scene.
     *
     * @return A new 2D camera value
     */
    public moe.tochi.osbtk.model.Camera2dInput createCamera() throws ApiException {
        return api.createCamera();
    }

    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @return A new group node
     */
    public moe.tochi.osbtk.model.Node2dInput createNode() throws ApiException {
        return createNode(Scene2dCreateNodeOptions.builder().build());
    }

    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param layer The osu! layer this node writes to.
     *
     * @return A new group node
     */
    public moe.tochi.osbtk.model.Node2dInput createNode(OsbLayer layer) throws ApiException {
        return createNode(Scene2dCreateNodeOptions.builder().layer(layer).build());
    }

    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param layer The osu! layer this node writes to.
     * @param name A label for debugging.
     *
     * @return A new group node
     */
    public moe.tochi.osbtk.model.Node2dInput createNode(OsbLayer layer, String name) throws ApiException {
        return createNode(Scene2dCreateNodeOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param options A `Scene2d.createNode` request: an empty group node.
     *
     * @return A new group node
     */
    public moe.tochi.osbtk.model.Node2dInput createNode(Scene2dCreateNodeOptions options) throws ApiException {
        return api.createNode(new Scene2dCreateNodeRequest()
            .layer(options.layer)
            .name(options.name));
    }

    /**
     * Bake a 2D scene of animated nodes into a storyboard model.
     *
     * @param input The 2D scene.
     *
     * @return The baked 2D storyboard
     */
    public moe.tochi.osbtk.model.Storyboard generate(Scene2dInput input) throws ApiException {
        return generate(Scene2dGenerateOptions.builder().input(input).build());
    }

    /**
     * Bake a 2D scene of animated nodes into a storyboard model.
     *
     * @param options A `Scene2d.generate` request: a plain 2D scene.
     *
     * @return The baked 2D storyboard
     */
    public moe.tochi.osbtk.model.Storyboard generate(Scene2dGenerateOptions options) throws ApiException {
        return api.generate(new Scene2dGenerateRequest()
            .input(options.input));
    }

    /**
     * Return the 2D scene's keyframed time span.
     *
     * @param scene The scene to inspect.
     *
     * @return The scene's keyframed span
     */
    public moe.tochi.osbtk.model.Scene2dTimeRangeResult timeRange(Scene2dInput scene) throws ApiException {
        return timeRange(Scene2dTimeRangeOptions.builder().scene(scene).build());
    }

    /**
     * Return the 2D scene's keyframed time span.
     *
     * @param options A `Scene2d.timeRange` request: read a scene's keyframed span.
     *
     * @return The scene's keyframed span
     */
    public moe.tochi.osbtk.model.Scene2dTimeRangeResult timeRange(Scene2dTimeRangeOptions options) throws ApiException {
        return api.timeRange(new Scene2dTimeRangeRequest()
            .scene(options.scene));
    }
}
