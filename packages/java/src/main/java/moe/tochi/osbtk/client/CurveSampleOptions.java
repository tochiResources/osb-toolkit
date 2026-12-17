package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CurveSpec;
import java.util.List;
import java.util.Map;

/**
 * A curve sampling request.
 */
public final class CurveSampleOptions {
    /**
     * Sample by arc length instead of the raw parameter (default `false`).
     */
    public final Boolean byArcLength;
    /**
     * The number of points to sample.
     */
    public final Integer count;
    /**
     * The curve.
     */
    public final CurveSpec curve;

    private CurveSampleOptions(Builder builder) {
        this.byArcLength = builder.byArcLength;
        this.count = builder.count;
        this.curve = builder.curve;
    }

    /**
     * Creates options for `CurveSampleOptions` with positional values.
     */
    public CurveSampleOptions(Integer count, CurveSpec curve) {
        java.util.Objects.requireNonNull(count, "count");
        java.util.Objects.requireNonNull(curve, "curve");
        this.byArcLength = null;
        this.count = count;
        this.curve = curve;
    }

    /**
     * Creates options for `CurveSampleOptions` with positional values.
     */
    public CurveSampleOptions(Integer count, CurveSpec curve, Boolean byArcLength) {
        java.util.Objects.requireNonNull(count, "count");
        java.util.Objects.requireNonNull(curve, "curve");
        this.byArcLength = byArcLength;
        this.count = count;
        this.curve = curve;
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
     * Builder for {@link CurveSampleOptions}.
     */
    public static final class Builder {
        private Boolean byArcLength;
        private Integer count;
        private CurveSpec curve;

        /**
         * Sample by arc length instead of the raw parameter (default `false`).
         */
        public Builder byArcLength(Boolean value) {
            this.byArcLength = value;
            return this;
        }

        /**
         * The number of points to sample.
         */
        public Builder count(Integer value) {
            this.count = value;
            return this;
        }

        /**
         * The curve.
         */
        public Builder curve(CurveSpec value) {
            this.curve = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CurveSampleOptions build() {
            java.util.Objects.requireNonNull(count, "count");
            java.util.Objects.requireNonNull(curve, "curve");
            return new CurveSampleOptions(this);
        }
    }
}
