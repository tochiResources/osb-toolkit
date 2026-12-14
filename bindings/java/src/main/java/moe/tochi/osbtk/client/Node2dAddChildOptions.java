package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node2dInput;
import java.util.List;

/**
 * A `Node2d.addChild` request.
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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Node2dInput child;
        private Node2dInput node;

        public Builder child(Node2dInput value) {
            this.child = value;
            return this;
        }

        public Builder node(Node2dInput value) {
            this.node = value;
            return this;
        }

        public Node2dAddChildOptions build() {
            java.util.Objects.requireNonNull(child, "child");
            java.util.Objects.requireNonNull(node, "node");
            return new Node2dAddChildOptions(this);
        }
    }
}
