package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3dKind;
import moe.tochi.osbtk.model.SceneKind;
import java.util.List;

/**
 * A `Generator.createCamera` request.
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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private SceneKind dimension;
        private Camera3dKind kind;

        public Builder dimension(SceneKind value) {
            this.dimension = value;
            return this;
        }

        public Builder kind(Camera3dKind value) {
            this.kind = value;
            return this;
        }

        public GeneratorCameraCreateOptions build() {
            java.util.Objects.requireNonNull(dimension, "dimension");
            return new GeneratorCameraCreateOptions(this);
        }
    }
}
