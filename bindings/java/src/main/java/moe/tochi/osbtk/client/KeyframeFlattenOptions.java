package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;

/**
 * Collapse a keyframe channel to a constant value using the chosen mode.
 */
public final class KeyframeFlattenOptions {
    /**
     * The channel axis.
     */
    public final String axis;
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
    public final String mode;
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
    public KeyframeFlattenOptions(String axis) {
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
    public KeyframeFlattenOptions(String axis, Channel2d channel) {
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
    public KeyframeFlattenOptions(String axis, Channel2d channel, List<StoryboardCommand> commands) {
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
    public KeyframeFlattenOptions(String axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) {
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
    public KeyframeFlattenOptions(String axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, String mode) {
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
    public KeyframeFlattenOptions(String axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, String mode, Double value) {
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
        private String axis;
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private StoryboardCommandKind kind;
        private String mode;
        private Double value;

        /**
         * The channel axis.
         */
        public Builder axis(String value) {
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
        public Builder mode(String value) {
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
