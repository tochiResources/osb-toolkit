package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Tracked Shape Matte` Matte effect.
 */
public final class CreateTrackedShapeMatteOptions {
    /**
     * Blend mode (0: Add, 1: Subtract, 2: Intersect, 3: Difference).
     */
    public final Long blendMode;
    /**
     * Invert.
     */
    public final Boolean invert;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Render edge width.
     */
    public final Boolean renderEdgeWidth;
    /**
     * Render type (0: Shape cutout, 1: Color composite, 2: Color shape cutout).
     */
    public final Long renderType;
    /**
     * Shape colour.
     */
    public final Color4 shapeColour;

    private CreateTrackedShapeMatteOptions(Builder builder) {
        this.blendMode = builder.blendMode;
        this.invert = builder.invert;
        this.opacity = builder.opacity;
        this.renderEdgeWidth = builder.renderEdgeWidth;
        this.renderType = builder.renderType;
        this.shapeColour = builder.shapeColour;
    }

    /**
     * Creates options for `CreateTrackedShapeMatteOptions` with positional values.
     */
    public CreateTrackedShapeMatteOptions() {
        this.blendMode = null;
        this.invert = null;
        this.opacity = null;
        this.renderEdgeWidth = null;
        this.renderType = null;
        this.shapeColour = null;
    }

    /**
     * Creates options for `CreateTrackedShapeMatteOptions` with positional values.
     */
    public CreateTrackedShapeMatteOptions(Long blendMode) {
        this.blendMode = blendMode;
        this.invert = null;
        this.opacity = null;
        this.renderEdgeWidth = null;
        this.renderType = null;
        this.shapeColour = null;
    }

    /**
     * Creates options for `CreateTrackedShapeMatteOptions` with positional values.
     */
    public CreateTrackedShapeMatteOptions(Long blendMode, Boolean invert) {
        this.blendMode = blendMode;
        this.invert = invert;
        this.opacity = null;
        this.renderEdgeWidth = null;
        this.renderType = null;
        this.shapeColour = null;
    }

    /**
     * Creates options for `CreateTrackedShapeMatteOptions` with positional values.
     */
    public CreateTrackedShapeMatteOptions(Long blendMode, Boolean invert, Boolean renderEdgeWidth) {
        this.blendMode = blendMode;
        this.invert = invert;
        this.opacity = null;
        this.renderEdgeWidth = renderEdgeWidth;
        this.renderType = null;
        this.shapeColour = null;
    }

    /**
     * Creates options for `CreateTrackedShapeMatteOptions` with positional values.
     */
    public CreateTrackedShapeMatteOptions(Long blendMode, Boolean invert, Boolean renderEdgeWidth, Long renderType) {
        this.blendMode = blendMode;
        this.invert = invert;
        this.opacity = null;
        this.renderEdgeWidth = renderEdgeWidth;
        this.renderType = renderType;
        this.shapeColour = null;
    }

    /**
     * Creates options for `CreateTrackedShapeMatteOptions` with positional values.
     */
    public CreateTrackedShapeMatteOptions(Long blendMode, Boolean invert, Boolean renderEdgeWidth, Long renderType, Color4 shapeColour) {
        this.blendMode = blendMode;
        this.invert = invert;
        this.opacity = null;
        this.renderEdgeWidth = renderEdgeWidth;
        this.renderType = renderType;
        this.shapeColour = shapeColour;
    }

    /**
     * Creates options for `CreateTrackedShapeMatteOptions` with positional values.
     */
    public CreateTrackedShapeMatteOptions(Long blendMode, Boolean invert, Boolean renderEdgeWidth, Long renderType, Color4 shapeColour, Double opacity) {
        this.blendMode = blendMode;
        this.invert = invert;
        this.opacity = opacity;
        this.renderEdgeWidth = renderEdgeWidth;
        this.renderType = renderType;
        this.shapeColour = shapeColour;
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
     * Builder for {@link CreateTrackedShapeMatteOptions}.
     */
    public static final class Builder {
        private Long blendMode;
        private Boolean invert;
        private Double opacity;
        private Boolean renderEdgeWidth;
        private Long renderType;
        private Color4 shapeColour;

        /**
         * Blend mode (0: Add, 1: Subtract, 2: Intersect, 3: Difference).
         */
        public Builder blendMode(Long value) {
            this.blendMode = value;
            return this;
        }

        /**
         * Invert.
         */
        public Builder invert(Boolean value) {
            this.invert = value;
            return this;
        }

        /**
         * Opacity [range 0..100].
         */
        public Builder opacity(Double value) {
            this.opacity = value;
            return this;
        }

        /**
         * Render edge width.
         */
        public Builder renderEdgeWidth(Boolean value) {
            this.renderEdgeWidth = value;
            return this;
        }

        /**
         * Render type (0: Shape cutout, 1: Color composite, 2: Color shape cutout).
         */
        public Builder renderType(Long value) {
            this.renderType = value;
            return this;
        }

        /**
         * Shape colour.
         */
        public Builder shapeColour(Color4 value) {
            this.shapeColour = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTrackedShapeMatteOptions build() {
            return new CreateTrackedShapeMatteOptions(this);
        }
    }
}
