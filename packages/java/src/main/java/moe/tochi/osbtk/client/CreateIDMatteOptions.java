package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `ID Matte` 3D Channel effect.
 */
public final class CreateIDMatteOptions {
    /**
     * Aux. Channel (0: Object ID, 1: Material ID).
     */
    public final Long auxChannel;
    /**
     * Feather [range 0..100].
     */
    public final Double feather;
    /**
     * ID Selection [range 0..65535].
     */
    public final Double idSelection;
    /**
     * Invert.
     */
    public final Boolean invert;
    /**
     * Use Coverage.
     */
    public final Boolean useCoverage;

    private CreateIDMatteOptions(Builder builder) {
        this.auxChannel = builder.auxChannel;
        this.feather = builder.feather;
        this.idSelection = builder.idSelection;
        this.invert = builder.invert;
        this.useCoverage = builder.useCoverage;
    }

    /**
     * Creates options for `CreateIDMatteOptions` with positional values.
     */
    public CreateIDMatteOptions() {
        this.auxChannel = null;
        this.feather = null;
        this.idSelection = null;
        this.invert = null;
        this.useCoverage = null;
    }

    /**
     * Creates options for `CreateIDMatteOptions` with positional values.
     */
    public CreateIDMatteOptions(Long auxChannel) {
        this.auxChannel = auxChannel;
        this.feather = null;
        this.idSelection = null;
        this.invert = null;
        this.useCoverage = null;
    }

    /**
     * Creates options for `CreateIDMatteOptions` with positional values.
     */
    public CreateIDMatteOptions(Long auxChannel, Double idSelection) {
        this.auxChannel = auxChannel;
        this.feather = null;
        this.idSelection = idSelection;
        this.invert = null;
        this.useCoverage = null;
    }

    /**
     * Creates options for `CreateIDMatteOptions` with positional values.
     */
    public CreateIDMatteOptions(Long auxChannel, Double idSelection, Double feather) {
        this.auxChannel = auxChannel;
        this.feather = feather;
        this.idSelection = idSelection;
        this.invert = null;
        this.useCoverage = null;
    }

    /**
     * Creates options for `CreateIDMatteOptions` with positional values.
     */
    public CreateIDMatteOptions(Long auxChannel, Double idSelection, Double feather, Boolean invert) {
        this.auxChannel = auxChannel;
        this.feather = feather;
        this.idSelection = idSelection;
        this.invert = invert;
        this.useCoverage = null;
    }

    /**
     * Creates options for `CreateIDMatteOptions` with positional values.
     */
    public CreateIDMatteOptions(Long auxChannel, Double idSelection, Double feather, Boolean invert, Boolean useCoverage) {
        this.auxChannel = auxChannel;
        this.feather = feather;
        this.idSelection = idSelection;
        this.invert = invert;
        this.useCoverage = useCoverage;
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
     * Builder for {@link CreateIDMatteOptions}.
     */
    public static final class Builder {
        private Long auxChannel;
        private Double feather;
        private Double idSelection;
        private Boolean invert;
        private Boolean useCoverage;

        /**
         * Aux. Channel (0: Object ID, 1: Material ID).
         */
        public Builder auxChannel(Long value) {
            this.auxChannel = value;
            return this;
        }

        /**
         * Feather [range 0..100].
         */
        public Builder feather(Double value) {
            this.feather = value;
            return this;
        }

        /**
         * ID Selection [range 0..65535].
         */
        public Builder idSelection(Double value) {
            this.idSelection = value;
            return this;
        }

        /**
         * Invert.
         */
        public Builder invert(Boolean value) {
            this.invert = value;
            return this;
        }

        /**
         * Use Coverage.
         */
        public Builder useCoverage(Boolean value) {
            this.useCoverage = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateIDMatteOptions build() {
            return new CreateIDMatteOptions(this);
        }
    }
}
