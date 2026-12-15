package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node3dInput;
import java.util.List;

/**
 * Return the 3D node subtree's keyframed time span.
 */
public final class Node3dTimeRangeOptions {
    /**
     * The node to inspect.
     */
    public final Node3dInput node;

    private Node3dTimeRangeOptions(Builder builder) {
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
     * Builder for {@link Node3dTimeRangeOptions}.
     */
    public static final class Builder {
        private Node3dInput node;

        /**
         * The node to inspect.
         */
        public Builder node(Node3dInput value) {
            this.node = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Node3dTimeRangeOptions build() {
            java.util.Objects.requireNonNull(node, "node");
            return new Node3dTimeRangeOptions(this);
        }
    }
}
