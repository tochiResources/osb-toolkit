package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CurveSpec;
import java.util.List;
import java.util.Map;

/**
 * A curve query.
 */
public final class CurveOptions {
    /**
     * The curve.
     */
    public final CurveSpec curve;

    private CurveOptions(Builder builder) {
        this.curve = builder.curve;
    }

    /**
     * Creates options for `CurveOptions` with positional values.
     */
    public CurveOptions(CurveSpec curve) {
        java.util.Objects.requireNonNull(curve, "curve");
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
     * Builder for {@link CurveOptions}.
     */
    public static final class Builder {
        private CurveSpec curve;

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
        public CurveOptions build() {
            java.util.Objects.requireNonNull(curve, "curve");
            return new CurveOptions(this);
        }
    }
}
