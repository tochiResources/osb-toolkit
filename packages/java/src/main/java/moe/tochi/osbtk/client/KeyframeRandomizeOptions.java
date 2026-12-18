package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.ChannelAxis;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Add seeded jitter to keyframe values within the requested range and step.
 */
public final class KeyframeRandomizeOptions {
    /**
     * The channel axis.
     */
    public final ChannelAxis axis;
    /**
     * The keyframe channel to transform.
     */
    public final Channel2d channel;
    /**
     * A command list to transform through its keyframe channel.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The command kind for command-based transforms.
     */
    public final StoryboardCommandKind kind;
    /**
     * The randomization maximum.
     */
    public final Double max;
    /**
     * The randomization minimum.
     */
    public final Double min;
    /**
     * The deterministic randomization seed.
     */
    public final Long seed;
    /**
     * The sample step.
     */
    public final Double step;

    private KeyframeRandomizeOptions(Builder builder) {
        this.axis = builder.axis;
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.kind = builder.kind;
        this.max = builder.max;
        this.min = builder.min;
        this.seed = builder.seed;
        this.step = builder.step;
    }

    /**
     * Creates options for `KeyframeRandomizeOptions` with positional values.
     */
    public KeyframeRandomizeOptions() {
        this.axis = null;
        this.channel = null;
        this.commands = null;
        this.kind = null;
        this.max = null;
        this.min = null;
        this.seed = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframeRandomizeOptions` with positional values.
     */
    public KeyframeRandomizeOptions(ChannelAxis axis) {
        this.axis = axis;
        this.channel = null;
        this.commands = null;
        this.kind = null;
        this.max = null;
        this.min = null;
        this.seed = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframeRandomizeOptions` with positional values.
     */
    public KeyframeRandomizeOptions(ChannelAxis axis, Channel2d channel) {
        this.axis = axis;
        this.channel = channel;
        this.commands = null;
        this.kind = null;
        this.max = null;
        this.min = null;
        this.seed = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframeRandomizeOptions` with positional values.
     */
    public KeyframeRandomizeOptions(ChannelAxis axis, Channel2d channel, List<StoryboardCommand> commands) {
        this.axis = axis;
        this.channel = channel;
        this.commands = commands;
        this.kind = null;
        this.max = null;
        this.min = null;
        this.seed = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframeRandomizeOptions` with positional values.
     */
    public KeyframeRandomizeOptions(ChannelAxis axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) {
        this.axis = axis;
        this.channel = channel;
        this.commands = commands;
        this.kind = kind;
        this.max = null;
        this.min = null;
        this.seed = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframeRandomizeOptions` with positional values.
     */
    public KeyframeRandomizeOptions(ChannelAxis axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Double max) {
        this.axis = axis;
        this.channel = channel;
        this.commands = commands;
        this.kind = kind;
        this.max = max;
        this.min = null;
        this.seed = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframeRandomizeOptions` with positional values.
     */
    public KeyframeRandomizeOptions(ChannelAxis axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Double max, Double min) {
        this.axis = axis;
        this.channel = channel;
        this.commands = commands;
        this.kind = kind;
        this.max = max;
        this.min = min;
        this.seed = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframeRandomizeOptions` with positional values.
     */
    public KeyframeRandomizeOptions(ChannelAxis axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Double max, Double min, Long seed) {
        this.axis = axis;
        this.channel = channel;
        this.commands = commands;
        this.kind = kind;
        this.max = max;
        this.min = min;
        this.seed = seed;
        this.step = null;
    }

    /**
     * Creates options for `KeyframeRandomizeOptions` with positional values.
     */
    public KeyframeRandomizeOptions(ChannelAxis axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Double max, Double min, Long seed, Double step) {
        this.axis = axis;
        this.channel = channel;
        this.commands = commands;
        this.kind = kind;
        this.max = max;
        this.min = min;
        this.seed = seed;
        this.step = step;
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
     * Builder for {@link KeyframeRandomizeOptions}.
     */
    public static final class Builder {
        private ChannelAxis axis;
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private StoryboardCommandKind kind;
        private Double max;
        private Double min;
        private Long seed;
        private Double step;

        /**
         * The channel axis.
         */
        public Builder axis(ChannelAxis value) {
            this.axis = value;
            return this;
        }

        /**
         * The keyframe channel to transform.
         */
        public Builder channel(Channel2d value) {
            this.channel = value;
            return this;
        }

        /**
         * A command list to transform through its keyframe channel.
         */
        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
            return this;
        }

        /**
         * The command kind for command-based transforms.
         */
        public Builder kind(StoryboardCommandKind value) {
            this.kind = value;
            return this;
        }

        /**
         * The randomization maximum.
         */
        public Builder max(Double value) {
            this.max = value;
            return this;
        }

        /**
         * The randomization minimum.
         */
        public Builder min(Double value) {
            this.min = value;
            return this;
        }

        /**
         * The deterministic randomization seed.
         */
        public Builder seed(Long value) {
            this.seed = value;
            return this;
        }

        /**
         * The sample step.
         */
        public Builder step(Double value) {
            this.step = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public KeyframeRandomizeOptions build() {
            return new KeyframeRandomizeOptions(this);
        }
    }
}
