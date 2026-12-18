package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Return the length of a 2D vector.
 */
public final class Vector2LengthOptions {
    /**
     * The input vector.
     */
    public final Vector2 value;

    private Vector2LengthOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `Vector2LengthOptions` with positional values.
     */
    public Vector2LengthOptions(Vector2 value) {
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
     * Builder for {@link Vector2LengthOptions}.
     */
    public static final class Builder {
        private Vector2 value;

        /**
         * The input vector.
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
        public Vector2LengthOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new Vector2LengthOptions(this);
        }
    }
}
