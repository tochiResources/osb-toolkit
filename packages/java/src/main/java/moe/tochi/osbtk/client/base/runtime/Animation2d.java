package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Animation2dAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.Animation2dConfigureRequest;
import moe.tochi.osbtk.model.Animation2dInfo;
import moe.tochi.osbtk.model.Animation2dState;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.IntResult;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.Object2dRequest;
import moe.tochi.osbtk.model.Object2dStateRequest;
import moe.tochi.osbtk.model.Object2dTimeRequest;
import moe.tochi.osbtk.model.OptionalStringResult;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.client.Animation2dConfigureOptions;
import moe.tochi.osbtk.client.Object2dStateOptions;
import moe.tochi.osbtk.client.Object2dTimeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Animation2d` base client.
 */
public abstract class Animation2d extends Sprite2d implements AutoCloseable {
    private final Animation2dAPI api;

    /**
     * Creates a Animation2d base client.
     *
     * @param configuration the client configuration
     * @param api the Animation2d API
     * @param value the bound runtime value model
     */
    protected Animation2d(ApiClient configuration, Animation2dAPI api, Object value) {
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
     * Return the 2d animation's active frame index at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 2d animation's active frame index at a time.
     */
    public moe.tochi.osbtk.model.IntResult animationFrameAt(Double time) throws ApiException {
        return animationFrameAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 2d animation's active frame index at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Return the 2d animation's active frame index at a time.
     */
    public moe.tochi.osbtk.model.IntResult animationFrameAt(Object2dTimeOptions options) throws ApiException {
        return api.animationFrameAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time));
    }

    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 2d animation's active frame texture path at a time.
     */
    public moe.tochi.osbtk.model.OptionalStringResult animationFrameTexturePathAt(Double time) throws ApiException {
        return animationFrameTexturePathAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Return the 2d animation's active frame texture path at a time.
     */
    public moe.tochi.osbtk.model.OptionalStringResult animationFrameTexturePathAt(Object2dTimeOptions options) throws ApiException {
        return api.animationFrameTexturePathAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time));
    }

    /**
     * Set the 2d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @param options Set a 2D animation's static configuration.
     *
     * @return Set the 2d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    public moe.tochi.osbtk.model.Animation2dInfo configure(Animation2dConfigureOptions options) throws ApiException {
        return api.configure(new Animation2dConfigureRequest()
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
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .origin(options.origin)
            .texturePath(options.texturePath));
    }

    /**
     * Return the effective end time of the 2d animation sprite.
     *
     * @return Return the effective end time of the 2d animation sprite.
     */
    public double endTime() throws ApiException {
        return api.endTime(new Object2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))).getValue();
    }

    /**
     * Return the 2d animation frame active at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 2d animation frame active at a time.
     */
    public moe.tochi.osbtk.model.IntResult frameAt(Double time) throws ApiException {
        return frameAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 2d animation frame active at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Return the 2d animation frame active at a time.
     */
    public moe.tochi.osbtk.model.IntResult frameAt(Object2dTimeOptions options) throws ApiException {
        return api.frameAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time));
    }

    /**
     * Return the 2d animation sprite's identity, animation and frame information.
     *
     * @return Return the 2d animation sprite's identity, animation and frame information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo info() throws ApiException {
        return api.info(new Object2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Return one 2d animation loop duration in milliseconds.
     *
     * @return Return one 2d animation loop duration in milliseconds.
     */
    public double loopDuration() throws ApiException {
        return api.loopDuration(new Object2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))).getValue();
    }

    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d animation sprite's state at a time.
     */
    public moe.tochi.osbtk.model.Animation2dState stateAt(Double time) throws ApiException {
        return stateAt(Object2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @return Sample the 2d animation sprite's state at a time.
     */
    public moe.tochi.osbtk.model.Animation2dState stateAt(Object2dStateOptions options) throws ApiException {
        return api.stateAt(new Object2dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node2d.class, this.value))
            .time(options.time));
    }
}
