package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node3dInput;
import java.util.List;

/**
 * A request to sample a 3D node.
 */
public final class Object3dStateOptions {
    /**
     * The node to sample.
     */
    public final Node3dInput node;
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private Object3dStateOptions(Builder builder) {
        this.node = builder.node;
        this.time = builder.time;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Node3dInput node;
        private Double time;

        public Builder node(Node3dInput value) {
            this.node = value;
            return this;
        }

        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        public Object3dStateOptions build() {
            java.util.Objects.requireNonNull(node, "node");
            java.util.Objects.requireNonNull(time, "time");
            return new Object3dStateOptions(this);
        }
    }
}
