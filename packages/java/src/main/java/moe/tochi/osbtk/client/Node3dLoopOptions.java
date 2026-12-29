package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A 3D node loop-group start request.
 */
public final class Node3dLoopOptions {
    /**
     * The number of iterations.
     */
    public final Double count;
    /**
     * The loop start time in milliseconds.
     */
    public final Double startTime;

    private Node3dLoopOptions(Builder builder) {
        this.count = builder.count;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `Node3dLoopOptions` with positional values.
     */
    public Node3dLoopOptions() {
        this.count = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dLoopOptions` with positional values.
     */
    public Node3dLoopOptions(Double count) {
        this.count = count;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dLoopOptions` with positional values.
     */
    public Node3dLoopOptions(Double count, Double startTime) {
        this.count = count;
        this.startTime = startTime;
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
     * Builder for {@link Node3dLoopOptions}.
     */
    public static final class Builder {
        private Double count;
        private Double startTime;

        /**
         * The number of iterations.
         */
        public Builder count(Double value) {
            this.count = value;
            return this;
        }

        /**
         * The loop start time in milliseconds.
         */
        public Builder startTime(Double value) {
            this.startTime = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Node3dLoopOptions build() {
            return new Node3dLoopOptions(this);
        }
    }
}
