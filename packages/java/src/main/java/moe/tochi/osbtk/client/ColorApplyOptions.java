package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ColorApplyOp;
import moe.tochi.osbtk.model.ColorSpace;
import java.util.List;
import java.util.Map;

/**
 * Apply a named color operation to a single color.
 */
public final class ColorApplyOptions {
    /**
     * The target alpha.
     */
    public final Double alpha;
    /**
     * The operation amount.
     */
    public final Double amount;
    /**
     * The input color.
     */
    public final Color4 color;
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
     * The numeric component operand for the color operation.
     */
    public final Double value;
    /**
     * The mixing weight.
     */
    public final Double weight;

    private ColorApplyOptions(Builder builder) {
        this.alpha = builder.alpha;
        this.amount = builder.amount;
        this.color = builder.color;
        this.component = builder.component;
        this.degrees = builder.degrees;
        this.op = builder.op;
        this.other = builder.other;
        this.space = builder.space;
        this.value = builder.value;
        this.weight = builder.weight;
    }

    /**
     * Creates options for `ColorApplyOptions` with positional values.
     */
    public ColorApplyOptions(Color4 color, ColorApplyOp op) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = null;
        this.amount = null;
        this.color = color;
        this.component = null;
        this.degrees = null;
        this.op = op;
        this.other = null;
        this.space = null;
        this.value = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyOptions` with positional values.
     */
    public ColorApplyOptions(Color4 color, ColorApplyOp op, Double alpha) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = null;
        this.color = color;
        this.component = null;
        this.degrees = null;
        this.op = op;
        this.other = null;
        this.space = null;
        this.value = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyOptions` with positional values.
     */
    public ColorApplyOptions(Color4 color, ColorApplyOp op, Double alpha, Double amount) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = amount;
        this.color = color;
        this.component = null;
        this.degrees = null;
        this.op = op;
        this.other = null;
        this.space = null;
        this.value = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyOptions` with positional values.
     */
    public ColorApplyOptions(Color4 color, ColorApplyOp op, Double alpha, Double amount, Integer component) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = amount;
        this.color = color;
        this.component = component;
        this.degrees = null;
        this.op = op;
        this.other = null;
        this.space = null;
        this.value = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyOptions` with positional values.
     */
    public ColorApplyOptions(Color4 color, ColorApplyOp op, Double alpha, Double amount, Integer component, Double degrees) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = amount;
        this.color = color;
        this.component = component;
        this.degrees = degrees;
        this.op = op;
        this.other = null;
        this.space = null;
        this.value = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyOptions` with positional values.
     */
    public ColorApplyOptions(Color4 color, ColorApplyOp op, Double alpha, Double amount, Integer component, Double degrees, Color4 other) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = amount;
        this.color = color;
        this.component = component;
        this.degrees = degrees;
        this.op = op;
        this.other = other;
        this.space = null;
        this.value = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyOptions` with positional values.
     */
    public ColorApplyOptions(Color4 color, ColorApplyOp op, Double alpha, Double amount, Integer component, Double degrees, Color4 other, ColorSpace space) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = amount;
        this.color = color;
        this.component = component;
        this.degrees = degrees;
        this.op = op;
        this.other = other;
        this.space = space;
        this.value = null;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyOptions` with positional values.
     */
    public ColorApplyOptions(Color4 color, ColorApplyOp op, Double alpha, Double amount, Integer component, Double degrees, Color4 other, ColorSpace space, Double value) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = amount;
        this.color = color;
        this.component = component;
        this.degrees = degrees;
        this.op = op;
        this.other = other;
        this.space = space;
        this.value = value;
        this.weight = null;
    }

    /**
     * Creates options for `ColorApplyOptions` with positional values.
     */
    public ColorApplyOptions(Color4 color, ColorApplyOp op, Double alpha, Double amount, Integer component, Double degrees, Color4 other, ColorSpace space, Double value, Double weight) {
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(op, "op");
        this.alpha = alpha;
        this.amount = amount;
        this.color = color;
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
     * Builder for {@link ColorApplyOptions}.
     */
    public static final class Builder {
        private Double alpha;
        private Double amount;
        private Color4 color;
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
         * The input color.
         */
        public Builder color(Color4 value) {
            this.color = value;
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
         * The numeric component operand for the color operation.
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
        public ColorApplyOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(op, "op");
            return new ColorApplyOptions(this);
        }
    }
}
