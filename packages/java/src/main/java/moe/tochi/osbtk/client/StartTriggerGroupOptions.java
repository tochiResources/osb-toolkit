package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Start a trigger group.
 */
public final class StartTriggerGroupOptions {
    /**
     * The trigger end time in milliseconds.
     */
    public final Double endTime;
    /**
     * The trigger group index.
     */
    public final Integer group;
    /**
     * The trigger name (matches a hit object).
     */
    public final String name;
    /**
     * The trigger start time in milliseconds.
     */
    public final Double startTime;

    private StartTriggerGroupOptions(Builder builder) {
        this.endTime = builder.endTime;
        this.group = builder.group;
        this.name = builder.name;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `StartTriggerGroupOptions` with positional values.
     */
    public StartTriggerGroupOptions(String name, Double startTime, Double endTime, Integer group) {
        java.util.Objects.requireNonNull(name, "name");
        java.util.Objects.requireNonNull(startTime, "startTime");
        java.util.Objects.requireNonNull(endTime, "endTime");
        java.util.Objects.requireNonNull(group, "group");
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
     * Builder for {@link StartTriggerGroupOptions}.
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
         * The trigger name (matches a hit object).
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
        public StartTriggerGroupOptions build() {
            java.util.Objects.requireNonNull(endTime, "endTime");
            java.util.Objects.requireNonNull(group, "group");
            java.util.Objects.requireNonNull(name, "name");
            java.util.Objects.requireNonNull(startTime, "startTime");
            return new StartTriggerGroupOptions(this);
        }
    }
}
