package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import java.util.List;

/**
 * Move a segment to another osu! layer (`ChangePosition`).
 */
public final class SegmentChangePositionOptions {
    /**
     * The destination osu! layer.
     */
    public final OsbLayer osbLayer;

    private SegmentChangePositionOptions(Builder builder) {
        this.osbLayer = builder.osbLayer;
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
     * Builder for {@link SegmentChangePositionOptions}.
     */
    public static final class Builder {
        private OsbLayer osbLayer;

        /**
         * The destination osu! layer.
         */
        public Builder osbLayer(OsbLayer value) {
            this.osbLayer = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SegmentChangePositionOptions build() {
            java.util.Objects.requireNonNull(osbLayer, "osbLayer");
            return new SegmentChangePositionOptions(this);
        }
    }
}
