package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.EffectLayerAPI;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.EffectLayerAddEffectsRequest;
import moe.tochi.osbtk.model.EffectLayerAddRequest;
import moe.tochi.osbtk.model.EffectLayerGetEffectsRequest;
import moe.tochi.osbtk.model.EffectLayerGetRequest;
import moe.tochi.osbtk.model.EffectLayerRemoveEffectsRequest;
import moe.tochi.osbtk.model.EffectLayerRemoveRequest;
import moe.tochi.osbtk.model.EffectsResult;
import moe.tochi.osbtk.client.EffectLayerAddEffectsOptions;
import moe.tochi.osbtk.client.EffectLayerAddOptions;
import moe.tochi.osbtk.client.EffectLayerGetOptions;
import moe.tochi.osbtk.client.EffectLayerRemoveEffectsOptions;
import moe.tochi.osbtk.client.EffectLayerRemoveOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `EffectLayer` base client.
 */
public abstract class EffectLayer implements AutoCloseable {
    private final EffectLayerAPI api;
    private final int handle;

    /**
     * Creates a effectlayer base client bound to a effectlayer handle.
     *
     * @param configuration the client configuration
     * @param api the effectlayer API
     * @param handle the effectlayer handle
     */
    protected EffectLayer(ApiClient configuration, EffectLayerAPI api, int handle) {
        this.clientConfiguration = configuration;
        this.api = api;
        this.handle = handle;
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
     * Returns the layer handle.
     *
     * @return the handle
     */
    public int handle() {
        return this.handle;
    }

    /**
     * Creates the public sprite client for a layer/sprite handle pair.
     *
     * @param layer the layer handle
     * @param sprite the sprite handle
     * @return the public sprite client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Sprite createSpriteClient(int layer, int sprite);

    /**
     * Creates the public animation client for a layer/sprite handle pair.
     *
     * @param layer the layer handle
     * @param sprite the sprite handle
     * @return the public animation client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Animation createAnimationClient(int layer, int sprite);

    /**
     * Creates the public sample client for a layer/sample handle pair.
     *
     * @param layer the layer handle
     * @param sample the sample handle
     * @return the public sample client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Sample createSampleClient(int layer, int sample);

    /**
     * Creates the public group client for a child group handle.
     *
     * @param handle the child group handle
     * @return the public group client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Group createGroupClient(int handle);

    /**
     * Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
     *
     * @param effect The effect to add.
     *
     * @return Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
     */
    public moe.tochi.osbtk.model.Effect addEffect(Effect effect) throws ApiException {
        return addEffect(EffectLayerAddOptions.builder().effect(effect).build());
    }

    /**
     * Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
     *
     * @param effect The effect to add.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
     */
    public moe.tochi.osbtk.model.Effect addEffect(Effect effect, EffectLayerAddOptions.Builder options) throws ApiException {
        return addEffect(options.effect(effect).build());
    }

    /**
     * Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
     *
     * @param options Add one effect to a layer handle (`EffectLayer.addEffect`).
     *
     * @return Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
     */
    public moe.tochi.osbtk.model.Effect addEffect(EffectLayerAddOptions options) throws ApiException {
        return api.addEffect(new EffectLayerAddRequest()
            .effect(options.effect)
            .index(options.index)
            .layer(this.handle));
    }

    /**
     * Add several effects to an effect layer and return its effects.
     *
     * @param effects The effects to add.
     *
     * @return Add several effects to an effect layer and return its effects.
     */
    public moe.tochi.osbtk.model.EffectsResult addEffects(List<Effect> effects) throws ApiException {
        return addEffects(EffectLayerAddEffectsOptions.builder().effects(effects).build());
    }

    /**
     * Add several effects to an effect layer and return its effects.
     *
     * @param options Add several effects to a layer handle (`EffectLayer.addEffects`).
     *
     * @return Add several effects to an effect layer and return its effects.
     */
    public moe.tochi.osbtk.model.EffectsResult addEffects(EffectLayerAddEffectsOptions options) throws ApiException {
        return api.addEffects(new EffectLayerAddEffectsRequest()
            .effects(options.effects)
            .layer(this.handle));
    }

    /**
     * Look up one effect on an effect layer by index.
     *
     * @param index The effect index to look up.
     *
     * @return Look up one effect on an effect layer by index.
     */
    public moe.tochi.osbtk.model.Effect getEffect(Integer index) throws ApiException {
        return getEffect(EffectLayerGetOptions.builder().index(index).build());
    }

    /**
     * Look up one effect on an effect layer by index.
     *
     * @param options Look up one effect on a layer handle (`EffectLayer.getEffect`).
     *
     * @return Look up one effect on an effect layer by index.
     */
    public moe.tochi.osbtk.model.Effect getEffect(EffectLayerGetOptions options) throws ApiException {
        return api.getEffect(new EffectLayerGetRequest()
            .index(options.index)
            .layer(this.handle));
    }

    /**
     * Read the effects attached to an effect layer.
     *
     * @return Read the effects attached to an effect layer.
     */
    public moe.tochi.osbtk.model.EffectsResult getEffects() throws ApiException {
        return api.getEffects(new EffectLayerGetEffectsRequest()
            .layer(this.handle));
    }

    /**
     * Remove one effect from an effect layer by index and return the removed effect.
     *
     * @param index The effect index to remove.
     *
     * @return Remove one effect from an effect layer by index and return the removed effect.
     */
    public moe.tochi.osbtk.model.Effect removeEffect(Integer index) throws ApiException {
        return removeEffect(EffectLayerRemoveOptions.builder().index(index).build());
    }

    /**
     * Remove one effect from an effect layer by index and return the removed effect.
     *
     * @param options Remove one effect from a layer handle (`EffectLayer.removeEffect`).
     *
     * @return Remove one effect from an effect layer by index and return the removed effect.
     */
    public moe.tochi.osbtk.model.Effect removeEffect(EffectLayerRemoveOptions options) throws ApiException {
        return api.removeEffect(new EffectLayerRemoveRequest()
            .index(options.index)
            .layer(this.handle));
    }

    /**
     * Remove several effects from an effect layer by index and return the removed effects.
     *
     * @param indexes The effect indexes to remove.
     *
     * @return Remove several effects from an effect layer by index and return the removed effects.
     */
    public moe.tochi.osbtk.model.EffectsResult removeEffects(List<Integer> indexes) throws ApiException {
        return removeEffects(EffectLayerRemoveEffectsOptions.builder().indexes(indexes).build());
    }

    /**
     * Remove several effects from an effect layer by index and return the removed effects.
     *
     * @param options Remove several effects from a layer handle (`EffectLayer.removeEffects`).
     *
     * @return Remove several effects from an effect layer by index and return the removed effects.
     */
    public moe.tochi.osbtk.model.EffectsResult removeEffects(EffectLayerRemoveEffectsOptions options) throws ApiException {
        return api.removeEffects(new EffectLayerRemoveEffectsRequest()
            .indexes(options.indexes)
            .layer(this.handle));
    }
}
