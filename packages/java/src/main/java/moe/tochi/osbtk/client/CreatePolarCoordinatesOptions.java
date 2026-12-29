package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Polar Coordinates` Distort effect.
 */
public final class CreatePolarCoordinatesOptions {
    /**
     * Type of Conversion (0: Rect to Polar, 1: Polar to Rect).
     */
    public final Long conversion;
    /**
     * Interpolation [range 0..100].
     */
    public final Double interpolation;

    private CreatePolarCoordinatesOptions(Builder builder) {
        this.conversion = builder.conversion;
        this.interpolation = builder.interpolation;
    }

    /**
     * Creates options for `CreatePolarCoordinatesOptions` with positional values.
     */
    public CreatePolarCoordinatesOptions() {
        this.conversion = null;
        this.interpolation = null;
    }

    /**
     * Creates options for `CreatePolarCoordinatesOptions` with positional values.
     */
    public CreatePolarCoordinatesOptions(Double interpolation) {
        this.conversion = null;
        this.interpolation = interpolation;
    }

    /**
     * Creates options for `CreatePolarCoordinatesOptions` with positional values.
     */
    public CreatePolarCoordinatesOptions(Double interpolation, Long conversion) {
        this.conversion = conversion;
        this.interpolation = interpolation;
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
     * Builder for {@link CreatePolarCoordinatesOptions}.
     */
    public static final class Builder {
        private Long conversion;
        private Double interpolation;

        /**
         * Type of Conversion (0: Rect to Polar, 1: Polar to Rect).
         */
        public Builder conversion(Long value) {
            this.conversion = value;
            return this;
        }

        /**
         * Interpolation [range 0..100].
         */
        public Builder interpolation(Double value) {
            this.interpolation = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePolarCoordinatesOptions build() {
            return new CreatePolarCoordinatesOptions(this);
        }
    }
}
