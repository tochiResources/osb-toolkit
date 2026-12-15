package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;

/**
 * A `Keyframe.alignKeyframes` request.
 */
public final class KeyframeAlignKeyframesOptions {
    /**
     * The alignment beat duration.
     */
    public final Double beat;
    /**
     * The `channel` value.
     */
    public final Channel2d channel;
    /**
     * A command list to transform through its keyframe channel.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The `kind` value.
     */
    public final StoryboardCommandKind kind;
    /**
     * The alignment offset.
     */
    public final Double offset;
    /**
     * The alignment subdivision.
     */
    public final Integer subdivision;

    private KeyframeAlignKeyframesOptions(Builder builder) {
        this.beat = builder.beat;
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.kind = builder.kind;
        this.offset = builder.offset;
        this.subdivision = builder.subdivision;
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
     * Builder for {@link KeyframeAlignKeyframesOptions}.
     */
    public static final class Builder {
        private Double beat;
        private Channel2d channel;
        private List<StoryboardCommand> commands;
        private StoryboardCommandKind kind;
        private Double offset;
        private Integer subdivision;

        /**
         * The alignment beat duration.
         */
        public Builder beat(Double value) {
            this.beat = value;
            return this;
        }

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
         * The `kind` value.
         */
        public Builder kind(StoryboardCommandKind value) {
            this.kind = value;
            return this;
        }

        /**
         * The alignment offset.
         */
        public Builder offset(Double value) {
            this.offset = value;
            return this;
        }

        /**
         * The alignment subdivision.
         */
        public Builder subdivision(Integer value) {
            this.subdivision = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public KeyframeAlignKeyframesOptions build() {
            return new KeyframeAlignKeyframesOptions(this);
        }
    }
}
