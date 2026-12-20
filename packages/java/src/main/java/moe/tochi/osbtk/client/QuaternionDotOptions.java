package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Quaternion;
import java.util.List;
import java.util.Map;

/**
 * Compute the dot product of two quaternions.
 */
public final class QuaternionDotOptions {
    /**
     * The first quaternion.
     */
    public final Quaternion a;
    /**
     * The second quaternion.
     */
    public final Quaternion b;

    private QuaternionDotOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    /**
     * Creates options for `QuaternionDotOptions` with positional values.
     */
    public QuaternionDotOptions(Quaternion a, Quaternion b) {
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
     * Builder for {@link QuaternionDotOptions}.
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
        public QuaternionDotOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            return new QuaternionDotOptions(this);
        }
    }
}
