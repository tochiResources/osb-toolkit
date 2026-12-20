package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Smooth keyframe values with a moving-average window.
 */
public final class KeyframeSmoothKeyframesOptions {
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
     * The smoothing window size.
     */
    public final Integer window;

    private KeyframeSmoothKeyframesOptions(Builder builder) {
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.kind = builder.kind;
        this.window = builder.window;
    }

    /**
     * Creates options for `KeyframeSmoothKeyframesOptions` with positional values.
     */
    public KeyframeSmoothKeyframesOptions() {
        this.channel = null;
        this.commands = null;
        this.kind = null;
        this.window = null;
    }

    /**
     * Creates options for `KeyframeSmoothKeyframesOptions` with positional values.
     */
    public KeyframeSmoothKeyframesOptions(Channel2d channel) {
        this.channel = channel;
        this.commands = null;
        this.kind = null;
        this.window = null;
    }

    /**
     * Creates options for `KeyframeSmoothKeyframesOptions` with positional values.
     */
    public KeyframeSmoothKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands) {
        this.channel = channel;
        this.commands = commands;
        this.kind = null;
        this.window = null;
    }

    /**
     * Creates options for `KeyframeSmoothKeyframesOptions` with positional values.
     */
    public KeyframeSmoothKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) {
        this.channel = channel;
        this.commands = commands;
        this.kind = kind;
        this.window = null;
    }

    /**
     * Creates options for `KeyframeSmoothKeyframesOptions` with positional values.
     */
    public KeyframeSmoothKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Integer window) {
        this.channel = channel;
        this.commands = commands;
        this.kind = kind;
        this.window = window;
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
     * Builder for {@link KeyframeSmoothKeyframesOptions}.
     */
    public static final class Builder {
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private StoryboardCommandKind kind;
        private Integer window;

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
         * The smoothing window size.
         */
        public Builder window(Integer value) {
            this.window = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public KeyframeSmoothKeyframesOptions build() {
            return new KeyframeSmoothKeyframesOptions(this);
        }
    }
}
