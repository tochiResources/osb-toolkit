package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import java.util.List;
import java.util.Map;

/**
 * Return an anchor origin's offset vector for an image size.
 */
public final class OriginGetOriginVectorOptions {
    /**
     * The image height.
     */
    public final Double height;
    /**
     * The anchor origin.
     */
    public final OsbOrigin origin;
    /**
     * The image width.
     */
    public final Double width;

    private OriginGetOriginVectorOptions(Builder builder) {
        this.height = builder.height;
        this.origin = builder.origin;
        this.width = builder.width;
    }

    /**
     * Creates options for `OriginGetOriginVectorOptions` with positional values.
     */
    public OriginGetOriginVectorOptions(Double height, OsbOrigin origin, Double width) {
        java.util.Objects.requireNonNull(height, "height");
        java.util.Objects.requireNonNull(origin, "origin");
        java.util.Objects.requireNonNull(width, "width");
        this.height = height;
        this.origin = origin;
        this.width = width;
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
     * Builder for {@link OriginGetOriginVectorOptions}.
     */
    public static final class Builder {
        private Double height;
        private OsbOrigin origin;
        private Double width;

        /**
         * The image height.
         */
        public Builder height(Double value) {
            this.height = value;
            return this;
        }

        /**
         * The anchor origin.
         */
        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        /**
         * The image width.
         */
        public Builder width(Double value) {
            this.width = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public OriginGetOriginVectorOptions build() {
            java.util.Objects.requireNonNull(height, "height");
            java.util.Objects.requireNonNull(origin, "origin");
            java.util.Objects.requireNonNull(width, "width");
            return new OriginGetOriginVectorOptions(this);
        }
    }
}
