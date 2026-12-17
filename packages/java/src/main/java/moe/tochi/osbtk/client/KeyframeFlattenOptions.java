package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.ChannelAxis;
import moe.tochi.osbtk.model.FlattenMode;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Collapse a keyframe channel to a constant value using the chosen mode.
 */
public final class KeyframeFlattenOptions {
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
     * The flatten mode.
     */
    public final FlattenMode mode;
    /**
     * The constant value when `mode` is `value`.
     */
    public final Double value;

    private KeyframeFlattenOptions(Builder builder) {
        this.axis = builder.axis;
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.kind = builder.kind;
        this.mode = builder.mode;
        this.value = builder.value;
    }

    /**
     * Creates options for `KeyframeFlattenOptions` with positional values.
     */
    public KeyframeFlattenOptions() {
        this.axis = null;
        this.channel = null;
        this.commands = null;
        this.kind = null;
        this.mode = null;
        this.value = null;
    }

    /**
     * Creates options for `KeyframeFlattenOptions` with positional values.
     */
    public KeyframeFlattenOptions(ChannelAxis axis) {
        this.axis = axis;
        this.channel = null;
        this.commands = null;
        this.kind = null;
        this.mode = null;
        this.value = null;
    }

    /**
     * Creates options for `KeyframeFlattenOptions` with positional values.
     */
    public KeyframeFlattenOptions(ChannelAxis axis, Channel2d channel) {
        this.axis = axis;
        this.channel = channel;
        this.commands = null;
        this.kind = null;
        this.mode = null;
        this.value = null;
    }

    /**
     * Creates options for `KeyframeFlattenOptions` with positional values.
     */
    public KeyframeFlattenOptions(ChannelAxis axis, Channel2d channel, List<StoryboardCommand> commands) {
        this.axis = axis;
        this.channel = channel;
        this.commands = commands;
        this.kind = null;
        this.mode = null;
        this.value = null;
    }

    /**
     * Creates options for `KeyframeFlattenOptions` with positional values.
     */
    public KeyframeFlattenOptions(ChannelAxis axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) {
        this.axis = axis;
        this.channel = channel;
        this.commands = commands;
        this.kind = kind;
        this.mode = null;
        this.value = null;
    }

    /**
     * Creates options for `KeyframeFlattenOptions` with positional values.
     */
    public KeyframeFlattenOptions(ChannelAxis axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, FlattenMode mode) {
        this.axis = axis;
        this.channel = channel;
        this.commands = commands;
        this.kind = kind;
        this.mode = mode;
        this.value = null;
    }

    /**
     * Creates options for `KeyframeFlattenOptions` with positional values.
     */
    public KeyframeFlattenOptions(ChannelAxis axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, FlattenMode mode, Double value) {
        this.axis = axis;
        this.channel = channel;
        this.commands = commands;
        this.kind = kind;
        this.mode = mode;
        this.value = value;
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
     * Builder for {@link KeyframeFlattenOptions}.
     */
    public static final class Builder {
        private ChannelAxis axis;
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private StoryboardCommandKind kind;
        private FlattenMode mode;
        private Double value;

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
         * The flatten mode.
         */
        public Builder mode(FlattenMode value) {
            this.mode = value;
            return this;
        }

        /**
         * The constant value when `mode` is `value`.
         */
        public Builder value(Double value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public KeyframeFlattenOptions build() {
            return new KeyframeFlattenOptions(this);
        }
    }
}
