package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ProjectionContext;
import moe.tochi.osbtk.model.SpriteProjection;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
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
    public final ProjectionContext context;
    /**
     * The subdivision strategy.
     */
    public final SpriteProjection projection;

    private SubdivisionOptions(Builder builder) {
        this.anchor = builder.anchor;
        this.bitmapSize = builder.bitmapSize;
        this.context = builder.context;
        this.projection = builder.projection;
    }

    /**
     * Creates options for `SubdivisionOptions` with positional values.
     */
    public SubdivisionOptions(ProjectionContext context, List<Double> anchor, SpriteProjection projection, Vector2 bitmapSize) {
        java.util.Objects.requireNonNull(context, "context");
        java.util.Objects.requireNonNull(anchor, "anchor");
        java.util.Objects.requireNonNull(projection, "projection");
        java.util.Objects.requireNonNull(bitmapSize, "bitmapSize");
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.context = context;
        this.projection = projection;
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
     * Builder for {@link SubdivisionOptions}.
     */
    public static final class Builder {
        private List<Double> anchor;
        private Vector2 bitmapSize;
        private ProjectionContext context;
        private SpriteProjection projection;

        /**
         * The sprite anchor in local `0..1` space.
         */
        public Builder anchor(List<Double> value) {
            this.anchor = value;
            return this;
        }

        /**
         * The source bitmap size.
         */
        public Builder bitmapSize(Vector2 value) {
            this.bitmapSize = value;
            return this;
        }

        /**
         * The projected sprite context.
         */
        public Builder context(ProjectionContext value) {
            this.context = value;
            return this;
        }

        /**
         * The subdivision strategy.
         */
        public Builder projection(SpriteProjection value) {
            this.projection = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SubdivisionOptions build() {
            java.util.Objects.requireNonNull(anchor, "anchor");
            java.util.Objects.requireNonNull(bitmapSize, "bitmapSize");
            java.util.Objects.requireNonNull(context, "context");
            java.util.Objects.requireNonNull(projection, "projection");
            return new SubdivisionOptions(this);
        }
    }
}
