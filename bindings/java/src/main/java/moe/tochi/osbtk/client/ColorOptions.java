package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ColorStopInput;
import java.util.List;

/**
 * A color helper's typed input.
 */
public final class ColorOptions {
    /**
     * The target alpha.
     */
    public final Double alpha;
    /**
     * The operation amount/weight.
     */
    public final Double amount;
    /**
     * A color keyframe channel.
     */
    public final Object channel;
    /**
     * The `color` value.
     */
    public final Color4 color;
    /**
     * The component index for setComponent.
     */
    public final Integer component;
    /**
     * The gradient channel sample count.
     */
    public final Integer count;
    /**
     * The hue rotation in degrees.
     */
    public final Double degrees;
    /**
     * A vec4 delta for offset/offsetChannel/randomize.
     */
    public final Object delta;
    /**
     * The gradient channel range end.
     */
    public final Double end;
    /**
     * A vec4 factor for scale/scaleChannel.
     */
    public final Object factor;
    /**
     * The maximum vec4 for randomize.
     */
    public final Object max;
    /**
     * The minimum vec4 for randomize.
     */
    public final Object min;
    /**
     * The named color operation for `apply`/`applyChannel`.
     */
    public final String op;
    /**
     * The `other` value.
     */
    public final Color4 other;
    /**
     * Whether gradients repeat.
     */
    public final Boolean repeat;
    /**
     * The randomization seed.
     */
    public final Long seed;
    /**
     * The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     */
    public final String space;
    /**
     * The gradient channel range start.
     */
    public final Double start;
    /**
     * Gradient stops.
     */
    public final List<ColorStopInput> stops;
    /**
     * The gradient sample time.
     */
    public final Double t;
    /**
     * A numeric value (setComponent/fromSpace vector).
     */
    public final Object value;
    /**
     * The mixing/tint weight.
     */
    public final Double weight;

    private ColorOptions(Builder builder) {
        this.alpha = builder.alpha;
        this.amount = builder.amount;
        this.channel = builder.channel;
        this.color = builder.color;
        this.component = builder.component;
        this.count = builder.count;
        this.degrees = builder.degrees;
        this.delta = builder.delta;
        this.end = builder.end;
        this.factor = builder.factor;
        this.max = builder.max;
        this.min = builder.min;
        this.op = builder.op;
        this.other = builder.other;
        this.repeat = builder.repeat;
        this.seed = builder.seed;
        this.space = builder.space;
        this.start = builder.start;
        this.stops = builder.stops;
        this.t = builder.t;
        this.value = builder.value;
        this.weight = builder.weight;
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
     * Builder for {@link ColorOptions}.
     */
    public static final class Builder {
        private Double alpha;
        private Double amount;
        private Object channel;
        private Color4 color;
        private Integer component;
        private Integer count;
        private Double degrees;
        private Object delta;
        private Double end;
        private Object factor;
        private Object max;
        private Object min;
        private String op;
        private Color4 other;
        private Boolean repeat;
        private Long seed;
        private String space;
        private Double start;
        private List<ColorStopInput> stops;
        private Double t;
        private Object value;
        private Double weight;

        /**
         * The target alpha.
         */
        public Builder alpha(Double value) {
            this.alpha = value;
            return this;
        }

        /**
         * The operation amount/weight.
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * A color keyframe channel.
         */
        public Builder channel(Object value) {
            this.channel = value;
            return this;
        }

        /**
         * The `color` value.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * The component index for setComponent.
         */
        public Builder component(Integer value) {
            this.component = value;
            return this;
        }

        /**
         * The gradient channel sample count.
         */
        public Builder count(Integer value) {
            this.count = value;
            return this;
        }

        /**
         * The hue rotation in degrees.
         */
        public Builder degrees(Double value) {
            this.degrees = value;
            return this;
        }

        /**
         * A vec4 delta for offset/offsetChannel/randomize.
         */
        public Builder delta(Object value) {
            this.delta = value;
            return this;
        }

        /**
         * The gradient channel range end.
         */
        public Builder end(Double value) {
            this.end = value;
            return this;
        }

        /**
         * A vec4 factor for scale/scaleChannel.
         */
        public Builder factor(Object value) {
            this.factor = value;
            return this;
        }

        /**
         * The maximum vec4 for randomize.
         */
        public Builder max(Object value) {
            this.max = value;
            return this;
        }

        /**
         * The minimum vec4 for randomize.
         */
        public Builder min(Object value) {
            this.min = value;
            return this;
        }

        /**
         * The named color operation for `apply`/`applyChannel`.
         */
        public Builder op(String value) {
            this.op = value;
            return this;
        }

        /**
         * The `other` value.
         */
        public Builder other(Color4 value) {
            this.other = value;
            return this;
        }

        /**
         * Whether gradients repeat.
         */
        public Builder repeat(Boolean value) {
            this.repeat = value;
            return this;
        }

        /**
         * The randomization seed.
         */
        public Builder seed(Long value) {
            this.seed = value;
            return this;
        }

        /**
         * The color space (`rgb`, `hsl`, `hsv`, `oklab`).
         */
        public Builder space(String value) {
            this.space = value;
            return this;
        }

        /**
         * The gradient channel range start.
         */
        public Builder start(Double value) {
            this.start = value;
            return this;
        }

        /**
         * Gradient stops.
         */
        public Builder stops(List<ColorStopInput> value) {
            this.stops = value;
            return this;
        }

        /**
         * The gradient sample time.
         */
        public Builder t(Double value) {
            this.t = value;
            return this;
        }

        /**
         * A numeric value (setComponent/fromSpace vector).
         */
        public Builder value(Object value) {
            this.value = value;
            return this;
        }

        /**
         * The mixing/tint weight.
         */
        public Builder weight(Double value) {
            this.weight = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ColorOptions build() {
            return new ColorOptions(this);
        }
    }
}
