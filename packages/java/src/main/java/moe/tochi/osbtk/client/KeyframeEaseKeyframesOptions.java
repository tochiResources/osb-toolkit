package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
 */
public final class KeyframeEaseKeyframesOptions {
    /**
     * The keyframe channel to transform.
     */
    public final Channel2d channel;
    /**
     * A command list to transform through its keyframe channel.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The easing function.
     */
    public final EasingValue easing;
    /**
     * The command kind for command-based transforms.
     */
    public final StoryboardCommandKind kind;
    /**
     * The sample count.
     */
    public final Integer samples;

    private KeyframeEaseKeyframesOptions(Builder builder) {
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.easing = builder.easing;
        this.kind = builder.kind;
        this.samples = builder.samples;
    }

    /**
     * Creates options for `KeyframeEaseKeyframesOptions` with positional values.
     */
    public KeyframeEaseKeyframesOptions(EasingValue easing) {
        java.util.Objects.requireNonNull(easing, "easing");
        this.channel = null;
        this.commands = null;
        this.easing = easing;
        this.kind = null;
        this.samples = null;
    }

    /**
     * Creates options for `KeyframeEaseKeyframesOptions` with positional values.
     */
    public KeyframeEaseKeyframesOptions(EasingValue easing, Channel2d channel) {
        java.util.Objects.requireNonNull(easing, "easing");
        this.channel = channel;
        this.commands = null;
        this.easing = easing;
        this.kind = null;
        this.samples = null;
    }

    /**
     * Creates options for `KeyframeEaseKeyframesOptions` with positional values.
     */
    public KeyframeEaseKeyframesOptions(EasingValue easing, Channel2d channel, List<StoryboardCommand> commands) {
        java.util.Objects.requireNonNull(easing, "easing");
        this.channel = channel;
        this.commands = commands;
        this.easing = easing;
        this.kind = null;
        this.samples = null;
    }

    /**
     * Creates options for `KeyframeEaseKeyframesOptions` with positional values.
     */
    public KeyframeEaseKeyframesOptions(EasingValue easing, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) {
        java.util.Objects.requireNonNull(easing, "easing");
        this.channel = channel;
        this.commands = commands;
        this.easing = easing;
        this.kind = kind;
        this.samples = null;
    }

    /**
     * Creates options for `KeyframeEaseKeyframesOptions` with positional values.
     */
    public KeyframeEaseKeyframesOptions(EasingValue easing, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Integer samples) {
        java.util.Objects.requireNonNull(easing, "easing");
        this.channel = channel;
        this.commands = commands;
        this.easing = easing;
        this.kind = kind;
        this.samples = samples;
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
     * Builder for {@link KeyframeEaseKeyframesOptions}.
     */
    public static final class Builder {
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private EasingValue easing;
        private StoryboardCommandKind kind;
        private Integer samples;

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
         * The easing function.
         */
        public Builder easing(EasingValue value) {
            this.easing = value;
            return this;
        }

        /**
         * The easing function.
         */
        public Builder easing(OsbEasing value) {
            this.easing = new EasingValue(value);
            return this;
        }

        /**
         * The easing function.
         */
        public Builder easing(CubicBezierEasing value) {
            this.easing = new EasingValue(value);
            return this;
        }

        /**
         * The easing function.
         */
        public Builder easing(Easing value) {
            this.easing = new EasingValue(value);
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
         * The sample count.
         */
        public Builder samples(Integer value) {
            this.samples = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public KeyframeEaseKeyframesOptions build() {
            java.util.Objects.requireNonNull(easing, "easing");
            return new KeyframeEaseKeyframesOptions(this);
        }
    }
}
