package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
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
     * A `Camera3d.linearizeZ` request.
     *
     * @param camera The sampled camera state.
     * @param z The normalized device depth.
     *
     * @return The linearized depth
     */
    public double linearizeZ(Camera3dState camera, Double z) throws ApiException {
        return linearizeZ(Camera3dLinearizeZOptions.builder().camera(camera).z(z).build());
    }

    /**
     * A `Camera3d.linearizeZ` request.
     *
     * @param options A `Camera3d.linearizeZ` request.
     *
     * @return The linearized depth
     */
    public double linearizeZ(Camera3dLinearizeZOptions options) throws ApiException {
        return api.linearizeZ(new Camera3dLinearizeZRequest()
            .camera(options.camera)
            .z(options.z)).getValue();
    }

    /**
     * A `Camera3d.opacityAt` request.
     *
     * @param camera The sampled camera state.
     * @param distance The projected `w` distance.
     *
     * @return The distance fade opacity
     */
    public double opacityAt(Camera3dState camera, Double distance) throws ApiException {
        return opacityAt(Camera3dOpacityAtOptions.builder().camera(camera).distance(distance).build());
    }

    /**
     * A `Camera3d.opacityAt` request.
     *
     * @param options A `Camera3d.opacityAt` request.
     *
     * @return The distance fade opacity
     */
    public double opacityAt(Camera3dOpacityAtOptions options) throws ApiException {
        return api.opacityAt(new Camera3dOpacityAtRequest()
            .camera(options.camera)
            .distance(options.distance)).getValue();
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

    /**
     * A `Camera3d.toScreenSpace` request.
     *
     * @param camera The sampled camera state.
     * @param point The world-space point to project.
     * @param transform The world-view-projection transform.
     *
     * @return The projected screen-space point `(x, y, depth, w)`
     */
    public moe.tochi.osbtk.model.Vector4 toScreenSpace(Camera3dState camera, Vector3 point, Matrix4 transform) throws ApiException {
        return toScreenSpace(Camera3dToScreenSpaceOptions.builder().camera(camera).point(point).transform(transform).build());
    }

    /**
     * A `Camera3d.toScreenSpace` request.
     *
     * @param options A `Camera3d.toScreenSpace` request.
     *
     * @return The projected screen-space point `(x, y, depth, w)`
     */
    public moe.tochi.osbtk.model.Vector4 toScreenSpace(Camera3dToScreenSpaceOptions options) throws ApiException {
        return api.toScreenSpace(new Camera3dToScreenSpaceRequest()
            .camera(options.camera)
            .point(options.point)
            .transform(options.transform));
    }
}
