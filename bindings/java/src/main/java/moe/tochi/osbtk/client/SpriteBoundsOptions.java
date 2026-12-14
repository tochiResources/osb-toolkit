package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;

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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Box2 bounds;
        private Vector2 originOffset;
        private Vector2 size;
        private Double time;

        public Builder bounds(Box2 value) {
            this.bounds = value;
            return this;
        }

        public Builder originOffset(Vector2 value) {
            this.originOffset = value;
            return this;
        }

        public Builder size(Vector2 value) {
            this.size = value;
            return this;
        }

        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        public SpriteBoundsOptions build() {
            java.util.Objects.requireNonNull(size, "size");
            java.util.Objects.requireNonNull(time, "time");
            return new SpriteBoundsOptions(this);
        }
    }
}
