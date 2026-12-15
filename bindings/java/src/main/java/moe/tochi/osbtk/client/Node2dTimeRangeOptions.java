package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node2dInput;
import java.util.List;

/**
 * Return the 2D node subtree's keyframed time span.
 */
public final class Node2dTimeRangeOptions {
    /**
     * The node to inspect.
     */
    public final Node2dInput node;

    private Node2dTimeRangeOptions(Builder builder) {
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
     * Builder for {@link Node2dTimeRangeOptions}.
     */
    public static final class Builder {
        private Node2dInput node;

        /**
         * The node to inspect.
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
        public Node2dTimeRangeOptions build() {
            java.util.Objects.requireNonNull(node, "node");
            return new Node2dTimeRangeOptions(this);
        }
    }
}
