package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Remove several effects from a 2D layer (`EffectLayer2d.removeEffects`).
 */
public final class EffectLayer2dRemoveEffectsOptions {
    /**
     * The effect indexes to remove.
     */
    public final List<Integer> indexes;

    private EffectLayer2dRemoveEffectsOptions(Builder builder) {
        this.indexes = builder.indexes;
    }

    /**
     * Creates options for `EffectLayer2dRemoveEffectsOptions` with positional values.
     */
    public EffectLayer2dRemoveEffectsOptions(List<Integer> indexes) {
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
     * Builder for {@link EffectLayer2dRemoveEffectsOptions}.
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
        public EffectLayer2dRemoveEffectsOptions build() {
            java.util.Objects.requireNonNull(indexes, "indexes");
            return new EffectLayer2dRemoveEffectsOptions(this);
        }
    }
}
