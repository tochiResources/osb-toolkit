package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Cross Blur` Blur & Sharpen effect.
 */
public final class CreateCrossBlurOptions {
    /**
     * Radius X [range 0..500].
     */
    public final Double radiusX;
    /**
     * Radius Y [range 0..500].
     */
    public final Double radiusY;
    /**
     * Repeat Edge Pixels.
     */
    public final Boolean repeatEdge;
    /**
     * Transfer Mode (0: Blend, 1: Add, 2: Screen, 3: Lighten).
     */
    public final Long transferMode;

    private CreateCrossBlurOptions(Builder builder) {
        this.radiusX = builder.radiusX;
        this.radiusY = builder.radiusY;
        this.repeatEdge = builder.repeatEdge;
        this.transferMode = builder.transferMode;
    }

    /**
     * Creates options for `CreateCrossBlurOptions` with positional values.
     */
    public CreateCrossBlurOptions() {
        this.radiusX = null;
        this.radiusY = null;
        this.repeatEdge = null;
        this.transferMode = null;
    }

    /**
     * Creates options for `CreateCrossBlurOptions` with positional values.
     */
    public CreateCrossBlurOptions(Double radiusX) {
        this.radiusX = radiusX;
        this.radiusY = null;
        this.repeatEdge = null;
        this.transferMode = null;
    }

    /**
     * Creates options for `CreateCrossBlurOptions` with positional values.
     */
    public CreateCrossBlurOptions(Double radiusX, Double radiusY) {
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.repeatEdge = null;
        this.transferMode = null;
    }

    /**
     * Creates options for `CreateCrossBlurOptions` with positional values.
     */
    public CreateCrossBlurOptions(Double radiusX, Double radiusY, Long transferMode) {
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.repeatEdge = null;
        this.transferMode = transferMode;
    }

    /**
     * Creates options for `CreateCrossBlurOptions` with positional values.
     */
    public CreateCrossBlurOptions(Double radiusX, Double radiusY, Long transferMode, Boolean repeatEdge) {
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.repeatEdge = repeatEdge;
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
     * Builder for {@link CreateCrossBlurOptions}.
     */
    public static final class Builder {
        private Double radiusX;
        private Double radiusY;
        private Boolean repeatEdge;
        private Long transferMode;

        /**
         * Radius X [range 0..500].
         */
        public Builder radiusX(Double value) {
            this.radiusX = value;
            return this;
        }

        /**
         * Radius Y [range 0..500].
         */
        public Builder radiusY(Double value) {
            this.radiusY = value;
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
         * Transfer Mode (0: Blend, 1: Add, 2: Screen, 3: Lighten).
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
        public CreateCrossBlurOptions build() {
            return new CreateCrossBlurOptions(this);
        }
    }
}
