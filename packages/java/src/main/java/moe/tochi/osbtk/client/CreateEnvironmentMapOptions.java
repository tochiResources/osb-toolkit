package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Environment Map` Perspective effect.
 */
public final class CreateEnvironmentMapOptions {
    /**
     * Environment.
     */
    public final Integer environment;
    /**
     * Filter Environment.
     */
    public final Boolean filterEnvironment;
    /**
     * Height [range 0..100].
     */
    public final Double height;
    /**
     * Horizontal Pan.
     */
    public final Double horizontalPan;
    /**
     * Mapping (0: Spherical, 1: Probe, 2: Vertical Cross).
     */
    public final Long mapping;

    private CreateEnvironmentMapOptions(Builder builder) {
        this.environment = builder.environment;
        this.filterEnvironment = builder.filterEnvironment;
        this.height = builder.height;
        this.horizontalPan = builder.horizontalPan;
        this.mapping = builder.mapping;
    }

    /**
     * Creates options for `CreateEnvironmentMapOptions` with positional values.
     */
    public CreateEnvironmentMapOptions() {
        this.environment = null;
        this.filterEnvironment = null;
        this.height = null;
        this.horizontalPan = null;
        this.mapping = null;
    }

    /**
     * Creates options for `CreateEnvironmentMapOptions` with positional values.
     */
    public CreateEnvironmentMapOptions(Integer environment) {
        this.environment = environment;
        this.filterEnvironment = null;
        this.height = null;
        this.horizontalPan = null;
        this.mapping = null;
    }

    /**
     * Creates options for `CreateEnvironmentMapOptions` with positional values.
     */
    public CreateEnvironmentMapOptions(Integer environment, Long mapping) {
        this.environment = environment;
        this.filterEnvironment = null;
        this.height = null;
        this.horizontalPan = null;
        this.mapping = mapping;
    }

    /**
     * Creates options for `CreateEnvironmentMapOptions` with positional values.
     */
    public CreateEnvironmentMapOptions(Integer environment, Long mapping, Double horizontalPan) {
        this.environment = environment;
        this.filterEnvironment = null;
        this.height = null;
        this.horizontalPan = horizontalPan;
        this.mapping = mapping;
    }

    /**
     * Creates options for `CreateEnvironmentMapOptions` with positional values.
     */
    public CreateEnvironmentMapOptions(Integer environment, Long mapping, Double horizontalPan, Boolean filterEnvironment) {
        this.environment = environment;
        this.filterEnvironment = filterEnvironment;
        this.height = null;
        this.horizontalPan = horizontalPan;
        this.mapping = mapping;
    }

    /**
     * Creates options for `CreateEnvironmentMapOptions` with positional values.
     */
    public CreateEnvironmentMapOptions(Integer environment, Long mapping, Double horizontalPan, Boolean filterEnvironment, Double height) {
        this.environment = environment;
        this.filterEnvironment = filterEnvironment;
        this.height = height;
        this.horizontalPan = horizontalPan;
        this.mapping = mapping;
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
     * Builder for {@link CreateEnvironmentMapOptions}.
     */
    public static final class Builder {
        private Integer environment;
        private Boolean filterEnvironment;
        private Double height;
        private Double horizontalPan;
        private Long mapping;

        /**
         * Environment.
         */
        public Builder environment(Integer value) {
            this.environment = value;
            return this;
        }

        /**
         * Filter Environment.
         */
        public Builder filterEnvironment(Boolean value) {
            this.filterEnvironment = value;
            return this;
        }

        /**
         * Height [range 0..100].
         */
        public Builder height(Double value) {
            this.height = value;
            return this;
        }

        /**
         * Horizontal Pan.
         */
        public Builder horizontalPan(Double value) {
            this.horizontalPan = value;
            return this;
        }

        /**
         * Mapping (0: Spherical, 1: Probe, 2: Vertical Cross).
         */
        public Builder mapping(Long value) {
            this.mapping = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateEnvironmentMapOptions build() {
            return new CreateEnvironmentMapOptions(this);
        }
    }
}
