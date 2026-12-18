package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Add two 2D vectors.
 */
public final class Vector2AddOptions {
    /**
     * The first 2D vector.
     */
    public final Vector2 a;
    /**
     * The second 2D vector.
     */
    public final Vector2 b;

    private Vector2AddOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    /**
     * Creates options for `Vector2AddOptions` with positional values.
     */
    public Vector2AddOptions(Vector2 a, Vector2 b) {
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
     * Builder for {@link Vector2AddOptions}.
     */
    public static final class Builder {
        private Vector2 a;
        private Vector2 b;

        /**
         * The first 2D vector.
         */
        public Builder a(Vector2 value) {
            this.a = value;
            return this;
        }

        /**
         * The second 2D vector.
         */
        public Builder b(Vector2 value) {
            this.b = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Vector2AddOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            return new Vector2AddOptions(this);
        }
    }
}
