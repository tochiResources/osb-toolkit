package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Pixel Scatter` Simulation effect.
 */
public final class CreatePixelScatterOptions {
    /**
     * Left Twist.
     */
    public final Double leftTwist;
    /**
     * Right Twist.
     */
    public final Double rightTwist;
    /**
     * Scatter [range 0..1000].
     */
    public final Double scatter;
    /**
     * Transfer Mode (0: Composite, 1: Add).
     */
    public final Long transferMode;

    private CreatePixelScatterOptions(Builder builder) {
        this.leftTwist = builder.leftTwist;
        this.rightTwist = builder.rightTwist;
        this.scatter = builder.scatter;
        this.transferMode = builder.transferMode;
    }

    /**
     * Creates options for `CreatePixelScatterOptions` with positional values.
     */
    public CreatePixelScatterOptions() {
        this.leftTwist = null;
        this.rightTwist = null;
        this.scatter = null;
        this.transferMode = null;
    }

    /**
     * Creates options for `CreatePixelScatterOptions` with positional values.
     */
    public CreatePixelScatterOptions(Double scatter) {
        this.leftTwist = null;
        this.rightTwist = null;
        this.scatter = scatter;
        this.transferMode = null;
    }

    /**
     * Creates options for `CreatePixelScatterOptions` with positional values.
     */
    public CreatePixelScatterOptions(Double scatter, Double rightTwist) {
        this.leftTwist = null;
        this.rightTwist = rightTwist;
        this.scatter = scatter;
        this.transferMode = null;
    }

    /**
     * Creates options for `CreatePixelScatterOptions` with positional values.
     */
    public CreatePixelScatterOptions(Double scatter, Double rightTwist, Double leftTwist) {
        this.leftTwist = leftTwist;
        this.rightTwist = rightTwist;
        this.scatter = scatter;
        this.transferMode = null;
    }

    /**
     * Creates options for `CreatePixelScatterOptions` with positional values.
     */
    public CreatePixelScatterOptions(Double scatter, Double rightTwist, Double leftTwist, Long transferMode) {
        this.leftTwist = leftTwist;
        this.rightTwist = rightTwist;
        this.scatter = scatter;
        this.transferMode = transferMode;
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
     * Builder for {@link CreatePixelScatterOptions}.
     */
    public static final class Builder {
        private Double leftTwist;
        private Double rightTwist;
        private Double scatter;
        private Long transferMode;

        /**
         * Left Twist.
         */
        public Builder leftTwist(Double value) {
            this.leftTwist = value;
            return this;
        }

        /**
         * Right Twist.
         */
        public Builder rightTwist(Double value) {
            this.rightTwist = value;
            return this;
        }

        /**
         * Scatter [range 0..1000].
         */
        public Builder scatter(Double value) {
            this.scatter = value;
            return this;
        }

        /**
         * Transfer Mode (0: Composite, 1: Add).
         */
        public Builder transferMode(Long value) {
            this.transferMode = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePixelScatterOptions build() {
            return new CreatePixelScatterOptions(this);
        }
    }
}
