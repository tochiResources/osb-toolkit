package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Remove one effect from a 3D layer (`EffectLayer3d.removeEffect`).
 */
public final class EffectLayer3dRemoveOptions {
    /**
     * The effect index to remove.
     */
    public final Integer index;

    private EffectLayer3dRemoveOptions(Builder builder) {
        this.index = builder.index;
    }

    /**
     * Creates options for `EffectLayer3dRemoveOptions` with positional values.
     */
    public EffectLayer3dRemoveOptions(Integer index) {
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
     * Builder for {@link EffectLayer3dRemoveOptions}.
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
        public EffectLayer3dRemoveOptions build() {
            java.util.Objects.requireNonNull(index, "index");
            return new EffectLayer3dRemoveOptions(this);
        }
    }
}
