package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Camera3dAPI;
import moe.tochi.osbtk.model.Camera3dDistanceRequest;
import moe.tochi.osbtk.model.Camera3dInfo;
import moe.tochi.osbtk.model.Camera3dLinearizeZRequest;
import moe.tochi.osbtk.model.Camera3dRequest;
import moe.tochi.osbtk.model.Camera3dState;
import moe.tochi.osbtk.model.Camera3dStateRequest;
import moe.tochi.osbtk.model.Camera3dTimeRequest;
import moe.tochi.osbtk.model.Camera3dToScreenSpaceRequest;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.LodSampleResult;
import moe.tochi.osbtk.model.Matrix4;
import moe.tochi.osbtk.model.MeshFace;
import moe.tochi.osbtk.model.Object3dConfigureRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import moe.tochi.osbtk.model.WorldDofResult;
import moe.tochi.osbtk.client.Camera3dDistanceOptions;
import moe.tochi.osbtk.client.Camera3dLinearizeZOptions;
import moe.tochi.osbtk.client.Camera3dStateOptions;
import moe.tochi.osbtk.client.Camera3dTimeOptions;
import moe.tochi.osbtk.client.Camera3dToScreenSpaceOptions;
import moe.tochi.osbtk.client.Object3dConfigureOptions;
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
     * @param point The world-space point to project.
     * @param transform The world-view-projection transform.
     *
     * @return The projected screen-space point `(x, y, depth, w)`
     */
    public moe.tochi.osbtk.model.Vector4 toScreenSpace(Camera3dState camera, Vector3 point, Matrix4 transform) throws ApiException {
        return toScreenSpace(Camera3dToScreenSpaceOptions.builder().camera(camera).point(point).transform(transform).build());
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
     * Configure the 3d camera's state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @return Configure the 3d camera's state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo configure(Object3dConfigureOptions options) throws ApiException {
        return api.configure(new Object3dConfigureRequest()
            .additive(options.additive)
            .bitmapSize(options.bitmapSize)
            .color(options.color)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dimensions(options.dimensions)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .end(options.end)
            .exclude(options.exclude)
            .faces(options.faces)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .materials(options.materials)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .opacity(options.opacity)
            .orientation(options.orientation)
            .origin(options.origin)
            .pivot(options.pivot)
            .points(options.points)
            .position(options.position)
            .rotation(options.rotation)
            .rotationX(options.rotationX)
            .rotationY(options.rotationY)
            .rotationZ(options.rotationZ)
            .scale(options.scale)
            .start(options.start)
            .texturePath(options.texturePath)
            .thickness(options.thickness)
            .vertices(options.vertices)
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
    public double rotationAt(Double time) throws ApiException {
        return rotationAt(Camera3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d camera's rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @return Sample the 3d camera's rotation at a time.
     */
    public double rotationAt(Camera3dTimeOptions options) throws ApiException {
        return api.rotationAt(new Camera3dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d camera's X rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d camera's X rotation at a time.
     */
    public double rotationXAt(Double time) throws ApiException {
        return rotationXAt(Camera3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d camera's X rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @return Sample the 3d camera's X rotation at a time.
     */
    public double rotationXAt(Camera3dTimeOptions options) throws ApiException {
        return api.rotationXAt(new Camera3dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d camera's Y rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d camera's Y rotation at a time.
     */
    public double rotationYAt(Double time) throws ApiException {
        return rotationYAt(Camera3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d camera's Y rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @return Sample the 3d camera's Y rotation at a time.
     */
    public double rotationYAt(Camera3dTimeOptions options) throws ApiException {
        return api.rotationYAt(new Camera3dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d camera's Z rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d camera's Z rotation at a time.
     */
    public double rotationZAt(Double time) throws ApiException {
        return rotationZAt(Camera3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d camera's Z rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @return Sample the 3d camera's Z rotation at a time.
     */
    public double rotationZAt(Camera3dTimeOptions options) throws ApiException {
        return api.rotationZAt(new Camera3dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState() throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).thickness(thickness).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     * @param vertices The mesh vertices.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness, List<Vector3> vertices) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).thickness(thickness).vertices(vertices).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     * @param vertices The mesh vertices.
     * @param zDepth The painter's-algorithm depth.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness, List<Vector3> vertices, Double zDepth) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).thickness(thickness).vertices(vertices).zDepth(zDepth).build());
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @return Update the 3d camera's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Camera3dInfo setInitialState(Object3dConfigureOptions options) throws ApiException {
        return api.setInitialState(new Object3dConfigureRequest()
            .additive(options.additive)
            .bitmapSize(options.bitmapSize)
            .color(options.color)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dimensions(options.dimensions)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .end(options.end)
            .exclude(options.exclude)
            .faces(options.faces)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .materials(options.materials)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .opacity(options.opacity)
            .orientation(options.orientation)
            .origin(options.origin)
            .pivot(options.pivot)
            .points(options.points)
            .position(options.position)
            .rotation(options.rotation)
            .rotationX(options.rotationX)
            .rotationY(options.rotationY)
            .rotationZ(options.rotationZ)
            .scale(options.scale)
            .start(options.start)
            .texturePath(options.texturePath)
            .thickness(options.thickness)
            .vertices(options.vertices)
            .zDepth(options.zDepth));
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
    public double worldRotationAt(Double time) throws ApiException {
        return worldRotationAt(Camera3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @return Sample the 3d camera's world rotation at a time.
     */
    public double worldRotationAt(Camera3dTimeOptions options) throws ApiException {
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
