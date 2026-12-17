package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Build a right-handed perspective projection matrix.
 */
public final class MathMatrixPerspectiveOptions {
    /**
     * The aspect ratio (width / height).
     */
    public final Double aspect;
    /**
     * The far clip distance.
     */
    public final Double far;
    /**
     * The vertical field of view in radians.
     */
    public final Double fovY;
    /**
     * The near clip distance.
     */
    public final Double near;

    private MathMatrixPerspectiveOptions(Builder builder) {
        this.aspect = builder.aspect;
        this.far = builder.far;
        this.fovY = builder.fovY;
        this.near = builder.near;
    }

    /**
     * Creates options for `MathMatrixPerspectiveOptions` with positional values.
     */
    public MathMatrixPerspectiveOptions(Double fovY, Double aspect, Double near, Double far) {
        java.util.Objects.requireNonNull(fovY, "fovY");
        java.util.Objects.requireNonNull(aspect, "aspect");
        java.util.Objects.requireNonNull(near, "near");
        java.util.Objects.requireNonNull(far, "far");
        this.aspect = aspect;
        this.far = far;
        this.fovY = fovY;
        this.near = near;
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
     * Builder for {@link MathMatrixPerspectiveOptions}.
     */
    public static final class Builder {
        private Double aspect;
        private Double far;
        private Double fovY;
        private Double near;

        /**
         * The aspect ratio (width / height).
         */
        public Builder aspect(Double value) {
            this.aspect = value;
            return this;
        }

        /**
         * The far clip distance.
         */
        public Builder far(Double value) {
            this.far = value;
            return this;
        }

        /**
         * The vertical field of view in radians.
         */
        public Builder fovY(Double value) {
            this.fovY = value;
            return this;
        }

        /**
         * The near clip distance.
         */
        public Builder near(Double value) {
            this.near = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathMatrixPerspectiveOptions build() {
            java.util.Objects.requireNonNull(aspect, "aspect");
            java.util.Objects.requireNonNull(far, "far");
            java.util.Objects.requireNonNull(fovY, "fovY");
            java.util.Objects.requireNonNull(near, "near");
            return new MathMatrixPerspectiveOptions(this);
        }
    }
}
