package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Edge Tile Repeat` Stylize effect.
 */
public final class CreateEdgeTileRepeatOptions {
    /**
     * Blend Borders [range 0..100].
     */
    public final Double blendBorders;
    /**
     * Expand Down [range 0..4000].
     */
    public final Double expandDown;
    /**
     * Expand Left [range 0..4000].
     */
    public final Double expandLeft;
    /**
     * Expand Right [range 0..4000].
     */
    public final Double expandRight;
    /**
     * Expand Up [range 0..4000].
     */
    public final Double expandUp;
    /**
     * Tiling (0: Repeat, 1: Unfold, 2: Checker Flip H, 3: Checker Flip V, 4: Checker Flip).
     */
    public final Long tiling;

    private CreateEdgeTileRepeatOptions(Builder builder) {
        this.blendBorders = builder.blendBorders;
        this.expandDown = builder.expandDown;
        this.expandLeft = builder.expandLeft;
        this.expandRight = builder.expandRight;
        this.expandUp = builder.expandUp;
        this.tiling = builder.tiling;
    }

    /**
     * Creates options for `CreateEdgeTileRepeatOptions` with positional values.
     */
    public CreateEdgeTileRepeatOptions() {
        this.blendBorders = null;
        this.expandDown = null;
        this.expandLeft = null;
        this.expandRight = null;
        this.expandUp = null;
        this.tiling = null;
    }

    /**
     * Creates options for `CreateEdgeTileRepeatOptions` with positional values.
     */
    public CreateEdgeTileRepeatOptions(Double expandRight) {
        this.blendBorders = null;
        this.expandDown = null;
        this.expandLeft = null;
        this.expandRight = expandRight;
        this.expandUp = null;
        this.tiling = null;
    }

    /**
     * Creates options for `CreateEdgeTileRepeatOptions` with positional values.
     */
    public CreateEdgeTileRepeatOptions(Double expandRight, Double expandLeft) {
        this.blendBorders = null;
        this.expandDown = null;
        this.expandLeft = expandLeft;
        this.expandRight = expandRight;
        this.expandUp = null;
        this.tiling = null;
    }

    /**
     * Creates options for `CreateEdgeTileRepeatOptions` with positional values.
     */
    public CreateEdgeTileRepeatOptions(Double expandRight, Double expandLeft, Double expandDown) {
        this.blendBorders = null;
        this.expandDown = expandDown;
        this.expandLeft = expandLeft;
        this.expandRight = expandRight;
        this.expandUp = null;
        this.tiling = null;
    }

    /**
     * Creates options for `CreateEdgeTileRepeatOptions` with positional values.
     */
    public CreateEdgeTileRepeatOptions(Double expandRight, Double expandLeft, Double expandDown, Double expandUp) {
        this.blendBorders = null;
        this.expandDown = expandDown;
        this.expandLeft = expandLeft;
        this.expandRight = expandRight;
        this.expandUp = expandUp;
        this.tiling = null;
    }

    /**
     * Creates options for `CreateEdgeTileRepeatOptions` with positional values.
     */
    public CreateEdgeTileRepeatOptions(Double expandRight, Double expandLeft, Double expandDown, Double expandUp, Long tiling) {
        this.blendBorders = null;
        this.expandDown = expandDown;
        this.expandLeft = expandLeft;
        this.expandRight = expandRight;
        this.expandUp = expandUp;
        this.tiling = tiling;
    }

    /**
     * Creates options for `CreateEdgeTileRepeatOptions` with positional values.
     */
    public CreateEdgeTileRepeatOptions(Double expandRight, Double expandLeft, Double expandDown, Double expandUp, Long tiling, Double blendBorders) {
        this.blendBorders = blendBorders;
        this.expandDown = expandDown;
        this.expandLeft = expandLeft;
        this.expandRight = expandRight;
        this.expandUp = expandUp;
        this.tiling = tiling;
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
     * Builder for {@link CreateEdgeTileRepeatOptions}.
     */
    public static final class Builder {
        private Double blendBorders;
        private Double expandDown;
        private Double expandLeft;
        private Double expandRight;
        private Double expandUp;
        private Long tiling;

        /**
         * Blend Borders [range 0..100].
         */
        public Builder blendBorders(Double value) {
            this.blendBorders = value;
            return this;
        }

        /**
         * Expand Down [range 0..4000].
         */
        public Builder expandDown(Double value) {
            this.expandDown = value;
            return this;
        }

        /**
         * Expand Left [range 0..4000].
         */
        public Builder expandLeft(Double value) {
            this.expandLeft = value;
            return this;
        }

        /**
         * Expand Right [range 0..4000].
         */
        public Builder expandRight(Double value) {
            this.expandRight = value;
            return this;
        }

        /**
         * Expand Up [range 0..4000].
         */
        public Builder expandUp(Double value) {
            this.expandUp = value;
            return this;
        }

        /**
         * Tiling (0: Repeat, 1: Unfold, 2: Checker Flip H, 3: Checker Flip V, 4: Checker Flip).
         */
        public Builder tiling(Long value) {
            this.tiling = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateEdgeTileRepeatOptions build() {
            return new CreateEdgeTileRepeatOptions(this);
        }
    }
}
