package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node3dInput;
import java.util.List;

/**
 * A `Node3d.timeRange` request.
 */
public final class Node3dTimeRangeOptions {
    /**
     * The node to inspect.
     */
    public final Node3dInput node;

    private Node3dTimeRangeOptions(Builder builder) {
        this.node = builder.node;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Node3dInput node;

        public Builder node(Node3dInput value) {
            this.node = value;
            return this;
        }

        public Node3dTimeRangeOptions build() {
            java.util.Objects.requireNonNull(node, "node");
            return new Node3dTimeRangeOptions(this);
        }
    }
}
