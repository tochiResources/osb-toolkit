package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ProjectionContext;
import moe.tochi.osbtk.model.SpriteProjection;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Generate procedural sprite resources and return the manifest of written files.
 */
public final class SpriteGenerateOptions {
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
     * The output directory.
     */
    public final String outDir;
    /**
     * The subdivision strategy.
     */
    public final SpriteProjection projection;
    /**
     * The source sprite path.
     */
    public final String sourcePath;

    private SpriteGenerateOptions(Builder builder) {
        this.anchor = builder.anchor;
        this.bitmapSize = builder.bitmapSize;
        this.context = builder.context;
        this.outDir = builder.outDir;
        this.projection = builder.projection;
        this.sourcePath = builder.sourcePath;
    }

    /**
     * Creates options for `SpriteGenerateOptions` with positional values.
     */
    public SpriteGenerateOptions(List<Double> anchor, Vector2 bitmapSize, ProjectionContext context, String outDir, SpriteProjection projection, String sourcePath) {
        java.util.Objects.requireNonNull(anchor, "anchor");
        java.util.Objects.requireNonNull(bitmapSize, "bitmapSize");
        java.util.Objects.requireNonNull(context, "context");
        java.util.Objects.requireNonNull(outDir, "outDir");
        java.util.Objects.requireNonNull(projection, "projection");
        java.util.Objects.requireNonNull(sourcePath, "sourcePath");
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.context = context;
        this.outDir = outDir;
        this.projection = projection;
        this.sourcePath = sourcePath;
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
     * Builder for {@link SpriteGenerateOptions}.
     */
    public static final class Builder {
        private List<Double> anchor;
        private Vector2 bitmapSize;
        private ProjectionContext context;
        private String outDir;
        private SpriteProjection projection;
        private String sourcePath;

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
         * The output directory.
         */
        public Builder outDir(String value) {
            this.outDir = value;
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
         * The source sprite path.
         */
        public Builder sourcePath(String value) {
            this.sourcePath = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SpriteGenerateOptions build() {
            java.util.Objects.requireNonNull(anchor, "anchor");
            java.util.Objects.requireNonNull(bitmapSize, "bitmapSize");
            java.util.Objects.requireNonNull(context, "context");
            java.util.Objects.requireNonNull(outDir, "outDir");
            java.util.Objects.requireNonNull(projection, "projection");
            java.util.Objects.requireNonNull(sourcePath, "sourcePath");
            return new SpriteGenerateOptions(this);
        }
    }
}
