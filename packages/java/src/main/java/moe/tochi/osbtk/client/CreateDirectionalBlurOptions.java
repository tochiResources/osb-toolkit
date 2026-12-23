package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Directional Blur` Blur & Sharpen effect.
 */
public final class CreateDirectionalBlurOptions {
    /**
     * Direction.
     */
    public final Double direction;
    /**
     * Blur Length [range 0..1000].
     */
    public final Double length;

    private CreateDirectionalBlurOptions(Builder builder) {
        this.direction = builder.direction;
        this.length = builder.length;
    }

    /**
     * Creates options for `CreateDirectionalBlurOptions` with positional values.
     */
    public CreateDirectionalBlurOptions() {
        this.direction = null;
        this.length = null;
    }

    /**
     * Creates options for `CreateDirectionalBlurOptions` with positional values.
     */
    public CreateDirectionalBlurOptions(Double direction) {
        this.direction = direction;
        this.length = null;
    }

    /**
     * Creates options for `CreateDirectionalBlurOptions` with positional values.
     */
    public CreateDirectionalBlurOptions(Double direction, Double length) {
        this.direction = direction;
        this.length = length;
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
     * Builder for {@link CreateDirectionalBlurOptions}.
     */
    public static final class Builder {
        private Double direction;
        private Double length;

        /**
         * Direction.
         */
        public Builder direction(Double value) {
            this.direction = value;
            return this;
        }

        /**
         * Blur Length [range 0..1000].
         */
        public Builder length(Double value) {
            this.length = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateDirectionalBlurOptions build() {
            return new CreateDirectionalBlurOptions(this);
        }
    }
}
