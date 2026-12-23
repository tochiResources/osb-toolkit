package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Reduce Interlace Flicker` Obsolete effect.
 */
public final class CreateReduceInterlaceFlickerOptions {
    /**
     * Softness [range 0..100].
     */
    public final Double softness;

    private CreateReduceInterlaceFlickerOptions(Builder builder) {
        this.softness = builder.softness;
    }

    /**
     * Creates options for `CreateReduceInterlaceFlickerOptions` with positional values.
     */
    public CreateReduceInterlaceFlickerOptions() {
        this.softness = null;
    }

    /**
     * Creates options for `CreateReduceInterlaceFlickerOptions` with positional values.
     */
    public CreateReduceInterlaceFlickerOptions(Double softness) {
        this.softness = softness;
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
     * Builder for {@link CreateReduceInterlaceFlickerOptions}.
     */
    public static final class Builder {
        private Double softness;

        /**
         * Softness [range 0..100].
         */
        public Builder softness(Double value) {
            this.softness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateReduceInterlaceFlickerOptions build() {
            return new CreateReduceInterlaceFlickerOptions(this);
        }
    }
}
