package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Quaternion;
import java.util.List;
import java.util.Map;

/**
 * Multiply two quaternions.
 */
public final class QuaternionMultiplyOptions {
    /**
     * The left quaternion.
     */
    public final Quaternion a;
    /**
     * The right quaternion.
     */
    public final Quaternion b;

    private QuaternionMultiplyOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    /**
     * Creates options for `QuaternionMultiplyOptions` with positional values.
     */
    public QuaternionMultiplyOptions(Quaternion a, Quaternion b) {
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
     * Builder for {@link QuaternionMultiplyOptions}.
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
        public QuaternionMultiplyOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            return new QuaternionMultiplyOptions(this);
        }
    }
}
