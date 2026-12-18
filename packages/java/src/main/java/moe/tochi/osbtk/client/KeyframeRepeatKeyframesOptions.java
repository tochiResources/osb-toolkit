package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Repeat a keyframe channel several times across a time span.
 */
public final class KeyframeRepeatKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    public final Channel2d channel;
    /**
     * A command list to transform through its keyframe channel.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The repeat count.
     */
    public final Integer count;
    /**
     * The range end time.
     */
    public final Double end;
    /**
     * The command kind for command-based transforms.
     */
    public final StoryboardCommandKind kind;
    /**
     * Whether repeats ping-pong.
     */
    public final Boolean pingPong;
    /**
     * The range start time.
     */
    public final Double start;

    private KeyframeRepeatKeyframesOptions(Builder builder) {
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.count = builder.count;
        this.end = builder.end;
        this.kind = builder.kind;
        this.pingPong = builder.pingPong;
        this.start = builder.start;
    }

    /**
     * Creates options for `KeyframeRepeatKeyframesOptions` with positional values.
     */
    public KeyframeRepeatKeyframesOptions() {
        this.channel = null;
        this.commands = null;
        this.count = null;
        this.end = null;
        this.kind = null;
        this.pingPong = null;
        this.start = null;
    }

    /**
     * Creates options for `KeyframeRepeatKeyframesOptions` with positional values.
     */
    public KeyframeRepeatKeyframesOptions(Channel2d channel) {
        this.channel = channel;
        this.commands = null;
        this.count = null;
        this.end = null;
        this.kind = null;
        this.pingPong = null;
        this.start = null;
    }

    /**
     * Creates options for `KeyframeRepeatKeyframesOptions` with positional values.
     */
    public KeyframeRepeatKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands) {
        this.channel = channel;
        this.commands = commands;
        this.count = null;
        this.end = null;
        this.kind = null;
        this.pingPong = null;
        this.start = null;
    }

    /**
     * Creates options for `KeyframeRepeatKeyframesOptions` with positional values.
     */
    public KeyframeRepeatKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Integer count) {
        this.channel = channel;
        this.commands = commands;
        this.count = count;
        this.end = null;
        this.kind = null;
        this.pingPong = null;
        this.start = null;
    }

    /**
     * Creates options for `KeyframeRepeatKeyframesOptions` with positional values.
     */
    public KeyframeRepeatKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Integer count, Double end) {
        this.channel = channel;
        this.commands = commands;
        this.count = count;
        this.end = end;
        this.kind = null;
        this.pingPong = null;
        this.start = null;
    }

    /**
     * Creates options for `KeyframeRepeatKeyframesOptions` with positional values.
     */
    public KeyframeRepeatKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Integer count, Double end, StoryboardCommandKind kind) {
        this.channel = channel;
        this.commands = commands;
        this.count = count;
        this.end = end;
        this.kind = kind;
        this.pingPong = null;
        this.start = null;
    }

    /**
     * Creates options for `KeyframeRepeatKeyframesOptions` with positional values.
     */
    public KeyframeRepeatKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Integer count, Double end, StoryboardCommandKind kind, Boolean pingPong) {
        this.channel = channel;
        this.commands = commands;
        this.count = count;
        this.end = end;
        this.kind = kind;
        this.pingPong = pingPong;
        this.start = null;
    }

    /**
     * Creates options for `KeyframeRepeatKeyframesOptions` with positional values.
     */
    public KeyframeRepeatKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Integer count, Double end, StoryboardCommandKind kind, Boolean pingPong, Double start) {
        this.channel = channel;
        this.commands = commands;
        this.count = count;
        this.end = end;
        this.kind = kind;
        this.pingPong = pingPong;
        this.start = start;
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
     * Builder for {@link KeyframeRepeatKeyframesOptions}.
     */
    public static final class Builder {
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private Integer count;
        private Double end;
        private StoryboardCommandKind kind;
        private Boolean pingPong;
        private Double start;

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
         * The repeat count.
         */
        public Builder count(Integer value) {
            this.count = value;
            return this;
        }

        /**
         * The range end time.
         */
        public Builder end(Double value) {
            this.end = value;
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
         * Whether repeats ping-pong.
         */
        public Builder pingPong(Boolean value) {
            this.pingPong = value;
            return this;
        }

        /**
         * The range start time.
         */
        public Builder start(Double value) {
            this.start = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public KeyframeRepeatKeyframesOptions build() {
            return new KeyframeRepeatKeyframesOptions(this);
        }
    }
}
