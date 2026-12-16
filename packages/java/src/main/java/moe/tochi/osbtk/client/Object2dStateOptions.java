package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node2d;
import java.util.List;

/**
 * A request to sample a 2D node.
 */
public final class Object2dStateOptions {
    /**
     * The node to sample.
     */
    public final Node2d node;
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private Object2dStateOptions(Builder builder) {
        this.node = builder.node;
        this.time = builder.time;
    }

    /**
     * Creates options for `Object2dStateOptions` with positional values.
     */
    public Object2dStateOptions(Node2d node, Double time) {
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
     * Builder for {@link Object2dStateOptions}.
     */
    public static final class Builder {
        private Node2d node;
        private Double time;

        /**
         * The node to sample.
         */
        public Builder node(Node2d value) {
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
        public Object2dStateOptions build() {
            java.util.Objects.requireNonNull(node, "node");
            java.util.Objects.requireNonNull(time, "time");
            return new Object2dStateOptions(this);
        }
    }
}
