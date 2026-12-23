package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Mesh3dAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.Mesh3dConfigureRequest;
import moe.tochi.osbtk.model.Mesh3dInfo;
import moe.tochi.osbtk.model.Mesh3dRotationFlipRequest;
import moe.tochi.osbtk.model.Mesh3dState;
import moe.tochi.osbtk.model.MeshFace;
import moe.tochi.osbtk.model.MeshFacesResult;
import moe.tochi.osbtk.model.MeshMaterialsResult;
import moe.tochi.osbtk.model.Object3dRequest;
import moe.tochi.osbtk.model.Object3dState;
import moe.tochi.osbtk.model.Object3dStateRequest;
import moe.tochi.osbtk.model.Object3dTimeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.PointListResult;
import moe.tochi.osbtk.model.SorterType;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.client.Mesh3dConfigureOptions;
import moe.tochi.osbtk.client.Mesh3dRotationFlipOptions;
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
     * Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @param options Set a 3D mesh's static configuration and geometry.
     *
     * @return Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    public moe.tochi.osbtk.model.Mesh3dInfo configure(Mesh3dConfigureOptions options) throws ApiException {
        return api.configure(new Mesh3dConfigureRequest()
            .activeSpans(options.activeSpans)
            .bitmapSize(options.bitmapSize)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .dofSprites(options.dofSprites)
            .effects(options.effects)
            .exclude(options.exclude)
            .faces(options.faces)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .lodSprites(options.lodSprites)
            .materials(options.materials)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .origin(options.origin)
            .pivot(options.pivot)
            .points(options.points)
            .sortIndex(options.sortIndex)
            .sorter(options.sorter)
            .texturePath(options.texturePath)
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
     * Return the 3d mesh's identity, transform and geometry information.
     *
     * @return Return the 3d mesh's identity, transform and geometry information.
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Flip the rotation of a 3d mesh state.
     */
    public moe.tochi.osbtk.model.Object3dState rotationFlip(Object3dState state, Mesh3dRotationFlipOptions.Builder options) throws ApiException {
        return rotationFlip(options.state(state).build());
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
