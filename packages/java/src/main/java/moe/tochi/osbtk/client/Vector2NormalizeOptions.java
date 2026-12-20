package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Normalize a 2D vector to unit length.
 */
public final class Vector2NormalizeOptions {
    /**
     * The vector to normalize.
     */
    public final Vector2 value;

    private Vector2NormalizeOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `Vector2NormalizeOptions` with positional values.
     */
    public Vector2NormalizeOptions(Vector2 value) {
        java.util.Objects.requireNonNull(value, "value");
        this.value = value;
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
     * Builder for {@link Vector2NormalizeOptions}.
     */
    public static final class Builder {
        private Vector2 value;

        /**
         * The vector to normalize.
         */
        public Builder value(Vector2 value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Vector2NormalizeOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new Vector2NormalizeOptions(this);
        }
    }
}
