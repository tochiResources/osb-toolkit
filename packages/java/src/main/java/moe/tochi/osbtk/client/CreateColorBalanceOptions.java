package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Color Balance` Color Correction effect.
 */
public final class CreateColorBalanceOptions {
    /**
     * Highlight Blue Balance [range -100..100].
     */
    public final Double hiBlue;
    /**
     * Highlight Green Balance [range -100..100].
     */
    public final Double hiGreen;
    /**
     * Highlight Red Balance [range -100..100].
     */
    public final Double hiRed;
    /**
     * Midtone Blue Balance [range -100..100].
     */
    public final Double midBlue;
    /**
     * Midtone Green Balance [range -100..100].
     */
    public final Double midGreen;
    /**
     * Midtone Red Balance [range -100..100].
     */
    public final Double midRed;
    /**
     * Preserve Luminosity.
     */
    public final Boolean preserveLuminosity;
    /**
     * Shadow Blue Balance [range -100..100].
     */
    public final Double shadowBlue;
    /**
     * Shadow Green Balance [range -100..100].
     */
    public final Double shadowGreen;
    /**
     * Shadow Red Balance [range -100..100].
     */
    public final Double shadowRed;

    private CreateColorBalanceOptions(Builder builder) {
        this.hiBlue = builder.hiBlue;
        this.hiGreen = builder.hiGreen;
        this.hiRed = builder.hiRed;
        this.midBlue = builder.midBlue;
        this.midGreen = builder.midGreen;
        this.midRed = builder.midRed;
        this.preserveLuminosity = builder.preserveLuminosity;
        this.shadowBlue = builder.shadowBlue;
        this.shadowGreen = builder.shadowGreen;
        this.shadowRed = builder.shadowRed;
    }

    /**
     * Creates options for `CreateColorBalanceOptions` with positional values.
     */
    public CreateColorBalanceOptions() {
        this.hiBlue = null;
        this.hiGreen = null;
        this.hiRed = null;
        this.midBlue = null;
        this.midGreen = null;
        this.midRed = null;
        this.preserveLuminosity = null;
        this.shadowBlue = null;
        this.shadowGreen = null;
        this.shadowRed = null;
    }

    /**
     * Creates options for `CreateColorBalanceOptions` with positional values.
     */
    public CreateColorBalanceOptions(Double shadowRed) {
        this.hiBlue = null;
        this.hiGreen = null;
        this.hiRed = null;
        this.midBlue = null;
        this.midGreen = null;
        this.midRed = null;
        this.preserveLuminosity = null;
        this.shadowBlue = null;
        this.shadowGreen = null;
        this.shadowRed = shadowRed;
    }

    /**
     * Creates options for `CreateColorBalanceOptions` with positional values.
     */
    public CreateColorBalanceOptions(Double shadowRed, Double shadowGreen) {
        this.hiBlue = null;
        this.hiGreen = null;
        this.hiRed = null;
        this.midBlue = null;
        this.midGreen = null;
        this.midRed = null;
        this.preserveLuminosity = null;
        this.shadowBlue = null;
        this.shadowGreen = shadowGreen;
        this.shadowRed = shadowRed;
    }

    /**
     * Creates options for `CreateColorBalanceOptions` with positional values.
     */
    public CreateColorBalanceOptions(Double shadowRed, Double shadowGreen, Double shadowBlue) {
        this.hiBlue = null;
        this.hiGreen = null;
        this.hiRed = null;
        this.midBlue = null;
        this.midGreen = null;
        this.midRed = null;
        this.preserveLuminosity = null;
        this.shadowBlue = shadowBlue;
        this.shadowGreen = shadowGreen;
        this.shadowRed = shadowRed;
    }

    /**
     * Creates options for `CreateColorBalanceOptions` with positional values.
     */
    public CreateColorBalanceOptions(Double shadowRed, Double shadowGreen, Double shadowBlue, Double midRed) {
        this.hiBlue = null;
        this.hiGreen = null;
        this.hiRed = null;
        this.midBlue = null;
        this.midGreen = null;
        this.midRed = midRed;
        this.preserveLuminosity = null;
        this.shadowBlue = shadowBlue;
        this.shadowGreen = shadowGreen;
        this.shadowRed = shadowRed;
    }

    /**
     * Creates options for `CreateColorBalanceOptions` with positional values.
     */
    public CreateColorBalanceOptions(Double shadowRed, Double shadowGreen, Double shadowBlue, Double midRed, Double midGreen) {
        this.hiBlue = null;
        this.hiGreen = null;
        this.hiRed = null;
        this.midBlue = null;
        this.midGreen = midGreen;
        this.midRed = midRed;
        this.preserveLuminosity = null;
        this.shadowBlue = shadowBlue;
        this.shadowGreen = shadowGreen;
        this.shadowRed = shadowRed;
    }

    /**
     * Creates options for `CreateColorBalanceOptions` with positional values.
     */
    public CreateColorBalanceOptions(Double shadowRed, Double shadowGreen, Double shadowBlue, Double midRed, Double midGreen, Double midBlue) {
        this.hiBlue = null;
        this.hiGreen = null;
        this.hiRed = null;
        this.midBlue = midBlue;
        this.midGreen = midGreen;
        this.midRed = midRed;
        this.preserveLuminosity = null;
        this.shadowBlue = shadowBlue;
        this.shadowGreen = shadowGreen;
        this.shadowRed = shadowRed;
    }

    /**
     * Creates options for `CreateColorBalanceOptions` with positional values.
     */
    public CreateColorBalanceOptions(Double shadowRed, Double shadowGreen, Double shadowBlue, Double midRed, Double midGreen, Double midBlue, Double hiRed) {
        this.hiBlue = null;
        this.hiGreen = null;
        this.hiRed = hiRed;
        this.midBlue = midBlue;
        this.midGreen = midGreen;
        this.midRed = midRed;
        this.preserveLuminosity = null;
        this.shadowBlue = shadowBlue;
        this.shadowGreen = shadowGreen;
        this.shadowRed = shadowRed;
    }

    /**
     * Creates options for `CreateColorBalanceOptions` with positional values.
     */
    public CreateColorBalanceOptions(Double shadowRed, Double shadowGreen, Double shadowBlue, Double midRed, Double midGreen, Double midBlue, Double hiRed, Double hiGreen) {
        this.hiBlue = null;
        this.hiGreen = hiGreen;
        this.hiRed = hiRed;
        this.midBlue = midBlue;
        this.midGreen = midGreen;
        this.midRed = midRed;
        this.preserveLuminosity = null;
        this.shadowBlue = shadowBlue;
        this.shadowGreen = shadowGreen;
        this.shadowRed = shadowRed;
    }

    /**
     * Creates options for `CreateColorBalanceOptions` with positional values.
     */
    public CreateColorBalanceOptions(Double shadowRed, Double shadowGreen, Double shadowBlue, Double midRed, Double midGreen, Double midBlue, Double hiRed, Double hiGreen, Double hiBlue) {
        this.hiBlue = hiBlue;
        this.hiGreen = hiGreen;
        this.hiRed = hiRed;
        this.midBlue = midBlue;
        this.midGreen = midGreen;
        this.midRed = midRed;
        this.preserveLuminosity = null;
        this.shadowBlue = shadowBlue;
        this.shadowGreen = shadowGreen;
        this.shadowRed = shadowRed;
    }

    /**
     * Creates options for `CreateColorBalanceOptions` with positional values.
     */
    public CreateColorBalanceOptions(Double shadowRed, Double shadowGreen, Double shadowBlue, Double midRed, Double midGreen, Double midBlue, Double hiRed, Double hiGreen, Double hiBlue, Boolean preserveLuminosity) {
        this.hiBlue = hiBlue;
        this.hiGreen = hiGreen;
        this.hiRed = hiRed;
        this.midBlue = midBlue;
        this.midGreen = midGreen;
        this.midRed = midRed;
        this.preserveLuminosity = preserveLuminosity;
        this.shadowBlue = shadowBlue;
        this.shadowGreen = shadowGreen;
        this.shadowRed = shadowRed;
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
     * Builder for {@link CreateColorBalanceOptions}.
     */
    public static final class Builder {
        private Double hiBlue;
        private Double hiGreen;
        private Double hiRed;
        private Double midBlue;
        private Double midGreen;
        private Double midRed;
        private Boolean preserveLuminosity;
        private Double shadowBlue;
        private Double shadowGreen;
        private Double shadowRed;

        /**
         * Highlight Blue Balance [range -100..100].
         */
        public Builder hiBlue(Double value) {
            this.hiBlue = value;
            return this;
        }

        /**
         * Highlight Green Balance [range -100..100].
         */
        public Builder hiGreen(Double value) {
            this.hiGreen = value;
            return this;
        }

        /**
         * Highlight Red Balance [range -100..100].
         */
        public Builder hiRed(Double value) {
            this.hiRed = value;
            return this;
        }

        /**
         * Midtone Blue Balance [range -100..100].
         */
        public Builder midBlue(Double value) {
            this.midBlue = value;
            return this;
        }

        /**
         * Midtone Green Balance [range -100..100].
         */
        public Builder midGreen(Double value) {
            this.midGreen = value;
            return this;
        }

        /**
         * Midtone Red Balance [range -100..100].
         */
        public Builder midRed(Double value) {
            this.midRed = value;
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
         * Shadow Blue Balance [range -100..100].
         */
        public Builder shadowBlue(Double value) {
            this.shadowBlue = value;
            return this;
        }

        /**
         * Shadow Green Balance [range -100..100].
         */
        public Builder shadowGreen(Double value) {
            this.shadowGreen = value;
            return this;
        }

        /**
         * Shadow Red Balance [range -100..100].
         */
        public Builder shadowRed(Double value) {
            this.shadowRed = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateColorBalanceOptions build() {
            return new CreateColorBalanceOptions(this);
        }
    }
}
