package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Luma Key` Obsolete effect.
 */
public final class CreateLumaKeyOptions {
    /**
     * Edge Feather [range 0..100].
     */
    public final Double edgeFeather;
    /**
     * Edge Thin [range -5..5].
     */
    public final Double edgeThin;
    /**
     * Key Type (0: Key Out Brighter, 1: Key Out Darker, 2: Key Out Similar, 3: Key Out Dissimilar).
     */
    public final Long keyType;
    /**
     * Threshold [range 0..255].
     */
    public final Double threshold;
    /**
     * Tolerance [range 0..255].
     */
    public final Double tolerance;

    private CreateLumaKeyOptions(Builder builder) {
        this.edgeFeather = builder.edgeFeather;
        this.edgeThin = builder.edgeThin;
        this.keyType = builder.keyType;
        this.threshold = builder.threshold;
        this.tolerance = builder.tolerance;
    }

    /**
     * Creates options for `CreateLumaKeyOptions` with positional values.
     */
    public CreateLumaKeyOptions() {
        this.edgeFeather = null;
        this.edgeThin = null;
        this.keyType = null;
        this.threshold = null;
        this.tolerance = null;
    }

    /**
     * Creates options for `CreateLumaKeyOptions` with positional values.
     */
    public CreateLumaKeyOptions(Long keyType) {
        this.edgeFeather = null;
        this.edgeThin = null;
        this.keyType = keyType;
        this.threshold = null;
        this.tolerance = null;
    }

    /**
     * Creates options for `CreateLumaKeyOptions` with positional values.
     */
    public CreateLumaKeyOptions(Long keyType, Double threshold) {
        this.edgeFeather = null;
        this.edgeThin = null;
        this.keyType = keyType;
        this.threshold = threshold;
        this.tolerance = null;
    }

    /**
     * Creates options for `CreateLumaKeyOptions` with positional values.
     */
    public CreateLumaKeyOptions(Long keyType, Double threshold, Double tolerance) {
        this.edgeFeather = null;
        this.edgeThin = null;
        this.keyType = keyType;
        this.threshold = threshold;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `CreateLumaKeyOptions` with positional values.
     */
    public CreateLumaKeyOptions(Long keyType, Double threshold, Double tolerance, Double edgeThin) {
        this.edgeFeather = null;
        this.edgeThin = edgeThin;
        this.keyType = keyType;
        this.threshold = threshold;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `CreateLumaKeyOptions` with positional values.
     */
    public CreateLumaKeyOptions(Long keyType, Double threshold, Double tolerance, Double edgeThin, Double edgeFeather) {
        this.edgeFeather = edgeFeather;
        this.edgeThin = edgeThin;
        this.keyType = keyType;
        this.threshold = threshold;
        this.tolerance = tolerance;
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
     * Builder for {@link CreateLumaKeyOptions}.
     */
    public static final class Builder {
        private Double edgeFeather;
        private Double edgeThin;
        private Long keyType;
        private Double threshold;
        private Double tolerance;

        /**
         * Edge Feather [range 0..100].
         */
        public Builder edgeFeather(Double value) {
            this.edgeFeather = value;
            return this;
        }

        /**
         * Edge Thin [range -5..5].
         */
        public Builder edgeThin(Double value) {
            this.edgeThin = value;
            return this;
        }

        /**
         * Key Type (0: Key Out Brighter, 1: Key Out Darker, 2: Key Out Similar, 3: Key Out Dissimilar).
         */
        public Builder keyType(Long value) {
            this.keyType = value;
            return this;
        }

        /**
         * Threshold [range 0..255].
         */
        public Builder threshold(Double value) {
            this.threshold = value;
            return this;
        }

        /**
         * Tolerance [range 0..255].
         */
        public Builder tolerance(Double value) {
            this.tolerance = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLumaKeyOptions build() {
            return new CreateLumaKeyOptions(this);
        }
    }
}
