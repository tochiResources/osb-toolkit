package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Blend a second keyframe channel into the first by the requested amount.
 */
public final class KeyframeMergeKeyframesOptions {
    /**
     * The merge amount.
     */
    public final Double amount;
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
     * The second keyframe channel.
     */
    public final Channel2d other;

    private KeyframeMergeKeyframesOptions(Builder builder) {
        this.amount = builder.amount;
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.kind = builder.kind;
        this.other = builder.other;
    }

    /**
     * Creates options for `KeyframeMergeKeyframesOptions` with positional values.
     */
    public KeyframeMergeKeyframesOptions(Channel2d other) {
        java.util.Objects.requireNonNull(other, "other");
        this.amount = null;
        this.channel = null;
        this.commands = null;
        this.kind = null;
        this.other = other;
    }

    /**
     * Creates options for `KeyframeMergeKeyframesOptions` with positional values.
     */
    public KeyframeMergeKeyframesOptions(Channel2d other, Double amount) {
        java.util.Objects.requireNonNull(other, "other");
        this.amount = amount;
        this.channel = null;
        this.commands = null;
        this.kind = null;
        this.other = other;
    }

    /**
     * Creates options for `KeyframeMergeKeyframesOptions` with positional values.
     */
    public KeyframeMergeKeyframesOptions(Channel2d other, Double amount, Channel2d channel) {
        java.util.Objects.requireNonNull(other, "other");
        this.amount = amount;
        this.channel = channel;
        this.commands = null;
        this.kind = null;
        this.other = other;
    }

    /**
     * Creates options for `KeyframeMergeKeyframesOptions` with positional values.
     */
    public KeyframeMergeKeyframesOptions(Channel2d other, Double amount, Channel2d channel, List<StoryboardCommand> commands) {
        java.util.Objects.requireNonNull(other, "other");
        this.amount = amount;
        this.channel = channel;
        this.commands = commands;
        this.kind = null;
        this.other = other;
    }

    /**
     * Creates options for `KeyframeMergeKeyframesOptions` with positional values.
     */
    public KeyframeMergeKeyframesOptions(Channel2d other, Double amount, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) {
        java.util.Objects.requireNonNull(other, "other");
        this.amount = amount;
        this.channel = channel;
        this.commands = commands;
        this.kind = kind;
        this.other = other;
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
     * Builder for {@link KeyframeMergeKeyframesOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private StoryboardCommandKind kind;
        private Channel2d other;

        /**
         * The merge amount.
         */
        public Builder amount(Double value) {
            this.amount = value;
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
         * The second keyframe channel.
         */
        public Builder other(Channel2d value) {
            this.other = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public KeyframeMergeKeyframesOptions build() {
            java.util.Objects.requireNonNull(other, "other");
            return new KeyframeMergeKeyframesOptions(this);
        }
    }
}
