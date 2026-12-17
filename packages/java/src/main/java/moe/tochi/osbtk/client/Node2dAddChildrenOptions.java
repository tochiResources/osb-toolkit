package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.Node2dChild;
import java.util.List;
import java.util.Map;

/**
 * Append several child nodes, sprites and sprite groups to a 2D group node and
 * return the updated node.
 */
public final class Node2dAddChildrenOptions {
    /**
     * The child nodes, storyboard sprites and storyboard layers/groups to append.
     */
    public final List<Node2dChild> children;
    /**
     * The node to update.
     */
    public final Node2d node;

    private Node2dAddChildrenOptions(Builder builder) {
        this.children = builder.children;
        this.node = builder.node;
    }

    /**
     * Creates options for `Node2dAddChildrenOptions` with positional values.
     */
    public Node2dAddChildrenOptions(List<Node2dChild> children, Node2d node) {
        java.util.Objects.requireNonNull(children, "children");
        java.util.Objects.requireNonNull(node, "node");
        this.children = children;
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
     * Builder for {@link Node2dAddChildrenOptions}.
     */
    public static final class Builder {
        private List<Node2dChild> children;
        private Node2d node;

        /**
         * The child nodes, storyboard sprites and storyboard layers/groups to append.
         */
        public Builder children(List<Node2dChild> value) {
            this.children = value;
            return this;
        }

        /**
         * The node to update.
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
        public Node2dAddChildrenOptions build() {
            java.util.Objects.requireNonNull(children, "children");
            java.util.Objects.requireNonNull(node, "node");
            return new Node2dAddChildrenOptions(this);
        }
    }
}
