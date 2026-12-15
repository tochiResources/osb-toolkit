package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.SceneKind;
import java.util.List;

/**
 * Create a 2D or 3D sprite node value of the requested dimension.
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
     * An optional sprite node name for generator lookups.
     */
    public final String name;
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
        this.name = builder.name;
        this.origin = builder.origin;
        this.origin3d = builder.origin3d;
        this.texturePath = builder.texturePath;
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
     * Builder for {@link GeneratorSpriteCreateOptions}.
     */
    public static final class Builder {
        private Boolean additive;
        private SceneKind dimension;
        private String name;
        private OsbOrigin origin;
        private Integer origin3d;
        private String texturePath;

        /**
         * Whether the sprite composites additively.
         */
        public Builder additive(Boolean value) {
            this.additive = value;
            return this;
        }

        /**
         * The scene dimension.
         */
        public Builder dimension(SceneKind value) {
            this.dimension = value;
            return this;
        }

        /**
         * An optional sprite node name for generator lookups.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The 2D anchor origin (used for `scene2d`).
         */
        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        /**
         * The 3D anchor origin id (used for `scene3d`).
         */
        public Builder origin3d(Integer value) {
            this.origin3d = value;
            return this;
        }

        /**
         * The sprite texture path.
         */
        public Builder texturePath(String value) {
            this.texturePath = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public GeneratorSpriteCreateOptions build() {
            java.util.Objects.requireNonNull(dimension, "dimension");
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            return new GeneratorSpriteCreateOptions(this);
        }
    }
}
