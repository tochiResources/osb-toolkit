package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node3d;
import java.util.List;

/**
 * Append a child node to a 3D group node and return the updated node.
 */
public final class Node3dAddChildOptions {
    /**
     * The child to append.
     */
    public final Node3d child;
    /**
     * The node to update.
     */
    public final Node3d node;

    private Node3dAddChildOptions(Builder builder) {
        this.child = builder.child;
        this.node = builder.node;
    }

    /**
     * Creates options for `Node3dAddChildOptions` with positional values.
     */
    public Node3dAddChildOptions(Node3d child, Node3d node) {
        java.util.Objects.requireNonNull(child, "child");
        java.util.Objects.requireNonNull(node, "node");
        this.child = child;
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
     * Builder for {@link Node3dAddChildOptions}.
     */
    public static final class Builder {
        private Node3d child;
        private Node3d node;

        /**
         * The child to append.
         */
        public Builder child(Node3d value) {
            this.child = value;
            return this;
        }

        /**
         * The node to update.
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
        public Node3dAddChildOptions build() {
            java.util.Objects.requireNonNull(child, "child");
            java.util.Objects.requireNonNull(node, "node");
            return new Node3dAddChildOptions(this);
        }
    }
}
