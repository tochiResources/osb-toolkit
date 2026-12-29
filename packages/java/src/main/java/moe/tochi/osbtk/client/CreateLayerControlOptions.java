package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Layer Control` Expression Controls effect.
 */
public final class CreateLayerControlOptions {
    /**
     * Layer.
     */
    public final Integer layer;

    private CreateLayerControlOptions(Builder builder) {
        this.layer = builder.layer;
    }

    /**
     * Creates options for `CreateLayerControlOptions` with positional values.
     */
    public CreateLayerControlOptions() {
        this.layer = null;
    }

    /**
     * Creates options for `CreateLayerControlOptions` with positional values.
     */
    public CreateLayerControlOptions(Integer layer) {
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
     * Builder for {@link CreateLayerControlOptions}.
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
        public CreateLayerControlOptions build() {
            return new CreateLayerControlOptions(this);
        }
    }
}
