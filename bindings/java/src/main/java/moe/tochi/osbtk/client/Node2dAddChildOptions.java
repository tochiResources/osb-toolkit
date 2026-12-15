package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node2dInput;
import java.util.List;

/**
 * Append a child node to a 2D group node and return the updated node.
 */
public final class Node2dAddChildOptions {
    /**
     * The child to append.
     */
    public final Node2dInput child;
    /**
     * The node to update.
     */
    public final Node2dInput node;

    private Node2dAddChildOptions(Builder builder) {
        this.child = builder.child;
        this.node = builder.node;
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
     * Builder for {@link Node2dAddChildOptions}.
     */
    public static final class Builder {
        private Node2dInput child;
        private Node2dInput node;

        /**
         * The child to append.
         */
        public Builder child(Node2dInput value) {
            this.child = value;
            return this;
        }

        /**
         * The node to update.
         */
        public Builder node(Node2dInput value) {
            this.node = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Node2dAddChildOptions build() {
            java.util.Objects.requireNonNull(child, "child");
            java.util.Objects.requireNonNull(node, "node");
            return new Node2dAddChildOptions(this);
        }
    }
}
