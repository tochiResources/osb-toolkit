package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;

/**
 * A keyframe helper's typed input (channel/command transforms and constructors).
 */
public final class KeyframeOptions {
    /**
     * The merge/blend amount.
     */
    public final Double amount;
    /**
     * The pulse amplitude.
     */
    public final Double amplitude;
    /**
     * The channel axis (`x`, `y` or `z`).
     */
    public final String axis;
    /**
     * The pulse base value.
     */
    public final Double base;
    /**
     * The alignment beat duration.
     */
    public final Double beat;
    /**
     * A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
     */
    public final Object channel;
    /**
     * A command list to transform through its keyframe channel.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The repeat/resample/scatter count.
     */
    public final Integer count;
    /**
     * The simplification decimal precision.
     */
    public final Integer decimals;
    /**
     * The offset delta.
     */
    public final Double delta;
    /**
     * A delta channel for offsetKeyframes.
     */
    public final Object deltaChannel;
    /**
     * The pulse duration.
     */
    public final Double duration;
    /**
     * The `easing` value.
     */
    public final Easing easing;
    /**
     * The range end time.
     */
    public final Double end;
    /**
     * The scaling factor.
     */
    public final Double factor;
    /**
     * The pulse frequency.
     */
    public final Double frequency;
    /**
     * The stagger index.
     */
    public final Integer index;
    /**
     * The `kind` value.
     */
    public final StoryboardCommandKind kind;
    /**
     * The maximum randomization value (number or vec3 array depending on op).
     */
    public final Object max;
    /**
     * The minimum randomization value (number or vec3 array depending on op).
     */
    public final Object min;
    /**
     * The flatten mode (`mean`, `first`, `last` or `value`).
     */
    public final String mode;
    /**
     * The alignment offset.
     */
    public final Double offset;
    /**
     * A second channel for mergeKeyframes.
     */
    public final Object other;
    /**
     * The pulse phase.
     */
    public final Double phase;
    /**
     * Whether repeats ping-pong.
     */
    public final Boolean pingPong;
    /**
     * The mirror pivot value.
     */
    public final Double pivot;
    /**
     * The easing sample count.
     */
    public final Integer samples;
    /**
     * The deterministic randomization seed.
     */
    public final Long seed;
    /**
     * The scatter spread.
     */
    public final Double spread;
    /**
     * The range start time.
     */
    public final Double start;
    /**
     * The time/randomization step.
     */
    public final Double step;
    /**
     * The alignment subdivision.
     */
    public final Integer subdivision;
    /**
     * The simplification tolerance.
     */
    public final Double tolerance;
    /**
     * The flatten value when `mode` is `value`.
     */
    public final Double value;
    /**
     * The smoothing window size.
     */
    public final Integer window;

