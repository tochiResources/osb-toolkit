package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Camera3dAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.Camera3dConfigureRequest;
import moe.tochi.osbtk.model.Camera3dDistanceRequest;
import moe.tochi.osbtk.model.Camera3dInfo;
import moe.tochi.osbtk.model.Camera3dLinearizeZRequest;
import moe.tochi.osbtk.model.Camera3dRequest;
import moe.tochi.osbtk.model.Camera3dState;
import moe.tochi.osbtk.model.Camera3dStateRequest;
import moe.tochi.osbtk.model.Camera3dTimeRequest;
import moe.tochi.osbtk.model.Camera3dToScreenSpaceRequest;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.LodSampleResult;
import moe.tochi.osbtk.model.Matrix4;
import moe.tochi.osbtk.model.OcclusionOptions;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.SorterType;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import moe.tochi.osbtk.model.WorldDofResult;
import moe.tochi.osbtk.client.Camera3dConfigureOptions;
import moe.tochi.osbtk.client.Camera3dDistanceOptions;
import moe.tochi.osbtk.client.Camera3dLinearizeZOptions;
import moe.tochi.osbtk.client.Camera3dStateOptions;
import moe.tochi.osbtk.client.Camera3dTimeOptions;
import moe.tochi.osbtk.client.Camera3dToScreenSpaceOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Camera3d` base client.
 */
public abstract class Camera3d extends Node3d implements AutoCloseable {
    private final Camera3dAPI api;

    /**
     * Creates a Camera3d base client.
     *
     * @param configuration the client configuration
     * @param api the Camera3d API
     * @param value the bound runtime value model
     */
    protected Camera3d(ApiClient configuration, Camera3dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.Node3dAPI(configuration), value);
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
     * Linearize a normalized device depth value through the camera's clip planes.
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
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * @param options Linearize a normalized device depth value through the camera's clip planes.
     *
     * @return The linearized depth
     */
    public double linearizeZ(Camera3dLinearizeZOptions options) throws ApiException {
        return api.linearizeZ(new Camera3dLinearizeZRequest()
            .camera(options.camera)
            .z(options.z)).getValue();
    }

    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return The sampled 3D camera
     */
    public moe.tochi.osbtk.model.Camera3dState stateAt(Double time) throws ApiException {
        return stateAt(Camera3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * @param options A request to sample a 3D camera.
     *
     * @return The sampled 3D camera
     */
    public moe.tochi.osbtk.model.Camera3dState stateAt(Camera3dStateOptions options) throws ApiException {
        return api.stateAt(new Camera3dStateRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .time(options.time));
    }

    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @param camera The sampled camera state.
     * @param transform The world-view-projection transform.
     * @param point The world-space point to project.
     *
     * @return The projected screen-space point `(x, y, depth, w)`
     */
    public moe.tochi.osbtk.model.Vector4 toScreenSpace(Camera3dState camera, Matrix4 transform, Vector3 point) throws ApiException {
        return toScreenSpace(Camera3dToScreenSpaceOptions.builder().camera(camera).transform(transform).point(point).build());
    }

    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @param options Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @return The projected screen-space point `(x, y, depth, w)`
     */
    public moe.tochi.osbtk.model.Vector4 toScreenSpace(Camera3dToScreenSpaceOptions options) throws ApiException {
        return api.toScreenSpace(new Camera3dToScreenSpaceRequest()
            .camera(options.camera)
            .point(options.point)
            .transform(options.transform));
    }

    /**
     * Sample the 3d camera's anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d camera's anchor at a time.
     */
    public moe.tochi.osbtk.model.Vector3 anchorAt(Double time) throws ApiException {
        return anchorAt(Camera3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d camera's anchor at a time.
     *
     * @param options A 3D camera time request.
     *
     * @return Sample the 3d camera's anchor at a time.
     */
    public moe.tochi.osbtk.model.Vector3 anchorAt(Camera3dTimeOptions options) throws ApiException {
        return api.anchorAt(new Camera3dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d camera's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d camera's color at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorAt(Double time) throws ApiException {
        return colorAt(Camera3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d camera's color at a time.
     *
     * @param options A 3D camera time request.
     *
     * @return Sample the 3d camera's color at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorAt(Camera3dTimeOptions options) throws ApiException {
        return api.colorAt(new Camera3dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Set the 3d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @param options Set a 3D camera's static configuration.
     *
     * @return Set the 3d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    public moe.tochi.osbtk.model.Camera3dInfo configure(Camera3dConfigureOptions options) throws ApiException {
        return api.configure(new Camera3dConfigureRequest()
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
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .occlusion(options.occlusion)
            .origin(options.origin)
            .pivot(options.pivot)
            .sortIndex(options.sortIndex)
            .sorter(options.sorter)
            .zDepth(options.zDepth));
    }

    /**
     * Sample depth-of-field opacity and blur for a 3d camera distance.
     *
     * @param distance The distance in world units.
     *
     * @return Sample depth-of-field opacity and blur for a 3d camera distance.
     */
    public moe.tochi.osbtk.model.WorldDofResult dofAt(Double distance) throws ApiException {
        return dofAt(Camera3dDistanceOptions.builder().distance(distance).build());
    }

    /**
     * Sample depth-of-field opacity and blur for a 3d camera distance.
     *
     * @param options A 3D camera distance query for DOF/LOD sampling.
     *
     * @return Sample depth-of-field opacity and blur for a 3d camera distance.
     */
    public moe.tochi.osbtk.model.WorldDofResult dofAt(Camera3dDistanceOptions options) throws ApiException {
        return api.dofAt(new Camera3dDistanceRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .distance(options.distance));
    }

    /**
     * Return the 3d camera's identity, transform and projection information.
     *
     * @return Return the 3d camera's identity, transform and projection information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo info() throws ApiException {
        return api.info(new Camera3dRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value)));
    }

    /**
     * Select the 3d camera LOD level for a distance.
     *
     * @param distance The distance in world units.
     *
     * @return Select the 3d camera LOD level for a distance.
     */
    public moe.tochi.osbtk.model.LodSampleResult lodAt(Double distance) throws ApiException {
        return lodAt(Camera3dDistanceOptions.builder().distance(distance).build());
    }

    /**
     * Select the 3d camera LOD level for a distance.
     *
     * @param options A 3D camera distance query for DOF/LOD sampling.
     *
     * @return Select the 3d camera LOD level for a distance.
     */
    public moe.tochi.osbtk.model.LodSampleResult lodAt(Camera3dDistanceOptions options) throws ApiException {
        return api.lodAt(new Camera3dDistanceRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .distance(options.distance));
    }

    /**
     * Sample the 3d camera's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d camera's opacity at a time.
     */
    public double opacityAt(Double time) throws ApiException {
        return opacityAt(Camera3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d camera's opacity at a time.
     *
     * @param options A 3D camera time request.
     *
     * @return Sample the 3d camera's opacity at a time.
     */
    public double opacityAt(Camera3dTimeOptions options) throws ApiException {
        return api.opacityAt(new Camera3dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d camera's position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d camera's position at a time.
     */
    public moe.tochi.osbtk.model.Vector3 positionAt(Double time) throws ApiException {
        return positionAt(Camera3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d camera's position at a time.
     *
     * @param options A 3D camera time request.
     *
     * @return Sample the 3d camera's position at a time.
     */
    public moe.tochi.osbtk.model.Vector3 positionAt(Camera3dTimeOptions options) throws ApiException {
        return api.positionAt(new Camera3dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d camera's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d camera's rotation at a time.
     */
    public moe.tochi.osbtk.model.Vector3 rotationAt(Double time) throws ApiException {
        return rotationAt(Camera3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d camera's rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @return Sample the 3d camera's rotation at a time.
     */
    public moe.tochi.osbtk.model.Vector3 rotationAt(Camera3dTimeOptions options) throws ApiException {
        return api.rotationAt(new Camera3dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d camera's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d camera's world position at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldPositionAt(Double time) throws ApiException {
        return worldPositionAt(Camera3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d camera's world position at a time.
     *
     * @param options A 3D camera time request.
     *
     * @return Sample the 3d camera's world position at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldPositionAt(Camera3dTimeOptions options) throws ApiException {
        return api.worldPositionAt(new Camera3dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d camera's world rotation at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldRotationAt(Double time) throws ApiException {
        return worldRotationAt(Camera3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @return Sample the 3d camera's world rotation at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldRotationAt(Camera3dTimeOptions options) throws ApiException {
        return api.worldRotationAt(new Camera3dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d camera's depth at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d camera's depth at a time.
     */
    public double zDepthAt(Double time) throws ApiException {
        return zDepthAt(Camera3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d camera's depth at a time.
     *
     * @param options A 3D camera time request.
     *
     * @return Sample the 3d camera's depth at a time.
     */
    public double zDepthAt(Camera3dTimeOptions options) throws ApiException {
        return api.zDepthAt(new Camera3dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .time(options.time)).getValue();
    }
}
