package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ProjectionContextInput;
import moe.tochi.osbtk.model.SpriteProjectionInput;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;

/**
 * A `Procedural.generate` request.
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
    public final ProjectionContextInput context;
    /**
     * The output directory.
     */
    public final String outDir;
    /**
     * The subdivision strategy.
     */
    public final SpriteProjectionInput projection;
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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private List<Double> anchor;
        private Vector2 bitmapSize;
        private ProjectionContextInput context;
        private String outDir;
        private SpriteProjectionInput projection;
        private String sourcePath;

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

        public Builder outDir(String value) {
            this.outDir = value;
            return this;
        }

        public Builder projection(SpriteProjectionInput value) {
            this.projection = value;
            return this;
        }

        public Builder sourcePath(String value) {
            this.sourcePath = value;
            return this;
        }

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
