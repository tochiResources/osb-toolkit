package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Negate a 2D vector.
 */
public final class MathVec2NegateOptions {
    /**
     * The vector to negate.
     */
    public final Vector2 value;

    private MathVec2NegateOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathVec2NegateOptions` with positional values.
     */
    public MathVec2NegateOptions(Vector2 value) {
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
     * Builder for {@link MathVec2NegateOptions}.
     */
    public static final class Builder {
        private Vector2 value;

        /**
         * The vector to negate.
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
        public MathVec2NegateOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathVec2NegateOptions(this);
        }
    }
}
