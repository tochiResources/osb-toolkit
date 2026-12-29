package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Depth Matte` 3D Channel effect.
 */
public final class CreateDepthMatteOptions {
    /**
     * Depth [range -1000000..1000000].
     */
    public final Double depth;
    /**
     * Feather [range 0..1000000].
     */
    public final Double feather;
    /**
     * Invert.
     */
    public final Boolean invert;

    private CreateDepthMatteOptions(Builder builder) {
        this.depth = builder.depth;
        this.feather = builder.feather;
        this.invert = builder.invert;
    }

    /**
     * Creates options for `CreateDepthMatteOptions` with positional values.
     */
    public CreateDepthMatteOptions() {
        this.depth = null;
        this.feather = null;
        this.invert = null;
    }

    /**
     * Creates options for `CreateDepthMatteOptions` with positional values.
     */
    public CreateDepthMatteOptions(Double depth) {
        this.depth = depth;
        this.feather = null;
        this.invert = null;
    }

    /**
     * Creates options for `CreateDepthMatteOptions` with positional values.
     */
    public CreateDepthMatteOptions(Double depth, Double feather) {
        this.depth = depth;
        this.feather = feather;
        this.invert = null;
    }

    /**
     * Creates options for `CreateDepthMatteOptions` with positional values.
     */
    public CreateDepthMatteOptions(Double depth, Double feather, Boolean invert) {
        this.depth = depth;
        this.feather = feather;
        this.invert = invert;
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
     * Builder for {@link CreateDepthMatteOptions}.
     */
    public static final class Builder {
        private Double depth;
        private Double feather;
        private Boolean invert;

        /**
         * Depth [range -1000000..1000000].
         */
        public Builder depth(Double value) {
            this.depth = value;
            return this;
        }

        /**
         * Feather [range 0..1000000].
         */
        public Builder feather(Double value) {
            this.feather = value;
            return this;
        }

        /**
         * Invert.
         */
        public Builder invert(Boolean value) {
            this.invert = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateDepthMatteOptions build() {
            return new CreateDepthMatteOptions(this);
        }
    }
}
