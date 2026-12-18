package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3dState;
import moe.tochi.osbtk.model.Matrix4;
import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Project a 3D point through the camera into screen-space x, y, depth and w.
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

    /**
     * Creates options for `Camera3dToScreenSpaceOptions` with positional values.
     */
    public Camera3dToScreenSpaceOptions(Camera3dState camera, Matrix4 transform, Vector3 point) {
        java.util.Objects.requireNonNull(camera, "camera");
        java.util.Objects.requireNonNull(transform, "transform");
        java.util.Objects.requireNonNull(point, "point");
        this.camera = camera;
        this.point = point;
        this.transform = transform;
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
     * Builder for {@link Camera3dToScreenSpaceOptions}.
     */
    public static final class Builder {
        private Camera3dState camera;
        private Vector3 point;
        private Matrix4 transform;

        /**
         * The sampled camera state.
         */
        public Builder camera(Camera3dState value) {
            this.camera = value;
            return this;
        }

        /**
         * The world-space point to project.
         */
        public Builder point(Vector3 value) {
            this.point = value;
            return this;
        }

        /**
         * The world-view-projection transform.
         */
        public Builder transform(Matrix4 value) {
            this.transform = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Camera3dToScreenSpaceOptions build() {
            java.util.Objects.requireNonNull(camera, "camera");
            java.util.Objects.requireNonNull(point, "point");
            java.util.Objects.requireNonNull(transform, "transform");
            return new Camera3dToScreenSpaceOptions(this);
        }
    }
}
