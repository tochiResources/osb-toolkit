package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `3D Layer Instance` 3D Channel effect.
 */
public final class Create3DLayerInstanceOptions {
    /**
     * Layer.
     */
    public final Integer layer;

    private Create3DLayerInstanceOptions(Builder builder) {
        this.layer = builder.layer;
    }

    /**
     * Creates options for `Create3DLayerInstanceOptions` with positional values.
     */
    public Create3DLayerInstanceOptions() {
        this.layer = null;
    }

    /**
     * Creates options for `Create3DLayerInstanceOptions` with positional values.
     */
    public Create3DLayerInstanceOptions(Integer layer) {
        this.layer = layer;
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
     * Builder for {@link Create3DLayerInstanceOptions}.
     */
    public static final class Builder {
        private Integer layer;

        /**
         * Layer.
         */
        public Builder layer(Integer value) {
            this.layer = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Create3DLayerInstanceOptions build() {
            return new Create3DLayerInstanceOptions(this);
        }
    }
}
