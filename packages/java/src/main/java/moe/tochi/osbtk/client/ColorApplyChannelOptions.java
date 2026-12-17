package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ColorApplyOp;
import moe.tochi.osbtk.model.ColorSpace;
import java.util.List;
import java.util.Map;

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
    public final ColorApplyOp op;
    /**
     * The second color for `mix`.
     */
    public final Color4 other;
    /**
     * The color space.
     */
    public final ColorSpace space;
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
     * Creates options for `ColorApplyChannelOptions` with positional values.
     */
    public ColorApplyChannelOptions(Channel2d channel, ColorApplyOp op) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = null;
        this.amount = null;
        this.channel = channel;
        this.component = null;
        this.degrees = null;
        this.op = op;
        this.other = null;
        this.space = null;
        this.value = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyChannelOptions` with positional values.
     */
    public ColorApplyChannelOptions(Channel2d channel, ColorApplyOp op, Double alpha) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = null;
        this.channel = channel;
        this.component = null;
        this.degrees = null;
        this.op = op;
        this.other = null;
        this.space = null;
        this.value = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyChannelOptions` with positional values.
     */
    public ColorApplyChannelOptions(Channel2d channel, ColorApplyOp op, Double alpha, Double amount) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = amount;
        this.channel = channel;
        this.component = null;
        this.degrees = null;
        this.op = op;
        this.other = null;
        this.space = null;
        this.value = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyChannelOptions` with positional values.
     */
    public ColorApplyChannelOptions(Channel2d channel, ColorApplyOp op, Double alpha, Double amount, Integer component) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = amount;
        this.channel = channel;
        this.component = component;
        this.degrees = null;
        this.op = op;
        this.other = null;
        this.space = null;
        this.value = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyChannelOptions` with positional values.
     */
    public ColorApplyChannelOptions(Channel2d channel, ColorApplyOp op, Double alpha, Double amount, Integer component, Double degrees) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = amount;
        this.channel = channel;
        this.component = component;
        this.degrees = degrees;
        this.op = op;
        this.other = null;
        this.space = null;
        this.value = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyChannelOptions` with positional values.
     */
    public ColorApplyChannelOptions(Channel2d channel, ColorApplyOp op, Double alpha, Double amount, Integer component, Double degrees, Color4 other) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = amount;
        this.channel = channel;
        this.component = component;
        this.degrees = degrees;
        this.op = op;
        this.other = other;
        this.space = null;
        this.value = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyChannelOptions` with positional values.
     */
    public ColorApplyChannelOptions(Channel2d channel, ColorApplyOp op, Double alpha, Double amount, Integer component, Double degrees, Color4 other, ColorSpace space) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = amount;
        this.channel = channel;
        this.component = component;
        this.degrees = degrees;
        this.op = op;
        this.other = other;
        this.space = space;
        this.value = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyChannelOptions` with positional values.
     */
    public ColorApplyChannelOptions(Channel2d channel, ColorApplyOp op, Double alpha, Double amount, Integer component, Double degrees, Color4 other, ColorSpace space, Double value) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = amount;
        this.channel = channel;
        this.component = component;
        this.degrees = degrees;
        this.op = op;
        this.other = other;
        this.space = space;
        this.value = value;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyChannelOptions` with positional values.
     */
    public ColorApplyChannelOptions(Channel2d channel, ColorApplyOp op, Double alpha, Double amount, Integer component, Double degrees, Color4 other, ColorSpace space, Double value, Double weight) {
        java.util.Objects.requireNonNull(channel, "channel");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = amount;
        this.channel = channel;
        this.component = component;
        this.degrees = degrees;
        this.op = op;
        this.other = other;
        this.space = space;
        this.value = value;
        this.weight = weight;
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
        private ColorApplyOp op;
        private Color4 other;
        private ColorSpace space;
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
        public Builder op(ColorApplyOp value) {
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
        public Builder space(ColorSpace value) {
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
