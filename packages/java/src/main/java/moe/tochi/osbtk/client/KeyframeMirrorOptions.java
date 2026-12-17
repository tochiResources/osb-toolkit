package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.ChannelAxis;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * Reflect keyframe values about a pivot value.
 */
public final class KeyframeMirrorOptions {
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
     * The mirror pivot value.
     */
    public final Double pivot;

    private KeyframeMirrorOptions(Builder builder) {
        this.axis = builder.axis;
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.kind = builder.kind;
        this.pivot = builder.pivot;
    }

    /**
     * Creates options for `KeyframeMirrorOptions` with positional values.
     */
    public KeyframeMirrorOptions() {
        this.axis = null;
        this.channel = null;
        this.commands = null;
        this.kind = null;
        this.pivot = null;
    }

    /**
     * Creates options for `KeyframeMirrorOptions` with positional values.
     */
    public KeyframeMirrorOptions(ChannelAxis axis) {
        this.axis = axis;
        this.channel = null;
        this.commands = null;
        this.kind = null;
        this.pivot = null;
    }

    /**
     * Creates options for `KeyframeMirrorOptions` with positional values.
     */
    public KeyframeMirrorOptions(ChannelAxis axis, Channel2d channel) {
        this.axis = axis;
        this.channel = channel;
        this.commands = null;
        this.kind = null;
        this.pivot = null;
    }

    /**
     * Creates options for `KeyframeMirrorOptions` with positional values.
     */
    public KeyframeMirrorOptions(ChannelAxis axis, Channel2d channel, List<StoryboardCommand> commands) {
        this.axis = axis;
        this.channel = channel;
        this.commands = commands;
        this.kind = null;
        this.pivot = null;
    }

    /**
     * Creates options for `KeyframeMirrorOptions` with positional values.
     */
    public KeyframeMirrorOptions(ChannelAxis axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) {
        this.axis = axis;
        this.channel = channel;
        this.commands = commands;
        this.kind = kind;
        this.pivot = null;
    }

    /**
     * Creates options for `KeyframeMirrorOptions` with positional values.
     */
    public KeyframeMirrorOptions(ChannelAxis axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Double pivot) {
        this.axis = axis;
        this.channel = channel;
        this.commands = commands;
        this.kind = kind;
        this.pivot = pivot;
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
     * Builder for {@link KeyframeMirrorOptions}.
     */
    public static final class Builder {
        private ChannelAxis axis;
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private StoryboardCommandKind kind;
        private Double pivot;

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
         * The mirror pivot value.
         */
        public Builder pivot(Double value) {
            this.pivot = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public KeyframeMirrorOptions build() {
            return new KeyframeMirrorOptions(this);
        }
    }
}
