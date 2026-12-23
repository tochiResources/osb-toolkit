package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Effect;
import java.util.List;
import java.util.Map;

/**
 * Add one effect to a 3D layer (`EffectLayer3d.addEffect`).
 */
public final class EffectLayer3dAddOptions {
    /**
     * The effect to add.
     */
    public final Effect effect;
    /**
     * An optional insertion index (appends when omitted).
     */
    public final Integer index;

    private EffectLayer3dAddOptions(Builder builder) {
        this.effect = builder.effect;
        this.index = builder.index;
    }

    /**
     * Creates options for `EffectLayer3dAddOptions` with positional values.
     */
    public EffectLayer3dAddOptions(Effect effect) {
        java.util.Objects.requireNonNull(effect, "effect");
        this.effect = effect;
        this.index = null;
    }

    /**
     * Creates options for `EffectLayer3dAddOptions` with positional values.
     */
    public EffectLayer3dAddOptions(Effect effect, Integer index) {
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
     * Builder for {@link EffectLayer3dAddOptions}.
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
        public EffectLayer3dAddOptions build() {
            java.util.Objects.requireNonNull(effect, "effect");
            return new EffectLayer3dAddOptions(this);
        }
    }
}
