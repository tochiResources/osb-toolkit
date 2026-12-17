package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Offset keyframe values by a scalar delta or a delta channel.
 */
public final class KeyframeOffsetKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    public final Channel2d channel;
    /**
     * A command list to transform through its keyframe channel.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The offset delta.
     */
    public final Double delta;
    /**
     * A delta channel for offsetting.
     */
    public final Channel2d deltaChannel;
    /**
     * The command kind for command-based transforms.
     */
    public final StoryboardCommandKind kind;

    private KeyframeOffsetKeyframesOptions(Builder builder) {
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.delta = builder.delta;
        this.deltaChannel = builder.deltaChannel;
        this.kind = builder.kind;
    }

    /**
     * Creates options for `KeyframeOffsetKeyframesOptions` with positional values.
     */
    public KeyframeOffsetKeyframesOptions() {
        this.channel = null;
        this.commands = null;
        this.delta = null;
        this.deltaChannel = null;
        this.kind = null;
    }

    /**
     * Creates options for `KeyframeOffsetKeyframesOptions` with positional values.
     */
    public KeyframeOffsetKeyframesOptions(Channel2d channel) {
        this.channel = channel;
        this.commands = null;
        this.delta = null;
        this.deltaChannel = null;
        this.kind = null;
    }

    /**
     * Creates options for `KeyframeOffsetKeyframesOptions` with positional values.
     */
    public KeyframeOffsetKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands) {
        this.channel = channel;
        this.commands = commands;
        this.delta = null;
        this.deltaChannel = null;
        this.kind = null;
    }

    /**
     * Creates options for `KeyframeOffsetKeyframesOptions` with positional values.
     */
    public KeyframeOffsetKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Double delta) {
        this.channel = channel;
        this.commands = commands;
        this.delta = delta;
        this.deltaChannel = null;
        this.kind = null;
    }

    /**
     * Creates options for `KeyframeOffsetKeyframesOptions` with positional values.
     */
    public KeyframeOffsetKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Double delta, Channel2d deltaChannel) {
        this.channel = channel;
        this.commands = commands;
        this.delta = delta;
        this.deltaChannel = deltaChannel;
        this.kind = null;
    }

    /**
     * Creates options for `KeyframeOffsetKeyframesOptions` with positional values.
     */
    public KeyframeOffsetKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Double delta, Channel2d deltaChannel, StoryboardCommandKind kind) {
        this.channel = channel;
        this.commands = commands;
        this.delta = delta;
        this.deltaChannel = deltaChannel;
        this.kind = kind;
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
     * Builder for {@link KeyframeOffsetKeyframesOptions}.
     */
    public static final class Builder {
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private Double delta;
        private Channel2d deltaChannel;
        private StoryboardCommandKind kind;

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
         * The offset delta.
         */
        public Builder delta(Double value) {
            this.delta = value;
            return this;
        }

        /**
         * A delta channel for offsetting.
         */
        public Builder deltaChannel(Channel2d value) {
            this.deltaChannel = value;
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
         * Builds the options.
         *
         * @return the built options
         */
        public KeyframeOffsetKeyframesOptions build() {
            return new KeyframeOffsetKeyframesOptions(this);
        }
    }
}
