package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Evaluate a cubic-bezier easing curve at normalized time t.
 */
public final class EasingBezierValueOptions {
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

    private EasingBezierValueOptions(Builder builder) {
        this.t = builder.t;
        this.x1 = builder.x1;
        this.x2 = builder.x2;
        this.y1 = builder.y1;
        this.y2 = builder.y2;
    }

    /**
     * Creates options for `EasingBezierValueOptions` with positional values.
     */
    public EasingBezierValueOptions(Double x1, Double y1, Double x2, Double y2, Double t) {
        java.util.Objects.requireNonNull(x1, "x1");
        java.util.Objects.requireNonNull(y1, "y1");
        java.util.Objects.requireNonNull(x2, "x2");
        java.util.Objects.requireNonNull(y2, "y2");
        java.util.Objects.requireNonNull(t, "t");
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
     * Builder for {@link EasingBezierValueOptions}.
     */
    public static final class Builder {
        private Double t;
        private Double x1;
        private Double x2;
        private Double y1;
        private Double y2;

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
        public EasingBezierValueOptions build() {
            java.util.Objects.requireNonNull(t, "t");
            java.util.Objects.requireNonNull(x1, "x1");
            java.util.Objects.requireNonNull(x2, "x2");
            java.util.Objects.requireNonNull(y1, "y1");
            java.util.Objects.requireNonNull(y2, "y2");
            return new EasingBezierValueOptions(this);
        }
    }
}
