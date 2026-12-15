package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3dKind;
import moe.tochi.osbtk.model.SceneKind;
import java.util.List;

/**
 * Create a 2D or 3D camera reference value for use in a scene.
 */
public final class GeneratorCameraCreateOptions {
    /**
     * The scene dimension.
     */
    public final SceneKind dimension;
    /**
     * An optional camera selection index.
     */
    public final Long index;
    /**
     * The 3D projection kind (ignored for 2D cameras).
     */
    public final Camera3dKind kind;
    /**
     * An optional camera name for generator lookups.
     */
    public final String name;

    private GeneratorCameraCreateOptions(Builder builder) {
        this.dimension = builder.dimension;
        this.index = builder.index;
        this.kind = builder.kind;
        this.name = builder.name;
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
     * Builder for {@link GeneratorCameraCreateOptions}.
     */
    public static final class Builder {
        private SceneKind dimension;
        private Long index;
        private Camera3dKind kind;
        private String name;

        /**
         * The scene dimension.
         */
        public Builder dimension(SceneKind value) {
            this.dimension = value;
            return this;
        }

        /**
         * An optional camera selection index.
         */
        public Builder index(Long value) {
            this.index = value;
            return this;
        }

        /**
         * The 3D projection kind (ignored for 2D cameras).
         */
        public Builder kind(Camera3dKind value) {
            this.kind = value;
            return this;
        }

        /**
         * An optional camera name for generator lookups.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public GeneratorCameraCreateOptions build() {
            java.util.Objects.requireNonNull(dimension, "dimension");
            return new GeneratorCameraCreateOptions(this);
        }
    }
}
