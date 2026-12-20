package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
 */
public final class EasingAmplifyBezierOptions {
    /**
     * The amplification amount (default `2`).
     */
    public final Double amount;
    /**
     * The normalized time.
     */
    public final Double t;
    /**
     * The cubic-bezier x1 control point.
     */
    public final Double x1;
    /**
     * The cubic-bezier x2 control point.
     */
    public final Double x2;
    /**
     * The cubic-bezier y1 control point.
     */
    public final Double y1;
    /**
     * The cubic-bezier y2 control point.
     */
    public final Double y2;

    private EasingAmplifyBezierOptions(Builder builder) {
        this.amount = builder.amount;
        this.t = builder.t;
        this.x1 = builder.x1;
        this.x2 = builder.x2;
        this.y1 = builder.y1;
        this.y2 = builder.y2;
    }

    /**
     * Creates options for `EasingAmplifyBezierOptions` with positional values.
     */
    public EasingAmplifyBezierOptions(Double x1, Double y1, Double x2, Double y2, Double t) {
        java.util.Objects.requireNonNull(x1, "x1");
        java.util.Objects.requireNonNull(y1, "y1");
        java.util.Objects.requireNonNull(x2, "x2");
        java.util.Objects.requireNonNull(y2, "y2");
        java.util.Objects.requireNonNull(t, "t");
        this.amount = null;
        this.t = t;
        this.x1 = x1;
        this.x2 = x2;
        this.y1 = y1;
        this.y2 = y2;
    }

    /**
     * Creates options for `EasingAmplifyBezierOptions` with positional values.
     */
    public EasingAmplifyBezierOptions(Double x1, Double y1, Double x2, Double y2, Double t, Double amount) {
        java.util.Objects.requireNonNull(x1, "x1");
        java.util.Objects.requireNonNull(y1, "y1");
        java.util.Objects.requireNonNull(x2, "x2");
        java.util.Objects.requireNonNull(y2, "y2");
        java.util.Objects.requireNonNull(t, "t");
        this.amount = amount;
        this.t = t;
        this.x1 = x1;
        this.x2 = x2;
        this.y1 = y1;
        this.y2 = y2;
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
     * Builder for {@link EasingAmplifyBezierOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Double t;
        private Double x1;
        private Double x2;
        private Double y1;
        private Double y2;

        /**
         * The amplification amount (default `2`).
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * The normalized time.
         */
        public Builder t(Double value) {
            this.t = value;
            return this;
        }

        /**
         * The cubic-bezier x1 control point.
         */
        public Builder x1(Double value) {
            this.x1 = value;
            return this;
        }

        /**
         * The cubic-bezier x2 control point.
         */
        public Builder x2(Double value) {
            this.x2 = value;
            return this;
        }

        /**
         * The cubic-bezier y1 control point.
         */
        public Builder y1(Double value) {
            this.y1 = value;
            return this;
        }

        /**
         * The cubic-bezier y2 control point.
         */
        public Builder y2(Double value) {
            this.y2 = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public EasingAmplifyBezierOptions build() {
            java.util.Objects.requireNonNull(t, "t");
            java.util.Objects.requireNonNull(x1, "x1");
            java.util.Objects.requireNonNull(x2, "x2");
            java.util.Objects.requireNonNull(y1, "y1");
            java.util.Objects.requireNonNull(y2, "y2");
            return new EasingAmplifyBezierOptions(this);
        }
    }
}
