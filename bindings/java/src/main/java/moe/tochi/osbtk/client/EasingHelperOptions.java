package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingSegmentInput;
import java.util.List;

/**
 * An easing helper's typed input.
 */
public final class EasingHelperOptions {
    /**
     * The `a` value.
     */
    public final Easing a;
    /**
     * The amplification amount.
     */
    public final Double amount;
    /**
     * The `b` value.
     */
    public final Easing b;
    /**
     * The repeat/sample count.
     */
    public final Integer count;
    /**
     * The `easing` value.
     */
    public final Easing easing;
    /**
     * The remap range start.
     */
    public final Double from;
    /**
     * The stagger index.
     */
    public final Integer index;
    /**
     * The `inner` value.
     */
    public final Easing inner;
    /**
     * The `outer` value.
     */
    public final Easing outer;
    /**
     * The piecewise remap segments.
     */
    public final List<EasingSegmentInput> segments;
    /**
     * The stagger step.
     */
    public final Double step;
    /**
     * The normalized time.
     */
    public final Double t;
    /**
     * The remap range end.
     */
    public final Double to;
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

    private EasingHelperOptions(Builder builder) {
        this.a = builder.a;
        this.amount = builder.amount;
        this.b = builder.b;
        this.count = builder.count;
        this.easing = builder.easing;
        this.from = builder.from;
        this.index = builder.index;
        this.inner = builder.inner;
        this.outer = builder.outer;
        this.segments = builder.segments;
        this.step = builder.step;
        this.t = builder.t;
        this.to = builder.to;
        this.x1 = builder.x1;
        this.x2 = builder.x2;
        this.y1 = builder.y1;
        this.y2 = builder.y2;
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
     * Builder for {@link EasingHelperOptions}.
     */
    public static final class Builder {
        private Easing a;
        private Double amount;
        private Easing b;
        private Integer count;
        private Easing easing;
        private Double from;
        private Integer index;
        private Easing inner;
        private Easing outer;
        private List<EasingSegmentInput> segments;
        private Double step;
        private Double t;
        private Double to;
        private Double x1;
        private Double x2;
        private Double y1;
        private Double y2;

        /**
         * The `a` value.
         */
        public Builder a(Easing value) {
            this.a = value;
            return this;
        }

        /**
         * The amplification amount.
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * The `b` value.
         */
        public Builder b(Easing value) {
            this.b = value;
            return this;
        }

        /**
         * The repeat/sample count.
         */
        public Builder count(Integer value) {
            this.count = value;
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
         * The remap range start.
         */
        public Builder from(Double value) {
            this.from = value;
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
         * The `inner` value.
         */
        public Builder inner(Easing value) {
            this.inner = value;
            return this;
        }

        /**
         * The `outer` value.
         */
        public Builder outer(Easing value) {
            this.outer = value;
            return this;
        }

        /**
         * The piecewise remap segments.
         */
        public Builder segments(List<EasingSegmentInput> value) {
            this.segments = value;
            return this;
        }

        /**
         * The stagger step.
         */
        public Builder step(Double value) {
            this.step = value;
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
         * The remap range end.
         */
        public Builder to(Double value) {
            this.to = value;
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
        public EasingHelperOptions build() {
            return new EasingHelperOptions(this);
        }
    }
}
