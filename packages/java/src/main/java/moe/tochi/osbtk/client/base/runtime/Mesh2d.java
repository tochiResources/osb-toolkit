package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Mesh2dAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.Mesh2dConfigureRequest;
import moe.tochi.osbtk.model.Mesh2dInfo;
import moe.tochi.osbtk.model.Mesh2dRotationFlipRequest;
import moe.tochi.osbtk.model.Mesh2dState;
import moe.tochi.osbtk.model.MeshFace;
import moe.tochi.osbtk.model.MeshFacesResult;
import moe.tochi.osbtk.model.MeshMaterialsResult;
import moe.tochi.osbtk.model.Object2dRequest;
import moe.tochi.osbtk.model.Object2dState;
import moe.tochi.osbtk.model.Object2dStateRequest;
import moe.tochi.osbtk.model.Object2dTimeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.PointListResult;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.Mesh2dConfigureOptions;
import moe.tochi.osbtk.client.Mesh2dRotationFlipOptions;
import moe.tochi.osbtk.client.Object2dStateOptions;
import moe.tochi.osbtk.client.Object2dTimeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Mesh2d` base client.
 */
public abstract class Mesh2d extends Sprite2d implements AutoCloseable {
    private final Mesh2dAPI api;

    /**
     * Creates a Mesh2d base client.
     *
     * @param configuration the client configuration
     * @param api the Mesh2d API
     * @param value the bound runtime value model
     */
    protected Mesh2d(ApiClient configuration, Mesh2dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.Sprite2dAPI(configuration), value);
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
     * Set the 2d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @param options Set a 2D mesh's static configuration and geometry.
     *
     * @return Set the 2d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    public moe.tochi.osbtk.model.Mesh2dInfo configure(Mesh2dConfigureOptions options) throws ApiException {
        return api.configure(new Mesh2dConfigureRequest()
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
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .origin(options.origin)
            .points(options.points)
            .texturePath(options.texturePath)
            .vertices(options.vertices));
    }

    /**
     * Return the 2d mesh's faces at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 2d mesh's faces at a time.
     */
    public moe.tochi.osbtk.model.MeshFacesResult facesAt(Double time) throws ApiException {
        return facesAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 2d mesh's faces at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Return the 2d mesh's faces at a time.
     */
    public moe.tochi.osbtk.model.MeshFacesResult facesAt(Object2dTimeOptions options) throws ApiException {
        return api.facesAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time));
    }

    /**
     * Return the 2d mesh's identity, transform and geometry information.
     *
     * @return Return the 2d mesh's identity, transform and geometry information.
     */
    public moe.tochi.osbtk.model.Mesh2dInfo info() throws ApiException {
        return api.info(new Object2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Return the 2d mesh's material map at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 2d mesh's material map at a time.
     */
    public moe.tochi.osbtk.model.MeshMaterialsResult materialsAt(Double time) throws ApiException {
        return materialsAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 2d mesh's material map at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Return the 2d mesh's material map at a time.
     */
    public moe.tochi.osbtk.model.MeshMaterialsResult materialsAt(Object2dTimeOptions options) throws ApiException {
        return api.materialsAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time));
    }

    /**
     * Sample the 2d mesh's points at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d mesh's points at a time.
     */
    public moe.tochi.osbtk.model.PointListResult pointsAt(Double time) throws ApiException {
        return pointsAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d mesh's points at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2d mesh's points at a time.
     */
    public moe.tochi.osbtk.model.PointListResult pointsAt(Object2dTimeOptions options) throws ApiException {
        return api.pointsAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time));
    }

    /**
     * Flip the rotation of a 2d mesh state.
     *
     * @param state The state to update.
     *
     * @return Flip the rotation of a 2d mesh state.
     */
    public moe.tochi.osbtk.model.Object2dState rotationFlip(Object2dState state) throws ApiException {
        return rotationFlip(Mesh2dRotationFlipOptions.builder().state(state).build());
    }

    /**
     * Flip the rotation of a 2d mesh state.
     *
     * @param state The state to update.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Flip the rotation of a 2d mesh state.
     */
    public moe.tochi.osbtk.model.Object2dState rotationFlip(Object2dState state, Mesh2dRotationFlipOptions.Builder options) throws ApiException {
        return rotationFlip(options.state(state).build());
    }

    /**
     * Flip the rotation of a 2d mesh state.
     *
     * @param options A request to reflect a 2D mesh state across its local axes.
     *
     * @return Flip the rotation of a 2d mesh state.
     */
    public moe.tochi.osbtk.model.Object2dState rotationFlip(Mesh2dRotationFlipOptions options) throws ApiException {
        return api.rotationFlip(new Mesh2dRotationFlipRequest()
            .flip(options.flip)
            .state(options.state));
    }

    /**
     * Sample the 2d mesh's full sprite and mesh state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d mesh's full sprite and mesh state at a time.
     */
    public moe.tochi.osbtk.model.Mesh2dState stateAt(Double time) throws ApiException {
        return stateAt(Object2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d mesh's full sprite and mesh state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @return Sample the 2d mesh's full sprite and mesh state at a time.
     */
    public moe.tochi.osbtk.model.Mesh2dState stateAt(Object2dStateOptions options) throws ApiException {
        return api.stateAt(new Object2dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node2d.class, this.value))
            .time(options.time));
    }

    /**
     * Sample the 2d mesh's vertices at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d mesh's vertices at a time.
     */
    public moe.tochi.osbtk.model.PointListResult verticesAt(Double time) throws ApiException {
        return verticesAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d mesh's vertices at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2d mesh's vertices at a time.
     */
    public moe.tochi.osbtk.model.PointListResult verticesAt(Object2dTimeOptions options) throws ApiException {
        return api.verticesAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time));
    }
}
