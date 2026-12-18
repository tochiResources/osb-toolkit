package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Reverse keyframe timing within a time range while preserving values.
 */
public final class KeyframeReverseKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    public final Channel2d channel;
    /**
     * A command list to transform through its keyframe channel.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The range end time.
     */
    public final Double end;
    /**
     * The command kind for command-based transforms.
     */
    public final StoryboardCommandKind kind;
    /**
     * The range start time.
     */
    public final Double start;

    private KeyframeReverseKeyframesOptions(Builder builder) {
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.end = builder.end;
        this.kind = builder.kind;
        this.start = builder.start;
    }

    /**
     * Creates options for `KeyframeReverseKeyframesOptions` with positional values.
     */
    public KeyframeReverseKeyframesOptions() {
        this.channel = null;
        this.commands = null;
        this.end = null;
        this.kind = null;
        this.start = null;
    }

    /**
     * Creates options for `KeyframeReverseKeyframesOptions` with positional values.
     */
    public KeyframeReverseKeyframesOptions(Channel2d channel) {
        this.channel = channel;
        this.commands = null;
        this.end = null;
        this.kind = null;
        this.start = null;
    }

    /**
     * Creates options for `KeyframeReverseKeyframesOptions` with positional values.
     */
    public KeyframeReverseKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands) {
        this.channel = channel;
        this.commands = commands;
        this.end = null;
        this.kind = null;
        this.start = null;
    }

    /**
     * Creates options for `KeyframeReverseKeyframesOptions` with positional values.
     */
    public KeyframeReverseKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Double end) {
        this.channel = channel;
        this.commands = commands;
        this.end = end;
        this.kind = null;
        this.start = null;
    }

    /**
     * Creates options for `KeyframeReverseKeyframesOptions` with positional values.
     */
    public KeyframeReverseKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Double end, StoryboardCommandKind kind) {
        this.channel = channel;
        this.commands = commands;
        this.end = end;
        this.kind = kind;
        this.start = null;
    }

    /**
     * Creates options for `KeyframeReverseKeyframesOptions` with positional values.
     */
    public KeyframeReverseKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Double end, StoryboardCommandKind kind, Double start) {
        this.channel = channel;
        this.commands = commands;
        this.end = end;
        this.kind = kind;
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
     * Builder for {@link KeyframeReverseKeyframesOptions}.
     */
    public static final class Builder {
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private Double end;
        private StoryboardCommandKind kind;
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
        public KeyframeReverseKeyframesOptions build() {
            return new KeyframeReverseKeyframesOptions(this);
        }
    }
}
