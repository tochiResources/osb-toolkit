package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node2d;
import java.util.List;
import java.util.Map;

/**
 * Return the 2D node subtree's keyframed time span.
 */
public final class Node2dTimeRangeOptions {
    /**
     * The node to inspect.
     */
    public final Node2d node;

    private Node2dTimeRangeOptions(Builder builder) {
        this.node = builder.node;
    }

    /**
     * Creates options for `Node2dTimeRangeOptions` with positional values.
     */
    public Node2dTimeRangeOptions(Node2d node) {
        java.util.Objects.requireNonNull(node, "node");
        this.node = node;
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
     * Builder for {@link Node2dTimeRangeOptions}.
     */
    public static final class Builder {
        private Node2d node;

        /**
         * The node to inspect.
         */
        public Builder node(Node2d value) {
            this.node = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Node2dTimeRangeOptions build() {
            java.util.Objects.requireNonNull(node, "node");
            return new Node2dTimeRangeOptions(this);
        }
    }
}
