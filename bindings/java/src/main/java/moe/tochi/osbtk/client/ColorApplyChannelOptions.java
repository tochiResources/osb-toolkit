package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.Color4;
import java.util.List;

/**
 * Apply a named color operation to every keyframe in a color channel.
 */
public final class ColorApplyChannelOptions {
    /**
     * The target alpha.
     */
    public final Double alpha;
    /**
     * The operation amount.
     */
    public final Double amount;
    /**
     * The color keyframe channel.
     */
    public final Channel2d channel;
    /**
     * The component index.
     */
    public final Integer component;
    /**
     * The hue rotation in degrees.
     */
    public final Double degrees;
    /**
     * The named color operation.
     */
    public final String op;
    /**
     * The second color for `mix`.
     */
    public final Color4 other;
    /**
     * The color space.
     */
    public final String space;
    /**
     * The numeric component operand applied to each channel keyframe.
     */
    public final Double value;
    /**
     * The mixing weight.
     */
    public final Double weight;

    private ColorApplyChannelOptions(Builder builder) {
        this.alpha = builder.alpha;
        this.amount = builder.amount;
        this.channel = builder.channel;
        this.component = builder.component;
        this.degrees = builder.degrees;
        this.op = builder.op;
        this.other = builder.other;
        this.space = builder.space;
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
     * Builder for {@link ColorApplyChannelOptions}.
     */
    public static final class Builder {
        private Double alpha;
        private Double amount;
        private Channel2d channel;
        private Integer component;
        private Double degrees;
        private String op;
        private Color4 other;
        private String space;
        private Double value;
        private Double weight;

        /**
         * The target alpha.
         */
        public Builder alpha(Double value) {
            this.alpha = value;
            return this;
        }

        /**
         * The operation amount.
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * The color keyframe channel.
         */
        public Builder channel(Channel2d value) {
            this.channel = value;
            return this;
        }

        /**
         * The component index.
         */
        public Builder component(Integer value) {
            this.component = value;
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
         * The named color operation.
         */
        public Builder op(String value) {
            this.op = value;
            return this;
        }

        /**
         * The second color for `mix`.
         */
        public Builder other(Color4 value) {
            this.other = value;
            return this;
        }

        /**
         * The color space.
         */
        public Builder space(String value) {
            this.space = value;
            return this;
        }

        /**
         * The numeric component operand applied to each channel keyframe.
         */
        public Builder value(Double value) {
            this.value = value;
            return this;
        }

        /**
         * The mixing weight.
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
        public ColorApplyChannelOptions build() {
            java.util.Objects.requireNonNull(channel, "channel");
            java.util.Objects.requireNonNull(op, "op");
            return new ColorApplyChannelOptions(this);
        }
    }
}
