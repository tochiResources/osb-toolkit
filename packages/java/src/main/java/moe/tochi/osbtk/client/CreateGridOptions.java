package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Grid` Generate effect.
 */
public final class CreateGridOptions {
    /**
     * Anchor.
     */
    public final Vector2 anchor;
    /**
     * Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
     */
    public final Long blendingMode;
    /**
     * Border [range 0..2000].
     */
    public final Double border;
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Corner.
     */
    public final Vector2 corner;
    /**
     * Height [range 0..1000].
     */
    public final Double featherFeatherHeight;
    /**
     * Width [range 0..1000].
     */
    public final Double featherFeatherWidth;
    /**
     * Height [range 1..4000].
     */
    public final Double height;
    /**
     * Invert Grid.
     */
    public final Boolean invertGrid;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Size From (0: Corner Point, 1: Width Slider, 2: Width & Height Sliders).
     */
    public final Long sizeFrom;
    /**
     * Width [range 1..4000].
     */
    public final Double width;

    private CreateGridOptions(Builder builder) {
        this.anchor = builder.anchor;
        this.blendingMode = builder.blendingMode;
        this.border = builder.border;
        this.color = builder.color;
        this.corner = builder.corner;
        this.featherFeatherHeight = builder.featherFeatherHeight;
        this.featherFeatherWidth = builder.featherFeatherWidth;
        this.height = builder.height;
        this.invertGrid = builder.invertGrid;
        this.opacity = builder.opacity;
        this.sizeFrom = builder.sizeFrom;
        this.width = builder.width;
    }

    /**
     * Creates options for `CreateGridOptions` with positional values.
     */
    public CreateGridOptions() {
        this.anchor = null;
        this.blendingMode = null;
        this.border = null;
        this.color = null;
        this.corner = null;
        this.featherFeatherHeight = null;
        this.featherFeatherWidth = null;
        this.height = null;
        this.invertGrid = null;
        this.opacity = null;
        this.sizeFrom = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateGridOptions` with positional values.
     */
    public CreateGridOptions(Vector2 anchor) {
        this.anchor = anchor;
        this.blendingMode = null;
        this.border = null;
        this.color = null;
        this.corner = null;
        this.featherFeatherHeight = null;
        this.featherFeatherWidth = null;
        this.height = null;
        this.invertGrid = null;
        this.opacity = null;
        this.sizeFrom = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateGridOptions` with positional values.
     */
    public CreateGridOptions(Vector2 anchor, Long sizeFrom) {
        this.anchor = anchor;
        this.blendingMode = null;
        this.border = null;
        this.color = null;
        this.corner = null;
        this.featherFeatherHeight = null;
        this.featherFeatherWidth = null;
        this.height = null;
        this.invertGrid = null;
        this.opacity = null;
        this.sizeFrom = sizeFrom;
        this.width = null;
    }

    /**
     * Creates options for `CreateGridOptions` with positional values.
     */
    public CreateGridOptions(Vector2 anchor, Long sizeFrom, Vector2 corner) {
        this.anchor = anchor;
        this.blendingMode = null;
        this.border = null;
        this.color = null;
        this.corner = corner;
        this.featherFeatherHeight = null;
        this.featherFeatherWidth = null;
        this.height = null;
        this.invertGrid = null;
        this.opacity = null;
        this.sizeFrom = sizeFrom;
        this.width = null;
    }

    /**
     * Creates options for `CreateGridOptions` with positional values.
     */
    public CreateGridOptions(Vector2 anchor, Long sizeFrom, Vector2 corner, Double width) {
        this.anchor = anchor;
        this.blendingMode = null;
        this.border = null;
        this.color = null;
        this.corner = corner;
        this.featherFeatherHeight = null;
        this.featherFeatherWidth = null;
        this.height = null;
        this.invertGrid = null;
        this.opacity = null;
        this.sizeFrom = sizeFrom;
        this.width = width;
    }

    /**
     * Creates options for `CreateGridOptions` with positional values.
     */
    public CreateGridOptions(Vector2 anchor, Long sizeFrom, Vector2 corner, Double width, Double height) {
        this.anchor = anchor;
        this.blendingMode = null;
        this.border = null;
        this.color = null;
        this.corner = corner;
        this.featherFeatherHeight = null;
        this.featherFeatherWidth = null;
        this.height = height;
        this.invertGrid = null;
        this.opacity = null;
        this.sizeFrom = sizeFrom;
        this.width = width;
    }

    /**
     * Creates options for `CreateGridOptions` with positional values.
     */
    public CreateGridOptions(Vector2 anchor, Long sizeFrom, Vector2 corner, Double width, Double height, Double border) {
        this.anchor = anchor;
        this.blendingMode = null;
        this.border = border;
        this.color = null;
        this.corner = corner;
        this.featherFeatherHeight = null;
        this.featherFeatherWidth = null;
        this.height = height;
        this.invertGrid = null;
        this.opacity = null;
        this.sizeFrom = sizeFrom;
        this.width = width;
    }

    /**
     * Creates options for `CreateGridOptions` with positional values.
     */
    public CreateGridOptions(Vector2 anchor, Long sizeFrom, Vector2 corner, Double width, Double height, Double border, Double featherFeatherWidth) {
        this.anchor = anchor;
        this.blendingMode = null;
        this.border = border;
        this.color = null;
        this.corner = corner;
        this.featherFeatherHeight = null;
        this.featherFeatherWidth = featherFeatherWidth;
        this.height = height;
        this.invertGrid = null;
        this.opacity = null;
        this.sizeFrom = sizeFrom;
        this.width = width;
    }

    /**
     * Creates options for `CreateGridOptions` with positional values.
     */
    public CreateGridOptions(Vector2 anchor, Long sizeFrom, Vector2 corner, Double width, Double height, Double border, Double featherFeatherWidth, Double featherFeatherHeight) {
        this.anchor = anchor;
        this.blendingMode = null;
        this.border = border;
        this.color = null;
        this.corner = corner;
        this.featherFeatherHeight = featherFeatherHeight;
        this.featherFeatherWidth = featherFeatherWidth;
        this.height = height;
        this.invertGrid = null;
        this.opacity = null;
        this.sizeFrom = sizeFrom;
        this.width = width;
    }

    /**
     * Creates options for `CreateGridOptions` with positional values.
     */
    public CreateGridOptions(Vector2 anchor, Long sizeFrom, Vector2 corner, Double width, Double height, Double border, Double featherFeatherWidth, Double featherFeatherHeight, Boolean invertGrid) {
        this.anchor = anchor;
        this.blendingMode = null;
        this.border = border;
        this.color = null;
        this.corner = corner;
        this.featherFeatherHeight = featherFeatherHeight;
        this.featherFeatherWidth = featherFeatherWidth;
        this.height = height;
        this.invertGrid = invertGrid;
        this.opacity = null;
        this.sizeFrom = sizeFrom;
        this.width = width;
    }

    /**
     * Creates options for `CreateGridOptions` with positional values.
     */
    public CreateGridOptions(Vector2 anchor, Long sizeFrom, Vector2 corner, Double width, Double height, Double border, Double featherFeatherWidth, Double featherFeatherHeight, Boolean invertGrid, Color4 color) {
        this.anchor = anchor;
        this.blendingMode = null;
        this.border = border;
        this.color = color;
        this.corner = corner;
        this.featherFeatherHeight = featherFeatherHeight;
        this.featherFeatherWidth = featherFeatherWidth;
        this.height = height;
        this.invertGrid = invertGrid;
        this.opacity = null;
        this.sizeFrom = sizeFrom;
        this.width = width;
    }

    /**
     * Creates options for `CreateGridOptions` with positional values.
     */
    public CreateGridOptions(Vector2 anchor, Long sizeFrom, Vector2 corner, Double width, Double height, Double border, Double featherFeatherWidth, Double featherFeatherHeight, Boolean invertGrid, Color4 color, Double opacity) {
        this.anchor = anchor;
        this.blendingMode = null;
        this.border = border;
        this.color = color;
        this.corner = corner;
        this.featherFeatherHeight = featherFeatherHeight;
        this.featherFeatherWidth = featherFeatherWidth;
        this.height = height;
        this.invertGrid = invertGrid;
        this.opacity = opacity;
        this.sizeFrom = sizeFrom;
        this.width = width;
    }

    /**
     * Creates options for `CreateGridOptions` with positional values.
     */
    public CreateGridOptions(Vector2 anchor, Long sizeFrom, Vector2 corner, Double width, Double height, Double border, Double featherFeatherWidth, Double featherFeatherHeight, Boolean invertGrid, Color4 color, Double opacity, Long blendingMode) {
        this.anchor = anchor;
        this.blendingMode = blendingMode;
        this.border = border;
        this.color = color;
        this.corner = corner;
        this.featherFeatherHeight = featherFeatherHeight;
        this.featherFeatherWidth = featherFeatherWidth;
        this.height = height;
        this.invertGrid = invertGrid;
        this.opacity = opacity;
        this.sizeFrom = sizeFrom;
        this.width = width;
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
     * Builder for {@link CreateGridOptions}.
     */
    public static final class Builder {
        private Vector2 anchor;
        private Long blendingMode;
        private Double border;
        private Color4 color;
        private Vector2 corner;
        private Double featherFeatherHeight;
        private Double featherFeatherWidth;
        private Double height;
        private Boolean invertGrid;
        private Double opacity;
        private Long sizeFrom;
        private Double width;

        /**
         * Anchor.
         */
        public Builder anchor(Vector2 value) {
            this.anchor = value;
            return this;
        }

        /**
         * Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
         */
        public Builder blendingMode(Long value) {
            this.blendingMode = value;
            return this;
        }

        /**
         * Border [range 0..2000].
         */
        public Builder border(Double value) {
            this.border = value;
            return this;
        }

        /**
         * Color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Corner.
         */
        public Builder corner(Vector2 value) {
            this.corner = value;
            return this;
        }

        /**
         * Height [range 0..1000].
         */
        public Builder featherFeatherHeight(Double value) {
            this.featherFeatherHeight = value;
            return this;
        }

        /**
         * Width [range 0..1000].
         */
        public Builder featherFeatherWidth(Double value) {
            this.featherFeatherWidth = value;
            return this;
        }

        /**
         * Height [range 1..4000].
         */
        public Builder height(Double value) {
            this.height = value;
            return this;
        }

        /**
         * Invert Grid.
         */
        public Builder invertGrid(Boolean value) {
            this.invertGrid = value;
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
         * Size From (0: Corner Point, 1: Width Slider, 2: Width & Height Sliders).
         */
        public Builder sizeFrom(Long value) {
            this.sizeFrom = value;
            return this;
        }

        /**
         * Width [range 1..4000].
         */
        public Builder width(Double value) {
            this.width = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateGridOptions build() {
            return new CreateGridOptions(this);
        }
    }
}
