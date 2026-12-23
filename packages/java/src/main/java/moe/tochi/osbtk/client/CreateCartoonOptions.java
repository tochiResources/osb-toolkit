package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Cartoon` Stylize effect.
 */
public final class CreateCartoonOptions {
    /**
     * Edge Black Level [range 0..100].
     */
    public final Double advancedEdgeBlackLevel;
    /**
     * Edge Contrast [range 0..1].
     */
    public final Double advancedEdgeContrast;
    /**
     * Edge Enhancement [range -100..100].
     */
    public final Double advancedEdgeEnhancement;
    /**
     * Detail Radius [range 0..50].
     */
    public final Double detailRadius;
    /**
     * Detail Threshold [range 0..100].
     */
    public final Double detailThreshold;
    /**
     * Opacity [range 0..100].
     */
    public final Double edgeEdgeOpacity;
    /**
     * Softness [range 0..100].
     */
    public final Double edgeEdgeSoftness;
    /**
     * Threshold [range 0..5].
     */
    public final Double edgeEdgeThreshold;
    /**
     * Width [range 0..10].
     */
    public final Double edgeEdgeWidth;
    /**
     * Shading Smoothness [range 0..100].
     */
    public final Double fillShadingSmoothness;
    /**
     * Shading Steps [range 1..64].
     */
    public final Double fillShadingSteps;
    /**
     * Render (0: Fill, 1: Edges, 2: Fill & Edges).
     */
    public final Long render;

    private CreateCartoonOptions(Builder builder) {
        this.advancedEdgeBlackLevel = builder.advancedEdgeBlackLevel;
        this.advancedEdgeContrast = builder.advancedEdgeContrast;
        this.advancedEdgeEnhancement = builder.advancedEdgeEnhancement;
        this.detailRadius = builder.detailRadius;
        this.detailThreshold = builder.detailThreshold;
        this.edgeEdgeOpacity = builder.edgeEdgeOpacity;
        this.edgeEdgeSoftness = builder.edgeEdgeSoftness;
        this.edgeEdgeThreshold = builder.edgeEdgeThreshold;
        this.edgeEdgeWidth = builder.edgeEdgeWidth;
        this.fillShadingSmoothness = builder.fillShadingSmoothness;
        this.fillShadingSteps = builder.fillShadingSteps;
        this.render = builder.render;
    }

    /**
     * Creates options for `CreateCartoonOptions` with positional values.
     */
    public CreateCartoonOptions() {
        this.advancedEdgeBlackLevel = null;
        this.advancedEdgeContrast = null;
        this.advancedEdgeEnhancement = null;
        this.detailRadius = null;
        this.detailThreshold = null;
        this.edgeEdgeOpacity = null;
        this.edgeEdgeSoftness = null;
        this.edgeEdgeThreshold = null;
        this.edgeEdgeWidth = null;
        this.fillShadingSmoothness = null;
        this.fillShadingSteps = null;
        this.render = null;
    }

    /**
     * Creates options for `CreateCartoonOptions` with positional values.
     */
    public CreateCartoonOptions(Long render) {
        this.advancedEdgeBlackLevel = null;
        this.advancedEdgeContrast = null;
        this.advancedEdgeEnhancement = null;
        this.detailRadius = null;
        this.detailThreshold = null;
        this.edgeEdgeOpacity = null;
        this.edgeEdgeSoftness = null;
        this.edgeEdgeThreshold = null;
        this.edgeEdgeWidth = null;
        this.fillShadingSmoothness = null;
        this.fillShadingSteps = null;
        this.render = render;
    }

    /**
     * Creates options for `CreateCartoonOptions` with positional values.
     */
    public CreateCartoonOptions(Long render, Double detailRadius) {
        this.advancedEdgeBlackLevel = null;
        this.advancedEdgeContrast = null;
        this.advancedEdgeEnhancement = null;
        this.detailRadius = detailRadius;
        this.detailThreshold = null;
        this.edgeEdgeOpacity = null;
        this.edgeEdgeSoftness = null;
        this.edgeEdgeThreshold = null;
        this.edgeEdgeWidth = null;
        this.fillShadingSmoothness = null;
        this.fillShadingSteps = null;
        this.render = render;
    }

    /**
     * Creates options for `CreateCartoonOptions` with positional values.
     */
    public CreateCartoonOptions(Long render, Double detailRadius, Double detailThreshold) {
        this.advancedEdgeBlackLevel = null;
        this.advancedEdgeContrast = null;
        this.advancedEdgeEnhancement = null;
        this.detailRadius = detailRadius;
        this.detailThreshold = detailThreshold;
        this.edgeEdgeOpacity = null;
        this.edgeEdgeSoftness = null;
        this.edgeEdgeThreshold = null;
        this.edgeEdgeWidth = null;
        this.fillShadingSmoothness = null;
        this.fillShadingSteps = null;
        this.render = render;
    }

    /**
     * Creates options for `CreateCartoonOptions` with positional values.
     */
    public CreateCartoonOptions(Long render, Double detailRadius, Double detailThreshold, Double fillShadingSteps) {
        this.advancedEdgeBlackLevel = null;
        this.advancedEdgeContrast = null;
        this.advancedEdgeEnhancement = null;
        this.detailRadius = detailRadius;
        this.detailThreshold = detailThreshold;
        this.edgeEdgeOpacity = null;
        this.edgeEdgeSoftness = null;
        this.edgeEdgeThreshold = null;
        this.edgeEdgeWidth = null;
        this.fillShadingSmoothness = null;
        this.fillShadingSteps = fillShadingSteps;
        this.render = render;
    }

    /**
     * Creates options for `CreateCartoonOptions` with positional values.
     */
    public CreateCartoonOptions(Long render, Double detailRadius, Double detailThreshold, Double fillShadingSteps, Double fillShadingSmoothness) {
        this.advancedEdgeBlackLevel = null;
        this.advancedEdgeContrast = null;
        this.advancedEdgeEnhancement = null;
        this.detailRadius = detailRadius;
        this.detailThreshold = detailThreshold;
        this.edgeEdgeOpacity = null;
        this.edgeEdgeSoftness = null;
        this.edgeEdgeThreshold = null;
        this.edgeEdgeWidth = null;
        this.fillShadingSmoothness = fillShadingSmoothness;
        this.fillShadingSteps = fillShadingSteps;
        this.render = render;
    }

    /**
     * Creates options for `CreateCartoonOptions` with positional values.
     */
    public CreateCartoonOptions(Long render, Double detailRadius, Double detailThreshold, Double fillShadingSteps, Double fillShadingSmoothness, Double edgeEdgeThreshold) {
        this.advancedEdgeBlackLevel = null;
        this.advancedEdgeContrast = null;
        this.advancedEdgeEnhancement = null;
        this.detailRadius = detailRadius;
        this.detailThreshold = detailThreshold;
        this.edgeEdgeOpacity = null;
        this.edgeEdgeSoftness = null;
        this.edgeEdgeThreshold = edgeEdgeThreshold;
        this.edgeEdgeWidth = null;
        this.fillShadingSmoothness = fillShadingSmoothness;
        this.fillShadingSteps = fillShadingSteps;
        this.render = render;
    }

    /**
     * Creates options for `CreateCartoonOptions` with positional values.
     */
    public CreateCartoonOptions(Long render, Double detailRadius, Double detailThreshold, Double fillShadingSteps, Double fillShadingSmoothness, Double edgeEdgeThreshold, Double edgeEdgeWidth) {
        this.advancedEdgeBlackLevel = null;
        this.advancedEdgeContrast = null;
        this.advancedEdgeEnhancement = null;
        this.detailRadius = detailRadius;
        this.detailThreshold = detailThreshold;
        this.edgeEdgeOpacity = null;
        this.edgeEdgeSoftness = null;
        this.edgeEdgeThreshold = edgeEdgeThreshold;
        this.edgeEdgeWidth = edgeEdgeWidth;
        this.fillShadingSmoothness = fillShadingSmoothness;
        this.fillShadingSteps = fillShadingSteps;
        this.render = render;
    }

    /**
     * Creates options for `CreateCartoonOptions` with positional values.
     */
    public CreateCartoonOptions(Long render, Double detailRadius, Double detailThreshold, Double fillShadingSteps, Double fillShadingSmoothness, Double edgeEdgeThreshold, Double edgeEdgeWidth, Double edgeEdgeSoftness) {
        this.advancedEdgeBlackLevel = null;
        this.advancedEdgeContrast = null;
        this.advancedEdgeEnhancement = null;
        this.detailRadius = detailRadius;
        this.detailThreshold = detailThreshold;
        this.edgeEdgeOpacity = null;
        this.edgeEdgeSoftness = edgeEdgeSoftness;
        this.edgeEdgeThreshold = edgeEdgeThreshold;
        this.edgeEdgeWidth = edgeEdgeWidth;
        this.fillShadingSmoothness = fillShadingSmoothness;
        this.fillShadingSteps = fillShadingSteps;
        this.render = render;
    }

    /**
     * Creates options for `CreateCartoonOptions` with positional values.
     */
    public CreateCartoonOptions(Long render, Double detailRadius, Double detailThreshold, Double fillShadingSteps, Double fillShadingSmoothness, Double edgeEdgeThreshold, Double edgeEdgeWidth, Double edgeEdgeSoftness, Double edgeEdgeOpacity) {
        this.advancedEdgeBlackLevel = null;
        this.advancedEdgeContrast = null;
        this.advancedEdgeEnhancement = null;
        this.detailRadius = detailRadius;
        this.detailThreshold = detailThreshold;
        this.edgeEdgeOpacity = edgeEdgeOpacity;
        this.edgeEdgeSoftness = edgeEdgeSoftness;
        this.edgeEdgeThreshold = edgeEdgeThreshold;
        this.edgeEdgeWidth = edgeEdgeWidth;
        this.fillShadingSmoothness = fillShadingSmoothness;
        this.fillShadingSteps = fillShadingSteps;
        this.render = render;
    }

    /**
     * Creates options for `CreateCartoonOptions` with positional values.
     */
    public CreateCartoonOptions(Long render, Double detailRadius, Double detailThreshold, Double fillShadingSteps, Double fillShadingSmoothness, Double edgeEdgeThreshold, Double edgeEdgeWidth, Double edgeEdgeSoftness, Double edgeEdgeOpacity, Double advancedEdgeEnhancement) {
        this.advancedEdgeBlackLevel = null;
        this.advancedEdgeContrast = null;
        this.advancedEdgeEnhancement = advancedEdgeEnhancement;
        this.detailRadius = detailRadius;
        this.detailThreshold = detailThreshold;
        this.edgeEdgeOpacity = edgeEdgeOpacity;
        this.edgeEdgeSoftness = edgeEdgeSoftness;
        this.edgeEdgeThreshold = edgeEdgeThreshold;
        this.edgeEdgeWidth = edgeEdgeWidth;
        this.fillShadingSmoothness = fillShadingSmoothness;
        this.fillShadingSteps = fillShadingSteps;
        this.render = render;
    }

    /**
     * Creates options for `CreateCartoonOptions` with positional values.
     */
    public CreateCartoonOptions(Long render, Double detailRadius, Double detailThreshold, Double fillShadingSteps, Double fillShadingSmoothness, Double edgeEdgeThreshold, Double edgeEdgeWidth, Double edgeEdgeSoftness, Double edgeEdgeOpacity, Double advancedEdgeEnhancement, Double advancedEdgeBlackLevel) {
        this.advancedEdgeBlackLevel = advancedEdgeBlackLevel;
        this.advancedEdgeContrast = null;
        this.advancedEdgeEnhancement = advancedEdgeEnhancement;
        this.detailRadius = detailRadius;
        this.detailThreshold = detailThreshold;
        this.edgeEdgeOpacity = edgeEdgeOpacity;
        this.edgeEdgeSoftness = edgeEdgeSoftness;
        this.edgeEdgeThreshold = edgeEdgeThreshold;
        this.edgeEdgeWidth = edgeEdgeWidth;
        this.fillShadingSmoothness = fillShadingSmoothness;
        this.fillShadingSteps = fillShadingSteps;
        this.render = render;
    }

    /**
     * Creates options for `CreateCartoonOptions` with positional values.
     */
    public CreateCartoonOptions(Long render, Double detailRadius, Double detailThreshold, Double fillShadingSteps, Double fillShadingSmoothness, Double edgeEdgeThreshold, Double edgeEdgeWidth, Double edgeEdgeSoftness, Double edgeEdgeOpacity, Double advancedEdgeEnhancement, Double advancedEdgeBlackLevel, Double advancedEdgeContrast) {
        this.advancedEdgeBlackLevel = advancedEdgeBlackLevel;
        this.advancedEdgeContrast = advancedEdgeContrast;
        this.advancedEdgeEnhancement = advancedEdgeEnhancement;
        this.detailRadius = detailRadius;
        this.detailThreshold = detailThreshold;
        this.edgeEdgeOpacity = edgeEdgeOpacity;
        this.edgeEdgeSoftness = edgeEdgeSoftness;
        this.edgeEdgeThreshold = edgeEdgeThreshold;
        this.edgeEdgeWidth = edgeEdgeWidth;
        this.fillShadingSmoothness = fillShadingSmoothness;
        this.fillShadingSteps = fillShadingSteps;
        this.render = render;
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
     * Builder for {@link CreateCartoonOptions}.
     */
    public static final class Builder {
        private Double advancedEdgeBlackLevel;
        private Double advancedEdgeContrast;
        private Double advancedEdgeEnhancement;
        private Double detailRadius;
        private Double detailThreshold;
        private Double edgeEdgeOpacity;
        private Double edgeEdgeSoftness;
        private Double edgeEdgeThreshold;
        private Double edgeEdgeWidth;
        private Double fillShadingSmoothness;
        private Double fillShadingSteps;
        private Long render;

        /**
         * Edge Black Level [range 0..100].
         */
        public Builder advancedEdgeBlackLevel(Double value) {
            this.advancedEdgeBlackLevel = value;
            return this;
        }

        /**
         * Edge Contrast [range 0..1].
         */
        public Builder advancedEdgeContrast(Double value) {
            this.advancedEdgeContrast = value;
            return this;
        }

        /**
         * Edge Enhancement [range -100..100].
         */
        public Builder advancedEdgeEnhancement(Double value) {
            this.advancedEdgeEnhancement = value;
            return this;
        }

        /**
         * Detail Radius [range 0..50].
         */
        public Builder detailRadius(Double value) {
            this.detailRadius = value;
            return this;
        }

        /**
         * Detail Threshold [range 0..100].
         */
        public Builder detailThreshold(Double value) {
            this.detailThreshold = value;
            return this;
        }

        /**
         * Opacity [range 0..100].
         */
        public Builder edgeEdgeOpacity(Double value) {
            this.edgeEdgeOpacity = value;
            return this;
        }

        /**
         * Softness [range 0..100].
         */
        public Builder edgeEdgeSoftness(Double value) {
            this.edgeEdgeSoftness = value;
            return this;
        }

        /**
         * Threshold [range 0..5].
         */
        public Builder edgeEdgeThreshold(Double value) {
            this.edgeEdgeThreshold = value;
            return this;
        }

        /**
         * Width [range 0..10].
         */
        public Builder edgeEdgeWidth(Double value) {
            this.edgeEdgeWidth = value;
            return this;
        }

        /**
         * Shading Smoothness [range 0..100].
         */
        public Builder fillShadingSmoothness(Double value) {
            this.fillShadingSmoothness = value;
            return this;
        }

        /**
         * Shading Steps [range 1..64].
         */
        public Builder fillShadingSteps(Double value) {
            this.fillShadingSteps = value;
            return this;
        }

        /**
         * Render (0: Fill, 1: Edges, 2: Fill & Edges).
         */
        public Builder render(Long value) {
            this.render = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCartoonOptions build() {
            return new CreateCartoonOptions(this);
        }
    }
}
