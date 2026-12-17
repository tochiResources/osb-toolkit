package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Quaternion;
import java.util.List;
import java.util.Map;

/**
 * Multiply two quaternions.
 */
public final class MathQuaternionMultiplyOptions {
    /**
     * The left quaternion.
     */
    public final Quaternion a;
    /**
     * The right quaternion.
     */
    public final Quaternion b;

    private MathQuaternionMultiplyOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    /**
     * Creates options for `MathQuaternionMultiplyOptions` with positional values.
     */
    public MathQuaternionMultiplyOptions(Quaternion a, Quaternion b) {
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
     * Builder for {@link MathQuaternionMultiplyOptions}.
     */
    public static final class Builder {
        private Quaternion a;
        private Quaternion b;

        /**
         * The left quaternion.
         */
        public Builder a(Quaternion value) {
            this.a = value;
            return this;
        }

        /**
         * The right quaternion.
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
        public MathQuaternionMultiplyOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            return new MathQuaternionMultiplyOptions(this);
        }
    }
}
