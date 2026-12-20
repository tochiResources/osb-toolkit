package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CurveSpec;
import java.util.List;
import java.util.Map;

/**
 * A curve query at a parametric or arc-length position.
 */
public final class CurvePointOptions {
    /**
     * Sample by arc length instead of the raw parameter (default `false`).
     */
    public final Boolean byArcLength;
    /**
     * The curve.
     */
    public final CurveSpec curve;
    /**
     * The position in `0.0..=1.0`.
     */
    public final Double t;

    private CurvePointOptions(Builder builder) {
        this.byArcLength = builder.byArcLength;
        this.curve = builder.curve;
        this.t = builder.t;
    }

    /**
     * Creates options for `CurvePointOptions` with positional values.
     */
    public CurvePointOptions(CurveSpec curve, Double t) {
        java.util.Objects.requireNonNull(curve, "curve");
        java.util.Objects.requireNonNull(t, "t");
        this.byArcLength = null;
        this.curve = curve;
        this.t = t;
    }

    /**
     * Creates options for `CurvePointOptions` with positional values.
     */
    public CurvePointOptions(CurveSpec curve, Double t, Boolean byArcLength) {
        java.util.Objects.requireNonNull(curve, "curve");
        java.util.Objects.requireNonNull(t, "t");
        this.byArcLength = byArcLength;
        this.curve = curve;
        this.t = t;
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
     * Builder for {@link CurvePointOptions}.
     */
    public static final class Builder {
        private Boolean byArcLength;
        private CurveSpec curve;
        private Double t;

        /**
         * Sample by arc length instead of the raw parameter (default `false`).
         */
        public Builder byArcLength(Boolean value) {
            this.byArcLength = value;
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
         * The position in `0.0..=1.0`.
         */
        public Builder t(Double value) {
            this.t = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CurvePointOptions build() {
            java.util.Objects.requireNonNull(curve, "curve");
            java.util.Objects.requireNonNull(t, "t");
            return new CurvePointOptions(this);
        }
    }
}
