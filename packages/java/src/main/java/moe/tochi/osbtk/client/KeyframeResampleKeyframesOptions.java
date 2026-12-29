package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Resample a keyframe channel to a fixed time step or sample count.
 */
public final class KeyframeResampleKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    public final Channel2d channel;
    /**
     * A command list to transform through its keyframe channel.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The sample count.
     */
    public final Integer count;
    /**
     * The command kind for command-based transforms.
     */
    public final StoryboardCommandKind kind;
    /**
     * The sample step.
     */
    public final Double step;

    private KeyframeResampleKeyframesOptions(Builder builder) {
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.count = builder.count;
        this.kind = builder.kind;
        this.step = builder.step;
    }

    /**
     * Creates options for `KeyframeResampleKeyframesOptions` with positional values.
     */
    public KeyframeResampleKeyframesOptions() {
        this.channel = null;
        this.commands = null;
        this.count = null;
        this.kind = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframeResampleKeyframesOptions` with positional values.
     */
    public KeyframeResampleKeyframesOptions(Channel2d channel) {
        this.channel = channel;
        this.commands = null;
        this.count = null;
        this.kind = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframeResampleKeyframesOptions` with positional values.
     */
    public KeyframeResampleKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands) {
        this.channel = channel;
        this.commands = commands;
        this.count = null;
        this.kind = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframeResampleKeyframesOptions` with positional values.
     */
    public KeyframeResampleKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Integer count) {
        this.channel = channel;
        this.commands = commands;
        this.count = count;
        this.kind = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframeResampleKeyframesOptions` with positional values.
     */
    public KeyframeResampleKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Integer count, StoryboardCommandKind kind) {
        this.channel = channel;
        this.commands = commands;
        this.count = count;
        this.kind = kind;
        this.step = null;
    }

    /**
     * Creates options for `KeyframeResampleKeyframesOptions` with positional values.
     */
    public KeyframeResampleKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Integer count, StoryboardCommandKind kind, Double step) {
        this.channel = channel;
        this.commands = commands;
        this.count = count;
        this.kind = kind;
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
     * Builder for {@link KeyframeResampleKeyframesOptions}.
     */
    public static final class Builder {
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private Integer count;
        private StoryboardCommandKind kind;
        private Double step;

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
         * The sample count.
         */
        public Builder count(Integer value) {
            this.count = value;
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
        public KeyframeResampleKeyframesOptions build() {
            return new KeyframeResampleKeyframesOptions(this);
        }
    }
}
