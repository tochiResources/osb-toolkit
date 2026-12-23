package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Grow Bounds` Utility effect.
 */
public final class CreateGrowBoundsOptions {
    /**
     * Pixels [range 0..4000].
     */
    public final Double pixels;

    private CreateGrowBoundsOptions(Builder builder) {
        this.pixels = builder.pixels;
    }

    /**
     * Creates options for `CreateGrowBoundsOptions` with positional values.
     */
    public CreateGrowBoundsOptions() {
        this.pixels = null;
    }

    /**
     * Creates options for `CreateGrowBoundsOptions` with positional values.
     */
    public CreateGrowBoundsOptions(Double pixels) {
        this.pixels = pixels;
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
     * Builder for {@link CreateGrowBoundsOptions}.
     */
    public static final class Builder {
        private Double pixels;

        /**
         * Pixels [range 0..4000].
         */
        public Builder pixels(Double value) {
            this.pixels = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateGrowBoundsOptions build() {
            return new CreateGrowBoundsOptions(this);
        }
    }
}
