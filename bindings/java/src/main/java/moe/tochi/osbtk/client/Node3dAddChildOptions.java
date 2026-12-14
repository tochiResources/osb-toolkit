package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node3dInput;
import java.util.List;

/**
 * A `Node3d.addChild` request.
 */
public final class Node3dAddChildOptions {
    /**
     * The child to append.
     */
    public final Node3dInput child;
    /**
     * The node to update.
     */
    public final Node3dInput node;

    private Node3dAddChildOptions(Builder builder) {
        this.child = builder.child;
        this.node = builder.node;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Node3dInput child;
        private Node3dInput node;

        public Builder child(Node3dInput value) {
            this.child = value;
            return this;
        }

        public Builder node(Node3dInput value) {
            this.node = value;
            return this;
        }

        public Node3dAddChildOptions build() {
            java.util.Objects.requireNonNull(child, "child");
            java.util.Objects.requireNonNull(node, "node");
            return new Node3dAddChildOptions(this);
        }
    }
}
