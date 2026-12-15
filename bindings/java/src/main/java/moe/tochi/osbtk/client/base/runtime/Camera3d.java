package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Camera3dAPI;
import moe.tochi.osbtk.model.Camera3dCreateRequest;
import moe.tochi.osbtk.model.Camera3dInput;
import moe.tochi.osbtk.model.Camera3dKind;
import moe.tochi.osbtk.model.Camera3dLinearizeZRequest;
import moe.tochi.osbtk.model.Camera3dOpacityAtRequest;
import moe.tochi.osbtk.model.Camera3dState;
import moe.tochi.osbtk.model.Camera3dStateRequest;
import moe.tochi.osbtk.model.Camera3dToScreenSpaceRequest;
import moe.tochi.osbtk.model.Matrix4;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import moe.tochi.osbtk.client.Camera3dCreateOptions;
import moe.tochi.osbtk.client.Camera3dLinearizeZOptions;
import moe.tochi.osbtk.client.Camera3dOpacityAtOptions;
import moe.tochi.osbtk.client.Camera3dStateOptions;
import moe.tochi.osbtk.client.Camera3dToScreenSpaceOptions;
import java.util.List;

/**
 * The stateless OsbClient `Camera3d` base client.
 */
public class Camera3d {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Camera3d` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static Camera3dAPI api() {
        return new Camera3dAPI(configuration());
    }

    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @return A new 3D camera value
     */
    public static moe.tochi.osbtk.model.Camera3dInput create() throws ApiException {
        return create(Camera3dCreateOptions.builder().build());
    }

    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param kind The camera projection (default perspective).
     *
     * @return A new 3D camera value
     */
    public static moe.tochi.osbtk.model.Camera3dInput create(Camera3dKind kind) throws ApiException {
        return create(Camera3dCreateOptions.builder().kind(kind).build());
    }

    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param options Create an empty 3D camera value of the requested kind.
     *
     * @return A new 3D camera value
     */
    public static moe.tochi.osbtk.model.Camera3dInput create(Camera3dCreateOptions options) throws ApiException {
        return api().create(new Camera3dCreateRequest()
            .kind(options.kind));
    }

    /**
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * @param camera The sampled camera state.
     * @param z The normalized device depth.
     *
     * @return The linearized depth
     */
    public static double linearizeZ(Camera3dState camera, Double z) throws ApiException {
        return linearizeZ(Camera3dLinearizeZOptions.builder().camera(camera).z(z).build());
    }

    /**
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * @param options Linearize a normalized device depth value through the camera's clip planes.
     *
     * @return The linearized depth
     */
    public static double linearizeZ(Camera3dLinearizeZOptions options) throws ApiException {
        return api().linearizeZ(new Camera3dLinearizeZRequest()
            .camera(options.camera)
            .z(options.z)).getValue();
    }

    /**
     * Evaluate the camera's near/far distance fade opacity at a depth.
     *
     * @param camera The sampled camera state.
     * @param distance The projected `w` distance.
     *
     * @return The distance fade opacity
     */
    public static double opacityAt(Camera3dState camera, Double distance) throws ApiException {
        return opacityAt(Camera3dOpacityAtOptions.builder().camera(camera).distance(distance).build());
    }

    /**
     * Evaluate the camera's near/far distance fade opacity at a depth.
     *
     * @param options Evaluate the camera's near/far distance fade opacity at a depth.
     *
     * @return The distance fade opacity
     */
    public static double opacityAt(Camera3dOpacityAtOptions options) throws ApiException {
        return api().opacityAt(new Camera3dOpacityAtRequest()
            .camera(options.camera)
            .distance(options.distance)).getValue();
    }

    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * @param camera The camera to sample.
     * @param time The sample time in milliseconds.
     *
     * @return The sampled 3D camera
     */
    public static moe.tochi.osbtk.model.Camera3dState stateAt(Camera3dInput camera, Double time) throws ApiException {
        return stateAt(Camera3dStateOptions.builder().camera(camera).time(time).build());
    }

    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * @param options A request to sample a 3D camera.
     *
     * @return The sampled 3D camera
     */
    public static moe.tochi.osbtk.model.Camera3dState stateAt(Camera3dStateOptions options) throws ApiException {
        return api().stateAt(new Camera3dStateRequest()
            .camera(options.camera)
            .time(options.time));
    }

    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @param camera The sampled camera state.
     * @param point The world-space point to project.
     * @param transform The world-view-projection transform.
     *
     * @return The projected screen-space point `(x, y, depth, w)`
     */
    public static moe.tochi.osbtk.model.Vector4 toScreenSpace(Camera3dState camera, Vector3 point, Matrix4 transform) throws ApiException {
        return toScreenSpace(Camera3dToScreenSpaceOptions.builder().camera(camera).point(point).transform(transform).build());
    }

    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @param options Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @return The projected screen-space point `(x, y, depth, w)`
     */
    public static moe.tochi.osbtk.model.Vector4 toScreenSpace(Camera3dToScreenSpaceOptions options) throws ApiException {
        return api().toScreenSpace(new Camera3dToScreenSpaceRequest()
            .camera(options.camera)
            .point(options.point)
            .transform(options.transform));
    }
}
