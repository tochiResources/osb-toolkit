package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.EffectLayer3dAPI;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.EffectLayer3dAddEffectsRequest;
import moe.tochi.osbtk.model.EffectLayer3dAddRequest;
import moe.tochi.osbtk.model.EffectLayer3dGetEffectsRequest;
import moe.tochi.osbtk.model.EffectLayer3dGetRequest;
import moe.tochi.osbtk.model.EffectLayer3dRemoveEffectsRequest;
import moe.tochi.osbtk.model.EffectLayer3dRemoveRequest;
import moe.tochi.osbtk.model.EffectsResult;
import moe.tochi.osbtk.client.EffectLayer3dAddEffectsOptions;
import moe.tochi.osbtk.client.EffectLayer3dAddOptions;
import moe.tochi.osbtk.client.EffectLayer3dGetOptions;
import moe.tochi.osbtk.client.EffectLayer3dRemoveEffectsOptions;
import moe.tochi.osbtk.client.EffectLayer3dRemoveOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `EffectLayer3d` base client.
 */
public abstract class EffectLayer3d extends Layer3d implements AutoCloseable {
    private final EffectLayer3dAPI api;

    /**
     * Creates a EffectLayer3d base client.
     *
     * @param configuration the client configuration
     * @param api the EffectLayer3d API
     * @param value the bound runtime value model
     */
    protected EffectLayer3d(ApiClient configuration, EffectLayer3dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.Layer3dAPI(configuration), value);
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
     * Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
     *
     * @param effect The effect to add.
     *
     * @return Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
     */
    public moe.tochi.osbtk.model.Effect addEffect(Effect effect) throws ApiException {
        return addEffect(EffectLayer3dAddOptions.builder().effect(effect).build());
    }

    /**
     * Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
     *
     * @param effect The effect to add.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
     */
    public moe.tochi.osbtk.model.Effect addEffect(Effect effect, EffectLayer3dAddOptions.Builder options) throws ApiException {
        return addEffect(options.effect(effect).build());
    }

    /**
     * Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
     *
     * @param options Add one effect to a 3D layer (`EffectLayer3d.addEffect`).
     *
     * @return Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
     */
    public moe.tochi.osbtk.model.Effect addEffect(EffectLayer3dAddOptions options) throws ApiException {
        return api.addEffect(new EffectLayer3dAddRequest()
            .effect(options.effect)
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value)));
    }

    /**
     * Add several effects to a 3D effect layer and return its effects.
     *
     * @param effects The effects to add.
     *
     * @return Add several effects to a 3D effect layer and return its effects.
     */
    public moe.tochi.osbtk.model.EffectsResult addEffects(List<Effect> effects) throws ApiException {
        return addEffects(EffectLayer3dAddEffectsOptions.builder().effects(effects).build());
    }

    /**
     * Add several effects to a 3D effect layer and return its effects.
     *
     * @param options Add several effects to a 3D layer (`EffectLayer3d.addEffects`).
     *
     * @return Add several effects to a 3D effect layer and return its effects.
     */
    public moe.tochi.osbtk.model.EffectsResult addEffects(EffectLayer3dAddEffectsOptions options) throws ApiException {
        return api.addEffects(new EffectLayer3dAddEffectsRequest()
            .effects(options.effects)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value)));
    }

    /**
     * Look up one effect on a 3D effect layer by index.
     *
     * @param index The effect index to look up.
     *
     * @return Look up one effect on a 3D effect layer by index.
     */
    public moe.tochi.osbtk.model.Effect getEffect(Integer index) throws ApiException {
        return getEffect(EffectLayer3dGetOptions.builder().index(index).build());
    }

    /**
     * Look up one effect on a 3D effect layer by index.
     *
     * @param options Look up one effect on a 3D layer (`EffectLayer3d.getEffect`).
     *
     * @return Look up one effect on a 3D effect layer by index.
     */
    public moe.tochi.osbtk.model.Effect getEffect(EffectLayer3dGetOptions options) throws ApiException {
        return api.getEffect(new EffectLayer3dGetRequest()
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value)));
    }

    /**
     * Read the effects attached to a 3D effect layer.
     *
     * @return Read the effects attached to a 3D effect layer.
     */
    public moe.tochi.osbtk.model.EffectsResult getEffects() throws ApiException {
        return api.getEffects(new EffectLayer3dGetEffectsRequest()
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value)));
    }

    /**
     * Remove one effect from a 3D effect layer by index and return the removed effect.
     *
     * @param index The effect index to remove.
     *
     * @return Remove one effect from a 3D effect layer by index and return the removed effect.
     */
    public moe.tochi.osbtk.model.Effect removeEffect(Integer index) throws ApiException {
        return removeEffect(EffectLayer3dRemoveOptions.builder().index(index).build());
    }

    /**
     * Remove one effect from a 3D effect layer by index and return the removed effect.
     *
     * @param options Remove one effect from a 3D layer (`EffectLayer3d.removeEffect`).
     *
     * @return Remove one effect from a 3D effect layer by index and return the removed effect.
     */
    public moe.tochi.osbtk.model.Effect removeEffect(EffectLayer3dRemoveOptions options) throws ApiException {
        return api.removeEffect(new EffectLayer3dRemoveRequest()
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value)));
    }

    /**
     * Remove several effects from a 3D effect layer by index and return the removed effects.
     *
     * @param indexes The effect indexes to remove.
     *
     * @return Remove several effects from a 3D effect layer by index and return the removed effects.
     */
    public moe.tochi.osbtk.model.EffectsResult removeEffects(List<Integer> indexes) throws ApiException {
        return removeEffects(EffectLayer3dRemoveEffectsOptions.builder().indexes(indexes).build());
    }

    /**
     * Remove several effects from a 3D effect layer by index and return the removed effects.
     *
     * @param options Remove several effects from a 3D layer (`EffectLayer3d.removeEffects`).
     *
     * @return Remove several effects from a 3D effect layer by index and return the removed effects.
     */
    public moe.tochi.osbtk.model.EffectsResult removeEffects(EffectLayer3dRemoveEffectsOptions options) throws ApiException {
        return api.removeEffects(new EffectLayer3dRemoveEffectsRequest()
            .indexes(options.indexes)
            .layer(bindValue(moe.tochi.osbtk.model.Layer3d.class, this.value)));
    }
}
