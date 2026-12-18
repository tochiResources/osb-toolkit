package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.Node3dChild;
import moe.tochi.osbtk.model.StoryboardLayer;
import moe.tochi.osbtk.model.StoryboardSprite;
import java.util.List;
import java.util.Map;

/**
 * Append a child node, sprite or sprite group to a 3D group node and return
 * the updated node.
 */
public final class Node3dAddChildOptions {
    /**
     * The child node, storyboard sprite or storyboard layer/group to append.
     */
    public final Node3dChild child;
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
    public Node3dAddChildOptions(Node3d node, Node3dChild child) {
        java.util.Objects.requireNonNull(node, "node");
        java.util.Objects.requireNonNull(child, "child");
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
        private Node3dChild child;
        private Node3d node;

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(Node3dChild value) {
            this.child = value;
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(StoryboardSprite value) {
            this.child = new Node3dChild(value);
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(StoryboardLayer value) {
            this.child = new Node3dChild(value);
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(Node3d value) {
            this.child = new Node3dChild(value);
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
