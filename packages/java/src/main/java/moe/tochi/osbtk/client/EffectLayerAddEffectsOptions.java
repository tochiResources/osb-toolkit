package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Effect;
import java.util.List;
import java.util.Map;

/**
 * Add several effects to a layer handle (`EffectLayer.addEffects`).
 */
public final class EffectLayerAddEffectsOptions {
    /**
     * The effects to add.
     */
    public final List<Effect> effects;

    private EffectLayerAddEffectsOptions(Builder builder) {
        this.effects = builder.effects;
    }

    /**
     * Creates options for `EffectLayerAddEffectsOptions` with positional values.
     */
    public EffectLayerAddEffectsOptions(List<Effect> effects) {
        java.util.Objects.requireNonNull(effects, "effects");
        this.effects = effects;
    }

    /**
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link EffectLayerAddEffectsOptions}.
     */
    public static final class Builder {
        private List<Effect> effects;

        /**
         * The effects to add.
         */
        public Builder effects(List<Effect> value) {
            this.effects = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public EffectLayerAddEffectsOptions build() {
            java.util.Objects.requireNonNull(effects, "effects");
            return new EffectLayerAddEffectsOptions(this);
        }
    }
}
