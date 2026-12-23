package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Triangle2dAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.Object2dRequest;
import moe.tochi.osbtk.model.Object2dStateRequest;
import moe.tochi.osbtk.model.Object2dTimeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.PointListResult;
import moe.tochi.osbtk.model.Triangle2dConfigureRequest;
import moe.tochi.osbtk.model.Triangle2dInfo;
import moe.tochi.osbtk.model.Triangle2dState;
import moe.tochi.osbtk.client.Object2dStateOptions;
import moe.tochi.osbtk.client.Object2dTimeOptions;
import moe.tochi.osbtk.client.Triangle2dConfigureOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Triangle2d` base client.
 */
public abstract class Triangle2d extends Sprite2d implements AutoCloseable {
    private final Triangle2dAPI api;

    /**
     * Creates a Triangle2d base client.
     *
     * @param configuration the client configuration
     * @param api the Triangle2d API
     * @param value the bound runtime value model
     */
    protected Triangle2d(ApiClient configuration, Triangle2dAPI api, Object value) {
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
     * Set the 2d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @param options Set a 2D triangle's static configuration and geometry.
     *
     * @return Set the 2d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    public moe.tochi.osbtk.model.Triangle2dInfo configure(Triangle2dConfigureOptions options) throws ApiException {
        return api.configure(new Triangle2dConfigureRequest()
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
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .origin(options.origin)
            .points(options.points)
            .texturePath(options.texturePath));
    }

    /**
     * Return the 2d triangle's identity, sprite, points and bitmap-size information.
     *
     * @return Return the 2d triangle's identity, sprite, points and bitmap-size information.
     */
    public moe.tochi.osbtk.model.Triangle2dInfo info() throws ApiException {
        return api.info(new Object2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Sample the 2d triangle's points at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d triangle's points at a time.
     */
    public moe.tochi.osbtk.model.PointListResult pointsAt(Double time) throws ApiException {
        return pointsAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d triangle's points at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2d triangle's points at a time.
     */
    public moe.tochi.osbtk.model.PointListResult pointsAt(Object2dTimeOptions options) throws ApiException {
        return api.pointsAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time));
    }

    /**
     * Sample the 2d triangle's full sprite and triangle state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d triangle's full sprite and triangle state at a time.
     */
    public moe.tochi.osbtk.model.Triangle2dState stateAt(Double time) throws ApiException {
        return stateAt(Object2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d triangle's full sprite and triangle state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @return Sample the 2d triangle's full sprite and triangle state at a time.
     */
    public moe.tochi.osbtk.model.Triangle2dState stateAt(Object2dStateOptions options) throws ApiException {
        return api.stateAt(new Object2dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node2d.class, this.value))
            .time(options.time));
    }
}
