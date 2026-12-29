package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Effect;
import java.util.List;
import java.util.Map;

/**
 * Add several effects to a 3D layer (`EffectLayer3d.addEffects`).
 */
public final class EffectLayer3dAddEffectsOptions {
    /**
     * The effects to add.
     */
    public final List<Effect> effects;

    private EffectLayer3dAddEffectsOptions(Builder builder) {
        this.effects = builder.effects;
    }

    /**
     * Creates options for `EffectLayer3dAddEffectsOptions` with positional values.
     */
    public EffectLayer3dAddEffectsOptions(List<Effect> effects) {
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
     * Builder for {@link EffectLayer3dAddEffectsOptions}.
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
        public EffectLayer3dAddEffectsOptions build() {
            java.util.Objects.requireNonNull(effects, "effects");
            return new EffectLayer3dAddEffectsOptions(this);
        }
    }
}
