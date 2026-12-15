package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector3;
import java.util.List;

/**
 * An origin helper's typed input.
 */
public final class OriginHelperOptions {
    /**
     * The `anchor` value.
     */
    public final Vector3 anchor;
    /**
     * The image height.
     */
    public final Double height;
    /**
     * The `origin` value.
     */
    public final OsbOrigin origin;
    /**
     * The `originOffset` value.
     */
    public final Vector2 originOffset;
    /**
     * The `position` value.
     */
    public final Vector2 position;
    /**
     * The rotation in radians for inScreenBounds.
     */
    public final Double rotation;
    /**
     * The `size` value.
     */
    public final Vector2 size;
    /**
     * The image width.
     */
    public final Double width;

    private OriginHelperOptions(Builder builder) {
        this.anchor = builder.anchor;
        this.height = builder.height;
        this.origin = builder.origin;
        this.originOffset = builder.originOffset;
        this.position = builder.position;
        this.rotation = builder.rotation;
        this.size = builder.size;
        this.width = builder.width;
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
     * Builder for {@link OriginHelperOptions}.
     */
    public static final class Builder {
        private Vector3 anchor;
        private Double height;
        private OsbOrigin origin;
        private Vector2 originOffset;
        private Vector2 position;
        private Double rotation;
        private Vector2 size;
        private Double width;

        /**
         * The `anchor` value.
         */
        public Builder anchor(Vector3 value) {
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
         * The `origin` value.
         */
        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        /**
         * The `originOffset` value.
         */
        public Builder originOffset(Vector2 value) {
            this.originOffset = value;
            return this;
        }

        /**
         * The `position` value.
         */
        public Builder position(Vector2 value) {
            this.position = value;
            return this;
        }

        /**
         * The rotation in radians for inScreenBounds.
         */
        public Builder rotation(Double value) {
            this.rotation = value;
            return this;
        }

        /**
         * The `size` value.
         */
        public Builder size(Vector2 value) {
            this.size = value;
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
        public OriginHelperOptions build() {
            return new OriginHelperOptions(this);
        }
    }
}
