package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `3D Glasses` Perspective effect.
 */
public final class Create3DGlassesOptions {
    /**
     * Balance [range 0..20].
     */
    public final Double balance;
    /**
     * Swap Left-Right.
     */
    public final Boolean leftRightSwap;
    /**
     * Left View.
     */
    public final Integer leftView;
    /**
     * Right View.
     */
    public final Integer rightView;
    /**
     * Scene Convergence [range -1000..1000].
     */
    public final Double sceneConvergence;
    /**
     * Units (0: Pixels, 1: % of Source).
     */
    public final Long units;
    /**
     * Vertical Alignment [range -1000..1000].
     */
    public final Double verticalAlignment;
    /**
     * 3D View (0: Stereo Pair (Side by Side), 1: Over Under, 2: Interlace Upper L Lower R, 3: Red Green LR, 4: Red Blue LR, 5: Balanced Colored Red Blue, 6: Balanced Red Green LR, 7: Balanced Red Blue LR, 8: Difference).
     */
    public final Long view3d;

    private Create3DGlassesOptions(Builder builder) {
        this.balance = builder.balance;
        this.leftRightSwap = builder.leftRightSwap;
        this.leftView = builder.leftView;
        this.rightView = builder.rightView;
        this.sceneConvergence = builder.sceneConvergence;
        this.units = builder.units;
        this.verticalAlignment = builder.verticalAlignment;
        this.view3d = builder.view3d;
    }

    /**
     * Creates options for `Create3DGlassesOptions` with positional values.
     */
    public Create3DGlassesOptions() {
        this.balance = null;
        this.leftRightSwap = null;
        this.leftView = null;
        this.rightView = null;
        this.sceneConvergence = null;
        this.units = null;
        this.verticalAlignment = null;
        this.view3d = null;
    }

    /**
     * Creates options for `Create3DGlassesOptions` with positional values.
     */
    public Create3DGlassesOptions(Integer leftView) {
        this.balance = null;
        this.leftRightSwap = null;
        this.leftView = leftView;
        this.rightView = null;
        this.sceneConvergence = null;
        this.units = null;
        this.verticalAlignment = null;
        this.view3d = null;
    }

    /**
     * Creates options for `Create3DGlassesOptions` with positional values.
     */
    public Create3DGlassesOptions(Integer leftView, Integer rightView) {
        this.balance = null;
        this.leftRightSwap = null;
        this.leftView = leftView;
        this.rightView = rightView;
        this.sceneConvergence = null;
        this.units = null;
        this.verticalAlignment = null;
        this.view3d = null;
    }

    /**
     * Creates options for `Create3DGlassesOptions` with positional values.
     */
    public Create3DGlassesOptions(Integer leftView, Integer rightView, Double sceneConvergence) {
        this.balance = null;
        this.leftRightSwap = null;
        this.leftView = leftView;
        this.rightView = rightView;
        this.sceneConvergence = sceneConvergence;
        this.units = null;
        this.verticalAlignment = null;
        this.view3d = null;
    }

    /**
     * Creates options for `Create3DGlassesOptions` with positional values.
     */
    public Create3DGlassesOptions(Integer leftView, Integer rightView, Double sceneConvergence, Double verticalAlignment) {
        this.balance = null;
        this.leftRightSwap = null;
        this.leftView = leftView;
        this.rightView = rightView;
        this.sceneConvergence = sceneConvergence;
        this.units = null;
        this.verticalAlignment = verticalAlignment;
        this.view3d = null;
    }

    /**
     * Creates options for `Create3DGlassesOptions` with positional values.
     */
    public Create3DGlassesOptions(Integer leftView, Integer rightView, Double sceneConvergence, Double verticalAlignment, Long units) {
        this.balance = null;
        this.leftRightSwap = null;
        this.leftView = leftView;
        this.rightView = rightView;
        this.sceneConvergence = sceneConvergence;
        this.units = units;
        this.verticalAlignment = verticalAlignment;
        this.view3d = null;
    }

    /**
     * Creates options for `Create3DGlassesOptions` with positional values.
     */
    public Create3DGlassesOptions(Integer leftView, Integer rightView, Double sceneConvergence, Double verticalAlignment, Long units, Boolean leftRightSwap) {
        this.balance = null;
        this.leftRightSwap = leftRightSwap;
        this.leftView = leftView;
        this.rightView = rightView;
        this.sceneConvergence = sceneConvergence;
        this.units = units;
        this.verticalAlignment = verticalAlignment;
        this.view3d = null;
    }

    /**
     * Creates options for `Create3DGlassesOptions` with positional values.
     */
    public Create3DGlassesOptions(Integer leftView, Integer rightView, Double sceneConvergence, Double verticalAlignment, Long units, Boolean leftRightSwap, Long view3d) {
        this.balance = null;
        this.leftRightSwap = leftRightSwap;
        this.leftView = leftView;
        this.rightView = rightView;
        this.sceneConvergence = sceneConvergence;
        this.units = units;
        this.verticalAlignment = verticalAlignment;
        this.view3d = view3d;
    }

    /**
     * Creates options for `Create3DGlassesOptions` with positional values.
     */
    public Create3DGlassesOptions(Integer leftView, Integer rightView, Double sceneConvergence, Double verticalAlignment, Long units, Boolean leftRightSwap, Long view3d, Double balance) {
        this.balance = balance;
        this.leftRightSwap = leftRightSwap;
        this.leftView = leftView;
        this.rightView = rightView;
        this.sceneConvergence = sceneConvergence;
        this.units = units;
        this.verticalAlignment = verticalAlignment;
        this.view3d = view3d;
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
     * Builder for {@link Create3DGlassesOptions}.
     */
    public static final class Builder {
        private Double balance;
        private Boolean leftRightSwap;
        private Integer leftView;
        private Integer rightView;
        private Double sceneConvergence;
        private Long units;
        private Double verticalAlignment;
        private Long view3d;

        /**
         * Balance [range 0..20].
         */
        public Builder balance(Double value) {
            this.balance = value;
            return this;
        }

        /**
         * Swap Left-Right.
         */
        public Builder leftRightSwap(Boolean value) {
            this.leftRightSwap = value;
            return this;
        }

        /**
         * Left View.
         */
        public Builder leftView(Integer value) {
            this.leftView = value;
            return this;
        }

        /**
         * Right View.
         */
        public Builder rightView(Integer value) {
            this.rightView = value;
            return this;
        }

        /**
         * Scene Convergence [range -1000..1000].
         */
        public Builder sceneConvergence(Double value) {
            this.sceneConvergence = value;
            return this;
        }

        /**
         * Units (0: Pixels, 1: % of Source).
         */
        public Builder units(Long value) {
            this.units = value;
            return this;
        }

        /**
         * Vertical Alignment [range -1000..1000].
         */
        public Builder verticalAlignment(Double value) {
            this.verticalAlignment = value;
            return this;
        }

        /**
         * 3D View (0: Stereo Pair (Side by Side), 1: Over Under, 2: Interlace Upper L Lower R, 3: Red Green LR, 4: Red Blue LR, 5: Balanced Colored Red Blue, 6: Balanced Red Green LR, 7: Balanced Red Blue LR, 8: Difference).
         */
        public Builder view3d(Long value) {
            this.view3d = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Create3DGlassesOptions build() {
            return new Create3DGlassesOptions(this);
        }
    }
}
