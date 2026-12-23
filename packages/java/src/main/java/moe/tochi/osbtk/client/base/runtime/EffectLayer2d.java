package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.EffectLayer2dAPI;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.EffectLayer2dAddEffectsRequest;
import moe.tochi.osbtk.model.EffectLayer2dAddRequest;
import moe.tochi.osbtk.model.EffectLayer2dGetEffectsRequest;
import moe.tochi.osbtk.model.EffectLayer2dGetRequest;
import moe.tochi.osbtk.model.EffectLayer2dRemoveEffectsRequest;
import moe.tochi.osbtk.model.EffectLayer2dRemoveRequest;
import moe.tochi.osbtk.model.EffectsResult;
import moe.tochi.osbtk.client.EffectLayer2dAddEffectsOptions;
import moe.tochi.osbtk.client.EffectLayer2dAddOptions;
import moe.tochi.osbtk.client.EffectLayer2dGetOptions;
import moe.tochi.osbtk.client.EffectLayer2dRemoveEffectsOptions;
import moe.tochi.osbtk.client.EffectLayer2dRemoveOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `EffectLayer2d` base client.
 */
public abstract class EffectLayer2d extends Layer2d implements AutoCloseable {
    private final EffectLayer2dAPI api;

    /**
     * Creates a EffectLayer2d base client.
     *
     * @param configuration the client configuration
     * @param api the EffectLayer2d API
     * @param value the bound runtime value model
     */
    protected EffectLayer2d(ApiClient configuration, EffectLayer2dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.Layer2dAPI(configuration), value);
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
     * Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
     *
     * @param effect The effect to add.
     *
     * @return Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
     */
    public moe.tochi.osbtk.model.Effect addEffect(Effect effect) throws ApiException {
        return addEffect(EffectLayer2dAddOptions.builder().effect(effect).build());
    }

    /**
     * Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
     *
     * @param effect The effect to add.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
     */
    public moe.tochi.osbtk.model.Effect addEffect(Effect effect, EffectLayer2dAddOptions.Builder options) throws ApiException {
        return addEffect(options.effect(effect).build());
    }

    /**
     * Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
     *
     * @param options Add one effect to a 2D layer (`EffectLayer2d.addEffect`).
     *
     * @return Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
     */
    public moe.tochi.osbtk.model.Effect addEffect(EffectLayer2dAddOptions options) throws ApiException {
        return api.addEffect(new EffectLayer2dAddRequest()
            .effect(options.effect)
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value)));
    }

    /**
     * Add several effects to a 2D effect layer and return its effects.
     *
     * @param effects The effects to add.
     *
     * @return Add several effects to a 2D effect layer and return its effects.
     */
    public moe.tochi.osbtk.model.EffectsResult addEffects(List<Effect> effects) throws ApiException {
        return addEffects(EffectLayer2dAddEffectsOptions.builder().effects(effects).build());
    }

    /**
     * Add several effects to a 2D effect layer and return its effects.
     *
     * @param options Add several effects to a 2D layer (`EffectLayer2d.addEffects`).
     *
     * @return Add several effects to a 2D effect layer and return its effects.
     */
    public moe.tochi.osbtk.model.EffectsResult addEffects(EffectLayer2dAddEffectsOptions options) throws ApiException {
        return api.addEffects(new EffectLayer2dAddEffectsRequest()
            .effects(options.effects)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value)));
    }

    /**
     * Look up one effect on a 2D effect layer by index.
     *
     * @param index The effect index to look up.
     *
     * @return Look up one effect on a 2D effect layer by index.
     */
    public moe.tochi.osbtk.model.Effect getEffect(Integer index) throws ApiException {
        return getEffect(EffectLayer2dGetOptions.builder().index(index).build());
    }

    /**
     * Look up one effect on a 2D effect layer by index.
     *
     * @param options Look up one effect on a 2D layer (`EffectLayer2d.getEffect`).
     *
     * @return Look up one effect on a 2D effect layer by index.
     */
    public moe.tochi.osbtk.model.Effect getEffect(EffectLayer2dGetOptions options) throws ApiException {
        return api.getEffect(new EffectLayer2dGetRequest()
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value)));
    }

    /**
     * Read the effects attached to a 2D effect layer.
     *
     * @return Read the effects attached to a 2D effect layer.
     */
    public moe.tochi.osbtk.model.EffectsResult getEffects() throws ApiException {
        return api.getEffects(new EffectLayer2dGetEffectsRequest()
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value)));
    }

    /**
     * Remove one effect from a 2D effect layer by index and return the removed effect.
     *
     * @param index The effect index to remove.
     *
     * @return Remove one effect from a 2D effect layer by index and return the removed effect.
     */
    public moe.tochi.osbtk.model.Effect removeEffect(Integer index) throws ApiException {
        return removeEffect(EffectLayer2dRemoveOptions.builder().index(index).build());
    }

    /**
     * Remove one effect from a 2D effect layer by index and return the removed effect.
     *
     * @param options Remove one effect from a 2D layer (`EffectLayer2d.removeEffect`).
     *
     * @return Remove one effect from a 2D effect layer by index and return the removed effect.
     */
    public moe.tochi.osbtk.model.Effect removeEffect(EffectLayer2dRemoveOptions options) throws ApiException {
        return api.removeEffect(new EffectLayer2dRemoveRequest()
            .index(options.index)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value)));
    }

    /**
     * Remove several effects from a 2D effect layer by index and return the removed effects.
     *
     * @param indexes The effect indexes to remove.
     *
     * @return Remove several effects from a 2D effect layer by index and return the removed effects.
     */
    public moe.tochi.osbtk.model.EffectsResult removeEffects(List<Integer> indexes) throws ApiException {
        return removeEffects(EffectLayer2dRemoveEffectsOptions.builder().indexes(indexes).build());
    }

    /**
     * Remove several effects from a 2D effect layer by index and return the removed effects.
     *
     * @param options Remove several effects from a 2D layer (`EffectLayer2d.removeEffects`).
     *
     * @return Remove several effects from a 2D effect layer by index and return the removed effects.
     */
    public moe.tochi.osbtk.model.EffectsResult removeEffects(EffectLayer2dRemoveEffectsOptions options) throws ApiException {
        return api.removeEffects(new EffectLayer2dRemoveEffectsRequest()
            .indexes(options.indexes)
            .layer(bindValue(moe.tochi.osbtk.model.Layer2d.class, this.value)));
    }
}
