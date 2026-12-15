package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Camera2dAPI;
import moe.tochi.osbtk.model.Camera2dInput;
import moe.tochi.osbtk.model.Camera2dState;
import moe.tochi.osbtk.model.Camera2dStateRequest;
import moe.tochi.osbtk.client.Camera2dStateOptions;
import java.util.List;

/**
 * The OsbClient `Camera2d` client.
 */
public final class Camera2d {
    private final Camera2dAPI api;

    /**
     * Creates a Camera2d OsbClient.
     *
     * @param api the Camera2d API
     */
    public Camera2d(Camera2dAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Camera2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Camera2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Camera2d;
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
