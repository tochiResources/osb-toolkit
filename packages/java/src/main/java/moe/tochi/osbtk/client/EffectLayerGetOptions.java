package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Look up one effect on a layer handle (`EffectLayer.getEffect`).
 */
public final class EffectLayerGetOptions {
    /**
     * The effect index to look up.
     */
    public final Integer index;

    private EffectLayerGetOptions(Builder builder) {
        this.index = builder.index;
    }

    /**
     * Creates options for `EffectLayerGetOptions` with positional values.
     */
    public EffectLayerGetOptions(Integer index) {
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
     * Builder for {@link EffectLayerGetOptions}.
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
        public EffectLayerGetOptions build() {
            java.util.Objects.requireNonNull(index, "index");
            return new EffectLayerGetOptions(this);
        }
    }
}
