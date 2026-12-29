package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Triangle3dAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.Object3dRequest;
import moe.tochi.osbtk.model.Object3dStateRequest;
import moe.tochi.osbtk.model.Object3dTimeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.PointListResult;
import moe.tochi.osbtk.model.SorterType;
import moe.tochi.osbtk.model.Triangle3dConfigureRequest;
import moe.tochi.osbtk.model.Triangle3dInfo;
import moe.tochi.osbtk.model.Triangle3dState;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.client.Object3dStateOptions;
import moe.tochi.osbtk.client.Object3dTimeOptions;
import moe.tochi.osbtk.client.Triangle3dConfigureOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Triangle3d` base client.
 */
public abstract class Triangle3d extends Sprite3d implements AutoCloseable {
    private final Triangle3dAPI api;

    /**
     * Creates a Triangle3d base client.
     *
     * @param configuration the client configuration
     * @param api the Triangle3d API
     * @param value the bound runtime value model
     */
    protected Triangle3d(ApiClient configuration, Triangle3dAPI api, Object value) {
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
     * Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @param options Set a 3D triangle's static configuration and geometry.
     *
     * @return Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    public moe.tochi.osbtk.model.Triangle3dInfo configure(Triangle3dConfigureOptions options) throws ApiException {
        return api.configure(new Triangle3dConfigureRequest()
            .activeSpans(options.activeSpans)
            .bitmapSize(options.bitmapSize)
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
            .origin(options.origin)
            .pivot(options.pivot)
            .points(options.points)
            .sortIndex(options.sortIndex)
            .sorter(options.sorter)
            .texturePath(options.texturePath)
            .zDepth(options.zDepth));
    }

    /**
     * Return the 3d triangle's identity, sprite, points and bitmap-size information.
     *
     * @return Return the 3d triangle's identity, sprite, points and bitmap-size information.
     */
    public moe.tochi.osbtk.model.Triangle3dInfo info() throws ApiException {
        return api.info(new Object3dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value)));
    }

    /**
     * Sample the 3d triangle's points at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d triangle's points at a time.
     */
    public moe.tochi.osbtk.model.PointListResult pointsAt(Double time) throws ApiException {
        return pointsAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d triangle's points at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 3d triangle's points at a time.
     */
    public moe.tochi.osbtk.model.PointListResult pointsAt(Object3dTimeOptions options) throws ApiException {
        return api.pointsAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time));
    }

    /**
     * Sample the 3d triangle's full sprite and triangle state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d triangle's full sprite and triangle state at a time.
     */
    public moe.tochi.osbtk.model.Triangle3dState stateAt(Double time) throws ApiException {
        return stateAt(Object3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d triangle's full sprite and triangle state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @return Sample the 3d triangle's full sprite and triangle state at a time.
     */
    public moe.tochi.osbtk.model.Triangle3dState stateAt(Object3dStateOptions options) throws ApiException {
        return api.stateAt(new Object3dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node3d.class, this.value))
            .time(options.time));
    }
}
