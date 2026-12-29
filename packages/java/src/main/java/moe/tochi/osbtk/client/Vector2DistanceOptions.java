package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Return the distance between two 2D vectors.
 */
public final class Vector2DistanceOptions {
    /**
     * The first 2D vector.
     */
    public final Vector2 a;
    /**
     * The second 2D vector.
     */
    public final Vector2 b;

    private Vector2DistanceOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    /**
     * Creates options for `Vector2DistanceOptions` with positional values.
     */
    public Vector2DistanceOptions(Vector2 a, Vector2 b) {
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
     * Builder for {@link Vector2DistanceOptions}.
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
        public Vector2DistanceOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            return new Vector2DistanceOptions(this);
        }
    }
}
