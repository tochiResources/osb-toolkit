package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.World2dAPI;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.Keyframe4;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.TransformTimeline3d;
import moe.tochi.osbtk.model.WorldCreateRequest;
import moe.tochi.osbtk.model.WorldSpace;
import moe.tochi.osbtk.client.WorldCreateOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `World2d` base client.
 */
public abstract class World2d extends World implements AutoCloseable {
    private final World2dAPI api;

    /**
     * Creates a World2d base client.
     *
     * @param configuration the client configuration
     * @param api the World2d API
     * @param value the bound runtime value model
     */
    protected World2d(ApiClient configuration, World2dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.WorldAPI(configuration), value);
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
     * Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * @return Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    public moe.tochi.osbtk.client.runtime.World2d create() throws ApiException {
        return create(WorldCreateOptions.builder().build());
    }

    /**
     * Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @return Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    public moe.tochi.osbtk.client.runtime.World2d create(List<Node3d> children) throws ApiException {
        return create(WorldCreateOptions.builder().children(children).build());
    }

    /**
     * Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    public moe.tochi.osbtk.client.runtime.World2d create(List<Node3d> children, WorldCreateOptions.Builder options) throws ApiException {
        return create(options.children(children).build());
    }

    /**
     * Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @return Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
     */
    public moe.tochi.osbtk.client.runtime.World2d create(WorldCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.World2d) createValueClient("World2d", api.create(new WorldCreateRequest()
            .children(options.children)
            .color(options.color)
            .name(options.name)
            .opacity(options.opacity)
            .orientation(options.orientation)
            .pivot(options.pivot)
            .position(options.position)
            .rotation(options.rotation)
            .rotationX(options.rotationX)
            .rotationY(options.rotationY)
            .rotationZ(options.rotationZ)
            .scale(options.scale)
            .space(options.space)
            .timeline(options.timeline)
            .zDepth(options.zDepth)));
    }
}
