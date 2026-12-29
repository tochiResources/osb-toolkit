package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Whether a rotated sprite's bounding box intersects the widescreen
 * storyboard area.
 */
public final class InScreenBoundsOptions {
    /**
     * The anchor offset (from `GetOriginVector`).
     */
    public final Vector2 origin;
    /**
     * The sprite centre position.
     */
    public final Vector2 position;
    /**
     * The rotation in radians.
     */
    public final Double rotation;
    /**
     * The sprite size.
     */
    public final Vector2 size;

    private InScreenBoundsOptions(Builder builder) {
        this.origin = builder.origin;
        this.position = builder.position;
        this.rotation = builder.rotation;
        this.size = builder.size;
    }

    /**
     * Creates options for `InScreenBoundsOptions` with positional values.
     */
    public InScreenBoundsOptions(Vector2 position, Vector2 size, Double rotation, Vector2 origin) {
        java.util.Objects.requireNonNull(position, "position");
        java.util.Objects.requireNonNull(size, "size");
        java.util.Objects.requireNonNull(rotation, "rotation");
        java.util.Objects.requireNonNull(origin, "origin");
        this.origin = origin;
        this.position = position;
        this.rotation = rotation;
        this.size = size;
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
     * Builder for {@link InScreenBoundsOptions}.
     */
    public static final class Builder {
        private Vector2 origin;
        private Vector2 position;
        private Double rotation;
        private Vector2 size;

        /**
         * The anchor offset (from `GetOriginVector`).
         */
        public Builder origin(Vector2 value) {
            this.origin = value;
            return this;
        }

        /**
         * The sprite centre position.
         */
        public Builder position(Vector2 value) {
            this.position = value;
            return this;
        }

        /**
         * The rotation in radians.
         */
        public Builder rotation(Double value) {
            this.rotation = value;
            return this;
        }

        /**
         * The sprite size.
         */
        public Builder size(Vector2 value) {
            this.size = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public InScreenBoundsOptions build() {
            java.util.Objects.requireNonNull(origin, "origin");
            java.util.Objects.requireNonNull(position, "position");
            java.util.Objects.requireNonNull(rotation, "rotation");
            java.util.Objects.requireNonNull(size, "size");
            return new InScreenBoundsOptions(this);
        }
    }
}
