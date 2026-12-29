package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Lens Distortion` Distort effect.
 */
public final class CreateLensDistortionOptions {
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Convergence [range -100..100].
     */
    public final Double convergence;
    /**
     * Size [range 0..400].
     */
    public final Double size;

    private CreateLensDistortionOptions(Builder builder) {
        this.center = builder.center;
        this.convergence = builder.convergence;
        this.size = builder.size;
    }

    /**
     * Creates options for `CreateLensDistortionOptions` with positional values.
     */
    public CreateLensDistortionOptions() {
        this.center = null;
        this.convergence = null;
        this.size = null;
    }

    /**
     * Creates options for `CreateLensDistortionOptions` with positional values.
     */
    public CreateLensDistortionOptions(Vector2 center) {
        this.center = center;
        this.convergence = null;
        this.size = null;
    }

    /**
     * Creates options for `CreateLensDistortionOptions` with positional values.
     */
    public CreateLensDistortionOptions(Vector2 center, Double size) {
        this.center = center;
        this.convergence = null;
        this.size = size;
    }

    /**
     * Creates options for `CreateLensDistortionOptions` with positional values.
     */
    public CreateLensDistortionOptions(Vector2 center, Double size, Double convergence) {
        this.center = center;
        this.convergence = convergence;
        this.size = size;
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
     * Builder for {@link CreateLensDistortionOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Double convergence;
        private Double size;

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Convergence [range -100..100].
         */
        public Builder convergence(Double value) {
            this.convergence = value;
            return this;
        }

        /**
         * Size [range 0..400].
         */
        public Builder size(Double value) {
            this.size = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLensDistortionOptions build() {
            return new CreateLensDistortionOptions(this);
        }
    }
}
