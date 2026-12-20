package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A 3D node trigger-group start request.
 */
public final class Node3dTriggerOptions {
    /**
     * The trigger end time in milliseconds.
     */
    public final Double endTime;
    /**
     * The trigger group index.
     */
    public final Integer group;
    /**
     * The trigger name.
     */
    public final String name;
    /**
     * The trigger start time in milliseconds.
     */
    public final Double startTime;

    private Node3dTriggerOptions(Builder builder) {
        this.endTime = builder.endTime;
        this.group = builder.group;
        this.name = builder.name;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `Node3dTriggerOptions` with positional values.
     */
    public Node3dTriggerOptions() {
        this.endTime = null;
        this.group = null;
        this.name = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dTriggerOptions` with positional values.
     */
    public Node3dTriggerOptions(Double endTime) {
        this.endTime = endTime;
        this.group = null;
        this.name = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dTriggerOptions` with positional values.
     */
    public Node3dTriggerOptions(Double endTime, Integer group) {
        this.endTime = endTime;
        this.group = group;
        this.name = null;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dTriggerOptions` with positional values.
     */
    public Node3dTriggerOptions(Double endTime, Integer group, String name) {
        this.endTime = endTime;
        this.group = group;
        this.name = name;
        this.startTime = null;
    }

    /**
     * Creates options for `Node3dTriggerOptions` with positional values.
     */
    public Node3dTriggerOptions(Double endTime, Integer group, String name, Double startTime) {
        this.endTime = endTime;
        this.group = group;
        this.name = name;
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
     * Builder for {@link Node3dTriggerOptions}.
     */
    public static final class Builder {
        private Double endTime;
        private Integer group;
        private String name;
        private Double startTime;

        /**
         * The trigger end time in milliseconds.
         */
        public Builder endTime(Double value) {
            this.endTime = value;
            return this;
        }

        /**
         * The trigger group index.
         */
        public Builder group(Integer value) {
            this.group = value;
            return this;
        }

        /**
         * The trigger name.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The trigger start time in milliseconds.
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
        public Node3dTriggerOptions build() {
            return new Node3dTriggerOptions(this);
        }
    }
}
