package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Build a right-handed look-at view matrix.
 */
public final class MathMatrixLookAtOptions {
    /**
     * The eye position.
     */
    public final Vector3 eye;
    /**
     * The look-at target.
     */
    public final Vector3 target;
    /**
     * The up vector.
     */
    public final Vector3 up;

    private MathMatrixLookAtOptions(Builder builder) {
        this.eye = builder.eye;
        this.target = builder.target;
        this.up = builder.up;
    }

    /**
     * Creates options for `MathMatrixLookAtOptions` with positional values.
     */
    public MathMatrixLookAtOptions(Vector3 eye, Vector3 target, Vector3 up) {
        java.util.Objects.requireNonNull(eye, "eye");
        java.util.Objects.requireNonNull(target, "target");
        java.util.Objects.requireNonNull(up, "up");
        this.eye = eye;
        this.target = target;
        this.up = up;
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
     * Builder for {@link MathMatrixLookAtOptions}.
     */
    public static final class Builder {
        private Vector3 eye;
        private Vector3 target;
        private Vector3 up;

        /**
         * The eye position.
         */
        public Builder eye(Vector3 value) {
            this.eye = value;
            return this;
        }

        /**
         * The look-at target.
         */
        public Builder target(Vector3 value) {
            this.target = value;
            return this;
        }

        /**
         * The up vector.
         */
        public Builder up(Vector3 value) {
            this.up = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathMatrixLookAtOptions build() {
            java.util.Objects.requireNonNull(eye, "eye");
            java.util.Objects.requireNonNull(target, "target");
            java.util.Objects.requireNonNull(up, "up");
            return new MathMatrixLookAtOptions(this);
        }
    }
}