    private KeyframeOptions(Builder builder) {
        this.amount = builder.amount;
        this.amplitude = builder.amplitude;
        this.axis = builder.axis;
        this.base = builder.base;
        this.beat = builder.beat;
        this.channel = builder.channel;
        this.commands = builder.commands;
        this.count = builder.count;
        this.decimals = builder.decimals;
        this.delta = builder.delta;
        this.deltaChannel = builder.deltaChannel;
        this.duration = builder.duration;
        this.easing = builder.easing;
        this.end = builder.end;
        this.factor = builder.factor;
        this.frequency = builder.frequency;
        this.index = builder.index;
        this.kind = builder.kind;
        this.max = builder.max;
        this.min = builder.min;
        this.mode = builder.mode;
        this.offset = builder.offset;
        this.other = builder.other;
        this.phase = builder.phase;
        this.pingPong = builder.pingPong;
        this.pivot = builder.pivot;
        this.samples = builder.samples;
        this.seed = builder.seed;
        this.spread = builder.spread;
        this.start = builder.start;
        this.step = builder.step;
        this.subdivision = builder.subdivision;
        this.tolerance = builder.tolerance;
        this.value = builder.value;
        this.window = builder.window;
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
     * Builder for {@link KeyframeOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Double amplitude;
        private String axis;
        private Double base;
        private Double beat;
        private Object channel;
        private List<StoryboardCommand> commands;
        private Integer count;
        private Integer decimals;
        private Double delta;
        private Object deltaChannel;
        private Double duration;
        private Easing easing;
        private Double end;
        private Double factor;
        private Double frequency;
        private Integer index;
        private StoryboardCommandKind kind;
        private Object max;
        private Object min;
        private String mode;
        private Double offset;
        private Object other;
        private Double phase;
        private Boolean pingPong;
        private Double pivot;
        private Integer samples;
        private Long seed;
        private Double spread;
        private Double start;
        private Double step;
        private Integer subdivision;
        private Double tolerance;
        private Double value;
        private Integer window;

        /**
         * The merge/blend amount.
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * The pulse amplitude.
         */
        public Builder amplitude(Double value) {
            this.amplitude = value;
            return this;
        }

        /**
         * The channel axis (`x`, `y` or `z`).
         */
        public Builder axis(String value) {
            this.axis = value;
            return this;
        }

        /**
         * The pulse base value.
         */
        public Builder base(Double value) {
            this.base = value;
            return this;
        }

        /**
         * The alignment beat duration.
         */
        public Builder beat(Double value) {
            this.beat = value;
            return this;
        }

        /**
         * A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
         */
        public Builder channel(Object value) {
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
         * The repeat/resample/scatter count.
         */
        public Builder count(Integer value) {
            this.count = value;
            return this;
        }

        /**
         * The simplification decimal precision.
         */
        public Builder decimals(Integer value) {
            this.decimals = value;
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
         * A delta channel for offsetKeyframes.
         */
        public Builder deltaChannel(Object value) {
            this.deltaChannel = value;
            return this;
        }

        /**
         * The pulse duration.
         */
        public Builder duration(Double value) {
            this.duration = value;
            return this;
        }

        /**
         * The `easing` value.
         */
        public Builder easing(Easing value) {
            this.easing = value;
            return this;
        }

        /**
         * The range end time.
         */
        public Builder end(Double value) {
            this.end = value;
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
         * The pulse frequency.
         */
        public Builder frequency(Double value) {
            this.frequency = value;
            return this;
        }

        /**
         * The stagger index.
         */
        public Builder index(Integer value) {
            this.index = value;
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
         * The maximum randomization value (number or vec3 array depending on op).
         */
        public Builder max(Object value) {
            this.max = value;
            return this;
        }

        /**
         * The minimum randomization value (number or vec3 array depending on op).
         */
        public Builder min(Object value) {
            this.min = value;
            return this;
        }

        /**
         * The flatten mode (`mean`, `first`, `last` or `value`).
         */
        public Builder mode(String value) {
            this.mode = value;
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
         * A second channel for mergeKeyframes.
         */
        public Builder other(Object value) {
            this.other = value;
            return this;
        }

        /**
         * The pulse phase.
         */
        public Builder phase(Double value) {
            this.phase = value;
            return this;
        }

        /**
         * Whether repeats ping-pong.
         */
        public Builder pingPong(Boolean value) {
            this.pingPong = value;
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
         * The easing sample count.
         */
        public Builder samples(Integer value) {
            this.samples = value;
            return this;
        }

        /**
         * The deterministic randomization seed.
         */
        public Builder seed(Long value) {
            this.seed = value;
            return this;
        }

        /**
         * The scatter spread.
         */
        public Builder spread(Double value) {
            this.spread = value;
            return this;
        }

        /**
         * The range start time.
         */
        public Builder start(Double value) {
            this.start = value;
            return this;
        }

        /**
         * The time/randomization step.
         */
        public Builder step(Double value) {
            this.step = value;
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
         * The simplification tolerance.
         */
        public Builder tolerance(Double value) {
            this.tolerance = value;
            return this;
        }

        /**
         * The flatten value when `mode` is `value`.
         */
        public Builder value(Double value) {
            this.value = value;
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
        public KeyframeOptions build() {
            return new KeyframeOptions(this);
        }
    }
}
