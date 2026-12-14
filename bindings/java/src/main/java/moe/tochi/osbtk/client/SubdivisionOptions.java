package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ProjectionContextInput;
import moe.tochi.osbtk.model.SpriteProjectionInput;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;

/**
 * A `Subdivision.sprite` request.
 */
public final class SubdivisionOptions {
    /**
     * The sprite anchor in local `0..1` space.
     */
    public final List<Double> anchor;
    /**
     * The source bitmap size.
     */
    public final Vector2 bitmapSize;
    /**
     * The projected sprite context.
     */
    public final ProjectionContextInput context;
    /**
     * The subdivision strategy.
     */
    public final SpriteProjectionInput projection;

    private SubdivisionOptions(Builder builder) {
        this.anchor = builder.anchor;
        this.bitmapSize = builder.bitmapSize;
        this.context = builder.context;
        this.projection = builder.projection;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private List<Double> anchor;
        private Vector2 bitmapSize;
        private ProjectionContextInput context;
        private SpriteProjectionInput projection;

        public Builder anchor(List<Double> value) {
            this.anchor = value;
            return this;
        }

        public Builder bitmapSize(Vector2 value) {
            this.bitmapSize = value;
            return this;
        }

        public Builder context(ProjectionContextInput value) {
            this.context = value;
            return this;
        }

        public Builder projection(SpriteProjectionInput value) {
            this.projection = value;
            return this;
        }

        public SubdivisionOptions build() {
            java.util.Objects.requireNonNull(anchor, "anchor");
            java.util.Objects.requireNonNull(bitmapSize, "bitmapSize");
            java.util.Objects.requireNonNull(context, "context");
            java.util.Objects.requireNonNull(projection, "projection");
            return new SubdivisionOptions(this);
        }
    }
}
