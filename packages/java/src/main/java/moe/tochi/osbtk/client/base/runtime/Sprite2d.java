package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Sprite2dAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.Object2dAdditiveRequest;
import moe.tochi.osbtk.model.Object2dRequest;
import moe.tochi.osbtk.model.Object2dStateRequest;
import moe.tochi.osbtk.model.Object2dTimeRequest;
import moe.tochi.osbtk.model.Object2dWriteOsbRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Sprite2dConfigureRequest;
import moe.tochi.osbtk.model.Sprite2dInfo;
import moe.tochi.osbtk.model.Sprite2dState;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.Object2dAdditiveOptions;
import moe.tochi.osbtk.client.Object2dStateOptions;
import moe.tochi.osbtk.client.Object2dTimeOptions;
import moe.tochi.osbtk.client.Object2dWriteOsbOptions;
import moe.tochi.osbtk.client.Sprite2dConfigureOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Sprite2d` base client.
 */
public abstract class Sprite2d extends Node2d implements AutoCloseable {
    private final Sprite2dAPI api;

    /**
     * Creates a Sprite2d base client.
     *
     * @param configuration the client configuration
     * @param api the Sprite2d API
     * @param value the bound runtime value model
     */
    protected Sprite2d(ApiClient configuration, Sprite2dAPI api, Object value) {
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
     * Apply an additive-blend command to the 2d sprite.
     */
    public void additive() throws ApiException {
        additive(Object2dAdditiveOptions.builder().build());
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param easing The easing function.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        additive(Object2dAdditiveOptions.builder().easing(easing).build());
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param easing The easing function.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        additive(Object2dAdditiveOptions.builder().easing(easing).build());
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param easing The easing function.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        additive(Object2dAdditiveOptions.builder().easing(easing).build());
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        additive(Object2dAdditiveOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        additive(Object2dAdditiveOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        additive(Object2dAdditiveOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        additive(Object2dAdditiveOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        additive(Object2dAdditiveOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        additive(Object2dAdditiveOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param additive Whether additive blending is enabled.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Boolean additive) throws ApiException {
        additive(Object2dAdditiveOptions.builder().easing(easing).startTime(startTime).endTime(endTime).additive(additive).build());
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param additive Whether additive blending is enabled.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Boolean additive) throws ApiException {
        additive(Object2dAdditiveOptions.builder().easing(easing).startTime(startTime).endTime(endTime).additive(additive).build());
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param additive Whether additive blending is enabled.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Boolean additive) throws ApiException {
        additive(Object2dAdditiveOptions.builder().easing(easing).startTime(startTime).endTime(endTime).additive(additive).build());
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param options An additive-blend mutation request for a 2D sprite.
     */
    public void additive(Object2dAdditiveOptions options) throws ApiException {
        api.additive(new Object2dAdditiveRequest()
            .additive(options.additive)
            .easing(options.easing)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .startTime(options.startTime));
    }

    /**
     * Return whether the 2d sprite is additive at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return whether the 2d sprite is additive at a time.
     */
    public boolean additiveAt(Double time) throws ApiException {
        return additiveAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Return whether the 2d sprite is additive at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Return whether the 2d sprite is additive at a time.
     */
    public boolean additiveAt(Object2dTimeOptions options) throws ApiException {
        return api.additiveAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Configure the 2d sprite's state and flags and return its information.
     *
     * @param options Update a 2D sprite's state, flags and texture.
     *
     * @return Configure the 2d sprite's state and flags and return its information.
     */
    public moe.tochi.osbtk.model.Sprite2dInfo configure(Sprite2dConfigureOptions options) throws ApiException {
        return api.configure(new Sprite2dConfigureRequest()
            .additive(options.additive)
            .anchor(options.anchor)
            .color(options.color)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .exclude(options.exclude)
            .flipH(options.flipH)
            .flipV(options.flipV)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .opacity(options.opacity)
            .origin(options.origin)
            .position(options.position)
            .rotation(options.rotation)
            .scale(options.scale)
            .texturePath(options.texturePath));
    }

    /**
     * Return the 2d sprite's depth-of-field fallback information at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 2d sprite's depth-of-field fallback information at a time.
     */
    public moe.tochi.osbtk.model.DOFSpriteInfo dofAt(Double time) throws ApiException {
        return dofAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 2d sprite's depth-of-field fallback information at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Return the 2d sprite's depth-of-field fallback information at a time.
     */
    public moe.tochi.osbtk.model.DOFSpriteInfo dofAt(Object2dTimeOptions options) throws ApiException {
        return api.dofAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time));
    }

    /**
     * Return the 2d sprite's identity, transform, texture and fallback information.
     *
     * @return Return the 2d sprite's identity, transform, texture and fallback information.
     */
    public moe.tochi.osbtk.model.Sprite2dInfo info() throws ApiException {
        return api.info(new Object2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Return the 2d sprite's level-of-detail fallback information at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 2d sprite's level-of-detail fallback information at a time.
     */
    public moe.tochi.osbtk.model.LODSpriteInfo lodAt(Double time) throws ApiException {
        return lodAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 2d sprite's level-of-detail fallback information at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Return the 2d sprite's level-of-detail fallback information at a time.
     */
    public moe.tochi.osbtk.model.LODSpriteInfo lodAt(Object2dTimeOptions options) throws ApiException {
        return api.lodAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time));
    }

    /**
     * Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    public moe.tochi.osbtk.model.Sprite2dState stateAt(Double time) throws ApiException {
        return stateAt(Object2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @return Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    public moe.tochi.osbtk.model.Sprite2dState stateAt(Object2dStateOptions options) throws ApiException {
        return api.stateAt(new Object2dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node2d.class, this.value))
            .time(options.time));
    }

    /**
     * Return the 2d sprite's active texture path at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 2d sprite's active texture path at a time.
     */
    public String texturePathAt(Double time) throws ApiException {
        return texturePathAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 2d sprite's active texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Return the 2d sprite's active texture path at a time.
     */
    public String texturePathAt(Object2dTimeOptions options) throws ApiException {
        return api.texturePathAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Write the 2d sprite as .osb text.
     *
     * @return Write the 2d sprite as .osb text.
     */
    public String writeOsb() throws ApiException {
        return writeOsb(Object2dWriteOsbOptions.builder().build());
    }

    /**
     * Write the 2d sprite as .osb text.
     *
     * @param exportSettings Optional writer/export settings.
     *
     * @return Write the 2d sprite as .osb text.
     */
    public String writeOsb(ExportSettings exportSettings) throws ApiException {
        return writeOsb(Object2dWriteOsbOptions.builder().exportSettings(exportSettings).build());
    }

    /**
     * Write the 2d sprite as .osb text.
     *
     * @param options A `.osb` write request for a 2D object.
     *
     * @return Write the 2d sprite as .osb text.
     */
    public String writeOsb(Object2dWriteOsbOptions options) throws ApiException {
        return api.writeOsb(new Object2dWriteOsbRequest()
            .exportSettings(options.exportSettings)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))).getValue();
    }
}
