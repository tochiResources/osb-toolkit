package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Effect;
import java.util.List;
import java.util.Map;

/**
 * Add several effects to a 2D layer (`EffectLayer2d.addEffects`).
 */
public final class EffectLayer2dAddEffectsOptions {
    /**
     * The effects to add.
     */
    public final List<Effect> effects;

    private EffectLayer2dAddEffectsOptions(Builder builder) {
        this.effects = builder.effects;
    }

    /**
     * Creates options for `EffectLayer2dAddEffectsOptions` with positional values.
     */
    public EffectLayer2dAddEffectsOptions(List<Effect> effects) {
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
     * Builder for {@link EffectLayer2dAddEffectsOptions}.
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
        public EffectLayer2dAddEffectsOptions build() {
            java.util.Objects.requireNonNull(effects, "effects");
            return new EffectLayer2dAddEffectsOptions(this);
        }
    }
}
