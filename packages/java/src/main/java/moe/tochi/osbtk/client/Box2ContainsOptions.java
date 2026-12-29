package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Return whether a point lies inside or on a 2D bounding box.
 */
public final class Box2ContainsOptions {
    /**
     * The point to test.
     */
    public final Vector2 point;
    /**
     * The input box.
     */
    public final Box2 value;

    private Box2ContainsOptions(Builder builder) {
        this.point = builder.point;
        this.value = builder.value;
    }

    /**
     * Creates options for `Box2ContainsOptions` with positional values.
     */
    public Box2ContainsOptions(Vector2 point, Box2 value) {
        java.util.Objects.requireNonNull(point, "point");
        java.util.Objects.requireNonNull(value, "value");
        this.point = point;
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
     * Builder for {@link Box2ContainsOptions}.
     */
    public static final class Builder {
        private Vector2 point;
        private Box2 value;

        /**
         * The point to test.
         */
        public Builder point(Vector2 value) {
            this.point = value;
            return this;
        }

        /**
         * The input box.
         */
        public Builder value(Box2 value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Box2ContainsOptions build() {
            java.util.Objects.requireNonNull(point, "point");
            java.util.Objects.requireNonNull(value, "value");
            return new Box2ContainsOptions(this);
        }
    }
}
