package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node3d;
import java.util.List;

/**
 * A request to sample a 3D node.
 */
public final class Object3dStateOptions {
    /**
     * The node to sample.
     */
    public final Node3d node;
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private Object3dStateOptions(Builder builder) {
        this.node = builder.node;
        this.time = builder.time;
    }

    /**
     * Creates options for `Object3dStateOptions` with positional values.
     */
    public Object3dStateOptions(Node3d node, Double time) {
        java.util.Objects.requireNonNull(node, "node");
        java.util.Objects.requireNonNull(time, "time");
        this.node = node;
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
     * Builder for {@link Object3dStateOptions}.
     */
    public static final class Builder {
        private Node3d node;
        private Double time;

        /**
         * The node to sample.
         */
        public Builder node(Node3d value) {
            this.node = value;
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
        public Object3dStateOptions build() {
            java.util.Objects.requireNonNull(node, "node");
            java.util.Objects.requireNonNull(time, "time");
            return new Object3dStateOptions(this);
        }
    }
}
