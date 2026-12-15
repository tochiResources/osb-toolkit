package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.Camera2dAPI;
import moe.tochi.osbtk.model.Camera2dInput;
import moe.tochi.osbtk.model.Camera2dState;
import moe.tochi.osbtk.model.Camera2dStateRequest;
import moe.tochi.osbtk.client.Camera2dStateOptions;
import java.util.List;

/**
 * The abstract OsbClient `Camera2d` base client.
 */
public abstract class Camera2d implements AutoCloseable {
    private final Camera2dAPI api;

    /**
     * Creates a Camera2d base client.
     *
     * @param api the Camera2d API
     */
    protected Camera2d(Camera2dAPI api) {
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
     * Create an empty 2D camera value to keyframe in a scene.
     *
     * @return A new 2D camera value
     */
    public moe.tochi.osbtk.model.Camera2dInput create() throws ApiException {
        return api.create();
    }

    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param camera The camera to sample.
     * @param time The sample time in milliseconds.
     *
     * @return The sampled 2D camera
     */
    public moe.tochi.osbtk.model.Camera2dState stateAt(Camera2dInput camera, Double time) throws ApiException {
        return stateAt(Camera2dStateOptions.builder().camera(camera).time(time).build());
    }

    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param options A request to sample a 2D camera.
     *
     * @return The sampled 2D camera
     */
    public moe.tochi.osbtk.model.Camera2dState stateAt(Camera2dStateOptions options) throws ApiException {
        return api.stateAt(new Camera2dStateRequest()
            .camera(options.camera)
            .time(options.time));
    }
}
