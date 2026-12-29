package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Fill` Generate effect.
 */
public final class CreateFillOptions {
    /**
     * All Masks.
     */
    public final Boolean allMasks;
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Fill Mask.
     */
    public final Double fillMask;
    /**
     * Horizontal Feather [range 0..5000].
     */
    public final Double horizontalFeather;
    /**
     * Invert.
     */
    public final Boolean invert;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Vertical Feather [range 0..5000].
     */
    public final Double verticalFeather;

    private CreateFillOptions(Builder builder) {
        this.allMasks = builder.allMasks;
        this.color = builder.color;
        this.fillMask = builder.fillMask;
        this.horizontalFeather = builder.horizontalFeather;
        this.invert = builder.invert;
        this.opacity = builder.opacity;
        this.verticalFeather = builder.verticalFeather;
    }

    /**
     * Creates options for `CreateFillOptions` with positional values.
     */
    public CreateFillOptions() {
        this.allMasks = null;
        this.color = null;
        this.fillMask = null;
        this.horizontalFeather = null;
        this.invert = null;
        this.opacity = null;
        this.verticalFeather = null;
    }

    /**
     * Creates options for `CreateFillOptions` with positional values.
     */
    public CreateFillOptions(Double fillMask) {
        this.allMasks = null;
        this.color = null;
        this.fillMask = fillMask;
        this.horizontalFeather = null;
        this.invert = null;
        this.opacity = null;
        this.verticalFeather = null;
    }

    /**
     * Creates options for `CreateFillOptions` with positional values.
     */
    public CreateFillOptions(Double fillMask, Boolean allMasks) {
        this.allMasks = allMasks;
        this.color = null;
        this.fillMask = fillMask;
        this.horizontalFeather = null;
        this.invert = null;
        this.opacity = null;
        this.verticalFeather = null;
    }

    /**
     * Creates options for `CreateFillOptions` with positional values.
     */
    public CreateFillOptions(Double fillMask, Boolean allMasks, Color4 color) {
        this.allMasks = allMasks;
        this.color = color;
        this.fillMask = fillMask;
        this.horizontalFeather = null;
        this.invert = null;
        this.opacity = null;
        this.verticalFeather = null;
    }

    /**
     * Creates options for `CreateFillOptions` with positional values.
     */
    public CreateFillOptions(Double fillMask, Boolean allMasks, Color4 color, Boolean invert) {
        this.allMasks = allMasks;
        this.color = color;
        this.fillMask = fillMask;
        this.horizontalFeather = null;
        this.invert = invert;
        this.opacity = null;
        this.verticalFeather = null;
    }

    /**
     * Creates options for `CreateFillOptions` with positional values.
     */
    public CreateFillOptions(Double fillMask, Boolean allMasks, Color4 color, Boolean invert, Double horizontalFeather) {
        this.allMasks = allMasks;
        this.color = color;
        this.fillMask = fillMask;
        this.horizontalFeather = horizontalFeather;
        this.invert = invert;
        this.opacity = null;
        this.verticalFeather = null;
    }

    /**
     * Creates options for `CreateFillOptions` with positional values.
     */
    public CreateFillOptions(Double fillMask, Boolean allMasks, Color4 color, Boolean invert, Double horizontalFeather, Double verticalFeather) {
        this.allMasks = allMasks;
        this.color = color;
        this.fillMask = fillMask;
        this.horizontalFeather = horizontalFeather;
        this.invert = invert;
        this.opacity = null;
        this.verticalFeather = verticalFeather;
    }

    /**
     * Creates options for `CreateFillOptions` with positional values.
     */
    public CreateFillOptions(Double fillMask, Boolean allMasks, Color4 color, Boolean invert, Double horizontalFeather, Double verticalFeather, Double opacity) {
        this.allMasks = allMasks;
        this.color = color;
        this.fillMask = fillMask;
        this.horizontalFeather = horizontalFeather;
        this.invert = invert;
        this.opacity = opacity;
        this.verticalFeather = verticalFeather;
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
     * Builder for {@link CreateFillOptions}.
     */
    public static final class Builder {
        private Boolean allMasks;
        private Color4 color;
        private Double fillMask;
        private Double horizontalFeather;
        private Boolean invert;
        private Double opacity;
        private Double verticalFeather;

        /**
         * All Masks.
         */
        public Builder allMasks(Boolean value) {
            this.allMasks = value;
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
         * Fill Mask.
         */
        public Builder fillMask(Double value) {
            this.fillMask = value;
            return this;
        }

        /**
         * Horizontal Feather [range 0..5000].
         */
        public Builder horizontalFeather(Double value) {
            this.horizontalFeather = value;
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
         * Vertical Feather [range 0..5000].
         */
        public Builder verticalFeather(Double value) {
            this.verticalFeather = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateFillOptions build() {
            return new CreateFillOptions(this);
        }
    }
}
