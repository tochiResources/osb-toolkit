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
     * The anchor offset (2D or 3D) in texture pixels.
     */
    public final Vector3 anchor;
    /**
     * The image height.
     */
    public final Double height;
    /**
     * The anchor origin enum.
     */
    public final OsbOrigin origin;
    /**
     * The resolved origin vector for inScreenBounds.
     */
    public final Vector2 originOffset;
    /**
     * The sprite centre for inScreenBounds.
     */
    public final Vector2 position;
    /**
     * The rotation in radians for inScreenBounds.
     */
    public final Double rotation;
    /**
     * The sprite size for inScreenBounds.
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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Vector3 anchor;
        private Double height;
        private OsbOrigin origin;
        private Vector2 originOffset;
        private Vector2 position;
        private Double rotation;
        private Vector2 size;
        private Double width;

        public Builder anchor(Vector3 value) {
            this.anchor = value;
            return this;
        }

        public Builder height(Double value) {
            this.height = value;
            return this;
        }

        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        public Builder originOffset(Vector2 value) {
            this.originOffset = value;
            return this;
        }

        public Builder position(Vector2 value) {
            this.position = value;
            return this;
        }

        public Builder rotation(Double value) {
            this.rotation = value;
            return this;
        }

        public Builder size(Vector2 value) {
            this.size = value;
            return this;
        }

        public Builder width(Double value) {
            this.width = value;
            return this;
        }

        public OriginHelperOptions build() {
            return new OriginHelperOptions(this);
        }
    }
}
