package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Difference Matte` Keying effect.
 */
public final class CreateDifferenceMatteOptions {
    /**
     * Blur Before Difference [range 0..1000].
     */
    public final Double blurBeforeDifference;
    /**
     * Difference Layer.
     */
    public final Integer differenceLayer;
    /**
     * If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
     */
    public final Long ifLayerSizesDiffer;
    /**
     * Matching Softness [range 0..100].
     */
    public final Double matchingSoftness;
    /**
     * Matching Tolerance [range 0..100].
     */
    public final Double matchingTolerance;
    /**
     * View (0: Final Output, 1: Source Only, 2: Matte Only).
     */
    public final Long view;

    private CreateDifferenceMatteOptions(Builder builder) {
        this.blurBeforeDifference = builder.blurBeforeDifference;
        this.differenceLayer = builder.differenceLayer;
        this.ifLayerSizesDiffer = builder.ifLayerSizesDiffer;
        this.matchingSoftness = builder.matchingSoftness;
        this.matchingTolerance = builder.matchingTolerance;
        this.view = builder.view;
    }

    /**
     * Creates options for `CreateDifferenceMatteOptions` with positional values.
     */
    public CreateDifferenceMatteOptions() {
        this.blurBeforeDifference = null;
        this.differenceLayer = null;
        this.ifLayerSizesDiffer = null;
        this.matchingSoftness = null;
        this.matchingTolerance = null;
        this.view = null;
    }

    /**
     * Creates options for `CreateDifferenceMatteOptions` with positional values.
     */
    public CreateDifferenceMatteOptions(Long view) {
        this.blurBeforeDifference = null;
        this.differenceLayer = null;
        this.ifLayerSizesDiffer = null;
        this.matchingSoftness = null;
        this.matchingTolerance = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateDifferenceMatteOptions` with positional values.
     */
    public CreateDifferenceMatteOptions(Long view, Integer differenceLayer) {
        this.blurBeforeDifference = null;
        this.differenceLayer = differenceLayer;
        this.ifLayerSizesDiffer = null;
        this.matchingSoftness = null;
        this.matchingTolerance = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateDifferenceMatteOptions` with positional values.
     */
    public CreateDifferenceMatteOptions(Long view, Integer differenceLayer, Long ifLayerSizesDiffer) {
        this.blurBeforeDifference = null;
        this.differenceLayer = differenceLayer;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.matchingSoftness = null;
        this.matchingTolerance = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateDifferenceMatteOptions` with positional values.
     */
    public CreateDifferenceMatteOptions(Long view, Integer differenceLayer, Long ifLayerSizesDiffer, Double matchingTolerance) {
        this.blurBeforeDifference = null;
        this.differenceLayer = differenceLayer;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.matchingSoftness = null;
        this.matchingTolerance = matchingTolerance;
        this.view = view;
    }

    /**
     * Creates options for `CreateDifferenceMatteOptions` with positional values.
     */
    public CreateDifferenceMatteOptions(Long view, Integer differenceLayer, Long ifLayerSizesDiffer, Double matchingTolerance, Double matchingSoftness) {
        this.blurBeforeDifference = null;
        this.differenceLayer = differenceLayer;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.matchingSoftness = matchingSoftness;
        this.matchingTolerance = matchingTolerance;
        this.view = view;
    }

    /**
     * Creates options for `CreateDifferenceMatteOptions` with positional values.
     */
    public CreateDifferenceMatteOptions(Long view, Integer differenceLayer, Long ifLayerSizesDiffer, Double matchingTolerance, Double matchingSoftness, Double blurBeforeDifference) {
        this.blurBeforeDifference = blurBeforeDifference;
        this.differenceLayer = differenceLayer;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.matchingSoftness = matchingSoftness;
        this.matchingTolerance = matchingTolerance;
        this.view = view;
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
     * Builder for {@link CreateDifferenceMatteOptions}.
     */
    public static final class Builder {
        private Double blurBeforeDifference;
        private Integer differenceLayer;
        private Long ifLayerSizesDiffer;
        private Double matchingSoftness;
        private Double matchingTolerance;
        private Long view;

        /**
         * Blur Before Difference [range 0..1000].
         */
        public Builder blurBeforeDifference(Double value) {
            this.blurBeforeDifference = value;
            return this;
        }

        /**
         * Difference Layer.
         */
        public Builder differenceLayer(Integer value) {
            this.differenceLayer = value;
            return this;
        }

        /**
         * If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
         */
        public Builder ifLayerSizesDiffer(Long value) {
            this.ifLayerSizesDiffer = value;
            return this;
        }

        /**
         * Matching Softness [range 0..100].
         */
        public Builder matchingSoftness(Double value) {
            this.matchingSoftness = value;
            return this;
        }

        /**
         * Matching Tolerance [range 0..100].
         */
        public Builder matchingTolerance(Double value) {
            this.matchingTolerance = value;
            return this;
        }

        /**
         * View (0: Final Output, 1: Source Only, 2: Matte Only).
         */
        public Builder view(Long value) {
            this.view = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateDifferenceMatteOptions build() {
            return new CreateDifferenceMatteOptions(this);
        }
    }
}
