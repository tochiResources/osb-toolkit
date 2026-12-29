package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Look up one effect on a 2D layer (`EffectLayer2d.getEffect`).
 */
public final class EffectLayer2dGetOptions {
    /**
     * The effect index to look up.
     */
    public final Integer index;

    private EffectLayer2dGetOptions(Builder builder) {
        this.index = builder.index;
    }

    /**
     * Creates options for `EffectLayer2dGetOptions` with positional values.
     */
    public EffectLayer2dGetOptions(Integer index) {
        java.util.Objects.requireNonNull(index, "index");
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
     * Builder for {@link EffectLayer2dGetOptions}.
     */
    public static final class Builder {
        private Integer index;

        /**
         * The effect index to look up.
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
        public EffectLayer2dGetOptions build() {
            java.util.Objects.requireNonNull(index, "index");
            return new EffectLayer2dGetOptions(this);
        }
    }
}
