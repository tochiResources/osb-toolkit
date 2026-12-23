package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Line2dAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.Line2dConfigureRequest;
import moe.tochi.osbtk.model.Line2dInfo;
import moe.tochi.osbtk.model.Line2dState;
import moe.tochi.osbtk.model.Object2dRequest;
import moe.tochi.osbtk.model.Object2dStateRequest;
import moe.tochi.osbtk.model.Object2dTimeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.Line2dConfigureOptions;
import moe.tochi.osbtk.client.Object2dStateOptions;
import moe.tochi.osbtk.client.Object2dTimeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Line2d` base client.
 */
public abstract class Line2d extends Sprite2d implements AutoCloseable {
    private final Line2dAPI api;

    /**
     * Creates a Line2d base client.
     *
     * @param configuration the client configuration
     * @param api the Line2d API
     * @param value the bound runtime value model
     */
    protected Line2d(ApiClient configuration, Line2dAPI api, Object value) {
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
     * Set the 2d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @param options Set a 2D line's static configuration and geometry.
     *
     * @return Set the 2d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    public moe.tochi.osbtk.model.Line2dInfo configure(Line2dConfigureOptions options) throws ApiException {
        return api.configure(new Line2dConfigureRequest()
            .activeSpans(options.activeSpans)
            .bitmapSize(options.bitmapSize)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .dofSprites(options.dofSprites)
            .effects(options.effects)
            .end(options.end)
            .exclude(options.exclude)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .lodSprites(options.lodSprites)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .origin(options.origin)
            .start(options.start)
            .texturePath(options.texturePath)
            .thickness(options.thickness));
    }

    /**
     * Sample the 2d line's end point at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d line's end point at a time.
     */
    public moe.tochi.osbtk.model.Vector2 endAt(Double time) throws ApiException {
        return endAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d line's end point at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2d line's end point at a time.
     */
    public moe.tochi.osbtk.model.Vector2 endAt(Object2dTimeOptions options) throws ApiException {
        return api.endAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Return the 2d line's identity, sprite, endpoint and thickness information.
     *
     * @return Return the 2d line's identity, sprite, endpoint and thickness information.
     */
    public moe.tochi.osbtk.model.Line2dInfo info() throws ApiException {
        return api.info(new Object2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Sample the 2d line's start point at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d line's start point at a time.
     */
    public moe.tochi.osbtk.model.Vector2 startAt(Double time) throws ApiException {
        return startAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d line's start point at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2d line's start point at a time.
     */
    public moe.tochi.osbtk.model.Vector2 startAt(Object2dTimeOptions options) throws ApiException {
        return api.startAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2d line's full sprite and line state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d line's full sprite and line state at a time.
     */
    public moe.tochi.osbtk.model.Line2dState stateAt(Double time) throws ApiException {
        return stateAt(Object2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d line's full sprite and line state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @return Sample the 2d line's full sprite and line state at a time.
     */
    public moe.tochi.osbtk.model.Line2dState stateAt(Object2dStateOptions options) throws ApiException {
        return api.stateAt(new Object2dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node2d.class, this.value))
            .time(options.time));
    }

    /**
     * Sample the 2d line's thickness at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d line's thickness at a time.
     */
    public double thicknessAt(Double time) throws ApiException {
        return thicknessAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d line's thickness at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2d line's thickness at a time.
     */
    public double thicknessAt(Object2dTimeOptions options) throws ApiException {
        return api.thicknessAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }
}
