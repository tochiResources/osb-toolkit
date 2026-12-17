package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Build a right-handed orthographic projection matrix.
 */
public final class MathMatrixOrthographicOptions {
    /**
     * The bottom clip plane.
     */
    public final Double bottom;
    /**
     * The far clip distance.
     */
    public final Double far;
    /**
     * The left clip plane.
     */
    public final Double left;
    /**
     * The near clip distance.
     */
    public final Double near;
    /**
     * The right clip plane.
     */
    public final Double right;
    /**
     * The top clip plane.
     */
    public final Double top;

    private MathMatrixOrthographicOptions(Builder builder) {
        this.bottom = builder.bottom;
        this.far = builder.far;
        this.left = builder.left;
        this.near = builder.near;
        this.right = builder.right;
        this.top = builder.top;
    }

    /**
     * Creates options for `MathMatrixOrthographicOptions` with positional values.
     */
    public MathMatrixOrthographicOptions(Double left, Double right, Double bottom, Double top, Double near, Double far) {
        java.util.Objects.requireNonNull(left, "left");
        java.util.Objects.requireNonNull(right, "right");
        java.util.Objects.requireNonNull(bottom, "bottom");
        java.util.Objects.requireNonNull(top, "top");
        java.util.Objects.requireNonNull(near, "near");
        java.util.Objects.requireNonNull(far, "far");
        this.bottom = bottom;
        this.far = far;
        this.left = left;
        this.near = near;
        this.right = right;
        this.top = top;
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
     * Builder for {@link MathMatrixOrthographicOptions}.
     */
    public static final class Builder {
        private Double bottom;
        private Double far;
        private Double left;
        private Double near;
        private Double right;
        private Double top;

        /**
         * The bottom clip plane.
         */
        public Builder bottom(Double value) {
            this.bottom = value;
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
         * The left clip plane.
         */
        public Builder left(Double value) {
            this.left = value;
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
         * The right clip plane.
         */
        public Builder right(Double value) {
            this.right = value;
            return this;
        }

        /**
         * The top clip plane.
         */
        public Builder top(Double value) {
            this.top = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathMatrixOrthographicOptions build() {
            java.util.Objects.requireNonNull(bottom, "bottom");
            java.util.Objects.requireNonNull(far, "far");
            java.util.Objects.requireNonNull(left, "left");
            java.util.Objects.requireNonNull(near, "near");
            java.util.Objects.requireNonNull(right, "right");
            java.util.Objects.requireNonNull(top, "top");
            return new MathMatrixOrthographicOptions(this);
        }
    }
}
