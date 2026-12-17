package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Reflect a 2D vector about a normal.
 */
public final class MathVec2ReflectOptions {
    /**
     * The reflection normal.
     */
    public final Vector2 normal;
    /**
     * The vector to reflect.
     */
    public final Vector2 vector;

    private MathVec2ReflectOptions(Builder builder) {
        this.normal = builder.normal;
        this.vector = builder.vector;
    }

    /**
     * Creates options for `MathVec2ReflectOptions` with positional values.
     */
    public MathVec2ReflectOptions(Vector2 vector, Vector2 normal) {
        java.util.Objects.requireNonNull(vector, "vector");
        java.util.Objects.requireNonNull(normal, "normal");
        this.normal = normal;
        this.vector = vector;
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
     * Builder for {@link MathVec2ReflectOptions}.
     */
    public static final class Builder {
        private Vector2 normal;
        private Vector2 vector;

        /**
         * The reflection normal.
         */
        public Builder normal(Vector2 value) {
            this.normal = value;
            return this;
        }

        /**
         * The vector to reflect.
         */
        public Builder vector(Vector2 value) {
            this.vector = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathVec2ReflectOptions build() {
            java.util.Objects.requireNonNull(normal, "normal");
            java.util.Objects.requireNonNull(vector, "vector");
            return new MathVec2ReflectOptions(this);
        }
    }
}
