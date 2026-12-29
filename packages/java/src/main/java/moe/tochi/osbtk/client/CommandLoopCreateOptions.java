package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * `Generator.createCommandLoop`: build a command loop.
 */
public final class CommandLoopCreateOptions {
    /**
     * How many times the loop repeats.
     */
    public final Integer count;
    /**
     * The command kinds to wrap (default: every top-level command).
     */
    public final List<StoryboardCommandKind> kinds;
    /**
     * The loop start time in milliseconds (default: the first wrapped command).
     */
    public final Double startTime;

    private CommandLoopCreateOptions(Builder builder) {
        this.count = builder.count;
        this.kinds = builder.kinds;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `CommandLoopCreateOptions` with positional values.
     */
    public CommandLoopCreateOptions(Integer count) {
        java.util.Objects.requireNonNull(count, "count");
        this.count = count;
        this.kinds = null;
        this.startTime = null;
    }

    /**
     * Creates options for `CommandLoopCreateOptions` with positional values.
     */
    public CommandLoopCreateOptions(Integer count, Double startTime) {
        java.util.Objects.requireNonNull(count, "count");
        this.count = count;
        this.kinds = null;
        this.startTime = startTime;
    }

    /**
     * Creates options for `CommandLoopCreateOptions` with positional values.
     */
    public CommandLoopCreateOptions(Integer count, Double startTime, List<StoryboardCommandKind> kinds) {
        java.util.Objects.requireNonNull(count, "count");
        this.count = count;
        this.kinds = kinds;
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
     * Builder for {@link CommandLoopCreateOptions}.
     */
    public static final class Builder {
        private Integer count;
        private List<StoryboardCommandKind> kinds;
        private Double startTime;

        /**
         * How many times the loop repeats.
         */
        public Builder count(Integer value) {
            this.count = value;
            return this;
        }

        /**
         * The command kinds to wrap (default: every top-level command).
         */
        public Builder kinds(List<StoryboardCommandKind> value) {
            this.kinds = value;
            return this;
        }

        /**
         * The loop start time in milliseconds (default: the first wrapped command).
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
        public CommandLoopCreateOptions build() {
            java.util.Objects.requireNonNull(count, "count");
            return new CommandLoopCreateOptions(this);
        }
    }
}
