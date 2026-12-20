package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * A node screen-bounds query in 3D.
 */
public final class Node3dBoundsOptions {
    /**
     * A custom bounds rectangle.
     */
    public final Box2 bounds;
    /**
     * An additional origin offset.
     */
    public final Vector2 originOffset;
    /**
     * The sprite size including depth.
     */
    public final Vector3 size;
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private Node3dBoundsOptions(Builder builder) {
        this.bounds = builder.bounds;
        this.originOffset = builder.originOffset;
        this.size = builder.size;
        this.time = builder.time;
    }

    /**
     * Creates options for `Node3dBoundsOptions` with positional values.
     */
    public Node3dBoundsOptions(Double time, Vector3 size) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(size, "size");
        this.bounds = null;
        this.originOffset = null;
        this.size = size;
        this.time = time;
    }

    /**
     * Creates options for `Node3dBoundsOptions` with positional values.
     */
    public Node3dBoundsOptions(Double time, Vector3 size, Box2 bounds) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(size, "size");
        this.bounds = bounds;
        this.originOffset = null;
        this.size = size;
        this.time = time;
    }

    /**
     * Creates options for `Node3dBoundsOptions` with positional values.
     */
    public Node3dBoundsOptions(Double time, Vector3 size, Box2 bounds, Vector2 originOffset) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(size, "size");
        this.bounds = bounds;
        this.originOffset = originOffset;
        this.size = size;
        this.time = time;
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
     * Builder for {@link Node3dBoundsOptions}.
     */
    public static final class Builder {
        private Box2 bounds;
        private Vector2 originOffset;
        private Vector3 size;
        private Double time;

        /**
         * A custom bounds rectangle.
         */
        public Builder bounds(Box2 value) {
            this.bounds = value;
            return this;
        }

        /**
         * An additional origin offset.
         */
        public Builder originOffset(Vector2 value) {
            this.originOffset = value;
            return this;
        }

        /**
         * The sprite size including depth.
         */
        public Builder size(Vector3 value) {
            this.size = value;
            return this;
        }

        /**
         * The sample time in milliseconds.
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Node3dBoundsOptions build() {
            java.util.Objects.requireNonNull(size, "size");
            java.util.Objects.requireNonNull(time, "time");
            return new Node3dBoundsOptions(this);
        }
    }
}
