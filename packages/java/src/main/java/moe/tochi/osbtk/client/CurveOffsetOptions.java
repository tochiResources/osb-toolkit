package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CurveSpec;
import java.util.List;
import java.util.Map;

/**
 * A curve offset request.
 */
public final class CurveOffsetOptions {
    /**
     * The curve.
     */
    public final CurveSpec curve;
    /**
     * The signed offset along the curve's local normal.
     */
    public final Double distance;

    private CurveOffsetOptions(Builder builder) {
        this.curve = builder.curve;
        this.distance = builder.distance;
    }

    /**
     * Creates options for `CurveOffsetOptions` with positional values.
     */
    public CurveOffsetOptions(CurveSpec curve, Double distance) {
        java.util.Objects.requireNonNull(curve, "curve");
        java.util.Objects.requireNonNull(distance, "distance");
        this.curve = curve;
        this.distance = distance;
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
     * Builder for {@link CurveOffsetOptions}.
     */
    public static final class Builder {
        private CurveSpec curve;
        private Double distance;

        /**
         * The curve.
         */
        public Builder curve(CurveSpec value) {
            this.curve = value;
            return this;
        }

        /**
         * The signed offset along the curve's local normal.
         */
        public Builder distance(Double value) {
            this.distance = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CurveOffsetOptions build() {
            java.util.Objects.requireNonNull(curve, "curve");
            java.util.Objects.requireNonNull(distance, "distance");
            return new CurveOffsetOptions(this);
        }
    }
}
