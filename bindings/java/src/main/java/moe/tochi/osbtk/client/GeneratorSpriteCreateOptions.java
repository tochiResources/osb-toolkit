package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.SceneKind;
import java.util.List;

/**
 * A `Generator.createSprite` request.
 */
public final class GeneratorSpriteCreateOptions {
    /**
     * Whether the sprite composites additively.
     */
    public final Boolean additive;
    /**
     * The scene dimension.
     */
    public final SceneKind dimension;
    /**
     * The 2D anchor origin (used for `scene2d`).
     */
    public final OsbOrigin origin;
    /**
     * The 3D anchor origin id (used for `scene3d`).
     */
    public final Integer origin3d;
    /**
     * The sprite texture path.
     */
    public final String texturePath;

    private GeneratorSpriteCreateOptions(Builder builder) {
        this.additive = builder.additive;
        this.dimension = builder.dimension;
        this.origin = builder.origin;
        this.origin3d = builder.origin3d;
        this.texturePath = builder.texturePath;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Boolean additive;
        private SceneKind dimension;
        private OsbOrigin origin;
        private Integer origin3d;
        private String texturePath;

        public Builder additive(Boolean value) {
            this.additive = value;
            return this;
        }

        public Builder dimension(SceneKind value) {
            this.dimension = value;
            return this;
        }

        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        public Builder origin3d(Integer value) {
            this.origin3d = value;
            return this;
        }

        public Builder texturePath(String value) {
            this.texturePath = value;
            return this;
        }

        public GeneratorSpriteCreateOptions build() {
            java.util.Objects.requireNonNull(dimension, "dimension");
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            return new GeneratorSpriteCreateOptions(this);
        }
    }
}
