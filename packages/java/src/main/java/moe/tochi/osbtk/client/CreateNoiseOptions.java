package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Noise` Noise & Grain effect.
 */
public final class CreateNoiseOptions {
    /**
     * Amount of Noise [range 0..100].
     */
    public final Double amount;
    /**
     * Clip Result Values.
     */
    public final Boolean clip;
    /**
     * Use Color Noise.
     */
    public final Boolean color;

    private CreateNoiseOptions(Builder builder) {
        this.amount = builder.amount;
        this.clip = builder.clip;
        this.color = builder.color;
    }

    /**
     * Creates options for `CreateNoiseOptions` with positional values.
     */
    public CreateNoiseOptions() {
        this.amount = null;
        this.clip = null;
        this.color = null;
    }

    /**
     * Creates options for `CreateNoiseOptions` with positional values.
     */
    public CreateNoiseOptions(Double amount) {
        this.amount = amount;
        this.clip = null;
        this.color = null;
    }

    /**
     * Creates options for `CreateNoiseOptions` with positional values.
     */
    public CreateNoiseOptions(Double amount, Boolean color) {
        this.amount = amount;
        this.clip = null;
        this.color = color;
    }

    /**
     * Creates options for `CreateNoiseOptions` with positional values.
     */
    public CreateNoiseOptions(Double amount, Boolean color, Boolean clip) {
        this.amount = amount;
        this.clip = clip;
        this.color = color;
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
     * Builder for {@link CreateNoiseOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Boolean clip;
        private Boolean color;

        /**
         * Amount of Noise [range 0..100].
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * Clip Result Values.
         */
        public Builder clip(Boolean value) {
            this.clip = value;
            return this;
        }

        /**
         * Use Color Noise.
         */
        public Builder color(Boolean value) {
            this.color = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateNoiseOptions build() {
            return new CreateNoiseOptions(this);
        }
    }
}
