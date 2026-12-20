package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.EasingSegment;
import java.util.List;
import java.util.Map;

/**
 * Evaluate a piecewise easing remap defined by segments.
 */
public final class EasingRemapEasingOptions {
    /**
     * The piecewise remap segments.
     */
    public final List<EasingSegment> segments;
    /**
     * The normalized time.
     */
    public final Double t;

    private EasingRemapEasingOptions(Builder builder) {
        this.segments = builder.segments;
        this.t = builder.t;
    }

    /**
     * Creates options for `EasingRemapEasingOptions` with positional values.
     */
    public EasingRemapEasingOptions(List<EasingSegment> segments, Double t) {
        java.util.Objects.requireNonNull(segments, "segments");
        java.util.Objects.requireNonNull(t, "t");
        this.segments = segments;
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
     * Builder for {@link EasingRemapEasingOptions}.
     */
    public static final class Builder {
        private List<EasingSegment> segments;
        private Double t;

        /**
         * The piecewise remap segments.
         */
        public Builder segments(List<EasingSegment> value) {
            this.segments = value;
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
         * Builds the options.
         *
         * @return the built options
         */
        public EasingRemapEasingOptions build() {
            java.util.Objects.requireNonNull(segments, "segments");
            java.util.Objects.requireNonNull(t, "t");
            return new EasingRemapEasingOptions(this);
        }
    }
}
