package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Leave Color` Color Correction effect.
 */
public final class CreateLeaveColorOptions {
    /**
     * Amount to Decolor [range 0..100].
     */
    public final Double amount;
    /**
     * Color To Leave.
     */
    public final Color4 color;
    /**
     * Edge Softness [range 0..100].
     */
    public final Double edgeSoftness;
    /**
     * Match Colors (0: Using RGB, 1: Using Hue).
     */
    public final Long matchColors;
    /**
     * Tolerance [range 0..100].
     */
    public final Double tolerance;

    private CreateLeaveColorOptions(Builder builder) {
        this.amount = builder.amount;
        this.color = builder.color;
        this.edgeSoftness = builder.edgeSoftness;
        this.matchColors = builder.matchColors;
        this.tolerance = builder.tolerance;
    }

    /**
     * Creates options for `CreateLeaveColorOptions` with positional values.
     */
    public CreateLeaveColorOptions() {
        this.amount = null;
        this.color = null;
        this.edgeSoftness = null;
        this.matchColors = null;
        this.tolerance = null;
    }

    /**
     * Creates options for `CreateLeaveColorOptions` with positional values.
     */
    public CreateLeaveColorOptions(Double amount) {
        this.amount = amount;
        this.color = null;
        this.edgeSoftness = null;
        this.matchColors = null;
        this.tolerance = null;
    }

    /**
     * Creates options for `CreateLeaveColorOptions` with positional values.
     */
    public CreateLeaveColorOptions(Double amount, Color4 color) {
        this.amount = amount;
        this.color = color;
        this.edgeSoftness = null;
        this.matchColors = null;
        this.tolerance = null;
    }

    /**
     * Creates options for `CreateLeaveColorOptions` with positional values.
     */
    public CreateLeaveColorOptions(Double amount, Color4 color, Double tolerance) {
        this.amount = amount;
        this.color = color;
        this.edgeSoftness = null;
        this.matchColors = null;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `CreateLeaveColorOptions` with positional values.
     */
    public CreateLeaveColorOptions(Double amount, Color4 color, Double tolerance, Double edgeSoftness) {
        this.amount = amount;
        this.color = color;
        this.edgeSoftness = edgeSoftness;
        this.matchColors = null;
        this.tolerance = tolerance;
    }

    /**
     * Creates options for `CreateLeaveColorOptions` with positional values.
     */
    public CreateLeaveColorOptions(Double amount, Color4 color, Double tolerance, Double edgeSoftness, Long matchColors) {
        this.amount = amount;
        this.color = color;
        this.edgeSoftness = edgeSoftness;
        this.matchColors = matchColors;
        this.tolerance = tolerance;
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
     * Builder for {@link CreateLeaveColorOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Color4 color;
        private Double edgeSoftness;
        private Long matchColors;
        private Double tolerance;

        /**
         * Amount to Decolor [range 0..100].
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * Color To Leave.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Edge Softness [range 0..100].
         */
        public Builder edgeSoftness(Double value) {
            this.edgeSoftness = value;
            return this;
        }

        /**
         * Match Colors (0: Using RGB, 1: Using Hue).
         */
        public Builder matchColors(Long value) {
            this.matchColors = value;
            return this;
        }

        /**
         * Tolerance [range 0..100].
         */
        public Builder tolerance(Double value) {
            this.tolerance = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLeaveColorOptions build() {
            return new CreateLeaveColorOptions(this);
        }
    }
}
