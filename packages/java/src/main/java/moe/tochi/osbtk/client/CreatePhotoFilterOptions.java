package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Photo Filter` Color Correction effect.
 */
public final class CreatePhotoFilterOptions {
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Density [range 0..100].
     */
    public final Double density;
    /**
     * Filter (0: Warming Filter (85), 1: Warming Filter (LBA), 2: Warming Filter (81), 3: Cooling Filter (80), 4: Cooling Filter (LBB), 5: Cooling Filter (82), 6: Red, 7: Orange, 8: Yellow, 9: Green, 10: Cyan, 11: Blue, 12: Violet, 13: Magenta, 14: Sepia, 15: Deep Red, 16: Deep Blue, 17: Deep Emerald, 18: Deep Yellow, 19: Underwater, 20: Custom).
     */
    public final Long filter;
    /**
     * Preserve Luminosity.
     */
    public final Boolean preserveLuminosity;

    private CreatePhotoFilterOptions(Builder builder) {
        this.color = builder.color;
        this.density = builder.density;
        this.filter = builder.filter;
        this.preserveLuminosity = builder.preserveLuminosity;
    }

    /**
     * Creates options for `CreatePhotoFilterOptions` with positional values.
     */
    public CreatePhotoFilterOptions() {
        this.color = null;
        this.density = null;
        this.filter = null;
        this.preserveLuminosity = null;
    }

    /**
     * Creates options for `CreatePhotoFilterOptions` with positional values.
     */
    public CreatePhotoFilterOptions(Long filter) {
        this.color = null;
        this.density = null;
        this.filter = filter;
        this.preserveLuminosity = null;
    }

    /**
     * Creates options for `CreatePhotoFilterOptions` with positional values.
     */
    public CreatePhotoFilterOptions(Long filter, Color4 color) {
        this.color = color;
        this.density = null;
        this.filter = filter;
        this.preserveLuminosity = null;
    }

    /**
     * Creates options for `CreatePhotoFilterOptions` with positional values.
     */
    public CreatePhotoFilterOptions(Long filter, Color4 color, Double density) {
        this.color = color;
        this.density = density;
        this.filter = filter;
        this.preserveLuminosity = null;
    }

    /**
     * Creates options for `CreatePhotoFilterOptions` with positional values.
     */
    public CreatePhotoFilterOptions(Long filter, Color4 color, Double density, Boolean preserveLuminosity) {
        this.color = color;
        this.density = density;
        this.filter = filter;
        this.preserveLuminosity = preserveLuminosity;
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
     * Builder for {@link CreatePhotoFilterOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private Double density;
        private Long filter;
        private Boolean preserveLuminosity;

        /**
         * Color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Density [range 0..100].
         */
        public Builder density(Double value) {
            this.density = value;
            return this;
        }

        /**
         * Filter (0: Warming Filter (85), 1: Warming Filter (LBA), 2: Warming Filter (81), 3: Cooling Filter (80), 4: Cooling Filter (LBB), 5: Cooling Filter (82), 6: Red, 7: Orange, 8: Yellow, 9: Green, 10: Cyan, 11: Blue, 12: Violet, 13: Magenta, 14: Sepia, 15: Deep Red, 16: Deep Blue, 17: Deep Emerald, 18: Deep Yellow, 19: Underwater, 20: Custom).
         */
        public Builder filter(Long value) {
            this.filter = value;
            return this;
        }

        /**
         * Preserve Luminosity.
         */
        public Builder preserveLuminosity(Boolean value) {
            this.preserveLuminosity = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePhotoFilterOptions build() {
            return new CreatePhotoFilterOptions(this);
        }
    }
}
