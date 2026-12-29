package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.PaintEffectsAPI;
import moe.tochi.osbtk.model.CreatePaintRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.client.CreatePaintOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `PaintEffects` base client.
 */
public abstract class PaintEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `Paint` Paint effect model with EffectCraft's parameters and defaults.
     *
     * @param onTransparent Paint on Transparent.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPaint(Boolean onTransparent) throws ApiException {
        return createPaint(CreatePaintOptions.builder().onTransparent(onTransparent).build());
    }

    /**
     * Create a configured `Paint` Paint effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Paint` Paint effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPaint(CreatePaintOptions options) throws ApiException {
        return new PaintEffectsAPI(configuration()).createPaint(new CreatePaintRequest()
            .onTransparent(options.onTransparent));
    }
}
