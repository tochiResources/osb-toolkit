package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Camera2dAPI;
import moe.tochi.osbtk.model.Camera2dInput;
import moe.tochi.osbtk.model.Camera2dState;
import moe.tochi.osbtk.model.Camera2dStateRequest;
import moe.tochi.osbtk.client.Camera2dStateOptions;
import java.util.List;

/**
 * The clean `Camera2d` client.
 */
public final class Camera2d {
    private final Camera2dAPI api;

    public Camera2d(Camera2dAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Camera2d;
    }

    /**
     * Calls the Camera2d.create bridge operation.
     *
     * @return A new 2D camera value
     */
    public moe.tochi.osbtk.model.Camera2dInput create() throws ApiException {
        return api.create();
    }

    /**
     * A request to sample a 2D camera.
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
     * A request to sample a 2D camera.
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
