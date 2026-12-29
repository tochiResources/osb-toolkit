package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Smear` Distort effect.
 */
public final class CreateSmearOptions {
    /**
     * Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     */
    public final Long boundaryMask;
    /**
     * Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).
     */
    public final Long elasticity;
    /**
     * Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).
     */
    public final Long interpolation;
    /**
     * Mask Offset.
     */
    public final Vector2 maskOffset;
    /**
     * Mask Rotation.
     */
    public final Double maskRotation;
    /**
     * Mask Scale [range 1..1000].
     */
    public final Double maskScale;
    /**
     * Percent [range 0..100].
     */
    public final Double percent;
    /**
     * Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     */
    public final Long sourceMask;

    private CreateSmearOptions(Builder builder) {
        this.boundaryMask = builder.boundaryMask;
        this.elasticity = builder.elasticity;
        this.interpolation = builder.interpolation;
        this.maskOffset = builder.maskOffset;
        this.maskRotation = builder.maskRotation;
        this.maskScale = builder.maskScale;
        this.percent = builder.percent;
        this.sourceMask = builder.sourceMask;
    }

    /**
     * Creates options for `CreateSmearOptions` with positional values.
     */
    public CreateSmearOptions() {
        this.boundaryMask = null;
        this.elasticity = null;
        this.interpolation = null;
        this.maskOffset = null;
        this.maskRotation = null;
        this.maskScale = null;
        this.percent = null;
        this.sourceMask = null;
    }

    /**
     * Creates options for `CreateSmearOptions` with positional values.
     */
    public CreateSmearOptions(Long sourceMask) {
        this.boundaryMask = null;
        this.elasticity = null;
        this.interpolation = null;
        this.maskOffset = null;
        this.maskRotation = null;
        this.maskScale = null;
        this.percent = null;
        this.sourceMask = sourceMask;
    }

    /**
     * Creates options for `CreateSmearOptions` with positional values.
     */
    public CreateSmearOptions(Long sourceMask, Long boundaryMask) {
        this.boundaryMask = boundaryMask;
        this.elasticity = null;
        this.interpolation = null;
        this.maskOffset = null;
        this.maskRotation = null;
        this.maskScale = null;
        this.percent = null;
        this.sourceMask = sourceMask;
    }

    /**
     * Creates options for `CreateSmearOptions` with positional values.
     */
    public CreateSmearOptions(Long sourceMask, Long boundaryMask, Vector2 maskOffset) {
        this.boundaryMask = boundaryMask;
        this.elasticity = null;
        this.interpolation = null;
        this.maskOffset = maskOffset;
        this.maskRotation = null;
        this.maskScale = null;
        this.percent = null;
        this.sourceMask = sourceMask;
    }

    /**
     * Creates options for `CreateSmearOptions` with positional values.
     */
    public CreateSmearOptions(Long sourceMask, Long boundaryMask, Vector2 maskOffset, Double maskRotation) {
        this.boundaryMask = boundaryMask;
        this.elasticity = null;
        this.interpolation = null;
        this.maskOffset = maskOffset;
        this.maskRotation = maskRotation;
        this.maskScale = null;
        this.percent = null;
        this.sourceMask = sourceMask;
    }

    /**
     * Creates options for `CreateSmearOptions` with positional values.
     */
    public CreateSmearOptions(Long sourceMask, Long boundaryMask, Vector2 maskOffset, Double maskRotation, Double maskScale) {
        this.boundaryMask = boundaryMask;
        this.elasticity = null;
        this.interpolation = null;
        this.maskOffset = maskOffset;
        this.maskRotation = maskRotation;
        this.maskScale = maskScale;
        this.percent = null;
        this.sourceMask = sourceMask;
    }

    /**
     * Creates options for `CreateSmearOptions` with positional values.
     */
    public CreateSmearOptions(Long sourceMask, Long boundaryMask, Vector2 maskOffset, Double maskRotation, Double maskScale, Double percent) {
        this.boundaryMask = boundaryMask;
        this.elasticity = null;
        this.interpolation = null;
        this.maskOffset = maskOffset;
        this.maskRotation = maskRotation;
        this.maskScale = maskScale;
        this.percent = percent;
        this.sourceMask = sourceMask;
    }

    /**
     * Creates options for `CreateSmearOptions` with positional values.
     */
    public CreateSmearOptions(Long sourceMask, Long boundaryMask, Vector2 maskOffset, Double maskRotation, Double maskScale, Double percent, Long elasticity) {
        this.boundaryMask = boundaryMask;
        this.elasticity = elasticity;
        this.interpolation = null;
        this.maskOffset = maskOffset;
        this.maskRotation = maskRotation;
        this.maskScale = maskScale;
        this.percent = percent;
        this.sourceMask = sourceMask;
    }

    /**
     * Creates options for `CreateSmearOptions` with positional values.
     */
    public CreateSmearOptions(Long sourceMask, Long boundaryMask, Vector2 maskOffset, Double maskRotation, Double maskScale, Double percent, Long elasticity, Long interpolation) {
        this.boundaryMask = boundaryMask;
        this.elasticity = elasticity;
        this.interpolation = interpolation;
        this.maskOffset = maskOffset;
        this.maskRotation = maskRotation;
        this.maskScale = maskScale;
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
     * Builder for {@link CreateSmearOptions}.
     */
    public static final class Builder {
        private Long boundaryMask;
        private Long elasticity;
        private Long interpolation;
        private Vector2 maskOffset;
        private Double maskRotation;
        private Double maskScale;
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
         * Mask Offset.
         */
        public Builder maskOffset(Vector2 value) {
            this.maskOffset = value;
            return this;
        }

        /**
         * Mask Rotation.
         */
        public Builder maskRotation(Double value) {
            this.maskRotation = value;
            return this;
        }

        /**
         * Mask Scale [range 1..1000].
         */
        public Builder maskScale(Double value) {
            this.maskScale = value;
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
        public CreateSmearOptions build() {
            return new CreateSmearOptions(this);
        }
    }
}
