package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Parametric EQ` Audio effect.
 */
public final class CreateParametricEQOptions {
    /**
     * Band 1 Bandwidth [range 1..100].
     */
    public final Double band1Bandwidth;
    /**
     * Band 1 Boost/Cut [range -24..24].
     */
    public final Double band1BoostCut;
    /**
     * Band 1 Enabled.
     */
    public final Boolean band1Enable;
    /**
     * Band 1 Frequency [range 20..20000].
     */
    public final Double band1Frequency;
    /**
     * Band 2 Bandwidth [range 1..100].
     */
    public final Double band2Bandwidth;
    /**
     * Band 2 Boost/Cut [range -24..24].
     */
    public final Double band2BoostCut;
    /**
     * Band 2 Enabled.
     */
    public final Boolean band2Enable;
    /**
     * Band 2 Frequency [range 20..20000].
     */
    public final Double band2Frequency;
    /**
     * Band 3 Bandwidth [range 1..100].
     */
    public final Double band3Bandwidth;
    /**
     * Band 3 Boost/Cut [range -24..24].
     */
    public final Double band3BoostCut;
    /**
     * Band 3 Enabled.
     */
    public final Boolean band3Enable;
    /**
     * Band 3 Frequency [range 20..20000].
     */
    public final Double band3Frequency;

    private CreateParametricEQOptions(Builder builder) {
        this.band1Bandwidth = builder.band1Bandwidth;
        this.band1BoostCut = builder.band1BoostCut;
        this.band1Enable = builder.band1Enable;
        this.band1Frequency = builder.band1Frequency;
        this.band2Bandwidth = builder.band2Bandwidth;
        this.band2BoostCut = builder.band2BoostCut;
        this.band2Enable = builder.band2Enable;
        this.band2Frequency = builder.band2Frequency;
        this.band3Bandwidth = builder.band3Bandwidth;
        this.band3BoostCut = builder.band3BoostCut;
        this.band3Enable = builder.band3Enable;
        this.band3Frequency = builder.band3Frequency;
    }

    /**
     * Creates options for `CreateParametricEQOptions` with positional values.
     */
    public CreateParametricEQOptions() {
        this.band1Bandwidth = null;
        this.band1BoostCut = null;
        this.band1Enable = null;
        this.band1Frequency = null;
        this.band2Bandwidth = null;
        this.band2BoostCut = null;
        this.band2Enable = null;
        this.band2Frequency = null;
        this.band3Bandwidth = null;
        this.band3BoostCut = null;
        this.band3Enable = null;
        this.band3Frequency = null;
    }

    /**
     * Creates options for `CreateParametricEQOptions` with positional values.
     */
    public CreateParametricEQOptions(Boolean band1Enable) {
        this.band1Bandwidth = null;
        this.band1BoostCut = null;
        this.band1Enable = band1Enable;
        this.band1Frequency = null;
        this.band2Bandwidth = null;
        this.band2BoostCut = null;
        this.band2Enable = null;
        this.band2Frequency = null;
        this.band3Bandwidth = null;
        this.band3BoostCut = null;
        this.band3Enable = null;
        this.band3Frequency = null;
    }

    /**
     * Creates options for `CreateParametricEQOptions` with positional values.
     */
    public CreateParametricEQOptions(Boolean band1Enable, Double band1Frequency) {
        this.band1Bandwidth = null;
        this.band1BoostCut = null;
        this.band1Enable = band1Enable;
        this.band1Frequency = band1Frequency;
        this.band2Bandwidth = null;
        this.band2BoostCut = null;
        this.band2Enable = null;
        this.band2Frequency = null;
        this.band3Bandwidth = null;
        this.band3BoostCut = null;
        this.band3Enable = null;
        this.band3Frequency = null;
    }

    /**
     * Creates options for `CreateParametricEQOptions` with positional values.
     */
    public CreateParametricEQOptions(Boolean band1Enable, Double band1Frequency, Double band1Bandwidth) {
        this.band1Bandwidth = band1Bandwidth;
        this.band1BoostCut = null;
        this.band1Enable = band1Enable;
        this.band1Frequency = band1Frequency;
        this.band2Bandwidth = null;
        this.band2BoostCut = null;
        this.band2Enable = null;
        this.band2Frequency = null;
        this.band3Bandwidth = null;
        this.band3BoostCut = null;
        this.band3Enable = null;
        this.band3Frequency = null;
    }

    /**
     * Creates options for `CreateParametricEQOptions` with positional values.
     */
    public CreateParametricEQOptions(Boolean band1Enable, Double band1Frequency, Double band1Bandwidth, Double band1BoostCut) {
        this.band1Bandwidth = band1Bandwidth;
        this.band1BoostCut = band1BoostCut;
        this.band1Enable = band1Enable;
        this.band1Frequency = band1Frequency;
        this.band2Bandwidth = null;
        this.band2BoostCut = null;
        this.band2Enable = null;
        this.band2Frequency = null;
        this.band3Bandwidth = null;
        this.band3BoostCut = null;
        this.band3Enable = null;
        this.band3Frequency = null;
    }

    /**
     * Creates options for `CreateParametricEQOptions` with positional values.
     */
    public CreateParametricEQOptions(Boolean band1Enable, Double band1Frequency, Double band1Bandwidth, Double band1BoostCut, Boolean band2Enable) {
        this.band1Bandwidth = band1Bandwidth;
        this.band1BoostCut = band1BoostCut;
        this.band1Enable = band1Enable;
        this.band1Frequency = band1Frequency;
        this.band2Bandwidth = null;
        this.band2BoostCut = null;
        this.band2Enable = band2Enable;
        this.band2Frequency = null;
        this.band3Bandwidth = null;
        this.band3BoostCut = null;
        this.band3Enable = null;
        this.band3Frequency = null;
    }

    /**
     * Creates options for `CreateParametricEQOptions` with positional values.
     */
    public CreateParametricEQOptions(Boolean band1Enable, Double band1Frequency, Double band1Bandwidth, Double band1BoostCut, Boolean band2Enable, Double band2Frequency) {
        this.band1Bandwidth = band1Bandwidth;
        this.band1BoostCut = band1BoostCut;
        this.band1Enable = band1Enable;
        this.band1Frequency = band1Frequency;
        this.band2Bandwidth = null;
        this.band2BoostCut = null;
        this.band2Enable = band2Enable;
        this.band2Frequency = band2Frequency;
        this.band3Bandwidth = null;
        this.band3BoostCut = null;
        this.band3Enable = null;
        this.band3Frequency = null;
    }

    /**
     * Creates options for `CreateParametricEQOptions` with positional values.
     */
    public CreateParametricEQOptions(Boolean band1Enable, Double band1Frequency, Double band1Bandwidth, Double band1BoostCut, Boolean band2Enable, Double band2Frequency, Double band2Bandwidth) {
        this.band1Bandwidth = band1Bandwidth;
        this.band1BoostCut = band1BoostCut;
        this.band1Enable = band1Enable;
        this.band1Frequency = band1Frequency;
        this.band2Bandwidth = band2Bandwidth;
        this.band2BoostCut = null;
        this.band2Enable = band2Enable;
        this.band2Frequency = band2Frequency;
        this.band3Bandwidth = null;
        this.band3BoostCut = null;
        this.band3Enable = null;
        this.band3Frequency = null;
    }

    /**
     * Creates options for `CreateParametricEQOptions` with positional values.
     */
    public CreateParametricEQOptions(Boolean band1Enable, Double band1Frequency, Double band1Bandwidth, Double band1BoostCut, Boolean band2Enable, Double band2Frequency, Double band2Bandwidth, Double band2BoostCut) {
        this.band1Bandwidth = band1Bandwidth;
        this.band1BoostCut = band1BoostCut;
        this.band1Enable = band1Enable;
        this.band1Frequency = band1Frequency;
        this.band2Bandwidth = band2Bandwidth;
        this.band2BoostCut = band2BoostCut;
        this.band2Enable = band2Enable;
        this.band2Frequency = band2Frequency;
        this.band3Bandwidth = null;
        this.band3BoostCut = null;
        this.band3Enable = null;
        this.band3Frequency = null;
    }

    /**
     * Creates options for `CreateParametricEQOptions` with positional values.
     */
    public CreateParametricEQOptions(Boolean band1Enable, Double band1Frequency, Double band1Bandwidth, Double band1BoostCut, Boolean band2Enable, Double band2Frequency, Double band2Bandwidth, Double band2BoostCut, Boolean band3Enable) {
        this.band1Bandwidth = band1Bandwidth;
        this.band1BoostCut = band1BoostCut;
        this.band1Enable = band1Enable;
        this.band1Frequency = band1Frequency;
        this.band2Bandwidth = band2Bandwidth;
        this.band2BoostCut = band2BoostCut;
        this.band2Enable = band2Enable;
        this.band2Frequency = band2Frequency;
        this.band3Bandwidth = null;
        this.band3BoostCut = null;
        this.band3Enable = band3Enable;
        this.band3Frequency = null;
    }

    /**
     * Creates options for `CreateParametricEQOptions` with positional values.
     */
    public CreateParametricEQOptions(Boolean band1Enable, Double band1Frequency, Double band1Bandwidth, Double band1BoostCut, Boolean band2Enable, Double band2Frequency, Double band2Bandwidth, Double band2BoostCut, Boolean band3Enable, Double band3Frequency) {
        this.band1Bandwidth = band1Bandwidth;
        this.band1BoostCut = band1BoostCut;
        this.band1Enable = band1Enable;
        this.band1Frequency = band1Frequency;
        this.band2Bandwidth = band2Bandwidth;
        this.band2BoostCut = band2BoostCut;
        this.band2Enable = band2Enable;
        this.band2Frequency = band2Frequency;
        this.band3Bandwidth = null;
        this.band3BoostCut = null;
        this.band3Enable = band3Enable;
        this.band3Frequency = band3Frequency;
    }

    /**
     * Creates options for `CreateParametricEQOptions` with positional values.
     */
    public CreateParametricEQOptions(Boolean band1Enable, Double band1Frequency, Double band1Bandwidth, Double band1BoostCut, Boolean band2Enable, Double band2Frequency, Double band2Bandwidth, Double band2BoostCut, Boolean band3Enable, Double band3Frequency, Double band3Bandwidth) {
        this.band1Bandwidth = band1Bandwidth;
        this.band1BoostCut = band1BoostCut;
        this.band1Enable = band1Enable;
        this.band1Frequency = band1Frequency;
        this.band2Bandwidth = band2Bandwidth;
        this.band2BoostCut = band2BoostCut;
        this.band2Enable = band2Enable;
        this.band2Frequency = band2Frequency;
        this.band3Bandwidth = band3Bandwidth;
        this.band3BoostCut = null;
        this.band3Enable = band3Enable;
        this.band3Frequency = band3Frequency;
    }

    /**
     * Creates options for `CreateParametricEQOptions` with positional values.
     */
    public CreateParametricEQOptions(Boolean band1Enable, Double band1Frequency, Double band1Bandwidth, Double band1BoostCut, Boolean band2Enable, Double band2Frequency, Double band2Bandwidth, Double band2BoostCut, Boolean band3Enable, Double band3Frequency, Double band3Bandwidth, Double band3BoostCut) {
        this.band1Bandwidth = band1Bandwidth;
        this.band1BoostCut = band1BoostCut;
        this.band1Enable = band1Enable;
        this.band1Frequency = band1Frequency;
        this.band2Bandwidth = band2Bandwidth;
        this.band2BoostCut = band2BoostCut;
        this.band2Enable = band2Enable;
        this.band2Frequency = band2Frequency;
        this.band3Bandwidth = band3Bandwidth;
        this.band3BoostCut = band3BoostCut;
        this.band3Enable = band3Enable;
        this.band3Frequency = band3Frequency;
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
     * Builder for {@link CreateParametricEQOptions}.
     */
    public static final class Builder {
        private Double band1Bandwidth;
        private Double band1BoostCut;
        private Boolean band1Enable;
        private Double band1Frequency;
        private Double band2Bandwidth;
        private Double band2BoostCut;
        private Boolean band2Enable;
        private Double band2Frequency;
        private Double band3Bandwidth;
        private Double band3BoostCut;
        private Boolean band3Enable;
        private Double band3Frequency;

        /**
         * Band 1 Bandwidth [range 1..100].
         */
        public Builder band1Bandwidth(Double value) {
            this.band1Bandwidth = value;
            return this;
        }

        /**
         * Band 1 Boost/Cut [range -24..24].
         */
        public Builder band1BoostCut(Double value) {
            this.band1BoostCut = value;
            return this;
        }

        /**
         * Band 1 Enabled.
         */
        public Builder band1Enable(Boolean value) {
            this.band1Enable = value;
            return this;
        }

        /**
         * Band 1 Frequency [range 20..20000].
         */
        public Builder band1Frequency(Double value) {
            this.band1Frequency = value;
            return this;
        }

        /**
         * Band 2 Bandwidth [range 1..100].
         */
        public Builder band2Bandwidth(Double value) {
            this.band2Bandwidth = value;
            return this;
        }

        /**
         * Band 2 Boost/Cut [range -24..24].
         */
        public Builder band2BoostCut(Double value) {
            this.band2BoostCut = value;
            return this;
        }

        /**
         * Band 2 Enabled.
         */
        public Builder band2Enable(Boolean value) {
            this.band2Enable = value;
            return this;
        }

        /**
         * Band 2 Frequency [range 20..20000].
         */
        public Builder band2Frequency(Double value) {
            this.band2Frequency = value;
            return this;
        }

        /**
         * Band 3 Bandwidth [range 1..100].
         */
        public Builder band3Bandwidth(Double value) {
            this.band3Bandwidth = value;
            return this;
        }

        /**
         * Band 3 Boost/Cut [range -24..24].
         */
        public Builder band3BoostCut(Double value) {
            this.band3BoostCut = value;
            return this;
        }

        /**
         * Band 3 Enabled.
         */
        public Builder band3Enable(Boolean value) {
            this.band3Enable = value;
            return this;
        }

        /**
         * Band 3 Frequency [range 20..20000].
         */
        public Builder band3Frequency(Double value) {
            this.band3Frequency = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateParametricEQOptions build() {
            return new CreateParametricEQOptions(this);
        }
    }
}
