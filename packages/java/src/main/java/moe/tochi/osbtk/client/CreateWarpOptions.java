package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Warp` Distort effect.
 */
public final class CreateWarpOptions {
    /**
     * Bend [range -100..100].
     */
    public final Double bend;
    /**
     * Horizontal Distortion [range -100..100].
     */
    public final Double horizontalDistortion;
    /**
     * Vertical Distortion [range -100..100].
     */
    public final Double verticalDistortion;
    /**
     * Warp Axis (0: Horizontal, 1: Vertical).
     */
    public final Long warpAxis;
    /**
     * Warp Style (0: Arc, 1: Arc Lower, 2: Arc Upper, 3: Arch, 4: Bulge, 5: Shell Lower, 6: Shell Upper, 7: Flag, 8: Wave, 9: Fish, 10: Rise, 11: Fisheye, 12: Inflate, 13: Squeeze, 14: Twist).
     */
    public final Long warpStyle;

    private CreateWarpOptions(Builder builder) {
        this.bend = builder.bend;
        this.horizontalDistortion = builder.horizontalDistortion;
        this.verticalDistortion = builder.verticalDistortion;
        this.warpAxis = builder.warpAxis;
        this.warpStyle = builder.warpStyle;
    }

    /**
     * Creates options for `CreateWarpOptions` with positional values.
     */
    public CreateWarpOptions() {
        this.bend = null;
        this.horizontalDistortion = null;
        this.verticalDistortion = null;
        this.warpAxis = null;
        this.warpStyle = null;
    }

    /**
     * Creates options for `CreateWarpOptions` with positional values.
     */
    public CreateWarpOptions(Long warpStyle) {
        this.bend = null;
        this.horizontalDistortion = null;
        this.verticalDistortion = null;
        this.warpAxis = null;
        this.warpStyle = warpStyle;
    }

    /**
     * Creates options for `CreateWarpOptions` with positional values.
     */
    public CreateWarpOptions(Long warpStyle, Long warpAxis) {
        this.bend = null;
        this.horizontalDistortion = null;
        this.verticalDistortion = null;
        this.warpAxis = warpAxis;
        this.warpStyle = warpStyle;
    }

    /**
     * Creates options for `CreateWarpOptions` with positional values.
     */
    public CreateWarpOptions(Long warpStyle, Long warpAxis, Double bend) {
        this.bend = bend;
        this.horizontalDistortion = null;
        this.verticalDistortion = null;
        this.warpAxis = warpAxis;
        this.warpStyle = warpStyle;
    }

    /**
     * Creates options for `CreateWarpOptions` with positional values.
     */
    public CreateWarpOptions(Long warpStyle, Long warpAxis, Double bend, Double horizontalDistortion) {
        this.bend = bend;
        this.horizontalDistortion = horizontalDistortion;
        this.verticalDistortion = null;
        this.warpAxis = warpAxis;
        this.warpStyle = warpStyle;
    }

    /**
     * Creates options for `CreateWarpOptions` with positional values.
     */
    public CreateWarpOptions(Long warpStyle, Long warpAxis, Double bend, Double horizontalDistortion, Double verticalDistortion) {
        this.bend = bend;
        this.horizontalDistortion = horizontalDistortion;
        this.verticalDistortion = verticalDistortion;
        this.warpAxis = warpAxis;
        this.warpStyle = warpStyle;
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
     * Builder for {@link CreateWarpOptions}.
     */
    public static final class Builder {
        private Double bend;
        private Double horizontalDistortion;
        private Double verticalDistortion;
        private Long warpAxis;
        private Long warpStyle;

        /**
         * Bend [range -100..100].
         */
        public Builder bend(Double value) {
            this.bend = value;
            return this;
        }

        /**
         * Horizontal Distortion [range -100..100].
         */
        public Builder horizontalDistortion(Double value) {
            this.horizontalDistortion = value;
            return this;
        }

        /**
         * Vertical Distortion [range -100..100].
         */
        public Builder verticalDistortion(Double value) {
            this.verticalDistortion = value;
            return this;
        }

        /**
         * Warp Axis (0: Horizontal, 1: Vertical).
         */
        public Builder warpAxis(Long value) {
            this.warpAxis = value;
            return this;
        }

        /**
         * Warp Style (0: Arc, 1: Arc Lower, 2: Arc Upper, 3: Arch, 4: Bulge, 5: Shell Lower, 6: Shell Upper, 7: Flag, 8: Wave, 9: Fish, 10: Rise, 11: Fisheye, 12: Inflate, 13: Squeeze, 14: Twist).
         */
        public Builder warpStyle(Long value) {
            this.warpStyle = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateWarpOptions build() {
            return new CreateWarpOptions(this);
        }
    }
}
