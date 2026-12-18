package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.Node2dChild;
import moe.tochi.osbtk.model.StoryboardLayer;
import moe.tochi.osbtk.model.StoryboardSprite;
import java.util.List;
import java.util.Map;

/**
 * Append a child node, sprite or sprite group to a 2D group node and return
 * the updated node.
 */
public final class Node2dAddChildOptions {
    /**
     * The child node, storyboard sprite or storyboard layer/group to append.
     */
    public final Node2dChild child;
    /**
     * The node to update.
     */
    public final Node2d node;

    private Node2dAddChildOptions(Builder builder) {
        this.child = builder.child;
        this.node = builder.node;
    }

    /**
     * Creates options for `Node2dAddChildOptions` with positional values.
     */
    public Node2dAddChildOptions(Node2d node, Node2dChild child) {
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
     * Builder for {@link Node2dAddChildOptions}.
     */
    public static final class Builder {
        private Node2dChild child;
        private Node2d node;

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(Node2dChild value) {
            this.child = value;
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(StoryboardSprite value) {
            this.child = new Node2dChild(value);
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(StoryboardLayer value) {
            this.child = new Node2dChild(value);
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(Node2d value) {
            this.child = new Node2dChild(value);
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
        public Node2dAddChildOptions build() {
            java.util.Objects.requireNonNull(child, "child");
            java.util.Objects.requireNonNull(node, "node");
            return new Node2dAddChildOptions(this);
        }
    }
}
