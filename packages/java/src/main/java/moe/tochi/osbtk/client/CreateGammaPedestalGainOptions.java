package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Gamma/Pedestal/Gain` Color Correction effect.
 */
public final class CreateGammaPedestalGainOptions {
    /**
     * Black Stretch [range 0..4].
     */
    public final Double blackStretch;
    /**
     * Blue Gain [range 0..4].
     */
    public final Double blueGain;
    /**
     * Blue Gamma [range 0.1..10].
     */
    public final Double blueGamma;
    /**
     * Blue Pedestal [range -2..2].
     */
    public final Double bluePedestal;
    /**
     * Green Gain [range 0..4].
     */
    public final Double greenGain;
    /**
     * Green Gamma [range 0.1..10].
     */
    public final Double greenGamma;
    /**
     * Green Pedestal [range -2..2].
     */
    public final Double greenPedestal;
    /**
     * Red Gain [range 0..4].
     */
    public final Double redGain;
    /**
     * Red Gamma [range 0.1..10].
     */
    public final Double redGamma;
    /**
     * Red Pedestal [range -2..2].
     */
    public final Double redPedestal;

    private CreateGammaPedestalGainOptions(Builder builder) {
        this.blackStretch = builder.blackStretch;
        this.blueGain = builder.blueGain;
        this.blueGamma = builder.blueGamma;
        this.bluePedestal = builder.bluePedestal;
        this.greenGain = builder.greenGain;
        this.greenGamma = builder.greenGamma;
        this.greenPedestal = builder.greenPedestal;
        this.redGain = builder.redGain;
        this.redGamma = builder.redGamma;
        this.redPedestal = builder.redPedestal;
    }

    /**
     * Creates options for `CreateGammaPedestalGainOptions` with positional values.
     */
    public CreateGammaPedestalGainOptions() {
        this.blackStretch = null;
        this.blueGain = null;
        this.blueGamma = null;
        this.bluePedestal = null;
        this.greenGain = null;
        this.greenGamma = null;
        this.greenPedestal = null;
        this.redGain = null;
        this.redGamma = null;
        this.redPedestal = null;
    }

    /**
     * Creates options for `CreateGammaPedestalGainOptions` with positional values.
     */
    public CreateGammaPedestalGainOptions(Double blackStretch) {
        this.blackStretch = blackStretch;
        this.blueGain = null;
        this.blueGamma = null;
        this.bluePedestal = null;
        this.greenGain = null;
        this.greenGamma = null;
        this.greenPedestal = null;
        this.redGain = null;
        this.redGamma = null;
        this.redPedestal = null;
    }

    /**
     * Creates options for `CreateGammaPedestalGainOptions` with positional values.
     */
    public CreateGammaPedestalGainOptions(Double blackStretch, Double redGamma) {
        this.blackStretch = blackStretch;
        this.blueGain = null;
        this.blueGamma = null;
        this.bluePedestal = null;
        this.greenGain = null;
        this.greenGamma = null;
        this.greenPedestal = null;
        this.redGain = null;
        this.redGamma = redGamma;
        this.redPedestal = null;
    }

    /**
     * Creates options for `CreateGammaPedestalGainOptions` with positional values.
     */
    public CreateGammaPedestalGainOptions(Double blackStretch, Double redGamma, Double redPedestal) {
        this.blackStretch = blackStretch;
        this.blueGain = null;
        this.blueGamma = null;
        this.bluePedestal = null;
        this.greenGain = null;
        this.greenGamma = null;
        this.greenPedestal = null;
        this.redGain = null;
        this.redGamma = redGamma;
        this.redPedestal = redPedestal;
    }

    /**
     * Creates options for `CreateGammaPedestalGainOptions` with positional values.
     */
    public CreateGammaPedestalGainOptions(Double blackStretch, Double redGamma, Double redPedestal, Double redGain) {
        this.blackStretch = blackStretch;
        this.blueGain = null;
        this.blueGamma = null;
        this.bluePedestal = null;
        this.greenGain = null;
        this.greenGamma = null;
        this.greenPedestal = null;
        this.redGain = redGain;
        this.redGamma = redGamma;
        this.redPedestal = redPedestal;
    }

    /**
     * Creates options for `CreateGammaPedestalGainOptions` with positional values.
     */
    public CreateGammaPedestalGainOptions(Double blackStretch, Double redGamma, Double redPedestal, Double redGain, Double greenGamma) {
        this.blackStretch = blackStretch;
        this.blueGain = null;
        this.blueGamma = null;
        this.bluePedestal = null;
        this.greenGain = null;
        this.greenGamma = greenGamma;
        this.greenPedestal = null;
        this.redGain = redGain;
        this.redGamma = redGamma;
        this.redPedestal = redPedestal;
    }

    /**
     * Creates options for `CreateGammaPedestalGainOptions` with positional values.
     */
    public CreateGammaPedestalGainOptions(Double blackStretch, Double redGamma, Double redPedestal, Double redGain, Double greenGamma, Double greenPedestal) {
        this.blackStretch = blackStretch;
        this.blueGain = null;
        this.blueGamma = null;
        this.bluePedestal = null;
        this.greenGain = null;
        this.greenGamma = greenGamma;
        this.greenPedestal = greenPedestal;
        this.redGain = redGain;
        this.redGamma = redGamma;
        this.redPedestal = redPedestal;
    }

    /**
     * Creates options for `CreateGammaPedestalGainOptions` with positional values.
     */
    public CreateGammaPedestalGainOptions(Double blackStretch, Double redGamma, Double redPedestal, Double redGain, Double greenGamma, Double greenPedestal, Double greenGain) {
        this.blackStretch = blackStretch;
        this.blueGain = null;
        this.blueGamma = null;
        this.bluePedestal = null;
        this.greenGain = greenGain;
        this.greenGamma = greenGamma;
        this.greenPedestal = greenPedestal;
        this.redGain = redGain;
        this.redGamma = redGamma;
        this.redPedestal = redPedestal;
    }

    /**
     * Creates options for `CreateGammaPedestalGainOptions` with positional values.
     */
    public CreateGammaPedestalGainOptions(Double blackStretch, Double redGamma, Double redPedestal, Double redGain, Double greenGamma, Double greenPedestal, Double greenGain, Double blueGamma) {
        this.blackStretch = blackStretch;
        this.blueGain = null;
        this.blueGamma = blueGamma;
        this.bluePedestal = null;
        this.greenGain = greenGain;
        this.greenGamma = greenGamma;
        this.greenPedestal = greenPedestal;
        this.redGain = redGain;
        this.redGamma = redGamma;
        this.redPedestal = redPedestal;
    }

    /**
     * Creates options for `CreateGammaPedestalGainOptions` with positional values.
     */
    public CreateGammaPedestalGainOptions(Double blackStretch, Double redGamma, Double redPedestal, Double redGain, Double greenGamma, Double greenPedestal, Double greenGain, Double blueGamma, Double bluePedestal) {
        this.blackStretch = blackStretch;
        this.blueGain = null;
        this.blueGamma = blueGamma;
        this.bluePedestal = bluePedestal;
        this.greenGain = greenGain;
        this.greenGamma = greenGamma;
        this.greenPedestal = greenPedestal;
        this.redGain = redGain;
        this.redGamma = redGamma;
        this.redPedestal = redPedestal;
    }

    /**
     * Creates options for `CreateGammaPedestalGainOptions` with positional values.
     */
    public CreateGammaPedestalGainOptions(Double blackStretch, Double redGamma, Double redPedestal, Double redGain, Double greenGamma, Double greenPedestal, Double greenGain, Double blueGamma, Double bluePedestal, Double blueGain) {
        this.blackStretch = blackStretch;
        this.blueGain = blueGain;
        this.blueGamma = blueGamma;
        this.bluePedestal = bluePedestal;
        this.greenGain = greenGain;
        this.greenGamma = greenGamma;
        this.greenPedestal = greenPedestal;
        this.redGain = redGain;
        this.redGamma = redGamma;
        this.redPedestal = redPedestal;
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
     * Builder for {@link CreateGammaPedestalGainOptions}.
     */
    public static final class Builder {
        private Double blackStretch;
        private Double blueGain;
        private Double blueGamma;
        private Double bluePedestal;
        private Double greenGain;
        private Double greenGamma;
        private Double greenPedestal;
        private Double redGain;
        private Double redGamma;
        private Double redPedestal;

        /**
         * Black Stretch [range 0..4].
         */
        public Builder blackStretch(Double value) {
            this.blackStretch = value;
            return this;
        }

        /**
         * Blue Gain [range 0..4].
         */
        public Builder blueGain(Double value) {
            this.blueGain = value;
            return this;
        }

        /**
         * Blue Gamma [range 0.1..10].
         */
        public Builder blueGamma(Double value) {
            this.blueGamma = value;
            return this;
        }

        /**
         * Blue Pedestal [range -2..2].
         */
        public Builder bluePedestal(Double value) {
            this.bluePedestal = value;
            return this;
        }

        /**
         * Green Gain [range 0..4].
         */
        public Builder greenGain(Double value) {
            this.greenGain = value;
            return this;
        }

        /**
         * Green Gamma [range 0.1..10].
         */
        public Builder greenGamma(Double value) {
            this.greenGamma = value;
            return this;
        }

        /**
         * Green Pedestal [range -2..2].
         */
        public Builder greenPedestal(Double value) {
            this.greenPedestal = value;
            return this;
        }

        /**
         * Red Gain [range 0..4].
         */
        public Builder redGain(Double value) {
            this.redGain = value;
            return this;
        }

        /**
         * Red Gamma [range 0.1..10].
         */
        public Builder redGamma(Double value) {
            this.redGamma = value;
            return this;
        }

        /**
         * Red Pedestal [range -2..2].
         */
        public Builder redPedestal(Double value) {
            this.redPedestal = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateGammaPedestalGainOptions build() {
            return new CreateGammaPedestalGainOptions(this);
        }
    }
}
