package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3dState;
import moe.tochi.osbtk.model.Matrix4;
import moe.tochi.osbtk.model.Vector3;
import java.util.List;

/**
 * A `Camera3d.toScreenSpace` request.
 */
public final class Camera3dToScreenSpaceOptions {
    /**
     * The sampled camera state.
     */
    public final Camera3dState camera;
    /**
     * The world-space point to project.
     */
    public final Vector3 point;
    /**
     * The world-view-projection transform.
     */
    public final Matrix4 transform;

    private Camera3dToScreenSpaceOptions(Builder builder) {
        this.camera = builder.camera;
        this.point = builder.point;
        this.transform = builder.transform;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Camera3dState camera;
        private Vector3 point;
        private Matrix4 transform;

        public Builder camera(Camera3dState value) {
            this.camera = value;
            return this;
        }

        public Builder point(Vector3 value) {
            this.point = value;
            return this;
        }

        public Builder transform(Matrix4 value) {
            this.transform = value;
            return this;
        }

        public Camera3dToScreenSpaceOptions build() {
            java.util.Objects.requireNonNull(camera, "camera");
            java.util.Objects.requireNonNull(point, "point");
            java.util.Objects.requireNonNull(transform, "transform");
            return new Camera3dToScreenSpaceOptions(this);
        }
    }
}
