package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;

/**
 * A `Keyframe.offsetKeyframes` request.
 */
public final class KeyframeOffsetKeyframesOptions {
    /**
     * The `channel` value.
     */
    public final Channel2d channel;
    /**
     * A command list to transform through its keyframe channel.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The offset delta.
     */
    public final Double delta;
    /**
     * The `deltaChannel` value.
     */
    public final Channel2d deltaChannel;
    /**
     * The `kind` value.
     */
    public final StoryboardCommandKind kind;

    private KeyframeOffsetKeyframesOptions(Builder builder) {
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.delta = builder.delta;
        this.deltaChannel = builder.deltaChannel;
        this.kind = builder.kind;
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
     * Builder for {@link KeyframeOffsetKeyframesOptions}.
     */
    public static final class Builder {
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private Double delta;
        private Channel2d deltaChannel;
        private StoryboardCommandKind kind;

        /**
         * The `channel` value.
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
         * The offset delta.
         */
        public Builder delta(Double value) {
            this.delta = value;
            return this;
        }

        /**
         * The `deltaChannel` value.
         */
        public Builder deltaChannel(Channel2d value) {
            this.deltaChannel = value;
            return this;
        }

        /**
         * The `kind` value.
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
        public KeyframeOffsetKeyframesOptions build() {
            return new KeyframeOffsetKeyframesOptions(this);
        }
    }
}
