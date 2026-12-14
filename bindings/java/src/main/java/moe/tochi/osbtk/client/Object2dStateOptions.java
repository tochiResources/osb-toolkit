package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node2dInput;
import java.util.List;

/**
 * A request to sample a 2D node.
 */
public final class Object2dStateOptions {
    /**
     * The node to sample.
     */
    public final Node2dInput node;
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private Object2dStateOptions(Builder builder) {
        this.node = builder.node;
        this.time = builder.time;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Node2dInput node;
        private Double time;

        public Builder node(Node2dInput value) {
            this.node = value;
            return this;
        }

        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        public Object2dStateOptions build() {
            java.util.Objects.requireNonNull(node, "node");
            java.util.Objects.requireNonNull(time, "time");
            return new Object2dStateOptions(this);
        }
    }
}
