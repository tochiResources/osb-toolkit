package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Solid Composite` Channel effect.
 */
public final class CreateSolidCompositeOptions {
    /**
     * Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Color, 11: Luminosity).
     */
    public final Long blendingMode;
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Source Opacity [range 0..100].
     */
    public final Double sourceOpacity;

    private CreateSolidCompositeOptions(Builder builder) {
        this.blendingMode = builder.blendingMode;
        this.color = builder.color;
        this.opacity = builder.opacity;
        this.sourceOpacity = builder.sourceOpacity;
    }

    /**
     * Creates options for `CreateSolidCompositeOptions` with positional values.
     */
    public CreateSolidCompositeOptions() {
        this.blendingMode = null;
        this.color = null;
        this.opacity = null;
        this.sourceOpacity = null;
    }

    /**
     * Creates options for `CreateSolidCompositeOptions` with positional values.
     */
    public CreateSolidCompositeOptions(Double sourceOpacity) {
        this.blendingMode = null;
        this.color = null;
        this.opacity = null;
        this.sourceOpacity = sourceOpacity;
    }

    /**
     * Creates options for `CreateSolidCompositeOptions` with positional values.
     */
    public CreateSolidCompositeOptions(Double sourceOpacity, Color4 color) {
        this.blendingMode = null;
        this.color = color;
        this.opacity = null;
        this.sourceOpacity = sourceOpacity;
    }

    /**
     * Creates options for `CreateSolidCompositeOptions` with positional values.
     */
    public CreateSolidCompositeOptions(Double sourceOpacity, Color4 color, Double opacity) {
        this.blendingMode = null;
        this.color = color;
        this.opacity = opacity;
        this.sourceOpacity = sourceOpacity;
    }

    /**
     * Creates options for `CreateSolidCompositeOptions` with positional values.
     */
    public CreateSolidCompositeOptions(Double sourceOpacity, Color4 color, Double opacity, Long blendingMode) {
        this.blendingMode = blendingMode;
        this.color = color;
        this.opacity = opacity;
        this.sourceOpacity = sourceOpacity;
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
     * Builder for {@link CreateSolidCompositeOptions}.
     */
    public static final class Builder {
        private Long blendingMode;
        private Color4 color;
        private Double opacity;
        private Double sourceOpacity;

        /**
         * Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Color, 11: Luminosity).
         */
        public Builder blendingMode(Long value) {
            this.blendingMode = value;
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
         * Opacity [range 0..100].
         */
        public Builder opacity(Double value) {
            this.opacity = value;
            return this;
        }

        /**
         * Source Opacity [range 0..100].
         */
        public Builder sourceOpacity(Double value) {
            this.sourceOpacity = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSolidCompositeOptions build() {
            return new CreateSolidCompositeOptions(this);
        }
    }
}
