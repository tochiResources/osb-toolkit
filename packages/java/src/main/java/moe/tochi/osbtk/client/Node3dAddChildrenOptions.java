package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.Node3dChild;
import java.util.List;
import java.util.Map;

/**
 * Append several child nodes, sprites and sprite groups to a 3D group node and
 * return the updated node.
 */
public final class Node3dAddChildrenOptions {
    /**
     * The child nodes, storyboard sprites and storyboard layers/groups to append.
     */
    public final List<Node3dChild> children;
    /**
     * The node to update.
     */
    public final Node3d node;

    private Node3dAddChildrenOptions(Builder builder) {
        this.children = builder.children;
        this.node = builder.node;
    }

    /**
     * Creates options for `Node3dAddChildrenOptions` with positional values.
     */
    public Node3dAddChildrenOptions(List<Node3dChild> children, Node3d node) {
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
     * Builder for {@link Node3dAddChildrenOptions}.
     */
    public static final class Builder {
        private List<Node3dChild> children;
        private Node3d node;

        /**
         * The child nodes, storyboard sprites and storyboard layers/groups to append.
         */
        public Builder children(List<Node3dChild> value) {
            this.children = value;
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
        public Node3dAddChildrenOptions build() {
            java.util.Objects.requireNonNull(children, "children");
            java.util.Objects.requireNonNull(node, "node");
            return new Node3dAddChildrenOptions(this);
        }
    }
}
