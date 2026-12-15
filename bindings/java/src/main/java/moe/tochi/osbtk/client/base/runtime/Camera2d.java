package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Camera2dAPI;
import moe.tochi.osbtk.model.Camera2dInput;
import moe.tochi.osbtk.model.Camera2dState;
import moe.tochi.osbtk.model.Camera2dStateRequest;
import moe.tochi.osbtk.client.Camera2dStateOptions;
import java.util.List;

/**
 * The stateless OsbClient `Camera2d` base client.
 */
public class Camera2d {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Camera2d` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static Camera2dAPI api() {
        return new Camera2dAPI(configuration());
    }

    /**
     * Create an empty 2D camera value to keyframe in a scene.
     *
     * @return A new 2D camera value
     */
    public static moe.tochi.osbtk.model.Camera2dInput create() throws ApiException {
        return api().create();
    }

    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param camera The camera to sample.
     * @param time The sample time in milliseconds.
     *
     * @return The sampled 2D camera
     */
    public static moe.tochi.osbtk.model.Camera2dState stateAt(Camera2dInput camera, Double time) throws ApiException {
        return stateAt(Camera2dStateOptions.builder().camera(camera).time(time).build());
    }

    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param options A request to sample a 2D camera.
     *
     * @return The sampled 2D camera
     */
    public static moe.tochi.osbtk.model.Camera2dState stateAt(Camera2dStateOptions options) throws ApiException {
        return api().stateAt(new Camera2dStateRequest()
            .camera(options.camera)
            .time(options.time));
    }
}
