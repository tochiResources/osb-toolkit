package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Camera2dAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.Camera2dConfigureRequest;
import moe.tochi.osbtk.model.Camera2dDistanceRequest;
import moe.tochi.osbtk.model.Camera2dInfo;
import moe.tochi.osbtk.model.Camera2dRequest;
import moe.tochi.osbtk.model.Camera2dState;
import moe.tochi.osbtk.model.Camera2dStateRequest;
import moe.tochi.osbtk.model.Camera2dTimeRequest;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.LodSampleResult;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.WorldDofResult;
import moe.tochi.osbtk.client.Camera2dConfigureOptions;
import moe.tochi.osbtk.client.Camera2dDistanceOptions;
import moe.tochi.osbtk.client.Camera2dStateOptions;
import moe.tochi.osbtk.client.Camera2dTimeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Camera2d` base client.
 */
public abstract class Camera2d extends Node2d implements AutoCloseable {
    private final Camera2dAPI api;

    /**
     * Creates a Camera2d base client.
     *
     * @param configuration the client configuration
     * @param api the Camera2d API
     * @param value the bound runtime value model
     */
    protected Camera2d(ApiClient configuration, Camera2dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.Node2dAPI(configuration), value);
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
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return The sampled 2D camera
     */
    public moe.tochi.osbtk.model.Camera2dState stateAt(Double time) throws ApiException {
        return stateAt(Camera2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param options A request to sample a 2D camera.
     *
     * @return The sampled 2D camera
     */
    public moe.tochi.osbtk.model.Camera2dState stateAt(Camera2dStateOptions options) throws ApiException {
        return api.stateAt(new Camera2dStateRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera2d.class, this.value))
            .time(options.time));
    }

    /**
     * Sample the 2d camera's anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d camera's anchor at a time.
     */
    public moe.tochi.osbtk.model.Vector2 anchorAt(Double time) throws ApiException {
        return anchorAt(Camera2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d camera's anchor at a time.
     *
     * @param options A 2D camera time request.
     *
     * @return Sample the 2d camera's anchor at a time.
     */
    public moe.tochi.osbtk.model.Vector2 anchorAt(Camera2dTimeOptions options) throws ApiException {
        return api.anchorAt(new Camera2dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2d camera's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d camera's color at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorAt(Double time) throws ApiException {
        return colorAt(Camera2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d camera's color at a time.
     *
     * @param options A 2D camera time request.
     *
     * @return Sample the 2d camera's color at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorAt(Camera2dTimeOptions options) throws ApiException {
        return api.colorAt(new Camera2dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Set the 2d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @param options Set a 2D camera's static configuration.
     *
     * @return Set the 2d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    public moe.tochi.osbtk.model.Camera2dInfo configure(Camera2dConfigureOptions options) throws ApiException {
        return api.configure(new Camera2dConfigureRequest()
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
            .origin(options.origin));
    }

    /**
     * Sample depth-of-field opacity and blur for a 2d camera distance.
     *
     * @param distance The distance in world units.
     *
     * @return Sample depth-of-field opacity and blur for a 2d camera distance.
     */
    public moe.tochi.osbtk.model.WorldDofResult dofAt(Double distance) throws ApiException {
        return dofAt(Camera2dDistanceOptions.builder().distance(distance).build());
    }

    /**
     * Sample depth-of-field opacity and blur for a 2d camera distance.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @return Sample depth-of-field opacity and blur for a 2d camera distance.
     */
    public moe.tochi.osbtk.model.WorldDofResult dofAt(Camera2dDistanceOptions options) throws ApiException {
        return api.dofAt(new Camera2dDistanceRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera2d.class, this.value))
            .distance(options.distance));
    }

    /**
     * Return the 2d camera's identity, transform and projection information.
     *
     * @return Return the 2d camera's identity, transform and projection information.
     */
    public moe.tochi.osbtk.model.Camera2dInfo info() throws ApiException {
        return api.info(new Camera2dRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera2d.class, this.value)));
    }

    /**
     * Select the 2d camera LOD level for a distance.
     *
     * @param distance The distance in world units.
     *
     * @return Select the 2d camera LOD level for a distance.
     */
    public moe.tochi.osbtk.model.LodSampleResult lodAt(Double distance) throws ApiException {
        return lodAt(Camera2dDistanceOptions.builder().distance(distance).build());
    }

    /**
     * Select the 2d camera LOD level for a distance.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @return Select the 2d camera LOD level for a distance.
     */
    public moe.tochi.osbtk.model.LodSampleResult lodAt(Camera2dDistanceOptions options) throws ApiException {
        return api.lodAt(new Camera2dDistanceRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera2d.class, this.value))
            .distance(options.distance));
    }

    /**
     * Sample the 2d camera's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d camera's opacity at a time.
     */
    public double opacityAt(Double time) throws ApiException {
        return opacityAt(Camera2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d camera's opacity at a time.
     *
     * @param options A 2D camera time request.
     *
     * @return Sample the 2d camera's opacity at a time.
     */
    public double opacityAt(Camera2dTimeOptions options) throws ApiException {
        return api.opacityAt(new Camera2dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2d camera's position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d camera's position at a time.
     */
    public moe.tochi.osbtk.model.Vector2 positionAt(Double time) throws ApiException {
        return positionAt(Camera2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d camera's position at a time.
     *
     * @param options A 2D camera time request.
     *
     * @return Sample the 2d camera's position at a time.
     */
    public moe.tochi.osbtk.model.Vector2 positionAt(Camera2dTimeOptions options) throws ApiException {
        return api.positionAt(new Camera2dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2d camera's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d camera's rotation at a time.
     */
    public double rotationAt(Double time) throws ApiException {
        return rotationAt(Camera2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d camera's rotation at a time.
     *
     * @param options A 2D camera time request.
     *
     * @return Sample the 2d camera's rotation at a time.
     */
    public double rotationAt(Camera2dTimeOptions options) throws ApiException {
        return api.rotationAt(new Camera2dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2d camera's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d camera's world position at a time.
     */
    public moe.tochi.osbtk.model.Vector2 worldPositionAt(Double time) throws ApiException {
        return worldPositionAt(Camera2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d camera's world position at a time.
     *
     * @param options A 2D camera time request.
     *
     * @return Sample the 2d camera's world position at a time.
     */
    public moe.tochi.osbtk.model.Vector2 worldPositionAt(Camera2dTimeOptions options) throws ApiException {
        return api.worldPositionAt(new Camera2dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2d camera's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d camera's world rotation at a time.
     */
    public double worldRotationAt(Double time) throws ApiException {
        return worldRotationAt(Camera2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d camera's world rotation at a time.
     *
     * @param options A 2D camera time request.
     *
     * @return Sample the 2d camera's world rotation at a time.
     */
    public double worldRotationAt(Camera2dTimeOptions options) throws ApiException {
        return api.worldRotationAt(new Camera2dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2d camera's zoom at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d camera's zoom at a time.
     */
    public moe.tochi.osbtk.model.Vector2 zoomAt(Double time) throws ApiException {
        return zoomAt(Camera2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d camera's zoom at a time.
     *
     * @param options A 2D camera time request.
     *
     * @return Sample the 2d camera's zoom at a time.
     */
    public moe.tochi.osbtk.model.Vector2 zoomAt(Camera2dTimeOptions options) throws ApiException {
        return api.zoomAt(new Camera2dTimeRequest()
            .camera(bindValue(moe.tochi.osbtk.model.Camera2d.class, this.value))
            .time(options.time)).getValue();
    }
}
