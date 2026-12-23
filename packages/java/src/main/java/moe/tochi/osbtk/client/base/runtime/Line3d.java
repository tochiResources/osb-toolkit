package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Line3dAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.Line3dConfigureRequest;
import moe.tochi.osbtk.model.Line3dInfo;
import moe.tochi.osbtk.model.Line3dState;
import moe.tochi.osbtk.model.Object3dRequest;
import moe.tochi.osbtk.model.Object3dStateRequest;
import moe.tochi.osbtk.model.Object3dTimeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.SorterType;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.client.Line3dConfigureOptions;
import moe.tochi.osbtk.client.Object3dStateOptions;
import moe.tochi.osbtk.client.Object3dTimeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Line3d` base client.
 */
public abstract class Line3d extends Sprite3d implements AutoCloseable {
    private final Line3dAPI api;

    /**
     * Creates a Line3d base client.
     *
     * @param configuration the client configuration
     * @param api the Line3d API
     * @param value the bound runtime value model
     */
    protected Line3d(ApiClient configuration, Line3dAPI api, Object value) {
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
     * Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @param options Set a 3D line's static configuration and geometry.
     *
     * @return Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    public moe.tochi.osbtk.model.Line3dInfo configure(Line3dConfigureOptions options) throws ApiException {
        return api.configure(new Line3dConfigureRequest()
            .activeSpans(options.activeSpans)
            .bitmapSize(options.bitmapSize)
            .capOverlap(options.capOverlap)
            .capSprite(options.capSprite)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .dofSprites(options.dofSprites)
            .edgeOverlap(options.edgeOverlap)
            .edgeSprite(options.edgeSprite)
            .effects(options.effects)
            .enableEndCap(options.enableEndCap)
            .enableStartCap(options.enableStartCap)
            .end(options.end)
            .endThickness(options.endThickness)
            .exclude(options.exclude)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .lodSprites(options.lodSprites)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .orientedCaps(options.orientedCaps)
            .origin(options.origin)
            .pivot(options.pivot)
            .sortIndex(options.sortIndex)
            .sorter(options.sorter)
            .start(options.start)
            .startThickness(options.startThickness)
            .texturePath(options.texturePath)
            .thickness(options.thickness)
            .zDepth(options.zDepth));
    }

    /**
     * Sample the 3d line's end point at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d line's end point at a time.
     */
    public moe.tochi.osbtk.model.Vector3 endAt(Double time) throws ApiException {
        return endAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d line's end point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 3d line's end point at a time.
     */
    public moe.tochi.osbtk.model.Vector3 endAt(Object3dTimeOptions options) throws ApiException {
        return api.endAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Return the 3d line's identity, sprite, endpoint and thickness information.
     *
     * @return Return the 3d line's identity, sprite, endpoint and thickness information.
     */
    public moe.tochi.osbtk.model.Line3dInfo info() throws ApiException {
        return api.info(new Object3dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value)));
    }

    /**
     * Sample the 3d line's start point at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d line's start point at a time.
     */
    public moe.tochi.osbtk.model.Vector3 startAt(Double time) throws ApiException {
        return startAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d line's start point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 3d line's start point at a time.
     */
    public moe.tochi.osbtk.model.Vector3 startAt(Object3dTimeOptions options) throws ApiException {
        return api.startAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 3d line's full sprite and line state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d line's full sprite and line state at a time.
     */
    public moe.tochi.osbtk.model.Line3dState stateAt(Double time) throws ApiException {
        return stateAt(Object3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d line's full sprite and line state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @return Sample the 3d line's full sprite and line state at a time.
     */
    public moe.tochi.osbtk.model.Line3dState stateAt(Object3dStateOptions options) throws ApiException {
        return api.stateAt(new Object3dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node3d.class, this.value))
            .time(options.time));
    }

    /**
     * Sample the 3d line's thickness at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d line's thickness at a time.
     */
    public double thicknessAt(Double time) throws ApiException {
        return thicknessAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d line's thickness at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 3d line's thickness at a time.
     */
    public double thicknessAt(Object3dTimeOptions options) throws ApiException {
        return api.thicknessAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }
}
