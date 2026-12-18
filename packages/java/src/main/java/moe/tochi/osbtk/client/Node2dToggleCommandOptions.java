package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A toggle command request (additive, flipH, flipV) for a 2D node.
 */
public final class Node2dToggleCommandOptions {
    /**
     * The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     */
    public final Double endTime;
    /**
     * The time the toggle starts in milliseconds.
     */
    public final Double startTime;

    private Node2dToggleCommandOptions(Builder builder) {
        this.endTime = builder.endTime;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `Node2dToggleCommandOptions` with positional values.
     */
    public Node2dToggleCommandOptions(Double startTime) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.endTime = null;
        this.startTime = startTime;
    }

    /**
     * Creates options for `Node2dToggleCommandOptions` with positional values.
     */
    public Node2dToggleCommandOptions(Double startTime, Double endTime) {
        java.util.Objects.requireNonNull(startTime, "startTime");
        this.endTime = endTime;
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
     * Builder for {@link Node2dToggleCommandOptions}.
     */
    public static final class Builder {
        private Double endTime;
        private Double startTime;

        /**
         * The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
         */
        public Builder endTime(Double value) {
            this.endTime = value;
            return this;
        }

        /**
         * The time the toggle starts in milliseconds.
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
        public Node2dToggleCommandOptions build() {
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new Node2dToggleCommandOptions(this);
        }
    }
}
