package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import java.util.List;
import java.util.Map;

/**
 * The anchor offset for an origin.
 */
public final class GetOriginVectorOptions {
    /**
     * The sprite height.
     */
    public final Double height;
    /**
     * The sprite anchor origin.
     */
    public final OsbOrigin origin;
    /**
     * The sprite width.
     */
    public final Double width;

    private GetOriginVectorOptions(Builder builder) {
        this.height = builder.height;
        this.origin = builder.origin;
        this.width = builder.width;
    }

    /**
     * Creates options for `GetOriginVectorOptions` with positional values.
     */
    public GetOriginVectorOptions(OsbOrigin origin, Double width, Double height) {
        java.util.Objects.requireNonNull(origin, "origin");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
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
     * Builder for {@link GetOriginVectorOptions}.
     */
    public static final class Builder {
        private Double height;
        private OsbOrigin origin;
        private Double width;

        /**
         * The sprite height.
         */
        public Builder height(Double value) {
            this.height = value;
            return this;
        }

        /**
         * The sprite anchor origin.
         */
        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        /**
         * The sprite width.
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
        public GetOriginVectorOptions build() {
            java.util.Objects.requireNonNull(height, "height");
            java.util.Objects.requireNonNull(origin, "origin");
            java.util.Objects.requireNonNull(width, "width");
            return new GetOriginVectorOptions(this);
        }
    }
}
