package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Rolling Shutter Repair` Distort effect.
 */
public final class CreateRollingShutterRepairOptions {
    /**
     * Detailed Analysis.
     */
    public final Boolean advancedDetailedAnalysis;
    /**
     * Method (0: Warp, 1: Pixel Motion).
     */
    public final Long advancedMethod;
    /**
     * Pixel Motion Detail [range 0..100].
     */
    public final Double advancedPixelMotionDetail;
    /**
     * Rolling Shutter Rate [range 0..100].
     */
    public final Double rollingShutterRate;
    /**
     * Scan Direction (0: Top → Bottom, 1: Bottom → Top, 2: Left → Right, 3: Right → Left).
     */
    public final Long scanDirection;

    private CreateRollingShutterRepairOptions(Builder builder) {
        this.advancedDetailedAnalysis = builder.advancedDetailedAnalysis;
        this.advancedMethod = builder.advancedMethod;
        this.advancedPixelMotionDetail = builder.advancedPixelMotionDetail;
        this.rollingShutterRate = builder.rollingShutterRate;
        this.scanDirection = builder.scanDirection;
    }

    /**
     * Creates options for `CreateRollingShutterRepairOptions` with positional values.
     */
    public CreateRollingShutterRepairOptions() {
        this.advancedDetailedAnalysis = null;
        this.advancedMethod = null;
        this.advancedPixelMotionDetail = null;
        this.rollingShutterRate = null;
        this.scanDirection = null;
    }

    /**
     * Creates options for `CreateRollingShutterRepairOptions` with positional values.
     */
    public CreateRollingShutterRepairOptions(Double rollingShutterRate) {
        this.advancedDetailedAnalysis = null;
        this.advancedMethod = null;
        this.advancedPixelMotionDetail = null;
        this.rollingShutterRate = rollingShutterRate;
        this.scanDirection = null;
    }

    /**
     * Creates options for `CreateRollingShutterRepairOptions` with positional values.
     */
    public CreateRollingShutterRepairOptions(Double rollingShutterRate, Long scanDirection) {
        this.advancedDetailedAnalysis = null;
        this.advancedMethod = null;
        this.advancedPixelMotionDetail = null;
        this.rollingShutterRate = rollingShutterRate;
        this.scanDirection = scanDirection;
    }

    /**
     * Creates options for `CreateRollingShutterRepairOptions` with positional values.
     */
    public CreateRollingShutterRepairOptions(Double rollingShutterRate, Long scanDirection, Long advancedMethod) {
        this.advancedDetailedAnalysis = null;
        this.advancedMethod = advancedMethod;
        this.advancedPixelMotionDetail = null;
        this.rollingShutterRate = rollingShutterRate;
        this.scanDirection = scanDirection;
    }

    /**
     * Creates options for `CreateRollingShutterRepairOptions` with positional values.
     */
    public CreateRollingShutterRepairOptions(Double rollingShutterRate, Long scanDirection, Long advancedMethod, Boolean advancedDetailedAnalysis) {
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedMethod = advancedMethod;
        this.advancedPixelMotionDetail = null;
        this.rollingShutterRate = rollingShutterRate;
        this.scanDirection = scanDirection;
    }

    /**
     * Creates options for `CreateRollingShutterRepairOptions` with positional values.
     */
    public CreateRollingShutterRepairOptions(Double rollingShutterRate, Long scanDirection, Long advancedMethod, Boolean advancedDetailedAnalysis, Double advancedPixelMotionDetail) {
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedMethod = advancedMethod;
        this.advancedPixelMotionDetail = advancedPixelMotionDetail;
        this.rollingShutterRate = rollingShutterRate;
        this.scanDirection = scanDirection;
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
     * Builder for {@link CreateRollingShutterRepairOptions}.
     */
    public static final class Builder {
        private Boolean advancedDetailedAnalysis;
        private Long advancedMethod;
        private Double advancedPixelMotionDetail;
        private Double rollingShutterRate;
        private Long scanDirection;

        /**
         * Detailed Analysis.
         */
        public Builder advancedDetailedAnalysis(Boolean value) {
            this.advancedDetailedAnalysis = value;
            return this;
        }

        /**
         * Method (0: Warp, 1: Pixel Motion).
         */
        public Builder advancedMethod(Long value) {
            this.advancedMethod = value;
            return this;
        }

        /**
         * Pixel Motion Detail [range 0..100].
         */
        public Builder advancedPixelMotionDetail(Double value) {
            this.advancedPixelMotionDetail = value;
            return this;
        }

        /**
         * Rolling Shutter Rate [range 0..100].
         */
        public Builder rollingShutterRate(Double value) {
            this.rollingShutterRate = value;
            return this;
        }

        /**
         * Scan Direction (0: Top → Bottom, 1: Bottom → Top, 2: Left → Right, 3: Right → Left).
         */
        public Builder scanDirection(Long value) {
            this.scanDirection = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateRollingShutterRepairOptions build() {
            return new CreateRollingShutterRepairOptions(this);
        }
    }
}
