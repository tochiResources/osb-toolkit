package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Sprite3dAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.Object3dAdditiveRequest;
import moe.tochi.osbtk.model.Object3dRequest;
import moe.tochi.osbtk.model.Object3dStateRequest;
import moe.tochi.osbtk.model.Object3dTimeRequest;
import moe.tochi.osbtk.model.Object3dWriteOsbRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.SorterType;
import moe.tochi.osbtk.model.Sprite3dConfigureRequest;
import moe.tochi.osbtk.model.Sprite3dInfo;
import moe.tochi.osbtk.model.Sprite3dState;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import moe.tochi.osbtk.client.Object3dAdditiveOptions;
import moe.tochi.osbtk.client.Object3dStateOptions;
import moe.tochi.osbtk.client.Object3dTimeOptions;
import moe.tochi.osbtk.client.Object3dWriteOsbOptions;
import moe.tochi.osbtk.client.Sprite3dConfigureOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Sprite3d` base client.
 */
public abstract class Sprite3d extends Node3d implements AutoCloseable {
    private final Sprite3dAPI api;

    /**
     * Creates a Sprite3d base client.
     *
     * @param configuration the client configuration
     * @param api the Sprite3d API
     * @param value the bound runtime value model
     */
    protected Sprite3d(ApiClient configuration, Sprite3dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.Node3dAPI(configuration), value);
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
     * Apply an additive-blend command to the 3d sprite.
     */
    public void additive() throws ApiException {
        additive(Object3dAdditiveOptions.builder().build());
    }

    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        additive(Object3dAdditiveOptions.builder().easing(easing).build());
    }

    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        additive(Object3dAdditiveOptions.builder().easing(easing).build());
    }

    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        additive(Object3dAdditiveOptions.builder().easing(easing).build());
    }

    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        additive(Object3dAdditiveOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        additive(Object3dAdditiveOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        additive(Object3dAdditiveOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        additive(Object3dAdditiveOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        additive(Object3dAdditiveOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        additive(Object3dAdditiveOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param additive Whether additive blending is enabled.
     */
    public void additive(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Boolean additive) throws ApiException {
        additive(Object3dAdditiveOptions.builder().easing(easing).startTime(startTime).endTime(endTime).additive(additive).build());
    }

    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param additive Whether additive blending is enabled.
     */
    public void additive(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Boolean additive) throws ApiException {
        additive(Object3dAdditiveOptions.builder().easing(easing).startTime(startTime).endTime(endTime).additive(additive).build());
    }

    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param additive Whether additive blending is enabled.
     */
    public void additive(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Boolean additive) throws ApiException {
        additive(Object3dAdditiveOptions.builder().easing(easing).startTime(startTime).endTime(endTime).additive(additive).build());
    }

    /**
     * Apply an additive-blend command to the 3d sprite.
     *
     * @param options An additive-blend mutation request for a 3D sprite.
     */
    public void additive(Object3dAdditiveOptions options) throws ApiException {
        api.additive(new Object3dAdditiveRequest()
            .additive(options.additive)
            .easing(options.easing)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .startTime(options.startTime));
    }

    /**
     * Return whether the 3d sprite is additive at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return whether the 3d sprite is additive at a time.
     */
    public boolean additiveAt(Double time) throws ApiException {
        return additiveAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Return whether the 3d sprite is additive at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Return whether the 3d sprite is additive at a time.
     */
    public boolean additiveAt(Object3dTimeOptions options) throws ApiException {
        return api.additiveAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Configure the 3d sprite's state and flags and return its information.
     *
     * @param options Update a 3D sprite's state, flags and texture.
     *
     * @return Configure the 3d sprite's state and flags and return its information.
     */
    public moe.tochi.osbtk.model.Sprite3dInfo configure(Sprite3dConfigureOptions options) throws ApiException {
        return api.configure(new Sprite3dConfigureRequest()
            .additive(options.additive)
            .color(options.color)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dimensions(options.dimensions)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .exclude(options.exclude)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .opacity(options.opacity)
            .orientation(options.orientation)
            .origin(options.origin)
            .pivot(options.pivot)
            .position(options.position)
            .rotation(options.rotation)
            .rotationX(options.rotationX)
            .rotationY(options.rotationY)
            .rotationZ(options.rotationZ)
            .scale(options.scale)
            .sortIndex(options.sortIndex)
            .sorter(options.sorter)
            .texturePath(options.texturePath)
            .zDepth(options.zDepth));
    }

    /**
     * Return the 3d sprite's depth-of-field fallback information at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 3d sprite's depth-of-field fallback information at a time.
     */
    public moe.tochi.osbtk.model.DOFSpriteInfo dofAt(Double time) throws ApiException {
        return dofAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 3d sprite's depth-of-field fallback information at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Return the 3d sprite's depth-of-field fallback information at a time.
     */
    public moe.tochi.osbtk.model.DOFSpriteInfo dofAt(Object3dTimeOptions options) throws ApiException {
        return api.dofAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time));
    }

    /**
     * Return the 3d sprite's identity, transform, texture and fallback information.
     *
     * @return Return the 3d sprite's identity, transform, texture and fallback information.
     */
    public moe.tochi.osbtk.model.Sprite3dInfo info() throws ApiException {
        return api.info(new Object3dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value)));
    }

    /**
     * Return the 3d sprite's level-of-detail fallback information at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 3d sprite's level-of-detail fallback information at a time.
     */
    public moe.tochi.osbtk.model.LODSpriteInfo lodAt(Double time) throws ApiException {
        return lodAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 3d sprite's level-of-detail fallback information at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Return the 3d sprite's level-of-detail fallback information at a time.
     */
    public moe.tochi.osbtk.model.LODSpriteInfo lodAt(Object3dTimeOptions options) throws ApiException {
        return api.lodAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time));
    }

    /**
     * Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    public moe.tochi.osbtk.model.Sprite3dState stateAt(Double time) throws ApiException {
        return stateAt(Object3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @return Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    public moe.tochi.osbtk.model.Sprite3dState stateAt(Object3dStateOptions options) throws ApiException {
        return api.stateAt(new Object3dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node3d.class, this.value))
            .time(options.time));
    }

    /**
     * Return the 3d sprite's active texture path at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 3d sprite's active texture path at a time.
     */
    public String texturePathAt(Double time) throws ApiException {
        return texturePathAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 3d sprite's active texture path at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Return the 3d sprite's active texture path at a time.
     */
    public String texturePathAt(Object3dTimeOptions options) throws ApiException {
        return api.texturePathAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Write the 3d sprite as .osb text.
     *
     * @return Write the 3d sprite as .osb text.
     */
    public String writeOsb() throws ApiException {
        return writeOsb(Object3dWriteOsbOptions.builder().build());
    }

    /**
     * Write the 3d sprite as .osb text.
     *
     * @param exportSettings Optional writer/export settings.
     *
     * @return Write the 3d sprite as .osb text.
     */
    public String writeOsb(ExportSettings exportSettings) throws ApiException {
        return writeOsb(Object3dWriteOsbOptions.builder().exportSettings(exportSettings).build());
    }

    /**
     * Write the 3d sprite as .osb text.
     *
     * @param options A `.osb` write request for a 3D object.
     *
     * @return Write the 3d sprite as .osb text.
     */
    public String writeOsb(Object3dWriteOsbOptions options) throws ApiException {
        return api.writeOsb(new Object3dWriteOsbRequest()
            .exportSettings(options.exportSettings)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))).getValue();
    }
}
