package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CurveSpec;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * A curve hit-test request.
 */
public final class CurveDistanceOptions {
    /**
     * The curve.
     */
    public final CurveSpec curve;
    /**
     * The query point.
     */
    public final Vector2 point;

    private CurveDistanceOptions(Builder builder) {
        this.curve = builder.curve;
        this.point = builder.point;
    }

    /**
     * Creates options for `CurveDistanceOptions` with positional values.
     */
    public CurveDistanceOptions(CurveSpec curve, Vector2 point) {
        java.util.Objects.requireNonNull(curve, "curve");
        java.util.Objects.requireNonNull(point, "point");
        this.curve = curve;
        this.point = point;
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
     * Builder for {@link CurveDistanceOptions}.
     */
    public static final class Builder {
        private CurveSpec curve;
        private Vector2 point;

        /**
         * The curve.
         */
        public Builder curve(CurveSpec value) {
            this.curve = value;
            return this;
        }

        /**
         * The query point.
         */
        public Builder point(Vector2 value) {
            this.point = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CurveDistanceOptions build() {
            java.util.Objects.requireNonNull(curve, "curve");
            java.util.Objects.requireNonNull(point, "point");
            return new CurveDistanceOptions(this);
        }
    }
}
