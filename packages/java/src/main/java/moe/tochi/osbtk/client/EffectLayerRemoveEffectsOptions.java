package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Remove several effects from a layer handle (`EffectLayer.removeEffects`).
 */
public final class EffectLayerRemoveEffectsOptions {
    /**
     * The effect indexes to remove.
     */
    public final List<Integer> indexes;

    private EffectLayerRemoveEffectsOptions(Builder builder) {
        this.indexes = builder.indexes;
    }

    /**
     * Creates options for `EffectLayerRemoveEffectsOptions` with positional values.
     */
    public EffectLayerRemoveEffectsOptions(List<Integer> indexes) {
        java.util.Objects.requireNonNull(indexes, "indexes");
        this.indexes = indexes;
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
     * Builder for {@link EffectLayerRemoveEffectsOptions}.
     */
    public static final class Builder {
        private List<Integer> indexes;

        /**
         * The effect indexes to remove.
         */
        public Builder indexes(List<Integer> value) {
            this.indexes = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public EffectLayerRemoveEffectsOptions build() {
            java.util.Objects.requireNonNull(indexes, "indexes");
            return new EffectLayerRemoveEffectsOptions(this);
        }
    }
}
