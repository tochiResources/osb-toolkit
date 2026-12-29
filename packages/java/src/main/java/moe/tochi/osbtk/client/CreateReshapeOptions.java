package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Reshape` Distort effect.
 */
public final class CreateReshapeOptions {
    /**
     * Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     */
    public final Long boundaryMask;
    /**
     * Destination Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     */
    public final Long destinationMask;
    /**
     * Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).
     */
    public final Long elasticity;
    /**
     * Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).
     */
    public final Long interpolation;
    /**
     * Percent [range 0..100].
     */
    public final Double percent;
    /**
     * Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     */
    public final Long sourceMask;

    private CreateReshapeOptions(Builder builder) {
        this.boundaryMask = builder.boundaryMask;
        this.destinationMask = builder.destinationMask;
        this.elasticity = builder.elasticity;
        this.interpolation = builder.interpolation;
        this.percent = builder.percent;
        this.sourceMask = builder.sourceMask;
    }

    /**
     * Creates options for `CreateReshapeOptions` with positional values.
     */
    public CreateReshapeOptions() {
        this.boundaryMask = null;
        this.destinationMask = null;
        this.elasticity = null;
        this.interpolation = null;
        this.percent = null;
        this.sourceMask = null;
    }

    /**
     * Creates options for `CreateReshapeOptions` with positional values.
     */
    public CreateReshapeOptions(Long sourceMask) {
        this.boundaryMask = null;
        this.destinationMask = null;
        this.elasticity = null;
        this.interpolation = null;
        this.percent = null;
        this.sourceMask = sourceMask;
    }

    /**
     * Creates options for `CreateReshapeOptions` with positional values.
     */
    public CreateReshapeOptions(Long sourceMask, Long destinationMask) {
        this.boundaryMask = null;
        this.destinationMask = destinationMask;
        this.elasticity = null;
        this.interpolation = null;
        this.percent = null;
        this.sourceMask = sourceMask;
    }

    /**
     * Creates options for `CreateReshapeOptions` with positional values.
     */
    public CreateReshapeOptions(Long sourceMask, Long destinationMask, Long boundaryMask) {
        this.boundaryMask = boundaryMask;
        this.destinationMask = destinationMask;
        this.elasticity = null;
        this.interpolation = null;
        this.percent = null;
        this.sourceMask = sourceMask;
    }

    /**
     * Creates options for `CreateReshapeOptions` with positional values.
     */
    public CreateReshapeOptions(Long sourceMask, Long destinationMask, Long boundaryMask, Double percent) {
        this.boundaryMask = boundaryMask;
        this.destinationMask = destinationMask;
        this.elasticity = null;
        this.interpolation = null;
        this.percent = percent;
        this.sourceMask = sourceMask;
    }

    /**
     * Creates options for `CreateReshapeOptions` with positional values.
     */
    public CreateReshapeOptions(Long sourceMask, Long destinationMask, Long boundaryMask, Double percent, Long elasticity) {
        this.boundaryMask = boundaryMask;
        this.destinationMask = destinationMask;
        this.elasticity = elasticity;
        this.interpolation = null;
        this.percent = percent;
        this.sourceMask = sourceMask;
    }

    /**
     * Creates options for `CreateReshapeOptions` with positional values.
     */
    public CreateReshapeOptions(Long sourceMask, Long destinationMask, Long boundaryMask, Double percent, Long elasticity, Long interpolation) {
        this.boundaryMask = boundaryMask;
        this.destinationMask = destinationMask;
        this.elasticity = elasticity;
        this.interpolation = interpolation;
        this.percent = percent;
        this.sourceMask = sourceMask;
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
     * Builder for {@link CreateReshapeOptions}.
     */
    public static final class Builder {
        private Long boundaryMask;
        private Long destinationMask;
        private Long elasticity;
        private Long interpolation;
        private Double percent;
        private Long sourceMask;

        /**
         * Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
         */
        public Builder boundaryMask(Long value) {
            this.boundaryMask = value;
            return this;
        }

        /**
         * Destination Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
         */
        public Builder destinationMask(Long value) {
            this.destinationMask = value;
            return this;
        }

        /**
         * Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).
         */
        public Builder elasticity(Long value) {
            this.elasticity = value;
            return this;
        }

        /**
         * Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).
         */
        public Builder interpolation(Long value) {
            this.interpolation = value;
            return this;
        }

        /**
         * Percent [range 0..100].
         */
        public Builder percent(Double value) {
            this.percent = value;
            return this;
        }

        /**
         * Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
         */
        public Builder sourceMask(Long value) {
            this.sourceMask = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateReshapeOptions build() {
            return new CreateReshapeOptions(this);
        }
    }
}
