package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Mosaic` Stylize effect.
 */
public final class CreateMosaicOptions {
    /**
     * Horizontal Blocks [range 1..4000].
     */
    public final Double horizontal;
    /**
     * Sharp Colors.
     */
    public final Boolean sharpColors;
    /**
     * Vertical Blocks [range 1..4000].
     */
    public final Double vertical;

    private CreateMosaicOptions(Builder builder) {
        this.horizontal = builder.horizontal;
        this.sharpColors = builder.sharpColors;
        this.vertical = builder.vertical;
    }

    /**
     * Creates options for `CreateMosaicOptions` with positional values.
     */
    public CreateMosaicOptions() {
        this.horizontal = null;
        this.sharpColors = null;
        this.vertical = null;
    }

    /**
     * Creates options for `CreateMosaicOptions` with positional values.
     */
    public CreateMosaicOptions(Double horizontal) {
        this.horizontal = horizontal;
        this.sharpColors = null;
        this.vertical = null;
    }

    /**
     * Creates options for `CreateMosaicOptions` with positional values.
     */
    public CreateMosaicOptions(Double horizontal, Double vertical) {
        this.horizontal = horizontal;
        this.sharpColors = null;
        this.vertical = vertical;
    }

    /**
     * Creates options for `CreateMosaicOptions` with positional values.
     */
    public CreateMosaicOptions(Double horizontal, Double vertical, Boolean sharpColors) {
        this.horizontal = horizontal;
        this.sharpColors = sharpColors;
        this.vertical = vertical;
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
     * Builder for {@link CreateMosaicOptions}.
     */
    public static final class Builder {
        private Double horizontal;
        private Boolean sharpColors;
        private Double vertical;

        /**
         * Horizontal Blocks [range 1..4000].
         */
        public Builder horizontal(Double value) {
            this.horizontal = value;
            return this;
        }

        /**
         * Sharp Colors.
         */
        public Builder sharpColors(Boolean value) {
            this.sharpColors = value;
            return this;
        }

        /**
         * Vertical Blocks [range 1..4000].
         */
        public Builder vertical(Double value) {
            this.vertical = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateMosaicOptions build() {
            return new CreateMosaicOptions(this);
        }
    }
}
