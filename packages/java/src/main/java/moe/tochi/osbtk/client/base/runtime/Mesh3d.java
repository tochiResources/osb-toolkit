package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Mesh3dAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.Mesh3dInfo;
import moe.tochi.osbtk.model.Mesh3dRotationFlipRequest;
import moe.tochi.osbtk.model.Mesh3dState;
import moe.tochi.osbtk.model.MeshFace;
import moe.tochi.osbtk.model.MeshFacesResult;
import moe.tochi.osbtk.model.MeshMaterialsResult;
import moe.tochi.osbtk.model.Object3dConfigureRequest;
import moe.tochi.osbtk.model.Object3dRequest;
import moe.tochi.osbtk.model.Object3dState;
import moe.tochi.osbtk.model.Object3dStateRequest;
import moe.tochi.osbtk.model.Object3dTimeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.PointListResult;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import moe.tochi.osbtk.client.Mesh3dRotationFlipOptions;
import moe.tochi.osbtk.client.Object3dConfigureOptions;
import moe.tochi.osbtk.client.Object3dStateOptions;
import moe.tochi.osbtk.client.Object3dTimeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Mesh3d` base client.
 */
public abstract class Mesh3d extends Sprite3d implements AutoCloseable {
    private final Mesh3dAPI api;

    /**
     * Creates a Mesh3d base client.
     *
     * @param configuration the client configuration
     * @param api the Mesh3d API
     * @param value the bound runtime value model
     */
    protected Mesh3d(ApiClient configuration, Mesh3dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.Sprite3dAPI(configuration), value);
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
     * Configure the 3d mesh's state and geometry and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @return Configure the 3d mesh's state and geometry and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo configure(Object3dConfigureOptions options) throws ApiException {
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
     * Return the 3d mesh's faces at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 3d mesh's faces at a time.
     */
    public moe.tochi.osbtk.model.MeshFacesResult facesAt(Double time) throws ApiException {
        return facesAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 3d mesh's faces at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Return the 3d mesh's faces at a time.
     */
    public moe.tochi.osbtk.model.MeshFacesResult facesAt(Object3dTimeOptions options) throws ApiException {
        return api.facesAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time));
    }

    /**
     * Return the 3d mesh's identity, sprite, vertices, faces, materials, textures, shaders, maps and file-type information.
     *
     * @return Return the 3d mesh's identity, sprite, vertices, faces, materials, textures, shaders, maps and file-type information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo info() throws ApiException {
        return api.info(new Object3dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value)));
    }

    /**
     * Return the 3d mesh's material map at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 3d mesh's material map at a time.
     */
    public moe.tochi.osbtk.model.MeshMaterialsResult materialsAt(Double time) throws ApiException {
        return materialsAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 3d mesh's material map at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Return the 3d mesh's material map at a time.
     */
    public moe.tochi.osbtk.model.MeshMaterialsResult materialsAt(Object3dTimeOptions options) throws ApiException {
        return api.materialsAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time));
    }

    /**
     * Sample the 3d mesh's points at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d mesh's points at a time.
     */
    public moe.tochi.osbtk.model.PointListResult pointsAt(Double time) throws ApiException {
        return pointsAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d mesh's points at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 3d mesh's points at a time.
     */
    public moe.tochi.osbtk.model.PointListResult pointsAt(Object3dTimeOptions options) throws ApiException {
        return api.pointsAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time));
    }

    /**
     * Flip the rotation of a 3d mesh state.
     *
     * @param state The state to update.
     *
     * @return Flip the rotation of a 3d mesh state.
     */
    public moe.tochi.osbtk.model.Object3dState rotationFlip(Object3dState state) throws ApiException {
        return rotationFlip(Mesh3dRotationFlipOptions.builder().state(state).build());
    }

    /**
     * Flip the rotation of a 3d mesh state.
     *
     * @param state The state to update.
     * @param flip Whether to negate the rotation.
     *
     * @return Flip the rotation of a 3d mesh state.
     */
    public moe.tochi.osbtk.model.Object3dState rotationFlip(Object3dState state, Boolean flip) throws ApiException {
        return rotationFlip(Mesh3dRotationFlipOptions.builder().state(state).flip(flip).build());
    }

    /**
     * Flip the rotation of a 3d mesh state.
     *
     * @param options A request to reflect a 3D mesh state across its local axes.
     *
     * @return Flip the rotation of a 3d mesh state.
     */
    public moe.tochi.osbtk.model.Object3dState rotationFlip(Mesh3dRotationFlipOptions options) throws ApiException {
        return api.rotationFlip(new Mesh3dRotationFlipRequest()
            .flip(options.flip)
            .state(options.state));
    }

    /**
     * Update the 3d mesh's initial state and return its information.
     *
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState() throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     *
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     *
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).thickness(thickness).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness, List<Vector3> vertices) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).thickness(thickness).vertices(vertices).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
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
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness, List<Vector3> vertices, Double zDepth) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).thickness(thickness).vertices(vertices).zDepth(zDepth).build());
    }

    /**
     * Update the 3d mesh's initial state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @return Update the 3d mesh's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo setInitialState(Object3dConfigureOptions options) throws ApiException {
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
     * Sample the 3d mesh's full sprite and mesh state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d mesh's full sprite and mesh state at a time.
     */
    public moe.tochi.osbtk.model.Mesh3dState stateAt(Double time) throws ApiException {
        return stateAt(Object3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d mesh's full sprite and mesh state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @return Sample the 3d mesh's full sprite and mesh state at a time.
     */
    public moe.tochi.osbtk.model.Mesh3dState stateAt(Object3dStateOptions options) throws ApiException {
        return api.stateAt(new Object3dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node3d.class, this.value))
            .time(options.time));
    }

    /**
     * Sample the 3d mesh's vertices at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d mesh's vertices at a time.
     */
    public List<moe.tochi.osbtk.model.Vector3> verticesAt(Double time) throws ApiException {
        return verticesAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d mesh's vertices at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 3d mesh's vertices at a time.
     */
    public List<moe.tochi.osbtk.model.Vector3> verticesAt(Object3dTimeOptions options) throws ApiException {
        return api.verticesAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }
}
