package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Multiply keyframe values by a scaling factor.
 */
public final class KeyframeScaleKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    public final Channel2d channel;
    /**
     * A command list to transform through its keyframe channel.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The scaling factor.
     */
    public final Double factor;
    /**
     * The command kind for command-based transforms.
     */
    public final StoryboardCommandKind kind;

    private KeyframeScaleKeyframesOptions(Builder builder) {
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.factor = builder.factor;
        this.kind = builder.kind;
    }

    /**
     * Creates options for `KeyframeScaleKeyframesOptions` with positional values.
     */
    public KeyframeScaleKeyframesOptions(Double factor) {
        java.util.Objects.requireNonNull(factor, "factor");
        this.channel = null;
        this.commands = null;
        this.factor = factor;
        this.kind = null;
    }

    /**
     * Creates options for `KeyframeScaleKeyframesOptions` with positional values.
     */
    public KeyframeScaleKeyframesOptions(Double factor, Channel2d channel) {
        java.util.Objects.requireNonNull(factor, "factor");
        this.channel = channel;
        this.commands = null;
        this.factor = factor;
        this.kind = null;
    }

    /**
     * Creates options for `KeyframeScaleKeyframesOptions` with positional values.
     */
    public KeyframeScaleKeyframesOptions(Double factor, Channel2d channel, List<StoryboardCommand> commands) {
        java.util.Objects.requireNonNull(factor, "factor");
        this.channel = channel;
        this.commands = commands;
        this.factor = factor;
        this.kind = null;
    }

    /**
     * Creates options for `KeyframeScaleKeyframesOptions` with positional values.
     */
    public KeyframeScaleKeyframesOptions(Double factor, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) {
        java.util.Objects.requireNonNull(factor, "factor");
        this.channel = channel;
        this.commands = commands;
        this.factor = factor;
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
     * Builder for {@link KeyframeScaleKeyframesOptions}.
     */
    public static final class Builder {
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private Double factor;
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
         * The scaling factor.
         */
        public Builder factor(Double value) {
            this.factor = value;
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
        public KeyframeScaleKeyframesOptions build() {
            java.util.Objects.requireNonNull(factor, "factor");
            return new KeyframeScaleKeyframesOptions(this);
        }
    }
}
