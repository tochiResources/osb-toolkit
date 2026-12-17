package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Resolve a 2D anchor point relative to an image size and origin.
 */
public final class OriginResolveAnchorOptions {
    /**
     * The anchor offset in texture pixels.
     */
    public final Vector2 anchor;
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

    private OriginResolveAnchorOptions(Builder builder) {
        this.anchor = builder.anchor;
        this.height = builder.height;
        this.origin = builder.origin;
        this.width = builder.width;
    }

    /**
     * Creates options for `OriginResolveAnchorOptions` with positional values.
     */
    public OriginResolveAnchorOptions(Vector2 anchor, Double height, OsbOrigin origin, Double width) {
        java.util.Objects.requireNonNull(anchor, "anchor");
        java.util.Objects.requireNonNull(height, "height");
        java.util.Objects.requireNonNull(origin, "origin");
        java.util.Objects.requireNonNull(width, "width");
        this.anchor = anchor;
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
     * Builder for {@link OriginResolveAnchorOptions}.
     */
    public static final class Builder {
        private Vector2 anchor;
        private Double height;
        private OsbOrigin origin;
        private Double width;

        /**
         * The anchor offset in texture pixels.
         */
        public Builder anchor(Vector2 value) {
            this.anchor = value;
            return this;
        }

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
        public OriginResolveAnchorOptions build() {
            java.util.Objects.requireNonNull(anchor, "anchor");
            java.util.Objects.requireNonNull(height, "height");
            java.util.Objects.requireNonNull(origin, "origin");
            java.util.Objects.requireNonNull(width, "width");
            return new OriginResolveAnchorOptions(this);
        }
    }
}
