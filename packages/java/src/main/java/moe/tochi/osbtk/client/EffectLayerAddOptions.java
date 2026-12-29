package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Effect;
import java.util.List;
import java.util.Map;

/**
 * Add one effect to a layer handle (`EffectLayer.addEffect`).
 */
public final class EffectLayerAddOptions {
    /**
     * The effect to add.
     */
    public final Effect effect;
    /**
     * An optional insertion index (appends when omitted).
     */
    public final Integer index;

    private EffectLayerAddOptions(Builder builder) {
        this.effect = builder.effect;
        this.index = builder.index;
    }

    /**
     * Creates options for `EffectLayerAddOptions` with positional values.
     */
    public EffectLayerAddOptions(Effect effect) {
        java.util.Objects.requireNonNull(effect, "effect");
        this.effect = effect;
        this.index = null;
    }

    /**
     * Creates options for `EffectLayerAddOptions` with positional values.
     */
    public EffectLayerAddOptions(Effect effect, Integer index) {
        java.util.Objects.requireNonNull(effect, "effect");
        this.effect = effect;
        this.index = index;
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
     * Builder for {@link EffectLayerAddOptions}.
     */
    public static final class Builder {
        private Effect effect;
        private Integer index;

        /**
         * The effect to add.
         */
        public Builder effect(Effect value) {
            this.effect = value;
            return this;
        }

        /**
         * An optional insertion index (appends when omitted).
         */
        public Builder index(Integer value) {
            this.index = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public EffectLayerAddOptions build() {
            java.util.Objects.requireNonNull(effect, "effect");
            return new EffectLayerAddOptions(this);
        }
    }
}
