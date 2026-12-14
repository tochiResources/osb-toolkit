package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Camera3dAPI;
import moe.tochi.osbtk.model.Camera3dCreateRequest;
import moe.tochi.osbtk.model.Camera3dInput;
import moe.tochi.osbtk.model.Camera3dKind;
import moe.tochi.osbtk.model.Camera3dState;
import moe.tochi.osbtk.model.Camera3dStateRequest;
import moe.tochi.osbtk.client.Camera3dCreateOptions;
import moe.tochi.osbtk.client.Camera3dStateOptions;
import java.util.List;

/**
 * The clean `Camera3d` client.
 */
public final class Camera3d {
    private final Camera3dAPI api;

    public Camera3d(Camera3dAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Camera3d;
    }

    /**
     * A `Camera3d.create` request.
     *
     * @return A new 3D camera value
     */
    public moe.tochi.osbtk.model.Camera3dInput create() throws ApiException {
        return create(Camera3dCreateOptions.builder().build());
    }

    /**
     * A `Camera3d.create` request.
     *
     * @param kind The camera projection (default perspective).
     *
     * @return A new 3D camera value
     */
    public moe.tochi.osbtk.model.Camera3dInput create(Camera3dKind kind) throws ApiException {
        return create(Camera3dCreateOptions.builder().kind(kind).build());
    }

    /**
     * A `Camera3d.create` request.
     *
     * @param options A `Camera3d.create` request.
     *
     * @return A new 3D camera value
     */
    public moe.tochi.osbtk.model.Camera3dInput create(Camera3dCreateOptions options) throws ApiException {
        return api.create(new Camera3dCreateRequest()
            .kind(options.kind));
    }

    /**
     * A request to sample a 3D camera.
     *
     * @param camera The camera to sample.
     * @param time The sample time in milliseconds.
     *
     * @return The sampled 3D camera
     */
    public moe.tochi.osbtk.model.Camera3dState stateAt(Camera3dInput camera, Double time) throws ApiException {
        return stateAt(Camera3dStateOptions.builder().camera(camera).time(time).build());
    }

    /**
     * A request to sample a 3D camera.
     *
     * @param options A request to sample a 3D camera.
     *
     * @return The sampled 3D camera
     */
    public moe.tochi.osbtk.model.Camera3dState stateAt(Camera3dStateOptions options) throws ApiException {
        return api.stateAt(new Camera3dStateRequest()
            .camera(options.camera)
            .time(options.time));
    }
}
