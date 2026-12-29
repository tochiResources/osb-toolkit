package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Vibrance` Color Correction effect.
 */
public final class CreateVibranceOptions {
    /**
     * Saturation [range -100..100].
     */
    public final Double saturation;
    /**
     * Vibrance [range -100..100].
     */
    public final Double vibrance;

    private CreateVibranceOptions(Builder builder) {
        this.saturation = builder.saturation;
        this.vibrance = builder.vibrance;
    }

    /**
     * Creates options for `CreateVibranceOptions` with positional values.
     */
    public CreateVibranceOptions() {
        this.saturation = null;
        this.vibrance = null;
    }

    /**
     * Creates options for `CreateVibranceOptions` with positional values.
     */
    public CreateVibranceOptions(Double vibrance) {
        this.saturation = null;
        this.vibrance = vibrance;
    }

    /**
     * Creates options for `CreateVibranceOptions` with positional values.
     */
    public CreateVibranceOptions(Double vibrance, Double saturation) {
        this.saturation = saturation;
        this.vibrance = vibrance;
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
     * Builder for {@link CreateVibranceOptions}.
     */
    public static final class Builder {
        private Double saturation;
        private Double vibrance;

        /**
         * Saturation [range -100..100].
         */
        public Builder saturation(Double value) {
            this.saturation = value;
            return this;
        }

        /**
         * Vibrance [range -100..100].
         */
        public Builder vibrance(Double value) {
            this.vibrance = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateVibranceOptions build() {
            return new CreateVibranceOptions(this);
        }
    }
}
