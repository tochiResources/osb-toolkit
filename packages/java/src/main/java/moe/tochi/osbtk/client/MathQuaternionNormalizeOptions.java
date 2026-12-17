package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Quaternion;
import java.util.List;
import java.util.Map;

/**
 * Normalize a quaternion to unit length.
 */
public final class MathQuaternionNormalizeOptions {
    /**
     * The quaternion to normalize.
     */
    public final Quaternion quaternion;

    private MathQuaternionNormalizeOptions(Builder builder) {
        this.quaternion = builder.quaternion;
    }

    /**
     * Creates options for `MathQuaternionNormalizeOptions` with positional values.
     */
    public MathQuaternionNormalizeOptions(Quaternion quaternion) {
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
     * Builder for {@link MathQuaternionNormalizeOptions}.
     */
    public static final class Builder {
        private Quaternion quaternion;

        /**
         * The quaternion to normalize.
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
        public MathQuaternionNormalizeOptions build() {
            java.util.Objects.requireNonNull(quaternion, "quaternion");
            return new MathQuaternionNormalizeOptions(this);
        }
    }
}
