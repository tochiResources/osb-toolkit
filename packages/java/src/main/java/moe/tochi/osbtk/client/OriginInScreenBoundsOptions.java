package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Check whether a rotated sprite's bounds intersect the screen.
 */
public final class OriginInScreenBoundsOptions {
    /**
     * The resolved origin offset.
     */
    public final Vector2 origin;
    /**
     * The sprite centre.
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

    private OriginInScreenBoundsOptions(Builder builder) {
        this.origin = builder.origin;
        this.position = builder.position;
        this.rotation = builder.rotation;
        this.size = builder.size;
    }

    /**
     * Creates options for `OriginInScreenBoundsOptions` with positional values.
     */
    public OriginInScreenBoundsOptions(Vector2 origin, Vector2 position, Double rotation, Vector2 size) {
        java.util.Objects.requireNonNull(origin, "origin");
        java.util.Objects.requireNonNull(position, "position");
        java.util.Objects.requireNonNull(rotation, "rotation");
        java.util.Objects.requireNonNull(size, "size");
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
     * Builder for {@link OriginInScreenBoundsOptions}.
     */
    public static final class Builder {
        private Vector2 origin;
        private Vector2 position;
        private Double rotation;
        private Vector2 size;

        /**
         * The resolved origin offset.
         */
        public Builder origin(Vector2 value) {
            this.origin = value;
            return this;
        }

        /**
         * The sprite centre.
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
        public OriginInScreenBoundsOptions build() {
            java.util.Objects.requireNonNull(origin, "origin");
            java.util.Objects.requireNonNull(position, "position");
            java.util.Objects.requireNonNull(rotation, "rotation");
            java.util.Objects.requireNonNull(size, "size");
            return new OriginInScreenBoundsOptions(this);
        }
    }
}
