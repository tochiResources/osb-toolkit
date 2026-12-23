package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Slider Control` Expression Controls effect.
 */
public final class CreateSliderControlOptions {
    /**
     * Slider [range -1000000..1000000].
     */
    public final Double slider;

    private CreateSliderControlOptions(Builder builder) {
        this.slider = builder.slider;
    }

    /**
     * Creates options for `CreateSliderControlOptions` with positional values.
     */
    public CreateSliderControlOptions() {
        this.slider = null;
    }

    /**
     * Creates options for `CreateSliderControlOptions` with positional values.
     */
    public CreateSliderControlOptions(Double slider) {
        this.slider = slider;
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
     * Builder for {@link CreateSliderControlOptions}.
     */
    public static final class Builder {
        private Double slider;

        /**
         * Slider [range -1000000..1000000].
         */
        public Builder slider(Double value) {
            this.slider = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSliderControlOptions build() {
            return new CreateSliderControlOptions(this);
        }
    }
}
