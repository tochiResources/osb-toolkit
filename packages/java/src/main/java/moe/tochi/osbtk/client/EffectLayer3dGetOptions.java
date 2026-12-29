package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Look up one effect on a 3D layer (`EffectLayer3d.getEffect`).
 */
public final class EffectLayer3dGetOptions {
    /**
     * The effect index to look up.
     */
    public final Integer index;

    private EffectLayer3dGetOptions(Builder builder) {
        this.index = builder.index;
    }

    /**
     * Creates options for `EffectLayer3dGetOptions` with positional values.
     */
    public EffectLayer3dGetOptions(Integer index) {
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
     * Builder for {@link EffectLayer3dGetOptions}.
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
        public EffectLayer3dGetOptions build() {
            java.util.Objects.requireNonNull(index, "index");
            return new EffectLayer3dGetOptions(this);
        }
    }
}
