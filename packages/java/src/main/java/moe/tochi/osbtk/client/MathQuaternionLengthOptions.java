package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Quaternion;
import java.util.List;
import java.util.Map;

/**
 * Return the length of a quaternion.
 */
public final class MathQuaternionLengthOptions {
    /**
     * The input quaternion.
     */
    public final Quaternion quaternion;

    private MathQuaternionLengthOptions(Builder builder) {
        this.quaternion = builder.quaternion;
    }

    /**
     * Creates options for `MathQuaternionLengthOptions` with positional values.
     */
    public MathQuaternionLengthOptions(Quaternion quaternion) {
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
     * Builder for {@link MathQuaternionLengthOptions}.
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
        public MathQuaternionLengthOptions build() {
            java.util.Objects.requireNonNull(quaternion, "quaternion");
            return new MathQuaternionLengthOptions(this);
        }
    }
}
