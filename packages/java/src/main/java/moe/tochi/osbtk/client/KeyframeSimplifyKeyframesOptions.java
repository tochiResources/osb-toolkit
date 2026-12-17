package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
 */
public final class KeyframeSimplifyKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    public final Channel2d channel;
    /**
     * A command list to transform through its keyframe channel.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The decimal precision.
     */
    public final Integer decimals;
    /**
     * The command kind for command-based transforms.
     */
    public final StoryboardCommandKind kind;
    /**
     * The simplification tolerance.
     */
    public final Double tolerance;

    private KeyframeSimplifyKeyframesOptions(Builder builder) {
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.decimals = builder.decimals;
        this.kind = builder.kind;
        this.tolerance = builder.tolerance;
    }

    /**
     * Creates options for `KeyframeSimplifyKeyframesOptions` with positional values.
     */
    public KeyframeSimplifyKeyframesOptions() {
        this.channel = null;
        this.commands = null;
        this.decimals = null;
        this.kind = null;
        this.tolerance = null;
    }

    /**
     * Creates options for `KeyframeSimplifyKeyframesOptions` with positional values.
     */
    public KeyframeSimplifyKeyframesOptions(Channel2d channel) {
        this.channel = channel;
        this.commands = null;
        this.decimals = null;
        this.kind = null;
        this.tolerance = null;
    }

    /**
     * Creates options for `KeyframeSimplifyKeyframesOptions` with positional values.
     */
    public KeyframeSimplifyKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands) {
        this.channel = channel;
        this.commands = commands;
        this.decimals = null;
        this.kind = null;
        this.tolerance = null;
    }

    /**
     * Creates options for `KeyframeSimplifyKeyframesOptions` with positional values.
     */
    public KeyframeSimplifyKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Integer decimals) {
        this.channel = channel;
        this.commands = commands;
        this.decimals = decimals;
        this.kind = null;
        this.tolerance = null;
    }

    /**
     * Creates options for `KeyframeSimplifyKeyframesOptions` with positional values.
     */
    public KeyframeSimplifyKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Integer decimals, StoryboardCommandKind kind) {
        this.channel = channel;
        this.commands = commands;
        this.decimals = decimals;
        this.kind = kind;
        this.tolerance = null;
    }

    /**
     * Creates options for `KeyframeSimplifyKeyframesOptions` with positional values.
     */
    public KeyframeSimplifyKeyframesOptions(Channel2d channel, List<StoryboardCommand> commands, Integer decimals, StoryboardCommandKind kind, Double tolerance) {
        this.channel = channel;
        this.commands = commands;
        this.decimals = decimals;
        this.kind = kind;
        this.tolerance = tolerance;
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
     * Builder for {@link KeyframeSimplifyKeyframesOptions}.
     */
    public static final class Builder {
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private Integer decimals;
        private StoryboardCommandKind kind;
        private Double tolerance;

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
         * The decimal precision.
         */
        public Builder decimals(Integer value) {
            this.decimals = value;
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
         * The simplification tolerance.
         */
        public Builder tolerance(Double value) {
            this.tolerance = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public KeyframeSimplifyKeyframesOptions build() {
            return new KeyframeSimplifyKeyframesOptions(this);
        }
    }
}
