package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * An instance screen-bounds query.
 */
public final class SpriteBoundsOptions {
    /**
     * A custom storyboard bounds rectangle (defaults to the widescreen area).
     */
    public final Box2 bounds;
    /**
     * An additional origin offset in texture pixels.
     */
    public final Vector2 originOffset;
    /**
     * The sprite's bitmap size in pixels.
     */
    public final Vector2 size;
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private SpriteBoundsOptions(Builder builder) {
        this.bounds = builder.bounds;
        this.originOffset = builder.originOffset;
        this.size = builder.size;
        this.time = builder.time;
    }

    /**
     * Creates options for `SpriteBoundsOptions` with positional values.
     */
    public SpriteBoundsOptions(Double time, Vector2 size) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(size, "size");
        this.bounds = null;
        this.originOffset = null;
        this.size = size;
        this.time = time;
    }

    /**
     * Creates options for `SpriteBoundsOptions` with positional values.
     */
    public SpriteBoundsOptions(Double time, Vector2 size, Box2 bounds) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(size, "size");
        this.bounds = bounds;
        this.originOffset = null;
        this.size = size;
        this.time = time;
    }

    /**
     * Creates options for `SpriteBoundsOptions` with positional values.
     */
    public SpriteBoundsOptions(Double time, Vector2 size, Box2 bounds, Vector2 originOffset) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(size, "size");
        this.bounds = bounds;
        this.originOffset = originOffset;
        this.size = size;
        this.time = time;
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
     * Builder for {@link SpriteBoundsOptions}.
     */
    public static final class Builder {
        private Box2 bounds;
        private Vector2 originOffset;
        private Vector2 size;
        private Double time;

        /**
         * A custom storyboard bounds rectangle (defaults to the widescreen area).
         */
        public Builder bounds(Box2 value) {
            this.bounds = value;
            return this;
        }

        /**
         * An additional origin offset in texture pixels.
         */
        public Builder originOffset(Vector2 value) {
            this.originOffset = value;
            return this;
        }

        /**
         * The sprite's bitmap size in pixels.
         */
        public Builder size(Vector2 value) {
            this.size = value;
            return this;
        }

        /**
         * The sample time in milliseconds.
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SpriteBoundsOptions build() {
            java.util.Objects.requireNonNull(size, "size");
            java.util.Objects.requireNonNull(time, "time");
            return new SpriteBoundsOptions(this);
        }
    }
}
