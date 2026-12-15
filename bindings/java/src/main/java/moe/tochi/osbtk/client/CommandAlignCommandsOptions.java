package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommand;
import java.util.List;

/**
 * Snap command times to a beat grid and quantize scalar values to a step.
 */
public final class CommandAlignCommandsOptions {
    /**
     * The beat duration.
     */
    public final Double beat;
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The alignment offset.
     */
    public final Double offset;
    /**
     * The alignment subdivision.
     */
    public final Integer subdivision;
    /**
     * The value quantization step.
     */
    public final Double valueStep;

    private CommandAlignCommandsOptions(Builder builder) {
        this.beat = builder.beat;
        this.commands = builder.commands;
        this.offset = builder.offset;
        this.subdivision = builder.subdivision;
        this.valueStep = builder.valueStep;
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
     * Builder for {@link CommandAlignCommandsOptions}.
     */
    public static final class Builder {
        private Double beat;
        private List<StoryboardCommand> commands;
        private Double offset;
        private Integer subdivision;
        private Double valueStep;

        /**
         * The beat duration.
         */
        public Builder beat(Double value) {
            this.beat = value;
            return this;
        }

        /**
         * The input commands.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
            return this;
        }

        /**
         * The alignment offset.
         */
        public Builder offset(Double value) {
            this.offset = value;
            return this;
        }

        /**
         * The alignment subdivision.
         */
        public Builder subdivision(Integer value) {
            this.subdivision = value;
            return this;
        }

        /**
         * The value quantization step.
         */
        public Builder valueStep(Double value) {
            this.valueStep = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CommandAlignCommandsOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            return new CommandAlignCommandsOptions(this);
        }
    }
}
