package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Quaternion;
import java.util.List;
import java.util.Map;

/**
 * Return the conjugate of a quaternion.
 */
public final class MathQuaternionConjugateOptions {
    /**
     * The input quaternion.
     */
    public final Quaternion quaternion;

    private MathQuaternionConjugateOptions(Builder builder) {
        this.quaternion = builder.quaternion;
    }

    /**
     * Creates options for `MathQuaternionConjugateOptions` with positional values.
     */
    public MathQuaternionConjugateOptions(Quaternion quaternion) {
        java.util.Objects.requireNonNull(quaternion, "quaternion");
        this.quaternion = quaternion;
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
     * Builder for {@link MathQuaternionConjugateOptions}.
     */
    public static final class Builder {
        private Quaternion quaternion;

        /**
         * The input quaternion.
         */
        public Builder quaternion(Quaternion value) {
            this.quaternion = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathQuaternionConjugateOptions build() {
            java.util.Objects.requireNonNull(quaternion, "quaternion");
            return new MathQuaternionConjugateOptions(this);
        }
    }
}
