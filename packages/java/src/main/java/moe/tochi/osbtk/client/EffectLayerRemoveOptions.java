package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Remove one effect from a layer handle (`EffectLayer.removeEffect`).
 */
public final class EffectLayerRemoveOptions {
    /**
     * The effect index to remove.
     */
    public final Integer index;

    private EffectLayerRemoveOptions(Builder builder) {
        this.index = builder.index;
    }

    /**
     * Creates options for `EffectLayerRemoveOptions` with positional values.
     */
    public EffectLayerRemoveOptions(Integer index) {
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
     * Builder for {@link EffectLayerRemoveOptions}.
     */
    public static final class Builder {
        private Integer index;

        /**
         * The effect index to remove.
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
        public EffectLayerRemoveOptions build() {
            java.util.Objects.requireNonNull(index, "index");
            return new EffectLayerRemoveOptions(this);
        }
    }
}
