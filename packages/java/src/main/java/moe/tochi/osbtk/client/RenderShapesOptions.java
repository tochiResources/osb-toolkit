package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.RgbaColor;
import moe.tochi.osbtk.model.Shape;
import java.util.List;
import java.util.Map;

/**
 * A shape-rendering request: a canvas, a background and a shape list.
 */
public final class RenderShapesOptions {
    /**
     * The background colour (default transparent).
     */
    public final RgbaColor background;
    /**
     * The canvas height in pixels.
     */
    public final Integer height;
    /**
     * The output file path (its extension selects the format).
     */
    public final String output;
    /**
     * The shapes to draw, in order.
     */
    public final List<Shape> shapes;
    /**
     * Render at `n`x and downsample for anti-aliasing (default `1`).
     */
    public final Integer supersample;
    /**
     * The canvas width in pixels.
     */
    public final Integer width;

    private RenderShapesOptions(Builder builder) {
        this.background = builder.background;
        this.height = builder.height;
        this.output = builder.output;
        this.shapes = builder.shapes;
        this.supersample = builder.supersample;
        this.width = builder.width;
    }

    /**
     * Creates options for `RenderShapesOptions` with positional values.
     */
    public RenderShapesOptions(Integer width, Integer height, List<Shape> shapes, String output) {
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        java.util.Objects.requireNonNull(shapes, "shapes");
        java.util.Objects.requireNonNull(output, "output");
        this.background = null;
        this.height = height;
        this.output = output;
        this.shapes = shapes;
        this.supersample = null;
        this.width = width;
    }

    /**
     * Creates options for `RenderShapesOptions` with positional values.
     */
    public RenderShapesOptions(Integer width, Integer height, List<Shape> shapes, String output, RgbaColor background) {
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        java.util.Objects.requireNonNull(shapes, "shapes");
        java.util.Objects.requireNonNull(output, "output");
        this.background = background;
        this.height = height;
        this.output = output;
        this.shapes = shapes;
        this.supersample = null;
        this.width = width;
    }

    /**
     * Creates options for `RenderShapesOptions` with positional values.
     */
    public RenderShapesOptions(Integer width, Integer height, List<Shape> shapes, String output, RgbaColor background, Integer supersample) {
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        java.util.Objects.requireNonNull(shapes, "shapes");
        java.util.Objects.requireNonNull(output, "output");
        this.background = background;
        this.height = height;
        this.output = output;
        this.shapes = shapes;
        this.supersample = supersample;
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
     * Builder for {@link RenderShapesOptions}.
     */
    public static final class Builder {
        private RgbaColor background;
        private Integer height;
        private String output;
        private List<Shape> shapes;
        private Integer supersample;
        private Integer width;

        /**
         * The background colour (default transparent).
         */
        public Builder background(RgbaColor value) {
            this.background = value;
            return this;
        }

        /**
         * The canvas height in pixels.
         */
        public Builder height(Integer value) {
            this.height = value;
            return this;
        }

        /**
         * The output file path (its extension selects the format).
         */
        public Builder output(String value) {
            this.output = value;
            return this;
        }

        /**
         * The shapes to draw, in order.
         */
        public Builder shapes(List<Shape> value) {
            this.shapes = value;
            return this;
        }

        /**
         * Render at `n`x and downsample for anti-aliasing (default `1`).
         */
        public Builder supersample(Integer value) {
            this.supersample = value;
            return this;
        }

        /**
         * The canvas width in pixels.
         */
        public Builder width(Integer value) {
            this.width = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public RenderShapesOptions build() {
            java.util.Objects.requireNonNull(height, "height");
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(shapes, "shapes");
            java.util.Objects.requireNonNull(width, "width");
            return new RenderShapesOptions(this);
        }
    }
}
