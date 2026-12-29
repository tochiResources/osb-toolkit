package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Animation3dAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.Animation3dConfigureRequest;
import moe.tochi.osbtk.model.Animation3dInfo;
import moe.tochi.osbtk.model.Animation3dState;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.IntResult;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.Object3dRequest;
import moe.tochi.osbtk.model.Object3dStateRequest;
import moe.tochi.osbtk.model.Object3dTimeRequest;
import moe.tochi.osbtk.model.OptionalStringResult;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.SorterType;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.client.Animation3dConfigureOptions;
import moe.tochi.osbtk.client.Object3dStateOptions;
import moe.tochi.osbtk.client.Object3dTimeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Animation3d` base client.
 */
public abstract class Animation3d extends Sprite3d implements AutoCloseable {
    private final Animation3dAPI api;

    /**
     * Creates a Animation3d base client.
     *
     * @param configuration the client configuration
     * @param api the Animation3d API
     * @param value the bound runtime value model
     */
    protected Animation3d(ApiClient configuration, Animation3dAPI api, Object value) {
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
     * Return the 3d animation's active frame index at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 3d animation's active frame index at a time.
     */
    public moe.tochi.osbtk.model.IntResult animationFrameAt(Double time) throws ApiException {
        return animationFrameAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 3d animation's active frame index at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Return the 3d animation's active frame index at a time.
     */
    public moe.tochi.osbtk.model.IntResult animationFrameAt(Object3dTimeOptions options) throws ApiException {
        return api.animationFrameAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time));
    }

    /**
     * Return the 3d animation's active frame texture path at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 3d animation's active frame texture path at a time.
     */
    public moe.tochi.osbtk.model.OptionalStringResult animationFrameTexturePathAt(Double time) throws ApiException {
        return animationFrameTexturePathAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 3d animation's active frame texture path at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Return the 3d animation's active frame texture path at a time.
     */
    public moe.tochi.osbtk.model.OptionalStringResult animationFrameTexturePathAt(Object3dTimeOptions options) throws ApiException {
        return api.animationFrameTexturePathAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time));
    }

    /**
     * Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @param options Set a 3D animation's static configuration.
     *
     * @return Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    public moe.tochi.osbtk.model.Animation3dInfo configure(Animation3dConfigureOptions options) throws ApiException {
        return api.configure(new Animation3dConfigureRequest()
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
            .origin(options.origin)
            .pivot(options.pivot)
            .sortIndex(options.sortIndex)
            .sorter(options.sorter)
            .texturePath(options.texturePath)
            .zDepth(options.zDepth));
    }

    /**
     * Return the effective end time of the 3d animation sprite.
     *
     * @return Return the effective end time of the 3d animation sprite.
     */
    public double endTime() throws ApiException {
        return api.endTime(new Object3dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))).getValue();
    }

    /**
     * Return the 3d animation frame active at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 3d animation frame active at a time.
     */
    public moe.tochi.osbtk.model.IntResult frameAt(Double time) throws ApiException {
        return frameAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 3d animation frame active at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Return the 3d animation frame active at a time.
     */
    public moe.tochi.osbtk.model.IntResult frameAt(Object3dTimeOptions options) throws ApiException {
        return api.frameAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time));
    }

    /**
     * Return the 3d animation sprite's identity, animation and frame information.
     *
     * @return Return the 3d animation sprite's identity, animation and frame information.
     */
    public moe.tochi.osbtk.model.Animation3dInfo info() throws ApiException {
        return api.info(new Object3dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value)));
    }

    /**
     * Return one 3d animation loop duration in milliseconds.
     *
     * @return Return one 3d animation loop duration in milliseconds.
     */
    public double loopDuration() throws ApiException {
        return api.loopDuration(new Object3dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))).getValue();
    }

    /**
     * Sample the 3d animation sprite's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d animation sprite's state at a time.
     */
    public moe.tochi.osbtk.model.Animation3dState stateAt(Double time) throws ApiException {
        return stateAt(Object3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d animation sprite's state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @return Sample the 3d animation sprite's state at a time.
     */
    public moe.tochi.osbtk.model.Animation3dState stateAt(Object3dStateOptions options) throws ApiException {
        return api.stateAt(new Object3dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node3d.class, this.value))
            .time(options.time));
    }
}
