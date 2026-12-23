package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Ellipse` Generate effect.
 */
public final class CreateEllipseOptions {
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Composite On Original.
     */
    public final Boolean compositeOnOriginal;
    /**
     * Height [range 0..30000].
     */
    public final Double height;
    /**
     * Inside Color.
     */
    public final Color4 insideColor;
    /**
     * Outside Color.
     */
    public final Color4 outsideColor;
    /**
     * Softness [range 0..100].
     */
    public final Double softness;
    /**
     * Thickness [range 0..3000].
     */
    public final Double thickness;
    /**
     * Width [range 0..30000].
     */
    public final Double width;

    private CreateEllipseOptions(Builder builder) {
        this.center = builder.center;
        this.compositeOnOriginal = builder.compositeOnOriginal;
        this.height = builder.height;
        this.insideColor = builder.insideColor;
        this.outsideColor = builder.outsideColor;
        this.softness = builder.softness;
        this.thickness = builder.thickness;
        this.width = builder.width;
    }

    /**
     * Creates options for `CreateEllipseOptions` with positional values.
     */
    public CreateEllipseOptions() {
        this.center = null;
        this.compositeOnOriginal = null;
        this.height = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.softness = null;
        this.thickness = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateEllipseOptions` with positional values.
     */
    public CreateEllipseOptions(Vector2 center) {
        this.center = center;
        this.compositeOnOriginal = null;
        this.height = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.softness = null;
        this.thickness = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateEllipseOptions` with positional values.
     */
    public CreateEllipseOptions(Vector2 center, Double width) {
        this.center = center;
        this.compositeOnOriginal = null;
        this.height = null;
        this.insideColor = null;
        this.outsideColor = null;
        this.softness = null;
        this.thickness = null;
        this.width = width;
    }

    /**
     * Creates options for `CreateEllipseOptions` with positional values.
     */
    public CreateEllipseOptions(Vector2 center, Double width, Double height) {
        this.center = center;
        this.compositeOnOriginal = null;
        this.height = height;
        this.insideColor = null;
        this.outsideColor = null;
        this.softness = null;
        this.thickness = null;
        this.width = width;
    }

    /**
     * Creates options for `CreateEllipseOptions` with positional values.
     */
    public CreateEllipseOptions(Vector2 center, Double width, Double height, Double thickness) {
        this.center = center;
        this.compositeOnOriginal = null;
        this.height = height;
        this.insideColor = null;
        this.outsideColor = null;
        this.softness = null;
        this.thickness = thickness;
        this.width = width;
    }

    /**
     * Creates options for `CreateEllipseOptions` with positional values.
     */
    public CreateEllipseOptions(Vector2 center, Double width, Double height, Double thickness, Double softness) {
        this.center = center;
        this.compositeOnOriginal = null;
        this.height = height;
        this.insideColor = null;
        this.outsideColor = null;
        this.softness = softness;
        this.thickness = thickness;
        this.width = width;
    }

    /**
     * Creates options for `CreateEllipseOptions` with positional values.
     */
    public CreateEllipseOptions(Vector2 center, Double width, Double height, Double thickness, Double softness, Color4 insideColor) {
        this.center = center;
        this.compositeOnOriginal = null;
        this.height = height;
        this.insideColor = insideColor;
        this.outsideColor = null;
        this.softness = softness;
        this.thickness = thickness;
        this.width = width;
    }

    /**
     * Creates options for `CreateEllipseOptions` with positional values.
     */
    public CreateEllipseOptions(Vector2 center, Double width, Double height, Double thickness, Double softness, Color4 insideColor, Color4 outsideColor) {
        this.center = center;
        this.compositeOnOriginal = null;
        this.height = height;
        this.insideColor = insideColor;
        this.outsideColor = outsideColor;
        this.softness = softness;
        this.thickness = thickness;
        this.width = width;
    }

    /**
     * Creates options for `CreateEllipseOptions` with positional values.
     */
    public CreateEllipseOptions(Vector2 center, Double width, Double height, Double thickness, Double softness, Color4 insideColor, Color4 outsideColor, Boolean compositeOnOriginal) {
        this.center = center;
        this.compositeOnOriginal = compositeOnOriginal;
        this.height = height;
        this.insideColor = insideColor;
        this.outsideColor = outsideColor;
        this.softness = softness;
        this.thickness = thickness;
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
     * Builder for {@link CreateEllipseOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Boolean compositeOnOriginal;
        private Double height;
        private Color4 insideColor;
        private Color4 outsideColor;
        private Double softness;
        private Double thickness;
        private Double width;

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Composite On Original.
         */
        public Builder compositeOnOriginal(Boolean value) {
            this.compositeOnOriginal = value;
            return this;
        }

        /**
         * Height [range 0..30000].
         */
        public Builder height(Double value) {
            this.height = value;
            return this;
        }

        /**
         * Inside Color.
         */
        public Builder insideColor(Color4 value) {
            this.insideColor = value;
            return this;
        }

        /**
         * Outside Color.
         */
        public Builder outsideColor(Color4 value) {
            this.outsideColor = value;
            return this;
        }

        /**
         * Softness [range 0..100].
         */
        public Builder softness(Double value) {
            this.softness = value;
            return this;
        }

        /**
         * Thickness [range 0..3000].
         */
        public Builder thickness(Double value) {
            this.thickness = value;
            return this;
        }

        /**
         * Width [range 0..30000].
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
        public CreateEllipseOptions build() {
            return new CreateEllipseOptions(this);
        }
    }
}
