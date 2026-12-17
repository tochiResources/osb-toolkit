package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Return the squared length of a 2D vector.
 */
public final class MathVec2LengthSquaredOptions {
    /**
     * The input vector.
     */
    public final Vector2 value;

    private MathVec2LengthSquaredOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathVec2LengthSquaredOptions` with positional values.
     */
    public MathVec2LengthSquaredOptions(Vector2 value) {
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
     * Builder for {@link MathVec2LengthSquaredOptions}.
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
        public MathVec2LengthSquaredOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathVec2LengthSquaredOptions(this);
        }
    }
}
