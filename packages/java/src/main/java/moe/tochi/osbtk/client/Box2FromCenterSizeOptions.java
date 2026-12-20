package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Build a 2D bounding box from its center and size.
 */
public final class Box2FromCenterSizeOptions {
    /**
     * The box center.
     */
    public final Vector2 center;
    /**
     * The box width and height.
     */
    public final Vector2 size;

    private Box2FromCenterSizeOptions(Builder builder) {
        this.center = builder.center;
        this.size = builder.size;
    }

    /**
     * Creates options for `Box2FromCenterSizeOptions` with positional values.
     */
    public Box2FromCenterSizeOptions(Vector2 center, Vector2 size) {
        java.util.Objects.requireNonNull(center, "center");
        java.util.Objects.requireNonNull(size, "size");
        this.center = center;
        this.size = size;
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
     * Builder for {@link Box2FromCenterSizeOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Vector2 size;

        /**
         * The box center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * The box width and height.
         */
        public Builder size(Vector2 value) {
            this.size = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Box2FromCenterSizeOptions build() {
            java.util.Objects.requireNonNull(center, "center");
            java.util.Objects.requireNonNull(size, "size");
            return new Box2FromCenterSizeOptions(this);
        }
    }
}
