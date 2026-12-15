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
     * The 3D projection kind (ignored for 2D cameras).
     */
    public final Camera3dKind kind;

    private GeneratorCameraCreateOptions(Builder builder) {
        this.dimension = builder.dimension;
        this.kind = builder.kind;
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
        private Camera3dKind kind;

        /**
         * The scene dimension.
         */
        public Builder dimension(SceneKind value) {
            this.dimension = value;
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
