package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node2dInput;
import java.util.List;

/**
 * A `Node2d.timeRange` request.
 */
public final class Node2dTimeRangeOptions {
    /**
     * The node to inspect.
     */
    public final Node2dInput node;

    private Node2dTimeRangeOptions(Builder builder) {
        this.node = builder.node;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Node2dInput node;

        public Builder node(Node2dInput value) {
            this.node = value;
            return this;
        }

        public Node2dTimeRangeOptions build() {
            java.util.Objects.requireNonNull(node, "node");
            return new Node2dTimeRangeOptions(this);
        }
    }
}
