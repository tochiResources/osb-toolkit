package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Fast Box Blur` Blur & Sharpen effect.
 */
public final class CreateFastBoxBlurOptions {
    /**
     * Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
     */
    public final Long dimensions;
    /**
     * Iterations [range 1..50].
     */
    public final Double iterations;
    /**
     * Blur Radius [range 0..3000].
     */
    public final Double radius;
    /**
     * Repeat Edge Pixels.
     */
    public final Boolean repeatEdge;

    private CreateFastBoxBlurOptions(Builder builder) {
        this.dimensions = builder.dimensions;
        this.iterations = builder.iterations;
        this.radius = builder.radius;
        this.repeatEdge = builder.repeatEdge;
    }

    /**
     * Creates options for `CreateFastBoxBlurOptions` with positional values.
     */
    public CreateFastBoxBlurOptions() {
        this.dimensions = null;
        this.iterations = null;
        this.radius = null;
        this.repeatEdge = null;
    }

    /**
     * Creates options for `CreateFastBoxBlurOptions` with positional values.
     */
    public CreateFastBoxBlurOptions(Double radius) {
        this.dimensions = null;
        this.iterations = null;
        this.radius = radius;
        this.repeatEdge = null;
    }

    /**
     * Creates options for `CreateFastBoxBlurOptions` with positional values.
     */
    public CreateFastBoxBlurOptions(Double radius, Double iterations) {
        this.dimensions = null;
        this.iterations = iterations;
        this.radius = radius;
        this.repeatEdge = null;
    }

    /**
     * Creates options for `CreateFastBoxBlurOptions` with positional values.
     */
    public CreateFastBoxBlurOptions(Double radius, Double iterations, Long dimensions) {
        this.dimensions = dimensions;
        this.iterations = iterations;
        this.radius = radius;
        this.repeatEdge = null;
    }

    /**
     * Creates options for `CreateFastBoxBlurOptions` with positional values.
     */
    public CreateFastBoxBlurOptions(Double radius, Double iterations, Long dimensions, Boolean repeatEdge) {
        this.dimensions = dimensions;
        this.iterations = iterations;
        this.radius = radius;
        this.repeatEdge = repeatEdge;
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
     * Builder for {@link CreateFastBoxBlurOptions}.
     */
    public static final class Builder {
        private Long dimensions;
        private Double iterations;
        private Double radius;
        private Boolean repeatEdge;

        /**
         * Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
         */
        public Builder dimensions(Long value) {
            this.dimensions = value;
            return this;
        }

        /**
         * Iterations [range 1..50].
         */
        public Builder iterations(Double value) {
            this.iterations = value;
            return this;
        }

        /**
         * Blur Radius [range 0..3000].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Repeat Edge Pixels.
         */
        public Builder repeatEdge(Boolean value) {
            this.repeatEdge = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateFastBoxBlurOptions build() {
            return new CreateFastBoxBlurOptions(this);
        }
    }
}
