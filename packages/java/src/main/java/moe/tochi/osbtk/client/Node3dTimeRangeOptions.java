package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node3d;
import java.util.List;
import java.util.Map;

/**
 * Return the 3D node subtree's keyframed time span.
 */
public final class Node3dTimeRangeOptions {
    /**
     * The node to inspect.
     */
    public final Node3d node;

    private Node3dTimeRangeOptions(Builder builder) {
        this.node = builder.node;
    }

    /**
     * Creates options for `Node3dTimeRangeOptions` with positional values.
     */
    public Node3dTimeRangeOptions(Node3d node) {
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
     * Builder for {@link Node3dTimeRangeOptions}.
     */
    public static final class Builder {
        private Node3d node;

        /**
         * The node to inspect.
         */
        public Builder node(Node3d value) {
            this.node = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Node3dTimeRangeOptions build() {
            java.util.Objects.requireNonNull(node, "node");
            return new Node3dTimeRangeOptions(this);
        }
    }
}
