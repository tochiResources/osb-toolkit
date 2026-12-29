package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Convolution Kernel` Color Correction effect.
 */
public final class CreateConvolutionKernelOptions {
    /**
     * Absolute Value.
     */
    public final Boolean absolute;
    /**
     * Blend w. Original [range 0..100].
     */
    public final Double blendWithOriginal;
    /**
     * Top Left [range -100..100].
     */
    public final Double k1;
    /**
     * Top [range -100..100].
     */
    public final Double k2;
    /**
     * Top Right [range -100..100].
     */
    public final Double k3;
    /**
     * Left [range -100..100].
     */
    public final Double k4;
    /**
     * Center [range -100..100].
     */
    public final Double k5;
    /**
     * Right [range -100..100].
     */
    public final Double k6;
    /**
     * Bottom Left [range -100..100].
     */
    public final Double k7;
    /**
     * Bottom [range -100..100].
     */
    public final Double k8;
    /**
     * Bottom Right [range -100..100].
     */
    public final Double k9;
    /**
     * Offset [range -1..1].
     */
    public final Double offset;
    /**
     * Scale [range -100..100].
     */
    public final Double scale;

    private CreateConvolutionKernelOptions(Builder builder) {
        this.absolute = builder.absolute;
        this.blendWithOriginal = builder.blendWithOriginal;
        this.k1 = builder.k1;
        this.k2 = builder.k2;
        this.k3 = builder.k3;
        this.k4 = builder.k4;
        this.k5 = builder.k5;
        this.k6 = builder.k6;
        this.k7 = builder.k7;
        this.k8 = builder.k8;
        this.k9 = builder.k9;
        this.offset = builder.offset;
        this.scale = builder.scale;
    }

    /**
     * Creates options for `CreateConvolutionKernelOptions` with positional values.
     */
    public CreateConvolutionKernelOptions() {
        this.absolute = null;
        this.blendWithOriginal = null;
        this.k1 = null;
        this.k2 = null;
        this.k3 = null;
        this.k4 = null;
        this.k5 = null;
        this.k6 = null;
        this.k7 = null;
        this.k8 = null;
        this.k9 = null;
        this.offset = null;
        this.scale = null;
    }

    /**
     * Creates options for `CreateConvolutionKernelOptions` with positional values.
     */
    public CreateConvolutionKernelOptions(Double k1) {
        this.absolute = null;
        this.blendWithOriginal = null;
        this.k1 = k1;
        this.k2 = null;
        this.k3 = null;
        this.k4 = null;
        this.k5 = null;
        this.k6 = null;
        this.k7 = null;
        this.k8 = null;
        this.k9 = null;
        this.offset = null;
        this.scale = null;
    }

    /**
     * Creates options for `CreateConvolutionKernelOptions` with positional values.
     */
    public CreateConvolutionKernelOptions(Double k1, Double k2) {
        this.absolute = null;
        this.blendWithOriginal = null;
        this.k1 = k1;
        this.k2 = k2;
        this.k3 = null;
        this.k4 = null;
        this.k5 = null;
        this.k6 = null;
        this.k7 = null;
        this.k8 = null;
        this.k9 = null;
        this.offset = null;
        this.scale = null;
    }

    /**
     * Creates options for `CreateConvolutionKernelOptions` with positional values.
     */
    public CreateConvolutionKernelOptions(Double k1, Double k2, Double k3) {
        this.absolute = null;
        this.blendWithOriginal = null;
        this.k1 = k1;
        this.k2 = k2;
        this.k3 = k3;
        this.k4 = null;
        this.k5 = null;
        this.k6 = null;
        this.k7 = null;
        this.k8 = null;
        this.k9 = null;
        this.offset = null;
        this.scale = null;
    }

    /**
     * Creates options for `CreateConvolutionKernelOptions` with positional values.
     */
    public CreateConvolutionKernelOptions(Double k1, Double k2, Double k3, Double k4) {
        this.absolute = null;
        this.blendWithOriginal = null;
        this.k1 = k1;
        this.k2 = k2;
        this.k3 = k3;
        this.k4 = k4;
        this.k5 = null;
        this.k6 = null;
        this.k7 = null;
        this.k8 = null;
        this.k9 = null;
        this.offset = null;
        this.scale = null;
    }

    /**
     * Creates options for `CreateConvolutionKernelOptions` with positional values.
     */
    public CreateConvolutionKernelOptions(Double k1, Double k2, Double k3, Double k4, Double k5) {
        this.absolute = null;
        this.blendWithOriginal = null;
        this.k1 = k1;
        this.k2 = k2;
        this.k3 = k3;
        this.k4 = k4;
        this.k5 = k5;
        this.k6 = null;
        this.k7 = null;
        this.k8 = null;
        this.k9 = null;
        this.offset = null;
        this.scale = null;
    }

    /**
     * Creates options for `CreateConvolutionKernelOptions` with positional values.
     */
    public CreateConvolutionKernelOptions(Double k1, Double k2, Double k3, Double k4, Double k5, Double k6) {
        this.absolute = null;
        this.blendWithOriginal = null;
        this.k1 = k1;
        this.k2 = k2;
        this.k3 = k3;
        this.k4 = k4;
        this.k5 = k5;
        this.k6 = k6;
        this.k7 = null;
        this.k8 = null;
        this.k9 = null;
        this.offset = null;
        this.scale = null;
    }

    /**
     * Creates options for `CreateConvolutionKernelOptions` with positional values.
     */
    public CreateConvolutionKernelOptions(Double k1, Double k2, Double k3, Double k4, Double k5, Double k6, Double k7) {
        this.absolute = null;
        this.blendWithOriginal = null;
        this.k1 = k1;
        this.k2 = k2;
        this.k3 = k3;
        this.k4 = k4;
        this.k5 = k5;
        this.k6 = k6;
        this.k7 = k7;
        this.k8 = null;
        this.k9 = null;
        this.offset = null;
        this.scale = null;
    }

    /**
     * Creates options for `CreateConvolutionKernelOptions` with positional values.
     */
    public CreateConvolutionKernelOptions(Double k1, Double k2, Double k3, Double k4, Double k5, Double k6, Double k7, Double k8) {
        this.absolute = null;
        this.blendWithOriginal = null;
        this.k1 = k1;
        this.k2 = k2;
        this.k3 = k3;
        this.k4 = k4;
        this.k5 = k5;
        this.k6 = k6;
        this.k7 = k7;
        this.k8 = k8;
        this.k9 = null;
        this.offset = null;
        this.scale = null;
    }

    /**
     * Creates options for `CreateConvolutionKernelOptions` with positional values.
     */
    public CreateConvolutionKernelOptions(Double k1, Double k2, Double k3, Double k4, Double k5, Double k6, Double k7, Double k8, Double k9) {
        this.absolute = null;
        this.blendWithOriginal = null;
        this.k1 = k1;
        this.k2 = k2;
        this.k3 = k3;
        this.k4 = k4;
        this.k5 = k5;
        this.k6 = k6;
        this.k7 = k7;
        this.k8 = k8;
        this.k9 = k9;
        this.offset = null;
        this.scale = null;
    }

    /**
     * Creates options for `CreateConvolutionKernelOptions` with positional values.
     */
    public CreateConvolutionKernelOptions(Double k1, Double k2, Double k3, Double k4, Double k5, Double k6, Double k7, Double k8, Double k9, Double scale) {
        this.absolute = null;
        this.blendWithOriginal = null;
        this.k1 = k1;
        this.k2 = k2;
        this.k3 = k3;
        this.k4 = k4;
        this.k5 = k5;
        this.k6 = k6;
        this.k7 = k7;
        this.k8 = k8;
        this.k9 = k9;
        this.offset = null;
        this.scale = scale;
    }

    /**
     * Creates options for `CreateConvolutionKernelOptions` with positional values.
     */
    public CreateConvolutionKernelOptions(Double k1, Double k2, Double k3, Double k4, Double k5, Double k6, Double k7, Double k8, Double k9, Double scale, Double offset) {
        this.absolute = null;
        this.blendWithOriginal = null;
        this.k1 = k1;
        this.k2 = k2;
        this.k3 = k3;
        this.k4 = k4;
        this.k5 = k5;
        this.k6 = k6;
        this.k7 = k7;
        this.k8 = k8;
        this.k9 = k9;
        this.offset = offset;
        this.scale = scale;
    }

    /**
     * Creates options for `CreateConvolutionKernelOptions` with positional values.
     */
    public CreateConvolutionKernelOptions(Double k1, Double k2, Double k3, Double k4, Double k5, Double k6, Double k7, Double k8, Double k9, Double scale, Double offset, Boolean absolute) {
        this.absolute = absolute;
        this.blendWithOriginal = null;
        this.k1 = k1;
        this.k2 = k2;
        this.k3 = k3;
        this.k4 = k4;
        this.k5 = k5;
        this.k6 = k6;
        this.k7 = k7;
        this.k8 = k8;
        this.k9 = k9;
        this.offset = offset;
        this.scale = scale;
    }

    /**
     * Creates options for `CreateConvolutionKernelOptions` with positional values.
     */
    public CreateConvolutionKernelOptions(Double k1, Double k2, Double k3, Double k4, Double k5, Double k6, Double k7, Double k8, Double k9, Double scale, Double offset, Boolean absolute, Double blendWithOriginal) {
        this.absolute = absolute;
        this.blendWithOriginal = blendWithOriginal;
        this.k1 = k1;
        this.k2 = k2;
        this.k3 = k3;
        this.k4 = k4;
        this.k5 = k5;
        this.k6 = k6;
        this.k7 = k7;
        this.k8 = k8;
        this.k9 = k9;
        this.offset = offset;
        this.scale = scale;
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
     * Builder for {@link CreateConvolutionKernelOptions}.
     */
    public static final class Builder {
        private Boolean absolute;
        private Double blendWithOriginal;
        private Double k1;
        private Double k2;
        private Double k3;
        private Double k4;
        private Double k5;
        private Double k6;
        private Double k7;
        private Double k8;
        private Double k9;
        private Double offset;
        private Double scale;

        /**
         * Absolute Value.
         */
        public Builder absolute(Boolean value) {
            this.absolute = value;
            return this;
        }

        /**
         * Blend w. Original [range 0..100].
         */
        public Builder blendWithOriginal(Double value) {
            this.blendWithOriginal = value;
            return this;
        }

        /**
         * Top Left [range -100..100].
         */
        public Builder k1(Double value) {
            this.k1 = value;
            return this;
        }

        /**
         * Top [range -100..100].
         */
        public Builder k2(Double value) {
            this.k2 = value;
            return this;
        }

        /**
         * Top Right [range -100..100].
         */
        public Builder k3(Double value) {
            this.k3 = value;
            return this;
        }

        /**
         * Left [range -100..100].
         */
        public Builder k4(Double value) {
            this.k4 = value;
            return this;
        }

        /**
         * Center [range -100..100].
         */
        public Builder k5(Double value) {
            this.k5 = value;
            return this;
        }

        /**
         * Right [range -100..100].
         */
        public Builder k6(Double value) {
            this.k6 = value;
            return this;
        }

        /**
         * Bottom Left [range -100..100].
         */
        public Builder k7(Double value) {
            this.k7 = value;
            return this;
        }

        /**
         * Bottom [range -100..100].
         */
        public Builder k8(Double value) {
            this.k8 = value;
            return this;
        }

        /**
         * Bottom Right [range -100..100].
         */
        public Builder k9(Double value) {
            this.k9 = value;
            return this;
        }

        /**
         * Offset [range -1..1].
         */
        public Builder offset(Double value) {
            this.offset = value;
            return this;
        }

        /**
         * Scale [range -100..100].
         */
        public Builder scale(Double value) {
            this.scale = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateConvolutionKernelOptions build() {
            return new CreateConvolutionKernelOptions(this);
        }
    }
}
