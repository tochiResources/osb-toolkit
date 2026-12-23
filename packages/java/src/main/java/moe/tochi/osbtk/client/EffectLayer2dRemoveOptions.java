package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Remove one effect from a 2D layer (`EffectLayer2d.removeEffect`).
 */
public final class EffectLayer2dRemoveOptions {
    /**
     * The effect index to remove.
     */
    public final Integer index;

    private EffectLayer2dRemoveOptions(Builder builder) {
        this.index = builder.index;
    }

    /**
     * Creates options for `EffectLayer2dRemoveOptions` with positional values.
     */
    public EffectLayer2dRemoveOptions(Integer index) {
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
     * Builder for {@link EffectLayer2dRemoveOptions}.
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
        public EffectLayer2dRemoveOptions build() {
            java.util.Objects.requireNonNull(index, "index");
            return new EffectLayer2dRemoveOptions(this);
        }
    }
}
