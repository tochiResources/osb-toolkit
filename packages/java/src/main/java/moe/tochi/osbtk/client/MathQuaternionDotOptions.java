package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Quaternion;
import java.util.List;
import java.util.Map;

/**
 * Compute the dot product of two quaternions.
 */
public final class MathQuaternionDotOptions {
    /**
     * The first quaternion.
     */
    public final Quaternion a;
    /**
     * The second quaternion.
     */
    public final Quaternion b;

    private MathQuaternionDotOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    /**
     * Creates options for `MathQuaternionDotOptions` with positional values.
     */
    public MathQuaternionDotOptions(Quaternion a, Quaternion b) {
        java.util.Objects.requireNonNull(a, "a");
        java.util.Objects.requireNonNull(b, "b");
        this.a = a;
        this.b = b;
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
     * Builder for {@link MathQuaternionDotOptions}.
     */
    public static final class Builder {
        private Quaternion a;
        private Quaternion b;

        /**
         * The first quaternion.
         */
        public Builder a(Quaternion value) {
            this.a = value;
            return this;
        }

        /**
         * The second quaternion.
         */
        public Builder b(Quaternion value) {
            this.b = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathQuaternionDotOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            return new MathQuaternionDotOptions(this);
        }
    }
}
